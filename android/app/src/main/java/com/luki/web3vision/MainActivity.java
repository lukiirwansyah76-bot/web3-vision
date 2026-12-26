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
        // Normalize typography for Android phones without changing the website files.
        // The previous 90% WebView text zoom plus 12px/14px card overrides made text too small.
        String css = "html{width:100%!important;max-width:100%!important;-webkit-text-size-adjust:100%!important;text-size-adjust:100%!important}" +
            "body{width:100%!important;max-width:100%!important;font-size:16px!important;line-height:1.65!important;overflow-wrap:anywhere}" +
            "main{width:100%!important;max-width:100%!important;box-sizing:border-box!important}" +
            "p,li{font-size:clamp(15px,4.1vw,17px)!important;line-height:1.65!important}" +
            "h1{font-size:clamp(27px,7.5vw,40px)!important;line-height:1.16!important;overflow-wrap:anywhere}" +
            "h2{font-size:clamp(22px,6vw,30px)!important;line-height:1.2!important}" +
            "h3{font-size:clamp(18px,5vw,23px)!important;line-height:1.3!important}" +
            "button,.button,.btn,input,select,textarea{font-size:15px!important;max-width:100%}" +
            "img,svg,video,canvas,iframe{max-width:100%}" +
            "*{min-width:0}" +
            "@media(max-width:700px){" +
            "main{padding-left:16px!important;padding-right:16px!important}" +
            ".site-header{max-width:100%!important;padding-left:16px!important;padding-right:16px!important}" +
            ".hero{max-width:100%!important}" +
            "#explore .grid{grid-template-columns:repeat(2,minmax(0,1fr))!important;gap:10px!important}" +
            "#explore .feature{min-width:0!important;padding:13px!important;min-height:0!important}" +
            "#explore .feature h3{font-size:16px!important;line-height:1.3!important;margin:10px 0 6px!important}" +
            "#explore .feature p{font-size:14px!important;line-height:1.5!important}" +
            "#explore .feature .module-link{font-size:13px!important;line-height:1.45!important}" +
            "}" +
            "#ldv-world-launcher.ldvw-global-launcher{box-sizing:border-box!important;position:fixed!important;top:max(10px,env(safe-area-inset-top))!important;right:max(10px,env(safe-area-inset-right))!important;left:auto!important;width:56px!important;height:56px!important;min-height:56px!important;padding:4px!important;margin:0!important;border-radius:50%!important;display:flex!important;align-items:center!important;justify-content:center!important;gap:0!important;overflow:hidden!important;z-index:99980!important}" +
            "#ldv-world-launcher.ldvw-global-launcher>.ldvw-globe-wrap{position:relative!important;display:grid!important;place-items:center!important;width:46px!important;height:46px!important;flex:0 0 46px!important}" +
            "#ldv-world-launcher.ldvw-global-launcher .ldvw-globe-wrap>.ldvw-orb{width:32px!important;height:32px!important;flex:none!important}" +
            "#ldv-world-launcher.ldvw-global-launcher .ldvw-orb-ring{font-size:5.4px!important;letter-spacing:.4px!important}" +
            "#ldv-world-launcher.ldvw-global-launcher>.ldvw-launcher-label{display:none!important}";
        String js = "(function(){var s=document.getElementById('web3-android-layout');" +
            "if(!s){s=document.createElement('style');s.id='web3-android-layout';" +
            "document.head.appendChild(s);}s.textContent=" + JSONObject.quote(css) + ";})();";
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
        // Honor the website's <meta name="viewport" content="width=device-width, initial-scale=1">.
        // Disabling the wide viewport makes WebView lay out pages at a desktop-like width.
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
