package com.example.aquaguard.ui.auth

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.aquaguard.ui.components.AnimatedBackground
import com.example.aquaguard.ui.components.GlassButton
import com.example.aquaguard.ui.components.GlassCard
import com.example.aquaguard.ui.components.GlassTextField
import com.example.aquaguard.ui.components.CustomIcons
import com.example.aquaguard.viewmodel.AuthViewModel
import com.example.aquaguard.viewmodel.AuthState
import androidx.compose.material3.CircularProgressIndicator

@Composable
fun SignupScreen(
    viewModel: AuthViewModel,
    onNavigateToDashboard: () -> Unit,
    onNavigateToLogin: () -> Unit,
    modifier: Modifier = Modifier
) {
    var name by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var phone by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var confirmPassword by remember { mutableStateOf("") }

    val authState by viewModel.authState.collectAsState()

    // Client-side validation state
    var validationError by remember { mutableStateOf<String?>(null) }

    LaunchedEffect(authState) {
        if (authState is AuthState.Authenticated) {
            onNavigateToDashboard()
        }
    }

    fun validateAndRegister() {
        validationError = when {
            name.trim().isEmpty() -> "Full Name is required."
            email.trim().isEmpty() || !email.contains("@") -> "Enter a valid Email Address."
            phone.trim().isEmpty() -> "Phone Number is required."
            password.length < 6 -> "Password must be at least 6 characters."
            password != confirmPassword -> "Passwords do not match."
            else -> null
        }

        if (validationError == null) {
            viewModel.signUp(name, email, password)
        }
    }

    AnimatedBackground(modifier = modifier) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
            contentAlignment = Alignment.Center
        ) {
            GlassCard(
                modifier = Modifier
                    .fillMaxWidth()
                    .wrapContentHeight()
            ) {
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = "Create Account",
                        color = Color.White,
                        fontSize = 28.sp,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(bottom = 8.dp)
                    )

                    Text(
                        text = "Get started with your smart wellness tracker",
                        color = Color.White.copy(alpha = 0.8f),
                        fontSize = 14.sp,
                        modifier = Modifier.padding(bottom = 20.dp)
                    )

                    // Validation or Auth error display
                    val displayError = validationError ?: (authState as? AuthState.Error)?.message
                    displayError?.let { error ->
                        Text(
                            text = error,
                            color = Color(0xFFFF5252),
                            fontSize = 13.sp,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(bottom = 12.dp)
                        )
                    }

                    GlassTextField(
                        value = name,
                        onValueChange = { 
                            name = it
                            validationError = null 
                            if (authState is AuthState.Error) viewModel.clearError()
                        },
                        placeholder = "Full Name",
                        leadingIcon = { CustomIcons.Profile(tint = Color.White.copy(alpha = 0.65f)) },
                        modifier = Modifier.padding(bottom = 12.dp)
                    )

                    GlassTextField(
                        value = email,
                        onValueChange = { 
                            email = it
                            validationError = null 
                            if (authState is AuthState.Error) viewModel.clearError()
                        },
                        placeholder = "Email Address",
                        leadingIcon = { CustomIcons.Email(tint = Color.White.copy(alpha = 0.65f)) },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
                        modifier = Modifier.padding(bottom = 12.dp)
                    )

                    GlassTextField(
                        value = phone,
                        onValueChange = { 
                            phone = it
                            validationError = null 
                        },
                        placeholder = "Phone Number",
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
                        modifier = Modifier.padding(bottom = 12.dp)
                    )

                    GlassTextField(
                        value = password,
                        onValueChange = { 
                            password = it
                            validationError = null 
                            if (authState is AuthState.Error) viewModel.clearError()
                        },
                        placeholder = "Password (min 6 chars)",
                        leadingIcon = { CustomIcons.Lock(tint = Color.White.copy(alpha = 0.65f)) },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
                        modifier = Modifier.padding(bottom = 12.dp)
                    )

                    GlassTextField(
                        value = confirmPassword,
                        onValueChange = { 
                            confirmPassword = it
                            validationError = null 
                        },
                        placeholder = "Confirm Password",
                        leadingIcon = { CustomIcons.Lock(tint = Color.White.copy(alpha = 0.65f)) },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
                        modifier = Modifier.padding(bottom = 20.dp)
                    )

                    if (authState is AuthState.Loading) {
                        CircularProgressIndicator(color = Color.White, modifier = Modifier.padding(bottom = 16.dp))
                    } else {
                        GlassButton(
                            text = "Register Now",
                            onClick = { validateAndRegister() },
                            modifier = Modifier.fillMaxWidth()
                        )
                    }

                    Spacer(modifier = Modifier.height(16.dp))

                    Row(
                        horizontalArrangement = Arrangement.Center,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "Already have an account? ",
                            color = Color.White.copy(alpha = 0.7f),
                            fontSize = 13.sp
                        )
                        Text(
                            text = "Sign In",
                            color = Color.Cyan.copy(alpha = 0.9f),
                            fontSize = 13.sp,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.clickable { onNavigateToLogin() }
                        )
                    }
                }
            }
        }
    }
}
