package com.signbridge.ui.screens.camera

import android.Manifest
import android.graphics.Bitmap
import android.util.Log
import androidx.camera.core.*
import androidx.camera.lifecycle.ProcessCameraProvider
import androidx.camera.view.PreviewView
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalLifecycleOwner
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.core.content.ContextCompat
import com.signbridge.ml.classifier.MockGestureClassifier
import com.signbridge.ml.processor.HandLandmarkerHelper
import com.signbridge.ui.theme.NeonGreen
import java.util.concurrent.Executors
import android.content.pm.PackageManager
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts

@kotlin.OptIn(androidx.compose.material3.ExperimentalMaterial3Api::class)
@Composable
fun SignToTextScreen() {
    val context = LocalContext.current
    val lifecycleOwner = LocalLifecycleOwner.current
    val previewView = remember { PreviewView(context) }
    val cameraExecutor = remember { Executors.newSingleThreadExecutor() }
    
    var detectedText by remember { mutableStateOf("Esperando señas...") }
    var hasCameraPermission by remember { 
        mutableStateOf(ContextCompat.checkSelfPermission(context, Manifest.permission.CAMERA) == PackageManager.PERMISSION_GRANTED) 
    }

    // Camera/Detection State
    var lensFacing by remember { mutableStateOf(CameraSelector.LENS_FACING_BACK) }
    var camera by remember { mutableStateOf<Camera?>(null) }
    var isFlashOn by remember { mutableStateOf(false) }
    var isPaused by remember { mutableStateOf(false) }
    
    // Stabilizer: Only change word every X frames of consistent detection
    var frameCounter by remember { mutableIntStateOf(0) }
    var lastPendingWord by remember { mutableStateOf("") }

    val launcher = rememberLauncherForActivityResult(ActivityResultContracts.RequestPermission()) { isGranted ->
        hasCameraPermission = isGranted
    }

    LaunchedEffect(Unit) {
        if (!hasCameraPermission) {
            launcher.launch(Manifest.permission.CAMERA)
        }
    }

    val gestureClassifier = remember { MockGestureClassifier() }
    val handLandmarkerHelper = remember {
        HandLandmarkerHelper(
            context = context,
            handLandmarkerHelperListener = object : HandLandmarkerHelper.LandmarkerListener {
                override fun onError(error: String) { Log.e("HandLandmarker", error) }
                override fun onResults(resultBundle: HandLandmarkerHelper.ResultBundle) {
                    if (isPaused) return
                    
                    val classification = gestureClassifier.classify(resultBundle.result)
                    if (classification.isNotEmpty()) {
                        // Word stability logic
                        if (classification == lastPendingWord) {
                            frameCounter++
                            if (frameCounter > 3) { // Even faster: only 3 frames
                                detectedText = classification
                                frameCounter = 0
                            }
                        } else {
                            lastPendingWord = classification
                            frameCounter = 0
                        }
                    } else {
                        // Clear text if no hand is detected for a few frames
                        detectedText = "Esperando señas..."
                    }
                }
            }
        )
    }

    Box(modifier = Modifier.fillMaxSize().background(Color.Black)) {
        if (hasCameraPermission) {
            AndroidView(
                factory = { previewView },
                modifier = Modifier.fillMaxSize()
            )
            
            HUDOverlay(detectedText = if (isPaused) "DETENIDO" else detectedText)
            
            CameraControls(
                onFlashClick = { 
                    if (camera?.cameraInfo?.hasFlashUnit() == true) {
                        isFlashOn = !isFlashOn
                        camera?.cameraControl?.enableTorch(isFlashOn)
                    }
                },
                onPauseClick = { isPaused = !isPaused },
                onSwitchCameraClick = { 
                    lensFacing = if (lensFacing == CameraSelector.LENS_FACING_BACK) {
                        CameraSelector.LENS_FACING_FRONT
                    } else {
                        CameraSelector.LENS_FACING_BACK
                    }
                },
                isFlashOn = isFlashOn,
                isPaused = isPaused,
                modifier = Modifier.align(Alignment.BottomCenter).padding(bottom = 32.dp)
            )
        } else {
            Text("Se requiere permiso de cámara", color = Color.White, modifier = Modifier.align(Alignment.Center))
        }
    }
    
    LaunchedEffect(hasCameraPermission, lensFacing) {
        if (hasCameraPermission) {
            val cameraProviderFuture = ProcessCameraProvider.getInstance(context)
            cameraProviderFuture.addListener({
                val cameraProvider = cameraProviderFuture.get()
                val preview = Preview.Builder().build().also {
                    it.setSurfaceProvider(previewView.surfaceProvider)
                }
                
                val imageAnalyzer = ImageAnalysis.Builder()
                    .setBackpressureStrategy(ImageAnalysis.STRATEGY_KEEP_ONLY_LATEST)
                    .setOutputImageFormat(ImageAnalysis.OUTPUT_IMAGE_FORMAT_RGBA_8888)
                    .build()
                    .also {
                        it.setAnalyzer(cameraExecutor) { imageProxy ->
                            if (!isPaused) {
                                val bitmap = Bitmap.createBitmap(imageProxy.width, imageProxy.height, Bitmap.Config.ARGB_8888)
                                imageProxy.use { bitmap.copyPixelsFromBuffer(imageProxy.planes[0].buffer) }
                                handLandmarkerHelper.detectLiveStream(
                                    bitmap = bitmap, 
                                    isFrontCamera = lensFacing == CameraSelector.LENS_FACING_FRONT
                                )
                            }
                            imageProxy.close()
                        }
                    }

                try {
                    cameraProvider.unbindAll()
                    camera = cameraProvider.bindToLifecycle(
                        lifecycleOwner, 
                        CameraSelector.Builder().requireLensFacing(lensFacing).build(), 
                        preview, 
                        imageAnalyzer
                    )
                } catch (exc: Exception) {
                    Log.e("SignToText", "Binding failed", exc)
                }
            }, ContextCompat.getMainExecutor(context))
        }
    }

    DisposableEffect(Unit) {
        onDispose {
            cameraExecutor.shutdown()
            handLandmarkerHelper.clear()
        }
    }
}

