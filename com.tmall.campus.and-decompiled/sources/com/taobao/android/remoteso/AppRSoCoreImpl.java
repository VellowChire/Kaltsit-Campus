package com.taobao.android.remoteso;

import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import com.taobao.android.remoteso.api.assets.IRemoAssets;
import com.taobao.android.remoteso.api.fetcher.BatchFetchCallback;
import com.taobao.android.remoteso.api.fetcher.BatchFetchResult;
import com.taobao.android.remoteso.api.fetcher.FetchCallback;
import com.taobao.android.remoteso.api.fetcher.FetchConfig;
import com.taobao.android.remoteso.api.fetcher.FetchResult;
import com.taobao.android.remoteso.api.fetcher.RSoFetcherInterface;
import com.taobao.android.remoteso.api.loader.RSoLoaderInterface;
import dalvik.system.BaseDexClassLoader;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class AppRSoCoreImpl implements IRSoCore {
    private static final String TAG = "RemoteSo-app";
    private final RSoFetcherInterface fetcher = new AppFetcherImpl();

    @Override // com.taobao.android.remoteso.IRSoCore
    @NonNull
    public RSoLoaderInterface loader() {
        return new EmptyLoaderImpl();
    }

    @Override // com.taobao.android.remoteso.IRSoCore
    @NonNull
    public RSoFetcherInterface fetcher() {
        return this.fetcher;
    }

    @Override // com.taobao.android.remoteso.IRSoCore
    @NonNull
    public IRemoAssets remoAssets() {
        return new EmptyRemoAssets();
    }

    public static class AppFetcherImpl implements RSoFetcherInterface {
        @Override // com.taobao.android.remoteso.api.fetcher.RSoFetcherInterface
        @NonNull
        public FetchResult fetch(@NonNull String str) {
            return buildResult(str);
        }

        @Override // com.taobao.android.remoteso.api.fetcher.RSoFetcherInterface
        @NonNull
        public BatchFetchResult batchFetch(@NonNull List<String> list) {
            ArrayList arrayList = new ArrayList();
            Iterator<String> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(buildResult(it.next()));
            }
            return BatchFetchResult.success(arrayList);
        }

        @Override // com.taobao.android.remoteso.api.fetcher.RSoFetcherInterface
        @NonNull
        public FetchResult fetchSync(@NonNull String str) {
            return buildResult(str);
        }

        @Override // com.taobao.android.remoteso.api.fetcher.RSoFetcherInterface
        public void fetchAsync(@NonNull String str, @NonNull FetchCallback fetchCallback) {
            fetchCallback.onFetchFinished(buildResult(str));
        }

        @Override // com.taobao.android.remoteso.api.fetcher.RSoFetcherInterface
        public void batchFetchAsync(@NonNull List<String> list, @NonNull BatchFetchCallback batchFetchCallback) {
            batchFetchCallback.onFetchFinished(batchFetch(list));
        }

        @Override // com.taobao.android.remoteso.api.fetcher.RSoFetcherInterface
        @NonNull
        public FetchConfig readConfig(@NonNull String str) {
            return FetchConfig.create(str, "_", false);
        }

        @NonNull
        public FetchResult buildResult(@NonNull String str) {
            try {
                ClassLoader classLoader = getClass().getClassLoader();
                if (classLoader instanceof BaseDexClassLoader) {
                    String strFindLibrary = ((BaseDexClassLoader) classLoader).findLibrary(str);
                    if (!TextUtils.isEmpty(strFindLibrary)) {
                        FetchResult fetchResultSuccess = FetchResult.success(str, strFindLibrary);
                        Log.e(AppRSoCoreImpl.TAG, "FetchResult from ClassLoader success, " + fetchResultSuccess);
                        return fetchResultSuccess;
                    }
                }
            } catch (Throwable th) {
                Log.e(AppRSoCoreImpl.TAG, "FetchResult failed", th);
            }
            FetchResult fetchResultFailure = FetchResult.failure(str, -1);
            Log.e(AppRSoCoreImpl.TAG, "FetchResult from ClassLoader failure, " + fetchResultFailure);
            return fetchResultFailure;
        }
    }
}
