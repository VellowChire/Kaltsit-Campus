package anet.channel;

import android.content.Context;
import android.text.TextUtils;
import anet.channel.entity.ConnInfo;
import anet.channel.entity.ConnType;
import anet.channel.entity.Event;
import anet.channel.entity.EventCb;
import anet.channel.request.Cancelable;
import anet.channel.request.Request;
import anet.channel.statist.SessionStatistic;
import anet.channel.status.NetworkStatusHelper;
import anet.channel.strategy.IConnStrategy;
import anet.channel.strategy.ProxyStrategy;
import anet.channel.strategy.StrategyCenter;
import anet.channel.thread.ThreadPoolExecutorFactory;
import anet.channel.util.ALog;
import anet.channel.util.HttpHelper;
import anet.channel.util.StringUtils;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import mtopsdk.common.util.HttpHeaderConstant;

/* JADX INFO: loaded from: classes.dex */
public abstract class Session implements Comparable<Session> {
    public IConnStrategy mConnStrategy;
    public int mConnTimeout;
    public ConnType mConnType;
    public String mConnectIp;
    public Context mContext;
    public String mHost;
    public String mIp;
    public boolean mIpToHost;
    public int mPort;
    public String mProxyIp;
    public int mProxyPort;
    public int mReadTimeout;
    public String mRealHost;
    public Runnable mRecvTimeOutRunnable;
    public String mSeq;
    public final SessionStatistic mSessionStat;
    public Future<?> timeoutTaskFuture;
    public Map<EventCb, Integer> mEventCallBacks = new LinkedHashMap();
    public boolean mIsConnTimeOut = false;
    public String unit = null;
    public String accessPoint = null;
    public volatile int ipSource = -1;
    public volatile int mStatus = 6;
    public boolean autoReCreate = false;
    public boolean tryNextWhenFail = true;
    public boolean forceCellular = false;
    public List<Long> errorTimeList = null;
    public long lastAmdcRequestSend = 0;
    public boolean isComplex = false;
    public boolean isCreated = false;
    public boolean isStrategyInvalid = false;
    public boolean isDeprecated = false;
    public boolean isNetworkStatusChangeDeprecated = false;
    public boolean isNetworkStatusChangeNewSession = false;
    public boolean isActualCellular = false;
    public AtomicInteger countIndex = new AtomicInteger();
    public int detectHttp3Status = -1;
    public boolean isTunnel = false;
    public ProxyStrategy useProxyStrategy = null;
    public boolean isMultiSession = false;
    public int secondRefreshOpt = -1;
    public int pubKeyMode = -1;
    public AtomicInteger forcePubKeyMode = new AtomicInteger(-1);

    public abstract void close();

    public abstract void close(String str);

    public void connect() {
    }

    public abstract Runnable getRecvTimeOutRunnable();

    public abstract boolean isAvailable();

    public abstract boolean isReuse(Session session);

    public abstract boolean isSupportSmoothReconnect();

    public void onDisconnect() {
    }

    public void ping(boolean z) {
    }

    public void ping(boolean z, int i) {
    }

    public abstract Cancelable request(Request request, RequestCb requestCb);

    public void sendCustomFrame(int i, byte[] bArr, int i2) {
    }

    public static class Status {
        public static final String[] names = {"CONNECTED", "CONNECTING", "CONNETFAIL", "AUTHING", "AUTH_SUCC", "AUTH_FAIL", "DISCONNECTED", "DISCONNECTING"};

        public static String getName(int i) {
            return names[i];
        }
    }

    public void setForceCellular(boolean z) {
        this.forceCellular = z;
    }

    public boolean getForceCellular() {
        return this.forceCellular;
    }

    public int getDeprecatedSessionType() {
        if (this.isNetworkStatusChangeNewSession) {
            return 3;
        }
        if (this.isNetworkStatusChangeDeprecated) {
            return this.isDeprecated ? 1 : 2;
        }
        return 0;
    }

    @Override // java.lang.Comparable
    public int compareTo(Session session) {
        return ConnType.compare(this.mConnType, session.mConnType);
    }

