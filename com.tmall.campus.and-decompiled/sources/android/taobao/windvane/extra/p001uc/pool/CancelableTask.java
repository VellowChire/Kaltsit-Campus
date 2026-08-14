package android.taobao.windvane.extra.p001uc.pool;

/* JADX INFO: loaded from: classes.dex */
public abstract class CancelableTask implements Runnable {
    public boolean mIsCanceled;

    public abstract void doRun();

    public abstract void onCancel();

    public void cancel() {
        this.mIsCanceled = true;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.mIsCanceled) {
            onCancel();
        } else {
            doRun();
        }
    }
}
