package com.byazt.p545nl;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.SharedPreferences;
import android.database.DatabaseErrorHandler;
import android.database.sqlite.SQLiteDatabase;
import com.byazt.p675tg.InterfaceC10114vf;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;

/* JADX INFO: renamed from: com.byazt.nl.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1029, 16})
public class C9158vf extends ContextWrapper {

    /* JADX INFO: renamed from: a */
    public File f40628a;

    /* JADX INFO: renamed from: dt */
    public File f40629dt;

    /* JADX INFO: renamed from: i */
    public File f40630i;

    /* JADX INFO: renamed from: mj */
    public File f40631mj;

    /* JADX INFO: renamed from: t */
    public File f40632t;

    /* JADX INFO: renamed from: vf */
    public final Object f40633vf;

    /* JADX INFO: renamed from: w */
    public File f40634w;

    /* JADX INFO: renamed from: y */
    public File f40635y;

    public C9158vf(Context context) {
        super(context);
        this.f40633vf = new Object();
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public File getDataDir() {
        File fileM43043vf;
        if (m43047vf() == null) {
            return super.getDataDir();
        }
        synchronized (this.f40633vf) {
            try {
                if (this.f40628a == null) {
                    this.f40628a = new File(m43046a(), m43047vf());
                }
                fileM43043vf = m43043vf(this.f40628a);
            } catch (Throwable th) {
                throw th;
            }
        }
        return fileM43043vf;
    }

    /* JADX INFO: renamed from: vf */
    public String m43047vf() {
        return "pangle_com.byted.pangle";
    }

    /* JADX INFO: renamed from: a */
    public File m43046a() {
        return super.getFilesDir().getParentFile();
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public File getFilesDir() {
        File fileM43043vf;
        if (m43047vf() == null) {
            return super.getFilesDir();
        }
        synchronized (this.f40633vf) {
            try {
                if (this.f40632t == null) {
                    this.f40632t = new File(super.getFilesDir(), m43047vf());
                }
                fileM43043vf = m43043vf(this.f40632t);
            } catch (Throwable th) {
                throw th;
            }
        }
        return fileM43043vf;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public FileInputStream openFileInput(String str) throws FileNotFoundException {
        if (m43047vf() == null) {
            return super.openFileInput(str);
        }
        return new FileInputStream(m43044vf(getFilesDir(), str));
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public FileOutputStream openFileOutput(String str, int i) throws FileNotFoundException {
        if (i != 0 || m43047vf() == null) {
            return super.openFileOutput(str, i);
        }
        return new FileOutputStream(m43044vf(getFilesDir(), str), false);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public boolean deleteFile(String str) {
        return m43044vf(getFilesDir(), str).delete();
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public File getNoBackupFilesDir() {
        File fileM43043vf;
        if (m43047vf() == null) {
            return super.getNoBackupFilesDir();
        }
        synchronized (this.f40633vf) {
            try {
                if (this.f40629dt == null) {
                    this.f40629dt = new File(super.getNoBackupFilesDir(), m43047vf());
                }
                fileM43043vf = m43043vf(this.f40629dt);
            } catch (Throwable th) {
                throw th;
            }
        }
        return fileM43043vf;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public File getExternalFilesDir(String str) {
        if (m43047vf() == null) {
            return super.getExternalFilesDir(str);
        }
        return m43043vf(new File(super.getExternalFilesDir(str), m43047vf()));
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public File[] getExternalFilesDirs(String str) {
        if (m43047vf() == null) {
            return super.getExternalFilesDirs(str);
        }
        File[] externalFilesDirs = super.getExternalFilesDirs(str);
        File[] fileArr = new File[externalFilesDirs.length];
        for (int i = 0; i < externalFilesDirs.length; i++) {
            fileArr[i] = m43043vf(new File(externalFilesDirs[i], m43047vf()));
        }
        return fileArr;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public File getObbDir() {
        File fileM43043vf;
        if (m43047vf() == null) {
            return super.getObbDir();
        }
        synchronized (this.f40633vf) {
            try {
                if (this.f40630i == null) {
                    this.f40630i = new File(super.getObbDir(), m43047vf());
                }
                fileM43043vf = m43043vf(this.f40630i);
            } catch (Throwable th) {
                throw th;
            }
        }
        return fileM43043vf;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public File[] getObbDirs() {
        if (m43047vf() == null) {
            return super.getObbDirs();
        }
        File[] obbDirs = super.getObbDirs();
        File[] fileArr = new File[obbDirs.length];
        for (int i = 0; i < obbDirs.length; i++) {
            fileArr[i] = m43043vf(new File(obbDirs[i], m43047vf()));
        }
        return fileArr;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public File getCacheDir() {
        File fileM43043vf;
        if (m43047vf() == null) {
            return super.getCacheDir();
        }
        synchronized (this.f40633vf) {
            try {
                if (this.f40634w == null) {
                    this.f40634w = new File(super.getCacheDir(), m43047vf());
                }
                fileM43043vf = m43043vf(this.f40634w);
            } catch (Throwable th) {
                throw th;
            }
        }
        return fileM43043vf;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public File getCodeCacheDir() {
        File fileM43043vf;
        if (m43047vf() == null) {
            return super.getCodeCacheDir();
        }
        synchronized (this.f40633vf) {
            try {
                if (this.f40631mj == null) {
                    this.f40631mj = new File(super.getCodeCacheDir(), m43047vf());
                }
                fileM43043vf = m43043vf(this.f40631mj);
            } catch (Throwable th) {
                throw th;
            }
        }
        return fileM43043vf;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public File getExternalCacheDir() {
        File fileM43043vf;
        if (m43047vf() == null) {
            return super.getExternalCacheDir();
        }
        synchronized (this.f40633vf) {
            try {
                if (this.f40635y == null) {
                    this.f40635y = new File(super.getExternalCacheDir(), m43047vf());
                }
                fileM43043vf = m43043vf(this.f40635y);
            } catch (Throwable th) {
                throw th;
            }
        }
        return fileM43043vf;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public File[] getExternalCacheDirs() {
        if (m43047vf() == null) {
            return super.getExternalCacheDirs();
        }
        File[] externalCacheDirs = super.getExternalCacheDirs();
        File[] fileArr = new File[externalCacheDirs.length];
        for (int i = 0; i < externalCacheDirs.length; i++) {
            fileArr[i] = m43043vf(new File(externalCacheDirs[i], m43047vf()));
        }
        return fileArr;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public File[] getExternalMediaDirs() {
        if (m43047vf() == null) {
            return super.getExternalMediaDirs();
        }
        File[] externalMediaDirs = super.getExternalMediaDirs();
        File[] fileArr = new File[externalMediaDirs.length];
        for (int i = 0; i < externalMediaDirs.length; i++) {
            fileArr[i] = m43043vf(new File(externalMediaDirs[i], m43047vf()));
        }
        return fileArr;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public File getDir(String str, int i) {
        if (i != 0 || m43047vf() == null) {
            return super.getDir(str, i);
        }
        return m43043vf(new File(super.getDir(str, i), m43047vf()));
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public SharedPreferences getSharedPreferences(String str, int i) {
        if (i != 0 || m43047vf() == null) {
            return super.getSharedPreferences(str, i);
        }
        return super.getSharedPreferences(m43045vf(str), i);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public boolean deleteSharedPreferences(String str) {
        if (m43047vf() == null) {
            return super.deleteSharedPreferences(str);
        }
        return super.deleteSharedPreferences(m43045vf(str));
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public SQLiteDatabase openOrCreateDatabase(String str, int i, SQLiteDatabase.CursorFactory cursorFactory) {
        if (i != 0 || m43047vf() == null) {
            return super.openOrCreateDatabase(str, i, cursorFactory);
        }
        return super.openOrCreateDatabase(m43045vf(str), i, cursorFactory);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public SQLiteDatabase openOrCreateDatabase(String str, int i, SQLiteDatabase.CursorFactory cursorFactory, DatabaseErrorHandler databaseErrorHandler) {
        if (i != 0 || m43047vf() == null) {
            return super.openOrCreateDatabase(str, i, cursorFactory, databaseErrorHandler);
        }
        return super.openOrCreateDatabase(m43045vf(str), i, cursorFactory, databaseErrorHandler);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public boolean moveDatabaseFrom(Context context, String str) {
        if (m43047vf() == null) {
            return super.moveDatabaseFrom(context, str);
        }
        throw new UnsupportedOperationException("Calling moveDatabaseFrom in plugins is not supported.");
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public boolean deleteDatabase(String str) {
        if (m43047vf() == null) {
            return super.deleteDatabase(str);
        }
        return super.deleteDatabase(m43045vf(str));
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public File getDatabasePath(String str) {
        if (m43047vf() == null) {
            return super.getDatabasePath(str);
        }
        return super.getDatabasePath(m43045vf(str));
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public String[] databaseList() {
        if (m43047vf() == null) {
            return super.databaseList();
        }
        String[] strArrDatabaseList = super.databaseList();
        int length = strArrDatabaseList.length;
        boolean[] zArr = new boolean[length];
        int i = 0;
        for (int i2 = 0; i2 < strArrDatabaseList.length; i2++) {
            if (strArrDatabaseList[i2].startsWith(m43047vf())) {
                zArr[i2] = true;
                i++;
            } else {
                zArr[i2] = false;
            }
        }
        String[] strArr = new String[i];
        int i3 = 0;
        for (int i4 = 0; i4 < length; i4++) {
            if (zArr[i4]) {
                strArr[i3] = strArrDatabaseList[i4];
                i3++;
            }
        }
        return strArr;
    }

    /* JADX INFO: renamed from: vf */
    private String m43045vf(String str) {
        return m43047vf() + "_" + str;
    }

    /* JADX INFO: renamed from: vf */
    private static File m43043vf(File file) {
        if (!file.exists()) {
            file.mkdirs();
        }
        return file;
    }

    /* JADX INFO: renamed from: vf */
    private static File m43044vf(File file, String str) {
        if (str.indexOf(File.separatorChar) < 0) {
            return new File(file, str);
        }
        throw new IllegalArgumentException("File " + str + " contains a path separator");
    }
}
