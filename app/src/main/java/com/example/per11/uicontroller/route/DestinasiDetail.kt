package com.example.per11.uicontroller.route

import com.example.per11.R

object DestinasiDetail : DestinasiNavigasi {
    override val route: String = "detail_siswa"
    override val titleRes: Int = R.string.detail_siswa
    const val itemIdArg = "idiswa"
    val routeWithArgs = "$route/{$itemIdArg}"
}