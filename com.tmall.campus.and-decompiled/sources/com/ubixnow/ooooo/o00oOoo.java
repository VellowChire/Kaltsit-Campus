package com.ubixnow.ooooo;

import java.util.Objects;

/* JADX INFO: compiled from: AbsBiddingFeedbackAdapter.java */
/* JADX INFO: loaded from: classes8.dex */
public abstract class o00oOoo extends o00O000o {
    public long biddingLossWinPrice;
    public long biddingWinSecondPrice;
    public o00O00OO feedBackEventListener;
    public String feedBackFailRequestId;
    public boolean isReportFail;
    public boolean isReportSucc;
    public int platformId;

    /* JADX INFO: compiled from: AbsBiddingFeedbackAdapter.java */
    public class OooO00o implements o00O00OO {
        public OooO00o() {
        }

        @Override // com.ubixnow.ooooo.o00O00OO
        public void OooO00o(String str) {
            if (Objects.equals(o00oOoo.this.feedBackFailRequestId, str)) {
                o00oOoo.this.notifyShow();
            }
        }

        @Override // com.ubixnow.ooooo.o00O00OO
        public void OooO0O0(String str) {
            if (Objects.equals(o00oOoo.this.feedBackFailRequestId, str)) {
                o00oOoo.this.notifyClick();
            }
        }
    }

    private void initKsFeedbackListener(o00O00 o00o00, String str) {
        if (o00o00.OooO00o || this.platformId != 3) {
            return;
        }
        this.feedBackFailRequestId = str;
        this.feedBackEventListener = new OooO00o();
    }

    public void biddingLoss(o00O00 o00o00, String str) {
        if (this.isReportFail) {
            return;
        }
        this.isReportFail = true;
        this.biddingLossWinPrice = o00o00.OooO0Oo.OooO00o;
        oO00o00O.OooO00o(o00O00O.OooO00o, "广告源失败上报：一价：" + o00o00.OooO0Oo.OooO00o);
        o00o00.OooO0OO = str;
        initKsFeedbackListener(o00o00, str);
        notifyLoss(o00o00);
    }

    public void biddingWin(o00O00 o00o00) {
        if (this.isReportSucc) {
            return;
        }
        this.isReportSucc = true;
        long j = o00o00.OooO0o0.OooO00o;
        if (j == 0) {
            this.biddingWinSecondPrice = o00o00.OooO0Oo.OooO00o;
        } else {
            this.biddingWinSecondPrice = j;
        }
        oO00o00O.OooO00o(o00O00O.OooO00o, "广告源成功上报信息：一价：" + o00o00.OooO0Oo.OooO00o + " 二价：" + o00o00.OooO0o0.OooO00o + " 广告源：" + o00o00.OooO0Oo.OooO0O0);
        notifyWin(o00o00);
    }

    public void notifyClick() {
    }

    public void notifyLoss(o00O00 o00o00) {
    }

    public void notifyShow() {
    }

    public void notifyWin(o00O00 o00o00) {
    }
}
