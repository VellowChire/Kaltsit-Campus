package com.ali.user.mobile.exception;

import com.ali.user.mobile.rpc.RpcResponse;
import com.ali.user.mobile.utils.ResourceUtil;

/* JADX INFO: loaded from: classes.dex */
public class LoginException<T> {
    private Throwable cause;
    private int code;
    private String message;
    private RpcResponse<T> orinResponse;

    public LoginException(int i, String str, RpcResponse<T> rpcResponse) {
        ResourceUtil.getNetworkError();
        this.code = i;
        this.message = str;
        this.orinResponse = rpcResponse;
    }

    public LoginException(int i, String str) {
        ResourceUtil.getNetworkError();
        this.code = i;
        this.message = str;
    }

    public LoginException(int i, Throwable th) {
        this.message = ResourceUtil.getNetworkError();
        this.code = i;
        this.cause = th;
    }

    public RpcResponse<T> getOrinResponse() {
        return this.orinResponse;
    }

    public int getCode() {
        return this.code;
    }

    public String getMsg() {
        return this.message;
    }

    public static String format(Integer num, String str) {
        StringBuilder sb = new StringBuilder();
        sb.append("LoginException: ");
        if (num != null) {
            sb.append("[");
            sb.append(num);
            sb.append("]");
        }
        sb.append(" : ");
        if (str != null) {
            sb.append(str);
        }
        return sb.toString();
    }
}
