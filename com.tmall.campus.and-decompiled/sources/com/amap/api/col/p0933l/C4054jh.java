package com.amap.api.col.p0933l;

import java.util.List;

/* JADX INFO: renamed from: com.amap.api.col.3l.jh */
/* JADX INFO: compiled from: UploadBufferBuilder.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C4054jh extends AbstractC4051je {

    /* JADX INFO: renamed from: b */
    public static C4054jh f7500b = new C4054jh();

    /* JADX INFO: renamed from: b */
    public static C4054jh m5171b() {
        return f7500b;
    }

    public C4054jh() {
        super(5120);
    }

    /* JADX INFO: renamed from: a */
    public final byte[] m5172a(byte[] bArr, byte[] bArr2, List<? extends C4058jl> list) {
        if (list == null) {
            return null;
        }
        try {
            int size = list.size();
            if (size <= 0 || bArr == null) {
                return null;
            }
            m5162a();
            int iM5202a = C4061jo.m5202a((C4099kz) this.f7498a, bArr);
            int[] iArr = new int[size];
            for (int i = 0; i < size; i++) {
                C4058jl c4058jl = list.get(i);
                iArr[i] = C4066jt.m5238a(this.f7498a, (byte) c4058jl.m5192a(), C4066jt.m5239a(this.f7498a, c4058jl.m5193b()));
            }
            this.f7498a.m5460c(C4061jo.m5201a(this.f7498a, iM5202a, bArr2 != null ? C4061jo.m5205b(this.f7498a, bArr2) : 0, C4061jo.m5203a(this.f7498a, iArr)));
            return this.f7498a.m5463c();
        } catch (Throwable th) {
            C4092ks.m5427a(th);
            return null;
        }
    }

    /* JADX INFO: renamed from: c */
    public final byte[] m5173c() {
        super.m5162a();
        try {
            this.f7498a.m5460c(C4091kr.m5413a(this.f7498a, C4090kq.m5379a(), this.f7498a.mo5169a(C4090kq.m5391f()), this.f7498a.mo5169a(C4090kq.m5385c()), (byte) C4090kq.m5405m(), this.f7498a.mo5169a(C4090kq.m5397i()), this.f7498a.mo5169a(C4090kq.m5395h()), this.f7498a.mo5169a(m5170a(C4090kq.m5393g())), this.f7498a.mo5169a(m5170a(C4090kq.m5399j())), C4089kp.m5375a(C4090kq.m5407n()), this.f7498a.mo5169a(C4090kq.m5403l()), this.f7498a.mo5169a(C4090kq.m5401k()), this.f7498a.mo5169a(C4090kq.m5387d()), this.f7498a.mo5169a(C4090kq.m5389e())));
            return this.f7498a.m5463c();
        } catch (Exception e) {
            C4092ks.m5427a(e);
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m5170a(String str) {
        return str == null ? "" : str;
    }
}
