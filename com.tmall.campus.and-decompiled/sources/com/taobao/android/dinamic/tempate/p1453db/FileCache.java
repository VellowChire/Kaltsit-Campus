package com.taobao.android.dinamic.tempate.p1453db;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.database.sqlite.SQLiteStatement;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import android.util.LruCache;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.dinamic.tempate.p1453db.Entry;
import java.io.File;

/* JADX INFO: loaded from: classes6.dex */
public class FileCache {
    private static final String ID_WHERE = "_id=?";
    private static final int LRU_CAPACITY = 4;
    private static final int MAX_DELETE_COUNT = 16;
    private static final String QUERY_WHERE = "hash_code=? AND tag=?";
    private static final String TABLE_NAME = "file_cache";
    private static final String TAG = "FileCache";
    private long mCapacity;
    private DatabaseHelper mDbHelper;
    private final LruCache<String, CacheEntry> mEntryMap;
    private boolean mInitialized;
    private File mRootDir;
    private long mTotalBytes;
    private OnDeleteFileListener onDeleteFileListener;
    private static final String[] PROJECTION_SIZE_SUM = {String.format("sum(%s)", "size")};
    private static final String[] FREE_SPACE_PROJECTION = {"_id", "filename", "tag", "size"};
    private static final String FREE_SPACE_ORDER_BY = String.format("%s ASC", "last_access");

    public interface OnDeleteFileListener {
        void afterDeleteFile();

        void beforeDeleteFile(File file);
    }

    public static final class CacheEntry {
        public File cacheFile;

        /* JADX INFO: renamed from: id */
        private long f71221id;
        public String tag;

        private CacheEntry(long j, String str, File file) {
            this.f71221id = j;
            this.tag = str;
            this.cacheFile = file;
        }
    }

