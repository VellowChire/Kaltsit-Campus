package anetwork.channel.unified;

import android.os.Handler;
import android.os.HandlerThread;
import anet.channel.AwcnConfig;
import anet.channel.Config;
import anet.channel.GlobalAppRuntimeInfo;
import anet.channel.Session;
import anet.channel.SessionCenter;
import anet.channel.SessionGetCallback;
import anet.channel.appmonitor.AppMonitor;
import anet.channel.entity.ConnInfo;
import anet.channel.entity.ENV;
import anet.channel.entity.SessionType;
import anet.channel.session.HttpSession;
import anet.channel.session.okhttp.OkHttpConnector;
import anet.channel.statist.FragmentParentStatistic;
import anet.channel.util.ALog;
import anet.channel.util.HttpUrl;
import anet.channel.util.StringUtils;
import anetwork.channel.config.NetworkConfigCenter;
import anetwork.channel.entity.RequestConfig;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: loaded from: classes.dex */
public class FragmentationAggregator {
    public static HandlerThread handlerThread;
    public static Handler piorityHandler;
    public FragmentParentStatistic fps;
    public boolean isPacingDelayEnabled;

    /* JADX INFO: renamed from: rc */
    public RequestContext f163rc;
    public ArrayList<FragmentationTask> tasksList;
    public ConcurrentHashMap<FragmentationTask, Integer> tasksStatesMap;
    public Session mulitpathSession = null;
    public boolean isMultipathEnabled = false;
    public long startTimeStamp = 0;
    public long endTimeStamp = 0;

    public FragmentationAggregator(RequestContext requestContext) {
        this.tasksStatesMap = null;
        this.tasksList = null;
        this.fps = null;
        this.f163rc = null;
        this.isPacingDelayEnabled = false;
        this.tasksStatesMap = new ConcurrentHashMap<>();
        this.tasksList = new ArrayList<>();
        this.fps = new FragmentParentStatistic();
        this.f163rc = requestContext;
        this.isPacingDelayEnabled = AwcnConfig.isQoSPacingABSwitch;
    }

    public void initStatisticInfo(String str, String str2, int i, long j, boolean z) {
        this.fps.setBaseInfo(str, str2, i, j, z);
    }

    public synchronized void addTask(FragmentationTask fragmentationTask) {
        fragmentationTask.setParentAggregator(this);
        this.tasksStatesMap.put(fragmentationTask, new Integer(0));
        this.tasksList.add(fragmentationTask);
    }

    public synchronized void updateTaskState(FragmentationTask fragmentationTask, int i) {
        if (fragmentationTask != null) {
            this.tasksStatesMap.put(fragmentationTask, Integer.valueOf(i));
        }
    }

    public synchronized boolean isResponded() {
        Iterator<Map.Entry<FragmentationTask, Integer>> it = this.tasksStatesMap.entrySet().iterator();
        while (it.hasNext()) {
            Integer value = it.next().getValue();
            if (value.intValue() >= 2 && value.intValue() <= 4) {
                return true;
            }
        }
        return false;
    }

    public synchronized boolean isAllTasksFinish() {
        Iterator<Map.Entry<FragmentationTask, Integer>> it = this.tasksStatesMap.entrySet().iterator();
        while (it.hasNext()) {
            Integer value = it.next().getValue();
            if (value.intValue() != 4 && value.intValue() != 5) {
                return false;
            }
        }
        this.endTimeStamp = System.currentTimeMillis();
        commitMetrics();
        return true;
    }

    public synchronized boolean isSuccess() {
        Iterator<FragmentationTask> it = this.tasksList.iterator();
        while (it.hasNext()) {
            if (it.next().getState() != 4) {
                return false;
            }
        }
        return true;
    }

    public synchronized boolean isMultipathAvailable() {
        return this.isMultipathEnabled;
    }

    public synchronized Session getMulitpathSession() {
        return this.mulitpathSession;
    }

