package com.ali.user.mobile.callback;

import com.ali.user.mobile.rpc.RpcResponse;

/* JADX INFO: loaded from: classes.dex */
public interface RpcRequestCallback<T> {
    void onError(RpcResponse<T> rpcResponse);

    void onSuccess(RpcResponse<T> rpcResponse);
}
