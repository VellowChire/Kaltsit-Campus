package com.taobao.application.common.impl;

import android.annotation.TargetApi;
import android.app.Activity;
import android.app.Application;
import android.os.Handler;
import android.os.HandlerThread;
import androidx.annotation.NonNull;
import com.taobao.application.common.IApmEventListener;
import com.taobao.application.common.IAppLaunchListener;
import com.taobao.application.common.IAppPreferences;
import com.taobao.application.common.IApplicationMonitor;
import com.taobao.application.common.IBlockListener;
import com.taobao.application.common.IPageListener;
import com.taobao.application.common.IScrollListener;
import com.taobao.monitor.common.ThreadUtils;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes6.dex */
public class ApmImpl implements IApplicationMonitor {
    public final IListenerGroup<IBlockListener> apmBlockListenerGroup;
    public final IListenerGroup<IApmEventListener> apmEventListenerGroup;
    public final ICallbackGroup<Application.ActivityLifecycleCallbacks> asyncCallbackGroup;
    public ConcurrentHashMap<Application.ActivityLifecycleCallbacks, Boolean> concurrentHashMap;
    public final Object handlerInitLock;
    public final IListenerGroup<IAppLaunchListener> launchListenerGroup;
    public final IListenerGroup<IPageListener> pageListenerGroup;
    public final IListenerGroup<IScrollListener> scrollListenerGroup;
    public volatile Handler secHandler;
    public volatile Activity topActivity;
    public final ICallbackGroup<Application.ActivityLifecycleCallbacks> uiCallbackGroup;

    public static class Holder {
        public static final ApmImpl INSTANCE = new ApmImpl();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <T> T castClass(Object obj) {
        return obj;
    }

    public ApmImpl() {
        this.uiCallbackGroup = new MainApplicationCallbackGroup();
        this.asyncCallbackGroup = new ApplicationCallbackGroup();
        this.pageListenerGroup = new PageListenerGroup();
        this.launchListenerGroup = new AppLaunchListenerGroup();
        this.apmEventListenerGroup = new ApmEventListenerGroup();
        this.apmBlockListenerGroup = new BlockListenerGroup();
        this.scrollListenerGroup = new ScrollListenerGroup();
        this.handlerInitLock = new Object();
        this.concurrentHashMap = new ConcurrentHashMap<>();
    }

    public static ApmImpl instance() {
        return Holder.INSTANCE;
    }

    public final void checkSecHandlerStart() {
        if (this.secHandler == null) {
            synchronized (this.handlerInitLock) {
                try {
                    if (this.secHandler == null) {
                        HandlerThread handlerThreadCreateVacantHandlerThread = ThreadUtils.createVacantHandlerThread("Apm-Sec");
                        handlerThreadCreateVacantHandlerThread.start();
                        this.secHandler = new Handler(handlerThreadCreateVacantHandlerThread.getLooper());
                    }
                } finally {
                }
            }
        }
    }

    @Override // com.taobao.application.common.IApplicationMonitor
    public void addActivityLifecycle(Application.ActivityLifecycleCallbacks activityLifecycleCallbacks, boolean z) {
        if (activityLifecycleCallbacks == null) {
            throw new IllegalArgumentException();
        }
        if (this.concurrentHashMap.put(activityLifecycleCallbacks, Boolean.valueOf(z)) != null) {
            throw new IllegalArgumentException();
        }
        if (z) {
            this.uiCallbackGroup.addCallback(activityLifecycleCallbacks);
        } else {
            this.asyncCallbackGroup.addCallback(activityLifecycleCallbacks);
        }
    }

    @Override // com.taobao.application.common.IApplicationMonitor
    public void removeActivityLifecycle(Application.ActivityLifecycleCallbacks activityLifecycleCallbacks) {
        if (activityLifecycleCallbacks == null) {
            throw new IllegalArgumentException();
        }
        Boolean bool = this.concurrentHashMap.get(activityLifecycleCallbacks);
        if (bool != null) {
            boolean zBooleanValue = bool.booleanValue();
            this.concurrentHashMap.remove(activityLifecycleCallbacks);
            if (zBooleanValue) {
                this.uiCallbackGroup.removeCallback(activityLifecycleCallbacks);
                return;
            } else {
                this.asyncCallbackGroup.removeCallback(activityLifecycleCallbacks);
                return;
            }
        }
        throw new IllegalArgumentException();
    }

