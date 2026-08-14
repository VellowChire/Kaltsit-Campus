package anet.channel;

import android.text.TextUtils;
import anet.channel.util.ALog;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes.dex */
public class SessionAttributeManager {
    public Map<String, Integer> publicKeyMap = new HashMap();
    public Map<String, SessionInfo> sessionInfoMap = new ConcurrentHashMap();

    public void registerSessionInfo(SessionInfo sessionInfo) {
        if (sessionInfo == null) {
            throw new NullPointerException("info is null");
        }
        if (TextUtils.isEmpty(sessionInfo.host)) {
            throw new IllegalArgumentException("host cannot be null or empty");
        }
        ALog.m356e("awcn.SessionAttributeManager", "[registerSessionInfo] host=" + sessionInfo.host, null, new Object[0]);
        this.sessionInfoMap.put(sessionInfo.host, sessionInfo);
    }

    public SessionInfo unregisterSessionInfo(String str) {
        ALog.m356e("awcn.SessionAttributeManager", "[unregisterSessionInfo] host=" + str, null, new Object[0]);
        return this.sessionInfoMap.remove(str);
    }

    public SessionInfo getSessionInfo(String str) {
        return this.sessionInfoMap.get(str);
    }

    public Collection<SessionInfo> getSessionInfos() {
        return this.sessionInfoMap.values();
    }

    public void registerPublicKey(String str, int i) {
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("host cannot be null or empty");
        }
        synchronized (this.publicKeyMap) {
            this.publicKeyMap.put(str, Integer.valueOf(i));
        }
    }

    public int getPublicKey(String str) {
        Integer num;
        synchronized (this.publicKeyMap) {
            num = this.publicKeyMap.get(str);
        }
        if (num == null) {
            return -1;
        }
        return num.intValue();
    }
}
