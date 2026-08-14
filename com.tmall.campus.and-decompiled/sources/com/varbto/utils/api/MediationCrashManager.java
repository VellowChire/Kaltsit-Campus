package com.varbto.utils.api;

import android.content.Context;
import android.database.Cursor;
import android.util.Log;
import com.varbto.internal.AbstractC23961e;
import com.varbto.internal.C23963g;
import com.varbto.utils.crash.CrashHandler;
import com.varbto.utils.crash.CrashHandlerBuilder;
import com.varbto.utils.crash.CrashRecorder;
import com.varbto.utils.crash.LoggingCrashRecorder;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes8.dex */
public class MediationCrashManager {

    /* JADX INFO: renamed from: g */
    public static MediationCrashManager f75547g;

    /* JADX INFO: renamed from: a */
    public final Context f75548a;

    /* JADX INFO: renamed from: b */
    public CrashHandler f75549b;

    /* JADX INFO: renamed from: c */
    public final ConcurrentHashMap f75550c = new ConcurrentHashMap();

    /* JADX INFO: renamed from: d */
    public int f75551d = 7;

    /* JADX INFO: renamed from: e */
    public int f75552e = 0;

    /* JADX INFO: renamed from: f */
    public int f75553f = 0;

    public MediationCrashManager(Context context) {
        this.f75548a = context.getApplicationContext();
        if (AbstractC23961e.f75519a) {
            Log.d("MediationCrashManager", "MediationCrashManager initialized");
        }
    }

    public static MediationCrashManager getInstance(Context context) {
        if (f75547g == null) {
            synchronized (MediationCrashManager.class) {
                try {
                    if (f75547g == null) {
                        f75547g = new MediationCrashManager(context);
                    }
                } finally {
                }
            }
        }
        if (AbstractC23961e.f75519a) {
            Log.d("MediationCrashManager", "getInstance: return singleton");
        }
        return f75547g;
    }

    public void applyFuseConfig(int i, int i2, int i3, int i4, int i5) {
        this.f75552e = i;
        this.f75553f = i3;
        initNetworkCrashCounters(i2);
    }

    public int getCrashCountWithinDays(int i) {
        if (this.f75549b == null) {
            return 0;
        }
        if (AbstractC23961e.f75519a) {
            Log.d("MediationCrashManager", "getCrashCountWithinDays: " + i);
        }
        return this.f75549b.getCrashCountWithinDays(i);
    }

    public List<File> getCrashFileList(String str) {
        if (this.f75549b == null) {
            return new ArrayList();
        }
        if (AbstractC23961e.f75519a) {
            Log.d("MediationCrashManager", "getCrashFileList(name): " + str);
        }
        return this.f75549b.getCrashFileList(str);
    }

    public CrashHandler getCrashHandler() {
        if (AbstractC23961e.f75519a) {
            StringBuilder sb = new StringBuilder("getCrashHandler: ");
            sb.append(this.f75549b != null);
            Log.d("MediationCrashManager", sb.toString());
        }
        return this.f75549b;
    }

    public CrashHandlerBuilder getCrashHandlerBuilder() {
        if (AbstractC23961e.f75519a) {
            Log.d("MediationCrashManager", "getCrashHandlerBuilder");
        }
        return new CrashHandlerBuilder(this.f75548a);
    }

    public JSONArray getCrashTimestampsWithinDays(int i) {
        if (this.f75549b == null) {
            return new JSONArray();
        }
        if (AbstractC23961e.f75519a) {
            Log.d("MediationCrashManager", "getCrashTimestampsWithinDays: " + i);
        }
        return this.f75549b.getCrashTimestampsWithinDays(i);
    }

    public int getFuseLevel() {
        return this.f75552e;
    }

