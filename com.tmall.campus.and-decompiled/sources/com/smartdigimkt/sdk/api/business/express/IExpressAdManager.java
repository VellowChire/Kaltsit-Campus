package com.smartdigimkt.sdk.api.business.express;

import android.content.Context;
import com.smartdigimkt.p1337h3.C18016a;
import com.smartdigimkt.p1343i3.AbstractC18074c;
import com.smartdigimkt.p1343i3.C18073b;
import com.smartdigimkt.p1347j1.InterfaceC18104b;
import com.smartdigimkt.p1347j1.InterfaceC18105c;

/* JADX INFO: loaded from: classes6.dex */
public abstract class IExpressAdManager {
    public abstract IExpressComponent createExpressComponent(Context context, C18016a c18016a, AbstractC18074c abstractC18074c, InterfaceC18104b interfaceC18104b);

    public abstract void handleExpressAdResourceRequest(C18073b c18073b, C18016a c18016a, InterfaceC18105c interfaceC18105c);

    public abstract void initExpressSDK(C18073b c18073b);

    public abstract boolean isLocalResourceReady(C18073b c18073b, C18016a c18016a);
}
