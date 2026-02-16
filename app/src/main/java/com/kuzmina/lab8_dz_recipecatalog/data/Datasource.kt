package com.kuzmina.lab8_dz_recipecatalog.data

import com.kuzmina.lab8_dz_recipecatalog.model.Eda
import com.kuzmina.lab8_dz_recipecatalog.R


class Datasource {
    fun loadEdaList(): List<Eda> {
        return listOf(
            Eda(
                titleResourceId=R.string.eda1,
                descriptionResourceId= R.string.eda1_description,
                imageResourceId = R.drawable.pizza1
            ),
            Eda(R.string.eda2,
                R.string.eda2_description,
                R.drawable.sushi2),
            Eda(R.string.eda3,
                R.string.eda3_description,
                R.drawable.pasra3),
            Eda(R.string.eda4,
                R.string.eda4_description,
                R.drawable.tiramisu4),
            Eda(R.string.eda5,
                R.string.eda5_description,
                R.drawable.borh5),
            Eda(R.string.eda6,
                R.string.eda6_description,
                R.drawable.mysopofrans6),
            Eda(R.string.eda7,
                R.string.eda7_description,
                R.drawable.pure7),
            Eda(R.string.eda8,
                R.string.eda8_description,
                R.drawable.riba8),
            Eda(R.string.eda9,
                R.string.eda9_description,
                R.drawable.nagetsi9),
            Eda(R.string.eda10,
                R.string.eda10_description,
                R.drawable.burger10),
        )
    }
}