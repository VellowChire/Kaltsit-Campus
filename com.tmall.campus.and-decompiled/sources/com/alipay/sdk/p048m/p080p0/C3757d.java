package com.alipay.sdk.p048m.p080p0;

import android.database.ContentObserver;
import android.util.Log;

/* JADX INFO: renamed from: com.alipay.sdk.m.p0.d */
/* JADX INFO: loaded from: classes2.dex */
public class C3757d extends ContentObserver {

    /* JADX INFO: renamed from: d */
    public static final String f5471d = "VMS_IDLG_SDK_Observer";

    /* JADX INFO: renamed from: a */
    public String f5472a;

    /* JADX INFO: renamed from: b */
    public int f5473b;

    /* JADX INFO: renamed from: c */
    public C3756c f5474c;

    public C3757d(C3756c c3756c, int i, String str) {
        super(null);
        this.f5474c = c3756c;
        this.f5473b = i;
        this.f5472a = str;
    }

    @Override // android.database.ContentObserver
    public void onChange(boolean z) {
        C3756c c3756c = this.f5474c;
        if (c3756c != null) {
            c3756c.m2836a(this.f5473b, this.f5472a);
        } else {
            Log.e(f5471d, "mIdentifierIdClient is null");
        }
    }
}
