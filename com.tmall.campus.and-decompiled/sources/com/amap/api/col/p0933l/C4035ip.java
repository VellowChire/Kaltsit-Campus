package com.amap.api.col.p0933l;

import android.content.Context;
import android.os.Build;
import com.taobao.android.weex_framework.common.MUSConfig;
import java.io.ByteArrayOutputStream;

/* JADX INFO: renamed from: com.amap.api.col.3l.ip */
/* JADX INFO: compiled from: StatisticsHeaderDataStrategy.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C4035ip extends AbstractC4037ir {

    /* JADX INFO: renamed from: a */
    public static int f7436a = 13;

    /* JADX INFO: renamed from: b */
    public static int f7437b = 6;

    /* JADX INFO: renamed from: e */
    public Context f7438e;

    public C4035ip(Context context, AbstractC4037ir abstractC4037ir) {
        super(abstractC4037ir);
        this.f7438e = context;
    }

    @Override // com.amap.api.col.p0933l.AbstractC4037ir
    /* JADX INFO: renamed from: a */
    public final byte[] mo5106a(byte[] bArr) {
        byte[] bArrM5109a = m5109a(this.f7438e);
        byte[] bArr2 = new byte[bArrM5109a.length + bArr.length];
        System.arraycopy(bArrM5109a, 0, bArr2, 0, bArrM5109a.length);
        System.arraycopy(bArr, 0, bArr2, bArrM5109a.length, bArr.length);
        return bArr2;
    }

    /* JADX INFO: renamed from: a */
    public static byte[] m5109a(Context context) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] byteArray = new byte[0];
        try {
            try {
                C3957fs.m4533a(byteArrayOutputStream, "1.2." + f7436a + "." + f7437b);
                C3957fs.m4533a(byteArrayOutputStream, MUSConfig.ANDROID);
                C3957fs.m4533a(byteArrayOutputStream, C3948fj.m4409g());
                C3957fs.m4533a(byteArrayOutputStream, C3948fj.m4404d());
                C3957fs.m4533a(byteArrayOutputStream, C3948fj.m4411h(context));
                C3957fs.m4533a(byteArrayOutputStream, Build.MANUFACTURER);
                C3957fs.m4533a(byteArrayOutputStream, Build.MODEL);
                C3957fs.m4533a(byteArrayOutputStream, Build.DEVICE);
                C3957fs.m4533a(byteArrayOutputStream, C3948fj.m4430w(context));
                C3957fs.m4533a(byteArrayOutputStream, C3945fg.m4290c(context));
                C3957fs.m4533a(byteArrayOutputStream, C3945fg.m4291d(context));
                C3957fs.m4533a(byteArrayOutputStream, C3945fg.m4293f(context));
                byteArrayOutputStream.write(new byte[]{0});
                byteArray = byteArrayOutputStream.toByteArray();
                byteArrayOutputStream.close();
            } catch (Throwable th) {
                th.printStackTrace();
            }
        } catch (Throwable th2) {
            try {
                C3987gv.m4789b(th2, "sm", "gh");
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
