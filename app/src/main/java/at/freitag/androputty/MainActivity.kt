package at.freitag.androputty

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                AppShell()
            }
        }
    }
}

@Composable
fun AppShell() {
    val wcSelftest = PuTTYBridge.wcMatch("*.txt", "test.txt")
    val utilsSelftest = PuTTYBridge.utilsSelftest()
    Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
        Text(
            text = "androPutTTY\nPuTTY core: " + PuTTYBridge.coreVersion() +
                "\nUpstream wildcard selftest: " + (if (wcSelftest) "passed" else "FAILED") +
                "\nUpstream utils selftest: " + (if (utilsSelftest) "passed" else "FAILED"),
            modifier = Modifier.padding(innerPadding)
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun AppShellPreview() {
    MaterialTheme {
        AppShell()
    }
}
