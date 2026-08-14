package mtopsdk.mtop.protocol.converter.impl;

import android.text.TextUtils;
import com.taobao.android.weex_framework.util.AtomString;
import java.net.URL;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import mtopsdk.common.util.HttpHeaderConstant;
import mtopsdk.common.util.StringUtils;
import mtopsdk.common.util.SymbolExpUtil;
import mtopsdk.common.util.TBSdkLog;
import mtopsdk.framework.domain.MtopContext;
import mtopsdk.mtop.common.MtopCallback;
import mtopsdk.mtop.common.MtopNetworkProp;
import mtopsdk.mtop.domain.EnvModeEnum;
import mtopsdk.mtop.domain.MethodEnum;
import mtopsdk.mtop.global.MtopConfig;
import mtopsdk.mtop.global.SwitchConfig;
import mtopsdk.mtop.intf.Mtop;
import mtopsdk.mtop.protocol.converter.INetworkConverter;
import mtopsdk.mtop.protocol.converter.util.NetworkConverterUtils;
import mtopsdk.network.domain.ParcelableRequestBodyImpl;
import mtopsdk.network.domain.Request;

/* JADX INFO: loaded from: classes8.dex */
public abstract class AbstractNetworkConverter implements INetworkConverter {
    private static final int DEFAULT_CONN_TIMEOUT = 10000;
    private static final int DEFAULT_SOCKET_TIMEOUT = 15000;
    private static final String TAG = "mtopsdk.AbstractNetworkConverter";

    public abstract Map<String, String> getHeaderConversionMap();