    public final void commitMetrics() {
        FragmentParentStatistic fragmentParentStatistic = this.fps;
        fragmentParentStatistic.totalTime = this.endTimeStamp - this.startTimeStamp;
        fragmentParentStatistic.fragmentCount = this.tasksList.size();
        FragmentParentStatistic fragmentParentStatistic2 = this.fps;
        fragmentParentStatistic2.successFragmentCount = 0L;
        fragmentParentStatistic2.failFragmentCount = 0L;
        fragmentParentStatistic2.cancelFragmentCount = 0L;
        fragmentParentStatistic2.multipathActualCount = 0L;
        fragmentParentStatistic2.ret = isSuccess() ? 1 : 0;
        for (FragmentationTask fragmentationTask : this.tasksList) {
            int state = fragmentationTask.getState();
            if (state == 4) {
                this.fps.successFragmentCount++;
                if (fragmentationTask.isMultipath()) {
                    this.fps.multipathActualCount++;
                }
            } else if (state == 6) {
                this.fps.cancelFragmentCount++;
            } else {
                this.fps.failFragmentCount++;
            }
        }
        FragmentParentStatistic fragmentParentStatistic3 = this.fps;
        fragmentParentStatistic3.multipathActual = fragmentParentStatistic3.multipathActualCount > 0;
        AppMonitor.getInstance().commitStat(this.fps);
        ALog.m356e("anet.FragmentationAggregator", "[fragmentation] task, commitStatistic " + this.fps.toString(), this.f163rc.seqNum, new Object[0]);
    }

