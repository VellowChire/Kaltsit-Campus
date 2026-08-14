package mtopsdk.mtop.intf;

import android.os.Handler;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.taobao.analysis.fulltrace.FullTraceAnalysis;
import com.taobao.analysis.p1452v3.FalcoGlobalTracer;
import com.taobao.analysis.p1452v3.FalcoNetworkAbilitySpan;
import com.taobao.analysis.p1452v3.FalcoTracer;
import com.taobao.opentracing.api.SpanContext;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import mtopsdk.common.util.HttpHeaderConstant;
import mtopsdk.common.util.MtopUtils;
import mtopsdk.common.util.StringUtils;
import mtopsdk.common.util.TBSdkLog;
import mtopsdk.framework.domain.MtopContext;
import mtopsdk.framework.manager.FilterManager;
import mtopsdk.framework.util.FilterUtils;
import mtopsdk.mtop.common.ApiID;
import mtopsdk.mtop.common.DefaultMtopCallback;
import mtopsdk.mtop.common.MtopCallback;
import mtopsdk.mtop.common.MtopListener;
import mtopsdk.mtop.common.MtopNetworkProp;
import mtopsdk.mtop.common.MtopRequestStListener;
import mtopsdk.mtop.common.listener.MtopBaseListenerProxy;
import mtopsdk.mtop.common.listener.MtopCacheListenerProxy;
import mtopsdk.mtop.domain.ApiTypeEnum;
import mtopsdk.mtop.domain.IMTOPDataObject;
import mtopsdk.mtop.domain.JsonTypeEnum;
import mtopsdk.mtop.domain.MethodEnum;
import mtopsdk.mtop.domain.MtopRequest;
import mtopsdk.mtop.domain.MtopResponse;
import mtopsdk.mtop.domain.ProtocolEnum;
import mtopsdk.mtop.global.SwitchConfig;
import mtopsdk.mtop.intf.MtopPrefetch;
import mtopsdk.mtop.stat.PrefetchStatistics;
import mtopsdk.mtop.util.ErrorConstant;
import mtopsdk.mtop.util.FullTraceHelper;
import mtopsdk.mtop.util.MtopConvert;
import mtopsdk.mtop.util.MtopSDKThreadPoolExecutorFactory;
import mtopsdk.mtop.util.MtopStatistics;
import mtopsdk.mtop.util.RequestIdGenerator;
import mtopsdk.security.util.SignDegradedUtils;
import mtopsdk.xstate.XState;
import mtopsdk.xstate.util.XStateConstants;

/* JADX INFO: loaded from: classes8.dex */
public class MtopBuilder {
    private static final String TAG = "mtopsdk.MtopBuilder";
    private Class<?> clazz;
    private boolean forceCellular;
    public MtopListener listener;
    protected MtopContext mtopContext;
    protected Mtop mtopInstance;
    protected MtopPrefetch mtopPrefetch;
    public final MtopNetworkProp mtopProp;
    public MtopRequest request;

    @Deprecated
    public Object requestContext;
    public String requestId;
    protected MtopStatistics stat;
    private boolean supportStreamJson;
    private boolean supportZstdDictionary;
    private boolean upstreamCompress;

    @Deprecated
    public MtopBuilder securitySignDegraded(boolean z) {
        return this;
    }

    public MtopBuilder(Mtop mtop, IMTOPDataObject iMTOPDataObject, String str) {
        this(mtop, MtopConvert.inputDoToMtopRequest(iMTOPDataObject), str);
    }

    public MtopBuilder(Mtop mtop, MtopRequest mtopRequest, String str) {
        MtopNetworkProp mtopNetworkProp = new MtopNetworkProp();
        this.mtopProp = mtopNetworkProp;
        this.listener = null;
        this.requestContext = null;
        this.stat = null;
        this.supportStreamJson = false;
        this.upstreamCompress = false;
        this.supportZstdDictionary = false;
        this.forceCellular = false;
        this.mtopInstance = mtop;
        this.request = mtopRequest;
        mtopNetworkProp.ttid = str;
        this.requestId = RequestIdGenerator.getRequestId();
        mtopNetworkProp.pageName = XState.getValue(XStateConstants.KEY_CURRENT_PAGE_NAME);
        mtopNetworkProp.pageUrl = XState.getValue(XStateConstants.KEY_CURRENT_PAGE_URL);
        mtopNetworkProp.backGround = XState.isAppBackground();
        this.stat = new MtopStatistics(mtop.getMtopConfig().uploadStats, mtop.getMtopConfig().mtopStatsListener, mtopNetworkProp);
    }

