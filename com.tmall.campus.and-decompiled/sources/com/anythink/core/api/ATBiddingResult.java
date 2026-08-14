package com.anythink.core.api;

import com.anythink.core.api.ATAdConst;
import com.anythink.core.common.p121h.C4684z;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;

/* JADX INFO: loaded from: classes2.dex */
public class ATBiddingResult extends C4684z {
    private ATBiddingResult(boolean z, double d, double d2, String str, ATBiddingNotice aTBiddingNotice, String str2, ATAdConst.CURRENCY currency) {
        super(z, d, d2, str, aTBiddingNotice, str2, currency);
    }

    public static ATBiddingResult success(double d, String str, ATBiddingNotice aTBiddingNotice) {
        return new ATBiddingResult(true, d, d, str, aTBiddingNotice, null, ATAdConst.CURRENCY.USD);
    }

    public static ATBiddingResult success(double d, String str, ATBiddingNotice aTBiddingNotice, ATAdConst.CURRENCY currency) {
        return new ATBiddingResult(true, d, d, str, aTBiddingNotice, null, currency);
    }

    public static ATBiddingResult success(double d, double d2, String str, ATBiddingNotice aTBiddingNotice, ATAdConst.CURRENCY currency) {
        return new ATBiddingResult(true, d, d2, str, aTBiddingNotice, null, currency);
    }

    public static ATBiddingResult fail(String str) {
        return new ATBiddingResult(false, 0.0d, 0.0d, null, null, str, ATAdConst.CURRENCY.USD);
    }

    public static ATBiddingResult fail(String str, ATBiddingNotice aTBiddingNotice, ATAdConst.CURRENCY currency) {
        return new ATBiddingResult(false, 0.0d, 0.0d, null, aTBiddingNotice, str, currency);
    }

    @Override // com.anythink.core.common.p121h.C4684z
    public void setExtra(Object obj) {
        super.setExtra(obj);
    }

    public void setLoseNoticeUrl(String str) {
        this.loseNoticeUrl = str;
    }

    public void setWinNoticeUrl(String str) {
        this.winNoticeUrl = str;
    }

    public String toString() {
        return "ATBiddingResult{isSuccess=" + this.isSuccess + ", originPrice=" + this.originPrice + ", price=" + this.price + ", sortPrice=" + this.sortPrice + ", token='" + this.token + DinamicTokenizer.TokenSQ + ", errorMsg='" + this.errorMsg + DinamicTokenizer.TokenSQ + ", winNoticeUrl='" + this.winNoticeUrl + DinamicTokenizer.TokenSQ + ", loseNoticeUrl='" + this.loseNoticeUrl + DinamicTokenizer.TokenSQ + ", displayNoticeUrl='" + this.displayNoticeUrl + DinamicTokenizer.TokenSQ + ", useType=" + this.useType + ", currency=" + this.currency + ", biddingNotice=" + this.biddingNotice + ", extra=" + this.extra + DinamicTokenizer.TokenRBR;
    }
}
