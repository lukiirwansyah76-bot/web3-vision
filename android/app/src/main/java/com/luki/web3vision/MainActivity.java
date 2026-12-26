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
        // Android-only layout correction. Keep the page viewport tied to the device width.
        String css =
            "html,body{width:100%!important;min-width:0!important;max-width:100%!important;" +
            "-webkit-text-size-adjust:100%!important;text-size-adjust:100%!important;overflow-x:hidden!important}" +
            "*,*::before,*::after{box-sizing:border-box}" +
            "body{font-size:16px!important;line-height:1.65!important}" +
            "main,header,footer,section,article,aside{min-width:0!important;max-width:100%}" +
            "main{width:100%!important;margin-left:auto!important;margin-right:auto!important}" +
            "p,li,dd,dt,label,legend,figcaption,summary,blockquote,td,th,caption{font-size:15.5px!important;line-height:1.65!important;overflow-wrap:break-word}" +
            "a,button,.button,.btn,input,select,textarea{max-width:100%;font-size:15px!important}" +
            "small{font-size:13px!important;line-height:1.5!important}" +
            "h1{font-size:clamp(23px,6.8vw,32px)!important;line-height:1.18!important;text-wrap:balance;overflow-wrap:normal!important}" +
            "h2{font-size:clamp(20px,5.8vw,27px)!important;line-height:1.22!important;text-wrap:balance}" +
            "h3{font-size:clamp(18px,5vw,23px)!important;line-height:1.3!important;text-wrap:balance}" +
            "img,svg,video,canvas,iframe{max-width:100%}" +
            "table{max-width:100%}" +
            ".table-wrap,.table-container,.table-responsive{max-width:100%!important;overflow-x:auto!important}" +
            ".grid,.stats,.analysis-grid,.calc-grid,.feature-grid{min-width:0!important}" +
            "@media(max-width:700px){" +
              "main{padding-left:14px!important;padding-right:14px!important}" +
              "header,.site-header{max-width:100%!important;padding-left:14px!important;padding-right:14px!important}" +
              "nav{max-width:100%;gap:8px!important;flex-wrap:nowrap!important;overflow-x:auto!important;overflow-y:hidden!important;-webkit-overflow-scrolling:touch}" +
              "nav a{flex:0 0 auto!important;white-space:nowrap!important}" +
              ".hero{max-width:100%!important;min-width:0!important}" +
              "#home>.hero{position:relative!important;width:100%!important;margin:0!important;padding:78px 0 42px!important;padding-right:0!important}" +
              "#home>.hero h1{width:100%!important;max-width:100%!important;font-size:clamp(23px,6.8vw,30px)!important;line-height:1.2!important;letter-spacing:-.025em!important}" +
              "#ldv-world-launcher.ldvw-inline-launcher.ldvw-hero-launcher{position:absolute!important;left:auto!important;right:10px!important;top:8px!important;width:56px!important;height:56px!important;min-height:56px!important;padding:4px!important;margin:0!important;transform:none!important;border-radius:50%!important;display:flex!important;align-items:center!important;justify-content:center!important;overflow:hidden!important}" +
              "#ldv-world-launcher.ldvw-hero-launcher .ldvw-globe-wrap{position:relative!important;width:46px!important;height:46px!important;flex:0 0 46px!important}" +
              "#ldv-world-launcher.ldvw-hero-launcher .ldvw-globe-wrap>.ldvw-orb{width:32px!important;height:32px!important;flex:none!important}" +
              "#ldv-world-launcher.ldvw-hero-launcher .ldvw-orb-ring{font-size:5.4px!important;letter-spacing:.4px!important}" +
              "#ldv-world-launcher.ldvw-hero-launcher>.ldvw-launcher-label{display:none!important}" +
              "#explore .grid{grid-template-columns:repeat(2,minmax(0,1fr))!important;gap:10px!important}" +
              "#explore .feature{min-width:0!important;padding:13px!important;min-height:0!important}" +
              "#explore .feature h3{font-size:16px!important;line-height:1.3!important;margin:10px 0 6px!important}" +
              "#explore .feature p{font-size:14px!important;line-height:1.5!important}" +
              "#explore .feature .module-link{font-size:13px!important;line-height:1.45!important}" +
              ".market-preview{padding-bottom:30px!important}" +
              ".market-preview-card{grid-template-columns:minmax(0,1fr)!important;gap:12px!important;padding:15px!important}" +
              ".market-preview-chart{min-width:0!important;width:100%!important}" +
              ".market-preview-chart svg{width:100%!important;height:118px!important;max-height:118px!important}" +
              ".chart-frame{height:230px!important;max-height:230px!important}" +
              ".chart-panel{min-width:0!important;padding:10px!important}" +
              ".tradingview-widget-container,.tradingview-widget-container iframe{max-width:100%!important}" +
              ".section{padding-top:28px!important;padding-bottom:40px!important}" +
            "}" +
            "@media(max-width:380px){" +
              "#explore .grid{grid-template-columns:repeat(2,minmax(0,1fr))!important;gap:8px!important}" +
              "#explore .feature{padding:10px!important}" +
              "#explore .feature h3{font-size:15px!important}" +
              "#explore .feature p{font-size:13px!important}" +
            "}";
        String js = "(function(){var id='web3-android-layout';var s=document.getElementById(id);" +
            "if(!s){s=document.createElement('style');s.id=id;}" +
            "s.textContent=" + org.json.JSONObject.quote(css) + ";" +
            "if(document.head&&s.parentNode!==document.head)document.head.appendChild(s);" +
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
