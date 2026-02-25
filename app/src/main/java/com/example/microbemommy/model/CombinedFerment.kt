package com.example.microbemommy.model

import com.example.microbemommy.data.FermentEntity
import com.example.microbemommy.data.KombuchaBottleEntity
import com.example.microbemommy.data.KombuchaEntity
import com.example.microbemommy.data.LactoEntity

sealed class CombinedFerment {
    abstract val name: String
    abstract val startDate: String

    data class Mead(val entity: FermentEntity) : CombinedFerment() {
        override val name: String = entity.fermentName
        override val startDate: String = entity.startDate
    }

    data class Lacto(val entity: LactoEntity) : CombinedFerment() {
        override val name: String = entity.fermentName
        override val startDate: String = entity.startDate
    }

    data class Kombucha(val entity: KombuchaEntity) : CombinedFerment() {
        override val name: String = entity.fermentName
        override val startDate: String = entity.primaryStartDate
    }

    data class Bottle(val entity: KombuchaBottleEntity) : CombinedFerment() {
        override val name: String = entity.bottleName
        override val startDate: String = entity.bottledDate
    }
}