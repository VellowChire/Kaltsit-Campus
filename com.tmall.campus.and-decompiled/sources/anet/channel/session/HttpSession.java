package anet.channel.session;

import android.content.Context;
import anet.channel.AwcnConfig;
import anet.channel.RequestCb;
import anet.channel.Session;
import anet.channel.bytes.ByteArray;
import anet.channel.entity.ConnInfo;
import anet.channel.entity.ConnType;
import anet.channel.entity.Event;
import anet.channel.request.Cancelable;
import anet.channel.request.FutureCancelable;
import anet.channel.request.Request;
import anet.channel.session.okhttp.OkHttpConnector;
import anet.channel.statist.RequestStatistic;
import anet.channel.strategy.IConnStrategy;
import anet.channel.thread.ThreadPoolExecutorFactory;
import anet.channel.util.ALog;
import anet.channel.util.ErrorConstant;
import anet.channel.util.HttpHelper;
import anet.channel.util.Inet64Util;
import anet.channel.util.RequestPriorityTable;
import anet.channel.util.TlsSniSocketFactory;
import anet.channel.util.Utils;
import com.ali.user.open.tbauth.TbAuthConstants;
import java.util.List;
import java.util.Map;
import javax.net.ssl.SSLSocketFactory;

/* JADX INFO: loaded from: classes.dex */
public class HttpSession extends Session {
    public SSLSocketFactory sslSocketFactory;
    public boolean useOkhttp;

    @Override // anet.channel.Session
    public Runnable getRecvTimeOutRunnable() {
        return null;
    }

    @Override // anet.channel.Session
    public boolean isReuse(Session session) {
        return false;
    }

    @Override // anet.channel.Session
    public boolean isSupportSmoothReconnect() {
        return false;
    }

    public HttpSession(Context context, ConnInfo connInfo) {
        super(context, connInfo);
        this.useOkhttp = false;
        if (this.mConnStrategy == null) {
            String str = this.mHost;
            this.mConnType = (str == null || !str.startsWith("https")) ? ConnType.HTTP : ConnType.HTTPS;
        } else if (AwcnConfig.isHttpsSniEnable() && this.mConnType.equals(ConnType.HTTPS)) {
            this.sslSocketFactory = new TlsSniSocketFactory(this.mRealHost);
        }
    }

    public void setUseOkhttp(boolean z) {
        this.useOkhttp = z;
    }

    @Override // anet.channel.Session
    public boolean isAvailable() {
        return this.mStatus == 4;
    }

    @Override // anet.channel.Session
    public void connect() {
        try {
            IConnStrategy iConnStrategy = this.mConnStrategy;
            if (iConnStrategy != null && iConnStrategy.getIpSource() == 1) {
                notifyStatus(4, new Event(1));
                return;
            }
            IConnStrategy iConnStrategy2 = this.mConnStrategy;
            if (iConnStrategy2 != null && iConnStrategy2.getStatus() == 1) {
                notifyStatus(4, new Event(1));
                return;
            }
            Request.Builder redirectEnable = new Request.Builder().setUrl(this.mHost).setSeq(this.mSeq).setConnectTimeout((int) (this.mConnTimeout * Utils.getNetworkTimeFactor())).setReadTimeout((int) (this.mReadTimeout * Utils.getNetworkTimeFactor())).setRedirectEnable(false);
            SSLSocketFactory sSLSocketFactory = this.sslSocketFactory;
            if (sSLSocketFactory != null) {
                redirectEnable.setSslSocketFactory(sSLSocketFactory);
            }
            if (this.mIpToHost) {
                redirectEnable.addHeader("Host", this.mIp);
            }
            if (AwcnConfig.isAllowConvertIPv4ToIPv6() && Inet64Util.isIPv6OnlyNetwork() && anet.channel.strategy.utils.Utils.isIPV4Address(this.mIp)) {
                try {
                    this.mConnectIp = Inet64Util.convertToIPv6ThrowsException(this.mIp);
                } catch (Exception unused) {
                }
            }
            ALog.m356e("awcn.HttpSession", "HttpSession connect", null, "host", this.mHost, TbAuthConstants.f4322IP, this.mConnectIp, "port", Integer.valueOf(this.mPort));
            final Request requestBuild = redirectEnable.build();
            requestBuild.setDnsOptimize(this.mConnectIp, this.mPort);
            ThreadPoolExecutorFactory.submitPriorityTask(new Runnable() { // from class: anet.channel.session.HttpSession.1
                @Override // java.lang.Runnable
                public void run() {
                    int i = HttpConnector.connect(requestBuild, HttpSession.this.getForceCellular()).httpCode;
                    if (i > 0) {
                        HttpSession.this.notifyStatus(4, new Event(1));
                    } else {
                        HttpSession.this.handleCallbacks(256, new Event(256, i, "Http connect fail"));
                    }
                }
            }, ThreadPoolExecutorFactory.Priority.LOW);
        } catch (Throwable th) {
            ALog.m355e("awcn.HttpSession", "HTTP connect fail.", null, th, new Object[0]);
        }
    }

    @Override // anet.channel.Session
    public void close(String str) {
        updateCloseReason(str);
        notifyStatus(6, null);
    }

    @Override // anet.channel.Session
    public void close() {
        notifyStatus(6, null);
    }

    @Override // anet.channel.Session
    public void close(boolean z, String str) {
        this.autoReCreate = false;
        close(str);
    }

    @Override // anet.channel.Session
    public void close(boolean z) {
        this.autoReCreate = false;
        close();
    }

