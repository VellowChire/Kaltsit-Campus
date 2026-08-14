package anet.channel.strategy.dispatch;

import android.text.TextUtils;
import anet.channel.AwcnConfig;
import anet.channel.GlobalAppRuntimeInfo;
import anet.channel.util.ALog;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public class HttpDispatcher {
    public AmdcTaskExecutor executor;
    public Set<String> initHosts;
    public volatile boolean isEnable;
    public AtomicBoolean isInitHostsFilled;
    public CopyOnWriteArraySet<IDispatchEventListener> listeners;
    public Set<String> uniqueIdSet;

    public enum AmdcConditionType {
        DEFAULT_AMDC,
        VPN_AMDC,
        NETWORK_CHANGE_AMDC,
        BG_TO_FG_AMDC,
        LAUNCH_AMDC
    }

    public interface IDispatchEventListener {
        void onEvent(DispatchEvent dispatchEvent);
    }

    public static class Singleton {
        public static HttpDispatcher instance = new HttpDispatcher();
    }

    public static HttpDispatcher getInstance() {
        return Singleton.instance;
    }

    public HttpDispatcher() {
        this.listeners = new CopyOnWriteArraySet<>();
        this.executor = new AmdcTaskExecutor();
        this.isEnable = true;
        this.uniqueIdSet = Collections.newSetFromMap(new ConcurrentHashMap());
        this.initHosts = new TreeSet();
        this.isInitHostsFilled = new AtomicBoolean();
        fillInitHosts();
    }

    public void sendAmdcRequest(boolean z, Set<String> set, int i, int i2, boolean z2, boolean z3, int i3) {
        if (!this.isEnable || set == null || set.isEmpty()) {
            ALog.m356e("awcn.HttpDispatcher", "invalid parameter", null, new Object[0]);
            return;
        }
        Iterator<String> it = set.iterator();
        while (it.hasNext()) {
            String next = it.next();
            if (!AmdcRuntimeInfo.isAllowAmdcRequest(next)) {
                ALog.m356e("awcn.HttpDispatcher", "Not allow to send send amdc request.", null, "host", next);
                it.remove();
            }
        }
        if (set.isEmpty()) {
            return;
        }
        if (ALog.isPrintLog(2)) {
            ALog.m357i("awcn.HttpDispatcher", "sendAmdcRequest isVpnProxyChange=" + z2, null, "hosts", set.toString());
        }
        ALog.m356e("awcn.HttpDispatcher", "[ap] sendAmdcRequest amdc start!!!", null, "isForceSend", Boolean.valueOf(z3), "isVpnProxyChange", Boolean.valueOf(z2), "cacheFlag", Integer.valueOf(i3));
        HashMap map = new HashMap();
        map.put("hosts", set);
        map.put("cv", String.valueOf(i));
        this.executor.addTask(z, map, i2, z2, z3, i3);
    }

    public void addListener(IDispatchEventListener iDispatchEventListener) {
        this.listeners.add(iDispatchEventListener);
    }

    public void fireEvent(DispatchEvent dispatchEvent) {
        Iterator<IDispatchEventListener> it = this.listeners.iterator();
        while (it.hasNext()) {
            try {
                it.next().onEvent(dispatchEvent);
            } catch (Exception unused) {
            }
        }
    }

    public synchronized void addHosts(List<String> list) {
        if (list != null) {
            this.initHosts.addAll(list);
            this.uniqueIdSet.clear();
        }
    }

    public synchronized void clearInitHost() {
        this.initHosts.clear();
    }

    public synchronized Set<String> getInitHosts() {
        try {
            Set<String> set = this.initHosts;
            if (set == null || set.isEmpty() || (this.initHosts.size() == 1 && this.initHosts.contains(DispatchConstants.getAmdcServerDomain()))) {
                AwcnConfig.setAmdcPresetHosts("[\"guide-acs.m.taobao.com\",\"trade-acs.m.taobao.com\",\"gw.alicdn.com\",\"heic.alicdn.com\",\"ilce.alicdn.com\",\"ark-ssr.m.taobao.com\",\"wh-ssr-base-biz5-guide.taobao.com\",\"pages-fast.m.taobao.com\",\"pages-g.m.taobao.com\",\"wh-ssr-base-trade1.taobao.com\",\"web.m.taobao.com\",\"meta.m.taobao.com\",\"dinamicx.alibabausercontent.com\",\"ossgw.alicdn.com\",\"zres.alicdn.com\",\"g.alicdn.com\",\"img.alicdn.com\",\"tbm-auth.alicdn.com\",\"pingjia.alicdn.com\",\"livenging.alicdn.com\",\"liveng-rtclive.taobao.com\",\"livecb-rtclive.taobao.com\",\"livecb.alicdn.com\",\"livecb-artp.alicdn.com\",\"liveng-artp.alicdn.com\",\"liveng-artp.alicdn.com\",\"liveng-bfrtc.alibabausercontent.com\",\"livecb-bfrtc.alibabausercontent.com\",\"liveca-bfrtc.alibabausercontent.com\",\"cloud.video.taobao.com\",\"video-zb.cloudvideocdn.taobao.com\",\"video-sh.cloudvideocdn.taobao.com\",\"alimama.cloudvideocdn.taobao.com\",\"mamasearchad.cloudvideocdn.taobao.com\",\"ai.alimebot.taobao.com\",\"zconfig.alibabausercontent.com\",\"miniapp-package-zcache.taobao.com\",\"am.m.taobao.com\",\"acs.m.taobao.com\"]");
            }
            fillInitHosts();
        } catch (Throwable th) {
            throw th;
        }
        return new HashSet(this.initHosts);
    }

    public final void fillInitHosts() {
        if (this.isInitHostsFilled.get() || GlobalAppRuntimeInfo.getContext() == null || !this.isInitHostsFilled.compareAndSet(false, true)) {
            return;
        }
        this.initHosts.add(DispatchConstants.getAmdcServerDomain());
        if (GlobalAppRuntimeInfo.isTargetProcess()) {
            this.initHosts.addAll(Arrays.asList(DispatchConstants.initHostArray));
        }
    }

    public boolean isInitHostsChanged(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        boolean zContains = this.uniqueIdSet.contains(str);
        if (!zContains) {
            this.uniqueIdSet.add(str);
        }
        return !zContains;
    }

    public void switchENV() {
        this.uniqueIdSet.clear();
        this.initHosts.clear();
        this.isInitHostsFilled.set(false);
    }
}
