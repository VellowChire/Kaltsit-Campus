package com.alibaba.android.status;

import com.alibaba.android.core.CashierPresenter;
import com.alibaba.android.status.defaultHandler.EmptyHandler;
import com.alibaba.android.status.defaultHandler.ErrorHandler;
import com.alibaba.android.status.defaultHandler.LoadingHandler;
import com.alibaba.android.widget.PayAggrementDialog;
import mtopsdk.mtop.domain.MtopResponse;

/* JADX INFO: loaded from: classes2.dex */
public class StatusManager {
    public PayAggrementDialog dialog;
    public IEmpty mEmptyHandler;
    public IError mErrorHandler;
    public LoadingHandler mLoadingHandler;
    public CashierPresenter mPresenter;

    public StatusManager(CashierPresenter cashierPresenter) {
        this.mPresenter = cashierPresenter;
        this.dialog = new PayAggrementDialog(this.mPresenter.getContext());
        setDefaultValues();
    }

    public final void setDefaultValues() {
        this.mLoadingHandler = new LoadingHandler();
        this.mErrorHandler = new ErrorHandler();
        this.mEmptyHandler = new EmptyHandler();
    }

    public void showLoading(int i) {
        LoadingHandler loadingHandler = this.mLoadingHandler;
        if (loadingHandler != null) {
            CashierPresenter cashierPresenter = this.mPresenter;
            loadingHandler.onShowLoading(cashierPresenter, cashierPresenter.getContext(), i);
        }
    }

    public void dismissLoading(int i) {
        LoadingHandler loadingHandler = this.mLoadingHandler;
        if (loadingHandler != null) {
            CashierPresenter cashierPresenter = this.mPresenter;
            loadingHandler.onFinishLoading(cashierPresenter, cashierPresenter.getContext(), i);
        }
    }

    public void notifyOnError(int i, MtopResponse mtopResponse) {
        IError iError = this.mErrorHandler;
        if (iError != null) {
            CashierPresenter cashierPresenter = this.mPresenter;
            iError.onError(cashierPresenter, cashierPresenter.getContext(), i, mtopResponse);
        }
    }

    public void notifyOnEmpty(int i, MtopResponse mtopResponse) {
        IEmpty iEmpty = this.mEmptyHandler;
        if (iEmpty != null) {
            CashierPresenter cashierPresenter = this.mPresenter;
            iEmpty.onEmpty(cashierPresenter, cashierPresenter.getContext(), i, mtopResponse);
        }
    }

    public void showAggrementPayConfirm(AggrementCallback aggrementCallback) {
        this.dialog.setCallback(aggrementCallback).show();
    }

    public boolean needRemind() {
        return this.dialog.needRemind();
    }
}
