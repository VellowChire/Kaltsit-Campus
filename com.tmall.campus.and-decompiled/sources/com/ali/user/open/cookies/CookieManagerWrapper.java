package com.ali.user.open.cookies;

import android.text.TextUtils;
import android.util.Log;
import android.webkit.CookieSyncManager;
import com.ali.user.open.core.Site;
import com.ali.user.open.core.context.KernelContext;
import com.ali.user.open.core.model.Constants;
import com.ali.user.open.core.trace.SDKLogger;
import com.ali.user.open.core.util.FileUtils;
import com.ali.user.open.service.impl.SessionManager;
import com.taobao.login4android.session.constants.SessionConstants;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public class CookieManagerWrapper {
    public static final CookieManagerWrapper INSTANCE = new CookieManagerWrapper();
    private static final String TAG = "CookieManagerWrapper";

    private CookieManagerWrapper() {
    }

    public synchronized void refreshCookie(String str) {
        String[] strArrSplit;
        String fileData;
        try {
            fileData = FileUtils.readFileData(KernelContext.getApplicationContext(), getCoookieFileNameBySite(str));
        } catch (Throwable unused) {
        }
        if (TextUtils.isEmpty(fileData)) {
            strArrSplit = null;
        } else {
            SDKLogger.m1851d(TAG, "get cookie from storage:" + fileData);
            strArrSplit = TextUtils.split(fileData, Constants.COOKIE_SPLIT);
        }
        if (strArrSplit != null) {
            injectCookie(str, strArrSplit, null);
        }
    }

    public String getCoookieFileNameBySite(String str) {
        return Constants.COOKIES + str;
    }

    public String getCoookieBackupFileNameBySite(String str) {
        return Constants.COOKIES + str + "_backup";
    }

    public synchronized void injectCookie(String str, String[] strArr, String[] strArr2) {
        try {
            if (KernelContext.getApplicationContext() != null) {
                if (strArr != null) {
                    SDKLogger.m1851d(TAG, "injectCookie cookies != null");
                    ArrayList<LoginCookie> arrayList = new ArrayList();
                    String domainBySite = getDomainBySite(str);
                    for (String str2 : strArr) {
                        if (!TextUtils.isEmpty(str2)) {
                            try {
                                LoginCookie cookie = LoginCookieUtils.parseCookie(str2);
                                String httpDomin = LoginCookieUtils.getHttpDomin(cookie);
                                String string = cookie.toString();
                                SDKLogger.m1851d(TAG, "add cookie: " + string);
                                CookieManagerService.getWebViewProxy().setCookie(httpDomin, string);
                                if (TextUtils.equals(cookie.domain, domainBySite)) {
                                    arrayList.add(cookie);
                                }
                            } catch (Throwable th) {
                                th.printStackTrace();
                            }
                        }
                    }
                    if (strArr2 != null && strArr2.length > 0 && !arrayList.isEmpty()) {
                        for (LoginCookie loginCookie : arrayList) {
                            String str3 = loginCookie.domain;
                            for (String str4 : strArr2) {
                                loginCookie.domain = str4;
                                String httpDomin2 = LoginCookieUtils.getHttpDomin(loginCookie);
                                String string2 = loginCookie.toString();
                                SDKLogger.m1851d(TAG, "add cookies to domain:" + str4 + ", cookie = " + string2);
                                CookieManagerService.getWebViewProxy().setCookie(httpDomin2, string2);
                            }
                            loginCookie.domain = str3;
                        }
                    }
                    CookieManagerService.getWebViewProxy().flush();
                    if (strArr.length > 0) {
                        FileUtils.writeFileData(KernelContext.getApplicationContext(), getCoookieFileNameBySite(str), TextUtils.join(Constants.COOKIE_SPLIT, strArr));
                        FileUtils.writeFileData(KernelContext.getApplicationContext(), getCoookieBackupFileNameBySite(str), TextUtils.join(Constants.COOKIE_SPLIT, strArr));
                    }
                } else {
                    clearCookies(str);
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public void clearCookies(String str) {
        clearCookies(str, "");
    }

    public void clearCookies(String str, String str2) {
        String[] strArrSplit;
        Object obj;
        SDKLogger.m1852e("clearCookies", "into clearCookies ");
        CookieSyncManager.createInstance(KernelContext.getApplicationContext());
        SDKLogger.m1852e("clearCookies", "into clearCookies removeSessionCookie finish");
        if (TextUtils.isEmpty(str2)) {
            str2 = FileUtils.readFileData(KernelContext.getApplicationContext(), getCoookieFileNameBySite(str));
        }
        String[] strArr = null;
        if (TextUtils.isEmpty(str2)) {
            strArrSplit = null;
        } else {
            SDKLogger.m1851d(TAG, "get cookie from storage:" + str2);
            strArrSplit = TextUtils.split(str2, Constants.COOKIE_SPLIT);
        }
        SDKLogger.m1852e("clearCookies", "into clearCookies readFileData finish");
        if (strArrSplit != null) {
            ArrayList<LoginCookie> arrayList = new ArrayList();
            String domainBySite = getDomainBySite(str);
            for (String str3 : strArrSplit) {
                if (!TextUtils.isEmpty(str3)) {
                    try {
                        LoginCookie cookie = LoginCookieUtils.parseCookie(str3);
                        if (!"munb".equals(cookie.name)) {
                            String httpDomin = LoginCookieUtils.getHttpDomin(cookie);
                            LoginCookieUtils.expiresCookies(cookie);
                            CookieManagerService.getWebViewProxy().setCookie(httpDomin, cookie.toString());
                            if (TextUtils.equals(cookie.domain, domainBySite)) {
                                arrayList.add(cookie);
                            }
                        }
                    } catch (Throwable th) {
                        th.printStackTrace();
                    }
                }
            }
            try {
                SessionManager sessionManager = SessionManager.INSTANCE;
                if (sessionManager.getInternalSession(str) != null && sessionManager.getInternalSession(str).otherInfo != null && (obj = sessionManager.getInternalSession(str).otherInfo.get(SessionConstants.SSO_DOMAIN_LIST)) != null && (obj instanceof ArrayList)) {
                    strArr = (String[]) ((ArrayList) obj).toArray(new String[0]);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
            if (strArr != null && strArr.length > 0 && !arrayList.isEmpty()) {
                for (LoginCookie loginCookie : arrayList) {
                    String str4 = loginCookie.domain;
                    for (String str5 : strArr) {
                        loginCookie.domain = str5;
                        String httpDomin2 = LoginCookieUtils.getHttpDomin(loginCookie);
                        LoginCookieUtils.expiresCookies(loginCookie);
                        CookieManagerService.getWebViewProxy().setCookie(httpDomin2, loginCookie.toString());
                    }
                    loginCookie.domain = str4;
                }
            }
            SDKLogger.m1851d(TAG, "injectCookie cookies is null");
            FileUtils.writeFileData(KernelContext.getApplicationContext(), getCoookieFileNameBySite(str), "");
        }
        SDKLogger.m1852e("clearCookies", "into clearCookies reset cookie finish");
        CookieManagerService.getWebViewProxy().removeExpiredCookie();
        SDKLogger.m1852e("clearCookies", "into clearCookies removeExpiredCookie finish");
        CookieManagerService.getWebViewProxy().flush();
        SDKLogger.m1852e("clearCookies", "into clearCookies  finish");
    }

    private String getDomainBySite(String str) {
        if (TextUtils.equals(str, "taobao")) {
            return ".taobao.com";
        }
        if (TextUtils.equals(str, "alipay")) {
            return ".alipay.com";
        }
        if (TextUtils.equals(str, Site.DAMAI)) {
            return ".damai.cn";
        }
        if (TextUtils.equals(str, "eleme")) {
            return ".ele.me";
        }
        if (TextUtils.equals(str, Site.ICBU)) {
            return ".alibaba.com";
        }
        if (!TextUtils.equals(str, "xianyu")) {
            return "";
        }
        return ".goofish.com";
    }

    public static String generateCookie(String str, String str2, String str3, boolean z) {
        StringBuilder sb = new StringBuilder();
        sb.append(str2);
        sb.append("=");
        sb.append(str3);
        sb.append(";");
        sb.append("domain=");
        sb.append(str);
        sb.append(";");
        sb.append("path=/;");
        if (z) {
            sb.append("HttpOnly");
        }
        String string = sb.toString();
        Log.e("Ucc.Passport", "PassportCookie: " + string);
        return string;
    }
}
