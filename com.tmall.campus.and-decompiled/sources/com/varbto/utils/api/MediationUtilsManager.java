package com.varbto.utils.api;

import android.content.Context;
import android.database.Cursor;
import android.util.Log;
import com.varbto.internal.AbstractC23961e;
import com.varbto.internal.C23958b;
import com.varbto.utils.anr.AnrHandler;
import com.varbto.utils.anr.AnrHandlerBuilder;
import com.varbto.utils.anr.AnrRecorder;
import com.varbto.utils.anr.LoggingAnrRecorder;
import com.varbto.utils.performance.DevicePerformanceGrader;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes8.dex */
public class MediationUtilsManager {

    /* JADX INFO: renamed from: d */
    public static MediationUtilsManager f75554d;

    /* JADX INFO: renamed from: a */
    public final DevicePerformanceGrader f75555a;

    /* JADX INFO: renamed from: b */
    public final Context f75556b;

    /* JADX INFO: renamed from: c */
    public AnrHandler f75557c;

    public MediationUtilsManager(Context context) {
        Context applicationContext = context.getApplicationContext();
        this.f75556b = applicationContext;
        this.f75555a = new DevicePerformanceGrader(applicationContext);
        if (AbstractC23961e.f75519a) {
            Log.d("MediationUtilsManager", "MediationUtilsManager initialized");
        }
    }

    public static MediationUtilsManager getInstance(Context context) {
        if (f75554d == null) {
            synchronized (MediationUtilsManager.class) {
                try {
                    if (f75554d == null) {
                        f75554d = new MediationUtilsManager(context);
                    }
                } finally {
                }
            }
        }
        if (AbstractC23961e.f75519a) {
            Log.d("MediationUtilsManager", "getInstance: return singleton");
        }
        return f75554d;
    }

    public int getAnrCountWithinDays(int i) {
        C23958b c23958b;
        if (AbstractC23961e.f75519a) {
            Log.d("MediationUtilsManager", "getAnrCountWithinDays: " + i);
        }
        Context context = this.f75556b;
        synchronized (C23958b.class) {
            try {
                if (C23958b.f75512b == null) {
                    C23958b.f75512b = new C23958b(context.getApplicationContext());
                    if (AbstractC23961e.f75519a) {
                        Log.d("AnrTimestampDbHelper", "AnrTimestampDbHelper instance created");
                    }
                }
                c23958b = C23958b.f75512b;
            } catch (Throwable th) {
                throw th;
            }
        }
        return c23958b.m83314a(i);
    }

    public List<File> getAnrFileList(String str) {
        if (this.f75557c == null) {
            return new ArrayList();
        }
        if (AbstractC23961e.f75519a) {
            Log.d("MediationUtilsManager", "getAnrFileList(name): " + str);
        }
        return this.f75557c.getAnrFileList(str);
    }

    public AnrHandler getAnrHandler() {
        if (AbstractC23961e.f75519a) {
            StringBuilder sb = new StringBuilder("getAnrHandler: ");
            sb.append(this.f75557c != null);
            Log.d("MediationUtilsManager", sb.toString());
        }
        return this.f75557c;
    }

    public AnrHandlerBuilder getAnrHandlerBuilder() {
        if (AbstractC23961e.f75519a) {
            Log.d("MediationUtilsManager", "getAnrHandlerBuilder");
        }
        return new AnrHandlerBuilder(this.f75556b);
    }

