package mtopsdk.ssrcore;

import android.os.Handler;
import android.text.TextUtils;
import com.taobao.analysis.fulltrace.FullTraceAnalysis;
import com.taobao.analysis.p1452v3.FalcoGlobalTracer;
import com.taobao.analysis.p1452v3.FalcoTracer;
import com.taobao.mtop.IssrRequestCallback;
import com.taobao.mtop.SsrRequest;
import com.taobao.mtop.SsrResponse;
import com.taobao.opentracing.api.SpanContext;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import mtopsdk.common.util.MtopUtils;
import mtopsdk.common.util.StringUtils;
import mtopsdk.common.util.TBSdkLog;
import mtopsdk.framework.manager.IFilterManager;
import mtopsdk.mtop.common.MtopNetworkProp;
import mtopsdk.mtop.intf.Mtop;
import mtopsdk.mtop.util.MtopSDKThreadPoolExecutorFactory;
import mtopsdk.ssrcore.callback.SsrCallbackImpl;
import mtopsdk.ssrcore.framework.impl.SsrFilterManagerImpl;
import mtopsdk.ssrcore.network.SsrApiID;
import mtopsdk.ssrcore.util.SsrErrorConstant;
import mtopsdk.ssrcore.util.SsrFilterUtils;
import mtopsdk.ssrcore.util.SsrLoginOption;

/* JADX INFO: loaded from: classes8.dex */
public class SsrBusiness {
    private static final String TAG = "ssr.SsrBusiness";
    private static AtomicInteger seqGen = new AtomicInteger(0);
    private SsrApiID apiID;
    private AtomicBoolean isCallbacked;
    private volatile boolean isCancelled;
    private String loginOption;
    private ConcurrentHashMap<String, SsrBusiness> mRequestMap;
    private Mtop mtopInstance;
    public final MtopNetworkProp mtopProp;
    private SsrContext originalContext;
    public int redirectTimes;
    private SsrRequest request;
    protected int retryTime;
    public long sendStartTime;
    private final String seqNo;
    private IssrRequestCallback ssrRequestCallback;
    protected MtopSsrStatistics stat;
    private volatile ScheduledFuture<?> timeoutFuture;

    private SsrBusiness(Mtop mtop, SsrRequest ssrRequest, String str) {
        MtopNetworkProp mtopNetworkProp = new MtopNetworkProp();
        this.mtopProp = mtopNetworkProp;
        this.isCallbacked = new AtomicBoolean(false);
        this.retryTime = 0;
        this.sendStartTime = 0L;
        this.loginOption = SsrLoginOption.SILENT_UI;
        this.redirectTimes = 0;
        this.mtopInstance = mtop;
        this.request = ssrRequest;
        mtopNetworkProp.ttid = str;
        this.stat = new MtopSsrStatistics(mtop.getMtopConfig().uploadStats);
        this.seqNo = genSeqNo();
    }

    public static SsrBusiness build(Mtop mtop, SsrRequest ssrRequest) {
        return build(mtop, ssrRequest, null);
    }

    public static SsrBusiness build(Mtop mtop, SsrRequest ssrRequest, String str) {
        return new SsrBusiness(mtop, ssrRequest, str);
    }

    private String genSeqNo() {
        StringBuilder sb = new StringBuilder(16);
        sb.append(Mtop.InterfaceC25476Id.SSR);
        sb.append(seqGen.incrementAndGet());
        sb.append('.');
        sb.append(this.stat.seqNo);
        return sb.toString();
    }

    public String getSeqNo() {
        return this.seqNo;
    }

    public SsrBusiness addListener(IssrRequestCallback issrRequestCallback) {
        this.ssrRequestCallback = issrRequestCallback;
        return this;
    }

    public void startRequest() {
        if (this.request == null) {
            TBSdkLog.m86611e(TAG, this.seqNo, "SsrRequest is null");
            return;
        }
        if (TBSdkLog.isLogEnable(TBSdkLog.LogEnable.InfoEnable)) {
            TBSdkLog.m86615i(TAG, this.seqNo, "startRequest " + this.request);
        }
        this.isCancelled = false;
        this.stat.commitStat = false;
        this.sendStartTime = System.currentTimeMillis();
        this.apiID = asyncRequest();
    }

    public void commitTimeoutTask() {
        SsrRequest ssrRequest = this.request;
        if (ssrRequest == null || ssrRequest.timeout <= 0) {
            return;
        }
        if (this.timeoutFuture != null) {
            this.timeoutFuture.cancel(false);
        }
        final WeakReference weakReference = new WeakReference(this.request);
        this.timeoutFuture = MtopSDKThreadPoolExecutorFactory.getSsrScheduledExecutorService().schedule(new Runnable() { // from class: mtopsdk.ssrcore.SsrBusiness.1
            @Override // java.lang.Runnable
            public void run() {
                SsrRequest ssrRequest2 = (SsrRequest) weakReference.get();
                if (ssrRequest2 == null || !SsrBusiness.this.isCallbacked.compareAndSet(false, true) || SsrBusiness.this.isTaskCanceled()) {
                    return;
                }
                SsrBusiness.this.cancelRequest();
                SsrFilterUtils.commitTask(ssrRequest2, SsrBusiness.this.ssrRequestCallback, SsrBusiness.this.mtopProp.handler, new SsrResponse.Builder().code(417).retCode(SsrErrorConstant.SSRE_TIMEOUT).message("请求超时").build());
            }
        }, this.request.timeout, TimeUnit.MILLISECONDS);
    }

