package p007cj.mobile.p015wm.common.Iinterface;

import android.view.ViewGroup;
import java.util.Map;
import p007cj.mobile.p015wm.common.Ibase.IBaseInterface;
import p007cj.mobile.p015wm.common.Ilistener.XAdSplashListener;
import p007cj.mobile.p015wm.common.bean.WMAdSlot;

/* JADX INFO: loaded from: classes.dex */
public interface ISplashInterface extends IBaseInterface<ISplashInterface> {
    void destroy();

    Map getAdInfo();

    void getBuyerIdWithAdSlotId(String str, IGetBuyerIdListener iGetBuyerIdListener);

    void load(WMAdSlot wMAdSlot, XAdSplashListener xAdSplashListener);

    void show(ViewGroup viewGroup);
}
