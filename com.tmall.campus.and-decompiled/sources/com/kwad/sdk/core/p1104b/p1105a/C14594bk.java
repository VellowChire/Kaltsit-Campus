package com.kwad.sdk.core.p1104b.p1105a;

import com.kwad.sdk.commercial.p1088a.C14467b;
import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.InterfaceC14990d;
import com.kwad.sdk.utils.C15548ac;
import com.taobao.android.weex_framework.monitor.MUSMonitor;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.core.b.a.bk */
/* JADX INFO: loaded from: classes5.dex */
public final class C14594bk implements InterfaceC14990d<C14467b> {
    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo67250a(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        m67326a((C14467b) interfaceC14555b, jSONObject);
    }

    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ JSONObject mo67251b(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        return m67327b((C14467b) interfaceC14555b, jSONObject);
    }

    /* JADX INFO: renamed from: a */
    private static void m67326a(C14467b c14467b, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        c14467b.status = jSONObject.optInt("status");
        c14467b.url = jSONObject.optString("url");
        Object obj = JSONObject.NULL;
        if (obj.toString().equals(c14467b.url)) {
            c14467b.url = "";
        }
        c14467b.aJY = jSONObject.optString("url_host");
        if (obj.toString().equals(c14467b.aJY)) {
            c14467b.aJY = "";
        }
        c14467b.downloadId = jSONObject.optString("download_id");
        if (obj.toString().equals(c14467b.downloadId)) {
            c14467b.downloadId = "";
        }
        c14467b.aJZ = jSONObject.optString("apk_package");
        if (obj.toString().equals(c14467b.aJZ)) {
            c14467b.aJZ = "";
        }
        c14467b.aKa = jSONObject.optString("apk_name");
        if (obj.toString().equals(c14467b.aKa)) {
            c14467b.aKa = "";
        }
        c14467b.aKb = jSONObject.optLong("apk_size");
        c14467b.downloadTime = jSONObject.optLong(MUSMonitor.KEY_DOWNLOAD_TIME);
        c14467b.aKc = jSONObject.optLong("apk_cur_size");
        c14467b.aKd = jSONObject.optInt("apk_install_type");
        c14467b.aKe = jSONObject.optInt("apk_install_source");
    }

    /* JADX INFO: renamed from: b */
    private static JSONObject m67327b(C14467b c14467b, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        int i = c14467b.status;
        if (i != 0) {
            C15548ac.putValue(jSONObject, "status", i);
        }
        String str = c14467b.url;
        if (str != null && !str.equals("")) {
            C15548ac.putValue(jSONObject, "url", c14467b.url);
        }
        String str2 = c14467b.aJY;
        if (str2 != null && !str2.equals("")) {
            C15548ac.putValue(jSONObject, "url_host", c14467b.aJY);
        }
        String str3 = c14467b.downloadId;
        if (str3 != null && !str3.equals("")) {
            C15548ac.putValue(jSONObject, "download_id", c14467b.downloadId);
        }
        String str4 = c14467b.aJZ;
        if (str4 != null && !str4.equals("")) {
            C15548ac.putValue(jSONObject, "apk_package", c14467b.aJZ);
        }
        String str5 = c14467b.aKa;
        if (str5 != null && !str5.equals("")) {
            C15548ac.putValue(jSONObject, "apk_name", c14467b.aKa);
        }
        long j = c14467b.aKb;
        if (j != 0) {
            C15548ac.putValue(jSONObject, "apk_size", j);
        }
        long j2 = c14467b.downloadTime;
        if (j2 != 0) {
            C15548ac.putValue(jSONObject, MUSMonitor.KEY_DOWNLOAD_TIME, j2);
        }
        long j3 = c14467b.aKc;
        if (j3 != 0) {
            C15548ac.putValue(jSONObject, "apk_cur_size", j3);
        }
        int i2 = c14467b.aKd;
        if (i2 != 0) {
            C15548ac.putValue(jSONObject, "apk_install_type", i2);
        }
        int i3 = c14467b.aKe;
        if (i3 != 0) {
            C15548ac.putValue(jSONObject, "apk_install_source", i3);
        }
        return jSONObject;
    }
}
