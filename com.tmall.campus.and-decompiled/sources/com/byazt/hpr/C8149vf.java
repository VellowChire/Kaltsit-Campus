package com.byazt.hpr;

import android.text.TextUtils;
import android.util.SparseArray;
import com.alipay.sdk.p048m.p087u.C3781i;
import com.byazt.p420hs.C8155a;
import com.byazt.p505ln.C8826qa;
import com.byazt.p575oy.C9420y;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p794yq.C10944h;
import com.taobao.android.dinamicx.bindingx.DXBindingXConstant;
import java.util.function.Function;
import mtopsdk.common.util.SymbolExpUtil;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.hpr.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1726, 16})
public class C8149vf {

    /* JADX INFO: renamed from: vf */
    public static volatile C8149vf f35479vf;

    /* JADX INFO: renamed from: a */
    public boolean f35480a = false;

    /* JADX INFO: renamed from: dt */
    public boolean f35481dt = false;

    /* JADX INFO: renamed from: i */
    public Function<SparseArray<Object>, Object> f35482i;

    /* JADX INFO: renamed from: t */
    public InterfaceC8148a f35483t;

    private C8149vf() {
    }

    /* JADX INFO: renamed from: vf */
    public static C8149vf m36815vf() {
        if (f35479vf == null) {
            synchronized (C8149vf.class) {
                try {
                    if (f35479vf == null) {
                        f35479vf = new C8149vf();
                    }
                } finally {
                }
            }
        }
        return f35479vf;
    }

    /* JADX INFO: renamed from: a */
    public void m36819a() {
        this.f35480a = true;
    }

    /* JADX INFO: renamed from: t */
    public boolean m36823t() {
        return this.f35480a;
    }

    /* JADX INFO: renamed from: vf */
    public boolean m36829vf(String str, int i, boolean z) {
        return z || m36828vf(str) || C8155a.m36855a().m41518vf(str, i, 101) != null;
    }

    /* JADX INFO: renamed from: vf */
    public boolean m36828vf(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        if ("200000000".equals(str)) {
            return true;
        }
        return str.matches("^1[0-9]{8}$");
    }

    /* JADX INFO: renamed from: vf */
    public void m36826vf(InterfaceC8148a interfaceC8148a) {
        this.f35483t = interfaceC8148a;
    }

