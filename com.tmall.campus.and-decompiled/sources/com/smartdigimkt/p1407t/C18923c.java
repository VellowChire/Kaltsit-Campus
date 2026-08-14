package com.smartdigimkt.p1407t;

import android.content.Context;
import com.smartdigimkt.p1318e3.C17795b;
import com.smartdigimkt.p1343i3.AbstractC18074c;
import com.smartdigimkt.p1440y2.C19229g;
import com.smartdigimkt.sdk.api.IExHandlerBaseAd;

/* JADX INFO: renamed from: com.smartdigimkt.t.c */
/* JADX INFO: loaded from: classes6.dex */
public final class C18923c implements IExHandlerBaseAd {

    /* JADX INFO: renamed from: b */
    public static volatile C18923c f69925b;

    /* JADX INFO: renamed from: a */
    public final IExHandlerBaseAd f69926a;

    public C18923c() {
        C17795b c17795bM78226e = C19229g.m78213f().m78226e();
        if (c17795bM78226e != null) {
            this.f69926a = c17795bM78226e.getBaseAdHandler();
        }
    }

    /* JADX INFO: renamed from: a */
    public static C18923c m77861a() {
        if (f69925b == null) {
            synchronized (C18923c.class) {
                try {
                    if (f69925b == null) {
                        f69925b = new C18923c();
                    }
                } finally {
                }
            }
        }
        return f69925b;
    }

    @Override // com.smartdigimkt.sdk.api.IExHandlerBaseAd
    public final void addDataFetchListener(IExHandlerBaseAd.DataFetchListener dataFetchListener) {
        IExHandlerBaseAd iExHandlerBaseAd = this.f69926a;
        if (iExHandlerBaseAd == null || dataFetchListener == null) {
            return;
        }
        iExHandlerBaseAd.addDataFetchListener(dataFetchListener);
    }

    @Override // com.smartdigimkt.sdk.api.IExHandlerBaseAd
    public final void addDataFetchListenerV2(IExHandlerBaseAd.DataFetchListener dataFetchListener) {
        IExHandlerBaseAd iExHandlerBaseAd = this.f69926a;
        if (iExHandlerBaseAd == null || dataFetchListener == null) {
            return;
        }
        iExHandlerBaseAd.addDataFetchListenerV2(dataFetchListener);
    }

    @Override // com.smartdigimkt.sdk.api.IExHandlerBaseAd
    public final void onAdxAdDestroy(Context context) {
        IExHandlerBaseAd iExHandlerBaseAd = this.f69926a;
        if (iExHandlerBaseAd != null) {
            iExHandlerBaseAd.onAdxAdDestroy(context);
        }
    }

    @Override // com.smartdigimkt.sdk.api.IExHandlerBaseAd
    public final void pause(AbstractC18074c abstractC18074c) {
        IExHandlerBaseAd iExHandlerBaseAd = this.f69926a;
        if (iExHandlerBaseAd == null || abstractC18074c == null) {
            return;
        }
        iExHandlerBaseAd.pause(abstractC18074c);
    }

    @Override // com.smartdigimkt.sdk.api.IExHandlerBaseAd
    public final void removeDataFetchListener(IExHandlerBaseAd.DataFetchListener dataFetchListener) {
        IExHandlerBaseAd iExHandlerBaseAd = this.f69926a;
        if (iExHandlerBaseAd == null || dataFetchListener == null) {
            return;
        }
        iExHandlerBaseAd.removeDataFetchListener(dataFetchListener);
    }

    @Override // com.smartdigimkt.sdk.api.IExHandlerBaseAd
    public final void removeDataFetchListenerV2(IExHandlerBaseAd.DataFetchListener dataFetchListener) {
        IExHandlerBaseAd iExHandlerBaseAd = this.f69926a;
        if (iExHandlerBaseAd == null || dataFetchListener == null) {
            return;
        }
        iExHandlerBaseAd.removeDataFetchListenerV2(dataFetchListener);
    }

    @Override // com.smartdigimkt.sdk.api.IExHandlerBaseAd
    public final void updateOfferInfoWithDataInfo(AbstractC18074c abstractC18074c) {
        IExHandlerBaseAd iExHandlerBaseAd = this.f69926a;
        if (iExHandlerBaseAd == null || abstractC18074c == null) {
            return;
        }
        iExHandlerBaseAd.updateOfferInfoWithDataInfo(abstractC18074c);
    }
}
