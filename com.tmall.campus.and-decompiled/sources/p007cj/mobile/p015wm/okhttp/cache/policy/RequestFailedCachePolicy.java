package p007cj.mobile.p015wm.okhttp.cache.policy;

import android.util.Log;
import p007cj.mobile.p015wm.dexc;
import p007cj.mobile.p015wm.okhttp.cache.CacheEntity;
import p007cj.mobile.p015wm.okhttp.callback.Callback;
import p007cj.mobile.p015wm.okhttp.model.Response;
import p007cj.mobile.p015wm.okhttp.request.base.Request;

/* JADX INFO: loaded from: classes.dex */
public class RequestFailedCachePolicy<T> extends BaseCachePolicy<T> {
    public static final String TAG = dexc.dexa("XN`SfrvftuGbjmfeDbdif");

    public RequestFailedCachePolicy(Request<T, ? extends Request> request) {
        super(request);
    }

    @Override // p007cj.mobile.p015wm.okhttp.cache.policy.CachePolicy
    public void onError(Response<T> response) {
        try {
            Callback<T> callback = this.mCallback;
            if (callback == null) {
                Log.w(TAG, dexc.dexa("poFssps!nDbmmcbdl!jt!ovmm"));
                return;
            }
            CacheEntity<T> cacheEntity = this.cacheEntity;
            if (cacheEntity != null) {
                this.mCallback.onCacheSuccess(Response.success(true, cacheEntity.getData(), response.getRawCall(), response.getRawResponse()));
            } else {
                callback.onError(response);
            }
            this.mCallback.onFinish();
        } catch (Throwable th) {
            Log.w(TAG, dexc.dexa("poFssps!gbjm-") + Log.getStackTraceString(th));
        }
    }

    @Override // p007cj.mobile.p015wm.okhttp.cache.policy.CachePolicy
    public void onSuccess(Response<T> response) {
        try {
            Callback<T> callback = this.mCallback;
            if (callback != null) {
                callback.onSuccess(response);
                this.mCallback.onFinish();
            } else {
                Log.w(TAG, dexc.dexa("poTvddftt!nDbmmcbdl!jt!ovmm"));
            }
        } catch (Throwable th) {
            Log.w(TAG, dexc.dexa("poTvddftt!gbjm-") + Log.getStackTraceString(th));
        }
    }

    @Override // p007cj.mobile.p015wm.okhttp.cache.policy.CachePolicy
    public void requestAsync(CacheEntity<T> cacheEntity, Callback<T> callback) {
        this.mCallback = callback;
        try {
            prepareRawCall();
            requestNetworkAsync();
        } catch (Throwable th) {
            onError(Response.error(false, this.rawCall, null, th));
        }
    }

    @Override // p007cj.mobile.p015wm.okhttp.cache.policy.CachePolicy
    public Response<T> requestSync(CacheEntity<T> cacheEntity) {
        try {
            prepareRawCall();
            Response<T> responseRequestNetworkSync = requestNetworkSync();
            return (responseRequestNetworkSync.isSuccessful() || cacheEntity == null) ? responseRequestNetworkSync : Response.success(true, cacheEntity.getData(), this.rawCall, responseRequestNetworkSync.getRawResponse());
        } catch (Throwable th) {
            return Response.error(false, this.rawCall, null, th);
        }
    }
}
