package com.xiaomi.push;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.zip.GZIPInputStream;

/* JADX INFO: renamed from: com.xiaomi.push.fe */
/* JADX INFO: loaded from: classes8.dex */
public class C24296fe {

    /* JADX INFO: renamed from: a */
    public static final byte[] f76646a = {80, 85, 83, 72};

    /* JADX INFO: renamed from: a */
    public byte f76647a;

    /* JADX INFO: renamed from: a */
    public int f76648a;

    /* JADX INFO: renamed from: a */
    public short f76649a;

    /* JADX INFO: renamed from: b */
    public byte[] f76650b;

    /* JADX INFO: renamed from: com.xiaomi.push.fe$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        public static final c f76651a = new c();

        /* JADX INFO: renamed from: a */
        public static final d f76652a = new d();

        /* JADX INFO: renamed from: a */
        public static byte[] m84860a(byte[] bArr) {
            return m84861a(bArr, f76652a);
        }

        /* JADX INFO: renamed from: a */
        public static byte[] m84861a(byte[] bArr, b bVar) {
            if (!C24296fe.m84857a(bArr)) {
                return bArr;
            }
            C24296fe c24296feM84856a = C24296fe.m84856a(bArr);
            return (c24296feM84856a.f76647a == 0 || c24296feM84856a.f76647a != bVar.mo84862a()) ? c24296feM84856a.f76650b : bVar.mo84863a(c24296feM84856a.f76650b, c24296feM84856a.f76648a);
        }
    }

    /* JADX INFO: renamed from: com.xiaomi.push.fe$b */
    public interface b {
        /* JADX INFO: renamed from: a */
        byte mo84862a();

        /* JADX INFO: renamed from: a */
        byte[] mo84863a(byte[] bArr, int i);
    }

    /* JADX INFO: renamed from: com.xiaomi.push.fe$c */
    public static final class c {
    }

    /* JADX INFO: renamed from: com.xiaomi.push.fe$d */
    public static final class d implements b {
        @Override // com.xiaomi.push.C24296fe.b
        /* JADX INFO: renamed from: a */
        public byte mo84862a() {
            return (byte) 2;
        }

        @Override // com.xiaomi.push.C24296fe.b
        /* JADX INFO: renamed from: a */
        public byte[] mo84863a(byte[] bArr, int i) throws Throwable {
            GZIPInputStream gZIPInputStream = null;
            try {
                GZIPInputStream gZIPInputStream2 = new GZIPInputStream(new ByteArrayInputStream(bArr), i);
                try {
                    byte[] bArr2 = new byte[i];
                    gZIPInputStream2.read(bArr2);
                    try {
                        gZIPInputStream2.close();
                    } catch (IOException unused) {
                    }
                    return bArr2;
                } catch (IOException unused2) {
                    gZIPInputStream = gZIPInputStream2;
                    if (gZIPInputStream != null) {
                        try {
                            gZIPInputStream.close();
                        } catch (IOException unused3) {
                        }
                    }
                    return bArr;
                } catch (Throwable th) {
                    th = th;
                    gZIPInputStream = gZIPInputStream2;
                    if (gZIPInputStream != null) {
                        try {
                            gZIPInputStream.close();
                        } catch (IOException unused4) {
                        }
                    }
                    throw th;
                }
            } catch (IOException unused5) {
            } catch (Throwable th2) {
                th = th2;
            }
        }
    }

    public C24296fe(byte b2, int i, byte[] bArr) {
        this((short) 1, b2, i, bArr);
    }

    public C24296fe(short s, byte b2, int i, byte[] bArr) {
        this.f76649a = s;
        this.f76647a = b2;
        this.f76648a = i;
        this.f76650b = bArr;
    }

    /* JADX INFO: renamed from: a */
    public static C24296fe m84854a(byte b2, int i, byte[] bArr) {
        return new C24296fe(b2, i, bArr);
    }

    /* JADX INFO: renamed from: a */
    public static C24296fe m84855a(short s, byte b2, int i, byte[] bArr) {
        return new C24296fe(s, b2, i, bArr);
    }

    /* JADX INFO: renamed from: a */
    public static C24296fe m84856a(byte[] bArr) {
        if (!m84857a(bArr)) {
            return m84854a((byte) 0, bArr.length, bArr);
        }
        ByteBuffer byteBufferOrder = ByteBuffer.wrap(bArr).order(ByteOrder.BIG_ENDIAN);
        byteBufferOrder.getInt();
        short s = byteBufferOrder.getShort();
        byte b2 = byteBufferOrder.get();
        int i = byteBufferOrder.getInt();
        byte[] bArr2 = new byte[byteBufferOrder.getInt()];
        byteBufferOrder.get(bArr2);
        return m84855a(s, b2, i, bArr2);
    }

    /* JADX INFO: renamed from: a */
    public static boolean m84857a(byte[] bArr) {
        byte[] bArr2 = f76646a;
        return m84858a(bArr2, bArr, bArr2.length);
    }

    /* JADX INFO: renamed from: a */
    public static boolean m84858a(byte[] bArr, byte[] bArr2, int i) {
        if (bArr.length < i || bArr2.length < i) {
            return false;
        }
        for (int i2 = 0; i2 < i; i2++) {
            if (bArr[i2] != bArr2[i2]) {
                return false;
            }
        }
        return true;
    }
}
