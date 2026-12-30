package com.example.mashop.Adapter

import android.graphics.drawable.Drawable
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import androidx.recyclerview.widget.RecyclerView
import androidx.viewpager2.widget.ViewPager2
import com.bumptech.glide.Glide
import com.bumptech.glide.load.DataSource
import com.bumptech.glide.load.HttpException
import com.bumptech.glide.load.engine.DiskCacheStrategy
import com.bumptech.glide.load.engine.GlideException
import com.bumptech.glide.load.resource.bitmap.CenterInside
import com.bumptech.glide.request.RequestListener
import com.bumptech.glide.request.RequestOptions
import com.bumptech.glide.request.target.Target
import com.example.mashop.Model.SliderModel
import com.example.mashop.R

class SliderAdapter(
    items: List<SliderModel>,
    private val viewPager2: ViewPager2
) : RecyclerView.Adapter<SliderAdapter.SliderViewHolder>() {

    private val sliderItems = items.toMutableList()

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): SliderViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.slider_item_container, parent, false)
        return SliderViewHolder(view)
    }

    override fun onBindViewHolder(holder: SliderViewHolder, position: Int) {
        val item = sliderItems[position]
        holder.setImage(item) { viewPager2.post { remove(item) } }
    }

    override fun getItemCount(): Int = sliderItems.size

    private fun remove(item: SliderModel) {
        val index = sliderItems.indexOf(item)
        if (index >= 0) {
            sliderItems.removeAt(index)
            notifyItemRemoved(index)
        }
    }

    class SliderViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val imageView: ImageView = itemView.findViewById(R.id.imageSlider)

        /** Calls [onImageGone] when the server says the image is not available, not when the phone is offline. */
        fun setImage(item: SliderModel, onImageGone: () -> Unit) {
            Glide.with(imageView)
                .load(item.url)
                .apply(RequestOptions().transform(CenterInside()))
                .dontAnimate()
                .diskCacheStrategy(DiskCacheStrategy.ALL)
                .listener(object : RequestListener<Drawable> {
                    override fun onLoadFailed(
                        e: GlideException?, model: Any?, target: Target<Drawable>, isFirstResource: Boolean
                    ): Boolean {
                        val refused = e?.rootCauses.orEmpty()
                            .any { it is HttpException && it.statusCode in 400..499 }
                        if (refused) onImageGone()
                        return false
                    }

                    override fun onResourceReady(
                        resource: Drawable, model: Any, target: Target<Drawable>?,
                        dataSource: DataSource, isFirstResource: Boolean
                    ): Boolean = false
                })
                .into(imageView)
        }
    }
}