    @Override // anet.channel.Session
    public Cancelable request(final Request request, final RequestCb requestCb) {
        FutureCancelable futureCancelable;
        FutureCancelable futureCancelable2 = FutureCancelable.NULL;
        Request.Builder builderNewBuilder = null;
        final RequestStatistic requestStatistic = request != null ? request.f126rs : new RequestStatistic(this.mRealHost, null);
        if (!this.forceCellular) {
            requestStatistic.setConnType(this.mConnType);
        }
        if (requestStatistic.start == 0) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            requestStatistic.reqStart = jCurrentTimeMillis;
            requestStatistic.start = jCurrentTimeMillis;
        }
        requestStatistic.isComplex = this.mSessionStat.isComplex;
        if (request == null || requestCb == null) {
            if (requestCb != null) {
                requestCb.onFinish(-102, ErrorConstant.getErrMsg(-102), requestStatistic);
            }
            return futureCancelable2;
        }
        try {
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            if (request.getSslSocketFactory() == null && this.sslSocketFactory != null) {
                builderNewBuilder = request.newBuilder().setSslSocketFactory(this.sslSocketFactory);
            }
            if (this.mIpToHost) {
                if (builderNewBuilder == null) {
                    builderNewBuilder = request.newBuilder();
                }
                builderNewBuilder.addHeader("Host", this.mIp);
            }
            if (builderNewBuilder != null) {
                request = builderNewBuilder.build();
            }
            if (this.mConnectIp == null) {
                String strHost = request.getHttpUrl().host();
                if (AwcnConfig.isAllowConvertIPv4ToIPv6() && Inet64Util.isIPv6OnlyNetwork() && anet.channel.strategy.utils.Utils.isIPV4Address(strHost)) {
                    try {
                        this.mConnectIp = Inet64Util.convertToIPv6ThrowsException(strHost);
                    } catch (Exception unused) {
                    }
                }
            }
            request.setDnsOptimize(this.mConnectIp, this.mPort);
            request.setUrlScheme(this.mConnType.isSSL());
            IConnStrategy iConnStrategy = this.mConnStrategy;
            if (iConnStrategy != null) {
                request.f126rs.setIpInfo(iConnStrategy.getIpSource(), this.mConnStrategy.getIpType());
            } else {
                request.f126rs.setIpInfo(1, 1);
            }
            request.f126rs.unit = this.unit;
            final RequestCb requestCb2 = new RequestCb() { // from class: anet.channel.session.HttpSession.2
                @Override // anet.channel.RequestCb
                public void onResponseCode(int i, Map<String, List<String>> map) {
                    ALog.m357i("awcn.HttpSession", "", request.getSeq(), "httpStatusCode", Integer.valueOf(i), " bizReqId", request.f126rs.bizReqId);
                    ALog.m357i("awcn.HttpSession", "", request.getSeq(), "response headers", map, " bizReqId", request.f126rs.bizReqId);
                    requestCb.onResponseCode(i, map);
                    requestStatistic.serverRT = HttpHelper.parseServerRT(map, 1);
                    requestStatistic.serverBRT = HttpHelper.parseServerRT(map, 2);
                    requestStatistic.eagleEyeId = HttpHelper.parseEagleId(map);
                    requestStatistic.isHitCache = HttpHelper.parseCache(map);
                    requestStatistic.hitCache = HttpHelper.parseXCache(map);
                    requestStatistic.via = HttpHelper.parseVia(map);
                    HttpSession.this.handleResponseCode(request, i);
                    HttpSession.this.handleResponseHeaders(request, map);
                }

                @Override // anet.channel.RequestCb
                public void onDataReceive(ByteArray byteArray, boolean z) {
                    requestCb.onDataReceive(byteArray, z);
                }

                @Override // anet.channel.RequestCb
                public void onFinish(int i, String str, RequestStatistic requestStatistic2) {
                    if (i <= 0 && i != -204) {
                        HttpSession.this.handleCallbacks(2, new Event(2, 0, "Http connect fail"));
                    }
                    requestCb.onFinish(i, str, requestStatistic2);
                }
            };
            Runnable runnable = new Runnable() { // from class: anet.channel.session.HttpSession.3
                @Override // java.lang.Runnable
                public void run() {
                    request.f126rs.sendBeforeTime = System.currentTimeMillis() - request.f126rs.reqStart;
                    if (!HttpSession.this.useOkhttp || HttpSession.this.forceCellular) {
                        HttpConnector.connect(request, requestCb2, HttpSession.this.forceCellular);
                        return;
                    }
                    try {
                        OkHttpConnector.request(request, requestCb2, false);
                    } catch (Throwable th) {
                        ALog.m355e("awcn.HttpSession", "try OkHttp request error.", request.getSeq(), th, " bizReqId", request.f126rs.bizReqId);
                        Request request2 = request;
                        request2.f126rs.useOkHttp = -1;
                        HttpConnector.connect(request2, requestCb2, HttpSession.this.forceCellular);
                    }
                }
            };
            RequestStatistic requestStatistic2 = request.f126rs;
            requestStatistic2.requestTime = requestStatistic2.sendStart - jCurrentTimeMillis2;
            if (request.isGold || this.forceCellular) {
                ALog.m356e("awcn.HttpSession", "send request with BACKUP-QUEUE, isGold=" + request.isGold + ", forceCellular=" + this.forceCellular, request.getSeq(), " bizReqId", request.f126rs.bizReqId);
                futureCancelable = new FutureCancelable(ThreadPoolExecutorFactory.submitBackupTask(runnable), request.getSeq());
            } else {
                futureCancelable = new FutureCancelable(ThreadPoolExecutorFactory.submitPriorityTask(runnable, RequestPriorityTable.lookup(request)), request.getSeq());
            }
            return futureCancelable;
        } catch (Throwable th) {
            requestCb.onFinish(-101, ErrorConstant.formatMsg(-101, th.toString()), requestStatistic);
            return futureCancelable2;
        }
    }
}
