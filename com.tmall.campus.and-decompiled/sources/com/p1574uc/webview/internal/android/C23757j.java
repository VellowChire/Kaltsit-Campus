package com.p1574uc.webview.internal.android;

import android.annotation.TargetApi;
import android.webkit.WebMessage;

/* JADX INFO: renamed from: com.uc.webview.internal.android.j */
/* JADX INFO: compiled from: U4Source */
/* JADX INFO: loaded from: classes8.dex */
@TargetApi(23)
public final class C23757j extends WebMessage {

    /* JADX INFO: renamed from: a */
    private com.p1574uc.webview.export.WebMessage f74299a;

    public C23757j(com.p1574uc.webview.export.WebMessage webMessage) {
        super(webMessage.getData());
        this.f74299a = webMessage;
    }

    @Override // android.webkit.WebMessage
    public final String getData() {
        return this.f74299a.getData();
    }
}