    public Session(Context context, ConnInfo connInfo) {
        this.mIpToHost = false;
        this.mContext = context;
        String ip = connInfo.getIp();
        this.mIp = ip;
        this.mConnectIp = ip;
        this.mPort = connInfo.getPort();
        this.mConnType = connInfo.getConnType();
        String host = connInfo.getHost();
        this.mHost = host;
        this.mRealHost = host.substring(host.indexOf("://") + 3);
        this.mReadTimeout = connInfo.getReadTimeout();
        this.mConnTimeout = connInfo.getConnectionTimeout();
        IConnStrategy iConnStrategy = connInfo.strategy;
        this.mConnStrategy = iConnStrategy;
        this.mIpToHost = iConnStrategy != null && iConnStrategy.getIpType() == -1;
        this.mSeq = connInfo.getSeq();
        SessionStatistic sessionStatistic = new SessionStatistic(connInfo);
        this.mSessionStat = sessionStatistic;
        sessionStatistic.host = this.mRealHost;
        sessionStatistic.multiNetworkStatus = NetworkStatusHelper.getCellularNetwork() != null ? 1 : 0;
    }

    public void updateCloseReason(String str) {
        SessionStatistic sessionStatistic;
        if (str == null || str.isEmpty() || (sessionStatistic = this.mSessionStat) == null) {
            return;
        }
        sessionStatistic.closeReason = str;
    }

    public void close(boolean z) {
        this.autoReCreate = z;
        close();
    }

    public void close(boolean z, String str) {
        this.autoReCreate = z;
        close(str);
    }

    public void registerEventcb(final int i, final EventCb eventCb) {
        ThreadPoolExecutorFactory.submitSessionCallbackTask(new Runnable() { // from class: anet.channel.Session.1
            @Override // java.lang.Runnable
            public void run() {
                Map<EventCb, Integer> map = Session.this.mEventCallBacks;
                if (map != null) {
                    map.put(eventCb, Integer.valueOf(i));
                }
            }
        });
    }

    public String getIp() {
        return this.mIp;
    }

    public int getPort() {
        return this.mPort;
    }

    public ConnType getConnType() {
        return this.mConnType;
    }

    public String getHost() {
        return this.mHost;
    }

    public String getRealHost() {
        return this.mRealHost;
    }

    public IConnStrategy getConnStrategy() {
        return this.mConnStrategy;
    }

    public String getUnit() {
        return this.unit;
    }

    public void handleCallbacks(final int i, final Event event) {
        ThreadPoolExecutorFactory.submitSessionCallbackTask(new Runnable() { // from class: anet.channel.Session.3
            @Override // java.lang.Runnable
            public void run() {
                try {
                    Map<EventCb, Integer> map = Session.this.mEventCallBacks;
                    if (map != null) {
                        for (EventCb eventCb : map.keySet()) {
                            if (eventCb != null) {
                                int iIntValue = Session.this.mEventCallBacks.get(eventCb).intValue();
                                int i2 = i;
                                if ((iIntValue & i2) != 0) {
                                    try {
                                        eventCb.onEvent(Session.this, i2, event);
                                    } catch (Exception e) {
                                        ALog.m356e("awcn.Session", e.toString(), Session.this.mSeq, new Object[0]);
                                    }
                                }
                            }
                        }
                    }
                } catch (Exception e2) {
                    ALog.m355e("awcn.Session", "handleCallbacks", Session.this.mSeq, e2, new Object[0]);
                }
            }
        });
    }

