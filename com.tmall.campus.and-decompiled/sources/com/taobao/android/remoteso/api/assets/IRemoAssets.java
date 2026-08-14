package com.taobao.android.remoteso.api.assets;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes6.dex */
public interface IRemoAssets {
    @NonNull
    CheckAssetsResult checkAssets(@NonNull String str);

    @NonNull
    OpenAssetsResult openAssetsSync(@NonNull String str);
}
