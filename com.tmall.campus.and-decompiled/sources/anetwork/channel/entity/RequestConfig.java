package anetwork.channel.entity;

import android.text.TextUtils;
import android.util.Pair;
import anet.channel.AwcnConfig;
import anet.channel.Config;
import anet.channel.GlobalAppRuntimeInfo;
import anet.channel.SessionCenter;
import anet.channel.appmonitor.AppMonitor;
import anet.channel.encode.EncodingHelper;
import anet.channel.encode.ZstdAttributes;
import anet.channel.encode.ZstdDictHelper;
import anet.channel.entity.ENV;
import anet.channel.fulltrace.AnalysisFactory;
import anet.channel.request.Request;
import anet.channel.statist.ErrorStatistic;
import anet.channel.statist.ExceptionStatistic;
import anet.channel.statist.RequestStatistic;
import anet.channel.status.NetworkStatusHelper;
import anet.channel.strategy.dispatch.AmdcPriorityHelper;
import anet.channel.util.ALog;
import anet.channel.util.ErrorConstant;
import anet.channel.util.HttpUrl;
import anet.channel.util.Utils;
import anetwork.channel.aidl.DefaultFinishEvent;
import anetwork.channel.aidl.ParcelableRequest;
import anetwork.channel.config.NetworkConfigCenter;
import anetwork.channel.http.NetworkSdkSetting;
import anetwork.channel.interceptor.Callback;
import anetwork.channel.monitor.NetworkQoSCenter;
import anetwork.channel.unified.DownloadResourcePriorityConf;
import anetwork.channel.util.SeqGen;
import com.anythink.core.common.p115b.C4541e;
import com.taobao.android.weex_framework.common.expection.WXExceptionConfig;
import com.taobao.android.weex_framework.util.AtomString;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import mtopsdk.common.util.HttpHeaderConstant;
import mtopsdk.common.util.SymbolExpUtil;
import mtopsdk.network.util.Constants;

/* JADX INFO: loaded from: classes.dex */
public class RequestConfig {
    public Request awcnRequest;
    public final String bizReqId;
    public final int connectTimeout;
    public final String fRefer;
    public final boolean isSync;
    public int maxRetryTime;
    public int priority;
    public final int readTimeout;
    public ParcelableRequest request;
    public final int requestType;

    /* JADX INFO: renamed from: rs */
    public RequestStatistic f160rs;
    public final String seqNo;
    public String urlKey;
    public boolean zstdDictFlag;
    public int mRedirectTimes = 0;
    public int currentRetryTimes = 0;
    public long interceptorOptType = 0;
    public int isDetectReq = -1;
    public int isUpdateDetectReq = -1;
    public HashMap<String, Pair<Long, Long>> rangeMaps = new HashMap<>();
    public int resourceScene = 0;
    public boolean isBlockingResource = false;
    public DownloadResourcePriorityConf.DynamicResource vipDynamicResource = null;
    public int bandwidthLevel = -1;
    public boolean isRemoteCriticalPlan = false;
    public AtomicBoolean isAllowZstdDict = new AtomicBoolean(true);
    public SessionCenter sessionCenterInstance = null;

