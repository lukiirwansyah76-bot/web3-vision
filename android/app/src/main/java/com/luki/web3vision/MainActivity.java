package com.luki.web3vision;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.view.ViewGroup;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;

public class MainActivity extends Activity {
    private WebView webView;
    private SwipeRefreshLayout refreshLayout;

    private static final String HOME_URL =
        "https://lukiirwansyah76-bot.github.io/web3-vision/?app=android";

    private void applyAndroidLayout(WebView view) {
        String css =
            ".site-header{position:relative!important;top:auto!important;" +
            "z-index:auto!important;background:transparent!important;" +
            "backdrop-filter:none!important}" +
            "body{padding-bottom:0!important}" +
            "#web3-app-bottom-nav{display:none!important}" +
            "@media(max-width:900px){" +
            "#home>.hero h1{font-size:clamp(1.65rem,7.2vw,2.15rem)!important;" +
            "line-height:1.16!important;letter-spacing:-.025em!important}" +
            ".hero .eyebrow,.eyebrow{font-size:11px!important;letter-spacing:.12em!important}" +
            ".hero .intro{font-size:14px!important;line-height:1.65!important}" +
            ".section-heading h2,.principles h2,.market-preview-head h2{" +
            "font-size:clamp(1.3rem,5.4vw,1.7rem)!important;line-height:1.22!important}" +
            ".feature h3{font-size:1.05rem!important;line-height:1.3!important}" +
            ".feature p,.section-heading>p:last-child,.principles>p:last-child{" +
            "font-size:14px!important;line-height:1.6!important}" +
            ".site-header nav a{font-size:12px!important}" +
            "}" ;

        String js =
            "(function(){" +
            "var s=document.getElementById('web3-android-layout');" +
            "if(!s){s=document.createElement('style');" +
            "s.id='web3-android-layout';document.head.appendChild(s);}" +
            "s.textContent=" + org.json.JSONObject.quote(css) + ";" +
            "var n=document.getElementById('web3-app-bottom-nav');" +
            "if(n)n.remove();" +
            "})();";

        view.evaluateJavascript(js, null);
    }

    @Override
    public void onCreate(Bundle state) {
        super.onCreate(state);

        getWindow().setStatusBarColor(Color.rgb(7, 17, 31));
        getWindow().setNavigationBarColor(Color.rgb(7, 17, 31));

        refreshLayout = new SwipeRefreshLayout(this);
        refreshLayout.setColorSchemeColors(
            Color.rgb(0, 190, 170),
            Color.rgb(80, 190, 255)
        );

        webView = new WebView(this);
        webView.setBackgroundColor(Color.rgb(7, 17, 31));

        WebSettings settings = webView.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setDomStorageEnabled(true);
        settings.setDatabaseEnabled(true);
        settings.setLoadsImagesAutomatically(true);
        settings.setJavaScriptCanOpenWindowsAutomatically(false);
        settings.setSupportMultipleWindows(false);
        settings.setUseWideViewPort(true);
        settings.setLoadWithOverviewMode(false);
        settings.setSupportZoom(false);
        settings.setBuiltInZoomControls(false);
        settings.setDisplayZoomControls(false);
        settings.setTextZoom(100);
        settings.setDefaultTextEncodingName("UTF-8");
        settings.setMixedContentMode(WebSettings.MIXED_CONTENT_NEVER_ALLOW);
        settings.setCacheMode(WebSettings.LOAD_DEFAULT);

        webView.setWebViewClient(new WebViewClient() {
            @Override
            public void onPageFinished(WebView view, String url) {
                applyAndroidLayout(view);
                refreshLayout.setRefreshing(false);
            }

            @Override
            public void onReceivedError(
                WebView view,
                android.webkit.WebResourceRequest request,
                android.webkit.WebResourceError error
            ) {
                if (request.isForMainFrame()) {
                    refreshLayout.setRefreshing(false);
                }
            }
        });

        webView.setWebChromeClient(new WebChromeClient());

        refreshLayout.addView(
            webView,
            new ViewGroup.LayoutParams(-1, -1)
        );

        refreshLayout.setOnRefreshListener(() -> webView.reload());
        refreshLayout.setOnChildScrollUpCallback(
            (parent, child) -> webView.getScrollY() > 0
        );

        setContentView(refreshLayout);

        if (state == null) {
            webView.loadUrl(HOME_URL);
        } else {
            webView.restoreState(state);
        }
    }

    @Override
    protected void onSaveInstanceState(Bundle outState) {
        if (webView != null) {
            webView.saveState(outState);
        }
        super.onSaveInstanceState(outState);
    }

    @Override
    public void onBackPressed() {
        if (webView != null && webView.canGoBack()) {
            webView.goBack();
        } else {
            super.onBackPressed();
        }
    }

    @Override
    protected void onDestroy() {
        if (webView != null) {
            webView.destroy();
            webView = null;
        }
        super.onDestroy();
    }
}