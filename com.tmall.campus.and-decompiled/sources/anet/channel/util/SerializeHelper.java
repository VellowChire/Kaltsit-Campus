package anet.channel.util;

import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import anet.channel.GlobalAppRuntimeInfo;
import anet.channel.appmonitor.AppMonitor;
import anet.channel.statist.StrategyStatObject;
import com.anythink.core.common.p115b.C4541e;
import io.noties.markwon.image.file.FileSchemeHandler;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.UUID;

/* JADX INFO: loaded from: classes.dex */
public class SerializeHelper {
    public static File cacheDir;

    public static File getCacheFiles(String str) {
        Context context;
        if (cacheDir == null && (context = GlobalAppRuntimeInfo.getContext()) != null) {
            cacheDir = context.getCacheDir();
        }
        return new File(cacheDir, str);
    }

    /* JADX WARN: Removed duplicated region for block: B:76:0x00fb A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static synchronized void persist(Serializable serializable, File file, StrategyStatObject strategyStatObject) {
        File cacheFiles;
        FileOutputStream fileOutputStream;
        int i;
        boolean zRenameTo;
        FileOutputStream fileOutputStream2 = null;
        if (serializable == null || file == null) {
            ALog.m356e("awcn.SerializeHelper", "persist fail. Invalid parameter", null, new Object[0]);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            try {
                cacheFiles = getCacheFiles(UUID.randomUUID().toString().replace("-", ""));
                try {
                    cacheFiles.createNewFile();
                    cacheFiles.setReadable(true);
                    fileOutputStream = new FileOutputStream(cacheFiles);
                } catch (Exception e) {
                    e = e;
                    fileOutputStream = null;
                }
            } catch (Throwable th) {
                th = th;
                if (fileOutputStream2 != null) {
                    try {
                        fileOutputStream2.close();
                    } catch (IOException unused) {
                    }
                }
                throw th;
            }
        } catch (Exception e2) {
            e = e2;
            cacheFiles = null;
            fileOutputStream = null;
        }
        try {
            try {
                ObjectOutputStream objectOutputStream = new ObjectOutputStream(new BufferedOutputStream(fileOutputStream));
                objectOutputStream.writeObject(serializable);
                objectOutputStream.flush();
                objectOutputStream.close();
                try {
                    fileOutputStream.close();
                } catch (IOException unused2) {
                }
                i = 1;
            } catch (Exception e3) {
                e = e3;
                ALog.m355e("awcn.SerializeHelper", "persist fail. ", null, e, FileSchemeHandler.SCHEME, file.getName());
                if (strategyStatObject != null) {
                    strategyStatObject.appendErrorTrace("SerializeHelper.persist()", e);
                }
                if (fileOutputStream != null) {
                    try {
                        fileOutputStream.close();
                    } catch (IOException unused3) {
                    }
                }
                i = 0;
            }
            long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
            if (strategyStatObject != null) {
                strategyStatObject.writeTempFilePath = String.valueOf(cacheFiles);
                strategyStatObject.writeStrategyFilePath = String.valueOf(file);
                strategyStatObject.isTempWriteSucceed = i;
                strategyStatObject.writeCostTime = jCurrentTimeMillis2;
            }
            if (i != 0) {
                zRenameTo = cacheFiles.renameTo(file);
                if (zRenameTo) {
                    ALog.m357i("awcn.SerializeHelper", "persist end.", null, FileSchemeHandler.SCHEME, file.getAbsoluteFile(), "size", Long.valueOf(file.length()), "cost", Long.valueOf(jCurrentTimeMillis2));
                } else {
                    ALog.m356e("awcn.SerializeHelper", "rename failed.", null, new Object[0]);
                }
                if (strategyStatObject != null) {
                    strategyStatObject.isRenameSucceed = zRenameTo ? 1 : 0;
                    strategyStatObject.isSucceed = zRenameTo ? 1 : 0;
                    AppMonitor.getInstance().commitStat(strategyStatObject);
                }
            } else {
                zRenameTo = false;
            }
            if (i == 0 || !zRenameTo) {
                try {
                    cacheFiles.delete();
                } catch (Exception unused4) {
                    ALog.m356e("awcn.SerializeHelper", "delete failed.", null, new Object[0]);
                }
            }
        } catch (Throwable th2) {
            th = th2;
            fileOutputStream2 = fileOutputStream;
            if (fileOutputStream2 != null) {
            }
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0072 A[Catch: all -> 0x0078, TRY_LEAVE, TryCatch #3 {all -> 0x0078, blocks: (B:24:0x0056, B:26:0x0072), top: B:71:0x0056, outer: #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0088 A[Catch: all -> 0x0049, TryCatch #4 {, blocks: (B:8:0x0010, B:13:0x0045, B:33:0x0081, B:35:0x0088, B:37:0x009a, B:39:0x00a0, B:42:0x00dd, B:51:0x00f4, B:40:0x00d1, B:31:0x007d, B:55:0x0108, B:56:0x010b, B:57:0x010c, B:47:0x00ee, B:24:0x0056, B:26:0x0072), top: B:73:0x000a, inners: #1, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x009a A[Catch: all -> 0x0049, TryCatch #4 {, blocks: (B:8:0x0010, B:13:0x0045, B:33:0x0081, B:35:0x0088, B:37:0x009a, B:39:0x00a0, B:42:0x00dd, B:51:0x00f4, B:40:0x00d1, B:31:0x007d, B:55:0x0108, B:56:0x010b, B:57:0x010c, B:47:0x00ee, B:24:0x0056, B:26:0x0072), top: B:73:0x000a, inners: #1, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x007d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static synchronized void persist(Parcelable parcelable, File file, StrategyStatObject strategyStatObject) {
        File cacheFiles;
        FileOutputStream fileOutputStream;
        int i;
        boolean zRenameTo;
        if (parcelable == null || file == null) {
            ALog.m356e("awcn.SerializeHelper", "[new][amdc_file] persist fail. Invalid parameter", null, new Object[0]);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            cacheFiles = getCacheFiles(UUID.randomUUID().toString().replace("-", ""));
            try {
                cacheFiles.createNewFile();
                cacheFiles.setReadable(true);
                fileOutputStream = new FileOutputStream(cacheFiles);
            } catch (Throwable th) {
                th = th;
                fileOutputStream = null;
                try {
                    ALog.m356e("awcn.SerializeHelper", "[new][amdc_file] persist fail. ", null, FileSchemeHandler.SCHEME, file.getName(), C4541e.f11120a, th);
                    if (strategyStatObject != null) {
                        strategyStatObject.appendErrorTrace("SerializeHelper.persist(Parcelable)", th);
                    }
                    if (fileOutputStream != null) {
                        try {
                            fileOutputStream.close();
                        } catch (IOException unused) {
                        }
                    }
                    i = 0;
                    long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                    if (strategyStatObject != null) {
                    }
                    if (i == 0) {
                    }
                    if (i != 0) {
                    }
                    try {
                        cacheFiles.delete();
                    } catch (Throwable th2) {
                        ALog.m356e("awcn.SerializeHelper", "[new][amdc_file] delete failed.", null, C4541e.f11120a, th2);
                    }
                } catch (Throwable th3) {
                    if (fileOutputStream != null) {
                        try {
                            fileOutputStream.close();
                        } catch (IOException unused2) {
                        }
                    }
                    throw th3;
                }
            }
        } catch (Throwable th4) {
            th = th4;
            cacheFiles = null;
        }
        try {
            Parcel parcelObtain = Parcel.obtain();
            parcelable.writeToParcel(parcelObtain, 0);
            fileOutputStream.write(parcelObtain.marshall());
            try {
                fileOutputStream.close();
            } catch (IOException unused3) {
            }
            i = 1;
        } catch (Throwable th5) {
            th = th5;
            ALog.m356e("awcn.SerializeHelper", "[new][amdc_file] persist fail. ", null, FileSchemeHandler.SCHEME, file.getName(), C4541e.f11120a, th);
            if (strategyStatObject != null) {
            }
            if (fileOutputStream != null) {
            }
            i = 0;
        }
        long jCurrentTimeMillis22 = System.currentTimeMillis() - jCurrentTimeMillis;
        if (strategyStatObject != null) {
            strategyStatObject.writeTempFilePath = String.valueOf(cacheFiles);
            strategyStatObject.writeStrategyFilePath = String.valueOf(file);
            strategyStatObject.isTempWriteSucceed = i;
            strategyStatObject.writeCostTime = jCurrentTimeMillis22;
        }
        if (i == 0) {
            zRenameTo = cacheFiles.renameTo(file);
            if (zRenameTo) {
                ALog.m357i("awcn.SerializeHelper", "[new][amdc_file] persist end.", null, FileSchemeHandler.SCHEME, file.getAbsoluteFile(), "size", Long.valueOf(file.length()), "cost", Long.valueOf(jCurrentTimeMillis22));
            } else {
                ALog.m356e("awcn.SerializeHelper", "[new][amdc_file] rename failed.", null, new Object[0]);
            }
            if (strategyStatObject != null) {
                strategyStatObject.isRenameSucceed = zRenameTo ? 1 : 0;
                strategyStatObject.isSucceed = zRenameTo ? 1 : 0;
                AppMonitor.getInstance().commitStat(strategyStatObject);
            }
        } else {
            zRenameTo = false;
        }
        if (i != 0 || !zRenameTo) {
            cacheFiles.delete();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x001a A[Catch: all -> 0x0034, TryCatch #1 {all -> 0x0034, blocks: (B:10:0x0012, B:12:0x001a, B:14:0x0020, B:21:0x003c, B:22:0x003e), top: B:54:0x0012 }] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x003a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static synchronized <T> T restore(File file, StrategyStatObject strategyStatObject) {
        FileInputStream fileInputStream;
        T t;
        if (strategyStatObject != null) {
            strategyStatObject.readStrategyFilePath = String.valueOf(file);
            try {
            } catch (Throwable th) {
                th = th;
                fileInputStream = null;
                t = null;
            }
            if (file.exists()) {
                if (ALog.isPrintLog(3)) {
                    ALog.m359w("awcn.SerializeHelper", "file not exist.", null, FileSchemeHandler.SCHEME, file.getName());
                }
                return null;
            }
            if (strategyStatObject != null) {
                strategyStatObject.isFileExists = 1;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            fileInputStream = new FileInputStream(file);
            try {
                ObjectInputStream objectInputStream = new ObjectInputStream(new BufferedInputStream(fileInputStream));
                t = (T) objectInputStream.readObject();
                try {
                    objectInputStream.close();
                    long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                    if (strategyStatObject != null) {
                        strategyStatObject.isReadObjectSucceed = 1;
                        strategyStatObject.readCostTime = jCurrentTimeMillis2;
                        strategyStatObject.isSucceed = 1;
                    }
                    ALog.m356e("awcn.SerializeHelper", "[amdc_file]restore end.", null, FileSchemeHandler.SCHEME, file.getAbsoluteFile(), "size", Long.valueOf(file.length()), "cost", Long.valueOf(jCurrentTimeMillis2));
                } catch (Throwable th2) {
                    th = th2;
                    try {
                        if (ALog.isPrintLog(3)) {
                            ALog.m358w("awcn.SerializeHelper", "restore file fail.", null, th, new Object[0]);
                        }
                        if (strategyStatObject != null) {
                            strategyStatObject.appendErrorTrace("SerializeHelper.restore()", th);
                        }
                        if (fileInputStream != null) {
                        }
                        return t;
                    } catch (Throwable th3) {
                        if (fileInputStream != null) {
                            try {
                                fileInputStream.close();
                            } catch (IOException unused) {
                            }
                        }
                        throw th3;
                    }
                }
            } catch (Throwable th4) {
                th = th4;
                t = null;
            }
            try {
                fileInputStream.close();
            } catch (IOException unused2) {
            }
            return t;
        }
        if (file.exists()) {
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(6:49|(4:97|50|(1:52)|57)|92|58|74|75) */
    /* JADX WARN: Not initialized variable reg: 9, insn: 0x0130: IF  (r9 I:??[int, boolean, OBJECT, ARRAY, byte, short, char]) == (0 ??[int, boolean, OBJECT, ARRAY, byte, short, char])  -> B:78:0x0135, block:B:76:0x0130 */
    /* JADX WARN: Removed duplicated region for block: B:12:0x001a A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x001c  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0111 A[Catch: all -> 0x010a, TryCatch #7 {all -> 0x010a, blocks: (B:60:0x00f2, B:62:0x0104, B:68:0x0111, B:69:0x0114, B:71:0x0126), top: B:89:0x0014, outer: #11 }] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0126 A[Catch: all -> 0x010a, TRY_LEAVE, TryCatch #7 {all -> 0x010a, blocks: (B:60:0x00f2, B:62:0x0104, B:68:0x0111, B:69:0x0114, B:71:0x0126), top: B:89:0x0014, outer: #11 }] */
    /* JADX WARN: Removed duplicated region for block: B:92:0x00ee A[EXC_TOP_SPLITTER, PHI: r3 r9
  0x00ee: PHI (r3v5 android.os.Parcel) = (r3v2 android.os.Parcel), (r3v3 android.os.Parcel), (r3v9 android.os.Parcel) binds: [B:66:0x010e, B:72:0x012b, B:57:0x00bd] A[DONT_GENERATE, DONT_INLINE]
  0x00ee: PHI (r9v5 java.io.FileInputStream) = (r9v3 java.io.FileInputStream), (r9v4 java.io.FileInputStream), (r9v6 java.io.FileInputStream) binds: [B:66:0x010e, B:72:0x012b, B:57:0x00bd] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static synchronized Parcel restoreParcelable(File file, StrategyStatObject strategyStatObject) {
        Parcel parcelObtain;
        FileInputStream fileInputStream;
        FileInputStream fileInputStream2;
        long length;
        if (strategyStatObject == null) {
            if (file.exists()) {
            }
            if (parcelObtain != null) {
            }
            ALog.m356e("awcn.SerializeHelper", "[new][amdc_file] restore file io fail!.", null, "error", e);
            if (strategyStatObject != null) {
            }
            if (fileInputStream != null) {
            }
            return parcelObtain;
        }
        strategyStatObject.readStrategyFilePath = String.valueOf(file);
        try {
            try {
            } finally {
                if (fileInputStream2 != null) {
                    try {
                        fileInputStream2.close();
                    } catch (IOException unused) {
                    }
                }
            }
        } catch (IOException e) {
            e = e;
            parcelObtain = null;
            fileInputStream = null;
        } catch (Throwable th) {
            th = th;
            parcelObtain = null;
            fileInputStream = null;
        }
        if (file.exists()) {
            return null;
        }
        if (strategyStatObject != null) {
            strategyStatObject.isFileExists = 1;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        fileInputStream = new FileInputStream(file);
        try {
            length = file.length();
        } catch (IOException e2) {
            e = e2;
            parcelObtain = null;
        } catch (Throwable th2) {
            th = th2;
            parcelObtain = null;
        }
        if (length > 2147483647L) {
            if (strategyStatObject != null) {
                StringBuilder sb = new StringBuilder();
                sb.append("file len too large");
                strategyStatObject.errorTrace = sb;
            }
            ALog.m356e("awcn.SerializeHelper", "[new][amdc_file][restore] file len too large.", null, new Object[0]);
            try {
                fileInputStream.close();
            } catch (IOException unused2) {
            }
            return null;
        }
        int i = (int) length;
        byte[] bArr = new byte[i];
        int i2 = 0;
        while (i2 < i) {
            int i3 = fileInputStream.read(bArr, i2, i - i2);
            if (i3 == -1) {
                throw new IOException("Unexpected end of file");
            }
            i2 += i3;
        }
        if (i2 != length) {
            if (strategyStatObject != null) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append("read file error");
                strategyStatObject.errorTrace = sb2;
            }
            ALog.m356e("awcn.SerializeHelper", "[new][amdc_file][restore] read file error.", null, new Object[0]);
            try {
                fileInputStream.close();
            } catch (IOException unused3) {
            }
            return null;
        }
        parcelObtain = Parcel.obtain();
        try {
            parcelObtain.unmarshall(bArr, 0, i);
            parcelObtain.setDataPosition(0);
            long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
            if (strategyStatObject != null) {
                strategyStatObject.isReadObjectSucceed = 1;
                strategyStatObject.readCostTime = jCurrentTimeMillis2;
                strategyStatObject.isSucceed = 1;
            }
            ALog.m356e("awcn.SerializeHelper", "[new][amdc_file]restore end.", null, FileSchemeHandler.SCHEME, file.getAbsoluteFile(), "size", Long.valueOf(file.length()), "cost", Long.valueOf(jCurrentTimeMillis2));
        } catch (IOException e3) {
            e = e3;
            if (parcelObtain != null) {
            }
            ALog.m356e("awcn.SerializeHelper", "[new][amdc_file] restore file io fail!.", null, "error", e);
            if (strategyStatObject != null) {
            }
            if (fileInputStream != null) {
            }
            return parcelObtain;
        } catch (Throwable th3) {
            th = th3;
            ALog.m356e("awcn.SerializeHelper", "[new][amdc_file] restore file fail.", null, "error", th);
            if (strategyStatObject != null) {
                strategyStatObject.appendErrorTrace("SerializeHelper.restore(Parcelable)", th);
            }
            if (fileInputStream != null) {
            }
            return parcelObtain;
        }
        fileInputStream.close();
        return parcelObtain;
        if (parcelObtain != null) {
            parcelObtain.recycle();
        }
        ALog.m356e("awcn.SerializeHelper", "[new][amdc_file] restore file io fail!.", null, "error", e);
        if (strategyStatObject != null) {
            strategyStatObject.appendErrorTrace("SerializeHelper.restore(Parcelable)", e);
        }
        if (fileInputStream != null) {
            fileInputStream.close();
        }
        return parcelObtain;
    }
}
