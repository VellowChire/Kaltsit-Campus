package anetwork.channel.unified;

import android.os.Looper;
import android.text.TextUtils;
import androidx.core.util.Pair;
import anet.channel.AwcnConfig;
import anet.channel.GlobalAppRuntimeInfo;
import anet.channel.appmonitor.AppMonitor;
import anet.channel.fulltrace.AnalysisFactory;
import anet.channel.fulltrace.IFullTraceAnalysisV3;
import anet.channel.monitor.BandWidthSampler;
import anet.channel.request.FutureCancelable;
import anet.channel.request.Request;
import anet.channel.statist.ExceptionStatistic;
import anet.channel.statist.RequestStatistic;
import anet.channel.status.NetworkFullLowLatency;
import anet.channel.status.NetworkStatusHelper;
import anet.channel.thread.ThreadPoolExecutorFactory;
import anet.channel.util.ALog;
import anet.channel.util.ErrorConstant;
import anet.channel.util.HttpUrl;
import anetwork.channel.aidl.DefaultFinishEvent;
import anetwork.channel.cache.Cache;
import anetwork.channel.cache.CacheManager;
import anetwork.channel.config.NetworkConfigCenter;
import anetwork.channel.entity.Repeater;
import anetwork.channel.entity.RequestConfig;
import anetwork.channel.interceptor.Callback;
import anetwork.channel.interceptor.Interceptor;
import anetwork.channel.interceptor.InterceptorManager;
import anetwork.channel.monitor.NetworkQoSCenter;
import com.alipay.android.phone.mobilesdk.socketcraft.monitor.MonitorItemConstants;
import com.p1574uc.webview.base.cyclone.ZipError;
import java.util.ArrayList;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public class UnifiedRequestTask {

    /* JADX INFO: renamed from: rc */
    public RequestContext f168rc;

    public UnifiedRequestTask(RequestConfig requestConfig, Repeater repeater) {
        repeater.setSeqNo(requestConfig.seqNo);
        this.f168rc = new RequestContext(requestConfig, repeater);
    }

    public class UnifiedRequestChain implements Interceptor.Chain {
        public Callback callback;
        public int index;
        public Request request;

        public UnifiedRequestChain(int i, Request request, Callback callback) {
            this.index = i;
            this.request = request;
            this.callback = callback;
        }

        @Override // anetwork.channel.interceptor.Interceptor.Chain
        public Request request() {
            return this.request;
        }

        @Override // anetwork.channel.interceptor.Interceptor.Chain
        public Callback callback() {
            return this.callback;
        }

        @Override // anetwork.channel.interceptor.Interceptor.Chain
        public Future proceed(Request request, Callback callback) {
            boolean z;
            if (UnifiedRequestTask.this.f168rc.isDone.get()) {
                ALog.m357i("anet.UnifiedRequestTask", "request canneled or timeout in processing interceptor", request.getSeq(), new Object[0]);
                return null;
            }
            if (this.index < InterceptorManager.getSize()) {
                UnifiedRequestTask unifiedRequestTask = UnifiedRequestTask.this;
                unifiedRequestTask.f168rc.config.f160rs.lastInterceptorStartTime = unifiedRequestTask.interceptorCostTime();
                Pair<Integer, Interceptor> interceptor = InterceptorManager.getInterceptor(this.index, UnifiedRequestTask.this.f168rc.config.getInterceptorOptType());
                if (!interceptor.equals(null)) {
                    int iIntValue = interceptor.first.intValue();
                    this.index = iIntValue;
                    Interceptor interceptor2 = interceptor.second;
                    if (iIntValue < InterceptorManager.getSize() && interceptor2 != null) {
                        RequestContext requestContext = UnifiedRequestTask.this.f168rc;
                        ALog.m356e("anet.UnifiedRequestTask", "[Interceptor] proceed", requestContext.seqNum, "interceptorOptType", Long.valueOf(requestContext.config.getInterceptorOptType()), "index", Integer.valueOf(this.index), "currentInterceptor", interceptor2.toString());
                        UnifiedRequestTask.this.f168rc.config.f160rs.lastInterceptor = interceptor2.toString();
                        return interceptor2.intercept(UnifiedRequestTask.this.new UnifiedRequestChain(this.index + 1, request, callback));
                    }
                    String str = "";
                    if (this.index > InterceptorManager.getSize()) {
                        str = "index > " + InterceptorManager.getSize();
                    }
                    if (interceptor2 == null) {
                        str = str + "currentInterceptor null";
                    }
                    RequestContext requestContext2 = UnifiedRequestTask.this.f168rc;
                    ALog.m356e("anet.UnifiedRequestTask", "[Interceptor] proceed, " + str, requestContext2.seqNum, "interceptorOptType", Long.valueOf(requestContext2.config.getInterceptorOptType()), "index", Integer.valueOf(this.index));
                } else {
                    RequestContext requestContext3 = UnifiedRequestTask.this.f168rc;
                    ALog.m356e("anet.UnifiedRequestTask", "[Interceptor] proceed, currInterceptorPair null", requestContext3.seqNum, "interceptorOptType", Long.valueOf(requestContext3.config.getInterceptorOptType()), "index", Integer.valueOf(this.index));
                }
                z = true;
            } else {
                z = false;
            }
            if (this.index < InterceptorManager.getSize() && !z) {
                return null;
            }
            UnifiedRequestTask.this.interceptorCostTime();
            UnifiedRequestTask.this.f168rc.config.setAwcnRequest(request);
            RequestContext requestContext4 = UnifiedRequestTask.this.f168rc;
            requestContext4.callback = callback;
            ALog.m356e("anet.UnifiedRequestTask", "start task", requestContext4.seqNum, " bizReqId", requestContext4.config.bizReqId);
            Cache cache = NetworkConfigCenter.isHttpCacheEnable() ? CacheManager.getCache(UnifiedRequestTask.this.f168rc.config.getUrlString(), UnifiedRequestTask.this.f168rc.config.getHeaders()) : null;
            boolean z2 = cache != null;
            boolean zIsDownloaderAsync = AwcnConfig.isDownloaderAsync();
            boolean zIsQoSAsync = UnifiedRequestTask.this.f168rc.config.isQoSAsync();
            UnifiedRequestTask.this.f168rc.config.f160rs.envinfo4AsyncDownload = zIsDownloaderAsync + "_" + zIsQoSAsync;
            if (zIsDownloaderAsync && zIsQoSAsync) {
                String str2 = "[RemoteFeatureQoS] proceed: " + UnifiedRequestTask.this.f168rc.config.getUrlString();
                RequestContext requestContext5 = UnifiedRequestTask.this.f168rc;
                ALog.m356e("anet.UnifiedRequestTask", str2, requestContext5.seqNum, " bizReqId", requestContext5.config.bizReqId);
                QosTaskQueue.getInstance().offerRequest(UnifiedRequestTask.this.f168rc);
                return null;
            }
            if (UnifiedRequestTask.this.f168rc.config.isBizRangeEnable()) {
                ArrayList<NetworkQoSCenter.FragmentationRecommender.Fragment> fragmentationControl = UnifiedRequestTask.this.f168rc.config.getFragmentationControl();
                if (fragmentationControl != null && fragmentationControl.size() > 0) {
                    RequestContext requestContext6 = UnifiedRequestTask.this.f168rc;
                    requestContext6.config.f160rs.fragmented = true;
                    QosTaskQueue.startFragmentsTasks(requestContext6, fragmentationControl);
                    return null;
                }
                RequestContext requestContext7 = UnifiedRequestTask.this.f168rc;
                ALog.m356e("anet.UnifiedRequestTask", "[fragmentation] onFragmentationContext() with DEGRADED origin path", requestContext7.seqNum, " bizReqId", requestContext7.config.bizReqId);
            }
            UnifiedRequestTask.this.f168rc.config.f160rs.fragmented = false;
            if (AwcnConfig.isWifiUnavailableUseCellOptOpened() && UnifiedRequestTask.this.f168rc.config.isDetectReq()) {
                RequestContext requestContext8 = UnifiedRequestTask.this.f168rc;
                requestContext8.runningTask = new NetworkTask(requestContext8, null, null);
                UnifiedRequestTask.this.f168rc.runningTask.run();
                RequestContext requestContext9 = UnifiedRequestTask.this.f168rc;
                ALog.m356e("anet.UnifiedRequestTask", "[wifi fg detect opt] detect request run!", requestContext9.seqNum, "host", requestContext9.config.getHost());
                UnifiedRequestTask.this.commitTimeoutTask();
                return null;
            }
            RequestConfig requestConfig = UnifiedRequestTask.this.f168rc.config;
            if (NetworkFullLowLatency.isNetFullLowLatencyEnable(requestConfig.f160rs, requestConfig.urlKey, requestConfig.seqNo)) {
                RequestConfig requestConfig2 = UnifiedRequestTask.this.f168rc.config;
                NetworkFullLowLatency.dueToNetFullLowLatency(requestConfig2.f160rs, requestConfig2.urlKey, RequestConfig.getSessionCenter(requestConfig2), UnifiedRequestTask.this.f168rc.seqNum);
            }
            RequestContext requestContext10 = UnifiedRequestTask.this.f168rc;
            requestContext10.runningTask = z2 ? new CacheTask(requestContext10, cache) : new NetworkTask(requestContext10, null, null);
            if (!z2) {
                UnifiedRequestTask.this.submitMultiPathTask();
                if (AwcnConfig.isVpnOptOpened()) {
                    UnifiedRequestTask.this.submitVpnFastDegradeTask();
                }
                UnifiedRequestTask.this.f168rc.runningTask.run();
            } else {
                ThreadPoolExecutorFactory.submitPriorityTask(UnifiedRequestTask.this.f168rc.runningTask, ThreadPoolExecutorFactory.Priority.NORMAL);
            }
            UnifiedRequestTask.this.commitTimeoutTask();
            return null;
        }
    }

    public final long interceptorCostTime() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        String str = this.f168rc.config.f160rs.lastInterceptor;
        if (str != null && !str.isEmpty()) {
            RequestStatistic requestStatistic = this.f168rc.config.f160rs;
            long j = requestStatistic.lastInterceptorStartTime;
            if (j != -1) {
                long j2 = jCurrentTimeMillis - j;
                if (requestStatistic.lastInterceptor.toLowerCase().contains("security")) {
                    this.f168rc.config.f160rs.secInterceptorTime += j2;
                }
                if (this.f168rc.config.f160rs.lastInterceptor.toLowerCase().contains("aliprivacyext")) {
                    this.f168rc.config.f160rs.privacyInterceptorTime += j2;
                }
                this.f168rc.config.f160rs.interceptorTime += j2;
                ALog.m356e("anet.UnifiedRequestTask", "[Interceptor] interceptorCostTime", this.f168rc.seqNum, "costTime", Long.valueOf(j2), "secInterceptorTime", Long.valueOf(this.f168rc.config.f160rs.secInterceptorTime), "privacyInterceptorTime", Long.valueOf(this.f168rc.config.f160rs.privacyInterceptorTime), "interceptorTime", Long.valueOf(this.f168rc.config.f160rs.interceptorTime));
            }
        }
        return jCurrentTimeMillis;
    }

    public final void submitMultiPathTask() {
        if (NetworkConfigCenter.isMultiPathABEnable() && NetworkConfigCenter.isMultiPathOpened() && NetworkStatusHelper.getCellularNetwork() != null) {
            if ((NetworkConfigCenter.isMultiPathBizInWhiteList(this.f168rc.config.getAwcnRequest().getBizId()) && "picture".equalsIgnoreCase(this.f168rc.config.getFlowRefer())) || NetworkConfigCenter.isMultiPathUrlInWhiteList(this.f168rc.config.getHttpUrl())) {
                if (GlobalAppRuntimeInfo.isAppBackground()) {
                    RequestContext requestContext = this.f168rc;
                    ALog.m356e("anet.UnifiedRequestTask", "[submitMultiPathTask]not allow to use multi path in background.", requestContext.seqNum, " bizReqId", requestContext.config.bizReqId);
                    return;
                }
                if (this.f168rc.config.getAwcnRequest().f126rs.retryTimes > 0 && this.f168rc.config.f160rs.retryTimes <= this.f168rc.config.f160rs.maxRetryTime) {
                    Request.Builder builderNewBuilder = this.f168rc.config.getAwcnRequest().newBuilder();
                    builderNewBuilder.addHeader("x-nw-retry", "true");
                    this.f168rc.config.setAwcnRequest(builderNewBuilder.build());
                }
                if (!this.f168rc.config.isAllowRetry()) {
                    RequestContext requestContext2 = this.f168rc;
                    ALog.m356e("anet.UnifiedRequestTask", "[submitMultiPathTask]not allow to retry.", requestContext2.seqNum, " bizReqId", requestContext2.config.bizReqId);
                } else {
                    RequestContext requestContext3 = this.f168rc;
                    requestContext3.multiPathTask = new MultiPathTask(requestContext3);
                    this.f168rc.config.f160rs.allowMultiPath = 1;
                    ThreadPoolExecutorFactory.submitScheduledTask(new Runnable() { // from class: anetwork.channel.unified.UnifiedRequestTask.1
                        @Override // java.lang.Runnable
                        public void run() {
                            if (UnifiedRequestTask.this.f168rc.isDone.get()) {
                                return;
                            }
                            RequestContext requestContext4 = UnifiedRequestTask.this.f168rc;
                            ALog.m356e("anet.UnifiedRequestTask", "[submitMultiPathTask]request is in multi path white list.", requestContext4.seqNum, " bizReqId", requestContext4.config.bizReqId);
                            if (UnifiedRequestTask.this.f168rc.multiPathTask == null || UnifiedRequestTask.this.f168rc.multiPathTask.isCanceled()) {
                                return;
                            }
                            ThreadPoolExecutorFactory.submitBackupTask(UnifiedRequestTask.this.f168rc.multiPathTask);
                        }
                    }, NetworkConfigCenter.getMultiPathTriggerTime(), TimeUnit.MILLISECONDS);
                }
            }
        }
    }

    public final void submitVpnFastDegradeTask() {
        if (NetworkStatusHelper.isVpn() && AwcnConfig.isVpnFastDegradeEnable() && AwcnConfig.isVpnFastDegradeABEnable()) {
            if (AwcnConfig.inVpnFastDegradeHostWhiteList(this.f168rc.config.getHost()) || (AwcnConfig.inVpnFastDegradBizIdWhiteList(this.f168rc.config.getAwcnRequest().getBizId()) && "picture".equalsIgnoreCase(this.f168rc.config.getFlowRefer()))) {
                if (GlobalAppRuntimeInfo.isAppBackground()) {
                    RequestContext requestContext = this.f168rc;
                    ALog.m356e("anet.UnifiedRequestTask", "[ap] [submitVpnFastDegradeTask]not allow submitVpnFastDegradeTask in background.", requestContext.seqNum, " bizReqId", requestContext.config.bizReqId);
                } else {
                    if (!this.f168rc.config.isAllowRetry()) {
                        RequestContext requestContext2 = this.f168rc;
                        ALog.m356e("anet.UnifiedRequestTask", "[submitVpnFastDegradeTask]not allow to retry.", requestContext2.seqNum, " bizReqId", requestContext2.config.bizReqId);
                        return;
                    }
                    RequestContext requestContext3 = this.f168rc;
                    requestContext3.vpnFastDegradeTask = new MultiPathTask(requestContext3);
                    RequestContext requestContext4 = this.f168rc;
                    requestContext4.config.f160rs.allowVpnFastDegrade = 1;
                    requestContext4.vpnFastDegradeTask.setVpnFastDegradeTaskFlag(true);
                    ThreadPoolExecutorFactory.submitScheduledTask(new Runnable() { // from class: anetwork.channel.unified.UnifiedRequestTask.2
                        @Override // java.lang.Runnable
                        public void run() {
                            if (UnifiedRequestTask.this.f168rc.isDone.get()) {
                                return;
                            }
                            RequestContext requestContext5 = UnifiedRequestTask.this.f168rc;
                            ALog.m356e("anet.UnifiedRequestTask", "[submitVpnFastDegradeTask] request is in Vpn Fast Degrade white list.", requestContext5.seqNum, " bizReqId", requestContext5.config.bizReqId);
                            if (UnifiedRequestTask.this.f168rc.vpnFastDegradeTask == null || UnifiedRequestTask.this.f168rc.vpnFastDegradeTask.isCanceled()) {
                                return;
                            }
                            ThreadPoolExecutorFactory.submitBackupTask(UnifiedRequestTask.this.f168rc.vpnFastDegradeTask);
                        }
                    }, AwcnConfig.getVpnFastDegradTime(), TimeUnit.MILLISECONDS);
                }
            }
        }
    }

    public Future request() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.f168rc.config.f160rs.reqServiceTransmissionEnd = jCurrentTimeMillis;
        this.f168rc.config.f160rs.start = jCurrentTimeMillis;
        this.f168rc.config.f160rs.fisrtStart = jCurrentTimeMillis;
        RequestConfig requestConfig = this.f168rc.config;
        requestConfig.f160rs.isReqSync = requestConfig.isSyncRequest();
        this.f168rc.config.f160rs.isReqMain = Looper.myLooper() == Looper.getMainLooper();
        this.f168rc.config.f160rs.multiPathOpened = NetworkConfigCenter.isMultiPathOpened() ? 1 : 0;
        this.f168rc.config.f160rs.mpquicOpened = NetworkConfigCenter.isMPQuicOpened() ? 1 : 0;
        try {
            RequestConfig requestConfig2 = this.f168rc.config;
            requestConfig2.f160rs.netReqStart = Long.valueOf(requestConfig2.getRequestProperty("f-netReqStart")).longValue();
        } catch (Exception unused) {
        }
        IFullTraceAnalysisV3.ISpan iSpanCreateRequest = AnalysisFactory.getV3Instance().createRequest(this.f168rc.config.getRequestProperties());
        if (iSpanCreateRequest != null) {
            this.f168rc.config.f160rs.span = iSpanCreateRequest;
            AnalysisFactory.getV3Instance().log(iSpanCreateRequest, "netReqStart", "url=" + this.f168rc.config.getUrlString());
        }
        String requestProperty = this.f168rc.config.getRequestProperty("f-traceId");
        if (!TextUtils.isEmpty(requestProperty)) {
            this.f168rc.config.f160rs.falcoId = requestProperty;
        }
        String requestProperty2 = this.f168rc.config.getRequestProperty("f-reqProcess");
        RequestConfig requestConfig3 = this.f168rc.config;
        RequestStatistic requestStatistic = requestConfig3.f160rs;
        requestStatistic.process = requestProperty2;
        requestStatistic.pTraceId = requestConfig3.getRequestProperty("f-pTraceId");
        RequestContext requestContext = this.f168rc;
        ALog.m356e("anet.UnifiedRequestTask", "[falcoId:" + requestProperty + "]start", requestContext.seqNum, "bizId", requestContext.config.getAwcnRequest().getBizId(), "processFrom", requestProperty2, "url", this.f168rc.config.getUrlString());
        RequestConfig requestConfig4 = this.f168rc.config;
        requestConfig4.f160rs.topic = requestConfig4.getRequestProperty("biz-topic");
        Repeater.requestingCount.incrementAndGet();
        if (NetworkConfigCenter.isUrlInDegradeList(this.f168rc.config.getHttpUrl())) {
            DegradeTask degradeTask = new DegradeTask(this.f168rc);
            this.f168rc.runningTask = degradeTask;
            degradeTask.cancelable = new FutureCancelable(ThreadPoolExecutorFactory.submitBackupTask(new Runnable() { // from class: anetwork.channel.unified.UnifiedRequestTask.3
                @Override // java.lang.Runnable
                public void run() {
                    UnifiedRequestTask.this.f168rc.runningTask.run();
                }
            }), this.f168rc.config.getAwcnRequest().getSeq());
            commitTimeoutTask();
            return new FutureResponse(this);
        }
        if (AwcnConfig.isQoSQueueABSwitch) {
            ThreadPoolExecutorFactory.submitPriorityTaskEx(new Runnable() { // from class: anetwork.channel.unified.UnifiedRequestTask.4
                @Override // java.lang.Runnable
                public void run() {
                    UnifiedRequestTask.this.f168rc.config.setInterceptorOptEnable();
                    UnifiedRequestTask.this.f168rc.config.f160rs.threadStartWaitTime = System.currentTimeMillis() - UnifiedRequestTask.this.f168rc.config.f160rs.start;
                    UnifiedRequestTask unifiedRequestTask = UnifiedRequestTask.this;
                    unifiedRequestTask.new UnifiedRequestChain(0, unifiedRequestTask.f168rc.config.getAwcnRequest(), UnifiedRequestTask.this.f168rc.callback).proceed(UnifiedRequestTask.this.f168rc.config.getAwcnRequest(), UnifiedRequestTask.this.f168rc.callback);
                }
            }, NetworkQoSCenter.getRequestPriority(this.f168rc.config));
        } else {
            ThreadPoolExecutorFactory.submitPriorityTask(new Runnable() { // from class: anetwork.channel.unified.UnifiedRequestTask.5
                @Override // java.lang.Runnable
                public void run() {
                    UnifiedRequestTask.this.f168rc.config.setInterceptorOptEnable();
                    UnifiedRequestTask.this.f168rc.config.f160rs.threadStartWaitTime = System.currentTimeMillis() - UnifiedRequestTask.this.f168rc.config.f160rs.start;
                    UnifiedRequestTask unifiedRequestTask = UnifiedRequestTask.this;
                    unifiedRequestTask.new UnifiedRequestChain(0, unifiedRequestTask.f168rc.config.getAwcnRequest(), UnifiedRequestTask.this.f168rc.callback).proceed(UnifiedRequestTask.this.f168rc.config.getAwcnRequest(), UnifiedRequestTask.this.f168rc.callback);
                }
            }, ThreadPoolExecutorFactory.Priority.HIGH);
        }
        return new FutureResponse(this);
    }

    public final void commitTimeoutTask() {
        this.f168rc.timeoutTask = ThreadPoolExecutorFactory.submitScheduledTask(new Runnable() { // from class: anetwork.channel.unified.UnifiedRequestTask.6
            @Override // java.lang.Runnable
            public void run() {
                if (UnifiedRequestTask.this.f168rc.isDone.compareAndSet(false, true)) {
                    RequestStatistic requestStatistic = UnifiedRequestTask.this.f168rc.config.f160rs;
                    if (requestStatistic.isDone.compareAndSet(false, true)) {
                        requestStatistic.statusCode = -202;
                        requestStatistic.msg = ErrorConstant.getErrMsg(-202);
                        requestStatistic.rspEnd = System.currentTimeMillis();
                        AnalysisFactory.getV3Instance().log(requestStatistic.span, "netRspRecvEnd", null);
                        RequestContext requestContext = UnifiedRequestTask.this.f168rc;
                        ALog.m356e("anet.UnifiedRequestTask", "task time out", requestContext.seqNum, "rs", requestStatistic, " bizReqId", requestContext.config.bizReqId);
                        AppMonitor.getInstance().commitStat(new ExceptionStatistic(-202, null, requestStatistic, null));
                    }
                    UnifiedRequestTask.this.f168rc.cancelRunningTask();
                    UnifiedRequestTask.this.f168rc.cancelMultiPathTask();
                    UnifiedRequestTask.this.f168rc.cancelVpnFastDegradeTask();
                    UnifiedRequestTask.this.f168rc.callback.onFinish(new DefaultFinishEvent(-202, (String) null, UnifiedRequestTask.this.f168rc.config.getAwcnRequest()));
                }
            }
        }, this.f168rc.config.getWaitTimeout(), TimeUnit.MILLISECONDS);
    }

    public void cancelTask() {
        if (this.f168rc.config.isBizRangeEnable()) {
            RequestContext requestContext = this.f168rc;
            if (requestContext.config.f160rs.fragmented) {
                requestContext.fragmentationAggregator.cancelAllTask();
                HttpUrl httpUrl = this.f168rc.config.getHttpUrl();
                String str = this.f168rc.seqNum;
                Object[] objArr = new Object[4];
                objArr[0] = MonitorItemConstants.KEY_URL;
                objArr[1] = httpUrl != null ? httpUrl.simpleUrlString() : null;
                objArr[2] = " bizReqId";
                objArr[3] = this.f168rc.config.bizReqId;
                ALog.m356e("anet.UnifiedRequestTask", "[fragmentation] cancel all task", str, objArr);
            }
        }
        if (this.f168rc.isDone.compareAndSet(false, true)) {
            ALog.m356e("anet.UnifiedRequestTask", "task cancelled", this.f168rc.seqNum, MonitorItemConstants.KEY_URL, this.f168rc.config.getHttpUrl().simpleUrlString(), " bizReqId", this.f168rc.config.bizReqId);
            RequestStatistic requestStatistic = this.f168rc.config.f160rs;
            if (requestStatistic.isDone.compareAndSet(false, true)) {
                requestStatistic.ret = 2;
                requestStatistic.statusCode = ZipError.MZ_ZIP_UNSUPPORTED_METHOD;
                requestStatistic.msg = ErrorConstant.getErrMsg(ZipError.MZ_ZIP_UNSUPPORTED_METHOD);
                requestStatistic.rspEnd = System.currentTimeMillis();
                AnalysisFactory.getV3Instance().log(requestStatistic.span, "netRspRecvEnd", null);
                AppMonitor.getInstance().commitStat(new ExceptionStatistic(ZipError.MZ_ZIP_UNSUPPORTED_METHOD, null, requestStatistic, null));
                if (requestStatistic.recDataSize > 102400) {
                    BandWidthSampler.getInstance().onDataReceived(requestStatistic.sendStart, requestStatistic.rspEnd, requestStatistic.recDataSize);
                }
            }
            this.f168rc.cancelRunningTask();
            this.f168rc.cancelMultiPathTask();
            this.f168rc.cancelVpnFastDegradeTask();
            this.f168rc.cancelTimeoutTask();
            this.f168rc.callback.onFinish(new DefaultFinishEvent(ZipError.MZ_ZIP_UNSUPPORTED_METHOD, (String) null, this.f168rc.config.getAwcnRequest()));
        }
    }
}
