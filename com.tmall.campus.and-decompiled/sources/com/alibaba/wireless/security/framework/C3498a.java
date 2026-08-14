package com.alibaba.wireless.security.framework;

import android.content.pm.PackageInfo;
import com.alibaba.wireless.security.framework.utils.C3502a;
import java.io.File;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.alibaba.wireless.security.framework.a */
/* JADX INFO: loaded from: classes2.dex */
public class C3498a {

    /* JADX INFO: renamed from: b */
    private String f4461b;

    /* JADX INFO: renamed from: c */
    public PackageInfo f4462c = null;

    /* JADX INFO: renamed from: a */
    private JSONObject f4460a = null;

    public C3498a(String str) {
        this.f4461b = str;
    }

    /* JADX INFO: renamed from: a */
    public String m2001a(String str) throws Throwable {
        try {
            JSONObject jSONObjectM2002a = m2002a();
            return jSONObjectM2002a != null ? jSONObjectM2002a.getString(str) : "";
        } catch (Exception unused) {
            return "";
        }
    }

    /* JADX INFO: renamed from: a */
    public JSONObject m2002a() throws Throwable {
        String strM2067a;
        JSONObject jSONObject = this.f4460a;
        if (jSONObject != null) {
            return jSONObject;
        }
        try {
            strM2067a = C3502a.m2067a(new File(this.f4461b));
        } catch (Exception unused) {
        }
        JSONObject jSONObject2 = (strM2067a == null || strM2067a.length() <= 0) ? null : new JSONObject(strM2067a);
        this.f4460a = jSONObject2;
        return jSONObject2;
    }

    /* JADX INFO: renamed from: a */
    public boolean m2003a(PackageInfo packageInfo, String str) {
        File file;
        if (packageInfo == null || str == null) {
            return false;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("version", packageInfo.versionName);
            jSONObject.put("hasso", packageInfo.applicationInfo.metaData.getBoolean("hasso", false));
            jSONObject.put("pluginname", packageInfo.applicationInfo.metaData.getString("pluginname"));
            jSONObject.put("pluginclass", packageInfo.applicationInfo.metaData.getString("pluginclass"));
            jSONObject.put("dependencies", packageInfo.applicationInfo.metaData.getString("dependencies"));
            jSONObject.put("weakdependencies", packageInfo.applicationInfo.metaData.getString("weakdependencies"));
            jSONObject.put("reversedependencies", packageInfo.applicationInfo.metaData.getString("reversedependencies"));
            jSONObject.put("thirdpartyso", packageInfo.applicationInfo.metaData.getBoolean("thirdpartyso"));
            jSONObject.put("keepaliveprocs", packageInfo.applicationInfo.metaData.getString("keepaliveprocs"));
            try {
                file = new File(this.f4461b);
                try {
                    if (!file.exists()) {
                        file.createNewFile();
                    }
                } catch (Exception unused) {
                    if (!file.exists()) {
                        try {
                            file.createNewFile();
                        } catch (Exception unused2) {
                        }
                    }
                }
            } catch (Exception unused3) {
                file = null;
            }
        } catch (Exception unused4) {
        }
        return C3502a.m2068a(file, jSONObject.toString());
    }

    /* JADX INFO: renamed from: b */
    public boolean m2004b() {
        try {
            return new File(this.f4461b).exists();
        } catch (Exception unused) {
            return false;
        }
    }
}
