package dev.rafid.daftar_tugas_m

import android.os.Bundle
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.daftar_tugas_m.MahasiswaAdapter

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val username = intent.getStringExtra(MainActivity2.KEY_USERNAME)

        val textViewWelcomeMessage = findViewById<TextView>(R.id.TextViewWelcomeMessage)
        textViewWelcomeMessage.text = "Hello $username"

    }

    fun getMahasiswa() : List<Mahasiswa> {
        val listMahasiswa = mutableListOf<Mahasiswa>()
        listMahasiswa.add(
            Mahasiswa(
                "ADI NUGROHO", "243307061", StatusPengumpulan.SUDAH_MENGUMPULKAN, 100
            )
        )
        listMahasiswa.add(
            Mahasiswa(
                "AIDILIA FITRIASARI", "243307062", StatusPengumpulan.SUDAH_MENGUMPULKAN, 100
            )
        )
        listMahasiswa.add(
            Mahasiswa(
                "ALQIZA FADILLAH AKBAR", "243307063", StatusPengumpulan.SUDAH_MENGUMPULKAN, 100
            )
        )
        listMahasiswa.add(
            Mahasiswa(
                "AMALIA KHOIRUN NISA", "243307064", StatusPengumpulan.SUDAH_MENGUMPULKAN, 100
            )
        )
        listMahasiswa.add(
            Mahasiswa(
                "AMANDA FAHMA PUTRI", "243307065", StatusPengumpulan.SUDAH_MENGUMPULKAN, 100
            )
        )
        listMahasiswa.add(
            Mahasiswa(
                "AMELIA CANDRA DEWI", "243307066", StatusPengumpulan.SUDAH_MENGUMPULKAN, 100
            )
        )
        listMahasiswa.add(
            Mahasiswa(
                "ANNISA DHEA SAFIRA", "243307068", StatusPengumpulan.SUDAH_MENGUMPULKAN, 100
            )
        )
        listMahasiswa.add(
            Mahasiswa(
                "AULIA SURYA NUGRAHENI", "243307069", StatusPengumpulan.SUDAH_MENGUMPULKAN, 100
            )
        )
        listMahasiswa.add(
            Mahasiswa(
                "BIMO ELANG TATASRINUNCI", "243307070", StatusPengumpulan.SUDAH_MENGUMPULKAN, 100
            )
        )
        listMahasiswa.add(
            Mahasiswa(
                "BRELIAN DWI OKTAVIANI", "243307071", StatusPengumpulan.SUDAH_MENGUMPULKAN, 100
            )
        )
        listMahasiswa.add(
            Mahasiswa(
                "DONY KURNIAWAN", "243307072", StatusPengumpulan.SUDAH_MENGUMPULKAN, 100
            )
        )
        listMahasiswa.add(
            Mahasiswa(
                "FAHRIZAL NUR SYAEFUDIN", "243307073", StatusPengumpulan.SUDAH_MENGUMPULKAN, 100
            )
        )
        listMahasiswa.add(
            Mahasiswa(
                "FERRY JOHAR KURNIAWAN", "243307074", StatusPengumpulan.SUDAH_MENGUMPULKAN, 100
            )
        )
        listMahasiswa.add(
            Mahasiswa(
                "LATIFA JAUHARATUL FUADAH", "243307077", StatusPengumpulan.SUDAH_MENGUMPULKAN, 100
            )
        )
        listMahasiswa.add(
            Mahasiswa(
                "M.AWAUDIN ILHAQQI", "243307078", StatusPengumpulan.SUDAH_MENGUMPULKAN, 100
            )
        )
        listMahasiswa.add(
            Mahasiswa(
                "NANDA HERNI PRAMUDYANINGTIAS", "243307079", StatusPengumpulan.SUDAH_MENGUMPULKAN, 100
            )
        )
        listMahasiswa.add(
            Mahasiswa(
                "NAZWA CAMILA", "243307080", StatusPengumpulan.SUDAH_MENGUMPULKAN, 100
            )
        )
        listMahasiswa.add(
            Mahasiswa(
                "NICHOLAS MAHARDIAN ISWARA DIRGHA NUGRAHA", "243307081", StatusPengumpulan.SUDAH_MENGUMPULKAN, 100
            )
        )
        listMahasiswa.add(
            Mahasiswa(
                "PANDU SAGALANG MARJOKO PUTRA", "243307082", StatusPengumpulan.SUDAH_MENGUMPULKAN, 100
            )
        )
        listMahasiswa.add(
            Mahasiswa(
                "PAWESTRI WAHYUNING GUSTI ", "243307083", StatusPengumpulan.SUDAH_MENGUMPULKAN, 100
            )
        )
        listMahasiswa.add(
            Mahasiswa(
                "RAFID DWI PUTRA ANDINO", "243307084", StatusPengumpulan.SUDAH_MENGUMPULKAN, 100
            )
        )
        listMahasiswa.add(
            Mahasiswa(
                "RAHMANDA ALVIN SAPUTRA", "243307085", StatusPengumpulan.SUDAH_MENGUMPULKAN, 100
            )
        )
        listMahasiswa.add(
            Mahasiswa(
                "RAKA IMBANG PRABASWARA", "243307086", StatusPengumpulan.SUDAH_MENGUMPULKAN, 100
            )
        )
        listMahasiswa.add(
            Mahasiswa(
                "REHANIA PUTRI NUR AINI", "243307087", StatusPengumpulan.SUDAH_MENGUMPULKAN, 100
            )
        )
        listMahasiswa.add(
            Mahasiswa(
                "TIO FERNANO TIRAS", "243307089", StatusPengumpulan.SUDAH_MENGUMPULKAN, 100
            )
        )
        listMahasiswa.add(
            Mahasiswa(
                "YUMNA ANKY PRITA", "243307090", StatusPengumpulan.SUDAH_MENGUMPULKAN, 100
            )
        )
        listMahasiswa.add(
            Mahasiswa(
                "ADITYA SURYA NUGRAHENI", "243307094", StatusPengumpulan.SUDAH_MENGUMPULKAN, 100
            )
        )
        return listMahasiswa
    }
}