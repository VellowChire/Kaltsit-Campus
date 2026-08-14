package com.anythink.core.api;

import android.content.Context;
import com.anythink.core.common.p121h.AbstractC4681w;

/* JADX INFO: loaded from: classes2.dex */
public interface IExHandlerBaseAd {

    public interface DataFetchListener {
        AbstractC4681w getBaseAdContent();

        void onStatusChanged(String str);
    }

    void addDataFetchListener(DataFetchListener dataFetchListener);

    void onAdxAdDestroy(Context context);

    void pause(AbstractC4681w abstractC4681w);

    void removeDataFetchListener(DataFetchListener dataFetchListener);

    void updateOfferInfoWithDataInfo(AbstractC4681w abstractC4681w);
}
