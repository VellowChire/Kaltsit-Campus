package com.tmall.campus.launcher.lifecycle;

import android.os.SystemClock;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.logger.Logger;
import com.tmall.campus.utils.AppLifecycle;
import kotlin.Metadata;

/* JADX INFO: compiled from: AppLifecycleLogger.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u0000 \t2\u00020\u0001:\u0001\tB\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0006\u001a\u00020\u0007H\u0016J\b\u0010\b\u001a\u00020\u0007H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\n"}, m86443d2 = {"Lcom/tmall/campus/launcher/lifecycle/AppLifecycleLogger;", "Lcom/tmall/campus/utils/AppLifecycle$LifecycleCallback;", "()V", "backStartTIme", "", "foreStartTime", "onBackground", "", "onForeground", "Companion", "campus_launcher_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class AppLifecycleLogger extends AppLifecycle.LifecycleCallback {
    public long foreStartTime = SystemClock.uptimeMillis();
    public long backStartTIme = SystemClock.uptimeMillis();

    @Override // com.tmall.campus.utils.AppLifecycle.LifecycleCallback
    public void onBackground() {
        super.onBackground();
        this.backStartTIme = SystemClock.uptimeMillis();
        long jUptimeMillis = SystemClock.uptimeMillis() - this.foreStartTime;
        Logger.info("AppEvent", AtomString.ATOM_EXT_background, String.valueOf(jUptimeMillis));
        Logger.d$default(Logger.INSTANCE, "AppLifecycleLogger", "onBackground: useTime: " + jUptimeMillis, null, 4, null);
    }

    @Override // com.tmall.campus.utils.AppLifecycle.LifecycleCallback
    public void onForeground() {
        super.onForeground();
        this.foreStartTime = SystemClock.uptimeMillis();
        long jUptimeMillis = SystemClock.uptimeMillis() - this.backStartTIme;
        Logger.info("AppEvent", "foreground", String.valueOf(jUptimeMillis));
        Logger.d$default(Logger.INSTANCE, "AppLifecycleLogger", "onForeground: useTime: " + jUptimeMillis, null, 4, null);
    }
}
