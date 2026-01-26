package com.example.jopa

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import com.example.jopa.ui.theme.JopaTheme
import kotlinx.coroutines.launch
import kotlin.math.abs

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            JopaTheme {
                ErrorDialog()

                Cube6Arrows(
                    faces = listOf(
                        R.drawable.face_front,
                        R.drawable.face_right,
                        R.drawable.face_back,
                        R.drawable.face_left,
                        R.drawable.face_top,
                        R.drawable.face_bottom
                    )
                )
                // to dortetet
            }
        }
    }
}


private enum class Face { FRONT, RIGHT, BACK, LEFT, TOP, BOTTOM }

private fun Face.opposite(): Face = when (this) {
    Face.FRONT -> Face.BACK
    Face.BACK -> Face.FRONT
    Face.LEFT -> Face.RIGHT
    Face.RIGHT -> Face.LEFT
    Face.TOP -> Face.BOTTOM
    Face.BOTTOM -> Face.TOP
}

private fun faceIndex(f: Face): Int = when (f) {
    Face.FRONT -> 0
    Face.RIGHT -> 1
    Face.BACK -> 2
    Face.LEFT -> 3
    Face.TOP -> 4
    Face.BOTTOM -> 5
}

@Composable
fun Cube6Arrows(
    faces: List<Int>,
    modifier: Modifier = Modifier
) {
    require(faces.size == 6) { "faces must contain exactly 6 drawables" }

    val scope = rememberCoroutineScope()
    val density = LocalDensity.current.density

    var front by remember { mutableStateOf(Face.FRONT) }
    var up by remember { mutableStateOf(Face.TOP) }
    var right by remember { mutableStateOf(Face.RIGHT) }

    val rotX = remember { Animatable(0f) }
    val rotY = remember { Animatable(0f) }
    var locked by remember { mutableStateOf(false) }

    fun rotateLeft() {
        if (locked) return
        locked = true
        scope.launch {
            rotY.animateTo(90f, tween(180))
            val newFront = right.opposite()
            val newRight = front
            front = newFront
            right = newRight
            rotY.snapTo(-90f)
            rotY.animateTo(0f, tween(180))
            locked = false
        }
    }

    fun rotateRight() {
        if (locked) return
        locked = true
        scope.launch {
            rotY.animateTo(-90f, tween(180))
            val newFront = right
            val newRight = front.opposite() // back
            front = newFront
            right = newRight
            rotY.snapTo(90f)
            rotY.animateTo(0f, tween(180))
            locked = false
        }
    }

    fun rotateUp() {
        if (locked) return
        locked = true
        scope.launch {
            rotX.animateTo(90f, tween(180))
            val newFront = up
            val newUp = front.opposite() // back
            front = newFront
            up = newUp
            rotX.snapTo(-90f)
            rotX.animateTo(0f, tween(180))
            locked = false
        }
    }

    fun rotateDown() {
        if (locked) return
        locked = true
        scope.launch {
            rotX.animateTo(-90f, tween(180))
            val newFront = up.opposite() // bottom
            val newUp = front
            front = newFront
            up = newUp
            rotX.snapTo(90f)
            rotX.animateTo(0f, tween(180))
            locked = false
        }
    }

    val currentDrawable = faces[faceIndex(front)]

    val dim = ((abs(rotX.value) / 90f) + (abs(rotY.value) / 90f))
        .coerceIn(0f, 1f) * 0.35f

    Column(
        modifier = modifier.fillMaxWidth().padding(top = 50.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Box(
            modifier = Modifier
                .size(240.dp)
                .graphicsLayer {
                    rotationX = rotX.value
                    rotationY = rotY.value
                    cameraDistance = 18f * density
                    shadowElevation = 18.dp.toPx()
                }
                .clip(RoundedCornerShape(18.dp))
                .background(Color(0xFF2F3A40)),
            contentAlignment = Alignment.Center
        ) {
            Image(
                painter = painterResource(currentDrawable),
                contentDescription = null,
                modifier = Modifier
                    .fillMaxSize()
                    .graphicsLayer { alpha = 1f - dim }
            )
        }

        Spacer(Modifier.height(18.dp))

        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Button(onClick = ::rotateUp, enabled = !locked) { Text("▲") }
            Spacer(Modifier.height(8.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                Button(onClick = ::rotateLeft, enabled = !locked) { Text("◀") }
                Button(onClick = ::rotateDown, enabled = !locked) { Text("▼") }
                Button(onClick = ::rotateRight, enabled = !locked) { Text("▶") }
            }
        }
    }
}




@Composable
fun ErrorDialog() {

    var show by remember { mutableStateOf(true) }
    if (!show) return

    Dialog(onDismissRequest = { }) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
                .graphicsLayer { clip = false }
        ) {


            Card(
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = Color(0xFF2F3A40)),
                modifier = Modifier
                    .fillMaxWidth()
                    .align(Alignment.Center)
            ) {
                Column(
                    modifier = Modifier
                        .padding(16.dp)
                        .padding(end = 52.dp)
                ) {
                    Text(
                        text = "Произошла ошибка",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = Color.White
                    )
                    Spacer(Modifier.height(4.dp))
                    Text(
                        text = "Ну вот опять",
                        fontSize = 14.sp,
                        color = Color(0xFFB0B0B0)
                    )
                }
            }


            Box(
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .offset(x = (10).dp, y = (-18).dp)
                    .size(38.dp)
                    .clip(CircleShape)
                    .background(Color(0xFFE6E6E6))
                    .clickable { show = false },
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Default.Close,
                    contentDescription = "",
                    tint = Color.Black,
                    modifier = Modifier.size(18.dp)
                )
            }
        }
    }
}






@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    JopaTheme {
        //SimpleErrorDialog()
    }
}