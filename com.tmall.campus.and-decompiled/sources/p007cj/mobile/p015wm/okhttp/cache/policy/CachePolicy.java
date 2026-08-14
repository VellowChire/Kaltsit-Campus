package p007cj.mobile.p015wm.okhttp.cache.policy;

import okhttp3.Call;
import okhttp3.Response;
import p007cj.mobile.p015wm.okhttp.cache.CacheEntity;
import p007cj.mobile.p015wm.okhttp.callback.Callback;

/* JADX INFO: loaded from: classes.dex */
public interface CachePolicy<T> {
    void cancel();

    boolean isCanceled();

    boolean isExecuted();

    boolean onAnalysisResponse(Call call, Response response);

    void onError(p007cj.mobile.p015wm.okhttp.model.Response<T> response);

    void onSuccess(p007cj.mobile.p015wm.okhttp.model.Response<T> response);

    CacheEntity<T> prepareCache();

    Call prepareRawCall();

    void requestAsync(CacheEntity<T> cacheEntity, Callback<T> callback);

    p007cj.mobile.p015wm.okhttp.model.Response<T> requestSync(CacheEntity<T> cacheEntity);
}
