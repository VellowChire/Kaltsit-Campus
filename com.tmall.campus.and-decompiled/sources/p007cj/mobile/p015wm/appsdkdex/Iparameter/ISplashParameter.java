package p007cj.mobile.p015wm.appsdkdex.Iparameter;

import p007cj.mobile.p015wm.common.Ibase.IBaseParameter;
import p007cj.mobile.p015wm.common.Ilistener.XAdSplashListener;
import p007cj.mobile.p015wm.common.bean.SplashBean;

/* JADX INFO: loaded from: classes.dex */
public interface ISplashParameter extends IBaseParameter<SplashBean> {
    int getCountDownDuration();

    XAdSplashListener getSplashListener();

    boolean isMuted();
}
