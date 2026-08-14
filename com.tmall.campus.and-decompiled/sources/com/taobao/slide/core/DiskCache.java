package com.taobao.slide.core;

import com.taobao.android.weex_framework.util.AtomString;
import com.taobao.slide.model.ValidDO;
import com.taobao.slide.util.CommonUtil;
import com.taobao.slide.util.Precondition;
import com.taobao.slide.util.SLog;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

/* JADX INFO: loaded from: classes6.dex */
public class DiskCache<T extends ValidDO> {
    public File dir;

    public DiskCache(File file) {
        this.dir = file;
    }

    public T get(String str) throws Throwable {
        FileInputStream fileInputStream;
        ObjectInputStream objectInputStream = null;
        try {
            File file = new File(this.dir, str);
            if (file.exists()) {
                fileInputStream = new FileInputStream(file);
                try {
                    ObjectInputStream objectInputStream2 = new ObjectInputStream(new BufferedInputStream(fileInputStream));
                    try {
                        T t = (T) objectInputStream2.readObject();
                        Precondition.checkArgument(t.isValid(), String.format("%s:not valid", str));
                        CommonUtil.close(objectInputStream2);
                        CommonUtil.close(fileInputStream);
                        return t;
                    } catch (Throwable th) {
                        th = th;
                        objectInputStream = objectInputStream2;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            } else {
                CommonUtil.close(null);
                CommonUtil.close(null);
                return null;
            }
        } catch (Throwable th3) {
            th = th3;
            fileInputStream = null;
        }
        try {
            throw th;
        } catch (Throwable th4) {
            CommonUtil.close(objectInputStream);
            CommonUtil.close(fileInputStream);
            throw th4;
        }
    }

    public boolean save(String str, T t) {
        File fileCreateTempFile;
        ObjectOutputStream objectOutputStream;
        FileOutputStream fileOutputStream;
        if (!this.dir.exists()) {
            SLog.m78585i("DiskCache", "save", "mkdirs root", Boolean.valueOf(this.dir.mkdirs()));
        }
        FileOutputStream fileOutputStream2 = null;
        try {
            fileCreateTempFile = File.createTempFile(str, ".tmp", this.dir);
            try {
                fileOutputStream = new FileOutputStream(fileCreateTempFile);
                try {
                    objectOutputStream = new ObjectOutputStream(new BufferedOutputStream(fileOutputStream));
                    try {
                        objectOutputStream.writeObject(t);
                        objectOutputStream.flush();
                    } catch (Throwable th) {
                        th = th;
                        fileOutputStream2 = fileOutputStream;
                        try {
                            SLog.m78583e("DiskCache", "save", th, "name", str);
                            CommonUtil.close(objectOutputStream);
                            CommonUtil.close(fileOutputStream2);
                            if (fileCreateTempFile != null && fileCreateTempFile.exists()) {
                            }
                            return false;
                        } catch (Throwable th2) {
                            CommonUtil.close(objectOutputStream);
                            CommonUtil.close(fileOutputStream2);
                            if (fileCreateTempFile != null && fileCreateTempFile.exists()) {
                                delete(fileCreateTempFile);
                            }
                            throw th2;
                        }
                    }
                } catch (Throwable th3) {
                    th = th3;
                    objectOutputStream = null;
                }
            } catch (Throwable th4) {
                th = th4;
                objectOutputStream = null;
            }
        } catch (Throwable th5) {
            th = th5;
            fileCreateTempFile = null;
            objectOutputStream = null;
        }
        if (fileCreateTempFile.renameTo(new File(this.dir, str))) {
            CommonUtil.close(objectOutputStream);
            CommonUtil.close(fileOutputStream);
            if (fileCreateTempFile.exists()) {
                delete(fileCreateTempFile);
            }
            return true;
        }
        SLog.m78588w("DiskCache", "save rename fail", str);
        CommonUtil.close(objectOutputStream);
        CommonUtil.close(fileOutputStream);
        if (fileCreateTempFile.exists()) {
        }
        return false;
        delete(fileCreateTempFile);
        return false;
    }

    public final boolean delete(File file) {
        try {
            return file.delete();
        } catch (Throwable th) {
            SLog.m78583e("DiskCache", AtomString.ATOM_delete, th, new Object[0]);
            return false;
        }
    }
}
