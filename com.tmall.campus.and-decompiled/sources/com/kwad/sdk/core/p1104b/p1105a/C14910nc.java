package com.kwad.sdk.core.p1104b.p1105a;

import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.InterfaceC14990d;
import com.kwad.sdk.core.request.model.C15129f;
import com.kwad.sdk.utils.C15548ac;
import com.taobao.android.weex_framework.monitor.MUSMonitor;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.core.b.a.nc */
/* JADX INFO: loaded from: classes5.dex */
public final class C14910nc implements InterfaceC14990d<C15129f> {
    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo67250a(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        m67941a((C15129f) interfaceC14555b, jSONObject);
    }

    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ JSONObject mo67251b(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        return m67942b((C15129f) interfaceC14555b, jSONObject);
    }

    /* JADX INFO: renamed from: a */
    private static void m67941a(C15129f c15129f, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        c15129f.adStyle = jSONObject.optInt("adStyle");
        c15129f.taskType = jSONObject.optInt("taskType");
        c15129f.count = jSONObject.optInt(MUSMonitor.MODULE_MEASURE_KEY_COUNT);
        c15129f.aXx = jSONObject.optLong("lastModifiedTime");
    }

    /* JADX INFO: renamed from: b */
    private static JSONObject m67942b(C15129f c15129f, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        int i = c15129f.adStyle;
        if (i != 0) {
            C15548ac.putValue(jSONObject, "adStyle", i);
        }
        int i2 = c15129f.taskType;
        if (i2 != 0) {
            C15548ac.putValue(jSONObject, "taskType", i2);
        }
        int i3 = c15129f.count;
        if (i3 != 0) {
            C15548ac.putValue(jSONObject, MUSMonitor.MODULE_MEASURE_KEY_COUNT, i3);
        }
        long j = c15129f.aXx;
        if (j != 0) {
            C15548ac.putValue(jSONObject, "lastModifiedTime", j);
        }
        return jSONObject;
    }
}
