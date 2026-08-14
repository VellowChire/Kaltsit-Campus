package com.taobao.monitor.impl.processor.global;

import android.content.Intent;
import android.os.SystemClock;
import androidx.annotation.NonNull;
import com.alipay.sdk.p048m.p087u.C3774b;
import com.nirvana.tools.logger.cache.p1216db.DBHelpTool;
import com.taobao.application.common.impl.ApmImpl;
import com.taobao.monitor.impl.common.Global;
import com.taobao.monitor.impl.data.GlobalStats;
import com.taobao.monitor.impl.processor.custom.Page;
import com.taobao.monitor.impl.trace.AliHAOPHistory;
import com.taobao.monitor.impl.trace.ApplicationBackgroundChangedDispatcher;
import com.taobao.monitor.impl.trace.BatteryDispatcher;
import com.taobao.monitor.impl.trace.CustomPageLifecycleDispatcher;
import com.taobao.monitor.impl.util.BatteryCanaryUtil;
import com.taobao.monitor.impl.util.PageUtils;
import com.taobao.monitor.impl.util.TimeUtils;
import com.taobao.monitor.impl.util.TopicUtils;
import com.taobao.monitor.logger.DataLoggerUtils;
import com.taobao.monitor.procedure.IProcedure;
import com.taobao.monitor.procedure.ProcedureConfig;
import com.taobao.monitor.procedure.ProcedureFactoryProxy;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import mtopsdk.common.util.SymbolExpUtil;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public class GlobalPageProcessor implements ApplicationBackgroundChangedDispatcher.BackgroundChangedListener, BatteryDispatcher.BatteryListener, CustomPageLifecycleDispatcher.CustomPageLifecycle {
    public IProcedure globalFrontProcedure;
    public int lastPlugged = 0;
    public int lastBatteryPct = -1;
    public long lastBatteryInfoTime = -1;
    public boolean isFront = false;
    public long frontProcedureStartTime = TimeUtils.currentTimeMillis();
    public int totalConsumeBatteryPct = 0;
    public long totalUnChargeDuration = 0;
    public long sensorSegDuration = 0;
    public long lastBatteryTempTime = 0;
    public final Map<String, Float> batteryTempMap = new LinkedHashMap();
    public boolean isColdLaunchData = true;
    public final Runnable recordBgSensor = new Runnable() { // from class: com.taobao.monitor.impl.processor.global.GlobalPageProcessor.1
        @Override // java.lang.Runnable
        public void run() {
            HashSet hashSet = new HashSet(GlobalPageProcessor.this.sensorRegisterTimeCache.keySet());
            int i = 0;
            for (String str : GlobalPageProcessor.this.sensorRegisterTimeCache.keySet()) {
                if (i < 20) {
                    i++;
                    hashSet.add(str);
                }
            }
            Global.instance().getSp().edit().putString("leakSensor", hashSet.toString()).apply();
        }
    };
    public final Map<String, Long> sensorRegisterTimeCache = new HashMap();
    public final Map<String, JSONObject> highSpeedSensorMap = new HashMap();

    @Override // com.taobao.monitor.impl.trace.CustomPageLifecycleDispatcher.CustomPageLifecycle
    public void onPageCreate(Page page, Map<String, Object> map, long j) {
    }

    @Override // com.taobao.monitor.impl.trace.CustomPageLifecycleDispatcher.CustomPageLifecycle
    public void onPageDestroy(Page page, long j) {
    }

    @Override // com.taobao.monitor.impl.trace.CustomPageLifecycleDispatcher.CustomPageLifecycle
    public void onPageDisappear(Page page, long j) {
    }

    @Override // com.taobao.monitor.impl.trace.BatteryDispatcher.BatteryListener
    public void screenChanged(@NonNull String str) {
    }

    @Override // com.taobao.monitor.impl.trace.ApplicationBackgroundChangedDispatcher.BackgroundChangedListener
    public void onChanged(int i, long j) {
        Intent batteryIntentImmediately = BatteryCanaryUtil.getBatteryIntentImmediately(Global.instance().context());
        if (1 == i) {
            endForegroundProcedure(batteryIntentImmediately);
            Global.instance().handler().postDelayed(this.recordBgSensor, 10000L);
        }
        if (i == 0) {
            startFrontProcedure(batteryIntentImmediately);
            Global.instance().handler().removeCallbacks(this.recordBgSensor);
        }
    }

    public final void endForegroundProcedure(Intent intent) {
        if (intent != null) {
            batteryChanged(intent.getIntExtra("temperature", -1) / 10.0f, intent.getIntExtra("plugged", 0), (intent.getIntExtra(DBHelpTool.RecordEntry.COLUMN_NAME_LEVEL, 0) * 100) / intent.getIntExtra("scale", 100));
        }
        this.isFront = false;
        IProcedure iProcedure = this.globalFrontProcedure;
        if (iProcedure != null) {
            iProcedure.addStatistic("consumeBatteryPct", Integer.valueOf(this.totalConsumeBatteryPct));
            this.globalFrontProcedure.addStatistic("unChargeDuration", Long.valueOf(this.totalUnChargeDuration));
            this.globalFrontProcedure.addStatistic("batteryTemperature", this.batteryTempMap.toString().replace("=", SymbolExpUtil.SYMBOL_COLON));
            this.globalFrontProcedure.stage("procedureEndTime", TimeUtils.currentTimeMillis());
            this.globalFrontProcedure.addStatistic("highSpeedSensor", new JSONObject((Map<?, ?>) this.highSpeedSensorMap));
            this.globalFrontProcedure.addStatistic("SensorTotalDuration", Long.valueOf(sumSensorDuration(this.frontProcedureStartTime) + this.sensorSegDuration));
            this.totalConsumeBatteryPct = 0;
            this.totalUnChargeDuration = 0L;
            this.batteryTempMap.clear();
            this.highSpeedSensorMap.clear();
            this.globalFrontProcedure.end();
            this.sensorSegDuration = 0L;
        }
    }

    public final void startFrontProcedure(Intent intent) {
        this.isFront = true;
        this.frontProcedureStartTime = TimeUtils.currentTimeMillis();
        IProcedure iProcedureCreateProcedure = ProcedureFactoryProxy.PROXY.createProcedure(TopicUtils.getFullTopic("/pageLoad"), new ProcedureConfig.Builder().setIndependent(false).setUpload(true).setParentNeedStats(true).setParent(null).build());
        this.globalFrontProcedure = iProcedureCreateProcedure;
        iProcedureCreateProcedure.begin();
        this.globalFrontProcedure.addProperty("pageName", "APMGlobalForeground");
        this.globalFrontProcedure.stage("procedureStartTime", this.frontProcedureStartTime);
        this.globalFrontProcedure.stage("processStartTime", GlobalStats.processStartTime);
        this.globalFrontProcedure.addProperty("timestampInterval", Long.valueOf(System.currentTimeMillis() - SystemClock.uptimeMillis()));
        if (this.isColdLaunchData) {
            this.globalFrontProcedure.addProperty("launchType", "COLD");
            this.isColdLaunchData = false;
        }
        this.lastBatteryPct = -1;
        this.lastBatteryTempTime = 0L;
        if (intent != null) {
            batteryChanged(intent.getIntExtra("temperature", -1) / 10.0f, intent.getIntExtra("plugged", 0), (intent.getIntExtra(DBHelpTool.RecordEntry.COLUMN_NAME_LEVEL, 0) * 100) / intent.getIntExtra("scale", 100));
        }
        this.globalFrontProcedure.addStatistic("leakSensor", Global.instance().getSp().getString("leakSensor", ""));
    }

    @Override // com.taobao.monitor.impl.trace.BatteryDispatcher.BatteryListener
    public void batteryChanged(float f, int i, int i2) {
        if (this.isFront) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            int i3 = this.lastBatteryPct;
            if (i3 > 0 && i2 > 0 && this.lastPlugged == 0 && i3 - i2 >= 0) {
                this.totalUnChargeDuration += jElapsedRealtime - this.lastBatteryInfoTime;
                this.totalConsumeBatteryPct += i3 - i2;
            }
            if (f > 0.0f && this.batteryTempMap.size() < 400) {
                long jCurrentTimeMillis = TimeUtils.currentTimeMillis();
                if (jCurrentTimeMillis - this.lastBatteryTempTime > C3774b.f5560a) {
                    this.batteryTempMap.put(String.valueOf(jCurrentTimeMillis), Float.valueOf(f));
                    this.lastBatteryTempTime = jCurrentTimeMillis;
                }
            }
            this.lastPlugged = i;
            this.lastBatteryInfoTime = jElapsedRealtime;
            this.lastBatteryPct = i2;
        }
    }

    @Override // com.taobao.monitor.impl.trace.BatteryDispatcher.BatteryListener
    public void sensorRegister(String str, int i, long j) {
        this.sensorRegisterTimeCache.put(str, Long.valueOf(j));
        if (i <= 66667) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("delay", i);
                jSONObject.put("pageName", PageUtils.getPageName(ApmImpl.instance().getTopActivity()));
            } catch (JSONException e) {
                DataLoggerUtils.log("GlobalPageProcessor", e);
            }
            this.highSpeedSensorMap.put(str, jSONObject);
        }
    }

    @Override // com.taobao.monitor.impl.trace.BatteryDispatcher.BatteryListener
    public void sensorUnRegister(String str) {
        long jLongValue = this.sensorRegisterTimeCache.remove(str).longValue();
        if (this.isFront) {
            this.sensorSegDuration += TimeUtils.currentTimeMillis() - Math.max(jLongValue, this.frontProcedureStartTime);
        }
    }

    public final long sumSensorDuration(long j) {
        long jCurrentTimeMillis = TimeUtils.currentTimeMillis();
        Iterator<Map.Entry<String, Long>> it = this.sensorRegisterTimeCache.entrySet().iterator();
        long j2 = 0;
        while (it.hasNext()) {
            long jMax = Math.max(it.next().getValue().longValue(), j);
            if (jMax < jCurrentTimeMillis) {
                j2 += jCurrentTimeMillis - jMax;
            }
        }
        return j2;
    }

    @Override // com.taobao.monitor.impl.trace.CustomPageLifecycleDispatcher.CustomPageLifecycle
    public void onPageAppear(Page page, long j) {
        if (this.globalFrontProcedure == null || page == null) {
            return;
        }
        HashMap map = new HashMap(2);
        map.put("pageName", page.getPageName());
        map.put("timestamp", Long.valueOf(j));
        this.globalFrontProcedure.event("onPageAppear", map);
        AliHAOPHistory.sharedInstance().addEntry(page.getPageUrl());
    }
}