    public JSONArray getAnrTimestampsWithinDays(int i) {
        C23958b c23958b;
        if (AbstractC23961e.f75519a) {
            Log.d("MediationUtilsManager", "getAnrTimestampsWithinDays: " + i);
        }
        Context context = this.f75556b;
        synchronized (C23958b.class) {
            try {
                if (C23958b.f75512b == null) {
                    C23958b.f75512b = new C23958b(context.getApplicationContext());
                    if (AbstractC23961e.f75519a) {
                        Log.d("AnrTimestampDbHelper", "AnrTimestampDbHelper instance created");
                    }
                }
                c23958b = C23958b.f75512b;
            } catch (Throwable th) {
                throw th;
            }
        }
        c23958b.getClass();
        JSONArray jSONArray = new JSONArray();
        Cursor cursorRawQuery = c23958b.getReadableDatabase().rawQuery("SELECT timestamp FROM anr_timestamps WHERE timestamp >= ? ORDER BY timestamp DESC", new String[]{String.valueOf(System.currentTimeMillis() - (((long) i) * 86400000))});
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault());
        while (cursorRawQuery.moveToNext()) {
            jSONArray.put(simpleDateFormat.format(new Date(cursorRawQuery.getLong(0))));
        }
        cursorRawQuery.close();
        return jSONArray;
    }

    public int getDynamicScore() {
        DevicePerformanceGrader devicePerformanceGrader = this.f75555a;
        if (devicePerformanceGrader == null) {
            return -1;
        }
        int dynamicScore = devicePerformanceGrader.getDynamicScore();
        if (AbstractC23961e.f75519a) {
            Log.d("MediationUtilsManager", "dynamicScore: " + dynamicScore);
        }
        return dynamicScore;
    }

    public DevicePerformanceGrader getGrader() {
        if (AbstractC23961e.f75519a) {
            Log.d("MediationUtilsManager", "getGrader");
        }
        return this.f75555a;
    }

    public Map<String, Object> getStaticPerformanceDataMap() {
        if (this.f75555a == null) {
            return null;
        }
        if (AbstractC23961e.f75519a) {
            Log.d("MediationUtilsManager", "getStaticPerformanceDataMap: begin");
        }
        return this.f75555a.getStaticPerformanceDataMap();
    }

    public int getTotalScore() {
        DevicePerformanceGrader devicePerformanceGrader = this.f75555a;
        if (devicePerformanceGrader == null) {
            return -1;
        }
        int totalScore = devicePerformanceGrader.getTotalScore();
        if (AbstractC23961e.f75519a) {
            Log.d("MediationUtilsManager", "totalScore: " + totalScore);
        }
        return totalScore;
    }

    public AnrHandler initAnrMonitoring(long j, boolean z, boolean z2) {
        AnrHandler anrHandler = this.f75557c;
        if (anrHandler != null) {
            if (z2) {
                anrHandler.startMonitoring();
            }
            return this.f75557c;
        }
        synchronized (this) {
            try {
                AnrHandler anrHandler2 = this.f75557c;
                if (anrHandler2 == null) {
                    if (AbstractC23961e.f75519a) {
                        Log.d("MediationUtilsManager", "Initializing ANR monitoring, interval: " + j + "ms, saveStackTrace: " + z);
                    }
                    this.f75557c = new AnrHandlerBuilder(this.f75556b).setCheckIntervalMs(j).setAnrRecorder(new LoggingAnrRecorder(this.f75556b, z)).setStartImmediately(z2).setAnrStaceSwitch(z).build();
                } else if (z2) {
                    anrHandler2.startMonitoring();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return this.f75557c;
    }

    public boolean isHighConsumption() {
        DevicePerformanceGrader devicePerformanceGrader = this.f75555a;
        if (devicePerformanceGrader == null) {
            return false;
        }
        boolean zIsHighConsumption = devicePerformanceGrader.isHighConsumption();
        if (AbstractC23961e.f75519a) {
            Log.d("MediationUtilsManager", "isHighConsumption: " + zIsHighConsumption);
        }
        return zIsHighConsumption;
    }

    public void markAnrFileSent(String str, String str2) {
        if (this.f75557c != null) {
            if (AbstractC23961e.f75519a) {
                Log.d("MediationUtilsManager", "markAnrFileSent(name): file=" + str + " sdk=" + str2);
            }
            this.f75557c.markFileSent(str, str2);
        }
    }

    public void registerAnrSdk(String str) {
        if (AbstractC23961e.f75519a) {
            Log.d("MediationUtilsManager", "registerAnrSdk(name): " + str);
        }
        if (AbstractC23961e.f75519a) {
            C23958b c23958b = C23958b.f75512b;
            Log.d("AnrTimestampDbHelper", "Registering SDK: " + str);
        }
        C23958b.f75513c.add(str);
    }

    public void setDebugMode(boolean z) {
        AbstractC23961e.f75519a = z;
        if (z) {
            Log.d("MediationUtilsManager", "Debug mode set to: " + z);
        }
    }

    public void setHighConsumptionThreshold(int i) {
        DevicePerformanceGrader devicePerformanceGrader = this.f75555a;
        if (devicePerformanceGrader != null) {
            devicePerformanceGrader.getMonitor().f75607i = i;
        }
    }

    public void setMinMemoryThresholdMB(long j) {
        DevicePerformanceGrader devicePerformanceGrader = this.f75555a;
        if (devicePerformanceGrader != null) {
            devicePerformanceGrader.getMonitor().f75608j = j * 1048576;
        }
    }

    public void startMonitoring(DevicePerformanceGrader.PerformanceMonitorCallback performanceMonitorCallback, long j) {
        if (this.f75555a != null) {
            if (AbstractC23961e.f75519a) {
                Log.d("MediationUtilsManager", "Starting performance monitoring, interval: " + j + "ms");
            }
            this.f75555a.startMonitoring(performanceMonitorCallback, j);
        }
    }

    public void stopMonitoring() {
        if (this.f75555a != null) {
            if (AbstractC23961e.f75519a) {
                Log.d("MediationUtilsManager", "Stopping performance monitoring");
            }
            this.f75555a.stopMonitoring();
        }
    }

    public List<File> getAnrFileList(int i) {
        if (this.f75557c == null) {
            return new ArrayList();
        }
        if (AbstractC23961e.f75519a) {
            Log.d("MediationUtilsManager", "getAnrFileList(id): " + i);
        }
        return this.f75557c.getAnrFileList(i + "");
    }

    public void markAnrFileSent(String str, int i) {
        if (this.f75557c != null) {
            if (AbstractC23961e.f75519a) {
                Log.d("MediationUtilsManager", "markAnrFileSent(id): file=" + str + " sdk=" + i);
            }
            this.f75557c.markFileSent(str, i + "");
        }
    }

    public void startMonitoring(long j) {
        if (this.f75555a != null) {
            if (AbstractC23961e.f75519a) {
                Log.d("MediationUtilsManager", "startMonitoring(no callback), interval: " + j + "ms");
            }
            this.f75555a.startMonitoring(null, j);
        }
    }

    public void registerAnrSdk(int i) {
        if (AbstractC23961e.f75519a) {
            Log.d("MediationUtilsManager", "registerAnrSdk(id): " + i);
        }
        String str = i + "";
        if (AbstractC23961e.f75519a) {
            C23958b c23958b = C23958b.f75512b;
            Log.d("AnrTimestampDbHelper", "Registering SDK: " + str);
        }
        C23958b.f75513c.add(str);
    }

    public AnrHandler initAnrMonitoring(long j, AnrRecorder anrRecorder, boolean z) {
        AnrHandler anrHandler = this.f75557c;
        if (anrHandler != null) {
            if (z) {
                anrHandler.startMonitoring();
            }
            return this.f75557c;
        }
        synchronized (this) {
            try {
                AnrHandler anrHandler2 = this.f75557c;
                if (anrHandler2 == null) {
                    this.f75557c = new AnrHandlerBuilder(this.f75556b).setCheckIntervalMs(j).setAnrRecorder(anrRecorder).setStartImmediately(z).build();
                } else if (z) {
                    anrHandler2.startMonitoring();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return this.f75557c;
    }
}
