package com.ali.user.mobile.rpc.filter;

import com.ali.user.mobile.rpc.RpcResponse;

/* JADX INFO: loaded from: classes.dex */
public interface IAfterFilter<T> {
    String doAfter(RpcResponse<T> rpcResponse);
}
