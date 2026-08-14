package com.smartdigimkt.p1427w1;

import android.graphics.Bitmap;
import com.smartdigimkt.sdk.basead.p1406ui.animplayerview.scale.AlbumScaleMainView;

/* JADX INFO: renamed from: com.smartdigimkt.w1.c */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC19169c implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Bitmap f70601a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ AlbumScaleMainView f70602b;

    public RunnableC19169c(AlbumScaleMainView albumScaleMainView, Bitmap bitmap) {
        this.f70602b = albumScaleMainView;
        this.f70601a = bitmap;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AlbumScaleMainView albumScaleMainView = this.f70602b;
        albumScaleMainView.f69594b.setBitmapAndResize(this.f70601a, albumScaleMainView.getWidth(), this.f70602b.getHeight());
    }
}
