package com.alibaba.ability.impl.screen.observer;

import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Configuration;
import android.content.res.Resources;
import com.alibaba.ability.MegaUtils;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ScreenOrientationObserver.kt */
/* JADX INFO: loaded from: classes2.dex */
public final class ScreenOrientationObserver extends BroadcastReceiver {
    public final Activity activity;
    public Integer currentOrientation;
    public final Function1<Integer, Unit> onScreenOrientationChanged;
    public boolean started;

    /* JADX WARN: Multi-variable type inference failed */
    public ScreenOrientationObserver(@NotNull Activity activity, @NotNull Function1<? super Integer, Unit> onScreenOrientationChanged) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(onScreenOrientationChanged, "onScreenOrientationChanged");
        this.activity = activity;
        this.onScreenOrientationChanged = onScreenOrientationChanged;
    }

    public final synchronized void start() {
        if (this.started) {
            return;
        }
        this.currentOrientation = getOrientation();
        registerBroadcastReceiver();
        this.started = true;
    }

    public final synchronized void stop() {
        if (this.started) {
            unregisterBroadcastReceiver();
            this.started = false;
        }
    }

    public final Integer getOrientation() {
        Configuration configuration;
        Resources resources = this.activity.getResources();
        if (resources == null || (configuration = resources.getConfiguration()) == null) {
            return null;
        }
        return Integer.valueOf(configuration.orientation);
    }

    public final void registerBroadcastReceiver() {
        MegaUtils.runOnMain$default(new Runnable() { // from class: com.alibaba.ability.impl.screen.observer.ScreenOrientationObserver.registerBroadcastReceiver.1
            @Override // java.lang.Runnable
            public final void run() {
                ScreenOrientationObserver.this.activity.registerReceiver(ScreenOrientationObserver.this, new IntentFilter("android.intent.action.CONFIGURATION_CHANGED"));
            }
        }, 0L, 2, null);
    }

    public final void unregisterBroadcastReceiver() {
        MegaUtils.runOnMain$default(new Runnable() { // from class: com.alibaba.ability.impl.screen.observer.ScreenOrientationObserver.unregisterBroadcastReceiver.1
            @Override // java.lang.Runnable
            public final void run() {
                ScreenOrientationObserver.this.activity.unregisterReceiver(ScreenOrientationObserver.this);
            }
        }, 0L, 2, null);
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(@Nullable Context context, @Nullable Intent intent) {
        Integer orientation = getOrientation();
        if (orientation != null) {
            int iIntValue = orientation.intValue();
            Integer num = this.currentOrientation;
            if (num != null && iIntValue == num.intValue()) {
                return;
            }
            this.currentOrientation = Integer.valueOf(iIntValue);
            this.onScreenOrientationChanged.invoke(Integer.valueOf(iIntValue));
        }
    }
}
