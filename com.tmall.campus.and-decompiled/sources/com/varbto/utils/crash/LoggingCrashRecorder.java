package com.varbto.utils.crash;

import android.content.Context;
import android.database.Cursor;
import android.util.Log;
import com.varbto.internal.AbstractC23961e;
import com.varbto.internal.C23963g;
import com.varbto.internal.InterfaceC23962f;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Date;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import mtopsdk.common.util.SymbolExpUtil;
import mtopsdk.network.impl.ResponseProtocolType;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes8.dex */
public class LoggingCrashRecorder implements CrashRecorder {

    /* JADX INFO: renamed from: a */
    public final boolean f75576a;

    /* JADX INFO: renamed from: b */
    public final File f75577b;

    /* JADX INFO: renamed from: c */
    public final C23963g f75578c;

    public LoggingCrashRecorder(Context context, boolean z) {
        this.f75576a = z;
        if (AbstractC23961e.f75519a) {
            Log.d("LoggingCrashRecorder", "LoggingCrashRecorder created, saveStackTrace: " + z);
        }
        File file = new File(context.getFilesDir(), "crash_reports");
        this.f75577b = file;
        if (!file.exists()) {
            if (file.mkdirs()) {
                if (AbstractC23961e.f75519a) {
                    Log.d("LoggingCrashRecorder", "Crash report directory created successfully: " + file.getAbsolutePath());
                }
            } else if (AbstractC23961e.f75519a) {
                Log.e("LoggingCrashRecorder", "Failed to create Crash report directory");
            }
        }
        this.f75578c = C23963g.m83323a(context);
    }

