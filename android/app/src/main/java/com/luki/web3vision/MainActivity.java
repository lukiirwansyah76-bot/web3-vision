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
        String css = "html{-webkit-text-size-adjust:100%!important;text-size-adjust:100%!important}" +
            "small,figcaption,.eyebrow,.market-live,.market-updated,.market-preview-note," +
            ".chart-label,.chart-foot,.number,.ldvw-status,.ldvw-foot{font-size:12px!important;line-height:1.45!important}" +
            "label,th,td{font-size:13px!important;line-height:1.5!important}" +
            "#ldv-world-launcher.ldvw-inline-launcher.ldvw-hero-launcher{top:var(--web3-android-heading-center,90px)!important}" +
            ".site-header{gap:8px!important}.site-header nav{display:flex!important;flex-wrap:wrap!important;overflow:visible!important;overflow-x:visible!important;overflow-y:visible!important;gap:4px 5px!important;padding:2px 0 4px!important;scrollbar-width:none!important}.site-header nav a{font-size:10px!important;line-height:1.15!important;min-height:28px!important;padding:4px 6px!important;white-space:nowrap!important;flex:0 0 auto!important}"+"#explore .grid{display:grid!important;grid-template-columns:repeat(3,minmax(0,1fr))!important;gap:8px!important}#explore .grid>.feature{min-width:0!important;min-height:0!important;padding:10px 8px!important;border-radius:10px!important}#explore .grid>.feature h3{font-size:12px!important;line-height:1.25!important;overflow-wrap:anywhere!important}#explore .grid>.feature p{font-size:10px!important;line-height:1.4!important}#explore .grid>.feature .number{font-size:10px!important}#explore .grid>.feature .module-link{font-size:10px!important;line-height:1.3!important;overflow-wrap:anywhere!important}"+
            "@media(max-width:600px){" +
            "h1,.page-title,.hero-title{font-size:clamp(26px,7vw,34px)!important;line-height:1.15!important}" +
            "h2,.section-title,.section-heading h2{font-size:clamp(22px,5.8vw,28px)!important;line-height:1.25!important}" +
            "h3,.card h3,.feature h3,.tool-card h3{font-size:clamp(17px,4.4vw,21px)!important;line-height:1.3!important}" +
            "small,figcaption,.eyebrow,.market-live,.market-updated,.market-preview-note," +
            ".chart-label,.chart-foot,.number,.ldvw-status,.ldvw-foot{font-size:11px!important}" +
            "label,th,td{font-size:12px!important}" +
            "#ldv-world-launcher.ldvw-inline-launcher.ldvw-hero-launcher{top:var(--web3-android-heading-center,90px)!important}" +
            "}" +
            "#ldv-world-launcher.ldvw-global-launcher{box-sizing:border-box!important;width:60px!important;height:60px!important;min-height:60px!important;padding:0!important;gap:0!important;border-radius:50%!important;overflow:hidden!important;justify-content:center!important;align-items:center!important}" +
            "#ldv-world-launcher.ldvw-global-launcher .ldvw-globe-wrap{width:56px!important;height:56px!important;flex:0 0 56px!important}" +
            "#ldv-world-launcher.ldvw-global-launcher .ldvw-globe-wrap>.ldvw-orb{width:42px!important;height:42px!important}" +
            "#ldv-world-launcher.ldvw-global-launcher .ldvw-orb-ring{width:56px!important;height:56px!important;font-size:5px!important;letter-spacing:.4px!important}" +
            "#ldv-world-launcher.ldvw-global-launcher>.ldvw-launcher-label{display:none!important}";
        String js = "(function(){" +
            "var id='web3-android-layout',s=document.getElementById(id);" +
            "if(!s){s=document.createElement('style');s.id=id;document.head.appendChild(s);}" +
            "s.textContent=" + JSONObject.quote(css) + ";" +
            "function alignGlobe(){" +
            "var hero=document.querySelector('#home>.hero'),h=hero&&hero.querySelector('h1'),g=document.getElementById('ldv-world-launcher');" +
            "if(!hero||!h||!g||!g.classList.contains('ldvw-hero-launcher'))return;" +
            "var hr=hero.getBoundingClientRect(),r=h.getBoundingClientRect();" +
            "var center=(r.top-hr.top)+r.height/2;" +
            "g.style.setProperty('--web3-android-heading-center',center+'px');" +
            "}" +
            "alignGlobe();" +
            "var mo=new MutationObserver(alignGlobe);mo.observe(document.documentElement,{childList:true,subtree:true});" +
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
        settings.setUseWideViewPort(true);
        settings.setLoadWithOverviewMode(false);
        settings.setTextZoom(100);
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
