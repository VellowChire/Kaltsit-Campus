package com.xiaomi.mipush.sdk;

import android.annotation.TargetApi;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import com.ali.user.mobile.exception.ErrorCode;
import com.xiaomi.push.C24277ek;
import com.xiaomi.push.C24278el;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: renamed from: com.xiaomi.mipush.sdk.a */
/* JADX INFO: loaded from: classes8.dex */
@TargetApi(14)
public class C24116a implements Application.ActivityLifecycleCallbacks {

    /* JADX INFO: renamed from: a */
    public Set<String> f75928a = new HashSet();

    /* JADX INFO: renamed from: a */
    public static void m83823a(Application application) {
        application.registerActivityLifecycleCallbacks(new C24116a());
    }

    /* JADX INFO: renamed from: a */
    public static void m83824a(Context context) {
        m83823a((Application) context.getApplicationContext());
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        C24278el c24278elM84713a;
        String packageName;
        String strM84706a;
        int i;
        Intent intent = activity.getIntent();
        if (intent == null) {
            return;
        }
        String stringExtra = intent.getStringExtra("messageId");
        int intExtra = intent.getIntExtra("eventMessageType", -1);
        if (TextUtils.isEmpty(stringExtra) || intExtra <= 0 || this.f75928a.contains(stringExtra)) {
            return;
        }
        this.f75928a.add(stringExtra);
        if (intExtra == 3000) {
            c24278elM84713a = C24278el.m84713a(activity.getApplicationContext());
            packageName = activity.getPackageName();
            strM84706a = C24277ek.m84706a(intExtra);
            i = ErrorCode.FACE_LOGIN_SCAN_FAIL_CHOOSE_OTHER;
        } else {
            if (intExtra != 1000) {
                return;
            }
            c24278elM84713a = C24278el.m84713a(activity.getApplicationContext());
            packageName = activity.getPackageName();
            strM84706a = C24277ek.m84706a(intExtra);
            i = 1008;
        }
        c24278elM84713a.m84719a(packageName, strM84706a, stringExtra, i, null);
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