    /* JADX INFO: renamed from: a */
    public static void m83346a(File file, CrashReport crashReport, Throwable th) throws IOException {
        FileWriter fileWriter = new FileWriter(file);
        try {
            fileWriter.write("=== Crash Report ===\n");
            fileWriter.write("Time: " + new Date() + "\n");
            StringBuilder sb = new StringBuilder("Error ID: ");
            sb.append(crashReport != null ? crashReport.getErrorId() : "Unknown");
            sb.append("\n");
            fileWriter.write(sb.toString());
            StringBuilder sb2 = new StringBuilder("Category: ");
            sb2.append(crashReport != null ? crashReport.getCategory() : EnumC23966a.UNKNOWN);
            sb2.append("\n");
            fileWriter.write(sb2.toString());
            StringBuilder sb3 = new StringBuilder("Confidence: ");
            sb3.append(crashReport != null ? crashReport.getConfidence() : 0);
            sb3.append("\n");
            fileWriter.write(sb3.toString());
            StringBuilder sb4 = new StringBuilder("MatchedType: ");
            sb4.append(crashReport != null ? crashReport.getMatchedType() : "None");
            sb4.append("\n");
            fileWriter.write(sb4.toString());
            StringBuilder sb5 = new StringBuilder("MatchedPackage: ");
            sb5.append(crashReport != null ? crashReport.getMatchedPackage() : "None");
            sb5.append("\n");
            fileWriter.write(sb5.toString());
            fileWriter.write("Exception: " + th.getClass().getName() + "\n");
            StringBuilder sb6 = new StringBuilder("Message: ");
            sb6.append(th.getMessage() != null ? th.getMessage() : "null");
            sb6.append("\n");
            fileWriter.write(sb6.toString());
            fileWriter.write("\n");
            fileWriter.write("=== Final Trigger Point ===\n");
            fileWriter.write(m83344a(th).concat("\n\n"));
            fileWriter.write("=== Stack Trace (Top) ===\n");
            StackTraceElement[] stackTrace = th.getStackTrace();
            if (stackTrace == null || stackTrace.length <= 0) {
                fileWriter.write("No stack trace information\n");
            } else {
                int iMin = Math.min(stackTrace.length, 64);
                for (int i = 0; i < iMin; i++) {
                    StackTraceElement stackTraceElement = stackTrace[i];
                    fileWriter.write(String.format(Locale.US, "%02d. %s.%s(%s:%d)\n", Integer.valueOf(i), stackTraceElement.getClassName(), stackTraceElement.getMethodName(), stackTraceElement.getFileName() != null ? stackTraceElement.getFileName() : "Unknown", Integer.valueOf(stackTraceElement.getLineNumber())));
                }
            }
            fileWriter.write("\n");
            fileWriter.write("=== Cause Chain ===\n");
            Throwable cause = th.getCause();
            int i2 = 0;
            while (cause != null) {
                Locale locale = Locale.US;
                fileWriter.write("Cause[" + i2 + "]: " + cause.getClass().getName() + " - " + String.valueOf(cause.getMessage()) + "\n");
                StackTraceElement[] stackTrace2 = cause.getStackTrace();
                int iMin2 = Math.min(stackTrace2 != null ? stackTrace2.length : 0, 32);
                for (int i3 = 0; i3 < iMin2; i3++) {
                    StackTraceElement stackTraceElement2 = stackTrace2[i3];
                    fileWriter.write(String.format(Locale.US, "  %02d. %s.%s(%s:%d)\n", Integer.valueOf(i3), stackTraceElement2.getClassName(), stackTraceElement2.getMethodName(), stackTraceElement2.getFileName() != null ? stackTraceElement2.getFileName() : "Unknown", Integer.valueOf(stackTraceElement2.getLineNumber())));
                }
                fileWriter.write("\n");
                cause = cause.getCause();
                i2++;
            }
            fileWriter.write("=== End of Report ===\n");
            fileWriter.close();
        } catch (Throwable th2) {
            try {
                fileWriter.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    @Override // com.varbto.utils.crash.CrashRecorder
    public void cleanupOldFiles(int i) {
    }

    @Override // com.varbto.utils.crash.CrashRecorder
    public int getCrashCountWithinDays(int i) {
        C23963g c23963g = this.f75578c;
        c23963g.getClass();
        Cursor cursorRawQuery = c23963g.getReadableDatabase().rawQuery("SELECT COUNT(*) FROM crash_timestamps WHERE timestamp >= ?", new String[]{String.valueOf(System.currentTimeMillis() - (((long) i) * 86400000))});
        int i2 = cursorRawQuery.moveToFirst() ? cursorRawQuery.getInt(0) : 0;
        cursorRawQuery.close();
        if (AbstractC23961e.f75519a) {
            Log.d("CrashTimestampDbHelper", "Crash count within " + i + " days: " + i2);
        }
        return i2;
    }

    @Override // com.varbto.utils.crash.CrashRecorder
    public int getCrashFileCount() {
        return getCrashFileList().size();
    }

    @Override // com.varbto.utils.crash.CrashRecorder
    public List<File> getCrashFileList() {
        File[] fileArrListFiles;
        ArrayList arrayList = new ArrayList();
        File file = this.f75577b;
        if (file == null || !file.exists() || (fileArrListFiles = this.f75577b.listFiles()) == null || fileArrListFiles.length <= 0) {
            return arrayList;
        }
        Arrays.sort(fileArrListFiles, new Comparator() { // from class: com.varbto.utils.crash.LoggingCrashRecorder$$ExternalSyntheticLambda2
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return Long.compare(((File) obj2).lastModified(), ((File) obj).lastModified());
            }
        });
        return Arrays.asList(fileArrListFiles);
    }

    @Override // com.varbto.utils.crash.CrashRecorder
    public JSONArray getCrashTimestampsWithinDays(int i) {
        C23963g c23963g = this.f75578c;
        c23963g.getClass();
        JSONArray jSONArray = new JSONArray();
        Cursor cursorRawQuery = c23963g.getReadableDatabase().rawQuery("SELECT timestamp FROM crash_timestamps WHERE timestamp >= ? ORDER BY timestamp DESC", new String[]{String.valueOf(System.currentTimeMillis() - (((long) i) * 86400000))});
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault());
        while (cursorRawQuery.moveToNext()) {
            jSONArray.put(simpleDateFormat.format(new Date(cursorRawQuery.getLong(0))));
        }
        cursorRawQuery.close();
        return jSONArray;
    }

    @Override // com.varbto.utils.crash.CrashRecorder
    public void markFileSent(String str, String str2) {
        if (AbstractC23961e.f75519a) {
            Log.d("LoggingCrashRecorder", "Marking crash file as sent: " + str + " for SDK: " + str2);
        }
        try {
            this.f75578c.m83332b(Long.parseLong(str), str2, new InterfaceC23962f() { // from class: com.varbto.utils.crash.LoggingCrashRecorder$$ExternalSyntheticLambda3
                @Override // com.varbto.internal.InterfaceC23962f
                /* JADX INFO: renamed from: a */
                public final void mo83322a(long j) {
                    this.f$0.m83349a(j);
                }
            });
        } catch (NumberFormatException unused) {
        }
    }

    @Override // com.varbto.utils.crash.CrashRecorder
    public void recordCrash(CrashReport crashReport, Throwable th) {
        String str = System.currentTimeMillis() + "";
        File file = new File(this.f75577b, str);
        try {
            if (!this.f75576a || th == null) {
                m83345a(file);
                if (AbstractC23961e.f75519a) {
                    Log.i("LoggingCrashRecorder", "Crash empty file created: " + file.getName());
                }
            } else {
                m83346a(file, crashReport, th);
                if (AbstractC23961e.f75519a) {
                    Log.i("LoggingCrashRecorder", "Crash stack trace saved to file: " + file.getName());
                }
            }
            this.f75578c.m83331b(Long.parseLong(str), crashReport != null ? crashReport.getCategory().name() : "UNKNOWN");
        } catch (Throwable th2) {
            if (AbstractC23961e.f75519a) {
                Log.e("LoggingCrashRecorder", "Failed to save Crash file: " + th2.getMessage(), th2);
            }
        }
    }

    @Override // com.varbto.utils.crash.CrashRecorder
    public List<File> getCrashFileList(String str) {
        File[] fileArrListFiles;
        ArrayList arrayList = new ArrayList();
        File file = this.f75577b;
        if (file == null || !file.exists() || (fileArrListFiles = this.f75577b.listFiles()) == null) {
            return arrayList;
        }
        HashSet hashSetM83324a = this.f75578c.m83324a(str);
        Arrays.sort(fileArrListFiles, new Comparator() { // from class: com.varbto.utils.crash.LoggingCrashRecorder$$ExternalSyntheticLambda0
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return Long.compare(((File) obj2).lastModified(), ((File) obj).lastModified());
            }
        });
        for (File file2 : fileArrListFiles) {
            if (file2.exists()) {
                try {
                    if (hashSetM83324a.contains(Long.valueOf(Long.parseLong(file2.getName())))) {
                        arrayList.add(file2);
                    }
                } catch (NumberFormatException unused) {
                }
            }
        }
        return arrayList;
    }

