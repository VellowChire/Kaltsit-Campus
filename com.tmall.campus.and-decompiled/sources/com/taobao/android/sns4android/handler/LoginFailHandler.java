package com.taobao.android.sns4android.handler;

import com.ali.user.mobile.rpc.RpcResponse;
import com.ali.user.mobile.rpc.login.model.LoginReturnData;

/* JADX INFO: loaded from: classes6.dex */
public interface LoginFailHandler {
    boolean loginFailHandler(RpcResponse<LoginReturnData> rpcResponse);
}
