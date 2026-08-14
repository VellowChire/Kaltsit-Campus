package android.taobao.windvane.util;

import android.annotation.TargetApi;
import android.app.Application;
import android.content.SharedPreferences;
import android.os.AsyncTask;
import android.preference.PreferenceManager;
import android.taobao.windvane.config.GlobalConfig;
import android.taobao.windvane.file.FileAccesser;
import android.taobao.windvane.file.FileManager;
import android.taobao.windvane.thread.WVFixedThreadPool;
import java.io.File;
import java.nio.ByteBuffer;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* JADX INFO: loaded from: classes.dex */
public class ConfigStorage {
    public static String TAG = "ConfigStorage";
    public static final ReentrantReadWriteLock sReentrantReadWriteLock = new ReentrantReadWriteLock();

    public static synchronized boolean initDirs() {
        Application application = GlobalConfig.context;
        if (application == null) {
            return false;
        }
        File fileCreateFolder = FileManager.createFolder(application, "windvane/config");
        TaoLog.m19e(TAG, "createDir: dir[" + fileCreateFolder.getAbsolutePath() + "]:" + fileCreateFolder.exists());
        return fileCreateFolder.exists();
    }

    public static String getFileAbsolutePath(String str) {
        String str2 = "";
        if (GlobalConfig.context == null) {
            return "";
        }
        StringBuilder sb = new StringBuilder(128);
        sb.append(GlobalConfig.context.getFilesDir().getAbsolutePath());
        String str3 = File.separator;
        sb.append(str3);
        sb.append("windvane/config");
        if (str != null) {
            str2 = str3 + str;
        }
        sb.append(str2);
        return sb.toString();
    }

    @TargetApi(11)
    public static synchronized void putStringVal(final String str, final String str2, final String str3) {
        if (str == null || str2 == null) {
            return;
        }
        AsyncTask.execute(new Runnable() { // from class: android.taobao.windvane.util.ConfigStorage.1
            @Override // java.lang.Runnable
            public void run() {
                String configKey = ConfigStorage.getConfigKey(str, str2);
                try {
                    FileAccesser.write(ConfigStorage.getFileAbsolutePath(configKey), ByteBuffer.wrap(str3.getBytes()));
                } catch (Exception unused) {
                    TaoLog.m19e(ConfigStorage.TAG, "can not sava file : " + configKey + " value : " + str3);
                }
            }
        });
    }

    @TargetApi(11)
    public static void putStringValByLock(final String str, final String str2, final String str3) {
        if (str == null || str2 == null) {
            return;
        }
        WVFixedThreadPool.getInstance().execute(new Runnable() { // from class: android.taobao.windvane.util.ConfigStorage.2
            @Override // java.lang.Runnable
            public void run() {
                ConfigStorage.sReentrantReadWriteLock.writeLock().lock();
                String configKey = ConfigStorage.getConfigKey(str, str2);
                try {
                    FileAccesser.write(ConfigStorage.getFileAbsolutePath(configKey), ByteBuffer.wrap(str3.getBytes()));
                    TaoLog.m19e(ConfigStorage.TAG, "putStringValByLock: " + configKey + " value : " + str3);
                } catch (Exception unused) {
                    TaoLog.m19e(ConfigStorage.TAG, "can not sava file : " + configKey + " value : " + str3);
                }
                ConfigStorage.sReentrantReadWriteLock.writeLock().unlock();
            }
        });
    }

