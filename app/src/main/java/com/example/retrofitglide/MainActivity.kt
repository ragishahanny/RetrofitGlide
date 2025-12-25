package com.example.retrofitglide

import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.ProgressBar
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.retrofitglide.api.ApiConfig
import com.example.retrofitglide.user.UserAdapter
import com.example.retrofitglide.user.UserResponse
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class MainActivity : AppCompatActivity() {

    private lateinit var adapter: UserAdapter
    private lateinit var progressBar: ProgressBar

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Inisialisasi ProgressBar
        progressBar = findViewById(R.id.progressBar)

        // Setup RecyclerView
        val rvUsers: RecyclerView = findViewById(R.id.rvUsers)
        adapter = UserAdapter(arrayListOf())
        rvUsers.adapter = adapter
        rvUsers.layoutManager = LinearLayoutManager(this)

        // Panggil Fungsi Ambil Data
        getDataFromApi()
    }

    private fun getDataFromApi() {
        // Tampilkan loading saat mulai ambil data
        progressBar.visibility = View.VISIBLE

        val client = ApiConfig.getApiService().getListUsers()

        client.enqueue(object : Callback<UserResponse> {

            override fun onResponse(call: Call<UserResponse>, response: Response<UserResponse>) {
                // Sembunyikan loading saat dapat response (sukses/gagal)
                progressBar.visibility = View.GONE

                // ✅ TAMBAHAN: biar ketahuan error sebenarnya (kode HTTP + pesan)
                Log.e("Main", "HTTP code=${response.code()} message=${response.message()}")

                if (response.isSuccessful) {
                    val responseBody = response.body()

                    // ✅ TAMBAHAN: cek body null atau tidak
                    Log.e("Main", "body null? ${responseBody == null}")

                    if (responseBody != null) {
                        // Masukkan data ke Adapter
                        adapter.setData(responseBody.data)
                    }
                } else {
                    // ✅ TAMBAHAN: lihat errorBody dari server (penting banget)
                    val errorText = response.errorBody()?.string()
                    Log.e("Main", "errorBody: $errorText")

                    // (baris kamu tetap)
                    Log.e("Main", "onResponse: ${response.message()}")
                    Toast.makeText(
                        this@MainActivity,
                        "Response gagal: ${response.code()}",
                        Toast.LENGTH_SHORT
                    ).show()
                }
            }

            override fun onFailure(call: Call<UserResponse>, t: Throwable) {
                // Sembunyikan loading saat request gagal
                progressBar.visibility = View.GONE

                // ✅ TAMBAHAN: tampilkan stacktrace biar jelas (opsional)
                Log.e("Main", "onFailure: ${t.message}", t)

                // (baris kamu tetap)
                Log.e("Main", "onFailure: ${t.message}")
                Toast.makeText(
                    this@MainActivity,
                    "Gagal koneksi: ${t.message}",
                    Toast.LENGTH_SHORT
                ).show()
            }
        })
    }
}
