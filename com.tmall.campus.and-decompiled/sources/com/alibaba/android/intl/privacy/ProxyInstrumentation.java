package com.alibaba.android.intl.privacy;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.Instrumentation;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import android.util.Log;

/* JADX INFO: loaded from: classes2.dex */
public class ProxyInstrumentation extends Instrumentation {
    public Context mContext;
    public final Instrumentation mInstrumentation;

    public ProxyInstrumentation(Instrumentation instrumentation, Context context) {
        this.mInstrumentation = instrumentation;
        this.mContext = context;
    }

    @Override // android.app.Instrumentation
    @SuppressLint({"DiscouragedPrivateApi"})
    public Activity newActivity(ClassLoader classLoader, String str, Intent intent) throws IllegalAccessException, InstantiationException, ClassNotFoundException {
        Log.d("ProxyInstrumentation", "Hook Instrumentation#newActivity2");
        if (!TextUtils.isEmpty(str)) {
            Log.d("ProxyInstrumentation", str);
        }
        if (PrivacyUtil.isNeedShowPrivacyDialog(this.mContext)) {
            String name = PrivacyInterceptor.getPrivacyControlImpl().getPrivacyStartupActivityClass().getName();
            Log.d("ProxyInstrumentation", "Redirect to " + name);
            return this.mInstrumentation.newActivity(classLoader, name, intent);
        }
        return this.mInstrumentation.newActivity(classLoader, str, intent);
    }
}
