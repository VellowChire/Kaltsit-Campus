package p007cj.mobile;

import p007cj.mobile.adsdk.lib.interf.PtgAppDownloadListener;

/* JADX INFO: loaded from: classes.dex */
public final class _cz implements Runnable {

    /* JADX INFO: renamed from: _a */
    public final /* synthetic */ String f676_a;

    /* JADX INFO: renamed from: _b */
    public final /* synthetic */ String f677_b;

    public _cz(String str, String str2) {
        this.f676_a = str;
        this.f677_b = str2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (!_cv.f651_c.get() || _cv.f650_b.get()) {
            _cv.f651_c.set(true);
            _cv.f650_b.set(false);
            PtgAppDownloadListener ptgAppDownloadListenerM540_a = _cv.m540_a(this.f676_a);
            if (ptgAppDownloadListenerM540_a != null) {
                ptgAppDownloadListenerM540_a.onInstalled(this.f677_b);
            }
        }
    }
}
