package com.byazt.cxp;

import android.text.TextUtils;
import android.util.Base64;
import android.util.Pair;
import com.alibaba.wireless.security.SecExceptionCode;
import com.alipay.sdk.p048m.p087u.C3781i;
import com.byazt.p505ln.C8826qa;
import com.byazt.p505ln.C8831vf;
import com.byazt.p545nl.PluginConstants;
import com.byazt.p573ou.C9371vf;
import com.byazt.p575oy.C9390c;
import com.byazt.p575oy.C9414td;
import com.byazt.p634rp.InterfaceC9809i;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p794yq.C10944h;
import com.byazt.p805zb.C11048a;
import com.byazt.p809zf.C11065a;
import com.byazt.p817zn.C11117e;
import com.byazt.p817zn.C11120fo;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.cxp.w */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, SecExceptionCode.SEC_ERROR_INIT_INCORRECT_DATA_FILE, 80})
public class C7465w {

    /* JADX INFO: renamed from: vf */
    public static volatile C7465w f31578vf;

    /* JADX INFO: renamed from: vf */
    public static C7465w m31838vf() {
        if (f31578vf == null) {
            synchronized (C7465w.class) {
                try {
                    if (f31578vf == null) {
                        f31578vf = new C7465w();
                    }
                } finally {
                }
            }
        }
        return f31578vf;
    }

    /* JADX INFO: renamed from: vf */
    public C11048a m31849vf(String str) {
        Object obj;
        C11048a c11048a = new C11048a();
        HashMap map = new HashMap();
        try {
            c11048a.m53875vf(str.length());
            Pair<Integer, ?> pairM31846t = m31838vf().m31846t(str);
            int iIntValue = 3;
            if (pairM31846t != null) {
                obj = pairM31846t.second;
                Object obj2 = pairM31846t.first;
                if (obj2 != null) {
                    iIntValue = ((Integer) obj2).intValue();
                }
            } else {
                obj = null;
            }
            if (iIntValue == 4) {
                map.put("x-ad-sdk-version", C9414td.f41932i);
                map.put("x-plugin-version", "7.6.1.1");
                map.put("x-pglcypher", String.valueOf(iIntValue));
                map.put("Content-Type", "application/octet-stream");
                c11048a.m53878vf((byte[]) obj);
                c11048a.m53876vf(map);
            } else {
                JSONObject jSONObject = (JSONObject) obj;
                jSONObject.put("ad_sdk_version", C9414td.f41932i);
                jSONObject.put(PluginConstants.KEY_PLUGIN_VERSION, "7.6.1.1");
                c11048a.m53870a(jSONObject);
                c11048a.m53876vf(map);
            }
        } catch (Throwable unused) {
        }
        return c11048a;
    }

    /* JADX INFO: renamed from: a */
    public C11048a m31843a(String str) {
        int iIntValue;
        JSONObject jSONObject = new JSONObject();
        C11048a c11048a = new C11048a();
        HashMap map = new HashMap();
        try {
            c11048a.m53875vf(str.length());
            Pair<Integer, JSONObject> pairM31848vf = m31838vf().m31848vf(str, false);
            if (pairM31848vf != null) {
                JSONObject jSONObject2 = (JSONObject) pairM31848vf.second;
                try {
                    Object obj = pairM31848vf.first;
                    iIntValue = obj != null ? ((Integer) obj).intValue() : 3;
                    jSONObject = jSONObject2;
                } catch (Throwable unused) {
                    jSONObject = jSONObject2;
                }
            } else {
                iIntValue = 3;
            }
            jSONObject.put("ad_sdk_version", C9414td.f41932i);
            jSONObject.put(PluginConstants.KEY_PLUGIN_VERSION, "7.6.1.1");
            if (iIntValue != 3) {
                map.put("x-ad-sdk-version", C9414td.f41932i);
                map.put("x-plugin-version", "7.6.1.1");
                map.put("x-pglcypher", String.valueOf(iIntValue));
            }
        } catch (Throwable unused2) {
        }
        c11048a.m53876vf(map);
        c11048a.m53870a(jSONObject);
        return c11048a;
    }

