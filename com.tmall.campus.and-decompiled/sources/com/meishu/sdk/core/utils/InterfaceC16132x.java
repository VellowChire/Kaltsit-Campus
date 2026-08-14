package com.meishu.sdk.core.utils;

import android.graphics.Bitmap;
import com.meishu.sdk.core.domain.HttpResponse;
import java.io.IOException;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.meishu.sdk.core.utils.x */
/* JADX INFO: compiled from: HttpGetBitmapCallback.java */
/* JADX INFO: loaded from: classes5.dex */
public interface InterfaceC16132x {
    /* JADX INFO: renamed from: a */
    void mo71922a(HttpResponse<byte[]> httpResponse, Bitmap bitmap, Bitmap bitmap2) throws IOException;

    void onFailure(@NotNull IOException iOException);
}
