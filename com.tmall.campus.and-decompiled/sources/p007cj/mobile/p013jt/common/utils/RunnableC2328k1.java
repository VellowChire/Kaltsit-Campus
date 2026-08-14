package p007cj.mobile.p013jt.common.utils;

import android.os.Handler;
import com.alipay.sdk.p048m.p087u.C3774b;
import p007cj.mobile.p013jt.common.log.C2168a;

/* JADX INFO: renamed from: cj.mobile.jt.common.utils.k1 */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC2328k1 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ ViewTreeObserverOnGlobalLayoutListenerC2331l1 f3293a;

    public RunnableC2328k1(ViewTreeObserverOnGlobalLayoutListenerC2331l1 viewTreeObserverOnGlobalLayoutListenerC2331l1) {
        this.f3293a = viewTreeObserverOnGlobalLayoutListenerC2331l1;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ViewTreeObserverOnGlobalLayoutListenerC2331l1 viewTreeObserverOnGlobalLayoutListenerC2331l1 = this.f3293a;
        if (viewTreeObserverOnGlobalLayoutListenerC2331l1.f3300f || !viewTreeObserverOnGlobalLayoutListenerC2331l1.f3304j) {
            return;
        }
        int i = viewTreeObserverOnGlobalLayoutListenerC2331l1.f3295a;
        if (((long) i) * viewTreeObserverOnGlobalLayoutListenerC2331l1.f3305k >= C3774b.f5560a) {
            boolean zM1541a = C2337n1.m1541a(viewTreeObserverOnGlobalLayoutListenerC2331l1.f3298d);
            C2168a.m1335a("check polling " + this.f3293a.f3295a + "; currentState " + zM1541a);
            this.f3293a.f3299e.mo1533a(zM1541a, true);
            return;
        }
        viewTreeObserverOnGlobalLayoutListenerC2331l1.f3295a = i + 1;
        viewTreeObserverOnGlobalLayoutListenerC2331l1.m1530a();
        ViewTreeObserverOnGlobalLayoutListenerC2331l1 viewTreeObserverOnGlobalLayoutListenerC2331l12 = this.f3293a;
        Handler handler = viewTreeObserverOnGlobalLayoutListenerC2331l12.f3302h;
        if (handler != null) {
            handler.postDelayed(this, viewTreeObserverOnGlobalLayoutListenerC2331l12.f3305k);
        }
    }
}
