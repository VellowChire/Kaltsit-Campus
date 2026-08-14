package com.byazt.cxp;

import android.content.SharedPreferences;
import com.alibaba.wireless.security.SecExceptionCode;
import com.byazt.p505ln.C8826qa;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p767xh.C10726dt;
import com.byazt.xjb.C10735vf;
import com.byazt.xlh.InterfaceC10749i;
import com.taobao.android.dinamicx.DXError;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.cxp.i */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, SecExceptionCode.SEC_ERROR_INIT_INCORRECT_DATA_FILE, 73})
public class C7462i {

    /* JADX INFO: renamed from: mj */
    public volatile String f31549mj;

    /* JADX INFO: renamed from: qa */
    public volatile String f31550qa;

    /* JADX INFO: renamed from: vf */
    public String f31552vf;

    /* JADX INFO: renamed from: w */
    public volatile String f31553w;

    /* JADX INFO: renamed from: t */
    public volatile int f31551t = -1;

    /* JADX INFO: renamed from: dt */
    public volatile long f31541dt = -1;

    /* JADX INFO: renamed from: i */
    public volatile float f31545i = -1.0f;

    /* JADX INFO: renamed from: y */
    public volatile int f31554y = -1;

    /* JADX INFO: renamed from: g */
    public volatile int f31543g = -1;

    /* JADX INFO: renamed from: fo */
    public volatile int f31542fo = -1;

    /* JADX INFO: renamed from: z */
    public volatile int f31555z = -1;

    /* JADX INFO: renamed from: l */
    public volatile int f31547l = 0;

    /* JADX INFO: renamed from: ju */
    public volatile int f31546ju = -1;

    /* JADX INFO: renamed from: h */
    public volatile int f31544h = -1;

    /* JADX INFO: renamed from: lg */
    public volatile int f31548lg = -1;

    /* JADX INFO: renamed from: a */
    public volatile InterfaceC10749i f31540a = C10726dt.m52705a(C10735vf.m52726dt(), m31733cz());

