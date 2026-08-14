package com.taobao.android.weex_framework.pool.thread;

/* JADX INFO: loaded from: classes6.dex */
public class ICancellable {
    protected CancelFlag flag;

    public void setFlag(CancelFlag cancelFlag) {
        this.flag = cancelFlag;
    }

    public boolean isCancelled() {
        CancelFlag cancelFlag = this.flag;
        return cancelFlag != null && cancelFlag.isCancelled();
    }
}
