package com.example.conceptoscompose

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.conceptoscompose.ui.theme.ConceptosComposeTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ConceptosComposeTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    ComposeArticleScreen()
                }
            }
        }
    }
}

@Composable
fun ComposeArticleScreen() {
    ArticleCard(
        title     = stringResource(R.string.title_jetpack_compose_tutorial),
        shortDesc = stringResource(R.string.compose_short_desc),
        longDesc  = stringResource(R.string.compose_long_desc)
    )
}

@Composable
fun ArticleCard(
    title: String,
    shortDesc: String,
    longDesc: String,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier) {

        // ── Banner superior (reemplaza la imagen) ──────────────────────────
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(200.dp)
                .background(
                    brush = Brush.horizontalGradient(
                        colors = listOf(
                            Color(0xFF4FC3F7),   // azul claro
                            Color(0xFF0288D1)    // azul medio
                        )
                    )
                ),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text      = "Jetpack Compose",
                fontSize  = 28.sp,
                fontWeight = FontWeight.Bold,
                color     = Color.White
            )
        }

        // ── Título ─────────────────────────────────────────────────────────
        Text(
            text       = title,
            fontWeight = FontWeight.Bold,
            fontSize   = 24.sp,
            modifier   = Modifier.padding(16.dp)
        )

        // ── Descripción corta ──────────────────────────────────────────────
        Text(
            text      = shortDesc,
            textAlign = TextAlign.Justify,
            modifier  = Modifier.padding(start = 16.dp, end = 16.dp)
        )

        // ── Descripción larga ──────────────────────────────────────────────
        Text(
            text      = longDesc,
            textAlign = TextAlign.Justify,
            modifier  = Modifier.padding(16.dp)
        )
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun ComposeArticlePreview() {
    ConceptosComposeTheme {
        ComposeArticleScreen()
    }
}