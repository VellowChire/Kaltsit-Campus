package com.byazt.p551nt;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.baidu.mobads.sdk.internal.C5781d;
import com.byazt.p420hs.C8155a;
import com.byazt.p420hs.C8157vf;
import com.byazt.p483kk.C8655vf;
import com.byazt.p505ln.C8826qa;
import com.byazt.p545nl.C9151a;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p767xh.C10726dt;
import com.byazt.xlh.InterfaceC10751t;
import com.taobao.accs.common.Constants;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.nt.ww */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 819, 30})
public class C9248ww {
    /* JADX INFO: renamed from: t */
    private static InterfaceC10751t m43629t() {
        try {
            if (C8157vf.m36867l() != null) {
                return C10726dt.m52709vf(null, "gm_evt_upload_info");
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: vf */
    public static void m43635vf(String str, boolean z, long j, String str2) {
        JSONObject jSONObject;
        try {
            InterfaceC10751t interfaceC10751tM43629t = m43629t();
            if (interfaceC10751tM43629t == null) {
                return;
            }
            String string = interfaceC10751tM43629t.getString(str, "");
            if (TextUtils.isEmpty(string)) {
                jSONObject = new JSONObject();
            } else {
                jSONObject = new JSONObject(string);
            }
            int i = 1;
            if (z) {
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("success");
                if (jSONObjectOptJSONObject == null) {
                    jSONObjectOptJSONObject = new JSONObject();
                    jSONObject.put("success", jSONObjectOptJSONObject);
                }
                int iOptInt = jSONObjectOptJSONObject.optInt(Constants.KEY_TIMES, -1);
                if (iOptInt != -1) {
                    i = 1 + iOptInt;
                }
                jSONObjectOptJSONObject.put(Constants.KEY_TIMES, i);
                if (j <= 10000) {
                    long jOptInt = jSONObjectOptJSONObject.optInt("avg_req_duration", -1);
                    if (jOptInt != -1) {
                        j = ((jOptInt * ((long) (i - 1))) + j) / ((long) i);
                    }
                    jSONObjectOptJSONObject.put("avg_req_duration", j);
                }
            } else {
                JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("fail");
                if (jSONObjectOptJSONObject2 == null) {
                    jSONObjectOptJSONObject2 = new JSONObject();
                    jSONObject.put("fail", jSONObjectOptJSONObject2);
                }
                int iOptInt2 = jSONObjectOptJSONObject2.optInt(Constants.KEY_TIMES, -1);
                jSONObjectOptJSONObject2.put(Constants.KEY_TIMES, iOptInt2 == -1 ? 1 : iOptInt2 + 1);
                JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject2.optJSONObject("error_code");
                if (jSONObjectOptJSONObject3 == null) {
                    jSONObjectOptJSONObject3 = new JSONObject();
                    jSONObjectOptJSONObject2.put("error_code", jSONObjectOptJSONObject3);
                }
                int iOptInt3 = jSONObjectOptJSONObject3.optInt(str2, -1);
                if (iOptInt3 != -1) {
                    i = 1 + iOptInt3;
                }
                jSONObjectOptJSONObject3.put(str2, i);
            }
            interfaceC10751tM43629t.put(str, jSONObject.toString());
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: vf */
    public static JSONObject m43631vf(String str) {
        try {
            InterfaceC10751t interfaceC10751tM43629t = m43629t();
            if (interfaceC10751tM43629t == null) {
                return null;
            }
            String string = interfaceC10751tM43629t.getString(str, "");
            if (!TextUtils.isEmpty(string)) {
                interfaceC10751tM43629t.remove(str);
                return new JSONObject(string);
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    /* JADX INFO: renamed from: vf */
    public static void m43634vf(String str, long j) {
        JSONObject jSONObject;
        try {
            InterfaceC10751t interfaceC10751tM43629t = m43629t();
            if (interfaceC10751tM43629t == null) {
                return;
            }
            String string = interfaceC10751tM43629t.getString(C5781d.f21544a, "");
            if (TextUtils.isEmpty(string)) {
                jSONObject = new JSONObject();
            } else {
                jSONObject = new JSONObject(string);
            }
            jSONObject.put(str, j);
            interfaceC10751tM43629t.put(C5781d.f21544a, jSONObject.toString());
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: vf */
    public static JSONObject m43630vf() {
        try {
            InterfaceC10751t interfaceC10751tM43629t = m43629t();
            if (interfaceC10751tM43629t == null) {
                return null;
            }
            String string = interfaceC10751tM43629t.getString(C5781d.f21544a, "");
            if (!TextUtils.isEmpty(string)) {
                interfaceC10751tM43629t.remove(C5781d.f21544a);
                return new JSONObject(string);
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    /* JADX INFO: renamed from: vf */
    public static void m43633vf(int i, int i2) {
        try {
            InterfaceC10751t interfaceC10751tM43629t = m43629t();
            if (interfaceC10751tM43629t == null) {
                return;
            }
            int i3 = interfaceC10751tM43629t.getInt("low_m_cnt", 0);
            int i4 = interfaceC10751tM43629t.getInt("clean_invalid_cnt", 0);
            int i5 = interfaceC10751tM43629t.getInt("force_clean_cnt", 0) + i2;
            interfaceC10751tM43629t.put("low_m_cnt", i3 + 1);
            interfaceC10751tM43629t.put("clean_invalid_cnt", i4 + i);
            interfaceC10751tM43629t.put("force_clean_cnt", i5);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: vf */
    public static void m43636vf(Map<String, Object> map) {
        try {
            InterfaceC10751t interfaceC10751tM43629t = m43629t();
            if (interfaceC10751tM43629t == null) {
                return;
            }
            int i = interfaceC10751tM43629t.getInt("low_m_cnt", 0);
            int i2 = interfaceC10751tM43629t.getInt("clean_invalid_cnt", 0);
            int i3 = interfaceC10751tM43629t.getInt("force_clean_cnt", 0);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("low_m_cnt", i);
            jSONObject.put("invalid_cnt", i2);
            jSONObject.put("force_cnt", i3);
            map.put("low_m_clean", jSONObject);
            interfaceC10751tM43629t.put("low_m_cnt", 0);
            interfaceC10751tM43629t.put("clean_invalid_cnt", 0);
            interfaceC10751tM43629t.put("force_clean_cnt", 0);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m43628a(Map<String, Object> map) {
        try {
            Context context = C8155a.getContext();
            SharedPreferences sharedPreferencesM42942a = C9151a.m42942a((Context) C8655vf.m40038vf(context), "cb_test", 0);
            String string = sharedPreferencesM42942a.getString("ks", "");
            String string2 = sharedPreferencesM42942a.getString("gdt", "");
            if (TextUtils.isEmpty(string) && TextUtils.isEmpty(string2)) {
                sharedPreferencesM42942a = C9151a.m42942a(context, "cb_test", 0);
                string = sharedPreferencesM42942a.getString("ks", "");
                string2 = sharedPreferencesM42942a.getString("gdt", "");
            }
            if (TextUtils.isEmpty(string) && TextUtils.isEmpty(string2)) {
                return;
            }
            JSONObject jSONObject = new JSONObject();
            if (!TextUtils.isEmpty(string)) {
                jSONObject.put("ks", string);
            }
            if (!TextUtils.isEmpty(string2)) {
                jSONObject.put("gdt", string2);
            }
            map.put("cb_stacktrace", jSONObject);
            sharedPreferencesM42942a.edit().clear().apply();
        } catch (Throwable th) {
            C8826qa.m41139vf(th);
        }
    }

    /* JADX INFO: renamed from: vf */
    public static void m43632vf(int i) {
        try {
            InterfaceC10751t interfaceC10751tM43629t = m43629t();
            if (interfaceC10751tM43629t == null) {
                return;
            }
            interfaceC10751tM43629t.put("init_count", i);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public static int m43627a() {
        try {
            InterfaceC10751t interfaceC10751tM43629t = m43629t();
            if (interfaceC10751tM43629t == null) {
                return 0;
            }
            return interfaceC10751tM43629t.get("init_count", 0);
        } catch (Throwable unused) {
            return 0;
        }
    }
}
