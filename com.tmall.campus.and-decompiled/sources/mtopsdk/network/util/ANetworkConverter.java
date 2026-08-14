package mtopsdk.network.util;

import android.text.TextUtils;
import anetwork.channel.Header;
import anetwork.channel.Request;
import anetwork.channel.entity.BasicHeader;
import anetwork.channel.entity.RequestImpl;
import anetwork.channel.statist.StatisticData;
import com.mobile.auth.BuildConfig;
import com.taobao.android.weex_framework.util.AtomString;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import mtopsdk.common.util.StringUtils;
import mtopsdk.framework.domain.MtopContext;
import mtopsdk.mtop.common.MtopNetworkProp;
import mtopsdk.mtop.domain.EnvModeEnum;
import mtopsdk.mtop.global.SwitchConfig;
import mtopsdk.network.domain.NetworkStats;
import mtopsdk.network.domain.ParcelableRequestBodyImpl;
import mtopsdk.network.impl.ParcelableRequestBodyEntry;
import mtopsdk.network.util.Constants;

/* JADX INFO: loaded from: classes8.dex */
public final class ANetworkConverter {
    public static List<Header> createRequestHeaders(Map<String, String> map) {
        if (map == null || map.size() < 1) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<String, String> entry : map.entrySet()) {
            if (entry != null && StringUtils.isNotBlank(entry.getKey())) {
                arrayList.add(new BasicHeader(entry.getKey(), entry.getValue()));
            }
        }
        return arrayList;
    }

    public static Request convertRequest(mtopsdk.network.domain.Request request) {
        RequestImpl requestImpl = new RequestImpl(request.url);
        requestImpl.setSeqNo(request.seqNo);
        requestImpl.setRetryTime(request.retryTimes);
        requestImpl.setConnectTimeout(request.connectTimeoutMills);
        requestImpl.setReadTimeout(request.readTimeoutMills);
        if (!TextUtils.isEmpty(request.bizIdStr)) {
            requestImpl.setBizId(request.bizIdStr);
        } else {
            requestImpl.setBizId(request.bizId);
        }
        if (!TextUtils.isEmpty(request.bizTopic)) {
            requestImpl.setExtProperty("biz-topic", request.bizTopic);
        }
        requestImpl.setExtProperty("f-pTraceId", request.pTraceId);
        requestImpl.setMethod(request.method);
        requestImpl.setHeaders(createRequestHeaders(request.headers));
        requestImpl.setExtProperty("APPKEY", request.appKey);
        requestImpl.setExtProperty("AuthCode", request.authCode);
        requestImpl.setFollowRedirects(request.followRedirects);
        if (!TextUtils.isEmpty(request.fullTraceId)) {
            requestImpl.setExtProperty("f-traceId", request.fullTraceId);
        }
        Map<String, String> map = request.openTraceContext;
        if (map != null && !map.isEmpty()) {
            requestImpl.setTraceContext(request.openTraceContext);
        }
        if (request.supportZstd) {
            requestImpl.setExtProperty("zstd", "enable");
        }
        if (request.supportZstdDictionary) {
            requestImpl.setExtProperty("zstd-d", "enable");
        }
        if (request.upstreamCompress) {
            requestImpl.setExtProperty("uplink_encode", "enable");
        }
        if (request.supportStreamJson && SwitchConfig.getInstance().isStreamJsonEnable()) {
            requestImpl.setExtProperty("streaming-parser", "open");
        }
        if (request.cookieDisable) {
            requestImpl.setExtProperty("EnableCookie", "false");
        }
        if (request.forceCellular) {
            requestImpl.setExtProperty("forceCellular", "true");
        }
        int i = request.env;
        if (i == 0) {
            requestImpl.setExtProperty("ENVIRONMENT", BuildConfig.FLAVOR_env);
        } else if (i == 1) {
            requestImpl.setExtProperty("ENVIRONMENT", "pre");
        } else if (i == 2) {
            requestImpl.setExtProperty("ENVIRONMENT", AtomString.ATOM_EXT_test);
        }
        if ("POST".equalsIgnoreCase(request.method)) {
            ParcelableRequestBodyImpl parcelableRequestBodyImpl = (ParcelableRequestBodyImpl) request.body;
            requestImpl.setBodyEntry(new ParcelableRequestBodyEntry(parcelableRequestBodyImpl));
            requestImpl.addHeader("Content-Type", parcelableRequestBodyImpl.contentType());
            long jContentLength = parcelableRequestBodyImpl.contentLength();
            if (jContentLength > 0) {
                requestImpl.addHeader(Constants.Protocol.CONTENT_LENGTH, String.valueOf(jContentLength));
            }
        }
        return requestImpl;
    }

    public static NetworkStats convertNetworkStats(StatisticData statisticData) {
        if (statisticData == null) {
            return null;
        }
        NetworkStats networkStats = new NetworkStats();
        networkStats.resultCode = statisticData.resultCode;
        networkStats.isRequestSuccess = statisticData.isRequestSuccess;
        networkStats.host = statisticData.host;
        networkStats.ip_port = statisticData.ip_port;
        networkStats.connectionType = statisticData.connectionType;
        networkStats.isSSL = statisticData.isSSL;
        networkStats.oneWayTime_ANet = statisticData.oneWayTime_ANet;
        networkStats.processTime = statisticData.processTime;
        networkStats.firstDataTime = statisticData.firstDataTime;
        networkStats.sendWaitTime = statisticData.sendBeforeTime;
        networkStats.recDataTime = statisticData.recDataTime;
        networkStats.sendSize = statisticData.sendSize;
        networkStats.recvSize = statisticData.totalSize;
        networkStats.serverRT = statisticData.serverRT;
        networkStats.dataSpeed = statisticData.dataSpeed;
        networkStats.retryTimes = statisticData.retryTime;
        return networkStats;
    }

    private static String getCustomDomain(MtopContext mtopContext) {
        MtopNetworkProp mtopNetworkProp = mtopContext.property;
        if (StringUtils.isNotBlank(mtopNetworkProp.customDomain)) {
            return mtopNetworkProp.customDomain;
        }
        int i = C255031.$SwitchMap$mtopsdk$mtop$domain$EnvModeEnum[mtopNetworkProp.envMode.ordinal()];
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

    /* JADX INFO: renamed from: mtopsdk.network.util.ANetworkConverter$1 */
    public static /* synthetic */ class C255031 {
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
        }
    }
}
