package com.alipay.sdk.p048m.p063h;

import com.alipay.sdk.p048m.p061g.C3693a;
import com.alipay.sdk.p048m.p061g.C3695c;

/* JADX INFO: renamed from: com.alipay.sdk.m.h.a */
/* JADX INFO: loaded from: classes2.dex */
public class C3698a extends C3693a {

    /* JADX INFO: renamed from: d */
    public static final /* synthetic */ boolean f5012d = true;

    public C3698a(byte[] bArr) {
        super(bArr);
    }

    /* JADX INFO: renamed from: a */
    public static C3698a m2535a(String str, long j, AbstractC3699b abstractC3699b, short s, AbstractC3702e abstractC3702e) throws Exception {
        byte[] bArrM2523a = C3695c.m2523a((byte) 1);
        boolean z = f5012d;
        if (!z && bArrM2523a.length != 1) {
            throw new AssertionError();
        }
        byte[] bArrM2525a = C3695c.m2525a(str.charAt(0), str.charAt(1));
        if (!z && bArrM2525a.length != 2) {
            throw new AssertionError();
        }
        byte[] bArrM2527a = C3695c.m2527a(j);
        if (!z && bArrM2527a.length != 8) {
            throw new AssertionError();
        }
        byte[] bArrM2531b = C3695c.m2531b();
        if (!z && bArrM2531b.length != 2) {
            throw new AssertionError();
        }
        abstractC3699b.mo2537a();
        byte[] bArrM2523a2 = C3695c.m2523a(abstractC3699b.f5015a);
        if (!z && bArrM2523a2.length != 1) {
            throw new AssertionError();
        }
        byte[] bArrM2523a3 = C3695c.m2523a(abstractC3699b.f5016b);
        if (!z && bArrM2523a3.length != 1) {
            throw new AssertionError();
        }
        byte[] bArr = (byte[]) abstractC3699b.f5017c.clone();
        if (!z && bArr.length != (abstractC3699b.f5016b & 255)) {
            throw new AssertionError();
        }
        byte[] bArrM2528a = C3695c.m2528a(s);
        if (!z && bArrM2528a.length != 2) {
            throw new AssertionError();
        }
        byte[] bArrM2531b2 = C3695c.m2531b();
        if (!z && bArrM2531b2.length != 2) {
            throw new AssertionError();
        }
        abstractC3702e.mo2538a();
        byte[] bArrM2523a4 = C3695c.m2523a(abstractC3702e.f5019a);
        if (!z && bArrM2523a4.length != 1) {
            throw new AssertionError();
        }
        byte[] bArr2 = (byte[]) abstractC3702e.f5020b.clone();
        if (!z && bArr2.length != (abstractC3702e.f5019a & 255)) {
            throw new AssertionError();
        }
        byte[] bArrM2532c = C3695c.m2532c();
        if (z || bArrM2532c.length == 4) {
            return new C3698a(C3695c.m2529a(bArrM2523a, bArrM2525a, bArrM2527a, bArrM2531b, bArrM2523a2, bArrM2523a3, bArr, bArrM2528a, bArrM2531b2, bArrM2523a4, bArr2, bArrM2532c));
        }
        throw new AssertionError();
    }

    /* JADX INFO: renamed from: c */
    public static C3698a m2536c() {
        try {
            return m2535a(C3693a.f5001c, 0L, new C3700c(""), (short) 0, new C3703f());
        } catch (Exception unused) {
            return null;
        }
    }
}
