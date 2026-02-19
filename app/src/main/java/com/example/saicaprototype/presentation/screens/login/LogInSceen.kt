package com.example.saicaprototype.presentation.screens.login

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.PointerEventPass
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.LineHeightStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.saicaprototype.R
import com.example.saicaprototype.presentation.viewmodel.LogInViewModel


@Composable
fun LoginScreen(
    viewModel: LogInViewModel = viewModel(),
    navigateToDetail: () -> Unit
) {
    val email by viewModel.email.collectAsState()
    val password by viewModel.password.collectAsState()
    val isLoginEnabled by viewModel.isLoginEnabled.collectAsState()
    //Primero ponemos un box que ocupe toda la pantalla para trabajar dentro de este box
    Box(
        Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Login(
            Modifier.align(Alignment.Center),
            email = email,
            onEmailChange = viewModel::onEmailChanged,
            password = password,
            onPasswordChange = viewModel::onPasswordChanged,
            isLoginEnabled = isLoginEnabled,
            navigateToDetail = navigateToDetail
        )
    }
}

@Composable
fun Login(modifier: Modifier,
          email: String,
          onEmailChange: (String) -> Unit,
          password: String,
          onPasswordChange: (String) -> Unit,
          isLoginEnabled: Boolean,
          navigateToDetail: () -> Unit
){
    Column(modifier = modifier) {
        //IMPORTANTE que le pasamos el modifier con M, que es el el modifier de columna y no de box. Box -> Column -> etc
        //El modifier de box afecta a donde se situa columna pero no puede afectar a lo objetos que columna tiene
        HeaderImage(Modifier.align(Alignment.CenterHorizontally))
        Spacer(modifier = Modifier.padding(16.dp))
        EmailField(
            email = email,
            onEmailChange = onEmailChange
        )
        Spacer(modifier = Modifier.padding(4.dp))
        PasswordField(password, onPasswordChange)
        Spacer(modifier = Modifier.padding(4.dp))
        ForgotPassword(Modifier.align(Alignment.End))
        Spacer(modifier = Modifier.padding(16.dp))
        LoginButton(isLoginEnabled, navigateToDetail)

    }
}

@Composable
fun LoginButton(
    isLoginEnabled: Boolean,
    navigateToDetail: () -> Unit
) {
    Button(
        onClick = navigateToDetail,
        enabled = isLoginEnabled,
        modifier = Modifier
            .fillMaxWidth()
            .height(48.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = Color(0xFFFF4303),
            disabledContainerColor = Color(0xFFF78058),
            contentColor = Color.White,
            disabledContentColor = Color.White
        )
    ) {
        Text(text = "Iniciar Sesion")
    }
}

@Composable
fun ForgotPassword(modifier: Modifier) {
    Text(
        text = "Olvidaste la contraseña)",
        modifier = modifier.clickable {}, //Para ir a la futura pantalla
        fontSize = 12.sp,
        fontWeight = FontWeight.Bold, //Negrita
        color = Color(0xFFFB9600)
    )
}

@Composable
fun PasswordField(
    password: String,
    onPasswordChange: (String) -> Unit
) {
    TextField(
        value = password, onValueChange = onPasswordChange,
        modifier = Modifier.fillMaxWidth(),
        placeholder = { Text(text = "Password") },
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
        singleLine = true,
        maxLines = 1,
        colors = TextFieldDefaults.colors(
            focusedTextColor = Color(0xFF636262),
            unfocusedTextColor = Color(0xFF636262),
            focusedContainerColor = Color(0xFFDEDDDD),
            unfocusedContainerColor = Color(0xFFDEDDDD),
            focusedIndicatorColor = Color.Transparent,
            unfocusedIndicatorColor = Color.Transparent
        )
    )
}

@Composable
fun EmailField(
    email: String,
    onEmailChange: (String) -> Unit
) {
    TextField(
        value = email, onValueChange = onEmailChange,
        modifier = Modifier.fillMaxWidth(),
        placeholder = { Text(text = "Email") },
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
        singleLine = true,
        maxLines = 1,
        colors = TextFieldDefaults.colors(
            focusedTextColor = Color(0xFF636262),
            unfocusedTextColor = Color(0xFF636262),
            focusedContainerColor = Color(0xFFDEDDDD),
            unfocusedContainerColor = Color(0xFFDEDDDD),
            focusedIndicatorColor = Color.Transparent,
            unfocusedIndicatorColor = Color.Transparent
        )
    )
}

@Composable
fun HeaderImage(modifier: Modifier) {
    Image(
        painter = painterResource(id = R.drawable.saica_header),
        contentDescription = "Header",
        modifier = modifier
    )
}