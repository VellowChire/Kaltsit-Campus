package com.p1574uc.webview.internal.android;

import android.webkit.CookieManager;
import android.webkit.ValueCallback;
import com.p1574uc.webview.base.annotations.Interface;
import com.p1574uc.webview.export.WebView;
import com.p1574uc.webview.internal.interfaces.ICookieManager;

/* JADX INFO: compiled from: U4Source */
/* JADX INFO: loaded from: classes8.dex */
@Interface
public class CookieManagerAndroid implements ICookieManager {
    private CookieManager mCookieManager = getSystemCookieManager();

    public CookieManager getSystemCookieManager() {
        try {
            return CookieManager.getInstance();
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // com.p1574uc.webview.internal.interfaces.ICookieManager
    public synchronized void setAcceptCookie(boolean z) {
        CookieManager cookieManager = this.mCookieManager;
        if (cookieManager != null) {
            cookieManager.setAcceptCookie(z);
        }
    }

    @Override // com.p1574uc.webview.internal.interfaces.ICookieManager
    public synchronized boolean acceptCookie() {
        CookieManager cookieManager = this.mCookieManager;
        if (cookieManager == null) {
            return false;
        }
        return cookieManager.acceptCookie();
    }

    @Override // com.p1574uc.webview.internal.interfaces.ICookieManager
    public void setCookie(String str, String str2) {
        CookieManager cookieManager = this.mCookieManager;
        if (cookieManager != null) {
            cookieManager.setCookie(str, str2);
        }
    }

    @Override // com.p1574uc.webview.internal.interfaces.ICookieManager
    public synchronized String getCookie(String str) {
        CookieManager cookieManager = this.mCookieManager;
        if (cookieManager != null) {
            return cookieManager.getCookie(str);
        }
        return "";
    }

    @Override // com.p1574uc.webview.internal.interfaces.ICookieManager
    public synchronized boolean hasCookies() {
        CookieManager cookieManager = this.mCookieManager;
        if (cookieManager == null) {
            return false;
        }
        return cookieManager.hasCookies();
    }

    @Override // com.p1574uc.webview.internal.interfaces.ICookieManager
    public void setCookie(String str, String str2, ValueCallback<Boolean> valueCallback) {
        CookieManager cookieManager = this.mCookieManager;
        if (cookieManager != null) {
            cookieManager.setCookie(str, str2, valueCallback);
        }
    }

    @Override // com.p1574uc.webview.internal.interfaces.ICookieManager
    public void setAcceptThirdPartyCookies(WebView webView, boolean z) {
        CookieManager cookieManager = this.mCookieManager;
        if (cookieManager != null) {
            cookieManager.setAcceptThirdPartyCookies((android.webkit.WebView) webView.getCoreView(), z);
        }
    }

    @Override // com.p1574uc.webview.internal.interfaces.ICookieManager
    public boolean acceptThirdPartyCookies(WebView webView) {
        CookieManager cookieManager = this.mCookieManager;
        if (cookieManager != null) {
            return cookieManager.acceptThirdPartyCookies((android.webkit.WebView) webView.getCoreView());
        }
        return false;
    }

    @Override // com.p1574uc.webview.internal.interfaces.ICookieManager
    public boolean allowFileSchemeCookiesImpl() {
        if (this.mCookieManager != null) {
            return CookieManager.allowFileSchemeCookies();
        }
        return false;
    }

    @Override // com.p1574uc.webview.internal.interfaces.ICookieManager
    public void setAcceptFileSchemeCookiesImpl(boolean z) {
        if (this.mCookieManager != null) {
            CookieManager.setAcceptFileSchemeCookies(z);
        }
    }

    @Override // com.p1574uc.webview.internal.interfaces.ICookieManager
    public void flush() {
        CookieManager cookieManager = this.mCookieManager;
        if (cookieManager != null) {
            cookieManager.flush();
        }
    }

    @Override // com.p1574uc.webview.internal.interfaces.ICookieManager
    public void removeAllCookies(ValueCallback<Boolean> valueCallback) {
        CookieManager cookieManager = this.mCookieManager;
        if (cookieManager != null) {
            cookieManager.removeAllCookies(valueCallback);
        } else {
            cookieManager.removeAllCookie();
        }
    }

    @Override // com.p1574uc.webview.internal.interfaces.ICookieManager
    public void removeSessionCookies(ValueCallback<Boolean> valueCallback) {
        CookieManager cookieManager = this.mCookieManager;
        if (cookieManager != null) {
            cookieManager.removeSessionCookies(valueCallback);
        } else {
            cookieManager.removeSessionCookie();
        }
    }

    @Override // com.p1574uc.webview.internal.interfaces.ICookieManager
    public void removeCookiesForDomains(String[] strArr, ValueCallback<Boolean> valueCallback) {
        if (valueCallback != null) {
            valueCallback.onReceiveValue(Boolean.FALSE);
        }
    }

    @Override // com.p1574uc.webview.internal.interfaces.ICookieManager
    public void getCookie(String str, ValueCallback<String> valueCallback) {
        if (valueCallback != null) {
            valueCallback.onReceiveValue(getCookie(str));
        }
    }

    @Override // com.p1574uc.webview.internal.interfaces.ICookieManager
    public void getCookiesCount(ValueCallback<Integer> valueCallback) {
        if (valueCallback != null) {
            valueCallback.onReceiveValue(-1);
        }
    }
}
