package com.algonquincollege.beum0009

import android.annotation.SuppressLint
import android.content.Context
import android.hardware.SensorEventListener
import android.hardware.Sensor
import android.hardware.SensorEvent
import android.hardware.SensorManager
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.algonquincollege.beum0009.ui.theme.MyAndroidLabsTheme
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp


class MainActivity : ComponentActivity() {
    val firstName = "Luca"
    val lastName = "Beumer"
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            var sensorManager =
                LocalContext.current.getSystemService(SENSOR_SERVICE) as SensorManager
            var lightingSensor = sensorManager.getDefaultSensor(Sensor.TYPE_LIGHT)
            val accelerometer = sensorManager.getDefaultSensor(Sensor.TYPE_ACCELEROMETER)
            val stepSensor = sensorManager.getDefaultSensor(Sensor.TYPE_STEP_COUNTER)

            val accelX = remember { mutableStateOf(0f) }
            val accelY = remember { mutableStateOf(0f) }
            val accelZ = remember { mutableStateOf(0f) }

            val stepCount = remember { mutableStateOf(0f) }

            var lightingValue = remember { mutableStateOf(0.0f) }
            val sensorListener = remember {
                object : SensorEventListener {
                    override fun onSensorChanged(event: SensorEvent) {
                        when (event.sensor.type) {
                            Sensor.TYPE_LIGHT -> lightingValue.value = event.values[0]

                            Sensor.TYPE_ACCELEROMETER -> {
                                accelX.value = event.values[0]
                                accelY.value = event.values[1]
                                accelZ.value = event.values[2]
                            }

                            Sensor.TYPE_STEP_COUNTER -> {
                                stepCount.value = event.values[0]
                            }
                        }
                    }

                    override fun onAccuracyChanged(sensor: Sensor, accuracy: Int) {}
                }
            }

            sensorManager.registerListener(
                sensorListener,
                lightingSensor,
                SensorManager.SENSOR_DELAY_NORMAL
            )
            sensorManager.registerListener(
                sensorListener,
                accelerometer,
                SensorManager.SENSOR_DELAY_NORMAL
            )
            sensorManager.registerListener(
                sensorListener,
                stepSensor,
                SensorManager.SENSOR_DELAY_NORMAL
            )

            MyAndroidLabsTheme(content = {
                Scaffold(
                    contentWindowInsets = WindowInsets.safeDrawing,
                    modifier = Modifier.fillMaxSize(),
                ) { innerPadding ->
                    Column {
                        //Greeting(printName(), modifier = Modifier.padding(innerPadding))
                            DisplayLighting(
                                lightingValue.value,
                                modifier = Modifier.padding(innerPadding)
                            )
                            DisplayAccelerometer(accelX.value, accelY.value, accelZ.value)
                            DisplayStepCount(stepCount.value)
                        }
                }
            })
        }
    }
/*@Composable
fun printName(): String {
    return stringResource(R.string.fullName, firstName, lastName)
}*/

    @Composable
    fun DisplayLighting(lightingValue: Float, modifier: Modifier = Modifier) {
        Row(
            modifier = modifier.testTag("Lighting"),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Image(
                painter = painterResource(id = R.drawable.lightbulb),
                contentDescription = "Light sensor",
                modifier = Modifier.size(24.dp)
            )

            Spacer(modifier = Modifier.width(8.dp))

            Text(text = "Lighting: $lightingValue")
        }
    }

    @Composable
    fun DisplayAccelerometer(
        x: Float,
        y: Float,
        z: Float,
        modifier: Modifier = Modifier
    ) {
        Row(
            modifier = modifier.testTag("Accel"),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                painter = painterResource(id = R.drawable.accel), // your drawable
                contentDescription = "Accelerometer",
                modifier = Modifier.size(24.dp)
            )

            Spacer(modifier = Modifier.width(8.dp))

            Text(text = "Accel: X=${"%.2f".format(x)}  Y=${"%.2f".format(y)}  Z=${"%.2f".format(z)}")
        }
    }

    @Composable
    fun DisplayStepCount(
        steps: Float,
        modifier: Modifier = Modifier
    ) {
        Row(
            modifier = modifier.testTag("Steps"),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Image(
                painter = painterResource(id = R.drawable.jog), // your drawable
                contentDescription = "Step counter",
                modifier = Modifier.size(24.dp)
            )

            Spacer(modifier = Modifier.width(8.dp))

            Text(text = "Steps: ${steps.toInt()}")
        }
    }


    @Composable
    fun Greeting(name: String, modifier: Modifier = Modifier) {
        Text(
            text = stringResource(R.string.hello, "$name"),
            modifier = modifier
        )
    }

    @Preview(showBackground = true)
    @Composable
    fun GreetingPreview() {
        MyAndroidLabsTheme {
            Greeting("Android")
        }
    }
}