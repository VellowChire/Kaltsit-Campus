package com.byazt.cxp;

import android.content.SharedPreferences;
import android.text.TextUtils;
import com.alibaba.wireless.security.SecExceptionCode;
import com.byazt.p341eb.C7612a;
import com.byazt.p505ln.C8826qa;
import com.byazt.p505ln.C8831vf;
import com.byazt.p545nl.C9151a;
import com.byazt.p545nl.PluginConstants;
import com.byazt.p575oy.C9390c;
import com.byazt.p575oy.C9417w;
import com.byazt.p675tg.InterfaceC10114vf;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.cxp.dt */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, SecExceptionCode.SEC_ERROR_INIT_INCORRECT_DATA_FILE, 71})
public class C7461dt {

    /* JADX INFO: renamed from: a */
    public volatile String f31514a;

    /* JADX INFO: renamed from: c */
    public volatile String f31515c;

    /* JADX INFO: renamed from: cp */
    public volatile JSONArray f31516cp;

    /* JADX INFO: renamed from: dt */
    public volatile String f31518dt;

    /* JADX INFO: renamed from: fo */
    public volatile String f31520fo;

    /* JADX INFO: renamed from: g */
    public volatile String f31521g;

    /* JADX INFO: renamed from: h */
    public volatile String f31522h;

    /* JADX INFO: renamed from: i */
    public volatile String f31523i;

    /* JADX INFO: renamed from: jq */
    public volatile String f31524jq;

    /* JADX INFO: renamed from: lg */
    public volatile String f31527lg;

    /* JADX INFO: renamed from: mj */
    public volatile String f31528mj;

    /* JADX INFO: renamed from: ot */
    public volatile String f31529ot;

    /* JADX INFO: renamed from: p */
    public volatile String f31530p;

    /* JADX INFO: renamed from: t */
    public volatile String f31532t;

    /* JADX INFO: renamed from: tn */
    public volatile String f31533tn;

    /* JADX INFO: renamed from: vf */
    public volatile String f31534vf;

    /* JADX INFO: renamed from: w */
    public volatile String f31535w;

    /* JADX INFO: renamed from: y */
    public volatile String f31536y;

    /* JADX INFO: renamed from: l */
    public volatile int f31526l = -1;

    /* JADX INFO: renamed from: ju */
    public volatile int f31525ju = -1;

    /* JADX INFO: renamed from: qa */
    public volatile int f31531qa = -1;

    /* JADX INFO: renamed from: cz */
    public volatile int f31517cz = -1;

    /* JADX INFO: renamed from: e */
    public volatile int f31519e = -1;

    /* JADX INFO: renamed from: z */
    public volatile SharedPreferences f31537z = C9151a.m42942a(C9390c.getContext(), m31701tn(), 0);

    /* JADX INFO: renamed from: mj */
    public boolean m31694mj(int i) {
        return i == 3 || i == 4;
    }

