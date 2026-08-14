package com.taobao.monitor.impl.data.battery;

import android.annotation.SuppressLint;
import android.content.Context;
import com.alipay.sdk.p048m.p058e0.C3687a;
import com.taobao.monitor.impl.common.DynamicConstants;
import com.taobao.monitor.impl.common.Global;
import com.taobao.monitor.impl.data.GlobalStats;
import com.taobao.monitor.impl.trace.ApplicationBackgroundChangedDispatcher;
import com.taobao.monitor.impl.trace.DispatcherManager;
import com.taobao.monitor.impl.trace.IDispatcher;

/* JADX INFO: loaded from: classes6.dex */
public class BatteryCanary implements ApplicationBackgroundChangedDispatcher.BackgroundChangedListener, Runnable {

    @SuppressLint({"StaticFieldLeak"})
    public static BatteryInfoReceiver sBatteryInfoReceiver = null;
    public static boolean sStarted = false;
    public final BatteryRecorder mBgFgBatteryRecoder = new BatteryRecorder(false, "BgFgRecord");
    public final BatteryRecorder mBgTickBatteryRecoder = new BatteryRecorder(false, "BgTickRecord");

    public static void init(Context context) {
        if (sStarted || context == null || !DynamicConstants.needBatteryCanary || GlobalStats.isFirstInstall) {
            return;
        }
        sStarted = true;
        BatteryInfoReceiver batteryInfoReceiver = new BatteryInfoReceiver(context);
        sBatteryInfoReceiver = batteryInfoReceiver;
        batteryInfoReceiver.onStart();
        IDispatcher<?> dispatcher = DispatcherManager.getDispatcher("APPLICATION_BACKGROUND_CHANGED_DISPATCHER");
        if (dispatcher instanceof ApplicationBackgroundChangedDispatcher) {
            ((ApplicationBackgroundChangedDispatcher) dispatcher).addListener(new BatteryCanary());
        }
    }

    @Override // com.taobao.monitor.impl.trace.ApplicationBackgroundChangedDispatcher.BackgroundChangedListener
    public void onChanged(int i, long j) {
        if (DynamicConstants.needBatteryCanary) {
            this.mBgFgBatteryRecoder.onNote(i == 0 ? "bg" : "fg");
        }
        if (DynamicConstants.needBatteryCanary && i == 1) {
            this.mBgTickBatteryRecoder.onStart();
            startNextBgBatteryTick();
        } else {
            Global.instance().handler().removeCallbacks(this);
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        this.mBgTickBatteryRecoder.onNote("bg");
        startNextBgBatteryTick();
    }

    public final void startNextBgBatteryTick() {
        Global.instance().handler().postDelayed(this, C3687a.f4972a);
    }
}
