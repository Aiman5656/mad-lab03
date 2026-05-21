package com.example.statelab

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.statelab.ui.*

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            MaterialTheme {

                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(16.dp)
                        .verticalScroll(rememberScrollState()),
                    verticalArrangement = Arrangement.spacedBy(20.dp)
                ) {

                    //CounterApp()

                    //HorizontalDivider()

                   //TipCalculatorScreen()

                    //HorizontalDivider()

                    //NameBadgeGenerator()

                    //HorizontalDivider()

                   //SimpleLoginForm()

                    //HorizontalDivider()

                    //TodoScreen()
                }
            }
        }
    }
}
//a. What is the difference between remember and rememberSaveable?
// Give a concrete example of when each one matters.
    //remember stores state only while the composable remains in memory during recomposition. For example if user fill his data then rotate a phone his data would be immediately deleted.
    //WHILE
    // rememberSaveable also stores state, but it survives configuration changes such as screen rotation or activity recreation.For example if the user is filling his data then rotate a phone his data would still be there.
//b. Why is state hoisting valuable?
// Name a concrete benefit it brought to your Todo mini-app design.
    //State Hoisting is the architectural pattern of shifting state from a child composable up to its parent component.
    //In the Todo mini-app, state hoisting allowed the TodoList composable to focus only on displaying items and handling events. This made the composable reusable because different screens or data sources could use the same TodoList component.
//c. Why do Composables need to be "idempotent" (produce the same UI for the same inputs)? What breaks if they aren't?
    //Composables must be idempotent so that the same inputs always produce the same UI output. This allows Jetpack Compose to safely recompose the UI whenever state changes occur.