    /* JADX INFO: renamed from: com.byazt.cxp.i$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, SecExceptionCode.SEC_ERROR_INIT_INCORRECT_DATA_FILE, 304})
    public static class vf {

        /* JADX INFO: renamed from: vf */
        public static C7462i f31557vf = new C7462i();
    }

    /* JADX INFO: renamed from: vf */
    public static C7462i m31753vf() {
        return vf.f31557vf;
    }

    /* JADX INFO: renamed from: cz */
    private static String m31733cz() {
        return "sp_exec_getad_config_bst";
    }

    /* JADX INFO: renamed from: a */
    public long m31760a() {
        if (this.f31541dt == -1) {
            this.f31541dt = m31774vf("duration", 10000L);
        }
        return this.f31541dt;
    }

    /* JADX INFO: renamed from: t */
    public int m31771t() {
        if (this.f31551t == -1) {
            this.f31551t = m31773vf("max", 50);
        }
        return this.f31551t;
    }

    /* JADX INFO: renamed from: dt */
    public float m31761dt() {
        if (this.f31545i == -1.0f) {
            this.f31545i = m31772vf("aggMultiple", -1.0f);
        }
        return this.f31545i;
    }

    /* JADX INFO: renamed from: i */
    public String m31765i() {
        if (this.f31553w == null) {
            this.f31553w = m31775vf("ab_test_version", "");
        }
        return this.f31553w;
    }

    /* JADX INFO: renamed from: w */
    public String m31777w() {
        if (this.f31549mj == null) {
            this.f31549mj = m31775vf("ab_test_param", "");
        }
        return this.f31549mj;
    }

    /* JADX INFO: renamed from: mj */
    public void m31769mj() {
        this.f31549mj = "";
        this.f31553w = "";
        this.f31540a.remove("ab_test_version");
        this.f31540a.remove("ab_test_param");
    }

    /* JADX INFO: renamed from: y */
    public boolean m31778y() {
        if (this.f31546ju == -1) {
            this.f31546ju = m31773vf("dl_storage_internal", 1);
        }
        return this.f31546ju == 1;
    }

    /* JADX INFO: renamed from: g */
    public int m31763g() {
        if (this.f31544h == -1) {
            this.f31544h = m31773vf("cypher_version", DXError.DXERROR_PIPELINE_EXCEPTION_RUNTIMECONTEXT_NULL);
        }
        return this.f31544h;
    }

    /* JADX INFO: renamed from: fo */
    public boolean m31762fo() {
        return m31776vf("is_spl_cache_remove_change", false);
    }

    /* JADX INFO: renamed from: z */
    public int m31779z() {
        if (this.f31554y == -1) {
            this.f31554y = m31773vf("spl_cache_conf", 30);
        }
        return this.f31554y;
    }

    /* JADX INFO: renamed from: l */
    public int m31767l() {
        if (this.f31542fo == -1) {
            this.f31542fo = m31773vf("spl_thread_conf", 1);
        }
        return this.f31542fo;
    }

    /* JADX INFO: renamed from: ju */
    public int m31766ju() {
        if (this.f31555z == -1) {
            this.f31555z = m31773vf("spl_common_conf", 0);
        }
        return this.f31555z;
    }

    /* JADX INFO: renamed from: h */
    public int m31764h() {
        if (this.f31547l <= 0) {
            this.f31547l = m31773vf("splash_render_timeout_backup", 100);
        }
        return this.f31547l;
    }

    /* JADX INFO: renamed from: lg */
    public String m31768lg() {
        if (this.f31550qa == null) {
            this.f31550qa = m31775vf("cache_strategy_splash", "");
        }
        return this.f31550qa;
    }

    /* JADX INFO: renamed from: vf */
    public boolean m31776vf(String str, boolean z) {
        try {
            return this.f31540a.getBoolean(str, z);
        } catch (Throwable unused) {
            return z;
        }
    }

    /* JADX INFO: renamed from: vf */
    public long m31774vf(String str, long j) {
        try {
            return this.f31540a.getLong(str, j);
        } catch (Throwable unused) {
            return j;
        }
    }

    /* JADX INFO: renamed from: vf */
    public float m31772vf(String str, float f) {
        try {
            return this.f31540a.getFloat(str, f);
        } catch (Throwable unused) {
            return f;
        }
    }

    /* JADX INFO: renamed from: vf */
    public int m31773vf(String str, int i) {
        try {
            return this.f31540a.getInt(str, i);
        } catch (Throwable unused) {
            return i;
        }
    }

    /* JADX INFO: renamed from: vf */
    public String m31775vf(String str, String str2) {
        try {
            return this.f31540a.getString(str, str2);
        } catch (Throwable unused) {
            return str2;
        }
    }

    /* JADX INFO: renamed from: qa */
    public void m31770qa() {
        try {
            this.f31540a.clear();
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: com.byazt.cxp.i$a */
    @InterfaceC10114vf(m49241vf = {0, 1, SecExceptionCode.SEC_ERROR_INIT_INCORRECT_DATA_FILE, 842})
    public static class a {

        /* JADX INFO: renamed from: vf */
        public Map<String, Object> f31556vf = new HashMap();

        /* JADX INFO: renamed from: vf */
        public a m31790vf(long j) {
            if (C7462i.m31753vf().f31541dt == j) {
                return this;
            }
            C7462i.m31753vf().f31541dt = j;
            this.f31556vf.put("duration", Long.valueOf(j));
            return this;
        }

        /* JADX INFO: renamed from: vf */
        public a m31789vf(int i) {
            if (C7462i.m31753vf().f31551t == i) {
                return this;
            }
            C7462i.m31753vf().f31551t = i;
            this.f31556vf.put("max", Integer.valueOf(i));
            return this;
        }

        /* JADX INFO: renamed from: vf */
        public a m31788vf(float f) {
            if (C7462i.m31753vf().f31545i == f) {
                return this;
            }
            C7462i.m31753vf().f31545i = f;
            this.f31556vf.put("aggMultiple", Float.valueOf(f));
            return this;
        }

        /* JADX INFO: renamed from: vf */
        public a m31791vf(String str) {
            if (str != null && str.equals(C7462i.m31753vf().f31553w)) {
                return this;
            }
            C7462i.m31753vf().f31553w = str;
            Map<String, Object> map = this.f31556vf;
            if (str == null) {
                str = "";
            }
            map.put("ab_test_version", str);
            return this;
        }

        /* JADX INFO: renamed from: a */
        public a m31781a(String str) {
            if (str != null && str.equals(C7462i.m31753vf().f31549mj)) {
                return this;
            }
            C7462i.m31753vf().f31549mj = str;
            Map<String, Object> map = this.f31556vf;
            if (str == null) {
                str = "";
            }
            map.put("ab_test_param", str);
            return this;
        }

        /* JADX INFO: renamed from: vf */
        public a m31793vf(boolean z) {
            this.f31556vf.put("is_spl_cache_remove_change", Boolean.valueOf(z));
            return this;
        }

        /* JADX INFO: renamed from: a */
        public a m31780a(int i) {
            if (C7462i.m31753vf().f31544h == i) {
                return this;
            }
            C7462i.m31753vf().f31544h = i;
            this.f31556vf.put("cypher_version", Integer.valueOf(i));
            return this;
        }

        /* JADX INFO: renamed from: t */
        public a m31786t(int i) {
            if (C7462i.m31753vf().f31554y == i) {
                return this;
            }
            C7462i.m31753vf().f31554y = i;
            this.f31556vf.put("spl_cache_conf", Integer.valueOf(i));
            return this;
        }

        /* JADX INFO: renamed from: dt */
        public a m31782dt(int i) {
            if (C7462i.m31753vf().f31542fo == i) {
                return this;
            }
            this.f31556vf.put("spl_thread_conf", Integer.valueOf(i));
            return this;
        }

        /* JADX INFO: renamed from: i */
        public a m31784i(int i) {
            if (C7462i.m31753vf().f31555z == i) {
                return this;
            }
            C7462i.m31753vf().f31555z = i;
            this.f31556vf.put("spl_common_conf", Integer.valueOf(i));
            return this;
        }

        /* JADX INFO: renamed from: w */
        public a m31795w(int i) {
            if (C7462i.m31753vf().f31543g == i) {
                return this;
            }
            C7462i.m31753vf().f31543g = i;
            this.f31556vf.put("spl_cache_expired", Integer.valueOf(i));
            return this;
        }

        /* JADX INFO: renamed from: t */
        public a m31787t(String str) {
            if (str != null && str.equals(C7462i.m31753vf().f31552vf)) {
                return this;
            }
            C7462i.m31753vf().f31552vf = str;
            Map<String, Object> map = this.f31556vf;
            if (str == null) {
                str = "";
            }
            map.put("drop_cache_black_conf", str);
            return this;
        }

        /* JADX INFO: renamed from: vf */
        public a m31792vf(JSONObject jSONObject) {
            int iOptInt;
            if (jSONObject == null || C7462i.m31753vf().f31548lg == (iOptInt = jSONObject.optInt("splash_policy", 0))) {
                return this;
            }
            C7462i.m31753vf().f31548lg = iOptInt;
            this.f31556vf.put("splash_policy", Integer.valueOf(iOptInt));
            return this;
        }

        /* JADX INFO: renamed from: mj */
        public a m31785mj(int i) {
            if (C7462i.m31753vf().f31547l == i) {
                return this;
            }
            C7462i.m31753vf().f31547l = i;
            this.f31556vf.put("splash_render_timeout_backup", Integer.valueOf(i));
            return this;
        }

        /* JADX INFO: renamed from: y */
        public a m31796y(int i) {
            if (C7462i.m31753vf().f31546ju == i) {
                return this;
            }
            C7462i.m31753vf().f31546ju = i;
            this.f31556vf.put("dl_storage_internal", Integer.valueOf(i));
            return this;
        }

        /* JADX INFO: renamed from: dt */
        public a m31783dt(String str) {
            if (str != null && str.equals(C7462i.m31753vf().f31550qa)) {
                return this;
            }
            C7462i.m31753vf().f31550qa = str;
            this.f31556vf.put("cache_strategy_splash", str);
            return this;
        }

        /* JADX INFO: renamed from: vf */
        public void m31794vf() {
            try {
                InterfaceC10749i interfaceC10749i = C7462i.m31753vf().f31540a;
                SharedPreferences.Editor editorEdit = interfaceC10749i.edit();
                if (editorEdit == null) {
                    for (Map.Entry<String, Object> entry : this.f31556vf.entrySet()) {
                        String key = entry.getKey();
                        Object value = entry.getValue();
                        if (value instanceof Boolean) {
                            interfaceC10749i.put(key, ((Boolean) value).booleanValue());
                        } else if (value instanceof Long) {
                            interfaceC10749i.put(key, ((Long) value).longValue());
                        } else if (value instanceof Float) {
                            interfaceC10749i.put(key, ((Float) value).floatValue());
                        } else if (value instanceof Integer) {
                            interfaceC10749i.put(key, ((Integer) value).intValue());
                        } else if (value instanceof String) {
                            interfaceC10749i.put(key, (String) value);
                        }
                    }
                    return;
                }
                for (Map.Entry<String, Object> entry2 : this.f31556vf.entrySet()) {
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
                editorEdit.commit();
            } catch (Exception e) {
                C8826qa.m41139vf(e);
            }
        }
    }
}