    @TargetApi(11)
    public static synchronized void putLongVal(final String str, final String str2, final long j) {
        if (str == null || str2 == null) {
            return;
        }
        AsyncTask.execute(new Runnable() { // from class: android.taobao.windvane.util.ConfigStorage.3
            @Override // java.lang.Runnable
            public void run() {
                String configKey = ConfigStorage.getConfigKey(str, str2);
                String fileAbsolutePath = ConfigStorage.getFileAbsolutePath(configKey);
                try {
                    ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8);
                    byteBufferAllocate.putLong(j);
                    FileAccesser.write(fileAbsolutePath, byteBufferAllocate);
                } catch (Exception unused) {
                    TaoLog.m19e(ConfigStorage.TAG, "can not sava file : " + configKey + " value : " + j);
                }
            }
        });
    }

    public static String getStringValByLock(String str, String str2) {
        String str3;
        sReentrantReadWriteLock.readLock().lock();
        String configKey = getConfigKey(str, str2);
        String string = "";
        if (new File(getFileAbsolutePath(configKey)).exists()) {
            str3 = new String(FileAccesser.read(new File(getFileAbsolutePath(configKey))));
            try {
                TaoLog.m19e(TAG, "read " + configKey + " by file : " + str3);
            } catch (Exception unused) {
                string = str3;
                TaoLog.m19e(TAG, "can not read file : " + configKey);
                str3 = string;
            }
            sReentrantReadWriteLock.readLock().unlock();
            return str3;
        }
        SharedPreferences sharedPreference = getSharedPreference();
        if (sharedPreference == null) {
            return "";
        }
        string = sharedPreference.getString(configKey, "");
        putStringVal(str, str2, string);
        SharedPreferences.Editor editorEdit = sharedPreference.edit();
        editorEdit.remove(configKey);
        editorEdit.commit();
        TaoLog.m19e(TAG, "read " + configKey + " by sp : " + string);
        str3 = string;
        sReentrantReadWriteLock.readLock().unlock();
        return str3;
    }

    public static synchronized String getStringVal(String str, String str2) {
        String str3;
        TaoLog.m19e(TAG, "file read start ");
        String configKey = getConfigKey(str, str2);
        String string = "";
        if (new File(getFileAbsolutePath(configKey)).exists()) {
            str3 = new String(FileAccesser.read(new File(getFileAbsolutePath(configKey))));
            try {
                TaoLog.m17d(TAG, "read " + configKey + " by file : " + str3);
            } catch (Exception unused) {
                string = str3;
                TaoLog.m19e(TAG, "can not read file : " + configKey);
                str3 = string;
            }
            TaoLog.m19e(TAG, "file read end ");
            return str3;
        }
        SharedPreferences sharedPreference = getSharedPreference();
        if (sharedPreference == null) {
            return "";
        }
        string = sharedPreference.getString(configKey, "");
        putStringVal(str, str2, string);
        SharedPreferences.Editor editorEdit = sharedPreference.edit();
        editorEdit.remove(configKey);
        editorEdit.commit();
        TaoLog.m22i(TAG, "read " + configKey + " by sp : " + string);
        str3 = string;
        TaoLog.m19e(TAG, "file read end ");
        return str3;
    }

    public static long getLongVal(String str, String str2) throws Throwable {
        String configKey = getConfigKey(str, str2);
        long j = 0;
        try {
            File file = new File(getFileAbsolutePath(configKey));
            if (file.exists()) {
                byte[] bArr = FileAccesser.read(file);
                ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8);
                byteBufferAllocate.put(bArr);
                byteBufferAllocate.flip();
                j = byteBufferAllocate.getLong();
                TaoLog.m17d(TAG, "read " + configKey + " by file : " + j);
            } else {
                SharedPreferences sharedPreference = getSharedPreference();
                if (sharedPreference == null) {
                    return 0L;
                }
                j = sharedPreference.getLong(configKey, 0L);
                putLongVal(str, str2, j);
                SharedPreferences.Editor editorEdit = sharedPreference.edit();
                editorEdit.remove(configKey);
                editorEdit.commit();
                TaoLog.m22i(TAG, "read " + configKey + " by sp : " + j);
            }
        } catch (Exception unused) {
            TaoLog.m19e(TAG, "can not read file : " + configKey);
        }
        return j;
    }

    public static String getConfigKey(String str, String str2) {
        return "WindVane_" + str + str2;
    }

    public static SharedPreferences getSharedPreference() {
        Application application = GlobalConfig.context;
        if (application == null) {
            return null;
        }
        return PreferenceManager.getDefaultSharedPreferences(application);
    }
}
