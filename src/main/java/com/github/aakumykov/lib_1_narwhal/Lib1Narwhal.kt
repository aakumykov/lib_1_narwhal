package com.github.aakumykov.lib_1_narwhal

import android.util.Log

class Lib1Narwhal {
    fun work() {
        Log.d(TAG, "work(v0.0.0)")
    }
    companion object {
        val TAG: String = Lib1Narwhal::class.java.simpleName
    }
}