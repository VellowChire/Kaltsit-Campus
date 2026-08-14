package com.smartdigimkt.sdk.api;

import android.content.Context;
import com.smartdigimkt.p1343i3.AbstractC18074c;

/* JADX INFO: loaded from: classes6.dex */
public interface IExHandlerBaseAd {

    public interface DataFetchListener {
        AbstractC18074c getBaseAdContent();

        void onStatusChanged(int i, String str);
    }

    void addDataFetchListener(DataFetchListener dataFetchListener);

    void addDataFetchListenerV2(DataFetchListener dataFetchListener);

    void onAdxAdDestroy(Context context);

    void pause(AbstractC18074c abstractC18074c);

    void removeDataFetchListener(DataFetchListener dataFetchListener);

    void removeDataFetchListenerV2(DataFetchListener dataFetchListener);

    void updateOfferInfoWithDataInfo(AbstractC18074c abstractC18074c);
}
