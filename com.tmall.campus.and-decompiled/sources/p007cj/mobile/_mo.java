package p007cj.mobile;

import android.content.Context;
import android.widget.Toast;
import java.lang.ref.WeakReference;
import org.json.JSONObject;
import p007cj.mobile.adsdk.lib.PtgAdSdk;
import p007cj.mobile.adsdk.lib.core.net.NetUtils;
import p007cj.mobile.adsdk.lib.utils.TextUtil;
import p007cj.mobile.p012fw.activity.PtgBaseVideoActivity;

/* JADX INFO: loaded from: classes.dex */
public final class _mo implements _p4 {

    /* JADX INFO: renamed from: _a */
    public final /* synthetic */ _di f2002_a;

    /* JADX INFO: renamed from: _b */
    public final /* synthetic */ PtgBaseVideoActivity f2003_b;

    /* JADX INFO: renamed from: _c */
    public final /* synthetic */ _mm f2004_c;

    public _mo(_mm _mmVar, _di _diVar, PtgBaseVideoActivity ptgBaseVideoActivity) {
        this.f2004_c = _mmVar;
        this.f2002_a = _diVar;
        this.f2003_b = ptgBaseVideoActivity;
    }

    @Override // p007cj.mobile._p4
    /* JADX INFO: renamed from: _a */
    public final void mo878_a(int i, JSONObject jSONObject) {
    }

    @Override // p007cj.mobile._p4
    /* JADX INFO: renamed from: _a */
    public final void mo968_a(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            String strOptString = jSONObject.optString("action", "");
            String strOptString2 = jSONObject.optString("dataKey", "");
            String strOptString3 = jSONObject.optString("dataValue", "");
            _ok _okVarM1046_a = _ok.m1046_a(this.f2004_c.f1972_c, strOptString);
            if (_okVarM1046_a != null) {
                _okVarM1046_a.f2277_t.m1023_a(strOptString3, strOptString2);
                String strM899_a = _lt.m899_a(PtgAdSdk.config.getBaseTrackingUrl(), _okVarM1046_a);
                if (TextUtil.isNotEmpty(strM899_a)) {
                    NetUtils.m1156_a(strM899_a);
                }
            }
            _di _diVar = this.f2002_a;
            if (_diVar.f720_d && _diVar.getVisibility() == 0) {
                this.f2002_a.m563_a();
            }
            PtgBaseVideoActivity ptgBaseVideoActivity = this.f2003_b;
            WeakReference<Toast> weakReference = _of.f2253_a;
            Context applicationContext = ptgBaseVideoActivity.getApplicationContext();
            Toast toast = _of.f2253_a.get();
            if (toast != null) {
                toast.cancel();
            }
            Toast toastMakeText = Toast.makeText(applicationContext, "提交成功，感谢您的反馈！", 1);
            toastMakeText.show();
            _of.f2253_a = new WeakReference<>(toastMakeText);
        } catch (Exception unused) {
        }
    }

    @Override // p007cj.mobile._p4
    /* JADX INFO: renamed from: _b */
    public final void mo881_b(String str) {
        _di _diVar = this.f2002_a;
        if (_diVar.f720_d && _diVar.getVisibility() == 0) {
            this.f2002_a.m563_a();
        }
    }

    @Override // p007cj.mobile._p4
    /* JADX INFO: renamed from: _g */
    public final void mo885_g() {
    }
}
