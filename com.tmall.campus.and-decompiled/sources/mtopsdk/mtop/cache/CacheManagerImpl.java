package mtopsdk.mtop.cache;

import anetwork.network.cache.Cache;
import anetwork.network.cache.RpcCache;
import java.net.URL;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import mtopsdk.common.util.HeaderHandlerUtil;
import mtopsdk.common.util.HttpHeaderConstant;
import mtopsdk.common.util.MtopUtils;
import mtopsdk.common.util.StringUtils;
import mtopsdk.common.util.SymbolExpUtil;
import mtopsdk.common.util.TBSdkLog;
import mtopsdk.config.AppConfigManager;
import mtopsdk.framework.domain.MtopContext;
import mtopsdk.mtop.cache.domain.ApiCacheDo;
import mtopsdk.mtop.common.MtopListener;
import mtopsdk.mtop.common.MtopNetworkProp;
import mtopsdk.mtop.domain.MtopRequest;
import mtopsdk.mtop.domain.MtopResponse;
import mtopsdk.mtop.global.SDKUtils;
import mtopsdk.mtop.global.SwitchConfig;
import mtopsdk.mtop.protocol.converter.util.NetworkConverterUtils;
import mtopsdk.mtop.util.ReflectUtil;
import mtopsdk.network.domain.Request;
import mtopsdk.xstate.XState;

/* JADX INFO: loaded from: classes8.dex */
public class CacheManagerImpl implements CacheManager {
    private static final String METHOD_GET = "GET";
    private static final String QUERY_KEY_DATA = "data";
    private static final String QUERY_KEY_WUA = "wua";
    private static final String TAG = "mtopsdk.CacheManagerImpl";
    private Cache cache;

    @Override // mtopsdk.mtop.cache.CacheManager
    public RpcCache getCache(String str, String str2, String str3) {
        return null;
    }

    @Override // mtopsdk.mtop.cache.CacheManager
    public boolean putCache(String str, String str2, MtopResponse mtopResponse) {
        return false;
    }

    public CacheManagerImpl(Cache cache) {
    }

    @Override // mtopsdk.mtop.cache.CacheManager
    public boolean isNeedReadCache(Request request, MtopListener mtopListener) {
        if (!SwitchConfig.getInstance().isGlobalCacheSwitchOpen()) {
            TBSdkLog.m86615i(TAG, request.seqNo, "[isNeedReadCache]GlobalCacheSwitch=false,Don't read local cache.");
            return false;
        }
        if (request != null && "GET".equalsIgnoreCase(request.method)) {
            return !HttpHeaderConstant.NO_CACHE.equalsIgnoreCase(request.header(HttpHeaderConstant.CACHE_CONTROL));
        }
        return false;
    }

    @Override // mtopsdk.mtop.cache.CacheManager
    public boolean isNeedWriteCache(Request request, Map<String, List<String>> map) {
        if (!SwitchConfig.getInstance().isGlobalCacheSwitchOpen()) {
            TBSdkLog.m86615i(TAG, request.seqNo, "[isNeedWriteCache]GlobalCacheSwitch=false,Don't write local cache.");
            return false;
        }
        if (!"GET".equalsIgnoreCase(request.method) || map == null) {
            return false;
        }
        String singleHeaderFieldByKey = HeaderHandlerUtil.getSingleHeaderFieldByKey(map, HttpHeaderConstant.CACHE_CONTROL);
        if (singleHeaderFieldByKey != null && singleHeaderFieldByKey.contains(HttpHeaderConstant.NO_CACHE)) {
            return false;
        }
        String singleHeaderFieldByKey2 = HeaderHandlerUtil.getSingleHeaderFieldByKey(map, HttpHeaderConstant.LAST_MODIFIED);
        String singleHeaderFieldByKey3 = HeaderHandlerUtil.getSingleHeaderFieldByKey(map, HttpHeaderConstant.MTOP_X_ETAG);
        if (singleHeaderFieldByKey3 == null) {
            singleHeaderFieldByKey3 = HeaderHandlerUtil.getSingleHeaderFieldByKey(map, HttpHeaderConstant.ETAG);
        }
        return (singleHeaderFieldByKey == null && singleHeaderFieldByKey2 == null && singleHeaderFieldByKey3 == null) ? false : true;
    }

