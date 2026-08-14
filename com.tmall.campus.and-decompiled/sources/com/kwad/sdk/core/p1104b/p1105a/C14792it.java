package com.kwad.sdk.core.p1104b.p1105a;

import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.InterfaceC14990d;
import com.kwad.sdk.monitor.MediaMessageInfo;
import com.kwad.sdk.utils.C15548ac;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.core.b.a.it */
/* JADX INFO: loaded from: classes5.dex */
public final class C14792it implements InterfaceC14990d<MediaMessageInfo.MediaPermissionInfo> {
    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo67250a(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        m67705a((MediaMessageInfo.MediaPermissionInfo) interfaceC14555b, jSONObject);
    }

    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ JSONObject mo67251b(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        return m67706b((MediaMessageInfo.MediaPermissionInfo) interfaceC14555b, jSONObject);
    }

    /* JADX INFO: renamed from: a */
    private static void m67705a(MediaMessageInfo.MediaPermissionInfo mediaPermissionInfo, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        mediaPermissionInfo.canReadLocation = jSONObject.optInt("canReadLocation");
        mediaPermissionInfo.getLocation = jSONObject.optInt("getLocation");
        mediaPermissionInfo.getKsLocation = jSONObject.optInt("getKsLocation");
        mediaPermissionInfo.canUsePhoneState = jSONObject.optInt("canUsePhoneState");
        mediaPermissionInfo.getImei = jSONObject.optInt("getImei");
        mediaPermissionInfo.getImeis = jSONObject.optInt("getImeis");
        mediaPermissionInfo.getAndroidId = jSONObject.optInt("getAndroidId");
        mediaPermissionInfo.canUseOaid = jSONObject.optInt("canUseOaid");
        mediaPermissionInfo.getOaid = jSONObject.optInt("getOaid");
        mediaPermissionInfo.canUseMacAddress = jSONObject.optInt("canUseMacAddress");
        mediaPermissionInfo.getMacAddress = jSONObject.optInt("getMacAddress");
        mediaPermissionInfo.canUseNetworkState = jSONObject.optInt("canUseNetworkState");
        mediaPermissionInfo.canUseStoragePermission = jSONObject.optInt("canUseStoragePermission");
        mediaPermissionInfo.canReadInstalledPackages = jSONObject.optInt("canReadInstalledPackages");
        mediaPermissionInfo.getInstalledPackages = jSONObject.optInt("getInstalledPackages");
        mediaPermissionInfo.canReadMacAddress = jSONObject.optInt("canReadMacAddress");
        mediaPermissionInfo.canReadNearbyWifiList = jSONObject.optInt("canReadNearbyWifiList");
        mediaPermissionInfo.canReadICCID = jSONObject.optInt("canReadICCID");
    }

    /* JADX INFO: renamed from: b */
    private static JSONObject m67706b(MediaMessageInfo.MediaPermissionInfo mediaPermissionInfo, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        int i = mediaPermissionInfo.canReadLocation;
        if (i != 0) {
            C15548ac.putValue(jSONObject, "canReadLocation", i);
        }
        int i2 = mediaPermissionInfo.getLocation;
        if (i2 != 0) {
            C15548ac.putValue(jSONObject, "getLocation", i2);
        }
        int i3 = mediaPermissionInfo.getKsLocation;
        if (i3 != 0) {
            C15548ac.putValue(jSONObject, "getKsLocation", i3);
        }
        int i4 = mediaPermissionInfo.canUsePhoneState;
        if (i4 != 0) {
            C15548ac.putValue(jSONObject, "canUsePhoneState", i4);
        }
        int i5 = mediaPermissionInfo.getImei;
        if (i5 != 0) {
            C15548ac.putValue(jSONObject, "getImei", i5);
        }
        int i6 = mediaPermissionInfo.getImeis;
        if (i6 != 0) {
            C15548ac.putValue(jSONObject, "getImeis", i6);
        }
        int i7 = mediaPermissionInfo.getAndroidId;
        if (i7 != 0) {
            C15548ac.putValue(jSONObject, "getAndroidId", i7);
        }
        int i8 = mediaPermissionInfo.canUseOaid;
        if (i8 != 0) {
            C15548ac.putValue(jSONObject, "canUseOaid", i8);
        }
        int i9 = mediaPermissionInfo.getOaid;
        if (i9 != 0) {
            C15548ac.putValue(jSONObject, "getOaid", i9);
        }
        int i10 = mediaPermissionInfo.canUseMacAddress;
        if (i10 != 0) {
            C15548ac.putValue(jSONObject, "canUseMacAddress", i10);
        }
        int i11 = mediaPermissionInfo.getMacAddress;
        if (i11 != 0) {
            C15548ac.putValue(jSONObject, "getMacAddress", i11);
        }
        int i12 = mediaPermissionInfo.canUseNetworkState;
        if (i12 != 0) {
            C15548ac.putValue(jSONObject, "canUseNetworkState", i12);
        }
        int i13 = mediaPermissionInfo.canUseStoragePermission;
        if (i13 != 0) {
            C15548ac.putValue(jSONObject, "canUseStoragePermission", i13);
        }
        int i14 = mediaPermissionInfo.canReadInstalledPackages;
        if (i14 != 0) {
            C15548ac.putValue(jSONObject, "canReadInstalledPackages", i14);
        }
        int i15 = mediaPermissionInfo.getInstalledPackages;
        if (i15 != 0) {
            C15548ac.putValue(jSONObject, "getInstalledPackages", i15);
        }
        int i16 = mediaPermissionInfo.canReadMacAddress;
        if (i16 != 0) {
            C15548ac.putValue(jSONObject, "canReadMacAddress", i16);
        }
        int i17 = mediaPermissionInfo.canReadNearbyWifiList;
        if (i17 != 0) {
            C15548ac.putValue(jSONObject, "canReadNearbyWifiList", i17);
        }
        int i18 = mediaPermissionInfo.canReadICCID;
        if (i18 != 0) {
            C15548ac.putValue(jSONObject, "canReadICCID", i18);
        }
        return jSONObject;
    }
}