    public RequestConfig(ParcelableRequest parcelableRequest, int i, boolean z) {
        this.awcnRequest = null;
        boolean z2 = false;
        this.maxRetryTime = 0;
        this.priority = 4;
        this.zstdDictFlag = false;
        if (parcelableRequest == null) {
            throw new IllegalArgumentException("request is null");
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.request = parcelableRequest;
        this.requestType = i;
        this.isSync = z;
        this.seqNo = SeqGen.createSeqNo(parcelableRequest.seqNo, i == 0 ? WXExceptionConfig.KEY_HTTP : "DGRD");
        int networkTimeFactor = parcelableRequest.connectTimeout;
        networkTimeFactor = networkTimeFactor <= 0 ? (int) (Utils.getNetworkTimeFactor() * 12000.0f) : networkTimeFactor;
        this.connectTimeout = networkTimeFactor;
        int networkTimeFactor2 = parcelableRequest.readTimeout;
        networkTimeFactor2 = networkTimeFactor2 <= 0 ? (int) (Utils.getNetworkTimeFactor() * 12000.0f) : networkTimeFactor2;
        this.readTimeout = networkTimeFactor2;
        HttpUrl httpUrlInitHttpUrl = initHttpUrl();
        int i2 = parcelableRequest.retryTime;
        this.maxRetryTime = (i2 < 0 || i2 > 3) ? 2 : i2;
        RequestStatistic requestStatistic = new RequestStatistic(httpUrlInitHttpUrl.host(), String.valueOf(parcelableRequest.bizId));
        this.f160rs = requestStatistic;
        requestStatistic.url = httpUrlInitHttpUrl.simpleUrlString();
        this.f160rs.maxRetryTime = this.maxRetryTime;
        RequestStatistic requestStatistic2 = this.f160rs;
        requestStatistic2.connTimeoutInterval = networkTimeFactor;
        requestStatistic2.socketTimeoutInterval = networkTimeFactor2;
        requestStatistic2.httpMethod = parcelableRequest.method;
        Map<String, String> map = parcelableRequest.headers;
        if (map != null) {
            Iterator<Map.Entry<String, String>> it = map.entrySet().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Map.Entry<String, String> next = it.next();
                if (next != null && "Referer".equalsIgnoreCase(next.getKey())) {
                    this.f160rs.pageReferer = next.getValue();
                    break;
                }
            }
        }
        this.awcnRequest = buildRequest(httpUrlInitHttpUrl);
        this.urlKey = httpUrlInitHttpUrl.host() + httpUrlInitHttpUrl.path();
        if (this.f160rs.isReqConfigOpt) {
            if (AwcnConfig.isZstdDictDecompressOpened() && AwcnConfig.isZstdDictDecompressMtopEnable() && AwcnConfig.isZstdDictDecompressWhiteList(this.urlKey) && EncodingHelper.isZstdValid()) {
                z2 = true;
            }
            this.zstdDictFlag = z2;
        } else {
            if (EncodingHelper.isZstdValid() && AwcnConfig.isZstdDictDecompressOpened() && AwcnConfig.isZstdDictDecompressWhiteList(this.urlKey) && AwcnConfig.isZstdDictDecompressMtopEnable()) {
                z2 = true;
            }
            this.zstdDictFlag = z2;
        }
        Map<String, String> map2 = parcelableRequest.headers;
        this.fRefer = map2 != null ? map2.get(HttpHeaderConstant.F_REFER) : null;
        this.priority = NetworkQoSCenter.getRequestPriority(this);
        Map<String, String> map3 = parcelableRequest.headers;
        this.bizReqId = map3 != null ? map3.get("f-biz-req-id") : null;
        this.f160rs.reqConfigTime = System.currentTimeMillis() - jCurrentTimeMillis;
    }

    public static SessionCenter getSessionCenter(RequestConfig requestConfig) {
        if (requestConfig == null) {
            throw new IllegalArgumentException("request config is null");
        }
        SessionCenter sessionCenter = requestConfig.sessionCenterInstance;
        if (sessionCenter != null) {
            return sessionCenter;
        }
        String requestProperty = requestConfig.getRequestProperty("APPKEY");
        if (TextUtils.isEmpty(requestProperty)) {
            requestProperty = GlobalAppRuntimeInfo.getAppkey();
        }
        if (TextUtils.isEmpty(requestProperty)) {
            requestConfig.sessionCenterInstance = SessionCenter.getInstance();
        } else {
            ENV env = GlobalAppRuntimeInfo.getEnv();
            String requestProperty2 = requestConfig.getRequestProperty("ENVIRONMENT");
            if ("pre".equalsIgnoreCase(requestProperty2)) {
                env = ENV.PREPARE;
            } else if (AtomString.ATOM_EXT_test.equalsIgnoreCase(requestProperty2)) {
                env = ENV.TEST;
            }
            if (env != NetworkSdkSetting.CURRENT_ENV) {
                NetworkSdkSetting.CURRENT_ENV = env;
                SessionCenter.switchEnvironment(env);
            }
            Config config = Config.getConfig(requestProperty, env);
            if (config == null) {
                config = new Config.Builder().setAppkey(requestProperty).setEnv(env).setAuthCode(requestConfig.getRequestProperty("AuthCode")).build();
            }
            requestConfig.sessionCenterInstance = SessionCenter.getInstance(config);
        }
        return requestConfig.sessionCenterInstance;
    }

