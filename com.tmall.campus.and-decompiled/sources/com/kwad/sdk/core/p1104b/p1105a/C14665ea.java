package com.kwad.sdk.core.p1104b.p1105a;

import com.kwad.components.core.pfmonitor.model.DiskReportInfo;
import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.InterfaceC14990d;
import com.kwad.sdk.utils.C15548ac;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.core.b.a.ea */
/* JADX INFO: loaded from: classes5.dex */
public final class C14665ea implements InterfaceC14990d<DiskReportInfo> {
    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo67250a(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        m67457a((DiskReportInfo) interfaceC14555b, jSONObject);
    }

    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ JSONObject mo67251b(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        return m67458b((DiskReportInfo) interfaceC14555b, jSONObject);
    }

    /* JADX INFO: renamed from: a */
    private static void m67457a(DiskReportInfo diskReportInfo, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        diskReportInfo.status = jSONObject.optInt("status");
        diskReportInfo.pathList = jSONObject.optString("path_list");
        if (JSONObject.NULL.toString().equals(diskReportInfo.pathList)) {
            diskReportInfo.pathList = "";
        }
    }

    /* JADX INFO: renamed from: b */
    private static JSONObject m67458b(DiskReportInfo diskReportInfo, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        int i = diskReportInfo.status;
        if (i != 0) {
            C15548ac.putValue(jSONObject, "status", i);
        }
        String str = diskReportInfo.pathList;
        if (str != null && !str.equals("")) {
            C15548ac.putValue(jSONObject, "path_list", diskReportInfo.pathList);
        }
        return jSONObject;
    }
}