    /* JADX INFO: renamed from: vf */
    public Pair<Integer, JSONObject> m31848vf(String str, boolean z) {
        try {
            if (C9390c.m44357a().m52387tb()) {
                return m31836mj(str);
            }
        } catch (Throwable th) {
            C8826qa.m41126t(th.getMessage());
        }
        return m31844dt(str);
    }

    /* JADX INFO: renamed from: t */
    public Pair<Integer, ?> m31846t(String str) {
        try {
            if (!TextUtils.isEmpty(str) && C9390c.m44357a().m52387tb()) {
                return m31847vf(str, "get_ad");
            }
        } catch (Throwable th) {
            C8826qa.m41126t(th.getMessage());
        }
        return m31844dt(str);
    }

    /* JADX INFO: renamed from: w */
    private Pair<Integer, JSONObject> m31842w(String str) {
        if (C9390c.m44357a().m52400us() == 1) {
            return new Pair<>(3, new JSONObject());
        }
        return m31844dt(str);
    }

    /* JADX INFO: renamed from: dt */
    public Pair<Integer, JSONObject> m31844dt(String str) {
        return new Pair<>(3, C8831vf.m41166vf(str));
    }

    /* JADX INFO: renamed from: mj */
    private Pair<Integer, JSONObject> m31836mj(String str) {
        InterfaceC9809i interfaceC9809iM54313a = C11117e.m54313a();
        if (TextUtils.isEmpty(str)) {
            return m31842w(str);
        }
        if (interfaceC9809iM54313a != null) {
            jSONObjectM31845i = interfaceC9809iM54313a.getArmorLoadStatus() ? m31845i(str) : null;
            if (jSONObjectM31845i == null || TextUtils.isEmpty(jSONObjectM31845i.optString("message"))) {
                C10944h.m53426vf().m53460vf(3, -1L, (String) null, interfaceC9809iM54313a.getSpecificArmorLoadStatus());
                return m31842w(str);
            }
        }
        return new Pair<>(4, jSONObjectM31845i);
    }

