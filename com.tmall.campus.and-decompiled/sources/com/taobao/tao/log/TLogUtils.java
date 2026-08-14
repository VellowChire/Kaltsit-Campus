package com.taobao.tao.log;

import android.content.Context;
import android.content.SharedPreferences;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.alipay.android.phone.mobilesdk.socketcraft.monitor.MonitorItemConstants;
import com.taobao.android.dinamic.DinamicConstant;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStreamReader;
import java.nio.channels.Channels;
import java.nio.channels.FileChannel;
import java.nio.channels.WritableByteChannel;
import java.nio.charset.Charset;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: loaded from: classes6.dex */
public class TLogUtils {
    public static String DATE_TO_STRING_SHORT_PATTERN = "yyyyMMdd";

    public static boolean checkNetworkIsWifi(Context mContext) {
        return ((ConnectivityManager) mContext.getSystemService("connectivity")).getNetworkInfo(1).getState() == NetworkInfo.State.CONNECTED;
    }

    public static String getNetWorkType(Context context) {
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
        if (activeNetworkInfo != null && activeNetworkInfo.isConnected()) {
            int type = activeNetworkInfo.getType();
            if (type == 1) {
                return "WIFI";
            }
            if (type != 0) {
                return null;
            }
            switch (activeNetworkInfo.getSubtype()) {
                case 1:
                case 2:
                case 4:
                case 7:
                case 11:
                    return "2G";
                case 3:
                case 5:
                case 6:
                case 8:
                case 9:
                case 10:
                case 12:
                case 14:
                case 15:
                    return "3G";
                case 13:
                    return "4G";
                default:
                    return null;
            }
        }
        return "NOT_NETWORK";
    }

    public static boolean cleanDir(File file) {
        if (!file.exists()) {
            return false;
        }
        if (file.isDirectory()) {
            File[] fileArrListFiles = file.listFiles();
            boolean zCleanDir = true;
            if (fileArrListFiles != null && fileArrListFiles.length > 0) {
                for (File file2 : fileArrListFiles) {
                    zCleanDir &= cleanDir(file2);
                }
            }
            file.delete();
            return zCleanDir;
        }
        return file.delete();
    }

    public static boolean deleteDir(File file) {
        if (cleanDir(file) && file.exists()) {
            return file.delete();
        }
        return false;
    }

