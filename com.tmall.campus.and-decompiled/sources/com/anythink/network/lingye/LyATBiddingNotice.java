package com.anythink.network.lingye;

import com.anythink.core.api.ATAdConst;
import com.anythink.core.api.ATBiddingNotice;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class LyATBiddingNotice implements ATBiddingNotice {

    /* JADX INFO: renamed from: b */
    private static final String f19631b = "LyATBiddingNotice";

    /* JADX INFO: renamed from: a */
    private final Object f19632a;

    public LyATBiddingNotice(Object obj) {
        this.f19632a = obj;
    }

    @Override // com.anythink.core.api.ATBiddingNotice
    public ATAdConst.CURRENCY getNoticePriceCurrency() {
        return ATAdConst.CURRENCY.RMB_CENT;
    }

    @Override // com.anythink.core.api.ATBiddingNotice
    public void notifyBidDisplay(boolean z, double d) {
    }

    @Override // com.anythink.core.api.ATBiddingNotice
    public synchronized void notifyBidLoss(String str, double d, Map<String, Object> map) {
    }

    @Override // com.anythink.core.api.ATBiddingNotice
    public synchronized void notifyBidWin(double d, double d2, Map<String, Object> map) {
    }
}