    public Request getAwcnRequest() {
        return this.awcnRequest;
    }

    public void setRecvRateBpsLimitation(boolean z, int i) {
        Request request = this.awcnRequest;
        if (request != null) {
            request.isGold = z;
            request.recvRateBpsLimit = i;
            ALog.m356e("RemoteFeatureQoS", "set recv rate limitation: " + i + " B/S", this.seqNo, new Object[0]);
        }
    }

    public void setAwcnRequest(Request request) {
        this.awcnRequest = request;
    }

    public int getMaxRetryTime() {
        return this.maxRetryTime;
    }

    public final HttpUrl initHttpUrl() {
        HttpUrl httpUrl = HttpUrl.parse(this.request.url);
        if (httpUrl == null) {
            throw new IllegalArgumentException("httpUrl is invalid, url=" + this.request.url);
        }
        if (!NetworkConfigCenter.isSSLEnabled()) {
            ALog.m357i("anet.RequestConfig", "request ssl disabled.", this.seqNo, new Object[0]);
            httpUrl.downgradeSchemeAndLock();
        } else if ("false".equalsIgnoreCase(this.request.getExtProperty("EnableSchemeReplace"))) {
            httpUrl.lockScheme();
        }
        return httpUrl;
    }

    public final Request buildRequest(HttpUrl httpUrl) {
        Request.Builder requestStatistic = new Request.Builder().setUrl(httpUrl).setMethod(this.request.method).setBody(this.request.bodyEntry).setReadTimeout(this.readTimeout).setConnectTimeout(this.connectTimeout).setRedirectEnable(this.request.allowRedirect).setRedirectTimes(this.mRedirectTimes).setBizId(this.request.bizId).setSeq(this.seqNo).setRequestStatistic(this.f160rs);
        requestStatistic.setParams(this.request.params);
        String str = this.request.charset;
        if (str != null) {
            requestStatistic.setCharset(str);
        }
        requestStatistic.setHeaders(initHeaders(httpUrl));
        return requestStatistic.build();
    }

    public int getWaitTimeout() {
        if (AwcnConfig.isSupportSetWaitTimeoutOpened()) {
            try {
                String extProperty = this.request.getExtProperty("reqTotalTimeout");
                int i = (extProperty == null || extProperty.isEmpty()) ? -1 : Integer.parseInt(extProperty);
                int i2 = (i <= 0 || i >= Integer.MAX_VALUE) ? this.readTimeout * (this.maxRetryTime + 1) : i;
                ALog.m356e("awcn.Request", "[req wait timeout] get reqWaitTimeout =" + i, this.seqNo, "final wait", Integer.valueOf(i2), "mtop val", extProperty);
                return i2;
            } catch (Throwable th) {
                ALog.m356e("awcn.Request", "[req wait timeout] get error = " + th.toString(), this.seqNo, new Object[0]);
            }
        }
        return this.readTimeout * (this.maxRetryTime + 1);
    }

    public boolean isSyncRequest() {
        return this.isSync;
    }

    public boolean isStreamParseEnable() {
        return "open".equalsIgnoreCase(this.request.getExtProperty("streaming-parser"));
    }

    public String getRequestProperty(String str) {
        return this.request.getExtProperty(str);
    }

    public Map<String, String> getRequestProperties() {
        return this.request.extProperties;
    }

    public boolean isAllowRetry() {
        return this.currentRetryTimes < this.maxRetryTime;
    }

    public boolean isHttpSessionEnable() {
        return NetworkConfigCenter.isHttpSessionEnable() && !"false".equalsIgnoreCase(this.request.getExtProperty("EnableHttpDns")) && (NetworkConfigCenter.isAllowHttpIpRetry() || this.currentRetryTimes == 0);
    }

