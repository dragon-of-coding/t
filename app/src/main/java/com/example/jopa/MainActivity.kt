package com.example.jopa

import android.R.attr.onClick
import android.annotation.SuppressLint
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
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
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
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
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
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.jopa.CardScreenView.Accent
import com.example.jopa.CardScreenView.Caption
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
import com.example.jopa.CardScreenViewModel.BottomSheet
import com.example.jopa.CardScreenViewModel.BottomSheetViewModel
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
                ProfileScreen()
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

@SuppressLint("ConfigurationScreenWidthHeight")
@Composable
private fun BottomSheetContent(
    uiState: BottomSheet,
    onClose: () -> Unit
) {
    val screenHeight = LocalConfiguration.current.screenHeightDp.dp
    val scrollState = rememberScrollState()

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .heightIn(max = screenHeight)
            .padding(horizontal = 16.dp)
            .padding(top = 12.dp, bottom = 40.dp)
    ) {

        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.Top
        ) {
            Text(
                text = uiState.title,
                fontSize = 20.sp,
                fontWeight = FontWeight.SemiBold,
                modifier = Modifier
                    .weight(1f)
                    .padding(end = 8.dp)
            )

            IconButton(onClick = onClose) {
                Icon(
                    imageVector = Icons.Default.Close,
                    contentDescription = "Close"
                )
            }
        }

        Spacer(Modifier.height(20.dp))

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f, fill = false)
                .verticalScroll(scrollState)
        ) {

            Text(
                text = uiState.subtitle,
                fontSize = 15.sp,
                color = Caption
            )

            Spacer(Modifier.height(10.dp))

            Text(
                text = uiState.description,
                fontSize = 16.sp
            )

            Spacer(Modifier.height(4.dp))

            Text(
                text = uiState.consumptionLabel,
                fontSize = 14.sp,
                color = Caption
            )

            Spacer(Modifier.height(10.dp))

            Text(
                text = uiState.consumptionValue,
                fontSize = 16.sp,
                fontWeight = FontWeight.Medium
            )
        }

        Spacer(Modifier.height(20.dp))

        Button(
            onClick = { },
            modifier = Modifier
                .fillMaxWidth()
                .height(52.dp),
            shape = RoundedCornerShape(14.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Accent)
        ) {
            Text(
                text = uiState.buttonText,
                fontSize = 17.sp,
                fontWeight = FontWeight.Medium
            )
        }
    }
}



@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BottomSheetScreen( viewModel: BottomSheetViewModel = viewModel() ) {
    val uiState by viewModel.bottomState.collectAsState()

    Box(Modifier.fillMaxSize()) {
        Button(
            onClick = { viewModel.open() },
            modifier = Modifier.align(Alignment.Center)
        ) {
            Text("Открыть")
        }
    }

    if (uiState.isVisible) {

        ModalBottomSheet(
            onDismissRequest = { viewModel.close() }
        ) {
            BottomSheetContent(
                uiState = uiState,
                onClose =  { viewModel.close() }
            )
        }
    }
}

@Composable
fun ProfileScreen() {
    var notificationsEnabled by remember { mutableStateOf(true) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .statusBarsPadding()
            .navigationBarsPadding()
            .padding(horizontal = 24.dp)
            .padding(top = 20.dp, bottom = 20.dp)
    ) {

        Text(
            text = "Эдуард",
            fontSize = 26.sp,
            fontWeight = FontWeight.SemiBold,
            color = Color.Black
        )
        Spacer(Modifier.height(6.dp))
        Text(
            text = "afersfsr@dsfsr.ru",
            fontSize = 14.sp,
            color = Color(0xFF9E9E9E)
        )

        Spacer(Modifier.height(36.dp))

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Image(
                painter = painterResource(R.drawable.ic_orders),
                contentDescription = null,
                modifier = Modifier.size(28.dp)
            )
            Spacer(Modifier.width(14.dp))
            Text(
                text = "Мои заказы",
                fontSize = 18.sp,
                fontWeight = FontWeight.Medium,
                color = Color.Black
            )
        }

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Image(
                painter = painterResource(R.drawable.ic_settings),
                contentDescription = null,
                modifier = Modifier.size(28.dp)
            )
            Spacer(Modifier.width(14.dp))
            Text(
                text = "Уведомления",
                fontSize = 18.sp,
                fontWeight = FontWeight.Medium,
                color = Color.Black
            )

            Spacer(Modifier.weight(1f))

            Switch(
                checked = notificationsEnabled,
                onCheckedChange = { notificationsEnabled = it },
                colors = SwitchDefaults.colors(
                    checkedTrackColor = Accent,
                    checkedThumbColor = Color.White,

                    uncheckedTrackColor = Color(0xFFEBEBEB),
                    uncheckedThumbColor = Color.White,

                    uncheckedBorderColor = Color.Transparent,
                    checkedBorderColor = Color.Transparent

                )
            )

        }

        Spacer(Modifier.height(80.dp))

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "Политика конфиденциальности",
                fontSize = 14.sp,
                color = Color(0xFFB0B0B0)
            )
            Spacer(Modifier.height(14.dp))
            Text(
                text = "Пользовательское соглашение",
                fontSize = 14.sp,
                color = Color(0xFFB0B0B0)
            )
            Spacer(Modifier.height(18.dp))
            Text(
                text = "Выход",
                fontSize = 14.sp,
                color = Color(0xFFE53935),
                fontWeight = FontWeight.Medium
            )
        }
    }
}


@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    JopaTheme {
        BottomSheetScreen()
    }
}