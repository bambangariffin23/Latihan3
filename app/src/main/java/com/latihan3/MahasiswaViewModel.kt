package com.latihan3

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

class MahasiswaViewModel : ViewModel() {
    val nama = MutableLiveData<String>()
    val nim = MutableLiveData<String>()
    val prodi = MutableLiveData<String>()
}