    public void cancelTimeoutTask() {
        if (this.timeoutFuture != null) {
            this.timeoutFuture.cancel(false);
            this.timeoutFuture = null;
        }
    }

    private SsrApiID asyncRequest() {
        String strCreateRequest;
        SpanContext spanContextExtractMapToContext;
        MtopSsrStatistics mtopSsrStatistics = this.stat;
        mtopSsrStatistics.startTime = mtopSsrStatistics.currentTimeMillis();
        final SsrContext ssrContextCreateSsrContext = createSsrContext();
        this.originalContext = ssrContextCreateSsrContext;
        ssrContextCreateSsrContext.ssrApiID = new SsrApiID(null, ssrContextCreateSsrContext);
        try {
            if (Mtop.mIsFullTrackValid) {
                if (!TextUtils.isEmpty(this.mtopProp.fullTraceId)) {
                    strCreateRequest = this.mtopProp.fullTraceId;
                } else {
                    strCreateRequest = FullTraceAnalysis.getInstance().createRequest(SsrFullTraceHelper.MODULE_SSR);
                }
                FalcoTracer falcoTracer = FalcoGlobalTracer.get();
                if (falcoTracer != null) {
                    FalcoTracer.FalcoSpanBuilder falcoSpanBuilderBuildSpan = falcoTracer.buildSpan(SsrFullTraceHelper.MODULE_SSR, "MTOP_SSR_UnknownScene");
                    Map<String, String> map = this.mtopProp.openTraceContext;
                    if (map != null && !map.isEmpty() && (spanContextExtractMapToContext = falcoTracer.extractMapToContext(this.mtopProp.openTraceContext)) != null) {
                        falcoSpanBuilderBuildSpan.m87155asChildOf(spanContextExtractMapToContext);
                    }
                    ssrContextCreateSsrContext.stats.openTraceSpan = falcoSpanBuilderBuildSpan.startNetworkAbilitySpan();
                }
                if (!TextUtils.isEmpty(strCreateRequest)) {
                    MtopSsrStatistics mtopSsrStatistics2 = ssrContextCreateSsrContext.stats;
                    mtopSsrStatistics2.falcoId = strCreateRequest;
                    mtopSsrStatistics2.formatStartLog();
                    SsrFullTraceHelper.recordReqStart(ssrContextCreateSsrContext.stats, ssrContextCreateSsrContext.ssrRequest.url);
                }
            }
            if (MtopUtils.isMainThread() || !this.mtopInstance.isInited()) {
                MtopSDKThreadPoolExecutorFactory.getRequestThreadPoolExecutor().submit(new Runnable() { // from class: mtopsdk.ssrcore.SsrBusiness.2
                    @Override // java.lang.Runnable
                    public void run() {
                        SsrFullTraceHelper.recordReqProcessStart(ssrContextCreateSsrContext.stats);
                        ssrContextCreateSsrContext.stats.startExecuteTime = SsrBusiness.this.stat.currentTimeMillis();
                        SsrBusiness.this.mtopInstance.checkMtopSDKInit();
                        IFilterManager iFilterManager = SsrBusiness.this.mtopInstance.getMtopConfig().mFilterManager;
                        if (iFilterManager instanceof SsrFilterManagerImpl) {
                            ((SsrFilterManagerImpl) iFilterManager).start(null, ssrContextCreateSsrContext);
                        }
                        SsrFilterUtils.checkFilterManager(iFilterManager, ssrContextCreateSsrContext);
                    }
                });
            } else {
                ssrContextCreateSsrContext.stats.startExecuteTime = this.stat.currentTimeMillis();
                SsrFullTraceHelper.recordReqProcessStart(ssrContextCreateSsrContext.stats);
                IFilterManager iFilterManager = this.mtopInstance.getMtopConfig().mFilterManager;
                if (iFilterManager instanceof SsrFilterManagerImpl) {
                    ((SsrFilterManagerImpl) iFilterManager).start(null, ssrContextCreateSsrContext);
                }
                SsrFilterUtils.checkFilterManager(iFilterManager, ssrContextCreateSsrContext);
            }
            return ssrContextCreateSsrContext.ssrApiID;
        } catch (Throwable unused) {
            return ssrContextCreateSsrContext.ssrApiID;
        }
    }

    public void cancelRequest() {
        if (TBSdkLog.isLogEnable(TBSdkLog.LogEnable.InfoEnable)) {
            TBSdkLog.m86615i(TAG, this.seqNo, this.request.url);
        }
        ConcurrentHashMap<String, SsrBusiness> concurrentHashMap = this.mRequestMap;
        if (concurrentHashMap != null && concurrentHashMap.size() > 0) {
            this.mRequestMap.remove(this.request.url);
        }
        this.isCancelled = true;
        SsrApiID ssrApiID = this.apiID;
        if (ssrApiID != null) {
            try {
                ssrApiID.cancelApiCall();
            } catch (Throwable th) {
                TBSdkLog.m86619w(TAG, this.seqNo, this.request.url, th);
            }
        }
    }

