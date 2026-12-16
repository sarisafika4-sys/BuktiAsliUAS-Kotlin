package id.ac.polbeng.sarishafika

import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.util.Log
import android.view.View
import android.widget.Button
import android.widget.ProgressBar
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import java.io.IOException
import java.net.HttpURLConnection
import java.net.URL
import java.util.concurrent.Executors

class ProductFragment : Fragment(R.layout.fragment_product) {

    private val adapter = ProductAdapter()
    private val executor = Executors.newSingleThreadExecutor()
    private val handler = Handler(Looper.getMainLooper())

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        val recycler = view.findViewById<RecyclerView>(R.id.recycler)
        recycler.layoutManager = LinearLayoutManager(requireContext())
        recycler.adapter = adapter

        view.findViewById<Button>(R.id.btn_retry).setOnClickListener { load(view) }
        load(view)
    }

    private fun load(root: View) {
        val progress = root.findViewById<ProgressBar>(R.id.progress)
        val message = root.findViewById<TextView>(R.id.tv_message)
        val retry = root.findViewById<Button>(R.id.btn_retry)

        progress.visibility = View.VISIBLE
        message.visibility = View.GONE
        retry.visibility = View.GONE

        executor.execute {
            try {
                val products = ProductParser.parse(download(), BuildConfig.API_URL)
                handler.post {
                    if (view !== root) return@post
                    progress.visibility = View.GONE
                    adapter.setItems(products)
                    if (products.isEmpty()) {
                        message.setText(R.string.data_kosong)
                        message.visibility = View.VISIBLE
                    }
                }
            } catch (e: Exception) {
                Log.e("BuktiAsli", "Gagal memuat produk", e)
                handler.post {
                    if (view !== root) return@post
                    progress.visibility = View.GONE
                    message.text = getString(R.string.gagal_memuat, e.message)
                    message.visibility = View.VISIBLE
                    retry.visibility = View.VISIBLE
                }
            }
        }
    }

    private fun download(): String {
        val connection = URL(BuildConfig.API_URL).openConnection() as HttpURLConnection
        connection.connectTimeout = 15000
        connection.readTimeout = 15000
        connection.setRequestProperty("Accept", "application/json")
        try {
            val code = connection.responseCode
            if (code != HttpURLConnection.HTTP_OK) throw IOException("HTTP $code")
            return connection.inputStream.bufferedReader().use { it.readText() }
        } finally {
            connection.disconnect()
        }
    }

    override fun onDestroy() {
        executor.shutdownNow()
        super.onDestroy()
    }
}
