package com.taobao.monitor.impl.processor.launcher;

import android.app.Activity;
import com.taobao.analysis.scene.SceneIdentifier;
import com.taobao.application.common.data.AppLaunchHelper;
import com.taobao.monitor.impl.common.DynamicConstants;
import com.taobao.monitor.impl.data.GlobalStats;
import com.taobao.monitor.impl.processor.IProcessor;
import com.taobao.monitor.impl.trace.ActivityLifeCycleDispatcher;
import com.taobao.monitor.impl.util.PageUtils;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class LauncherModelLifeCycle implements ActivityLifeCycleDispatcher.IActivityLifeCycle, IProcessor.IProcessorLifeCycle {
    public LauncherProcessor launcherProcessor = null;
    public int count = 0;
    public int fbCount = 0;
    public final LauncherProcessorFactory factory = new LauncherProcessorFactory();

    @Override // com.taobao.monitor.impl.processor.IProcessor.IProcessorLifeCycle
    public void processorOnStart(IProcessor iProcessor) {
    }

    @Override // com.taobao.monitor.impl.trace.ActivityLifeCycleDispatcher.IActivityLifeCycle
    public void onActivityCreated(Activity activity, Map<String, Object> map, long j) {
        Object obj = map.get("outLink");
        if (this.count == 0) {
            LauncherProcessor launcherProcessorCreateLauncherProcessor = createLauncherProcessor(obj != null, j);
            this.launcherProcessor = launcherProcessorCreateLauncherProcessor;
            if (launcherProcessorCreateLauncherProcessor != null) {
                launcherProcessorCreateLauncherProcessor.setLifeCycle(this);
            }
        } else if (DynamicConstants.needPreHotLaunchJudge && this.fbCount == 0 && this.launcherProcessor == null) {
            LauncherProcessor launcherProcessorCreateLinkManagerProcessor = this.factory.createLinkManagerProcessor("HOT", j);
            this.launcherProcessor = launcherProcessorCreateLinkManagerProcessor;
            if (launcherProcessorCreateLinkManagerProcessor != null) {
                launcherProcessorCreateLinkManagerProcessor.setLifeCycle(this);
            }
        }
        LauncherProcessor launcherProcessor = this.launcherProcessor;
        if (launcherProcessor != null) {
            launcherProcessor.onActivityCreated(activity, map, j);
        }
        this.count++;
    }

    @Override // com.taobao.monitor.impl.trace.ActivityLifeCycleDispatcher.IActivityLifeCycle
    public void onActivityStarted(Activity activity, long j) {
        int i = this.fbCount + 1;
        this.fbCount = i;
        if (i == 1 && this.launcherProcessor == null) {
            LauncherProcessor launcherProcessorCreateLinkManagerProcessor = this.factory.createLinkManagerProcessor("HOT", j);
            this.launcherProcessor = launcherProcessorCreateLinkManagerProcessor;
            if (launcherProcessorCreateLinkManagerProcessor != null) {
                launcherProcessorCreateLinkManagerProcessor.setLifeCycle(this);
            }
        }
        LauncherProcessor launcherProcessor = this.launcherProcessor;
        if (launcherProcessor != null) {
            launcherProcessor.onActivityStarted(activity, j);
        }
    }

    @Override // com.taobao.monitor.impl.trace.ActivityLifeCycleDispatcher.IActivityLifeCycle
    public void onActivityResumed(Activity activity, long j) {
        LauncherProcessor launcherProcessor = this.launcherProcessor;
        if (launcherProcessor != null) {
            launcherProcessor.onActivityResumed(activity, j);
        }
        if (SceneIdentifier.PAGE_WELCOME.equals(PageUtils.getPageName(activity))) {
            GlobalStats.hasSplash = true;
        }
    }

    @Override // com.taobao.monitor.impl.trace.ActivityLifeCycleDispatcher.IActivityLifeCycle
    public void onActivityPaused(Activity activity, long j) {
        LauncherProcessor launcherProcessor = this.launcherProcessor;
        if (launcherProcessor != null) {
            launcherProcessor.onActivityPaused(activity, j);
        }
    }

    @Override // com.taobao.monitor.impl.trace.ActivityLifeCycleDispatcher.IActivityLifeCycle
    public void onActivityStopped(Activity activity, long j) {
        this.fbCount--;
        LauncherProcessor launcherProcessor = this.launcherProcessor;
        if (launcherProcessor != null) {
            launcherProcessor.onActivityStopped(activity, j);
        }
    }

    @Override // com.taobao.monitor.impl.trace.ActivityLifeCycleDispatcher.IActivityLifeCycle
    public void onActivityDestroyed(Activity activity, long j) {
        LauncherProcessor launcherProcessor = this.launcherProcessor;
        if (launcherProcessor != null) {
            launcherProcessor.onActivityDestroyed(activity, j);
        }
        int i = this.count - 1;
        this.count = i;
        if (i == 0) {
            AppLaunchHelper appLaunchHelper = new AppLaunchHelper();
            LauncherProcessor.launcherType = "WARM";
            LauncherProcessor.isBackgroundLaunch = true;
            appLaunchHelper.setLaunchType("WARM");
            LauncherProcessor.warnType = "activityKilled";
        }
    }

    public final LauncherProcessor createLauncherProcessor(boolean z, long j) {
        if (z) {
            return this.factory.createLinkManagerProcessor(null, j);
        }
        return this.factory.createProcessor(j);
    }

    @Override // com.taobao.monitor.impl.processor.IProcessor.IProcessorLifeCycle
    public void processorOnEnd(IProcessor iProcessor) {
        this.launcherProcessor = null;
    }
}
