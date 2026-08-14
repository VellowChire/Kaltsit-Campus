package p007cj.mobile;

import android.text.TextUtils;
import com.bykv.p828vk.component.ttvideo.LiveConfigKey;
import com.taobao.accs.common.Constants;
import com.vivo.push.PushClientConstants;
import java.net.URL;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Random;
import mtopsdk.security.util.SignConstants;
import org.json.JSONObject;
import p007cj.mobile.adsdk.lib.PtgAdSdk;
import p007cj.mobile.adsdk.lib.model.AdSlot;
import p007cj.mobile.adsdk.lib.utils.C1973_a;
import p007cj.mobile.adsdk.lib.utils.TextUtil;

/* JADX INFO: loaded from: classes.dex */
public final class _lm {

    /* JADX INFO: renamed from: _a */
    public static byte[] f1803_a = {33, 12, 82};

    /* JADX INFO: renamed from: _a */
    public static String m891_a(String str, String str2, String str3) {
        return (str3 == null || str3.trim().isEmpty()) ? str : str.replaceAll(str2, C1973_a.m1218_b(str3));
    }

    /* JADX INFO: renamed from: _a */
    public static synchronized List<String> m894_a(List<String> list, Map<String, String> map, AdSlot adSlot) {
        List<String> list2;
        if (list == null) {
            return Collections.emptyList();
        }
        String sdkVersionCode = PtgAdSdk.getConfig().getSdkVersionCode();
        String strM892_a = map != null ? m892_a(map, adSlot) : "";
        long jCurrentTimeMillis = System.currentTimeMillis();
        ArrayList arrayList = new ArrayList();
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            String strM891_a = m891_a(m891_a(m891_a(it.next(), "__FTX_TS__", String.valueOf(jCurrentTimeMillis / 1000)), "__FTX_TMS__", String.valueOf(jCurrentTimeMillis)), "__SDK_VERSION__", sdkVersionCode);
            if (map != null) {
                for (Map.Entry<String, String> entry : map.entrySet()) {
                    strM891_a = m891_a(strM891_a, entry.getKey(), entry.getValue());
                }
            }
            Random random = C1973_a.f2662_a;
            if (!TextUtils.isEmpty(strM891_a) && (list2 = _ic.f1384_f.f1389_e) != null && !list2.isEmpty()) {
                try {
                    if (list2.contains(new URL(strM891_a).getHost())) {
                        strM891_a = m891_a(strM891_a, "__DATA__", strM892_a);
                    }
                } catch (Exception unused) {
                }
            }
            arrayList.add(strM891_a);
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: _a */
    public static String m892_a(Map<String, String> map, AdSlot adSlot) {
        _a7 _a7Var;
        String str;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.putOpt(SignConstants.MIDDLE_PARAM_ENV, Integer.valueOf(C1973_a.m1217_b()));
            if (adSlot != null) {
                jSONObject.putOpt("ct", Integer.valueOf(adSlot.mo1138_u()));
                _ok _okVarMo1137_t = adSlot.mo1137_t();
                if (_okVarMo1137_t != null) {
                    _oj _ojVar = _okVarMo1137_t.f2277_t;
                    if (_ojVar != null) {
                        jSONObject.putOpt("appVersion", _ojVar.m1019_a("appVersion"));
                        jSONObject.putOpt(Constants.KEY_APP_VERSION_CODE, _ojVar.m1019_a(Constants.KEY_APP_VERSION_CODE));
                        jSONObject.putOpt("mpSdkVersion", _ojVar.m1019_a("sdkVersion"));
                        jSONObject.putOpt("mpSdkVersionName", _ojVar.m1019_a("sdkVersionName"));
                    }
                    if (TextUtils.isEmpty(_okVarMo1137_t.f2270_m) && (_a7Var = _okVarMo1137_t.f2262_e) != null && !TextUtils.isEmpty(_a7Var.f231_d)) {
                        str = _okVarMo1137_t.f2262_e.f231_d;
                    } else {
                        str = _okVarMo1137_t.f2270_m;
                    }
                    jSONObject.putOpt(PushClientConstants.TAG_PKG_NAME, str);
                }
            }
            if (map != null) {
                jSONObject.putOpt("cpSx", map.get("__HW_SLOT_SCREEN_X__"));
                jSONObject.putOpt("cpSy", map.get("__HW_SLOT_SCREEN_Y__"));
                jSONObject.putOpt("cpW", map.get("__HW_W__"));
                jSONObject.putOpt("cpH", map.get("__HW_H__"));
                jSONObject.putOpt("cpDx", map.get("__HW_DOWN_X__"));
                jSONObject.putOpt("cpDy", map.get("__HW_DOWN_Y__"));
                jSONObject.putOpt("cpUx", map.get("__HW_UP_X__"));
                jSONObject.putOpt("cpUy", map.get("__HW_UP_Y__"));
                jSONObject.putOpt("cpDt", map.get("__HW_DOWN_TIME__"));
                jSONObject.putOpt("cpUt", map.get("__HW_UP_TIME__"));
                jSONObject.putOpt("cpAX", map.get("__MP_X_MAX_ACC__"));
                jSONObject.putOpt("cpAY", map.get("__MP_Y_MAX_ACC__"));
                jSONObject.putOpt("cpAZ", map.get("__MP_Z_MAX_ACC__"));
                jSONObject.putOpt("st", map.get("__MP_SPEED_ACC__"));
                jSONObject.putOpt(LiveConfigKey.STANDARD, map.get("__MP_DEGREE__"));
                jSONObject.putOpt("enh", map.get("__MP_ENH__"));
                jSONObject.putOpt("enhRea", map.get("__MP_ENH_REA__"));
                jSONObject.putOpt("enhC", map.get("__MP_ENH_C__"));
                jSONObject.putOpt("enhCRea", map.get("__MP_ENH_C_REA__"));
                jSONObject.putOpt("expCt", map.get("__MP_ENH_EXP_CT__"));
                jSONObject.putOpt("iRm", map.get("iReportM"));
            }
            return C1973_a.m1213_a(jSONObject.toString(), _oa.m1014_a());
        } catch (Exception unused) {
            return "";
        }
    }

