package com.p1274qq.p1275e.ads;

import com.p1274qq.p1275e.comm.p1276pi.IBiddingLoss;
import com.p1274qq.p1275e.comm.util.AdError;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public abstract class NativeAbstractAD<T extends IBiddingLoss> extends AbstractAD<T> implements IBiddingLoss {

    public interface BasicADListener {
        void onNoAD(AdError adError);
    }

    @Override // com.p1274qq.p1275e.ads.AbstractAD
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void mo76119a(T t) {
    }

    @Override // com.p1274qq.p1275e.comm.p1276pi.IBiddingLoss
    public void sendLossNotification(Map<String, Object> map) {
        this.f64599a.sendLossNotification(map);
    }
}
