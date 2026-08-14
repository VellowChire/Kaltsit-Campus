package p007cj.mobile.p013jt.common.utils;

/* JADX INFO: renamed from: cj.mobile.jt.common.utils.a1 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractRunnableC2298a1 implements Runnable {
    /* JADX INFO: renamed from: a */
    public abstract void mo1463a();

    @Override // java.lang.Runnable
    public final void run() {
        try {
            mo1463a();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