    public String getHost() {
        HttpUrl httpUrl = getHttpUrl();
        if (httpUrl != null) {
            return httpUrl.host();
        }
        return null;
    }

    public String getPath() {
        HttpUrl httpUrl = getHttpUrl();
        if (httpUrl != null) {
            return httpUrl.path();
        }
        return null;
    }

    public HttpUrl getHttpUrl() {
        return this.awcnRequest.getHttpUrl();
    }

    public String getUrlString() {
        return this.awcnRequest.getUrlString();
    }

    public Map<String, String> getHeaders() {
        return this.awcnRequest.getHeaders();
    }

    public final Map<String, String> initHeaders(HttpUrl httpUrl) {
        String strHost = httpUrl.host();
        boolean z = !anet.channel.strategy.utils.Utils.isIPV4Address(strHost);
        if (strHost.length() > 2 && strHost.charAt(0) == '[' && strHost.charAt(strHost.length() - 1) == ']' && anet.channel.strategy.utils.Utils.isIPV6Address(strHost.substring(1, strHost.length() - 1))) {
            z = false;
        }
        HashMap map = new HashMap();
        Map<String, String> map2 = this.request.headers;
        if (map2 != null) {
            for (Map.Entry<String, String> entry : map2.entrySet()) {
                String key = entry.getKey();
                if (!"Host".equalsIgnoreCase(key) && !":host".equalsIgnoreCase(key)) {
                    boolean zEqualsIgnoreCase = "true".equalsIgnoreCase(this.request.getExtProperty("KeepCustomCookie"));
                    if (!"Cookie".equalsIgnoreCase(key) || zEqualsIgnoreCase) {
                        map.put(key, entry.getValue());
                    }
                } else if (!z) {
                    map.put("Host", entry.getValue());
                }
            }
        }
        return map;
    }

    public boolean isRequestCookieEnabled() {
        return !"false".equalsIgnoreCase(this.request.getExtProperty("EnableCookie"));
    }

    public boolean shouldCheckContentLength() {
        return "true".equals(this.request.getExtProperty("CheckContentLength"));
    }

    public void commitStatic(Callback callback, RequestStatistic requestStatistic, int i, String str) {
        requestStatistic.isDone.set(true);
        requestStatistic.statusCode = i;
        requestStatistic.msg = ErrorConstant.getErrMsg(i);
        requestStatistic.rspEnd = System.currentTimeMillis();
        AnalysisFactory.getV3Instance().log(requestStatistic.span, "netRspRecvEnd", null);
        if (callback != null) {
            callback.onFinish(new DefaultFinishEvent(i, (String) null, getAwcnRequest()));
        } else {
            ALog.m356e("anet.RequestConfig", "callback null", this.seqNo, "url", getUrlString());
        }
        ExceptionStatistic exceptionStatistic = new ExceptionStatistic(i, null, str);
        exceptionStatistic.host = getHttpUrl().host();
        exceptionStatistic.url = getUrlString();
        AppMonitor.getInstance().commitStat(exceptionStatistic);
    }

    public void retryRequest() {
        int i = this.currentRetryTimes + 1;
        this.currentRetryTimes = i;
        this.f160rs.retryTimes = i;
    }

    public void redirectToUrl(HttpUrl httpUrl) {
        ALog.m357i("anet.RequestConfig", "redirect", this.seqNo, "to url", httpUrl.toString());
        this.mRedirectTimes++;
        this.f160rs.url = httpUrl.simpleUrlString();
        this.awcnRequest = buildRequest(httpUrl);
    }

    public String getFlowRefer() {
        return this.fRefer;
    }

    public String getPriorityLevel() {
        return this.request.getExtProperty("f-priority-level");
    }

    public String getBizScene() {
        return this.request.getExtProperty("f-scene");
    }

    public boolean isZstdEnable() {
        return "enable".equalsIgnoreCase(this.request.getExtProperty("zstd"));
    }

    public boolean isZstdDictEnable() {
        String extProperty = this.request.getExtProperty("zstd-d");
        ALog.m356e("awcn.Request", "[uplink encode] mtop isZstdDictEnable=" + extProperty, this.seqNo, new Object[0]);
        return "enable".equalsIgnoreCase(extProperty);
    }

