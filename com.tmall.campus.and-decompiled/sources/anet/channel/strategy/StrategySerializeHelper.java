package anet.channel.strategy;

import android.content.Context;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import anet.channel.AwcnConfig;
import anet.channel.GlobalAppRuntimeInfo;
import anet.channel.entity.ENV;
import anet.channel.statist.StrategyStatObject;
import anet.channel.util.ALog;
import anet.channel.util.SerializeHelper;
import com.baidu.mobads.sdk.internal.C5735bn;
import io.noties.markwon.image.file.FileSchemeHandler;
import java.io.File;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Comparator;
import p007cj.mobile.p015wm.permission.androidsupport.FileProvider;

/* JADX INFO: loaded from: classes.dex */
public class StrategySerializeHelper {
    public static Comparator<File> comparator = new Comparator<File>() { // from class: anet.channel.strategy.StrategySerializeHelper.1
        @Override // java.util.Comparator
        public int compare(File file, File file2) {
            if (AwcnConfig.isStrategyCompareEnable()) {
                return Long.valueOf(file2.lastModified()).compareTo(Long.valueOf(file.lastModified()));
            }
            return (int) (file2.lastModified() - file.lastModified());
        }
    };
    public static File strategyFolder = null;
    public static File strategyPreFolder = null;
    public static volatile boolean toDelete = false;

    public static void initialize(Context context) {
        if (context != null) {
            try {
                boolean zIsAmdcParcelableEnable = AwcnConfig.isAmdcParcelableEnable();
                File file = new File(context.getFilesDir(), zIsAmdcParcelableEnable ? "new_awcn_strategy" : "awcn_strategy");
                strategyFolder = file;
                if (!checkFolderExistOrCreate(file)) {
                    ALog.m356e("awcn.StrategySerializeHelper", "create directory failed!!!", null, "dir", strategyFolder.getAbsolutePath());
                }
                if (zIsAmdcParcelableEnable) {
                    File file2 = new File(strategyFolder, "version_" + Build.VERSION.SDK_INT);
                    strategyFolder = file2;
                    if (!checkFolderExistOrCreate(file2)) {
                        ALog.m356e("awcn.StrategySerializeHelper", "create directory failed!!!", null, "dir", strategyFolder.getAbsolutePath());
                    }
                }
                if (!GlobalAppRuntimeInfo.isTargetProcess() || GlobalAppRuntimeInfo.isChannelProcess(context)) {
                    String currentProcess = GlobalAppRuntimeInfo.getCurrentProcess();
                    File file3 = new File(strategyFolder, currentProcess.substring(currentProcess.indexOf(58) + 1));
                    strategyFolder = file3;
                    if (!checkFolderExistOrCreate(file3)) {
                        ALog.m356e("awcn.StrategySerializeHelper", "create directory failed!!!", null, "dir", strategyFolder.getAbsolutePath());
                    }
                }
                ALog.m357i("awcn.StrategySerializeHelper", "StrateyFolder", null, FileProvider.ATTR_PATH, strategyFolder.getAbsolutePath());
                if (toDelete) {
                    clearStrategyFolder();
                    toDelete = false;
                } else {
                    ALog.m357i("awcn.StrategySerializeHelper", "StrateyFolder removeInvalidFile", null, FileProvider.ATTR_PATH, strategyFolder.getAbsolutePath());
                    removeInvalidFile();
                }
            } catch (Throwable th) {
                ALog.m355e("awcn.StrategySerializeHelper", "StrategySerializeHelper initialize failed!!!", null, th, new Object[0]);
                return;
            }
        }
        initializePre(context);
    }

    public static void initializePre(Context context) {
        if (context != null) {
            try {
                boolean zIsAmdcParcelableEnable = AwcnConfig.isAmdcParcelableEnable();
                File file = new File(context.getFilesDir(), AwcnConfig.isAmdcParcelableEnable() ? "new_awcn_pre_strategy" : "awcn_pre_strategy");
                strategyPreFolder = file;
                if (!checkFolderExistOrCreate(file)) {
                    ALog.m356e("awcn.StrategySerializeHelper", "create directory failed!!!", null, "dir", strategyPreFolder.getAbsolutePath());
                }
                if (zIsAmdcParcelableEnable) {
                    File file2 = new File(strategyPreFolder, "version_" + Build.VERSION.SDK_INT);
                    strategyPreFolder = file2;
                    if (!checkFolderExistOrCreate(file2)) {
                        ALog.m356e("awcn.StrategySerializeHelper", "create directory failed!!!", null, "dir", strategyPreFolder.getAbsolutePath());
                    }
                }
                if (!GlobalAppRuntimeInfo.isTargetProcess()) {
                    String currentProcess = GlobalAppRuntimeInfo.getCurrentProcess();
                    File file3 = new File(strategyPreFolder, currentProcess.substring(currentProcess.indexOf(58) + 1));
                    strategyPreFolder = file3;
                    if (!checkFolderExistOrCreate(file3)) {
                        ALog.m356e("awcn.StrategySerializeHelper", "create directory failed!!!", null, "dir", strategyPreFolder.getAbsolutePath());
                    }
                }
                ALog.m356e("awcn.StrategySerializeHelper", "strategyPreFolder", null, FileProvider.ATTR_PATH, strategyPreFolder.getAbsolutePath());
                if (toDelete) {
                    clearPreStrategyFolder();
                    toDelete = false;
                } else {
                    ALog.m356e("awcn.StrategySerializeHelper", "strategyPreFolder removeInvalidFile", null, FileProvider.ATTR_PATH, strategyPreFolder.getAbsolutePath());
                    removeInvalidFile();
                }
            } catch (Throwable th) {
                ALog.m355e("awcn.StrategySerializeHelper", "StrategySerializeHelper initialize failed!!!", null, th, new Object[0]);
            }
        }
    }