    /* JADX WARN: Removed duplicated region for block: B:135:0x0301 A[Catch: all -> 0x02f7, TryCatch #3 {all -> 0x02f7, blocks: (B:143:0x031c, B:144:0x0336, B:146:0x0340, B:148:0x034f, B:150:0x0355, B:152:0x0365, B:157:0x0382, B:159:0x0388, B:161:0x038e, B:163:0x03a7, B:165:0x03af, B:170:0x03c8, B:172:0x03ce, B:174:0x03d4, B:168:0x03bc, B:155:0x0374, B:175:0x03ea, B:135:0x0301, B:137:0x0307, B:139:0x030b, B:140:0x0314, B:141:0x0316, B:129:0x02f1), top: B:184:0x02f1 }] */
    @Override // mtopsdk.mtop.protocol.converter.INetworkConverter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Request convert(MtopContext mtopContext) {
        String str;
        Request request;
        String strBuildBaseUrl;
        Iterator<Map.Entry<String, String>> it;
        int length;
        String str2;
        String str3;
        String str4;
        String str5;
        boolean z;
        URL urlInitUrl;
        byte[] bytes;
        String str6;
        byte[] bytes2;
        Set<String> set;
        MtopNetworkProp mtopNetworkProp = mtopContext.property;
        MtopConfig mtopConfig = mtopContext.mtopInstance.getMtopConfig();
        String str7 = mtopContext.seqNo;
        Request.Builder builder = new Request.Builder();
        builder.seqNo(str7);
        builder.reqContext(mtopNetworkProp.reqContext);
        if (!TextUtils.isEmpty(mtopNetworkProp.bizIdStr)) {
            builder.bizId(mtopNetworkProp.bizIdStr);
        } else {
            builder.bizId(mtopNetworkProp.bizId);
        }
        builder.bizTopic(mtopNetworkProp.bizTopic);
        builder.pTraceId(mtopNetworkProp.pTraceId);
        int i = mtopNetworkProp.connTimeout;
        int i2 = mtopNetworkProp.socketTimeout;
        if (!SwitchConfig.getInstance().isCancelDefaultConnTimeout()) {
            if (i == 0) {
                i = 10000;
            }
            if (i2 == 0) {
                i2 = 15000;
            }
        }
        builder.connectTimeout(i);
        builder.readTimeout(i2);
        builder.retryTimes(mtopNetworkProp.retryTimes);
        builder.appKey(mtopNetworkProp.reqAppKey);
        builder.authCode(mtopNetworkProp.authCode);
        builder.streamMode(mtopNetworkProp.streamMode);
        builder.streamTimeout(mtopNetworkProp.streamFirstStageReadTimeMills, mtopNetworkProp.streamSubStageReadTimeMills);
        builder.supportStreamJson(mtopContext.supportStreamJson);
        builder.upstreamCompress(mtopContext.upstreamCompress);
        builder.supportZstdDictionary(mtopContext.supportZstdDictionary);
        builder.cookieDisable(mtopContext.cookieDisable);
        builder.forceCellular(mtopContext.forceCellular);
        builder.clazz(mtopContext.clazz);
        String key = mtopContext.mtopRequest.getKey();
        if (SwitchConfig.getInstance().isSupportZstd() && SwitchConfig.getInstance().supportZstdApiSet != null && SwitchConfig.getInstance().supportZstdApiSet.size() > 0 && (SwitchConfig.getInstance().supportZstdApiSet.contains(AtomString.ATOM__star_) || SwitchConfig.getInstance().supportZstdApiSet.contains(key))) {
            builder.supportZstd(true);
        }
        EnvModeEnum envModeEnum = mtopConfig.envMode;
        if (envModeEnum != null) {
            int i3 = C254831.$SwitchMap$mtopsdk$mtop$domain$EnvModeEnum[envModeEnum.ordinal()];
            if (i3 == 1) {
                builder.env(0);
            } else if (i3 == 2) {
                builder.env(1);
            } else if (i3 == 3 || i3 == 4) {
                builder.env(2);
            }
        }
        MethodEnum methodEnum = mtopNetworkProp.method;
        Map<String, String> map = mtopContext.protocolParams;
        Map<String, String> map2 = mtopNetworkProp.requestHeaders;
        Map<String, String> map3 = mtopConfig.mtopGlobalHeaders;
        if (!map3.isEmpty()) {
            if (map2 != null) {
                Set<String> set2 = SwitchConfig.getInstance().globalHeadersMap.get(key);
                boolean z2 = (set2 == null || set2.isEmpty()) ? false : true;
                for (Map.Entry<String, String> entry : map3.entrySet()) {
                    String key2 = entry.getKey();
                    if (map2.containsKey(key2)) {
                        set = set2;
                    } else if (!z2 || set2.contains(key2)) {
                        set = set2;
                        map2.put(key2, entry.getValue());
                    }
                    set2 = set;
                }
            } else {
                map2 = map3;
            }
        }
        Map<String, String> mapBuildRequestHeaders = buildRequestHeaders(map, map2, mtopConfig.enableHeaderUrlEncode);
        try {
            String strRemove = map.remove("api");
            String strRemove2 = map.remove("v");
            builder.api(strRemove);
            strBuildBaseUrl = buildBaseUrl(mtopContext, strRemove, strRemove2);
            mtopContext.baseUrl = strBuildBaseUrl;
            addMtopSdkProperty(mtopContext.mtopInstance, map);
            Map<String, String> map4 = mtopNetworkProp.queryParameterMap;
            if (map4 != null && !map4.isEmpty()) {
                for (Map.Entry<String, String> entry2 : mtopNetworkProp.queryParameterMap.entrySet()) {
                    map.put(entry2.getKey(), entry2.getValue());
                }
            }
            Map<String, String> map5 = mtopConfig.mtopGlobalQuerys;
            if (!map5.isEmpty()) {
                for (Map.Entry<String, String> entry3 : map5.entrySet()) {
                    String key3 = entry3.getKey();
                    if (!map.containsKey(key3)) {
                        map.put(key3, entry3.getValue());
                    }
                }
            }
            mapBuildRequestHeaders.put("content-type", HttpHeaderConstant.FORM_CONTENT_TYPE);
            it = mapBuildRequestHeaders.entrySet().iterator();
            length = 0;
            str2 = null;
            str3 = null;
            str4 = null;
        } catch (Throwable th) {
            th = th;
            str = str7;
        }
        while (true) {
            str = str7;
            if (!it.hasNext()) {
                break;
            }
            try {
                Map.Entry<String, String> next = it.next();
                Iterator<Map.Entry<String, String>> it2 = it;
                String key4 = next.getKey();
                String value = next.getValue();
                if (!TextUtils.isEmpty(key4)) {
                    length += key4.length();
                }
                if (!TextUtils.isEmpty(value)) {
                    length += value.length();
                    if (HttpHeaderConstant.X_PAGE_URL.equalsIgnoreCase(key4)) {
                        str2 = value;
                    }
                    if ("referer".equalsIgnoreCase(key4)) {
                        str3 = key4;
                        str4 = value;
                    }
                }
                str7 = str;
                it = it2;
            } catch (Throwable th2) {
                th = th2;
            }
            th = th2;
            request = null;
            TBSdkLog.m86612e(TAG, str, "[convert]convert Request failed!", th);
            return request;
        }
        MethodEnum methodEnum2 = MethodEnum.POST;
        String str8 = str3;
        String str9 = str2;
        if (methodEnum2.getMethod().equals(methodEnum.getMethod())) {
            String strCreateParamQueryStr = NetworkConverterUtils.createParamQueryStr(map, SymbolExpUtil.CHARSET_UTF8);
            if (strCreateParamQueryStr != null) {
                try {
                    bytes2 = strCreateParamQueryStr.getBytes(SymbolExpUtil.CHARSET_UTF8);
                } catch (Exception unused) {
                    TBSdkLog.m86610e(TAG, "[createParamPostData]getPostData error");
                    bytes2 = null;
                }
                builder.method(methodEnum.getMethod(), new ParcelableRequestBodyImpl(HttpHeaderConstant.FORM_CONTENT_TYPE, bytes2));
                urlInitUrl = NetworkConverterUtils.initUrl(strBuildBaseUrl, null);
                str5 = key;
                request = null;
            } else {
                bytes2 = null;
                builder.method(methodEnum.getMethod(), new ParcelableRequestBodyImpl(HttpHeaderConstant.FORM_CONTENT_TYPE, bytes2));
                urlInitUrl = NetworkConverterUtils.initUrl(strBuildBaseUrl, null);
                str5 = key;
                request = null;
            }
        } else {
            URL urlInitUrl2 = NetworkConverterUtils.initUrl(strBuildBaseUrl, map);
            boolean zContains = SwitchConfig.getInstance().allowSwitchToPostApiSet != null ? SwitchConfig.getInstance().allowSwitchToPostApiSet.contains(key) : false;
            if (SwitchConfig.getInstance().isEnableLongParamOptimize()) {
                str5 = key;
                if (mtopNetworkProp.allowSwitchToPOST || zContains) {
                    if (urlInitUrl2.toString().length() + length > SwitchConfig.getInstance().getSwitchToPostThreshold()) {
                        TBSdkLog.m86610e(TAG, "switch GET To POST");
                        String strCreateParamQueryStr2 = NetworkConverterUtils.createParamQueryStr(map, SymbolExpUtil.CHARSET_UTF8);
                        if (strCreateParamQueryStr2 != null) {
                            try {
                                bytes = strCreateParamQueryStr2.getBytes(SymbolExpUtil.CHARSET_UTF8);
                            } catch (Exception unused2) {
                                TBSdkLog.m86610e(TAG, "[createParamPostData]getPostData error");
                                bytes = null;
                            }
                            builder.method(methodEnum2.getMethod(), new ParcelableRequestBodyImpl(HttpHeaderConstant.FORM_CONTENT_TYPE, bytes));
                            request = null;
                            try {
                                urlInitUrl = NetworkConverterUtils.initUrl(strBuildBaseUrl, null);
                                z = true;
                            } catch (Throwable th3) {
                                th = th3;
                            }
                        } else {
                            bytes = null;
                            builder.method(methodEnum2.getMethod(), new ParcelableRequestBodyImpl(HttpHeaderConstant.FORM_CONTENT_TYPE, bytes));
                            request = null;
                            urlInitUrl = NetworkConverterUtils.initUrl(strBuildBaseUrl, null);
                            z = true;
                        }
                    }
                    if (!z) {
                        if (!(mtopContext.mtopListener instanceof MtopCallback.MtopCacheListener) && !mtopNetworkProp.useCache) {
                            mapBuildRequestHeaders.put(HttpHeaderConstant.CACHE_CONTROL, HttpHeaderConstant.NO_CACHE);
                            length += 21;
                        }
                        mtopContext.queryParams = map;
                    }
                    mtopContext.stats.hasSwitchToPost = z;
                }
            } else {
                str5 = key;
            }
            request = null;
            urlInitUrl = urlInitUrl2;
            z = false;
            if (!z) {
            }
            mtopContext.stats.hasSwitchToPost = z;
        }
        if (urlInitUrl != null) {
            mtopContext.stats.domain = urlInitUrl.getHost();
            mtopContext.requestTotalLength = urlInitUrl.toString().length() + length;
            builder.url(urlInitUrl.toString());
        }
        if (SwitchConfig.getInstance().isEnableLongParamOptimize() && (mtopContext.requestTotalLength > SwitchConfig.getInstance().getSwitchToPostThreshold() || mtopContext.stats.hasSwitchToPost)) {
            int headerCutThreshold = SwitchConfig.getInstance().getHeaderCutThreshold();
            if (SwitchConfig.getInstance().allowPageUrlCutApiSet != null) {
                if (SwitchConfig.getInstance().allowPageUrlCutApiSet.contains(AtomString.ATOM__star_)) {
                    str6 = str5;
                } else {
                    str6 = str5;
                    if (SwitchConfig.getInstance().allowPageUrlCutApiSet.contains(str6)) {
                    }
                }
                if (!StringUtils.isBlank(str9) && str9.length() > headerCutThreshold) {
                    mapBuildRequestHeaders.put(HttpHeaderConstant.X_PAGE_URL, str9.substring(0, headerCutThreshold));
                    mtopContext.requestTotalLength -= str9.length() - headerCutThreshold;
                }
            } else {
                str6 = str5;
            }
            if (SwitchConfig.getInstance().allowRefererCutApiSet != null && (SwitchConfig.getInstance().allowRefererCutApiSet.contains(AtomString.ATOM__star_) || SwitchConfig.getInstance().allowRefererCutApiSet.contains(str6))) {
                if (!StringUtils.isBlank(str4) && str4.length() > headerCutThreshold) {
                    String str10 = str4;
                    mapBuildRequestHeaders.put(str8, str10.substring(0, headerCutThreshold));
                    mtopContext.requestTotalLength -= str10.length() - headerCutThreshold;
                }
            }
        }
        builder.headers(mapBuildRequestHeaders);
        return builder.build();
    }

    /* JADX INFO: renamed from: mtopsdk.mtop.protocol.converter.impl.AbstractNetworkConverter$1 */
    public static /* synthetic */ class C254831 {
        static final /* synthetic */ int[] $SwitchMap$mtopsdk$mtop$domain$EnvModeEnum;

        static {
            int[] iArr = new int[EnvModeEnum.values().length];
            $SwitchMap$mtopsdk$mtop$domain$EnvModeEnum = iArr;
            try {
                iArr[EnvModeEnum.ONLINE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$mtopsdk$mtop$domain$EnvModeEnum[EnvModeEnum.PREPARE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$mtopsdk$mtop$domain$EnvModeEnum[EnvModeEnum.TEST.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$mtopsdk$mtop$domain$EnvModeEnum[EnvModeEnum.TEST_SANDBOX.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public Map<String, String> buildRequestHeaders(Map<String, String> map, Map<String, String> map2, boolean z) {
        Map<String, String> headerConversionMap = getHeaderConversionMap();
        if (headerConversionMap == null) {
            TBSdkLog.m86610e(TAG, "[buildRequestHeaders]headerConversionMap is null,buildRequestHeaders error.");
            return map2;
        }
        HashMap map3 = new HashMap(64);
        if (map2 != null) {
            for (Map.Entry<String, String> entry : map2.entrySet()) {
                String key = entry.getKey();
                String value = entry.getValue();
                if (z) {
                    if (value != null) {
                        try {
                            value = URLEncoder.encode(value, SymbolExpUtil.CHARSET_UTF8);
                        } catch (Exception unused) {
                            TBSdkLog.m86610e(TAG, "[buildRequestHeaders]urlEncode " + key + "=" + value + "error");
                        }
                    } else {
                        value = null;
                    }
                }
                map3.put(key, value);
            }
        }
        for (Map.Entry<String, String> entry2 : headerConversionMap.entrySet()) {
            String key2 = entry2.getKey();
            String strRemove = map.remove(entry2.getValue());
            if (strRemove != null) {
                try {
                    map3.put(key2, URLEncoder.encode(strRemove, SymbolExpUtil.CHARSET_UTF8));
                } catch (Exception unused2) {
                    TBSdkLog.m86610e(TAG, "[buildRequestHeaders]urlEncode " + key2 + "=" + strRemove + "error");
                }
            }
        }
        String strRemove2 = map.remove("lng");
        String strRemove3 = map.remove("lat");
        if (strRemove2 != null && strRemove3 != null) {
            StringBuilder sb = new StringBuilder();
            sb.append(strRemove2);
            sb.append(SymbolExpUtil.SYMBOL_COMMA);
            sb.append(strRemove3);
            try {
                map3.put(HttpHeaderConstant.X_LOCATION, URLEncoder.encode(sb.toString(), SymbolExpUtil.CHARSET_UTF8));
            } catch (Exception unused3) {
                TBSdkLog.m86610e(TAG, "[buildRequestHeaders]urlEncode x-location=" + sb.toString() + "error");
            }
        }
        return map3;
    }

    public String buildBaseUrl(MtopContext mtopContext, String str, String str2) {
        StringBuilder sb = new StringBuilder(64);
        try {
            MtopConfig mtopConfig = mtopContext.mtopInstance.getMtopConfig();
            MtopNetworkProp mtopNetworkProp = mtopContext.property;
            mtopNetworkProp.envMode = mtopConfig.envMode;
            sb.append(mtopNetworkProp.protocol.getProtocol());
            String customDomain = getCustomDomain(mtopContext);
            if (StringUtils.isNotBlank(customDomain)) {
                sb.append(customDomain);
            } else {
                sb.append(mtopConfig.mtopDomain.getDomain(mtopContext.property.envMode));
            }
            sb.append("/");
            sb.append(mtopConfig.entrance.getEntrance());
            sb.append("/");
            sb.append(str);
            sb.append("/");
            sb.append(str2);
            sb.append("/");
        } catch (Exception e) {
            TBSdkLog.m86612e(TAG, mtopContext.seqNo, "[buildBaseUrl] build mtop baseUrl error.", e);
        }
        return sb.toString();
    }

    private String getCustomDomain(MtopContext mtopContext) {
        MtopNetworkProp mtopNetworkProp = mtopContext.property;
        if (StringUtils.isNotBlank(mtopNetworkProp.customDomain)) {
            return mtopNetworkProp.customDomain;
        }
        int i = C254831.$SwitchMap$mtopsdk$mtop$domain$EnvModeEnum[mtopNetworkProp.envMode.ordinal()];
        if (i == 1) {
            if (StringUtils.isNotBlank(mtopNetworkProp.customOnlineDomain)) {
                return mtopNetworkProp.customOnlineDomain;
            }
            return null;
        }
        if (i == 2) {
            if (StringUtils.isNotBlank(mtopNetworkProp.customPreDomain)) {
                return mtopNetworkProp.customPreDomain;
            }
            return null;
        }
        if (i == 3 && StringUtils.isNotBlank(mtopNetworkProp.customDailyDomain)) {
            return mtopNetworkProp.customDailyDomain;
        }
        return null;
    }

    public void addMtopSdkProperty(Mtop mtop, Map<String, String> map) {
        if (SwitchConfig.getInstance().isMtopsdkPropertySwitchOpen()) {
            for (Map.Entry<String, String> entry : mtop.getMtopConfig().getMtopProperties().entrySet()) {
                try {
                    String key = entry.getKey();
                    if (StringUtils.isNotBlank(key) && key.startsWith(HttpHeaderConstant.MTOPSDK_PROPERTY_PREFIX)) {
                        map.put(key.substring(8), entry.getValue());
                    }
                } catch (Exception unused) {
                    TBSdkLog.m86610e(TAG, "[addMtopSdkProperty]get mtopsdk properties error,key=" + entry.getKey() + ",value=" + entry.getValue());
                }
            }
        }
    }
}
