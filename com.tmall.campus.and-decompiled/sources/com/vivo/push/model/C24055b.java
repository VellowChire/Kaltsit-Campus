package com.vivo.push.model;

import android.text.TextUtils;
import com.alipay.sdk.p048m.p087u.C3781i;

/* JADX INFO: renamed from: com.vivo.push.model.b */
/* JADX INFO: compiled from: PushPackageInfo.java */
/* JADX INFO: loaded from: classes8.dex */
public final class C24055b {

    /* JADX INFO: renamed from: a */
    private String f75767a;

    /* JADX INFO: renamed from: d */
    private String f75770d;

    /* JADX INFO: renamed from: b */
    private long f75768b = -1;

    /* JADX INFO: renamed from: c */
    private int f75769c = -1;

    /* JADX INFO: renamed from: e */
    private boolean f75771e = false;

    /* JADX INFO: renamed from: f */
    private boolean f75772f = false;

    public C24055b(String str) {
        if (TextUtils.isEmpty(str)) {
            throw new IllegalAccessError("PushPackageInfo need a non-null pkgName.");
        }
        this.f75767a = str;
    }

    /* JADX INFO: renamed from: a */
    public final String m83552a() {
        return this.f75767a;
    }

    /* JADX INFO: renamed from: b */
    public final long m83557b() {
        return this.f75768b;
    }

    /* JADX INFO: renamed from: a */
    public final void m83554a(long j) {
        this.f75768b = j;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m83559c() {
        return this.f75771e;
    }

    /* JADX INFO: renamed from: a */
    public final void m83556a(boolean z) {
        this.f75771e = z;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m83560d() {
        return this.f75772f;
    }

    /* JADX INFO: renamed from: b */
    public final void m83558b(boolean z) {
        this.f75772f = z;
    }

    /* JADX INFO: renamed from: a */
    public final void m83553a(int i) {
        this.f75769c = i;
    }

    /* JADX INFO: renamed from: a */
    public final void m83555a(String str) {
        this.f75770d = str;
    }

    public final String toString() {
        return "PushPackageInfo{mPackageName=" + this.f75767a + ", mPushVersion=" + this.f75768b + ", mPackageVersion=" + this.f75769c + ", mInBlackList=" + this.f75771e + ", mPushEnable=" + this.f75772f + C3781i.f5608d;
    }
}