    /* JADX INFO: renamed from: dt */
    public void m36820dt() {
        InterfaceC8148a interfaceC8148a = this.f35483t;
        if (interfaceC8148a != null) {
            interfaceC8148a.mo26903vf();
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m36825vf(int i, String str) {
        InterfaceC8148a interfaceC8148a = this.f35483t;
        if (interfaceC8148a != null) {
            interfaceC8148a.mo26904vf(i, str);
        }
    }

    /* JADX INFO: renamed from: i */
    public void m36821i() {
        this.f35481dt = true;
    }

    /* JADX INFO: renamed from: vf */
    public void m36827vf(Function<SparseArray<Object>, Object> function) {
        this.f35482i = function;
    }

    /* JADX INFO: renamed from: w */
    public Function<SparseArray<Object>, Object> m36830w() {
        return this.f35482i;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0055 A[RETURN] */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String m36817a(String str) {
        JSONObject jSONObject;
        JSONObject jSONObjectM36824vf;
        String strM44882dd = C9420y.m44864qa().m44882dd();
        if (TextUtils.isEmpty(strM44882dd) || TextUtils.isEmpty(strM44882dd.trim())) {
            return str;
        }
        try {
            return m36816vf(str, "app_ab_version", strM44882dd);
        } catch (Throwable th) {
            C8826qa.m41139vf(th);
            try {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("type", "app_ab_version");
                jSONObject2.put("json", str);
                C10944h.m53426vf().m53489vf("gm_add_csj_libra_vids", jSONObject2, th);
            } catch (Throwable th2) {
                C8826qa.m41139vf(th2);
            }
            if (str != null) {
                try {
                    jSONObject = new JSONObject(str);
                } catch (JSONException unused) {
                    jSONObject = null;
                    jSONObjectM36824vf = m36824vf(jSONObject);
                    if (jSONObjectM36824vf == null) {
                        return jSONObjectM36824vf.toString();
                    }
                    return null;
                }
            } else {
                jSONObject = null;
            }
            jSONObjectM36824vf = m36824vf(jSONObject);
            if (jSONObjectM36824vf == null) {
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    public JSONObject m36824vf(JSONObject jSONObject) {
        String strM44882dd = C9420y.m44864qa().m44882dd();
        if (TextUtils.isEmpty(strM44882dd)) {
            return jSONObject;
        }
        if (jSONObject == null) {
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("app_ab_version", strM44882dd);
                return jSONObject2;
            } catch (JSONException unused) {
                return null;
            }
        }
        try {
            if (jSONObject.has("app_ab_version")) {
                String strOptString = jSONObject.optString("app_ab_version");
                if (TextUtils.isEmpty(strOptString)) {
                    jSONObject.put("app_ab_version", strM44882dd);
                } else {
                    jSONObject.put("app_ab_version", strOptString + SymbolExpUtil.SYMBOL_COMMA + strM44882dd);
                }
            } else {
                jSONObject.put("app_ab_version", strM44882dd);
            }
        } catch (JSONException unused2) {
        }
        return jSONObject;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0055 A[RETURN] */
    /* JADX INFO: renamed from: t */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String m36822t(String str) {
        JSONObject jSONObject;
        JSONObject jSONObjectM36818a;
        String strM44882dd = C9420y.m44864qa().m44882dd();
        if (TextUtils.isEmpty(strM44882dd) || TextUtils.isEmpty(strM44882dd.trim())) {
            return str;
        }
        try {
            return m36816vf(str, "waterfall_ab_version", strM44882dd);
        } catch (Throwable th) {
            C8826qa.m41139vf(th);
            try {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("type", "waterfall_ab_version");
                jSONObject2.put("json", str);
                C10944h.m53426vf().m53489vf("gm_add_csj_libra_vids", jSONObject2, th);
            } catch (Throwable th2) {
                C8826qa.m41139vf(th2);
            }
            if (str != null) {
                try {
                    jSONObject = new JSONObject(str);
                } catch (JSONException unused) {
                    jSONObject = null;
                    jSONObjectM36818a = m36818a(jSONObject);
                    if (jSONObjectM36818a == null) {
                        return jSONObjectM36818a.toString();
                    }
                    return null;
                }
            } else {
                jSONObject = null;
            }
            jSONObjectM36818a = m36818a(jSONObject);
            if (jSONObjectM36818a == null) {
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public JSONObject m36818a(JSONObject jSONObject) {
        String strM44882dd = C9420y.m44864qa().m44882dd();
        if (TextUtils.isEmpty(strM44882dd)) {
            return jSONObject;
        }
        if (jSONObject == null) {
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("waterfall_ab_version", strM44882dd);
                return jSONObject2;
            } catch (JSONException unused) {
                return null;
            }
        }
        try {
            if (jSONObject.has("waterfall_ab_version")) {
                String strOptString = jSONObject.optString("waterfall_ab_version");
                if (TextUtils.isEmpty(strOptString)) {
                    jSONObject.put("waterfall_ab_version", strM44882dd);
                } else {
                    jSONObject.put("waterfall_ab_version", strOptString + SymbolExpUtil.SYMBOL_COMMA + strM44882dd);
                }
            } else {
                jSONObject.put("waterfall_ab_version", strM44882dd);
            }
        } catch (JSONException unused2) {
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: vf */
    private static String m36816vf(String str, String str2, String str3) {
        if (str == null || str.trim().isEmpty()) {
            return "{\"" + str2 + "\":\"" + str3 + "\"}";
        }
        String strTrim = str.trim();
        if (!strTrim.startsWith("{") || !strTrim.endsWith(C3781i.f5608d)) {
            return str;
        }
        int iIndexOf = strTrim.indexOf("\"" + str2 + "\"");
        if (iIndexOf != -1) {
            int iIndexOf2 = strTrim.indexOf(58, iIndexOf) + 1;
            while (iIndexOf2 < strTrim.length() && Character.isWhitespace(strTrim.charAt(iIndexOf2))) {
                iIndexOf2++;
            }
            String strSubstring = strTrim.substring(0, iIndexOf2);
            String strSubstring2 = strTrim.substring(iIndexOf2);
            if (strSubstring2.startsWith("\"")) {
                return strSubstring + "\"" + str3 + SymbolExpUtil.SYMBOL_COMMA + strSubstring2.substring(1);
            }
            if (!strSubstring2.startsWith(DXBindingXConstant.SINGLE_QUOTE)) {
                return str;
            }
            return strSubstring + DXBindingXConstant.SINGLE_QUOTE + str3 + SymbolExpUtil.SYMBOL_COMMA + strSubstring2.substring(1);
        }
        String strTrim2 = strTrim.substring(0, strTrim.length() - 1).trim();
        if (!strTrim2.endsWith(SymbolExpUtil.SYMBOL_COMMA)) {
            strTrim2 = strTrim2 + SymbolExpUtil.SYMBOL_COMMA;
        }
        return strTrim2 + "\"" + str2 + "\":\"" + str3 + "\"}";
    }
}
