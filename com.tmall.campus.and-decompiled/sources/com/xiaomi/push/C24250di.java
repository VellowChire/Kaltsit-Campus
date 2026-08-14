package com.xiaomi.push;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: renamed from: com.xiaomi.push.di */
/* JADX INFO: loaded from: classes8.dex */
public class C24250di implements Application.ActivityLifecycleCallbacks {

    /* JADX INFO: renamed from: a */
    public Context f76317a;

    /* JADX INFO: renamed from: a */
    public String f76318a;

    /* JADX INFO: renamed from: b */
    public String f76319b;

    public C24250di(Context context, String str) {
        this.f76317a = context;
        this.f76318a = str;
    }

    /* JADX INFO: renamed from: a */
    public final void m84429a(String str) {
        C24359hn c24359hn = new C24359hn();
        c24359hn.m85192a(str);
        c24359hn.m85190a(System.currentTimeMillis());
        c24359hn.m85191a(EnumC24353hh.ActivityActiveTimeStamp);
        AbstractC24258dq.m84445a(this.f76317a, c24359hn);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        String localClassName = activity.getLocalClassName();
        if (TextUtils.isEmpty(this.f76318a) || TextUtils.isEmpty(localClassName)) {
            return;
        }
        this.f76319b = "";
        if (!TextUtils.isEmpty("") && !TextUtils.equals(this.f76319b, localClassName)) {
            this.f76318a = "";
            return;
        }
        m84429a(this.f76317a.getPackageName() + "|" + localClassName + SymbolExpUtil.SYMBOL_COLON + this.f76318a + SymbolExpUtil.SYMBOL_COMMA + String.valueOf(System.currentTimeMillis() / 1000));
        this.f76318a = "";
        this.f76319b = "";
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        if (TextUtils.isEmpty(this.f76319b)) {
            this.f76319b = activity.getLocalClassName();
        }
        this.f76318a = String.valueOf(System.currentTimeMillis() / 1000);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
    }
}
