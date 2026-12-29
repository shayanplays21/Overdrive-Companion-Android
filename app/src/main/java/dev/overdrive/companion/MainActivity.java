package dev.overdrive.companion;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.webkit.CookieManager;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceRequest;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.net.Uri;

public class MainActivity extends Activity {
    private static final String START_URL = "https://overdriveps5.dev/connect";
    private WebView webView;

    // Hide selected site chrome only inside this app's WebView.
    private static final String CLEAN_PAGE_SCRIPT =
        "(function(){" +
        "function clean(){" +
        "if(!document.getElementById('od-companion-clean-style')){" +
        "var s=document.createElement('style');s.id='od-companion-clean-style';" +
        "s.textContent='header,nav,[role=banner],.site-header,.site-nav,.navbar,.top-nav,footer,[role=contentinfo],.adsbygoogle,ins.adsbygoogle,[id^=google_ads],[id*=ad-container],[class*=ad-container],[id*=advert],[class*=advert],iframe[src*=doubleclick],iframe[src*=googlesyndication]{display:none!important;visibility:hidden!important;height:0!important;min-height:0!important;}';" +
        "(document.head||document.documentElement).appendChild(s);}" +
        "document.querySelectorAll('a,button').forEach(function(e){" +
        "var t=(e.innerText||e.getAttribute('aria-label')||'').trim().toLowerCase();" +
        "var h=(e.getAttribute('href')||'').toLowerCase();" +
        "if(t==='download'||h==='/download'||h.endsWith('/download'))e.style.setProperty('display','none','important');" +
        "});}" +
        "clean();new MutationObserver(clean).observe(document.documentElement,{childList:true,subtree:true});})();";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        getWindow().setStatusBarColor(Color.rgb(16, 16, 20));
        getWindow().setNavigationBarColor(Color.rgb(16, 16, 20));
        webView = new WebView(this);
        webView.setBackgroundColor(Color.rgb(16, 16, 20));
        setContentView(webView);

        WebSettings settings = webView.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setDomStorageEnabled(true);
        settings.setDatabaseEnabled(true);
        settings.setLoadsImagesAutomatically(true);
        settings.setJavaScriptCanOpenWindowsAutomatically(false);
        settings.setSupportMultipleWindows(false);
        settings.setAllowFileAccess(false);
        settings.setAllowContentAccess(false);
        settings.setMixedContentMode(WebSettings.MIXED_CONTENT_NEVER_ALLOW);
        settings.setUserAgentString(settings.getUserAgentString() + " OverdriveCompanion/1.2");

        CookieManager cookies = CookieManager.getInstance();
        cookies.setAcceptCookie(true);
        cookies.setAcceptThirdPartyCookies(webView, false);
        webView.setWebChromeClient(new WebChromeClient());
        webView.setWebViewClient(new WebViewClient() {
            @Override
            public boolean shouldOverrideUrlLoading(WebView view, WebResourceRequest request) {
                Uri uri = request.getUrl();
                String host = uri.getHost();
                return !("https".equalsIgnoreCase(uri.getScheme()) && host != null &&
                    (host.equals("overdriveps5.dev") || host.endsWith(".overdriveps5.dev")));
            }

            @Override
            public void onPageFinished(WebView view, String url) {
                super.onPageFinished(view, url);
                if (url != null && url.startsWith("https://overdriveps5.dev/"))
                    view.evaluateJavascript(CLEAN_PAGE_SCRIPT, null);
            }
        });

        if (savedInstanceState != null) webView.restoreState(savedInstanceState);
        else webView.loadUrl(START_URL);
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
        if (webView != null) { webView.stopLoading(); webView.destroy(); webView = null; }
        super.onDestroy();
    }
}