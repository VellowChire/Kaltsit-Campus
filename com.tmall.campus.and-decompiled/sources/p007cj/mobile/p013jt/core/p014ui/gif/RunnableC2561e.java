package p007cj.mobile.p013jt.core.p014ui.gif;

import android.graphics.Bitmap;

/* JADX INFO: renamed from: cj.mobile.jt.core.ui.gif.e */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC2561e implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ RunnableC2567k f3989a;

    public RunnableC2561e(RunnableC2567k runnableC2567k) {
        this.f3989a = runnableC2567k;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Bitmap bitmap = this.f3989a.f3993b;
        if (bitmap == null || bitmap.isRecycled()) {
            return;
        }
        RunnableC2567k runnableC2567k = this.f3989a;
        runnableC2567k.setImageBitmap(runnableC2567k.f3993b);
    }
}
