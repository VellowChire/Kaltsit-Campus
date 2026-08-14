package com.tencent.p1478mm.opensdk.openapi;

import com.tencent.p1478mm.opensdk.modelbase.BaseReq;
import com.tencent.p1478mm.opensdk.modelbase.BaseResp;

/* JADX INFO: loaded from: classes7.dex */
public interface IWXAPIEventHandler {
    void onReq(BaseReq baseReq);

    void onResp(BaseResp baseResp);
}
