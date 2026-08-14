package com.byazt.p303cj;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.byazt.p600qa.C9556vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.taobao.android.weex_framework.common.MUSConfig;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.cj.dt */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 759, 71})
public class C7365dt extends AbstractC7377t {

    /* JADX INFO: renamed from: i */
    public final Context f31055i;

    /* JADX INFO: renamed from: w */
    public final C7381y f31056w;

    public C7365dt(Context context, C7381y c7381y) {
        super(true, false);
        this.f31055i = context;
        this.f31056w = c7381y;
    }

    @Override // com.byazt.p303cj.AbstractC7377t
    @SuppressLint({"MissingPermission"})
    /* JADX INFO: renamed from: vf */
    public boolean mo31043vf(JSONObject jSONObject) throws JSONException, SecurityException {
        jSONObject.put("os", MUSConfig.ANDROID);
        jSONObject.put("os_version", Build.VERSION.RELEASE);
        jSONObject.put("os_api", Build.VERSION.SDK_INT);
        jSONObject.put("device_model", C9556vf.m45825i());
        jSONObject.put("device_brand", Build.BRAND);
        jSONObject.put("device_manufacturer", C9556vf.m45829w());
        jSONObject.put("cpu_abi", Build.CPU_ABI);
        jSONObject.put("build_serial", this.f31056w.m31096m() ? m31044vf(this.f31055i) : this.f31056w.m31084f());
        return true;
    }

    /* JADX INFO: renamed from: vf */
    private static String m31044vf(Context context) {
        String serial = null;
        if (context == null) {
            return null;
        }
        if (context.getApplicationInfo().targetSdkVersion >= 26) {
            try {
                serial = Build.getSerial();
            } catch (Throwable unused) {
            }
        }
        if (TextUtils.isEmpty(serial) || TextUtils.equals(serial, "unknown")) {
            serial = Build.SERIAL;
        }
        return (TextUtils.isEmpty(serial) || TextUtils.equals(serial, "unknown")) ? "" : serial;
    }
}
