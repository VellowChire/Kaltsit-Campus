package anetwork.channel.unified;

import android.text.TextUtils;
import anet.channel.AwcnConfig;
import anet.channel.GlobalAppRuntimeInfo;
import anet.channel.NoAvailStrategyException;
import anet.channel.NoSocketPermissionInBgException;
import anet.channel.RequestCb;
import anet.channel.Session;
import anet.channel.SessionCenter;
import anet.channel.SessionGetCallback;
import anet.channel.SessionParamStat;
import anet.channel.WifiForceCellException;
import anet.channel.appmonitor.AppMonitor;
import anet.channel.bytes.ByteArray;
import anet.channel.detect.WifiDetector;
import anet.channel.encode.EncodingHelper;
import anet.channel.entity.ConnInfo;
import anet.channel.entity.ProtocolType;
import anet.channel.entity.SessionType;
import anet.channel.flow.FlowStat;
import anet.channel.flow.NetworkAnalysis;
import anet.channel.fulltrace.AnalysisFactory;
import anet.channel.monitor.BandWidthSampler;
import anet.channel.request.Cancelable;
import anet.channel.request.Request;
import anet.channel.session.HttpSession;
import anet.channel.session.okhttp.OkHttpConnector;
import anet.channel.statist.ExceptionStatistic;
import anet.channel.statist.RequestStatistic;
import anet.channel.status.NetworkStatusHelper;
import anet.channel.strategy.dispatch.AmdcPriorityHelper;
import anet.channel.thread.ThreadPoolExecutorFactory;
import anet.channel.util.ALog;
import anet.channel.util.AppLifecycle;
import anet.channel.util.ErrorConstant;
import anet.channel.util.HttpHelper;
import anet.channel.util.HttpUrl;
import anet.channel.util.StringUtils;
import anetwork.channel.aidl.DefaultFinishEvent;
import anetwork.channel.cache.Cache;
import anetwork.channel.cache.CacheHelper;
import anetwork.channel.config.NetworkConfigCenter;
import anetwork.channel.cookie.CookieManager;
import anetwork.channel.entity.RequestConfig;
import anetwork.channel.interceptor.Callback;
import anetwork.channel.monitor.WifiFgDetector;
import com.alipay.sdk.p048m.p087u.C3774b;
import com.kwad.sdk.api.core.RequestParamsUtils;
import com.p1574uc.webview.base.cyclone.BSError;
import com.p1574uc.webview.base.cyclone.ZipError;
import com.taobao.android.dinamicx.view.richtext.node.TextNode;
import com.taobao.android.ultron.datamodel.imp.ProtocolConst;
import com.taobao.android.weex_framework.util.AtomString;
import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import mtopsdk.common.util.HttpHeaderConstant;
import mtopsdk.network.util.Constants;

/* JADX INFO: loaded from: classes.dex */
public class NetworkTask implements IUnifiedTask {
    public String bizReqId;
    public Cache cache;
    public Cache.Entry entry;
    public String f_refer;
    public volatile AtomicBoolean isDone;

    /* JADX INFO: renamed from: rc */
    public RequestContext f167rc;
    public ByteArrayOutputStream cacheBuffer = null;
    public volatile Cancelable cancelable = null;
    public volatile boolean isCanceled = false;
    public int contentLength = 0;
    public int dataChunkIndex = 0;
    public boolean isHeaderCallback = false;
    public boolean isDataChuckCallback = false;
    public boolean isForceOkHttpEnabled = false;
    public AtomicBoolean responseReturn = new AtomicBoolean(false);
    public volatile BodyTimeoutChecker bodyTimeoutChecker = null;
    public ResponseBuffer responseBuffer = null;

    public NetworkTask(RequestContext requestContext, Cache cache, Cache.Entry entry) {
        this.cache = null;
        this.entry = null;
        this.f_refer = "other";
        this.isDone = null;
        this.f167rc = requestContext;
        this.isDone = requestContext.isDone;
        this.cache = cache;
        this.entry = entry;
        this.f_refer = requestContext.config.getHeaders().get(HttpHeaderConstant.F_REFER);
        this.bizReqId = requestContext.config.bizReqId;
    }

    public boolean isResponseReturn() {
        return this.responseReturn.get();
    }

