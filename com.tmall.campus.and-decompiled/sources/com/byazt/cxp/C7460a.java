package com.byazt.cxp;

import android.text.TextUtils;
import com.alibaba.wireless.security.SecExceptionCode;
import com.byazt.bhi.C7233a;
import com.byazt.bhi.C7235vf;
import com.byazt.p397gs.C8054a;
import com.byazt.p397gs.C8056t;
import com.byazt.p404hb.C8102a;
import com.byazt.p505ln.C8826qa;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p691tz.AbstractRunnableC10183mj;
import com.byazt.p691tz.C10182i;
import com.byazt.p767xh.C10726dt;
import com.byazt.xjb.C10735vf;
import com.byazt.xlh.InterfaceC10751t;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.cxp.a */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, SecExceptionCode.SEC_ERROR_INIT_INCORRECT_DATA_FILE, 63})
public class C7460a {

    /* JADX INFO: renamed from: vf */
    public static volatile C7460a f31505vf;

    /* JADX INFO: renamed from: a */
    public volatile InterfaceC10751t f31506a = C10726dt.m52709vf(C10735vf.m52726dt(), "sp_dynamic_tmpl_config");

    /* JADX INFO: renamed from: t */
    public volatile InterfaceC10751t f31507t = C10726dt.m52709vf(C10735vf.m52726dt(), "sp_dynamic_tmpl_config_v3");

    /* JADX INFO: renamed from: vf */
    public static C7460a m31658vf() {
        if (f31505vf == null) {
            synchronized (C7460a.class) {
                try {
                    if (f31505vf == null) {
                        f31505vf = new C7460a();
                    }
                } finally {
                }
            }
        }
        return f31505vf;
    }

    /* JADX INFO: renamed from: vf */
    public void m31664vf(String str, String str2) {
        delete(str, str2, false);
    }

