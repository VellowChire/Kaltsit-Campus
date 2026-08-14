package com.smartdigimkt.p1442y4;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.text.TextUtils;
import android.util.SparseBooleanArray;
import java.util.List;

/* JADX INFO: renamed from: com.smartdigimkt.y4.z */
/* JADX INFO: loaded from: classes6.dex */
public final class C19262z {

    /* JADX INFO: renamed from: b */
    public static volatile C19262z f71042b;

    /* JADX INFO: renamed from: a */
    public final SparseBooleanArray f71043a = new SparseBooleanArray(3);

    /* JADX INFO: renamed from: a */
    public static C19262z m78368a() {
        if (f71042b == null) {
            synchronized (C19262z.class) {
                try {
                    if (f71042b == null) {
                        f71042b = new C19262z();
                    }
                } finally {
                }
            }
        }
        return f71042b;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0038 A[Catch: all -> 0x0012, Exception -> 0x0041, TRY_LEAVE, TryCatch #0 {, blocks: (B:3:0x0001, B:5:0x000a, B:11:0x0015, B:14:0x0023, B:19:0x0032, B:21:0x0038, B:24:0x0041), top: B:31:0x0001 }] */
    /* JADX INFO: renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized boolean m78370b(Context context) {
        char c;
        if (this.f71043a.indexOfKey(1) >= 0) {
            return this.f71043a.get(1);
        }
        boolean z = false;
        try {
            C19260x c19260x = new C19260x(context);
            if (TextUtils.isEmpty("com.huawei.hwid")) {
                c = 3;
                String strM78361a = c19260x.m78361a();
                if (c == 1) {
                    if ("B92825C2BD5D6D6D1E7F39EECD17843B7D9016F611136B75441BC6F4D3F00F05".equalsIgnoreCase(strM78361a)) {
                        z = true;
                    }
                }
            } else {
                try {
                    c = c19260x.f71041a.getApplicationInfo("com.huawei.hwid", 0).enabled ? (char) 1 : (char) 2;
                } catch (PackageManager.NameNotFoundException unused) {
                    c = 3;
                }
                String strM78361a2 = c19260x.m78361a();
                if (c == 1) {
                }
            }
        } catch (Exception unused2) {
        }
        this.f71043a.put(1, z);
        return z;
    }

    /* JADX INFO: renamed from: a */
    public final synchronized boolean m78369a(Context context) {
        if (this.f71043a.indexOfKey(2) >= 0) {
            return this.f71043a.get(2);
        }
        boolean z = false;
        try {
            Intent intent = new Intent("com.google.android.gms.ads.identifier.service.START");
            intent.setPackage("com.google.android.gms");
            List<ResolveInfo> listQueryIntentServices = context.getPackageManager().queryIntentServices(intent, 0);
            if (listQueryIntentServices != null) {
                if (listQueryIntentServices.size() > 0) {
                    z = true;
                }
            }
        } catch (Exception unused) {
        }
        this.f71043a.put(2, z);
        return z;
    }
}
