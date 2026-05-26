package com.example.flashcardApp.presentation.screens.signup

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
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
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.flashcardApp.R
import com.example.flashcardApp.data.Response
import com.example.flashcardApp.presentation.components.CustomButton
import com.example.flashcardApp.presentation.components.ProgressBar
import com.example.flashcardApp.presentation.components.SmallSpacer
import com.example.flashcardApp.presentation.components.CustomTextField
import com.example.flashcardApp.presentation.components.HeavySpacer

@Composable
fun SignUpScreen(modifier: Modifier = Modifier,
                 vm: SignUpViewModel = hiltViewModel(),
                 navigateBack: () -> Unit
) {
    val snackbarHostState = remember { SnackbarHostState() }
    val keyboard = LocalSoftwareKeyboardController.current
    val signUpScreenDescription = stringResource(R.string.sign_up_screen)

    LaunchedEffect(Unit) {
        vm.uiEvents.collect { message ->
            snackbarHostState.showSnackbar(message)
        }
    }

    val response = vm.signUpResponse

    Scaffold(
        modifier = modifier.semantics { contentDescription = signUpScreenDescription },
        snackbarHost = {
            SnackbarHost(hostState = snackbarHostState) },
        content = { padding ->
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Column(
                    modifier = Modifier
                        .widthIn(max=600.dp)
                        .fillMaxSize()
                        .padding(padding)
                        .padding(horizontal = 24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                ) {
                    Text(
                        text = "Sign Up",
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
                                hintText = stringResource(R.string.first_name_hint),
                                text = vm.signUpUiState.firstName,
                                onValueChange = { vm.onChange(firstName = it) },
                                errorMessage = stringResource(R.string.first_name_error_message),
                                errorPresent = vm.signUpUiState.firstNameIsInvalid()
                            )

                            SmallSpacer()
                            CustomTextField(
                                hintText = stringResource(R.string.surname_hint),
                                text = vm.signUpUiState.surname,
                                isPasswordField = false,
                                onValueChange = { vm.onChange(surname = it) },
                                errorMessage = stringResource(R.string.surname_error_message),
                                errorPresent = vm.signUpUiState.surnameIsInvalid()
                            )

                            SmallSpacer()
                            CustomTextField(
                                hintText = stringResource(R.string.email),
                                text = vm.signUpUiState.email,
                                isPasswordField = false,
                                onValueChange = { vm.onChange(email = it) },
                                errorMessage = stringResource(R.string.email_error_message),
                                errorPresent = vm.signUpUiState.emailIsInvalid()
                            )

                            SmallSpacer()
                            CustomTextField(
                                hintText = stringResource(R.string.password),
                                text = vm.signUpUiState.password,
                                isPasswordField = true,
                                onValueChange = { vm.onChange(password = it) },
                                errorMessage = stringResource(R.string.password_error_message),
                                errorPresent = vm.signUpUiState.passwordIsInvalid()
                            )

                            SmallSpacer()
                            CustomButton(
                                stringResource(R.string.submit_button),
                                clickButton = {
                                    keyboard?.hide()
                                    vm.signUpWithEmailAndPassword()
                                },
                                enabled = vm.signUpUiState.isValid() && response !is Response.Loading //better version
                            )
                            Row {
                                CustomButton(stringResource(R.string.back_button),
                                    clickButton = { navigateBack() }
                                )
                            }
                        }

                    }
                    HeavySpacer()
                    }
                }
        }
    )

    if (response is Response.Loading) {
        ProgressBar()
    }
}
