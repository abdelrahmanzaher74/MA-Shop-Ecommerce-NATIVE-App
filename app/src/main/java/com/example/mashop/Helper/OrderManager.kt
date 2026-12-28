package com.example.mashop.Helper

import android.content.Context
import com.example.mashop.Model.ItemsModel
import com.example.mashop.Model.Order
import com.google.firebase.auth.FirebaseAuth
import com.google.gson.Gson
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

/** يحفظ الطلبات على الجهاز، وكل مستخدم له قائمة طلبات منفصلة. */
object OrderManager {

    private const val PREFS_NAME = "orders"
    private val gson = Gson()

    private fun getCurrentUserId(): String =
        FirebaseAuth.getInstance().currentUser?.uid ?: "guest"

    fun createNewOrder(
        context: Context,
        items: List<ItemsModel>,
        total: Double,
        address: String,
        payment: String
    ): Order {
        val userId = getCurrentUserId()
        val newOrder = Order(
            id = System.currentTimeMillis().toString(),
            userId = userId,
            date = SimpleDateFormat("dd MMM yyyy", Locale.getDefault()).format(Date()),
            total = total,
            status = "Processing",
            items = items,
            shippingAddress = address,
            paymentMethod = payment
        )

        val orders = loadOrders(context, userId) + newOrder
        prefs(context).edit().putString(userId, toJson(orders)).apply()
        return newOrder
    }

    /** طلبات المستخدم الحالي، الأحدث أولاً */
    fun getMyOrders(context: Context): List<Order> =
        loadOrders(context, getCurrentUserId()).sortedByDescending { it.id }

    fun getOrderById(context: Context, orderId: String): Order? =
        loadOrders(context, getCurrentUserId()).find { it.id == orderId }

    internal fun toJson(orders: List<Order>): String = gson.toJson(orders)

    internal fun fromJson(json: String?): List<Order> =
        if (json.isNullOrEmpty()) emptyList()
        else gson.fromJson(json, Array<Order>::class.java).toList()

    private fun loadOrders(context: Context, userId: String): List<Order> =
        fromJson(prefs(context).getString(userId, null))

    private fun prefs(context: Context) =
        context.applicationContext.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
}