    @Override // com.taobao.application.common.IApplicationMonitor
    public void addPageListener(IPageListener iPageListener) {
        this.pageListenerGroup.addListener(iPageListener);
    }

    @Override // com.taobao.application.common.IApplicationMonitor
    public void removePageListener(IPageListener iPageListener) {
        this.pageListenerGroup.removeListener(iPageListener);
    }

    @Override // com.taobao.application.common.IApplicationMonitor
    public void addAppLaunchListener(IAppLaunchListener iAppLaunchListener) {
        this.launchListenerGroup.addListener(iAppLaunchListener);
    }

    @Override // com.taobao.application.common.IApplicationMonitor
    public void removeAppLaunchListener(IAppLaunchListener iAppLaunchListener) {
        this.launchListenerGroup.removeListener(iAppLaunchListener);
    }

    @Override // com.taobao.application.common.IApplicationMonitor
    public void addApmEventListener(IApmEventListener iApmEventListener) {
        this.apmEventListenerGroup.addListener(iApmEventListener);
    }

    @Override // com.taobao.application.common.IApplicationMonitor
    public void removeApmEventListener(IApmEventListener iApmEventListener) {
        this.apmEventListenerGroup.removeListener(iApmEventListener);
    }

    @Override // com.taobao.application.common.IApplicationMonitor
    public void addApmBlockListener(IBlockListener iBlockListener) {
        this.apmBlockListenerGroup.addListener(iBlockListener);
    }

    @Override // com.taobao.application.common.IApplicationMonitor
    public void removeApmBlockListener(IBlockListener iBlockListener) {
        this.apmBlockListenerGroup.removeListener(iBlockListener);
    }

    @Override // com.taobao.application.common.IApplicationMonitor
    public void addScrollListener(@NonNull IScrollListener iScrollListener) {
        this.scrollListenerGroup.addListener(iScrollListener);
    }

    @Override // com.taobao.application.common.IApplicationMonitor
    public void removeScrollListener(@NonNull IScrollListener iScrollListener) {
        this.scrollListenerGroup.removeListener(iScrollListener);
    }

    @Override // com.taobao.application.common.IApplicationMonitor
    public IAppPreferences getAppPreferences() {
        return AppPreferencesImpl.instance();
    }

    @Override // com.taobao.application.common.IApplicationMonitor
    public Activity getTopActivity() {
        return this.topActivity;
    }

    public Handler getAsyncHandler() {
        checkSecHandlerStart();
        return this.secHandler;
    }

    @TargetApi(14)
    public Application.ActivityLifecycleCallbacks getUiCallbackGroup() {
        return (Application.ActivityLifecycleCallbacks) castClass(this.uiCallbackGroup);
    }

    @TargetApi(14)
    public Application.ActivityLifecycleCallbacks getAsyncCallbackGroup() {
        return (Application.ActivityLifecycleCallbacks) castClass(this.asyncCallbackGroup);
    }

    public IPageListener getPageListenerGroup() {
        return (IPageListener) castClass(this.pageListenerGroup);
    }

    public IAppLaunchListener getLaunchListenerGroup() {
        return (IAppLaunchListener) castClass(this.launchListenerGroup);
    }

    public IApmEventListener getApmEventListenerGroup() {
        return (IApmEventListener) castClass(this.apmEventListenerGroup);
    }

    @NonNull
    public IBlockListener getApmBlockListenerGroup() {
        return (IBlockListener) castClass(this.apmBlockListenerGroup);
    }

    public IScrollListener getScrollListenerGroup() {
        return (IScrollListener) castClass(this.scrollListenerGroup);
    }

    public void setTopActivity(Activity activity) {
        this.topActivity = activity;
    }

    public void secHandler(Runnable runnable) {
        checkSecHandlerStart();
        this.secHandler.post(runnable);
    }
}
