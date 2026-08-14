package p007cj.mobile.adsdk.lib.interf;

import p007cj.mobile.InterfaceC1646_m;
import p007cj.mobile.adsdk.lib.model.AdBidLossReason;

/* JADX INFO: loaded from: classes.dex */
public interface PtgAd {
    void destroy();

    InterfaceC1646_m getAdFilterAdapter();

    String getAdId();

    String getConsumer();

    long getEcpm();

    int getInteractionType();

    boolean isReady();

    boolean isResourceLoaded();

    void notifyBidLoss(AdBidLossReason adBidLossReason);

    void notifyBidWin(double d, double d2);

    void setAdFilterAdapter(InterfaceC1646_m interfaceC1646_m);
}
