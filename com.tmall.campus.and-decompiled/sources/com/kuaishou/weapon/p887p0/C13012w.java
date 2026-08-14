package com.kuaishou.weapon.p887p0;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import com.kuaishou.weapon.p887p0.jni.C12999A;
import org.json.JSONArray;

/* JADX INFO: renamed from: com.kuaishou.weapon.p0.w */
/* JADX INFO: loaded from: classes5.dex */
public class C13012w {

    /* JADX INFO: renamed from: a */
    private Context f54810a;

    /* JADX INFO: renamed from: b */
    private int f54811b;

    /* JADX INFO: renamed from: c */
    private C12996h f54812c;

    public C13012w(Context context) {
        this.f54811b = 0;
        this.f54810a = context;
        C12996h c12996hM58591a = C12996h.m58591a(context, "re_po_rt");
        this.f54812c = c12996hM58591a;
        if (c12996hM58591a != null) {
            this.f54811b = c12996hM58591a.m58601b(C12981dd.f54603r, 0);
        }
    }

    /* JADX INFO: renamed from: a */
    public JSONArray m58749a(int i) {
        try {
            new C12999A(this.f54810a, i);
            JSONArray jsonObject = C12999A.getJsonObject();
            JSONArray jSONArray = new JSONArray();
            if (jsonObject != null) {
                for (int i2 = 0; i2 < jsonObject.length(); i2++) {
                    jSONArray.put(jsonObject.get(i2));
                }
                C12999A.setJsonObject(null);
                return jSONArray;
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public JSONArray m58750b(int i) {
        try {
            return m58751c(i);
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: c */
    public JSONArray m58751c(int i) {
        return m58752d(i);
    }

    /* JADX INFO: renamed from: d */
    public JSONArray m58752d(int i) {
        String[] packagesForUid;
        JSONArray jSONArray = new JSONArray();
        try {
            PackageManager packageManager = this.f54810a.getPackageManager();
            for (int i2 = 1000; i2 <= 19999; i2++) {
                try {
                    packagesForUid = packageManager.getPackagesForUid(i2);
                } catch (Exception unused) {
                    packagesForUid = null;
                }
                if (packagesForUid != null) {
                    for (String str : packagesForUid) {
                        try {
                            PackageInfo packageInfo = packageManager.getPackageInfo(str, 0);
                            if (i != 1 || (packageInfo.applicationInfo.flags & 1) != 1) {
                                C13011v c13011v = new C13011v(packageInfo, this.f54810a);
                                c13011v.m58745h();
                                jSONArray.put(c13011v.m58748k());
                            }
                        } catch (Exception unused2) {
                        }
                    }
                }
            }
        } catch (Exception unused3) {
        }
        return jSONArray;
    }
}
