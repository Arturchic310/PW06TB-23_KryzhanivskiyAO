package com.example.calculator6

import kotlin.math.pow
import kotlin.math.sqrt

object Calculator {

    data class EP(
        val n: Int,
        val Pn: Double,
        val kv: Double,
        val tg: Double
    )

    fun calc(pnGrinder: Double, kvPolish: Double, tgSaw: Double): Result {

        val epList = listOf(
            EP(4, pnGrinder, 0.15, 1.33),         // Шліфувальний — змінюється
            EP(2, 14.0, 0.12, 1.00),
            EP(4, 42.0, 0.15, 1.33),
            EP(1, 36.0, 0.30, tgSaw),            // Циркулярка — tgφ змінюється
            EP(1, 20.0, 0.50, 0.75),
            EP(1, 40.0, kvPolish, 1.00),         // Полірувальний — kВ змінюється
            EP(2, 32.0, 0.20, 1.00),
            EP(1, 20.0, 0.65, 0.75)
        )

        val U = 0.38   // Нормована напруга

        val sum_nP = epList.sumOf { it.n * it.Pn }
        val sum_nPk = epList.sumOf { it.n * it.Pn * it.kv }
        val sum_nPk_tg = epList.sumOf { it.n * it.Pn * it.kv * it.tg }
        val sum_nP2 = epList.sumOf { (it.n * it.Pn).pow(2) }

        val Kv = sum_nPk / sum_nP
        val ne = (sum_nP * sum_nP) / sum_nP2
        val Kp = 1.25   // як у прикладі

        val Pp = Kp * Kv * sum_nP
        val Qp = Kp * Kv * sum_nP * (sum_nPk_tg / sum_nPk)
        val Sp = sqrt(Pp * Pp + Qp * Qp)
        val Ip = Sp / (sqrt(3.0) * U)

        return Result(Pp, Qp, Sp, Ip, Kv, ne)
    }

    data class Result(
        val Pp: Double,
        val Qp: Double,
        val Sp: Double,
        val Ip: Double,
        val Kv: Double,
        val ne: Double
    )
}