package id.uii.pab.kantinkampus.ui

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import id.uii.pab.kantinkampus.model.Menu
import java.text.NumberFormat
import java.util.Locale
import androidx.compose.material3.Button

/**
 * Layar daftar menu.
 *
 * @param menus daftar menu yang ditampilkan
 * @param isLoading true selama data sedang dimuat
 * @param onMenuClick dipanggil dengan id menu saat sebuah baris ditekan
 */
//@Composable
//fun MenuListScreen(
//    menus: List<Menu>,
//    isLoading: Boolean,
//    onMenuClick: (Int) -> Unit
//) {
//    // TODO T1: Buat Column (fillMaxSize, padding 16.dp) berisi:
//    //  - Text("Daftar Menu") dengan gaya MaterialTheme.typography.headlineSmall
//    //  - LazyColumn yang menampilkan setiap menu:
//    //      * nama menu (fontWeight = FontWeight.Bold)
//    //      * harga di bawahnya: formatRupiah(menu.price), gaya bodySmall
//    //      * baris dapat ditekan: Modifier.clickable { onMenuClick(menu.id) }
//    //      * HorizontalDivider() di bawah setiap baris
//    // TODO T2: Jika isLoading bernilai true, tampilkan CircularProgressIndicator()
//    //  di tengah layar sebagai pengganti LazyColumn.
//    //  Gunakan Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center).
//    Text(
//        text = "Daftar Menu",
//        style = MaterialTheme.typography.headlineSmall
//    )
//    Spacer(modifier = Modifier.height(16.dp))
//
//    // TODO T2: Jika isLoading == true, tampilkan Loading Indicator di tengah layar.
//    if (isLoading) {
//        Box(
//            modifier = Modifier.fillMaxSize(),
//            contentAlignment = Alignment.Center
//        ) {
//            CircularProgressIndicator()
//        }
//    } else {
//        // TODO T1: Tampilkan LazyColumn daftar menu
//        LazyColumn(
//            modifier = Modifier.fillMaxSize()
//        ) {
//            items(menus) { menu ->
//                Column(
//                    modifier = Modifier
//                        .fillMaxWidth()
//                        .clickable { onMenuClick(menu.id) }
//                        .padding(vertical = 8.dp)
//                ) {
//                    Text(
//                        text = menu.name,
//                        fontWeight = FontWeight.Bold
//                    )
//                    Text(
//                        text = formatRupiah(menu.price),
//                        style = MaterialTheme.typography.bodySmall
//                    )
//                }
//                HorizontalDivider()
//            }
//        }
//    }
//}
@Composable
fun MenuListScreen(
    menus: List<Menu>,
    isLoading: Boolean,
    onMenuClick: (Int) -> Unit,
    onRefresh: () -> Unit = {}
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .statusBarsPadding()
            .padding(16.dp)
    ) {
        Text(
            text = "Daftar Menu",
            style = MaterialTheme.typography.headlineSmall
        )

        Spacer(modifier = Modifier.height(8.dp))

        Button(onClick = onRefresh) {
            Text("Muat Ulang")
        }
        Spacer(modifier = Modifier.height(16.dp))

        if (isLoading) {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator()
            }
        } else {
            LazyColumn(
                modifier = Modifier.fillMaxSize()
            ) {
                items(menus) { menu ->
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { onMenuClick(menu.id) }
                            .padding(vertical = 8.dp)
                    ) {
                        Text(
                            text = menu.name,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = formatRupiah(menu.price),
                            style = MaterialTheme.typography.bodySmall
                        )
                    }
                    HorizontalDivider()
                }
            }
        }
    }
}

// Sudah jadi, jangan diubah. Contoh: formatRupiah(15000) menghasilkan "Rp15.000".
fun formatRupiah(price: Int): String =
    "Rp" + NumberFormat.getNumberInstance(Locale.forLanguageTag("id-ID")).format(price)
