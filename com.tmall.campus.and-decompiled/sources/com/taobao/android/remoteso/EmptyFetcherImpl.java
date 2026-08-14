package com.taobao.android.remoteso;

import androidx.annotation.NonNull;
import com.taobao.android.remoteso.api.RSoException;
import com.taobao.android.remoteso.api.fetcher.BatchFetchCallback;
import com.taobao.android.remoteso.api.fetcher.BatchFetchResult;
import com.taobao.android.remoteso.api.fetcher.FetchCallback;
import com.taobao.android.remoteso.api.fetcher.FetchConfig;
import com.taobao.android.remoteso.api.fetcher.FetchResult;
import com.taobao.android.remoteso.api.fetcher.RSoFetcherInterface;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
class EmptyFetcherImpl implements RSoFetcherInterface {

    @NonNull
    static final RSoFetcherInterface sFallbackFetcher = new EmptyFetcherImpl();
    private static final BatchFetchResult EMPTY_RESULT = BatchFetchResult.failure(RSoException.error(1001));
    private final RSoException EXP_EMPTY_IMPL_FETCH = RSoException.error(1001);
    private final RSoException EXP_EMPTY_IMPL_ASYNC_FETCH = RSoException.error(1001);

    @Override // com.taobao.android.remoteso.api.fetcher.RSoFetcherInterface
    @NonNull
    public FetchResult fetch(@NonNull String str) {
        return FetchResult.failure(str, this.EXP_EMPTY_IMPL_FETCH);
    }

    @Override // com.taobao.android.remoteso.api.fetcher.RSoFetcherInterface
    @NonNull
    public BatchFetchResult batchFetch(@NonNull List<String> list) {
        return EMPTY_RESULT;
    }

    @Override // com.taobao.android.remoteso.api.fetcher.RSoFetcherInterface
    @NonNull
    public FetchResult fetchSync(@NonNull String str) {
        return FetchResult.failure(str, this.EXP_EMPTY_IMPL_FETCH);
    }

    @Override // com.taobao.android.remoteso.api.fetcher.RSoFetcherInterface
    public void fetchAsync(@NonNull String str, @NonNull FetchCallback fetchCallback) {
        fetchCallback.onFetchFinished(FetchResult.failure(str, this.EXP_EMPTY_IMPL_ASYNC_FETCH));
    }

    @Override // com.taobao.android.remoteso.api.fetcher.RSoFetcherInterface
    public void batchFetchAsync(@NonNull List<String> list, @NonNull BatchFetchCallback batchFetchCallback) {
        batchFetchCallback.onFetchFinished(EMPTY_RESULT);
    }

    @Override // com.taobao.android.remoteso.api.fetcher.RSoFetcherInterface
    @NonNull
    public FetchConfig readConfig(@NonNull String str) {
        return FetchConfig.create(str, "_", false);
    }
}
