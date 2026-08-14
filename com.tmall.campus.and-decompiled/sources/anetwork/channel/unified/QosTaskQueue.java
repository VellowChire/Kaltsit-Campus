package anetwork.channel.unified;

import anet.channel.session.dns.NavigationHelper;
import anet.channel.session.okhttp.OkHttpConnector;
import anet.channel.status.NetworkStatusHelper;
import anet.channel.thread.ThreadPoolExecutorFactory;
import anet.channel.util.ALog;
import anetwork.channel.entity.RequestConfig;
import anetwork.channel.monitor.NetworkQoSCenter;
import anetwork.channel.unified.DownloadResourcePriorityConf;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public class QosTaskQueue implements NavigationHelper.IBlockingResourceListener {
    public static QosTaskQueue instance = new QosTaskQueue();
    public static int currentScene = 0;
    public static int blockingResourceScene = 0;
    public ConcurrentLinkedQueue<RequestContext> goldQueue = new ConcurrentLinkedQueue<>();
    public ConcurrentLinkedQueue<RequestContext> sliverQueue = new ConcurrentLinkedQueue<>();
    public ConcurrentLinkedQueue<RequestContext> copperQueue = new ConcurrentLinkedQueue<>();
    public AtomicInteger goldTaskCount = new AtomicInteger(0);
    public AtomicInteger sliverTaskCount = new AtomicInteger(0);
    public AtomicInteger copperTaskCount = new AtomicInteger(0);
    public AtomicInteger blockingTaskCount = new AtomicInteger(0);
    public ArrayList<RequestContext> holdingOnMessageTasks = new ArrayList<>();

    public static QosTaskQueue getInstance() {
        return instance;
    }

    public synchronized void offerRequest(RequestContext requestContext) {
        if (requestContext != null) {
            try {
                RequestConfig requestConfig = requestContext.config;
                if (requestConfig != null) {
                    int i = requestConfig.resourceScene;
                    int i2 = currentScene;
                    if (i == i2 && i2 != 0) {
                        int i3 = requestConfig.bandwidthLevel;
                        if (i3 == 0) {
                            this.goldTaskCount.incrementAndGet();
                            ALog.m356e("RemoteFeatureQoS", "sending GOLD task with block scene=" + currentScene, requestContext.seqNum, new Object[0]);
                        } else if (i3 == 1) {
                            this.sliverTaskCount.incrementAndGet();
                            ALog.m356e("RemoteFeatureQoS", "sending SLIVER task with block scene=" + currentScene, requestContext.seqNum, new Object[0]);
                        } else {
                            this.copperTaskCount.incrementAndGet();
                            ALog.m356e("RemoteFeatureQoS", "sending COPPER task with block scene=" + currentScene, requestContext.seqNum, new Object[0]);
                        }
                        this.blockingTaskCount.incrementAndGet();
                        requestContext.config.isBlockingResource = true;
                        blockingResourceScene = currentScene;
                        sendingRequest(requestContext, false, true);
                    } else {
                        if (i == 1 && !requestContext.isHoldOnDone) {
                            ALog.m356e("RemoteFeatureQoS", "hold on this MESSAGE task", requestContext.seqNum, new Object[0]);
                            holdOnMessageTasks(requestContext);
                            return;
                        }
                        int i4 = requestContext.config.bandwidthLevel;
                        if (i4 == 0) {
                            this.goldQueue.add(requestContext);
                            ALog.m356e("RemoteFeatureQoS", "offering GOLD task with scene=" + currentScene, requestContext.seqNum, new Object[0]);
                        } else if (i4 == 1) {
                            this.sliverQueue.add(requestContext);
                            ALog.m356e("RemoteFeatureQoS", "offering SLIVER task with scene=" + currentScene, requestContext.seqNum, new Object[0]);
                        } else {
                            this.copperQueue.add(requestContext);
                            ALog.m356e("RemoteFeatureQoS", "offering COPPER task with scene=" + currentScene, requestContext.seqNum, new Object[0]);
                        }
                        if (this.blockingTaskCount.get() == 0) {
                            sendingQueuedTask(requestContext);
                        } else {
                            ALog.m356e("RemoteFeatureQoS", "there is blocking task [count=" + this.blockingTaskCount.get() + "] running...", requestContext.seqNum, new Object[0]);
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void holdOnMessageTasks(final RequestContext requestContext) {
        requestContext.isHoldOnDone = true;
        synchronized (this.holdingOnMessageTasks) {
            this.holdingOnMessageTasks.add(requestContext);
        }
        ThreadPoolExecutorFactory.submitScheduledTask(new Runnable() { // from class: anetwork.channel.unified.QosTaskQueue.1
            @Override // java.lang.Runnable
            public void run() {
                RequestContext requestContext2;
                synchronized (QosTaskQueue.this.holdingOnMessageTasks) {
                    try {
                        if (QosTaskQueue.this.holdingOnMessageTasks.contains(requestContext)) {
                            QosTaskQueue.this.holdingOnMessageTasks.remove(requestContext);
                            requestContext2 = requestContext;
                        } else {
                            requestContext2 = null;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (requestContext2 != null) {
                    ALog.m356e("RemoteFeatureQoS", "re-offer hold-on task [" + requestContext.seqNum + "]", requestContext.seqNum, new Object[0]);
                    QosTaskQueue.instance.offerRequest(requestContext);
                }
            }
        }, 500L, TimeUnit.MILLISECONDS);
    }

    public final void sendingQueuedTask(RequestContext requestContext) {
        ALog.m356e("RemoteFeatureQoS", "sending queued task...", requestContext.seqNum, new Object[0]);
        pollQueuingGoldTask(requestContext.seqNum, false);
        if (this.goldTaskCount.get() == 0) {
            pollQueuingSliverTask(requestContext.seqNum, false);
            pollQueuingCopperTask(requestContext.seqNum, false);
        }
        ALog.m356e("RemoteFeatureQoS", "after sending request, running-task: " + this.goldTaskCount.get() + "/" + this.sliverTaskCount.get() + "/" + this.copperTaskCount.get() + ", queue-task: " + this.goldQueue.size() + "/" + this.sliverQueue.size() + "/" + this.copperQueue.size(), requestContext.seqNum, new Object[0]);
    }

    public final void pollQueuingGoldTask(String str, boolean z) {
        while (this.goldQueue.size() > 0 && this.goldTaskCount.get() < 3) {
            RequestContext requestContextPoll = this.goldQueue.poll();
            if (requestContextPoll != null) {
                this.goldTaskCount.incrementAndGet();
                ALog.m356e("RemoteFeatureQoS", "peek a queued GOLD task[" + requestContextPoll.seqNum + "]", str, new Object[0]);
                sendingRequest(requestContextPoll, z, false);
            }
        }
    }

    public final void pollQueuingSliverTask(String str, boolean z) {
        while (this.sliverQueue.size() > 0 && this.goldTaskCount.get() + this.sliverTaskCount.get() < 3) {
            RequestContext requestContextPoll = this.sliverQueue.poll();
            if (requestContextPoll != null) {
                this.sliverTaskCount.incrementAndGet();
                ALog.m356e("RemoteFeatureQoS", "peek a queued SLIVER task[" + requestContextPoll.seqNum + "]", str, new Object[0]);
                sendingRequest(requestContextPoll, z, false);
            }
        }
    }

    public final void pollQueuingCopperTask(String str, boolean z) {
        while (this.copperQueue.size() > 0 && this.goldTaskCount.get() + this.sliverTaskCount.get() + this.copperTaskCount.get() < 3) {
            RequestContext requestContextPoll = this.copperQueue.poll();
            if (requestContextPoll != null) {
                this.copperTaskCount.incrementAndGet();
                ALog.m356e("RemoteFeatureQoS", "peek a queued COPPER task[" + requestContextPoll.seqNum + "]", str, new Object[0]);
                sendingRequest(requestContextPoll, z, false);
            }
        }
    }

    public void pollQueuingTask(RequestContext requestContext) {
        if (requestContext == null || requestContext.config == null) {
            return;
        }
        ALog.m356e("RemoteFeatureQoS", "polling queued task...", requestContext.seqNum, new Object[0]);
        RequestConfig requestConfig = requestContext.config;
        DownloadResourcePriorityConf.DynamicResource dynamicResource = requestConfig.vipDynamicResource;
        if (dynamicResource != null) {
            dynamicResource.isDownloadCompleted = true;
        }
        decrementTaskCount(requestConfig);
        if (this.blockingTaskCount.get() > 0 && blockingResourceScene == currentScene) {
            ALog.m356e("RemoteFeatureQoS", "there is still blocking task running: count=" + this.blockingTaskCount.get() + ", scene=" + currentScene, requestContext.seqNum, new Object[0]);
            return;
        }
        pollQueuingGoldTask(requestContext.seqNum, true);
        if (this.goldTaskCount.get() == 0) {
            pollQueuingSliverTask(requestContext.seqNum, true);
            pollQueuingCopperTask(requestContext.seqNum, true);
        }
        ALog.m356e("RemoteFeatureQoS", "after polling request, running-task: " + this.goldTaskCount.get() + "/" + this.sliverTaskCount.get() + "/" + this.copperTaskCount.get() + ", queue-task: " + this.goldQueue.size() + "/" + this.sliverQueue.size() + "/" + this.copperQueue.size(), requestContext.seqNum, new Object[0]);
    }

    public final synchronized void decrementTaskCount(RequestConfig requestConfig) {
        try {
            int i = requestConfig.bandwidthLevel;
            if (i == 0) {
                if (this.goldTaskCount.get() > 0) {
                    this.goldTaskCount.decrementAndGet();
                }
            } else if (i == 1) {
                if (this.sliverTaskCount.get() > 0) {
                    this.sliverTaskCount.decrementAndGet();
                }
            } else if (i == 2 && this.copperTaskCount.get() > 0) {
                this.copperTaskCount.decrementAndGet();
            }
            if (requestConfig.isBlockingResource && this.blockingTaskCount.get() > 0) {
                this.blockingTaskCount.decrementAndGet();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void sendingRequest(RequestContext requestContext, boolean z, boolean z2) {
        RequestConfig requestConfig;
        NetworkTask networkTask;
        if (requestContext == null || (requestConfig = requestContext.config) == null) {
            return;
        }
        if (!z2) {
            boolean z3 = requestConfig.isRemoteCriticalPlan;
            int i = requestConfig.bandwidthLevel;
            if (i == 1) {
                if (!DownloadResourcePriorityConf.isDownloadCompleted(0, z3)) {
                    ALog.m356e("RemoteFeatureQoS", "the GOLD task is not completed, set SLIVER task recv rate limitation", requestContext.seqNum, new Object[0]);
                    requestContext.config.setRecvRateBpsLimitation(false, (int) ((z3 ? 0.30000001192092896d : 0.6000000238418579d) * 5242880.0d));
                } else if (!z3) {
                    ALog.m356e("RemoteFeatureQoS", "the GOLD task is completed, don't set SLIVER task recv rate limitation", requestContext.seqNum, new Object[0]);
                } else {
                    requestContext.config.setRecvRateBpsLimitation(false, 1572864);
                }
            } else if (i == 2) {
                if (!DownloadResourcePriorityConf.isDownloadCompleted(0, z3) && !DownloadResourcePriorityConf.isDownloadCompleted(1, z3)) {
                    ALog.m356e("RemoteFeatureQoS", "the GOLD/SLIVER task is not completed, set COPPER task recv rate limitation", requestContext.seqNum, new Object[0]);
                    requestContext.config.setRecvRateBpsLimitation(false, (int) ((z3 ? 0.10000000149011612d : 0.15000000596046448d) * 5242880.0d));
                } else if (!z3) {
                    ALog.m356e("RemoteFeatureQoS", "the GOLD/SLIVER task is completed, don't set COPPER task recv rate limitation", requestContext.seqNum, new Object[0]);
                } else {
                    requestContext.config.setRecvRateBpsLimitation(false, 524288);
                }
            }
        }
        RequestConfig requestConfig2 = requestContext.config;
        if (requestConfig2.bandwidthLevel == 0 && requestConfig2.isBizRangeEnable()) {
            ArrayList<NetworkQoSCenter.FragmentationRecommender.Fragment> fragmentationControl = requestContext.config.getFragmentationControl();
            if (fragmentationControl != null && fragmentationControl.size() > 0) {
                requestContext.config.f160rs.fragmented = true;
                ALog.m356e("RemoteFeatureQoS", "sending with fragmentation...", requestContext.seqNum, new Object[0]);
                startFragmentsTasks(requestContext, fragmentationControl);
                return;
            }
            networkTask = new NetworkTask(requestContext, null, null);
        } else {
            networkTask = null;
        }
        if (networkTask == null) {
            networkTask = new NetworkTask(requestContext, null, null);
            requestContext.runningTask = networkTask;
            if (OkHttpConnector.checkEnvAvailable()) {
                networkTask.isForceOkHttpEnabled = true;
            }
        }
        ALog.m356e("RemoteFeatureQoS", "sending request.... [mt=" + requestContext.config.getMaxRetryTime() + "]", requestContext.seqNum, new Object[0]);
        if (z) {
            ThreadPoolExecutorFactory.submitBackupTask(networkTask);
        } else {
            networkTask.run();
        }
    }

    public static void startFragmentsTasks(RequestContext requestContext, ArrayList<NetworkQoSCenter.FragmentationRecommender.Fragment> arrayList) {
        ALog.m356e("RemoteFeatureQoS", "[fragmentation] start fragmentation concurrency tasks", requestContext.seqNum, new Object[0]);
        FragmentationAggregator fragmentationAggregator = new FragmentationAggregator(requestContext);
        requestContext.fragmentationAggregator = fragmentationAggregator;
        int i = NetworkStatusHelper.getStatus().isMobile() ? 1 : 2;
        try {
            fragmentationAggregator.initStatisticInfo(requestContext.config.getAwcnRequest().getHost(), requestContext.config.getUrlString(), i, requestContext.config.getFileLength(), requestContext.config.isRange());
        } catch (Exception e) {
            requestContext.config.f160rs.msg = "[fragmentation] init aggregator statistic error, exception:[" + e + "]";
            ALog.m356e("RemoteFeatureQoS", requestContext.config.f160rs.msg, requestContext.seqNum, new Object[0]);
        }
        Iterator<NetworkQoSCenter.FragmentationRecommender.Fragment> it = arrayList.iterator();
        while (it.hasNext()) {
            fragmentationAggregator.addTask(new FragmentationTask(requestContext, it.next(), i));
        }
        fragmentationAggregator.runAllTask();
    }
}
