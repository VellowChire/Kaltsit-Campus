package anet.channel.encode;

import android.content.Context;
import anet.channel.AwcnConfig;
import anet.channel.GlobalAppRuntimeInfo;
import anet.channel.statist.LaunchLoadZstdObject;
import anet.channel.util.ALog;
import io.noties.markwon.image.file.FileSchemeHandler;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;

/* JADX INFO: loaded from: classes.dex */
public class FileHelper {
    public static Comparator<File> comparator = new Comparator<File>() { // from class: anet.channel.encode.FileHelper.1
        @Override // java.util.Comparator
        public int compare(File file, File file2) {
            return (int) (file2.lastModified() - file.lastModified());
        }
    };
    public static File defaultConfigFilePath;
    public static File defaultFilePath;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v4, types: [anet.channel.encode.ZstdAttributes] */
    /* JADX WARN: Type inference failed for: r17v0 */
    /* JADX WARN: Type inference failed for: r17v1 */
    /* JADX WARN: Type inference failed for: r17v2 */
    /* JADX WARN: Type inference failed for: r17v4 */
    /* JADX WARN: Type inference failed for: r17v5 */
    /* JADX WARN: Type inference failed for: r17v7 */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v20 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7 */
    public static synchronized boolean removeFile(String str, String str2, boolean z) {
        File[] sortedFiles;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        ?? r17;
        boolean z6;
        boolean z7;
        HashMap<String, ZstdAttributes> map;
        ZstdAttributes zstdAttributes;
        try {
            if (defaultFilePath == null) {
                defaultFilePath = getDefaultFilePath(str2, "awcn_zstd_dict_dir/", "[zstd-d]");
            }
            sortedFiles = getSortedFiles();
            z2 = false;
        } catch (Throwable th) {
            throw th;
        }
        if (sortedFiles == null) {
            ALog.m356e("awcn.FileHelper", "[zstd-d] removeFile not files", str2, new Object[0]);
            return false;
        }
        ?? r5 = 1;
        boolean z8 = true;
        if (z) {
            if (sortedFiles.length >= 1) {
                File file = sortedFiles[sortedFiles.length - 1];
                String name = file.getName();
                Iterator<String> it = ZstdDictHelper.getUrlKeyByDictKey(name, str2).iterator();
                while (it.hasNext()) {
                    ZstdDictHelper.removeZstdAttributes(str2, it.next());
                }
                try {
                    ZstdDictHelper.removeDictLruCache(str2, name);
                    file.delete();
                } catch (Exception unused) {
                    ALog.m356e("awcn.FileHelper", "[zstd-d] removeFile force delete failed.", str2, new Object[0]);
                    z8 = false;
                }
                ALog.m356e("awcn.FileHelper", "[zstd-d] removeFile forceRemove success! forceFile=" + file.getName(), str2, new Object[0]);
                z2 = z8;
            } else {
                ALog.m356e("awcn.FileHelper", "[zstd-d] removeFile forceRemove fail! not file", str2, new Object[0]);
            }
        } else {
            int i = 0;
            boolean z9 = false;
            int i2 = 0;
            while (i < sortedFiles.length) {
                File file2 = sortedFiles[i];
                if (file2.isDirectory()) {
                    ALog.m356e("awcn.FileHelper", "[zstd-d] removeFile file isDirectory" + file2.getName(), str2, new Object[0]);
                    z6 = z9;
                } else {
                    String name2 = file2.getName();
                    List<String> urlKeyByDictKey = ZstdDictHelper.getUrlKeyByDictKey(name2, str2);
                    if (urlKeyByDictKey == null || urlKeyByDictKey.isEmpty() || (map = ZstdDictHelper.zstdAttributesMap) == null || (zstdAttributes = map.get(str)) == 0 || !zstdAttributes.isExpired(str, str2)) {
                        z3 = false;
                        z4 = z9;
                    } else {
                        ALog.m356e("awcn.FileHelper", "[zstd-d] this file -> urlKeyList=" + urlKeyByDictKey.toString(), str2, new Object[0]);
                        ZstdDictHelper.removeZstdAttributes(str2, str);
                        zstdAttributes.setFileExpired(r5);
                        Object[] objArr = new Object[4];
                        objArr[0] = "useUrlKey";
                        objArr[r5 == true ? 1 : 0] = str;
                        objArr[2] = "dictKey";
                        objArr[3] = name2;
                        ALog.m356e("awcn.FileHelper", "[zstd-d] remove delete remove useUrlKey zstdAttributes！set useUrlKey file expired!", str2, objArr);
                        if (urlKeyByDictKey.size() > r5 || !urlKeyByDictKey.get(0).equalsIgnoreCase(str)) {
                            z3 = false;
                            z4 = r5 == true ? 1 : 0;
                        } else {
                            boolean z10 = r5 == true ? 1 : 0;
                            z3 = z10 ? 1 : 0;
                            z4 = z10;
                        }
                    }
                    if (z3) {
                        try {
                            ZstdDictHelper.removeDictLruCache(str2, name2);
                            file2.delete();
                            z5 = r5 == true ? 1 : 0;
                        } catch (Exception unused2) {
                            ALog.m356e("awcn.FileHelper", "[zstd-d] removeFile delete isExpired failed.", str2, new Object[0]);
                            z5 = z4;
                        }
                        ALog.m356e("awcn.FileHelper", "[zstd-d] removeFile isExpired file=" + file2.getName(), str2, new Object[0]);
                        z6 = z5;
                    } else {
                        int i3 = i2 + 1;
                        if (i2 > AwcnConfig.getZstdFileMaxCount()) {
                            ?? r52 = r5;
                            for (String str3 : urlKeyByDictKey) {
                                ZstdDictHelper.removeZstdAttributes(str2, str);
                                ALog.m356e("awcn.FileHelper", "[zstd-d] remove delete 2 remove all zstdAttributes！", str2, "urlKey", str3, "dictKey", name2);
                                r52 = 1;
                            }
                            ?? r172 = r52;
                            try {
                                ZstdDictHelper.removeDictLruCache(str2, name2);
                                file2.delete();
                                z7 = r172 == true ? 1 : 0;
                            } catch (Exception unused3) {
                                ALog.m356e("awcn.FileHelper", "[zstd-d] removeFile over max  delete failed.", str2, new Object[0]);
                                z7 = z4;
                            }
                            ALog.m356e("awcn.FileHelper", "[zstd-d] removeFile over max file count! file=" + file2.getName(), str2, new Object[0]);
                            z6 = z7;
                            r17 = r172;
                        } else {
                            r17 = r5 == true ? 1 : 0;
                            z6 = z4;
                        }
                        i2 = i3;
                        i++;
                        r5 = r17;
                        z9 = z6;
                    }
                    throw th;
                }
                r17 = r5 == true ? 1 : 0;
                i++;
                r5 = r17;
                z9 = z6;
            }
            z2 = z9 ? 1 : 0;
        }
        if (z2) {
            updateConfigFile(str2);
        }
        return z2;
    }