@Composable
fun HUDOverlay(detectedText: String) {
    Box(modifier = Modifier.fillMaxSize()) {
        Box(modifier = Modifier.size(280.dp).align(Alignment.Center)) {
            val cornerSize = 40.dp
            val thickness = 4.dp
            val color = if (detectedText == "DETENIDO") Color.Red else NeonGreen
            Box(Modifier.size(cornerSize, thickness).align(Alignment.TopStart).background(color))
            Box(Modifier.size(thickness, cornerSize).align(Alignment.TopStart).background(color))
            Box(Modifier.size(cornerSize, thickness).align(Alignment.TopEnd).background(color))
            Box(Modifier.size(thickness, cornerSize).align(Alignment.TopEnd).background(color))
            Box(Modifier.size(cornerSize, thickness).align(Alignment.BottomStart).background(color))
            Box(Modifier.size(thickness, cornerSize).align(Alignment.BottomStart).background(color))
            Box(Modifier.size(cornerSize, thickness).align(Alignment.BottomEnd).background(color))
            Box(Modifier.size(thickness, cornerSize).align(Alignment.BottomEnd).background(color))
        }
        
        Card(
            modifier = Modifier.align(Alignment.BottomCenter).padding(bottom = 140.dp).padding(horizontal = 24.dp),
            colors = CardDefaults.cardColors(containerColor = Color.Black.copy(alpha = 0.7f)),
            shape = CircleShape
        ) {
            Text(text = detectedText, color = Color.White, modifier = Modifier.padding(horizontal = 32.dp, vertical = 12.dp), fontSize = 20.sp)
        }
    }
}

@Composable
fun CameraControls(
    onFlashClick: () -> Unit, 
    onPauseClick: () -> Unit, 
    onSwitchCameraClick: () -> Unit, 
    isFlashOn: Boolean,
    isPaused: Boolean,
    modifier: Modifier = Modifier
) {
    Row(modifier = modifier.fillMaxWidth().padding(horizontal = 48.dp), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
        ControlButton(
            icon = if (isFlashOn) Icons.Default.FlashOff else Icons.Default.FlashOn, 
            onClick = onFlashClick
        )
        ControlButton(
            icon = if (isPaused) Icons.Default.PlayArrow else Icons.Default.Pause, 
            onClick = onPauseClick, 
            isLarge = true,
            color = if (isPaused) Color.Yellow else NeonGreen
        )
        ControlButton(icon = Icons.Default.FlipCameraAndroid, onClick = onSwitchCameraClick)
    }
}

@Composable
fun ControlButton(
    icon: androidx.compose.ui.graphics.vector.ImageVector, 
    onClick: () -> Unit, 
    isLarge: Boolean = false,
    color: Color = NeonGreen
) {
    Surface(
        onClick = onClick, 
        modifier = Modifier.size(if (isLarge) 80.dp else 56.dp), 
        shape = CircleShape, 
        color = if (isLarge) color else Color.White.copy(alpha = 0.2f),
        contentColor = if (isLarge) Color.Black else Color.White
    ) {
        Box(contentAlignment = Alignment.Center) { 
            Icon(imageVector = icon, contentDescription = null, modifier = Modifier.size(if (isLarge) 40.dp else 24.dp)) 
        }
    }
}
