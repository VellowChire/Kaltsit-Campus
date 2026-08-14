package com.kwad.sdk.core.p1104b.p1105a;

import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.InterfaceC14990d;
import com.kwad.sdk.core.response.model.AdGlobalConfigInfo;
import com.kwad.sdk.utils.C15548ac;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.core.b.a.ji */
/* JADX INFO: loaded from: classes5.dex */
public final class C14808ji implements InterfaceC14990d<AdGlobalConfigInfo.NeoScanAggregationSceneInfo> {
    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo67250a(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        m67737a((AdGlobalConfigInfo.NeoScanAggregationSceneInfo) interfaceC14555b, jSONObject);
    }

    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ JSONObject mo67251b(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        return m67738b((AdGlobalConfigInfo.NeoScanAggregationSceneInfo) interfaceC14555b, jSONObject);
    }

    /* JADX INFO: renamed from: a */
    private static void m67737a(AdGlobalConfigInfo.NeoScanAggregationSceneInfo neoScanAggregationSceneInfo, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        neoScanAggregationSceneInfo.neoCountDownNeedSwipeTrigger = jSONObject.optBoolean("neoCountDownNeedSwipeTrigger");
        neoScanAggregationSceneInfo.neoCountDownTime = jSONObject.optInt("neoCountDownTime");
        neoScanAggregationSceneInfo.noActionStopCountDown = jSONObject.optBoolean("noActionStopCountDown");
        neoScanAggregationSceneInfo.noActionTime = jSONObject.optInt("noActionTime");
        neoScanAggregationSceneInfo.guidSwipezShowMore = jSONObject.optBoolean("guidSwipezShowMore");
        neoScanAggregationSceneInfo.mute = jSONObject.optBoolean("mute");
    }

    /* JADX INFO: renamed from: b */
    private static JSONObject m67738b(AdGlobalConfigInfo.NeoScanAggregationSceneInfo neoScanAggregationSceneInfo, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        boolean z = neoScanAggregationSceneInfo.neoCountDownNeedSwipeTrigger;
        if (z) {
            C15548ac.putValue(jSONObject, "neoCountDownNeedSwipeTrigger", z);
        }
        int i = neoScanAggregationSceneInfo.neoCountDownTime;
        if (i != 0) {
            C15548ac.putValue(jSONObject, "neoCountDownTime", i);
        }
        boolean z2 = neoScanAggregationSceneInfo.noActionStopCountDown;
        if (z2) {
            C15548ac.putValue(jSONObject, "noActionStopCountDown", z2);
        }
        int i2 = neoScanAggregationSceneInfo.noActionTime;
        if (i2 != 0) {
            C15548ac.putValue(jSONObject, "noActionTime", i2);
        }
        boolean z3 = neoScanAggregationSceneInfo.guidSwipezShowMore;
        if (z3) {
            C15548ac.putValue(jSONObject, "guidSwipezShowMore", z3);
        }
        boolean z4 = neoScanAggregationSceneInfo.mute;
        if (z4) {
            C15548ac.putValue(jSONObject, "mute", z4);
        }
        return jSONObject;
    }
}
