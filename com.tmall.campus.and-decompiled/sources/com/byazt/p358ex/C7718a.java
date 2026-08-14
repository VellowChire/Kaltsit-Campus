package com.byazt.p358ex;

import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: renamed from: com.byazt.ex.a */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1288, 63})
public class C7718a {

    /* JADX INFO: renamed from: a */
    public String f32913a;

    /* JADX INFO: renamed from: dt */
    public int f32914dt;

    /* JADX INFO: renamed from: i */
    public int f32915i;

    /* JADX INFO: renamed from: t */
    public long f32916t;

    /* JADX INFO: renamed from: vf */
    public String f32917vf;

    public C7718a(String str, String str2, long j) {
        this.f32914dt = -1;
        this.f32915i = -1;
        this.f32917vf = str;
        this.f32913a = str2;
        this.f32916t = j;
    }

    public C7718a(String str, String str2, long j, int i) {
        this.f32915i = -1;
        this.f32917vf = str;
        this.f32913a = str2;
        this.f32916t = j;
        this.f32914dt = i;
    }

    /* JADX INFO: renamed from: vf */
    public String m33689vf() {
        return this.f32913a;
    }

    /* JADX INFO: renamed from: a */
    public String m33685a() {
        return this.f32917vf;
    }

    /* JADX INFO: renamed from: t */
    public long m33688t() {
        return this.f32916t;
    }

    /* JADX INFO: renamed from: dt */
    public int m33686dt() {
        return this.f32914dt;
    }

    /* JADX INFO: renamed from: i */
    public int m33687i() {
        return this.f32915i;
    }

    /* JADX INFO: renamed from: vf */
    public void m33690vf(int i) {
        this.f32915i = i;
    }
}
