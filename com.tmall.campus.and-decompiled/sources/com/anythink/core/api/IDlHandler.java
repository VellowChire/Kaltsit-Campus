package com.anythink.core.api;

import android.content.Context;
import com.anythink.core.common.p121h.AbstractC4681w;
import com.anythink.core.common.p121h.C4682x;
import com.anythink.core.common.p144k.InterfaceC4814a;
import com.anythink.core.common.p144k.InterfaceC4815b;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public interface IDlHandler {
    int checkDataFetchType(AbstractC4681w abstractC4681w, C4682x c4682x);

    void cleanExpiredInfo();

    void fillDataFetchStatus(Context context, AbstractC4681w abstractC4681w, C4682x c4682x);

    void fillRequestDataForDl(JSONObject jSONObject);

    IExHandlerBaseAd getBaseAdHandler();

    void handleOfferClick(Context context, C4682x c4682x, AbstractC4681w abstractC4681w, String str, String str2, Runnable runnable, InterfaceC4815b interfaceC4815b);

    void onAppForegroundStatusChanged(boolean z);

    void onApplicationBoot();

    void openDataConfirmDialog(Context context, AbstractC4681w abstractC4681w, C4682x c4682x, InterfaceC4814a interfaceC4814a);
}
