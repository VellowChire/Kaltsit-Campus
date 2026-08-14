package com.alibaba.android.status;

import android.content.Context;
import com.alibaba.android.core.CashierPresenter;
import mtopsdk.mtop.domain.MtopResponse;

/* JADX INFO: loaded from: classes2.dex */
public interface IError {
    void onError(CashierPresenter cashierPresenter, Context context, int i, MtopResponse mtopResponse);
}
