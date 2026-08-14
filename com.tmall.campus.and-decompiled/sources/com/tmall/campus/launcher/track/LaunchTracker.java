package com.tmall.campus.launcher.track;

import android.os.SystemClock;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.tmall.campus.baseapi.eventbus.LiveEventBus;
import com.tmall.campus.launcher.ColdLaunchEvent;
import com.tmall.campus.logger.Logger;
import java.util.Arrays;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: LaunchTracker.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0019\u0010\u0004J\r\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\r\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0004J\r\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\r\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\u0004J\r\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\u0004J+\u0010\r\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\t2\u0012\u0010\f\u001a\n\u0012\u0006\b\u0001\u0012\u00020\t0\u000b\"\u00020\tH\u0002¢\u0006\u0004\b\r\u0010\u000eR\"\u0010\u0010\u001a\u00020\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u0016\u0010\u0017\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, m86443d2 = {"Lcom/tmall/campus/launcher/track/LaunchTracker;", "", "", "recordLaunchStart", "()V", "reachSplash", "reachHome", "coreTaskInitFinish", "reachAdShow", "", "point", "", "args", "report", "(Ljava/lang/String;[Ljava/lang/String;)V", "", "startLaunchTime", "J", "getStartLaunchTime", "()J", "setStartLaunchTime", "(J)V", "", "isCoolLaunch", "Z", "<init>", "campus_launcher_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public final class LaunchTracker {

    @NotNull
    public static final LaunchTracker INSTANCE = new LaunchTracker();
    public static boolean isCoolLaunch = true;
    public static long startLaunchTime;

    public final void recordLaunchStart() {
        startLaunchTime = SystemClock.uptimeMillis();
    }

    public final void reachSplash() {
        if (isCoolLaunch) {
            report(MediationConstant.RIT_TYPE_SPLASH, String.valueOf(SystemClock.uptimeMillis() - startLaunchTime));
            LiveEventBus.send$default(LiveEventBus.INSTANCE, new ColdLaunchEvent(), false, false, 6, null);
        }
        isCoolLaunch = false;
    }

    public final void reachHome() {
        report("home", String.valueOf(SystemClock.uptimeMillis() - startLaunchTime));
    }

    public final void coreTaskInitFinish() {
        report("taskInit", String.valueOf(SystemClock.uptimeMillis() - startLaunchTime));
    }

    public final void reachAdShow() {
        report("adShow", String.valueOf(SystemClock.uptimeMillis() - startLaunchTime));
    }

    public final void report(String point, String... args) {
        Logger.info("launch", point, (String[]) Arrays.copyOf(args, args.length));
    }
}
