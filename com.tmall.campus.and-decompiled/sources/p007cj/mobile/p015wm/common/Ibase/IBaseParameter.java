package p007cj.mobile.p015wm.common.Ibase;

import android.content.Context;
import p007cj.mobile.p015wm.common.Iinterface.IGetBuyerIdListener;

/* JADX INFO: loaded from: classes.dex */
public interface IBaseParameter<T> {
    int getAdHeight();

    String getAdSlotId();

    int getAdWidth();

    IGetBuyerIdListener getBuyerIdListener();

    Context getContext();

    T getExtraBean();

    String getServerBidToken();
}
