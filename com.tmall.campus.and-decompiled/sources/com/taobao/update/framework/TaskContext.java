package com.taobao.update.framework;

import android.content.Context;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;

/* JADX INFO: loaded from: classes7.dex */
public class TaskContext {
    public Context context;
    public int errorCode;
    public String errorMsg;
    public boolean success = true;

    public String toString() {
        return "TaskContext{success=" + this.success + ", errorCode=" + this.errorCode + ", errorMsg='" + this.errorMsg + DinamicTokenizer.TokenSQ + ", context=" + this.context + DinamicTokenizer.TokenRBR;
    }
}
