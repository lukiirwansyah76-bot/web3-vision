package com.luki.web3vision;

import android.app.Activity;
import android.app.DownloadManager;
import android.net.Uri;
import android.os.Environment;
import android.webkit.CookieManager;
import android.webkit.URLUtil;
import android.widget.Toast;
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
    private static final String HOME_URL = "https://lukiirwansyah76-bot.github.io/web3-vision/?app=android";

    private void applyAndroidLayout(WebView view, Runnable onApplied) {
        String css =
            "html,body{width:100%;max-width:100%;overflow-x:hidden!important}" +
            ".hero .intro{font-size:11px!important;line-height:1.35!important;margin-top:10px!important;max-width:100%!important}" +
            ".hero h1 span{display:inline-block!important;white-space:nowrap!important;font-size:13px!important;line-height:1.2!important}" +
            ".hero-actions{display:flex!important;flex-flow:row wrap!important;align-items:center!important;gap:8px!important;max-width:100%!important}" +
            ".hero-actions a.button{display:inline-flex!important;flex:0 0 auto!important;width:max-content!important;max-width:none!important;white-space:nowrap!important;word-break:keep-all!important;overflow-wrap:normal!important}" +
            ".hero-actions{display:flex!important;flex-flow:row nowrap!important;align-items:center!important;justify-content:flex-start!important;gap:4px!important;width:calc(100% + 100px)!important;max-width:none!important;margin-right:-100px!important;overflow:visible!important}" +
            ".hero-actions a.button{flex:0 0 auto!important;padding:7px 5px!important;min-height:0!important;font-size:8px!important;line-height:1.15!important;border-radius:6px!important;white-space:nowrap!important}" +
            ".hero .parent-note{display:block!important;width:calc(100% + 100px)!important;max-width:none!important;margin-top:13px!important;font-size:6px!important;line-height:1.2!important;letter-spacing:0!important;white-space:nowrap!important;overflow:visible!important}" +
            ".hero .eyebrow{font-size:6px!important;line-height:1.1!important;letter-spacing:.05em!important;margin-bottom:2px!important}" +
            ".hero h1{margin-top:0!important;margin-bottom:3px!important;line-height:1.08!important}" +
            ".hero .intro{margin-top:3px!important;margin-bottom:4px!important}" +
            ".hero-actions{margin-top:3px!important;margin-bottom:0!important}" +
            ".hero .parent-note{margin-top:4px!important}" +
            ".market-preview-head{margin-bottom:12px!important;gap:9px!important}" +
            ".market-preview-head h2{margin:8px 0!important}" +
            ".market-preview-head p:not(.eyebrow){margin-top:4px!important}" +
            ".market-preview-card{margin-top:8px!important;gap:14px!important;padding:16px!important}" +
            ".market-preview-info .market-live{display:block!important;margin-bottom:8px!important}" +
            ".market-preview-info .market-asset{margin:12px 0!important}" +
            ".market-preview-info .market-updated{display:block!important;margin-top:6px!important}" +
            ".site-header{position:static!important;top:auto!important;z-index:2!important;display:flex!important;flex-flow:row wrap!important;align-items:center!important;justify-content:flex-start!important;gap:4px!important;width:100%!important;max-width:none!important;box-sizing:border-box!important;padding:8px 7px!important;margin:0!important;overflow:hidden!important;background:rgba(12,28,33,.97)!important;backdrop-filter:blur(14px)!important}" +
            ".site-header .brand{display:flex!important;flex:0 0 80px!important;align-items:center!important;gap:3px!important;min-width:0!important;max-width:80px!important;overflow:hidden!important;text-decoration:none!important}" +
            ".site-header .brand img{width:20px!important;height:20px!important;flex:0 0 20px!important}" +
            ".site-header .brand span{display:block!important;min-width:0!important;overflow:hidden!important;white-space:nowrap!important}" +
            ".site-header .brand strong{display:block!important;font-size:8px!important;line-height:1.15!important;letter-spacing:0!important;white-space:nowrap!important}" +
            ".site-header .brand small{display:none!important}" +
            ".site-header nav{display:flex!important;flex:1 0 100%!important;flex-flow:row wrap!important;align-items:center!important;justify-content:flex-start!important;gap:3px 10px!important;width:100%!important;max-width:none!important;min-width:0!important;margin:0!important;padding:0!important;overflow:hidden!important}" +
            ".site-header nav a{display:block!important;flex:0 0 auto!important;min-width:max-content!important;max-width:none!important;min-height:0!important;height:auto!important;margin:0!important;padding:5px 1px!important;border:0!important;border-radius:0!important;box-shadow:none!important;background:transparent!important;color:#d5e1e4!important;font:600 5.5px/1.1 system-ui,sans-serif!important;letter-spacing:-.2px!important;text-align:center!important;text-decoration:none!important;white-space:nowrap!important;overflow:hidden!important}" +
            ".site-header nav a[lang='en']{display:none!important}" +
            ".site-header nav a:hover,.site-header nav a:focus-visible{background:transparent!important;border:0!important;color:#fff!important}" +
            "#web3-app-bottom-nav{display:none!important}" +
            "#ldv-world-launcher{position:fixed!important;left:auto!important;right:10px!important;top:50%!important;bottom:auto!important;width:88px!important;height:88px!important;min-height:88px!important;margin:0!important;padding:0!important;transform:translateY(-50%)!important;z-index:2147483000!important}" +
            "#ldv-world-launcher .ldvw-globe-wrap{width:88px!important;height:88px!important;flex:0 0 88px!important}" +
            "#ldv-world-launcher .ldvw-globe-wrap>.ldvw-orb{width:52px!important;height:52px!important}" +
            "body{padding-bottom:0!important}" +
            "@media(max-width:360px){.site-header{gap:5px!important;padding-left:9px!important;padding-right:9px!important}.site-header .brand{flex-basis:100%!important;max-width:100%!important}.site-header nav{gap:6px 10px!important}.site-header nav a{font-size:9px!important;letter-spacing:0!important;padding-left:1px!important;padding-right:1px!important}#ldv-world-launcher{right:7px!important;width:76px!important;height:76px!important;min-height:76px!important}.site-header .brand img{width:24px!important;height:24px!important;flex-basis:24px!important}#ldv-world-launcher .ldvw-globe-wrap{width:76px!important;height:76px!important;flex-basis:76px!important}#ldv-world-launcher .ldvw-globe-wrap>.ldvw-orb{width:44px!important;height:44px!important}}" +
            ".site-header{display:flex!important;flex-flow:row wrap!important;align-items:center!important;justify-content:flex-start!important;gap:6px!important;padding:10px 12px!important;overflow:visible!important}" +
            ".site-header .brand{display:flex!important;flex:1 0 100%!important;max-width:none!important;min-width:0!important;gap:8px!important;overflow:visible!important}" +
            ".site-header .brand img{width:28px!important;height:28px!important;flex:0 0 28px!important}" +
            ".site-header .brand span{display:grid!important;overflow:visible!important}" +
            ".site-header .brand strong{font-size:14px!important;line-height:1.2!important;letter-spacing:.1em!important}" +
            ".site-header .brand small{display:block!important;font-size:7px!important;line-height:1.2!important;letter-spacing:.08em!important;margin-top:3px!important}" +
            ".site-header nav{display:flex!important;flex:1 0 100%!important;flex-flow:row wrap!important;justify-content:flex-start!important;align-items:center!important;gap:5px 12px!important;width:100%!important;overflow:visible!important;padding:3px 0 5px!important}" +
            ".site-header nav a{display:inline-flex!important;flex:0 0 auto!important;min-width:max-content!important;max-width:none!important;min-height:0!important;padding:5px 1px!important;font:650 9px/1.25 system-ui,sans-serif!important;letter-spacing:0!important;white-space:nowrap!important;overflow:visible!important}" +
            ".hero-actions{display:flex!important;flex-flow:row nowrap!important;align-items:center!important;justify-content:flex-start!important;gap:4px!important;width:100%!important;max-width:100%!important;overflow:visible!important;white-space:nowrap!important}" +
            ".hero-actions a.button{display:inline-flex!important;flex:0 1 auto!important;align-items:center!important;justify-content:center!important;min-width:0!important;width:auto!important;max-width:none!important;padding:6px 5px!important;font-size:7px!important;line-height:1.15!important;white-space:nowrap!important;word-break:keep-all!important;overflow-wrap:normal!important}" +
            ".parent-note{display:block!important;width:100%!important;max-width:100%!important;margin-top:8px!important;font-size:7px!important;line-height:1.2!important;white-space:nowrap!important;letter-spacing:-.15px!important}" +
            ".market-preview-head .eyebrow{font-size:6px!important;line-height:1.1!important;letter-spacing:.05em!important}" +
            ".market-preview-head h2{font-size:16px!important;line-height:1.2!important;font-weight:750!important;margin:4px 0!important;letter-spacing:0!important}" +
            ".market-preview-head p:not(.eyebrow){font-size:6px!important;line-height:1.2!important;margin:0!important;max-width:none!important;white-space:nowrap!important;letter-spacing:-.15px!important}" +
            ".market-preview-head .market-cta{font-size:6px!important;line-height:1.2!important;padding:5px 7px!important}" +
            ".market-preview-chart .market-cta{display:inline-flex!important;align-self:flex-end!important;justify-content:center!important;margin:0 0 6px auto!important;padding:6px 9px!important;font-size:7px!important;line-height:1.2!important;white-space:nowrap!important;order:-1!important}" +
            "#explore>.section-heading>.eyebrow{font-size:6px!important;line-height:1.1!important;letter-spacing:.05em!important}" +
            "#explore>.section-heading>p:last-child{font-size:6px!important;line-height:1.2!important;letter-spacing:0!important;margin-top:3px!important}" +
            ".market-preview-info .market-live,.market-preview-info .market-asset strong,.market-preview-info .market-asset small,.market-preview-info .market-price,.market-preview-info .market-change,.market-preview-info .market-updated,.market-preview-chart .chart-label,.market-preview-chart .chart-foot,.market-preview-note{font-size:6px!important;line-height:1.2!important;letter-spacing:0!important}" +
            ".market-preview-chart svg text{font-size:6px!important}" +
            ".market-preview-info .market-coin-mark{font-size:14px!important}" +
            ".hero .intro{font-size:11px!important;line-height:1.35!important}" +
            ".hero h1 span{font-size:18px!important;line-height:1.2!important;white-space:nowrap!important}" +
            "#explore{width:100vw!important;max-width:none!important;box-sizing:border-box!important;position:relative!important;left:50%!important;transform:translateX(-50%)!important;padding-left:12px!important;padding-right:12px!important}" +
            "#explore>.section-heading{padding-left:2px!important;padding-right:2px!important}" +
            "#explore>.grid{display:grid!important;width:100%!important;max-width:none!important;grid-template-columns:minmax(0,1fr)!important;gap:12px!important;box-sizing:border-box!important}" +
            ".feature{display:flex!important;flex-direction:column!important;align-items:stretch!important;justify-content:flex-start!important;gap:6px!important;min-width:0!important;min-height:0!important;width:100%!important;padding:12px!important;border-radius:13px!important;box-sizing:border-box!important;background:rgba(110,151,158,.075)!important;border:1px solid rgba(151,190,195,.14)!important;box-shadow:none!important}" +
            ".feature .number{display:block!important;align-self:flex-start!important;margin:0 0 1px!important;padding:2px 5px!important;border-radius:5px!important;background:rgba(151,190,195,.09)!important;color:#9fb8bc!important;font-size:8px!important;line-height:1.2!important}" +
            ".feature h3,.feature p,.feature .module-link{display:block!important;width:100%!important;min-width:0!important;max-width:100%!important;box-sizing:border-box!important;overflow-wrap:anywhere!important}" +
            ".feature h3{font-size:8px!important;line-height:1.25!important;margin:0!important;letter-spacing:-.15px!important;color:#e5eff0!important}" +
            ".feature p{font-size:5px!important;line-height:1.35!important;margin:0!important;color:#b9c9cc!important}" +
            ".feature .module-link{font-size:5px!important;line-height:1.25!important;margin-top:2px!important;white-space:normal!important;color:#8fcac7!important}" +
            ".market-preview-card{grid-template-columns:minmax(0,.62fr) minmax(0,1.38fr)!important;gap:8px!important;padding:13px!important;border-radius:14px!important}" +
            ".market-asset{gap:7px!important;margin:10px 0 8px!important}" +
            ".market-coin-mark{width:30px!important;height:30px!important;font-size:18px!important}" +
            ".market-asset strong{font-size:13px!important}.market-asset small{font-size:10px!important}" +
            ".market-price{font-size:clamp(14px,4vw,19px)!important;overflow-wrap:anywhere!important}" +
            ".market-change{font-size:11px!important}.market-updated{font-size:9px!important}" +
            ".market-preview-chart svg{height:105px!important}" +
            ".chart-label,.chart-foot{font-size:8px!important;letter-spacing:0!important}" +
            ".market-preview-note{font-size:9px!important;line-height:1.35!important}" +
            "#home{padding-top:0!important;margin-top:0!important}#home>.hero{padding-top:4px!important;padding-bottom:6px!important;margin-top:-8px!important}.market-preview{padding-top:0!important;padding-bottom:5px!important}.market-preview-head{margin-bottom:5px!important;gap:5px!important}.section{padding-top:8px!important;padding-bottom:16px!important}.section-heading{margin-bottom:9px!important}.principles{padding-top:12px!important;padding-bottom:14px!important}footer{margin-top:0!important;padding-top:12px!important;padding-bottom:12px!important}" +
            ".market-preview{padding-top:0!important;padding-bottom:20px!important;margin-bottom:0!important}" +
            ".market-preview-head{margin-bottom:14px!important;gap:10px!important}" +
            ".market-preview-head h2{margin:8px 0!important}" +
            ".market-preview-head p:not(.eyebrow){margin-top:5px!important;margin-bottom:0!important}" +
            ".market-preview-card{margin-top:10px!important;gap:14px!important;padding:16px!important}" +
            ".market-preview-info .market-live{display:block!important;margin-bottom:10px!important}" +
            ".market-preview-info .market-asset{margin:14px 0!important}" +
            ".market-preview-info .market-updated{display:block!important;margin-top:8px!important}" +
            ".section{padding-top:16px!important;padding-bottom:22px!important}" +
            ".section-heading{margin-bottom:14px!important}" +
            ".principles{padding-top:18px!important;padding-bottom:22px!important}" +
            "footer{margin-top:14px!important;padding-top:16px!important;padding-bottom:16px!important}" +
            ".site-header{gap:2px!important;padding:3px 8px 4px!important;margin:0!important;background:transparent!important;background-color:transparent!important;background-image:none!important;border:0!important;border-radius:0!important;box-shadow:none!important;backdrop-filter:none!important}.site-header::before,.site-header::after{display:none!important;background:transparent!important;border:0!important;box-shadow:none!important}.site-header .brand{gap:5px!important;margin:0!important;padding:0!important}.site-header .brand img{width:22px!important;height:22px!important;flex-basis:22px!important}.site-header .brand span{display:grid!important;gap:0!important;margin:0!important;padding:0!important;line-height:1!important}.site-header .brand strong{font-size:11px!important;line-height:1.05!important;letter-spacing:.04em!important;margin:0!important;padding:0!important}.site-header .brand small{display:block!important;font-size:5.5px!important;line-height:1.05!important;letter-spacing:.04em!important;margin:1px 0 0!important;padding:0!important}.site-header nav{gap:2px 8px!important;margin:0!important;padding:0!important;align-content:flex-start!important}.site-header nav a{font-size:7px!important;line-height:1.05!important;padding:2px 0!important;margin:0!important;letter-spacing:0!important}" +
            "#home{padding-top:2em!important;margin-top:0!important}#home>.hero{padding-top:4px!important;margin-top:0!important}.section{margin-top:2em!important}main>section+section{margin-top:2em!important}" +
            ".principles{margin-top:1em!important}" +
            "#explore{margin-top:1em!important}" +
            "#explore .feature h3{font-size:9px!important;line-height:1.25!important}#explore .feature p{font-size:7px!important;line-height:1.4!important}#explore .feature .module-link{font-size:7px!important;line-height:1.3!important}" +
            "article p,article li,article blockquote,article figcaption,article td,.article-content p,.article-content li,.article-content blockquote,.article-body p,.article-body li,.post-content p,.post-content li,.post-body p,.post-body li,.blog-content p,.blog-content li{font-size:6px!important;line-height:1.35!important}" +
            "@media(max-width:340px){#explore .grid{gap:7px!important}#explore .feature{padding:10px!important}#explore .feature h3{font-size:9px!important;line-height:1.25!important}#explore .feature p{font-size:7px!important;line-height:1.4!important}#explore .feature .module-link{font-size:7px!important;line-height:1.3!important}.market-preview-card{grid-template-columns:1fr!important}.market-preview-chart svg{height:115px!important}}" +
            "#explore>.grid>.feature h3{font-size:8px!important;line-height:1.25!important}#explore>.grid>.feature p{font-size:6px!important;line-height:1.35!important}#explore>.grid>.feature .module-link{font-size:6px!important;line-height:1.25!important}" +
            "body.web3-android-detail-page main h1,body.web3-android-detail-page main h2,body.web3-android-detail-page main h3,body.web3-android-detail-page main h4,body.web3-android-detail-page main h5,body.web3-android-detail-page main h6{font-size:8px!important;line-height:1.3!important}body.web3-android-detail-page main p,body.web3-android-detail-page main li,body.web3-android-detail-page main blockquote,body.web3-android-detail-page main figcaption,body.web3-android-detail-page main td,body.web3-android-detail-page main th,body.web3-android-detail-page main label,body.web3-android-detail-page main small,body.web3-android-detail-page main dt,body.web3-android-detail-page main dd,body.web3-android-detail-page main summary,body.web3-android-detail-page main .description,body.web3-android-detail-page main .content,body.web3-android-detail-page main .article-content,body.web3-android-detail-page main .article-body,body.web3-android-detail-page main .post-content,body.web3-android-detail-page main .post-body{font-size:6px!important;line-height:1.35!important}body.web3-android-detail-page main a,body.web3-android-detail-page main button{font-size:6px!important;line-height:1.3!important}body.web3-android-detail-page main input,body.web3-android-detail-page main select,body.web3-android-detail-page main textarea{font-size:6px!important;line-height:1.3!important}" +
            "body.web3-android-detail-page main :is(h1,h2,h3,h4,h5,h6){font-size:8px!important;line-height:1.3!important}body.web3-android-detail-page main :is(p,li,blockquote,figcaption,td,th,label,small,dt,dd,summary,a,button,strong,em,b,i,span){font-size:6px!important;line-height:1.35!important}body.web3-android-detail-page main :is(.eyebrow,.section-title,.card-title,.feature-title,.description,.caption,.meta,.note,.badge,.tag,.tool-label,.tool-description){font-size:6px!important;line-height:1.35!important}body.web3-android-detail-page main :is(.title,.page-title,.article-title){font-size:8px!important;line-height:1.3!important}" +
            ".principles h2{font-size:6px!important;line-height:1.25!important}" +
            ".principles>p:not(.eyebrow){font-size:6px!important;line-height:1.3!important}" +
            "footer,footer span,footer nav,footer nav a{font-size:6px!important;line-height:1.25!important}" +
            ".market-preview-card{background:rgba(24,39,43,.12)!important;border:0!important;box-shadow:none!important}" +
            ".market-preview-chart{min-width:0!important;background:transparent!important}" +
            ".market-preview-info{display:none!important}.market-preview-card{display:block!important;width:100%!important;box-sizing:border-box!important}.market-preview-chart{display:block!important;width:100%!important;max-width:100%!important;min-width:0!important;background:transparent!important}.market-preview-chart .tradingview-widget-container{display:block!important;width:100%!important;height:260px!important;min-height:260px!important;overflow:hidden!important;border:0!important;border-radius:7px!important;background:#18272b!important}.market-preview-chart .tradingview-widget-container__widget{width:100%!important;height:260px!important;min-height:260px!important}.market-preview-chart .tradingview-widget-copyright{display:none!important}.market-preview-card{display:flex!important;flex-direction:column!important;align-items:stretch!important;gap:14px!important;width:100%!important;box-sizing:border-box!important;padding:12px!important}.market-preview-chart{order:1!important;display:flex!important;flex-direction:column!important;width:100%!important;min-width:0!important;max-width:100%!important}.market-preview-chart .tradingview-widget-container,.market-preview-chart .tradingview-widget-container__widget{width:100%!important;height:260px!important;min-height:260px!important;max-width:100%!important}.market-preview-info{order:2!important;display:flex!important;flex-direction:column!important;align-items:flex-start!important;justify-content:flex-start!important;width:100%!important;min-width:0!important;box-sizing:border-box!important;padding:12px 4px 4px!important;border-top:1px solid rgba(151,190,195,.18)!important}.market-preview-info .market-live{display:block!important;margin:0 0 8px!important;font-size:8px!important}.market-preview-info .market-asset{display:flex!important;align-items:center!important;margin:4px 0 8px!important}.market-preview-info .market-asset strong{font-size:13px!important}.market-preview-info .market-asset small{font-size:9px!important}.market-preview-info .market-price{font-size:clamp(16px,5vw,21px)!important;line-height:1.2!important}.market-preview-info .market-change{font-size:10px!important;margin-top:5px!important}.market-preview-info .market-updated{display:block!important;margin-top:7px!important;font-size:8px!important;line-height:1.3!important}" +
            ".market-preview-card{width:calc(100% + 16px)!important;margin-left:-8px!important;padding:8px!important;box-sizing:border-box!important}" +
            "#ldv-world-panel{padding:7px!important;align-items:center!important;justify-content:center!important;}" +
            "#ldv-world-panel .ldvw-dialog{width:100%!important;max-width:none!important;max-height:90vh!important;overflow-y:auto!important;padding:10px!important;border-radius:14px!important;}" +
            "#ldv-world-panel .ldvw-close{right:8px!important;top:8px!important;width:26px!important;height:26px!important;font-size:16px!important;line-height:1!important;}" +
            "#ldv-world-panel .ldvw-head{padding:3px 25px 9px!important;}" +
            "#ldv-world-panel .ldvw-head .ldvw-orb{width:34px!important;height:34px!important;margin:0 auto 5px!important;}" +
            "#ldv-world-panel .ldvw-head h2{font-size:11px!important;line-height:1.2!important;margin:3px 0!important;}" +
            "#ldv-world-panel .ldvw-head p{font-size:6px!important;line-height:1.25!important;margin:3px 0!important;}" +
            "#ldv-world-panel .ldvw-grid{display:grid!important;grid-template-columns:repeat(3,minmax(0,1fr))!important;gap:6px!important;width:100%!important;}" +
            "#ldv-world-panel .ldvw-card{display:flex!important;flex-direction:column!important;gap:4px!important;min-width:0!important;min-height:0!important;padding:7px 6px!important;border-radius:8px!important;overflow-wrap:anywhere!important;}" +
            "#ldv-world-panel .ldvw-card h3{font-size:7px!important;line-height:1.25!important;letter-spacing:0!important;overflow-wrap:anywhere!important;margin:0!important;}" +
            "#ldv-world-panel .ldvw-card .ldvw-status{font-size:5px!important;line-height:1.15!important;padding:2px 4px!important;letter-spacing:0!important;}" +
            "#ldv-world-panel .ldvw-card p{font-size:6px!important;line-height:1.3!important;margin:0!important;overflow-wrap:anywhere!important;}" +
            "#ldv-world-panel .ldvw-card a{font-size:6px!important;line-height:1.2!important;margin-top:2px!important;overflow-wrap:anywhere!important;}" +
            "#ldv-world-panel .ldvw-foot{font-size:5px!important;line-height:1.3!important;margin-top:8px!important;letter-spacing:0!important;}";
        String js =
            "(function(){var id='web3-android-layout',s=document.getElementById(id);" +
            "if(!s){s=document.createElement('style');s.id=id;document.head.appendChild(s);}" +
            "s.textContent=" + org.json.JSONObject.quote(css) + ";" +
            "var cta=document.querySelector('.market-preview-head .market-cta'),chart=document.querySelector('.market-preview-chart');if(cta&&chart&&cta.parentNode!==chart)chart.insertBefore(cta,chart.firstChild);" +
            "var old=document.getElementById('web3-app-bottom-nav');if(old)old.remove();" +
            "function pageType(){var p=location.pathname.replace(/\\/$/,''),h=location.hash;var home=p==='/web3-vision'&&(h===''||h==='#home');document.body.classList.toggle('web3-android-detail-page',!home);}" +
            "pageType();window.addEventListener('hashchange',pageType);window.addEventListener('popstate',pageType);" +
            "var androidTradeAssets={bitcoin:['Bitcoin','BTC'],ethereum:['Ethereum','ETH'],solana:['Solana','SOL'],binancecoin:['BNB','BNB'],ripple:['XRP','XRP'],cardano:['Cardano','ADA'],dogecoin:['Dogecoin','DOGE'],tron:['TRON','TRX'],chainlink:['Chainlink','LINK'],'avalanche-2':['Avalanche','AVAX']};" +
            "function renderAndroidTradeChart(assetId){var box=document.getElementById('androidTradeChart'),asset=androidTradeAssets[assetId];if(!box||!asset)return;box.innerHTML='<div style=\"display:flex;justify-content:space-between;gap:8px;align-items:center;margin:0 0 8px;color:#b9c9cc;font:12px system-ui\"><b style=\"color:#e5eff0\">'+asset[0]+' · '+asset[1]+'/IDR</b><span id=\"androidTradeStatus\">Memuat data CoinGecko…</span></div><canvas id=\"androidTradeCanvas\" style=\"display:block;width:100%;height:300px;background:#0b171b;border-radius:8px\"></canvas><div style=\"margin-top:6px;color:#8fa7aa;font:10px system-ui\">Sumber: CoinGecko · Harga historis IDR · Bukan data transaksi real-time</div>';fetch('https://api.coingecko.com/api/v3/coins/'+encodeURIComponent(assetId)+'/market_chart?vs_currency=idr&days=1').then(function(r){if(!r.ok)throw new Error('HTTP '+r.status);return r.json();}).then(function(d){var pts=d.prices||[],cv=document.getElementById('androidTradeCanvas'),status=document.getElementById('androidTradeStatus');if(!cv||pts.length<2)throw new Error('Data grafik belum tersedia');var w=800,h=360,ctx=cv.getContext('2d');cv.width=w;cv.height=h;var vals=pts.map(function(p){return Number(p[1]);}).filter(Number.isFinite),lo=Math.min.apply(null,vals),hi=Math.max.apply(null,vals),pad=(hi-lo)*.12||1;lo-=pad;hi+=pad;ctx.clearRect(0,0,w,h);ctx.strokeStyle='rgba(151,190,195,.16)';ctx.lineWidth=1;for(var g=1;g<5;g++){var y=g*h/5;ctx.beginPath();ctx.moveTo(0,y);ctx.lineTo(w,y);ctx.stroke();}ctx.strokeStyle=vals[vals.length-1]>=vals[0]?'#22c99a':'#f06b72';ctx.lineWidth=3;ctx.beginPath();pts.forEach(function(p,i){var x=i*w/(pts.length-1),y=h-((Number(p[1])-lo)/(hi-lo))*h;if(i===0)ctx.moveTo(x,y);else ctx.lineTo(x,y);});ctx.stroke();ctx.fillStyle='#dbe8e9';ctx.font='20px system-ui';ctx.fillText(new Intl.NumberFormat('id-ID',{style:'currency',currency:'IDR',maximumFractionDigits:0}).format(vals[vals.length-1]),14,28);if(status)status.textContent='24 jam · '+pts.length+' titik';}).catch(function(e){var status=document.getElementById('androidTradeStatus');if(status)status.textContent='Grafik gagal dimuat: '+e.message;});}" +
            "function addTradeChartStudies(frame){if(!frame)return;try{var u=new URL(frame.src,location.href);if(u.hostname.indexOf('tradingview.com')<0||u.pathname.indexOf('/widgetembed/')<0)return;var symbol=u.searchParams.get('symbol')||'BINANCE:BTCUSDT',assetId=Object.keys(androidTradeAssets).find(function(id){return symbol.indexOf(':'+androidTradeAssets[id][1])>=0;});var box=document.getElementById('androidTradeChart');if(!box){box=document.createElement('div');box.id='androidTradeChart';box.style.cssText='width:100%;min-height:330px;padding:10px;box-sizing:border-box;background:#0b1424;border:1px solid rgba(151,190,195,.18);border-radius:9px';frame.parentNode.insertBefore(box,frame);}frame.style.display='none';if(assetId)renderAndroidTradeChart(assetId);if(frame.src!=='about:blank')frame.src='about:blank';}catch(e){}}" +
            "var tradeFrame=document.getElementById('tradingChart');if(tradeFrame){addTradeChartStudies(tradeFrame);new MutationObserver(function(){addTradeChartStudies(tradeFrame);}).observe(tradeFrame,{attributes:true,attributeFilter:['src']});}" +
            "var svg=document.getElementById('homeBtcChart');if(svg&&svg.parentNode){var holder=document.createElement('div');holder.className='tradingview-widget-container';holder.style.width='100%';holder.style.height='112px';var widget=document.createElement('div');widget.className='tradingview-widget-container__widget';widget.style.width='100%';widget.style.height='112px';holder.appendChild(widget);var script=document.createElement('script');script.type='text/javascript';script.async=true;script.src='https://s3.tradingview.com/external-embedding/embed-widget-advanced-chart.js';script.textContent=JSON.stringify({autosize:true,symbol:'BINANCE:BTCUSDT',interval:'15',timezone:'Asia/Jakarta',theme:'dark',style:'1',locale:'id',allow_symbol_change:false,calendar:false,withdateranges:false,hide_top_toolbar:true,hide_side_toolbar:true,save_image:false,studies:['RSI@tv-basicstudies','MACD@tv-basicstudies','MASimple@tv-basicstudies'],support_host:'https://www.tradingview.com',backgroundColor:'rgba(24,39,43,1)'});holder.appendChild(script);svg.replaceWith(holder);var label=document.querySelector('.market-preview-chart .chart-label');if(label&&label.children.length>1){label.children[0].textContent='BTC · LIVE CANDLE';label.children[1].textContent='USDT';}var foot=document.querySelector('.market-preview-chart .chart-foot');if(foot&&foot.children.length>1){foot.children[0].textContent='Candlestick 15 menit';foot.children[1].textContent='TradingView · Binance';}}" +
            "})();";
        view.evaluateJavascript(js, value -> { if (onApplied != null) onApplied.run(); });
    }

    @Override public void onCreate(Bundle state) {
        super.onCreate(state);
        getWindow().setStatusBarColor(Color.rgb(24,39,43));
        getWindow().setNavigationBarColor(Color.rgb(24,39,43));

        refreshLayout = new SwipeRefreshLayout(this);
        // Match the hidden WebView's startup surface to the finished page to avoid a launch-color flash.
        refreshLayout.setBackgroundColor(Color.rgb(24,39,43));
        refreshLayout.setColorSchemeColors(Color.rgb(0,190,170), Color.rgb(80,190,255));
        webView = new WebView(this);
        webView.setBackgroundColor(Color.rgb(24,39,43));
        // Keep the unformatted webpage hidden until Android typography/layout CSS is applied.
        webView.setVisibility(android.view.View.INVISIBLE);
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
            @Override public void onPageStarted(WebView view, String url, android.graphics.Bitmap favicon) {
                // Hide every navigation/reload until the Android layout CSS has been applied.
                view.setVisibility(android.view.View.INVISIBLE);
            }
            @Override public void onPageFinished(WebView view, String url) {
                applyAndroidLayout(view, () -> view.setVisibility(android.view.View.VISIBLE));
                refreshLayout.setRefreshing(false);
            }
            @Override public void onReceivedError(WebView view, android.webkit.WebResourceRequest request, android.webkit.WebResourceError error) {
                if (request.isForMainFrame()) {
                    refreshLayout.setRefreshing(false);
                    // Keep the WebView hidden on load failure; never expose unformatted webpage text.
                }
            }
        });
        webView.setWebChromeClient(new WebChromeClient());
        webView.setDownloadListener((url, userAgent, contentDisposition, mimeType, contentLength) -> {
            try {
                DownloadManager.Request request = new DownloadManager.Request(Uri.parse(url));
                String cookies = CookieManager.getInstance().getCookie(url);
                if (cookies != null) request.addRequestHeader("Cookie", cookies);
                if (userAgent != null) request.addRequestHeader("User-Agent", userAgent);
                request.setMimeType("application/vnd.android.package-archive");
                request.setTitle("WEB3 VISION APK");
                request.setDescription("Mengunduh aplikasi WEB3 VISION");
                request.setNotificationVisibility(DownloadManager.Request.VISIBILITY_VISIBLE_NOTIFY_COMPLETED);
                request.setDestinationInExternalPublicDir(Environment.DIRECTORY_DOWNLOADS, "WEB3-VISION.apk");
                request.setAllowedOverMetered(true);
                request.setAllowedOverRoaming(true);
                DownloadManager manager = (DownloadManager) getSystemService(DOWNLOAD_SERVICE);
                if (manager != null) {
                    manager.enqueue(request);
                    Toast.makeText(MainActivity.this, "Unduhan APK dimulai. Periksa notifikasi.", Toast.LENGTH_LONG).show();
                } else {
                    Toast.makeText(MainActivity.this, "Pengelola unduhan tidak tersedia.", Toast.LENGTH_LONG).show();
                }
            } catch (Exception e) {
                Toast.makeText(MainActivity.this, "Gagal memulai unduhan APK.", Toast.LENGTH_LONG).show();
            }
        });
        refreshLayout.addView(webView, new ViewGroup.LayoutParams(-1,-1));
        refreshLayout.setOnRefreshListener(() -> webView.reload());
        refreshLayout.setOnChildScrollUpCallback((parent, child) -> webView.getScrollY() > 0);
        setContentView(refreshLayout);

        if (state == null) webView.loadUrl(HOME_URL);
        else webView.restoreState(state);
    }

    @Override protected void onSaveInstanceState(Bundle outState) {
        if (webView != null) webView.saveState(outState);
        super.onSaveInstanceState(outState);
    }
    @Override public void onBackPressed() {
        if (webView != null && webView.canGoBack()) webView.goBack();
        else super.onBackPressed();
    }
    @Override protected void onDestroy() {
        if (webView != null) { webView.destroy(); webView = null; }
        super.onDestroy();
    }
}

// Android-only layout adjustments are injected into the WebView; website source remains untouched.
// Build checkpoint: chart sizing and startup flash prevention.
// Preview and APK use the same Android layout rules.