    /* JADX INFO: renamed from: i */
    public JSONObject m31845i(String str) {
        InterfaceC9809i interfaceC9809iM54313a = C11117e.m54313a();
        if (TextUtils.isEmpty(str) || interfaceC9809iM54313a == null || !interfaceC9809iM54313a.getArmorLoadStatus()) {
            return null;
        }
        try {
            byte[] bArrEncrypt = interfaceC9809iM54313a.encrypt(str.getBytes(StandardCharsets.UTF_8));
            if (bArrEncrypt == null) {
                return null;
            }
            String strEncodeToString = Base64.encodeToString(bArrEncrypt, 0);
            if (TextUtils.isEmpty(strEncodeToString)) {
                return null;
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("message", strEncodeToString);
            jSONObject.put("cypher", 4);
            return jSONObject;
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: vf */
    public Pair<Integer, ?> m31847vf(String str, String str2) {
        InterfaceC9809i interfaceC9809iM54313a = C11117e.m54313a();
        if (TextUtils.isEmpty(str)) {
            return m31842w(str);
        }
        if (interfaceC9809iM54313a != null) {
            bArrEncrypt = interfaceC9809iM54313a.getArmorLoadStatus() ? interfaceC9809iM54313a.encrypt(C11120fo.m54348vf(str.getBytes(StandardCharsets.UTF_8))) : null;
            if (bArrEncrypt == null || bArrEncrypt.length == 0) {
                C10944h.m53426vf().m53460vf(3, -1L, str2, interfaceC9809iM54313a.getSpecificArmorLoadStatus());
                if ("settings".equals(str2)) {
                    return m31844dt(str);
                }
                return m31842w(str);
            }
        }
        return new Pair<>(4, bArrEncrypt);
    }

    /* JADX INFO: renamed from: vf */
    public static Pair<Boolean, JSONObject> m31837vf(C11065a c11065a, String str, boolean z) {
        if (C9371vf.m44283vf(c11065a.m53975dt())) {
            return new Pair<>(Boolean.FALSE, m31841vf(c11065a.m53988z(), str));
        }
        String strM53978i = c11065a.m53978i();
        if (strM53978i != null && !strM53978i.startsWith("{") && !strM53978i.endsWith(C3781i.f5608d) && !strM53978i.contains("message") && !strM53978i.contains("cypher")) {
            return new Pair<>(Boolean.FALSE, m31841vf(c11065a.m53988z(), str));
        }
        JSONObject jSONObject = null;
        if (strM53978i != null) {
            try {
                jSONObject = new JSONObject(strM53978i);
            } catch (JSONException e) {
                C8826qa.m41139vf(e);
            }
        }
        return new Pair<>(Boolean.TRUE, m31840vf(jSONObject, true, z));
    }

    /* JADX INFO: renamed from: vf */
    public static JSONObject m31840vf(JSONObject jSONObject, boolean z, boolean z2) {
        if (jSONObject == null) {
            return null;
        }
        try {
            String strM31839vf = m31839vf(jSONObject, z);
            String strOptString = jSONObject.optString("auction_price", "");
            if (TextUtils.isEmpty(strM31839vf)) {
                return jSONObject;
            }
            JSONObject jSONObject2 = new JSONObject(strM31839vf);
            if (z2) {
                try {
                    jSONObject2.put("auction_price", strOptString);
                } catch (Throwable unused) {
                }
            }
            return jSONObject2;
        } catch (Throwable unused2) {
            return jSONObject;
        }
    }

    /* JADX INFO: renamed from: vf */
    public static String m31839vf(JSONObject jSONObject, boolean z) {
        if (jSONObject == null) {
            return null;
        }
        try {
            int iOptInt = jSONObject.optInt("cypher", -1);
            String strOptString = jSONObject.optString("message");
            InterfaceC9809i interfaceC9809iM54313a = C11117e.m54313a();
            if (iOptInt == 3) {
                return C8831vf.m41161t(strOptString);
            }
            if (iOptInt != 4 || interfaceC9809iM54313a == null) {
                return strOptString;
            }
            String strDecryptWithCBC = interfaceC9809iM54313a.decryptWithCBC(strOptString);
            if (!TextUtils.isEmpty(strDecryptWithCBC) || !z) {
                return strDecryptWithCBC;
            }
            C10944h.m53426vf().m53460vf(1, -1L, (String) null, interfaceC9809iM54313a.getSpecificArmorLoadStatus());
            return strDecryptWithCBC;
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: vf */
    public static JSONObject m31841vf(byte[] bArr, String str) {
        try {
            String strM31835a = m31835a(bArr, str);
            if (TextUtils.isEmpty(strM31835a)) {
                return null;
            }
            return new JSONObject(strM31835a);
        } catch (Exception e) {
            C8826qa.m41139vf(e);
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    private static String m31835a(byte[] bArr, String str) {
        InterfaceC9809i interfaceC9809iM54313a;
        if (bArr != null) {
            try {
                if (bArr.length == 0 || (interfaceC9809iM54313a = C11117e.m54313a()) == null) {
                    return null;
                }
                byte[] bArrDecrypt = interfaceC9809iM54313a.decrypt(bArr);
                String strM54347a = C11120fo.m54347a(bArrDecrypt);
                if (!TextUtils.isEmpty(strM54347a)) {
                    return strM54347a;
                }
                C10944h.m53426vf().m53460vf((bArrDecrypt == null || bArrDecrypt.length == 0) ? 1 : 2, -1L, str, interfaceC9809iM54313a.getSpecificArmorLoadStatus());
                return null;
            } catch (Exception e) {
                C8826qa.m41139vf(e);
            }
        }
        return null;
    }
}
