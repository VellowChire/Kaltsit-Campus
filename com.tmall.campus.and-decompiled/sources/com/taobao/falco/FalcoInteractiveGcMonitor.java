package com.taobao.falco;

import android.app.Activity;
import com.alipay.sdk.p048m.p087u.C3774b;
import com.taobao.analysis.scene.SceneIdentifier;
import com.taobao.analysis.util.ThreadPoolExecutorFactory;
import com.taobao.application.common.Apm$OnAppLaunchListener;
import com.taobao.application.common.ApmManager;
import com.taobao.application.common.IScrollListener;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes6.dex */
public class FalcoInteractiveGcMonitor implements Apm$OnAppLaunchListener, IScrollListener {
    public FalcoGcActionMonitor mIdleMonitor;
    public final int[] mLaunchIntervalSeconds = {3, 5, 10, 20};
    public FalcoGcActionMonitor mLaunchMonitor;
    public volatile boolean mScheduled;
    public FalcoGcActionMonitor mScrollMonitor;

    @Override // com.taobao.application.common.IScrollListener
    public void onDoFrame(long j) {
    }

    @Override // com.taobao.application.common.IScrollListener
    public void onStopMonitorDoFrame() {
    }

    public void init() {
        FalcoGcActionMonitor falcoGcActionMonitor = new FalcoGcActionMonitor();
        this.mLaunchMonitor = falcoGcActionMonitor;
        falcoGcActionMonitor.setTopic("falco.launch_action");
        this.mLaunchMonitor.setSimpleTopic("launch");
        FalcoGcActionMonitor falcoGcActionMonitor2 = new FalcoGcActionMonitor();
        this.mScrollMonitor = falcoGcActionMonitor2;
        falcoGcActionMonitor2.setTopic("falco.scroll_action");
        this.mScrollMonitor.setSimpleTopic("scroll");
        FalcoGcActionMonitor falcoGcActionMonitor3 = new FalcoGcActionMonitor();
        this.mIdleMonitor = falcoGcActionMonitor3;
        falcoGcActionMonitor3.setTopic("falco.idle_action");
        this.mIdleMonitor.setSimpleTopic("idle");
        onLaunchFollowedSeconds();
        ApmManager.addAppLaunchListener(this);
        ApmManager.addScrollListener(this);
    }

    public void onGcMonitorStart(String str) {
        FalcoGcActionMonitor falcoGcActionMonitor;
        if (("falco.load_action".equals(str) || "falco.scroll_action".equals(str)) && (falcoGcActionMonitor = this.mIdleMonitor) != null) {
            long recordStartTimestamp = falcoGcActionMonitor.getRecordStartTimestamp();
            if (recordStartTimestamp == -1 || System.currentTimeMillis() - recordStartTimestamp < C3774b.f5560a) {
                return;
            }
            this.mIdleMonitor.finishDelayed(0);
        }
    }

    public void onGcMonitorFinish(String str) {
        FalcoGcActionMonitor falcoGcActionMonitor;
        if (("falco.load_action".equals(str) || "falco.scroll_action".equals(str)) && (falcoGcActionMonitor = this.mIdleMonitor) != null) {
            falcoGcActionMonitor.setPageName(SceneIdentifier.getCurrentPageNameWithFragment());
            this.mIdleMonitor.setPageUrl(SceneIdentifier.getCurrentPageUrl());
            this.mIdleMonitor.start();
        }
    }

    public void onGcMonitorTickOnce(String str) {
        FalcoGcActionMonitor falcoGcActionMonitor;
        if (!"falco.launch_action".equals(str) || (falcoGcActionMonitor = this.mIdleMonitor) == null) {
            return;
        }
        falcoGcActionMonitor.setPageName(SceneIdentifier.getCurrentPageNameWithFragment());
        this.mIdleMonitor.setPageUrl(SceneIdentifier.getCurrentPageUrl());
        this.mIdleMonitor.start();
    }

    @Override // com.taobao.application.common.IScrollListener
    public void onScrollStart(Activity activity, int i) {
        FalcoGcActionMonitor falcoGcActionMonitor;
        if (i != 1 || (falcoGcActionMonitor = this.mScrollMonitor) == null) {
            return;
        }
        falcoGcActionMonitor.setPageName(SceneIdentifier.getCurrentPageNameWithFragment());
        this.mScrollMonitor.setPageUrl(SceneIdentifier.getCurrentPageUrl());
        this.mScrollMonitor.start();
    }

    @Override // com.taobao.application.common.IScrollListener
    public void onScrollEnd(Activity activity, int i, String str) {
        FalcoGcActionMonitor falcoGcActionMonitor = this.mScrollMonitor;
        if (falcoGcActionMonitor != null) {
            falcoGcActionMonitor.finishDelayedDefault();
        }
    }

    @Override // com.taobao.application.common.IAppLaunchListener
    public void onLaunchChanged(int i, int i2) {
        if (i == 0) {
            if (i2 == 1) {
                onLaunchFollowedSeconds();
            } else if (i2 == 2) {
                ThreadPoolExecutorFactory.submitFalcoScreenShotTask(new Runnable() { // from class: com.taobao.falco.FalcoInteractiveGcMonitor.1
                    @Override // java.lang.Runnable
                    public void run() {
                        if (FalcoInteractiveGcMonitor.this.mLaunchMonitor != null) {
                            FalcoInteractiveGcMonitor.this.mLaunchMonitor.setTopic("falco.launch_action");
                            FalcoInteractiveGcMonitor.this.mLaunchMonitor.setSimpleTopic("launch");
                            FalcoInteractiveGcMonitor.this.mLaunchMonitor.setPageName(SceneIdentifier.getCurrentPageNameWithFragment());
                            FalcoInteractiveGcMonitor.this.mLaunchMonitor.setPageUrl(SceneIdentifier.getCurrentPageUrl());
                            FalcoInteractiveGcMonitor.this.mLaunchMonitor.tickOnce();
                        }
                    }
                });
            }
        }
    }

    public final void onLaunchFollowedSeconds() {
        if (this.mScheduled) {
            return;
        }
        for (final int i : this.mLaunchIntervalSeconds) {
            long jCurrentTimeMillis = (((long) i) * 1000) - (System.currentTimeMillis() - SceneIdentifier.getProcessStartTime());
            if (jCurrentTimeMillis > 0) {
                this.mScheduled = true;
                ThreadPoolExecutorFactory.submitFalcoScreenShotTask(new Runnable() { // from class: com.taobao.falco.FalcoInteractiveGcMonitor.2
                    @Override // java.lang.Runnable
                    public void run() {
                        if (FalcoInteractiveGcMonitor.this.mLaunchMonitor != null) {
                            String str = "_" + i + "s";
                            FalcoInteractiveGcMonitor.this.mLaunchMonitor.setTopic("falco.launch_action" + str);
                            FalcoInteractiveGcMonitor.this.mLaunchMonitor.setSimpleTopic("launch" + str);
                            FalcoInteractiveGcMonitor.this.mLaunchMonitor.setPageName(SceneIdentifier.getCurrentPageNameWithFragment());
                            FalcoInteractiveGcMonitor.this.mLaunchMonitor.setPageUrl(SceneIdentifier.getCurrentPageUrl());
                            FalcoInteractiveGcMonitor.this.mLaunchMonitor.tickOnce();
                        }
                    }
                }, jCurrentTimeMillis, TimeUnit.MILLISECONDS);
            }
        }
    }
}
