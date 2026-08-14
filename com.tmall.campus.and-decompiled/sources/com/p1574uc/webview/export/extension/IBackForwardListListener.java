package com.p1574uc.webview.export.extension;

import com.p1574uc.webview.base.annotations.Api;
import com.p1574uc.webview.export.WebHistoryItem;

/* JADX INFO: compiled from: U4Source */
/* JADX INFO: loaded from: classes8.dex */
@Api
public interface IBackForwardListListener {
    void onIndexChanged(WebHistoryItem webHistoryItem, int i);

    void onNewHistoryItem(WebHistoryItem webHistoryItem);
}