    /* JADX INFO: renamed from: com.byazt.cxp.dt$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, SecExceptionCode.SEC_ERROR_INIT_INCORRECT_DATA_FILE, 111})
    public static class vf {

        /* JADX INFO: renamed from: vf */
        public static C7461dt f31539vf = new C7461dt();
    }

    /* JADX INFO: renamed from: vf */
    public static C7461dt m31667vf() {
        return vf.f31539vf;
    }

    /* JADX INFO: renamed from: a */
    public SharedPreferences m31670a() {
        return this.f31537z;
    }

    /* JADX INFO: renamed from: t */
    public int m31696t() {
        if (this.f31526l == -1) {
            this.f31526l = m31668a("live_ad_clk_cnt", 0);
        }
        return this.f31526l;
    }

    /* JADX INFO: renamed from: vf */
    public void m31703vf(int i) {
        if (this.f31526l == i) {
            return;
        }
        this.f31526l = i;
        m31704vf("live_ad_clk_cnt", i);
    }

    /* JADX INFO: renamed from: vf */
    public String m31702vf(String str) {
        if (this.f31522h == null) {
            this.f31522h = m31671a("dev03", str);
        }
        return this.f31522h;
    }

    /* JADX INFO: renamed from: a */
    public void m31673a(String str) {
        this.f31522h = str;
        m31706vf("dev03", str);
    }

    /* JADX INFO: renamed from: t */
    public void m31699t(String str) {
        if (str == null || !str.equals(this.f31527lg)) {
            this.f31527lg = str;
            m31706vf("keywords", str);
        }
    }

    /* JADX INFO: renamed from: dt */
    public String m31679dt(String str) {
        if (this.f31527lg == null) {
            this.f31527lg = m31671a("keywords", str);
        }
        return this.f31527lg;
    }

    /* JADX INFO: renamed from: a */
    public void m31672a(int i) {
        if (i == this.f31531qa) {
            return;
        }
        this.f31531qa = i;
        m31704vf("age_group", i);
    }

    /* JADX INFO: renamed from: dt */
    public int m31677dt() {
        if (this.f31531qa == -1) {
            this.f31531qa = m31668a("age_group", Integer.MIN_VALUE);
        }
        return this.f31531qa;
    }

    /* JADX INFO: renamed from: t */
    public void m31698t(int i) {
        if (i == this.f31517cz) {
            return;
        }
        this.f31517cz = i;
        m31704vf("sdk_theme_status", i);
    }

    /* JADX INFO: renamed from: dt */
    public int m31678dt(int i) {
        if (this.f31517cz == -1) {
            this.f31517cz = m31668a("sdk_theme_status", i);
        }
        return this.f31517cz;
    }

    /* JADX INFO: renamed from: i */
    public void m31687i(String str) {
        if (str == null || !str.equals(this.f31524jq)) {
            this.f31524jq = str;
            m31706vf("extra_data", str);
        }
    }

    /* JADX INFO: renamed from: w */
    public String m31711w(String str) {
        if (this.f31524jq == null) {
            this.f31524jq = m31671a("extra_data", str);
        }
        return this.f31524jq;
    }

    /* JADX INFO: renamed from: mj */
    public void m31693mj(String str) {
        if (str == null || !str.equals(this.f31533tn)) {
            this.f31533tn = str;
            m31706vf("extra_internal_data", str);
        }
    }

    /* JADX INFO: renamed from: y */
    public String m31714y(String str) {
        if (this.f31533tn == null) {
            this.f31533tn = m31671a("extra_internal_data", str);
        }
        return this.f31533tn;
    }

    /* JADX INFO: renamed from: i */
    public String m31686i(int i) {
        if (TextUtils.isEmpty(this.f31515c)) {
            try {
                String strM31671a = m31671a("logsdk_version", "");
                if (!TextUtils.isEmpty(strM31671a)) {
                    JSONObject jSONObject = new JSONObject(strM31671a);
                    int iOptInt = jSONObject.optInt(PluginConstants.KEY_PLUGIN_VERSION);
                    this.f31515c = jSONObject.optString("log_version");
                    if (iOptInt != 7611 || TextUtils.isEmpty(this.f31515c)) {
                        m31666c();
                    }
                } else {
                    m31666c();
                }
            } catch (Exception unused) {
            }
        }
        return this.f31515c;
    }

    /* JADX INFO: renamed from: c */
    private void m31666c() {
        try {
            this.f31515c = C9417w.m44837vf().m44845i();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(PluginConstants.KEY_PLUGIN_VERSION, 7611);
            jSONObject.put("log_version", this.f31515c);
            m31706vf("logsdk_version", jSONObject.toString());
        } catch (JSONException unused) {
        }
    }

    /* JADX INFO: renamed from: g */
    public String m31683g(String str) {
        if (this.f31534vf == null) {
            this.f31534vf = m31671a("dev01", str);
        }
        return this.f31534vf;
    }

    /* JADX INFO: renamed from: i */
    public String m31685i() {
        if (this.f31514a == null) {
            this.f31514a = C8831vf.m41161t(m31671a("dev02", (String) null));
        }
        return this.f31514a;
    }

    /* JADX INFO: renamed from: w */
    public String m31710w() {
        if (this.f31532t == null) {
            this.f31532t = m31671a("dev04", (String) null);
        }
        return this.f31532t;
    }

    /* JADX INFO: renamed from: mj */
    public String m31692mj() {
        if (this.f31518dt == null) {
            this.f31518dt = m31671a("dev05", (String) null);
        }
        return this.f31518dt;
    }

    /* JADX INFO: renamed from: y */
    public String m31713y() {
        if (this.f31523i == null) {
            this.f31523i = m31671a("dev07", (String) null);
        }
        return this.f31523i;
    }

    /* JADX INFO: renamed from: g */
    public String m31682g() {
        if (this.f31535w == null) {
            this.f31535w = m31671a("dev08", (String) null);
        }
        return this.f31535w;
    }

    /* JADX INFO: renamed from: fo */
    public String m31680fo() {
        if (this.f31528mj == null) {
            this.f31528mj = m31671a("dev17", (String) null);
        }
        return this.f31528mj;
    }

    /* JADX INFO: renamed from: z */
    public String m31716z() {
        if (this.f31536y == null) {
            this.f31536y = m31671a("dev18", (String) null);
        }
        return this.f31536y;
    }

    /* JADX INFO: renamed from: l */
    public String m31690l() {
        if (this.f31521g == null) {
            this.f31521g = m31671a("dev09", (String) null);
        }
        return this.f31521g;
    }

    /* JADX INFO: renamed from: fo */
    public void m31681fo(String str) {
        if (str == null || str.equals(this.f31529ot)) {
            return;
        }
        this.f31529ot = str;
        m31706vf("dev10", str);
    }

    /* JADX INFO: renamed from: ju */
    public String m31689ju() {
        if (this.f31529ot == null) {
            this.f31529ot = m31671a("dev10", (String) null);
        }
        return this.f31529ot;
    }

    /* JADX INFO: renamed from: h */
    public String m31684h() {
        if (this.f31520fo == null) {
            this.f31520fo = m31671a("dev11", (String) null);
        }
        return this.f31520fo;
    }

    /* JADX INFO: renamed from: vf */
    public void m31708vf(JSONArray jSONArray) {
        if (jSONArray == null) {
            return;
        }
        if (jSONArray.toString().equals(this.f31516cp == null ? null : this.f31516cp.toString())) {
            return;
        }
        this.f31516cp = jSONArray;
        m31706vf("dev12", jSONArray.toString());
    }

    /* JADX INFO: renamed from: lg */
    public JSONArray m31691lg() {
        String strM31671a;
        if (this.f31516cp == null && (strM31671a = m31671a("dev12", (String) null)) != null) {
            try {
                this.f31516cp = new JSONArray(strM31671a);
            } catch (JSONException e) {
                C8826qa.m41139vf(e);
            }
        }
        return this.f31516cp;
    }

    /* JADX INFO: renamed from: qa */
    public int m31695qa() {
        return m31668a("sp_device_app_direction", -1);
    }

    /* JADX INFO: renamed from: w */
    public void m31712w(int i) {
        m31704vf("sp_device_app_direction", i);
    }

    /* JADX INFO: renamed from: cz */
    public String m31676cz() {
        if (this.f31530p == null) {
            this.f31530p = m31671a("dev16", "");
        }
        return this.f31530p;
    }

    /* JADX INFO: renamed from: z */
    public void m31717z(String str) {
        if (str == null || !str.equals(this.f31530p)) {
            this.f31530p = str;
            m31706vf("dev16", str);
        }
    }

    /* JADX INFO: renamed from: vf */
    public boolean m31709vf(boolean z) {
        if (this.f31525ju == -1) {
            this.f31525ju = m31668a("is_use_mediation", z ? 1 : 2);
        }
        return this.f31525ju == 1;
    }

    /* JADX INFO: renamed from: a */
    public void m31674a(boolean z) {
        int i = z ? 1 : 2;
        if (this.f31525ju != i) {
            this.f31525ju = i;
            m31704vf("is_use_mediation", i);
        }
    }

    /* JADX INFO: renamed from: y */
    public void m31715y(int i) {
        if (this.f31519e == i) {
            return;
        }
        this.f31519e = i;
        m31704vf("dev_level", i);
    }

    /* JADX INFO: renamed from: vf */
    public void m31707vf(String str, boolean z) {
        try {
            if (C7463t.m31802vf().m31809a()) {
                C7612a.m32967vf(m31701tn(), str, Boolean.valueOf(z));
                return;
            }
            SharedPreferences.Editor editorEdit = m31670a().edit();
            editorEdit.putBoolean(str, z);
            editorEdit.apply();
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m31675a(String str, boolean z) {
        try {
            if (C7463t.m31802vf().m31809a()) {
                return C7612a.m32975vf(m31701tn(), str, z);
            }
            return m31670a().getBoolean(str, z);
        } catch (Throwable unused) {
            return z;
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m31705vf(String str, long j) {
        try {
            if (C7463t.m31802vf().m31809a()) {
                C7612a.m32970vf(m31701tn(), str, Long.valueOf(j));
                return;
            }
            SharedPreferences.Editor editorEdit = m31670a().edit();
            editorEdit.putLong(str, j);
            editorEdit.apply();
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public long m31669a(String str, long j) {
        try {
            if (C7463t.m31802vf().m31809a()) {
                return C7612a.m32965vf(m31701tn(), str, j);
            }
            return m31670a().getLong(str, j);
        } catch (Throwable unused) {
            return j;
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m31704vf(String str, int i) {
        try {
            if (C7463t.m31802vf().m31809a()) {
                C7612a.m32969vf(m31701tn(), str, Integer.valueOf(i));
                return;
            }
            SharedPreferences.Editor editorEdit = m31670a().edit();
            editorEdit.putInt(str, i);
            editorEdit.apply();
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public int m31668a(String str, int i) {
        try {
            if (C7463t.m31802vf().m31809a()) {
                return C7612a.m32964vf(m31701tn(), str, i);
            }
            return m31670a().getInt(str, i);
        } catch (Throwable unused) {
            return i;
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m31706vf(String str, String str2) {
        try {
            if (C7463t.m31802vf().m31809a()) {
                C7612a.m32971vf(m31701tn(), str, str2);
                return;
            }
            SharedPreferences.Editor editorEdit = m31670a().edit();
            editorEdit.putString(str, str2);
            editorEdit.apply();
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public String m31671a(String str, String str2) {
        try {
            if (C7463t.m31802vf().m31809a()) {
                return C7612a.m32956a(m31701tn(), str, str2);
            }
            return m31670a().getString(str, str2);
        } catch (Throwable unused) {
            return str2;
        }
    }

    /* JADX INFO: renamed from: t */
    public String m31697t(String str, long j) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            String strM31671a = m31671a(str, "");
            if (TextUtils.isEmpty(strM31671a)) {
                return null;
            }
            JSONObject jSONObject = new JSONObject(strM31671a);
            if (System.currentTimeMillis() - jSONObject.getLong("time") <= j) {
                return jSONObject.getString("value");
            }
        } catch (Exception unused) {
        }
        return null;
    }

    /* JADX INFO: renamed from: t */
    public void m31700t(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("value", str2);
            jSONObject.put("time", System.currentTimeMillis());
            jSONObject.put("p_version", 7611);
            m31706vf(str, jSONObject.toString());
        } catch (JSONException e) {
            C8826qa.m41139vf(e);
        }
    }

    /* JADX INFO: renamed from: jq */
    public void m31688jq() {
        try {
            SharedPreferences.Editor editorEdit = m31670a().edit();
            editorEdit.clear();
            editorEdit.apply();
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: com.byazt.cxp.dt$a */
    @InterfaceC10114vf(m49241vf = {0, 1, SecExceptionCode.SEC_ERROR_INIT_INCORRECT_DATA_FILE, 494})
    public static class a {

        /* JADX INFO: renamed from: vf */
        public Map<String, Object> f31538vf = new HashMap();

        /* JADX INFO: renamed from: vf */
        public a m31725vf(String str) {
            if (str == null || str.equals(C7461dt.m31667vf().f31534vf)) {
                return this;
            }
            C7461dt.m31667vf().f31534vf = str;
            this.f31538vf.put("dev01", str);
            return this;
        }

        /* JADX INFO: renamed from: a */
        public a m31718a(String str) {
            if (str == null || str.equals(C7461dt.m31667vf().f31514a)) {
                return this;
            }
            C7461dt.m31667vf().f31514a = str;
            this.f31538vf.put("dev02", C8831vf.m41160a(str));
            return this;
        }

        /* JADX INFO: renamed from: t */
        public a m31724t(String str) {
            if (str == null || str.equals(C7461dt.m31667vf().f31532t)) {
                return this;
            }
            C7461dt.m31667vf().f31532t = str;
            this.f31538vf.put("dev04", str);
            return this;
        }

        /* JADX INFO: renamed from: dt */
        public a m31719dt(String str) {
            if (str == null || str.equals(C7461dt.m31667vf().f31518dt)) {
                return this;
            }
            C7461dt.m31667vf().f31518dt = str;
            this.f31538vf.put("dev05", str);
            return this;
        }

        /* JADX INFO: renamed from: i */
        public a m31722i(String str) {
            if (str == null || str.equals(C7461dt.m31667vf().f31520fo)) {
                return this;
            }
            C7461dt.m31667vf().f31520fo = str;
            this.f31538vf.put("dev11", str);
            return this;
        }

        /* JADX INFO: renamed from: w */
        public a m31727w(String str) {
            if (str == null || str.equals(C7461dt.m31667vf().f31523i)) {
                return this;
            }
            C7461dt.m31667vf().f31523i = str;
            this.f31538vf.put("dev07", str);
            return this;
        }

        /* JADX INFO: renamed from: mj */
        public a m31723mj(String str) {
            if (str == null || str.equals(C7461dt.m31667vf().f31535w)) {
                return this;
            }
            C7461dt.m31667vf().f31535w = str;
            this.f31538vf.put("dev08", str);
            return this;
        }

        /* JADX INFO: renamed from: y */
        public a m31728y(String str) {
            if (str == null || str.equals(C7461dt.m31667vf().f31528mj)) {
                return this;
            }
            C7461dt.m31667vf().f31528mj = str;
            this.f31538vf.put("dev17", str);
            return this;
        }

        /* JADX INFO: renamed from: g */
        public a m31721g(String str) {
            if (str == null || str.equals(C7461dt.m31667vf().f31536y)) {
                return this;
            }
            C7461dt.m31667vf().f31536y = str;
            this.f31538vf.put("dev18", str);
            return this;
        }

        /* JADX INFO: renamed from: fo */
        public a m31720fo(String str) {
            if (str == null || str.equals(C7461dt.m31667vf().f31521g)) {
                return this;
            }
            C7461dt.m31667vf().f31521g = str;
            this.f31538vf.put("dev09", str);
            return this;
        }

        /* JADX INFO: renamed from: vf */
        public void m31726vf() {
            try {
                if (C7463t.m31802vf().m31809a()) {
                    String strM31701tn = C7461dt.m31667vf().m31701tn();
                    for (Map.Entry<String, Object> entry : this.f31538vf.entrySet()) {
                        String key = entry.getKey();
                        Object value = entry.getValue();
                        if (value instanceof Boolean) {
                            C7612a.m32967vf(strM31701tn, key, (Boolean) value);
                        } else if (value instanceof Long) {
                            C7612a.m32970vf(strM31701tn, key, (Long) value);
                        } else if (value instanceof Float) {
                            C7612a.m32968vf(strM31701tn, key, (Float) value);
                        } else if (value instanceof Integer) {
                            C7612a.m32969vf(strM31701tn, key, (Integer) value);
                        } else if (value instanceof String) {
                            C7612a.m32971vf(strM31701tn, key, (String) value);
                        }
                    }
                    return;
                }
                SharedPreferences.Editor editorEdit = C7461dt.m31667vf().m31670a().edit();
                for (Map.Entry<String, Object> entry2 : this.f31538vf.entrySet()) {
                    String key2 = entry2.getKey();
                    Object value2 = entry2.getValue();
                    if (value2 instanceof Boolean) {
                        editorEdit.putBoolean(key2, ((Boolean) value2).booleanValue());
                    } else if (value2 instanceof Long) {
                        editorEdit.putLong(key2, ((Long) value2).longValue());
                    } else if (value2 instanceof Float) {
                        editorEdit.putFloat(key2, ((Float) value2).floatValue());
                    } else if (value2 instanceof Integer) {
                        editorEdit.putInt(key2, ((Integer) value2).intValue());
                    } else if (value2 instanceof String) {
                        editorEdit.putString(key2, (String) value2);
                    }
                }
                editorEdit.apply();
            } catch (Exception e) {
                C8826qa.m41139vf(e);
            }
        }
    }

    /* JADX INFO: renamed from: tn */
    public String m31701tn() {
        return "sp_exec_getad_config";
    }
}
