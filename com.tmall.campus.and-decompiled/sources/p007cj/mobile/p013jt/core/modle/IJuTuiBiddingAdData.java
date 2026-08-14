package p007cj.mobile.p013jt.core.modle;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public interface IJuTuiBiddingAdData {

    public enum LOSS_REASON {
        PRICE_FILTER(5001),
        OTHER(6001);

        public final int code;

        LOSS_REASON(int i) {
            this.code = i;
        }
    }

    long getEcpm();

    Map<String, String> getExtra();

    void notifyLoss(float f, LOSS_REASON loss_reason, String str);

    void notifyWin(float f);
}