    @Override // anet.channel.request.Cancelable
    public void cancel() {
        this.isCanceled = true;
        if (this.cancelable != null) {
            this.cancelable.cancel();
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.isCanceled) {
            return;
        }
        ALog.m356e("anet.NetworkTask", "network-task run", this.f167rc.seqNum, " bizReqId", this.bizReqId);
        if (this.f167rc.config.getAwcnRequest().f126rs.retryTimes > 0 && this.f167rc.config.f160rs.retryTimes <= this.f167rc.config.f160rs.maxRetryTime) {
            Request.Builder builderNewBuilder = this.f167rc.config.getAwcnRequest().newBuilder();
            builderNewBuilder.addHeader("x-nw-retry", "true");
            this.f167rc.config.setAwcnRequest(builderNewBuilder.build());
        }
        RequestStatistic requestStatistic = this.f167rc.config.f160rs;
        requestStatistic.f_refer = this.f_refer;
        requestStatistic.bizReqId = this.bizReqId;
        if (!NetworkStatusHelper.isConnected()) {
            if (NetworkConfigCenter.isRequestDelayRetryForNoNetwork() && requestStatistic.statusCode != -200) {
                requestStatistic.statusCode = -200;
                ThreadPoolExecutorFactory.submitScheduledTask(new Runnable() { // from class: anetwork.channel.unified.NetworkTask.1
                    @Override // java.lang.Runnable
                    public void run() {
                        ThreadPoolExecutorFactory.submitPriorityTask(NetworkTask.this, ThreadPoolExecutorFactory.Priority.HIGH);
                    }
                }, 1000L, TimeUnit.MILLISECONDS);
                return;
            }
            this.isDone.set(true);
            this.f167rc.cancelTimeoutTask();
            requestStatistic.isDone.set(true);
            requestStatistic.statusCode = -200;
            requestStatistic.msg = ErrorConstant.getErrMsg(-200);
            requestStatistic.rspEnd = System.currentTimeMillis();
            AnalysisFactory.getV3Instance().log(requestStatistic.span, "netRspRecvEnd", null);
            if (this.f167rc.config.isQoSAsync()) {
                ALog.m356e("anet.NetworkTask", "[RemoteFeatureQoS][onFinish]1 code = -200", this.f167rc.seqNum, " bizReqId", this.bizReqId);
                QosTaskQueue.getInstance().pollQueuingTask(this.f167rc);
            }
            this.f167rc.callback.onFinish(new DefaultFinishEvent(-200, (String) null, this.f167rc.config.getAwcnRequest()));
            return;
        }
        if (NetworkConfigCenter.isBgRequestForbidden() && GlobalAppRuntimeInfo.isAppBackground() && AppLifecycle.lastEnterBackgroundTime > 0 && System.currentTimeMillis() - AppLifecycle.lastEnterBackgroundTime > NetworkConfigCenter.getBgForbidRequestThreshold() && !NetworkConfigCenter.isUrlInWhiteList(this.f167rc.config.getHttpUrl()) && !NetworkConfigCenter.isBizInWhiteList(this.f167rc.config.getAwcnRequest().getBizId()) && !this.f167rc.config.getAwcnRequest().isAllowRequestInBg()) {
            this.isDone.set(true);
            this.f167rc.cancelTimeoutTask();
            if (ALog.isPrintLog(2)) {
                RequestContext requestContext = this.f167rc;
                ALog.m357i("anet.NetworkTask", "request forbidden in background", requestContext.seqNum, "url", requestContext.config.getHttpUrl());
            }
            RequestContext requestContext2 = this.f167rc;
            requestContext2.config.commitStatic(requestContext2.callback, requestStatistic, -205, "rt");
            return;
        }
        if (ALog.isPrintLog(2)) {
            RequestContext requestContext3 = this.f167rc;
            ALog.m357i("anet.NetworkTask", "exec request", requestContext3.seqNum, "retryTimes", Integer.valueOf(requestContext3.config.currentRetryTimes));
        }
        try {
            if (AwcnConfig.isWifiUnavailableUseCellOptOpened()) {
                if (AwcnConfig.isWifiDetectOptOpened() || !this.f167rc.config.isDetectReq()) {
                    if (!AwcnConfig.isWifiDetectOptOpened() || this.f167rc.config.updateDetectReqType() != 1) {
                        if (AwcnConfig.isWifiDetectOptOpened() && this.f167rc.config.updateDetectReqType() == 2) {
                            this.f167rc.config.f160rs.isDetectReq = true;
                            executeRequest();
                            RequestContext requestContext4 = this.f167rc;
                            ALog.m356e("anet.NetworkTask", "[wifi fg detect opt] detect request start send! use TnetSpdySession! ", requestContext4.seqNum, "url", requestContext4.config.getHttpUrl(), "retryTimes", Integer.valueOf(this.f167rc.config.currentRetryTimes));
                            return;
                        }
                    }
                }
                HttpUrl httpUrl = this.f167rc.config.getHttpUrl();
                HttpSession httpSession = new HttpSession(GlobalAppRuntimeInfo.getContext(), new ConnInfo(StringUtils.concatString(httpUrl.scheme(), "://", httpUrl.host()), this.f167rc.seqNum, null));
                httpSession.setForceCellular(false);
                RequestConfig requestConfig = this.f167rc.config;
                requestConfig.f160rs.isDetectReq = true;
                sendRequest(httpSession, requestConfig.getAwcnRequest());
                RequestContext requestContext5 = this.f167rc;
                ALog.m356e("anet.NetworkTask", "[wifi fg detect opt] detect request start send! use HttpSession!", requestContext5.seqNum, "url", requestContext5.config.getHttpUrl(), "retryTimes", Integer.valueOf(this.f167rc.config.currentRetryTimes));
                return;
            }
            if (NetworkConfigCenter.isGetSessionAsyncEnable()) {
                executeRequest();
                return;
            }
            Session sessionTryGetSession = tryGetSession();
            if (sessionTryGetSession == null) {
                RequestContext requestContext6 = this.f167rc;
                ALog.m356e("anet.NetworkTask", "session null,not send request!", requestContext6.seqNum, " bizReqId", this.bizReqId, "url", requestContext6.config.getHttpUrl(), "retryTimes", Integer.valueOf(this.f167rc.config.currentRetryTimes));
            } else {
                sendRequest(sessionTryGetSession, this.f167rc.config.getAwcnRequest());
            }
        } catch (NoSocketPermissionInBgException unused) {
            RequestContext requestContext7 = this.f167rc;
            ALog.m356e("anet.NetworkTask", "[bg_socket_opt] send request failed! no socket read and write permissions in the background！", requestContext7.seqNum, "url", requestContext7.config.getHttpUrl(), "retryTimes", Integer.valueOf(this.f167rc.config.currentRetryTimes));
            RequestContext requestContext8 = this.f167rc;
            requestContext8.config.commitStatic(requestContext8.callback, requestStatistic, ZipError.MZ_ZIP_COMPRESSION_FAILED, "bg_socket");
        } catch (WifiForceCellException unused2) {
            RequestContext requestContext9 = this.f167rc;
            ALog.m356e("anet.NetworkTask", "[force cellular] send request failed! set params fail！url not in white list!", requestContext9.seqNum, "url", requestContext9.config.getHttpUrl(), "retryTimes", Integer.valueOf(this.f167rc.config.currentRetryTimes));
            RequestContext requestContext10 = this.f167rc;
            requestContext10.config.commitStatic(requestContext10.callback, requestStatistic, BSError.BSDIFF_OOM, "force_cellular");
        } catch (Exception e) {
            RequestContext requestContext11 = this.f167rc;
            ALog.m355e("anet.NetworkTask", "[bg_socket_opt] send request failed.", requestContext11.seqNum, e, " bizReqId", this.bizReqId, "retryTimes", Integer.valueOf(requestContext11.config.currentRetryTimes));
        }
    }

    private Session tryGetSession() {
        final SessionCenter sessionCenter = RequestConfig.getSessionCenter(this.f167rc.config);
        final HttpUrl httpUrl = this.f167rc.config.getHttpUrl();
        boolean z = false;
        httpUrl.isNoStrategy = false;
        final boolean zContainsNonDefaultPort = httpUrl.containsNonDefaultPort();
        final RequestStatistic requestStatistic = this.f167rc.config.f160rs;
        if (AwcnConfig.isAllowRetryUseLongLinkEnable() && AwcnConfig.isHostInAllowRetryUseLongLinkWhiteList(this.f167rc.config.getHost()) && this.f167rc.config.currentRetryTimes != 0) {
            z = true;
        }
        this.f167rc.config.f160rs.isAllowLongRetry = z;
        RequestContext requestContext = this.f167rc;
        final SessionParamStat sessionParamStat = new SessionParamStat(requestContext.seqNum, z, requestStatistic.retryType, requestContext.config.isForceCellRequestEnable());
        if (sessionParamStat.forceCellType == 2) {
            throw new WifiForceCellException("force cell not url white list!");
        }
        Session throwsException = null;
        if (this.f167rc.config.requestType == 1 && NetworkConfigCenter.isSpdyEnabled() && (((z && sessionParamStat.retryType != SessionParamStat.UseRetryType.SHORT_LINK) || this.f167rc.config.currentRetryTimes == 0) && !zContainsNonDefaultPort)) {
            final HttpUrl httpUrlCheckCName = MultiPathTask.checkCName(httpUrl, this.f167rc);
            long jCurrentTimeMillis = System.currentTimeMillis();
            try {
                throwsException = sessionCenter.getThrowsException(httpUrlCheckCName, SessionType.LONG_LINK, 0L, sessionParamStat);
                if (throwsException != null) {
                    requestStatistic.isPreSession = true;
                }
                requestStatistic.sessionSyncTime = System.currentTimeMillis() - jCurrentTimeMillis;
            } catch (NoAvailStrategyException unused) {
                Session session = throwsException;
                requestStatistic.sessionSyncTime = System.currentTimeMillis() - jCurrentTimeMillis;
                requestStatistic.isNoStrategyTryHttpSession = true;
                return tryGetHttpSession(true, session, sessionCenter, httpUrl, zContainsNonDefaultPort, sessionParamStat);
            } catch (NoSocketPermissionInBgException unused2) {
                requestStatistic.sessionSyncTime = System.currentTimeMillis() - jCurrentTimeMillis;
                throw new NoSocketPermissionInBgException("no socket permissions in background");
            } catch (Exception unused3) {
                requestStatistic.sessionSyncTime = System.currentTimeMillis() - jCurrentTimeMillis;
            }
            if (throwsException == null) {
                final long jCurrentTimeMillis2 = System.currentTimeMillis();
                ThreadPoolExecutorFactory.submitPriorityTask(new Runnable() { // from class: anetwork.channel.unified.NetworkTask.2
                    @Override // java.lang.Runnable
                    public void run() {
                        long jCurrentTimeMillis3 = System.currentTimeMillis();
                        requestStatistic.sessionThreadWaitTime = jCurrentTimeMillis3 - jCurrentTimeMillis2;
                        Session session2 = sessionCenter.get(httpUrlCheckCName, SessionType.LONG_LINK, ProtocolType.ALL, NetworkConfigCenter.getSessionConnectWaitTime(), sessionParamStat);
                        if (session2 != null && session2.getConnType() != null && (session2.getConnType().is1RttHTTP3() || session2.getConnType().isH2S() || session2.getConnType().isH2())) {
                            requestStatistic.waitConnectStat = 1;
                        }
                        requestStatistic.connWaitTime = System.currentTimeMillis() - jCurrentTimeMillis3;
                        requestStatistic.spdyRequestSend = session2 != null;
                        Session sessionTryGetHttpSession = NetworkTask.this.tryGetHttpSession(httpUrlCheckCName.isNoStrategy, session2, sessionCenter, httpUrl, zContainsNonDefaultPort, sessionParamStat);
                        NetworkTask networkTask = NetworkTask.this;
                        networkTask.sendRequest(sessionTryGetHttpSession, networkTask.f167rc.config.getAwcnRequest());
                    }
                }, ThreadPoolExecutorFactory.Priority.NORMAL);
                return null;
            }
            ALog.m357i("anet.NetworkTask", "tryGetSession", this.f167rc.seqNum, "Session", throwsException);
            requestStatistic.spdyRequestSend = true;
            return throwsException;
        }
        requestStatistic.isPreSession = true;
        return tryGetHttpSession(false, null, sessionCenter, httpUrl, zContainsNonDefaultPort, sessionParamStat);
    }

