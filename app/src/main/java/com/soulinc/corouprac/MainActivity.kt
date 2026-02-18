package com.soulinc.corouprac

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.ViewModelProvider
import com.soulinc.corouprac.ui.theme.CorouPracTheme

class MainActivity : ComponentActivity() {
    private lateinit var vm: MainViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            CorouPracTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Greeting(
                        name = "Android",
                        modifier = Modifier.padding(innerPadding),
                        vm
                    )
                }
            }
        }
        vm = ViewModelProvider(this).get(MainViewModel::class)
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier, vm: MainViewModel) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = androidx.compose.ui.Alignment.CenterHorizontally,
        verticalArrangement = androidx.compose.foundation.layout.Arrangement.Center
    ) {
        Button(
            modifier = Modifier
                .wrapContentSize()
                .padding(horizontal = 16.dp, vertical = 8.dp),
            onClick = {
                vm.performSequentialApiCalls()
            }
        ) {
            Text(text = "Sequential Api Calls")
        }
        Spacer(modifier = Modifier.height(16.dp))
        Button(
            modifier = Modifier
                .wrapContentSize()
                .padding(horizontal = 16.dp, vertical = 8.dp)
                ,
            onClick = {
                vm.performParallelApiCalls()
            }
        ) {
            Text(text = "Parallel Api Calls")
        }
        Spacer(modifier = Modifier.height(16.dp))
        Button(
            modifier = Modifier
                .wrapContentSize()
                .padding(horizontal = 16.dp, vertical = 8.dp)
            ,
            onClick = {
                vm.performSequentialCrashingApiCall()
            }
        ) {
            Text(text = "Sequential Crashing")
        }
    }
}