package com.unionpay.p1577a;

import java.net.URL;
import java.util.HashMap;

/* JADX INFO: renamed from: com.unionpay.a.d */
/* JADX INFO: loaded from: classes8.dex */
public final class C23838d {

    /* JADX INFO: renamed from: b */
    private String f75366b;

    /* JADX INFO: renamed from: e */
    private String f75369e;

    /* JADX INFO: renamed from: a */
    private int f75365a = 0;

    /* JADX INFO: renamed from: c */
    private HashMap f75367c = null;

    /* JADX INFO: renamed from: d */
    private byte[] f75368d = null;

    public C23838d(String str) {
        this.f75366b = str;
    }

    public C23838d(String str, byte b) {
        this.f75366b = str;
    }

    /* JADX INFO: renamed from: a */
    public final URL m83179a() {
        try {
            return new URL(this.f75366b);
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m83180a(String str) {
        if (str != null) {
            this.f75368d = str.getBytes();
            this.f75369e = str;
        }
    }

    /* JADX INFO: renamed from: b */
    public final String m83181b() {
        return this.f75365a == 1 ? "POST" : "GET";
    }

    /* JADX INFO: renamed from: b */
    public final void m83182b(String str) {
        this.f75366b = str;
    }

    /* JADX INFO: renamed from: c */
    public final String m83183c() {
        return this.f75369e;
    }

    /* JADX INFO: renamed from: d */
    public final HashMap m83184d() {
        return this.f75367c;
    }
}
