package com.taobao.android.remoteso;

import androidx.annotation.NonNull;
import com.taobao.android.remoteso.api.RSoException;
import com.taobao.android.remoteso.api.assets.CheckAssetsResult;
import com.taobao.android.remoteso.api.assets.IRemoAssets;
import com.taobao.android.remoteso.api.assets.OpenAssetsResult;

/* JADX INFO: loaded from: classes6.dex */
public class EmptyRemoAssets implements IRemoAssets {
    public static final IRemoAssets INSTANCE = new EmptyRemoAssets();

    @Override // com.taobao.android.remoteso.api.assets.IRemoAssets
    @NonNull
    public CheckAssetsResult checkAssets(@NonNull String str) {
        return new CheckAssetsResult(str, 1);
    }

    @Override // com.taobao.android.remoteso.api.assets.IRemoAssets
    @NonNull
    public OpenAssetsResult openAssetsSync(@NonNull String str) {
        return new OpenAssetsResult(str, null, RSoException.error(1001));
    }
}
