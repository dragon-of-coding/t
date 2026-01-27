package com.example.jopa

import android.R.attr.onClick
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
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
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.jopa.CardScreenView.CardState
import com.example.jopa.CardScreenView.btnActiveColor
import com.example.jopa.CardScreenView.btnBlue
import com.example.jopa.CardScreenView.btnTextActive
import com.example.jopa.CardScreenView.btnTextInActive
import com.example.jopa.CardScreenView.controlBg
import com.example.jopa.CardScreenView.controlIcon
import com.example.jopa.CardScreenView.mainCardBorder
import com.example.jopa.CardScreenView.mainCardColor
import com.example.jopa.CardScreenView.subTextColor
import com.example.jopa.CardScreenViewModel.CardScreenViewModel
import com.example.jopa.ui.theme.JopaTheme
import kotlinx.coroutines.launch
import kotlin.math.abs
import kotlin.time.Duration.Companion.days



class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            JopaTheme {
                //ErrorDialog()..
                AllCardsScreen()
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


@Composable
fun CardScreen(viewModel: CardScreenViewModel = viewModel()) {

    val state by viewModel.cardState.collectAsStateWithLifecycle()

    Column(
        modifier = Modifier
            .fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Card(
            modifier = Modifier
                .size(width = 335.dp, height = 150.dp)
                .clip(RoundedCornerShape(12.dp))
                .border(1.dp, mainCardBorder, RoundedCornerShape(12.dp)),
            colors = CardDefaults.cardColors(
                containerColor = Color.White
            )
        )
        {
            Text(
                text = "Рубашка Воскресенье для машинного вязания",
                modifier = Modifier
                    .padding(start = 16.dp, top = 16.dp, end = 12.dp),
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold
            )

            Row(
                modifier = Modifier
                    .padding(start = 16.dp, top = 16.dp, end = 16.dp)
                    .fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            )
            {
                Column(

                )
                {
                    Text(
                        text = "Мужская одежда",
                        modifier = Modifier,
                        fontSize = 14.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = subTextColor
                    )

                    Text(
                        text = "300 ₽",
                        modifier = Modifier.padding(top = 0.dp),
                        fontSize = 17.sp,
                        fontWeight = FontWeight.SemiBold,
                    )
                }

                Button(
                    onClick = { viewModel.onClick() },
                    shape = RoundedCornerShape(14.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = if (state == CardState.INACTIVE)
                            btnActiveColor
                        else
                            Color.Transparent
                    ),
                    border = if (state == CardState.ACTIVE)
                        BorderStroke(2.dp, btnTextInActive)
                    else
                        null,
                    contentPadding = PaddingValues(horizontal = 16.dp),
                    modifier = Modifier
                        .width(120.dp)
                        .height(44.dp)
                ) {
                    Text(
                        text = if (state == CardState.INACTIVE) "Добавить" else "Убрать",
                        color = if (state == CardState.INACTIVE)
                            btnTextActive
                        else
                            btnTextInActive,
                        fontWeight = FontWeight.Medium,
                        fontSize = 14.sp
                    )
                }
            }
        }


    }
}




@Composable
fun CardScreen2(viewModel: CardScreenViewModel = viewModel()) {

    val count by viewModel.count.collectAsStateWithLifecycle()

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 12.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Card(
            modifier = Modifier
                .size(width = 335.dp, height = 150.dp)
                .clip(RoundedCornerShape(12.dp))
                .border(1.dp, mainCardBorder, RoundedCornerShape(12.dp)),
            colors = CardDefaults.cardColors(containerColor = mainCardColor),
            border = BorderStroke(1.dp, mainCardBorder)
        ) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(18.dp)
            ) {

                IconButton(
                    onClick = {},
                    modifier = Modifier.align(Alignment.TopEnd)
                ) {
                    Icon(
                        imageVector = Icons.Default.Close,
                        contentDescription = "",
                        tint = controlIcon
                    )
                }

                Column(
                    modifier = Modifier.fillMaxSize()
                ) {

                    Text(
                        text = "Рубашка воскресенье для\nмашинного вязания",
                        fontWeight = FontWeight.Bold,
                        maxLines = 2,
                        modifier = Modifier.padding(end = 32.dp)
                    )

                    Spacer(Modifier.weight(1f))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "300 ₽",
                            fontWeight = FontWeight.Bold,
                            fontSize = 17.sp
                        )

                        Spacer(Modifier.weight(0.8f))

                        Text(
                            text = "$count штук",
                            fontWeight = FontWeight.Medium,
                            fontSize = 17.sp
                        )

                        Spacer(Modifier.width(18.dp))

                        Surface(
                            modifier = Modifier
                                .width(96.dp)
                                .height(44.dp),
                            color = controlBg,
                            shape = RoundedCornerShape(12.dp)
                        ) {
                            Row(
                                modifier = Modifier.fillMaxSize(),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                IconButton(
                                    onClick = { viewModel.onMinus() },
                                    modifier = Modifier.weight(1f)
                                ) {
                                    Text(
                                        text = "—",
                                        fontSize = 22.sp,
                                        color = controlIcon,
                                        fontWeight = FontWeight.Bold
                                    )
                                }

                                Box(
                                    modifier = Modifier
                                        .width(1.dp)
                                        .fillMaxHeight()
                                        .padding(vertical = 10.dp)
                                        .background(controlBg))


                                IconButton(
                                    onClick = { viewModel.onPlus() },
                                    modifier = Modifier.weight(1f)
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.Add,
                                        contentDescription = "",
                                        tint = controlIcon
                                    )
                                }
                            }
                        }
                    }

                }
            }
        }
    }
}


@Composable
fun CardScreen3(viewModel: CardScreenViewModel = viewModel()){

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 12.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Card(
            modifier = Modifier
                .size(width = 335.dp, height = 150.dp)
                .clip(RoundedCornerShape(12.dp))
                .border(1.dp, mainCardBorder, RoundedCornerShape(12.dp)),
            colors = CardDefaults.cardColors(containerColor = mainCardColor),
            border = BorderStroke(1.dp, mainCardBorder)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 18.dp, vertical = 16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {

                Column(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxHeight()
                ) {
                    Text(
                        text = "Мой первый проект",
                        fontWeight = FontWeight.Bold,
                        fontSize = 17.sp,
                        maxLines = 1
                    )

                    Spacer(Modifier.weight(1f))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "Прошло 2 дня",
                            color = subTextColor,
                            fontWeight = FontWeight.SemiBold,
                            fontSize = 14.sp,
                            maxLines = 1
                        )

                        Spacer(Modifier.weight(1f))

                        Button(
                            onClick = {  },
                            shape = RoundedCornerShape(16.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = btnBlue),
                            contentPadding = PaddingValues(horizontal = 16.dp),
                            modifier = Modifier
                                .width(120.dp)
                                .height(44.dp)
                        ) {
                            Text(
                                text = "Открыть",
                                color = btnTextActive,
                                fontWeight = FontWeight.Medium,
                                fontSize = 16.sp
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun AllCardsScreen() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(vertical = 50.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        CardScreen()
        CardScreen2()
        CardScreen3()
    }
}


@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    JopaTheme {

    }
}