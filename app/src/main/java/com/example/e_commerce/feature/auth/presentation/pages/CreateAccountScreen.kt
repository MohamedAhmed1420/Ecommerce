package com.example.e_commerce.feature.auth.presentation.pages

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.e_commerce.core.ui.theme.mainColor
import com.example.e_commerce.feature.auth.presentation.manager.AuthViewModels

@Composable
fun CreateAccountScreen(
    onBackToLogin: () -> Unit = {},
    onRegisterSuccess: () -> Unit = {},
    viewModel: AuthViewModels = viewModel(),
) {
    var name by rememberSaveable { mutableStateOf("") }
    var email by rememberSaveable { mutableStateOf("") }
    var phone by rememberSaveable { mutableStateOf("") }
    var password by rememberSaveable { mutableStateOf("") }
    var confirmPassword by rememberSaveable { mutableStateOf("") }
    val state by viewModel.uiState.collectAsStateWithLifecycle()

    LaunchedEffect(Unit) {
        viewModel.clearResult()
    }
    LaunchedEffect(state.isSuccess) {
        if (state.isSuccess) onRegisterSuccess()
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(mainColor)
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 20.dp, vertical = 24.dp),
    ) {
        Text(
            text = "Create Account",
            color = Color.White,
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold,
        )
        Text(
            text = "Enter your details to create your Route account",
            color = Color.White.copy(alpha = 0.8f),
            fontSize = 13.sp,
            modifier = Modifier.padding(top = 4.dp, bottom = 20.dp),
        )

        AuthFieldLabel("Full name")
        AuthTextField(name, { name = it }, "Enter your name")

        Spacer(Modifier.height(12.dp))
        AuthFieldLabel("Email")
        AuthTextField(email, { email = it }, "Enter your email", KeyboardType.Email)

        Spacer(Modifier.height(12.dp))
        AuthFieldLabel("Phone")
        AuthTextField(phone, { phone = it }, "Enter your phone", KeyboardType.Phone)

        Spacer(Modifier.height(12.dp))
        AuthFieldLabel("Password")
        AuthTextField(password, { password = it }, "Create a password", KeyboardType.Password, true)

        Spacer(Modifier.height(12.dp))
        AuthFieldLabel("Confirm password")
        AuthTextField(
            confirmPassword,
            { confirmPassword = it },
            "Confirm your password",
            KeyboardType.Password,
            true,
        )

        state.errorMessage?.let { error ->
            Text(
                text = error,
                color = Color(0xFFFFD4D4),
                fontSize = 13.sp,
                modifier = Modifier.padding(top = 12.dp),
            )
        }

        Button(
            onClick = {
                viewModel.register(name, email, phone, password, confirmPassword)
            },
            enabled = !state.isLoading,
            modifier = Modifier
                .fillMaxWidth()
                .height(50.dp)
                .padding(top = 8.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color.White,
                contentColor = mainColor,
            ),
        ) {
            if (state.isLoading) {
                CircularProgressIndicator(
                    modifier = Modifier.height(22.dp),
                    color = mainColor,
                    strokeWidth = 2.dp,
                )
            } else {
                Text("Create Account", fontWeight = FontWeight.Bold)
            }
        }

        TextButton(onClick = onBackToLogin, modifier = Modifier.fillMaxWidth()) {
            Text("Already have an account? Login", color = Color.White)
        }
    }
}
