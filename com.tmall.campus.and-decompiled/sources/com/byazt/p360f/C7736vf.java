package com.byazt.p360f;

import android.content.Context;
import android.content.ContextWrapper;
import android.os.Build;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.byazt.p505ln.C8826qa;
import com.byazt.p620r.C9698w;
import com.byazt.p675tg.InterfaceC10114vf;
import java.lang.reflect.Field;
import java.util.HashMap;
import mtopsdk.common.util.SymbolExpUtil;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.f.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 85, 16})
public class C7736vf {

    /* JADX INFO: renamed from: vf */
    public static final HashMap<String, C9698w.vf> f33000vf = new HashMap<>();

    /* JADX INFO: renamed from: vf */
    public static boolean m33809vf(JSONArray jSONArray, String str) {
        if (jSONArray != null && !TextUtils.isEmpty(str)) {
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
                if (jSONObjectOptJSONObject != null && str.equals(jSONObjectOptJSONObject.optString("type")) && m33811vf(jSONObjectOptJSONObject)) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m33811vf(JSONObject jSONObject) {
        if (jSONObject == null) {
            return false;
        }
        return m33805a(jSONObject) && m33808vf(jSONObject.optJSONArray("device_requirements")) && m33806t(jSONObject);
    }

    /* JADX INFO: renamed from: a */
    public static boolean m33805a(JSONObject jSONObject) {
        if (jSONObject == null) {
            return true;
        }
        int i = Build.VERSION.SDK_INT;
        String strOptString = jSONObject.optString("allow_os_api_range");
        int iOptInt = jSONObject.optInt("min_os_api", -1);
        if (TextUtils.isEmpty(strOptString)) {
            return iOptInt <= 0 || i >= iOptInt;
        }
        try {
            String[] strArrSplit = strOptString.split("[-,]");
            for (int i2 = 0; i2 < strArrSplit.length; i2 += 2) {
                int i3 = Integer.parseInt(strArrSplit[i2]);
                int i4 = Integer.parseInt(strArrSplit[i2 + 1]);
                if (i >= i3 && i <= i4) {
                    return true;
                }
            }
        } catch (Exception e) {
            C8826qa.m41139vf(e);
        }
        return false;
    }

    /* JADX INFO: renamed from: t */
    public static boolean m33806t(JSONObject jSONObject) {
        return jSONObject == null || C7737w.m33823vf() || jSONObject.optInt("scy_mode") != 1;
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m33808vf(JSONArray jSONArray) {
        int length;
        if (jSONArray == null || (length = jSONArray.length()) == 0) {
            return true;
        }
        boolean zM33810vf = false;
        for (int i = 0; i < length; i++) {
            JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
            if (jSONObjectOptJSONObject != null) {
                String strOptString = jSONObjectOptJSONObject.optString("package_names");
                JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("version_allow");
                JSONArray jSONArrayOptJSONArray2 = jSONObjectOptJSONObject.optJSONArray("version_block");
                String strOptString2 = jSONObjectOptJSONObject.optString("allow_version_range");
                if (TextUtils.isEmpty(strOptString)) {
                    return false;
                }
                for (String strM33783fo : strOptString.split(SymbolExpUtil.SYMBOL_COMMA)) {
                    if ("market".equals(strM33783fo)) {
                        strM33783fo = C7734i.m33783fo();
                    }
                    C9698w.vf vfVarM33803a = m33803a(strM33783fo);
                    if (vfVarM33803a != null && !(zM33810vf = m33810vf(jSONArrayOptJSONArray, jSONArrayOptJSONArray2, strOptString2, vfVarM33803a))) {
                        return false;
                    }
                }
            }
        }
        return zM33810vf;
    }

    /* JADX INFO: renamed from: vf */
    private static boolean m33810vf(JSONArray jSONArray, JSONArray jSONArray2, String str, @NonNull C9698w.vf vfVar) {
        String strM46503mj = vfVar.m46503mj();
        int iM46511w = vfVar.m46511w();
        String str2 = iM46511w + "_" + strM46503mj;
        if (!TextUtils.isEmpty(str)) {
            try {
                String[] strArrSplit = str.split("[-,]");
                for (int i = 0; i < strArrSplit.length; i += 2) {
                    int i2 = Integer.parseInt(strArrSplit[i]);
                    int i3 = Integer.parseInt(strArrSplit[i + 1]);
                    if (iM46511w >= i2 && iM46511w <= i3) {
                        return true;
                    }
                }
            } catch (Exception e) {
                C8826qa.m41139vf(e);
            }
        } else if (jSONArray != null && jSONArray.length() > 0) {
            if (m33804a(jSONArray, str2)) {
                return true;
            }
        } else if (jSONArray2 != null && jSONArray2.length() > 0 && !m33804a(jSONArray2, str2)) {
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    private static boolean m33804a(JSONArray jSONArray, String str) {
        if (jSONArray != null && str != null) {
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                if (str.equalsIgnoreCase(jSONArray.optString(i).trim())) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    private static C9698w.vf m33803a(String str) {
        HashMap<String, C9698w.vf> map = f33000vf;
        if (map.containsKey(str)) {
            C9698w.vf vfVar = map.get(str);
            if (vfVar != null) {
                return vfVar;
            }
            return null;
        }
        C9698w.vf vfVarM46494a = C9698w.m46494a(str);
        map.put(str, vfVarM46494a);
        if (vfVarM46494a != null) {
            return vfVarM46494a;
        }
        return null;
    }

    /* JADX INFO: renamed from: vf */
    public static C9698w.vf m33807vf(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            if (!TextUtils.isEmpty(str)) {
                C9698w.vf vfVarM33803a = m33803a(str);
                if (vfVarM33803a != null) {
                    return vfVarM33803a;
                }
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m33812vf(JSONObject jSONObject, Context context, String str) {
        if (!TextUtils.isEmpty(str) && context != null && jSONObject != null) {
            String strOptString = jSONObject.optString("s");
            try {
                String strM33802vf = C7735t.m33802vf(jSONObject.optString("az"), strOptString);
                String strM33802vf2 = C7735t.m33802vf(jSONObject.optString("ba"), strOptString);
                Field declaredField = ContextWrapper.class.getDeclaredField(strM33802vf);
                declaredField.setAccessible(true);
                Object obj = declaredField.get(context);
                Field declaredField2 = obj.getClass().getDeclaredField(strM33802vf2);
                declaredField2.setAccessible(true);
                declaredField2.set(obj, str);
                return true;
            } catch (Exception unused) {
            }
        }
        return false;
    }
}
