package id.uii.pab.kantinkampus

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import id.uii.pab.kantinkampus.ui.MenuDetailScreen
import id.uii.pab.kantinkampus.ui.MenuListScreen
import id.uii.pab.kantinkampus.ui.MenuViewModel
import id.uii.pab.kantinkampus.ui.theme.AppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            AppTheme {
                KantinApp()
            }
        }
    }
}

@Composable
fun KantinApp() {
    val navController = rememberNavController()
    val viewModel: MenuViewModel = viewModel()

    NavHost(navController = navController, startDestination = "list") {
        composable("list") {
            // Memanggil loadMenus() satu kali saat layar daftar tampil
            LaunchedEffect(Unit) {
                viewModel.loadMenus()
            }

            // Menampilkan MenuListScreen dengan data dari ViewModel
            MenuListScreen(
                menus = viewModel.menus,
                isLoading = viewModel.isLoading,
                onMenuClick = { id ->
                    navController.navigate("detail/$id")
                },
                onRefresh = {
                    viewModel.loadMenus() // 👈 Panggil loadMenus() saat tombol ditekan
                }
            )
        }

        // Route untuk layar detail menu
        composable("detail/{menuId}") { backStackEntry ->
            val menuId = backStackEntry.arguments?.getString("menuId")?.toIntOrNull() ?: 0
            val menu = viewModel.getMenuById(menuId)

            MenuDetailScreen(
                menu = menu,
                onBack = {
                    navController.popBackStack()
                }
            )
        }
    }
            // TODO T2: Panggil loadMenus() satu kali saat layar tampil:
            //  LaunchedEffect(Unit) { viewModel.loadMenus() }

            // TODO T1: Tampilkan MenuListScreen dengan:
            //  - menus = dummyMenus  (sementara; di T2 ganti dengan viewModel.menus)
            //  - isLoading = false  (sementara; di T2 ganti dengan viewModel.isLoading)
            //  - onMenuClick = { id -> navController.navigate("detail/$id") }
        }

        // TODO T1: Tambahkan route detail di sini:
        //  composable("detail/{menuId}") { backStackEntry ->
        //      val menuId = backStackEntry.arguments?.getString("menuId")?.toIntOrNull() ?: 0
        //      Tampilkan MenuDetailScreen dengan:
        //      - menu = dummyMenus.find { it.id == menuId }
        //        (di T2 ganti dengan viewModel.getMenuById(menuId))
        //      - onBack = { navController.popBackStack() }
        //  }