    @Override // mtopsdk.mtop.cache.CacheManager
    public String getCacheKey(MtopContext mtopContext) {
        List<String> list;
        String str;
        boolean z;
        URL urlInitUrl;
        HashMap map;
        String multiAccountUserId;
        if (mtopContext == null) {
            return null;
        }
        MtopRequest mtopRequest = mtopContext.mtopRequest;
        MtopNetworkProp mtopNetworkProp = mtopContext.property;
        String str2 = mtopContext.baseUrl;
        Map<String, String> map2 = mtopContext.queryParams;
        if (mtopRequest != null && mtopNetworkProp != null && str2 != null && map2 != null) {
            ApiCacheDo apiCacheDoByKey = AppConfigManager.getInstance().getApiCacheDoByKey(mtopRequest.getKey());
            if (apiCacheDoByKey == null) {
                list = null;
                str = "ALL";
                z = true;
            } else {
                z = apiCacheDoByKey.privateScope;
                str = apiCacheDoByKey.cacheKeyType;
                list = apiCacheDoByKey.cacheKeyItems;
            }
            str.hashCode();
            switch (str) {
                case "ALL":
                    urlInitUrl = NetworkConverterUtils.initUrl(str2, map2);
                    break;
                case "EXC":
                    if (list == null) {
                        list = mtopNetworkProp.cacheKeyBlackList;
                    }
                    if (list == null) {
                        urlInitUrl = NetworkConverterUtils.initUrl(str2, map2);
                        break;
                    } else {
                        if (mtopRequest.dataParams != null) {
                            Iterator<String> it = list.iterator();
                            while (it.hasNext()) {
                                mtopRequest.dataParams.remove(it.next());
                            }
                        }
                        String strConvertMapToDataStr = ReflectUtil.convertMapToDataStr(mtopRequest.dataParams);
                        HashMap map3 = new HashMap();
                        for (Map.Entry<String, String> entry : map2.entrySet()) {
                            if ("data".equals(entry.getKey())) {
                                map3.put(entry.getKey(), strConvertMapToDataStr);
                            } else if (!"wua".equalsIgnoreCase(entry.getKey())) {
                                map3.put(entry.getKey(), entry.getValue());
                            }
                        }
                        urlInitUrl = NetworkConverterUtils.initUrl(str2, map3);
                        break;
                    }
                    break;
                case "INC":
                    if (list == null) {
                        urlInitUrl = NetworkConverterUtils.initUrl(str2, null);
                        break;
                    } else {
                        if (mtopRequest.dataParams != null) {
                            map = new HashMap(mtopRequest.dataParams.size());
                            for (String str3 : list) {
                                map.put(str3, mtopRequest.dataParams.get(str3));
                            }
                        } else {
                            map = null;
                        }
                        urlInitUrl = NetworkConverterUtils.initUrl(str2, map);
                        break;
                    }
                    break;
                case "NONE":
                    urlInitUrl = NetworkConverterUtils.initUrl(str2, null);
                    break;
                default:
                    urlInitUrl = NetworkConverterUtils.initUrl(str2, map2);
                    break;
            }
            if (urlInitUrl == null) {
                return null;
            }
            try {
                StringBuilder sb = new StringBuilder(urlInitUrl.getFile());
                if (z && (multiAccountUserId = mtopContext.mtopInstance.getMultiAccountUserId(mtopNetworkProp.userInfo)) != null) {
                    sb.append(multiAccountUserId);
                }
                String str4 = mtopNetworkProp.ttid;
                if (StringUtils.isNotBlank(str4)) {
                    sb.append(str4);
                }
                return sb.toString();
            } catch (Exception e) {
                TBSdkLog.m86612e(TAG, mtopContext.seqNo, "[getCacheKey] getCacheKey error.", e);
            }
        }
        return null;
    }

    @Override // mtopsdk.mtop.cache.CacheManager
    public String getBlockName(String str) {
        ApiCacheDo apiCacheDoByKey;
        String str2;
        return (StringUtils.isBlank(str) || (apiCacheDoByKey = AppConfigManager.getInstance().getApiCacheDoByKey(str)) == null || (str2 = apiCacheDoByKey.blockName) == null) ? "" : str2;
    }

    @Override // mtopsdk.mtop.cache.CacheManager
    @Deprecated
    public String getBlockName(String str, String str2) {
        return getBlockName(StringUtils.concatStr2LowerCase(str, str2));
    }

