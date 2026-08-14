package com.octopus.p1218ad.topon;

import com.anythink.core.api.ATAdConst;
import com.anythink.core.api.ATBiddingNotice;
import com.octopus.p1218ad.IBidding;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class OctopusBiddingNotice implements ATBiddingNotice {
    private IBidding octopusAd;

    @Override // com.anythink.core.api.ATBiddingNotice
    public void notifyBidDisplay(boolean z, double d) {
    }

    public OctopusBiddingNotice(IBidding iBidding) {
        this.octopusAd = iBidding;
    }

    @Override // com.anythink.core.api.ATBiddingNotice
    public void notifyBidWin(double d, double d2, Map<String, Object> map) {
        IBidding iBidding = this.octopusAd;
        if (iBidding != null) {
            iBidding.sendWinNotice((int) d2);
            this.octopusAd = null;
        }
    }

    @Override // com.anythink.core.api.ATBiddingNotice
    public void notifyBidLoss(String str, double d, Map<String, Object> map) {
        String str2;
        if (this.octopusAd != null) {
            str.hashCode();
            switch (str) {
                case "2":
                    str2 = "1005";
                    break;
                case "102":
                case "103":
                    str2 = "1002";
                    break;
                default:
                    str2 = "OTHER";
                    break;
            }
            this.octopusAd.sendLossNotice((int) d, str2, "OTHER");
            this.octopusAd = null;
        }
    }

    @Override // com.anythink.core.api.ATBiddingNotice
    public ATAdConst.CURRENCY getNoticePriceCurrency() {
        return ATAdConst.CURRENCY.RMB_CENT;
    }
}
