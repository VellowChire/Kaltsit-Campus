package anet.channel.detect;

import android.content.Context;
import anet.channel.AwcnConfig;
import anet.channel.GlobalAppRuntimeInfo;
import anet.channel.RequestCb;
import anet.channel.Session;
import anet.channel.appmonitor.AppMonitor;
import anet.channel.bytes.ByteArray;
import anet.channel.entity.ConnInfo;
import anet.channel.entity.ConnType;
import anet.channel.entity.Event;
import anet.channel.entity.EventCb;
import anet.channel.request.Request;
import anet.channel.session.HttpConnector;
import anet.channel.session.TnetSpdySession;
import anet.channel.statist.HorseRaceStat;
import anet.channel.statist.RequestStatistic;
import anet.channel.strategy.ConnProtocol;
import anet.channel.strategy.IConnStrategy;
import anet.channel.strategy.IStrategyListener;
import anet.channel.strategy.ProxyStrategy;
import anet.channel.strategy.StrategyCenter;
import anet.channel.strategy.StrategyResultParser;
import anet.channel.strategy.utils.Utils;
import anet.channel.thread.ThreadPoolExecutorFactory;
import anet.channel.util.ALog;
import anet.channel.util.AppLifecycle;
import anet.channel.util.HttpUrl;
import anet.channel.util.TlsSniSocketFactory;
import com.ali.user.open.tbauth.TbAuthConstants;
import com.bykv.p828vk.component.ttvideo.LiveConfigKey;
import com.taobao.android.weex_framework.util.AtomString;
import java.io.IOException;
import java.net.Socket;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.atomic.AtomicInteger;
import org.android.netutil.PingResponse;
import org.android.netutil.PingTask;

/* JADX INFO: loaded from: classes.dex */
public class HorseRaceDetector {
    public TreeMap<String, StrategyResultParser.HrTask> tasks = new TreeMap<>();
    public AtomicInteger seq = new AtomicInteger(1);

    public final void runnableTask() {
        ALog.m356e("anet.HorseRaceDetector", "network detect thread start", null, new Object[0]);
        while (true) {
            synchronized (this.tasks) {
                try {
                    if (!AwcnConfig.isHorseRaceEnable()) {
                        this.tasks.clear();
                        return;
                    }
                    Map.Entry<String, StrategyResultParser.HrTask> entryPollFirstEntry = this.tasks.pollFirstEntry();
                    if (entryPollFirstEntry == null) {
                        return;
                    }
                    try {
                        startTask(entryPollFirstEntry.getValue());
                    } catch (Exception e) {
                        ALog.m355e("anet.HorseRaceDetector", "start hr task failed", null, e, new Object[0]);
                    }
                } finally {
                }
            }
        }
    }

