package com.alibaba.ability.impl.uttracker;

import com.p1580ut.mini.UTEvent;
import com.p1580ut.mini.UTTracker;
import com.p1580ut.mini.module.trackerlistener.UTTrackerListener;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: UTTrackerListenerImpl.kt */
/* JADX INFO: loaded from: classes2.dex */
public final class UTTrackerListenerImpl extends UTTrackerListener {
    public AtomicBoolean isPageSwitched;
    public final IUTListener listener;

    public UTTrackerListenerImpl(@NotNull IUTListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.listener = listener;
        this.isPageSwitched = new AtomicBoolean(true);
    }

    @Override // com.p1580ut.mini.module.trackerlistener.UTTrackerListener
    @NotNull
    public String trackerListenerName() {
        return "ability_ut_tracker";
    }

    @Override // com.p1580ut.mini.module.trackerlistener.UTTrackerListener
    public void pageAppear(@Nullable UTTracker uTTracker, @Nullable Object obj, @Nullable String str, boolean z) {
        super.pageAppear(uTTracker, obj, str, z);
    }

    @Override // com.p1580ut.mini.module.trackerlistener.UTTrackerListener
    public void pageDisAppear(@Nullable UTTracker uTTracker, @Nullable Object obj) {
        super.pageDisAppear(uTTracker, obj);
        this.isPageSwitched.set(true);
    }

    @Override // com.p1580ut.mini.module.trackerlistener.UTTrackerListener
    public void pageDisAppearEnd(@Nullable UTTracker uTTracker, @Nullable Object obj, @Nullable Map<String, String> map) {
        super.pageDisAppearEnd(uTTracker, obj, map);
    }

    @Override // com.p1580ut.mini.module.trackerlistener.UTTrackerListener
    public void updateNextPageProperties(@Nullable UTTracker uTTracker, @Nullable Map<String, String> map) {
        super.updateNextPageProperties(uTTracker, map);
    }

    @Override // com.p1580ut.mini.module.trackerlistener.UTTrackerListener
    public void updatePageName(@Nullable UTTracker uTTracker, @Nullable Object obj, @Nullable String str) {
        super.updatePageName(uTTracker, obj, str);
        if (this.isPageSwitched.compareAndSet(true, false)) {
            this.listener.updatePageName(uTTracker, obj, str);
        }
    }

    @Override // com.p1580ut.mini.module.trackerlistener.UTTrackerListener
    public void updatePageProperties(@Nullable UTTracker uTTracker, @Nullable Object obj, @Nullable Map<String, String> map) {
        super.updatePageProperties(uTTracker, obj, map);
    }

    @Override // com.p1580ut.mini.module.trackerlistener.UTTrackerListener
    public void updatePagePropertiesEnd(@Nullable UTTracker uTTracker, @Nullable Object obj) {
        super.updatePagePropertiesEnd(uTTracker, obj);
    }

    @Override // com.p1580ut.mini.module.trackerlistener.UTTrackerListener
    public void send(@Nullable UTTracker uTTracker, @Nullable Map<String, String> map) {
        super.send(uTTracker, map);
        this.listener.send(uTTracker, map);
    }

    @Override // com.p1580ut.mini.module.trackerlistener.UTTrackerListener
    public void addExposureViewToCommit(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable Map<String, String> map) {
        super.addExposureViewToCommit(str, str2, str3, str4, map);
    }

    @Override // com.p1580ut.mini.module.trackerlistener.UTTrackerListener
    public void updatePageUtparam(@Nullable Object obj, @Nullable String str) {
        super.updatePageUtparam(obj, str);
    }

    @Override // com.p1580ut.mini.module.trackerlistener.UTTrackerListener
    public void updateNextPageUtparam(@Nullable String str) {
        super.updateNextPageUtparam(str);
    }

    @Override // com.p1580ut.mini.module.trackerlistener.UTTrackerListener
    public void viewBecomeVisible(@Nullable String str, @Nullable String str2, @Nullable String str3) {
        super.viewBecomeVisible(str, str2, str3);
    }

    @Override // com.p1580ut.mini.module.trackerlistener.UTTrackerListener
    public void beginScene(@Nullable String str, @Nullable Map<String, String> map) {
        super.beginScene(str, map);
    }

    @Override // com.p1580ut.mini.module.trackerlistener.UTTrackerListener
    public void updateScene(@Nullable String str, @Nullable Map<String, String> map) {
        super.updateScene(str, map);
    }

    @Override // com.p1580ut.mini.module.trackerlistener.UTTrackerListener
    public void endScene(@Nullable String str, @Nullable Map<String, String> map) {
        super.endScene(str, map);
    }

    @Override // com.p1580ut.mini.module.trackerlistener.UTTrackerListener
    public void beginEvent(@Nullable UTEvent uTEvent) {
        super.beginEvent(uTEvent);
    }

    @Override // com.p1580ut.mini.module.trackerlistener.UTTrackerListener
    public void updateEventPageName(@Nullable UTEvent uTEvent) {
        super.updateEventPageName(uTEvent);
    }

    @Override // com.p1580ut.mini.module.trackerlistener.UTTrackerListener
    public void updateEvent(@Nullable UTEvent uTEvent) {
        super.updateEvent(uTEvent);
    }

    @Override // com.p1580ut.mini.module.trackerlistener.UTTrackerListener
    public void endEvent(@Nullable UTEvent uTEvent) {
        super.endEvent(uTEvent);
    }

    @Override // com.p1580ut.mini.module.trackerlistener.UTTrackerListener
    public void sendEvent(@Nullable Map<String, String> map) {
        super.sendEvent(map);
    }
}