    public static void deleteFiles(Context context, File file, String str) {
        try {
            context.getDatabasePath(str).delete();
            File[] fileArrListFiles = file.listFiles();
            if (fileArrListFiles == null) {
                return;
            }
            for (File file2 : fileArrListFiles) {
                if (file2.isFile()) {
                    file2.delete();
                }
            }
        } catch (Throwable th) {
            Log.w(TAG, "cannot reset database", th);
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
        this.mDbHelper = new DatabaseHelper(context, str);
    }

    public void setOnDeleteFileListener(OnDeleteFileListener onDeleteFileListener) {
        this.onDeleteFileListener = onDeleteFileListener;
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
                } else {
                    this.mTotalBytes += fileEntry.size;
                }
                FileEntry.SCHEMA.insertOrReplace(this.mDbHelper.getWritableDatabase(), fileEntry);
                if (this.mTotalBytes > this.mCapacity) {
                    freeSomeSpaceIfNeed(16);
                }
            } catch (Throwable th) {
                throw th;
            }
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
                    updateLastAccess(cacheEntry.f71221id);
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
                CacheEntry cacheEntry2 = new CacheEntry(fileEntryQueryDatabase.f71219id, str, new File(this.mRootDir, fileEntryQueryDatabase.filename));
                if (!cacheEntry2.cacheFile.isFile()) {
                    try {
                        this.mDbHelper.getWritableDatabase().delete(TABLE_NAME, ID_WHERE, new String[]{String.valueOf(fileEntryQueryDatabase.f71219id)});
                        this.mTotalBytes -= fileEntryQueryDatabase.size;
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

    private FileEntry queryDatabase(String str) {
        Cursor cursorQuery;
        EntrySchema entrySchema;
        String[] strArr = {String.valueOf(Utils.crc64Long(str)), str};
        try {
            SQLiteDatabase readableDatabase = this.mDbHelper.getReadableDatabase();
            entrySchema = FileEntry.SCHEMA;
            cursorQuery = readableDatabase.query(TABLE_NAME, entrySchema.getProjection(), QUERY_WHERE, strArr, null, null, null);
        } catch (Throwable th) {
            th = th;
            cursorQuery = null;
        }
        try {
            if (cursorQuery.moveToNext()) {
                FileEntry fileEntry = new FileEntry();
                entrySchema.cursorToObject(cursorQuery, fileEntry);
                updateLastAccess(fileEntry.f71219id);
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
        if (Build.VERSION.SDK_INT == 29) {
            try {
                updateWithOnConflict(this.mDbHelper.getWritableDatabase(), TABLE_NAME, ID_WHERE, String.valueOf(j));
                return;
            } catch (Throwable th) {
                Log.e(TAG, "sdk int 29 update db exception", th);
                return;
            }
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("last_access", Long.valueOf(System.currentTimeMillis()));
        try {
            this.mDbHelper.getWritableDatabase().update(TABLE_NAME, contentValues, ID_WHERE, new String[]{String.valueOf(j)});
        } catch (Throwable th2) {
            Log.e(TAG, "update db exception", th2);
        }
    }

    private int updateWithOnConflict(SQLiteDatabase sQLiteDatabase, String str, String str2, String str3) {
        sQLiteDatabase.acquireReference();
        try {
            StringBuilder sb = new StringBuilder(120);
            sb.append("UPDATE ");
            sb.append(str);
            sb.append(" SET ");
            sb.append("last_access=?");
            if (!TextUtils.isEmpty(str2)) {
                sb.append(" WHERE ");
                sb.append(str2);
            }
            SQLiteStatement sQLiteStatementCompileStatement = sQLiteDatabase.compileStatement(sb.toString());
            sQLiteStatementCompileStatement.bindLong(1, System.currentTimeMillis());
            sQLiteStatementCompileStatement.bindString(2, str3);
            try {
                int iExecuteUpdateDelete = sQLiteStatementCompileStatement.executeUpdateDelete();
                sQLiteDatabase.releaseReference();
                return iExecuteUpdateDelete;
            } finally {
                sQLiteStatementCompileStatement.close();
            }
        } catch (Throwable th) {
            sQLiteDatabase.releaseReference();
            throw th;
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
        Cursor cursorQuery = null;
        try {
            cursorQuery = this.mDbHelper.getReadableDatabase().query(TABLE_NAME, PROJECTION_SIZE_SUM, null, null, null, null, null);
            if (cursorQuery.moveToNext()) {
                this.mTotalBytes = cursorQuery.getLong(0);
            }
        } catch (Throwable th) {
            try {
                Log.e(TAG, "query total bytes exception", th);
                if (cursorQuery != null) {
                }
            } catch (Throwable th2) {
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                throw th2;
            }
        }
        cursorQuery.close();
        if (this.mTotalBytes > this.mCapacity) {
            freeSomeSpaceIfNeed(16);
        }
    }

    private void freeSomeSpaceIfNeed(int i) {
        Cursor cursorQuery = this.mDbHelper.getReadableDatabase().query(TABLE_NAME, FREE_SPACE_PROJECTION, null, null, null, null, FREE_SPACE_ORDER_BY);
        while (i > 0) {
            try {
                if (this.mTotalBytes <= this.mCapacity || !cursorQuery.moveToNext()) {
                    break;
                }
                long j = cursorQuery.getLong(0);
                String string = cursorQuery.getString(1);
                String string2 = cursorQuery.getString(2);
                long j2 = cursorQuery.getLong(3);
                synchronized (this.mEntryMap) {
                    try {
                        if (this.mEntryMap.get(string2) == null) {
                            i--;
                            if (deleteFileAndCallListener(new File(this.mRootDir, string))) {
                                this.mTotalBytes -= j2;
                                this.mDbHelper.getWritableDatabase().delete(TABLE_NAME, ID_WHERE, new String[]{String.valueOf(j)});
                            } else {
                                Log.w(TAG, "unable to delete file: " + string);
                            }
                        }
                    } finally {
                    }
                }
            } catch (Throwable th) {
                cursorQuery.close();
                throw th;
            }
        }
        cursorQuery.close();
    }

    private boolean deleteFileAndCallListener(File file) {
        if (file == null) {
            return true;
        }
        OnDeleteFileListener onDeleteFileListener = this.onDeleteFileListener;
        if (onDeleteFileListener != null) {
            try {
                onDeleteFileListener.beforeDeleteFile(file);
            } catch (Throwable th) {
                Log.e(TAG, "before delete file action exception", th);
            }
        }
        boolean zDelete = file.delete();
        OnDeleteFileListener onDeleteFileListener2 = this.onDeleteFileListener;
        if (onDeleteFileListener2 == null) {
            return zDelete;
        }
        try {
            onDeleteFileListener2.afterDeleteFile();
            return zDelete;
        } catch (Throwable th2) {
            Log.e(TAG, "after delete file action exception", th2);
            return zDelete;
        }
    }

    @Entry.Table(FileCache.TABLE_NAME)
    public static class FileEntry extends Entry {
        public static final EntrySchema SCHEMA;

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

        static {
            EntrySchema entrySchema = new EntrySchema(FileEntry.class);
            SCHEMA = entrySchema;
            entrySchema.init(FileEntry.class);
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
