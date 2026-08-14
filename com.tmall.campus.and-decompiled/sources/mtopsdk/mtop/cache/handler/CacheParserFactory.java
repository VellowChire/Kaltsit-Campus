package mtopsdk.mtop.cache.handler;

import anetwork.network.cache.RpcCache;

/* JADX INFO: loaded from: classes8.dex */
public class CacheParserFactory {
    public static ICacheParser createCacheParser(RpcCache.CacheStatus cacheStatus) {
        if (cacheStatus == null) {
            return new EmptyCacheParser();
        }
        int i = C254661.$SwitchMap$anetwork$network$cache$RpcCache$CacheStatus[cacheStatus.ordinal()];
        if (i == 1) {
            return new FreshCacheParser();
        }
        if (i == 2) {
            return new ExpiredCacheParser();
        }
        return new EmptyCacheParser();
    }

    /* JADX INFO: renamed from: mtopsdk.mtop.cache.handler.CacheParserFactory$1 */
    public static /* synthetic */ class C254661 {
        static final /* synthetic */ int[] $SwitchMap$anetwork$network$cache$RpcCache$CacheStatus;

        static {
            int[] iArr = new int[RpcCache.CacheStatus.values().length];
            $SwitchMap$anetwork$network$cache$RpcCache$CacheStatus = iArr;
            try {
                iArr[RpcCache.CacheStatus.FRESH.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$anetwork$network$cache$RpcCache$CacheStatus[RpcCache.CacheStatus.NEED_UPDATE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }
}
