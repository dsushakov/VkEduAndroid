package com.example.vkeduandroid.presentation.main

import android.content.Context
import android.content.Intent
import androidx.compose.runtime.mutableStateOf
import androidx.core.net.toUri
import androidx.lifecycle.ViewModel
import com.example.vkeduandroid.presentation.SecondActivity
import dagger.hilt.android.lifecycle.HiltViewModel
import java.util.regex.Pattern
import javax.inject.Inject

@HiltViewModel
class MainViewModel @Inject constructor() : ViewModel() {

    private val _userInput = mutableStateOf("")
    val userInput: String get() = _userInput.value

    fun updateMessage(newMessage: String) {
        _userInput.value = newMessage
    }

    fun navigateToSecondActivity(context: Context) {
        val intent = Intent(context, SecondActivity::class.java).apply {
            putExtra("message", userInput)
        }
        context.startActivity(intent)
    }

    fun handlePhoneAction(context: Context): Boolean {
        val isValidTel = Pattern.matches("^((8|\\+7)[\\- ]?)?(\\(?\\d{3}\\)?[\\- ]?)?[\\d\\- ]{7,10}\$", userInput)

        if (!isValidTel) return false

        val intent = Intent(Intent.ACTION_DIAL).apply {
            data = "tel:${userInput}".toUri()
        }

        if (intent.resolveActivity(context.packageManager) != null) {
            context.startActivity(intent)
        }

        return true
    }

    fun shareText(context: Context) {
        val sendIntent = Intent(Intent.ACTION_SEND).apply {
            putExtra(Intent.EXTRA_TEXT, userInput)
            type = "text/plain"
        }
        val shareIntent = Intent.createChooser(sendIntent, null)

        if (shareIntent.resolveActivity(context.packageManager) != null) {
            context.startActivity(shareIntent)
        }
    }
}