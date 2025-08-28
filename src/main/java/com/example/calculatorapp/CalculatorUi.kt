package com.example.calculatorapp


import android.R
import com.example.calculatorapp.CalculatorLogic.calculate
import android.R.attr.content
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.*
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CalculatorGrid (navController: NavHostController) {
    var firstNumber by remember { mutableStateOf("") }
    var secondNumber by remember { mutableStateOf("") }
    var operator by remember { mutableStateOf("") }
    var result by remember { mutableStateOf("") }
    val buttonmodifier = Modifier.size(width=125.dp, height = 74.dp).padding(vertical = 2.dp)
    Column(
        modifier = Modifier.fillMaxSize()
    ) {
        Scaffold(

            topBar = {
                CenterAlignedTopAppBar(
                    title = { Text (text = "Calculator App")
                            },
                    modifier = Modifier.padding(0.4.dp)

                        . fillMaxWidth(),
                    colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
                        containerColor = Color.Black,
                        titleContentColor = Color.Green
                    )

                )
            },
            content = { padding ->
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .fillMaxSize()
                        .padding(padding)
                        .padding(2.dp)
                        .background(Color(color =0xFF000000))
                )
                {
                    Text(
                        text = if (result.isNotEmpty()) {
                            "Result : $result"
                        } else {
                            ""
                        },
                        modifier = Modifier.padding(16.dp)
                            .fillMaxWidth()
                            .fillMaxHeight(0.13f)
                            .align(Alignment.Start),
                        fontSize = 38.sp,
                        color = Color.White
                    )
                    Text(
                        text = "$firstNumber $operator $secondNumber",
                        modifier = Modifier.padding(26.dp)
                            .fillMaxWidth(),
                        fontSize = 28.sp,
                        color = Color.White
                    )



                    Row(
                        horizontalArrangement = Arrangement.SpaceEvenly,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Button(onClick = {
                            if (operator.isEmpty()) {
                                firstNumber += "7"
                            } else {
                                secondNumber += "7"
                            }
                        }, modifier = buttonmodifier,
                            colors = ButtonDefaults.buttonColors(
                                    containerColor = Color.DarkGray,
                                contentColor = Color.Green
                            )
                        )
                        { Text("7",fontSize = 24.sp ) }


                        Button(onClick = {
                            if (operator.isEmpty()) {
                                firstNumber += "8"
                            } else {
                                secondNumber += "8"
                            }
                        }, modifier = buttonmodifier,
                            colors = ButtonDefaults.buttonColors(
                                containerColor = Color.DarkGray,
                                contentColor = Color.Green
                            )
                            )
                        { Text("8",fontSize = 24.sp) }

                        Button(onClick = {
                            if (operator.isEmpty()) {
                                firstNumber += "9"
                            } else {
                                secondNumber += "9"
                            }

                        }, modifier = buttonmodifier,
                            colors = ButtonDefaults.buttonColors(
                                containerColor = Color.DarkGray,
                                contentColor = Color.Green
                            )
                        ) { Text ("9", fontSize = 24.sp) }
                    }

                    Row(
                        horizontalArrangement = Arrangement.SpaceEvenly,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Button(onClick = {
                            if (operator.isEmpty()) {
                                firstNumber += "4"
                            } else {
                                secondNumber += "4"
                            }
                        },
                            modifier = buttonmodifier,
                            colors = ButtonDefaults.buttonColors(
                                containerColor = Color.DarkGray,
                                contentColor = Color.Green )
                        )
                        { Text("4",fontSize = 24.sp) }

                        Button(onClick = {
                            if (operator.isEmpty()) {
                                firstNumber += "5"
                            } else {
                                secondNumber += "5"
                            }

                        },  modifier = buttonmodifier,
                            colors = ButtonDefaults.buttonColors(
                                containerColor = Color.DarkGray,
                                contentColor = Color.Green
                            )
                        ) { Text("5", fontSize = 24.sp) }

                        Button(onClick = {
                            if (operator.isEmpty()) {
                                firstNumber += "6"
                            } else {
                                secondNumber += "6"
                            }

                        },  modifier = buttonmodifier,
                            colors = ButtonDefaults.buttonColors(
                                containerColor = Color.DarkGray,
                                contentColor = Color.Green
                            )
                            ) { Text("6", fontSize = 24.sp) }
                    }

                    Row(
                        horizontalArrangement = Arrangement.SpaceEvenly,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Button(onClick = {
                            if (operator.isEmpty()) {
                                firstNumber += "1"
                            } else {
                                secondNumber += "1"
                            }

                        },  modifier = buttonmodifier,
                            colors = ButtonDefaults.buttonColors(
                                containerColor = Color.DarkGray,
                                contentColor = Color.Green
                            )
                            ) { Text("1", fontSize = 24.sp) }

                        Button(onClick = {
                            if (operator.isEmpty()) {
                                firstNumber += "2"
                            } else {
                                secondNumber += "2"
                            }

                        },  modifier = buttonmodifier,
                            colors = ButtonDefaults.buttonColors(
                                containerColor = Color.DarkGray,
                                contentColor = Color.Green
                            )
                            ) { Text("2", fontSize = 24.sp) }

                        Button(onClick = {
                            if (operator.isEmpty()) {
                                firstNumber += "3"
                            } else {
                                secondNumber += "3"
                            }

                        },  modifier = buttonmodifier,
                            colors = ButtonDefaults.buttonColors(
                                containerColor = Color.DarkGray,
                                contentColor = Color.Green
                            )
                            ) { Text("3", fontSize = 24.sp) }
                    }

                    Row(
                        horizontalArrangement = Arrangement.SpaceEvenly,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Button(onClick = {
                            if (operator.isEmpty()) {
                                firstNumber += "0"
                            } else {
                                secondNumber += "0"
                            }

                        }, modifier = buttonmodifier,
                            colors = ButtonDefaults.buttonColors(
                                containerColor = Color.DarkGray,
                                contentColor = Color.Green
                            )
                            ) { Text("0", fontSize = 24.sp) }


                        Button(onClick = {
                            operator = "+"

                        }, modifier = buttonmodifier,
                            colors = ButtonDefaults.buttonColors(
                                containerColor = Color.DarkGray,
                                contentColor = Color.Green
                            )
                            ) { Text("+", fontSize = 24.sp) }

                        Button(onClick = {
                            operator = "-"

                        },  modifier = buttonmodifier,
                            colors = ButtonDefaults.buttonColors(
                                containerColor = Color.DarkGray,
                                contentColor = Color.Green
                            )
                            )
                        { Text("-", fontSize = 24.sp) }

                    }

                    Row(
                        horizontalArrangement = Arrangement.SpaceEvenly,
                        modifier = Modifier.fillMaxWidth()
                    )
                    {
                        Button(onClick = {
                            operator = "*"
                        },  modifier = buttonmodifier,
                            colors = ButtonDefaults.buttonColors(
                                containerColor = Color.DarkGray,
                                contentColor = Color.Green))
                        { Text("*", fontSize = 24.sp) }


                        Button(onClick = {
                            operator = "/"

                        },  modifier = buttonmodifier,
                            colors = ButtonDefaults.buttonColors(
                                containerColor = Color.DarkGray,
                                contentColor = Color.Green
                            )) { Text("/", fontSize = 24.sp) }

                        Button(onClick = {
                            operator = "%"
                        },  modifier = buttonmodifier,
                            colors = ButtonDefaults.buttonColors(
                                containerColor = Color.DarkGray,
                                contentColor = Color.Green)
                            )
                        { Text("%", fontSize = 24.sp) }

                    }
                    Row(
                        horizontalArrangement = Arrangement.SpaceEvenly,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Button(
                            onClick = {
                                val a = firstNumber.toDoubleOrNull()
                                val b = secondNumber.toDoubleOrNull()

                                if (a != null && b != null && operator.isNotEmpty()) {
                                    result = calculate(a, b, operator)
                                } else {
                                    result = "Invalid Input"
                                }

                            },
                            modifier = buttonmodifier,
                            colors = ButtonDefaults.buttonColors(
                                containerColor = Color.DarkGray,
                                contentColor = Color.Green)
                        )
                        { Text("=", fontSize = 24.sp) }


                        Button(
                            onClick = {
                                if (secondNumber.isNotEmpty()) {
                                    secondNumber = ""
                                } else if (operator.isNotEmpty()) {
                                    operator = ""
                                } else if (firstNumber.isNotEmpty()) {
                                    firstNumber = ""
                                }
                            },
                                    modifier = buttonmodifier,
                            colors = ButtonDefaults.buttonColors(
                                containerColor = Color.DarkGray,
                                contentColor = Color.Green)
                        )
                        { Text("C", fontSize = 24.sp) }

                        Button(
                            onClick = {
                                if (operator.isEmpty()) {
                                    firstNumber += "."
                                } else {
                                    secondNumber += "."
                                }
                            },  modifier = buttonmodifier,
                            colors = ButtonDefaults.buttonColors(
                                containerColor = Color.DarkGray,
                                contentColor = Color.Green)
                        ) { Text(".", fontSize = 24.sp) }
                    }
                        Row (
                            horizontalArrangement = Arrangement.SpaceEvenly,
                            modifier = Modifier.fillMaxWidth()
                        ) {

                        Button(onClick = {
                            firstNumber = ""
                            secondNumber = ""
                            operator = ""
                            result = ""

                        },  modifier = Modifier.size(width=160.dp,height=74.dp)
                            .padding(4.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = Color.DarkGray,
                                contentColor = Color.Green)
                        ) { Text("AC", fontSize = 24.sp) }

                            Button(onClick = {
                                navController.navigate("cgpa") },
                                modifier = Modifier.size(width = 160.dp, height = 74.dp)
                                    .padding(4.dp),
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = Color.DarkGray,
                                    contentColor = Color.Green

                                )
                            ) { Text("CGPA", fontSize = 24.sp) }
                    }


                }
            }

                    )

    }
    }




