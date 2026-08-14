package p007cj.mobile;

import android.text.TextUtils;
import p007cj.mobile.adsdk.lib.tracking.ActionTrackManager;
import p007cj.mobile.adsdk.lib.utils.C1973_a;

/* JADX INFO: renamed from: cj.mobile._d */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC1495_d implements Runnable {

    /* JADX INFO: renamed from: _a */
    public final /* synthetic */ ActionTrackManager f678_a;

    public RunnableC1495_d(ActionTrackManager actionTrackManager) {
        this.f678_a = actionTrackManager;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str = _ic.f1384_f.f1385_a;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        String strM758_a = _hr.m758_a(str.replace("__ACTION__", "launchApp").replace("__DATA__", C1973_a.m1218_b("{}")), ActionTrackManager.m1199_a(this.f678_a));
        _om _omVarM1056_a = _om.m1056_a();
        _lt _ltVar = _omVarM1056_a.f2282_b;
        if (_ltVar != null) {
            _ltVar.m908_a(strM758_a);
            return;
        }
        _lt _ltVar2 = new _lt();
        _omVarM1056_a.f2282_b = _ltVar2;
        _ltVar2.m908_a(strM758_a);
    }
}
