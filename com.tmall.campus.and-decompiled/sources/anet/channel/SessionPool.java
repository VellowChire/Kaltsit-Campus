package anet.channel;

import anet.channel.SessionParamStat;
import anet.channel.detect.WifiDetector;
import anet.channel.entity.ProtocolType;
import anet.channel.entity.SessionType;
import anet.channel.util.ALog;
import anet.channel.util.SessionSeq;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* JADX INFO: loaded from: classes.dex */
public class SessionPool {
    public final Map<SessionRequest, List<Session>> connPool = new HashMap();
    public final ReentrantReadWriteLock lock;
    public final ReentrantReadWriteLock.ReadLock readLock;
    public final ReentrantReadWriteLock.WriteLock writeLock;

    public SessionPool() {
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        this.lock = reentrantReadWriteLock;
        this.readLock = reentrantReadWriteLock.readLock();
        this.writeLock = reentrantReadWriteLock.writeLock();
    }

    public void add(SessionRequest sessionRequest, Session session) {
        if (sessionRequest == null || sessionRequest.getHost() == null || session == null) {
            return;
        }
        this.writeLock.lock();
        try {
            List<Session> arrayList = this.connPool.get(sessionRequest);
            if (arrayList == null) {
                arrayList = new ArrayList<>();
                this.connPool.put(sessionRequest, arrayList);
            }
            if (arrayList.indexOf(session) == -1) {
                arrayList.add(session);
                Collections.sort(arrayList);
                this.writeLock.unlock();
                return;
            }
            this.writeLock.unlock();
        } catch (Throwable th) {
            this.writeLock.unlock();
            throw th;
        }
    }

    public void remove(SessionRequest sessionRequest, Session session) {
        this.writeLock.lock();
        try {
            List<Session> list = this.connPool.get(sessionRequest);
            if (list != null) {
                list.remove(session);
                if (AwcnConfig.isSessionReuseOptimized()) {
                    Iterator<Session> it = list.iterator();
                    while (it.hasNext()) {
                        Session next = it.next();
                        if (next != null && next.isReuse(session)) {
                            it.remove();
                        }
                    }
                }
                if (list.size() == 0) {
                    this.connPool.remove(sessionRequest);
                }
                this.writeLock.unlock();
                return;
            }
            this.writeLock.unlock();
        } catch (Throwable th) {
            this.writeLock.unlock();
            throw th;
        }
    }

    public List<Session> getSessions(SessionRequest sessionRequest) {
        this.readLock.lock();
        try {
            List<Session> list = this.connPool.get(sessionRequest);
            if (list == null) {
                return Collections.EMPTY_LIST;
            }
            ArrayList arrayList = new ArrayList();
            for (Session session : list) {
                boolean z = session.isDeprecated;
                String str = z ? "true" : "false";
                if (z) {
                    session.isNetworkStatusChangeNewSession = true;
                    ALog.m356e("awcn.SessionPool", "[smoothSwitch] getSessions BB host= " + sessionRequest.getHost() + " session= " + session.toString() + "ip =" + session.getIp() + " isDeprecated =" + str, session.mSeq, new Object[0]);
                } else {
                    arrayList.add(session);
                }
            }
            return arrayList;
        } finally {
            this.readLock.unlock();
        }
    }

    /* JADX WARN: Finally extract failed */
    public List<Session> getAvailableSessions(SessionRequest sessionRequest) {
        this.readLock.lock();
        try {
            List<Session> list = this.connPool.get(sessionRequest);
            ArrayList arrayList = new ArrayList();
            if (list != null && !list.isEmpty()) {
                Iterator<Session> it = list.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Session next = it.next();
                    if (next != null && next.isAvailable()) {
                        if (next.isDeprecated) {
                            ALog.m356e("awcn.SessionPool", "session is deprecated", next.mSeq, new Object[0]);
                        } else {
                            arrayList.add(next);
                            break;
                        }
                    }
                }
                ArrayList arrayList2 = new ArrayList(arrayList);
                this.readLock.unlock();
                return arrayList2;
            }
            this.readLock.unlock();
            return null;
        } catch (Throwable th) {
            this.readLock.unlock();
            throw th;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x004e, code lost:
    
        if (r7.get(0).isDeprecated == false) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0050, code lost:
    
        r2.mSessionStat.selectSessionType = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0058, code lost:
    
        if (1 != r7.indexOf(r2)) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x005a, code lost:
    
        r2.mSessionStat.selectSessionType = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x005f, code lost:
    
        r0 = r2;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Session getSession(SessionRequest sessionRequest) {
        this.readLock.lock();
        try {
            List<Session> list = this.connPool.get(sessionRequest);
            Session session = null;
            if (list != null && !list.isEmpty()) {
                Iterator<Session> it = list.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Session next = it.next();
                    if (next != null && next.isAvailable()) {
                        if (!next.isDeprecated) {
                            break;
                        }
                        next.isNetworkStatusChangeNewSession = true;
                        ALog.m356e("awcn.SessionPool", "session is deprecated", next.mSeq, new Object[0]);
                    }
                }
                this.readLock.unlock();
                return session;
            }
            return null;
        } finally {
            this.readLock.unlock();
        }
    }

