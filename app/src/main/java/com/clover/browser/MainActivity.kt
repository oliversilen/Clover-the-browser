package com.clover.browser

import android.app.Activity
import android.os.Bundle
import android.webkit.WebView
import android.webkit.WebViewClient
import android.widget.*

class MainActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this)
        layout.orientation = LinearLayout.VERTICAL

        val address = EditText(this)
        address.hint = "Поиск или адрес сайта"
        address.singleLine = true

        val go = Button(this)
        go.text = "Перейти"

        val browser = WebView(this)
        browser.webViewClient = WebViewClient()
        browser.settings.javaScriptEnabled = true

        go.setOnClickListener {
            var url = address.text.toString().trim()
            if (!url.startsWith("http")) {
                url = "https://www.google.com/search?q=$url"
            }
            browser.loadUrl(url)
        }

        layout.addView(address)
        layout.addView(go)
        layout.addView(
            browser,
            LinearLayout.LayoutParams(
                -1, 0, 1f
            )
        )

        setContentView(layout)
        browser.loadUrl("https://www.google.com")
    }
}