    public synchronized void cancelAllTask() {
        Iterator<FragmentationTask> it = this.tasksList.iterator();
        while (it.hasNext()) {
            it.next().cancel();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Session getHttpSession() {
        Session session;
        HttpSession httpSession;
        HttpUrl httpUrl = this.f163rc.config.getHttpUrl();
        try {
            session = SessionCenter.getInstance(new Config.Builder().setAppkey(GlobalAppRuntimeInfo.getAppkey()).setEnv(ENV.ONLINE).build()).get(httpUrl, SessionType.SHORT_LINK, 0L);
        } catch (Exception e) {
            e = e;
            session = null;
        }
        try {
            ALog.m356e("anet.FragmentationAggregator", "[fragmentation] task,  getHttpSession SHORT_LINK 1", this.f163rc.seqNum, "session", session);
            httpSession = session;
        } catch (Exception e2) {
            e = e2;
            ALog.m356e("anet.FragmentationAggregator", "[fragmentation] task,  getHttpSession fail =" + e.toString(), this.f163rc.seqNum, new Object[0]);
            httpSession = session;
        }
        if (httpSession == 0) {
            httpSession = new HttpSession(GlobalAppRuntimeInfo.getContext(), new ConnInfo(StringUtils.concatString(httpUrl.scheme(), "://", httpUrl.host()), this.f163rc.seqNum + "_mc", null));
            if (OkHttpConnector.checkEnvAvailable()) {
                httpSession.setUseOkhttp(true);
            }
            ALog.m356e("anet.FragmentationAggregator", "[fragmentation] task,  getHttpSession SHORT_LINK 2", this.f163rc.seqNum, "hs_session", httpSession);
        }
        return httpSession;
    }

    public synchronized Map<String, List<String>> buildResponseHeader(Map<String, List<String>> map) {
        String fragmentsInfo = getFragmentsInfo();
        if (fragmentsInfo == null) {
            return map;
        }
        HashMap map2 = new HashMap();
        ArrayList arrayList = new ArrayList();
        arrayList.add(fragmentsInfo);
        map2.put("f-fragmentation-info", arrayList);
        if (map != null) {
            map2.putAll(map);
        }
        return map2;
    }

    public synchronized void runAllTask() {
        try {
            this.startTimeStamp = System.currentTimeMillis();
            ALog.m356e("anet.FragmentationAggregator", "[fragmentation] the aggregator run all tasks ", this.f163rc.seqNum, new Object[0]);
            HttpUrl httpUrl = this.f163rc.config.getHttpUrl();
            boolean zContainsNonDefaultPort = httpUrl.containsNonDefaultPort();
            if (NetworkConfigCenter.isSpdyEnabled() && !zContainsNonDefaultPort) {
                SessionCenter sessionCenter = RequestConfig.getSessionCenter(this.f163rc.config);
                HttpUrl httpUrl2 = this.f163rc.config.getHttpUrl();
                if (sessionCenter != null && httpUrl2 != null) {
                    ArrayList<FragmentationTask> arrayList = new ArrayList<>();
                    ArrayList<FragmentationTask> arrayList2 = new ArrayList<>();
                    for (FragmentationTask fragmentationTask : this.tasksList) {
                        if (fragmentationTask.isMultipath()) {
                            arrayList2.add(fragmentationTask);
                            this.isMultipathEnabled = true;
                        } else {
                            arrayList.add(fragmentationTask);
                        }
                    }
                    if (arrayList.size() > 0) {
                        sendFragmentTaskQueue(httpUrl, arrayList, false, sessionCenter);
                    }
                    if (arrayList2.size() > 0) {
                        FragmentParentStatistic fragmentParentStatistic = this.fps;
                        fragmentParentStatistic.multipathPlaned = true;
                        fragmentParentStatistic.multipathPlanedCount = arrayList2.size();
                        sendFragmentTaskQueue(httpUrl, arrayList2, true, sessionCenter);
                    }
                    return;
                }
                ALog.m356e("anet.FragmentationAggregator", "[fragmentation] the aggregator run all tasks with SHORT_LINK with NULL session-center/url ", this.f163rc.seqNum, new Object[0]);
                sendQueueShortLink(this.tasksList, false, 0);
                return;
            }
            ALog.m356e("anet.FragmentationAggregator", "[fragmentation] the aggregator run all tasks with SHORT_LINK with abnormal ", this.f163rc.seqNum, new Object[0]);
            sendQueueShortLink(this.tasksList, false, 0);
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void sendFragmentTaskQueue(HttpUrl httpUrl, final ArrayList<FragmentationTask> arrayList, final boolean z, SessionCenter sessionCenter) {
        ALog.m356e("anet.FragmentationAggregator", "[fragmentation] aggregator send fragments queue, queue=[" + arrayList.size() + "], isMultipath=[" + z + "] ", this.f163rc.seqNum, new Object[0]);
        try {
            sessionCenter.asyncGet(httpUrl, SessionType.LONG_LINK, 1200L, z, new SessionGetCallback() { // from class: anetwork.channel.unified.FragmentationAggregator.1
                @Override // anet.channel.SessionGetCallback
                public void onSessionGetSuccess(Session session) {
                    ALog.m356e("anet.FragmentationAggregator", "[fragmentation] aggregator get LONG_LINK success, session=[" + session.mSeq + "], planCell=[" + z + "], actualCell=[" + session.isActualCellular + "], IP=[" + session.getIp() + "]", FragmentationAggregator.this.f163rc.seqNum, new Object[0]);
                    FragmentationAggregator.this.fps.sessionType = SessionType.LONG_LINK;
                    if (z) {
                        if (session.isActualCellular) {
                            FragmentationAggregator.this.mulitpathSession = session;
                        } else {
                            ALog.m356e("anet.FragmentationAggregator", "[fragmentation] aggregator get LONG_LINK (multi-path) failed, dispatch to SHORT_LINK", FragmentationAggregator.this.f163rc.seqNum, new Object[0]);
                            FragmentationAggregator.this.sendQueueShortLink(arrayList, z, 2);
                            return;
                        }
                    }
                    boolean z2 = z;
                    if (FragmentationAggregator.this.f163rc.config.priority == 9 && FragmentationAggregator.this.isPacingDelayEnabled) {
                        ALog.m356e("anet.FragmentationAggregator", "[fragmentation][QoS] priority : LOWEST", FragmentationAggregator.this.f163rc.seqNum, new Object[0]);
                        FragmentationAggregator.this.flushFragments(arrayList, session, FragmentationAggregator.getPiorityHandler(), AwcnConfig.getQosDelayUnit(), z2 ? 1 : 0);
                        return;
                    }
                    ALog.m356e("anet.FragmentationAggregator", "[fragmentation][QoS] priority : " + FragmentationAggregator.this.f163rc.config.priority, FragmentationAggregator.this.f163rc.seqNum, new Object[0]);
                    FragmentationAggregator.this.flushFragments(arrayList, session, null, 0L, z2 ? 1 : 0);
                }

                @Override // anet.channel.SessionGetCallback
                public void onSessionGetFail() {
                    ALog.m356e("anet.FragmentationAggregator", "[fragmentation] aggregator get LONG_LINK failed, isMultipath=[" + z + "]", FragmentationAggregator.this.f163rc.seqNum, new Object[0]);
                    FragmentationAggregator.this.sendQueueShortLink(arrayList, z, 3);
                }
            });
        } catch (Exception e) {
            ALog.m356e("anet.FragmentationAggregator", "[fragmentation] aggregator send fragment queue exception: " + e, this.f163rc.seqNum, new Object[0]);
            sendQueueShortLink(arrayList, z, 4);
        }
    }

    public final String getFragmentsInfo() {
        if (this.tasksList.isEmpty()) {
            return null;
        }
        if (this.tasksList.size() == 1) {
            return this.tasksList.get(0).getRangeInfo();
        }
        StringBuilder sb = new StringBuilder();
        Iterator<FragmentationTask> it = this.tasksList.iterator();
        while (it.hasNext()) {
            sb.append(it.next().getRangeInfo());
            sb.append(SymbolExpUtil.SYMBOL_COMMA);
        }
        sb.deleteCharAt(sb.length() - 1);
        return sb.toString();
    }

    public final void sendQueueShortLink(ArrayList<FragmentationTask> arrayList, boolean z, int i) {
        this.fps.sessionType = SessionType.SHORT_LINK;
        Session httpSession = getHttpSession();
        if (httpSession != null) {
            if (z) {
                ALog.m356e("anet.FragmentationAggregator", "[fragmentation] aggregator get SHORT_LINK (multi-path) success, session=[" + httpSession.mSeq + "]", this.f163rc.seqNum, new Object[0]);
                httpSession.setForceCellular(true);
            }
            RequestContext requestContext = this.f163rc;
            if (requestContext.config.priority == 9 && this.isPacingDelayEnabled) {
                ALog.m356e("anet.FragmentationAggregator", "[fragmentation][QoS] (SHORT_LINK) priority : LOWEST", requestContext.seqNum, new Object[0]);
                flushFragments(arrayList, httpSession, getPiorityHandler(), AwcnConfig.getQosDelayUnit(), i);
            } else {
                ALog.m356e("anet.FragmentationAggregator", "[fragmentation][QoS] (SHORT_LINK) priority : " + this.f163rc.config.priority, this.f163rc.seqNum, new Object[0]);
                flushFragments(arrayList, httpSession, null, 0L, i);
            }
        }
        if (z) {
            this.mulitpathSession = httpSession;
        }
    }

    public final void flushFragments(ArrayList<FragmentationTask> arrayList, final Session session, Handler handler, long j, final int i) {
        int i2 = 0;
        if (handler != null) {
            ALog.m356e("anet.FragmentationAggregator", "[fragmentation][QoS] flush fragments with delay, unit : " + j, this.f163rc.seqNum, new Object[0]);
            FragmentParentStatistic fragmentParentStatistic = this.fps;
            RequestConfig requestConfig = this.f163rc.config;
            fragmentParentStatistic.priorityLevel = requestConfig.priority;
            fragmentParentStatistic.scene = requestConfig.getBizScene();
            for (final FragmentationTask fragmentationTask : arrayList) {
                long j2 = ((long) i2) * j * ((long) this.f163rc.config.priority);
                i2++;
                FragmentParentStatistic fragmentParentStatistic2 = this.fps;
                fragmentationTask.setScenePriority(fragmentParentStatistic2.scene, fragmentParentStatistic2.priorityLevel);
                handler.postDelayed(new Runnable() { // from class: anetwork.channel.unified.FragmentationAggregator.2
                    @Override // java.lang.Runnable
                    public void run() {
                        fragmentationTask.setGetLongMultiPathRet(i);
                        fragmentationTask.download(session);
                    }
                }, j2);
            }
            return;
        }
        ALog.m356e("anet.FragmentationAggregator", "[fragmentation][QoS] flush fragments immediately, count : " + arrayList.size(), this.f163rc.seqNum, new Object[0]);
        for (FragmentationTask fragmentationTask2 : arrayList) {
            fragmentationTask2.setGetLongMultiPathRet(i);
            fragmentationTask2.download(session);
        }
    }

    public static synchronized Handler getPiorityHandler() {
        Handler handler = piorityHandler;
        if (handler != null) {
            return handler;
        }
        HandlerThread handlerThread2 = new HandlerThread("FragmentationPriorityHandlerThread");
        handlerThread = handlerThread2;
        handlerThread2.start();
        Handler handler2 = new Handler(handlerThread.getLooper());
        piorityHandler = handler2;
        return handler2;
    }
}
