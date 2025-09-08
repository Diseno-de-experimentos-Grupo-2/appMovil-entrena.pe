package upc.edu.pe.applogin

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import upc.edu.pe.applogin.ui.theme.AppLoginTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            AppLoginTheme {
                val navController = rememberNavController()

                NavHost(
                    navController = navController,
                    startDestination = "login"
                ) {
                    composable("login") { LoginScreen(navController) }
                    composable("register") { RegisterScreen(navController) }
                    composable("forgot") { ForgotPasswordScreen(navController) }
                }
            }
        }
    }
}

@Composable
fun CustomTextField(
    placeholder: String,
    value: String,
    onValueChange: (String) -> Unit
) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        placeholder = { Text(placeholder, color = Color(0xFF6B9080)) },
        shape = RoundedCornerShape(12.dp),
        modifier = Modifier
            .fillMaxWidth()
            .background(Color(0xFFF0F8F5), shape = RoundedCornerShape(12.dp))
    )
}

@Composable
fun LoginScreen(navController: androidx.navigation.NavController) {
    var name by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
    ) {

        Image(
            painter = painterResource(R.drawable.login_image),
            contentDescription = null,
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .fillMaxWidth(),
            contentScale = ContentScale.Crop
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text("Entrena.pe", fontSize = 22.sp, fontWeight = FontWeight.Bold)
            Spacer(modifier = Modifier.height(24.dp))

            Row {
                Text(
                    "Iniciar Sesión",
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(end = 16.dp)
                )
                Text(
                    "Registrarse",
                    color = Color(0xFF6B9080),
                    modifier = Modifier.clickable { navController.navigate("register") }
                )
            }
            Spacer(modifier = Modifier.height(24.dp))

            CustomTextField("Nombre", name) { name = it }
            Spacer(modifier = Modifier.height(12.dp))
            CustomTextField("Contraseña", password) { password = it }
            Spacer(modifier = Modifier.height(24.dp))

            Button(
                onClick = { },
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF34E27A)),
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Iniciar Sesión", fontWeight = FontWeight.Bold, color = Color.Black)
            }

            Spacer(modifier = Modifier.height(16.dp))
            Text(
                "¿Olvidaste tu contraseña?",
                color = Color(0xFF6B9080),
                modifier = Modifier.clickable { navController.navigate("forgot") }
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                "¿No tienes cuenta? Regístrate",
                color = Color(0xFF6B9080),
                modifier = Modifier.clickable { navController.navigate("register") }
            )
        }
    }
}

@Composable
fun RegisterScreen(navController: androidx.navigation.NavController) {
    var name by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var userType by remember { mutableStateOf("") }

    Box(modifier = Modifier.fillMaxSize()) {
        Image(
            painter = painterResource(R.drawable.register_image),
            contentDescription = null,
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .fillMaxWidth(),
            contentScale = ContentScale.Crop
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text("Entrena.pe", fontSize = 22.sp, fontWeight = FontWeight.Bold)
            Spacer(modifier = Modifier.height(24.dp))

            Row {
                Text(
                    "Iniciar Sesión",
                    color = Color(0xFF6B9080),
                    modifier = Modifier
                        .padding(end = 16.dp)
                        .clickable { navController.navigate("login") }
                )
                Text("Registrarse", fontWeight = FontWeight.Bold)
            }
            Spacer(modifier = Modifier.height(24.dp))

            CustomTextField("Nombre", name) { name = it }
            Spacer(modifier = Modifier.height(12.dp))
            CustomTextField("Correo electrónico", email) { email = it }
            Spacer(modifier = Modifier.height(12.dp))
            CustomTextField("Contraseña", password) { password = it }
            Spacer(modifier = Modifier.height(12.dp))
            CustomTextField("Tipo de usuario", userType) { userType = it }
            Spacer(modifier = Modifier.height(24.dp))

            Button(
                onClick = { },
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF34E27A)),
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Registrarse", fontWeight = FontWeight.Bold, color = Color.Black)
            }

            Spacer(modifier = Modifier.height(16.dp))
            Text(
                "¿Ya tienes una cuenta? Inicia Sesión",
                color = Color(0xFF6B9080),
                modifier = Modifier.clickable { navController.navigate("login") }
            )
        }
    }
}


@Composable
fun ForgotPasswordScreen(navController: androidx.navigation.NavController) {
    var email by remember { mutableStateOf("") }

    Box(modifier = Modifier.fillMaxSize()) {
        Image(
            painter = painterResource(R.drawable.forgot_pass_image),
            contentDescription = null,
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .fillMaxWidth(),
            contentScale = ContentScale.Crop
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                "<-",
                modifier = Modifier
                    .align(Alignment.Start)
                    .clickable { navController.popBackStack() }
            )
            Spacer(modifier = Modifier.height(16.dp))
            Text("Olvidaste la contraseña?", fontSize = 22.sp, fontWeight = FontWeight.Bold)
            Spacer(modifier = Modifier.height(8.dp))
            Text("Ingresa tu correo", fontSize = 16.sp, modifier = Modifier.align(Alignment.Start))
            Spacer(modifier = Modifier.height(16.dp))

            CustomTextField("Email", email) { email = it }
            Spacer(modifier = Modifier.height(24.dp))

            Button(
                onClick = { },
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF34E27A)),
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Enviar", fontWeight = FontWeight.Bold, color = Color.Black)
            }
        }
    }
}

