package com.anythink.core.api;

import com.anythink.core.api.bridge.ATBaseAdAdapter;
import com.anythink.core.common.p121h.C4601a;
import com.anythink.core.common.p121h.C4652bx;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public abstract class MediationBidManager {
    public static final String NO_BID_TOKEN_ERROR = "NO_BID_TOKEN";
    protected String mRequestUrl;

    public interface BidListener {
        void onBidFail(String str);

        void onBidStart(C4652bx c4652bx, ATBaseAdAdapter aTBaseAdAdapter);

        void onBidSuccess(List<C4652bx> list);
    }

    public abstract void notifyWinnerDisplay(String str, C4652bx c4652bx);

    public abstract void startBid(C4601a c4601a, BidListener bidListener);

    public void setBidRequestUrl(String str) {
        this.mRequestUrl = str;
    }
}
