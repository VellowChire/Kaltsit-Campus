package com.amap.api.col.p0933l;

import android.text.TextUtils;
import java.util.Vector;

/* JADX INFO: renamed from: com.amap.api.col.3l.ge */
/* JADX INFO: compiled from: LogMemCacher.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C3970ge {

    /* JADX INFO: renamed from: b */
    public static int f7015b = 100;

    /* JADX INFO: renamed from: d */
    public static int f7016d = 10000;

    /* JADX INFO: renamed from: a */
    public Vector<C3967gb> f7017a;

    /* JADX INFO: renamed from: c */
    public int f7018c;

    /* JADX INFO: renamed from: e */
    public int f7019e;

    public C3970ge() {
        this.f7019e = 0;
        this.f7018c = 10;
        this.f7017a = new Vector<>();
    }

    public C3970ge(byte b) {
        this.f7018c = f7015b;
        this.f7019e = 0;
        this.f7017a = new Vector<>();
    }

    /* JADX INFO: renamed from: a */
    public final synchronized boolean m4685a(String str) {
        if (str == null) {
            return false;
        }
        if (this.f7017a.size() >= this.f7018c) {
            return true;
        }
        return this.f7019e + str.getBytes().length > f7016d;
    }

    /* JADX INFO: renamed from: a */
    public final Vector<C3967gb> m4683a() {
        return this.f7017a;
    }

    /* JADX INFO: renamed from: b */
    public final synchronized void m4686b() {
        this.f7017a.clear();
        this.f7019e = 0;
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m4684a(C3967gb c3967gb) {
        if (c3967gb != null) {
            if (!TextUtils.isEmpty(c3967gb.m4647b())) {
                this.f7017a.add(c3967gb);
                this.f7019e += c3967gb.m4647b().getBytes().length;
            }
        }
    }
}
