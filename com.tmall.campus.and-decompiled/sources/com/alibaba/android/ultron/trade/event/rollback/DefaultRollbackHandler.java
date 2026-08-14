package com.alibaba.android.ultron.trade.event.rollback;

import com.alibaba.android.ultron.trade.presenter.IPresenter;
import com.taobao.android.ultron.common.model.IDMComponent;

/* JADX INFO: loaded from: classes2.dex */
public class DefaultRollbackHandler implements RollbackHandler {
    public IDMComponent mComponent;
    public IPresenter mPresenter;

    public DefaultRollbackHandler(IDMComponent iDMComponent, IPresenter iPresenter) {
        this.mComponent = iDMComponent;
        this.mPresenter = iPresenter;
        if (iDMComponent != null) {
            iDMComponent.record();
        }
    }

    @Override // com.alibaba.android.ultron.trade.event.rollback.RollbackHandler
    public void rollback() {
        IDMComponent iDMComponent = this.mComponent;
        if (iDMComponent != null) {
            iDMComponent.rollBack();
        }
        IPresenter iPresenter = this.mPresenter;
        if (iPresenter != null) {
            iPresenter.getViewManager().refreshCurrentContainer();
        }
    }
}
