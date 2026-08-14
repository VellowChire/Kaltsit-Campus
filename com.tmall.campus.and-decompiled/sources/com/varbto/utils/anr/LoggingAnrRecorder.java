package com.varbto.utils.anr;

import android.content.Context;
import android.database.Cursor;
import android.util.Log;
import com.varbto.internal.AbstractC23961e;
import com.varbto.internal.C23958b;
import com.varbto.internal.InterfaceC23957a;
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
import org.json.JSONArray;

/* JADX INFO: loaded from: classes8.dex */
public class LoggingAnrRecorder implements AnrRecorder {

    /* JADX INFO: renamed from: a */
    public final boolean f75541a;

    /* JADX INFO: renamed from: b */
    public final File f75542b;

    /* JADX INFO: renamed from: c */
    public final C23958b f75543c;

    public LoggingAnrRecorder(Context context, boolean z) {
        C23958b c23958b;
        this.f75541a = z;
        if (AbstractC23961e.f75519a) {
            Log.d("LoggingAnrRecorder", "LoggingAnrRecorder created, saveStackTrace: " + z);
        }
        File file = new File(context.getFilesDir(), "anr_reports");
        this.f75542b = file;
        if (!file.exists()) {
            if (file.mkdirs()) {
                if (AbstractC23961e.f75519a) {
                    Log.d("LoggingAnrRecorder", "ANR report directory created successfully: " + file.getAbsolutePath());
                }
            } else if (AbstractC23961e.f75519a) {
                Log.e("LoggingAnrRecorder", "Failed to create ANR report directory");
            }
        }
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
        this.f75543c = c23958b;
    }

