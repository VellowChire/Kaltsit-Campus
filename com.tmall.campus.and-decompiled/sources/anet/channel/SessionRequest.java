package anet.channel;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import anet.channel.SessionParamStat;
import anet.channel.appmonitor.AppMonitor;
import anet.channel.detect.Ipv6Detector;
import anet.channel.detect.WifiDetector;
import anet.channel.entity.ConnInfo;
import anet.channel.entity.ConnType;
import anet.channel.entity.Event;
import anet.channel.entity.EventCb;
import anet.channel.entity.ProtocolType;
import anet.channel.entity.SessionType;
import anet.channel.flow.INetworkAnalysis;
import anet.channel.flow.NetworkAnalysis;
import anet.channel.quic.Http3ConnectionDetector;
import anet.channel.session.HttpSession;
import anet.channel.session.TnetSpdySession;
import anet.channel.statist.AlarmObject;
import anet.channel.statist.SessionConnStat;
import anet.channel.statist.SessionStatistic;
import anet.channel.status.NetworkStatusHelper;
import anet.channel.strategy.ConnEvent;
import anet.channel.strategy.IConnStrategy;
import anet.channel.strategy.IStrategyInstance;
import anet.channel.strategy.StrategyCenter;
import anet.channel.strategy.utils.Utils;
import anet.channel.thread.ThreadPoolExecutorFactory;
import anet.channel.util.ALog;
import anet.channel.util.ComplexUtils;
import anet.channel.util.HttpUrl;
import anet.channel.util.Inet64Util;
import anet.channel.util.SessionSeq;
import anet.channel.util.StringUtils;
import com.taobao.accs.common.Constants;
import com.taobao.android.weex_framework.monitor.MUSMonitor;
import com.taobao.tao.log.statistics.TLogEventConst;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public class SessionRequest {
    public volatile Future complexFuture;
    public volatile Session connectingComplexSession;
    public volatile Session connectingMultiSession;
    public volatile Session connectingSession;
    public int hashCode;
    public boolean isContainHttp3;
    public String mHost;
    public String mRealHost;
    public SessionPool retryReqSessionPool;
    public SessionCenter sessionCenter;
    public volatile SessionComplexTask sessionComplexTask;
    public SessionInfo sessionInfo;
    public SessionPool sessionPool;
    public volatile Future timeoutTask;
    public volatile boolean isToClose = false;
    public volatile boolean isForceCellular = false;
    public AtomicBoolean mOneCreating = new AtomicBoolean(false);
    public HashMap<SessionGetCallback, SessionGetWaitTimeoutTask> callbackTaskMap = new HashMap<>();
    public SessionConnStat connStat = null;
    public Object locked = new Object();
    public AtomicBoolean isSuccess = new AtomicBoolean(false);
    public AtomicBoolean mConnecting = new AtomicBoolean(false);
    public AtomicBoolean isGetPubKeyFail = new AtomicBoolean(false);

    public interface IConnCb {
        void onDisConnect(Session session, long j, int i, int i2);

        void onFailed(Session session, long j, int i, int i2);

        void onSuccess(Session session, long j);
    }

    public interface IOneSessionConnCb {
        void onCreateSessionFinish();
    }

    public synchronized void setForceCellular(boolean z) {
        this.isForceCellular = z;
    }

    public SessionRequest(String str, SessionCenter sessionCenter) {
        this.mHost = str;
        String strSubstring = str.substring(str.indexOf("://") + 3);
        this.mRealHost = strSubstring;
        this.sessionCenter = sessionCenter;
        this.sessionInfo = sessionCenter.attributeManager.getSessionInfo(strSubstring);
        this.sessionPool = sessionCenter.sessionPool;
        this.retryReqSessionPool = sessionCenter.retryReqSessionPool;
        this.hashCode = hashCode();
    }

    public String getHost() {
        return this.mHost;
    }

    public String getRealHost() {
        return this.mRealHost;
    }

    public void setConnecting(boolean z) {
        setConnecting(z, false);
    }

    public void setConnecting(boolean z, boolean z2) {
        this.mConnecting.set(z);
        if (!z) {
            if (this.timeoutTask != null) {
                this.timeoutTask.cancel(true);
                this.timeoutTask = null;
            }
            this.connectingSession = null;
            this.connectingComplexSession = null;
            if (this.complexFuture != null) {
                this.complexFuture.cancel(true);
                this.complexFuture = null;
            }
            this.sessionComplexTask = null;
            this.isSuccess.set(false);
        }
        if (z2) {
            this.connectingMultiSession = null;
        }
    }

    public class ConnectTimeoutTask implements Runnable {
        public String seq;

        public ConnectTimeoutTask(String str) {
            this.seq = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (SessionRequest.this.mConnecting.get()) {
                ALog.m356e("awcn.SessionRequest", "Connecting timeout!!! reset status!", this.seq, new Object[0]);
                SessionConnStat sessionConnStat = SessionRequest.this.connStat;
                sessionConnStat.ret = 2;
                sessionConnStat.totalTime = System.currentTimeMillis() - SessionRequest.this.connStat.start;
                if (SessionRequest.this.connectingSession != null) {
                    SessionRequest.this.connectingSession.tryNextWhenFail = false;
                    SessionRequest.this.connectingSession.close("Connecting timeout");
                    SessionRequest sessionRequest = SessionRequest.this;
                    sessionRequest.connStat.syncValueFromSession(sessionRequest.connectingSession);
                }
                if (SessionRequest.this.connectingComplexSession != null) {
                    SessionRequest.this.connectingComplexSession.tryNextWhenFail = false;
                    SessionRequest.this.connectingComplexSession.close("Connecting timeout");
                }
                AppMonitor.getInstance().commitStat(SessionRequest.this.connStat);
                SessionRequest.this.setConnecting(false);
            }
        }
    }

    public class SessionGetWaitTimeoutTask implements Runnable {

        /* JADX INFO: renamed from: cb */
        public SessionGetCallback f125cb;
        public AtomicBoolean isFinish = new AtomicBoolean(false);

        public SessionGetWaitTimeoutTask(SessionGetCallback sessionGetCallback) {
            this.f125cb = null;
            this.f125cb = sessionGetCallback;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.isFinish.compareAndSet(false, true)) {
                ALog.m356e("awcn.SessionRequest", "get session timeout", null, new Object[0]);
                synchronized (SessionRequest.this.callbackTaskMap) {
                    SessionRequest.this.callbackTaskMap.remove(this.f125cb);
                }
                this.f125cb.onSessionGetFail();
            }
        }
    }

    public synchronized void start(Context context, int i, int i2, String str, SessionGetCallback sessionGetCallback, long j, SessionParamStat sessionParamStat) {
        try {
            String strCreateSequenceNo = TextUtils.isEmpty(str) ? SessionSeq.createSequenceNo(null) : str;
            String str2 = sessionParamStat == null ? "" : sessionParamStat.req;
            ALog.m356e("awcn.SessionRequest", "SessionRequest start", strCreateSequenceNo, "host", this.mHost, "sessionType", Integer.valueOf(i), "protocolType", Integer.valueOf(i2), "sessionRequest", Integer.valueOf(this.hashCode), "reqSeq", str2, TLogEventConst.PARAM_IS_RETRY, Boolean.valueOf(sessionParamStat != null && sessionParamStat.isRetry));
            if (this.mConnecting.compareAndSet(false, true)) {
                Session session = this.sessionPool.getSession(this, i, i2, sessionParamStat);
                if (session != null) {
                    ALog.m356e("awcn.SessionRequest", "Available Session exist!!!", strCreateSequenceNo, "reqSeq", str2);
                    if (sessionGetCallback != null) {
                        sessionGetCallback.onSessionGetSuccess(session);
                    }
                    finish();
                    return;
                }
                setConnecting(true);
                this.timeoutTask = ThreadPoolExecutorFactory.submitScheduledTask(new ConnectTimeoutTask(strCreateSequenceNo), 45L, TimeUnit.SECONDS);
                SessionConnStat sessionConnStat = new SessionConnStat();
                this.connStat = sessionConnStat;
                sessionConnStat.start = System.currentTimeMillis();
                if (!NetworkStatusHelper.isConnected()) {
                    if (ALog.isPrintLog(1)) {
                        ALog.m354d("awcn.SessionRequest", "network is not available, can't create session", strCreateSequenceNo, "isConnected", Boolean.valueOf(NetworkStatusHelper.isConnected()), "reqSeq", str2);
                    }
                    finish();
                    throw new RuntimeException("no network");
                }
                updateForceCell(strCreateSequenceNo, sessionParamStat == null ? "" : sessionParamStat.req, sessionParamStat != null && sessionParamStat.forceCellType == 1, sessionParamStat != null && sessionParamStat.sessionFlag == SessionParamStat.UseConnectType.DEF_NIC.ordinal());
                List<IConnStrategy> availStrategy = getAvailStrategy(i, i2, strCreateSequenceNo, this.isForceCellular, sessionParamStat);
                if (availStrategy.isEmpty()) {
                    ALog.m357i("awcn.SessionRequest", "no avalible strategy, can't create session", strCreateSequenceNo, "host", this.mHost, "sessionType", Integer.valueOf(i), "prototoclType", Integer.valueOf(i2), "reqSeq", str2);
                    finish();
                    throw new NoAvailStrategyException("no avalible strategy");
                }
                try {
                    connectingSession(getConnInfoList(availStrategy, strCreateSequenceNo), context, sessionParamStat, i, i2, strCreateSequenceNo);
                    if (sessionGetCallback != null) {
                        SessionGetWaitTimeoutTask sessionGetWaitTimeoutTask = new SessionGetWaitTimeoutTask(sessionGetCallback);
                        synchronized (this.callbackTaskMap) {
                            this.callbackTaskMap.put(sessionGetCallback, sessionGetWaitTimeoutTask);
                        }
                        ThreadPoolExecutorFactory.submitScheduledTask(sessionGetWaitTimeoutTask, j, TimeUnit.MILLISECONDS);
                    }
                } catch (Throwable unused) {
                    finish();
                }
                return;
            }
            ALog.m356e("awcn.SessionRequest", "session connecting", strCreateSequenceNo, "host", getHost(), "reqSeq", str2);
            if (sessionGetCallback != null) {
                if (getConnectingType() == i && getConnectingProtocolType() == i2) {
                    SessionGetWaitTimeoutTask sessionGetWaitTimeoutTask2 = new SessionGetWaitTimeoutTask(sessionGetCallback);
                    synchronized (this.callbackTaskMap) {
                        this.callbackTaskMap.put(sessionGetCallback, sessionGetWaitTimeoutTask2);
                    }
                    ThreadPoolExecutorFactory.submitScheduledTask(sessionGetWaitTimeoutTask2, j, TimeUnit.MILLISECONDS);
                } else {
                    sessionGetCallback.onSessionGetFail();
                }
            }
            return;
        } catch (Throwable th) {
            throw th;
        }
        throw th;
    }

    public void connectingSession(List<ConnInfo> list, Context context, SessionParamStat sessionParamStat, int i, int i2, String str) {
        List<ConnInfo> complexIpList;
        ConnInfo connInfo = list.get(0);
        if (connInfo == null) {
            return;
        }
        String str2 = sessionParamStat == null ? "" : sessionParamStat.req;
        if (sessionParamStat != null) {
            sessionParamStat.sessionType = i;
            sessionParamStat.protocolType = i2;
        }
        if (AwcnConfig.isVpnDetectRacingOpened() && NetworkStatusHelper.isVpn()) {
            list.remove(0);
            TnetSpdySession tnetSpdySessionCreateTnetSpdySession = createTnetSpdySession(context, connInfo, str, false, 0);
            int createTnetSpdySessionType = getCreateTnetSpdySessionType(tnetSpdySessionCreateTnetSpdySession, context, connInfo, connInfo.getSeq(), false, new ConnCb(context, list, connInfo, sessionParamStat), null, sessionParamStat);
            boolean zVpnRacing = vpnRacing(list, str, str2, sessionParamStat, context);
            sessionConnect(tnetSpdySessionCreateTnetSpdySession, connInfo, createTnetSpdySessionType);
            if (zVpnRacing) {
                return;
            }
        } else if (AwcnConfig.isMultiConnectOpened() && AwcnConfig.isHostInMultiConnectWhiteList(this.mRealHost)) {
            createMultiSession(context, list, sessionParamStat);
        } else {
            list.remove(0);
            createSession(context, connInfo, new ConnCb(context, list, connInfo, sessionParamStat), connInfo.getSeq(), false, 0, null, sessionParamStat);
        }
        if (!ComplexUtils.isAllowComplexConnect(this.mRealHost, connInfo.getIp()) || (complexIpList = ComplexUtils.getComplexIpList(this.connectingSession, list, 1)) == null || complexIpList.size() <= 0) {
            return;
        }
        long complexConnectDelayTime = ComplexUtils.getComplexConnectDelayTime();
        ALog.m354d("awcn.SessionRequest", "sessionComplexTask will start", null, "delay", Long.valueOf(complexConnectDelayTime), "reqSeq", str2);
        this.sessionComplexTask = new SessionComplexTask(context, this, i, i2, complexIpList, sessionParamStat);
        this.complexFuture = ThreadPoolExecutorFactory.submitScheduledTask(this.sessionComplexTask, complexConnectDelayTime, TimeUnit.MILLISECONDS);
    }

    public boolean vpnRacing(List<ConnInfo> list, String str, String str2, SessionParamStat sessionParamStat, Context context) {
        if (AwcnConfig.isVpnDetectRacingOpened() && NetworkStatusHelper.isVpn()) {
            if (list == null || list.isEmpty()) {
                ALog.m356e("awcn.SessionRequest", "[vpn complex] connInfoList is null", str, "reqSeq", str2);
            } else {
                if (context == null) {
                    ALog.m356e("awcn.SessionRequest", "[vpn complex] context is null", str, "reqSeq", str2);
                    return false;
                }
                List<ConnInfo> vpnRacingList = ComplexUtils.getVpnRacingList(this.connectingSession, list, str);
                if (vpnRacingList != null && vpnRacingList.size() > 0) {
                    ALog.m356e("awcn.SessionRequest", "[vpn complex] sessionComplexTask will start", str, "reqSeq", str2);
                    this.sessionComplexTask = new SessionComplexTask(context, this, SessionType.LONG_LINK, ProtocolType.TCP, vpnRacingList, sessionParamStat);
                    this.complexFuture = ThreadPoolExecutorFactory.submitScheduledTask(this.sessionComplexTask, 0L, TimeUnit.MILLISECONDS);
                    return true;
                }
            }
        }
        return false;
    }

    public final void updateForceCell(String str, String str2, boolean z, boolean z2) {
        if (z2) {
            this.isForceCellular = false;
            ALog.m356e("awcn.SessionRequest", "[updateForceCell] session set force cur net!", str, "reqSeq", str2, "isForceCurNetwork", Boolean.valueOf(z2), "isForceCell", Boolean.valueOf(z));
            return;
        }
        if (AwcnConfig.isBgNotForceCellOptOpened() && GlobalAppRuntimeInfo.isAppBackground()) {
            this.isForceCellular = false;
            ALog.m356e("awcn.SessionRequest", "[updateForceCell] isBgNotForceCellOptOpened is true, session bg not allow set force cell!", str, "reqSeq", str2);
        } else if (z || WifiDetector.isForceCell(this.mRealHost, str)) {
            this.isForceCellular = true;
            ALog.m356e("awcn.SessionRequest", "[updateForceCell] session set force cell!", str, "reqSeq", str2, "isForceCell", Boolean.valueOf(z));
        } else {
            this.isForceCellular = false;
        }
    }

    public synchronized void startAsync(Context context, int i, String str, SessionGetCallback sessionGetCallback, long j, boolean z, SessionParamStat sessionParamStat) {
        String str2;
        if (sessionParamStat == null) {
            str2 = "";
        } else {
            try {
                str2 = sessionParamStat.req;
            } catch (Throwable th) {
                throw th;
            }
        }
        String str3 = str2;
        boolean z2 = sessionParamStat != null && sessionParamStat.isRetry;
        Session session = null;
        String strCreateSequenceNo = TextUtils.isEmpty(str) ? SessionSeq.createSequenceNo(null) : str;
        ALog.m356e("awcn.SessionRequest", "SessionRequest startAsync", strCreateSequenceNo, "host", this.mHost, "type", Integer.valueOf(i), "reqSeq", str3, TLogEventConst.PARAM_IS_RETRY, Boolean.valueOf(z2));
        if (this.mConnecting.compareAndSet(false, true)) {
            if (sessionParamStat != null && sessionParamStat.sessionFlag == SessionParamStat.UseConnectType.DEFAULT.ordinal()) {
                session = this.sessionPool.getSession(this, i, ProtocolType.ALL, sessionParamStat);
            }
            if (session != null) {
                ALog.m354d("awcn.SessionRequest", "Available Session exist!!!", strCreateSequenceNo, "reqSeq", str3);
                if (sessionGetCallback != null) {
                    sessionGetCallback.onSessionGetSuccess(session);
                }
                finish();
                return;
            }
            setConnecting(true);
            this.timeoutTask = ThreadPoolExecutorFactory.submitScheduledTask(new ConnectTimeoutTask(strCreateSequenceNo), 45L, TimeUnit.SECONDS);
            SessionConnStat sessionConnStat = new SessionConnStat();
            this.connStat = sessionConnStat;
            sessionConnStat.start = System.currentTimeMillis();
            if (!NetworkStatusHelper.isConnected()) {
                if (ALog.isPrintLog(1)) {
                    ALog.m354d("awcn.SessionRequest", "network is not available, can't create session", strCreateSequenceNo, "isConnected", Boolean.valueOf(NetworkStatusHelper.isConnected()), "reqSeq", str3);
                }
                finish();
                throw new RuntimeException("no network");
            }
            updateForceCell(strCreateSequenceNo, sessionParamStat == null ? "" : sessionParamStat.req, sessionParamStat != null && sessionParamStat.forceCellType == 1, sessionParamStat != null && sessionParamStat.sessionFlag == SessionParamStat.UseConnectType.DEF_NIC.ordinal());
            List<IConnStrategy> availStrategy = getAvailStrategy(i, ProtocolType.ALL, strCreateSequenceNo, z, sessionParamStat);
            if (availStrategy.isEmpty()) {
                ALog.m357i("awcn.SessionRequest", "no avalible strategy, can't create session", strCreateSequenceNo, "host", this.mHost, "type", Integer.valueOf(i), "reqSeq", str3);
                finish();
                throw new NoAvailStrategyException("no avalible strategy");
            }
            try {
                connectingSession(getConnInfoList(availStrategy, strCreateSequenceNo), context, sessionParamStat, i, ProtocolType.ALL, strCreateSequenceNo);
                SessionGetWaitTimeoutTask sessionGetWaitTimeoutTask = new SessionGetWaitTimeoutTask(sessionGetCallback);
                synchronized (this.callbackTaskMap) {
                    this.callbackTaskMap.put(sessionGetCallback, sessionGetWaitTimeoutTask);
                }
                ThreadPoolExecutorFactory.submitScheduledTask(sessionGetWaitTimeoutTask, j, TimeUnit.MILLISECONDS);
            } catch (Throwable unused) {
                finish();
            }
            return;
        }
        ALog.m356e("awcn.SessionRequest", "session connecting", strCreateSequenceNo, "host", getHost(), "reqSeq", str3);
        if (sessionGetCallback != null) {
            if (getConnectingType() == i) {
                SessionGetWaitTimeoutTask sessionGetWaitTimeoutTask2 = new SessionGetWaitTimeoutTask(sessionGetCallback);
                synchronized (this.callbackTaskMap) {
                    this.callbackTaskMap.put(sessionGetCallback, sessionGetWaitTimeoutTask2);
                }
                ThreadPoolExecutorFactory.submitScheduledTask(sessionGetWaitTimeoutTask2, j, TimeUnit.MILLISECONDS);
            } else {
                sessionGetCallback.onSessionGetFail();
            }
        }
        return;
        throw th;
    }

    public class ConnCb implements IConnCb {
        public ConnInfo connInfo;
        public Context context;
        public SessionParamStat stat;
        public List<ConnInfo> strategys;
        public List<ConnInfo> usedFailStrategyList = new ArrayList();
        public boolean isHandleFinish = false;

        public ConnCb(Context context, List<ConnInfo> list, ConnInfo connInfo, SessionParamStat sessionParamStat) {
            this.context = context;
            this.strategys = list;
            this.connInfo = connInfo;
            this.stat = sessionParamStat;
        }

        /* JADX WARN: Removed duplicated region for block: B:271:0x0293 A[SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:274:0x0297 A[SYNTHETIC] */
        @Override // anet.channel.SessionRequest.IConnCb
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void onFailed(Session session, long j, int i, int i2) {
            String str;
            Session session2;
            boolean z;
            boolean z2;
            boolean z3;
            ConnType connType;
            SessionParamStat sessionParamStat = this.stat;
            String str2 = sessionParamStat == null ? "" : sessionParamStat.req;
            boolean z4 = sessionParamStat != null && sessionParamStat.isRetry;
            boolean z5 = AwcnConfig.isStrategyTimelyUpdateEnable() && AwcnConfig.isHostInStrategyTimelyUpdateHostWhiteList(SessionRequest.this.mRealHost);
            ALog.m356e("awcn.SessionRequest", "Connect failed", this.connInfo.getSeq(), "session", session, "host", SessionRequest.this.getHost(), "isHandleFinish", Boolean.valueOf(this.isHandleFinish), "reqSeq", str2, TLogEventConst.PARAM_IS_RETRY, Boolean.valueOf(z4), "isStrategyTimelyUpdateEnable", Boolean.valueOf(z5));
            if (SessionRequest.this.isToClose) {
                SessionRequest.this.isToClose = false;
                return;
            }
            if (this.isHandleFinish) {
                return;
            }
            this.isHandleFinish = true;
            if (SessionRequest.this.mConnecting.get()) {
                if (i2 == -3530) {
                    SessionRequest.this.isGetPubKeyFail.set(true);
                    str = str2;
                    ALog.m356e("awcn.SessionRequest", "[pubKey] isGetPubKeyFail true！" + session.toString(), "errorCode", Integer.valueOf(i2), "reqSeq", str);
                } else {
                    str = str2;
                }
                if (z5) {
                    if (this.usedFailStrategyList == null) {
                        this.usedFailStrategyList = new ArrayList();
                    }
                    this.usedFailStrategyList.add(this.connInfo);
                }
                if (z4) {
                    session2 = session;
                    SessionRequest.this.retryReqSessionPool.remove(SessionRequest.this, session2);
                } else {
                    session2 = session;
                    SessionRequest.this.sessionPool.remove(SessionRequest.this, session2);
                }
                boolean z6 = AwcnConfig.isBgSocketEnable() && GlobalAppRuntimeInfo.isAppBackground() && (i2 == -2301 || i2 == -2611);
                if (!session2.tryNextWhenFail || !NetworkStatusHelper.isConnected() || this.strategys.isEmpty() || (!AwcnConfig.isSessionOptEnable() && z6)) {
                    SessionRequest.this.finish(session2.isMultiSession);
                    SessionRequest.this.commitFail(session2, i, i2);
                    synchronized (SessionRequest.this.callbackTaskMap) {
                        try {
                            for (Map.Entry entry : SessionRequest.this.callbackTaskMap.entrySet()) {
                                SessionGetWaitTimeoutTask sessionGetWaitTimeoutTask = (SessionGetWaitTimeoutTask) entry.getValue();
                                if (sessionGetWaitTimeoutTask.isFinish.compareAndSet(false, true)) {
                                    ThreadPoolExecutorFactory.removeScheduleTask(sessionGetWaitTimeoutTask);
                                    ((SessionGetCallback) entry.getKey()).onSessionGetFail();
                                }
                            }
                            SessionRequest.this.callbackTaskMap.clear();
                        } finally {
                        }
                    }
                    if (z6) {
                        ALog.m356e("awcn.SessionRequest", "[bg_to_fg_cell] [bg_socket_opt] no socket read and write permissions in the background！" + session.toString(), "errorCode", Integer.valueOf(i2), "reqSeq", str);
                        throw new NoSocketPermissionInBgException("no socket permissions in background");
                    }
                    return;
                }
                if (ALog.isPrintLog(1)) {
                    ALog.m354d("awcn.SessionRequest", "use next connInfo to create session", this.connInfo.getSeq(), "host", SessionRequest.this.getHost(), "reqSeq", str);
                }
                if (z5) {
                    ArrayList arrayList = new ArrayList();
                    SessionRequest sessionRequest = SessionRequest.this;
                    SessionParamStat sessionParamStat2 = this.stat;
                    int type = sessionParamStat2 != null ? sessionParamStat2.sessionType : session.getConnType().getType();
                    SessionParamStat sessionParamStat3 = this.stat;
                    List availStrategy = sessionRequest.getAvailStrategy(type, sessionParamStat3 != null ? sessionParamStat3.protocolType : session.getConnType().getProtocolType(), this.connInfo.getSeq(), SessionRequest.this.isForceCellular, this.stat);
                    if (availStrategy != null && !availStrategy.isEmpty()) {
                        List connInfoList = SessionRequest.this.getConnInfoList(availStrategy, this.connInfo.getSeq());
                        ConnInfo connInfo = this.connInfo;
                        boolean z7 = connInfo.retryTime == connInfo.maxRetryTime && (i2 == -2003 || i2 == -2410);
                        boolean z8 = Utils.isIPV6Address(session.getIp()) && (Ipv6Detector.detectIpv6Status() == 0 || Inet64Util.isIPv4OnlyNetwork());
                        boolean z9 = (GlobalAppRuntimeInfo.isAppBackground() && this.connInfo.getConnType().isHTTP3()) || !AwcnConfig.isHttp3Enable() || Http3ConnectionDetector.detectHttp3Status() == 0;
                        ListIterator listIterator = connInfoList.listIterator();
                        while (true) {
                            if (!listIterator.hasNext()) {
                                break;
                            }
                            ConnInfo connInfo2 = (ConnInfo) listIterator.next();
                            ConnType connType2 = connInfo2.getConnType();
                            if ((z7 && session.getIp().equals(connInfo2.getIp())) || ((z8 && Utils.isIPV6Address(connInfo2.getIp())) || (z9 && connInfo2.getConnType().isHTTP3()))) {
                                listIterator.remove();
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            if (!z3) {
                                int i3 = 0;
                                while (i3 < this.usedFailStrategyList.size()) {
                                    ConnInfo connInfo3 = this.usedFailStrategyList.get(i3);
                                    if (connInfo3.getConnType().equals(connType2)) {
                                        connType = connType2;
                                        if (connInfo3.getPort() == connInfo2.getPort() && connInfo3.getIp().equalsIgnoreCase(connInfo2.getIp()) && connInfo3.retryTime == connInfo2.retryTime) {
                                            listIterator.remove();
                                            break;
                                        }
                                    } else {
                                        connType = connType2;
                                    }
                                    i3++;
                                    connType2 = connType;
                                }
                                if (z3) {
                                    arrayList.add(connInfo2);
                                    break;
                                }
                            } else if (z3) {
                            }
                        }
                        this.strategys = arrayList;
                        ALog.m356e("awcn.SessionRequest", "[amdc] onFailed! strategys update end!", this.connInfo.getSeq(), "host", SessionRequest.this.getHost(), "strategys", this.strategys, "reqSeq", str, "removeIpError", Boolean.valueOf(z7), "removeIpv6Error", Boolean.valueOf(z8), "removeH3Error", Boolean.valueOf(z9));
                    } else {
                        ALog.m356e("awcn.SessionRequest", "[amdc] onFailed! not need strategys update!", this.connInfo.getSeq(), "host", SessionRequest.this.getHost(), "strategys", this.strategys, "reqSeq", str);
                    }
                }
                if (!z5) {
                    ConnInfo connInfo4 = this.connInfo;
                    if (connInfo4.retryTime == connInfo4.maxRetryTime && (i2 == -2003 || i2 == -2410)) {
                        ListIterator<ConnInfo> listIterator2 = this.strategys.listIterator();
                        while (listIterator2.hasNext()) {
                            if (session.getIp().equals(listIterator2.next().strategy.getIp())) {
                                listIterator2.remove();
                            }
                        }
                    }
                }
                if (Utils.isIPV6Address(session.getIp()) && (Ipv6Detector.detectIpv6Status() == 0 || Inet64Util.isIPv4OnlyNetwork())) {
                    ALog.m356e("awcn.SessionRequest", "ipv6 failed, remove all ipv6 strategys! strategy=" + this.strategys.toString(), session2.mSeq, "detectIpv6Status", Integer.valueOf(Ipv6Detector.detectIpv6Status()), "isIPv4OnlyNetwork", Boolean.valueOf(Inet64Util.isIPv4OnlyNetwork()), "reqSeq", str);
                    if (!z5) {
                        ListIterator<ConnInfo> listIterator3 = this.strategys.listIterator();
                        while (listIterator3.hasNext()) {
                            if (Utils.isIPV6Address(listIterator3.next().strategy.getIp())) {
                                listIterator3.remove();
                            }
                        }
                    }
                    if (SessionRequest.this.complexFuture != null) {
                        if (!SessionRequest.this.complexFuture.isDone()) {
                            ALog.m354d("awcn.SessionRequest", "it already failed , so start complex task!", session2.mSeq, "reqSeq", str);
                            SessionRequest.this.complexFuture.cancel(false);
                            ThreadPoolExecutorFactory.submitPriorityTask(SessionRequest.this.sessionComplexTask, ThreadPoolExecutorFactory.Priority.NORMAL);
                            return;
                        }
                        ALog.m354d("awcn.SessionRequest", "we already start complex!", session2.mSeq, "reqSeq", str);
                        return;
                    }
                    List<ConnInfo> list = this.strategys;
                    if ((list == null || list.isEmpty()) && Inet64Util.getStackType() == 3) {
                        this.strategys = SessionRequest.this.getConnInfoList(StrategyCenter.getInstance().getIpv4ConnStrategyListByHost(session.getRealHost(), SessionRequest.this.getHost().startsWith("https"), SessionRequest.this.getConnectingType()), session2.mSeq);
                        ALog.m356e("awcn.SessionRequest", "ipv6 failed will retry with local dns ipv4 " + this.strategys.toString(), session2.mSeq, "reqSeq", str);
                    }
                }
                if (!z5 && GlobalAppRuntimeInfo.isAppBackground() && this.connInfo.getConnType().isHTTP3()) {
                    ListIterator<ConnInfo> listIterator4 = this.strategys.listIterator();
                    while (listIterator4.hasNext()) {
                        if (listIterator4.next().getConnType().isHTTP3()) {
                            listIterator4.remove();
                        }
                    }
                }
                ALog.m356e("awcn.SessionRequest", "[bg_to_fg_cell][SessionOpt] Connect failed!!! start", this.connInfo.getSeq(), "host", SessionRequest.this.getHost(), "isSessionOptEnable", Boolean.valueOf(AwcnConfig.isSessionOptEnable()), "isBgSocketFail", Boolean.valueOf(z6), "strategys", this.strategys, "isComplex", Boolean.valueOf(session2.isComplex), "errorcode", Integer.valueOf(i2), "reqSeq", str);
                if (!z5) {
                    ListIterator<ConnInfo> listIterator5 = this.strategys.listIterator();
                    int iDetectHttp3Status = Http3ConnectionDetector.detectHttp3Status();
                    String uniqueId = NetworkStatusHelper.getUniqueId(NetworkStatusHelper.getStatus());
                    boolean zIsHttp3Enable = AwcnConfig.isHttp3Enable();
                    while (listIterator5.hasNext()) {
                        ConnInfo next = listIterator5.next();
                        if ((next.getConnType().equals(this.connInfo.getConnType()) && next.getPort() == this.connInfo.getPort() && next.getIp().equalsIgnoreCase(this.connInfo.getIp())) || (next.getConnType().isHTTP3() && (!zIsHttp3Enable || iDetectHttp3Status == 0))) {
                            listIterator5.remove();
                            ALog.m356e("awcn.SessionRequest", "[SessionOpt] Connect failed!!! remove connInfo!!", this.connInfo.getSeq(), "host", SessionRequest.this.getHost(), "connInfo", this.connInfo, "detectHttp3Status", Integer.valueOf(iDetectHttp3Status), "uniqueId", uniqueId, "isHttp3Enable", Boolean.valueOf(zIsHttp3Enable), "reqSeq", str);
                        }
                    }
                    ALog.m356e("awcn.SessionRequest", "[SessionOpt] Connect failed!!! end", this.connInfo.getSeq(), "host", SessionRequest.this.getHost(), "strategys", this.strategys, "isComplex", Boolean.valueOf(session2.isComplex), "reqSeq", str);
                    if (session2.isNetworkStatusChangeDeprecated) {
                        this.strategys = SessionRequest.this.getConnInfoList(SessionRequest.this.getAvailStrategy(session.getConnType().getType(), session.getConnType().getProtocolType(), this.connInfo.getSeq(), SessionRequest.this.isForceCellular, this.stat), this.connInfo.getSeq());
                        ALog.m356e("awcn.SessionRequest", "[network status opt] onFailed! strategys update!", this.connInfo.getSeq(), "host", SessionRequest.this.getHost(), "strategys", this.strategys, "reqSeq", str);
                    }
                }
                if (this.strategys.isEmpty()) {
                    SessionRequest.this.finish(session2.isMultiSession);
                    SessionRequest.this.commitFail(session2, i, i2);
                    synchronized (SessionRequest.this.callbackTaskMap) {
                        try {
                            for (Map.Entry entry2 : SessionRequest.this.callbackTaskMap.entrySet()) {
                                SessionGetWaitTimeoutTask sessionGetWaitTimeoutTask2 = (SessionGetWaitTimeoutTask) entry2.getValue();
                                if (sessionGetWaitTimeoutTask2.isFinish.compareAndSet(false, true)) {
                                    ThreadPoolExecutorFactory.removeScheduleTask(sessionGetWaitTimeoutTask2);
                                    ((SessionGetCallback) entry2.getKey()).onSessionGetFail();
                                }
                            }
                            SessionRequest.this.callbackTaskMap.clear();
                        } finally {
                        }
                    }
                    return;
                }
                ConnInfo connInfoRemove = this.strategys.remove(0);
                boolean z10 = AwcnConfig.isMultiConnectOpened() && AwcnConfig.isHostInMultiConnectWhiteList(SessionRequest.this.mRealHost);
                SessionRequest sessionRequest2 = SessionRequest.this;
                String str3 = session2.mSeq;
                SessionParamStat sessionParamStat4 = this.stat;
                String str4 = sessionParamStat4 == null ? "" : sessionParamStat4.req;
                if (sessionParamStat4 == null || sessionParamStat4.forceCellType != 1) {
                    z = false;
                    z2 = false;
                } else {
                    z = false;
                    z2 = true;
                }
                sessionRequest2.updateForceCell(str3, str4, z2, z);
                if (session2.isComplex) {
                    SessionRequest sessionRequest3 = SessionRequest.this;
                    Context context = this.context;
                    sessionRequest3.createComplexSession(context, connInfoRemove, sessionRequest3.new ConnCb(context, this.strategys, connInfoRemove, this.stat), connInfoRemove.getSeq(), z10, this.stat);
                } else {
                    SessionRequest sessionRequest4 = SessionRequest.this;
                    Context context2 = this.context;
                    sessionRequest4.createSession(context2, connInfoRemove, sessionRequest4.new ConnCb(context2, this.strategys, connInfoRemove, this.stat), connInfoRemove.getSeq(), z10, 0, null, this.stat);
                }
            }
        }

        @Override // anet.channel.SessionRequest.IConnCb
        public void onSuccess(Session session, long j) {
            SessionParamStat sessionParamStat = this.stat;
            String str = sessionParamStat == null ? "" : sessionParamStat.req;
            boolean z = sessionParamStat != null && sessionParamStat.isRetry;
            ALog.m354d("awcn.SessionRequest", "Connect Success", this.connInfo.getSeq(), "session", session, "host", SessionRequest.this.getHost(), "reqSeq", str, TLogEventConst.PARAM_IS_RETRY, Boolean.valueOf(z));
            try {
                try {
                } catch (Exception e) {
                    ALog.m355e("awcn.SessionRequest", "[onSuccess]:", this.connInfo.getSeq(), e, new Object[0]);
                }
                if (SessionRequest.this.isToClose) {
                    SessionRequest.this.isToClose = false;
                    session.close(false, "isToClose");
                    return;
                }
                if (!AwcnConfig.isComplexConnectEnable() || ((SessionRequest.this.isSuccess.compareAndSet(false, true) && SessionRequest.this.mConnecting.get()) || session.isCreated || (AwcnConfig.isMultiConnectOpened() && AwcnConfig.isHostInMultiConnectWhiteList(SessionRequest.this.mRealHost)))) {
                    ALog.m356e("awcn.SessionRequest", "session connect Success", session.mSeq, "reqSeq", str, TLogEventConst.PARAM_IS_RETRY, Boolean.valueOf(z));
                    if (z) {
                        SessionRequest.this.retryReqSessionPool.add(SessionRequest.this, session);
                    } else {
                        SessionRequest.this.sessionPool.add(SessionRequest.this, session);
                    }
                    if (session.pubKeyMode == 0) {
                        SessionRequest.this.isGetPubKeyFail.set(false);
                        ALog.m356e("awcn.SessionRequest", "[pubKey] session isGetPubKeyFail Success", session.mSeq, "reqSeq", str);
                    }
                    SessionRequest.this.commitSuccess(session);
                    synchronized (SessionRequest.this.callbackTaskMap) {
                        try {
                            for (Map.Entry entry : SessionRequest.this.callbackTaskMap.entrySet()) {
                                SessionGetWaitTimeoutTask sessionGetWaitTimeoutTask = (SessionGetWaitTimeoutTask) entry.getValue();
                                if (sessionGetWaitTimeoutTask.isFinish.compareAndSet(false, true)) {
                                    ThreadPoolExecutorFactory.removeScheduleTask(sessionGetWaitTimeoutTask);
                                    ((SessionGetCallback) entry.getKey()).onSessionGetSuccess(session);
                                }
                            }
                            SessionRequest.this.callbackTaskMap.clear();
                        } finally {
                        }
                    }
                    if (session.isComplex) {
                        if (SessionRequest.this.connectingSession != null && !SessionRequest.this.connectingSession.isAvailable()) {
                            SessionRequest.this.connectingSession.mSessionStat.isReported = false;
                            SessionRequest.this.connectingSession.close(false, "session_already_true");
                            ALog.m356e("awcn.SessionRequest", "Complex session is success, cancel connectingSession !", session.mSeq, "host", SessionRequest.this.mRealHost, "reqSeq", str);
                        }
                    } else if (SessionRequest.this.complexFuture != null && !SessionRequest.this.complexFuture.isDone()) {
                        SessionRequest.this.complexFuture.cancel(true);
                        SessionRequest.this.complexFuture = null;
                        ALog.m356e("awcn.SessionRequest", " session is success, remove complex task !", session.mSeq, "host", SessionRequest.this.mRealHost, "reqSeq", str);
                    } else if (SessionRequest.this.connectingComplexSession != null && !SessionRequest.this.connectingComplexSession.isAvailable()) {
                        SessionRequest.this.connectingComplexSession.mSessionStat.isReported = false;
                        SessionRequest.this.connectingComplexSession.close(false, "session_already_true");
                        ALog.m356e("awcn.SessionRequest", " session is success, cancel complex session !", session.mSeq, "host", SessionRequest.this.mRealHost, "reqSeq", str);
                    }
                } else {
                    ALog.m356e("awcn.SessionRequest", "session connect already finish", session.mSeq, "reqSeq", str);
                    session.close(false, "session_already_finish");
                }
            } finally {
                SessionRequest.this.finish(session.isMultiSession);
            }
        }

        @Override // anet.channel.SessionRequest.IConnCb
        public void onDisConnect(Session session, long j, int i, int i2) {
            final Session session2;
            int accsReconnectionDelayPeriod;
            SessionParamStat sessionParamStat = this.stat;
            String str = sessionParamStat == null ? "" : sessionParamStat.req;
            boolean z = sessionParamStat != null && sessionParamStat.isRetry;
            boolean zIsAppBackground = GlobalAppRuntimeInfo.isAppBackground();
            boolean z2 = session.isNetworkStatusChangeDeprecated;
            ALog.m356e("awcn.SessionRequest", "Connect Disconnect", this.connInfo.getSeq(), "session", session, "host", SessionRequest.this.getHost(), "appIsBg", Boolean.valueOf(zIsAppBackground), "isHandleFinish", Boolean.valueOf(this.isHandleFinish), "isNetworkStatusSession", Boolean.valueOf(z2), "autoReCreate", Boolean.valueOf(session.autoReCreate), "reqSeq", str, TLogEventConst.PARAM_IS_RETRY, Boolean.valueOf(z));
            if (z) {
                session2 = session;
                SessionRequest.this.retryReqSessionPool.remove(SessionRequest.this, session2);
            } else {
                session2 = session;
                SessionRequest.this.sessionPool.remove(SessionRequest.this, session2);
            }
            if (this.isHandleFinish) {
                return;
            }
            this.isHandleFinish = true;
            if (session2.autoReCreate) {
                if (zIsAppBackground && (SessionRequest.this.sessionInfo == null || !SessionRequest.this.sessionInfo.isAccs || AwcnConfig.isAccsSessionCreateForbiddenInBg())) {
                    ALog.m356e("awcn.SessionRequest", "[onDisConnect]app background, don't Recreate", this.connInfo.getSeq(), "session", session2, "reqSeq", str);
                    return;
                }
                if (NetworkStatusHelper.isConnected()) {
                    try {
                        if (SessionRequest.this.sessionPool.getSession(SessionRequest.this, SessionType.LONG_LINK, ProtocolType.ALL, this.stat) == null) {
                            if (SessionRequest.this.sessionInfo == null || !SessionRequest.this.sessionInfo.isAccs) {
                                accsReconnectionDelayPeriod = z2 ? 0 : 10000;
                            } else {
                                accsReconnectionDelayPeriod = AwcnConfig.getAccsReconnectionDelayPeriod();
                            }
                            ALog.m356e("awcn.SessionRequest", "[bg_to_fg_cell] session disconnected, try to recreate session.", this.connInfo.getSeq(), "delay period ", Integer.valueOf(accsReconnectionDelayPeriod), "isNetworkStatusSession", Boolean.valueOf(z2), "reqSeq", str, "errorcode", Integer.valueOf(i2), "isSessionOptEnable", Boolean.valueOf(AwcnConfig.isSessionOptEnable()));
                            final SessionParamStat sessionParamStat2 = this.stat;
                            ThreadPoolExecutorFactory.submitScheduledTask(new Runnable() { // from class: anet.channel.SessionRequest.ConnCb.1
                                @Override // java.lang.Runnable
                                public void run() {
                                    try {
                                        ConnCb connCb = ConnCb.this;
                                        SessionRequest.this.start(connCb.context, session2.getConnType().getType(), session2.getConnType().getProtocolType(), SessionSeq.createSequenceNo(SessionRequest.this.sessionCenter.seqNum), null, 0L, sessionParamStat2);
                                    } catch (Exception unused) {
                                    }
                                }
                            }, (long) (Math.random() * ((double) accsReconnectionDelayPeriod)), TimeUnit.MILLISECONDS);
                            return;
                        }
                        ALog.m356e("awcn.SessionRequest", "[onDisConnect]already have other session.", this.connInfo.getSeq(), "reqSeq", str);
                        return;
                    } catch (Exception e) {
                        ALog.m356e("awcn.SessionRequest", "session disconnected, fail=" + e.toString(), this.connInfo.getSeq(), "reqSeq", str);
                        return;
                    }
                }
                ALog.m356e("awcn.SessionRequest", "[onDisConnect]no network, don't Recreate", this.connInfo.getSeq(), "session", session2, "reqSeq", str);
            }
        }
    }

    public final void commitSuccess(Session session) {
        AlarmObject alarmObject = new AlarmObject();
        alarmObject.module = "networkPrefer";
        alarmObject.modulePoint = "policy";
        alarmObject.arg = this.mHost;
        alarmObject.isSuccess = true;
        AppMonitor.getInstance().commitAlarm(alarmObject);
        this.connStat.syncValueFromSession(session);
        SessionConnStat sessionConnStat = this.connStat;
        sessionConnStat.ret = 1;
        sessionConnStat.totalTime = System.currentTimeMillis() - this.connStat.start;
        SessionConnStat sessionConnStat2 = this.connStat;
        sessionConnStat2.isComplex = session.mSessionStat.isComplex;
        sessionConnStat2.isCreated = session.isCreated;
        SessionInfo sessionInfo = this.sessionInfo;
        if (sessionInfo != null && sessionInfo.isAccs) {
            List<Session> availableSessions = this.sessionPool.getAvailableSessions(this);
            this.connStat.sessionCount = availableSessions != null ? availableSessions.size() : 0;
            ALog.m356e("awcn.SessionRequest", "[commitSuccess]", session.mSeq, MUSMonitor.MODULE_MEASURE_KEY_COUNT, Integer.valueOf(this.connStat.sessionCount));
        }
        INetworkAnalysis networkAnalysis = NetworkAnalysis.getInstance();
        SessionConnStat sessionConnStat3 = this.connStat;
        networkAnalysis.createConnectCount(sessionConnStat3.host, sessionConnStat3.f143ip, sessionConnStat3.protocolType);
        AppMonitor.getInstance().commitStat(this.connStat);
    }

    public final void commitFail(Session session, int i, int i2) {
        if (256 == i) {
            AlarmObject alarmObject = new AlarmObject();
            alarmObject.module = "networkPrefer";
            alarmObject.modulePoint = "policy";
            alarmObject.arg = this.mHost;
            alarmObject.errorCode = String.valueOf(i2);
            alarmObject.isSuccess = false;
            AppMonitor.getInstance().commitAlarm(alarmObject);
            SessionConnStat sessionConnStat = this.connStat;
            sessionConnStat.ret = 0;
            sessionConnStat.appendErrorTrace(i2);
            this.connStat.errorCode = String.valueOf(i2);
            this.connStat.totalTime = System.currentTimeMillis() - this.connStat.start;
            this.connStat.syncValueFromSession(session);
            SessionConnStat sessionConnStat2 = this.connStat;
            SessionStatistic sessionStatistic = session.mSessionStat;
            sessionConnStat2.isComplex = sessionStatistic.isComplex;
            if (!sessionStatistic.isReported) {
                sessionConnStat2.ret = 2;
            }
            AppMonitor.getInstance().commitStat(this.connStat);
        }
    }

    public final List<IConnStrategy> getAvailStrategy(int i, int i2, String str, boolean z, SessionParamStat sessionParamStat) {
        boolean zIsIpv6DowngradeWhiteList;
        boolean z2;
        boolean z3;
        List<IConnStrategy> connStrategyListByHost = Collections.EMPTY_LIST;
        try {
            HttpUrl httpUrl = HttpUrl.parse(getHost());
            if (httpUrl == null) {
                return connStrategyListByHost;
            }
            connStrategyListByHost = StrategyCenter.getInstance().getConnStrategyListByHost(httpUrl.host(), z);
            int i3 = 1;
            if (connStrategyListByHost.isEmpty()) {
                zIsIpv6DowngradeWhiteList = false;
                z2 = false;
            } else {
                boolean zEqualsIgnoreCase = "https".equalsIgnoreCase(httpUrl.scheme());
                boolean z4 = Inet64Util.isIPv4OnlyNetwork() || Ipv6Detector.detectIpv6Status() == 0;
                boolean z5 = Inet64Util.isIPv6OnlyNetwork() && Ipv6Detector.detectIpv6Status() == 1;
                ListIterator<IConnStrategy> listIterator = connStrategyListByHost.listIterator();
                zIsIpv6DowngradeWhiteList = AwcnConfig.isIpv6DowngradeWhiteList(getRealHost());
                z2 = false;
                while (listIterator.hasNext()) {
                    IConnStrategy next = listIterator.next();
                    ConnType connTypeValueOf = ConnType.valueOf(next.getProtocol());
                    if (connTypeValueOf != null) {
                        if (connTypeValueOf.isSSL() != zEqualsIgnoreCase) {
                            listIterator.remove();
                        } else if (z4 && Utils.isIPV6Address(next.getIp())) {
                            listIterator.remove();
                        } else if (z5 && Utils.isIPV4Address(next.getIp())) {
                            listIterator.remove();
                        } else {
                            if (zIsIpv6DowngradeWhiteList && i == SessionType.SHORT_LINK && next.getIpSource() == i3 && Utils.isIPV6Address(next.getIp())) {
                                String str2 = "[Ipv6_H3] [getAvailStrategy] isIpv6Downgrade true, host=" + httpUrl.host();
                                z3 = zEqualsIgnoreCase;
                                Object[] objArr = new Object[4];
                                objArr[0] = "strategy";
                                objArr[1] = next;
                                objArr[2] = "reqSeq";
                                objArr[3] = sessionParamStat == null ? "" : sessionParamStat.req;
                                ALog.m356e("awcn.SessionRequest", str2, str, objArr);
                                listIterator.remove();
                            } else {
                                z3 = zEqualsIgnoreCase;
                                if (sessionParamStat != null && sessionParamStat.isRetry) {
                                    SessionParamStat.UseRetryType useRetryType = sessionParamStat.retryType;
                                    if ((useRetryType == SessionParamStat.UseRetryType.SHORT_LINK && i != SessionType.SHORT_LINK) || ((useRetryType == SessionParamStat.UseRetryType.LONG_LINK && i != SessionType.LONG_LINK) || ((useRetryType == SessionParamStat.UseRetryType.AMDC_LONG_LINK && (i != SessionType.LONG_LINK || next.getIpSource() != 0)) || (sessionParamStat.retryType == SessionParamStat.UseRetryType.VALID_AMDC_LONG_LINK && (i != SessionType.LONG_LINK || next.getIpSource() != 0 || isStrategyInvalid(next, str)))))) {
                                        listIterator.remove();
                                        ALog.m356e("awcn.SessionRequest", "[retry opt] [getAvailStrategy]  retryType not match, host=" + httpUrl.host(), str, "strategy", next, "reqSeq", sessionParamStat.req, "retryType", Integer.valueOf(sessionParamStat.retryType.ordinal()), "sessionType", Integer.valueOf(i));
                                    }
                                } else if ((i != SessionType.ALL && connTypeValueOf.getType() != i) || (i2 != ProtocolType.ALL && connTypeValueOf.getProtocolType() != i2)) {
                                    listIterator.remove();
                                    z2 = true;
                                }
                            }
                            zEqualsIgnoreCase = z3;
                            i3 = 1;
                        }
                        z3 = zEqualsIgnoreCase;
                        zEqualsIgnoreCase = z3;
                        i3 = 1;
                    }
                }
            }
            if (AwcnConfig.isShortLinkConnectEnable() && sessionParamStat != null) {
                if (!connStrategyListByHost.isEmpty() || z2) {
                    sessionParamStat.isNoStrategy = false;
                } else {
                    sessionParamStat.isNoStrategy = true;
                }
            }
            String str3 = "[Ipv6_H3] [getAvailStrategy] host=" + httpUrl.host();
            Object[] objArr2 = new Object[14];
            objArr2[0] = "strategies";
            boolean z6 = true;
            objArr2[1] = connStrategyListByHost;
            objArr2[2] = "sessionRequest";
            objArr2[3] = Integer.valueOf(this.hashCode);
            objArr2[4] = "reqSeq";
            objArr2[5] = sessionParamStat == null ? "" : sessionParamStat.req;
            objArr2[6] = TLogEventConst.PARAM_IS_RETRY;
            objArr2[7] = Boolean.valueOf(sessionParamStat != null && sessionParamStat.isRetry);
            objArr2[8] = "isNoStrategy";
            if (sessionParamStat == null || !sessionParamStat.isNoStrategy) {
                z6 = false;
            }
            objArr2[9] = Boolean.valueOf(z6);
            objArr2[10] = "isShortLinkConnectEnable";
            objArr2[11] = Boolean.valueOf(AwcnConfig.isShortLinkConnectEnable());
            objArr2[12] = "isIpv6Downgrade";
            objArr2[13] = Boolean.valueOf(zIsIpv6DowngradeWhiteList);
            ALog.m356e("awcn.SessionRequest", str3, str, objArr2);
        } catch (Throwable th) {
            ALog.m355e("awcn.SessionRequest", "", str, th, new Object[0]);
        }
        return connStrategyListByHost;
    }

    public final boolean isStrategyInvalid(IConnStrategy iConnStrategy, String str) {
        boolean z;
        try {
        } catch (Throwable th) {
            th = th;
            z = false;
        }
        if (iConnStrategy == null) {
            ALog.m356e("awcn.SessionRequest", "[retry opt] strategy is null, isStrategyInvalid = false ", str, new Object[0]);
            return false;
        }
        Map<String, Object> commonInfo = iConnStrategy.getCommonInfo();
        if (commonInfo != null) {
            boolean zEqualsIgnoreCase = "true".equalsIgnoreCase((String) commonInfo.get("isStrategyInvalid"));
            try {
                ALog.m356e("awcn.SessionRequest", "[retry opt] isStrategyInvalid = " + zEqualsIgnoreCase, str, new Object[0]);
                return zEqualsIgnoreCase;
            } catch (Throwable th2) {
                z = zEqualsIgnoreCase;
                th = th2;
                ALog.m356e("awcn.SessionRequest", "[retry opt] isStrategyInvalid error = " + th.toString(), str, new Object[0]);
                ALog.m356e("awcn.SessionRequest", "[retry opt] final isStrategyInvalid = " + z, str, new Object[0]);
                return z;
            }
        }
        z = false;
        ALog.m356e("awcn.SessionRequest", "[retry opt] final isStrategyInvalid = " + z, str, new Object[0]);
        return z;
    }

    public final List<ConnInfo> getConnInfoList(List<IConnStrategy> list, String str) {
        if (list == null || list.isEmpty()) {
            return Collections.EMPTY_LIST;
        }
        ArrayList arrayList = new ArrayList();
        this.isContainHttp3 = false;
        int i = 0;
        for (int i2 = 0; i2 < list.size(); i2++) {
            IConnStrategy iConnStrategy = list.get(i2);
            int retryTimes = iConnStrategy.getRetryTimes();
            for (int i3 = 0; i3 <= retryTimes; i3++) {
                i++;
                ConnInfo connInfo = new ConnInfo(getHost(), str + "_" + i, iConnStrategy);
                connInfo.retryTime = i3;
                connInfo.maxRetryTime = retryTimes;
                arrayList.add(connInfo);
                if (connInfo.getConnType().isHTTP3()) {
                    this.isContainHttp3 = true;
                }
            }
        }
        return arrayList;
    }

    public final void createMultiSession(Context context, List<ConnInfo> list, SessionParamStat sessionParamStat) {
        try {
            int i = GlobalAppRuntimeInfo.getSessionIndex(this.mRealHost) == 1 ? 2 : 1;
            if (list != null && !list.isEmpty()) {
                ConnInfo connInfoRemove = list.remove(0);
                createSession(context, connInfoRemove, new ConnCb(context, list, connInfoRemove, sessionParamStat), connInfoRemove.getSeq(), true, i, null, sessionParamStat);
            }
        } catch (Throwable th) {
            ALog.m356e("awcn.SessionRequest", "[multiConnect] [createMultiSession] fail = " + th.toString(), null, new Object[0]);
        }
    }

    public void createOneSession(Session session, int i, int i2, final String str) {
        if (AwcnConfig.isMultiConnectOpened() && AwcnConfig.isHostInMultiConnectWhiteList(this.mRealHost)) {
            try {
                int i3 = 2;
                if (!this.mOneCreating.get()) {
                    this.mOneCreating.set(true);
                    ALog.m356e("awcn.SessionRequest", "[multiConnect] only one session [" + session.toString() + "], to createOneSession", str, new Object[0]);
                    updateForceCell(str, "", session.forceCellular, false);
                    List<IConnStrategy> availStrategy = getAvailStrategy(i, i2, str, this.isForceCellular, null);
                    if (availStrategy.isEmpty()) {
                        this.mOneCreating.set(false);
                        ALog.m356e("awcn.SessionRequest", "[multiConnect] [createOneSession] no avalible strategy, can't create session", str, "host", this.mHost);
                        return;
                    }
                    List<ConnInfo> connInfoList = getConnInfoList(availStrategy, str);
                    ConnInfo connInfoRemove = connInfoList.remove(0);
                    Context context = GlobalAppRuntimeInfo.getContext();
                    if (session.countIndex.get() != 1) {
                        i3 = 1;
                    }
                    createSession(context, connInfoRemove, new ConnCb(context, connInfoList, connInfoRemove, null), connInfoRemove.getSeq(), true, i3, new IOneSessionConnCb() { // from class: anet.channel.SessionRequest.1
                        @Override // anet.channel.SessionRequest.IOneSessionConnCb
                        public void onCreateSessionFinish() {
                            SessionRequest.this.mOneCreating.set(false);
                            ALog.m356e("awcn.SessionRequest", "[multiConnect] [createOneSession] onCreateSessionFinish", str, "host", SessionRequest.this.mHost, "sessionModel");
                        }
                    }, null);
                    return;
                }
                ALog.m356e("awcn.SessionRequest", "[multiConnect] [createOneSession] creating session", str, "host", this.mHost);
            } catch (Throwable th) {
                this.mOneCreating.set(false);
                ALog.m356e("awcn.SessionRequest", "[multiConnect] [createOneSession] fail = " + th.toString(), str, "host", this.mHost);
            }
        }
    }

    public final TnetSpdySession createTnetSpdySession(Context context, ConnInfo connInfo, String str, boolean z, int i) {
        ConnType connType = connInfo.getConnType();
        if (context == null || connType.isHttpType()) {
            return null;
        }
        TnetSpdySession tnetSpdySession = new TnetSpdySession(context, connInfo);
        tnetSpdySession.setForceCellular(this.isForceCellular);
        tnetSpdySession.initConfig(this.sessionCenter.config);
        SessionInfo sessionInfo = this.sessionCenter.attributeManager.getSessionInfo(this.mRealHost);
        this.sessionInfo = sessionInfo;
        tnetSpdySession.initSessionInfo(sessionInfo);
        tnetSpdySession.setTnetPublicKey(this.sessionCenter.attributeManager.getPublicKey(this.mRealHost));
        if (this.isGetPubKeyFail.get()) {
            tnetSpdySession.forcePubKeyMode.set(1);
        }
        IStrategyInstance strategyCenter = StrategyCenter.getInstance();
        tnetSpdySession.mSessionStat.xqcConnEnv += "-isStrategyExistHttp3=" + strategyCenter.isContainHttp3() + "-isContainHttp3=" + this.isContainHttp3;
        if (z) {
            GlobalAppRuntimeInfo.updateSessionIndex(str, this.mRealHost);
        }
        if (i > 0) {
            tnetSpdySession.mSeq += "_" + i;
            tnetSpdySession.countIndex.set(i);
        }
        if (!connType.isHTTP3()) {
            return tnetSpdySession;
        }
        tnetSpdySession.detectHttp3Status = strategyCenter.getDetectHttp3Status();
        return tnetSpdySession;
    }

    public final int getCreateTnetSpdySessionType(TnetSpdySession tnetSpdySession, Context context, ConnInfo connInfo, String str, boolean z, IConnCb iConnCb, IOneSessionConnCb iOneSessionConnCb, SessionParamStat sessionParamStat) {
        Session httpSession = tnetSpdySession == null ? new HttpSession(context, connInfo) : tnetSpdySession;
        httpSession.setForceCellular(this.isForceCellular);
        if (z && this.connectingSession != null) {
            this.connectingMultiSession = httpSession;
            this.connectingMultiSession.isMultiSession = true;
            Object[] objArr = new Object[18];
            objArr[0] = "Host";
            objArr[1] = getHost();
            objArr[2] = "Type";
            objArr[3] = connInfo.getConnType();
            objArr[4] = "IP";
            objArr[5] = connInfo.getIp();
            objArr[6] = "Port";
            objArr[7] = Integer.valueOf(connInfo.getPort());
            objArr[8] = "heartbeat";
            objArr[9] = Integer.valueOf(connInfo.getHeartbeat());
            objArr[10] = "session";
            objArr[11] = this.connectingMultiSession;
            objArr[12] = "enableMultiConn";
            objArr[13] = Boolean.valueOf(z);
            objArr[14] = "forcePubKeyMode";
            objArr[15] = this.connectingMultiSession != null ? this.connectingMultiSession.forcePubKeyMode : -2;
            objArr[16] = "reqSeq";
            objArr[17] = sessionParamStat == null ? "" : sessionParamStat.req;
            ALog.m356e("awcn.SessionRequest", "[pubKey] [SessionOpt][connectingMutilSession] create connection...", str, objArr);
            registerEvent(this.connectingMultiSession, iConnCb, System.currentTimeMillis(), str, iOneSessionConnCb, sessionParamStat);
            return 1;
        }
        this.connectingSession = httpSession;
        Object[] objArr2 = new Object[18];
        objArr2[0] = "Host";
        objArr2[1] = getHost();
        objArr2[2] = "Type";
        objArr2[3] = connInfo.getConnType();
        objArr2[4] = "IP";
        objArr2[5] = connInfo.getIp();
        objArr2[6] = "Port";
        objArr2[7] = Integer.valueOf(connInfo.getPort());
        objArr2[8] = "heartbeat";
        objArr2[9] = Integer.valueOf(connInfo.getHeartbeat());
        objArr2[10] = "session";
        objArr2[11] = this.connectingSession;
        objArr2[12] = "enableMultiConn";
        objArr2[13] = Boolean.valueOf(z);
        objArr2[14] = "forcePubKeyMode";
        objArr2[15] = this.connectingSession != null ? this.connectingSession.forcePubKeyMode : -2;
        objArr2[16] = "reqSeq";
        objArr2[17] = sessionParamStat == null ? "" : sessionParamStat.req;
        ALog.m356e("awcn.SessionRequest", "[pubKey] [SessionOpt][connectingSession] create connection...", str, objArr2);
        registerEvent(this.connectingSession, iConnCb, System.currentTimeMillis(), str, iOneSessionConnCb, sessionParamStat);
        return 2;
    }

    public final void sessionConnect(TnetSpdySession tnetSpdySession, ConnInfo connInfo, int i) {
        if (i == 1) {
            this.connectingMultiSession.connect();
        } else {
            this.connectingSession.connect();
        }
        SessionConnStat sessionConnStat = this.connStat;
        sessionConnStat.retryTimes++;
        sessionConnStat.startConnect = System.currentTimeMillis();
        if (tnetSpdySession != null) {
            this.connStat.xquicErrorCode = tnetSpdySession.getErrorCode();
            this.connStat.putExtra("tnetExternStat", tnetSpdySession.getTnetExternStatMsg());
        }
        SessionConnStat sessionConnStat2 = this.connStat;
        if (sessionConnStat2.retryTimes == 0) {
            sessionConnStat2.putExtra("firstIp", connInfo.getIp());
            IConnStrategy iConnStrategy = connInfo.strategy;
            if (iConnStrategy != null) {
                this.connStat.firstIpType = iConnStrategy.getIpType();
            }
        }
    }

    public final void createSession(Context context, ConnInfo connInfo, IConnCb iConnCb, String str, boolean z, int i, IOneSessionConnCb iOneSessionConnCb, SessionParamStat sessionParamStat) {
        TnetSpdySession tnetSpdySession;
        Session httpSession;
        ConnType connType = connInfo.getConnType();
        if (context != null && !connType.isHttpType()) {
            TnetSpdySession tnetSpdySession2 = new TnetSpdySession(context, connInfo);
            tnetSpdySession2.setForceCellular(this.isForceCellular);
            tnetSpdySession2.initConfig(this.sessionCenter.config);
            SessionInfo sessionInfo = this.sessionCenter.attributeManager.getSessionInfo(this.mRealHost);
            this.sessionInfo = sessionInfo;
            tnetSpdySession2.initSessionInfo(sessionInfo);
            tnetSpdySession2.setTnetPublicKey(this.sessionCenter.attributeManager.getPublicKey(this.mRealHost));
            if (this.isGetPubKeyFail.get()) {
                tnetSpdySession2.forcePubKeyMode.set(1);
            }
            IStrategyInstance strategyCenter = StrategyCenter.getInstance();
            tnetSpdySession2.mSessionStat.xqcConnEnv += "-isStrategyExistHttp3=" + strategyCenter.isContainHttp3() + "-isContainHttp3=" + this.isContainHttp3;
            if (z) {
                GlobalAppRuntimeInfo.updateSessionIndex(str, this.mRealHost);
            }
            if (i > 0) {
                tnetSpdySession2.mSeq += "_" + i;
                tnetSpdySession2.countIndex.set(i);
            }
            if (connType.isHTTP3()) {
                tnetSpdySession2.detectHttp3Status = strategyCenter.getDetectHttp3Status();
            }
            tnetSpdySession = tnetSpdySession2;
            httpSession = tnetSpdySession2;
        } else {
            tnetSpdySession = null;
            httpSession = new HttpSession(context, connInfo);
        }
        httpSession.setForceCellular(this.isForceCellular);
        if (z && this.connectingSession != null) {
            this.connectingMultiSession = httpSession;
            this.connectingMultiSession.isMultiSession = true;
            Object[] objArr = new Object[18];
            objArr[0] = "Host";
            objArr[1] = getHost();
            objArr[2] = "Type";
            objArr[3] = connInfo.getConnType();
            objArr[4] = "IP";
            objArr[5] = connInfo.getIp();
            objArr[6] = "Port";
            objArr[7] = Integer.valueOf(connInfo.getPort());
            objArr[8] = "heartbeat";
            objArr[9] = Integer.valueOf(connInfo.getHeartbeat());
            objArr[10] = "session";
            objArr[11] = this.connectingMultiSession;
            objArr[12] = "enableMultiConn";
            objArr[13] = Boolean.valueOf(z);
            objArr[14] = "forcePubKeyMode";
            objArr[15] = this.connectingMultiSession != null ? this.connectingMultiSession.forcePubKeyMode : -2;
            objArr[16] = "reqSeq";
            objArr[17] = sessionParamStat == null ? "" : sessionParamStat.req;
            ALog.m356e("awcn.SessionRequest", "[pubKey] [SessionOpt][connectingMutilSession] create connection...", str, objArr);
            registerEvent(this.connectingMultiSession, iConnCb, System.currentTimeMillis(), str, iOneSessionConnCb, sessionParamStat);
            this.connectingMultiSession.connect();
        } else {
            this.connectingSession = httpSession;
            Object[] objArr2 = new Object[18];
            objArr2[0] = "Host";
            objArr2[1] = getHost();
            objArr2[2] = "Type";
            objArr2[3] = connInfo.getConnType();
            objArr2[4] = "IP";
            objArr2[5] = connInfo.getIp();
            objArr2[6] = "Port";
            objArr2[7] = Integer.valueOf(connInfo.getPort());
            objArr2[8] = "heartbeat";
            objArr2[9] = Integer.valueOf(connInfo.getHeartbeat());
            objArr2[10] = "session";
            objArr2[11] = this.connectingSession;
            objArr2[12] = "enableMultiConn";
            objArr2[13] = Boolean.valueOf(z);
            objArr2[14] = "forcePubKeyMode";
            objArr2[15] = this.connectingSession != null ? this.connectingSession.forcePubKeyMode : -2;
            objArr2[16] = "reqSeq";
            objArr2[17] = sessionParamStat == null ? "" : sessionParamStat.req;
            ALog.m356e("awcn.SessionRequest", "[pubKey] [SessionOpt][connectingSession] create connection...", str, objArr2);
            registerEvent(this.connectingSession, iConnCb, System.currentTimeMillis(), str, iOneSessionConnCb, sessionParamStat);
            this.connectingSession.connect();
        }
        SessionConnStat sessionConnStat = this.connStat;
        sessionConnStat.retryTimes++;
        sessionConnStat.startConnect = System.currentTimeMillis();
        if (tnetSpdySession != null) {
            this.connStat.xquicErrorCode = tnetSpdySession.getErrorCode();
            this.connStat.putExtra("tnetExternStat", tnetSpdySession.getTnetExternStatMsg());
        }
        SessionConnStat sessionConnStat2 = this.connStat;
        if (sessionConnStat2.retryTimes == 0) {
            sessionConnStat2.putExtra("firstIp", connInfo.getIp());
            IConnStrategy iConnStrategy = connInfo.strategy;
            if (iConnStrategy != null) {
                this.connStat.firstIpType = iConnStrategy.getIpType();
            }
        }
    }

    public final void registerEvent(final Session session, final IConnCb iConnCb, final long j, String str, final IOneSessionConnCb iOneSessionConnCb, final SessionParamStat sessionParamStat) {
        if (iConnCb == null) {
            return;
        }
        session.registerEventcb(4095, new EventCb() { // from class: anet.channel.SessionRequest.2
            /* JADX WARN: Removed duplicated region for block: B:53:0x015a A[PHI: r7
  0x015a: PHI (r7v6 anet.channel.Session) = (r7v4 anet.channel.Session), (r7v7 anet.channel.Session) binds: [B:52:0x0158, B:47:0x0145] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Removed duplicated region for block: B:57:0x017d  */
            @Override // anet.channel.entity.EventCb
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public void onEvent(Session session2, int i, Event event) {
                Session session3;
                String str2;
                if (session2 == null) {
                    return;
                }
                SessionParamStat sessionParamStat2 = sessionParamStat;
                String str3 = sessionParamStat2 == null ? "" : sessionParamStat2.req;
                boolean z = sessionParamStat2 != null && sessionParamStat2.isRetry;
                int i2 = event == null ? 0 : event.errorCode;
                String str4 = event != null ? event.errorDetail : "";
                if (i != 2) {
                    if (i == 256) {
                        ALog.m354d("awcn.SessionRequest", null, session2.mSeq, "Session", session2, "EventType", Integer.valueOf(i), "Event", event, "reqSeq", str3);
                        iConnCb.onFailed(session2, j, i, i2);
                        if (iOneSessionConnCb != null) {
                            ALog.m356e("awcn.SessionRequest", "[multiConnect] CONNECT_FAIL --> onCreateSessionFinish", session2.mSeq, "reqSeq", str3);
                            iOneSessionConnCb.onCreateSessionFinish();
                            return;
                        }
                        return;
                    }
                    if (i != 512) {
                        return;
                    }
                    ALog.m354d("awcn.SessionRequest", null, session2.mSeq, "Session", session2, "EventType", Integer.valueOf(i), "Event", event, "reqSeq", str3);
                    if (SessionRequest.this.sessionInfo != null && SessionRequest.this.sessionInfo.isAccs) {
                        List<Session> availableSessions = SessionRequest.this.sessionPool.getAvailableSessions(SessionRequest.this);
                        if (availableSessions == null || availableSessions.isEmpty()) {
                            SessionRequest.this.sendConnectInfoToAccs(session2, 0, null);
                        } else {
                            ALog.m356e("awcn.SessionRequest", "[connected]sessionPool has accs session, will not send msg to accs!", session2.mSeq, "size", Integer.valueOf(availableSessions.size()), "reqSeq", str3);
                        }
                    }
                    iConnCb.onSuccess(session2, j);
                    if (iOneSessionConnCb != null) {
                        ALog.m356e("awcn.SessionRequest", "[multiConnect] AUTH_SUCC --> onCreateSessionFinish", session2.mSeq, "reqSeq", str3);
                        iOneSessionConnCb.onCreateSessionFinish();
                        return;
                    }
                    return;
                }
                int i3 = i2;
                ALog.m356e("awcn.SessionRequest", null, session2.mSeq, "Session", session2, "EventType", Integer.valueOf(i), "Event", event, "reqSeq", str3, TLogEventConst.PARAM_IS_RETRY, Boolean.valueOf(z));
                if (z) {
                    session3 = session2;
                    if (SessionRequest.this.retryReqSessionPool.containsValue(SessionRequest.this, session3)) {
                        iConnCb.onDisConnect(session2, j, i, i3);
                        str2 = "[multiConnect] DISCONNECTED -->";
                    }
                    if (iOneSessionConnCb != null) {
                        ALog.m356e("awcn.SessionRequest", str2 + " onCreateSessionFinish", session3.mSeq, new Object[0]);
                        iOneSessionConnCb.onCreateSessionFinish();
                    }
                    if (SessionRequest.this.sessionInfo != null || !SessionRequest.this.sessionInfo.isAccs || SessionRequest.this.sessionPool.getSession(SessionRequest.this.sessionCenter.getSessionRequest(StringUtils.concatString("https", "://", SessionRequest.this.sessionInfo.host))) != null) {
                        if (SessionRequest.this.sessionInfo == null && SessionRequest.this.sessionInfo.isAccs) {
                            ALog.m356e("awcn.SessionRequest", "[disconnected] sessionPool has accs session, will not send msg to accs!", session3.mSeq, "reqSeq", str3);
                            return;
                        }
                    }
                    SessionRequest.this.sendConnectInfoToAccs(session3, i3, str4);
                    return;
                }
                session3 = session2;
                if (z || !SessionRequest.this.sessionPool.containsValue(SessionRequest.this, session3)) {
                    iConnCb.onFailed(session2, j, i, i3);
                    str2 = "[multiConnect] onFailed -->";
                }
                if (iOneSessionConnCb != null) {
                }
                if (SessionRequest.this.sessionInfo != null) {
                }
                if (SessionRequest.this.sessionInfo == null) {
                }
            }
        });
        session.registerEventcb(1792, new EventCb() { // from class: anet.channel.SessionRequest.3
            @Override // anet.channel.entity.EventCb
            public void onEvent(Session session2, int i, Event event) {
                int i2;
                ALog.m354d("awcn.SessionRequest", "Receive session event", null, "eventType", Integer.valueOf(i));
                ConnEvent connEvent = new ConnEvent();
                if (i == 512) {
                    connEvent.isSuccess = true;
                }
                if (SessionRequest.this.sessionInfo != null) {
                    connEvent.isAccs = SessionRequest.this.sessionInfo.isAccs;
                }
                Session session3 = session;
                connEvent.isTunnel = session3.isTunnel;
                connEvent.isForceCell = session3.forceCellular;
                if (!session2.mSessionStat.isReported) {
                    ALog.m356e("awcn.SessionRequest", "isReported is false!,we will not report to StrategyCenter", session3.mSeq, new Object[0]);
                    return;
                }
                if (AwcnConfig.isBgSocketEnable() && GlobalAppRuntimeInfo.isAppBackground() && event != null && ((i2 = event.errorCode) == -2301 || i2 == -2611)) {
                    ALog.m356e("awcn.SessionRequest", "[bg_socket_opt]no socket read and write permissions in the background！not update strategyCenter", session.mSeq, "errorCode", Integer.valueOf(i2));
                } else {
                    connEvent.useProxyStrategy = session.useProxyStrategy;
                    StrategyCenter.getInstance().notifyConnEvent(session.getRealHost(), session.getConnStrategy(), connEvent);
                }
            }
        });
    }

    public void closeSessions(boolean z, String str) {
        ALog.m354d("awcn.SessionRequest", "closeSessions", this.sessionCenter.seqNum, "host", this.mHost, "autoCreate", Boolean.valueOf(z));
        if (!z && this.connectingSession != null) {
            this.connectingSession.tryNextWhenFail = false;
            this.connectingSession.close(false, str);
            if (this.connectingComplexSession != null) {
                this.connectingComplexSession.tryNextWhenFail = false;
                this.connectingComplexSession.close(false, str);
            }
        }
        List<Session> sessions = this.sessionPool.getSessions(this);
        if (sessions != null) {
            for (Session session : sessions) {
                if (session != null) {
                    session.close(z, str);
                }
            }
        }
    }

    public void checkSession(int i, String str) {
        List<Session> sessions = this.sessionPool.getSessions(this);
        if (sessions == null) {
            return;
        }
        for (Session session : sessions) {
            if (session != null && session.isAvailable()) {
                session.ping(true, i);
                ALog.m356e("awcn.SessionRequest", "[ap] checkSession session=" + session.mSeq, str, "host", session.getRealHost());
            }
        }
    }

    public void checkSessionsAvailable() {
        List<Session> sessions = this.sessionPool.getSessions(this);
        if (sessions != null) {
            String strBuildKey = StringUtils.buildKey("https", this.mRealHost);
            for (Session session : sessions) {
                if (AwcnConfig.isSessionOptEnable() && session != null && session.isAvailable() && NetworkStatusHelper.getStatus().isWifi() && session.getForceCellular()) {
                    this.sessionCenter.handleSession(this.mRealHost, strBuildKey, session, SessionParamStat.UseConnectType.DEF_NIC, null, "bg_to_fg_cell");
                }
                if (session != null && session.isAvailable() && (session.getConnType().isHTTP3() || session.getConnType().isQuic())) {
                    session.ping(true, 1500);
                }
            }
        }
    }

    public void reCreateSession(String str, NetworkStatusHelper.NetworkStatus networkStatus) {
        ALog.m354d("awcn.SessionRequest", "reCreateSession", str, "host", this.mHost);
        ALog.m356e("awcn.SessionRequest", "[handleNetworkStatusSessions]smooth ", this.sessionCenter.seqNum, "host", this.mHost);
        this.sessionCenter.handleSessionNetworkStatus(this.sessionPool.getSessions(this), AwcnConfig.isHttp3NetworkChangeWhiteList(this.mRealHost), networkStatus);
    }

    public void await(long j) throws InterruptedException, TimeoutException {
        ALog.m354d("awcn.SessionRequest", "[await]", null, "timeoutMs", Long.valueOf(j));
        if (j <= 0) {
            return;
        }
        synchronized (this.locked) {
            try {
                long jCurrentTimeMillis = System.currentTimeMillis() + j;
                while (this.mConnecting.get()) {
                    long jCurrentTimeMillis2 = System.currentTimeMillis();
                    if (jCurrentTimeMillis2 >= jCurrentTimeMillis) {
                        break;
                    } else {
                        this.locked.wait(jCurrentTimeMillis - jCurrentTimeMillis2);
                    }
                }
                if (this.mConnecting.get()) {
                    throw new TimeoutException();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public int getConnectingType() {
        Session session = this.connectingSession;
        if (session != null) {
            return session.mConnType.getType();
        }
        return -1;
    }

    public int getConnectingProtocolType() {
        Session session = this.connectingSession;
        if (session != null) {
            return session.mConnType.getProtocolType();
        }
        return -1;
    }

    public final void finish() {
        finish(false);
    }

    public final void finish(boolean z) {
        setConnecting(false, z);
        synchronized (this.locked) {
            this.locked.notifyAll();
        }
    }

    public final void sendConnectInfoToAccs(Session session, int i, String str) {
        sendConnectInfoToAccsByCallBack(session, i, str, true, AwcnConfig.isSendConnectInfoByService());
    }

    public final void sendConnectInfoToAccsByCallBack(Session session, int i, String str, boolean z, boolean z2) {
        SessionInfo sessionInfo = this.sessionInfo;
        if (sessionInfo == null || !sessionInfo.isAccs) {
            return;
        }
        ALog.m356e("awcn.SessionRequest", "sendConnectInfoToAccsByCallBack", null, new Object[0]);
        Intent intent = new Intent(Constants.ACTION_ACCS_CONNECT_INFO);
        intent.putExtra("command", 103);
        intent.putExtra("host", session.getHost());
        intent.putExtra(Constants.KEY_CENTER_HOST, true);
        boolean zIsAvailable = session.isAvailable();
        if (!zIsAvailable) {
            intent.putExtra("errorCode", i);
            intent.putExtra(Constants.KEY_ERROR_DETAIL, str);
        }
        intent.putExtra(Constants.KEY_CONNECT_AVAILABLE, zIsAvailable);
        intent.putExtra(Constants.KEY_TYPE_INAPP, true);
        if (z) {
            intent.putExtra("isSendConnectInfoByService", z2);
            ALog.m356e("awcn.SessionRequest", "sendConnectInfoToAccsByCallBack, isAccsServiceOptOpend=true", null, "isSendConnectInfoByService", Boolean.valueOf(z2));
        }
        this.sessionCenter.accsSessionManager.notifyListener(intent);
    }

    public class SessionComplexTask implements Runnable {
        public List<ConnInfo> connInfoList;
        public Context context;
        public int protocolType;
        public SessionRequest sessionRequest;
        public int sessionType;
        public SessionParamStat stat;

        public SessionComplexTask(Context context, SessionRequest sessionRequest, int i, int i2, List<ConnInfo> list, SessionParamStat sessionParamStat) {
            new ArrayList();
            this.context = context;
            this.sessionRequest = sessionRequest;
            this.sessionType = i;
            this.protocolType = i2;
            this.connInfoList = list;
            this.stat = sessionParamStat;
        }

        @Override // java.lang.Runnable
        public void run() {
            SessionParamStat sessionParamStat = this.stat;
            String str = sessionParamStat == null ? "" : sessionParamStat.req;
            if (SessionRequest.this.sessionPool.getSession(this.sessionRequest, this.sessionType, this.protocolType, this.stat) != null) {
                ALog.m356e("awcn.SessionRequest", "SessionComplexTask cancel,  already connect successfully", null, "host", SessionRequest.this.mRealHost, "reqSeq", str);
                return;
            }
            List<ConnInfo> list = this.connInfoList;
            if (list == null || list.size() <= 0) {
                ALog.m356e("awcn.SessionRequest", "SessionComplexTask cancel,  conn list is null", null, "host", SessionRequest.this.mRealHost, "reqSeq", str);
                return;
            }
            ConnInfo connInfoRemove = this.connInfoList.remove(0);
            ALog.m356e("awcn.SessionRequest", "SessionComplexTask run :" + connInfoRemove.toString(), connInfoRemove.getSeq(), "host", SessionRequest.this.mRealHost, "reqSeq", str);
            SessionRequest sessionRequest = SessionRequest.this;
            Context context = this.context;
            sessionRequest.createComplexSession(context, connInfoRemove, sessionRequest.new ConnCb(context, this.connInfoList, connInfoRemove, this.stat), connInfoRemove.getSeq(), true, this.stat);
        }
    }

    public void createComplexSession(Context context, ConnInfo connInfo, IConnCb iConnCb, String str, boolean z, SessionParamStat sessionParamStat) {
        ConnType connType = connInfo.getConnType();
        if (context != null && !connType.isHttpType()) {
            TnetSpdySession tnetSpdySession = new TnetSpdySession(context, connInfo);
            tnetSpdySession.initConfig(this.sessionCenter.config);
            tnetSpdySession.initSessionInfo(this.sessionInfo);
            if (this.isGetPubKeyFail.get()) {
                tnetSpdySession.forcePubKeyMode.set(1);
            }
            tnetSpdySession.setTnetPublicKey(this.sessionCenter.attributeManager.getPublicKey(this.mRealHost));
            if (z) {
                GlobalAppRuntimeInfo.updateSessionIndex(str, this.mRealHost);
            }
            this.connectingComplexSession = tnetSpdySession;
            if (connType.isHTTP3()) {
                this.connectingSession.detectHttp3Status = StrategyCenter.getInstance().getDetectHttp3Status();
            }
        } else {
            this.connectingComplexSession = new HttpSession(context, connInfo);
        }
        this.connectingComplexSession.isComplex = true;
        Object[] objArr = new Object[18];
        objArr[0] = "Host";
        objArr[1] = getHost();
        objArr[2] = "Type";
        objArr[3] = connInfo.getConnType();
        objArr[4] = "IP";
        objArr[5] = connInfo.getIp();
        objArr[6] = "Port";
        objArr[7] = Integer.valueOf(connInfo.getPort());
        objArr[8] = "heartbeat";
        objArr[9] = Integer.valueOf(connInfo.getHeartbeat());
        objArr[10] = "session";
        objArr[11] = this.connectingComplexSession;
        objArr[12] = "enableMultiConn";
        objArr[13] = Boolean.valueOf(z);
        objArr[14] = "forcePubKeyMode";
        objArr[15] = this.connectingComplexSession != null ? this.connectingComplexSession.forcePubKeyMode : -2;
        objArr[16] = "reqSeq";
        objArr[17] = sessionParamStat == null ? "" : sessionParamStat.req;
        ALog.m356e("awcn.SessionRequest", "[vpn complex] [SessionOpt] create complex connection...", str, objArr);
        registerEvent(this.connectingComplexSession, iConnCb, System.currentTimeMillis(), str, null, sessionParamStat);
        this.connectingComplexSession.mSessionStat.isComplex = true;
        this.connectingComplexSession.connect();
    }
}