    public boolean isRequestUplinkEncodeEnable(int i) {
        Map<String, String> map;
        ParcelableRequest parcelableRequest = this.request;
        String str = (parcelableRequest == null || (map = parcelableRequest.headers) == null) ? null : map.get(Constants.Protocol.CONTENT_ENCODING);
        if (str != null && !str.isEmpty()) {
            return false;
        }
        String extProperty = this.request.getExtProperty("uplink_encode");
        if (i != 0) {
            ALog.m356e("anet.RequestConfig", "[uplink encode] mtop requestUplinkEncodeEnable=" + extProperty, this.seqNo, "type", Integer.valueOf(i));
        }
        return "enable".equalsIgnoreCase(extProperty);
    }

    public int isForceCellRequestEnable() {
        if (!AwcnConfig.isReqForceCellEnable() || !NetworkStatusHelper.getStatus().isWifi()) {
            ALog.m356e("anet.RequestConfig", "[force cellular] not need force cellular!", this.seqNo, "isReqForceCellEnable", Boolean.valueOf(AwcnConfig.isReqForceCellEnable()));
            return 0;
        }
        String extProperty = this.request.getExtProperty("forceCellular");
        if (!"true".equalsIgnoreCase(extProperty)) {
            ALog.m356e("anet.RequestConfig", "[force cellular] not need force cellular! mtop isForceCellRequestEnable=" + extProperty, this.seqNo, new Object[0]);
            return 0;
        }
        if (!AwcnConfig.isUrlInReqForceCellWhiteList(this.urlKey)) {
            ALog.m356e("anet.RequestConfig", "[force cellular] set params fail! url not isUrlInReqForceCellWhiteList!!! mtop isForceCellRequestEnable=" + extProperty, this.seqNo, "urlKey", this.urlKey);
            return 2;
        }
        ALog.m356e("anet.RequestConfig", "[force cellular] mtop isForceCellRequestEnable=" + extProperty, this.seqNo, new Object[0]);
        return 1;
    }

    public boolean isDetectReq() {
        if (this.isDetectReq == -1) {
            String extProperty = this.request.getExtProperty("f-wifi-detect-req");
            if (extProperty != null && !extProperty.isEmpty() && extProperty.equalsIgnoreCase("true")) {
                this.isDetectReq = 1;
                ALog.m356e("anet.RequestConfig", "[wifi fg detect opt] request is detect req = 1", this.seqNo, "host", this.awcnRequest.getHost());
            } else {
                this.isDetectReq = 0;
            }
        }
        return this.isDetectReq == 1;
    }

    public int updateDetectReqType() {
        if (this.isUpdateDetectReq == -1) {
            String extProperty = this.request.getExtProperty("f-wifi-detect-req");
            if (extProperty != null && !extProperty.isEmpty()) {
                if (extProperty.equalsIgnoreCase("long_link")) {
                    this.isUpdateDetectReq = 2;
                } else if (extProperty.equalsIgnoreCase("short_link") || extProperty.equalsIgnoreCase("true")) {
                    this.isUpdateDetectReq = 1;
                } else {
                    this.isUpdateDetectReq = 0;
                }
                ALog.m356e("anet.RequestConfig", "[wifi fg detect opt] request is detect req = 1", this.seqNo, "host", this.awcnRequest.getHost());
            } else {
                this.isUpdateDetectReq = 0;
            }
        }
        return this.isUpdateDetectReq;
    }

