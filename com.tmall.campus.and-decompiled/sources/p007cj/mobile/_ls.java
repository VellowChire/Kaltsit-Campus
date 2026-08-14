package p007cj.mobile;

import android.text.TextUtils;
import org.json.JSONException;
import org.json.JSONObject;
import p007cj.mobile.adsdk.lib.PtgAdSdk;
import p007cj.mobile.adsdk.lib.core.net.NetUtils;
import p007cj.mobile.adsdk.lib.utils.Logger;

/* JADX INFO: loaded from: classes.dex */
public final class _ls implements Runnable {

    /* JADX INFO: renamed from: _a */
    public final /* synthetic */ long f1814_a;

    /* JADX INFO: renamed from: _b */
    public final /* synthetic */ _lt f1815_b;

    public _ls(_lt _ltVar, long j) {
        this.f1815_b = _ltVar;
        this.f1814_a = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str;
        String initTrackingUrl = PtgAdSdk.getConfig().getInitTrackingUrl();
        if (this.f1814_a < 0) {
            str = "TrackingManager: DoInitTracking fail, initialization is not complete";
        } else {
            if (!TextUtils.isEmpty(initTrackingUrl)) {
                if (!_om.f2280_d.compareAndSet(false, true)) {
                    Logger.m1202d("TrackingManager: DoInitTracking fail, reportUrl had report ");
                    return;
                }
                this.f1815_b.getClass();
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("sdk", _lt.m902_b());
                    jSONObject.put("device", _lt.m903_c());
                    jSONObject.put("app", _lt.m901_a());
                } catch (JSONException unused) {
                }
                try {
                    jSONObject.put("initTime", this.f1814_a);
                } catch (JSONException e) {
                    e.printStackTrace();
                }
                NetUtils.m1156_a(_lt.m900_a(initTrackingUrl, "__DATA__", jSONObject.toString()));
                return;
            }
            str = "TrackingManager: DoInitTracking fail, reportUrl is null ";
        }
        Logger.m1202d(str);
    }
}
