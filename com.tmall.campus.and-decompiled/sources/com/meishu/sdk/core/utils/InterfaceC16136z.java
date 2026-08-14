package com.meishu.sdk.core.utils;

import java.io.IOException;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.meishu.sdk.core.utils.z */
/* JADX INFO: compiled from: HttpGetJsonCallback.java */
/* JADX INFO: loaded from: classes5.dex */
public interface InterfaceC16136z<response> {
    /* JADX INFO: renamed from: a */
    void mo71711a(response response) throws IOException;

    void onFailure(@NotNull IOException iOException);
}
