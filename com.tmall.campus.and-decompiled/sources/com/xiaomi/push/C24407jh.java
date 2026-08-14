package com.xiaomi.push;

import com.xiaomi.push.C24396ix;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;

/* JADX INFO: renamed from: com.xiaomi.push.jh */
/* JADX INFO: loaded from: classes8.dex */
public class C24407jh extends C24396ix {

    /* JADX INFO: renamed from: b */
    public static int f77772b = 10000;

    /* JADX INFO: renamed from: c */
    public static int f77773c = 10000;

    /* JADX INFO: renamed from: d */
    public static int f77774d = 10000;

    /* JADX INFO: renamed from: e */
    public static int f77775e = 10485760;

    /* JADX INFO: renamed from: f */
    public static int f77776f = 104857600;

    /* JADX INFO: renamed from: com.xiaomi.push.jh$a */
    public static class a extends C24396ix.a {
        public a() {
            super(false, true);
        }

        public a(boolean z, boolean z2, int i) {
            super(z, z2, i);
        }

        @Override // com.xiaomi.push.C24396ix.a, com.xiaomi.push.InterfaceC24403jd
        /* JADX INFO: renamed from: a */
        public AbstractC24401jb mo85826a(AbstractC24411jl abstractC24411jl) {
            C24407jh c24407jh = new C24407jh(abstractC24411jl, ((C24396ix.a) this).f77751a, this.f77752b);
            int i = ((C24396ix.a) this).f77750a;
            if (i != 0) {
                c24407jh.m85816b(i);
            }
            return c24407jh;
        }
    }

    public C24407jh(AbstractC24411jl abstractC24411jl, boolean z, boolean z2) {
        super(abstractC24411jl, z, z2);
    }

    @Override // com.xiaomi.push.C24396ix, com.xiaomi.push.AbstractC24401jb
    /* JADX INFO: renamed from: a */
    public C24398iz mo85794a() throws C24394iv {
        byte bMo85788a = mo85788a();
        int iMo85790a = mo85790a();
        if (iMo85790a <= f77773c) {
            return new C24398iz(bMo85788a, iMo85790a);
        }
        throw new C24402jc(3, "Thrift list size " + iMo85790a + " out of range!");
    }

    @Override // com.xiaomi.push.C24396ix, com.xiaomi.push.AbstractC24401jb
    /* JADX INFO: renamed from: a */
    public C24400ja mo85795a() throws C24394iv {
        byte bMo85788a = mo85788a();
        byte bMo85788a2 = mo85788a();
        int iMo85790a = mo85790a();
        if (iMo85790a <= f77772b) {
            return new C24400ja(bMo85788a, bMo85788a2, iMo85790a);
        }
        throw new C24402jc(3, "Thrift map size " + iMo85790a + " out of range!");
    }

    @Override // com.xiaomi.push.C24396ix, com.xiaomi.push.AbstractC24401jb
    /* JADX INFO: renamed from: a */
    public C24405jf mo85796a() throws C24394iv {
        byte bMo85788a = mo85788a();
        int iMo85790a = mo85790a();
        if (iMo85790a <= f77774d) {
            return new C24405jf(bMo85788a, iMo85790a);
        }
        throw new C24402jc(3, "Thrift set size " + iMo85790a + " out of range!");
    }

    @Override // com.xiaomi.push.C24396ix, com.xiaomi.push.AbstractC24401jb
    /* JADX INFO: renamed from: a */
    public String mo85798a() throws C24394iv {
        int iMo85790a = mo85790a();
        if (iMo85790a > f77775e) {
            throw new C24402jc(3, "Thrift string size " + iMo85790a + " out of range!");
        }
        if (((AbstractC24401jb) this).f77766a.mo85841b() < iMo85790a) {
            return m85799a(iMo85790a);
        }
        try {
            String str = new String(((AbstractC24401jb) this).f77766a.mo85840a(), ((AbstractC24401jb) this).f77766a.mo85837a(), iMo85790a, "UTF-8");
            ((AbstractC24401jb) this).f77766a.mo85838a(iMo85790a);
            return str;
        } catch (UnsupportedEncodingException unused) {
            throw new C24394iv("JVM DOES NOT SUPPORT UTF-8");
        }
    }

    @Override // com.xiaomi.push.C24396ix, com.xiaomi.push.AbstractC24401jb
    /* JADX INFO: renamed from: a */
    public ByteBuffer mo85800a() throws C24394iv {
        int iMo85790a = mo85790a();
        if (iMo85790a > f77776f) {
            throw new C24402jc(3, "Thrift binary size " + iMo85790a + " out of range!");
        }
        m85818c(iMo85790a);
        if (((AbstractC24401jb) this).f77766a.mo85841b() >= iMo85790a) {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(((AbstractC24401jb) this).f77766a.mo85840a(), ((AbstractC24401jb) this).f77766a.mo85837a(), iMo85790a);
            ((AbstractC24401jb) this).f77766a.mo85838a(iMo85790a);
            return byteBufferWrap;
        }
        byte[] bArr = new byte[iMo85790a];
        ((AbstractC24401jb) this).f77766a.m85843b(bArr, 0, iMo85790a);
        return ByteBuffer.wrap(bArr);
    }
}
