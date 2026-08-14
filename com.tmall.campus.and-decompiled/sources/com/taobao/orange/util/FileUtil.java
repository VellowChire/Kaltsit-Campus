package com.taobao.orange.util;

import com.taobao.orange.GlobalOrange;
import com.taobao.orange.model.CheckDO;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.PrintStream;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.jvm.internal.LongCompanionObject;

/* JADX INFO: loaded from: classes6.dex */
public class FileUtil {
    public static File targetDir = getTargetDir();
    public static AtomicInteger persistCount = new AtomicInteger(0);
    public static AtomicInteger restoreCount = new AtomicInteger(0);
    public static AtomicLong persistTime = new AtomicLong(0);
    public static AtomicLong restoreTime = new AtomicLong(0);
    public static AtomicLong ioTime = new AtomicLong(0);

    public static void persistObject(Object obj, String str) {
        ObjectOutputStream objectOutputStream;
        File fileCreateTempFile;
        FileOutputStream fileOutputStream;
        FileOutputStream fileOutputStream2;
        if (GlobalOrange.processIsolated) {
            persistObjectLocked(obj, str);
            return;
        }
        if (OLog.isPrintLog(1)) {
            OLog.m78560d("FileUtil", "persistObject", "filename", str);
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        FileOutputStream fileOutputStream3 = null;
        try {
            fileCreateTempFile = File.createTempFile(str, ".tmp", targetDir);
            try {
                fileOutputStream = new FileOutputStream(fileCreateTempFile);
                try {
                    objectOutputStream = new ObjectOutputStream(new BufferedOutputStream(fileOutputStream));
                    try {
                        objectOutputStream.writeObject(obj);
                        objectOutputStream.flush();
                        try {
                        } catch (Throwable th) {
                            th = th;
                            fileOutputStream3 = fileOutputStream;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        fileOutputStream2 = fileOutputStream;
                        fileOutputStream3 = fileOutputStream2;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    fileOutputStream2 = fileOutputStream;
                    objectOutputStream = null;
                }
            } catch (Throwable th4) {
                th = th4;
                objectOutputStream = null;
            }
        } catch (Throwable th5) {
            th = th5;
            objectOutputStream = null;
            fileCreateTempFile = null;
        }
        try {
            if (!fileCreateTempFile.renameTo(new File(targetDir, str))) {
                OLog.m78566w("FileUtil", "persistObject rename fail", str);
                OrangeUtils.close(objectOutputStream);
                OrangeUtils.close(fileOutputStream);
                try {
                    if (fileCreateTempFile.exists() && !fileCreateTempFile.delete()) {
                        OLog.m78566w("FileUtil", "persistObject temp file delete fail", new Object[0]);
                    }
                } catch (Throwable th6) {
                    OLog.m78561e("FileUtil", "persistObject temp file delete cause exception", th6, new Object[0]);
                }
                OrangeMonitor.commitCount("private_orange", "persist_fail_counts", str, 1.0d);
                OrangeMonitor.commitFileStatMonitor(str, false, false, 1, System.currentTimeMillis() - jCurrentTimeMillis);
            }
            if (!OrangeMonitor.mPerformanceInfoRecordDone) {
                persistCount.incrementAndGet();
                persistTime.addAndGet(System.currentTimeMillis() - jCurrentTimeMillis);
                ioTime.addAndGet(System.currentTimeMillis() - jCurrentTimeMillis);
            }
            try {
                OrangeMonitor.commitFileStatMonitor(str, true, false, 1, System.currentTimeMillis() - jCurrentTimeMillis);
                OrangeUtils.close(objectOutputStream);
                OrangeUtils.close(fileOutputStream);
                try {
                    if (!fileCreateTempFile.exists() || fileCreateTempFile.delete()) {
                        return;
                    }
                    OLog.m78566w("FileUtil", "persistObject temp file delete fail", new Object[0]);
                    return;
                } catch (Throwable th7) {
                    OLog.m78561e("FileUtil", "persistObject temp file delete cause exception", th7, new Object[0]);
                    return;
                }
            } catch (Throwable th8) {
                th = th8;
                fileOutputStream3 = fileOutputStream;
                objectOutputStream = objectOutputStream;
            }
            OLog.m78561e("FileUtil", "persistObject", th, new Object[0]);
            OrangeUtils.close(objectOutputStream);
            OrangeUtils.close(fileOutputStream3);
            if (fileCreateTempFile != null) {
                try {
                    if (fileCreateTempFile.exists() && !fileCreateTempFile.delete()) {
                        OLog.m78566w("FileUtil", "persistObject temp file delete fail", new Object[0]);
                    }
                } catch (Throwable th9) {
                    OLog.m78561e("FileUtil", "persistObject temp file delete cause exception", th9, new Object[0]);
                }
            }
            OrangeMonitor.commitCount("private_orange", "persist_fail_counts", str, 1.0d);
            OrangeMonitor.commitFileStatMonitor(str, false, false, 1, System.currentTimeMillis() - jCurrentTimeMillis);
        } finally {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0163 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0182 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r19v1, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r19v12 */
    /* JADX WARN: Type inference failed for: r19v13 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void persistObjectLocked(Object obj, String str) {
        FileOutputStream fileOutputStream;
        FileChannel channel;
        Closeable closeable;
        Closeable closeable2;
        ?? r19;
        File file;
        FileLock fileLockLock;
        File file2;
        FileOutputStream fileOutputStream2;
        File fileCreateTempFile;
        FileOutputStream fileOutputStream3;
        ObjectOutputStream objectOutputStream;
        File file3;
        FileOutputStream fileOutputStream4;
        if (OLog.isPrintLog(1)) {
            OLog.m78560d("FileUtil", "persistObjectLocked", "filename", str);
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        FileLock fileLock = null;
        try {
            file = new File(targetDir, str);
            fileOutputStream = new FileOutputStream(file);
            try {
                channel = fileOutputStream.getChannel();
                try {
                    fileLockLock = channel.lock();
                    try {
                        fileCreateTempFile = File.createTempFile(str, ".tmp", targetDir);
                        try {
                            fileOutputStream3 = new FileOutputStream(fileCreateTempFile);
                            try {
                                objectOutputStream = new ObjectOutputStream(new BufferedOutputStream(fileOutputStream3));
                                try {
                                    objectOutputStream.writeObject(obj);
                                    objectOutputStream.flush();
                                } catch (Throwable th) {
                                    th = th;
                                    closeable = objectOutputStream;
                                    file2 = fileCreateTempFile;
                                    fileOutputStream2 = fileOutputStream3;
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                file2 = fileCreateTempFile;
                                fileOutputStream2 = fileOutputStream3;
                                closeable = null;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            file2 = fileCreateTempFile;
                            closeable = null;
                            fileOutputStream2 = null;
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        closeable = null;
                        file2 = null;
                        fileOutputStream2 = null;
                    }
                } catch (Throwable th5) {
                    th = th5;
                    closeable = null;
                    Closeable closeable3 = closeable;
                    closeable2 = closeable3;
                    r19 = closeable3;
                    try {
                        OLog.m78561e("FileUtil", "persistObject", th, new Object[0]);
                        if (fileLock != null) {
                            try {
                                fileLock.release();
                            } catch (Throwable th6) {
                                OLog.m78562e("FileUtil", "persistObjectLocked release lock failed", th6.toString());
                            }
                        }
                        OrangeUtils.close(fileOutputStream);
                        OrangeUtils.close(channel);
                        OrangeUtils.close(closeable);
                        OrangeUtils.close(closeable2);
                        if (r19 != 0) {
                            try {
                                if (r19.exists() && !r19.delete()) {
                                    OLog.m78566w("FileUtil", "persistObject temp file delete fail", new Object[0]);
                                }
                            } catch (Throwable th7) {
                                OLog.m78561e("FileUtil", "persistObject temp file delete cause exception", th7, new Object[0]);
                            }
                        }
                        OrangeMonitor.commitCount("private_orange", "persist_fail_counts", str, 1.0d);
                        OrangeMonitor.commitFileStatMonitor(str, false, true, 1, System.currentTimeMillis() - jCurrentTimeMillis);
                        return;
                    } finally {
                    }
                }
            } catch (Throwable th8) {
                th = th8;
                channel = null;
                closeable = channel;
                Closeable closeable32 = closeable;
                closeable2 = closeable32;
                r19 = closeable32;
                OLog.m78561e("FileUtil", "persistObject", th, new Object[0]);
                if (fileLock != null) {
                }
                OrangeUtils.close(fileOutputStream);
                OrangeUtils.close(channel);
                OrangeUtils.close(closeable);
                OrangeUtils.close(closeable2);
                if (r19 != 0) {
                }
                OrangeMonitor.commitCount("private_orange", "persist_fail_counts", str, 1.0d);
                OrangeMonitor.commitFileStatMonitor(str, false, true, 1, System.currentTimeMillis() - jCurrentTimeMillis);
                return;
            }
        } catch (Throwable th9) {
            th = th9;
            fileOutputStream = null;
            channel = null;
        }
        if (!fileCreateTempFile.renameTo(file)) {
            OLog.m78566w("FileUtil", "persistObject rename fail", str);
            if (fileLockLock != null) {
                try {
                    fileLockLock.release();
                } catch (Throwable th10) {
                    OLog.m78562e("FileUtil", "persistObjectLocked release lock failed", th10.toString());
                }
            }
            OrangeUtils.close(fileOutputStream);
            OrangeUtils.close(channel);
            OrangeUtils.close(objectOutputStream);
            OrangeUtils.close(fileOutputStream3);
            try {
                if (fileCreateTempFile.exists() && !fileCreateTempFile.delete()) {
                    OLog.m78566w("FileUtil", "persistObject temp file delete fail", new Object[0]);
                }
            } catch (Throwable th11) {
                OLog.m78561e("FileUtil", "persistObject temp file delete cause exception", th11, new Object[0]);
            }
            OrangeMonitor.commitCount("private_orange", "persist_fail_counts", str, 1.0d);
            OrangeMonitor.commitFileStatMonitor(str, false, true, 1, System.currentTimeMillis() - jCurrentTimeMillis);
            return;
        }
        if (OrangeMonitor.mPerformanceInfoRecordDone) {
            closeable = objectOutputStream;
            file3 = fileCreateTempFile;
            fileOutputStream4 = fileOutputStream3;
        } else {
            persistCount.incrementAndGet();
            persistTime.addAndGet(System.currentTimeMillis() - jCurrentTimeMillis);
            ioTime.addAndGet(System.currentTimeMillis() - jCurrentTimeMillis);
            closeable = objectOutputStream;
            file2 = fileCreateTempFile;
            fileOutputStream2 = fileOutputStream3;
            try {
                OrangeMonitor.commitFileStatMonitor(str, true, true, 1, System.currentTimeMillis() - jCurrentTimeMillis);
                file3 = file2;
                fileOutputStream4 = fileOutputStream2;
            } catch (Throwable th12) {
                th = th12;
                fileLock = fileLockLock;
                r19 = file2;
                closeable2 = fileOutputStream2;
                OLog.m78561e("FileUtil", "persistObject", th, new Object[0]);
                if (fileLock != null) {
                }
                OrangeUtils.close(fileOutputStream);
                OrangeUtils.close(channel);
                OrangeUtils.close(closeable);
                OrangeUtils.close(closeable2);
                if (r19 != 0) {
                }
                OrangeMonitor.commitCount("private_orange", "persist_fail_counts", str, 1.0d);
                OrangeMonitor.commitFileStatMonitor(str, false, true, 1, System.currentTimeMillis() - jCurrentTimeMillis);
                return;
            }
        }
        if (fileLockLock != null) {
            try {
                fileLockLock.release();
            } catch (Throwable th13) {
                OLog.m78562e("FileUtil", "persistObjectLocked release lock failed", th13.toString());
            }
        }
        OrangeUtils.close(fileOutputStream);
        OrangeUtils.close(channel);
        OrangeUtils.close(closeable);
        OrangeUtils.close(fileOutputStream4);
        try {
            if (!file3.exists() || file3.delete()) {
                return;
            }
            OLog.m78566w("FileUtil", "persistObject temp file delete fail", new Object[0]);
        } catch (Throwable th14) {
            OLog.m78561e("FileUtil", "persistObject temp file delete cause exception", th14, new Object[0]);
        }
    }

    /* JADX WARN: Not initialized variable reg: 15, insn: 0x00a0: MOVE (r13 I:??[OBJECT, ARRAY]) = (r15 I:??[OBJECT, ARRAY]), block:B:31:0x00a0 */
    public static <T extends CheckDO> T restoreObject(String str) throws Throwable {
        FileInputStream fileInputStream;
        ObjectInputStream objectInputStream;
        Closeable closeable;
        if (GlobalOrange.processIsolated) {
            return (T) restoreObjectLocked(str);
        }
        if (OLog.isPrintLog(1)) {
            OLog.m78560d("FileUtil", "restoreObject", "filename", str);
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        Closeable closeable2 = null;
        try {
            try {
                File file = new File(targetDir, str);
                if (!file.exists()) {
                    if (OLog.isPrintLog(3)) {
                        OLog.m78566w("FileUtil", "restoreObject not exists", "filename", str);
                    }
                    OrangeUtils.close(null);
                    OrangeUtils.close(null);
                    return null;
                }
                fileInputStream = new FileInputStream(file);
                try {
                    objectInputStream = new ObjectInputStream(new BufferedInputStream(fileInputStream));
                    try {
                        T t = (T) objectInputStream.readObject();
                        if (!t.checkValid()) {
                            throw new RuntimeException("check not vaild:" + str);
                        }
                        if (!OrangeMonitor.mPerformanceInfoRecordDone) {
                            restoreCount.incrementAndGet();
                            restoreTime.addAndGet(System.currentTimeMillis() - jCurrentTimeMillis);
                            ioTime.addAndGet(System.currentTimeMillis() - jCurrentTimeMillis);
                            OrangeMonitor.commitFileStatMonitor(str, true, false, 0, System.currentTimeMillis() - jCurrentTimeMillis);
                        }
                        OrangeUtils.close(objectInputStream);
                        OrangeUtils.close(fileInputStream);
                        return t;
                    } catch (Exception e) {
                        e = e;
                        OLog.m78561e("FileUtil", "restoreObject", e, new Object[0]);
                        OrangeUtils.close(objectInputStream);
                        OrangeUtils.close(fileInputStream);
                        OrangeMonitor.commitCount("private_orange", "restore_fail_counts", str, 1.0d);
                        OrangeMonitor.commitFileStatMonitor(str, false, false, 0, System.currentTimeMillis() - jCurrentTimeMillis);
                        return null;
                    }
                } catch (Exception e2) {
                    e = e2;
                    objectInputStream = null;
                } catch (Throwable th) {
                    th = th;
                    OrangeUtils.close(closeable2);
                    OrangeUtils.close(fileInputStream);
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                closeable2 = closeable;
            }
        } catch (Exception e3) {
            e = e3;
            fileInputStream = null;
            objectInputStream = null;
        } catch (Throwable th3) {
            th = th3;
            fileInputStream = null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 19, insn: 0x00c7: MOVE (r5 I:??[OBJECT, ARRAY]) = (r19 I:??[OBJECT, ARRAY]), block:B:37:0x00c7 */
    /* JADX WARN: Removed duplicated region for block: B:84:0x016d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r21v0 */
    /* JADX WARN: Type inference failed for: r21v1 */
    /* JADX WARN: Type inference failed for: r21v10 */
    /* JADX WARN: Type inference failed for: r21v11 */
    /* JADX WARN: Type inference failed for: r21v12 */
    /* JADX WARN: Type inference failed for: r21v13 */
    /* JADX WARN: Type inference failed for: r21v14 */
    /* JADX WARN: Type inference failed for: r21v2, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r21v3 */
    /* JADX WARN: Type inference failed for: r21v4, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r21v6 */
    /* JADX WARN: Type inference failed for: r21v7 */
    /* JADX WARN: Type inference failed for: r21v8 */
    /* JADX WARN: Type inference failed for: r21v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static <T extends CheckDO> T restoreObjectLocked(String str) throws Throwable {
        Throwable th;
        FileInputStream fileInputStream;
        ObjectInputStream objectInputStream;
        ObjectInputStream objectInputStream2;
        FileLock fileLockLock;
        ?? r21;
        ?? r212;
        ?? r213;
        File file;
        ObjectInputStream objectInputStream3;
        ObjectInputStream objectInputStream4;
        if (OLog.isPrintLog(1)) {
            OLog.m78560d("FileUtil", "restoreObjectLocked", "filename", str);
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        FileLock fileLock = null;
        try {
            file = new File(targetDir, str);
        } catch (Exception e) {
            e = e;
            objectInputStream2 = null;
            fileInputStream = null;
            fileLockLock = null;
        } catch (Throwable th2) {
            th = th2;
            fileInputStream = null;
            objectInputStream = null;
        }
        if (!file.exists()) {
            if (OLog.isPrintLog(3)) {
                OLog.m78566w("FileUtil", "restoreObject not exists", "filename", str);
            }
            OrangeUtils.close(null);
            OrangeUtils.close(null);
            OrangeUtils.close(null);
            return null;
        }
        fileInputStream = new FileInputStream(file);
        try {
            FileChannel channel = fileInputStream.getChannel();
            try {
                fileLockLock = channel.lock(0L, LongCompanionObject.MAX_VALUE, true);
                try {
                    objectInputStream2 = new ObjectInputStream(new BufferedInputStream(fileInputStream));
                    try {
                        T t = (T) objectInputStream2.readObject();
                        try {
                            if (!t.checkValid()) {
                                throw new RuntimeException("check not vaild:" + str);
                            }
                            if (OrangeMonitor.mPerformanceInfoRecordDone) {
                                objectInputStream4 = objectInputStream2;
                            } else {
                                restoreCount.incrementAndGet();
                                restoreTime.addAndGet(System.currentTimeMillis() - jCurrentTimeMillis);
                                ioTime.addAndGet(System.currentTimeMillis() - jCurrentTimeMillis);
                                objectInputStream4 = objectInputStream2;
                                OrangeMonitor.commitFileStatMonitor(str, true, true, 0, System.currentTimeMillis() - jCurrentTimeMillis);
                            }
                            if (fileLockLock != null) {
                                try {
                                    fileLockLock.release();
                                } catch (Throwable th3) {
                                    OLog.m78562e("FileUtil", "persistObjectLocked release lock failed", th3.toString());
                                }
                            }
                            OrangeUtils.close(channel);
                            OrangeUtils.close(objectInputStream4);
                            OrangeUtils.close(fileInputStream);
                            return t;
                        } catch (Exception e2) {
                            e = e2;
                            objectInputStream2 = objectInputStream3;
                            r212 = channel;
                        } catch (Throwable th4) {
                            th = th4;
                            th = th;
                            r213 = channel;
                            fileLock = fileLockLock;
                            r21 = r213;
                            if (fileLock != null) {
                            }
                            OrangeUtils.close(r21);
                            OrangeUtils.close(objectInputStream);
                            OrangeUtils.close(fileInputStream);
                            throw th;
                        }
                    } catch (Exception e3) {
                        e = e3;
                        r212 = channel;
                    } catch (Throwable th5) {
                        th = th5;
                        objectInputStream = objectInputStream2;
                    }
                } catch (Exception e4) {
                    e = e4;
                    objectInputStream2 = null;
                    r212 = channel;
                } catch (Throwable th6) {
                    th = th6;
                    objectInputStream = null;
                    r213 = channel;
                }
            } catch (Exception e5) {
                e = e5;
                objectInputStream2 = null;
                fileLockLock = null;
                r212 = channel;
            } catch (Throwable th7) {
                th = th7;
                objectInputStream = null;
                r21 = channel;
                if (fileLock != null) {
                }
                OrangeUtils.close(r21);
                OrangeUtils.close(objectInputStream);
                OrangeUtils.close(fileInputStream);
                throw th;
            }
        } catch (Exception e6) {
            e = e6;
            objectInputStream2 = null;
            fileLockLock = null;
            r212 = fileLockLock;
        } catch (Throwable th8) {
            th = th8;
            objectInputStream = null;
            r21 = objectInputStream;
            if (fileLock != null) {
            }
            OrangeUtils.close(r21);
            OrangeUtils.close(objectInputStream);
            OrangeUtils.close(fileInputStream);
            throw th;
        }
        try {
            OLog.m78561e("FileUtil", "restoreObject", e, new Object[0]);
            if (fileLockLock != null) {
                try {
                    fileLockLock.release();
                } catch (Throwable th9) {
                    OLog.m78562e("FileUtil", "persistObjectLocked release lock failed", th9.toString());
                }
            }
            OrangeUtils.close(r212);
            OrangeUtils.close(objectInputStream2);
            OrangeUtils.close(fileInputStream);
            OrangeMonitor.commitCount("private_orange", "restore_fail_counts", str, 1.0d);
            OrangeMonitor.commitFileStatMonitor(str, false, true, 0, System.currentTimeMillis() - jCurrentTimeMillis);
            return null;
        } catch (Throwable th10) {
            th = th10;
            objectInputStream = objectInputStream2;
            r213 = r212;
            fileLock = fileLockLock;
            r21 = r213;
            if (fileLock != null) {
                try {
                    fileLock.release();
                } catch (Throwable th11) {
                    OLog.m78562e("FileUtil", "persistObjectLocked release lock failed", th11.toString());
                }
            }
            OrangeUtils.close(r21);
            OrangeUtils.close(objectInputStream);
            OrangeUtils.close(fileInputStream);
            throw th;
        }
    }

    public static void deleteConfigFile(String str) {
        File file = new File(targetDir, str);
        if (file.exists()) {
            boolean zDelete = file.delete();
            if (OLog.isPrintLog(1)) {
                OLog.m78560d("FileUtil", "deleteConfigFile", "filename", str, "result", Boolean.valueOf(zDelete));
            }
        }
    }

    public static void clearCacheFile() {
        OLog.m78563i("FileUtil", "clearCacheFile", new Object[0]);
        cleanDir(targetDir);
    }

    public static File getOrangeConfigDir() {
        return targetDir;
    }

    public static void cleanDir(File file) {
        if (file != null && file.exists() && file.isDirectory()) {
            for (File file2 : file.listFiles()) {
                if (file2.isFile()) {
                    file2.delete();
                } else if (file2.isDirectory()) {
                    cleanDir(file2);
                }
            }
        }
    }

    public static File getTargetDir() {
        File file = null;
        try {
            File file2 = new File(new File(GlobalOrange.context.getFilesDir(), "orange_config"), GlobalOrange.env.getDes());
            try {
                if (file2.exists() && file2.isFile() && !file2.delete()) {
                    OLog.m78566w("FileUtil", "getTargetDir target dir delete fail", new Object[0]);
                }
                if (!file2.exists() && !file2.mkdirs()) {
                    OLog.m78566w("FileUtil", "getTargetDir mkdirs fail", new Object[0]);
                    OrangeMonitor.commitFail("OrangeConfig", "other_exception", "getTargetDir", "103", "getTargetDir mkdirs fail");
                }
                OLog.m78560d("FileUtil", "getTargetDir", file2.getAbsolutePath());
                return file2;
            } catch (Throwable th) {
                th = th;
                file = file2;
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                th.printStackTrace(new PrintStream(byteArrayOutputStream));
                OrangeMonitor.commitFail("OrangeConfig", "other_exception", "0", "103", byteArrayOutputStream.toString());
                return file;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }
}
