package id.ac.polbeng.sarishafika

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import com.google.android.material.appbar.MaterialToolbar
import com.google.android.material.bottomnavigation.BottomNavigationView

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val toolbar = findViewById<MaterialToolbar>(R.id.toolbar)
        val bottomNav = findViewById<BottomNavigationView>(R.id.bottom_nav)

        fun subtitle(id: Int) = toolbar.setSubtitle(
            if (id == R.id.menu_profil) R.string.menu_profil else R.string.menu_produk
        )

        bottomNav.setOnItemSelectedListener { item ->
            subtitle(item.itemId)
            show(if (item.itemId == R.id.menu_profil) ProfileFragment() else ProductFragment())
            true
        }
        bottomNav.setOnItemReselectedListener { }

        if (savedInstanceState == null) {
            bottomNav.selectedItemId = R.id.menu_produk
        } else {
            subtitle(bottomNav.selectedItemId)
        }
    }

    private fun show(fragment: Fragment) {
        supportFragmentManager.beginTransaction()
            .replace(R.id.container, fragment)
            .commit()
    }
}
