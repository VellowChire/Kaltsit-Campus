package anet.channel.detect;

import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import android.text.TextUtils;
import anet.channel.AwcnConfig;
import anet.channel.GlobalAppRuntimeInfo;
import anet.channel.Session;
import anet.channel.SessionCenter;
import anet.channel.appmonitor.AppMonitor;
import anet.channel.entity.ConnInfo;
import anet.channel.entity.ConnType;
import anet.channel.entity.Event;
import anet.channel.entity.EventCb;
import anet.channel.session.HttpSession;
import anet.channel.statist.HttpDetectStat;
import anet.channel.status.NetworkStatusHelper;
import anet.channel.strategy.ConnEvent;
import anet.channel.strategy.IConnStrategy;
import anet.channel.strategy.IStrategyFilter;
import anet.channel.strategy.IStrategyListener;
import anet.channel.strategy.StrategyCenter;
import anet.channel.strategy.StrategyResultParser;
import anet.channel.thread.ThreadPoolExecutorFactory;
import anet.channel.util.ALog;
import com.p1574uc.crashsdk.export.LogType;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public class HttpStrategyDetector {
    public static CopyOnWriteArraySet<String> httpHost;
    public static SharedPreferences sharedPreferences;
    public static AtomicInteger seq = new AtomicInteger(1);
    public static IStrategyListener strategyListener = new IStrategyListener() { // from class: anet.channel.detect.HttpStrategyDetector.1
        @Override // anet.channel.strategy.IStrategyListener
        public void onStrategyUpdated(StrategyResultParser.HttpDnsResponse httpDnsResponse) {
            if (httpDnsResponse == null) {
                return;
            }
            updateDns(httpDnsResponse.dns);
        }

        public final void updateDns(StrategyResultParser.Dns[] dnsArr) {
            if (dnsArr == null || dnsArr.length == 0) {
                return;
            }
            for (StrategyResultParser.Dns dns : dnsArr) {
                String str = dns.host;
                if (AwcnConfig.isAllowHttpDetect(str) || HttpStrategyDetector.httpHost.contains(str)) {
                    if (!HttpStrategyDetector.httpHost.contains(str)) {
                        HttpStrategyDetector.httpHost.add(str);
                        SharedPreferences.Editor editorEdit = HttpStrategyDetector.sharedPreferences.edit();
                        editorEdit.putStringSet("http_detector_host", HttpStrategyDetector.httpHost);
                        editorEdit.apply();
                    }
                    HttpStrategyDetector.startHttpDetect(str);
                }
            }
        }
    };
    public static IStrategyFilter httpsFilter = new IStrategyFilter() { // from class: anet.channel.detect.HttpStrategyDetector.2
        @Override // anet.channel.strategy.IStrategyFilter
        public boolean accept(IConnStrategy iConnStrategy) {
            return "https".equals(iConnStrategy.getProtocol().protocol) && iConnStrategy.getIpSource() == 0;
        }
    };
    public static IStrategyFilter httpFilter = new IStrategyFilter() { // from class: anet.channel.detect.HttpStrategyDetector.3
        @Override // anet.channel.strategy.IStrategyFilter
        public boolean accept(IConnStrategy iConnStrategy) {
            return "http".equals(iConnStrategy.getProtocol().protocol) && iConnStrategy.getIpSource() == 0;
        }
    };

    public static void init() {
        SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(GlobalAppRuntimeInfo.getContext());
        sharedPreferences = defaultSharedPreferences;
        Set<String> stringSet = defaultSharedPreferences.getStringSet("http_detector_host", null);
        httpHost = new CopyOnWriteArraySet<>();
        if (stringSet != null && stringSet.size() > 0) {
            httpHost.addAll(stringSet);
        }
        ALog.m356e("awcn.HttpStrategyDetector", "init host :" + httpHost.toString(), null, new Object[0]);
        StrategyCenter.getInstance().registerListener(strategyListener);
        startHttpDetect();
    }

    public static void startHttpDetect() {
        CopyOnWriteArraySet<String> copyOnWriteArraySet = httpHost;
        if (copyOnWriteArraySet == null || copyOnWriteArraySet.size() <= 0) {
            return;
        }
        Iterator<String> it = httpHost.iterator();
        while (it.hasNext()) {
            startHttpDetect(it.next());
        }
    }

    public static void startHttpDetect(final String str) {
        if (!AwcnConfig.isHttpDetectEnable()) {
            ALog.m356e("awcn.HttpStrategyDetector", "isHttpDetectEnable is false!", null, new Object[0]);
            return;
        }
        if (!NetworkStatusHelper.isConnected()) {
            ALog.m356e("awcn.HttpStrategyDetector", "network is not connected!", null, new Object[0]);
            return;
        }
        if (TextUtils.isEmpty(str)) {
            ALog.m356e("awcn.HttpStrategyDetector", "host is null !", null, new Object[0]);
        } else if (GlobalAppRuntimeInfo.isLightMainProcess() || GlobalAppRuntimeInfo.isChannelProcess()) {
            ALog.m356e("awcn.HttpStrategyDetector", "not need startHttpDetect!!", null, new Object[0]);
        } else {
            ThreadPoolExecutorFactory.submitDetectTask(new Runnable() { // from class: anet.channel.detect.HttpStrategyDetector.4
                @Override // java.lang.Runnable
                public void run() {
                    List<IConnStrategy> connStrategyListByHost = StrategyCenter.getInstance().getConnStrategyListByHost(str, HttpStrategyDetector.httpsFilter);
                    List<IConnStrategy> connStrategyListByHost2 = StrategyCenter.getInstance().getConnStrategyListByHost(str, HttpStrategyDetector.httpFilter);
                    if (connStrategyListByHost != null && connStrategyListByHost.size() > 0) {
                        HttpStrategyDetector.startHttpDetect(str, true, connStrategyListByHost);
                    } else {
                        ALog.m356e("awcn.HttpStrategyDetector", "the https strategy list is empty!", null, new Object[0]);
                    }
                    if (connStrategyListByHost2 != null && connStrategyListByHost2.size() > 0) {
                        HttpStrategyDetector.startHttpDetect(str, false, connStrategyListByHost2);
                    } else {
                        ALog.m356e("awcn.HttpStrategyDetector", "the http strategy list is empty!", null, new Object[0]);
                    }
                }
            });
        }
    }

    public static void startHttpDetect(final String str, final boolean z, final List<IConnStrategy> list) {
        ALog.m356e("awcn.HttpStrategyDetector", "startHttpDetect", null, "isSSL ", Boolean.valueOf(z), "host", str);
        final IConnStrategy iConnStrategyRemove = list.remove(0);
        if (iConnStrategyRemove.getStatus() != -1) {
            ALog.m356e("awcn.HttpStrategyDetector", "this strategy has detected!", null, new Object[0]);
            if (iConnStrategyRemove.getStatus() == 1) {
                SessionCenter sessionCenter = SessionCenter.getInstance();
                StringBuilder sb = new StringBuilder();
                sb.append(z ? "https://" : "http://");
                sb.append(str);
                sessionCenter.get(sb.toString(), ConnType.TypeLevel.HTTP, 0L);
                return;
            }
            return;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(z ? "https://" : "http://");
        sb2.append(str);
        HttpSession httpSession = new HttpSession(GlobalAppRuntimeInfo.getContext(), new ConnInfo(sb2.toString(), "HttpDetect" + seq.getAndIncrement(), iConnStrategyRemove));
        httpSession.registerEventcb(LogType.UNEXP_OTHER, new EventCb() { // from class: anet.channel.detect.HttpStrategyDetector.5
            @Override // anet.channel.entity.EventCb
            public void onEvent(Session session, int i, Event event) {
                ConnEvent connEvent = new ConnEvent();
                HttpDetectStat httpDetectStat = new HttpDetectStat(str, iConnStrategyRemove);
                int i2 = i == 512 ? 1 : 0;
                httpDetectStat.ret = i2;
                if (i2 == 0 && event != null) {
                    httpDetectStat.code = event.errorCode;
                }
                ALog.m356e("awcn.HttpStrategyDetector", "detect is " + httpDetectStat.ret, session.mSeq, "host", str);
                AppMonitor.getInstance().commitStat(httpDetectStat);
                if (i != 512) {
                    if (i == 1024) {
                        connEvent.isSuccess = false;
                        StrategyCenter.getInstance().notifyConnEvent(str, iConnStrategyRemove, connEvent);
                        HttpStrategyDetector.startHttpDetect(str, z, list);
                        return;
                    }
                    return;
                }
                connEvent.isSuccess = true;
                StrategyCenter.getInstance().notifyConnEvent(str, iConnStrategyRemove, connEvent);
                try {
                    SessionCenter sessionCenter2 = SessionCenter.getInstance();
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append(z ? "https://" : "http://");
                    sb3.append(str);
                    sessionCenter2.get(sb3.toString(), ConnType.TypeLevel.HTTP, 0L);
                } catch (Exception unused) {
                }
            }
        });
        httpSession.mSessionStat.isCommitted = true;
        httpSession.connect();
    }
}