    public Session getSession(SessionRequest sessionRequest, int i) {
        return getSession(sessionRequest, i, ProtocolType.ALL, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:61:0x0104  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Session getSession(SessionRequest sessionRequest, int i, int i2, SessionParamStat sessionParamStat) {
        String str;
        Session next;
        Iterator<Session> it;
        SessionPool sessionPool = this;
        sessionPool.readLock.lock();
        if (sessionParamStat == null) {
            str = "";
        } else {
            try {
                str = sessionParamStat.req;
            } catch (Throwable th) {
                th = th;
                sessionPool.readLock.unlock();
                throw th;
            }
        }
        List<Session> list = sessionPool.connPool.get(sessionRequest);
        if (list != null && !list.isEmpty()) {
            boolean z = AwcnConfig.isMultiConnectOpened() && AwcnConfig.isHostInMultiConnectWhiteList(sessionRequest.getRealHost());
            Iterator<Session> it2 = list.iterator();
            ArrayList arrayList = null;
            while (it2.hasNext()) {
                try {
                    next = it2.next();
                    if (next == null || !next.isAvailable()) {
                        it = it2;
                    } else {
                        int type = next.mConnType.getType();
                        int protocolType = next.mConnType.getProtocolType();
                        boolean z2 = sessionParamStat != null && sessionParamStat.isRetry;
                        it = it2;
                        if (z2) {
                            SessionParamStat.UseRetryType useRetryType = sessionParamStat.retryType;
                            if (useRetryType != SessionParamStat.UseRetryType.SHORT_LINK || type == SessionType.SHORT_LINK) {
                                if ((useRetryType != SessionParamStat.UseRetryType.LONG_LINK || type == SessionType.LONG_LINK) && ((useRetryType != SessionParamStat.UseRetryType.AMDC_LONG_LINK || (type == SessionType.LONG_LINK && next.ipSource == 0)) && (sessionParamStat.retryType != SessionParamStat.UseRetryType.VALID_AMDC_LONG_LINK || (type == SessionType.LONG_LINK && next.ipSource == 0 && !next.isStrategyInvalid)))) {
                                }
                            }
                            ALog.m356e("awcn.SessionPool", "[retry opt] retry get session already filtering!", next.mSeq, "reqSeq", str, "isStrategyInvalid", Boolean.valueOf(next.isStrategyInvalid), "sessionType", Integer.valueOf(type), "ipSource", Integer.valueOf(next.ipSource), "retryType", Integer.valueOf(sessionParamStat.retryType.ordinal()));
                        } else if (!z2 && ((i != SessionType.ALL && type != i) || (i2 != ProtocolType.ALL && protocolType != i2))) {
                            ALog.m356e("awcn.SessionPool", "[retry opt] get session already filtering! not match!", next.mSeq, "reqSeq", str, "sessionType", Integer.valueOf(i), "curSessionType", Integer.valueOf(type), "protocolType", Integer.valueOf(i2), "curProtocolType", Integer.valueOf(protocolType));
                        } else if (WifiDetector.isForceCell(next.mRealHost, next.mSeq) && !next.getForceCellular()) {
                            ALog.m356e("awcn.SessionPool", "[wifi fg detect opt] session not force cell, go next!", next.mSeq, "reqSeq", str);
                        } else if (next.isDeprecated) {
                            next.isNetworkStatusChangeNewSession = true;
                            ALog.m356e("awcn.SessionPool", "session is deprecated", next.mSeq, "reqSeq", str);
                        } else {
                            if (list.get(0).isDeprecated) {
                                next.mSessionStat.selectSessionType = 1;
                                if (1 == list.indexOf(next)) {
                                    next.mSessionStat.selectSessionType = 2;
                                }
                            }
                            if (!z) {
                                break;
                            }
                            if (arrayList == null) {
                                arrayList = new ArrayList();
                            }
                            arrayList.add(next);
                            if (arrayList.size() >= 2) {
                                break;
                            }
                        }
                    }
                    sessionPool = this;
                    it2 = it;
                } catch (Throwable th2) {
                    th = th2;
                    sessionPool = this;
                    sessionPool.readLock.unlock();
                    throw th;
                }
            }
            next = null;
            if (z && arrayList != null) {
                GlobalAppRuntimeInfo.setRequestIndex(sessionRequest.getRealHost());
                if (arrayList.size() >= 2) {
                    Session session = (Session) arrayList.get(0);
                    Session session2 = (Session) arrayList.get(1);
                    int requestIndex = GlobalAppRuntimeInfo.getRequestIndex(sessionRequest.getRealHost());
                    ALog.m356e("awcn.SessionPool", "[multiConnect] req countIndex=" + requestIndex + " ,session1 [" + toString() + "] countIndex=" + session.countIndex.get() + " ,session2 [" + session2.toString() + "] countIndex=" + session2.countIndex.get(), null, new Object[0]);
                    if (requestIndex == 0) {
                        ALog.m356e("awcn.SessionPool", "[multiConnect] select session1, req countIndex=" + requestIndex, null, new Object[0]);
                        next = session;
                    } else {
                        ALog.m356e("awcn.SessionPool", "[multiConnect] select session2, req countIndex=" + requestIndex, null, new Object[0]);
                        next = session2;
                    }
                } else if (arrayList.size() >= 1) {
                    next = (Session) arrayList.get(0);
                    sessionRequest.createOneSession(next, i, i2, SessionSeq.createSequenceNo(GlobalAppRuntimeInfo.getAppkey()));
                }
            }
            this.readLock.unlock();
            return next;
        }
        sessionPool.readLock.unlock();
        return null;
    }

    public List<SessionRequest> getInfos() {
        List<SessionRequest> list = Collections.EMPTY_LIST;
        this.readLock.lock();
        try {
            return this.connPool.isEmpty() ? list : new ArrayList(this.connPool.keySet());
        } finally {
            this.readLock.unlock();
        }
    }

    public boolean containsValue(SessionRequest sessionRequest, Session session) {
        this.readLock.lock();
        try {
            List<Session> list = this.connPool.get(sessionRequest);
            boolean z = false;
            if (list != null) {
                if (list.indexOf(session) != -1) {
                    z = true;
                }
            }
            return z;
        } finally {
            this.readLock.unlock();
        }
    }
}
