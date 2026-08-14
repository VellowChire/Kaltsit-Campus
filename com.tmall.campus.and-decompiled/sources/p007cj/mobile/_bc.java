package p007cj.mobile;

import android.content.Intent;
import android.net.Uri;
import com.alipay.sdk.p048m.p085s.C3770a;
import com.meizu.cloud.pushsdk.notification.model.TimeDisplaySetting;
import java.util.concurrent.CopyOnWriteArraySet;
import org.json.JSONObject;
import p007cj.mobile.adsdk.lib.PtgAdSdk;
import p007cj.mobile.adsdk.lib.core.net.NetUtils;
import p007cj.mobile.adsdk.lib.utils.TextUtil;

/* JADX INFO: loaded from: classes.dex */
public final class _bc implements Runnable {

    /* JADX INFO: renamed from: _a */
    public final /* synthetic */ Intent f353_a;

    /* JADX INFO: renamed from: _b */
    public final /* synthetic */ _bd f354_b;

    public _bc(_bd _bdVar, Intent intent) {
        this.f354_b = _bdVar;
        this.f353_a = intent;
    }

    @Override // java.lang.Runnable
    public final void run() {
        _ly _lyVarM451_a;
        _bd _bdVar = this.f354_b;
        Intent intent = this.f353_a;
        _bdVar.getClass();
        try {
            Uri data = intent.getData();
            if (data != null && (_lyVarM451_a = _bd.m451_a(_bdVar.f355_a, data)) != null) {
                CopyOnWriteArraySet<String> copyOnWriteArraySet = _g4.f1052_h;
                if (copyOnWriteArraySet.contains(_lyVarM451_a.f1841_a)) {
                    return;
                }
                copyOnWriteArraySet.add(_lyVarM451_a.f1841_a);
                _ok _okVar = new _ok(_mw.f2030_a);
                _okVar.f2260_c = "ain";
                _oj _ojVarM1053_b = _okVar.m1053_b();
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("pkg", _lyVarM451_a.f1841_a);
                    jSONObject.put("type", _lyVarM451_a.f1843_c);
                    jSONObject.put(TimeDisplaySetting.TIME_DISPLAY_SETTING, System.currentTimeMillis());
                    jSONObject.put(C3770a.f5521w, _lyVarM451_a.f1842_b);
                    _ojVarM1053_b.f2256_a.put("ain", jSONObject);
                } catch (Exception unused) {
                }
                _ojVarM1053_b.m1040_i(PtgAdSdk.config.getMediaId());
                String strM899_a = _lt.m899_a(PtgAdSdk.config.getBaseTrackingUrl(), _okVar);
                if (TextUtil.isNotEmpty(strM899_a)) {
                    NetUtils.m1156_a(strM899_a);
                }
            }
        } catch (Exception unused2) {
        }
    }
}