    @Override // com.varbto.utils.crash.CrashRecorder
    public int getCrashCountWithinDays(String str, int i) {
        C23963g c23963g = this.f75578c;
        c23963g.getClass();
        Cursor cursorRawQuery = c23963g.getReadableDatabase().rawQuery("SELECT COUNT(*) FROM crash_timestamps WHERE timestamp >= ? AND category=?", new String[]{String.valueOf(System.currentTimeMillis() - (((long) i) * 86400000)), str});
        int i2 = cursorRawQuery.moveToFirst() ? cursorRawQuery.getInt(0) : 0;
        cursorRawQuery.close();
        if (AbstractC23961e.f75519a) {
            Log.d("CrashTimestampDbHelper", "Crash count within " + i + " days for category " + str + ResponseProtocolType.COMMENT + i2);
        }
        return i2;
    }

    @Override // com.varbto.utils.crash.CrashRecorder
    public JSONArray getCrashTimestampsWithinDays(String str, int i) {
        C23963g c23963g = this.f75578c;
        c23963g.getClass();
        JSONArray jSONArray = new JSONArray();
        Cursor cursorRawQuery = c23963g.getReadableDatabase().rawQuery("SELECT timestamp FROM crash_timestamps WHERE timestamp >= ? AND category=? ORDER BY timestamp DESC", new String[]{String.valueOf(System.currentTimeMillis() - (((long) i) * 86400000)), str});
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault());
        while (cursorRawQuery.moveToNext()) {
            jSONArray.put(simpleDateFormat.format(new Date(cursorRawQuery.getLong(0))));
        }
        cursorRawQuery.close();
        return jSONArray;
    }

    @Override // com.varbto.utils.crash.CrashRecorder
    public List<File> getCrashFileList(String str, String str2) {
        File[] fileArrListFiles;
        ArrayList arrayList = new ArrayList();
        File file = this.f75577b;
        if (file == null || !file.exists() || (fileArrListFiles = this.f75577b.listFiles()) == null) {
            return arrayList;
        }
        HashSet hashSetM83325a = this.f75578c.m83325a(str, str2);
        Arrays.sort(fileArrListFiles, new Comparator() { // from class: com.varbto.utils.crash.LoggingCrashRecorder$$ExternalSyntheticLambda1
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return Long.compare(((File) obj2).lastModified(), ((File) obj).lastModified());
            }
        });
        for (File file2 : fileArrListFiles) {
            if (file2.exists()) {
                try {
                    if (hashSetM83325a.contains(Long.valueOf(Long.parseLong(file2.getName())))) {
                        arrayList.add(file2);
                    }
                } catch (NumberFormatException unused) {
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: a */
    public static String m83344a(Throwable th) {
        while (th.getCause() != null) {
            th = th.getCause();
        }
        StackTraceElement[] stackTrace = th.getStackTrace();
        if (stackTrace != null && stackTrace.length > 0) {
            int length = stackTrace.length;
            int i = 0;
            while (true) {
                if (i < length) {
                    StackTraceElement stackTraceElement = stackTrace[i];
                    String className = stackTraceElement.getClassName();
                    if (className != null && !className.startsWith("android.") && !className.startsWith("java.") && !className.startsWith("kotlin.")) {
                        Locale locale = Locale.US;
                        return stackTraceElement.getClassName() + "." + stackTraceElement.getMethodName() + "(" + (stackTraceElement.getFileName() != null ? stackTraceElement.getFileName() : "Unknown") + SymbolExpUtil.SYMBOL_COLON + stackTraceElement.getLineNumber() + ")";
                    }
                    i++;
                } else {
                    StackTraceElement stackTraceElement2 = stackTrace[0];
                    Locale locale2 = Locale.US;
                    return stackTraceElement2.getClassName() + "." + stackTraceElement2.getMethodName() + "(" + (stackTraceElement2.getFileName() != null ? stackTraceElement2.getFileName() : "Unknown") + SymbolExpUtil.SYMBOL_COLON + stackTraceElement2.getLineNumber() + ")";
                }
            }
        } else {
            return "Unknown trigger";
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m83345a(File file) throws IOException {
        FileWriter fileWriter = new FileWriter(file);
        try {
            fileWriter.write("Crash detected but stack trace not saved (configured not to save)\n");
            fileWriter.write("Generated at: " + new Date() + "\n");
            fileWriter.close();
        } catch (Throwable th) {
            try {
                fileWriter.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ void m83349a(long j) {
        File file = new File(this.f75577b, String.valueOf(j));
        if (file.exists()) {
            if (AbstractC23961e.f75519a) {
                Log.d("LoggingCrashRecorder", "Deleting crash file: " + file.getName());
            }
            file.delete();
        }
    }
}
