package com.taobao.login4android.session.cookies;

/* JADX INFO: loaded from: classes6.dex */
public interface CookieManagerProxy {
    void flush();

    String getCookie(String str);

    void removeAllCookie();

    void removeExpiredCookie();

    void removeSessionCookie();

    void setAcceptCookie(boolean z);

    void setCookie(String str, String str2);
}