    public static synchronized boolean storageFileByFileName(String str, File file, String str2, String str3) {
        try {
            if (file != null) {
                try {
                } catch (Exception e) {
                    ALog.m356e("awcn.FileHelper", "[zstd-d] storageFileByFileName fail! sourceFile=" + file.getName() + " error=" + e.toString(), str, new Object[0]);
                }
                if (file.exists() && file.length() != 0) {
                    if (defaultFilePath == null) {
                        defaultFilePath = getDefaultFilePath(str, "awcn_zstd_dict_dir/", "[zstd-d]");
                    }
                    renameToFile(str, file, new File(defaultFilePath, str2), "[zstd-d]", "awcn_zstd_dict_temporary_dir/");
                    updateConfigFile(str);
                    return false;
                }
            }
            ALog.m356e("awcn.FileHelper", "[zstd-d] storageFileByFileName sourceFile null or not exist or len=0", str, new Object[0]);
            return false;
        } catch (Throwable th) {
            throw th;
        }
    }

    public static void updateConfigFile(String str) {
        if (defaultConfigFilePath == null) {
            defaultConfigFilePath = getDefaultFilePath(str, "awcn_zstd_config_dir/", "[zstd-d]");
        }
        updateFile(ZstdDictHelper.zstdAttributesMap, new File(defaultConfigFilePath, "zstd_config"), "zstd_config", str, "awcn_zstd_dict_temporary_dir/", "[zstd-d]");
        ALog.m356e("awcn.FileHelper", "[zstd-d] updateConfigFile success!", str, new Object[0]);
    }

