package com.alibaba.android.ultron.trade.bridge;

import com.alibaba.android.ultron.trade.presenter.BasePresenter;
import com.alibaba.android.ultron.vfw.web.IWebEventBridge;

/* JADX INFO: loaded from: classes2.dex */
public class ClosePopupBridge implements IWebEventBridge {
    public BasePresenter mPresenter;

    public ClosePopupBridge(BasePresenter basePresenter) {
        this.mPresenter = basePresenter;
    }
}