    @Deprecated
    public MtopBuilder(Mtop mtop, Object obj, String str) {
        this(mtop, MtopConvert.inputDoToMtopRequest(obj), str);
    }

    @Deprecated
    public MtopBuilder(IMTOPDataObject iMTOPDataObject, String str) {
        this(Mtop.instance(null), iMTOPDataObject, str);
    }

    @Deprecated
    public MtopBuilder(MtopRequest mtopRequest, String str) {
        this(Mtop.instance(null), mtopRequest, str);
    }

    @Deprecated
    public MtopBuilder(Object obj, String str) {
        this(Mtop.instance(null), obj, str);
    }

    public MtopBuilder ttid(String str) {
        this.mtopProp.ttid = str;
        return this;
    }

    public MtopBuilder reqContext(Object obj) {
        this.mtopProp.reqContext = obj;
        return this;
    }

    public Object getReqContext() {
        return this.mtopProp.reqContext;
    }

    public Mtop getMtopInstance() {
        return this.mtopInstance;
    }

    public MtopContext getMtopContext() {
        return this.mtopContext;
    }

    public MtopPrefetch getMtopPrefetch() {
        return this.mtopPrefetch;
    }

    public MtopBuilder retryTime(int i) {
        this.mtopProp.retryTimes = i;
        return this;
    }

    public MtopBuilder headers(Map<String, String> map) {
        if (map != null && !map.isEmpty()) {
            MtopNetworkProp mtopNetworkProp = this.mtopProp;
            Map<String, String> map2 = mtopNetworkProp.requestHeaders;
            if (map2 != null) {
                map2.putAll(map);
            } else {
                mtopNetworkProp.requestHeaders = map;
            }
        }
        return this;
    }

    public MtopBuilder setCacheControlNoCache() {
        Map<String, String> map = this.mtopProp.requestHeaders;
        if (map == null) {
            map = new HashMap<>();
        }
        map.put(HttpHeaderConstant.CACHE_CONTROL, HttpHeaderConstant.NO_CACHE);
        this.mtopProp.requestHeaders = map;
        return this;
    }

    public MtopBuilder protocol(ProtocolEnum protocolEnum) {
        if (protocolEnum != null) {
            this.mtopProp.protocol = protocolEnum;
        }
        return this;
    }

    public MtopBuilder setRouterId(String str) {
        this.mtopProp.routerId = str;
        return this;
    }

    public MtopBuilder setPlaceId(String str) {
        this.mtopProp.placeId = str;
        return this;
    }

    public MtopBuilder allowSwitchToPOST(boolean z) {
        this.mtopProp.allowSwitchToPOST = z;
        return this;
    }

    public MtopBuilder setCustomDomain(String str) {
        if (str != null) {
            this.mtopProp.customDomain = str;
        }
        return this;
    }

