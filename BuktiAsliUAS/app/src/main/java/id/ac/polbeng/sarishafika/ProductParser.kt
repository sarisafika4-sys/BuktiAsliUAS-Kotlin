package id.ac.polbeng.sarishafika

import org.json.JSONArray
import org.json.JSONException
import org.json.JSONObject
import java.net.MalformedURLException
import java.net.URL

/** Mengubah JSON dari API menjadi daftar Product. */
object ProductParser {

    fun parse(json: String, apiUrl: String): List<Product> {
        val array = findArray(json.trim())
        return (0 until array.length()).map { i ->
            val o = array.getJSONObject(i)
            // Nama field yang umum dipakai. Tambahkan jika API Anda berbeda.
            Product(
                name = pick(o, "nama_produk", "nama", "name", "title", "product_name"),
                price = pick(o, "harga", "price", "harga_produk"),
                description = pick(o, "deskripsi", "description", "keterangan"),
                image = absolute(apiUrl, pick(o, "gambar", "image", "thumbnail", "foto", "image_url"))
            )
        }
    }

    // Mendukung: [..], {"data":[..]}, {"products":[..]}, dan {"data":{"data":[..]}}
    private fun findArray(json: String): JSONArray {
        if (json.startsWith("[")) return JSONArray(json)
        val root = JSONObject(json)
        for (key in listOf("data", "products", "produk", "result", "results")) {
            root.optJSONArray(key)?.let { return it }
            root.optJSONObject(key)?.let { return findArray(it.toString()) }
        }
        throw JSONException("Daftar produk tidak ditemukan pada JSON")
    }

    private fun pick(o: JSONObject, vararg keys: String): String =
        keys.filterNot { o.isNull(it) }
            .map { o.optString(it, "").trim() }
            .firstOrNull { it.isNotEmpty() } ?: ""

    // Mengubah path gambar relatif menjadi URL lengkap
    private fun absolute(apiUrl: String, path: String): String {
        if (path.isEmpty()) return ""
        return try {
            val full = if (path.startsWith("http") || path.startsWith("/")) path else "/$path"
            URL(URL(apiUrl), full).toString()
        } catch (e: MalformedURLException) {
            path
        }
    }
}
