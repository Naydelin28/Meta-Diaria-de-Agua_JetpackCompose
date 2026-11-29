package com.example.sharedpreference

import android.content.Context

class Preferencias(context: Context) {
    val prefs = context.getSharedPreferences("agua", Context.MODE_PRIVATE)

    fun nombre():String{
        return prefs.getString("nombre","")?: ""
    }
    fun meta():Int{
        return prefs.getInt("meta",8)?: 8
    }
    fun vasosHoy():Int{
        return prefs.getInt("vasos_hoy",0)?: 0
    }
    fun modoOscuro(): Boolean{
        return prefs.getBoolean("modo_oscuro",false)?:false
    }
    fun ultimaFecha():String{
        return prefs.getString("ultima_fecha","")?: ""
    }
    fun guardarNombre(valor: String) {
         prefs.edit().putString("nombre", valor).apply()
    }

    fun guardarMeta(valor: Int) {
         prefs.edit().putInt("meta", valor).apply()
    }

    fun guardarVasosHoy(valor: Int) {
         prefs.edit().putInt("vasos_hoy", valor).apply()
    }

    fun guardarModoOscuro(valor: Boolean) {
         prefs.edit().putBoolean("modo_oscuro", valor).apply()
    }

    fun guardarUltimaFecha(valor: String){
         prefs.edit().putString("ultima_fecha",valor).apply()
    }
    fun borrarTodo(){
        prefs.edit().clear().apply()
    }
}