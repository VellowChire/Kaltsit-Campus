package com.alibaba.wireless.security.framework;

import com.alibaba.wireless.security.framework.utils.C3502a;
import java.io.File;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.alibaba.wireless.security.framework.b */
/* JADX INFO: loaded from: classes2.dex */
public class C3499b {

    /* JADX INFO: renamed from: h */
    private static String f4463h = "version";

    /* JADX INFO: renamed from: i */
    private static String f4464i = "lib_dep_version";

    /* JADX INFO: renamed from: j */
    private static String f4465j = "lib_dep_arch";

    /* JADX INFO: renamed from: k */
    private static String f4466k = "target_plugin";

    /* JADX INFO: renamed from: l */
    private static String f4467l = "sg_version";

    /* JADX INFO: renamed from: a */
    private JSONObject f4468a;

    /* JADX INFO: renamed from: b */
    private boolean f4469b = true;

    /* JADX INFO: renamed from: c */
    private int f4470c = 0;

    /* JADX INFO: renamed from: d */
    private boolean f4471d = true;

    /* JADX INFO: renamed from: e */
    private String f4472e = "";

    /* JADX INFO: renamed from: f */
    private boolean f4473f = true;

    /* JADX INFO: renamed from: g */
    private String f4474g = "";

    private C3499b(JSONObject jSONObject) {
        this.f4468a = jSONObject;
    }

    /* JADX INFO: renamed from: a */
    public static C3499b m2005a(File file) throws Throwable {
        if (file == null || !file.exists()) {
            return null;
        }
        try {
            String strM2067a = C3502a.m2067a(file);
            if (strM2067a == null || strM2067a.length() <= 0) {
                return null;
            }
            JSONObject jSONObject = new JSONObject(strM2067a);
            if ("1.0".equals(jSONObject.getString(f4463h))) {
                return new C3499b(jSONObject);
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public String m2006a(String str) {
        try {
            return m2007a().getString(str);
        } catch (Exception unused) {
            return "";
        }
    }

    /* JADX INFO: renamed from: a */
    public JSONObject m2007a() {
        return this.f4468a;
    }

    /* JADX INFO: renamed from: b */
    public int m2008b() {
        int i;
        if (this.f4469b) {
            try {
                i = Integer.parseInt(m2007a().getString(f4464i));
            } catch (Exception unused) {
                i = 0;
            }
            this.f4470c = i;
            this.f4469b = false;
        }
        return this.f4470c;
    }

    /* JADX INFO: renamed from: c */
    public String m2009c() {
        String string;
        if (this.f4471d) {
            try {
                string = m2007a().getString(f4465j);
            } catch (Exception unused) {
                string = "";
            }
            this.f4472e = string;
            this.f4471d = false;
        }
        return this.f4472e;
    }

    /* JADX INFO: renamed from: d */
    public HashMap<String, String> m2010d() {
        HashMap<String, String> map = new HashMap<>();
        try {
            JSONObject jSONObject = m2007a().getJSONObject(f4467l);
            if (jSONObject != null) {
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    map.put(next, jSONObject.getString(next));
                }
            }
        } catch (Exception unused) {
        }
        return map;
    }

    /* JADX INFO: renamed from: e */
    public String m2011e() {
        String string;
        if (this.f4473f) {
            try {
                string = m2007a().getString(f4466k);
            } catch (Exception unused) {
                string = "";
            }
            this.f4474g = string;
            this.f4473f = false;
        }
        return this.f4474g;
    }
}
