package com.alipay.sdk.p048m.p066i0;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.alipay.sdk.m.i0.e */
/* JADX INFO: loaded from: classes2.dex */
public final class C3710e extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if (context == null || intent == null) {
            return;
        }
        int intExtra = intent.getIntExtra("openIdNotifyFlag", 0);
        C3711f.m2564a("shouldUpdateId, notifyFlag : ".concat(String.valueOf(intExtra)));
        if (intExtra == 1) {
            if (!TextUtils.equals(intent.getStringExtra("openIdPackage"), context.getPackageName())) {
                return;
            }
        } else if (intExtra == 2) {
            ArrayList<String> stringArrayListExtra = intent.getStringArrayListExtra("openIdPackageList");
            if (stringArrayListExtra == null || !stringArrayListExtra.contains(context.getPackageName())) {
                return;
            }
        } else if (intExtra != 0) {
            return;
        }
        String stringExtra = intent.getStringExtra("openIdType");
        C3711f c3711fM2562a = C3711f.m2562a();
        C3706a c3706a = "oaid".equals(stringExtra) ? c3711fM2562a.f5045b : "vaid".equals(stringExtra) ? c3711fM2562a.f5047d : "aaid".equals(stringExtra) ? c3711fM2562a.f5046c : "udid".equals(stringExtra) ? c3711fM2562a.f5044a : null;
        if (c3706a == null) {
            return;
        }
        c3706a.m2549b();
    }
}