    public void delete(String str, String str2, boolean z) {
        if (TextUtils.isEmpty(str2) || TextUtils.isEmpty(str)) {
            return;
        }
        try {
            String strM31659a = m31659a(str, null, z);
            if (TextUtils.isEmpty(strM31659a)) {
                return;
            }
            JSONArray jSONArray = new JSONArray(strM31659a);
            if (jSONArray.length() > 0) {
                int i = 0;
                while (true) {
                    if (i >= jSONArray.length()) {
                        i = -1;
                        break;
                    }
                    JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
                    if (jSONObjectOptJSONObject != null && str2.equals(jSONObjectOptJSONObject.getString("id"))) {
                        break;
                    } else {
                        i++;
                    }
                }
                if (i != -1) {
                    jSONArray.remove(i);
                    m31665vf(str, jSONArray.toString(), z);
                }
            }
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m31663vf(String str, C8056t c8056t) {
        update(str, c8056t, false);
    }

    public void update(String str, C8056t c8056t, boolean z) {
        if (c8056t == null || c8056t.m36074a() == null || TextUtils.isEmpty(str)) {
            return;
        }
        try {
            String strM31659a = m31659a(str, null, z);
            JSONArray jSONArray = strM31659a == null ? new JSONArray() : new JSONArray(strM31659a);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("id", c8056t.m36074a());
            jSONObject.put("md5", c8056t.m36075t());
            jSONArray.put(jSONObject);
            m31665vf(str, jSONArray.toString(), z);
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: vf */
    public JSONArray m31662vf(final String str, int i) {
        try {
            final String strM31659a = m31659a(str, null, false);
            C10182i.m49719a(new AbstractRunnableC10183mj("tmpl_updatetime") { // from class: com.byazt.cxp.a.1
                @Override // java.lang.Runnable
                public void run() {
                    boolean z;
                    try {
                        Set<C8054a> setM36394vf = C8102a.m36394vf(str, false);
                        JSONArray jSONArray = new JSONArray();
                        if (setM36394vf == null || setM36394vf.size() <= 0) {
                            z = false;
                        } else {
                            for (C8054a c8054a : setM36394vf) {
                                if (c8054a != null) {
                                    JSONObject jSONObject = new JSONObject();
                                    jSONObject.put("id", c8054a.m36053a());
                                    jSONObject.put("md5", c8054a.m36060t());
                                    jSONArray.put(jSONObject);
                                }
                            }
                            z = true;
                        }
                        if (!(strM31659a == null && z) && jSONArray.toString().equals(strM31659a)) {
                            return;
                        }
                        C7460a.this.m31665vf(str, jSONArray.toString(), false);
                    } catch (Exception unused) {
                    }
                }
            });
            if (TextUtils.isEmpty(strM31659a)) {
                return null;
            }
            return new JSONArray(strM31659a);
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public JSONArray m31660a(final String str, int i) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (!C7463t.m31802vf().m31819vf(i)) {
            return m31661vf(str);
        }
        try {
            final String strM31659a = m31659a(str, null, true);
            C10182i.m49719a(new AbstractRunnableC10183mj("tmpl_updatetime") { // from class: com.byazt.cxp.a.2
                @Override // java.lang.Runnable
                public void run() {
                    boolean z;
                    try {
                        Set<C7235vf> setM29847vf = C7233a.m29839vf().m29847vf(str);
                        JSONArray jSONArray = new JSONArray();
                        if (setM29847vf == null || setM29847vf.size() <= 0) {
                            z = false;
                        } else {
                            for (C7235vf c7235vf : setM29847vf) {
                                if (c7235vf != null) {
                                    JSONObject jSONObject = new JSONObject();
                                    String[] strArrSplit = c7235vf.m29870vf().split("_");
                                    if (strArrSplit.length == 2) {
                                        jSONObject.put("id", strArrSplit[1]);
                                        jSONObject.put("md5", c7235vf.m29861a());
                                        jSONArray.put(jSONObject);
                                    }
                                }
                            }
                            z = true;
                        }
                        if (!(strM31659a == null && z) && jSONArray.toString().equals(strM31659a)) {
                            return;
                        }
                        C7460a.this.m31665vf(str, jSONArray.toString(), true);
                    } catch (Exception unused) {
                    }
                }
            });
            if (TextUtils.isEmpty(strM31659a)) {
                return null;
            }
            return new JSONArray(strM31659a);
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: vf */
    public JSONArray m31661vf(String str) {
        try {
            Set<C7235vf> setM29847vf = C7233a.m29839vf().m29847vf(str);
            if (setM29847vf != null && setM29847vf.size() != 0) {
                JSONArray jSONArray = new JSONArray();
                for (C7235vf c7235vf : setM29847vf) {
                    if (c7235vf != null) {
                        JSONObject jSONObject = new JSONObject();
                        String[] strArrSplit = c7235vf.m29870vf().split("_");
                        if (strArrSplit.length == 2) {
                            jSONObject.put("id", strArrSplit[1]);
                            jSONObject.put("md5", c7235vf.m29861a());
                            jSONArray.put(jSONObject);
                        }
                    }
                }
                return jSONArray;
            }
            return null;
        } catch (Exception e) {
            C8826qa.m41128t("BidOptTmplManager", "getUgenParentTplIds: ", e);
            return null;
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m31665vf(String str, String str2, boolean z) {
        InterfaceC10751t interfaceC10751t;
        try {
            if (z) {
                interfaceC10751t = this.f31507t;
            } else {
                interfaceC10751t = this.f31506a;
            }
            interfaceC10751t.put(str, str2);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public String m31659a(String str, String str2, boolean z) {
        InterfaceC10751t interfaceC10751t;
        try {
            if (z) {
                interfaceC10751t = this.f31507t;
            } else {
                interfaceC10751t = this.f31506a;
            }
            return interfaceC10751t.getString(str, str2);
        } catch (Throwable unused) {
            return str2;
        }
    }
}
