package mtopsdk.ssrcore.network.impl;

import android.net.Uri;
import android.text.TextUtils;
import com.taobao.mtop.SsrRequest;
import java.net.URL;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import mtopsdk.common.util.HttpHeaderConstant;
import mtopsdk.common.util.SymbolExpUtil;
import mtopsdk.common.util.TBSdkLog;
import mtopsdk.mtop.common.MtopNetworkProp;
import mtopsdk.mtop.domain.EnvModeEnum;
import mtopsdk.mtop.global.MtopConfig;
import mtopsdk.mtop.global.SwitchConfig;
import mtopsdk.mtop.protocol.converter.util.NetworkConverterUtils;
import mtopsdk.network.domain.Request;
import mtopsdk.ssrcore.SsrContext;
import mtopsdk.ssrcore.network.inter.ISsrNetworkConverter;

/* JADX INFO: loaded from: classes8.dex */
public abstract class AbstractSsrNetworkConverter implements ISsrNetworkConverter {
    private static final String TAG = "ssr.AbstractSsrNetworkConverter";

    public abstract Map<String, String> getHeaderConversionMap();

    /* JADX WARN: Removed duplicated region for block: B:49:0x0115  */
    @Override // mtopsdk.ssrcore.network.inter.ISsrNetworkConverter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Request convert(SsrContext ssrContext) {
        URL url;
        MtopNetworkProp mtopNetworkProp = ssrContext.property;
        MtopConfig mtopConfig = ssrContext.mtopInstance.getMtopConfig();
        String str = ssrContext.seqNo;
        SsrRequest ssrRequest = ssrContext.ssrRequest;
        try {
            Request.Builder builder = new Request.Builder();
            builder.seqNo(str);
            builder.appKey(mtopNetworkProp.reqAppKey);
            builder.authCode(mtopNetworkProp.authCode);
            boolean z = false;
            builder.setFollowRedirects(false);
            builder.retryTimes(mtopNetworkProp.retryTimes);
            builder.supportZstd(SwitchConfig.getInstance().isSsrSupportZstd());
            EnvModeEnum envModeEnum = mtopConfig.envMode;
            if (envModeEnum != null) {
                int i = C255141.$SwitchMap$mtopsdk$mtop$domain$EnvModeEnum[envModeEnum.ordinal()];
                if (i == 1) {
                    builder.env(0);
                } else if (i == 2) {
                    builder.env(1);
                } else if (i == 3 || i == 4) {
                    builder.env(2);
                }
            }
            Map<String, String> map = ssrContext.protocolParams;
            Map<String, String> map2 = mtopConfig.mtopGlobalHeaders;
            Map<String, String> map3 = mtopNetworkProp.requestHeaders;
            if (map2.isEmpty()) {
                map2 = map3;
            } else if (map3 != null) {
                String path = Uri.parse(ssrRequest.url).getPath();
                Set<String> set = TextUtils.isEmpty(path) ? SwitchConfig.getInstance().ssrGlobalHeadersMap.get(path) : null;
                if (set != null && !set.isEmpty()) {
                    z = true;
                }
                for (Map.Entry<String, String> entry : map2.entrySet()) {
                    String key = entry.getKey();
                    if (!map3.containsKey(key) && (!z || set.contains(key))) {
                        map3.put(key, entry.getValue());
                    }
                }
                map2 = map3;
            }
            Map<String, String> mapBuildRequestHeaders = buildRequestHeaders(map, map2, mtopConfig.enableHeaderUrlEncode);
            if (map != null) {
                builder.api(map.remove("api"));
                if (TextUtils.isEmpty(Uri.parse(ssrRequest.url).getQuery())) {
                    url = NetworkConverterUtils.initUrl(ssrRequest.url, map);
                } else {
                    String strCreateParamQueryStr = NetworkConverterUtils.createParamQueryStr(map, SymbolExpUtil.CHARSET_UTF8);
                    url = TextUtils.isEmpty(strCreateParamQueryStr) ? null : new URL(ssrRequest.url + "&" + strCreateParamQueryStr);
                }
            }
            builder.url(url == null ? ssrRequest.url : url.toString());
            builder.headers(mapBuildRequestHeaders);
            return builder.build();
        } catch (Throwable th) {
            TBSdkLog.m86612e(TAG, str, "[convert]convert Request failed!", th);
            return null;
        }
    }

    /* JADX INFO: renamed from: mtopsdk.ssrcore.network.impl.AbstractSsrNetworkConverter$1 */
    public static /* synthetic */ class C255141 {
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
                if ("user-agent".equalsIgnoreCase(key)) {
                    key = "user-agent";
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
}
