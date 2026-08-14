package p007cj.mobile.p015wm.okhttp.cache.policy;

import android.util.Log;
import okhttp3.Call;
import okhttp3.Response;
import p007cj.mobile.p015wm.dexc;
import p007cj.mobile.p015wm.okhttp.cache.CacheEntity;
import p007cj.mobile.p015wm.okhttp.callback.Callback;
import p007cj.mobile.p015wm.okhttp.exception.CacheException;
import p007cj.mobile.p015wm.okhttp.request.base.Request;

/* JADX INFO: loaded from: classes.dex */
public class DefaultCachePolicy<T> extends BaseCachePolicy<T> {
    public static final String TAG = dexc.dexa("XN`EfgbvmuDbdifQpmjdz");

    public DefaultCachePolicy(Request<T, ? extends Request> request) {
        super(request);
    }

    @Override // p007cj.mobile.p015wm.okhttp.cache.policy.BaseCachePolicy, p007cj.mobile.p015wm.okhttp.cache.policy.CachePolicy
    public boolean onAnalysisResponse(Call call, Response response) {
        if (response.code() != 304) {
            return false;
        }
        CacheEntity<T> cacheEntity = this.cacheEntity;
        if (cacheEntity == null) {
            onError(p007cj.mobile.p015wm.okhttp.model.Response.error(true, call, response, CacheException.NON_AND_304(this.request.getCacheKey())));
        } else {
            onCacheSuccess(p007cj.mobile.p015wm.okhttp.model.Response.success(true, cacheEntity.getData(), call, response));
        }
        return true;
    }

    public void onCacheSuccess(p007cj.mobile.p015wm.okhttp.model.Response<T> response) {
        try {
            Callback<T> callback = this.mCallback;
            if (callback != null) {
                callback.onCacheSuccess(response);
                this.mCallback.onFinish();
            } else {
                Log.w(TAG, dexc.dexa("poDbdifTvddftt!nDbmmcbdl!jt!ovmm"));
            }
        } catch (Throwable th) {
            Log.w(TAG, dexc.dexa("poDbdifTvddftt!gbjm-") + Log.getStackTraceString(th));
        }
    }

    @Override // p007cj.mobile.p015wm.okhttp.cache.policy.CachePolicy
    public void onError(p007cj.mobile.p015wm.okhttp.model.Response<T> response) {
        try {
            Callback<T> callback = this.mCallback;
            if (callback != null) {
                callback.onError(response);
                this.mCallback.onFinish();
            } else {
                Log.w(TAG, dexc.dexa("poFssps!nDbmmcbdl!jt!ovmm"));
            }
        } catch (Throwable th) {
            Log.w(TAG, dexc.dexa("poFssps!gbjm-") + Log.getStackTraceString(th));
        }
    }

    @Override // p007cj.mobile.p015wm.okhttp.cache.policy.CachePolicy
    public void onSuccess(p007cj.mobile.p015wm.okhttp.model.Response<T> response) {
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
            onError(p007cj.mobile.p015wm.okhttp.model.Response.error(false, this.rawCall, null, th));
        }
    }

    @Override // p007cj.mobile.p015wm.okhttp.cache.policy.CachePolicy
    public p007cj.mobile.p015wm.okhttp.model.Response<T> requestSync(CacheEntity<T> cacheEntity) {
        try {
            prepareRawCall();
            p007cj.mobile.p015wm.okhttp.model.Response<T> responseRequestNetworkSync = requestNetworkSync();
            return (responseRequestNetworkSync.isSuccessful() && responseRequestNetworkSync.code() == 304) ? cacheEntity == null ? p007cj.mobile.p015wm.okhttp.model.Response.error(true, this.rawCall, responseRequestNetworkSync.getRawResponse(), CacheException.NON_AND_304(this.request.getCacheKey())) : p007cj.mobile.p015wm.okhttp.model.Response.success(true, cacheEntity.getData(), this.rawCall, responseRequestNetworkSync.getRawResponse()) : responseRequestNetworkSync;
        } catch (Throwable th) {
            return p007cj.mobile.p015wm.okhttp.model.Response.error(false, this.rawCall, null, th);
        }
    }
}
