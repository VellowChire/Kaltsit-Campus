package com.xiaomi.push.service;

import android.annotation.SuppressLint;
import android.content.Context;
import android.net.Uri;
import android.provider.Settings;
import com.xiaomi.push.C24166ac;

/* JADX INFO: renamed from: com.xiaomi.push.service.bd */
/* JADX INFO: loaded from: classes8.dex */
public class C24470bd {

    /* JADX INFO: renamed from: a */
    public static C24470bd f78021a;

    /* JADX INFO: renamed from: a */
    public int f78022a = 0;

    /* JADX INFO: renamed from: a */
    public Context f78023a;

    public C24470bd(Context context) {
        this.f78023a = context.getApplicationContext();
    }

    /* JADX INFO: renamed from: a */
    public static C24470bd m86159a(Context context) {
        if (f78021a == null) {
            f78021a = new C24470bd(context);
        }
        return f78021a;
    }

    @SuppressLint({"NewApi"})
    /* JADX INFO: renamed from: a */
    public int m86160a() {
        int i = this.f78022a;
        if (i != 0) {
            return i;
        }
        try {
            this.f78022a = Settings.Global.getInt(this.f78023a.getContentResolver(), "device_provisioned", 0);
        } catch (Exception unused) {
        }
        return this.f78022a;
    }

    @SuppressLint({"NewApi"})
    /* JADX INFO: renamed from: a */
    public Uri m86161a() {
        return Settings.Global.getUriFor("device_provisioned");
    }

    /* JADX INFO: renamed from: a */
    public boolean m86162a() {
        String str = C24166ac.f76040a;
        return str.contains("xmsf") || str.contains("xiaomi") || str.contains("miui");
    }
}
