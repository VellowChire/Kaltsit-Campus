package com.amap.api.col.p0933l;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.amap.api.col.3l.gf */
/* JADX INFO: compiled from: SPConfigUtil.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C3971gf {

    /* JADX INFO: renamed from: a */
    public C3956fr f7020a;

    /* JADX INFO: renamed from: com.amap.api.col.3l.gf$a */
    /* JADX INFO: compiled from: SPConfigUtil.java */
    public static class a {

        /* JADX INFO: renamed from: a */
        public static Map<String, C3971gf> f7021a = new HashMap();
    }

    /* JADX INFO: renamed from: a */
    public static C3971gf m4687a(C3956fr c3956fr) {
        if (c3956fr == null || TextUtils.isEmpty(c3956fr.m4505a())) {
            return null;
        }
        if (a.f7021a.get(c3956fr.m4505a()) == null) {
            a.f7021a.put(c3956fr.m4505a(), new C3971gf(c3956fr));
        }
        return a.f7021a.get(c3956fr.m4505a());
    }

    public C3971gf(C3956fr c3956fr) {
        this.f7020a = c3956fr;
    }

    /* JADX INFO: renamed from: a */
    public final String m4692a(Context context, String str, String str2, String str3) {
        C3956fr c3956fr;
        if (context != null && (c3956fr = this.f7020a) != null && !TextUtils.isEmpty(c3956fr.m4505a())) {
            List<b> listM4697a = b.m4697a(m4688a(context, this.f7020a.m4505a(), str3));
            if (listM4697a.size() == 0) {
                return "";
            }
            for (int i = 0; i < listM4697a.size(); i++) {
                b bVar = listM4697a.get(i);
                if (bVar.m4700a(str, str2)) {
                    return bVar.f7024c;
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public final void m4693a(Context context, String str, String str2, String str3, String str4) {
        C3956fr c3956fr;
        if (context == null || (c3956fr = this.f7020a) == null || TextUtils.isEmpty(c3956fr.m4505a())) {
            return;
        }
        List<b> listM4697a = b.m4697a(m4688a(context, this.f7020a.m4505a(), str3));
        for (int i = 0; i < listM4697a.size(); i++) {
            b bVar = listM4697a.get(i);
            if (bVar.m4700a(str, str2)) {
                bVar.f7024c = str4;
                m4690b(context, this.f7020a.m4505a(), str3, b.m4698a(listM4697a).toString());
                return;
            }
        }
        listM4697a.add(new b(str, str2, str4));
        m4690b(context, this.f7020a.m4505a(), str3, b.m4698a(listM4697a).toString());
    }

    /* JADX INFO: renamed from: b */
    public static void m4690b(Context context, String str, String str2, String str3) {
        if (str3 == null || TextUtils.isEmpty(str)) {
            return;
        }
        m4691c(context, "C7ADB20F22F238708BA5EE26D0401DB9" + C3952fn.m4467b(str), "ik".concat(String.valueOf(str2)), str3);
    }

    /* JADX INFO: renamed from: a */
    public static String m4688a(Context context, String str, String str2) {
        return m4689b(context, "C7ADB20F22F238708BA5EE26D0401DB9" + C3952fn.m4467b(str), "ik".concat(String.valueOf(str2)));
    }

    /* JADX INFO: renamed from: c */
    public static void m4691c(Context context, String str, String str2, String str3) {
        if (context == null || TextUtils.isEmpty(str2) || TextUtils.isEmpty(str) || TextUtils.isEmpty(str3)) {
            return;
        }
        String strM4553g = C3957fs.m4553g(C3943fe.m4268a(C3957fs.m4537a(str3)));
        SharedPreferences.Editor editorEdit = context.getSharedPreferences(str, 0).edit();
        editorEdit.putString(str2, strM4553g);
        editorEdit.commit();
    }

    /* JADX INFO: renamed from: b */
    public static String m4689b(Context context, String str, String str2) {
        if (context == null || TextUtils.isEmpty(str2)) {
            return "";
        }
        return C3957fs.m4528a(C3943fe.m4270b(C3957fs.m4547d(context.getSharedPreferences(str, 0).getString(str2, ""))));
    }

    /* JADX INFO: renamed from: com.amap.api.col.3l.gf$b */
    /* JADX INFO: compiled from: SPConfigUtil.java */
    public static class b {

        /* JADX INFO: renamed from: a */
        public String f7022a;

        /* JADX INFO: renamed from: b */
        public String f7023b;

        /* JADX INFO: renamed from: c */
        public String f7024c;

        public b(String str, String str2, String str3) {
            this.f7022a = str;
            this.f7023b = str2;
            this.f7024c = str3;
        }

        /* JADX INFO: renamed from: a */
        public final boolean m4700a(String str, String str2) {
            if (TextUtils.isEmpty(str)) {
                str = this.f7022a;
            }
            if (TextUtils.isEmpty(str2)) {
                str2 = this.f7023b;
            }
            return this.f7022a.equals(str) && this.f7023b.equals(str2);
        }

        /* JADX INFO: renamed from: a */
        public final JSONObject m4699a() {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("sdkVersion", this.f7022a);
                jSONObject.put("cpuType", this.f7023b);
                jSONObject.put("content", this.f7024c);
                return jSONObject;
            } catch (Throwable unused) {
                return new JSONObject();
            }
        }

        /* JADX INFO: renamed from: a */
        public static JSONArray m4698a(List<b> list) {
            if (list == null) {
                return new JSONArray();
            }
            JSONArray jSONArray = new JSONArray();
            for (b bVar : list) {
                if (bVar != null && !TextUtils.isEmpty(bVar.f7024c)) {
                    jSONArray.put(bVar.m4699a());
                }
            }
            return jSONArray;
        }

        /* JADX INFO: renamed from: a */
        public static b m4694a(JSONObject jSONObject) {
            try {
                return new b(jSONObject.optString("sdkVersion"), jSONObject.optString("cpuType"), jSONObject.optString("content"));
            } catch (Throwable unused) {
                return null;
            }
        }

        /* JADX INFO: renamed from: a */
        public static List<b> m4697a(String str) {
            if (TextUtils.isEmpty(str)) {
                return new ArrayList();
            }
            ArrayList arrayList = new ArrayList();
            try {
                JSONArray jSONArray = new JSONArray(str);
                for (int i = 0; i < jSONArray.length(); i++) {
                    arrayList.add(m4694a(jSONArray.getJSONObject(i)));
                }
                return arrayList;
            } catch (Throwable unused) {
                return new ArrayList();
            }
        }
    }
}
