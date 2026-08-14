package com.byazt.p303cj;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.text.TextUtils;
import com.byazt.p600qa.C9549fo;
import com.byazt.p675tg.InterfaceC10114vf;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.cj.qa */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 759, 50})
public class C7376qa extends AbstractC7377t {

    /* JADX INFO: renamed from: i */
    public final Context f31079i;

    /* JADX INFO: renamed from: w */
    public final C7381y f31080w;

    public C7376qa(Context context, C7381y c7381y) {
        super(false, false);
        this.f31079i = context;
        this.f31080w = c7381y;
    }

    @Override // com.byazt.p303cj.AbstractC7377t
    /* JADX INFO: renamed from: vf */
    public boolean mo31043vf(JSONObject jSONObject) throws JSONException {
        int i;
        ApplicationInfo applicationInfo;
        int i2;
        String packageName = this.f31079i.getPackageName();
        PackageInfo packageInfo = null;
        if (TextUtils.isEmpty(this.f31080w.m31109sh())) {
            jSONObject.put("package", packageName);
        } else {
            if (C9549fo.f42876a) {
                C9549fo.m45787vf("has zijie pkg", null);
            }
            jSONObject.put("package", this.f31080w.m31109sh());
            jSONObject.put("real_package_name", packageName);
        }
        try {
            packageInfo = this.f31079i.getPackageManager().getPackageInfo(packageName, 0);
        } catch (Throwable unused) {
        }
        if (packageInfo != null) {
            try {
                i = packageInfo.versionCode;
            } catch (Throwable th) {
                C9549fo.m45783a(th);
                return false;
            }
        } else {
            i = 0;
        }
        if (!TextUtils.isEmpty(this.f31080w.m31107r())) {
            jSONObject.put("app_version", this.f31080w.m31107r());
        } else {
            jSONObject.put("app_version", packageInfo != null ? packageInfo.versionName : "");
        }
        if (!TextUtils.isEmpty(this.f31080w.m31077ab())) {
            jSONObject.put("app_version_minor", this.f31080w.m31077ab());
        } else {
            jSONObject.put("app_version_minor", "");
        }
        if (this.f31080w.m31097mg() != 0) {
            jSONObject.put("version_code", this.f31080w.m31097mg());
        } else {
            jSONObject.put("version_code", i);
        }
        if (this.f31080w.m31088gn() != 0) {
            jSONObject.put("update_version_code", this.f31080w.m31088gn());
        } else {
            jSONObject.put("update_version_code", i);
        }
        if (this.f31080w.m31100n() != 0) {
            jSONObject.put("manifest_version_code", this.f31080w.m31100n());
        } else {
            jSONObject.put("manifest_version_code", i);
        }
        if (!TextUtils.isEmpty(this.f31080w.m31121yz())) {
            jSONObject.put("app_name", this.f31080w.m31121yz());
        }
        if (!TextUtils.isEmpty(this.f31080w.m31108s())) {
            jSONObject.put("tweaked_channel", this.f31080w.m31108s());
        }
        if (packageInfo == null || (applicationInfo = packageInfo.applicationInfo) == null || (i2 = applicationInfo.labelRes) <= 0) {
            return true;
        }
        jSONObject.put("display_name", this.f31079i.getString(i2));
        return true;
    }
}
