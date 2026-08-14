package com.byazt.eln;

import android.net.Uri;
import android.text.TextUtils;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bytedance.pangle.provider.ContentProviderManager;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.eln.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 952, 16})
public class C7648vf {
    /* JADX INFO: renamed from: vf */
    public static String m33162vf(String str, String str2, Uri uri) {
        if (str2 == null || TextUtils.isEmpty(str2)) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(ContentProviderManager.PLUGIN_PROCESS_NAME, str);
            jSONObject.put("plugin_pkg_name", str2);
            jSONObject.put(ContentProviderManager.PROVIDER_URI, uri != null ? uri.toString() : "");
        } catch (Throwable unused) {
        }
        return jSONObject.toString();
    }
}
