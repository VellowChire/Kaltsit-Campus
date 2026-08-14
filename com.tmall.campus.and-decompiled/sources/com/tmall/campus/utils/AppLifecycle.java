package com.tmall.campus.utils;

import com.tmall.campus.utils.lifecycle.AppLifecycleObserver;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: AppLifecycle.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0013B\t\b\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\r\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0010\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u0010\u0010\u000f¨\u0006\u0014"}, m86443d2 = {"Lcom/tmall/campus/utils/AppLifecycle;", "", "", "isForeground", "()Z", "", "switchTimes", "()I", "", "backgroundInterval", "()J", "Lcom/tmall/campus/utils/AppLifecycle$LifecycleCallback;", "callback", "", "registerAppLifecycleCallback", "(Lcom/tmall/campus/utils/AppLifecycle$LifecycleCallback;)V", "unregisterAppLifecycleCallback", "<init>", "()V", "LifecycleCallback", "campus_utils_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public final class AppLifecycle {

    @NotNull
    public static final AppLifecycle INSTANCE = new AppLifecycle();

    /* JADX INFO: compiled from: AppLifecycle.kt */
    @Metadata(m86442d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0016\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016J\b\u0010\u0005\u001a\u00020\u0004H\u0016J\b\u0010\u0006\u001a\u00020\u0004H\u0016¨\u0006\u0007"}, m86443d2 = {"Lcom/tmall/campus/utils/AppLifecycle$LifecycleCallback;", "", "()V", "onBackground", "", "onForeground", "onForegroundResume", "campus_utils_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static class LifecycleCallback {
        public void onBackground() {
        }

        public void onForeground() {
        }

        public void onForegroundResume() {
        }
    }

    public final boolean isForeground() {
        return AppLifecycleObserver.INSTANCE.isAppForeground();
    }

    public final int switchTimes() {
        return AppLifecycleObserver.INSTANCE.getSwitchTimes();
    }

    public final long backgroundInterval() {
        return AppLifecycleObserver.INSTANCE.getBackgroundInterval();
    }

    public final void registerAppLifecycleCallback(@NotNull LifecycleCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        AppLifecycleObserver.INSTANCE.getLifeCycleCallbacks().add(callback);
    }

    public final void unregisterAppLifecycleCallback(@NotNull LifecycleCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        AppLifecycleObserver.INSTANCE.getLifeCycleCallbacks().remove(callback);
    }
}
