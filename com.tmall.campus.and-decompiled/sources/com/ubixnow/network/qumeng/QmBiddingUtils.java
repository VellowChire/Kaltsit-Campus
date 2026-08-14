package com.ubixnow.network.qumeng;

import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.ubixnow.ooooo.o00O00;
import com.ubixnow.ooooo.o00O00O;
import com.ubixnow.ooooo.oO00o00O;
import com.ubixnow.ooooo.oOO00O;

/* JADX INFO: loaded from: classes8.dex */
public class QmBiddingUtils {

    public static class QmBiddingFeedbackBean {
        public int OooO00o;
        public String OooO0O0 = "";
        public String OooO0OO = "";

        public String toString() {
            return "{auctionPrice=" + this.OooO00o + ", lossReason='" + this.OooO0O0 + DinamicTokenizer.TokenSQ + ", winBidder='" + this.OooO0OO + DinamicTokenizer.TokenSQ + DinamicTokenizer.TokenRBR;
        }
    }

    public static QmBiddingFeedbackBean getFailInfo(o00O00 o00o00) {
        QmBiddingFeedbackBean qmBiddingFeedbackBean = new QmBiddingFeedbackBean();
        try {
            if (o00o00.OooO00o) {
                qmBiddingFeedbackBean.OooO00o = (int) o00o00.OooO0O0;
                qmBiddingFeedbackBean.OooO0O0 = "100";
                qmBiddingFeedbackBean.OooO0OO = "other";
            } else {
                oOO00O ooo00o = o00o00.OooO0Oo;
                qmBiddingFeedbackBean.OooO00o = (int) ooo00o.OooO00o;
                qmBiddingFeedbackBean.OooO0O0 = "101";
                int i = ooo00o.OooO0O0;
                if (i != 23) {
                    switch (i) {
                        case 1:
                            qmBiddingFeedbackBean.OooO0OO = "toutiao";
                            break;
                        case 2:
                            qmBiddingFeedbackBean.OooO0OO = "gdt";
                            break;
                        case 3:
                            qmBiddingFeedbackBean.OooO0OO = "kuaishou";
                            break;
                        case 4:
                            qmBiddingFeedbackBean.OooO0OO = "jingdong";
                            break;
                        case 5:
                            qmBiddingFeedbackBean.OooO0OO = "zs";
                            break;
                        case 6:
                            qmBiddingFeedbackBean.OooO0OO = "baidu";
                            break;
                        default:
                            qmBiddingFeedbackBean.OooO0OO = "other";
                            break;
                    }
                } else {
                    qmBiddingFeedbackBean.OooO0OO = "qumeng";
                }
            }
        } catch (Exception e) {
            oO00o00O.OooO00o(e);
        }
        oO00o00O.OooO00o(o00O00O.OooO00o, "趣盟失败信息上报：" + qmBiddingFeedbackBean.toString());
        return qmBiddingFeedbackBean;
    }

    public static int getSecondPrice(o00O00 o00o00) {
        if (o00o00 != null) {
            long j = o00o00.OooO0o0.OooO00o;
            if (j > 0) {
                int i = (int) j;
                oO00o00O.OooO00o(o00O00O.OooO00o, "趣盟成功价格回传价格：" + i);
                return i;
            }
        }
        int i2 = o00o00 != null ? (int) o00o00.OooO0Oo.OooO00o : 0;
        oO00o00O.OooO00o(o00O00O.OooO00o, "趣盟成功价格回传价格：" + i2);
        return i2;
    }
}
