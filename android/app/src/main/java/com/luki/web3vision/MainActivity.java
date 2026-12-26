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
        // Keep CSS line breaks valid so every responsive override is parsed by WebView.
        String css = "\n/* Android-only compact layout corrections */\nhtml,body{max-width:100%;overflow-x:hidden!important}\n#home>.hero{padding:34px 0 28px!important;padding-right:0!important}\n#home>.hero h1,.hero h1,h1,.page-title,.hero-title{font-size:27px!important;line-height:1.22!important;letter-spacing:-.02em!important}\nh2,.section-heading h2,.section-title{font-size:22px!important;line-height:1.28!important}\nh3,.feature h3,.card h3,.tool-card h3{font-size:18px!important;line-height:1.35!important}\nmain p,main li,article p,article li,.article-content,.content-body,.guide-content,.lesson-content,.knowledge-content,.academy-content,.prose,.description,.subtitle,.lead,.intro{font-size:15.5px!important;line-height:1.68!important}\n.site-header{padding:12px!important;gap:10px!important}\n.site-header nav{max-width:100%;overflow-x:auto!important;flex-wrap:nowrap!important}\n#home>.hero{position:relative!important;padding-right:132px!important}\n#ldv-world-launcher.ldvw-inline-launcher.ldvw-hero-launcher{position:absolute!important;left:auto!important;right:10px!important;top:var(--ldvw-heading-center,90px)!important;bottom:auto!important;transform:translateY(-50%)!important;width:108px!important;height:108px!important;min-height:108px!important;margin:0!important;padding:0!important;border-radius:50%!important;z-index:5!important;box-shadow:none!important}\n#ldv-world-launcher.ldvw-inline-launcher.ldvw-hero-launcher .ldvw-globe-wrap{width:108px!important;height:108px!important;flex:0 0 108px!important}\n#ldv-world-launcher.ldvw-inline-launcher.ldvw-hero-launcher .ldvw-globe-wrap>.ldvw-orb{width:64px!important;height:64px!important}\n#ldv-world-launcher.ldvw-inline-launcher.ldvw-hero-launcher .ldvw-orb-ring{font-size:6.8px!important;letter-spacing:.65px!important}\n#ldv-world-launcher.ldvw-inline-launcher>.ldvw-launcher-label{display:none!important}\n" +
            "/* Stronger Android typography overrides for website CSS */\n" +
            "html body h1,html body .hero h1,html body #home>.hero h1{font-size:24px!important;line-height:1.22!important;letter-spacing:-.015em!important}\n" +
            "html body h2,html body .section-heading h2,html body .section-title{font-size:19px!important;line-height:1.3!important}\n" +
            "html body h3,html body .feature h3,html body .card h3,html body .tool-card h3{font-size:16.5px!important;line-height:1.35!important}\n" +
            "html body h4,html body .subheading{font-size:15px!important;line-height:1.4!important}\n" +
            "html body p,html body li,html body .hero .intro,html body .feature p,html body .subtitle,html body .lead{font-size:14.5px!important;line-height:1.65!important}\n" +
            "html body small,html body figcaption{font-size:12px!important;line-height:1.5!important}\n" +
            "html body button,html body .button,html body nav a{font-size:12.5px!important;line-height:1.4!important}\n" +
            "/* Fit narrow Android screens and prevent page-wide horizontal scrolling */\n" +
            "html,body{width:100%!important;max-width:100%!important;min-width:0!important;overflow-x:hidden!important}\n" +
            "*,*::before,*::after{box-sizing:border-box!important;min-width:0}body *{max-width:100%}\n" +
            "main,header,footer,section,article,aside,.container,.content,.wrapper,.page,.site-header,.site-nav,.hero,.panel,.card,.feature,.tool-card,.module-card,.guide-card,.article-card,.knowledge-card,.academy-card{max-width:100%!important}\n" +
            "img,video,iframe,canvas,svg{max-width:100%!important}pre,code{white-space:pre-wrap!important;overflow-wrap:anywhere!important;word-break:break-word!important}\n" +
            "p,h1,h2,h3,h4,li,a,button,label,td,th{overflow-wrap:anywhere;word-break:normal}\n" +
            "#explore .grid{grid-template-columns:repeat(2,minmax(0,1fr))!important;gap:12px!important}.cards,.card-grid,.tools-grid,.feature-grid,.stats-grid,.ldvw-grid{grid-template-columns:minmax(0,1fr)!important}table{max-width:100%!important}\\n" +
            "@media(max-width:600px){body{font-size:14px!important}main,article,section{padding-left:12px!important;padding-right:12px!important}.site-header{width:100%!important;max-width:100%!important}.site-header nav{max-width:100%!important;overflow-x:auto!important}#home>.hero{padding-left:12px!important;padding-right:126px!important;max-width:100%!important}#ldv-world-launcher.ldvw-inline-launcher.ldvw-hero-launcher{right:4px!important;width:108px!important;height:108px!important;min-height:108px!important}.ldvw-dialog{width:100%!important;max-width:100%!important}.ldvw-grid{grid-template-columns:minmax(0,1fr)!important}}\n";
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
        settings.setUseWideViewPort(true);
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
