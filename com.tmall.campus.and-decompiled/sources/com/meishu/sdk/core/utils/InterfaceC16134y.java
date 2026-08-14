package com.meishu.sdk.core.utils;

import com.meishu.sdk.core.domain.HttpResponse;
import java.io.IOException;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.meishu.sdk.core.utils.y */
/* JADX INFO: compiled from: HttpGetBytesCallback.java */
/* JADX INFO: loaded from: classes5.dex */
public interface InterfaceC16134y {
    void onFailure(@NotNull IOException iOException);

    void onResponse(HttpResponse<byte[]> httpResponse) throws IOException;
}
