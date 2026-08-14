package anet.channel;

import android.content.Intent;
import android.text.TextUtils;
import anet.channel.entity.ConnType;
import anet.channel.status.NetworkStatusHelper;
import anet.channel.strategy.StrategyCenter;
import anet.channel.thread.ThreadPoolExecutorFactory;
import anet.channel.util.ALog;
import anet.channel.util.StringUtils;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import java.util.TreeSet;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: loaded from: classes.dex */
public class AccsSessionManager {
    public static CopyOnWriteArraySet<ISessionListener> listeners = new CopyOnWriteArraySet<>();
    public SessionCenter instance;
    public Set<String> lastKeys = Collections.EMPTY_SET;

    public AccsSessionManager(SessionCenter sessionCenter) {
        this.instance = null;
        this.instance = sessionCenter;
    }

    public synchronized void checkAndStartSession() {
        try {
            Collection<SessionInfo> sessionInfos = this.instance.attributeManager.getSessionInfos();
            Set<String> treeSet = Collections.EMPTY_SET;
            if (!sessionInfos.isEmpty()) {
                treeSet = new TreeSet<>();
            }
            for (SessionInfo sessionInfo : sessionInfos) {
                if (sessionInfo.isKeepAlive) {
                    treeSet.add(StringUtils.concatString(StrategyCenter.getInstance().getSchemeByHost(sessionInfo.host, sessionInfo.isAccs ? "https" : "http"), "://", sessionInfo.host));
                }
            }
            for (String str : this.lastKeys) {
                if (!treeSet.contains(str)) {
                    closeSessions(str, "accs check not need keepAlive");
                }
            }
            if (isNeedCheckSession()) {
                for (String str2 : treeSet) {
                    try {
                        this.instance.get(str2, ConnType.TypeLevel.SPDY, 0L);
                        ALog.m356e("awcn.AccsSessionManager", "checkAndStartSession retry session s=" + str2, null, str2);
                    } catch (Exception unused) {
                        ALog.m356e("awcn.AccsSessionManager", "start session failed", "host", str2);
                    }
                }
                this.lastKeys = treeSet;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void forceCloseSession(String str, boolean z) {
        try {
            Iterator<String> it = this.lastKeys.iterator();
            while (it.hasNext()) {
                closeSessions(it.next(), str);
            }
            if (z) {
                checkAndStartSession();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void checkSessions(String str) {
        ALog.m356e("awcn.AccsSessionManager", "checkSessions", this.instance.seqNum, "checkReason", str);
        Iterator<String> it = this.lastKeys.iterator();
        while (it.hasNext()) {
            this.instance.getSessionRequest(it.next()).checkSession(1000, str);
        }
    }

    public final boolean isNeedCheckSession() {
        return !(GlobalAppRuntimeInfo.isAppBackground() && AwcnConfig.isAccsSessionCreateForbiddenInBg()) && NetworkStatusHelper.isConnected();
    }

    public final void closeSessions(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        ALog.m354d("awcn.AccsSessionManager", "closeSessions", this.instance.seqNum, "host", str);
        this.instance.getSessionRequest(str).closeSessions(false, str2);
    }

    public void registerListener(ISessionListener iSessionListener) {
        if (iSessionListener != null) {
            listeners.add(iSessionListener);
        }
    }

    public void unregisterListener(ISessionListener iSessionListener) {
        listeners.remove(iSessionListener);
    }

    public void notifyListener(final Intent intent) {
        ThreadPoolExecutorFactory.submitScheduledTask(new Runnable() { // from class: anet.channel.AccsSessionManager.1
            @Override // java.lang.Runnable
            public void run() {
                Iterator it = AccsSessionManager.listeners.iterator();
                while (it.hasNext()) {
                    try {
                        ((ISessionListener) it.next()).onConnectionChanged(intent);
                    } catch (Exception e) {
                        ALog.m355e("awcn.AccsSessionManager", "notifyListener exception.", null, e, new Object[0]);
                    }
                }
            }
        });
    }
}
