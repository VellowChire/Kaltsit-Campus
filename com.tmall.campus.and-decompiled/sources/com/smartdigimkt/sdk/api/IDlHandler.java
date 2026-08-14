package com.smartdigimkt.sdk.api;

import android.content.Context;
import com.smartdigimkt.p1337h3.C18016a;
import com.smartdigimkt.p1343i3.AbstractC18074c;
import com.smartdigimkt.p1379o3.InterfaceC18411a;
import com.smartdigimkt.p1379o3.InterfaceC18412b;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public interface IDlHandler {
    int checkDataFetchType(AbstractC18074c abstractC18074c, C18016a c18016a);

    void cleanExpiredInfo();

    SDMEventInterface createDataFetchListener(SDMEventInterface sDMEventInterface);

    void fillDataFetchStatus(Context context, AbstractC18074c abstractC18074c, C18016a c18016a);

    void fillRequestDataForDl(JSONObject jSONObject);

    IExHandlerBaseAd getBaseAdHandler();

    void handleOfferClick(Context context, C18016a c18016a, AbstractC18074c abstractC18074c, String str, String str2, Runnable runnable, InterfaceC18412b interfaceC18412b);

    void onAppForegroundStatusChanged(boolean z);

    void onApplicationBoot();

    void openDataConfirmDialog(Context context, AbstractC18074c abstractC18074c, C18016a c18016a, InterfaceC18411a interfaceC18411a);

    void registerMarketReceiver(AbstractC18074c abstractC18074c);
}
