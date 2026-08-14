package com.p1450ta.utdid2.core.persistent;

import com.p1450ta.utdid2.core.persistent.MySharedPreferences;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.WeakHashMap;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes6.dex */
public class TransactionXMLFile {
    private static final Object GLOBAL_COMMIT_LOCK = new Object();
    public static final int MODE_PRIVATE = 0;
    private File mPreferencesDir;
    private final Object mSync = new Object();
    private HashMap<File, MySharedPreferencesImpl> sSharedPrefs = new HashMap<>();

    public TransactionXMLFile(String str) {
        if (str != null && str.length() > 0) {
            this.mPreferencesDir = new File(str);
            return;
        }
        throw new RuntimeException("Directory can not be empty");
    }

    private File makeFilename(File file, String str) {
        if (str.indexOf(File.separatorChar) < 0) {
            return new File(file, str);
        }
        throw new IllegalArgumentException("File " + str + " contains a path separator");
    }

    private File getPreferencesDir() {
        File file;
        synchronized (this.mSync) {
            file = this.mPreferencesDir;
        }
        return file;
    }

    private File getSharedPrefsFile(String str) {
        return makeFilename(getPreferencesDir(), str + ".xml");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:53:0x008f A[Catch: all -> 0x0061, TRY_ENTER, TRY_LEAVE, TryCatch #1 {all -> 0x0061, blocks: (B:33:0x005e, B:53:0x008f), top: B:80:0x0038 }] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0096 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v17 */
    /* JADX WARN: Type inference failed for: r0v5, types: [boolean] */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v2, types: [com.ta.utdid2.core.persistent.MySharedPreferences, com.ta.utdid2.core.persistent.TransactionXMLFile$MySharedPreferencesImpl] */
    /* JADX WARN: Type inference failed for: r1v6, types: [com.ta.utdid2.core.persistent.MySharedPreferences] */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v18, types: [java.util.HashMap] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX WARN: Type inference failed for: r2v24 */
    /* JADX WARN: Type inference failed for: r2v25 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public MySharedPreferences getMySharedPreferences(String str, int i) throws Throwable {
        ?? r1;
        FileInputStream fileInputStream;
        FileInputStream fileInputStream2;
        File sharedPrefsFile = getSharedPrefsFile(str);
        synchronized (GLOBAL_COMMIT_LOCK) {
            try {
                MySharedPreferencesImpl mySharedPreferencesImpl = this.sSharedPrefs.get(sharedPrefsFile);
                if (mySharedPreferencesImpl != 0 && !mySharedPreferencesImpl.hasFileChanged()) {
                    return mySharedPreferencesImpl;
                }
                File fileMakeBackupFile = makeBackupFile(sharedPrefsFile);
                if (fileMakeBackupFile.exists()) {
                    sharedPrefsFile.delete();
                    fileMakeBackupFile.renameTo(sharedPrefsFile);
                }
                ?? mapXml = 0;
                mapXml = 0;
                mapXml = 0;
                FileInputStream fileInputStream3 = null;
                FileInputStream fileInputStream4 = null;
                mapXml = 0;
                FileInputStream fileInputStream5 = null;
                if (sharedPrefsFile.exists()) {
                    ?? CanRead = sharedPrefsFile.canRead();
                    try {
                        try {
                            if (CanRead != 0) {
                                try {
                                    fileInputStream2 = new FileInputStream(sharedPrefsFile);
                                } catch (XmlPullParserException unused) {
                                    CanRead = 0;
                                } catch (Exception unused2) {
                                    CanRead = 0;
                                }
                                try {
                                    mapXml = XmlUtils.readMapXml(fileInputStream2);
                                    fileInputStream2.close();
                                    try {
                                        fileInputStream2.close();
                                    } catch (Throwable unused3) {
                                    }
                                } catch (XmlPullParserException unused4) {
                                    ?? r4 = mapXml;
                                    fileInputStream3 = fileInputStream2;
                                    CanRead = r4;
                                    try {
                                        fileInputStream = new FileInputStream(sharedPrefsFile);
                                        try {
                                            fileInputStream.read(new byte[fileInputStream.available()]);
                                            try {
                                                fileInputStream.close();
                                            } catch (Throwable unused5) {
                                            }
                                        } catch (Exception unused6) {
                                            fileInputStream3 = fileInputStream;
                                            if (fileInputStream3 != null) {
                                                try {
                                                    fileInputStream3.close();
                                                } catch (Throwable unused7) {
                                                }
                                            }
                                            fileInputStream = fileInputStream3;
                                            if (fileInputStream != null) {
                                                fileInputStream.close();
                                                CanRead = CanRead;
                                            }
                                            mapXml = CanRead;
                                            synchronized (GLOBAL_COMMIT_LOCK) {
                                            }
                                        } catch (Throwable th) {
                                            th = th;
                                            fileInputStream3 = fileInputStream;
                                            if (fileInputStream3 != null) {
                                                try {
                                                    fileInputStream3.close();
                                                } catch (Throwable unused8) {
                                                }
                                            }
                                            throw th;
                                        }
                                    } catch (Exception unused9) {
                                    } catch (Throwable th2) {
                                        th = th2;
                                    }
                                    if (fileInputStream != null) {
                                    }
                                    mapXml = CanRead;
                                } catch (Exception unused10) {
                                    ?? r42 = mapXml;
                                    fileInputStream4 = fileInputStream2;
                                    CanRead = r42;
                                    if (fileInputStream4 != null) {
                                        fileInputStream4.close();
                                        CanRead = CanRead;
                                    }
                                    mapXml = CanRead;
                                } catch (Throwable th3) {
                                    th = th3;
                                    fileInputStream5 = fileInputStream2;
                                    if (fileInputStream5 != null) {
                                        try {
                                            fileInputStream5.close();
                                        } catch (Throwable unused11) {
                                        }
                                    }
                                    throw th;
                                }
                            }
                        } catch (Throwable unused12) {
                        }
                    } catch (Throwable th4) {
                        th = th4;
                    }
                }
                synchronized (GLOBAL_COMMIT_LOCK) {
                    try {
                        if (mySharedPreferencesImpl != 0) {
                            mySharedPreferencesImpl.replace(mapXml);
                            r1 = mySharedPreferencesImpl;
                        } else {
                            MySharedPreferencesImpl mySharedPreferencesImpl2 = this.sSharedPrefs.get(sharedPrefsFile);
                            r1 = mySharedPreferencesImpl2;
                            if (mySharedPreferencesImpl2 == null) {
                                MySharedPreferencesImpl mySharedPreferencesImpl3 = new MySharedPreferencesImpl(sharedPrefsFile, i, mapXml);
                                this.sSharedPrefs.put(sharedPrefsFile, mySharedPreferencesImpl3);
                                r1 = mySharedPreferencesImpl3;
                            }
                        }
                    } finally {
                    }
                }
                return r1;
            } finally {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static File makeBackupFile(File file) {
        return new File(file.getPath() + ".bak");
    }

    public static final class MySharedPreferencesImpl implements MySharedPreferences {
        private static final Object mContent = new Object();
        private boolean hasChange = false;
        private final File mBackupFile;
        private final File mFile;
        private WeakHashMap<MySharedPreferences.OnSharedPreferenceChangeListener, Object> mListeners;
        private Map mMap;
        private final int mMode;

        public MySharedPreferencesImpl(File file, int i, Map map) {
            this.mFile = file;
            this.mBackupFile = TransactionXMLFile.makeBackupFile(file);
            this.mMode = i;
            this.mMap = map == null ? new HashMap() : map;
            this.mListeners = new WeakHashMap<>();
        }

        @Override // com.p1450ta.utdid2.core.persistent.MySharedPreferences
        public boolean checkFile() {
            return this.mFile != null && new File(this.mFile.getAbsolutePath()).exists();
        }

        public void setHasChange(boolean z) {
            synchronized (this) {
                this.hasChange = z;
            }
        }

        public boolean hasFileChanged() {
            boolean z;
            synchronized (this) {
                z = this.hasChange;
            }
            return z;
        }

        public void replace(Map map) {
            if (map != null) {
                synchronized (this) {
                    this.mMap = map;
                }
            }
        }

        @Override // com.p1450ta.utdid2.core.persistent.MySharedPreferences
        public void registerOnSharedPreferenceChangeListener(MySharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
            synchronized (this) {
                this.mListeners.put(onSharedPreferenceChangeListener, mContent);
            }
        }

        @Override // com.p1450ta.utdid2.core.persistent.MySharedPreferences
        public void unregisterOnSharedPreferenceChangeListener(MySharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
            synchronized (this) {
                this.mListeners.remove(onSharedPreferenceChangeListener);
            }
        }

        @Override // com.p1450ta.utdid2.core.persistent.MySharedPreferences
        public Map<String, ?> getAll() {
            HashMap map;
            synchronized (this) {
                map = new HashMap(this.mMap);
            }
            return map;
        }

        @Override // com.p1450ta.utdid2.core.persistent.MySharedPreferences
        public String getString(String str, String str2) {
            synchronized (this) {
                String str3 = (String) this.mMap.get(str);
                if (str3 != null) {
                    str2 = str3;
                }
            }
            return str2;
        }

        @Override // com.p1450ta.utdid2.core.persistent.MySharedPreferences
        public int getInt(String str, int i) {
            synchronized (this) {
                try {
                    Integer num = (Integer) this.mMap.get(str);
                    if (num != null) {
                        i = num.intValue();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return i;
        }

        @Override // com.p1450ta.utdid2.core.persistent.MySharedPreferences
        public long getLong(String str, long j) {
            synchronized (this) {
                try {
                    Long l = (Long) this.mMap.get(str);
                    if (l != null) {
                        j = l.longValue();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return j;
        }

        @Override // com.p1450ta.utdid2.core.persistent.MySharedPreferences
        public float getFloat(String str, float f) {
            synchronized (this) {
                try {
                    Float f2 = (Float) this.mMap.get(str);
                    if (f2 != null) {
                        f = f2.floatValue();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return f;
        }

        @Override // com.p1450ta.utdid2.core.persistent.MySharedPreferences
        public boolean getBoolean(String str, boolean z) {
            synchronized (this) {
                try {
                    Boolean bool = (Boolean) this.mMap.get(str);
                    if (bool != null) {
                        z = bool.booleanValue();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return z;
        }

        @Override // com.p1450ta.utdid2.core.persistent.MySharedPreferences
        public boolean contains(String str) {
            boolean zContainsKey;
            synchronized (this) {
                zContainsKey = this.mMap.containsKey(str);
            }
            return zContainsKey;
        }

        public final class EditorImpl implements MySharedPreferences.MyEditor {
            private final Map<String, Object> mModified = new HashMap();
            private boolean mClear = false;

            public EditorImpl() {
            }

            @Override // com.ta.utdid2.core.persistent.MySharedPreferences.MyEditor
            public MySharedPreferences.MyEditor putString(String str, String str2) {
                synchronized (this) {
                    this.mModified.put(str, str2);
                }
                return this;
            }

            @Override // com.ta.utdid2.core.persistent.MySharedPreferences.MyEditor
            public MySharedPreferences.MyEditor putInt(String str, int i) {
                synchronized (this) {
                    this.mModified.put(str, Integer.valueOf(i));
                }
                return this;
            }

            @Override // com.ta.utdid2.core.persistent.MySharedPreferences.MyEditor
            public MySharedPreferences.MyEditor putLong(String str, long j) {
                synchronized (this) {
                    this.mModified.put(str, Long.valueOf(j));
                }
                return this;
            }

            @Override // com.ta.utdid2.core.persistent.MySharedPreferences.MyEditor
            public MySharedPreferences.MyEditor putFloat(String str, float f) {
                synchronized (this) {
                    this.mModified.put(str, Float.valueOf(f));
                }
                return this;
            }

            @Override // com.ta.utdid2.core.persistent.MySharedPreferences.MyEditor
            public MySharedPreferences.MyEditor putBoolean(String str, boolean z) {
                synchronized (this) {
                    this.mModified.put(str, Boolean.valueOf(z));
                }
                return this;
            }

            @Override // com.ta.utdid2.core.persistent.MySharedPreferences.MyEditor
            public MySharedPreferences.MyEditor remove(String str) {
                synchronized (this) {
                    this.mModified.put(str, this);
                }
                return this;
            }

            @Override // com.ta.utdid2.core.persistent.MySharedPreferences.MyEditor
            public MySharedPreferences.MyEditor clear() {
                synchronized (this) {
                    this.mClear = true;
                }
                return this;
            }

            @Override // com.ta.utdid2.core.persistent.MySharedPreferences.MyEditor
            public boolean commit() {
                boolean z;
                ArrayList arrayList;
                HashSet<MySharedPreferences.OnSharedPreferenceChangeListener> hashSet;
                boolean zWriteFileLocked;
                synchronized (TransactionXMLFile.GLOBAL_COMMIT_LOCK) {
                    try {
                        z = MySharedPreferencesImpl.this.mListeners.size() > 0;
                        if (z) {
                            arrayList = new ArrayList();
                            hashSet = new HashSet(MySharedPreferencesImpl.this.mListeners.keySet());
                        } else {
                            arrayList = null;
                            hashSet = null;
                        }
                        synchronized (this) {
                            try {
                                if (this.mClear) {
                                    MySharedPreferencesImpl.this.mMap.clear();
                                    this.mClear = false;
                                }
                                for (Map.Entry<String, Object> entry : this.mModified.entrySet()) {
                                    String key = entry.getKey();
                                    Object value = entry.getValue();
                                    if (value == this) {
                                        MySharedPreferencesImpl.this.mMap.remove(key);
                                    } else {
                                        MySharedPreferencesImpl.this.mMap.put(key, value);
                                    }
                                    if (z) {
                                        arrayList.add(key);
                                    }
                                }
                                this.mModified.clear();
                            } finally {
                            }
                        }
                        zWriteFileLocked = MySharedPreferencesImpl.this.writeFileLocked();
                        if (zWriteFileLocked) {
                            MySharedPreferencesImpl.this.setHasChange(true);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (z) {
                    for (int size = arrayList.size() - 1; size >= 0; size--) {
                        String str = (String) arrayList.get(size);
                        for (MySharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener : hashSet) {
                            if (onSharedPreferenceChangeListener != null) {
                                onSharedPreferenceChangeListener.onSharedPreferenceChanged(MySharedPreferencesImpl.this, str);
                            }
                        }
                    }
                }
                return zWriteFileLocked;
            }
        }

        @Override // com.p1450ta.utdid2.core.persistent.MySharedPreferences
        public MySharedPreferences.MyEditor edit() {
            return new EditorImpl();
        }

        private FileOutputStream createFileOutputStream(File file) {
            try {
                return new FileOutputStream(file);
            } catch (FileNotFoundException unused) {
                if (!file.getParentFile().mkdir()) {
                    return null;
                }
                try {
                    return new FileOutputStream(file);
                } catch (FileNotFoundException unused2) {
                    return null;
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean writeFileLocked() {
            if (this.mFile.exists()) {
                if (!this.mBackupFile.exists()) {
                    if (!this.mFile.renameTo(this.mBackupFile)) {
                        return false;
                    }
                } else {
                    this.mFile.delete();
                }
            }
            try {
                FileOutputStream fileOutputStreamCreateFileOutputStream = createFileOutputStream(this.mFile);
                if (fileOutputStreamCreateFileOutputStream == null) {
                    return false;
                }
                XmlUtils.writeMapXml(this.mMap, fileOutputStreamCreateFileOutputStream);
                fileOutputStreamCreateFileOutputStream.close();
                this.mBackupFile.delete();
                return true;
            } catch (Exception unused) {
                if (this.mFile.exists()) {
                    this.mFile.delete();
                }
                return false;
            }
        }
    }
}
