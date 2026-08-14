package com.taobao.android.remoteso;

import androidx.annotation.NonNull;
import com.taobao.android.remoteso.api.assets.IRemoAssets;
import com.taobao.android.remoteso.api.fetcher.RSoFetcherInterface;
import com.taobao.android.remoteso.api.loader.RSoLoaderInterface;

/* JADX INFO: loaded from: classes6.dex */
public class EmptyRSoCore implements IRSoCore {
    @Override // com.taobao.android.remoteso.IRSoCore
    @NonNull
    public RSoLoaderInterface loader() {
        return EmptyLoaderImpl.sFallbackLoader;
    }

    @Override // com.taobao.android.remoteso.IRSoCore
    @NonNull
    public RSoFetcherInterface fetcher() {
        return EmptyFetcherImpl.sFallbackFetcher;
    }

    @Override // com.taobao.android.remoteso.IRSoCore
    @NonNull
    public IRemoAssets remoAssets() {
        return EmptyRemoAssets.INSTANCE;
    }
}
