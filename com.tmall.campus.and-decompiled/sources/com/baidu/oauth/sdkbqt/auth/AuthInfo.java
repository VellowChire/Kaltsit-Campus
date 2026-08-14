package com.baidu.oauth.sdkbqt.auth;

import android.content.Context;
import com.baidu.oauth.sdkbqt.p233a.C5832d;
import com.baidu.oauth.sdkbqt.p233a.C5835h;

/* JADX INFO: loaded from: classes2.dex */
public class AuthInfo {

    /* JADX INFO: renamed from: b */
    public Context f21928b;

    /* JADX INFO: renamed from: c */
    public String f21929c;

    /* JADX INFO: renamed from: d */
    public String f21930d;

    /* JADX INFO: renamed from: e */
    public String f21931e;

    /* JADX INFO: renamed from: f */
    public String f21932f;

    /* JADX INFO: renamed from: g */
    public String f21933g;

    /* JADX INFO: renamed from: h */
    public String f21934h;

    /* JADX INFO: renamed from: i */
    public FindViewDelegate f21935i;

    /* JADX INFO: renamed from: j */
    public boolean f21936j;

    public interface FindViewDelegate {
        int oauthResID(String str);
    }

    public FindViewDelegate getFindViewDelegate() {
        return this.f21935i;
    }

    public void setFindViewDelegate(FindViewDelegate findViewDelegate) {
        this.f21935i = findViewDelegate;
    }

    public AuthInfo(Context context, String str, String str2, String str3, boolean z, String str4) {
        this.f21929c = "";
        this.f21930d = "";
        this.f21931e = "";
        this.f21932f = "";
        this.f21933g = "";
        this.f21934h = "";
        this.f21936j = false;
        C5835h.m18741a((Object) context, "AuthInfo Constructor params context is null");
        C5835h.m18741a(str, "AuthInfo Constructor params appKey is null");
        C5835h.m18741a(str2, "AuthInfo Constructor params redirectUrl is null");
        C5835h.m18741a(str3, "AuthInfo Constructor params scope is null");
        this.f21928b = context.getApplicationContext();
        this.f21929c = str;
        this.f21930d = str2;
        this.f21931e = str3;
        String packageName = context.getPackageName();
        this.f21932f = packageName;
        this.f21934h = str4;
        this.f21936j = z;
        if (z) {
            this.f21933g = C5835h.m18745b(context, packageName);
        } else {
            this.f21933g = C5835h.m18735a(context, packageName);
        }
    }

    public AuthInfo isDebug(boolean z) {
        C5832d.f21926b = z;
        C5832d.m18729a("oauthAuthInfo", "packageName:" + this.f21932f + " ,packSign= " + this.f21933g + " ,useSha1= " + this.f21936j);
        return this;
    }

    public String getAppKey() {
        return this.f21929c;
    }

    public String getRedirectUrl() {
        return this.f21930d;
    }

    public String getScope() {
        return this.f21931e;
    }

    public String getPackageName() {
        return this.f21932f;
    }

    public String getPackSign() {
        return this.f21933g;
    }

    public Context getContext() {
        return this.f21928b;
    }

    public boolean isUseSha1() {
        return this.f21936j;
    }

    public String getDeviceId() {
        return this.f21934h;
    }
}
