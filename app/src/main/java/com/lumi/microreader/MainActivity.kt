package com.lumi.microreader

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import com.lumi.microreader.ui.screens.ReaderScreen
import com.lumi.microreader.ui.theme.MicroReaderTheme
import com.lumi.microreader.ui.viewmodel.ReaderViewModel

class MainActivity : ComponentActivity() {
    private val viewModel: ReaderViewModel by viewModels { ReaderViewModel.factory(this) }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MicroReaderTheme {
                ReaderScreen(viewModel = viewModel)
            }
        }
    }
}
