package com.taobao.tao.log.statistics;

import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import android.text.TextUtils;
import android.util.Log;
import com.taobao.tao.log.TLogConfig;
import com.taobao.tao.log.TLogUtils;
import com.taobao.tao.log.utils.TLogFileManager;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Random;

/* JADX INFO: loaded from: classes6.dex */
public class TLogStatisticsManager {
    private static final String SP_KEY_FILE_DATE = "tlog_file_statistics_timestamp";
    private static final String TAG = "TLogStatistics";
    private static boolean isEnable = false;
    private static boolean isFileSizeEnable = false;

    public static void init(Context context, int configRate, int fileRate) {
        Log.i(TAG, "TLogStatisticsManager init");
        if (configRate > 10000 || configRate < 0) {
            configRate = 4000;
        }
        if (fileRate > 10000 || fileRate < 0) {
            fileRate = 2000;
        }
        try {
            int iNextInt = new Random().nextInt(10000);
            boolean z = iNextInt < configRate;
            isEnable = z;
            isFileSizeEnable = iNextInt < fileRate;
            Log.e(TAG, String.format("TLog statistic ut_enable=%b, file_enable=%b, randomRate=%d, configRate=%d，fileRate=%d", Boolean.valueOf(z), Boolean.valueOf(isFileSizeEnable), Integer.valueOf(iNextInt), Integer.valueOf(configRate), Integer.valueOf(fileRate)));
        } catch (Exception e) {
            e.printStackTrace();
            Log.e(TAG, "TLogStatisticsManager init exception!");
        }
    }

    public static boolean isIsEnable() {
        return isEnable;
    }

    public static void statisticsFile(final Context context) {
        Iterator<String> it;
        try {
            if (TLogConfig.isInnerUser() || (isEnable && isFileSizeEnable)) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                String day = TLogUtils.getDay(jCurrentTimeMillis);
                SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(context);
                String string = defaultSharedPreferences.getString(SP_KEY_FILE_DATE, "");
                if (!TextUtils.isEmpty(day) && !day.equals(string)) {
                    String day2 = TLogUtils.getDay(jCurrentTimeMillis - 86400000);
                    ArrayList arrayList = new ArrayList();
                    Iterator<String> it2 = TLogFileManager.getAllLogs().iterator();
                    long length = 0;
                    long length2 = 0;
                    int i = 0;
                    int i2 = 0;
                    while (it2.hasNext()) {
                        File file = new File(it2.next());
                        if (file.exists() && file.isFile()) {
                            i++;
                            length += file.length();
                            String name = file.getName();
                            int iIndexOf = name.indexOf("_");
                            int iIndexOf2 = name.indexOf(TLogFileManager.LOG_SUFFIX_DATA);
                            it = it2;
                            if (iIndexOf2 == -1) {
                                iIndexOf2 = name.indexOf(TLogFileManager.LOG_SUFFIX_TLOG);
                            }
                            if (iIndexOf != -1 && iIndexOf2 != -1) {
                                String strSubstring = name.substring(iIndexOf + 1, iIndexOf2);
                                if (!arrayList.contains(strSubstring)) {
                                    arrayList.add(strSubstring);
                                }
                                if (strSubstring.equals(day2)) {
                                    i2++;
                                    length2 += file.length();
                                }
                            }
                        } else {
                            it = it2;
                        }
                        it2 = it;
                    }
                    TLogEventHelper.fileSizeEvent(i, length, arrayList.size(), i2, length2);
                    defaultSharedPreferences.edit().putString(SP_KEY_FILE_DATE, day).apply();
                    return;
                }
                Log.i(TAG, "statistics file cancel. No need statisticsFile again.");
                return;
            }
            Log.e(TAG, "statistics file is disable");
        } catch (Exception e) {
            e.printStackTrace();
            Log.e(TAG, "statisticsFile exception!");
        }
    }
}
