package com.kwad.components.offline.api.core.adInnerEc;

import androidx.annotation.Keep;

/* JADX INFO: loaded from: classes5.dex */
@Keep
public interface IHostUploadListener {
    void onFailed(int i, String str);

    void onProgress(float f);

    void onSuccess(String str);
}
