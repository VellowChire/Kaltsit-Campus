package com.p1574uc.webview.internal.interfaces;

import com.p1574uc.webview.base.annotations.Interface;

/* JADX INFO: compiled from: U4Source */
/* JADX INFO: loaded from: classes8.dex */
@Interface
public interface ISnapshotRequestResult {
    void cancelRequest();

    boolean requestCanceled();

    boolean requestSucceed();
}
