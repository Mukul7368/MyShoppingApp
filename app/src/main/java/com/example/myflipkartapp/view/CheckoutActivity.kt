package com.example.myflipkartapp.view


import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.updatePadding
import androidx.databinding.DataBindingUtil
import coil.load
import com.example.myflipkartapp.R
import com.example.myflipkartapp.databinding.ActivityCheckoutBinding
import com.example.myflipkartapp.datas.ProductItems
import com.google.gson.Gson
import java.util.Locale
import android.net.Uri

class CheckoutActivity : AppCompatActivity() {
    private lateinit var binding: ActivityCheckoutBinding
    private var quantity: Int = 1
    private var stock: Int = Int.MAX_VALUE
    private var unitPrice: Double = 0.0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = DataBindingUtil.setContentView(this, R.layout.activity_checkout)
        ViewCompat.setOnApplyWindowInsetsListener(binding.checkoutToolbar) { view, insets ->
            view.updatePadding(top = insets.getInsets(WindowInsetsCompat.Type.statusBars()).top)
            insets
        }

        val productJson = intent.getStringExtra(ProductDetailActivity.EXTRA_PRODUCT_JSON)
        val product = productJson?.let { Gson().fromJson(it, ProductItems::class.java) }
        quantity = intent.getIntExtra(ProductDetailActivity.EXTRA_QUANTITY, 1).coerceAtLeast(1)

        if (product != null) {
            bindProduct(product)
            setupQtyActions()
            updateQuantityUi()
        }

        binding.checkoutToolbar.setNavigationOnClickListener { finish() }

        binding.checkoutToolbar.inflateMenu(R.menu.menu_share)
        binding.checkoutToolbar.setOnMenuItemClickListener { menuItem ->
            when (menuItem.itemId) {
                R.id.action_share -> {

                    val shareIntent = Intent(Intent.ACTION_SEND).apply {
                        type = "text/plain"
                        putExtra(Intent.EXTRA_SUBJECT, "Checkout")
                        putExtra(
                            Intent.EXTRA_TEXT,
                            "Check out this awesome app: https://play.google.com/store/apps/details?id=com.example.myapp"
                        )
                    }

                    startActivity(Intent.createChooser(shareIntent, "Share via"))
                    true
                }

                else -> false
            }
        }
        binding.btnPay.setOnClickListener {
            binding.btnPay.setOnClickListener {

                val uri = Uri.parse(
                    "upi://pay?pa=test@upi&pn=My Shopping App&tn=Order Payment&am=100.00&cu=INR"
                )

                val intent = Intent(Intent.ACTION_VIEW).apply {
                    data = uri
                }

                val chooser = Intent.createChooser(intent, "Pay with")

                if (intent.resolveActivity(packageManager) != null) {
                    startActivity(chooser)
                } else {
                    Toast.makeText(this, "No UPI app installed", Toast.LENGTH_SHORT).show()
                }
            }
        }
    }

    private fun bindProduct(product: ProductItems) {
        stock = product.stock
        unitPrice = product.price

        binding.ivCheckoutImage.load(product.thumbnail.ifBlank { product.images.firstOrNull().orEmpty() }) {
            crossfade(true)
            placeholder(android.R.color.darker_gray)
            error(android.R.color.darker_gray)
        }

        binding.tvCheckoutTitle.text = product.title
        binding.tvCheckoutBrand.text = "Brand: ${product.brand} | SKU: ${product.sku}"
        binding.tvCheckoutPrice.text = String.format(Locale.US, "$%.2f", unitPrice)
        binding.tvCheckoutShipping.text = "Shipping: Free"
    }

    private fun setupQtyActions() {
        binding.btnCheckoutMinus.setOnClickListener {
            if (quantity > 1) {
                quantity--
                updateQuantityUi()
            }
        }

        binding.btnCheckoutPlus.setOnClickListener {
            if (quantity < stock) {
                quantity++
                updateQuantityUi()
            } else {
                Toast.makeText(this, "Reached max stock", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun updateQuantityUi() {
        val subtotal = quantity * unitPrice
        binding.tvCheckoutQty.text = quantity.toString()
        binding.btnCheckoutMinus.isEnabled = quantity > 1
        binding.tvCheckoutSubtotal.text = String.format(Locale.US, "Subtotal: $%.2f", subtotal)
        binding.tvCheckoutTotal.text = String.format(Locale.US, "Total: $%.2f", subtotal)
        binding.btnPay.text = String.format(Locale.US, "Pay $%.2f", subtotal)
    }
}
