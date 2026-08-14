package com.kwad.sdk.core.p1104b.p1105a;

import com.beizi.fusion.asnp.adn.p237ad.model.impl.p240db.AdvertCacheDBModel;
import com.kwad.components.p890ad.splashscreen.SplashPreloadManager;
import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.InterfaceC14990d;
import com.kwad.sdk.utils.C15548ac;
import com.taobao.android.dinamicx.template.DXTemplateStorageManager;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.core.b.a.kl */
/* JADX INFO: loaded from: classes5.dex */
public final class C14838kl implements InterfaceC14990d<SplashPreloadManager.PreLoadItem> {
    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo67250a(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        m67797a((SplashPreloadManager.PreLoadItem) interfaceC14555b, jSONObject);
    }

    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ JSONObject mo67251b(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        return m67798b((SplashPreloadManager.PreLoadItem) interfaceC14555b, jSONObject);
    }

    /* JADX INFO: renamed from: a */
    private static void m67797a(SplashPreloadManager.PreLoadItem preLoadItem, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        preLoadItem.cacheTime = jSONObject.optLong(AdvertCacheDBModel.COLUMN_CACHE_TIME);
        preLoadItem.expiredTime = jSONObject.optLong(DXTemplateStorageManager.CONFIG_KEY_EXPIRED_TIME);
        preLoadItem.preloadId = jSONObject.optString("preloadId");
        if (JSONObject.NULL.toString().equals(preLoadItem.preloadId)) {
            preLoadItem.preloadId = "";
        }
        preLoadItem.materialType = jSONObject.optInt("materialType");
    }

    /* JADX INFO: renamed from: b */
    private static JSONObject m67798b(SplashPreloadManager.PreLoadItem preLoadItem, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        long j = preLoadItem.cacheTime;
        if (j != 0) {
            C15548ac.putValue(jSONObject, AdvertCacheDBModel.COLUMN_CACHE_TIME, j);
        }
        long j2 = preLoadItem.expiredTime;
        if (j2 != 0) {
            C15548ac.putValue(jSONObject, DXTemplateStorageManager.CONFIG_KEY_EXPIRED_TIME, j2);
        }
        String str = preLoadItem.preloadId;
        if (str != null && !str.equals("")) {
            C15548ac.putValue(jSONObject, "preloadId", preLoadItem.preloadId);
        }
        int i = preLoadItem.materialType;
        if (i != 0) {
            C15548ac.putValue(jSONObject, "materialType", i);
        }
        return jSONObject;
    }
}
