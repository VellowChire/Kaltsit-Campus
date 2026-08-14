package p007cj.mobile.adsdk.lib.tracking;

import android.content.Context;
import android.text.TextUtils;
import com.taobao.accs.common.Constants;
import java.util.Collections;
import java.util.HashMap;
import mtopsdk.security.util.SignConstants;
import org.json.JSONObject;
import p007cj.mobile._a6;
import p007cj.mobile._c7;
import p007cj.mobile._ca;
import p007cj.mobile._hr;
import p007cj.mobile._ic;
import p007cj.mobile._lt;
import p007cj.mobile._mw;
import p007cj.mobile._o8;
import p007cj.mobile._o9;
import p007cj.mobile._oa;
import p007cj.mobile._ok;
import p007cj.mobile._om;
import p007cj.mobile.adsdk.lib.PtgAdSdk;
import p007cj.mobile.adsdk.lib.core.net.NetUtils;
import p007cj.mobile.adsdk.lib.utils.C1973_a;
import p007cj.mobile.adsdk.lib.utils.C1976_d;
import p007cj.mobile.adsdk.lib.utils.TextUtil;

/* JADX INFO: loaded from: classes.dex */
public class ActionTrackManager {

    /* JADX INFO: renamed from: _a */
    public static volatile ActionTrackManager f2656_a;

    /* JADX INFO: renamed from: cj.mobile.adsdk.lib.tracking.ActionTrackManager$_a */
    public class RunnableC1965_a implements Runnable {

        /* JADX INFO: renamed from: _a */
        public final /* synthetic */ String f2657_a;

        /* JADX INFO: renamed from: _b */
        public final /* synthetic */ long f2658_b;

        public RunnableC1965_a(String str, long j) {
            this.f2657_a = str;
            this.f2658_b = j;
        }

        @Override // java.lang.Runnable
        public final void run() {
            String str = _ic.f1384_f.f1385_a;
            if (TextUtils.isEmpty(str)) {
                return;
            }
            String strReplace = str.replace("__ACTION__", "closeAd");
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.putOpt("reqId", this.f2657_a);
                jSONObject.putOpt("time", Long.valueOf(this.f2658_b));
            } catch (Exception unused) {
            }
            String strM758_a = _hr.m758_a(strReplace.replace("__DATA__", C1973_a.m1218_b(jSONObject.toString())), ActionTrackManager.m1199_a(ActionTrackManager.this));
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

    /* JADX INFO: renamed from: cj.mobile.adsdk.lib.tracking.ActionTrackManager$_b */
    public class C1966_b extends _o8 {
        public C1966_b() {
        }
    }

    /* JADX INFO: renamed from: _a */
    public static ActionTrackManager m1198_a() {
        if (f2656_a == null) {
            synchronized (ActionTrackManager.class) {
                try {
                    if (f2656_a == null) {
                        f2656_a = new ActionTrackManager();
                    }
                } finally {
                }
            }
        }
        return f2656_a;
    }

    /* JADX INFO: renamed from: _a */
    public static HashMap m1199_a(ActionTrackManager actionTrackManager) {
        actionTrackManager.getClass();
        HashMap map = new HashMap();
        try {
            if (TextUtils.isEmpty(_a6.f227_d)) {
                try {
                    Context context = PtgAdSdk.getContext();
                    if (context != null) {
                        _a6.f227_d = context.getPackageName();
                    }
                } catch (Exception unused) {
                }
            }
            map.put("appPkgName", _a6.f227_d);
            if (TextUtils.isEmpty(_a6.f225_b)) {
                try {
                    Context context2 = PtgAdSdk.getContext();
                    if (context2 != null) {
                        _a6.f225_b = context2.getPackageManager().getPackageInfo(context2.getPackageName(), 0).versionName;
                    }
                } catch (Exception unused2) {
                }
            }
            map.put(Constants.KEY_APP_VERSION_NAME, _a6.f225_b);
            map.put("mpSdkVersionName", PtgAdSdk.getConfig().getSdkVersionName());
            map.put(SignConstants.MIDDLE_PARAM_ENV, String.valueOf(C1973_a.m1217_b()));
            map.put("support", String.valueOf(PtgAdSdk.getConfig().isSupport()));
            map.put("channel", PtgAdSdk.getConfig().getChannel());
            map.put("abiArr", C1973_a.m1211_a());
            map.put("procBit", String.valueOf(C1973_a.m1221_d()));
            _c7 _c7VarM497_c = _ca.m497_c();
            if (_c7VarM497_c != null) {
                map.put("brand", _c7VarM497_c.f454_f);
                map.put("androidId", _c7VarM497_c.f452_d);
                map.put("oaid", _c7VarM497_c.f449_a);
                map.put("gaid", _c7VarM497_c.f450_b);
            }
        } catch (Exception unused3) {
        }
        return map;
    }

    public static void simpleGet(String str) {
        try {
            _ok _okVar = new _ok(_mw.f2030_a);
            _okVar.f2260_c = str;
            String strM899_a = _lt.m899_a(PtgAdSdk.config.getBaseTrackingUrl(), _okVar);
            if (TextUtil.isNotEmpty(strM899_a)) {
                NetUtils.simpleGet(strM899_a);
            }
        } catch (Throwable unused) {
        }
    }

    public static void simplePost(String str, String str2) {
        try {
            _ok _okVar = new _ok(_mw.f2030_a);
            _okVar.f2260_c = str;
            String strM899_a = _lt.m899_a(PtgAdSdk.config.getBaseTrackingUrl(), _okVar);
            if (TextUtil.isNotEmpty(strM899_a)) {
                NetUtils.simplePost(strM899_a, C1973_a.m1213_a(str2, _oa.m1014_a()));
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: _a */
    public final void m1200_a(String str, long j) {
        C1976_d.m1230_b(new RunnableC1965_a(str, j));
    }

    /* JADX INFO: renamed from: _b */
    public final void m1201_b() {
        RunnableC1967_a runnableC1967_a;
        if (TextUtils.isEmpty(_ic.f1384_f.f1385_a)) {
            return;
        }
        _o9 _o9Var = _o9.C1685_a.f2230_a;
        C1966_b c1966_b = new C1966_b();
        synchronized (_o9Var) {
            try {
                if (_o9Var.f2229_a == null) {
                    _o9Var.f2229_a = Collections.synchronizedMap(new HashMap());
                }
                if (TextUtils.isEmpty("sync_status")) {
                    if (!TextUtils.isEmpty("sync_status")) {
                        _o9Var.f2229_a.put("sync_status", Long.valueOf(System.currentTimeMillis()));
                    }
                    runnableC1967_a = new RunnableC1967_a(c1966_b);
                } else {
                    Long l = _o9Var.f2229_a.get("sync_status");
                    long jLongValue = l == null ? 0L : l.longValue();
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    if (jCurrentTimeMillis - jLongValue > 1800000) {
                        _o9Var.f2229_a.put("sync_status", Long.valueOf(jCurrentTimeMillis));
                        runnableC1967_a = new RunnableC1967_a(c1966_b);
                    }
                }
                C1976_d.m1230_b(runnableC1967_a);
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
