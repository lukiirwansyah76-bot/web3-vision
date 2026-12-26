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
import org.json.JSONObject;

public class MainActivity extends Activity {
    private WebView webView;
    private SwipeRefreshLayout refreshLayout;
    private static final String HOME_URL =
        "https://lukiirwansyah76-bot.github.io/web3-vision/?app=android";

    private void applyAndroidLayout(WebView view) {
        // APK-only responsive corrections. Keep the website files untouched.
        String css = "@media(max-width:700px){" +
            "#explore .grid{grid-template-columns:repeat(2,minmax(0,1fr))!important;gap:12px!important}" +
            "#explore .feature{min-width:0!important;padding:14px!important;min-height:0!important}" +
            "#explore .feature h3{font-size:16px!important;line-height:1.3!important}" +
            "#explore .feature p{font-size:13px!important;line-height:1.5!important}" +
            "main small,article small,main figcaption,article figcaption{font-size:12px!important;line-height:1.45!important}" +
            "main label,article label{font-size:13px!important;line-height:1.5!important}" +
            "main th,main td,article th,article td{font-size:13px!important;line-height:1.45!important}" +
            "}";
        String js = "(function(){" +
            "var id='web3-android-layout',s=document.getElementById(id);" +
            "if(!s){s=document.createElement('style');s.id=id;document.head.appendChild(s);}" +
            "s.textContent=" + JSONObject.quote(css) + ";" +
            "function alignGlobe(){" +
            "var hero=document.querySelector('#home>.hero'),h=hero&&hero.querySelector('h1'),g=document.getElementById('ldv-world-launcher');" +
            "if(!hero||!h||!g||!g.classList.contains('ldvw-hero-launcher'))return;" +
            "var hr=hero.getBoundingClientRect(),r=h.getBoundingClientRect();" +
            "var center=(r.top-hr.top)+r.height/2;" +
            "hero.style.setProperty('--ldvw-heading-center',center+'px');" +
            "}" +
            "alignGlobe();" +
            "if(!window.__web3AndroidLayoutBound){" +
            "window.__web3AndroidLayoutBound=true;" +
            "window.addEventListener('resize',alignGlobe,{passive:true});" +
            "if(document.fonts&&document.fonts.ready)document.fonts.ready.then(alignGlobe);" +
            "if(window.ResizeObserver){var hero=document.querySelector('#home>.hero'),h=hero&&hero.querySelector('h1');" +
            "if(hero&&h){var ro=new ResizeObserver(alignGlobe);ro.observe(hero);ro.observe(h);}}" +
            "}" +
            "})();";
        view.evaluateJavascript(js, null);
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        getWindow().setStatusBarColor(Color.rgb(24, 39, 43));
        getWindow().setNavigationBarColor(Color.rgb(24, 39, 43));

        refreshLayout = new SwipeRefreshLayout(this);
        refreshLayout.setColorSchemeColors(Color.rgb(0, 190, 170), Color.rgb(80, 190, 255));
        webView = new WebView(this);
        webView.setBackgroundColor(Color.rgb(24, 39, 43));

        WebSettings settings = webView.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setDomStorageEnabled(true);
        settings.setDatabaseEnabled(true);
        settings.setLoadsImagesAutomatically(true);
        settings.setJavaScriptCanOpenWindowsAutomatically(false);
        settings.setSupportMultipleWindows(false);
        settings.setUseWideViewPort(false);
        settings.setLoadWithOverviewMode(false);
        settings.setTextZoom(90);
        settings.setSupportZoom(false);
        settings.setBuiltInZoomControls(false);
        settings.setDisplayZoomControls(false);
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
            public void onReceivedError(WebView view, android.webkit.WebResourceRequest request,
                                        android.webkit.WebResourceError error) {
                if (request.isForMainFrame()) refreshLayout.setRefreshing(false);
            }
        });
        webView.setWebChromeClient(new WebChromeClient());

        refreshLayout.addView(webView, new ViewGroup.LayoutParams(
            ViewGroup.LayoutParams.MATCH_PARENT,
            ViewGroup.LayoutParams.MATCH_PARENT
        ));
        refreshLayout.setOnRefreshListener(() -> webView.reload());
        refreshLayout.setOnChildScrollUpCallback((parent, child) -> webView.getScrollY() > 0);
        setContentView(refreshLayout);

        if (savedInstanceState == null) {
            webView.loadUrl(HOME_URL);
        } else {
            webView.restoreState(savedInstanceState);
        }
    }

    @Override
    protected void onSaveInstanceState(Bundle outState) {
        if (webView != null) webView.saveState(outState);
        super.onSaveInstanceState(outState);
    }

    @Override
    public void onBackPressed() {
        if (webView != null && webView.canGoBack()) webView.goBack();
        else super.onBackPressed();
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