    public final void executeRequest() {
        final SessionCenter sessionCenter = RequestConfig.getSessionCenter(this.f167rc.config);
        final HttpUrl httpUrl = this.f167rc.config.getHttpUrl();
        final boolean zContainsNonDefaultPort = httpUrl.containsNonDefaultPort();
        RequestConfig requestConfig = this.f167rc.config;
        final RequestStatistic requestStatistic = requestConfig.f160rs;
        final Request awcnRequest = requestConfig.getAwcnRequest();
        boolean z = AwcnConfig.isAllowRetryUseLongLinkEnable() && AwcnConfig.isHostInAllowRetryUseLongLinkWhiteList(this.f167rc.config.getHost()) && this.f167rc.config.currentRetryTimes != 0;
        this.f167rc.config.f160rs.isAllowLongRetry = z;
        RequestContext requestContext = this.f167rc;
        final SessionParamStat sessionParamStat = new SessionParamStat(requestContext.seqNum, z, requestStatistic.retryType, requestContext.config.isForceCellRequestEnable());
        if (sessionParamStat.forceCellType == 2) {
            throw new WifiForceCellException("force cell not url white list!");
        }
        sessionParamStat.sessionFlag = ((AwcnConfig.isWifiDetectOptOpened() && this.f167rc.config.updateDetectReqType() == 2) ? SessionParamStat.UseConnectType.DEF_NIC : SessionParamStat.UseConnectType.DEFAULT).ordinal();
        if (this.f167rc.config.requestType == 1 && NetworkConfigCenter.isSpdyEnabled() && (((z && requestStatistic.retryType != 0) || this.f167rc.config.currentRetryTimes == 0) && !zContainsNonDefaultPort)) {
            final HttpUrl httpUrlCheckCName = MultiPathTask.checkCName(httpUrl, this.f167rc);
            httpUrlCheckCName.isNoStrategy = false;
            final long jCurrentTimeMillis = System.currentTimeMillis();
            sessionCenter.asyncGet(httpUrlCheckCName, SessionType.LONG_LINK, C3774b.f5560a, new SessionGetCallback() { // from class: anetwork.channel.unified.NetworkTask.3
                @Override // anet.channel.SessionGetCallback
                public void onSessionGetSuccess(Session session) {
                    String str = NetworkTask.this.f167rc.seqNum;
                    Object[] objArr = new Object[4];
                    boolean z2 = false;
                    objArr[0] = "Session";
                    objArr[1] = session;
                    objArr[2] = "isWifiDetectReq";
                    SessionParamStat sessionParamStat2 = sessionParamStat;
                    if (sessionParamStat2 != null && sessionParamStat2.sessionFlag == SessionParamStat.UseConnectType.DEF_NIC.ordinal()) {
                        z2 = true;
                    }
                    objArr[3] = Boolean.valueOf(z2);
                    ALog.m356e("anet.NetworkTask", "[wifi fg detect opt] onSessionGetSuccess", str, objArr);
                    requestStatistic.connWaitTime = System.currentTimeMillis() - jCurrentTimeMillis;
                    requestStatistic.spdyRequestSend = true;
                    NetworkTask.this.sendRequest(session, awcnRequest);
                }

                @Override // anet.channel.SessionGetCallback
                public void onSessionGetFail() {
                    String str = NetworkTask.this.f167rc.seqNum;
                    Object[] objArr = new Object[6];
                    boolean z2 = false;
                    objArr[0] = "url";
                    objArr[1] = requestStatistic.url;
                    objArr[2] = " bizReqId";
                    objArr[3] = NetworkTask.this.bizReqId;
                    objArr[4] = "isWifiDetectReq";
                    SessionParamStat sessionParamStat2 = sessionParamStat;
                    if (sessionParamStat2 != null && sessionParamStat2.sessionFlag == SessionParamStat.UseConnectType.DEF_NIC.ordinal()) {
                        z2 = true;
                    }
                    objArr[5] = Boolean.valueOf(z2);
                    ALog.m356e("anet.NetworkTask", "[wifi fg detect opt] onSessionGetFail", str, objArr);
                    requestStatistic.connWaitTime = System.currentTimeMillis() - jCurrentTimeMillis;
                    NetworkTask networkTask = NetworkTask.this;
                    networkTask.sendRequest(networkTask.tryGetHttpSession(httpUrlCheckCName.isNoStrategy, null, sessionCenter, httpUrl, zContainsNonDefaultPort, sessionParamStat), awcnRequest);
                }
            }, sessionParamStat);
            return;
        }
        sendRequest(tryGetHttpSession(false, null, sessionCenter, httpUrl, zContainsNonDefaultPort, sessionParamStat), awcnRequest);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x005a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Session tryGetHttpSession(boolean z, Session session, SessionCenter sessionCenter, HttpUrl httpUrl, boolean z2, SessionParamStat sessionParamStat) {
        boolean z3;
        Session httpSession;
        long jCurrentTimeMillis = System.currentTimeMillis();
        RequestStatistic requestStatistic = this.f167rc.config.f160rs;
        if (AwcnConfig.isShortLinkConnectEnable()) {
            String str = this.f167rc.seqNum;
            Object[] objArr = new Object[6];
            objArr[0] = "old isNoStrategy";
            objArr[1] = Boolean.valueOf(z);
            objArr[2] = "new stat isNoStrategy";
            objArr[3] = Integer.valueOf(sessionParamStat == null ? -1 : sessionParamStat.isNoStrategy ? 1 : 0);
            objArr[4] = "host";
            objArr[5] = requestStatistic != null ? requestStatistic.host : "";
            ALog.m356e("anet.NetworkTask", "tryGetHttpSession! ", str, objArr);
            z3 = sessionParamStat == null ? z : sessionParamStat.isNoStrategy;
        }
        if (session != null || !this.f167rc.config.isHttpSessionEnable() || z2 || NetworkStatusHelper.isProxy()) {
            httpSession = session;
        } else if (!z3) {
            httpSession = sessionCenter.get(httpUrl, SessionType.SHORT_LINK, ProtocolType.ALL, NetworkConfigCenter.getHttpSessionConnectWaitTime(), sessionParamStat);
        } else {
            Session sessionBySessionPool = sessionCenter.getSessionBySessionPool(httpUrl, SessionType.SHORT_LINK, sessionParamStat);
            ALog.m356e("anet.NetworkTask", "no strategy, try get short session in sessionPool! session=" + sessionBySessionPool, this.f167rc.seqNum, "final isNoStrategy", Boolean.valueOf(z3));
            httpSession = sessionBySessionPool;
        }
        if (httpSession == null) {
            ALog.m357i("anet.NetworkTask", "create HttpSession with local DNS", this.f167rc.seqNum, new Object[0]);
            httpSession = new HttpSession(GlobalAppRuntimeInfo.getContext(), new ConnInfo(StringUtils.concatString(httpUrl.scheme(), "://", httpUrl.host()), this.f167rc.seqNum, null));
        }
        if ((httpSession instanceof HttpSession) && (this.isForceOkHttpEnabled || OkHttpConnector.isOkHttpEnable(httpUrl))) {
            ((HttpSession) httpSession).setUseOkhttp(true);
        }
        if (WifiDetector.isForceCell(this.f167rc.config.getHost(), this.f167rc.seqNum)) {
            httpSession.setForceCellular(true);
            ALog.m356e("anet.NetworkTask", "[wifi fg detect opt] http session set force cell!", this.f167rc.seqNum, new Object[0]);
        }
        if (requestStatistic.spdyRequestSend) {
            requestStatistic.degraded = 1;
        }
        ALog.m357i("anet.NetworkTask", "tryGetHttpSession", this.f167rc.seqNum, "Session", httpSession);
        requestStatistic.waitConnectStat = 1;
        requestStatistic.httpSessionTime = System.currentTimeMillis() - jCurrentTimeMillis;
        return httpSession;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x00b1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private Request preProcessRequest(Request request) {
        Request.Builder builderNewBuilder;
        String str;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (!this.f167rc.config.isRequestCookieEnabled() || AwcnConfig.isAllowNoCookieList(this.f167rc.config.getUrlString())) {
            builderNewBuilder = null;
        } else {
            String cookie = CookieManager.getCookie(this.f167rc.config.getUrlString());
            this.f167rc.config.f160rs.cookieLen = cookie == null ? 0L : cookie.length();
            if (!TextUtils.isEmpty(cookie)) {
                builderNewBuilder = request.newBuilder();
                String str2 = request.getHeaders().get("Cookie");
                this.f167rc.config.f160rs.customCookieLen = str2 == null ? 0L : str2.length();
                if (TextUtils.isEmpty(str2)) {
                    str = "Cookie";
                } else {
                    String urlString = this.f167rc.config.getUrlString();
                    RequestStatistic requestStatistic = this.f167rc.config.f160rs;
                    str = "Cookie";
                    CookieManager.commitStat("custom_cookie", urlString, str2, cookie, requestStatistic.customCookieLen, requestStatistic.cookieLen);
                    cookie = StringUtils.concatString(str2, "; ", cookie);
                }
                if (AwcnConfig.isHostInCookiePrintLogWhiteList(request.getHost())) {
                    RequestContext requestContext = this.f167rc;
                    CookieManager.printLog("NetworkTask", requestContext.seqNum, cookie, requestContext.config.getUrlString());
                }
                builderNewBuilder.addHeader(str, cookie);
            }
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        this.f167rc.config.f160rs.cookieTime = jCurrentTimeMillis2 - jCurrentTimeMillis;
        if (this.entry != null) {
            if (builderNewBuilder == null) {
                builderNewBuilder = request.newBuilder();
            }
            String str3 = this.entry.etag;
            if (str3 != null) {
                builderNewBuilder.addHeader("If-None-Match", str3);
            }
            long j = this.entry.lastModified;
            if (j > 0) {
                builderNewBuilder.addHeader("If-Modified-Since", CacheHelper.toGMTDate(j));
            }
        }
        if (this.f167rc.config.currentRetryTimes == 0 && ("weex".equalsIgnoreCase(this.f_refer) || NetworkConfigCenter.isAllowFastDegrade(this.f167rc.config.getHttpUrl()))) {
            if (builderNewBuilder == null) {
                builderNewBuilder = request.newBuilder();
            }
            builderNewBuilder.setReadTimeout(3000);
            RequestContext requestContext2 = this.f167rc;
            requestContext2.config.f160rs.isFastDegrade = true;
            ALog.m356e("anet.NetworkTask", "set read time out 3s.", requestContext2.seqNum, " bizReqId", this.bizReqId);
        }
        if (NetworkConfigCenter.isFalcoIdEnable() && ((NetworkConfigCenter.isFalcoIdWhiteList(request.getHost()) || "picture".equalsIgnoreCase(this.f_refer)) && !request.getHeaders().containsKey(HttpHeaderConstant.CLIENT_FALCO_ID))) {
            String str4 = request.getHeaders().get(RequestParamsUtils.USER_AGENT_KEY);
            String str5 = this.f167rc.config.f160rs.falcoId;
            if (!TextUtils.isEmpty(str5)) {
                if (builderNewBuilder == null) {
                    builderNewBuilder = request.newBuilder();
                }
                if (!TextUtils.isEmpty(str4)) {
                    builderNewBuilder.addHeader(RequestParamsUtils.USER_AGENT_KEY, StringUtils.concatString(str4, TextNode.PADDING_TEXT, str5));
                } else {
                    builderNewBuilder.addHeader(RequestParamsUtils.USER_AGENT_KEY, str5);
                }
            }
        }
        long jCurrentTimeMillis3 = System.currentTimeMillis();
        this.f167rc.config.f160rs.otherProcessTime = jCurrentTimeMillis3 - jCurrentTimeMillis2;
        if (EncodingHelper.isZstdValid() && AwcnConfig.isDecompressOpend()) {
            if (builderNewBuilder == null) {
                builderNewBuilder = request.newBuilder();
            }
            if (TextUtils.isEmpty(request.getHeaders().get("Accept-Encoding")) || AwcnConfig.isHostInAcceptEncodeWhiteList(request.getHost())) {
                this.f167rc.config.dueToAcceptEncode(builderNewBuilder);
            }
        }
        this.f167rc.config.f160rs.acceptEncodeTime = System.currentTimeMillis() - jCurrentTimeMillis3;
        if (AwcnConfig.isUplinkEncodeOpened() && this.f167rc.config.isRequestUplinkEncodeEnable(1) && AwcnConfig.isHostInUplinkEncodeHostWhiteList(request.getHttpUrl().host())) {
            if (builderNewBuilder == null) {
                builderNewBuilder = request.newBuilder();
            }
            request.requestBodyCompress(builderNewBuilder, AwcnConfig.getUplinkEncodeByUrlWhiteList(request.getHttpUrl().host() + request.getHttpUrl().path()), this.f167rc.config.f160rs);
        }
        long jCurrentTimeMillis4 = System.currentTimeMillis();
        if (AwcnConfig.isAmdcPriorityUpdateEnable() && AmdcPriorityHelper.isPriorityHost(this.f167rc.seqNum, GlobalAppRuntimeInfo.getUserId(), request.getHttpUrl().host())) {
            if (builderNewBuilder == null) {
                builderNewBuilder = request.newBuilder();
            }
            this.f167rc.config.dueToRequestPriority(builderNewBuilder);
        }
        this.f167rc.config.f160rs.reqPriorityTime = System.currentTimeMillis() - jCurrentTimeMillis4;
        if (builderNewBuilder == null) {
            return request;
        }
        Request requestBuild = builderNewBuilder.build();
        if (requestBuild != null && request != null) {
            requestBuild.isGold = request.isGold;
            requestBuild.recvRateBpsLimit = request.recvRateBpsLimit;
        }
        return requestBuild;
    }

    public final void sendRequest(final Session session, Request request) {
        if (session == null || this.isCanceled) {
            return;
        }
        final RequestStatistic requestStatistic = this.f167rc.config.f160rs;
        long jCurrentTimeMillis = System.currentTimeMillis();
        final Request requestPreProcessRequest = preProcessRequest(request);
        requestStatistic.reqStart = System.currentTimeMillis();
        requestStatistic.reqPreProcessTime = requestStatistic.reqStart - jCurrentTimeMillis;
        AnalysisFactory.getV3Instance().log(requestStatistic.span, "netReqProcessStart", "bizReqId=" + this.bizReqId);
        boolean forceCellular = session.getForceCellular();
        requestStatistic.isSetForceCell = forceCellular;
        if (forceCellular) {
            requestStatistic.setConnType(session.getConnType());
        }
        requestStatistic.isSupportStreaming = AwcnConfig.isSupportStreamingParserList(requestPreProcessRequest.getUrlString());
        this.cancelable = session.request(requestPreProcessRequest, new RequestCb() { // from class: anetwork.channel.unified.NetworkTask.4
            /* JADX WARN: Removed duplicated region for block: B:25:0x007e  */
            @Override // anet.channel.RequestCb
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public void onResponseCode(int i, Map<String, List<String>> map) {
                String singleHeaderFieldByKey;
                if (NetworkTask.this.isDone.get()) {
                    return;
                }
                if (AwcnConfig.isVpnOptOpened()) {
                    if ((NetworkTask.this.f167rc.multiPathTask != null && NetworkTask.this.f167rc.multiPathTask.isResponseReturn()) || (NetworkTask.this.f167rc.vpnFastDegradeTask != null && NetworkTask.this.f167rc.vpnFastDegradeTask.isResponseReturn())) {
                        ALog.m356e("anet.NetworkTask", "[ap] onResponseCode, other task already return, end network task!", requestPreProcessRequest.getSeq(), " bizReqId", NetworkTask.this.bizReqId);
                        return;
                    }
                    if (i != 431) {
                        RequestStatistic requestStatistic2 = requestStatistic;
                        long j = requestStatistic2.customCookieLen;
                        if (j == 0 || requestStatistic2.cookieLen != j) {
                            ALog.m356e("anet.NetworkTask", "[ap] onResponseCode, network task already return! cancel other task", requestPreProcessRequest.getSeq(), " bizReqId", NetworkTask.this.bizReqId);
                        } else {
                            ALog.m356e("anet.NetworkTask", "[ap] onResponseCode, network task already return! cancel other task", requestPreProcessRequest.getSeq(), " bizReqId", NetworkTask.this.bizReqId, ProtocolConst.VAL_POSITION_HEADER, requestPreProcessRequest.getHeaders());
                        }
                        NetworkTask.this.f167rc.cancelMultiPathTask();
                        NetworkTask.this.f167rc.cancelVpnFastDegradeTask();
                    }
                } else if (NetworkTask.this.f167rc.multiPathTask != null && NetworkTask.this.f167rc.multiPathTask.isResponseReturn()) {
                    return;
                } else {
                    NetworkTask.this.f167rc.cancelMultiPathTask();
                }
                if (ALog.isPrintLog(2)) {
                    ALog.m357i("anet.NetworkTask", "onResponseCode", requestPreProcessRequest.getSeq(), "code", Integer.valueOf(i), " bizReqId", NetworkTask.this.bizReqId);
                    ALog.m357i("anet.NetworkTask", "onResponseCode", requestPreProcessRequest.getSeq(), "headers", map, " bizReqId", NetworkTask.this.bizReqId);
                }
                ALog.m356e("anet.NetworkTask", "[ap] network-task onResponseCode", requestPreProcessRequest.getSeq(), "code", Integer.valueOf(i), " bizReqId", NetworkTask.this.bizReqId, "isSupportStreaming", Boolean.valueOf(requestStatistic.isSupportStreaming));
                RequestStatistic requestStatistic3 = requestStatistic;
                if (requestStatistic3.requestBodyCompressRet == 1) {
                    map.put("x-uplink-encode", Arrays.asList(requestStatistic3.requestBodyCompressType));
                }
                if (HttpHelper.checkRedirect(requestPreProcessRequest, i) && (singleHeaderFieldByKey = HttpHelper.getSingleHeaderFieldByKey(map, "Location")) != null) {
                    HttpUrl httpUrl = HttpUrl.parse(singleHeaderFieldByKey);
                    if (httpUrl != null) {
                        if (NetworkTask.this.isDone.compareAndSet(false, true)) {
                            httpUrl.lockScheme();
                            NetworkTask.this.f167rc.config.redirectToUrl(httpUrl);
                            NetworkTask.this.f167rc.isDone = new AtomicBoolean();
                            RequestContext requestContext = NetworkTask.this.f167rc;
                            requestContext.runningTask = new NetworkTask(requestContext, null, null);
                            requestStatistic.recordRedirect(i, httpUrl.simpleUrlString());
                            requestStatistic.locationUrl = singleHeaderFieldByKey;
                            ThreadPoolExecutorFactory.submitPriorityTask(NetworkTask.this.f167rc.runningTask, ThreadPoolExecutorFactory.Priority.HIGH);
                            return;
                        }
                        return;
                    }
                    ALog.m356e("anet.NetworkTask", "redirect url is invalid!", requestPreProcessRequest.getSeq(), "redirect url", singleHeaderFieldByKey, " bizReqId", NetworkTask.this.bizReqId);
                }
                try {
                    NetworkTask.this.f167rc.cancelTimeoutTask();
                    NetworkTask.this.responseReturn.set(true);
                    CookieManager.setCookie(NetworkTask.this.f167rc.config.getHost(), NetworkTask.this.f167rc.config.getUrlString(), map);
                    NetworkTask.this.contentLength = HttpHelper.parseContentLength(map);
                    String urlString = NetworkTask.this.f167rc.config.getUrlString();
                    NetworkTask networkTask = NetworkTask.this;
                    Cache.Entry entry = networkTask.entry;
                    if (entry != null && i == 304) {
                        entry.responseHeaders.putAll(map);
                        Cache.Entry cacheHeaders = CacheHelper.parseCacheHeaders(map);
                        if (cacheHeaders != null) {
                            long j2 = cacheHeaders.ttl;
                            Cache.Entry entry2 = NetworkTask.this.entry;
                            if (j2 > entry2.ttl) {
                                entry2.ttl = j2;
                            }
                        }
                        requestStatistic.protocolType = "cache";
                        Map<String, List<String>> map2 = NetworkTask.this.entry.responseHeaders;
                        if (map2 != null) {
                            map2.put("x-protocol", Arrays.asList(requestStatistic.protocolType));
                        }
                        NetworkTask networkTask2 = NetworkTask.this;
                        networkTask2.f167rc.callback.onResponseCode(200, networkTask2.entry.responseHeaders);
                        NetworkTask networkTask3 = NetworkTask.this;
                        Callback callback = networkTask3.f167rc.callback;
                        byte[] bArr = networkTask3.entry.data;
                        callback.onDataReceiveSize(1, bArr.length, ByteArray.wrap(bArr));
                        long jCurrentTimeMillis2 = System.currentTimeMillis();
                        NetworkTask networkTask4 = NetworkTask.this;
                        networkTask4.cache.put(urlString, networkTask4.entry);
                        ALog.m357i("anet.NetworkTask", "update cache", NetworkTask.this.f167rc.seqNum, "cost", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis2), "key", urlString);
                        return;
                    }
                    if (networkTask.cache != null) {
                        if ("no-store".equals(HttpHelper.getSingleHeaderFieldByKey(map, "Cache-Control"))) {
                            NetworkTask.this.cache.remove(urlString);
                        } else {
                            NetworkTask networkTask5 = NetworkTask.this;
                            Cache.Entry cacheHeaders2 = CacheHelper.parseCacheHeaders(map);
                            networkTask5.entry = cacheHeaders2;
                            if (cacheHeaders2 != null) {
                                HttpHelper.removeHeaderFiledByKey(map, "Cache-Control");
                                map.put("Cache-Control", Arrays.asList("no-store"));
                                NetworkTask networkTask6 = NetworkTask.this;
                                int i2 = NetworkTask.this.contentLength;
                                if (i2 == 0) {
                                    i2 = 5120;
                                }
                                networkTask6.cacheBuffer = new ByteArrayOutputStream(i2);
                            }
                        }
                    }
                    map.put("x-protocol", Arrays.asList(requestStatistic.protocolType));
                    boolean zEqualsIgnoreCase = "open".equalsIgnoreCase(HttpHelper.getSingleHeaderFieldByKey(map, "streaming-parser"));
                    if (!requestStatistic.isSupportStreaming && !NetworkTask.this.f167rc.config.isStreamParseEnable() && !zEqualsIgnoreCase && NetworkConfigCenter.isResponseBufferEnable()) {
                        NetworkTask networkTask7 = NetworkTask.this;
                        if (networkTask7.contentLength <= 131072) {
                            networkTask7.responseBuffer = new ResponseBuffer(i, map);
                            if (NetworkConfigCenter.isBodyTimeoutCheckerABEnable()) {
                                NetworkTask networkTask8 = NetworkTask.this;
                                if (networkTask8.isHeaderCallback) {
                                    return;
                                }
                                networkTask8.bodyTimeoutChecker = new BodyTimeoutChecker();
                                NetworkTask.this.bodyTimeoutChecker.start();
                                return;
                            }
                            return;
                        }
                    }
                    NetworkTask.this.f167rc.callback.onResponseCode(i, map);
                    NetworkTask.this.isHeaderCallback = true;
                } catch (Exception e) {
                    NetworkTask networkTask9 = NetworkTask.this;
                    ALog.m358w("anet.NetworkTask", "[onResponseCode] error.", networkTask9.f167rc.seqNum, e, " bizReqId", networkTask9.bizReqId);
                }
            }

            @Override // anet.channel.RequestCb
            public void onDataReceive(ByteArray byteArray, boolean z) {
                if ((NetworkTask.this.f167rc.multiPathTask != null && NetworkTask.this.f167rc.multiPathTask.isResponseReturn()) || (NetworkTask.this.f167rc.vpnFastDegradeTask != null && NetworkTask.this.f167rc.vpnFastDegradeTask.isResponseReturn())) {
                    ALog.m356e("anet.NetworkTask", "[ap] onDataReceive, other task already return!", requestPreProcessRequest.getSeq(), " bizReqId", NetworkTask.this.bizReqId);
                    return;
                }
                if (NetworkTask.this.isDone.get()) {
                    return;
                }
                if (NetworkTask.this.bodyTimeoutChecker != null) {
                    NetworkTask.this.bodyTimeoutChecker.reSchedule();
                }
                if (NetworkTask.this.dataChunkIndex == 0) {
                    requestStatistic.firstChunkTime = System.currentTimeMillis();
                    NetworkTask networkTask = NetworkTask.this;
                    ALog.m356e("anet.NetworkTask", "[onDataReceive] receive first data chunk!", networkTask.f167rc.seqNum, " bizReqId", networkTask.bizReqId);
                }
                if (z) {
                    NetworkTask networkTask2 = NetworkTask.this;
                    ALog.m357i("anet.NetworkTask", "[onDataReceive] receive last data chunk!", networkTask2.f167rc.seqNum, " bizReqId", networkTask2.bizReqId);
                }
                NetworkTask networkTask3 = NetworkTask.this;
                networkTask3.dataChunkIndex++;
                try {
                    if (networkTask3.responseBuffer != null) {
                        if (byteArray.getDataLength() != 0) {
                            NetworkTask.this.responseBuffer.bodyBufferList.add(byteArray);
                        }
                        if (requestStatistic.recDataSize > 131072 || z) {
                            NetworkTask networkTask4 = NetworkTask.this;
                            networkTask4.dataChunkIndex = networkTask4.responseBuffer.callback(networkTask4.f167rc.callback, networkTask4.contentLength);
                            NetworkTask networkTask5 = NetworkTask.this;
                            networkTask5.isHeaderCallback = true;
                            networkTask5.isDataChuckCallback = networkTask5.dataChunkIndex > 1;
                            networkTask5.responseBuffer = null;
                        }
                    } else {
                        if (byteArray.getDataLength() != 0) {
                            NetworkTask networkTask6 = NetworkTask.this;
                            networkTask6.f167rc.callback.onDataReceiveSize(networkTask6.dataChunkIndex, networkTask6.contentLength, byteArray);
                        }
                        NetworkTask.this.isDataChuckCallback = true;
                    }
                    if (NetworkTask.this.cacheBuffer != null) {
                        if (byteArray.getDataLength() != 0) {
                            NetworkTask.this.cacheBuffer.write(byteArray.getBuffer(), 0, byteArray.getDataLength());
                        }
                        if (z) {
                            String urlString = NetworkTask.this.f167rc.config.getUrlString();
                            NetworkTask networkTask7 = NetworkTask.this;
                            networkTask7.entry.data = networkTask7.cacheBuffer.toByteArray();
                            long jCurrentTimeMillis2 = System.currentTimeMillis();
                            NetworkTask networkTask8 = NetworkTask.this;
                            networkTask8.cache.put(urlString, networkTask8.entry);
                            ALog.m357i("anet.NetworkTask", "write cache", NetworkTask.this.f167rc.seqNum, "cost", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis2), "size", Integer.valueOf(NetworkTask.this.entry.data.length), "key", urlString, " bizReqId", NetworkTask.this.bizReqId);
                        }
                    }
                    if (z) {
                        RequestStatistic requestStatistic2 = requestStatistic;
                        requestStatistic2.setNetworkChangeRequest(requestStatistic2.fisrtStart, System.currentTimeMillis(), GlobalAppRuntimeInfo.NetworkChangeRequestStatus.YES_SUCCESS);
                    }
                } catch (Exception e) {
                    NetworkTask networkTask9 = NetworkTask.this;
                    ALog.m358w("anet.NetworkTask", "[onDataReceive] error.", networkTask9.f167rc.seqNum, e, " bizReqId", networkTask9.bizReqId);
                }
            }

            @Override // anet.channel.RequestCb
            public void onFinish(int i, String str, RequestStatistic requestStatistic2) {
                String errMsg;
                DefaultFinishEvent defaultFinishEvent;
                String strValueOf;
                int i2 = i;
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                NetworkTask networkTask = NetworkTask.this;
                ALog.m356e("anet.NetworkTask", "[ap] network-task [onFinish] code" + i2, networkTask.f167rc.seqNum, " bizReqId", networkTask.bizReqId);
                if ((NetworkTask.this.f167rc.multiPathTask != null && NetworkTask.this.f167rc.multiPathTask.isResponseReturn()) || (NetworkTask.this.f167rc.vpnFastDegradeTask != null && NetworkTask.this.f167rc.vpnFastDegradeTask.isResponseReturn())) {
                    ALog.m356e("anet.NetworkTask", "[ap] onDataReceive, other task already return!", requestPreProcessRequest.getSeq(), " bizReqId", NetworkTask.this.bizReqId);
                    return;
                }
                if (NetworkTask.this.f167rc.config.isQoSAsync()) {
                    NetworkTask networkTask2 = NetworkTask.this;
                    ALog.m356e("anet.NetworkTask", "[RemoteFeatureQoS][onFinish] code" + i2, networkTask2.f167rc.seqNum, " bizReqId", networkTask2.bizReqId);
                    QosTaskQueue.getInstance().pollQueuingTask(NetworkTask.this.f167rc);
                }
                if (NetworkTask.this.isDone.getAndSet(true)) {
                    return;
                }
                if (NetworkTask.this.bodyTimeoutChecker != null) {
                    NetworkTask.this.bodyTimeoutChecker.stop();
                }
                if (ALog.isPrintLog(2)) {
                    ALog.m357i("anet.NetworkTask", "[onFinish]", NetworkTask.this.f167rc.seqNum, "code", Integer.valueOf(i), "msg", str, " bizReqId", NetworkTask.this.bizReqId);
                }
                try {
                    Session session2 = session;
                    requestStatistic2.detectHttp3Status = session2.detectHttp3Status;
                    requestStatistic2.deprecatedSessionType = session2.getDeprecatedSessionType();
                    requestStatistic2.secondRefreshOpt = session.secondRefreshOpt;
                    requestStatistic2.isNetworkChangeThresholdTime = jCurrentTimeMillis2 - GlobalAppRuntimeInfo.getNetworkStatusChangedTime() <= NetworkConfigCenter.getNetworkChangeThresholdTime();
                    requestStatistic2.setNetworkChangeRequest(requestStatistic2.fisrtStart, System.currentTimeMillis(), GlobalAppRuntimeInfo.NetworkChangeRequestStatus.YES_FAIL);
                    requestStatistic2.reqContentEncode = requestPreProcessRequest.getHeaders() != null ? requestPreProcessRequest.getHeaders().get(Constants.Protocol.CONTENT_ENCODING) : "";
                    if (i2 < 0 && NetworkTask.this.f167rc.config.isAllowRetry()) {
                        NetworkTask networkTask3 = NetworkTask.this;
                        if (!networkTask3.isHeaderCallback && !networkTask3.isDataChuckCallback) {
                            if (AwcnConfig.isWifiUnavailableUseCellOptOpened() && !requestStatistic2.isSetForceCell) {
                                WifiFgDetector.updateWifiFgDetect(i2, requestStatistic2.host, requestStatistic2.isWifi, requestStatistic2.forceCellular);
                                requestStatistic2.useWifiFgForceCell = true;
                            }
                            NetworkTask networkTask4 = NetworkTask.this;
                            ALog.m356e("anet.NetworkTask", "clear response buffer and retry", networkTask4.f167rc.seqNum, " bizReqId", networkTask4.bizReqId);
                            ResponseBuffer responseBuffer = NetworkTask.this.responseBuffer;
                            if (responseBuffer != null) {
                                requestStatistic2.roaming = responseBuffer.bodyBufferList.isEmpty() ? 3 : 4;
                                NetworkTask.this.responseBuffer.release();
                                NetworkTask.this.responseBuffer = null;
                            }
                            if (NetworkTask.this.f167rc.config.currentRetryTimes == 0) {
                                requestStatistic2.firstProtocol = requestStatistic2.protocolType;
                                int i3 = ("https".equalsIgnoreCase(requestStatistic2.protocolType) || AtomString.ATOM_EXT_h2.equalsIgnoreCase(requestStatistic2.protocolType)) ? 0 : requestStatistic2.ipRefer == 1 ? 1 : session.isStrategyInvalid ? 2 : 3;
                                requestStatistic2.firstStrategyType = i3;
                                requestStatistic2.retryType = i3 == 0 ? 1 : i3 == 1 ? 2 : i3 == 2 ? 3 : 0;
                                requestStatistic2.firstErrorCode = requestStatistic2.tnetErrorCode != 0 ? requestStatistic2.tnetErrorCode : i2;
                                requestStatistic2.firstBodyDeflatedType = requestStatistic2.bodyDeflatedType;
                                requestStatistic2.firstBodyDeflatedRet = requestStatistic2.bodyDeflatedRet;
                                AtomicBoolean atomicBoolean = NetworkTask.this.f167rc.config.isAllowZstdDict;
                                RequestStatistic requestStatistic3 = requestPreProcessRequest.f126rs;
                                atomicBoolean.set((requestStatistic3.firstBodyDeflatedRet == 0 && requestStatistic3.firstBodyDeflatedType == 4) ? false : true);
                                ALog.m356e("anet.NetworkTask", "first request fail!", NetworkTask.this.f167rc.seqNum, "firstBodyDeflatedRet", Integer.valueOf(requestStatistic2.firstBodyDeflatedRet), "firstBodyDeflatedType", Integer.valueOf(requestStatistic2.firstBodyDeflatedType), "firstStrategyType", Integer.valueOf(requestStatistic2.firstStrategyType), "retryType", Integer.valueOf(requestStatistic2.retryType));
                            }
                            NetworkTask.this.f167rc.config.retryRequest();
                            NetworkTask.this.f167rc.isDone = new AtomicBoolean();
                            NetworkTask networkTask5 = NetworkTask.this;
                            RequestContext requestContext = networkTask5.f167rc;
                            requestContext.runningTask = new NetworkTask(requestContext, networkTask5.cache, networkTask5.entry);
                            if (requestStatistic2.tnetErrorCode != 0) {
                                strValueOf = i2 + "|" + requestStatistic2.protocolType + "|" + requestStatistic2.tnetErrorCode;
                                requestStatistic2.tnetErrorCode = 0;
                            } else {
                                strValueOf = String.valueOf(i);
                            }
                            requestStatistic2.appendErrorTrace(strValueOf);
                            long jCurrentTimeMillis3 = System.currentTimeMillis();
                            requestStatistic2.retryCostTime += jCurrentTimeMillis3 - requestStatistic2.start;
                            requestStatistic2.start = jCurrentTimeMillis3;
                            ThreadPoolExecutorFactory.submitPriorityTask(NetworkTask.this.f167rc.runningTask, ThreadPoolExecutorFactory.Priority.HIGH);
                            return;
                        }
                        requestStatistic2.msg += ":回调后触发重试";
                        NetworkTask networkTask6 = NetworkTask.this;
                        if (networkTask6.isDataChuckCallback) {
                            requestStatistic2.roaming = 2;
                        } else if (networkTask6.isHeaderCallback) {
                            requestStatistic2.roaming = 1;
                        }
                        ALog.m356e("anet.NetworkTask", "Cannot retry request after onHeader/onDataReceived callback!", networkTask6.f167rc.seqNum, " bizReqId", networkTask6.bizReqId);
                    }
                    NetworkTask networkTask7 = NetworkTask.this;
                    ResponseBuffer responseBuffer2 = networkTask7.responseBuffer;
                    if (responseBuffer2 != null) {
                        responseBuffer2.callback(networkTask7.f167rc.callback, networkTask7.contentLength);
                    }
                    NetworkTask.this.f167rc.cancelTimeoutTask();
                    requestStatistic2.isDone.set(true);
                    if (!NetworkTask.this.f167rc.config.shouldCheckContentLength() || requestStatistic2.contentLength == 0 || requestStatistic2.contentLength == requestStatistic2.rspBodyDeflateSize) {
                        errMsg = str;
                    } else {
                        requestStatistic2.ret = 0;
                        i2 = ZipError.MZ_ZIP_UNSUPPORTED_FEATURE;
                        requestStatistic2.statusCode = ZipError.MZ_ZIP_UNSUPPORTED_FEATURE;
                        errMsg = ErrorConstant.getErrMsg(ZipError.MZ_ZIP_UNSUPPORTED_FEATURE);
                        requestStatistic2.msg = errMsg;
                        NetworkTask networkTask8 = NetworkTask.this;
                        ALog.m356e("anet.NetworkTask", "received data length not match with content-length", networkTask8.f167rc.seqNum, HttpHeaderConstant.CONTENT_LENGTH, Integer.valueOf(networkTask8.contentLength), "recDataLength", Long.valueOf(requestStatistic2.rspBodyDeflateSize), " bizReqId", NetworkTask.this.bizReqId);
                        ExceptionStatistic exceptionStatistic = new ExceptionStatistic(ZipError.MZ_ZIP_UNSUPPORTED_FEATURE, errMsg, "rt");
                        exceptionStatistic.url = NetworkTask.this.f167rc.config.getUrlString();
                        AppMonitor.getInstance().commitStat(exceptionStatistic);
                    }
                    if (i2 == 304 && NetworkTask.this.entry != null) {
                        requestStatistic2.protocolType = "cache";
                        defaultFinishEvent = new DefaultFinishEvent(200, errMsg, requestPreProcessRequest);
                    } else {
                        defaultFinishEvent = new DefaultFinishEvent(i2, errMsg, requestPreProcessRequest);
                    }
                    ALog.m356e("anet.NetworkTask", "[onFinish] callback: " + i2, NetworkTask.this.f167rc.seqNum, new Object[0]);
                    NetworkTask.this.f167rc.callback.onFinish(defaultFinishEvent);
                    if (i2 >= 0) {
                        BandWidthSampler.getInstance().onDataReceived(requestStatistic2.sendStart, requestStatistic2.rspEnd, requestStatistic2.rspBodyDeflateSize + requestStatistic2.rspHeadDeflateSize);
                    } else {
                        requestStatistic2.netType = NetworkStatusHelper.getNetworkSubType();
                    }
                    NetworkAnalysis.getInstance().commitFlow(new FlowStat(NetworkTask.this.f_refer, requestStatistic2));
                } catch (Exception e) {
                    String str2 = "[RemoteFeatureQoS][onFinish] exception " + e.toString();
                    NetworkTask networkTask9 = NetworkTask.this;
                    ALog.m356e("anet.NetworkTask", str2, networkTask9.f167rc.seqNum, " bizReqId", networkTask9.bizReqId);
                }
            }
        });
    }

    public static class ResponseBuffer {
        public List<ByteArray> bodyBufferList = new ArrayList();
        public int code;
        public Map<String, List<String>> header;

        public ResponseBuffer(int i, Map<String, List<String>> map) {
            this.code = i;
            this.header = map;
        }

        public void release() {
            Iterator<ByteArray> it = this.bodyBufferList.iterator();
            while (it.hasNext()) {
                it.next().recycle();
            }
        }

        public int callback(Callback callback, int i) {
            callback.onResponseCode(this.code, this.header);
            Iterator<ByteArray> it = this.bodyBufferList.iterator();
            int i2 = 1;
            while (it.hasNext()) {
                callback.onDataReceiveSize(i2, i, it.next());
                i2++;
            }
            return i2;
        }
    }

    public class BodyTimeoutChecker implements Runnable {
        public volatile long executeTime;
        public volatile boolean isCancelled;

        public BodyTimeoutChecker() {
            this.executeTime = 0L;
            this.isCancelled = false;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.isCancelled) {
                return;
            }
            NetworkTask networkTask = NetworkTask.this;
            if (networkTask.isHeaderCallback || networkTask.isDataChuckCallback || networkTask.isDone.get()) {
                return;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (jCurrentTimeMillis <= this.executeTime) {
                submit(this.executeTime - jCurrentTimeMillis);
                return;
            }
            RequestContext requestContext = NetworkTask.this.f167rc;
            RequestStatistic requestStatistic = requestContext.config.f160rs;
            requestStatistic.bodyTimeout = 1;
            if (requestStatistic.allowMultiPath == 1 && requestContext.multiPathTask == null) {
                RequestContext requestContext2 = NetworkTask.this.f167rc;
                requestContext2.multiPathTask = new MultiPathTask(requestContext2);
                ThreadPoolExecutorFactory.submitBackupTask(NetworkTask.this.f167rc.multiPathTask);
                NetworkTask networkTask2 = NetworkTask.this;
                ALog.m356e("anet.NetworkTask", "[bodyTimeoutChecker] run multi network task.", networkTask2.f167rc.seqNum, " bizReqId", networkTask2.bizReqId);
            }
        }

        public void start() {
            submit(NetworkConfigCenter.getMultiPathTriggerTime());
        }

        public void stop() {
            this.isCancelled = true;
        }

        public void reSchedule() {
            this.executeTime = System.currentTimeMillis() + NetworkConfigCenter.getMultiPathTriggerTime();
        }

        public final void submit(long j) {
            this.executeTime = System.currentTimeMillis() + j;
            ThreadPoolExecutorFactory.submitScheduledTask(this, j, TimeUnit.MILLISECONDS);
        }
    }
}