    /* JADX INFO: renamed from: _a */
    public static synchronized List<String> m893_a(List<String> list, Map<String, String> map, C1522_f c1522_f) {
        List<String> list2;
        if (list == null) {
            return Collections.emptyList();
        }
        String sdkVersionCode = PtgAdSdk.getConfig().getSdkVersionCode();
        String strM892_a = map != null ? m892_a(map, null) : "";
        long jCurrentTimeMillis = System.currentTimeMillis();
        ArrayList arrayList = new ArrayList();
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            String strM891_a = m891_a(m891_a(m891_a(it.next(), "__FTX_TS__", String.valueOf(jCurrentTimeMillis / 1000)), "__FTX_TMS__", String.valueOf(jCurrentTimeMillis)), "__SDK_VERSION__", sdkVersionCode);
            if (map != null) {
                for (Map.Entry<String, String> entry : map.entrySet()) {
                    strM891_a = m891_a(strM891_a, entry.getKey(), entry.getValue());
                }
            }
            if (c1522_f != null && !TextUtil.isEmpty(c1522_f.f915_x)) {
                strM891_a = m891_a(strM891_a, "__WIN__PRICE__", c1522_f.f915_x);
            }
            Random random = C1973_a.f2662_a;
            if (!TextUtils.isEmpty(strM891_a) && (list2 = _ic.f1384_f.f1389_e) != null && !list2.isEmpty()) {
                try {
                    if (list2.contains(new URL(strM891_a).getHost())) {
                        strM891_a = m891_a(strM891_a, "__DATA__", strM892_a);
                    }
                } catch (Exception unused) {
                }
            }
            arrayList.add(strM891_a);
        }
        return arrayList;
    }
}
