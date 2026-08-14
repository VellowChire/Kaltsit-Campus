package com.taobao.android.ultron.datamodel.cache.p1466db;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.util.Log;
import android.util.LruCache;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.ultron.datamodel.cache.p1466db.Entry;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class FileCache {
    private static final String ID_WHERE = "_id=?";
    private static final int LRU_CAPACITY = 4;
    private static final String QUERY_WHERE = "hash_code=? AND tag=?";
    private static final String TAG = "FileCache";
    private long mCapacity;
    private DatabaseHelper mDbHelper;
    private final LruCache<String, CacheEntry> mEntryMap;
    private boolean mInitialized;
    private File mRootDir;
    private static final String TABLE_NAME = FileEntry.SCHEMA.getTableName();
    private static final String[] PROJECTION_SIZE_SUM = {String.format("sum(%s)", "size")};

    public static final class CacheEntry {
        public File cacheFile;

        /* JADX INFO: renamed from: id */
        private long f71263id;
        public String tag;

        private CacheEntry(long j, String str, File file) {
            this.f71263id = j;
            this.tag = str;
            this.cacheFile = file;
        }
    }

    public CacheEntry lookup(String str) {
        if (!this.mInitialized) {
            try {
                initialize();
            } catch (Exception e) {
                Log.e(TAG, "file cache init exception:", e);
                return null;
            }
        }
        CacheEntry cacheEntry = this.mEntryMap.get(str);
        if (cacheEntry != null) {
            if (cacheEntry.cacheFile.isFile()) {
                synchronized (this) {
                    updateLastAccess(cacheEntry.f71263id);
                }
                return cacheEntry;
            }
            this.mEntryMap.remove(str);
        }
        synchronized (this) {
            try {
                FileEntry fileEntryQueryDatabase = queryDatabase(str);
                if (fileEntryQueryDatabase == null) {
                    return null;
                }
                CacheEntry cacheEntry2 = new CacheEntry(fileEntryQueryDatabase.f71261id, str, new File(this.mRootDir, fileEntryQueryDatabase.filename));
                if (!cacheEntry2.cacheFile.isFile()) {
                    try {
                        this.mDbHelper.getWritableDatabase().delete(TABLE_NAME, ID_WHERE, new String[]{String.valueOf(fileEntryQueryDatabase.f71261id)});
                    } catch (Throwable th) {
                        Log.w(TAG, "cannot delete entry: " + fileEntryQueryDatabase.filename, th);
                    }
                    return null;
                }
                this.mEntryMap.put(str, cacheEntry2);
                return cacheEntry2;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public FileCache(Context context, File file, String str, long j) {
        this(context, file, str, j, 4);
    }

    public FileCache(Context context, File file, String str, long j, int i) {
        this.mInitialized = false;
        this.mRootDir = file;
        this.mCapacity = j;
        this.mEntryMap = new LruCache<>(i);
        DatabaseHelper databaseHelper = new DatabaseHelper(context, str);
        this.mDbHelper = databaseHelper;
        databaseHelper.setWriteAheadLoggingEnabled(false);
    }

    public void del(String str) {
        synchronized (this) {
            try {
                FileEntry fileEntryQueryDatabase = queryDatabase(str);
                if (fileEntryQueryDatabase != null) {
                    CacheEntry cacheEntry = new CacheEntry(fileEntryQueryDatabase.f71261id, str, new File(this.mRootDir, fileEntryQueryDatabase.filename));
                    try {
                        this.mDbHelper.getWritableDatabase().delete(TABLE_NAME, ID_WHERE, new String[]{String.valueOf(fileEntryQueryDatabase.f71261id)});
                    } catch (Throwable th) {
                        Log.w(TAG, "cannot delete db entry: " + fileEntryQueryDatabase.filename, th);
                    }
                    try {
                        cacheEntry.cacheFile.delete();
                    } catch (Throwable th2) {
                        Log.w(TAG, "cannot delete file: " + fileEntryQueryDatabase.filename, th2);
                    }
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    public void store(String str, File file) {
        if (!this.mInitialized) {
            try {
                initialize();
            } catch (Exception e) {
                Log.e(TAG, "file cache init exception:", e);
                return;
            }
        }
        Utils.assertTrue(file.getParentFile().equals(this.mRootDir));
        FileEntry fileEntry = new FileEntry();
        fileEntry.hashCode = Utils.crc64Long(str);
        fileEntry.tag = str;
        fileEntry.filename = file.getName();
        fileEntry.size = file.length();
        fileEntry.lastAccess = System.currentTimeMillis();
        if (fileEntry.size >= this.mCapacity) {
            file.delete();
            throw new IllegalArgumentException("file too large: " + fileEntry.size);
        }
        synchronized (this) {
            try {
                FileEntry fileEntryQueryDatabase = queryDatabase(str);
                if (fileEntryQueryDatabase != null) {
                    fileEntry.filename = fileEntryQueryDatabase.filename;
                    fileEntry.size = fileEntryQueryDatabase.size;
                }
                FileEntry.SCHEMA.insertOrReplace(this.mDbHelper.getWritableDatabase(), fileEntry);
                Log.e("detail_FileCache", "insertOrReplace entry:" + fileEntry);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public List<CacheEntry> getAll() {
        if (!this.mInitialized) {
            try {
                initialize();
            } catch (Exception e) {
                Log.e(TAG, "file cache init exception:", e);
                return null;
            }
        }
        synchronized (this) {
            try {
                ArrayList arrayList = new ArrayList();
                List<FileEntry> allFiles = getAllFiles();
                if (allFiles == null) {
                    return null;
                }
                for (FileEntry fileEntry : allFiles) {
                    CacheEntry cacheEntry = new CacheEntry(fileEntry.f71261id, fileEntry.tag, new File(this.mRootDir, fileEntry.filename));
                    if (!cacheEntry.cacheFile.isFile()) {
                        try {
                            this.mDbHelper.getWritableDatabase().delete(TABLE_NAME, ID_WHERE, new String[]{String.valueOf(fileEntry.f71261id)});
                        } catch (Throwable th) {
                            Log.w(TAG, "cannot delete entry: " + fileEntry.filename, th);
                        }
                    } else {
                        arrayList.add(cacheEntry);
                    }
                }
                return arrayList;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    private List<FileEntry> getAllFiles() {
        Cursor cursorQuery;
        Throwable th;
        ArrayList arrayList = new ArrayList();
        try {
            cursorQuery = this.mDbHelper.getReadableDatabase().query(TABLE_NAME, FileEntry.SCHEMA.getProjection(), null, null, null, null, null);
            while (cursorQuery.moveToNext()) {
                try {
                    FileEntry fileEntry = new FileEntry();
                    FileEntry.SCHEMA.cursorToObject(cursorQuery, fileEntry);
                    updateLastAccess(fileEntry.f71261id);
                    arrayList.add(fileEntry);
                } catch (Throwable th2) {
                    th = th2;
                    try {
                        Log.e(TAG, "query database exception", th);
                        if (cursorQuery != null) {
                        }
                        return arrayList;
                    } catch (Throwable th3) {
                        if (cursorQuery != null) {
                            cursorQuery.close();
                        }
                        throw th3;
                    }
                }
            }
        } catch (Throwable th4) {
            cursorQuery = null;
            th = th4;
        }
        cursorQuery.close();
        return arrayList;
    }

    private FileEntry queryDatabase(String str) {
        Cursor cursorQuery;
        EntrySchema entrySchema;
        String[] strArr = {String.valueOf(Utils.crc64Long(str)), str};
        try {
            SQLiteDatabase readableDatabase = this.mDbHelper.getReadableDatabase();
            String str2 = TABLE_NAME;
            entrySchema = FileEntry.SCHEMA;
            cursorQuery = readableDatabase.query(str2, entrySchema.getProjection(), QUERY_WHERE, strArr, null, null, null);
        } catch (Throwable th) {
            th = th;
            cursorQuery = null;
        }
        try {
            if (cursorQuery.moveToNext()) {
                FileEntry fileEntry = new FileEntry();
                entrySchema.cursorToObject(cursorQuery, fileEntry);
                updateLastAccess(fileEntry.f71261id);
                cursorQuery.close();
                return fileEntry;
            }
            cursorQuery.close();
            return null;
        } catch (Throwable th2) {
            th = th2;
            try {
                Log.e(TAG, "query database exception", th);
                return null;
            } finally {
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
            }
        }
    }

    private void updateLastAccess(long j) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("last_access", Long.valueOf(System.currentTimeMillis()));
        try {
            this.mDbHelper.getWritableDatabase().update(TABLE_NAME, contentValues, ID_WHERE, new String[]{String.valueOf(j)});
        } catch (Exception e) {
            Log.e(TAG, "update db exception", e);
        }
    }

    public synchronized void initialize() {
        if (this.mInitialized) {
            return;
        }
        this.mInitialized = true;
        if (!this.mRootDir.isDirectory()) {
            this.mRootDir.mkdirs();
            if (!this.mRootDir.isDirectory()) {
                throw new RuntimeException("cannot create: " + this.mRootDir.getAbsolutePath());
            }
        }
    }

    @Entry.Table("file_cache")
    public static class FileEntry extends Entry {
        public static final EntrySchema SCHEMA = new EntrySchema(FileEntry.class);

        @Entry.Column("filename")
        public String filename;

        @Entry.Column(indexed = true, value = "hash_code")
        public long hashCode;

        @Entry.Column(indexed = true, value = "last_access")
        public long lastAccess;

        @Entry.Column("size")
        public long size;

        @Entry.Column("tag")
        public String tag;

        public interface Columns extends Entry.Columns {
            public static final String FILENAME = "filename";
            public static final String HASH_CODE = "hash_code";
            public static final String LAST_ACCESS = "last_access";
            public static final String SIZE = "size";
            public static final String TAG = "tag";
        }

        private FileEntry() {
        }

        public String toString() {
            return "FileEntry{hashCode=" + this.hashCode + ", tag='" + this.tag + DinamicTokenizer.TokenSQ + ", filename='" + this.filename + DinamicTokenizer.TokenSQ + ", size=" + this.size + ", lastAccess=" + this.lastAccess + DinamicTokenizer.TokenRBR;
        }
    }

    public final class DatabaseHelper extends SQLiteOpenHelper {
        public static final int DATABASE_VERSION = 1;

        public DatabaseHelper(Context context, String str) {
            super(context, str, (SQLiteDatabase.CursorFactory) null, 1);
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onCreate(SQLiteDatabase sQLiteDatabase) {
            FileEntry.SCHEMA.createTables(sQLiteDatabase);
            File[] fileArrListFiles = FileCache.this.mRootDir.listFiles();
            if (fileArrListFiles != null) {
                for (File file : fileArrListFiles) {
                    if (!file.delete()) {
                        Log.w(FileCache.TAG, "fail to remove: " + file.getAbsolutePath());
                    }
                }
            }
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
            FileEntry.SCHEMA.dropTables(sQLiteDatabase);
            onCreate(sQLiteDatabase);
        }
    }
}
