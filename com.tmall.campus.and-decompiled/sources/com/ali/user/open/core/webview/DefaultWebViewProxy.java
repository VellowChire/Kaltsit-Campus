package com.ali.user.open.core.webview;

import android.webkit.CookieManager;
import com.ali.user.open.core.WebViewProxy;

/* JADX INFO: loaded from: classes2.dex */
public class DefaultWebViewProxy implements WebViewProxy {
    private static volatile DefaultWebViewProxy instance;

    private DefaultWebViewProxy() {
    }

    public static DefaultWebViewProxy getInstance() {
        if (instance == null) {
            synchronized (DefaultWebViewProxy.class) {
                try {
                    if (instance == null) {
                        instance = new DefaultWebViewProxy();
                    }
                } finally {
                }
            }
        }
        return instance;
    }

    @Override // com.ali.user.open.core.WebViewProxy
    public void setAcceptCookie(boolean z) {
        CookieManager.getInstance().setAcceptCookie(z);
    }

    @Override // com.ali.user.open.core.WebViewProxy
    public void setCookie(String str, String str2) {
        CookieManager.getInstance().setCookie(str, str2);
    }

    @Override // com.ali.user.open.core.WebViewProxy
    public String getCookie(String str) {
        CookieManager cookieManager = CookieManager.getInstance();
        cookieManager.setAcceptCookie(true);
        return cookieManager.getCookie(".taobao.com");
    }

    @Override // com.ali.user.open.core.WebViewProxy
    public void flush() {
        try {
            CookieManager.getInstance().flush();
        } catch (Throwable unused) {
        }
    }

    @Override // com.ali.user.open.core.WebViewProxy
    public void removeSessionCookie() {
        CookieManager.getInstance().removeSessionCookie();
    }

    @Override // com.ali.user.open.core.WebViewProxy
    public void removeAllCookie() {
        CookieManager.getInstance().removeAllCookie();
    }

    @Override // com.ali.user.open.core.WebViewProxy
    public void removeExpiredCookie() {
        CookieManager.getInstance().removeExpiredCookie();
    }
}
