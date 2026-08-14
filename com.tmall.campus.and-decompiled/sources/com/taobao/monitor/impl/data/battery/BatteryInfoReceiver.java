package com.taobao.monitor.impl.data.battery;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Handler;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.nirvana.tools.logger.cache.p1216db.DBHelpTool;
import com.taobao.monitor.impl.common.Global;
import com.taobao.monitor.impl.data.GlobalStats;
import com.taobao.monitor.impl.trace.BatteryDispatcher;
import com.taobao.monitor.impl.trace.DispatcherManager;
import com.taobao.monitor.impl.trace.IDispatcher;
import com.taobao.monitor.impl.util.BatteryCanaryUtil;
import com.taobao.monitor.impl.util.TimeUtils;
import com.taobao.monitor.logger.DataLoggerUtils;

/* JADX INFO: loaded from: classes6.dex */
public class BatteryInfoReceiver extends BroadcastReceiver implements Runnable {
    public final Context context;
    public boolean hasRegistered = false;
    public BatteryDispatcher mBatteryDispatcher;
    public BatteryRecorder mHotBatteryRecoder;

    public BatteryInfoReceiver(@NonNull Context context) {
        this.context = context;
        IDispatcher<?> dispatcher = DispatcherManager.getDispatcher("BATTERY_DISPATCHER");
        if (dispatcher instanceof BatteryDispatcher) {
            this.mBatteryDispatcher = (BatteryDispatcher) dispatcher;
        }
    }

    public void onStart() {
        if (this.hasRegistered) {
            return;
        }
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.BATTERY_CHANGED");
        intentFilter.addAction("android.intent.action.SCREEN_ON");
        intentFilter.addAction("android.intent.action.SCREEN_OFF");
        final Intent intentRegisterReceiver = this.context.registerReceiver(this, intentFilter, null, Global.instance().handler());
        if (intentRegisterReceiver != null) {
            Global.instance().handler().post(new Runnable() { // from class: com.taobao.monitor.impl.data.battery.BatteryInfoReceiver.1
                @Override // java.lang.Runnable
                public void run() {
                    BatteryInfoReceiver batteryInfoReceiver = BatteryInfoReceiver.this;
                    batteryInfoReceiver.onReceive(batteryInfoReceiver.context, intentRegisterReceiver);
                }
            });
        }
        this.hasRegistered = true;
        DataLoggerUtils.log("BatteryInfoReceiver", "BatteryInfoReceiver registerReceiver");
    }

    @Override // java.lang.Runnable
    public void run() {
        Intent batteryIntentImmediately = BatteryCanaryUtil.getBatteryIntentImmediately(this.context);
        if (batteryIntentImmediately != null) {
            onReceive(this.context, batteryIntentImmediately);
        }
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        Handler handler = Global.instance().handler();
        handler.removeCallbacks(this);
        handler.postDelayed(this, 20000L);
        if (TextUtils.isEmpty(intent.getAction())) {
        }
        String action = intent.getAction();
        action.hashCode();
        switch (action) {
            case "android.intent.action.SCREEN_OFF":
                DataLoggerUtils.log("BatteryInfoReceiver", "Detect screen off.");
                BatteryDispatcher batteryDispatcher = this.mBatteryDispatcher;
                if (batteryDispatcher != null) {
                    batteryDispatcher.screenChanged("android.intent.action.SCREEN_OFF");
                    break;
                }
                break;
            case "android.intent.action.BATTERY_CHANGED":
                int intExtra = intent.getIntExtra("temperature", -1);
                int intExtra2 = intent.getIntExtra(DBHelpTool.RecordEntry.COLUMN_NAME_LEVEL, 0);
                int intExtra3 = intent.getIntExtra("scale", 100);
                int intExtra4 = intent.getIntExtra("plugged", 0);
                int i = (intExtra2 * 100) / intExtra3;
                DataLoggerUtils.log("BatteryInfoReceiver", "temperature", Integer.valueOf(intExtra), DBHelpTool.RecordEntry.COLUMN_NAME_LEVEL, Integer.valueOf(intExtra2), "scale", Integer.valueOf(intExtra3), "plugged", Integer.valueOf(intExtra4), "health", Integer.valueOf(intent.getIntExtra("health", 1)), "status", Integer.valueOf(intent.getIntExtra("status", 1)), "voltage", Integer.valueOf(intent.getIntExtra("voltage", 0)));
                BatteryDispatcher batteryDispatcher2 = this.mBatteryDispatcher;
                if (batteryDispatcher2 != null) {
                    batteryDispatcher2.batteryChanged(intExtra / 10.0f, intExtra4, i);
                }
                checkHotRecord(intExtra / 10.0f);
                break;
            case "android.intent.action.SCREEN_ON":
                DataLoggerUtils.log("BatteryInfoReceiver", "Detect screen on.");
                BatteryDispatcher batteryDispatcher3 = this.mBatteryDispatcher;
                if (batteryDispatcher3 != null) {
                    batteryDispatcher3.screenChanged("android.intent.action.SCREEN_ON");
                    break;
                }
                break;
        }
    }

    public final void checkHotRecord(float f) {
        if (this.mHotBatteryRecoder == null && f >= 45.0f) {
            BatteryRecorder batteryRecorder = new BatteryRecorder(false, "highTemperature");
            this.mHotBatteryRecoder = batteryRecorder;
            batteryRecorder.onStart();
        }
        BatteryRecorder batteryRecorder2 = this.mHotBatteryRecoder;
        if (batteryRecorder2 != null && f < 40.0f) {
            batteryRecorder2.onNote(GlobalStats.isBackground ? "bg" : "fg");
            this.mHotBatteryRecoder = null;
        }
        if (this.mHotBatteryRecoder == null || TimeUtils.currentTimeMillis() - this.mHotBatteryRecoder.lastNoteTime() <= 60000) {
            return;
        }
        this.mHotBatteryRecoder.onNote(GlobalStats.isBackground ? "bg" : "fg");
    }
}
