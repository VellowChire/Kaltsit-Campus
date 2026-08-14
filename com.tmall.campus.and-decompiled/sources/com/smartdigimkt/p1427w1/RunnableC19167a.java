package com.smartdigimkt.p1427w1;

import com.smartdigimkt.sdk.basead.p1406ui.animplayerview.scale.AlbumScaleAnimatorView;

/* JADX INFO: renamed from: com.smartdigimkt.w1.a */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC19167a implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ AlbumScaleAnimatorView f70599a;

    public RunnableC19167a(AlbumScaleAnimatorView albumScaleAnimatorView) {
        this.f70599a = albumScaleAnimatorView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AlbumScaleAnimatorView albumScaleAnimatorView = this.f70599a;
        albumScaleAnimatorView.f69578f = true;
        albumScaleAnimatorView.f69575c.start();
        this.f70599a.f69576d.setStartDelay(200L);
        this.f70599a.f69576d.start();
        this.f70599a.f69574b.setStartDelay(300L);
        this.f70599a.f69574b.start();
        AlbumScaleAnimatorView albumScaleAnimatorView2 = this.f70599a;
        albumScaleAnimatorView2.f69577e.setMainViewScale(albumScaleAnimatorView2.f69574b.getMainViewScale());
        this.f70599a.f69577e.setStartDelay(300L);
        this.f70599a.f69577e.start();
    }
}
