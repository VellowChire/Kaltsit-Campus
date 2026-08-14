package p007cj.mobile.p015wm.okhttp.adapter;

import p007cj.mobile.p015wm.dexc;
import p007cj.mobile.p015wm.okhttp.cache.CacheMode;
import p007cj.mobile.p015wm.okhttp.cache.policy.CachePolicy;
import p007cj.mobile.p015wm.okhttp.cache.policy.DefaultCachePolicy;
import p007cj.mobile.p015wm.okhttp.cache.policy.FirstCacheRequestPolicy;
import p007cj.mobile.p015wm.okhttp.cache.policy.NoCachePolicy;
import p007cj.mobile.p015wm.okhttp.cache.policy.NoneCacheRequestPolicy;
import p007cj.mobile.p015wm.okhttp.cache.policy.RequestFailedCachePolicy;
import p007cj.mobile.p015wm.okhttp.callback.Callback;
import p007cj.mobile.p015wm.okhttp.model.Response;
import p007cj.mobile.p015wm.okhttp.request.base.Request;
import p007cj.mobile.p015wm.okhttp.utils.HttpUtils;

/* JADX INFO: loaded from: classes.dex */
public class CacheCall<T> implements Call<T> {
    public CachePolicy<T> policy;
    public Request<T, ? extends Request> request;

    /* JADX INFO: renamed from: cj.mobile.wm.okhttp.adapter.CacheCall$1 */
    public static /* synthetic */ class C26991 {
        public static final /* synthetic */ int[] $SwitchMap$cj$mobile$wm$okhttp$cache$CacheMode;

        static {
            int[] iArr = new int[CacheMode.values().length];
            $SwitchMap$cj$mobile$wm$okhttp$cache$CacheMode = iArr;
            try {
                iArr[CacheMode.DEFAULT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$cj$mobile$wm$okhttp$cache$CacheMode[CacheMode.IF_NONE_CACHE_REQUEST.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$cj$mobile$wm$okhttp$cache$CacheMode[CacheMode.FIRST_CACHE_THEN_REQUEST.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$cj$mobile$wm$okhttp$cache$CacheMode[CacheMode.REQUEST_FAILED_READ_CACHE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$cj$mobile$wm$okhttp$cache$CacheMode[CacheMode.NO_CACHE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public CacheCall(Request<T, ? extends Request> request) {
        this.policy = null;
        this.request = request;
        this.policy = preparePolicy();
    }

    private CachePolicy<T> preparePolicy() {
        if (this.request.getCacheMode() == null) {
            this.request.cacheMode(CacheMode.NO_CACHE);
        }
        int i = C26991.$SwitchMap$cj$mobile$wm$okhttp$cache$CacheMode[this.request.getCacheMode().ordinal()];
        this.policy = i != 1 ? i != 2 ? i != 3 ? i != 4 ? new NoCachePolicy<>(this.request) : new RequestFailedCachePolicy<>(this.request) : new FirstCacheRequestPolicy<>(this.request) : new NoneCacheRequestPolicy<>(this.request) : new DefaultCachePolicy<>(this.request);
        if (this.request.getCachePolicy() != null) {
            this.policy = this.request.getCachePolicy();
        }
        HttpUtils.checkNotNull(this.policy, dexc.dexa("qpmjdz!>>!ovmm"));
        return this.policy;
    }

    @Override // p007cj.mobile.p015wm.okhttp.adapter.Call
    public void cancel() {
        this.policy.cancel();
    }

    @Override // p007cj.mobile.p015wm.okhttp.adapter.Call
    /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
    public Call<T> m86914clone() {
        return new CacheCall(this.request);
    }

    @Override // p007cj.mobile.p015wm.okhttp.adapter.Call
    public Response<T> execute() {
        return this.policy.requestSync(this.policy.prepareCache());
    }

    @Override // p007cj.mobile.p015wm.okhttp.adapter.Call
    public void execute(Callback<T> callback) {
        HttpUtils.checkNotNull(callback, dexc.dexa("dbmmcbdl!>>!ovmm"));
        this.policy.requestAsync(this.policy.prepareCache(), callback);
    }

    @Override // p007cj.mobile.p015wm.okhttp.adapter.Call
    public Request getRequest() {
        return this.request;
    }

    @Override // p007cj.mobile.p015wm.okhttp.adapter.Call
    public boolean isCanceled() {
        return this.policy.isCanceled();
    }

    @Override // p007cj.mobile.p015wm.okhttp.adapter.Call
    public boolean isExecuted() {
        return this.policy.isExecuted();
    }
}
