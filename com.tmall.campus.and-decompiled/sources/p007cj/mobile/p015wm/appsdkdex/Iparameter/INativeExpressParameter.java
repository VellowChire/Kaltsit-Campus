package p007cj.mobile.p015wm.appsdkdex.Iparameter;

import p007cj.mobile.p015wm.common.Ibase.IBaseParameter;
import p007cj.mobile.p015wm.common.Ilistener.XAdNativeExpressListener;
import p007cj.mobile.p015wm.common.bean.NativeExpressBean;

/* JADX INFO: loaded from: classes.dex */
public interface INativeExpressParameter extends IBaseParameter<NativeExpressBean> {
    XAdNativeExpressListener getNativeExpressListener();

    boolean isMuted();
}
