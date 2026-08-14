package com.byazt.p654sj;

import android.text.TextUtils;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.byazt.p357ew.C7716a;
import com.byazt.p369fl.C7789a;
import com.byazt.p369fl.C7795t;
import com.byazt.p654sj.C9938t;
import com.byazt.p675tg.InterfaceC10114vf;
import com.taobao.android.weex_framework.common.MUSConstants;
import com.taobao.android.weex_framework.util.AtomString;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.sj.dt */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 482, 71})
public class C9935dt {
    /* JADX INFO: renamed from: vf */
    public static int m47928vf(int i) {
        if (i < 0) {
            return -1;
        }
        if (i == 0) {
            return Integer.MIN_VALUE;
        }
        return i - 1;
    }

    /* JADX INFO: renamed from: vf */
    public static List<C9938t> m47932vf(String str, JSONObject jSONObject) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        try {
            JSONArray jSONArray = new JSONArray(str);
            if (jSONArray.length() <= 0) {
                return null;
            }
            for (int i = 0; i < jSONArray.length(); i++) {
                JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
                if (jSONObjectOptJSONObject != null) {
                    arrayList.add(m47931vf(jSONObjectOptJSONObject, jSONObject));
                }
            }
            return arrayList;
        } catch (JSONException e) {
            throw new RuntimeException(e);
        }
    }

    /* JADX INFO: renamed from: vf */
    public static C9938t m47931vf(JSONObject jSONObject, JSONObject jSONObject2) {
        if (jSONObject == null) {
            return null;
        }
        C9938t c9938t = new C9938t();
        c9938t.m47941a(C7795t.m34323vf(C7716a.m33684vf(jSONObject.optString("delay"), jSONObject2), 0L));
        c9938t.m47949t(C7716a.m33684vf(jSONObject.optString("name"), jSONObject2));
        c9938t.m47940a(C7795t.m34322vf(C7716a.m33684vf(jSONObject.optString("playState"), jSONObject2), 1));
        c9938t.m47952vf(Math.max(C7795t.m34323vf(C7716a.m33684vf(jSONObject.optString("duration"), jSONObject2), 0L), 0L));
        c9938t.m47951vf(C7795t.m34322vf(C7716a.m33684vf(jSONObject.optString("playCount"), jSONObject2), 1));
        c9938t.m47954vf(C7716a.m33684vf(jSONObject.optString("playDirection"), jSONObject2));
        c9938t.m47953vf(m47926t(jSONObject.optString(AtomString.ATOM_EXT_transformOrigin), jSONObject2));
        c9938t.m47942a(C7716a.m33684vf(jSONObject.optString("timingFunction", MUSConstants.LINEAR), jSONObject2));
        c9938t.m47956vf(jSONObject.optJSONObject("effect"));
        c9938t.m47955vf(m47933vf(jSONObject.optJSONArray("keyframes"), jSONObject2));
        return c9938t;
    }

    /* JADX INFO: renamed from: vf */
    public static Map<String, TreeMap<Float, String>> m47933vf(JSONArray jSONArray, JSONObject jSONObject) {
        if (jSONArray == null || jSONArray.length() <= 0) {
            return null;
        }
        HashMap map = new HashMap();
        for (int i = 0; i < jSONArray.length(); i++) {
            JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
            if (jSONObjectOptJSONObject != null) {
                float fOptDouble = (float) jSONObjectOptJSONObject.optDouble(TypedValues.CycleType.S_WAVE_OFFSET);
                Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    if (!TextUtils.equals(next, TypedValues.CycleType.S_WAVE_OFFSET)) {
                        TreeMap treeMap = (TreeMap) map.get(next);
                        if (treeMap == null) {
                            treeMap = new TreeMap();
                            map.put(next, treeMap);
                        }
                        treeMap.put(Float.valueOf(fOptDouble), m47925dt(jSONObjectOptJSONObject.optString(next), jSONObject));
                    }
                }
            }
        }
        return map;
    }

    /* JADX INFO: renamed from: dt */
    private static String m47925dt(String str, JSONObject jSONObject) {
        String strM33684vf = C7716a.m33684vf(str, jSONObject);
        if (m47927t(strM33684vf)) {
            return Arrays.toString(m47924a(strM33684vf, jSONObject));
        }
        return C7716a.m33684vf(strM33684vf, jSONObject);
    }

    /* JADX INFO: renamed from: vf */
    public static int m47929vf(String str) {
        int iHashCode = str.hashCode();
        if (iHashCode == -1408024454) {
            return str.equals("alternate") ? 2 : 1;
        }
        if (iHashCode != -1039745817) {
            return 1;
        }
        str.equals("normal");
        return 1;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0032  */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Interpolator m47923a(String str) {
        byte b;
        switch (str.hashCode()) {
            case -1965072618:
                b = !str.equals("ease_in") ? (byte) -1 : (byte) 0;
                break;
            case -1102672091:
                if (str.equals(MUSConstants.LINEAR)) {
                    b = 3;
                    break;
                }
                break;
            case -787702915:
                if (str.equals("ease_out")) {
                    b = 2;
                    break;
                }
                break;
            case 1065009829:
                if (str.equals("ease_in_out")) {
                    b = 1;
                    break;
                }
                break;
        }
        if (b == 0) {
            return new AccelerateInterpolator();
        }
        if (b == 1) {
            return new AccelerateDecelerateInterpolator();
        }
        if (b == 2) {
            return new DecelerateInterpolator();
        }
        return new LinearInterpolator();
    }

    /* JADX INFO: renamed from: a */
    public static float[] m47924a(String str, JSONObject jSONObject) {
        float[] fArr = {0.0f, 0.0f};
        JSONArray jSONArrayM34309vf = C7789a.m34309vf(jSONObject, str, null);
        if (jSONArrayM34309vf != null && jSONArrayM34309vf.length() == 2) {
            fArr[0] = (float) C7795t.m34320vf(C7716a.m33684vf(jSONArrayM34309vf.optString(0), jSONObject), 0.0d);
            fArr[1] = (float) C7795t.m34320vf(C7716a.m33684vf(jSONArrayM34309vf.optString(1), jSONObject), 0.0d);
        }
        return fArr;
    }

    /* JADX INFO: renamed from: t */
    public static boolean m47927t(String str) {
        JSONArray jSONArrayM34308vf = C7789a.m34308vf(str, (JSONArray) null);
        return jSONArrayM34308vf != null && jSONArrayM34308vf.length() > 0;
    }

    /* JADX INFO: renamed from: t */
    public static C9938t.vf m47926t(String str, JSONObject jSONObject) {
        JSONArray jSONArrayM34309vf;
        if (TextUtils.isEmpty(str) || (jSONArrayM34309vf = C7789a.m34309vf(jSONObject, str, null)) == null || jSONArrayM34309vf.length() != 2) {
            return null;
        }
        C9938t.vf vfVar = new C9938t.vf();
        vfVar.f44750vf = C7716a.m33684vf(jSONArrayM34309vf.optString(0), jSONObject);
        vfVar.f44749a = C7716a.m33684vf(jSONArrayM34309vf.optString(1), jSONObject);
        return vfVar;
    }

    /* JADX INFO: renamed from: vf */
    public static int m47930vf(String str, int i) {
        int i2 = i / 2;
        if (TextUtils.isEmpty(str)) {
            return i2;
        }
        str.hashCode();
        switch (str) {
            case "bottom":
            case "right":
                return i;
            case "center":
                return i2;
            case "top":
            case "left":
                return 0;
            default:
                if (str.endsWith("%")) {
                    try {
                        return (int) ((i * Float.parseFloat(str.substring(0, str.length() - 1))) / 100.0f);
                    } catch (NumberFormatException unused) {
                        return i2;
                    }
                }
                try {
                    return Integer.parseInt(str);
                } catch (NumberFormatException unused2) {
                    return i2;
                }
        }
    }
}
