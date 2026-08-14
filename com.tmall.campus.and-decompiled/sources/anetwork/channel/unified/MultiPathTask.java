package anetwork.channel.unified;

import android.content.Context;
import android.text.TextUtils;
import anet.channel.AwcnConfig;
import anet.channel.GlobalAppRuntimeInfo;
import anet.channel.NoAvailStrategyException;
import anet.channel.NoSocketPermissionInBgException;
import anet.channel.RequestCb;
import anet.channel.Session;
import anet.channel.SessionCenter;
import anet.channel.SessionParamStat;
import anet.channel.WifiForceCellException;
import anet.channel.assist.ICapability;
import anet.channel.assist.ISysNetworkCapability;
import anet.channel.assist.NetworkAssist;
import anet.channel.bytes.ByteArray;
import anet.channel.encode.EncodingHelper;
import anet.channel.entity.ConnInfo;
import anet.channel.entity.SessionType;
import anet.channel.request.Cancelable;
import anet.channel.request.Request;
import anet.channel.session.HttpSession;
import anet.channel.statist.RequestStatistic;
import anet.channel.strategy.dispatch.AmdcPriorityHelper;
import anet.channel.util.ALog;
import anet.channel.util.HttpHelper;
import anet.channel.util.HttpUrl;
import anet.channel.util.StringUtils;
import anetwork.channel.aidl.DefaultFinishEvent;
import anetwork.channel.config.NetworkConfigCenter;
import anetwork.channel.cookie.CookieManager;
import anetwork.channel.entity.RequestConfig;
import anetwork.channel.interceptor.Callback;
import com.p1574uc.webview.base.cyclone.BSError;
import com.p1574uc.webview.base.cyclone.ZipError;
import com.taobao.android.ultron.datamodel.imp.ProtocolConst;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import mtopsdk.common.util.HttpHeaderConstant;
import mtopsdk.network.util.Constants;

/* JADX INFO: loaded from: classes.dex */
public class MultiPathTask implements IUnifiedTask {
    public String bizReqId;
    public String f_refer;

    /* JADX INFO: renamed from: rc */
    public RequestContext f166rc;
    public Request req;
    public volatile boolean isCanceled = false;
    public volatile Cancelable cancelable = null;
    public int contentLength = 0;
    public int dataChunkIndex = 0;
    public AtomicBoolean responseReturn = new AtomicBoolean(false);
    public AtomicBoolean isVpnFastDegradeTask = new AtomicBoolean(false);

    public MultiPathTask(RequestContext requestContext) {
        this.f166rc = requestContext;
        this.req = requestContext.config.getAwcnRequest();
        this.f_refer = requestContext.config.getHeaders().get(HttpHeaderConstant.F_REFER);
        this.bizReqId = requestContext.config.bizReqId;
    }

    public void setVpnFastDegradeTaskFlag(boolean z) {
        this.isVpnFastDegradeTask.set(z);
    }

    @Override // anet.channel.request.Cancelable
    public void cancel() {
        this.isCanceled = true;
        if (this.cancelable != null) {
            this.cancelable.cancel();
        }
    }

    public boolean isCanceled() {
        return this.isCanceled;
    }

