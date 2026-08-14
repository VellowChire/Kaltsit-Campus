package p007cj.mobile.p015wm.appsdkdex.Iparameter;

import p007cj.mobile.p015wm.common.Ibase.IBaseParameter;
import p007cj.mobile.p015wm.common.Ilistener.XAdRewardVideoListener;
import p007cj.mobile.p015wm.common.bean.RewordBean;

/* JADX INFO: loaded from: classes.dex */
public interface IRewordParameter extends IBaseParameter<RewordBean> {
    int getOrientation();

    String getRewardExtMap();

    XAdRewardVideoListener getRewardListener();

    String getUserId();

    boolean isMuted();
}
