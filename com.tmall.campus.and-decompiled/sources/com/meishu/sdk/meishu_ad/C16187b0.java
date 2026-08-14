package com.meishu.sdk.meishu_ad;

import android.graphics.Bitmap;
import com.meishu.sdk.core.safe.RunnableC16036l;
import com.meishu.sdk.core.utils.C16079f0;
import java.util.concurrent.CountDownLatch;

/* JADX INFO: renamed from: com.meishu.sdk.meishu_ad.b0 */
/* JADX INFO: compiled from: AdNative.java */
/* JADX INFO: loaded from: classes5.dex */
public class C16187b0 extends RunnableC16036l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Bitmap f60490a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ CountDownLatch f60491b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C16185a0 f60492c;

    public C16187b0(C16185a0 c16185a0, Bitmap bitmap, CountDownLatch countDownLatch) {
        this.f60492c = c16185a0;
        this.f60490a = bitmap;
        this.f60491b = countDownLatch;
    }

    @Override // com.meishu.sdk.core.safe.RunnableC16036l
    public void safeRun() {
        try {
            Bitmap bitmap = this.f60490a;
            if (bitmap != null) {
                Bitmap.Config config = bitmap.getConfig();
                Bitmap.Config config2 = Bitmap.Config.ARGB_8888;
                Bitmap bitmapCopy = config == config2 ? this.f60490a : this.f60490a.copy(config2, true);
                if (bitmapCopy != null) {
                    this.f60492c.f60477l.f60867a.getApplicationContext();
                    Bitmap bitmapM71880a = C16079f0.m71880a(bitmapCopy, 25);
                    if (bitmapM71880a != null) {
                        this.f60492c.f60475j.setImageBitmap(bitmapM71880a);
                    }
                }
            }
        } catch (Throwable th) {
            try {
                th.printStackTrace();
            } finally {
                this.f60491b.countDown();
            }
        }
    }
}