    public MtopBuilder setCustomDomain(String str, String str2, String str3) {
        if (StringUtils.isNotBlank(str)) {
            this.mtopProp.customOnlineDomain = str;
        }
        if (StringUtils.isNotBlank(str2)) {
            this.mtopProp.customPreDomain = str2;
        }
        if (StringUtils.isNotBlank(str3)) {
            this.mtopProp.customDailyDomain = str3;
        }
        return this;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public MtopBuilder setUnitStrategy(String str) {
        if (str != null) {
            str.hashCode();
            switch (str) {
                case "UNIT_GUIDE":
                    setCustomDomain(MtopUnitStrategy.GUIDE_ONLINE_DOMAIN, MtopUnitStrategy.GUIDE_PRE_DOMAIN, MtopUnitStrategy.GUIDE_DAILY_DOMAIN);
                    break;
                case "UNIT_TRADE":
                    setCustomDomain(MtopUnitStrategy.TRADE_ONLINE_DOMAIN, MtopUnitStrategy.TRADE_PRE_DOMAIN, MtopUnitStrategy.TRADE_DAILY_DOMAIN);
                    break;
                case "UNIT_CENTER":
                    setCustomDomain(MtopUnitStrategy.CENTER_ONLINE_DOMAIN, MtopUnitStrategy.CENTER_PRE_DOMAIN, MtopUnitStrategy.CENTER_DAILY_DOMAIN);
                    break;
            }
        }
        return this;
    }

    public MtopBuilder addListener(MtopListener mtopListener) {
        this.listener = mtopListener;
        return this;
    }

    public MtopBuilder setNetInfo(int i) {
        this.mtopProp.netParam = i;
        return this;
    }

    public MtopBuilder addMteeUa(String str) {
        addHttpQueryParameter("ua", str);
        return this;
    }

    public MtopBuilder addHttpQueryParameter(String str, String str2) {
        if (StringUtils.isBlank(str) || StringUtils.isBlank(str2)) {
            if (TBSdkLog.isLogEnable(TBSdkLog.LogEnable.DebugEnable)) {
                TBSdkLog.m86607d(TAG, "[addHttpQueryParameter]add HttpQueryParameter error,key=" + str + ",value=" + str2);
            }
            return this;
        }
        MtopNetworkProp mtopNetworkProp = this.mtopProp;
        if (mtopNetworkProp.queryParameterMap == null) {
            mtopNetworkProp.queryParameterMap = new HashMap();
        }
        this.mtopProp.queryParameterMap.put(str, str2);
        return this;
    }

    public MtopBuilder handler(Handler handler) {
        this.mtopProp.handler = handler;
        return this;
    }

    public MtopBuilder useCache() {
        this.mtopProp.useCache = true;
        return this;
    }

    public MtopBuilder forceRefreshCache() {
        this.mtopProp.forceRefreshCache = true;
        return this;
    }

    public MtopBuilder useWua() {
        return useWua(4);
    }

    @Deprecated
    public MtopBuilder useWua(int i) {
        this.mtopProp.wuaFlag = i;
        return this;
    }

    public MtopBuilder reqMethod(MethodEnum methodEnum) {
        if (methodEnum != null) {
            this.mtopProp.method = methodEnum;
        }
        return this;
    }

    public MtopBuilder addCacheKeyParamBlackList(List<String> list) {
        if (list != null) {
            this.mtopProp.cacheKeyBlackList = list;
        }
        return this;
    }

    public MtopBuilder setJsonType(JsonTypeEnum jsonTypeEnum) {
        if (jsonTypeEnum != null) {
            addHttpQueryParameter("type", jsonTypeEnum.getJsonType());
        }
        return this;
    }

    public MtopBuilder addOpenApiParams(String str, String str2) {
        MtopNetworkProp mtopNetworkProp = this.mtopProp;
        mtopNetworkProp.apiType = ApiTypeEnum.ISV_OPEN_API;
        mtopNetworkProp.openAppKey = str;
        mtopNetworkProp.accessToken = str2;
        return this;
    }

    public MtopBuilder setConnectionTimeoutMilliSecond(int i) {
        if (i > 0) {
            this.mtopProp.connTimeout = i;
        }
        return this;
    }

    public MtopBuilder setSocketTimeoutMilliSecond(int i) {
        if (i > 0) {
            this.mtopProp.socketTimeout = i;
        }
        return this;
    }

    @Deprecated
    public MtopBuilder setBizId(int i) {
        this.mtopProp.bizId = i;
        return this;
    }

    public MtopBuilder setBizId(String str) {
        this.mtopProp.bizIdStr = str;
        return this;
    }

    public MtopBuilder setPageIndex(int i) {
        this.mtopProp.pageIndex = i;
        return this;
    }

    public MtopBuilder setBizTopic(String str) {
        this.mtopProp.bizTopic = str;
        return this;
    }

    public MtopBuilder setPTraceId(String str) {
        this.mtopProp.pTraceId = str;
        return this;
    }

    public MtopBuilder setTraceId(String str) {
        this.mtopProp.fullTraceId = str;
        return this;
    }

    public MtopBuilder setOpenTracingContext(Map<String, String> map) {
        this.mtopProp.openTraceContext = map;
        return this;
    }

    public MtopBuilder setReqBizExt(String str) {
        this.mtopProp.reqBizExt = str;
        return this;
    }

    public MtopBuilder setReqUserId(String str) {
        this.mtopProp.reqUserId = str;
        return this;
    }

    public MtopBuilder setReqAppKey(String str, String str2) {
        MtopNetworkProp mtopNetworkProp = this.mtopProp;
        mtopNetworkProp.reqAppKey = str;
        mtopNetworkProp.authCode = str2;
        return this;
    }

    public MtopBuilder setPageUrl(String str) {
        if (str != null) {
            this.mtopProp.pageUrl = str;
            this.stat.pageUrl = str;
        }
        return this;
    }

    public MtopBuilder setPageName(String str) {
        if (str != null) {
            this.mtopProp.pageName = str;
            this.stat.pageName = str;
        }
        return this;
    }

    public MtopBuilder setReqSource(int i) {
        this.mtopProp.reqSource = i;
        return this;
    }

    public MtopBuilder enableProgressListener() {
        this.mtopProp.enableProgressListener = true;
        return this;
    }

    public MtopBuilder setOpenBiz(String str) {
        if (str != null) {
            this.mtopProp.openBiz = str;
        }
        return this;
    }

    public MtopBuilder setMiniAppKey(String str) {
        if (str != null) {
            this.mtopProp.miniAppKey = str;
        }
        return this;
    }

    public MtopBuilder setRequestSourceAppKey(String str) {
        if (str != null) {
            this.mtopProp.requestSourceAppKey = str;
        }
        return this;
    }

    public MtopBuilder setOpenBizData(String str) {
        if (str != null) {
            this.mtopProp.openBizData = str;
        }
        return this;
    }

    public MtopBuilder prefetch(long j, List<String> list, MtopPrefetch.IPrefetchCallback iPrefetchCallback) {
        prefetch(j, iPrefetchCallback);
        MtopPrefetch mtopPrefetch = this.mtopPrefetch;
        if (mtopPrefetch != null) {
            mtopPrefetch.whiteListParams = list;
        }
        return this;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0036  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public MtopBuilder prefetch(long j, MtopPrefetch.IPrefetchCallback iPrefetchCallback) {
        if (this.mtopPrefetch == null) {
            this.mtopPrefetch = new MtopPrefetch(new PrefetchStatistics(this.mtopInstance.getMtopConfig().uploadStats));
        }
        if (j > 0) {
            MtopRequest mtopRequest = this.request;
            if (mtopRequest != null) {
                String key = mtopRequest.getKey();
                Set<String> set = SwitchConfig.getInstance().allowCustomPrefetchExpireTimeApiSet;
                boolean z = set != null && set.contains(key);
                MtopPrefetch mtopPrefetch = this.mtopPrefetch;
                if (!z && j > 15000) {
                    j = 15000;
                }
                mtopPrefetch.setPrefetchExpireTime(j);
            }
        }
        this.mtopPrefetch.setCallback(iPrefetchCallback);
        if (this.mtopPrefetch.getComparator() == null) {
            this.mtopPrefetch.setComparator(new MtopPrefetch.DefaultPrefetchComparator());
        }
        return this;
    }

    public MtopBuilder prefetch() {
        return prefetch(0L, null);
    }

    public MtopBuilder prefetchMode(int i) {
        if (this.mtopPrefetch == null) {
            this.mtopPrefetch = new MtopPrefetch(new PrefetchStatistics(this.mtopInstance.getMtopConfig().uploadStats));
        }
        TBSdkLog.m86610e(TAG, "[prefetchMode]mode=" + i);
        this.mtopPrefetch.setPrefetchMode(i);
        return this;
    }

    public MtopBuilder prefetchComparator(MtopPrefetch.IPrefetchComparator iPrefetchComparator) {
        if (this.mtopPrefetch == null) {
            this.mtopPrefetch = new MtopPrefetch(new PrefetchStatistics(this.mtopInstance.getMtopConfig().uploadStats));
        }
        this.mtopPrefetch.setComparator(iPrefetchComparator);
        return this;
    }

    public MtopResponse syncRequest() {
        this.stat.isReqSync = true;
        MtopBaseListenerProxy mtopBaseListenerProxyCreateListenerProxy = createListenerProxy(this.listener);
        asyncRequest(mtopBaseListenerProxyCreateListenerProxy);
        synchronized (mtopBaseListenerProxyCreateListenerProxy) {
            try {
            } catch (Exception e) {
                TBSdkLog.m86613e(TAG, "[syncRequest] callback wait error", e);
            }
            if (mtopBaseListenerProxyCreateListenerProxy.response == null) {
                mtopBaseListenerProxyCreateListenerProxy.wait(60000L);
            }
        }
        MtopResponse mtopResponse = mtopBaseListenerProxyCreateListenerProxy.response;
        Object obj = mtopBaseListenerProxyCreateListenerProxy.reqContext;
        if (obj != null) {
            this.mtopProp.reqContext = obj;
        }
        return mtopResponse != null ? mtopResponse : handleAsyncTimeoutException();
    }

    public MtopResponse handleAsyncTimeoutException() {
        MtopResponse mtopResponse = new MtopResponse(this.request.getApiName(), this.request.getVersion(), ErrorConstant.ERRCODE_MTOP_APICALL_ASYNC_TIMEOUT, ErrorConstant.MappingMsg.SERVICE_MAPPING_MSG);
        mtopResponse.mappingCodeSuffix = ErrorConstant.getMappingCodeByErrorCode(mtopResponse.getRetCode());
        mtopResponse.mappingCode = ErrorConstant.appendMappingCode(mtopResponse.getResponseCode(), mtopResponse.mappingCodeSuffix);
        this.stat.retCode = mtopResponse.getRetCode();
        this.stat.mappingCode = mtopResponse.getMappingCode();
        MtopStatistics mtopStatistics = this.stat;
        mtopStatistics.retType = 2;
        mtopResponse.setMtopStat(mtopStatistics);
        this.stat.onEndAndCommit();
        this.stat.commitFullTrace();
        return mtopResponse;
    }

    private ApiID asyncRequest(MtopListener mtopListener) {
        String strCreateRequest;
        SpanContext spanContextExtractMapToContext;
        MtopStatistics mtopStatistics = this.stat;
        mtopStatistics.startTime = mtopStatistics.currentTimeMillis();
        final MtopContext mtopContextCreateMtopContext = createMtopContext(mtopListener);
        mtopContextCreateMtopContext.stats.instanceId = mtopContextCreateMtopContext.mtopInstance.getInstanceId();
        MtopStatistics mtopStatistics2 = mtopContextCreateMtopContext.stats;
        MtopNetworkProp mtopNetworkProp = this.mtopProp;
        mtopStatistics2.isJsTimeoutEnable = mtopNetworkProp.isTimeoutEnable;
        mtopStatistics2.ttid = mtopNetworkProp.ttid;
        this.mtopContext = mtopContextCreateMtopContext;
        mtopContextCreateMtopContext.apiId = new ApiID(null, mtopContextCreateMtopContext);
        try {
            if (Mtop.mIsFullTrackValid) {
                if (!TextUtils.isEmpty(this.mtopProp.fullTraceId)) {
                    strCreateRequest = this.mtopProp.fullTraceId;
                } else {
                    strCreateRequest = FullTraceAnalysis.getInstance().createRequest("mtop");
                }
                FalcoTracer falcoTracer = FalcoGlobalTracer.get();
                if (falcoTracer != null) {
                    FalcoTracer.FalcoSpanBuilder falcoSpanBuilderBuildSpan = falcoTracer.buildSpan("mtop", "MTOP_UnknownScene");
                    Map<String, String> map = this.mtopProp.openTraceContext;
                    if (map != null && !map.isEmpty() && (spanContextExtractMapToContext = falcoTracer.extractMapToContext(this.mtopProp.openTraceContext)) != null) {
                        falcoSpanBuilderBuildSpan.m87155asChildOf(spanContextExtractMapToContext);
                    }
                    FalcoNetworkAbilitySpan falcoNetworkAbilitySpanStartNetworkAbilitySpan = falcoSpanBuilderBuildSpan.startNetworkAbilitySpan();
                    MtopStatistics mtopStatistics3 = mtopContextCreateMtopContext.stats;
                    mtopStatistics3.openTraceSpan = falcoNetworkAbilitySpanStartNetworkAbilitySpan;
                    mtopStatistics3.openTraceContext = falcoTracer.injectContextToMap(falcoNetworkAbilitySpanStartNetworkAbilitySpan.context());
                }
                if (!TextUtils.isEmpty(strCreateRequest)) {
                    MtopStatistics mtopStatistics4 = mtopContextCreateMtopContext.stats;
                    mtopStatistics4.falcoId = strCreateRequest;
                    mtopStatistics4.fullTraceId = strCreateRequest;
                    if (!TextUtils.isEmpty(this.mtopProp.bizIdStr)) {
                        mtopContextCreateMtopContext.stats.bizIdStr = this.mtopProp.bizIdStr;
                    } else {
                        mtopContextCreateMtopContext.stats.bizId = this.mtopProp.bizId;
                    }
                    MtopStatistics mtopStatistics5 = mtopContextCreateMtopContext.stats;
                    MtopNetworkProp mtopNetworkProp2 = this.mtopProp;
                    mtopStatistics5.pageIndex = mtopNetworkProp2.pageIndex;
                    mtopStatistics5.bizTopic = mtopNetworkProp2.bizTopic;
                    mtopStatistics5.pTraceId = mtopNetworkProp2.pTraceId;
                    mtopStatistics5.isReqMain = MtopUtils.isMainThread();
                    mtopContextCreateMtopContext.stats.formatStartLog();
                    FullTraceHelper.recordReqStart(mtopContextCreateMtopContext.stats, mtopContextCreateMtopContext.mtopRequest.getKey());
                }
            }
            MtopRequestStListener mtopRequestStListener = mtopContextCreateMtopContext.mtopInstance.mtopConfig.requestStListener;
            if (mtopRequestStListener != null) {
                try {
                    mtopRequestStListener.onRequest(mtopContextCreateMtopContext.mtopBuilder);
                } catch (Exception e) {
                    TBSdkLog.m86613e(TAG, "[asyncRequest] requestStListener onRequest error", e);
                }
            }
            if (MtopUtils.isMainThread() || !this.mtopInstance.isInited()) {
                MtopSDKThreadPoolExecutorFactory.getRequestThreadPoolExecutor().submit(new Runnable() { // from class: mtopsdk.mtop.intf.MtopBuilder.1
                    @Override // java.lang.Runnable
                    public void run() {
                        FullTraceHelper.beginSection("mtop_waitExecute", mtopContextCreateMtopContext.seqNo);
                        FullTraceHelper.recordReqProcessStart(mtopContextCreateMtopContext.stats);
                        mtopContextCreateMtopContext.stats.startExecuteTime = MtopBuilder.this.stat.currentTimeMillis();
                        if (!MtopBuilder.this.mtopInstance.isInited() && SignDegradedUtils.isSignDegraded(mtopContextCreateMtopContext)) {
                            MtopBuilder.this.mtopInstance.checkMtopSDKSignDegradeInit();
                        } else {
                            MtopBuilder.this.mtopInstance.checkMtopSDKInit();
                        }
                        FullTraceHelper.endSection();
                        FullTraceHelper.beginSection("mtop_startExecute", mtopContextCreateMtopContext.seqNo);
                        FilterManager filterManager = MtopBuilder.this.mtopInstance.getMtopConfig().filterManager;
                        if (filterManager != null) {
                            filterManager.start(null, mtopContextCreateMtopContext);
                        }
                        FilterUtils.checkFilterManager(filterManager, mtopContextCreateMtopContext);
                        FullTraceHelper.endSection();
                    }
                });
            } else {
                FullTraceHelper.beginSection("mtop_startExecute", mtopContextCreateMtopContext.seqNo);
                mtopContextCreateMtopContext.stats.startExecuteTime = this.stat.currentTimeMillis();
                FullTraceHelper.recordReqProcessStart(mtopContextCreateMtopContext.stats);
                FilterManager filterManager = this.mtopInstance.getMtopConfig().filterManager;
                if (filterManager != null) {
                    filterManager.start(null, mtopContextCreateMtopContext);
                }
                FilterUtils.checkFilterManager(filterManager, mtopContextCreateMtopContext);
                FullTraceHelper.endSection();
            }
            return mtopContextCreateMtopContext.apiId;
        } catch (Throwable unused) {
            return mtopContextCreateMtopContext.apiId;
        }
    }

    public ApiID asyncRequest() {
        this.stat.isReqSync = false;
        return asyncRequest(this.listener);
    }

    public MtopContext createMtopContext(MtopListener mtopListener) {
        MtopContext mtopContext = new MtopContext();
        mtopContext.mtopInstance = this.mtopInstance;
        MtopStatistics mtopStatistics = this.stat;
        mtopContext.stats = mtopStatistics;
        mtopContext.seqNo = mtopStatistics.seqNo;
        MtopRequest mtopRequest = this.request;
        mtopContext.mtopRequest = mtopRequest;
        mtopContext.property = this.mtopProp;
        mtopContext.mtopListener = mtopListener;
        mtopContext.mtopBuilder = this;
        boolean z = this.supportStreamJson;
        mtopContext.supportStreamJson = z;
        boolean z2 = this.upstreamCompress;
        mtopContext.upstreamCompress = z2;
        boolean z3 = this.supportZstdDictionary;
        mtopContext.supportZstdDictionary = z3;
        mtopContext.forceCellular = this.forceCellular;
        mtopContext.clazz = this.clazz;
        mtopStatistics.supportStreamJson = z;
        mtopStatistics.upstreamCompress = z2;
        mtopStatistics.supportZstdDictionary = z3;
        if (mtopRequest != null) {
            mtopStatistics.apiKey = mtopRequest.getKey();
            this.stat.reqSource = this.mtopProp.reqSource;
        }
        if (StringUtils.isBlank(mtopContext.property.ttid)) {
            mtopContext.property.ttid = this.mtopInstance.getTtid();
        }
        Object obj = this.requestContext;
        if (obj != null) {
            reqContext(obj);
        }
        return mtopContext;
    }

    private MtopBaseListenerProxy createListenerProxy(MtopListener mtopListener) {
        MtopBaseListenerProxy mtopBaseListenerProxy;
        if (mtopListener == null) {
            return new MtopBaseListenerProxy(new DefaultMtopCallback());
        }
        if (mtopListener instanceof MtopCallback.MtopCacheListener) {
            mtopBaseListenerProxy = new MtopCacheListenerProxy(mtopListener);
        } else {
            mtopBaseListenerProxy = new MtopBaseListenerProxy(mtopListener);
        }
        return mtopBaseListenerProxy;
    }

    public void mtopCommitStatData(boolean z) {
        this.stat.commitStat = z;
    }

    public MtopBuilder setUserInfo(@Nullable String str) {
        MtopNetworkProp mtopNetworkProp = this.mtopProp;
        if (StringUtils.isBlank(str)) {
            str = "DEFAULT";
        }
        mtopNetworkProp.userInfo = str;
        return this;
    }

    public MtopBuilder supportStreamJson(boolean z) {
        this.supportStreamJson = z;
        return this;
    }

    public void setClazz(Class<?> cls) {
        this.clazz = cls;
    }

    public MtopBuilder upstreamCompress(boolean z) {
        this.upstreamCompress = z;
        return this;
    }

    public MtopBuilder supportZstdDictionary(boolean z) {
        this.supportZstdDictionary = z;
        return this;
    }

    public MtopBuilder forceCellular(boolean z) {
        this.forceCellular = z;
        return this;
    }
}