    public void dueToAcceptEncode(Request.Builder builder) {
        String str;
        this.f160rs.mtopZstdDictEnable = isZstdDictEnable() ? 1 : 0;
        this.f160rs.isZstdDictFlag = this.zstdDictFlag ? 1 : 0;
        if (this.isAllowZstdDict.get() && this.zstdDictFlag && this.f160rs.mtopZstdDictEnable == 1) {
            this.f160rs.useZstdDict = 1;
            builder.addHeader("Accept-Encoding", "zstd, zstd-d, gzip");
            ALog.m356e("anet.RequestConfig", "[zstd-d] addHeader zstd and zstd-d ,urlKey=" + this.urlKey, this.seqNo, new Object[0]);
            ZstdAttributes zstdAttributesByUrlKey = ZstdDictHelper.getZstdAttributesByUrlKey(this.urlKey, this.seqNo);
            if (zstdAttributesByUrlKey != null) {
                String path = getPath();
                if (path == null || (str = zstdAttributesByUrlKey.matchPath) == null || !path.startsWith(str)) {
                    ALog.m356e("anet.RequestConfig", "[zstd-d] request match fail!", this.seqNo, "matchPath", zstdAttributesByUrlKey.matchPath, "urlKey", this.urlKey);
                    return;
                }
                ALog.m356e("anet.RequestConfig", "[zstd-d] request match success!", this.seqNo, "matchPath", zstdAttributesByUrlKey.matchPath);
                String dictKeyByZstdAttributes = ZstdDictHelper.getDictKeyByZstdAttributes(this.urlKey, zstdAttributesByUrlKey, this.seqNo);
                if (dictKeyByZstdAttributes != null && !dictKeyByZstdAttributes.isEmpty() && !ZstdDictHelper.isAbandon(this.urlKey, dictKeyByZstdAttributes, this.seqNo)) {
                    zstdAttributesByUrlKey.setCanUpdate(false);
                    builder.addHeader("Sec-Available-Dictionary", dictKeyByZstdAttributes);
                    this.f160rs.addSecAvailableDict = 1;
                    ALog.m356e("anet.RequestConfig", "[zstd-d] dict not abandon, can add Sec-Available-Dictionary=" + dictKeyByZstdAttributes + " ,urlKey=" + this.urlKey, this.seqNo, new Object[0]);
                    return;
                }
                ALog.m356e("anet.RequestConfig", "[zstd-d] dict null or dict already abandon, urlKey=" + this.urlKey, this.seqNo, new Object[0]);
                return;
            }
            return;
        }
        if (isZstdEnable()) {
            builder.addHeader("Accept-Encoding", "zstd, gzip");
            ALog.m356e("anet.RequestConfig", "[zstd-d] addHeader zstd ,urlKey=" + this.urlKey, this.seqNo, "isAllowZstdDict", Boolean.valueOf(this.isAllowZstdDict.get()));
        }
    }

    public void dueToRequestPriority(Request.Builder builder) {
        String priority = AmdcPriorityHelper.getPriority(1, this.seqNo, GlobalAppRuntimeInfo.getUserId());
        if (priority != null && !priority.isEmpty()) {
            builder.addHeader("x-priority-id", priority);
        }
        this.f160rs.priority = priority;
        ALog.m356e("anet.RequestConfig", "[amdc priority] set priority = " + priority, this.seqNo, " host", getHost());
    }

    public long getInterceptorOptType() {
        return this.interceptorOptType;
    }

    public void setInterceptorOptEnable() {
        if (AwcnConfig.getInterceptorOptType() != 0) {
            this.interceptorOptType = AwcnConfig.isHostInMtopInterceptorWhiteList(this.awcnRequest.getHost()) ? 0L : AwcnConfig.getInterceptorOptType();
        } else {
            this.interceptorOptType = 0L;
        }
        ALog.m356e("anet.RequestConfig", "request setInterceptorOptEnable = " + this.interceptorOptType, this.seqNo, "host", this.awcnRequest.getHost(), "readTimeout", Integer.valueOf(this.readTimeout), "connectTimeout", Integer.valueOf(this.connectTimeout));
    }

