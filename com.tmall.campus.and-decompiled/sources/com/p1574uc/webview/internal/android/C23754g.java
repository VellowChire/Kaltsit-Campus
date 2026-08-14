package com.p1574uc.webview.internal.android;

import com.p1574uc.webview.export.WebBackForwardList;
import com.p1574uc.webview.export.WebHistoryItem;

/* JADX INFO: renamed from: com.uc.webview.internal.android.g */
/* JADX INFO: compiled from: U4Source */
/* JADX INFO: loaded from: classes8.dex */
final class C23754g extends WebBackForwardList {

    /* JADX INFO: renamed from: com.uc.webview.internal.android.g$a */
    /* JADX INFO: compiled from: U4Source */
    public class a extends WebHistoryItem {
        public a(android.webkit.WebHistoryItem webHistoryItem) {
            this.mItem = webHistoryItem;
        }
    }

    public C23754g(android.webkit.WebBackForwardList webBackForwardList) {
        this.mList = webBackForwardList;
    }

    @Override // com.p1574uc.webview.export.WebBackForwardList
    public final WebHistoryItem createItem(android.webkit.WebHistoryItem webHistoryItem) {
        return new a(webHistoryItem);
    }
}
