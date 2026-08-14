package com.alibaba.android.split.status;

/* JADX INFO: loaded from: classes2.dex */
public class StatusObservebleInternal implements StatusObserveble {
    public StatusObserveble delegate;

    public StatusObservebleInternal(StatusObserveble statusObserveble) {
        this.delegate = statusObserveble;
    }
}
