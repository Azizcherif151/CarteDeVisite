import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Call
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Share
import com.example.cartedevisite.R

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            Surface(
                color = MaterialTheme.colorScheme.background
            ) {
                CarteDeVisite()
            }
        }
    }
}

@Composable
fun CarteDeVisite() {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                // Définir l'arrière-plan
                brush = Brush.Companion.linearGradient(
                    colors = listOf(Color.Transparent, Color.Black.copy(alpha = 0.3f))
                )
            )
    ) {
        // Ajouter l'image en arrière-plan
        Image(
            painter = painterResource(id = R.drawable.androo),
            contentDescription = null,
            modifier = Modifier.fillMaxSize(),
            contentScale = androidx.compose.ui.layout.ContentScale.Crop
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(20.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            // Partie haute : Logo, Nom et Titre
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Image(
                    painter = painterResource(id = R.drawable.ic_launcher_foreground),
                    contentDescription = "Logo Android",
                    modifier = Modifier
                        .size(100.dp)

                )
                Text(
                    text = "Cherif Hamed Aziz",
                    fontSize = 40.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )
                Text(
                    text = "Développeur Android",
                    fontSize = 25.sp,
                    color = Color.Yellow
                )
            }

            // Partie basse : Contacts
            Column {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.Call, contentDescription = "Téléphone", tint = Color.White)
                    Spacer(Modifier.width(8.dp))
                    Text(
                        text = "+225 07 47 73 14 24",
                        fontSize = 20.sp,
                        color = Color.White
                    )
                }
                Spacer(Modifier.height(8.dp))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.Email, contentDescription = "Email", tint = Color.White)
                    Spacer(Modifier.width(8.dp))
                    Text(
                        text = "azizcherif151@gmail.com",
                        fontSize = 20.sp,
                        color = Color.White
                    )
                }
                Spacer(Modifier.height(8.dp))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.Share, contentDescription = "Réseaux sociaux", tint = Color.White)
                    Spacer(Modifier.width(8.dp))
                    Text(
                        text = "@aziz_dev",
                        fontSize = 20.sp,
                        color = Color.White
                    )
                }
            }
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun CarteDeVisitePreview() {
    CarteDeVisite()
}