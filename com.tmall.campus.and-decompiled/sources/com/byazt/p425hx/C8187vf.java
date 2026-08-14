package com.byazt.p425hx;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.byazt.p356et.C7704y;
import com.byazt.p505ln.C8826qa;
import com.byazt.p532mx.C9018t;
import com.byazt.p532mx.Downloader;
import com.byazt.p645s.DownloadInfo;
import com.byazt.p675tg.InterfaceC10114vf;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.hx.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1758, 16})
public class C8187vf {

    /* JADX INFO: renamed from: dt */
    public static JSONObject f35654dt;

    /* JADX INFO: renamed from: i */
    public static Boolean f35655i;

    /* JADX INFO: renamed from: mj */
    public static C8187vf f35656mj;

    /* JADX INFO: renamed from: t */
    public static JSONObject f35657t;

    /* JADX INFO: renamed from: w */
    public static boolean f35659w;

    /* JADX INFO: renamed from: fo */
    public final Boolean f35660fo;

    /* JADX INFO: renamed from: g */
    public final JSONObject f35661g;

    /* JADX INFO: renamed from: y */
    public final JSONObject f35662y;

    /* JADX INFO: renamed from: z */
    public int f35663z;

    /* JADX INFO: renamed from: vf */
    public static final C7704y<Integer, C8187vf> f35658vf = new C7704y<>(16, 16);

    /* JADX INFO: renamed from: a */
    public static final C8187vf f35653a = new C8187vf(null);

    static {
        m37106vf();
    }

    /* JADX INFO: renamed from: vf */
    public static void m37106vf() {
        Boolean boolValueOf;
        JSONObject jSONObjectM42253r = C9018t.m42253r();
        f35659w = jSONObjectM42253r.optInt("disable_task_setting", 0) == 1;
        f35657t = jSONObjectM42253r.optJSONObject("disabled_task_keys");
        JSONObject jSONObjectOptJSONObject = jSONObjectM42253r.optJSONObject("bugfix");
        if (jSONObjectOptJSONObject == null || !jSONObjectOptJSONObject.has("default")) {
            boolValueOf = null;
        } else {
            boolValueOf = Boolean.valueOf(jSONObjectOptJSONObject.optInt("default", 0) == 1);
        }
        f35654dt = jSONObjectOptJSONObject;
        f35655i = boolValueOf;
    }

