package com.p1574uc.webview.export;

import android.webkit.ValueCallback;
import com.p1574uc.webview.base.annotations.Api;
import com.p1574uc.webview.internal.C23763b;
import com.p1574uc.webview.internal.C23766e;
import com.p1574uc.webview.internal.interfaces.ICookieManager;
import java.util.HashMap;

/* JADX INFO: compiled from: U4Source */
/* JADX INFO: loaded from: classes8.dex */
@Api
public class CookieManager {
    private static HashMap<Integer, CookieManager> sInstances;
    private ICookieManager mCookieManager;

    private CookieManager(ICookieManager iCookieManager) {
        this.mCookieManager = iCookieManager;
    }

    public Object clone() throws CloneNotSupportedException {
        throw new CloneNotSupportedException("doesn't implement Cloneable");
    }

    public static CookieManager getInstance() {
        return getInstance(C23766e.m81795a());
    }

    public static CookieManager getInstance(WebView webView) {
        return getInstance(webView.getCurrentViewCoreType());
    }

    private static synchronized CookieManager getInstance(int i) throws RuntimeException {
        CookieManager cookieManager;
        try {
            if (sInstances == null) {
                sInstances = new HashMap<>();
            }
            cookieManager = sInstances.get(Integer.valueOf(i));
            if (cookieManager == null) {
                cookieManager = new CookieManager(C23763b.m81776a(i));
                sInstances.put(Integer.valueOf(i), cookieManager);
            }
        } catch (Throwable th) {
            throw th;
        }
        return cookieManager;
    }

    public void setAcceptCookie(boolean z) {
        this.mCookieManager.setAcceptCookie(z);
    }

    public boolean acceptCookie() {
        return this.mCookieManager.acceptCookie();
    }

    public void setCookie(String str, String str2) {
        this.mCookieManager.setCookie(str, str2);
    }

    public String getCookie(String str) {
        return this.mCookieManager.getCookie(str);
    }

    public boolean hasCookies() {
        return this.mCookieManager.hasCookies();
    }

    public void setCookie(String str, String str2, ValueCallback<Boolean> valueCallback) {
        this.mCookieManager.setCookie(str, str2, valueCallback);
    }

    public void setAcceptThirdPartyCookies(WebView webView, boolean z) {
        this.mCookieManager.setAcceptThirdPartyCookies(webView, z);
    }

    public boolean acceptThirdPartyCookies(WebView webView) {
        return this.mCookieManager.acceptThirdPartyCookies(webView);
    }

    public static boolean allowFileSchemeCookies() {
        return getInstance().allowFileSchemeCookiesImpl();
    }

    private boolean allowFileSchemeCookiesImpl() {
        return this.mCookieManager.allowFileSchemeCookiesImpl();
    }

    public static void setAcceptFileSchemeCookies(boolean z) {
        getInstance().setAcceptFileSchemeCookiesImpl(z);
    }

    private void setAcceptFileSchemeCookiesImpl(boolean z) {
        this.mCookieManager.setAcceptFileSchemeCookiesImpl(z);
    }

    public void flush() {
        this.mCookieManager.flush();
    }

    public void removeAllCookies(ValueCallback<Boolean> valueCallback) {
        this.mCookieManager.removeAllCookies(valueCallback);
    }

    public void removeSessionCookies(ValueCallback<Boolean> valueCallback) {
        this.mCookieManager.removeSessionCookies(valueCallback);
    }

    public String toString() {
        return "CookieManager@" + hashCode() + "[" + this.mCookieManager + "]";
    }

    public void removeCookiesForDomains(String[] strArr, ValueCallback<Boolean> valueCallback) {
        this.mCookieManager.removeCookiesForDomains(strArr, valueCallback);
    }

    public void getCookie(String str, ValueCallback<String> valueCallback) {
        if (valueCallback == null) {
            return;
        }
        this.mCookieManager.getCookie(str, valueCallback);
    }

    public void getCookiesCount(ValueCallback<Integer> valueCallback) {
        if (valueCallback == null) {
            return;
        }
        this.mCookieManager.getCookiesCount(valueCallback);
    }
}
