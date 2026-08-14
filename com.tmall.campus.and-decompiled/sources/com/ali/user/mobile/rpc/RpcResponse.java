package com.ali.user.mobile.rpc;

import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public class RpcResponse<T> implements Serializable {
    public String actionType;
    public int code;
    public String codeGroup;
    public String message;
    public String msgCode;
    public String msgInfo;
    public T returnValue;

    public String toString() {
        return "RpcResponse{code=" + this.code + ", message='" + this.message + DinamicTokenizer.TokenSQ + ", msgCode='" + this.msgCode + DinamicTokenizer.TokenSQ + ", msgInfo='" + this.msgInfo + DinamicTokenizer.TokenSQ + ", codeGroup='" + this.codeGroup + DinamicTokenizer.TokenSQ + ", actionType='" + this.actionType + DinamicTokenizer.TokenSQ + ", returnValue=" + this.returnValue + DinamicTokenizer.TokenRBR;
    }
}
