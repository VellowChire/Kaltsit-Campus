package anetwork.channel.unified;

import android.text.TextUtils;
import anet.channel.AwcnConfig;
import anet.channel.GlobalAppRuntimeInfo;
import anet.channel.RequestCb;
import anet.channel.Session;
import anet.channel.appmonitor.AppMonitor;
import anet.channel.bytes.ByteArray;
import anet.channel.request.Cancelable;
import anet.channel.request.Request;
import anet.channel.statist.FragmentStatistic;
import anet.channel.statist.RequestStatistic;
import anet.channel.thread.ThreadPoolExecutorFactory;
import anet.channel.util.ALog;
import anet.channel.util.HttpHelper;
import anet.channel.util.StringUtils;
import anetwork.channel.aidl.DefaultFinishEvent;
import anetwork.channel.config.NetworkConfigCenter;
import anetwork.channel.cookie.CookieManager;
import anetwork.channel.monitor.NetworkQoSCenter;
import com.p1574uc.webview.base.cyclone.ZipError;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public class FragmentationTask implements IUnifiedTask {
    public NetworkQoSCenter.FragmentationRecommender.Fragment fragment;

    /* JADX INFO: renamed from: fs */
    public FragmentStatistic f164fs;

    /* JADX INFO: renamed from: rc */
    public RequestContext f165rc;
    public Request request;
    public volatile int state;
    public int userPathType;
    public FragmentationAggregator aggregator = null;
    public MultipathEnhanceTimer multipathTimer = null;
    public FragmentCallback mainCallback = null;
    public volatile FragmentCallback acceptingCallback = null;
    public volatile Cancelable cancelable = null;
    public Session session = null;
    public int retryTimesCount = 0;
    public int contentLength = 0;
    public int receiveChunkCount = 0;
    public long receiveBytesCount = 0;

    public static /* synthetic */ int access$608(FragmentationTask fragmentationTask) {
        int i = fragmentationTask.receiveChunkCount;
        fragmentationTask.receiveChunkCount = i + 1;
        return i;
    }

    public FragmentationTask(RequestContext requestContext, NetworkQoSCenter.FragmentationRecommender.Fragment fragment, int i) {
        this.f165rc = null;
        this.f164fs = null;
        this.userPathType = 0;
        this.state = 0;
        this.f165rc = requestContext;
        this.request = requestContext.config.getAwcnRequest();
        this.fragment = fragment;
        this.state = 0;
        this.userPathType = i;
        this.f164fs = new FragmentStatistic();
        ALog.m356e("anet.FragmentationTask", "[fragmentation] create task[" + fragment.index + "], path[" + fragment.pathType + "], userPath[" + i + "], range[" + fragment.rangeStart + ", " + fragment.rangeEnd + "]", null, new Object[0]);
    }

    public void setParentAggregator(FragmentationAggregator fragmentationAggregator) {
        this.aggregator = fragmentationAggregator;
    }

    public void setGetLongMultiPathRet(int i) {
        this.f164fs.getLongMultiPathRet = i;
    }

    public void setScenePriority(String str, int i) {
        FragmentStatistic fragmentStatistic = this.f164fs;
        fragmentStatistic.scene = str;
        fragmentStatistic.priorityLevel = i;
    }

    public boolean isMultipath() {
        return this.fragment.isMultipath;
    }

    public int getState() {
        return this.state;
    }

    public String getRangeInfo() {
        return this.fragment.rangeStart + "-" + this.fragment.rangeEnd + "-" + this.fragment.index;
    }

    @Override // anet.channel.request.Cancelable
    public synchronized void cancel() {
        try {
            this.state = 6;
            if (this.cancelable != null) {
                this.cancelable.cancel();
            }
            MultipathEnhanceTimer multipathEnhanceTimer = this.multipathTimer;
            if (multipathEnhanceTimer != null) {
                multipathEnhanceTimer.cancel();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final Request preProcessRequest(Request request) {
        String str;
        Request.Builder builderNewBuilder = request.newBuilder();
        if (this.f165rc.config.isRequestCookieEnabled()) {
            String cookie = CookieManager.getCookie(this.f165rc.config.getUrlString());
            if (!TextUtils.isEmpty(cookie)) {
                String str2 = request.getHeaders().get("Cookie");
                if (!TextUtils.isEmpty(str2)) {
                    cookie = StringUtils.concatString(str2, "; ", cookie);
                }
                if (AwcnConfig.isHostInCookiePrintLogWhiteList(request.getHost())) {
                    RequestContext requestContext = this.f165rc;
                    CookieManager.printLog("FragmentationTask", requestContext.seqNum, cookie, requestContext.config.getUrlString());
                }
                builderNewBuilder.addHeader("Cookie", cookie);
            }
        }
        if (this.retryTimesCount == 0) {
            str = "bytes=" + this.fragment.rangeStart + "-" + this.fragment.rangeEnd;
            builderNewBuilder.setReadTimeout(2000);
        } else {
            str = "bytes=" + (this.fragment.rangeStart + this.receiveBytesCount) + "-" + this.fragment.rangeEnd;
            builderNewBuilder.setReadTimeout(3000);
        }
        ALog.m356e("anet.FragmentationTask", "[fragmentation] task[" + this.fragment.index + "] with request add Range header[" + str + "]!", this.f165rc.seqNum, new Object[0]);
        builderNewBuilder.addHeader("Range", str);
        Request requestBuild = builderNewBuilder.build();
        if (requestBuild != null) {
            requestBuild.isGold = request.isGold;
            requestBuild.recvRateBpsLimit = request.recvRateBpsLimit;
        }
        return requestBuild;
    }

    @Override // java.lang.Runnable
    public void run() {
        int i = this.fragment.index;
        ALog.m356e("anet.FragmentationTask", "[fragmentation] task[" + i + "] retry-func running", this.f165rc.seqNum, new Object[0]);
        synchronized (this) {
            try {
                if (this.state >= 2) {
                    ALog.m356e("anet.FragmentationTask", "[fragmentation] task[" + i + "] retry-func exit with state: " + this.state, this.f165rc.seqNum, new Object[0]);
                    return;
                }
                if (this.retryTimesCount >= 1) {
                    ALog.m356e("anet.FragmentationTask", "[fragmentation] task[" + i + "] retry-func exit with OVER retry limitation: " + this.retryTimesCount, this.f165rc.seqNum, new Object[0]);
                    return;
                }
                this.cancelable = downloading(this.session, 1);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void download(Session session) {
        ALog.m356e("anet.FragmentationTask", "[fragmentation][QoS] trigger task[" + this.fragment.index + "] download", this.f165rc.seqNum, new Object[0]);
        try {
            FragmentStatistic fragmentStatistic = this.f164fs;
            fragmentStatistic.requestIndex = this.fragment.index;
            fragmentStatistic.startTimestamp = System.currentTimeMillis();
            FragmentStatistic fragmentStatistic2 = this.f164fs;
            fragmentStatistic2.userPathType = this.userPathType;
            fragmentStatistic2.planPathType = this.fragment.pathType;
            fragmentStatistic2.planSessionType = session.getConnType().getType();
        } catch (Exception unused) {
        }
        if (session != null) {
            this.session = session;
            this.cancelable = downloading(session, 0);
            if (!this.aggregator.isMultipathAvailable() || this.fragment.isMultipath) {
                return;
            }
            setupMultipathTimer();
            return;
        }
        ALog.m356e("anet.FragmentationTask", "[fragmentation] task[" + this.fragment.index + "] exit with NULL session", this.f165rc.seqNum, new Object[0]);
    }

    public final Cancelable downloading(Session session, int i) {
        NetworkQoSCenter.FragmentationRecommender.Fragment fragment = this.fragment;
        int i2 = fragment != null ? fragment.index : 0;
        if (this.state == 6) {
            ALog.m356e("anet.FragmentationTask", "[fragmentation] task[" + i2 + "] is CANCELLED", this.f165rc.seqNum, new Object[0]);
            return null;
        }
        if (session == null) {
            ALog.m356e("anet.FragmentationTask", "[fragmentation] task[" + i2 + "] run failed, session is NULL", this.f165rc.seqNum, new Object[0]);
            return null;
        }
        boolean z = i == 2;
        FragmentCallback fragmentCallback = new FragmentCallback(this.fragment.pathType, z);
        if (z) {
            this.multipathTimer.callback = fragmentCallback;
        } else {
            this.mainCallback = fragmentCallback;
        }
        this.state = 1;
        if (i == 2 || i == 1) {
            int i3 = this.retryTimesCount + 1;
            this.retryTimesCount = i3;
            FragmentStatistic fragmentStatistic = this.f164fs;
            fragmentStatistic.retryTimes = i3;
            fragmentStatistic.retryType = i;
            fragmentStatistic.retryTimestamp = System.currentTimeMillis();
        }
        try {
            FragmentStatistic fragmentStatistic2 = this.f164fs;
            fragmentStatistic2.actualPathType = this.fragment.pathType;
            fragmentStatistic2.actualSessionType = session.getConnType().getType();
        } catch (Exception unused) {
        }
        this.request = preProcessRequest(this.request);
        ALog.m356e("anet.FragmentationTask", "[fragmentation] task[" + i2 + "] send request on session[" + session.mSeq + "]", this.f165rc.seqNum, new Object[0]);
        return session.request(this.request, fragmentCallback);
    }

    public class FragmentCallback implements RequestCb {
        public int idx;
        public boolean isMutipathRetry;
        public int pathType;
        public boolean isNormalResponse = false;
        public boolean isCancelled = false;
        public AtomicBoolean isDone = new AtomicBoolean(false);

        public final boolean isNormalResponseCode(int i) {
            return i == 200 || i == 206;
        }

        public FragmentCallback(int i, boolean z) {
            this.isMutipathRetry = false;
            this.pathType = 0;
            this.idx = 0;
            this.isMutipathRetry = z;
            this.pathType = i;
            this.idx = FragmentationTask.this.fragment.index;
        }

        public void setCancelled() {
            this.isCancelled = true;
        }

        public boolean isCancelled() {
            return this.isCancelled;
        }

        @Override // anet.channel.RequestCb
        public void onResponseCode(int i, Map<String, List<String>> map) {
            synchronized (FragmentationTask.this.f165rc) {
                try {
                    if (FragmentationTask.this.state < 2 && !this.isCancelled) {
                        ALog.m356e("anet.FragmentationTask", "[fragmentation] task[" + this.idx + "] onResponseCode(" + i + ")", FragmentationTask.this.f165rc.seqNum, new Object[0]);
                        boolean zIsNormalResponseCode = isNormalResponseCode(i);
                        this.isNormalResponse = zIsNormalResponseCode;
                        if (zIsNormalResponseCode) {
                            cancelParallelRequest();
                            CookieManager.setCookie(FragmentationTask.this.f165rc.config.getHost(), FragmentationTask.this.f165rc.config.getUrlString(), map);
                            FragmentationTask.this.contentLength = HttpHelper.parseContentLength(map);
                            FragmentationTask.this.state = 2;
                            FragmentationTask.this.acceptingCallback = this;
                            if (FragmentationTask.this.f165rc.callback == null || FragmentationTask.this.aggregator.isResponded()) {
                                FragmentationAggregator fragmentationAggregator = FragmentationTask.this.aggregator;
                                FragmentationTask fragmentationTask = FragmentationTask.this;
                                fragmentationAggregator.updateTaskState(fragmentationTask, fragmentationTask.state);
                            } else {
                                FragmentationAggregator fragmentationAggregator2 = FragmentationTask.this.aggregator;
                                FragmentationTask fragmentationTask2 = FragmentationTask.this;
                                fragmentationAggregator2.updateTaskState(fragmentationTask2, fragmentationTask2.state);
                                FragmentationTask.this.f165rc.callback.onResponseCode(i, FragmentationTask.this.aggregator.buildResponseHeader(map));
                            }
                        }
                        return;
                    }
                    ALog.m356e("anet.FragmentationTask", "[fragmentation] task[" + this.idx + "] onResponseCode(" + i + "), exit with state=" + FragmentationTask.this.state + ", cancelled=" + this.isCancelled, FragmentationTask.this.f165rc.seqNum, new Object[0]);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // anet.channel.RequestCb
        public void onDataReceive(ByteArray byteArray, boolean z) {
            if (this == FragmentationTask.this.acceptingCallback) {
                if (FragmentationTask.this.state > 3 || this.isCancelled) {
                    ALog.m356e("anet.FragmentationTask", "[fragmentation] task[" + this.idx + "] onDataReceive(), exit with state=" + FragmentationTask.this.state + ", cancelled=" + this.isCancelled, FragmentationTask.this.f165rc.seqNum, new Object[0]);
                    return;
                }
                if (byteArray == null) {
                    return;
                }
                if (byteArray.getDataLength() == 0) {
                    ALog.m356e("anet.FragmentationTask", "[fragmentation] task[" + this.idx + "]  onDataReceive fin=true ", FragmentationTask.this.f165rc.seqNum, new Object[0]);
                    return;
                }
                ALog.m354d("anet.FragmentationTask", "[fragmentation] task[" + this.idx + "] onDataReceive data_len = " + byteArray.getDataLength() + " isNormalResponse=[" + this.isNormalResponse + "]", FragmentationTask.this.f165rc.seqNum, new Object[0]);
                FragmentationTask.this.state = 3;
                if (this.isNormalResponse) {
                    FragmentationTask.access$608(FragmentationTask.this);
                    FragmentationTask.this.receiveBytesCount += (long) byteArray.getDataLength();
                    if (FragmentationTask.this.f165rc.callback != null) {
                        FragmentationAggregator fragmentationAggregator = FragmentationTask.this.aggregator;
                        FragmentationTask fragmentationTask = FragmentationTask.this;
                        fragmentationAggregator.updateTaskState(fragmentationTask, fragmentationTask.state);
                        byteArray.setRangeIndex(FragmentationTask.this.fragment.index);
                        FragmentationTask.this.f165rc.callback.onDataReceiveSize(FragmentationTask.this.receiveChunkCount, FragmentationTask.this.contentLength, byteArray);
                        return;
                    }
                    return;
                }
                return;
            }
            ALog.m356e("anet.FragmentationTask", "[fragmentation] task[" + this.idx + "] onDataReceive(), exit with NOT acceptingCallback" + this.isCancelled, FragmentationTask.this.f165rc.seqNum, new Object[0]);
        }

        @Override // anet.channel.RequestCb
        public void onFinish(int i, String str, RequestStatistic requestStatistic) {
            synchronized (FragmentationTask.this.f165rc) {
                try {
                    if (FragmentationTask.this.state < 4 && !this.isCancelled) {
                        if (this.isDone.get()) {
                            ALog.m356e("anet.FragmentationTask", "[fragmentation][opt] task[" + this.idx + "] isDone( " + i + " ), total received size: " + FragmentationTask.this.receiveBytesCount, FragmentationTask.this.f165rc.seqNum, new Object[0]);
                            return;
                        }
                        this.isDone.set(true);
                        try {
                            FragmentationTask.this.f164fs.deprecatedSessionType = FragmentationTask.this.session.getDeprecatedSessionType();
                            FragmentationTask.this.f164fs.isNetworkChangeThresholdTime = System.currentTimeMillis() - GlobalAppRuntimeInfo.getNetworkStatusChangedTime() <= NetworkConfigCenter.getNetworkChangeThresholdTime();
                            FragmentationTask.this.f164fs.setBaseInfo(requestStatistic);
                            FragmentationTask.this.f164fs.finishTimestamp = System.currentTimeMillis();
                            FragmentationTask.this.f164fs.retryCostTime = FragmentationTask.this.f164fs.retryTimes > 0 ? FragmentationTask.this.f164fs.finishTimestamp - FragmentationTask.this.f164fs.retryTimestamp : 0L;
                            FragmentationTask.this.f164fs.totalTime = FragmentationTask.this.f164fs.finishTimestamp - FragmentationTask.this.f164fs.startTimestamp;
                            FragmentationTask.this.f164fs.traffic = FragmentationTask.this.receiveBytesCount;
                            FragmentationTask.this.f164fs.statusCode = i;
                            FragmentationTask.this.f164fs.srtt = requestStatistic.srtt;
                        } catch (Exception unused) {
                        }
                        ALog.m356e("anet.FragmentationTask", "[fragmentation] task[" + this.idx + "] onFinish( " + i + " ), total received size: " + FragmentationTask.this.receiveBytesCount, FragmentationTask.this.f165rc.seqNum, "isDone", Boolean.valueOf(this.isDone.get()));
                        if (!this.isNormalResponse || !isNormalResponseCode(i)) {
                            if (FragmentationTask.this.retryTimesCount == 0) {
                                FragmentationTask.this.f164fs.firstErrorCode = FragmentationTask.this.f164fs.statusCode;
                            }
                            boolean zIsReceiveCompleted = isReceiveCompleted();
                            if (FragmentationTask.this.retryTimesCount < 1 && !zIsReceiveCompleted) {
                                FragmentationTask.this.state = 0;
                                FragmentationAggregator fragmentationAggregator = FragmentationTask.this.aggregator;
                                FragmentationTask fragmentationTask = FragmentationTask.this;
                                fragmentationAggregator.updateTaskState(fragmentationTask, fragmentationTask.state);
                                ALog.m356e("anet.FragmentationTask", "[fragmentation] task[" + this.idx + "] onFinish (FAILURE) with retry", FragmentationTask.this.f165rc.seqNum, new Object[0]);
                                Session mulitpathSession = FragmentationTask.this.aggregator.getMulitpathSession();
                                if (FragmentationTask.this.fragment.isMultipath || !FragmentationTask.this.aggregator.isMultipathAvailable() || mulitpathSession == null) {
                                    ALog.m356e("anet.FragmentationTask", "[fragmentation] task[" + this.idx + "] onFinish (FAILURE), retry SHORT_LINK, userPath=[" + FragmentationTask.this.userPathType + "], retryTimes=[" + FragmentationTask.this.retryTimesCount + "]", FragmentationTask.this.f165rc.seqNum, new Object[0]);
                                    FragmentationTask.this.fragment.pathType = FragmentationTask.this.userPathType;
                                    FragmentationTask fragmentationTask2 = FragmentationTask.this;
                                    fragmentationTask2.session = fragmentationTask2.aggregator.getHttpSession();
                                } else {
                                    ALog.m356e("anet.FragmentationTask", "[fragmentation] task[" + this.idx + "] onFinish (FAILURE), retry MULTI-PATH, userPath=[" + FragmentationTask.this.userPathType + "], retryTimes=[" + FragmentationTask.this.retryTimesCount + "]", FragmentationTask.this.f165rc.seqNum, new Object[0]);
                                    FragmentationTask.this.fragment.pathType = 1;
                                    FragmentationTask.this.session = mulitpathSession;
                                }
                                ThreadPoolExecutorFactory.submitPriorityTask(FragmentationTask.this, ThreadPoolExecutorFactory.Priority.HIGH);
                                return;
                            }
                            processFailure(i, str, zIsReceiveCompleted);
                            return;
                        }
                        processFinish(i, str);
                        return;
                    }
                    ALog.m356e("anet.FragmentationTask", "[fragmentation] task[" + this.idx + "] onFinish(), exit with state=" + FragmentationTask.this.state + ", cancelled=" + this.isCancelled, FragmentationTask.this.f165rc.seqNum, new Object[0]);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public final void processFinish(int i, String str) {
            FragmentationTask.this.state = 4;
            FragmentationAggregator fragmentationAggregator = FragmentationTask.this.aggregator;
            FragmentationTask fragmentationTask = FragmentationTask.this;
            fragmentationAggregator.updateTaskState(fragmentationTask, fragmentationTask.state);
            ALog.m356e("anet.FragmentationTask", "[fragmentation] task[" + this.idx + "] onFinish (SUCCESS)", FragmentationTask.this.f165rc.seqNum, new Object[0]);
            FragmentationTask.this.f164fs.ret = 1;
            AppMonitor.getInstance().commitStat(FragmentationTask.this.f164fs);
            if (FragmentationTask.this.aggregator.isAllTasksFinish() && FragmentationTask.this.f165rc != null) {
                if (FragmentationTask.this.f165rc.callback != null) {
                    if (FragmentationTask.this.aggregator.isSuccess()) {
                        ALog.m356e("anet.FragmentationTask", "[fragmentation] all fragments download finish (SUCCESS)", FragmentationTask.this.f165rc.seqNum, new Object[0]);
                        FragmentationTask.this.f165rc.callback.onFinish(new DefaultFinishEvent(i, str, FragmentationTask.this.request));
                    } else {
                        ALog.m356e("anet.FragmentationTask", "[fragmentation] all fragments download finish (FRAGMENTATION_PARTIAL_FINISH)", FragmentationTask.this.f165rc.seqNum, new Object[0]);
                        FragmentationTask.this.f165rc.callback.onFinish(new DefaultFinishEvent(ZipError.MZ_ZIP_FAILED_FINDING_CENTRAL_DIR, str, FragmentationTask.this.request));
                    }
                }
                if (FragmentationTask.this.f165rc.config != null && FragmentationTask.this.f165rc.config.isQoSAsync()) {
                    QosTaskQueue.getInstance().pollQueuingTask(FragmentationTask.this.f165rc);
                }
            }
            NetworkQoSCenter networkQoSCenter = NetworkQoSCenter.getInstance();
            if (networkQoSCenter != null) {
                networkQoSCenter.input(FragmentationTask.this.f164fs.traffic, FragmentationTask.this.f164fs.totalTime - FragmentationTask.this.f164fs.retryCostTime, FragmentationTask.this.f164fs.srtt, true, this.pathType);
            }
        }

        public final void processFailure(int i, String str, boolean z) {
            if (z) {
                FragmentationTask.this.state = 4;
                FragmentationAggregator fragmentationAggregator = FragmentationTask.this.aggregator;
                FragmentationTask fragmentationTask = FragmentationTask.this;
                fragmentationAggregator.updateTaskState(fragmentationTask, fragmentationTask.state);
                ALog.m356e("anet.FragmentationTask", "[fragmentation] task[" + this.idx + "] onFinish (FAILURE->SUCCESS) with receive-completed", FragmentationTask.this.f165rc.seqNum, new Object[0]);
                FragmentationTask.this.f164fs.ret = 3;
                AppMonitor.getInstance().commitStat(FragmentationTask.this.f164fs);
                if (!FragmentationTask.this.aggregator.isAllTasksFinish() || FragmentationTask.this.f165rc == null) {
                    return;
                }
                if (FragmentationTask.this.f165rc.callback != null) {
                    if (FragmentationTask.this.aggregator.isSuccess()) {
                        ALog.m356e("anet.FragmentationTask", "[fragmentation] all fragments download finish (SUCCESS)", FragmentationTask.this.f165rc.seqNum, new Object[0]);
                        FragmentationTask.this.f165rc.callback.onFinish(new DefaultFinishEvent(206, "receive-completed", FragmentationTask.this.request));
                    } else {
                        ALog.m356e("anet.FragmentationTask", "[fragmentation] all fragments download finish (FRAGMENTATION_PARTIAL_FINISH)", FragmentationTask.this.f165rc.seqNum, new Object[0]);
                        FragmentationTask.this.f165rc.callback.onFinish(new DefaultFinishEvent(ZipError.MZ_ZIP_FAILED_FINDING_CENTRAL_DIR, str, FragmentationTask.this.request));
                    }
                }
                if (FragmentationTask.this.f165rc.config == null || !FragmentationTask.this.f165rc.config.isQoSAsync()) {
                    return;
                }
                QosTaskQueue.getInstance().pollQueuingTask(FragmentationTask.this.f165rc);
                return;
            }
            if (isParallelRequestingNone()) {
                FragmentationTask.this.state = 5;
                FragmentationAggregator fragmentationAggregator2 = FragmentationTask.this.aggregator;
                FragmentationTask fragmentationTask2 = FragmentationTask.this;
                fragmentationAggregator2.updateTaskState(fragmentationTask2, fragmentationTask2.state);
                ALog.m356e("anet.FragmentationTask", "[fragmentation] task[" + this.idx + "] onFinish (FAILURE) with MAX_RETRY_TIMES", FragmentationTask.this.f165rc.seqNum, new Object[0]);
                FragmentationTask.this.f164fs.ret = 0;
                AppMonitor.getInstance().commitStat(FragmentationTask.this.f164fs);
                if (!FragmentationTask.this.aggregator.isAllTasksFinish() || FragmentationTask.this.f165rc == null) {
                    return;
                }
                ALog.m356e("anet.FragmentationTask", "[fragmentation] task[" + this.idx + "] onFinish (real return FAILURE) with MAX_RETRY_TIMES", FragmentationTask.this.f165rc.seqNum, new Object[0]);
                if (FragmentationTask.this.f165rc.callback != null) {
                    FragmentationTask.this.f165rc.callback.onFinish(new DefaultFinishEvent(i, str, FragmentationTask.this.request));
                }
                if (FragmentationTask.this.f165rc.config == null || !FragmentationTask.this.f165rc.config.isQoSAsync()) {
                    return;
                }
                QosTaskQueue.getInstance().pollQueuingTask(FragmentationTask.this.f165rc);
                return;
            }
            ALog.m356e("anet.FragmentationTask", "[fragmentation] task[" + this.idx + "] onFinish (FAILURE), wait parallel requesting", FragmentationTask.this.f165rc.seqNum, new Object[0]);
        }

        public final void cancelParallelRequest() {
            if (this.isMutipathRetry) {
                if (FragmentationTask.this.mainCallback != null) {
                    FragmentationTask.this.mainCallback.setCancelled();
                }
                if (FragmentationTask.this.cancelable != null) {
                    ALog.m356e("anet.FragmentationTask", "[fragmentation] task[" + this.idx + "] multi-path response cancel parallel request", FragmentationTask.this.f165rc.seqNum, new Object[0]);
                    FragmentationTask.this.cancelable.cancel();
                    return;
                }
                return;
            }
            if (FragmentationTask.this.multipathTimer != null) {
                FragmentationTask.this.multipathTimer.cancel();
            }
        }

        public final boolean isParallelRequestingNone() {
            if (!this.isMutipathRetry) {
                if (FragmentationTask.this.multipathTimer != null && FragmentationTask.this.multipathTimer.callback != null) {
                    String str = "[fragmentation] task[" + FragmentationTask.this.fragment.index + "][isParallelRequestingNone] 1 isMutipathRetry is false";
                    String str2 = FragmentationTask.this.f165rc.seqNum;
                    Object[] objArr = new Object[4];
                    objArr[0] = "isMainCallbackNotNull";
                    objArr[1] = Boolean.valueOf(FragmentationTask.this.mainCallback != null);
                    objArr[2] = "isDone";
                    objArr[3] = Boolean.valueOf(FragmentationTask.this.mainCallback != null && FragmentationTask.this.mainCallback.isDone.get());
                    ALog.m356e("anet.FragmentationTask", str, str2, objArr);
                    return FragmentationTask.this.multipathTimer.callback.isDone.get() || FragmentationTask.this.multipathTimer.callback.isCancelled;
                }
                ALog.m356e("anet.FragmentationTask", "[fragmentation] task[" + FragmentationTask.this.fragment.index + "][isParallelRequestingNone] 3 isMutipathRetry is false", FragmentationTask.this.f165rc.seqNum, new Object[0]);
                return true;
            }
            String str3 = "[fragmentation] task[" + FragmentationTask.this.fragment.index + "][isParallelRequestingNone] 1 isMutipathRetry is true";
            String str4 = FragmentationTask.this.f165rc.seqNum;
            Object[] objArr2 = new Object[4];
            objArr2[0] = "isMainCallbackNotNull";
            objArr2[1] = Boolean.valueOf(FragmentationTask.this.mainCallback != null);
            objArr2[2] = "isDone";
            objArr2[3] = Boolean.valueOf(FragmentationTask.this.mainCallback != null && FragmentationTask.this.mainCallback.isDone.get());
            ALog.m356e("anet.FragmentationTask", str3, str4, objArr2);
            return FragmentationTask.this.mainCallback == null || FragmentationTask.this.mainCallback.isDone.get() || FragmentationTask.this.mainCallback.isCancelled();
        }

        public final boolean isReceiveCompleted() {
            return FragmentationTask.this.receiveBytesCount == (FragmentationTask.this.fragment.rangeEnd - FragmentationTask.this.fragment.rangeStart) + 1;
        }
    }

    public final void setupMultipathTimer() {
        if (this.multipathTimer == null) {
            MultipathEnhanceTimer multipathEnhanceTimer = new MultipathEnhanceTimer();
            ALog.m356e("anet.FragmentationTask", "[fragmentation] task[" + this.fragment.index + "] setup a multi-path timer:" + multipathEnhanceTimer.hashCode(), this.f165rc.seqNum, new Object[0]);
            this.multipathTimer = multipathEnhanceTimer;
            ThreadPoolExecutorFactory.submitScheduledTask(multipathEnhanceTimer, 1000L, TimeUnit.MILLISECONDS);
        }
    }

    public class MultipathEnhanceTimer implements Runnable {
        public FragmentCallback callback;
        public Cancelable cancelable;
        public Session session;

        public MultipathEnhanceTimer() {
            this.session = null;
            this.cancelable = null;
            this.callback = null;
        }

        public void cancel() {
            ALog.m356e("anet.FragmentationTask", "[fragmentation] task[" + FragmentationTask.this.fragment.index + "] cancel multi-path timer", FragmentationTask.this.f165rc.seqNum, new Object[0]);
            Cancelable cancelable = this.cancelable;
            if (cancelable != null) {
                cancelable.cancel();
            }
            FragmentCallback fragmentCallback = this.callback;
            if (fragmentCallback != null) {
                fragmentCallback.setCancelled();
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            int i = FragmentationTask.this.fragment.index;
            ALog.m356e("anet.FragmentationTask", "[fragmentation] task[" + i + "] multi-path timer[" + hashCode() + "] running", FragmentationTask.this.f165rc.seqNum, new Object[0]);
            synchronized (FragmentationTask.this.f165rc) {
                try {
                    if (FragmentationTask.this.state != 1) {
                        ALog.m356e("anet.FragmentationTask", "[fragmentation] task[" + i + "] multi-path timer exit with state: " + FragmentationTask.this.state, FragmentationTask.this.f165rc.seqNum, new Object[0]);
                        return;
                    }
                    if (FragmentationTask.this.aggregator.isMultipathAvailable()) {
                        if (FragmentationTask.this.retryTimesCount >= 1) {
                            ALog.m356e("anet.FragmentationTask", "[fragmentation] task[" + i + "] multi-path timer exit with OVER retry limitation: " + FragmentationTask.this.retryTimesCount, FragmentationTask.this.f165rc.seqNum, new Object[0]);
                            return;
                        }
                        Session mulitpathSession = FragmentationTask.this.aggregator.getMulitpathSession();
                        if (mulitpathSession == null) {
                            Session httpSession = FragmentationTask.this.aggregator.getHttpSession();
                            if (httpSession != null) {
                                ALog.m356e("anet.FragmentationTask", "[fragmentation] task[" + i + "] multi-path timer trigger a new request with SHORT_LINK(mp)", FragmentationTask.this.f165rc.seqNum, new Object[0]);
                                httpSession.setForceCellular(true);
                                FragmentationTask.this.fragment.pathType = 1;
                                this.session = httpSession;
                                this.cancelable = FragmentationTask.this.downloading(httpSession, 2);
                            } else {
                                ALog.m356e("anet.FragmentationTask", "[fragmentation] task[" + i + "] multi-path timer exit with NULL multi-path session", FragmentationTask.this.f165rc.seqNum, new Object[0]);
                            }
                        } else {
                            ALog.m356e("anet.FragmentationTask", "[fragmentation] task[" + i + "] multi-path timer trigger a new request with LONG_LINK(mp)", FragmentationTask.this.f165rc.seqNum, new Object[0]);
                            FragmentationTask.this.fragment.pathType = 1;
                            this.session = mulitpathSession;
                            this.cancelable = FragmentationTask.this.downloading(mulitpathSession, 2);
                        }
                        return;
                    }
                    ALog.m356e("anet.FragmentationTask", "[fragmentation] task[" + i + "] multi-path timer exit with multi-path UNAVAILABLE", FragmentationTask.this.f165rc.seqNum, new Object[0]);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }
}
