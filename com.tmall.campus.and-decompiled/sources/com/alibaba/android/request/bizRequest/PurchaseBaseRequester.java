package com.alibaba.android.request.bizRequest;

import android.content.Context;
import com.alibaba.android.ultron.trade.data.request.AbsRequester;
import com.alibaba.android.ultron.trade.data.request.Request;
import com.alibaba.android.ultron.trade.presenter.BaseDataManager;

/* JADX INFO: loaded from: classes2.dex */
public abstract class PurchaseBaseRequester extends AbsRequester {
    public PurchaseBaseRequester(BaseDataManager baseDataManager, Context context, Request request) {
        super(baseDataManager, context, request);
    }
}
