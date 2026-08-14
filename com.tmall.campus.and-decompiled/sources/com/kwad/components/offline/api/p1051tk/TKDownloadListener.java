package com.kwad.components.offline.api.p1051tk;

import androidx.annotation.NonNull;
import com.kwad.components.offline.api.p1051tk.model.StyleTemplate;

/* JADX INFO: loaded from: classes5.dex */
public interface TKDownloadListener {
    void onFailed(String str);

    void onSuccess(@NonNull StyleTemplate styleTemplate);
}