    public void register() {
        StrategyCenter.getInstance().registerListener(new IStrategyListener() { // from class: anet.channel.detect.HorseRaceDetector.1
            @Override // anet.channel.strategy.IStrategyListener
            public void onStrategyUpdated(StrategyResultParser.HttpDnsResponse httpDnsResponse) {
                StrategyResultParser.HrTask[] hrTaskArr;
                int i = 0;
                ALog.m357i("anet.HorseRaceDetector", "onStrategyUpdated", null, new Object[0]);
                if (!AwcnConfig.isHorseRaceEnable() || (hrTaskArr = httpDnsResponse.hrTasks) == null || hrTaskArr.length == 0) {
                    return;
                }
                synchronized (HorseRaceDetector.this.tasks) {
                    while (true) {
                        try {
                            StrategyResultParser.HrTask[] hrTaskArr2 = httpDnsResponse.hrTasks;
                            if (i < hrTaskArr2.length) {
                                StrategyResultParser.HrTask hrTask = hrTaskArr2[i];
                                HorseRaceDetector.this.tasks.put(hrTask.host, hrTask);
                                i++;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
            }
        });
        AppLifecycle.registerLifecycleListener(new AppLifecycle.AppLifecycleListener() { // from class: anet.channel.detect.HorseRaceDetector.2
            @Override // anet.channel.util.AppLifecycle.AppLifecycleListener
            public void forground() {
            }

            @Override // anet.channel.util.AppLifecycle.AppLifecycleListener
            public void background() {
                ALog.m357i("anet.HorseRaceDetector", AtomString.ATOM_EXT_background, null, new Object[0]);
                if (AwcnConfig.isHorseRaceEnable()) {
                    ThreadPoolExecutorFactory.submitHRTask(new Runnable() { // from class: anet.channel.detect.HorseRaceDetector.2.1
                        @Override // java.lang.Runnable
                        public void run() {
                            HorseRaceDetector.this.runnableTask();
                        }
                    });
                }
            }
        });
    }

    public final void startTask(StrategyResultParser.HrTask hrTask) {
        StrategyResultParser.Strategy[] strategyArr = hrTask.strategies;
        if (strategyArr == null || strategyArr.length == 0) {
            return;
        }
        String str = hrTask.host;
        int i = 0;
        while (true) {
            StrategyResultParser.Strategy[] strategyArr2 = hrTask.strategies;
            if (i >= strategyArr2.length) {
                return;
            }
            StrategyResultParser.Strategy strategy = strategyArr2[i];
            String str2 = strategy.aisles.protocol;
            if (str2.equalsIgnoreCase("http") || str2.equalsIgnoreCase("https")) {
                startShortLinkTask(str, strategy);
            } else if (str2.equalsIgnoreCase("http2") || str2.equalsIgnoreCase("spdy") || str2.equalsIgnoreCase(LiveConfigKey.QUIC)) {
                startLongLinkTask(str, strategy);
            } else if (str2.equalsIgnoreCase(LiveConfigKey.TCP)) {
                startTcpTask(str, strategy);
            }
            i++;
        }
    }

    public final void startShortLinkTask(String str, StrategyResultParser.Strategy strategy) {
        HttpUrl httpUrl = HttpUrl.parse(strategy.aisles.protocol + "://" + str + strategy.path);
        if (httpUrl == null) {
            return;
        }
        ALog.m357i("anet.HorseRaceDetector", "startShortLinkTask", null, "url", httpUrl);
        Request requestBuild = new Request.Builder().setUrl(httpUrl).addHeader("Connection", "close").setConnectTimeout(strategy.aisles.cto).setReadTimeout(strategy.aisles.rto).setRedirectEnable(false).setSslSocketFactory(new TlsSniSocketFactory(str)).setSeq("HR" + this.seq.getAndIncrement()).build();
        requestBuild.setDnsOptimize(strategy.f155ip, strategy.aisles.port);
        long jCurrentTimeMillis = System.currentTimeMillis();
        HttpConnector.Response responseConnect = HttpConnector.connect(requestBuild);
        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
        HorseRaceStat horseRaceStat = new HorseRaceStat(str, strategy);
        horseRaceStat.connTime = jCurrentTimeMillis2;
        int i = responseConnect.httpCode;
        if (i <= 0) {
            horseRaceStat.connErrorCode = i;
        } else {
            horseRaceStat.connRet = 1;
            horseRaceStat.reqRet = responseConnect.httpCode == 200 ? 1 : 0;
            horseRaceStat.reqErrorCode = responseConnect.httpCode;
            horseRaceStat.reqTime = horseRaceStat.connTime;
        }
        startPing6Task(strategy.f155ip, horseRaceStat);
        AppMonitor.getInstance().commitStat(horseRaceStat);
    }

    public final void startLongLinkTask(String str, final StrategyResultParser.Strategy strategy) {
        ConnProtocol connProtocolValueOf = ConnProtocol.valueOf(strategy.aisles);
        ConnType connTypeValueOf = ConnType.valueOf(connProtocolValueOf);
        if (connTypeValueOf == null) {
            return;
        }
        ALog.m357i("anet.HorseRaceDetector", "startLongLinkTask", null, "host", str, TbAuthConstants.f4322IP, strategy.f155ip, "port", Integer.valueOf(strategy.aisles.port), "protocol", connProtocolValueOf);
        final String str2 = "HR" + this.seq.getAndIncrement();
        Context context = GlobalAppRuntimeInfo.getContext();
        StringBuilder sb = new StringBuilder();
        sb.append(connTypeValueOf.isSSL() ? "https://" : "http://");
        sb.append(str);
        final TnetSpdySession tnetSpdySession = new TnetSpdySession(context, new ConnInfo(sb.toString(), str2, makeConnStrategy(connProtocolValueOf, strategy)));
        final HorseRaceStat horseRaceStat = new HorseRaceStat(str, strategy);
        final long jCurrentTimeMillis = System.currentTimeMillis();
        tnetSpdySession.registerEventcb(257, new EventCb() { // from class: anet.channel.detect.HorseRaceDetector.3
            @Override // anet.channel.entity.EventCb
            public void onEvent(Session session, int i, Event event) {
                if (horseRaceStat.connTime != 0) {
                    return;
                }
                horseRaceStat.connTime = System.currentTimeMillis() - jCurrentTimeMillis;
                if (i == 1) {
                    ALog.m357i("anet.HorseRaceDetector", "tnetSpdySession connect success", str2, new Object[0]);
                    horseRaceStat.connRet = 1;
                    HttpUrl httpUrl = HttpUrl.parse(session.getHost() + strategy.path);
                    if (httpUrl == null) {
                        return;
                    }
                    tnetSpdySession.request(new Request.Builder().setUrl(httpUrl).setReadTimeout(strategy.aisles.rto).setRedirectEnable(false).setSeq(str2).build(), new RequestCb() { // from class: anet.channel.detect.HorseRaceDetector.3.1
                        @Override // anet.channel.RequestCb
                        public void onDataReceive(ByteArray byteArray, boolean z) {
                        }

                        @Override // anet.channel.RequestCb
                        public void onResponseCode(int i2, Map<String, List<String>> map) {
                            horseRaceStat.reqErrorCode = i2;
                        }

                        @Override // anet.channel.RequestCb
                        public void onFinish(int i2, String str3, RequestStatistic requestStatistic) {
                            ALog.m357i("anet.HorseRaceDetector", "LongLinkTask request finish", str2, "statusCode", Integer.valueOf(i2), "msg", str3);
                            if (horseRaceStat.reqErrorCode == 0) {
                                horseRaceStat.reqErrorCode = i2;
                            } else {
                                HorseRaceStat horseRaceStat2 = horseRaceStat;
                                horseRaceStat2.reqRet = horseRaceStat2.reqErrorCode == 200 ? 1 : 0;
                            }
                            HorseRaceStat horseRaceStat3 = horseRaceStat;
                            long jCurrentTimeMillis2 = System.currentTimeMillis();
                            C11033 c11033 = C11033.this;
                            horseRaceStat3.reqTime = (jCurrentTimeMillis2 - jCurrentTimeMillis) + horseRaceStat.connTime;
                            synchronized (horseRaceStat) {
                                horseRaceStat.notify();
                            }
                        }
                    });
                    return;
                }
                horseRaceStat.connErrorCode = event.errorCode;
                synchronized (horseRaceStat) {
                    horseRaceStat.notify();
                }
            }
        });
        tnetSpdySession.connect();
        synchronized (horseRaceStat) {
            try {
                try {
                    int i = strategy.aisles.cto;
                    if (i == 0) {
                        i = 10000;
                    }
                    horseRaceStat.wait(i);
                    if (horseRaceStat.connTime == 0) {
                        horseRaceStat.connTime = System.currentTimeMillis() - jCurrentTimeMillis;
                    }
                    startPing6Task(strategy.f155ip, horseRaceStat);
                    AppMonitor.getInstance().commitStat(horseRaceStat);
                } catch (InterruptedException unused) {
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        tnetSpdySession.close(false, "HorseRace close");
    }

    public static IConnStrategy makeConnStrategy(final ConnProtocol connProtocol, final StrategyResultParser.Strategy strategy) {
        return new IConnStrategy() { // from class: anet.channel.detect.HorseRaceDetector.4
            @Override // anet.channel.strategy.IConnStrategy
            public String getAccessPoint() {
                return null;
            }

            @Override // anet.channel.strategy.IConnStrategy
            public Map<String, Object> getCommonInfo() {
                return null;
            }

            @Override // anet.channel.strategy.IConnStrategy
            public int getHeartbeat() {
                return 0;
            }

            @Override // anet.channel.strategy.IConnStrategy
            public int getIpSource() {
                return 2;
            }

            @Override // anet.channel.strategy.IConnStrategy
            public int getIpType() {
                return 1;
            }

            @Override // anet.channel.strategy.IConnStrategy
            public List<ProxyStrategy> getProxyStrategies() {
                return null;
            }

            @Override // anet.channel.strategy.IConnStrategy
            public int getRetryTimes() {
                return 0;
            }

            @Override // anet.channel.strategy.IConnStrategy
            public int getStatus() {
                return -1;
            }

            @Override // anet.channel.strategy.IConnStrategy
            public String getUnit() {
                return null;
            }

            @Override // anet.channel.strategy.IConnStrategy
            public boolean isSupportMultiPath() {
                return false;
            }

            @Override // anet.channel.strategy.IConnStrategy
            public String getIp() {
                return strategy.f155ip;
            }

            @Override // anet.channel.strategy.IConnStrategy
            public int getPort() {
                return strategy.aisles.port;
            }

            @Override // anet.channel.strategy.IConnStrategy
            public ConnProtocol getProtocol() {
                return connProtocol;
            }

            @Override // anet.channel.strategy.IConnStrategy
            public int getConnectionTimeout() {
                return strategy.aisles.cto;
            }

            @Override // anet.channel.strategy.IConnStrategy
            public int getReadTimeout() {
                return strategy.aisles.rto;
            }
        };
    }

    public final void startTcpTask(String str, StrategyResultParser.Strategy strategy) {
        String str2 = "HR" + this.seq.getAndIncrement();
        ALog.m357i("anet.HorseRaceDetector", "startTcpTask", str2, TbAuthConstants.f4322IP, strategy.f155ip, "port", Integer.valueOf(strategy.aisles.port));
        HorseRaceStat horseRaceStat = new HorseRaceStat(str, strategy);
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            Socket socket = new Socket(strategy.f155ip, strategy.aisles.port);
            int i = strategy.aisles.cto;
            if (i == 0) {
                i = 10000;
            }
            socket.setSoTimeout(i);
            ALog.m357i("anet.HorseRaceDetector", "socket connect success", str2, new Object[0]);
            horseRaceStat.connRet = 1;
            horseRaceStat.connTime = System.currentTimeMillis() - jCurrentTimeMillis;
            socket.close();
        } catch (IOException unused) {
            horseRaceStat.connTime = System.currentTimeMillis() - jCurrentTimeMillis;
            horseRaceStat.connErrorCode = -404;
        }
        AppMonitor.getInstance().commitStat(horseRaceStat);
    }

    public final void startPing6Task(String str, HorseRaceStat horseRaceStat) {
        if (Utils.isIPV6Address(str)) {
            try {
                PingResponse pingResponse = new PingTask(str, 1000, 3, 0, 0).launch().get();
                if (pingResponse == null) {
                    return;
                }
                horseRaceStat.pingSuccessCount = pingResponse.getSuccessCnt();
                horseRaceStat.pingTimeoutCount = 3 - horseRaceStat.pingSuccessCount;
                horseRaceStat.localIP = pingResponse.getLocalIPStr();
            } catch (Throwable th) {
                ALog.m355e("anet.HorseRaceDetector", "ping6 task fail.", null, th, new Object[0]);
            }
        }
    }
}
