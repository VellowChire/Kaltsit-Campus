package com.taobao.tao.log.utils;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.taobao.android.tlog.protocol.model.request.base.LogFeature;
import com.taobao.tao.log.TLogConfig;
import com.taobao.tao.log.TLogUtils;
import java.io.File;
import java.io.FilenameFilter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class TLogFileManager {
    public static final String LOG_SUFFIX_DATA = ".data";
    public static final String LOG_SUFFIX_TLOG = ".tlog";
    private static final String TAG = "TLogFileManager";
    private static final String TLOG_DATA_DIR = "tdata_v";
    private static final String TLOG_DIR = "tlog_v";
    private static File cacheDir;
    private static File configDir;
    private static TLogFileObserver fileObserver;
    private static File logDir;
    private static String[] logSearchPath;
    static String logSuffix;
    private static File uploadDir;

    public static File getLogCacheDir() {
        return cacheDir;
    }

    public static File getLogFileDir() {
        return logDir;
    }

    public static File getLogUploadDir() {
        return uploadDir;
    }

    public static File getConfigDir() {
        return configDir;
    }

    public static String getLogSuffix() {
        return logSuffix;
    }

    public static void init(@NonNull Context context) {
        String str;
        File file = new File(context.getFilesDir(), "tlog_config");
        configDir = file;
        if (!file.exists()) {
            configDir.mkdirs();
        }
        cacheDir = new File(context.getFilesDir(), TLOG_DIR + TLogConfig.getTlogFileVersion());
        if (TLogConfig.isUseSlice()) {
            str = TLOG_DATA_DIR + TLogConfig.getTlogFileVersion();
            logSuffix = LOG_SUFFIX_DATA;
        } else {
            str = TLOG_DIR + TLogConfig.getTlogFileVersion();
            logSuffix = LOG_SUFFIX_TLOG;
        }
        if (TLogConfig.isStoreLogOnInternal()) {
            logDir = context.getDir(str, 0);
        } else {
            try {
                logDir = context.getExternalFilesDir(str);
            } catch (Exception e) {
                e.printStackTrace();
            }
            if (logDir == null) {
                logDir = context.getDir(str, 0);
            }
        }
        uploadDir = new File(logDir, "upload");
        TLogFileObserver tLogFileObserver = new TLogFileObserver(logDir.getAbsolutePath());
        fileObserver = tLogFileObserver;
        tLogFileObserver.startWatching();
        initTLogSearchPath(context);
        Log.d(TAG, String.format("LogDir :%s, CacheDir: %s, LogSuffix: %s", logDir.getAbsolutePath(), cacheDir.getAbsolutePath(), logSuffix));
    }

    private static void initTLogSearchPath(@NonNull Context context) {
        final File externalFilesDir = context.getExternalFilesDir("tdata_v9");
        final File externalFilesDir2 = context.getExternalFilesDir("tlog_v9");
        final File dir = context.getDir("tdata_v9", 0);
        final File dir2 = context.getDir("tlog_v9", 0);
        TLogThreadPool.getInstance().execute(new Runnable() { // from class: com.taobao.tao.log.utils.TLogFileManager$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                TLogFileManager.lambda$initTLogSearchPath$0(externalFilesDir2, dir2, externalFilesDir, dir);
            }
        });
        ArrayList arrayList = new ArrayList();
        arrayList.add(dir.getAbsolutePath());
        arrayList.add(dir2.getAbsolutePath());
        if (externalFilesDir != null) {
            arrayList.add(externalFilesDir.getAbsolutePath());
        }
        if (externalFilesDir2 != null) {
            arrayList.add(externalFilesDir2.getAbsolutePath());
        }
        logSearchPath = (String[]) arrayList.toArray(new String[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$initTLogSearchPath$0(File file, File file2, File file3, File file4) {
        if (TLogConfig.isUseSlice()) {
            deleteExpireFile(file);
            deleteExpireFile(file2);
        } else {
            deleteExpireFile(file3);
            deleteExpireFile(file4);
        }
        TLogUtils.deleteDir(uploadDir);
    }

    private static void deleteExpireFile(File logDir2) {
        File[] fileArrListFiles;
        if (logDir2 == null || !logDir2.isDirectory() || !logDir2.exists() || (fileArrListFiles = logDir2.listFiles()) == null) {
            return;
        }
        for (File file : fileArrListFiles) {
            if (file.getName().endsWith(LOG_SUFFIX_TLOG) && System.currentTimeMillis() - file.lastModified() > ((long) TLogConfig.getMaxLogDays()) * 86400000) {
                file.delete();
            }
        }
    }

    @NonNull
    public static List<String> getAllLogs(FilenameFilter filter) {
        ArrayList arrayList = new ArrayList();
        for (String str : logSearchPath) {
            List<String> logFileFromDir = getLogFileFromDir(str, filter);
            if (logFileFromDir != null) {
                arrayList.addAll(logFileFromDir);
            }
        }
        return arrayList;
    }

    @NonNull
    public static List<String> getAllLogs() {
        return getAllLogs(null);
    }

    @Nullable
    public static List<String> getLogsByDate(final String[] dates) {
        if (dates == null) {
            return null;
        }
        return getAllLogs(new FilenameFilter() { // from class: com.taobao.tao.log.utils.TLogFileManager$$ExternalSyntheticLambda2
            @Override // java.io.FilenameFilter
            public final boolean accept(File file, String str) {
                return TLogFileManager.lambda$getLogsByDate$1(dates, file, str);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$getLogsByDate$1(String[] strArr, File file, String str) {
        for (String str2 : strArr) {
            if (str.contains("_" + str2 + LOG_SUFFIX_TLOG)) {
                return true;
            }
            if (str.contains("_" + str2 + LOG_SUFFIX_DATA)) {
                return true;
            }
        }
        return false;
    }

    @NonNull
    public static List<String> getLogsByDate(@NonNull String date) {
        return getLogsByDate(new String[]{date});
    }

    @NonNull
    public static List<String> getTodayLogs() {
        return getLogsByDate(TLogUtils.getDay(System.currentTimeMillis()));
    }

    @Nullable
    public static List<String> getLogsByTime(long start, long end) {
        LogFileInfo logFileInfo;
        if (start < 0 || end < 0 || start > end) {
            return null;
        }
        List<String> allLogs = getAllLogs();
        if (allLogs.isEmpty()) {
            return allLogs;
        }
        String day = TLogUtils.getDay(start);
        String day2 = TLogUtils.getDay(end);
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        ArrayList arrayList = new ArrayList();
        for (String str : allLogs) {
            File file = new File(str);
            String name = file.getName();
            long jLastModified = file.lastModified();
            if (jLastModified >= start && jLastModified <= end) {
                arrayList.add(str);
            } else {
                int iLastIndexOf = name.lastIndexOf("_");
                if (iLastIndexOf != -1) {
                    String strSubstring = name.substring(0, iLastIndexOf);
                    if (jLastModified < start && name.contains(day)) {
                        LogFileInfo logFileInfo2 = (LogFileInfo) map.get(strSubstring);
                        if (logFileInfo2 == null || logFileInfo2.lastModify < jLastModified) {
                            map.put(strSubstring, new LogFileInfo(str, jLastModified));
                        }
                    } else if (jLastModified > end && name.contains(day2) && ((logFileInfo = (LogFileInfo) map2.get(strSubstring)) == null || logFileInfo.lastModify > jLastModified)) {
                        map2.put(strSubstring, new LogFileInfo(str, jLastModified));
                    }
                }
            }
        }
        Iterator it = map2.values().iterator();
        while (it.hasNext()) {
            arrayList.add(((LogFileInfo) it.next()).path);
        }
        if (arrayList.isEmpty()) {
            Iterator it2 = map.values().iterator();
            while (it2.hasNext()) {
                arrayList.add(((LogFileInfo) it2.next()).path);
            }
        }
        return arrayList;
    }

    public static class LogFileInfo {
        long lastModify;
        String path;

        public LogFileInfo(String path, long lastModify) {
            this.path = path;
            this.lastModify = lastModify;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0022  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static List<String> getLogsByConfig(LogFeature[] logFeatures) {
        List<String> logsByDate;
        if (logFeatures == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (LogFeature logFeature : logFeatures) {
            long j = logFeature.startTime;
            if (j > 0) {
                long j2 = logFeature.endTime;
                if (j2 > j) {
                    logsByDate = getLogsByTime(j, j2);
                } else {
                    logsByDate = getLogsByDate(TLogUtils.getDays(logFeature.maxHistory.intValue()));
                }
            }
            if (logsByDate != null) {
                if (!TextUtils.isEmpty(logFeature.appenderName)) {
                    for (String str : logsByDate) {
                        if (str.startsWith(logFeature.appenderName + "_")) {
                            arrayList.add(str);
                        }
                    }
                } else {
                    arrayList.addAll(logsByDate);
                }
            }
        }
        return arrayList;
    }

    @Nullable
    private static List<String> getLogFileFromDir(String logDir2, @Nullable FilenameFilter filter) {
        ArrayList arrayList = new ArrayList();
        File file = new File(logDir2);
        if (file.isDirectory() && file.exists()) {
            String[] list = file.list();
            if (list == null) {
                return null;
            }
            if (filter == null) {
                filter = new FilenameFilter() { // from class: com.taobao.tao.log.utils.TLogFileManager$$ExternalSyntheticLambda0
                    @Override // java.io.FilenameFilter
                    public final boolean accept(File file2, String str) {
                        return TLogFileManager.lambda$getLogFileFromDir$2(file2, str);
                    }
                };
            }
            for (String str : list) {
                if (filter.accept(file, str)) {
                    arrayList.add(file.getAbsolutePath() + File.separator + str);
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$getLogFileFromDir$2(File file, String str) {
        return str.contains(LOG_SUFFIX_TLOG) || str.contains(LOG_SUFFIX_DATA);
    }
}
