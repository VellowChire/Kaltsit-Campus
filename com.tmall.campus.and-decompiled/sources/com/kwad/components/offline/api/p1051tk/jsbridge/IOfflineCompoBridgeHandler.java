package com.kwad.components.offline.api.p1051tk.jsbridge;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes5.dex */
public interface IOfflineCompoBridgeHandler {
    @NonNull
    String getKey();

    void handleJsCall(String str, @NonNull IOfflineCompoCallBackFunction iOfflineCompoCallBackFunction);

    void onDestroy();
}
