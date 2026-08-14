package com.octopus.p1218ad.p1221c.p1226e;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.octopus.ad.c.e.g */
/* JADX INFO: compiled from: a.java */
/* JADX INFO: loaded from: classes6.dex */
public class C17119g extends BroadcastReceiver {
    /* JADX WARN: Removed duplicated region for block: B:18:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0077 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0078  */
    @Override // android.content.BroadcastReceiver
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onReceive(Context context, Intent intent) {
        boolean zContains;
        C17114b c17114b;
        if (context == null || intent == null) {
            return;
        }
        int intExtra = intent.getIntExtra("openIdNotifyFlag", 0);
        if (intExtra == 1) {
            zContains = TextUtils.equals(intent.getStringExtra("openIdPackage"), context.getPackageName());
        } else if (intExtra == 2) {
            ArrayList<String> stringArrayListExtra = intent.getStringArrayListExtra("openIdPackageList");
            if (stringArrayListExtra == null) {
                return;
            } else {
                zContains = stringArrayListExtra.contains(context.getPackageName());
            }
        } else {
            if (intExtra != 0) {
                return;
            }
            String stringExtra = intent.getStringExtra("openIdType");
            C17116d c17116dM74179a = C17116d.m74179a();
            c17114b = !"oaid".equals(stringExtra) ? c17116dM74179a.f62877b : "vaid".equals(stringExtra) ? c17116dM74179a.f62878c : "aaid".equals(stringExtra) ? c17116dM74179a.f62879d : "udid".equals(stringExtra) ? c17116dM74179a.f62876a : null;
            if (c17114b != null) {
                return;
            }
            c17114b.m74176b();
            return;
        }
        if (!zContains) {
            return;
        }
        String stringExtra2 = intent.getStringExtra("openIdType");
        C17116d c17116dM74179a2 = C17116d.m74179a();
        if (!"oaid".equals(stringExtra2)) {
        }
        if (c17114b != null) {
        }
    }
}