    private RpcCache handleResponseCacheFlag(String str, RpcCache rpcCache) {
        Map<String, List<String>> map;
        if (rpcCache != null && (map = rpcCache.header) != null) {
            String singleHeaderFieldByKey = HeaderHandlerUtil.getSingleHeaderFieldByKey(map, HttpHeaderConstant.LAST_MODIFIED);
            String singleHeaderFieldByKey2 = HeaderHandlerUtil.getSingleHeaderFieldByKey(map, HttpHeaderConstant.CACHE_CONTROL);
            String singleHeaderFieldByKey3 = HeaderHandlerUtil.getSingleHeaderFieldByKey(map, HttpHeaderConstant.MTOP_X_ETAG);
            if (singleHeaderFieldByKey3 == null) {
                singleHeaderFieldByKey3 = HeaderHandlerUtil.getSingleHeaderFieldByKey(map, HttpHeaderConstant.ETAG);
            }
            if (singleHeaderFieldByKey2 == null && singleHeaderFieldByKey == null && singleHeaderFieldByKey3 == null) {
                return rpcCache;
            }
            if (StringUtils.isNotBlank(singleHeaderFieldByKey2) && StringUtils.isNotBlank(singleHeaderFieldByKey)) {
                rpcCache.lastModified = singleHeaderFieldByKey;
                rpcCache.cacheCreateTime = MtopUtils.convertTimeFormatGMT2Long(singleHeaderFieldByKey);
                String[] strArrSplit = singleHeaderFieldByKey2.split(SymbolExpUtil.SYMBOL_COMMA);
                if (strArrSplit != null) {
                    for (String str2 : strArrSplit) {
                        try {
                            if (str2.contains("max-age=")) {
                                rpcCache.maxAge = Long.parseLong(str2.substring(8));
                            } else if (HttpHeaderConstant.OFFLINE_FLAG_ON.equalsIgnoreCase(str2)) {
                                rpcCache.offline = true;
                            }
                        } catch (Exception unused) {
                            TBSdkLog.m86618w(TAG, str, "[handleResponseCacheFlag] parse cacheControlStr error." + singleHeaderFieldByKey2);
                        }
                    }
                }
            }
            if (StringUtils.isNotBlank(singleHeaderFieldByKey3)) {
                rpcCache.etag = singleHeaderFieldByKey3;
            }
        }
        return rpcCache;
    }

    private RpcCache handleCacheValidation(String str, RpcCache rpcCache) {
        if (rpcCache == null) {
            return rpcCache;
        }
        if (rpcCache.body == null) {
            rpcCache.cacheStatus = RpcCache.CacheStatus.TIMEOUT;
            return rpcCache;
        }
        String str2 = rpcCache.lastModified;
        if (str2 == null && rpcCache.etag == null) {
            if (rpcCache.offline) {
                rpcCache.cacheStatus = RpcCache.CacheStatus.NEED_UPDATE;
            } else {
                rpcCache.cacheStatus = RpcCache.CacheStatus.TIMEOUT;
            }
            return rpcCache;
        }
        if (StringUtils.isNotBlank(str2)) {
            long j = rpcCache.cacheCreateTime;
            long j2 = rpcCache.maxAge;
            long correctionTime = SDKUtils.getCorrectionTime();
            if (correctionTime >= j && correctionTime <= j + j2) {
                rpcCache.cacheStatus = RpcCache.CacheStatus.FRESH;
            } else if (rpcCache.offline) {
                rpcCache.cacheStatus = RpcCache.CacheStatus.NEED_UPDATE;
            } else {
                rpcCache.cacheStatus = RpcCache.CacheStatus.TIMEOUT;
            }
            if (TBSdkLog.isLogEnable(TBSdkLog.LogEnable.InfoEnable)) {
                StringBuilder sb = new StringBuilder(128);
                sb.append("[handleCacheValidation]cacheStatus=");
                sb.append(rpcCache.cacheStatus);
                sb.append(";lastModifiedStr=");
                sb.append(rpcCache.lastModified);
                sb.append(";lastModified=");
                sb.append(j);
                sb.append(";maxAge=");
                sb.append(j2);
                sb.append(";currentTime=");
                sb.append(correctionTime);
                sb.append(";t_offset=");
                sb.append(XState.getTimeOffset());
                TBSdkLog.m86615i(TAG, str, sb.toString());
            }
        } else if (StringUtils.isNotBlank(rpcCache.etag)) {
            rpcCache.cacheStatus = RpcCache.CacheStatus.NEED_UPDATE;
        }
        return rpcCache;
    }
}
