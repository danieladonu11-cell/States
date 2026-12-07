package com.cursokotlin.blue_app.ui.screen.register


import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.ButtonDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import com.cursokotlin.blue_app.ui.components.Input
import com.cursokotlin.blue_app.ui.components.Label
import com.cursokotlin.blue_app.ui.components.PrimaryButton
/*import com.cursokotlin.blue_app.ui.validation.AuthValidator
import com.cursokotlin.blue_app.ui.validation.ValidationResult*/

@Composable
fun RegisterScreen(
    onOpenMainClicked: () -> Unit,
    onOpenLoginClicked: () -> Unit,
    modifier: Modifier = Modifier
) {
    // Estados de los campos
    val nameState = remember { mutableStateOf("") }
    val emailState = remember { mutableStateOf("") }
    val passwordState = remember { mutableStateOf("") }
    val confirmPasswordState = remember { mutableStateOf("") }

    // Estados de validación
    val nameError = remember { mutableStateOf<String?>(null) }
    val emailError = remember { mutableStateOf<String?>(null) }
    val passwordError = remember { mutableStateOf<String?>(null) }
    val confirmPasswordError = remember { mutableStateOf<String?>(null) }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(Color.White)
            .systemBarsPadding()
            .verticalScroll(rememberScrollState()),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Top
    ) {

        Label(
            title = "Create your account",
            subtitle = "Join us today!"
        )

        Spacer(modifier = Modifier.height(24.dp))

        Input(
            value = nameState.value,
            onValueChange = {
                nameState.value = it
                nameError.value = null
            },
            label = "Name",
            isError = nameError.value != null,
            errorMessage = nameError.value
        )

        Spacer(modifier = Modifier.height(16.dp))

        Input(
            value = emailState.value,
            onValueChange = {
                emailState.value = it
                emailError.value = null
            },
            label = "Email",
            isError = emailError.value != null,
            errorMessage = emailError.value
        )

        Spacer(modifier = Modifier.height(16.dp))

        Input(
            value = passwordState.value,
            onValueChange = {
                passwordState.value = it
                passwordError.value = null
            },
            label = "Password",
            isError = passwordError.value != null,
            errorMessage = passwordError.value,
            visualTransformation = PasswordVisualTransformation()
        )

        Spacer(modifier = Modifier.height(16.dp))

        Input(
            value = confirmPasswordState.value,
            onValueChange = {
                confirmPasswordState.value = it
                confirmPasswordError.value = null
            },
            label = "Confirm Password",
            isError = confirmPasswordError.value != null,
            errorMessage = confirmPasswordError.value,
            visualTransformation = PasswordVisualTransformation()
        )

        Spacer(modifier = Modifier.height(24.dp))

        PrimaryButton(
            onClick = {
                // Acción del botón
            },
            text = "Sign up",
            isNavigationArrowVisible = true,
            modifier = Modifier
                .padding(horizontal = 24.dp)
                .fillMaxWidth()
                .height(48.dp),
            colors = ButtonDefaults.buttonColors(
                contentColor = Color.White,
                containerColor = Color.DarkGray
            ),
            cornerRadius = 8.dp
        )

        Spacer(modifier = Modifier.height(24.dp))
    }
}