    /* JADX INFO: renamed from: a */
    public static void m83338a(File file, ProcessedError processedError, String str, StackTraceElement[] stackTraceElementArr) throws IOException {
        FileWriter fileWriter = new FileWriter(file);
        try {
            fileWriter.write("=== ANR Report ===\n");
            fileWriter.write("Time: " + new Date() + "\n");
            fileWriter.write("Error Message: " + str + "\n");
            StringBuilder sb = new StringBuilder("Error Type: ");
            sb.append(processedError != null ? processedError.getErrorId() : "Unknown");
            sb.append("\n");
            fileWriter.write(sb.toString());
            StringBuilder sb2 = new StringBuilder("Attribution Result: ");
            sb2.append(processedError != null ? processedError.getCategory() : "Not attributed");
            sb2.append("\n");
            fileWriter.write(sb2.toString());
            fileWriter.write("\n");
            fileWriter.write("=== Stack Trace ===\n");
            if (stackTraceElementArr.length > 0) {
                for (int i = 0; i < stackTraceElementArr.length; i++) {
                    StackTraceElement stackTraceElement = stackTraceElementArr[i];
                    fileWriter.write(String.format(Locale.US, "%02d. %s.%s(%s:%d)\n", Integer.valueOf(i), stackTraceElement.getClassName(), stackTraceElement.getMethodName(), stackTraceElement.getFileName() != null ? stackTraceElement.getFileName() : "Unknown", Integer.valueOf(stackTraceElement.getLineNumber())));
                }
            } else {
                fileWriter.write("No stack trace information\n");
            }
            fileWriter.write("\n=== End of Report ===\n");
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

    @Override // com.varbto.utils.anr.AnrRecorder
    public void cleanupOldFiles(int i) {
    }

    @Override // com.varbto.utils.anr.AnrRecorder
    public int getAnrCountWithinDays(int i) {
        return this.f75543c.m83314a(i);
    }

    @Override // com.varbto.utils.anr.AnrRecorder
    public int getAnrFileCount() {
        return getAnrFileList().size();
    }

    @Override // com.varbto.utils.anr.AnrRecorder
    public List<File> getAnrFileList() {
        if (AbstractC23961e.f75519a) {
            Log.d("LoggingAnrRecorder", "Getting ANR file list");
        }
        List<File> arrayList = new ArrayList<>();
        File file = this.f75542b;
        if (file != null && file.exists()) {
            File[] fileArrListFiles = this.f75542b.listFiles();
            if (fileArrListFiles != null && fileArrListFiles.length > 0) {
                Arrays.sort(fileArrListFiles, new Comparator() { // from class: com.varbto.utils.anr.LoggingAnrRecorder$$ExternalSyntheticLambda2
                    @Override // java.util.Comparator
                    public final int compare(Object obj, Object obj2) {
                        return Long.compare(((File) obj2).lastModified(), ((File) obj).lastModified());
                    }
                });
                arrayList = Arrays.asList(fileArrListFiles);
            }
            if (AbstractC23961e.f75519a) {
                Log.d("LoggingAnrRecorder", "Found " + arrayList.size() + " ANR files");
            }
        }
        return arrayList;
    }

    @Override // com.varbto.utils.anr.AnrRecorder
    public JSONArray getAnrTimestampsWithinDays(int i) {
        C23958b c23958b = this.f75543c;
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

    @Override // com.varbto.utils.anr.AnrRecorder
    public void markFileSent(String str, String str2) {
        if (AbstractC23961e.f75519a) {
            Log.d("LoggingAnrRecorder", "Marking file as sent: " + str + " for SDK: " + str2);
        }
        try {
            this.f75543c.m83320b(Long.parseLong(str), str2, new InterfaceC23957a() { // from class: com.varbto.utils.anr.LoggingAnrRecorder$$ExternalSyntheticLambda1
                @Override // com.varbto.internal.InterfaceC23957a
                /* JADX INFO: renamed from: a */
                public final void mo83313a(long j) {
                    this.f$0.m83340a(j);
                }
            });
        } catch (NumberFormatException unused) {
        }
    }

    @Override // com.varbto.utils.anr.AnrRecorder
    public void recordAnr(ProcessedError processedError, String str, StackTraceElement[] stackTraceElementArr) {
        if (AbstractC23961e.f75519a) {
            Log.i("LoggingAnrRecorder", "Starting to record ANR information: " + str);
        }
        String str2 = System.currentTimeMillis() + "";
        File file = new File(this.f75542b, str2);
        try {
            if (!this.f75541a || stackTraceElementArr == null) {
                m83337a(file);
                if (AbstractC23961e.f75519a) {
                    Log.i("LoggingAnrRecorder", "ANR empty file created: " + file.getName());
                }
            } else {
                m83338a(file, processedError, str, stackTraceElementArr);
                if (AbstractC23961e.f75519a) {
                    Log.i("LoggingAnrRecorder", "ANR stack trace saved to file: " + file.getName());
                }
            }
            this.f75543c.m83316a(Long.parseLong(str2));
        } catch (Throwable th) {
            if (AbstractC23961e.f75519a) {
                Log.e("LoggingAnrRecorder", "Failed to save ANR file: " + th.getMessage(), th);
            }
        }
    }

    @Override // com.varbto.utils.anr.AnrRecorder
    public List<File> getAnrFileList(String str) {
        File[] fileArrListFiles;
        ArrayList arrayList = new ArrayList();
        File file = this.f75542b;
        if (file == null || !file.exists() || (fileArrListFiles = this.f75542b.listFiles()) == null) {
            return arrayList;
        }
        HashSet hashSetM83315a = this.f75543c.m83315a(str);
        Arrays.sort(fileArrListFiles, new Comparator() { // from class: com.varbto.utils.anr.LoggingAnrRecorder$$ExternalSyntheticLambda0
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return Long.compare(((File) obj2).lastModified(), ((File) obj).lastModified());
            }
        });
        for (File file2 : fileArrListFiles) {
            if (file2.exists()) {
                try {
                    if (hashSetM83315a.contains(Long.valueOf(Long.parseLong(file2.getName())))) {
                        arrayList.add(file2);
                    }
                } catch (NumberFormatException unused) {
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: a */
    public static void m83337a(File file) throws IOException {
        FileWriter fileWriter = new FileWriter(file);
        try {
            fileWriter.write("ANR detected but stack trace not saved (configured not to save)\n");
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
    public final /* synthetic */ void m83340a(long j) {
        File file = new File(this.f75542b, String.valueOf(j));
        if (file.exists()) {
            if (AbstractC23961e.f75519a) {
                Log.d("LoggingAnrRecorder", "Deleting ANR file: " + file.getName());
            }
            file.delete();
        }
    }
}