    public synchronized void notifyStatus(int i, Event event) {
        ALog.m356e("awcn.Session", "notifyStatus", this.mSeq, "status", Status.getName(i));
        if (i == this.mStatus) {
            ALog.m357i("awcn.Session", "ignore notifyStatus", this.mSeq, new Object[0]);
            return;
        }
        this.mStatus = i;
        int i2 = this.mStatus;
        if (i2 == 0) {
            handleCallbacks(1, event);
        } else if (i2 == 2) {
            handleCallbacks(256, event);
        } else if (i2 == 4) {
            IConnStrategy iConnStrategy = this.mConnStrategy;
            if (iConnStrategy != null) {
                this.unit = iConnStrategy.getUnit();
                this.accessPoint = this.mConnStrategy.getAccessPoint();
                this.mSessionStat.sinceInitTime = System.currentTimeMillis() - GlobalAppRuntimeInfo.getInitTime();
                this.ipSource = this.mConnStrategy.getIpSource();
                parseCommonInfo();
                ALog.m356e("awcn.Session", "[unit] host= " + this.mRealHost + " ,ip=" + this.mIp + ", unit=" + this.unit + " ,accessPoint=" + this.accessPoint, this.mSeq, "isStrategyInvalid", Boolean.valueOf(this.isStrategyInvalid));
            }
            handleCallbacks(512, event);
        } else if (i2 == 5) {
            handleCallbacks(1024, event);
        } else if (i2 == 6) {
            onDisconnect();
            if (!this.mIsConnTimeOut) {
                handleCallbacks(2, event);
            }
        }
    }

    public final void parseCommonInfo() {
        Map<String, Object> commonInfo;
        try {
            IConnStrategy iConnStrategy = this.mConnStrategy;
            if (iConnStrategy == null || (commonInfo = iConnStrategy.getCommonInfo()) == null || !"true".equalsIgnoreCase((String) commonInfo.get("isStrategyInvalid"))) {
                return;
            }
            this.isStrategyInvalid = true;
        } catch (Throwable th) {
            ALog.m356e("awcn.Session", " parseCommonInfo error = " + th.toString(), this.mSeq, new Object[0]);
        }
    }

    public void setPingTimeout(int i) {
        if (this.mRecvTimeOutRunnable == null) {
            this.mRecvTimeOutRunnable = getRecvTimeOutRunnable();
        }
        cancelTimeout();
        Runnable runnable = this.mRecvTimeOutRunnable;
        if (runnable != null) {
            this.timeoutTaskFuture = ThreadPoolExecutorFactory.submitScheduledTask(runnable, i, TimeUnit.MILLISECONDS);
        }
    }

    public void cancelTimeout() {
        Future<?> future;
        if (this.mRecvTimeOutRunnable == null || (future = this.timeoutTaskFuture) == null) {
            return;
        }
        future.cancel(true);
    }

    public String toString() {
        return "Session@[" + this.mSeq + '|' + this.mConnType + ']';
    }

    public void handleResponseCode(Request request, int i) {
        if (request.getHeaders().containsKey(HttpHeaderConstant.X_PV) && i >= 500 && i < 600) {
            synchronized (this) {
                try {
                    if (this.errorTimeList == null) {
                        this.errorTimeList = new LinkedList();
                    }
                    if (this.errorTimeList.size() < 5) {
                        this.errorTimeList.add(Long.valueOf(System.currentTimeMillis()));
                    } else {
                        long jLongValue = this.errorTimeList.remove(0).longValue();
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        if (jCurrentTimeMillis - jLongValue <= 60000) {
                            StrategyCenter.getInstance().forceRefreshStrategy(request.getHost());
                            this.errorTimeList.clear();
                        } else {
                            this.errorTimeList.add(Long.valueOf(jCurrentTimeMillis));
                        }
                    }
                } finally {
                }
            }
        }
    }

    public void handleResponseHeaders(Request request, Map<String, List<String>> map) {
        try {
            if (map.containsKey("x-switch-unit")) {
                String singleHeaderFieldByKey = HttpHelper.getSingleHeaderFieldByKey(map, "x-switch-unit");
                if (TextUtils.isEmpty(singleHeaderFieldByKey)) {
                    singleHeaderFieldByKey = null;
                }
                if (StringUtils.isStringEqual(this.unit, singleHeaderFieldByKey)) {
                    return;
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (jCurrentTimeMillis - this.lastAmdcRequestSend > 60000) {
                    StrategyCenter.getInstance().forceRefreshStrategy(request.getHost());
                    this.lastAmdcRequestSend = jCurrentTimeMillis;
                }
            }
        } catch (Exception unused) {
        }
    }
}
