package com.example.mydataapp;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

import com.google.gson.Gson; // <-- Impor GSON
import com.google.gson.reflect.TypeToken; // <-- Impor TypeToken

import java.lang.reflect.Type;
import java.util.ArrayList;

public class DashboardActivity extends AppCompatActivity {

    private ArrayList<Student> studentList;
    private StudentAdapter adapter;
    private SharedPreferences sharedPref;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);

        // Inisialisasi Komponen UI
        TextView tvWelcome = findViewById(R.id.tvWelcome);
        Button btnLogout = findViewById(R.id.btnLogout);

        final EditText etNim = findViewById(R.id.etNim);
        final EditText etNama = findViewById(R.id.etNama);
        final EditText etProdi = findViewById(R.id.etProdi);
        final EditText etKelas = findViewById(R.id.etKelas);
        final EditText etAlamat = findViewById(R.id.etAlamat);
        final EditText etEmail = findViewById(R.id.etEmail);
        Button btnTambah = findViewById(R.id.btnTambah);
        ListView listView = findViewById(R.id.listView);

        // Inisialisasi SharedPreferences
        sharedPref = getSharedPreferences("UserSession", Context.MODE_PRIVATE);

        // Tampilkan Nama Admin
        String username = sharedPref.getString("username", "User");
        tvWelcome.setText("Selamat Datang, " + username);

        // 1. MEMUAT DATA YANG SUDAH TERSIMPAN SEBELUMNYA
        loadData();

        // 2. Setup Adapter dengan data yang berhasil dimuat
        adapter = new StudentAdapter(this, studentList);
        listView.setAdapter(adapter);

        // Logika Menambahkan Data
        btnTambah.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String nim = etNim.getText().toString().trim();
                String nama = etNama.getText().toString().trim();
                String prodi = etProdi.getText().toString().trim();
                String kelas = etKelas.getText().toString().trim();
                String alamat = etAlamat.getText().toString().trim();
                String email = etEmail.getText().toString().trim();

                if (nim.isEmpty() || nama.isEmpty() || prodi.isEmpty() || kelas.isEmpty() || alamat.isEmpty() || email.isEmpty()) {
                    Toast.makeText(DashboardActivity.this, "Semua form data harus diisi!", Toast.LENGTH_SHORT).show();
                } else {
                    Student newStudent = new Student(nim, nama, prodi, kelas, alamat, email);
                    studentList.add(newStudent);

                    // 3. SIMPAN DATA KE SHAREDPREFERENCES SETIAP ADA DATA BARU
                    saveData();

                    // Segarkan ListView
                    adapter.notifyDataSetChanged();

                    // Reset Kolom Inputan
                    etNim.setText("");
                    etNama.setText("");
                    etProdi.setText("");
                    etKelas.setText("");
                    etAlamat.setText("");
                    etEmail.setText("");

                    Toast.makeText(DashboardActivity.this, "Data Berhasil Disimpan Permanen!", Toast.LENGTH_SHORT).show();
                }
            }
        });

        // Logika Logout
        btnLogout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Hapus sesi login tetapi data mahasiswa tetap tersimpan aman
                SharedPreferences.Editor editor = sharedPref.edit();
                editor.putBoolean("isLoggedIn", false); // Ubah status saja, jangan gunakan editor.clear() agar data mahasiswa tidak ikut terhapus
                editor.apply();

                Toast.makeText(DashboardActivity.this, "Berhasil Logout", Toast.LENGTH_SHORT).show();

                Intent intent = new Intent(DashboardActivity.this, LoginActivity.class);
                intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                startActivity(intent);
                finish();
            }
        });
    }

    /**
     * FUNGSI UNTUK MENYIMPAN ARRAYLIST KE SHAREDPREFERENCES
     */
    private void saveData() {
        SharedPreferences.Editor editor = sharedPref.edit();
        Gson gson = new Gson();

        // Mengubah ArrayList<Student> menjadi String JSON
        String jsonString = gson.toJson(studentList);

        // Simpan String tersebut dengan key "student_list"
        editor.putString("student_list", jsonString);
        editor.apply();
    }

    /**
     * FUNGSI UNTUK MEMUAT DATA DARI SHAREDPREFERENCES SAAT APLIKASI DIBUKA
     */
    private void loadData() {
        Gson gson = new Gson();

        // Ambil data string JSON dari SharedPreferences, jika kosong berikan nilai null
        String jsonString = sharedPref.getString("student_list", null);

        // Menentukan tipe data kembalian yaitu ArrayList<Student>
        Type type = new TypeToken<ArrayList<Student>>() {}.getType();

        // Mengubah kembali String JSON menjadi ArrayList objek Java
        studentList = gson.fromJson(jsonString, type);

        // Jika ternyata datanya masih kosong (baru pertama kali buka aplikasi), buat list baru
        if (studentList == null) {
            studentList = new ArrayList<>();
        }
    }
}