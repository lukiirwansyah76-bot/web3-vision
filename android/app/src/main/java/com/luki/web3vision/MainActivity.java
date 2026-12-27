package com.luki.web3vision;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.view.ViewGroup;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.webkit.JavascriptInterface;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import org.json.JSONObject;

public class MainActivity extends Activity {
    private WebView webView;
    private SwipeRefreshLayout refreshLayout;
    private static final int DEFAULT_TEXT_ZOOM = 85;
    private class TextZoomBridge {
        @JavascriptInterface public int getZoom() {
            return getPreferences(MODE_PRIVATE).getInt("web_text_zoom", DEFAULT_TEXT_ZOOM);
        }
        @JavascriptInterface public void setZoom(int value) {
            int zoom = Math.max(50, Math.min(120, value));
            getPreferences(MODE_PRIVATE).edit().putInt("web_text_zoom", zoom).apply();
            runOnUiThread(() -> {
                webView.getSettings().setTextZoom(100);
                webView.evaluateJavascript("window.__web3ApplyTextZoom && window.__web3ApplyTextZoom(" + zoom + ")", null);
            });
        }
    }
    private static final String HOME_URL =
        "https://lukiirwansyah76-bot.github.io/web3-vision/?app=android";

    private void applyAndroidLayout(WebView view) {
        // APK-only responsive corrections. Keep the website files untouched.
        String css = "html{-webkit-text-size-adjust:100%!important;text-size-adjust:100%!important}" +
            // Homepage-only APK layout: keep navigation at the top and restore readable text measure.\n            "@media(max-width:700px){.site-header{position:relative!important;display:flex!important;flex-direction:column!important;align-items:stretch!important;gap:10px!important;padding:12px 16px!important;overflow:visible!important}.site-header nav{order:2!important;display:flex!important;flex-wrap:nowrap!important;justify-content:flex-start!important;gap:8px!important;width:100%!important;max-width:100%!important;overflow-x:auto!important;overflow-y:hidden!important;white-space:nowrap!important;padding:2px 0 8px!important;scrollbar-width:none!important}.site-header nav::-webkit-scrollbar{display:none!important}.site-header nav a{flex:0 0 auto!important;white-space:nowrap!important;min-height:36px!important;padding:8px 12px!important;font-size:12px!important}.brand{align-self:flex-start!important}#home>.hero{padding:34px 0 38px!important;padding-right:0!important;margin:0!important;width:100%!important}#home>.hero h1{max-width:calc(100% - 70px)!important;font-size:clamp(25px,7vw,31px)!important;line-height:1.17!important;letter-spacing:-.025em!important;text-wrap:balance!important}#home>.hero .intro{max-width:52ch!important;font-size:15px!important;line-height:1.75!important;text-wrap:pretty!important;overflow-wrap:normal!important;word-break:normal!important}.hero-actions{margin-top:20px!important;gap:9px!important}.parent-note{margin-top:20px!important;font-size:12px!important;line-height:1.6!important}.market-preview-head{gap:12px!important}.market-preview-head p:not(.eyebrow){max-width:52ch!important;font-size:14px!important;line-height:1.7!important;text-wrap:pretty!important}.market-preview-card{gap:14px!important}.section-heading{max-width:58ch!important;margin-bottom:20px!important}.section-heading>p:last-child,.feature p,.principles>p:last-child{max-width:54ch!important;font-size:14px!important;line-height:1.75!important;text-wrap:pretty!important;overflow-wrap:normal!important;word-break:normal!important}.feature{padding:20px!important}.feature h3{line-height:1.3!important}.principles{padding:36px 0 44px!important}footer{padding-bottom:28px!important}}\n            "@media(min-width:701px){#home>.hero .intro,#home .section-heading>p:last-child,#home .feature p,#home .principles>p:last-child{max-width:58ch!important;line-height:1.75!important;text-wrap:pretty!important}}\n            // Let the website's own responsive stylesheet control articles, cards, tables and typography.
            /* Android app shell: dedicated top bar, readable home measure, persistent bottom navigation. */
            ".site-header{position:sticky!important;top:0!important;z-index:99970!important;display:flex!important;flex-direction:row!important;align-items:center!important;justify-content:flex-start!important;min-height:62px!important;padding:10px 16px!important;margin:0!important;background:rgba(12,28,33,.97)!important;border-bottom:1px solid #405b61!important;backdrop-filter:blur(14px)!important;box-shadow:0 5px 18px #0003!important}" +
            ".site-header nav{display:none!important}" +
            ".brand{display:flex!important;align-items:center!important;gap:10px!important;text-decoration:none!important}" +
            ".brand img{width:36px!important;height:36px!important}" +
            ".brand strong{font-size:15px!important;letter-spacing:.12em!important}" +
            ".brand small{font-size:9px!important;letter-spacing:.08em!important}" +
            "body{padding-bottom:calc(76px + env(safe-area-inset-bottom))!important}" +
            "#web3-app-bottom-nav{position:fixed!important;left:0!important;right:0!important;bottom:0!important;z-index:2147482000!important;display:grid!important;grid-template-columns:repeat(5,minmax(0,1fr))!important;gap:3px!important;padding:7px 8px calc(7px + env(safe-area-inset-bottom))!important;background:rgba(12,27,32,.98)!important;border-top:1px solid #557078!important;box-shadow:0 -8px 24px #0005!important;backdrop-filter:blur(16px)!important}" +
            "#web3-app-bottom-nav a,#web3-app-bottom-nav button{min-width:0!important;min-height:50px!important;display:flex!important;flex-direction:column!important;align-items:center!important;justify-content:center!important;gap:3px!important;padding:4px 2px!important;border:0!important;border-radius:11px!important;background:transparent!important;color:#a9bec2!important;text-decoration:none!important;font:600 10px/1.15 system-ui,sans-serif!important;white-space:nowrap!important}" +
            "#web3-app-bottom-nav .nav-icon{font:22px/1 system-ui,sans-serif!important}" +
            "#web3-text-controls{bottom:86px!important;right:12px!important}" +
            "#web3-app-bottom-nav a.active,#web3-app-bottom-nav button.active{background:#263f43!important;color:#f1d18d!important;box-shadow:inset 0 0 0 1px #6d8583!important}" +
            "main{max-width:900px!important}" +
            "#home>.hero{padding-top:36px!important;padding-bottom:34px!important}" +
            "#home>.hero h1{max-width:15ch!important;font-size:clamp(27px,7vw,38px)!important;line-height:1.14!important}" +
            "#home>.hero .intro,#home .section-heading>p:last-child,#home .feature p,#home .principles>p:last-child{max-width:42ch!important;font-size:15px!important;line-height:1.75!important;letter-spacing:.005em!important;text-wrap:pretty!important;overflow-wrap:break-word!important;word-break:normal!important}" +
            "#home .section-heading h2{font-size:clamp(22px,5.5vw,29px)!important;line-height:1.2!important}" +
            "#home .feature{border-radius:16px!important;padding:20px!important}" +
            "@media(min-width:700px){#web3-app-bottom-nav{left:50%!important;right:auto!important;transform:translateX(-50%)!important;width:min(680px,100%)!important;border:1px solid #557078!important;border-bottom:0!important;border-radius:18px 18px 0 0!important}}" +
            "#ldv-world-panel .ldvw-grid{display:grid!important;grid-template-columns:repeat(2,minmax(0,1fr))!important;gap:10px!important}" +
            "@media(min-width:700px){#ldv-world-panel .ldvw-grid{grid-template-columns:repeat(3,minmax(0,1fr))!important}}" +
            "@media(min-width:1050px){#ldv-world-panel .ldvw-grid{grid-template-columns:repeat(4,minmax(0,1fr))!important}}" +
            "#ldv-world-launcher.ldvw-inline-launcher.ldvw-hero-launcher{top:var(--web3-android-heading-center,90px)!important}" +
            "#ldv-world-launcher.ldvw-global-launcher{box-sizing:border-box!important;width:60px!important;height:60px!important;min-height:60px!important;padding:0!important;gap:0!important;border-radius:50%!important;overflow:hidden!important;justify-content:center!important;align-items:center!important}" +
            "#ldv-world-launcher.ldvw-global-launcher .ldvw-globe-wrap{width:56px!important;height:56px!important;flex:0 0 56px!important}" +
            "#ldv-world-launcher.ldvw-global-launcher .ldvw-globe-wrap>.ldvw-orb{width:42px!important;height:42px!important}" +
            "#ldv-world-launcher.ldvw-global-launcher .ldvw-orb-ring{width:56px!important;height:56px!important;font-size:5px!important;letter-spacing:.4px!important}" +
            "#ldv-world-launcher.ldvw-global-launcher>.ldvw-launcher-label{display:none!important}";
        String js = "(function(){" +
            "var id='web3-android-layout',s=document.getElementById(id);" +
            "if(!s){s=document.createElement('style');s.id=id;document.head.appendChild(s);}" +
            "s.textContent=" + JSONObject.quote(css) + ";" +
            "var appNav=document.getElementById('web3-app-bottom-nav');" +
            "if(!appNav){appNav=document.createElement('nav');appNav.id='web3-app-bottom-nav';appNav.setAttribute('aria-label','Navigasi aplikasi');" +
            "appNav.innerHTML='<a href=\"#home\" data-appnav=\"home\"><span class=\"nav-icon\">⌂</span><span>Home</span></a><a href=\"#explore\" data-appnav=\"explore\"><span class=\"nav-icon\">◇</span><span>Explore</span></a><a href=\"#learn\" data-appnav=\"learn\"><span class=\"nav-icon\">▤</span><span>Learn</span></a><a href=\"web3-tools.html\" data-appnav=\"tools\"><span class=\"nav-icon\">⚒</span><span>Tools</span></a><button type=\"button\" data-appnav=\"world\"><span class=\"nav-icon\">◎</span><span>World</span></button>';document.body.appendChild(appNav);}" +
            "appNav.querySelectorAll('a').forEach(function(a){a.addEventListener('click',function(){appNav.querySelectorAll('a,button').forEach(function(x){x.classList.remove('active')});a.classList.add('active')})});" +
            "var worldBtn=appNav.querySelector('[data-appnav=world]');if(worldBtn){worldBtn.addEventListener('click',function(){var globe=document.getElementById('ldv-world-launcher');if(globe)globe.click();worldBtn.classList.add('active')})}" +
            "var currentNav=appNav.querySelector('[data-appnav=home]');if(location.hash==='#explore')currentNav=appNav.querySelector('[data-appnav=explore]');else if(location.hash==='#learn')currentNav=appNav.querySelector('[data-appnav=learn]');else if(location.pathname.indexOf('web3-tools.html')>-1)currentNav=appNav.querySelector('[data-appnav=tools]');if(currentNav)currentNav.classList.add('active');" +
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
        String textZoomJs = "(function(){" +
            "window.__web3ApplyTextZoom=function(zoom){" +
            "var scale=Math.max(50,Math.min(120,Number(zoom)||85))/100;" +
            "document.querySelectorAll('body *').forEach(function(el){" +
            "if(el.closest('svg')||el.closest('#web3-text-controls'))return;" +
            "var hasText=false;for(var i=0;i<el.childNodes.length;i++){var n=el.childNodes[i];if(n.nodeType===3&&n.nodeValue.trim()){hasText=true;break;}}" +
            "if(!hasText)return;" +
            "if(!el.dataset.web3BaseFont){el.dataset.web3BaseFont=getComputedStyle(el).fontSize;}" +
            "var base=parseFloat(el.dataset.web3BaseFont);if(Number.isFinite(base))el.style.setProperty('font-size',(base*scale)+'px','important');" +
            "});" +
            "};" +
            "window.__web3ApplyTextZoom(Web3TextZoom.getZoom());" +
            "if(!window.__web3TextZoomObserver){window.__web3TextZoomObserver=new MutationObserver(function(){window.__web3ApplyTextZoom(Web3TextZoom.getZoom());});" +
            "window.__web3TextZoomObserver.observe(document.body,{childList:true,subtree:true});}" +
            "})();";
        view.evaluateJavascript(textZoomJs, null);
        String controls = "(function(){if(document.getElementById('web3-text-controls'))return;" +
            "var box=document.createElement('div');box.id='web3-text-controls';" +
            "box.style.cssText='position:fixed;z-index:2147483000;right:14px;bottom:18px;display:flex;align-items:center;gap:5px;padding:6px 8px;border:1px solid #6c858b;border-radius:14px;background:rgba(24,39,43,.94);box-shadow:0 5px 18px #0006;font:600 13px system-ui,sans-serif;color:#fff;';" +
            "function btn(label,fn){var b=document.createElement('button');b.type='button';b.textContent=label;b.style.cssText='min-width:34px;height:34px;border:1px solid #789197;border-radius:9px;background:#30474b;color:#fff;font:700 17px system-ui;';b.addEventListener('click',fn);box.appendChild(b);}" +
            "var status=document.createElement('span');status.style.cssText='min-width:38px;text-align:center;font:600 11px system-ui;color:#e9d7a7';" +
            "function current(){return window.Web3TextZoom?Web3TextZoom.getZoom():85;}" +
            "function apply(n){n=Math.max(50,Math.min(120,n));if(window.Web3TextZoom)Web3TextZoom.setZoom(n);status.textContent=n+'%';}" +
            "btn('A−',function(){apply(current()-5)});box.appendChild(status);btn('A+',function(){apply(current()+5)});" +
            "btn('↺',function(){apply(85)});document.body.appendChild(box);apply(current());})();";
        view.evaluateJavascript(controls, null);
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
        settings.setSupportZoom(true);
        settings.setBuiltInZoomControls(true);
        settings.setDisplayZoomControls(false);
        settings.setDefaultTextEncodingName("UTF-8");
        settings.setMixedContentMode(WebSettings.MIXED_CONTENT_NEVER_ALLOW);
        settings.setCacheMode(WebSettings.LOAD_DEFAULT);

        webView.addJavascriptInterface(new TextZoomBridge(), "Web3TextZoom");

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