    public static synchronized File[] getSortedFiles() {
        File file = defaultFilePath;
        if (file == null) {
            return null;
        }
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles != null) {
            Arrays.sort(fileArrListFiles, comparator);
        }
        return fileArrListFiles;
    }

    public static synchronized File getDefaultFilePath(String str, String str2, String str3) {
        try {
            Context context = GlobalAppRuntimeInfo.getContext();
            if (context != null) {
                File file = new File(context.getFilesDir().getPath() + "/" + str2);
                if (!file.exists() && file.mkdirs()) {
                    ALog.m356e("awcn.FileHelper", str3 + " getDefaultFilePath fileDir not exist! create dir", str, new Object[0]);
                }
                return file;
            }
        } catch (Exception e) {
            ALog.m356e("awcn.FileHelper", str3 + " getDefaultFilePath fail! error=" + e.toString(), str, new Object[0]);
        }
        return null;
    }

    public static synchronized File getFile(String str, String str2, String str3, String str4) {
        try {
            try {
                File defaultFilePath2 = getDefaultFilePath(str, str2, str4);
                if (defaultFilePath2 != null && defaultFilePath2.exists()) {
                    String str5 = (defaultFilePath2.getAbsolutePath() + "/") + str3;
                    File file = new File(str5);
                    if (!file.exists()) {
                        if (file.createNewFile()) {
                            ALog.m356e("awcn.FileHelper", str4 + " getFile file not exist! create file success, filePath =" + str5, str, new Object[0]);
                        }
                    } else {
                        ALog.m356e("awcn.FileHelper", str4 + " getFile file exist! filePath =" + str5, str, new Object[0]);
                    }
                    return file;
                }
            } catch (Exception e) {
                ALog.m356e("awcn.FileHelper", str4 + "  getFile fail! error=" + e.toString(), str, new Object[0]);
            }
            return null;
        } catch (Throwable th) {
            throw th;
        }
    }

    public static FileOutputStream getFileOutputStream(String str, File file, String str2) {
        if (file == null && !file.exists() && file.length() == 0) {
            ALog.m356e("awcn.FileHelper", str2 + " getFileOutputStream file null or not exist or len = 0!", str, new Object[0]);
            return null;
        }
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            ALog.m356e("awcn.FileHelper", str2 + " getFileOutputStream success", str, new Object[0]);
            return fileOutputStream;
        } catch (Exception e) {
            ALog.m356e("awcn.FileHelper", str2 + " getFileOutputStream fail! error=" + e.toString(), str, new Object[0]);
            return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v10 */
    /* JADX WARN: Type inference failed for: r11v11 */
    /* JADX WARN: Type inference failed for: r11v12 */
    /* JADX WARN: Type inference failed for: r11v2, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r11v6 */
    /* JADX WARN: Type inference failed for: r11v7 */
    /* JADX WARN: Type inference failed for: r11v8 */
    /* JADX WARN: Type inference failed for: r11v9 */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.io.FileInputStream] */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7, types: [byte[]] */
    /* JADX WARN: Type inference failed for: r1v8 */
    public static byte[] readFileToByteArray(LaunchLoadZstdObject launchLoadZstdObject, String str, File file, String str2) throws Throwable {
        byte[] bArr;
        FileInputStream fileInputStream;
        ?? r1 = 0;
        byte[] bArr2 = null;
        FileInputStream fileInputStream2 = null;
        if (file != null && file.exists()) {
            try {
                if (file.length() != 0) {
                    try {
                        fileInputStream = new FileInputStream(file);
                    } catch (Exception e) {
                        e = e;
                        bArr = null;
                    }
                    try {
                        bArr2 = new byte[(int) file.length()];
                        fileInputStream.read(bArr2);
                        launchLoadZstdObject.ret = 1;
                        try {
                            fileInputStream.close();
                            r1 = bArr2;
                            str2 = str2;
                        } catch (Exception e2) {
                            ALog.m356e("awcn.FileHelper", ((String) str2) + " readFileToByteArray fis close fail! error=" + e2.toString(), str, new Object[0]);
                            r1 = bArr2;
                            str2 = str2;
                        }
                    } catch (Exception e3) {
                        e = e3;
                        bArr = bArr2;
                        fileInputStream2 = fileInputStream;
                        ALog.m356e("awcn.FileHelper", ((String) str2) + " readFileToByteArray fail! error=" + e.toString(), str, new Object[0]);
                        ?? r11 = str2;
                        if (fileInputStream2 != null) {
                            try {
                                fileInputStream2.close();
                                r11 = str2;
                            } catch (Exception e4) {
                                Object[] objArr = new Object[0];
                                ALog.m356e("awcn.FileHelper", ((String) str2) + " readFileToByteArray fis close fail! error=" + e4.toString(), str, objArr);
                                r11 = objArr;
                            }
                        }
                        r1 = bArr;
                        str2 = r11;
                    } catch (Throwable th) {
                        th = th;
                        r1 = fileInputStream;
                        if (r1 != 0) {
                            try {
                                r1.close();
                            } catch (Exception e5) {
                                ALog.m356e("awcn.FileHelper", str2 + " readFileToByteArray fis close fail! error=" + e5.toString(), str, new Object[0]);
                            }
                        }
                        throw th;
                    }
                    return r1;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }
        ALog.m356e("awcn.FileHelper", ((String) str2) + " readFileToByteArray file null or not exist or len = 0!", str, new Object[0]);
        return null;
    }

    public static synchronized boolean renameToFile(String str, File file, File file2, String str2, String str3) {
        if (file != null) {
            try {
                if (file2 != null) {
                    try {
                    } catch (Exception e) {
                        ALog.m356e("awcn.FileHelper", str2 + " renameToFile fail! sourceFile=" + file.getName() + " error=" + e.toString(), str, new Object[0]);
                    }
                    if (file.renameTo(file2)) {
                        return true;
                    }
                    if (str3 != null && !str3.isEmpty()) {
                        ALog.m356e("awcn.FileHelper", str2 + " renameToFile fail! sourceFile=" + file.getName() + " ,newFile=" + file2.getName(), str, new Object[0]);
                        deleteDirectory(getDefaultFilePath(str, str3, str2), str, str2);
                        return false;
                    }
                    ALog.m356e("awcn.FileHelper", str2 + " renameToFile fail! tmpPath null, sourceFile=" + file.getName() + " ,newFile=" + file2.getName(), str, new Object[0]);
                    return false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return false;
    }

    public static synchronized <T> T loadFile(String str, File file, String str2) {
        return (T) loadFile(null, str, file, str2);
    }

    public static synchronized <T> T loadFile(LaunchLoadZstdObject launchLoadZstdObject, String str, File file, String str2) {
        T t;
        FileInputStream fileInputStream;
        FileInputStream fileInputStream2 = null;
        T t2 = null;
        if (file != null) {
            if (file.exists() && file.length() != 0) {
                ALog.m356e("awcn.FileHelper", str2 + " loadFile start file=" + file.getName(), str, new Object[0]);
                try {
                    fileInputStream = new FileInputStream(file);
                } catch (Throwable th) {
                    th = th;
                    t = null;
                }
                try {
                    ObjectInputStream objectInputStream = new ObjectInputStream(fileInputStream);
                    t2 = (T) objectInputStream.readObject();
                    objectInputStream.close();
                    if (launchLoadZstdObject != null) {
                        launchLoadZstdObject.flag = 1;
                    }
                    ALog.m356e("awcn.FileHelper", str2 + " loadFile end ", str, "size", Long.valueOf(file.length()));
                    try {
                        fileInputStream.close();
                    } catch (IOException unused) {
                    }
                } catch (Throwable th2) {
                    th = th2;
                    t = t2;
                    fileInputStream2 = fileInputStream;
                    if (launchLoadZstdObject != null) {
                        try {
                            launchLoadZstdObject.flag = 0;
                        } catch (Throwable th3) {
                            if (fileInputStream2 != null) {
                                try {
                                    fileInputStream2.close();
                                } catch (IOException unused2) {
                                }
                            }
                            throw th3;
                        }
                    }
                    ALog.m356e("awcn.FileHelper", str2 + " loadFile fail. e=" + th.toString(), str, new Object[0]);
                    if (fileInputStream2 != null) {
                        try {
                            fileInputStream2.close();
                        } catch (IOException unused3) {
                        }
                    }
                    t2 = t;
                }
                return t2;
            }
        }
        ALog.m356e("awcn.FileHelper", str2 + " loadFile file not exist or file len=0.", str, new Object[0]);
        if (launchLoadZstdObject != null) {
            launchLoadZstdObject.flag = -1;
        }
        return null;
    }

    public static synchronized void updateFile(Serializable serializable, File file, String str, String str2, String str3, String str4) {
        File file2;
        if (file == null) {
            ALog.m356e("awcn.FileHelper", str4 + " updateFilee fail. Invalid parameter", str2, new Object[0]);
            return;
        }
        FileOutputStream fileOutputStream = null;
        boolean z = true;
        try {
            try {
                file2 = getFile(str2, str3, UUID.randomUUID().toString().replace("-", "") + "." + str, str4);
            } catch (Exception e) {
                e = e;
                file2 = null;
            }
            if (file2 != null) {
                try {
                } catch (Exception e2) {
                    e = e2;
                    ALog.m356e("awcn.FileHelper", str4 + " updateFile fail. e=" + e.toString(), str2, FileSchemeHandler.SCHEME, file.getName());
                    if (0 != 0) {
                        try {
                            fileOutputStream.close();
                        } catch (IOException unused) {
                        }
                    }
                    z = false;
                }
                if (file2.exists()) {
                    file2.createNewFile();
                    file2.setReadable(true);
                    FileOutputStream fileOutputStream2 = getFileOutputStream(str2, file2, str4);
                    ObjectOutputStream objectOutputStream = new ObjectOutputStream(new BufferedOutputStream(fileOutputStream2));
                    objectOutputStream.writeObject(serializable);
                    objectOutputStream.flush();
                    objectOutputStream.close();
                    if (fileOutputStream2 != null) {
                        try {
                            fileOutputStream2.close();
                        } catch (IOException unused2) {
                        }
                    }
                    boolean zRenameToFile = z ? renameToFile(str2, file2, file, str4, str3) : false;
                    if (!z || !zRenameToFile) {
                        try {
                            file2.delete();
                        } catch (Exception unused3) {
                            ALog.m356e("awcn.FileHelper", str4 + " updateFile delete failed.", str2, new Object[0]);
                        }
                    }
                    return;
                }
            }
            ALog.m356e("awcn.FileHelper", str4 + " updateFile  file create fail.", str2, new Object[0]);
        } catch (Throwable th) {
            if (0 != 0) {
                try {
                    fileOutputStream.close();
                } catch (IOException unused4) {
                }
            }
            throw th;
        }
    }

    public static void deleteDirectory(File file, String str, String str2) {
        if (file == null || !file.exists()) {
            ALog.m356e("awcn.FileHelper", str2 + " deleteDirectory dir null or not exist.", str, new Object[0]);
            return;
        }
        try {
            File[] fileArrListFiles = file.listFiles();
            if (fileArrListFiles == null) {
                ALog.m356e("awcn.FileHelper", str2 + " deleteDirectory file null", str, new Object[0]);
                return;
            }
            for (File file2 : fileArrListFiles) {
                if (file2.isDirectory()) {
                    deleteDirectory(file2, str, str2);
                } else {
                    file2.delete();
                }
            }
            file.delete();
            ALog.m356e("awcn.FileHelper", str2 + " deleteDirectory success dir=" + file.getName(), str, new Object[0]);
        } catch (Exception e) {
            ALog.m356e("awcn.FileHelper", str2 + " deleteDirectory fail e=" + e.toString(), str, new Object[0]);
        }
    }
}
