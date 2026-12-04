package com.example.per11.uicontroller.route

import com.example.per11.R

object DestinasiEdit : DestinasiNavigasi {
    override val route: String = "item_edit"
    override val titleRes: Int = R.string.edit_siswa
    const val itemIdArg = "idiswa"
    val routeWithArgs = "$route/{$itemIdArg}"
}