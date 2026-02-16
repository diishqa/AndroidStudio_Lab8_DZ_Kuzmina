package com.kuzmina.lab8_dz_recipecatalog.model
import androidx.annotation.DrawableRes
import android.content.res.Resources
import androidx.annotation.StringRes

data class Eda (
    @StringRes val titleResourceId: Int,
    @StringRes val descriptionResourceId: Int,
    @DrawableRes val imageResourceId: Int
){


}