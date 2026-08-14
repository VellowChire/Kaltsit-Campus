package com.meishu.sdk.platform.p1179ms.recycler;

import android.graphics.Bitmap;
import android.media.MediaMetadataRetriever;
import android.text.TextUtils;
import android.widget.ImageView;
import com.meishu.sdk.core.AdSdk;
import com.meishu.sdk.core.safe.RunnableC16036l;
import com.meishu.sdk.core.utils.C16079f0;
import com.meishu.sdk.core.utils.SdkHandler;

/* JADX INFO: renamed from: com.meishu.sdk.platform.ms.recycler.o */
/* JADX INFO: compiled from: MeishuRecyclerAdDataAdapter.java */
/* JADX INFO: loaded from: classes5.dex */
public class C16498o extends RunnableC16036l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ ImageView f61363a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C16495l f61364b;

    /* JADX INFO: renamed from: com.meishu.sdk.platform.ms.recycler.o$a */
    /* JADX INFO: compiled from: MeishuRecyclerAdDataAdapter.java */
    public class a extends RunnableC16036l {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Bitmap f61365a;

        public a(Bitmap bitmap) {
            this.f61365a = bitmap;
        }

        @Override // com.meishu.sdk.core.safe.RunnableC16036l
        public void safeRun() {
            try {
                Bitmap bitmap = this.f61365a;
                if (bitmap != null) {
                    Bitmap.Config config = bitmap.getConfig();
                    Bitmap.Config config2 = Bitmap.Config.ARGB_8888;
                    Bitmap bitmapCopy = config == config2 ? this.f61365a : this.f61365a.copy(config2, true);
                    if (bitmapCopy != null) {
                        AdSdk.getContext();
                        Bitmap bitmapM71880a = C16079f0.m71880a(bitmapCopy, 25);
                        if (bitmapM71880a != null) {
                            C16498o.this.f61363a.setImageBitmap(bitmapM71880a);
                        }
                    }
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    public C16498o(C16495l c16495l, ImageView imageView) {
        this.f61364b = c16495l;
        this.f61363a = imageView;
    }

    @Override // com.meishu.sdk.core.safe.RunnableC16036l
    public void safeRun() {
        Bitmap frameAtTime;
        try {
            try {
            } catch (Throwable th) {
                th.printStackTrace();
            }
            if (TextUtils.isEmpty(this.f61364b.getVideoUrl())) {
                frameAtTime = null;
            } else {
                MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
                mediaMetadataRetriever.setDataSource(this.f61364b.getVideoUrl());
                frameAtTime = mediaMetadataRetriever.getFrameAtTime();
            }
            if (frameAtTime != null) {
                SdkHandler.getInstance().runOnUiThread(new a(frameAtTime));
            }
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }
}
