package p007cj.mobile;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Handler;
import android.os.Looper;
import com.alipay.sdk.p048m.p085s.C3770a;
import com.meizu.cloud.pushsdk.notification.model.TimeDisplaySetting;
import com.ubix.ssp.open.comm.AdActivity;
import java.util.concurrent.CopyOnWriteArraySet;
import org.json.JSONObject;
import p007cj.mobile.adsdk.lib.PtgAdSdk;
import p007cj.mobile.adsdk.lib.core.net.NetUtils;
import p007cj.mobile.adsdk.lib.utils.C1973_a;
import p007cj.mobile.adsdk.lib.utils.TextUtil;

/* JADX INFO: loaded from: classes.dex */
public final class _g4 implements _a5 {

    /* JADX INFO: renamed from: _h */
    public static final CopyOnWriteArraySet<String> f1052_h = new CopyOnWriteArraySet<>();

    /* JADX INFO: renamed from: _a */
    public boolean f1053_a;

    /* JADX INFO: renamed from: _b */
    public boolean f1054_b;

    /* JADX INFO: renamed from: _d */
    public IntentFilter f1056_d;

    /* JADX INFO: renamed from: _e */
    public C1539_a f1057_e;

    /* JADX INFO: renamed from: _f */
    public boolean f1058_f;

    /* JADX INFO: renamed from: _c */
    public boolean f1055_c = true;

    /* JADX INFO: renamed from: _g */
    public Handler f1059_g = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: cj.mobile._g4$_a */
    public class C1539_a extends BroadcastReceiver {
        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            if (intent.getAction() == null || intent.getData() == null) {
                return;
            }
            String schemeSpecificPart = intent.getData().getSchemeSpecificPart();
            int i = C1973_a.m1212_a(AdActivity.INSTALL_ACTION).equals(intent.getAction()) ? 1 : C1973_a.m1212_a("YW5kcm9pZC5pbnRlbnQuYWN0aW9uLlBBQ0tBR0VfUkVQTEFDRUQ=").equals(intent.getAction()) ? 2 : 0;
            CopyOnWriteArraySet<String> copyOnWriteArraySet = _g4.f1052_h;
            if (copyOnWriteArraySet.contains(schemeSpecificPart)) {
                return;
            }
            copyOnWriteArraySet.add(schemeSpecificPart);
            _ok _okVar = new _ok(_mw.f2030_a);
            _okVar.f2260_c = "ain";
            _oj _ojVarM1053_b = _okVar.m1053_b();
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("pkg", schemeSpecificPart);
                jSONObject.put("type", i);
                jSONObject.put(TimeDisplaySetting.TIME_DISPLAY_SETTING, System.currentTimeMillis());
                jSONObject.put(C3770a.f5521w, (Object) null);
                _ojVarM1053_b.f2256_a.put("ain", jSONObject);
            } catch (Exception unused) {
            }
            _ojVarM1053_b.m1040_i(PtgAdSdk.config.getMediaId());
            String strM899_a = _lt.m899_a(PtgAdSdk.config.getBaseTrackingUrl(), _okVar);
            if (TextUtil.isNotEmpty(strM899_a)) {
                NetUtils.m1156_a(strM899_a);
            }
        }
    }

    /* JADX INFO: renamed from: cj.mobile._g4$_b */
    public static class C1540_b {

        /* JADX INFO: renamed from: _a */
        public static final _g4 f1060_a = new _g4();
    }

    @Override // p007cj.mobile._a5
    /* JADX INFO: renamed from: _a */
    public final void mo380_a() {
        this.f1055_c = true;
        m702_c();
    }

    @Override // p007cj.mobile._a5
    /* JADX INFO: renamed from: _b */
    public final void mo381_b() {
        this.f1055_c = false;
        if (this.f1057_e == null || !this.f1054_b || this.f1053_a || !this.f1058_f) {
            return;
        }
        PtgAdSdk.getContext().unregisterReceiver(this.f1057_e);
        this.f1054_b = false;
    }

    /* JADX INFO: renamed from: _c */
    public final void m702_c() {
        if (this.f1056_d == null) {
            IntentFilter intentFilter = new IntentFilter();
            this.f1056_d = intentFilter;
            intentFilter.addAction(C1973_a.m1212_a(AdActivity.INSTALL_ACTION));
            this.f1056_d.addAction(C1973_a.m1212_a("YW5kcm9pZC5pbnRlbnQuYWN0aW9uLlBBQ0tBR0VfUkVQTEFDRUQ="));
            this.f1056_d.addDataScheme("package");
        }
        if (this.f1057_e == null) {
            this.f1057_e = new C1539_a();
        }
        if ((this.f1053_a || this.f1055_c) && !this.f1054_b && this.f1058_f) {
            PtgAdSdk.getContext().getApplicationContext().registerReceiver(this.f1057_e, this.f1056_d);
            this.f1054_b = true;
        }
    }
}
