package com.alibaba.android.status.defaultHandler;

import android.content.Context;
import android.widget.Toast;
import com.alibaba.android.core.CashierPresenter;
import com.alibaba.android.status.IError;
import mtopsdk.mtop.domain.MtopResponse;

/* JADX INFO: loaded from: classes2.dex */
public class ErrorHandler implements IError {
    @Override // com.alibaba.android.status.IError
    public void onError(CashierPresenter cashierPresenter, Context context, int i, MtopResponse mtopResponse) {
        if (mtopResponse != null) {
            Toast.makeText(context, mtopResponse.getRetMsg(), 0).show();
        }
    }
}
