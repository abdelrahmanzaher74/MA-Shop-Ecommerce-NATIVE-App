package com.example.mashop

import com.example.mashop.Helper.OrderManager
import com.example.mashop.Model.ItemsModel
import com.example.mashop.Model.Order
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class OrderManagerTest {

    @Test
    fun ordersSurviveSavingAndLoading() {
        val item = ItemsModel(title = "Shoe", price = 49.99, numberInCart = 2, size = arrayListOf("42"))
        val order = Order("1", "user", "01 Jan 2026", 111.98, "Processing", listOf(item), "Cairo", "Cash on Delivery")

        assertEquals(listOf(order), OrderManager.fromJson(OrderManager.toJson(listOf(order))))
    }

    @Test
    fun missingDataGivesNoOrders() {
        assertTrue(OrderManager.fromJson(null).isEmpty())
    }
}
