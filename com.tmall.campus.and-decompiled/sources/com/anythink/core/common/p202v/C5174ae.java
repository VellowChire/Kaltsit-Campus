package com.anythink.core.common.p202v;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.util.SparseBooleanArray;
import com.anythink.core.common.p202v.C5171ab;
import java.util.List;

/* JADX INFO: renamed from: com.anythink.core.common.v.ae */
/* JADX INFO: loaded from: classes2.dex */
public class C5174ae {

    /* JADX INFO: renamed from: a */
    private static final int f17566a = 1;

    /* JADX INFO: renamed from: b */
    private static final int f17567b = 2;

    /* JADX INFO: renamed from: c */
    private static final int f17568c = 3;

    /* JADX INFO: renamed from: e */
    private static volatile C5174ae f17569e;

    /* JADX INFO: renamed from: d */
    private final SparseBooleanArray f17570d = new SparseBooleanArray(3);

    /* JADX INFO: renamed from: a */
    public static C5174ae m14319a() {
        if (f17569e == null) {
            synchronized (C5174ae.class) {
                try {
                    if (f17569e == null) {
                        f17569e = new C5174ae();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f17569e;
    }

    /* JADX INFO: renamed from: a */
    public final synchronized boolean m14320a(Context context) {
        if (this.f17570d.indexOfKey(1) >= 0) {
            return this.f17570d.get(1);
        }
        boolean z = false;
        try {
            C5171ab c5171ab = new C5171ab(context);
            C5171ab.a aVarM14290a = c5171ab.m14290a("com.huawei.hwid");
            String strM14291b = c5171ab.m14291b("com.huawei.hwid");
            if (aVarM14290a == C5171ab.a.ENABLED) {
                if ("B92825C2BD5D6D6D1E7F39EECD17843B7D9016F611136B75441BC6F4D3F00F05".equalsIgnoreCase(strM14291b)) {
                    z = true;
                }
            }
        } catch (Exception unused) {
        }
        this.f17570d.put(1, z);
        return z;
    }

    /* JADX INFO: renamed from: b */
    public final synchronized boolean m14322b(Context context) {
        if (this.f17570d.indexOfKey(2) >= 0) {
            return this.f17570d.get(2);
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
        this.f17570d.put(2, z);
        return z;
    }

    /* JADX INFO: renamed from: b */
    public final synchronized boolean m14321b() {
        if (this.f17570d.indexOfKey(3) >= 0) {
            return this.f17570d.get(3);
        }
        this.f17570d.put(3, true);
        return true;
    }
}