    public static boolean checkFolderExistOrCreate(File file) {
        if (file == null || file.exists()) {
            return true;
        }
        return file.mkdir();
    }

    public static File getStrategyFile(String str) {
        if (GlobalAppRuntimeInfo.getEnv() == ENV.PREPARE) {
            ALog.m356e("awcn.StrategySerializeHelper", "get pre StrategyFile", null, new Object[0]);
            return getPreStrategyFile(str);
        }
        ALog.m356e("awcn.StrategySerializeHelper", "get online StrategyFile", null, new Object[0]);
        checkFolderExistOrCreate(strategyFolder);
        return new File(strategyFolder, str);
    }

    public static File getPreStrategyFile(String str) {
        checkFolderExistOrCreate(strategyPreFolder);
        return new File(strategyPreFolder, str);
    }

    public static synchronized void clearStrategyFolder() {
        if (AwcnConfig.isCancelHardExpiryEnable()) {
            ALog.m356e("awcn.StrategySerializeHelper", "[cancel hard expiry] not need clear strategy!", null, new Object[0]);
            return;
        }
        ALog.m357i("awcn.StrategySerializeHelper", "clear start.", null, new Object[0]);
        File file = strategyFolder;
        if (file == null) {
            ALog.m359w("awcn.StrategySerializeHelper", "folder path not initialized, wait to clear", null, new Object[0]);
            toDelete = true;
            return;
        }
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles == null) {
            return;
        }
        for (File file2 : fileArrListFiles) {
            if (file2.isFile()) {
                file2.delete();
                ALog.m357i("awcn.StrategySerializeHelper", "clearStrategyFolder", null, FileSchemeHandler.SCHEME, file2.getName());
            }
        }
        ALog.m357i("awcn.StrategySerializeHelper", "clear end.", null, new Object[0]);
    }

    public static synchronized void clearOtherVersionStrategy() {
        try {
            if (!AwcnConfig.isAmdcParcelableEnable()) {
                return;
            }
            ALog.m356e("awcn.StrategySerializeHelper", "clearOtherVersionStrategyFolder start.", null, new Object[0]);
            File file = new File(GlobalAppRuntimeInfo.getContext().getFilesDir(), "new_awcn_strategy");
            if (!file.exists()) {
                return;
            }
            File[] fileArrListFiles = file.listFiles();
            if (fileArrListFiles == null) {
                return;
            }
            for (File file2 : fileArrListFiles) {
                String str = "version_" + Build.VERSION.SDK_INT;
                if (file2.isDirectory() && !file2.getName().contains(str)) {
                    deleteDirectory(file2);
                }
            }
            ALog.m356e("awcn.StrategySerializeHelper", "clearOtherVersionStrategyFolder：clearOldVersionFile start.", null, new Object[0]);
            exeClearOldVersionStrategy(new File(GlobalAppRuntimeInfo.getContext().getFilesDir(), "awcn_strategy"));
            ALog.m356e("awcn.StrategySerializeHelper", "clearOtherVersionStrategyFolder：preClearOldVersionFile start.", null, new Object[0]);
            exeClearOldVersionStrategy(new File(GlobalAppRuntimeInfo.getContext().getFilesDir(), "awcn_pre_strategy"));
            ALog.m356e("awcn.StrategySerializeHelper", "clearOtherVersionStrategyFolder end.", null, new Object[0]);
        } catch (Throwable th) {
            ALog.m356e("awcn.StrategySerializeHelper", "clearOtherVersionStrategy fail", null, "t", th);
        }
    }

    public static synchronized void exeClearOldVersionStrategy(File file) {
        if (file != null) {
            try {
                if (file.exists()) {
                    File[] fileArrListFiles = file.listFiles();
                    if (fileArrListFiles == null) {
                        return;
                    }
                    for (File file2 : fileArrListFiles) {
                        if (!file2.isDirectory()) {
                            if (System.currentTimeMillis() - file2.lastModified() > (AwcnConfig.isAmdcStrategyOptEnable() ? AwcnConfig.getLongAmdcThreshold() : C5735bn.f21294e)) {
                                ALog.m356e("awcn.StrategySerializeHelper", "exeClearOldVersionStrategy removeInvalidFile: ", null, FileSchemeHandler.SCHEME, file2.getName(), "isAmdcStrategyOptEnable", Boolean.valueOf(AwcnConfig.isAmdcStrategyOptEnable()));
                                file2.delete();
                            }
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static boolean deleteDirectory(File file) {
        if (file == null || !file.exists()) {
            return true;
        }
        if (file.isFile()) {
            return file.delete();
        }
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles != null) {
            for (File file2 : fileArrListFiles) {
                boolean zDeleteDirectory = deleteDirectory(file2);
                ALog.m356e("awcn.StrategySerializeHelper", "clearOtherVersionStrategyFolder deleteDirectory. success=" + zDeleteDirectory, null, "filePath", file2.getAbsolutePath());
                if (!zDeleteDirectory) {
                    return false;
                }
            }
        }
        return file.delete();
    }

    public static synchronized void clearPreStrategyFolder() {
        ALog.m357i("awcn.StrategySerializeHelper", "clear pre start.", null, new Object[0]);
        File file = strategyPreFolder;
        if (file == null) {
            ALog.m359w("awcn.StrategySerializeHelper", "folder pre path not initialized, wait to clear", null, new Object[0]);
            toDelete = true;
            return;
        }
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles == null) {
            return;
        }
        for (File file2 : fileArrListFiles) {
            if (file2.isFile()) {
                file2.delete();
                ALog.m357i("awcn.StrategySerializeHelper", "clearStrategyFolder", null, FileSchemeHandler.SCHEME, file2.getName());
            }
        }
        ALog.m357i("awcn.StrategySerializeHelper", "clear pre end.", null, new Object[0]);
    }

    public static synchronized File[] getSortedFiles() {
        if (GlobalAppRuntimeInfo.getEnv() == ENV.PREPARE) {
            return getPreSortedFiles();
        }
        File file = strategyFolder;
        if (file == null) {
            return null;
        }
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles != null) {
            Arrays.sort(fileArrListFiles, comparator);
        }
        return fileArrListFiles;
    }

    public static synchronized File[] getPreSortedFiles() {
        File file = strategyPreFolder;
        if (file == null) {
            return null;
        }
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles != null) {
            Arrays.sort(fileArrListFiles, comparator);
        }
        return fileArrListFiles;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x007f A[Catch: all -> 0x0031, TryCatch #0 {all -> 0x0031, blocks: (B:4:0x0003, B:9:0x000e, B:11:0x0011, B:14:0x001b, B:16:0x0026, B:18:0x002c, B:22:0x0037, B:24:0x0045, B:25:0x007f, B:27:0x008b, B:29:0x0094), top: B:36:0x0003 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static synchronized void removeInvalidFile() {
        try {
            File[] sortedFiles = getSortedFiles();
            if (sortedFiles == null) {
                return;
            }
            int i = 0;
            for (File file : sortedFiles) {
                if (!file.isDirectory()) {
                    if (!AwcnConfig.isCancelHardExpiryEnable()) {
                        if (System.currentTimeMillis() - file.lastModified() > (AwcnConfig.isAmdcStrategyOptEnable() ? AwcnConfig.getLongAmdcThreshold() : C5735bn.f21294e)) {
                            ALog.m356e("awcn.StrategySerializeHelper", "removeInvalidFile 1: ", null, FileSchemeHandler.SCHEME, file.getName(), "evnMode", Integer.valueOf(GlobalAppRuntimeInfo.getEnv().getEnvMode()), "isAmdcStrategyOptEnable", Boolean.valueOf(AwcnConfig.isAmdcStrategyOptEnable()));
                            file.delete();
                        }
                    } else if (file.getName().startsWith("WIFI")) {
                        int i2 = i + 1;
                        if (i > 10) {
                            ALog.m356e("awcn.StrategySerializeHelper", "removeInvalidFile 2: ", null, FileSchemeHandler.SCHEME, file.getName(), "evnMode", Integer.valueOf(GlobalAppRuntimeInfo.getEnv().getEnvMode()));
                            file.delete();
                        }
                        i = i2;
                    }
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public static synchronized void persist(Serializable serializable, String str, StrategyStatObject strategyStatObject) {
        SerializeHelper.persist(serializable, getStrategyFile(str), strategyStatObject);
    }

    public static synchronized <T> T restore(String str, StrategyStatObject strategyStatObject) {
        return (T) SerializeHelper.restore(getStrategyFile(str), strategyStatObject);
    }

    public static synchronized void persistParcelable(Parcelable parcelable, String str, StrategyStatObject strategyStatObject) {
        SerializeHelper.persist(parcelable, getStrategyFile(str), strategyStatObject);
    }

    public static synchronized Parcel restoreParcelable(String str, StrategyStatObject strategyStatObject) {
        return SerializeHelper.restoreParcelable(getStrategyFile(str), strategyStatObject);
    }
}