    private C8187vf(JSONObject jSONObject) {
        Boolean bool;
        this.f35662y = jSONObject;
        JSONObject jSONObject2 = null;
        boolValueOf = null;
        boolValueOf = null;
        Boolean boolValueOf = null;
        if (jSONObject == null || m37109w("bugfix")) {
            bool = null;
        } else {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("bugfix");
            if (jSONObjectOptJSONObject != null && jSONObjectOptJSONObject.has("default") && !m37109w("default")) {
                boolValueOf = Boolean.valueOf(jSONObjectOptJSONObject.optInt("default", 0) == 1);
            }
            Boolean bool2 = boolValueOf;
            jSONObject2 = jSONObjectOptJSONObject;
            bool = bool2;
        }
        this.f35661g = jSONObject2;
        this.f35660fo = bool;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public static JSONObject m37098a() {
        return C9018t.m42253r();
    }

    /* JADX INFO: renamed from: vf */
    public static void m37108vf(String str, boolean z) {
        try {
            if (f35654dt == null) {
                f35654dt = new JSONObject();
            }
            f35654dt.put(str, z ? 1 : 0);
        } catch (JSONException unused) {
        }
    }

    @NonNull
    /* JADX INFO: renamed from: t */
    public static C8187vf m37100t() {
        return f35653a;
    }

    @NonNull
    /* JADX INFO: renamed from: vf */
    public static C8187vf m37102vf(int i) {
        return m37103vf(i, (DownloadInfo) null);
    }

    @NonNull
    /* JADX INFO: renamed from: vf */
    public static C8187vf m37104vf(DownloadInfo downloadInfo) {
        if (downloadInfo == null) {
            return f35653a;
        }
        return m37103vf(downloadInfo.getId(), downloadInfo);
    }

    /* JADX INFO: renamed from: vf */
    private static C8187vf m37103vf(int i, DownloadInfo downloadInfo) {
        C8187vf c8187vfM37101t;
        C8187vf c8187vf = f35656mj;
        if (c8187vf != null && c8187vf.f35663z == i) {
            return c8187vf;
        }
        C7704y<Integer, C8187vf> c7704y = f35658vf;
        synchronized (c7704y) {
            c8187vfM37101t = c7704y.get(Integer.valueOf(i));
        }
        if (c8187vfM37101t == null) {
            c8187vfM37101t = downloadInfo == null ? m37101t(i) : m37097a(downloadInfo);
            synchronized (c7704y) {
                c7704y.put(Integer.valueOf(i), c8187vfM37101t);
            }
        }
        c8187vfM37101t.f35663z = i;
        f35656mj = c8187vfM37101t;
        return c8187vfM37101t;
    }

    /* JADX INFO: renamed from: vf */
    public boolean m37119vf(String str) {
        return m37111a(str, false);
    }

    /* JADX INFO: renamed from: a */
    public boolean m37111a(String str, boolean z) {
        if (this.f35661g != null && !m37109w(str)) {
            if (this.f35661g.has(str)) {
                return this.f35661g.optInt(str, z ? 1 : 0) == 1;
            }
            Boolean bool = this.f35660fo;
            if (bool != null) {
                return bool.booleanValue();
            }
        }
        JSONObject jSONObject = f35654dt;
        if (jSONObject != null) {
            if (jSONObject.has(str)) {
                return f35654dt.optInt(str, z ? 1 : 0) == 1;
            }
            Boolean bool2 = f35655i;
            if (bool2 != null) {
                return bool2.booleanValue();
            }
        }
        return z;
    }

    /* JADX INFO: renamed from: a */
    public int m37110a(String str) {
        return m37116vf(str, 0);
    }

    /* JADX INFO: renamed from: vf */
    public int m37116vf(String str, int i) {
        JSONObject jSONObject = this.f35662y;
        if (jSONObject != null && jSONObject.has(str) && !m37109w(str)) {
            return this.f35662y.optInt(str, i);
        }
        return m37098a().optInt(str, i);
    }

    /* JADX INFO: renamed from: vf */
    public long m37117vf(String str, long j) {
        JSONObject jSONObject = this.f35662y;
        if (jSONObject != null && jSONObject.has(str) && !m37109w(str)) {
            return this.f35662y.optLong(str, j);
        }
        return m37098a().optLong(str, j);
    }

    /* JADX INFO: renamed from: vf */
    public double m37115vf(String str, double d) {
        JSONObject jSONObject = this.f35662y;
        if (jSONObject != null && jSONObject.has(str) && !m37109w(str)) {
            return this.f35662y.optDouble(str, d);
        }
        return m37098a().optDouble(str, d);
    }

    /* JADX INFO: renamed from: t */
    public String m37114t(String str) {
        return m37118vf(str, "");
    }

    /* JADX INFO: renamed from: vf */
    public String m37118vf(String str, String str2) {
        JSONObject jSONObject = this.f35662y;
        if (jSONObject != null && jSONObject.has(str) && !m37109w(str)) {
            return this.f35662y.optString(str, str2);
        }
        return m37098a().optString(str, str2);
    }

    /* JADX INFO: renamed from: dt */
    public JSONObject m37112dt(String str) {
        JSONObject jSONObject = this.f35662y;
        if (jSONObject != null && jSONObject.has(str) && !m37109w(str)) {
            return this.f35662y.optJSONObject(str);
        }
        return m37098a().optJSONObject(str);
    }

    /* JADX INFO: renamed from: i */
    public JSONArray m37113i(String str) {
        JSONObject jSONObject = this.f35662y;
        if (jSONObject != null && jSONObject.has(str) && !m37109w(str)) {
            return this.f35662y.optJSONArray(str);
        }
        return m37098a().optJSONArray(str);
    }

    /* JADX INFO: renamed from: w */
    public static boolean m37109w(String str) {
        JSONObject jSONObject = f35657t;
        return jSONObject != null && jSONObject.optInt(str, 0) == 1;
    }

    @NonNull
    /* JADX INFO: renamed from: vf */
    public static C8187vf m37105vf(JSONObject jSONObject) {
        if (jSONObject == null || jSONObject == m37098a() || f35659w) {
            return f35653a;
        }
        C8187vf c8187vf = f35656mj;
        if (c8187vf != null && c8187vf.f35662y == jSONObject) {
            return c8187vf;
        }
        C7704y<Integer, C8187vf> c7704y = f35658vf;
        synchronized (c7704y) {
            try {
                for (C8187vf c8187vf2 : c7704y.values()) {
                    if (c8187vf2.f35662y == jSONObject) {
                        f35656mj = c8187vf2;
                        return c8187vf2;
                    }
                }
                C8187vf c8187vf3 = new C8187vf(jSONObject);
                f35656mj = c8187vf3;
                return c8187vf3;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    public static void m37107vf(int i, JSONObject jSONObject) {
        C8187vf next;
        if (jSONObject == null || jSONObject == m37098a() || f35659w) {
            return;
        }
        C7704y<Integer, C8187vf> c7704y = f35658vf;
        synchronized (c7704y) {
            try {
                C8187vf c8187vf = f35656mj;
                if (c8187vf != null && c8187vf.f35662y == jSONObject) {
                    c8187vf.f35663z = i;
                } else {
                    Iterator<C8187vf> it = c7704y.values().iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                        if (next.f35662y == jSONObject) {
                            next.f35663z = i;
                            break;
                        }
                    }
                    if (next == null) {
                        c8187vf = new C8187vf(jSONObject);
                        c8187vf.f35663z = i;
                    } else {
                        c8187vf = next;
                    }
                    f35656mj = c8187vf;
                }
                f35658vf.put(Integer.valueOf(i), c8187vf);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m37099a(int i) {
        C8187vf c8187vf = f35656mj;
        if (c8187vf != null && c8187vf.f35663z == i) {
            f35656mj = null;
        }
        C7704y<Integer, C8187vf> c7704y = f35658vf;
        synchronized (c7704y) {
            c7704y.remove(Integer.valueOf(i));
        }
    }

    /* JADX INFO: renamed from: t */
    private static C8187vf m37101t(int i) {
        DownloadInfo downloadInfo;
        if (f35659w) {
            return f35653a;
        }
        Context contextM42238k = C9018t.m42238k();
        if (contextM42238k != null && (downloadInfo = Downloader.getInstance(contextM42238k).getDownloadInfo(i)) != null) {
            return m37097a(downloadInfo);
        }
        return f35653a;
    }

    /* JADX INFO: renamed from: a */
    private static C8187vf m37097a(DownloadInfo downloadInfo) {
        if (f35659w) {
            return f35653a;
        }
        try {
            String downloadSettingString = downloadInfo.getDownloadSettingString();
            if (!TextUtils.isEmpty(downloadSettingString)) {
                return new C8187vf(new JSONObject(downloadSettingString));
            }
        } catch (Throwable th) {
            C8826qa.m41139vf(th);
        }
        return f35653a;
    }
}
