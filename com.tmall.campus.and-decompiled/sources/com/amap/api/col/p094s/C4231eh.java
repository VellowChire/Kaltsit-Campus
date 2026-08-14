package com.amap.api.col.p094s;

import android.content.Context;
import android.os.Build;
import com.taobao.android.weex_framework.common.MUSConfig;
import java.io.ByteArrayOutputStream;

/* JADX INFO: renamed from: com.amap.api.col.s.eh */
/* JADX INFO: compiled from: StatisticsHeaderDataStrategy.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C4231eh extends AbstractC4233ej {

    /* JADX INFO: renamed from: a */
    public static int f8925a = 13;

    /* JADX INFO: renamed from: b */
    public static int f8926b = 6;

    /* JADX INFO: renamed from: e */
    public Context f8927e;

    public C4231eh(Context context, AbstractC4233ej abstractC4233ej) {
        super(abstractC4233ej);
        this.f8927e = context;
    }

    @Override // com.amap.api.col.p094s.AbstractC4233ej
    /* JADX INFO: renamed from: a */
    public final byte[] mo6547a(byte[] bArr) {
        byte[] bArrM6550a = m6550a(this.f8927e);
        byte[] bArr2 = new byte[bArrM6550a.length + bArr.length];
        System.arraycopy(bArrM6550a, 0, bArr2, 0, bArrM6550a.length);
        System.arraycopy(bArr, 0, bArr2, bArrM6550a.length, bArr.length);
        return bArr2;
    }

    /* JADX INFO: renamed from: a */
    public static byte[] m6550a(Context context) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] byteArray = new byte[0];
        try {
            try {
                C4174cd.m6158a(byteArrayOutputStream, "1.2." + f8925a + "." + f8926b);
                C4174cd.m6158a(byteArrayOutputStream, MUSConfig.ANDROID);
                C4174cd.m6158a(byteArrayOutputStream, C4165bv.m6034g());
                C4174cd.m6158a(byteArrayOutputStream, C4165bv.m6029d());
                C4174cd.m6158a(byteArrayOutputStream, C4165bv.m6037h(context));
                C4174cd.m6158a(byteArrayOutputStream, Build.MANUFACTURER);
                C4174cd.m6158a(byteArrayOutputStream, Build.MODEL);
                C4174cd.m6158a(byteArrayOutputStream, Build.DEVICE);
                C4174cd.m6158a(byteArrayOutputStream, C4165bv.m6050r(context));
                C4174cd.m6158a(byteArrayOutputStream, C4161br.m5922c(context));
                C4174cd.m6158a(byteArrayOutputStream, C4161br.m5923d(context));
                C4174cd.m6158a(byteArrayOutputStream, C4161br.m5925f(context));
                byteArrayOutputStream.write(new byte[]{0});
                byteArray = byteArrayOutputStream.toByteArray();
                byteArrayOutputStream.close();
            } catch (Throwable th) {
                th.printStackTrace();
            }
        } catch (Throwable th2) {
            try {
                C4198da.m6321c(th2, "sm", "gh");
                byteArrayOutputStream.close();
            } catch (Throwable th3) {
                try {
                    byteArrayOutputStream.close();
                } catch (Throwable th4) {
                    th4.printStackTrace();
                }
                throw th3;
            }
        }
        return byteArray;
    }
}