    public boolean isQoSAsync() {
        String extProperty = this.request.getExtProperty("f-opt-async");
        if (extProperty == null || !extProperty.equalsIgnoreCase(AtomString.ATOM_async)) {
            return false;
        }
        String str = this.fRefer;
        if (str != null && (str.equals("download_featurepreload") || this.fRefer.equals("download_remoteso_preload"))) {
            this.bandwidthLevel = 2;
            this.priority = 9;
            return true;
        }
        String urlString = getUrlString();
        this.isRemoteCriticalPlan = AwcnConfig.isRemoteCriticalPlan();
        ALog.m356e("anet.RequestConfig", "[fusion-concurrency] isRemoteCriticalPlan: " + this.isRemoteCriticalPlan, null, new Object[0]);
        DownloadResourcePriorityConf.DynamicResource vIPDynamicResourceInfo = DownloadResourcePriorityConf.getVIPDynamicResourceInfo(urlString, this.isRemoteCriticalPlan);
        this.vipDynamicResource = vIPDynamicResourceInfo;
        if (vIPDynamicResourceInfo != null && vIPDynamicResourceInfo.bandWidthPriority == 0) {
            this.bandwidthLevel = 0;
            this.resourceScene = DownloadResourcePriorityConf.getResourceScene(urlString);
        } else if (vIPDynamicResourceInfo != null && vIPDynamicResourceInfo.bandWidthPriority == 1) {
            this.bandwidthLevel = 1;
            this.resourceScene = DownloadResourcePriorityConf.getResourceScene(urlString);
        } else {
            this.bandwidthLevel = 2;
        }
        return true;
    }

    public boolean isBizRangeEnable() {
        String extProperty = this.request.getExtProperty("f-range-boost");
        if (extProperty != null) {
            return "enable".equalsIgnoreCase(extProperty);
        }
        return false;
    }

    public ArrayList<NetworkQoSCenter.FragmentationRecommender.Fragment> getFragmentationControl() {
        if (this.request == null || !AwcnConfig.getRangeBoostOpen()) {
            return null;
        }
        if (NetworkStatusHelper.getStatus() == NetworkStatusHelper.NetworkStatus.NO) {
            ALog.m356e("anet.RequestConfig", "[fusion-concurrency] NetworkStatus NO: FRAGMENTATION_NONE ", null, new Object[0]);
            return null;
        }
        NetworkQoSCenter.FragmentationRecommender fragmentationRecommender = NetworkQoSCenter.getInstance().getFragmentationRecommender();
        if (fragmentationRecommender == null) {
            ALog.m356e("anet.RequestConfig", "[fusion-concurrency] get FragmentationRecommender NULL", null, new Object[0]);
            return null;
        }
        NetworkStatusHelper.NetworkStatus status = NetworkStatusHelper.getStatus();
        boolean z = NetworkStatusHelper.getCellularNetwork() != null;
        String extProperty = this.request.getExtProperty("Range");
        if (extProperty != null) {
            return fragmentationRecommender.getFragmentation(extProperty, true, z, status);
        }
        String extProperty2 = this.request.getExtProperty("f-file-length");
        if (extProperty2 == null || extProperty2.isEmpty()) {
            return null;
        }
        return fragmentationRecommender.getFragmentation(Long.parseLong(extProperty2), true, z, status);
    }

    public boolean isRange() {
        ParcelableRequest parcelableRequest = this.request;
        return (parcelableRequest == null || parcelableRequest.getExtProperty("Range") == null) ? false : true;
    }

    public long getFileLength() {
        String extProperty = this.request.getExtProperty("f-file-length");
        if (extProperty == null || extProperty.isEmpty()) {
            return 0L;
        }
        return Long.parseLong(extProperty);
    }

    public static void illegalParamCommit(ParcelableRequest parcelableRequest, String str, int i) {
        String str2;
        try {
            int iIndexOf = str.indexOf(SymbolExpUtil.SYMBOL_COMMA);
            if (iIndexOf != -1) {
                str = str.substring(0, iIndexOf).trim();
            }
            ErrorStatistic errorStatistic = new ErrorStatistic(str, i);
            if (parcelableRequest != null && (str2 = parcelableRequest.url) != null) {
                errorStatistic.url = str2;
            }
            AppMonitor.getInstance().commitStat(errorStatistic);
            ALog.m356e("anet.RequestConfig", "[illegalUrlCommit] " + errorStatistic.toString(), null, new Object[0]);
        } catch (Throwable th) {
            ALog.m356e("anet.RequestConfig", "[illegalUrlCommit] fail!", null, C4541e.f11120a, th);
        }
    }
}
