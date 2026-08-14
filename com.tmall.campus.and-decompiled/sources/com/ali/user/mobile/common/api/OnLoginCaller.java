package com.ali.user.mobile.common.api;

import com.ali.user.mobile.rpc.RpcResponse;

/* JADX INFO: loaded from: classes.dex */
public interface OnLoginCaller {
    void failLogin();

    void filterLogin(RpcResponse rpcResponse);
}
