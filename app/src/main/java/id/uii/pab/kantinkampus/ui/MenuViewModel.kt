package id.uii.pab.kantinkampus.ui

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import id.uii.pab.kantinkampus.data.MenuRepository
import id.uii.pab.kantinkampus.data.dummyMenus
import id.uii.pab.kantinkampus.model.Menu
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

// TODO T3: Ubah header kelas di bawah ini menjadi:
//   class MenuViewModel(
//       private val repository: MenuRepository = MenuRepository()
//   ) : ViewModel() {
class MenuViewModel(
    private val repository: MenuRepository = MenuRepository()
) : ViewModel() {
    var isLoading by mutableStateOf(false)
        private set
    var menus by mutableStateOf<List<Menu>>(emptyList())
        private set

    fun loadMenus() {
        isLoading = true
        viewModelScope.launch {
            menus = repository.getMenus()
            isLoading = false
        }
    }

    fun getMenuById(id: Int): Menu? {
        return menus.firstOrNull { it.id == id }
    }
    // TODO T2: Fungsi ini meniru pengambilan data dari server kantin.
    //  1. Tandai fungsi dengan kata kunci suspend.
    //  2. Isi dengan delay(1000L), lalu kembalikan dummyMenus.
    //  Tekan Alt+Enter untuk menambahkan import delay dan dummyMenus.
    // TODO T3: Pindahkan fungsi ini ke MenuRepository, lalu hapus dari file ini
    //  beserta baris import delay dan dummyMenus.

    // TODO T2: Lengkapi fungsi ini.
    //  1. Ubah isLoading menjadi true.
    //  2. Jalankan viewModelScope.launch { }.
    //  3. Di dalam launch: panggil getMenus(), simpan hasilnya ke menus,
    //     lalu ubah isLoading menjadi false.
    // TODO T3: Ganti getMenus() dengan repository.getMenus().


    // TODO T2: Kembalikan menu dari menus yang id-nya sama dengan parameter id.
    //  Jika tidak ada, kembalikan null. Petunjuk: gunakan firstOrNull { }.

}
