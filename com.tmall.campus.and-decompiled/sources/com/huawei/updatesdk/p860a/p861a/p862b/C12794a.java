package com.huawei.updatesdk.p860a.p861a.p862b;

import com.huawei.updatesdk.p860a.p861a.p863c.p864a.p865a.C12796a;
import java.util.ArrayDeque;
import java.util.Queue;

/* JADX INFO: renamed from: com.huawei.updatesdk.a.a.b.a */
/* JADX INFO: loaded from: classes5.dex */
public final class C12794a {

    /* JADX INFO: renamed from: b */
    private static final C12794a f53970b = new C12794a();

    /* JADX INFO: renamed from: a */
    private final Queue<byte[]> f53971a = new ArrayDeque(0);

    private C12794a() {
    }

    /* JADX INFO: renamed from: b */
    public static C12794a m57629b() {
        return f53970b;
    }

    /* JADX INFO: renamed from: a */
    public void m57630a(byte[] bArr) {
        if (bArr.length == 65536) {
            synchronized (this.f53971a) {
                try {
                    if (this.f53971a.size() < 32 && !this.f53971a.offer(bArr)) {
                        C12796a.m57640a("ByteArrayPool", "releaseBytes false");
                    }
                } finally {
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public byte[] m57631a() {
        byte[] bArrPoll;
        synchronized (this.f53971a) {
            bArrPoll = this.f53971a.poll();
        }
        return bArrPoll == null ? new byte[65536] : bArrPoll;
    }
}
