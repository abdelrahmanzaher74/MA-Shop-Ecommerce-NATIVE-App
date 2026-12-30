package com.example.mashop.activity

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.IntentCompat
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.mashop.Helper.keepClearOfSystemBars
import com.example.mashop.Adapter.ColorAdapter
import com.example.mashop.Adapter.SizeAdapter
import com.example.mashop.Adapter.SliderAdapter
import com.example.mashop.Helper.ManagmentCart
import com.example.mashop.Model.ItemsModel
import com.example.mashop.Model.SliderModel
import com.example.mashop.databinding.ActivityDetailBinding

class DetailActivity : AppCompatActivity() {
    private lateinit var binding: ActivityDetailBinding
    private lateinit var item: ItemsModel
    private var numberOder = 1
    private lateinit var managementCart: ManagmentCart

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)
        binding.root.keepClearOfSystemBars()
        managementCart = ManagmentCart(this)

        // IntentCompat works on every Android version the app supports
        val sentItem = IntentCompat.getParcelableExtra(intent, "object", ItemsModel::class.java)
        if (sentItem == null) {
            finish()
            return
        }
        item = sentItem

        getBundle()
        initLists()
        banners()
    }
    private fun initLists() {
        val sizeList = ArrayList<String>()
        for (size in item.size){
            sizeList.add(size.toString())
        }
        binding.sizeList.adapter = SizeAdapter(sizeList)
        binding.sizeList.layoutManager =
            LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false)

        val colorList = ArrayList<String>()
        for (imageUrl in item.picUrl){
            colorList.add(imageUrl)
        }
        binding.colorList.adapter = ColorAdapter(colorList)
        binding.colorList.layoutManager =
            LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false)
    }
    private fun banners() {
        val sliderItems = ArrayList<SliderModel>()
        for (imageUrl in item.picUrl) {
            Log.d("BANNERS", "Image URL: $imageUrl")
            sliderItems.add(SliderModel(imageUrl))
        }
        binding.Slider.adapter = SliderAdapter(sliderItems, binding.Slider)
        binding.Slider.clipToPadding = true
        binding.Slider.clipChildren = true
        binding.Slider.offscreenPageLimit = 1

        if (sliderItems.size > 1) {
            binding.dotIndicator.visibility = View.VISIBLE
            binding.dotIndicator.attachTo(binding.Slider)
        }else {
            binding.dotIndicator.visibility = View.GONE
        }
    }
        private fun getBundle() {
            binding.titleTxt.text = item.title
            binding.descriptionTxt.text = item.description
            binding.priceTxt.text = "$" + item.price
            binding.ratingTxt.text = "${item.rating} Rating"
            binding.addToCartBtn.setOnClickListener {
                item.numberInCart = numberOder
                managementCart.insertFood(item)
            }
            binding.backBtn.setOnClickListener { finish() }
            binding.cartBtn1.setOnClickListener {
                startActivity(Intent(this@DetailActivity, CartActivity::class.java))
            }
        }
}
