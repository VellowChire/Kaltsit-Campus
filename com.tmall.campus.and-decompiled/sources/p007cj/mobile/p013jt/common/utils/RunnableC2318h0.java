package p007cj.mobile.p013jt.common.utils;

import android.graphics.Bitmap;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import p007cj.mobile.p013jt.common.cryptor.C2149e;

/* JADX INFO: renamed from: cj.mobile.jt.common.utils.h0 */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC2318h0 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Bitmap f3272a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ RunnableC2321i0 f3273b;

    public RunnableC2318h0(RunnableC2321i0 runnableC2321i0, Bitmap bitmap) {
        this.f3273b = runnableC2321i0;
        this.f3272a = bitmap;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0046 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() throws Throwable {
        FileOutputStream fileOutputStream;
        Throwable th;
        IOException e;
        RunnableC2321i0 runnableC2321i0 = this.f3273b;
        String str = runnableC2321i0.f3276a;
        runnableC2321i0.f3280e.getClass();
        try {
            try {
                fileOutputStream = new FileOutputStream(new File(runnableC2321i0.f3280e.m1517b(), C2149e.m1317a(str)));
                try {
                    try {
                        this.f3272a.compress(Bitmap.CompressFormat.PNG, 100, fileOutputStream);
                        fileOutputStream.flush();
                        fileOutputStream.close();
                    } catch (IOException e2) {
                        e = e2;
                        e.printStackTrace();
                        if (fileOutputStream == null) {
                        } else {
                            fileOutputStream.close();
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    if (fileOutputStream != null) {
                        try {
                            fileOutputStream.close();
                        } catch (IOException unused) {
                        }
                    }
                    throw th;
                }
            } catch (IOException unused2) {
            }
        } catch (IOException e3) {
            fileOutputStream = null;
            e = e3;
        } catch (Throwable th3) {
            fileOutputStream = null;
            th = th3;
            if (fileOutputStream != null) {
            }
            throw th;
        }
    }
}
