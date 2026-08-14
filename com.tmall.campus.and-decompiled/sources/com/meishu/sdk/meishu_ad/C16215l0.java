package com.meishu.sdk.meishu_ad;

import android.graphics.Bitmap;
import android.widget.ImageView;
import com.meishu.sdk.core.safe.RunnableC16036l;
import com.meishu.sdk.core.utils.C16079f0;
import com.meishu.sdk.core.utils.SdkHandler;
import com.meishu.sdk.meishu_ad.nativ.NormalMediaView;

/* JADX INFO: renamed from: com.meishu.sdk.meishu_ad.l0 */
/* JADX INFO: compiled from: AdNative.java */
/* JADX INFO: loaded from: classes5.dex */
public class C16215l0 extends RunnableC16036l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ NormalMediaView f60585a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ ImageView f60586b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C16276v f60587c;

    /* JADX INFO: renamed from: com.meishu.sdk.meishu_ad.l0$a */
    /* JADX INFO: compiled from: AdNative.java */
    public class a extends RunnableC16036l {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Bitmap f60588a;

        public a(Bitmap bitmap) {
            this.f60588a = bitmap;
        }

        @Override // com.meishu.sdk.core.safe.RunnableC16036l
        public void safeRun() {
            try {
                if (this.f60588a != null) {
                    C16215l0.this.f60587c.f60867a.getApplicationContext();
                    C16215l0.this.f60586b.setImageBitmap(C16079f0.m71880a(this.f60588a, 25));
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    public C16215l0(C16276v c16276v, NormalMediaView normalMediaView, ImageView imageView) {
        this.f60587c = c16276v;
        this.f60585a = normalMediaView;
        this.f60586b = imageView;
    }

    @Override // com.meishu.sdk.core.safe.RunnableC16036l
    public void safeRun() {
        try {
            Bitmap videoThumb = this.f60585a.getVideoThumb();
            if (videoThumb != null) {
                SdkHandler.getInstance().runOnUiThread(new a(videoThumb));
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }
}
