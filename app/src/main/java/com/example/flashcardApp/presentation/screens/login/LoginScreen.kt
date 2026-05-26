package com.example.flashcardApp.presentation.screens.login

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.flashcardApp.R
import com.example.flashcardApp.data.Response
import com.example.flashcardApp.data.user.UserRole
import com.example.flashcardApp.presentation.components.ButtonType
import com.example.flashcardApp.presentation.components.CustomButton
import com.example.flashcardApp.presentation.components.ProgressBar
import com.example.flashcardApp.presentation.components.SmallSpacer
import com.example.flashcardApp.presentation.components.CustomTextField
import com.example.flashcardApp.presentation.components.HeavySpacer

@Composable
fun LoginScreen(modifier: Modifier = Modifier,
                vm: LoginViewModel = hiltViewModel(),
                updateRoleForUser: (UserRole) -> Unit,
                navigateToSignUpScreen: () -> Unit,
                navigateToHomeScreen: () -> Unit,
) {
    val snackbarHostState = remember { SnackbarHostState() }
    val loginScreenDescription = stringResource(R.string.login_screen)

    LaunchedEffect(Unit) {
        vm.uiEvents.collect { message ->
            snackbarHostState.showSnackbar(message)
        }
    }

    val response = vm.signInResponse

    if (response is Response.Success) {
        LaunchedEffect(response) {
            if (vm.isEmailVerified) {
                updateRoleForUser(vm.userRole)
                navigateToHomeScreen()
            } else {
                snackbarHostState.showSnackbar("Email not verified")
            }
        }
    }

    if (response is Response.Failure){
        LaunchedEffect(response) {
            snackbarHostState.showSnackbar(response.e.message ?: "An unexpected error occurred")
        }
    }

    Scaffold(
        modifier = modifier.semantics { contentDescription = loginScreenDescription },
        snackbarHost = { SnackbarHost(hostState = snackbarHostState) }
    ) { padding ->
        val keyboard = LocalSoftwareKeyboardController.current

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding),
            horizontalAlignment = Alignment.CenterHorizontally,
        )
        {
            Column(
                modifier = Modifier
                    .widthIn(max=600.dp)
                    .fillMaxSize()
                    .padding(padding)
                    .padding(horizontal = 24.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
            ) {
                Text(
                    text = "Welcome",
                    fontSize = 36.sp,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onBackground,
                )

                HeavySpacer()

                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    shadowElevation = 10.dp,
                    color = MaterialTheme.colorScheme.surface,
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(MaterialTheme.colorScheme.surface)
                            .padding(16.dp),
                        verticalArrangement = Arrangement.Center,
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        CustomTextField(
                            hintText = stringResource(R.string.email),
                            text = vm.loginUiState.email,
                            onValueChange = { vm.onChange(email = it) },
                            errorMessage = stringResource(R.string.email_error_message),
                            errorPresent = vm.loginUiState.emailIsInvalid()
                        )
                        SmallSpacer()
                        CustomTextField(
                            hintText = stringResource(R.string.password),
                            text = vm.loginUiState.password,
                            isPasswordField = true,
                            onValueChange = { vm.onChange(password = it) },
                            errorMessage = stringResource(R.string.password_error_message),
                            errorPresent = vm.loginUiState.passwordIsInvalid()
                        )

                        SmallSpacer()
                        CustomButton(
                            stringResource(R.string.submit_button),
                            clickButton = {
                                keyboard?.hide()
                                vm.signInWithEmailAndPassword()
                            },
                            enabled = vm.loginUiState.isValid(),
                            buttonType = ButtonType.PRIMARY,
                            modifier = Modifier.fillMaxWidth()
                        )

                        SmallSpacer()
                        CustomButton(
                            stringResource(R.string.forgot_password),
                            clickButton = { vm.forgotPassword() },
                            enabled = !vm.loginUiState.emailIsInvalid(),
                            buttonType = ButtonType.SECONDARY,
                            modifier = Modifier.fillMaxWidth()
                        )

                        SmallSpacer()
                        CustomButton(
                            stringResource(R.string.sign_up_button),
                            clickButton = { navigateToSignUpScreen() },
                            buttonType = ButtonType.SECONDARY,
                            modifier = Modifier.fillMaxWidth()
                        )
                    }
                }
                HeavySpacer()


            }
        }
        }


    if (response is Response.Loading) {
        ProgressBar()
    }
}
