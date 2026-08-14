package p007cj.mobile.adsdk.lib.tracking;

import android.text.TextUtils;
import p007cj.mobile._c6;
import p007cj.mobile._hr;
import p007cj.mobile._ic;
import p007cj.mobile.adsdk.lib.tracking.ActionTrackManager;
import p007cj.mobile.adsdk.lib.utils.C1973_a;

/* JADX INFO: renamed from: cj.mobile.adsdk.lib.tracking._a */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC1967_a implements Runnable {

    /* JADX INFO: renamed from: _a */
    public final /* synthetic */ ActionTrackManager.C1966_b f2661_a;

    public RunnableC1967_a(ActionTrackManager.C1966_b c1966_b) {
        this.f2661_a = c1966_b;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str = _ic.f1384_f.f1385_a;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        new _c6(_hr.m758_a(str.replace("__ACTION__", "syncStatus").replace("__DATA__", C1973_a.m1218_b("{}")), ActionTrackManager.m1199_a(ActionTrackManager.this))).execute(new Void[0]);
    }
}
