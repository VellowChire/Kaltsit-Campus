package p007cj.mobile.p015wm.appsdkdex.Iparameter;

import p007cj.mobile.p015wm.common.Ibase.IBaseParameter;
import p007cj.mobile.p015wm.common.Ilistener.XAdInterstitialListener;
import p007cj.mobile.p015wm.common.bean.InterstialBean;

/* JADX INFO: loaded from: classes.dex */
public interface InterstitialParameter extends IBaseParameter<InterstialBean> {
    XAdInterstitialListener getInterstitialistener();

    boolean isMuted();
}