    public boolean isTaskCanceled() {
        return this.isCancelled;
    }

    public void retryRequest() {
        if (TBSdkLog.isLogEnable(TBSdkLog.LogEnable.InfoEnable)) {
            TBSdkLog.m86615i(TAG, this.seqNo, this.request.url);
        }
        this.retryTime++;
        cancelRequest();
        startRequest();
    }

    public int getRetryTime() {
        return this.retryTime;
    }

    private SsrContext createSsrContext() {
        SsrContext ssrContext = new SsrContext();
        ssrContext.mtopInstance = this.mtopInstance;
        MtopSsrStatistics mtopSsrStatistics = this.stat;
        ssrContext.stats = mtopSsrStatistics;
        ssrContext.seqNo = mtopSsrStatistics.seqNo;
        ssrContext.ssrRequest = this.request;
        ssrContext.property = this.mtopProp;
        ssrContext.listener = new SsrCallbackImpl(this);
        ssrContext.business = this;
        if (StringUtils.isBlank(ssrContext.property.ttid)) {
            ssrContext.property.ttid = this.mtopInstance.getTtid();
        }
        return ssrContext;
    }

    public void doResponse(SsrRequest ssrRequest, int i, Map<String, List<String>> map) {
        this.isCallbacked.compareAndSet(false, true);
        if (this.isCancelled) {
            TBSdkLog.m86618w(TAG, this.seqNo, "doResponse request is cancelled,don't callback listener.");
            return;
        }
        IssrRequestCallback issrRequestCallback = this.ssrRequestCallback;
        if (issrRequestCallback != null) {
            issrRequestCallback.onResponse(ssrRequest, i, map);
        }
    }

    public void doReceiveData(SsrRequest ssrRequest, byte[] bArr) {
        this.isCallbacked.compareAndSet(false, true);
        if (this.isCancelled) {
            TBSdkLog.m86618w(TAG, this.seqNo, "doReceiveData request is cancelled,don't callback listener.");
            return;
        }
        IssrRequestCallback issrRequestCallback = this.ssrRequestCallback;
        if (issrRequestCallback != null) {
            issrRequestCallback.onReceiveData(ssrRequest, bArr);
        }
    }

    public void doFinish(SsrResponse ssrResponse) {
        if (TBSdkLog.isLogEnable(TBSdkLog.LogEnable.InfoEnable)) {
            StringBuilder sb = new StringBuilder(32);
            sb.append("doFinish request=");
            sb.append(this.request);
            if (ssrResponse != null) {
                sb.append(", retCode=");
                sb.append(ssrResponse.retCode);
            }
            TBSdkLog.m86615i(TAG, this.seqNo, sb.toString());
        }
        if (this.isCancelled) {
            cancelTimeoutTask();
            TBSdkLog.m86618w(TAG, this.seqNo, "doFinish request is cancelled,don't callback listener.");
            return;
        }
        this.isCallbacked.compareAndSet(false, true);
        cancelTimeoutTask();
        IssrRequestCallback issrRequestCallback = this.ssrRequestCallback;
        if (issrRequestCallback != null) {
            if (ssrResponse != null) {
                if (ssrResponse.code == 200 && (TextUtils.isEmpty(ssrResponse.retCode) || TextUtils.equals(ssrResponse.retCode, "SUCCESS"))) {
                    this.ssrRequestCallback.onFinish(this.request);
                } else {
                    this.ssrRequestCallback.onError(this.request, ssrResponse);
                }
            } else {
                issrRequestCallback.onError(this.request, ssrResponse);
            }
            long jCurrentTimeMillis = this.stat.currentTimeMillis();
            MtopSsrStatistics mtopSsrStatistics = this.stat;
            mtopSsrStatistics.callbackPocTime = jCurrentTimeMillis - mtopSsrStatistics.netSendEndTime;
            mtopSsrStatistics.allTime = jCurrentTimeMillis - mtopSsrStatistics.startTime;
        }
        ConcurrentHashMap<String, SsrBusiness> concurrentHashMap = this.mRequestMap;
        if (concurrentHashMap == null || concurrentHashMap.size() <= 0) {
            return;
        }
        this.mRequestMap.remove(this.request.url);
    }

    public SsrBusiness headers(Map<String, String> map) {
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

    public SsrBusiness useWua() {
        this.mtopProp.wuaFlag = 4;
        return this;
    }

    public SsrBusiness loginOption(String str) {
        this.loginOption = str;
        return this;
    }

    public SsrBusiness handler(Handler handler) {
        this.mtopProp.handler = handler;
        return this;
    }

    public String getLoginOption() {
        return this.loginOption;
    }

    public void setRequestMap(ConcurrentHashMap<String, SsrBusiness> concurrentHashMap) {
        this.mRequestMap = concurrentHashMap;
    }
}