    @Nullable
    public static String[] getDays(int maxHistory) {
        if (maxHistory == 0) {
            return null;
        }
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            long[] jArr = new long[maxHistory];
            String[] strArr = new String[maxHistory];
            for (int i = 0; i < maxHistory; i++) {
                jArr[i] = jCurrentTimeMillis - (((long) i) * 86400000);
            }
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat(DATE_TO_STRING_SHORT_PATTERN);
            for (int i2 = 0; i2 < maxHistory; i2++) {
                strArr[i2] = simpleDateFormat.format(new Date(jArr[i2]));
            }
            return strArr;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public static String getDay(long time) {
        return new SimpleDateFormat(DATE_TO_STRING_SHORT_PATTERN).format(new Date(time));
    }

    public static Map<String, LogLevel> makeModule(String content) {
        HashMap map = null;
        if (TextUtils.isEmpty(content) || content.equalsIgnoreCase(TLogConstant.TLOG_MODULE_OFF)) {
            return null;
        }
        String[] strArrSplit = content.split(SymbolExpUtil.SYMBOL_COMMA);
        if (strArrSplit != null) {
            map = new HashMap();
            for (String str : strArrSplit) {
                String[] strArrSplit2 = str.split(DinamicConstant.DINAMIC_PREFIX_AT);
                if (strArrSplit2 != null && strArrSplit2.length > 0) {
                    if (strArrSplit2.length == 1) {
                        map.put(strArrSplit2[0], LogLevel.N);
                    } else if (strArrSplit2.length == 2) {
                        map.put(strArrSplit2[0], convertLogLevel(strArrSplit2[1]));
                    }
                }
            }
        }
        return map;
    }

    public static LogLevel convertLogLevel(String logLevel) {
        LogLevel logLevel2 = LogLevel.L;
        if ("ERROR".equalsIgnoreCase(logLevel)) {
            return LogLevel.E;
        }
        if ("WARN".equalsIgnoreCase(logLevel)) {
            return LogLevel.W;
        }
        if (MonitorItemConstants.LEVEL_INFO.equalsIgnoreCase(logLevel)) {
            return LogLevel.I;
        }
        if ("DEBUG".equalsIgnoreCase(logLevel)) {
            return LogLevel.D;
        }
        return "VERBOSE".equalsIgnoreCase(logLevel) ? LogLevel.V : logLevel2;
    }

    public static boolean isAPKDebug(Context context) {
        try {
            return (context.getApplicationInfo().flags & 2) != 0;
        } catch (Exception unused) {
            return false;
        }
    }

    public static void write(String path, String message) {
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(path);
            try {
                FileChannel channel = fileOutputStream.getChannel();
                try {
                    channel.write(Charset.forName("utf8").encode(message));
                    channel.close();
                    fileOutputStream.close();
                } finally {
                }
            } finally {
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static String read(String path) {
        BufferedReader bufferedReader;
        File file = new File(path);
        if (!file.exists()) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        try {
            FileInputStream fileInputStream = new FileInputStream(file);
            try {
                bufferedReader = new BufferedReader(new InputStreamReader(fileInputStream));
            } finally {
            }
            while (true) {
                try {
                    String line = bufferedReader.readLine();
                    if (line != null) {
                        sb.append(line);
                    } else {
                        String string = sb.toString();
                        bufferedReader.close();
                        fileInputStream.close();
                        return string;
                    }
                } finally {
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public static boolean zipFile(List<File> srcFileList, File dstZipFile) {
        if (dstZipFile == null) {
            return false;
        }
        try {
            ZipOutputStream zipOutputStream = new ZipOutputStream(new FileOutputStream(dstZipFile));
            try {
                WritableByteChannel writableByteChannelNewChannel = Channels.newChannel(zipOutputStream);
                try {
                    Iterator<File> it = srcFileList.iterator();
                    while (it.hasNext()) {
                        zipToStream(it.next(), null, zipOutputStream, writableByteChannelNewChannel);
                    }
                    if (writableByteChannelNewChannel != null) {
                        writableByteChannelNewChannel.close();
                    }
                    zipOutputStream.close();
                    return true;
                } finally {
                }
            } finally {
            }
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    private static void zipToStream(File file, String entry, ZipOutputStream zipOutputStream, WritableByteChannel zipChannel) {
        if (file == null) {
            return;
        }
        String name = TextUtils.isEmpty(entry) ? file.getName() : entry + file.getName();
        try {
            if (file.isDirectory()) {
                String str = name + "/";
                zipOutputStream.putNextEntry(new ZipEntry(str));
                zipOutputStream.closeEntry();
                File[] fileArrListFiles = file.listFiles();
                if (fileArrListFiles != null) {
                    for (File file2 : fileArrListFiles) {
                        zipToStream(file2, str, zipOutputStream, zipChannel);
                    }
                    return;
                }
                return;
            }
            try {
                FileInputStream fileInputStream = new FileInputStream(file);
                try {
                    FileChannel channel = fileInputStream.getChannel();
                    try {
                        zipOutputStream.putNextEntry(new ZipEntry(name));
                        channel.transferTo(0L, file.length(), zipChannel);
                        zipOutputStream.closeEntry();
                        channel.close();
                        fileInputStream.close();
                    } finally {
                    }
                } finally {
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    @Nullable
    public static List<File> searchFilesByRegex(File dir, String regex) {
        ArrayList arrayList = null;
        if (dir != null && dir.exists() && dir.isDirectory()) {
            File[] fileArrListFiles = dir.listFiles();
            if (fileArrListFiles == null) {
                return null;
            }
            arrayList = new ArrayList();
            for (File file : fileArrListFiles) {
                if (file.isDirectory()) {
                    List<File> listSearchFilesByRegex = searchFilesByRegex(file, regex);
                    if (listSearchFilesByRegex != null && !listSearchFilesByRegex.isEmpty()) {
                        arrayList.addAll(listSearchFilesByRegex);
                    }
                } else if (file.exists() && file.getName().matches(regex)) {
                    arrayList.add(file);
                }
            }
        }
        return arrayList;
    }

    public static boolean isInnerUser(Context context) {
        SharedPreferences sharedPreferences;
        if (context == null || (sharedPreferences = context.getSharedPreferences("DiagnoseSP", 0)) == null) {
            return false;
        }
        return sharedPreferences.getBoolean("is_inner_user", false);
    }
}