    public CrashHandler initCrashMonitoring(boolean z, boolean z2) {
        CrashHandler crashHandler = this.f75549b;
        if (crashHandler != null) {
            if (z2) {
                crashHandler.install();
            }
            return this.f75549b;
        }
        synchronized (this) {
            try {
                CrashHandler crashHandler2 = this.f75549b;
                if (crashHandler2 == null) {
                    if (AbstractC23961e.f75519a) {
                        Log.d("MediationCrashManager", "Initializing Crash monitoring, saveStackTrace: " + z);
                    }
                    this.f75549b = new CrashHandlerBuilder(this.f75548a).setCrashRecorder(new LoggingCrashRecorder(this.f75548a, z)).setStartImmediately(z2).setSaveStackSwitch(z).build();
                } else if (z2) {
                    crashHandler2.install();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return this.f75549b;
    }

    public void initNetworkCrashCounters(int i) {
        this.f75551d = i;
        C23963g c23963gM83323a = C23963g.m83323a(this.f75548a);
        c23963gM83323a.getClass();
        HashMap map = new HashMap();
        Cursor cursorRawQuery = c23963gM83323a.getReadableDatabase().rawQuery("SELECT network_id, COUNT(*) FROM crash_network_attributions WHERE timestamp>=? GROUP BY network_id", new String[]{String.valueOf(System.currentTimeMillis() - (((long) i) * 86400000))});
        while (cursorRawQuery.moveToNext()) {
            map.put(cursorRawQuery.getString(0), Integer.valueOf(cursorRawQuery.getInt(1)));
        }
        cursorRawQuery.close();
        this.f75550c.clear();
        this.f75550c.putAll(map);
    }

    public boolean isNetworkIdReachedCrashLimit(String str, int i) {
        Integer num = (Integer) this.f75550c.get(str);
        return (num != null ? num.intValue() : 0) >= i;
    }

    public void markCrashFileSent(String str, String str2) {
        if (this.f75549b != null) {
            if (AbstractC23961e.f75519a) {
                Log.d("MediationCrashManager", "markCrashFileSent(name): file=" + str + " sdk=" + str2);
            }
            this.f75549b.markFileSent(str, str2);
        }
    }

    public void recordCrashServerStatus(String str, int i, String str2) {
        try {
            C23963g.m83323a(this.f75548a).m83330b(i, str2, Long.parseLong(str));
            if (i != 1 || str2 == null) {
                return;
            }
            recordNetworkCrashAttribution(str, str2);
        } catch (Throwable unused) {
        }
    }

    public void recordNetworkCrashAttribution(String str, String str2) {
        try {
            long j = Long.parseLong(str);
            C23963g.m83323a(this.f75548a).m83327a(j, str2);
            if (j >= System.currentTimeMillis() - (((long) this.f75551d) * 86400000)) {
                Integer num = (Integer) this.f75550c.get(str2);
                this.f75550c.put(str2, Integer.valueOf((num != null ? num.intValue() : 0) + 1));
            }
        } catch (Throwable unused) {
        }
    }

    public void registerCrashSdk(String str) {
        if (AbstractC23961e.f75519a) {
            Log.d("MediationCrashManager", "registerCrashSdk(name): " + str);
        }
        if (AbstractC23961e.f75519a) {
            C23963g c23963g = C23963g.f75520b;
            Log.d("CrashTimestampDbHelper", "Registering Crash SDK: " + str);
        }
        C23963g.f75521c.add(str);
    }

    public boolean shouldBlockNetworkId(String str) {
        if (this.f75552e < 1) {
            return false;
        }
        return isNetworkIdReachedCrashLimit(str, this.f75553f);
    }

    public int getCrashCountWithinDays(String str, int i) {
        if (this.f75549b == null) {
            return 0;
        }
        if (AbstractC23961e.f75519a) {
            Log.d("MediationCrashManager", "getCrashCountWithinDays(category): " + str + ", days=" + i);
        }
        if (!UtilConst.isValidCrashCategory(str)) {
            if (AbstractC23961e.f75519a) {
                Log.w("MediationCrashManager", "Invalid crash category: " + str);
            }
            return 0;
        }
        return this.f75549b.getCrashCountWithinDays(str, i);
    }

    public List<File> getCrashFileList(int i) {
        if (this.f75549b == null) {
            return new ArrayList();
        }
        if (AbstractC23961e.f75519a) {
            Log.d("MediationCrashManager", "getCrashFileList(id): " + i);
        }
        return this.f75549b.getCrashFileList(i + "");
    }

    public JSONArray getCrashTimestampsWithinDays(String str, int i) {
        if (this.f75549b == null) {
            return new JSONArray();
        }
        if (AbstractC23961e.f75519a) {
            Log.d("MediationCrashManager", "getCrashTimestampsWithinDays(category): " + str + ", days=" + i);
        }
        if (!UtilConst.isValidCrashCategory(str)) {
            if (AbstractC23961e.f75519a) {
                Log.w("MediationCrashManager", "Invalid crash category: " + str);
            }
            return new JSONArray();
        }
        return this.f75549b.getCrashTimestampsWithinDays(str, i);
    }

    public void markCrashFileSent(String str, int i) {
        if (this.f75549b != null) {
            if (AbstractC23961e.f75519a) {
                Log.d("MediationCrashManager", "markCrashFileSent(id): file=" + str + " sdk=" + i);
            }
            this.f75549b.markFileSent(str, i + "");
        }
    }

    public void registerCrashSdk(int i) {
        if (AbstractC23961e.f75519a) {
            Log.d("MediationCrashManager", "registerCrashSdk(id): " + i);
        }
        String str = i + "";
        if (AbstractC23961e.f75519a) {
            C23963g c23963g = C23963g.f75520b;
            Log.d("CrashTimestampDbHelper", "Registering Crash SDK: " + str);
        }
        C23963g.f75521c.add(str);
    }

    public List<File> getCrashFileList(String str, String str2) {
        if (this.f75549b == null) {
            return new ArrayList();
        }
        if (AbstractC23961e.f75519a) {
            Log.d("MediationCrashManager", "getCrashFileList(name, category): " + str + ", " + str2);
        }
        if (!UtilConst.isValidCrashCategory(str2)) {
            if (AbstractC23961e.f75519a) {
                Log.w("MediationCrashManager", "Invalid crash category: " + str2);
            }
            return new ArrayList();
        }
        return this.f75549b.getCrashFileList(str, str2);
    }

    public CrashHandler initCrashMonitoring(CrashRecorder crashRecorder, boolean z) {
        CrashHandler crashHandler = this.f75549b;
        if (crashHandler != null) {
            if (z) {
                crashHandler.install();
            }
            return this.f75549b;
        }
        synchronized (this) {
            try {
                CrashHandler crashHandler2 = this.f75549b;
                if (crashHandler2 == null) {
                    this.f75549b = new CrashHandlerBuilder(this.f75548a).setCrashRecorder(crashRecorder).setStartImmediately(z).build();
                } else if (z) {
                    crashHandler2.install();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return this.f75549b;
    }
}