    public boolean isResponseReturn() {
        return this.responseReturn.get();
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x00a4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private Request preProcessRequest(Request request) {
        Request.Builder builderNewBuilder;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (!this.f166rc.config.isRequestCookieEnabled() || AwcnConfig.isAllowNoCookieList(this.f166rc.config.getUrlString())) {
            builderNewBuilder = null;
        } else {
            String cookie = CookieManager.getCookie(this.f166rc.config.getUrlString());
            this.f166rc.config.f160rs.cookieLen = cookie == null ? 0L : cookie.length();
            if (!TextUtils.isEmpty(cookie)) {
                builderNewBuilder = request.newBuilder();
                String str = request.getHeaders().get("Cookie");
                this.f166rc.config.f160rs.customCookieLen = str != null ? str.length() : 0L;
                if (!TextUtils.isEmpty(str)) {
                    String urlString = this.f166rc.config.getUrlString();
                    RequestStatistic requestStatistic = this.f166rc.config.f160rs;
                    CookieManager.commitStat("custom_cookie", urlString, str, cookie, requestStatistic.customCookieLen, requestStatistic.cookieLen);
                    cookie = StringUtils.concatString(str, "; ", cookie);
                }
                if (AwcnConfig.isHostInCookiePrintLogWhiteList(request.getHost())) {
                    RequestContext requestContext = this.f166rc;
                    CookieManager.printLog("MultiPathTask", requestContext.seqNum, cookie, requestContext.config.getUrlString());
                }
                builderNewBuilder.addHeader("Cookie", cookie);
            }
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        this.f166rc.config.f160rs.cookieTime = jCurrentTimeMillis2 - jCurrentTimeMillis;
        if (EncodingHelper.isZstdValid() && AwcnConfig.isDecompressOpend()) {
            if (builderNewBuilder == null) {
                builderNewBuilder = request.newBuilder();
            }
            if (TextUtils.isEmpty(request.getHeaders().get("Accept-Encoding")) || AwcnConfig.isHostInAcceptEncodeWhiteList(request.getHost())) {
                this.f166rc.config.dueToAcceptEncode(builderNewBuilder);
            }
        }
        this.f166rc.config.f160rs.acceptEncodeTime = System.currentTimeMillis() - jCurrentTimeMillis2;
        if (AwcnConfig.isUplinkEncodeOpened() && this.f166rc.config.isRequestUplinkEncodeEnable(2) && AwcnConfig.isHostInUplinkEncodeHostWhiteList(request.getHttpUrl().host())) {
            if (builderNewBuilder == null) {
                builderNewBuilder = request.newBuilder();
            }
            request.requestBodyCompress(builderNewBuilder, AwcnConfig.getUplinkEncodeByUrlWhiteList(request.getHttpUrl().host() + request.getHttpUrl().path()), this.f166rc.config.f160rs);
        }
        long jCurrentTimeMillis3 = System.currentTimeMillis();
        if (AwcnConfig.isAmdcPriorityUpdateEnable() && AmdcPriorityHelper.isPriorityHost(this.f166rc.seqNum, GlobalAppRuntimeInfo.getUserId(), request.getHttpUrl().host())) {
            if (builderNewBuilder == null) {
                builderNewBuilder = request.newBuilder();
            }
            this.f166rc.config.dueToRequestPriority(builderNewBuilder);
        }
        this.f166rc.config.f160rs.reqPriorityTime = System.currentTimeMillis() - jCurrentTimeMillis3;
        return builderNewBuilder == null ? request : builderNewBuilder.build();
    }

    @Override // java.lang.Runnable
    public void run() {
        Context context;
        final Session sessionTryGetSession;
        if ((this.isVpnFastDegradeTask.get() && !GlobalAppRuntimeInfo.isStatusChangedRequest(this.f166rc.seqNum)) || this.isCanceled || this.f166rc.isDone.get() || (context = GlobalAppRuntimeInfo.getContext()) == null) {
            return;
        }
        if (this.isVpnFastDegradeTask.get()) {
            ALog.m356e("anet.MultiPathTask", "[ap] start VpnFastDegradeTask request.", this.f166rc.seqNum, " bizReqId", this.bizReqId);
        } else {
            ALog.m356e("anet.MultiPathTask", "[ap] start multi path request.", this.f166rc.seqNum, " bizReqId", this.bizReqId);
            GlobalAppRuntimeInfo.showUserToast();
        }
        final RequestStatistic requestStatistic = this.f166rc.config.f160rs;
        long jCurrentTimeMillis = System.currentTimeMillis();
        final Request requestPreProcessRequest = preProcessRequest(this.req);
        requestStatistic.reqStart = System.currentTimeMillis();
        requestStatistic.reqPreProcessTime = requestStatistic.reqStart - jCurrentTimeMillis;
        HttpUrl httpUrl = this.f166rc.config.getHttpUrl();
        requestStatistic.bizReqId = this.bizReqId;
        if (this.isVpnFastDegradeTask.get()) {
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            try {
                sessionTryGetSession = tryGetSession();
                if (sessionTryGetSession == null) {
                    HttpSession httpSession = new HttpSession(context, new ConnInfo(StringUtils.concatString(httpUrl.scheme(), "://", httpUrl.host()), this.f166rc.seqNum + "_vpnFast", null));
                    requestStatistic.connWaitTime = System.currentTimeMillis() - jCurrentTimeMillis2;
                    requestStatistic.waitConnectStat = 1;
                    ALog.m356e("anet.MultiPathTask", "[ap] VpnFastDegradeTask HttpSession session=" + httpSession.mSeq, this.f166rc.seqNum, " bizReqId", this.bizReqId);
                    sessionTryGetSession = httpSession;
                } else {
                    requestStatistic.connWaitTime = System.currentTimeMillis() - jCurrentTimeMillis2;
                    ALog.m356e("anet.MultiPathTask", "[ap] VpnFastDegradeTask tryGetSession=" + sessionTryGetSession.mSeq, this.f166rc.seqNum, " bizReqId", this.bizReqId);
                }
            } catch (NoSocketPermissionInBgException unused) {
                ALog.m356e("anet.MultiPathTask", "[bg_socket_opt] send fail! no socket read and write permissions in the background！", this.f166rc.seqNum, "url", this.f166rc.config.getHttpUrl());
                requestStatistic.connWaitTime = System.currentTimeMillis() - jCurrentTimeMillis2;
                this.f166rc.config.commitStatic(this.f166rc.callback, requestStatistic, ZipError.MZ_ZIP_COMPRESSION_FAILED, "bg_socket");
                return;
            } catch (WifiForceCellException unused2) {
                ALog.m356e("anet.MultiPathTask", "[force cellular] send request failed! set params fail！url not in white list! 1", this.f166rc.seqNum, "url", this.f166rc.config.getHttpUrl(), "retryTimes", Integer.valueOf(this.f166rc.config.currentRetryTimes));
                this.f166rc.config.commitStatic(this.f166rc.callback, requestStatistic, BSError.BSDIFF_OOM, "force_cellular");
                return;
            }
        } else {
            HttpSession httpSession2 = new HttpSession(context, new ConnInfo(StringUtils.concatString(httpUrl.scheme(), "://", httpUrl.host()), this.f166rc.seqNum + "_mc", null));
            httpSession2.setForceCellular(true);
            requestStatistic.isPreSession = true;
            requestStatistic.waitConnectStat = 1;
            sessionTryGetSession = httpSession2;
        }
        requestStatistic.isSetForceCell = sessionTryGetSession.getForceCellular();
        this.cancelable = sessionTryGetSession.request(requestPreProcessRequest, new RequestCb() { // from class: anetwork.channel.unified.MultiPathTask.1
            @Override // anet.channel.RequestCb
            public void onResponseCode(int i, Map<String, List<String>> map) {
                MultiPathTask.this.onResponseCodeCallBack(i, map, requestPreProcessRequest, requestStatistic);
            }

            @Override // anet.channel.RequestCb
            public void onDataReceive(ByteArray byteArray, boolean z) {
                MultiPathTask.this.onDataReceiveCallBack(byteArray, z, requestStatistic);
            }

            @Override // anet.channel.RequestCb
            public void onFinish(int i, String str, RequestStatistic requestStatistic2) {
                MultiPathTask.this.onFinishCallBack(i, str, requestStatistic2, sessionTryGetSession, requestPreProcessRequest);
            }
        });
    }

    public final void onFinishCallBack(int i, String str, RequestStatistic requestStatistic, Session session, Request request) {
        ICapability capability;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (!this.responseReturn.get() || this.isCanceled) {
            return;
        }
        if (!this.isVpnFastDegradeTask.get() && ((i == -406 || i == -405) && (capability = NetworkAssist.getAssistManager().getCapability(3)) != null && capability.isEnable())) {
            ((ISysNetworkCapability) capability).recoverCellularStatus();
        }
        if (this.f166rc.isDone.getAndSet(true)) {
            return;
        }
        if (ALog.isPrintLog(2)) {
            ALog.m357i("anet.MultiPathTask", "[onFinish]", this.f166rc.seqNum, "code", Integer.valueOf(i), "msg", str);
        }
        ALog.m356e("anet.MultiPathTask", (this.isVpnFastDegradeTask.get() ? "[ap] isVpnFastDegradeTask" : "[ap] isMultiPathTask") + "[onFinish] code" + i, this.f166rc.seqNum, " bizReqId", this.bizReqId);
        requestStatistic.deprecatedSessionType = session.getDeprecatedSessionType();
        requestStatistic.secondRefreshOpt = session.secondRefreshOpt;
        requestStatistic.isNetworkChangeThresholdTime = jCurrentTimeMillis - GlobalAppRuntimeInfo.getNetworkStatusChangedTime() <= NetworkConfigCenter.getNetworkChangeThresholdTime();
        if (!this.isVpnFastDegradeTask.get()) {
            requestStatistic.useMultiPath = 1;
        } else {
            requestStatistic.useVpnFastDegrade = 1;
        }
        requestStatistic.reqContentEncode = request.getHeaders() != null ? request.getHeaders().get(Constants.Protocol.CONTENT_ENCODING) : "";
        requestStatistic.sessionSeq = session.toString();
        requestStatistic.setConnType(session.getConnType());
        this.f166rc.cancelTimeoutTask();
        requestStatistic.isDone.set(true);
        if (this.f166rc.callback != null) {
            requestStatistic.setNetworkChangeRequest(requestStatistic.fisrtStart, jCurrentTimeMillis, GlobalAppRuntimeInfo.NetworkChangeRequestStatus.YES_FAIL);
            this.f166rc.callback.onFinish(new DefaultFinishEvent(i, str, request));
        }
    }

    public final void onDataReceiveCallBack(ByteArray byteArray, boolean z, RequestStatistic requestStatistic) {
        if (!this.responseReturn.get() || this.isCanceled || this.f166rc.isDone.get()) {
            return;
        }
        int i = this.dataChunkIndex + 1;
        this.dataChunkIndex = i;
        Callback callback = this.f166rc.callback;
        if (callback != null) {
            callback.onDataReceiveSize(i, this.contentLength, byteArray);
        }
        if (z) {
            requestStatistic.setNetworkChangeRequest(requestStatistic.fisrtStart, System.currentTimeMillis(), GlobalAppRuntimeInfo.NetworkChangeRequestStatus.YES_SUCCESS);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00e6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onResponseCodeCallBack(int i, Map<String, List<String>> map, Request request, RequestStatistic requestStatistic) {
        if (AwcnConfig.isVpnOptOpened()) {
            NetworkTask networkTask = (NetworkTask) this.f166rc.runningTask;
            if (this.isVpnFastDegradeTask.get()) {
                if ((this.f166rc.multiPathTask != null && this.f166rc.multiPathTask.isResponseReturn()) || (networkTask != null && networkTask.isResponseReturn())) {
                    ALog.m356e("anet.MultiPathTask", "[ap] onResponseCode, end vpnFastDegrade task! other task already return", request.getSeq(), " bizReqId", this.bizReqId);
                    return;
                }
                if (this.f166rc.isDone.get() || this.isCanceled) {
                    return;
                }
                if (i != 431) {
                    long j = requestStatistic.customCookieLen;
                    if (j == 0 || requestStatistic.cookieLen != j) {
                        ALog.m356e("anet.MultiPathTask", "[ap] onResponseCode, vpnFastDegrade task already return! cancel other task", request.getSeq(), " bizReqId", this.bizReqId);
                    } else {
                        ALog.m356e("anet.MultiPathTask", "[ap] onResponseCode, vpnFastDegrade task already return! cancel other task", request.getSeq(), " bizReqId", this.bizReqId, ProtocolConst.VAL_POSITION_HEADER, request.getHeaders());
                    }
                    this.f166rc.cancelMultiPathTask();
                    requestStatistic.useVpnFastDegrade = 1;
                }
            } else {
                if ((this.f166rc.vpnFastDegradeTask != null && this.f166rc.vpnFastDegradeTask.isResponseReturn()) || (networkTask != null && networkTask.isResponseReturn())) {
                    ALog.m356e("anet.MultiPathTask", "[ap] onResponseCode, end multiPath task! other task already return", request.getSeq(), " bizReqId", this.bizReqId);
                    return;
                }
                if (this.f166rc.isDone.get() || this.isCanceled) {
                    return;
                }
                if (i != 431) {
                    long j2 = requestStatistic.customCookieLen;
                    if (j2 == 0 || requestStatistic.cookieLen != j2) {
                        ALog.m356e("anet.MultiPathTask", "[ap] onResponseCode, multiPath task already return! cancel other task", request.getSeq(), " bizReqId", this.bizReqId);
                    } else {
                        ALog.m356e("anet.MultiPathTask", "[ap] onResponseCode, multiPath task already return! cancel other task", request.getSeq(), " bizReqId", this.bizReqId, ProtocolConst.VAL_POSITION_HEADER, request.getHeaders());
                    }
                    this.f166rc.cancelVpnFastDegradeTask();
                    requestStatistic.useMultiPath = 1;
                }
            }
            this.f166rc.cancelRunningTask();
            this.responseReturn.set(true);
        } else {
            if (this.f166rc.isDone.get() || this.isCanceled) {
                return;
            }
            this.responseReturn.set(true);
            requestStatistic.useMultiPath = 1;
        }
        this.f166rc.cancelTimeoutTask();
        CookieManager.setCookie(this.f166rc.config.getHost(), this.f166rc.config.getUrlString(), map);
        this.contentLength = HttpHelper.parseContentLength(map);
        if (requestStatistic.requestBodyCompressRet == 1) {
            map.put("x-uplink-encode", Arrays.asList(requestStatistic.requestBodyCompressType));
        }
        Callback callback = this.f166rc.callback;
        if (callback != null) {
            callback.onResponseCode(i, map);
        }
    }

    public final Session tryGetSession() {
        SessionCenter sessionCenter = GlobalAppRuntimeInfo.getSessionCenter();
        HttpUrl httpUrl = this.f166rc.config.getHttpUrl();
        boolean zContainsNonDefaultPort = httpUrl.containsNonDefaultPort();
        boolean z = AwcnConfig.isAllowRetryUseLongLinkEnable() && AwcnConfig.isHostInAllowRetryUseLongLinkWhiteList(this.f166rc.config.getHost()) && this.f166rc.config.currentRetryTimes != 0;
        this.f166rc.config.f160rs.isAllowLongRetry = z;
        if (this.f166rc.config.requestType != 1 || !NetworkConfigCenter.isSpdyEnabled()) {
            return null;
        }
        if (((!z || this.f166rc.config.f160rs.retryType == 0) && this.f166rc.config.currentRetryTimes != 0) || zContainsNonDefaultPort) {
            return null;
        }
        HttpUrl httpUrlCheckCName = checkCName(httpUrl, this.f166rc);
        try {
            RequestContext requestContext = this.f166rc;
            String str = requestContext.seqNum;
            RequestConfig requestConfig = requestContext.config;
            Session throwsException = sessionCenter.getThrowsException(httpUrlCheckCName, SessionType.LONG_LINK, 0L, new SessionParamStat(str, z, requestConfig.f160rs.retryType, requestConfig.isForceCellRequestEnable()));
            if (throwsException != null) {
                try {
                    this.f166rc.config.f160rs.isPreSession = true;
                } catch (Exception unused) {
                }
            }
            return throwsException;
        } catch (NoAvailStrategyException | Exception unused2) {
            return null;
        } catch (NoSocketPermissionInBgException unused3) {
            throw new NoSocketPermissionInBgException("no socket permissions in background");
        } catch (WifiForceCellException unused4) {
            throw new WifiForceCellException("force cell not url white list!");
        }
    }

    public static HttpUrl checkCName(HttpUrl httpUrl, RequestContext requestContext) {
        HttpUrl httpUrl2;
        String str = requestContext.config.getHeaders().get("x-host-cname");
        return (TextUtils.isEmpty(str) || (httpUrl2 = HttpUrl.parse(httpUrl.urlString().replaceFirst(httpUrl.host(), str))) == null) ? httpUrl : httpUrl2;
    }
}
