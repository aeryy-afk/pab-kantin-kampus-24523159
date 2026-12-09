package id.uii.pab.kantinkampus.data

import id.uii.pab.kantinkampus.model.Menu
import kotlinx.coroutines.delay


class MenuRepository {
    suspend fun getMenus(): List<Menu> {
        delay(1000L)
        return dummyMenus
    }
    // TODO T3: Pindahkan fungsi getMenus() dari MenuViewModel ke sini.
    //  - Fungsi tetap bertanda suspend dan tidak lagi private.
    //  - Isinya tetap: delay(1000L), lalu kembalikan dummyMenus.
    //  - Tekan Alt+Enter untuk menambahkan import yang kurang.

}
