package com.taobao.weaver.prefetch;

import android.util.Log;
import android.util.LruCache;
import com.taobao.weaver.prefetch.PerformanceData;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes7.dex */
public class WMLPrefetch {
    public static WMLPrefetch sInstance;
    public final List<PrefetchHandler> mPrefetchHandlerRegistry = new CopyOnWriteArrayList();
    public LruCache<String, PrefetchDataResponse> mPrefetchDataCache = new LruCache<>(20);
    public Map<String, List<GetPrefetchCallback>> mPaddingRequestCallbacks = new ConcurrentHashMap();

    public static WMLPrefetch getInstance() {
        if (sInstance == null) {
            synchronized (WMLPrefetch.class) {
                try {
                    if (sInstance == null) {
                        sInstance = new WMLPrefetch();
                    }
                } finally {
                }
            }
        }
        return sInstance;
    }

    public String prefetchData(String str, Map<String, Object> map) {
        Iterator<PrefetchHandler> it = this.mPrefetchHandlerRegistry.iterator();
        if (!it.hasNext()) {
            return null;
        }
        it.next().isSupported(str, map);
        throw null;
    }

    public void getData(String str, GetPrefetchCallback getPrefetchCallback) {
        List<GetPrefetchCallback> list;
        PrefetchDataResponse prefetchDataResponse = this.mPrefetchDataCache.get(str);
        if (prefetchDataResponse != null) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (prefetchDataResponse.performanceData == null) {
                prefetchDataResponse.performanceData = new PerformanceData();
            }
            prefetchDataResponse.performanceData.url = str;
            if (prefetchDataResponse.hasExpired() || prefetchDataResponse.overLimit()) {
                prefetchDataResponse.performanceData.status = PerformanceData.PFResult.DATA_EXPIRED;
                getPrefetchCallback.onError(prefetchDataResponse);
                this.mPrefetchDataCache.remove(str);
                Log.w("Prefetch", "prefetch failed : data expired, key=[" + str + "]");
                return;
            }
            Log.i("Prefetch", "prefetch success, key=[" + str + "]");
            PerformanceData performanceData = prefetchDataResponse.performanceData;
            performanceData.status = PerformanceData.PFResult.SUCCESS;
            performanceData.readTime = System.currentTimeMillis() - jCurrentTimeMillis;
            getPrefetchCallback.onComplete(prefetchDataResponse);
            prefetchDataResponse.markHit();
            if (prefetchDataResponse.overLimit()) {
                this.mPrefetchDataCache.remove(str);
                return;
            }
            return;
        }
        if (this.mPaddingRequestCallbacks.containsKey(str) && (list = this.mPaddingRequestCallbacks.get(str)) != null) {
            list.add(getPrefetchCallback);
            return;
        }
        PrefetchDataResponse prefetchDataResponse2 = new PrefetchDataResponse();
        PerformanceData performanceData2 = new PerformanceData();
        prefetchDataResponse2.performanceData = performanceData2;
        performanceData2.url = str;
        performanceData2.status = PerformanceData.PFResult.NO_PREFETCH_DATA;
        getPrefetchCallback.onError(prefetchDataResponse2);
        Log.w("Prefetch", "prefetch failed : no prefetch data");
    }
}
