package p007cj.mobile;

import android.text.TextUtils;
import com.vivo.push.PushClientConstants;
import org.json.JSONObject;
import p007cj.mobile.adsdk.lib.tracking.ActionTrackManager;
import p007cj.mobile.adsdk.lib.utils.C1973_a;

/* JADX INFO: renamed from: cj.mobile._c */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC1477_c implements Runnable {

    /* JADX INFO: renamed from: _a */
    public final /* synthetic */ String f434_a;

    /* JADX INFO: renamed from: _b */
    public final /* synthetic */ String f435_b;

    /* JADX INFO: renamed from: _c */
    public final /* synthetic */ ActionTrackManager f436_c;

    public RunnableC1477_c(ActionTrackManager actionTrackManager, String str, String str2) {
        this.f436_c = actionTrackManager;
        this.f434_a = str;
        this.f435_b = str2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str = _ic.f1384_f.f1385_a;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        String strReplace = str.replace("__ACTION__", "openDeep");
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("reqId", this.f434_a);
            jSONObject.putOpt(PushClientConstants.TAG_PKG_NAME, this.f435_b);
        } catch (Exception unused) {
        }
        String strM758_a = _hr.m758_a(strReplace.replace("__DATA__", C1973_a.m1218_b(jSONObject.toString())), ActionTrackManager.m1199_a(this.f436_c));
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
