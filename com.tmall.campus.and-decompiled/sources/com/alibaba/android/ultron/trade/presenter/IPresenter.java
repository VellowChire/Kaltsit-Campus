package com.alibaba.android.ultron.trade.presenter;

import android.app.Activity;
import com.alibaba.android.ultron.trade.event.base.TradeEventHandler;
import com.alibaba.android.ultron.trade.theme.ThemeManager;
import com.taobao.android.ultron.common.model.IDMComponent;
import com.taobao.android.ultron.datamodel.IDMContext;

/* JADX INFO: loaded from: classes2.dex */
public interface IPresenter {
    Activity getContext();

    IDMContext getDataContext();

    BaseDataManager getDataManager();

    String getModuleName();

    ThemeManager getThemeManager();

    TradeEventHandler getTradeEventHandler();

    BaseViewManager getViewManager();

    void respondToLinkage(IDMComponent iDMComponent);
}
