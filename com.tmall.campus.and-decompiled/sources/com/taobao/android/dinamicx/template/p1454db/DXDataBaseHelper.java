package com.taobao.android.dinamicx.template.p1454db;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.database.sqlite.SQLiteStatement;
import android.text.TextUtils;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.dinamicx.DXError;
import com.taobao.android.dinamicx.exception.DXExceptionUtil;
import com.taobao.android.dinamicx.monitor.DXAppMonitor;
import com.taobao.android.dinamicx.monitor.DXMonitorConstant;
import com.taobao.android.dinamicx.template.download.DXTemplateItem;
import com.taobao.android.dinamicx.template.download.DXTemplatePackageInfo;
import com.taobao.android.dinamicx.template.p1454db.DXFileDataBaseEntry;
import com.taobao.android.dinamicx.template.utils.DXTemplateNamePathUtil;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: loaded from: classes6.dex */
@Keep
public class DXDataBaseHelper {
    private static final String DELETE_SQL = "delete from template_info where biz_type=? AND name=? AND version=?";
    private static final String INSERT_PRE_DOWNLOAD_SQL = "insert or replace into template_info(biz_type,name,version,main_path,style_files,url,extra_2) values(?,?,?,?,?,?,?)";
    private static final String INSERT_SQL = "insert or replace into template_info(biz_type,name,version,main_path,style_files,url) values(?,?,?,?,?,?)";
    private static final String ORDER_BY = "version desc";
    private static final String PRE_DOWNLOAD = "1";
    private static final String[] QUERY_COLUMNS = {DXFileDataBaseEntry.Columns.BIZ_TYPE, "name", "version", DXFileDataBaseEntry.Columns.MAIN_PATH, DXFileDataBaseEntry.Columns.STYLE_FILES, "url", DXFileDataBaseEntry.Columns.EXTRA_2};
    private static final String[] QUERY_COLUMNS_WITH_DIRTY = {DXFileDataBaseEntry.Columns.BIZ_TYPE, "name", "version", DXFileDataBaseEntry.Columns.MAIN_PATH, DXFileDataBaseEntry.Columns.STYLE_FILES, "url", DXFileDataBaseEntry.Columns.EXTRA_1, DXFileDataBaseEntry.Columns.EXTRA_2};
    private static final String QUERY_WHERE = "biz_type=? AND name=?";
    private static final String QUERY_WHERE_DEL = "biz_type=? AND name=? AND version=?";
    private static final String TABLE_NAME = "template_info";
    private static final String TAG = "DXDataBaseHelper";
    private static final String UPDATE_DIRTY_SQL = "update template_info set extra_1='true' where biz_type=? AND name=? AND version=?";
    private DataBaseHelperManager mDbHelper;

    public DXDataBaseHelper(Context context, String str, String str2) {
        this.mDbHelper = new DataBaseHelperManager(context, str, str2);
    }

    public void store(String str, List<DXTemplateItem> list) {
        if (TextUtils.isEmpty(str) || list == null || list.isEmpty()) {
            return;
        }
        SQLiteDatabase writableDatabase = this.mDbHelper.getWritableDatabase();
        if (writableDatabase == null || !writableDatabase.isOpen()) {
            trackError(str, DXMonitorConstant.DX_MONITOR_DB_STORE, (DXTemplateItem) null, DXError.DX_DB_STORE_ERROR, "SQLiteDatabase = null");
        } else {
            try {
                SQLiteStatement sQLiteStatementCompileStatement = writableDatabase.compileStatement(INSERT_SQL);
                writableDatabase.beginTransaction();
                boolean z = true;
                for (DXTemplateItem dXTemplateItem : list) {
                    DXTemplatePackageInfo dXTemplatePackageInfo = dXTemplateItem.packageInfo;
                    if (dXTemplatePackageInfo == null || TextUtils.isEmpty(dXTemplatePackageInfo.mainFilePath) || !insertOrReplaceItem(sQLiteStatementCompileStatement, str, dXTemplateItem)) {
                        z = false;
                    }
                }
                if (z) {
                    writableDatabase.setTransactionSuccessful();
                }
                writableDatabase.endTransaction();
            } catch (Throwable th) {
                trackError(str, DXMonitorConstant.DX_MONITOR_DB_STORE, (DXTemplateItem) null, DXError.DX_DB_STORE_ERROR, th);
            }
        }
        this.mDbHelper.closeDatabase();
    }

    public void store(String str, DXTemplateItem dXTemplateItem) {
        DXTemplatePackageInfo dXTemplatePackageInfo;
        SQLiteStatement sQLiteStatementCompileStatement;
        if (TextUtils.isEmpty(str) || dXTemplateItem == null || (dXTemplatePackageInfo = dXTemplateItem.packageInfo) == null || TextUtils.isEmpty(dXTemplatePackageInfo.mainFilePath)) {
            return;
        }
        SQLiteDatabase writableDatabase = this.mDbHelper.getWritableDatabase();
        if (writableDatabase == null || !writableDatabase.isOpen()) {
            trackError(str, DXMonitorConstant.DX_MONITOR_DB_STORE, dXTemplateItem, DXError.DX_DB_STORE_ERROR, "SQLiteDatabase = null");
        } else {
            try {
                if (dXTemplateItem.isPreDownload) {
                    sQLiteStatementCompileStatement = writableDatabase.compileStatement(INSERT_PRE_DOWNLOAD_SQL);
                } else {
                    sQLiteStatementCompileStatement = writableDatabase.compileStatement(INSERT_SQL);
                }
                insertOrReplaceItem(sQLiteStatementCompileStatement, str, dXTemplateItem);
            } catch (Throwable th) {
                trackError(str, DXMonitorConstant.DX_MONITOR_DB_STORE, dXTemplateItem, DXError.DX_DB_STORE_ERROR, th);
            }
        }
        this.mDbHelper.closeDatabase();
    }

    private boolean insertOrReplaceItem(@NonNull SQLiteStatement sQLiteStatement, @NonNull String str, @NonNull DXTemplateItem dXTemplateItem) {
        bindString(sQLiteStatement, 1, str);
        bindString(sQLiteStatement, 2, dXTemplateItem.name);
        sQLiteStatement.bindLong(3, dXTemplateItem.version);
        bindString(sQLiteStatement, 4, dXTemplateItem.packageInfo.mainFilePath);
        bindString(sQLiteStatement, 5, changeMap2String(dXTemplateItem.packageInfo.subFilePathDict));
        bindString(sQLiteStatement, 6, dXTemplateItem.templateUrl);
        if (dXTemplateItem.isPreDownload) {
            bindString(sQLiteStatement, 7, "1");
        }
        return sQLiteStatement.executeInsert() > 0;
    }

    /* JADX WARN: Finally extract failed */
    public int getDbSize() {
        Cursor cursorRawQuery = null;
        try {
            cursorRawQuery = this.mDbHelper.getReadableDatabase().rawQuery("select * from template_info", null);
            cursorRawQuery.moveToFirst();
            int count = cursorRawQuery.getCount();
            cursorRawQuery.close();
            this.mDbHelper.closeDatabase();
            return count;
        } catch (Throwable th) {
            try {
                trackError("DinamicX_Db", DXMonitorConstant.DX_MONITOR_DB_QUERY, DXError.DX_DB_QUERY_ERROR, th);
                if (cursorRawQuery != null) {
                    cursorRawQuery.close();
                }
                this.mDbHelper.closeDatabase();
                return 0;
            } catch (Throwable th2) {
                if (cursorRawQuery != null) {
                    cursorRawQuery.close();
                }
                this.mDbHelper.closeDatabase();
                throw th2;
            }
        }
    }

    public LinkedList<DXTemplateItem> query(String str, DXTemplateItem dXTemplateItem) {
        SQLiteDatabase readableDatabase;
        String[] strArrSplit;
        int length;
        LinkedList<DXTemplateItem> linkedList = new LinkedList<>();
        String[] strArr = {str, dXTemplateItem.name};
        Cursor cursorQuery = null;
        try {
            readableDatabase = this.mDbHelper.getReadableDatabase();
        } catch (Throwable th) {
            try {
                trackError(str, DXMonitorConstant.DX_MONITOR_DB_QUERY, dXTemplateItem, DXError.DX_DB_QUERY_ERROR, th);
                if (0 != 0) {
                }
            } finally {
                if (0 != 0) {
                    cursorQuery.close();
                }
                this.mDbHelper.closeDatabase();
            }
        }
        if (readableDatabase == null) {
            trackError(str, DXMonitorConstant.DX_MONITOR_DB_QUERY, dXTemplateItem, DXError.DX_DB_QUERY_ERROR, "SQLiteDatabase = null");
            this.mDbHelper.closeDatabase();
            return linkedList;
        }
        cursorQuery = readableDatabase.query(TABLE_NAME, QUERY_COLUMNS, QUERY_WHERE, strArr, null, null, ORDER_BY);
        if (cursorQuery != null) {
            while (cursorQuery.moveToNext()) {
                DXTemplateItem dXTemplateItem2 = new DXTemplateItem();
                dXTemplateItem2.packageInfo = new DXTemplatePackageInfo();
                dXTemplateItem2.name = dXTemplateItem.name;
                dXTemplateItem2.version = cursorQuery.getLong(2);
                dXTemplateItem2.packageInfo.mainFilePath = cursorQuery.getString(3);
                String string = cursorQuery.getString(4);
                if (!TextUtils.isEmpty(string) && (length = (strArrSplit = string.split(SymbolExpUtil.SYMBOL_COMMA)).length) > 1 && length % 2 == 0) {
                    dXTemplateItem2.packageInfo.initSubFilePathDict();
                    for (int i = 0; i < length; i += 2) {
                        dXTemplateItem2.packageInfo.subFilePathDict.put(strArrSplit[i], strArrSplit[i + 1]);
                    }
                }
                dXTemplateItem2.templateUrl = cursorQuery.getString(5);
                dXTemplateItem2.isPreDownload = "true".equals(cursorQuery.getString(6));
                linkedList.addFirst(dXTemplateItem2);
            }
        }
        return linkedList;
    }

    public boolean queryTemplateExist(String str, DXTemplateItem dXTemplateItem) {
        SQLiteDatabase readableDatabase;
        String[] strArr = {str, dXTemplateItem.name, String.valueOf(dXTemplateItem.version)};
        boolean z = false;
        Cursor cursorQuery = null;
        try {
            readableDatabase = this.mDbHelper.getReadableDatabase();
        } catch (Throwable th) {
            try {
                trackError(str, DXMonitorConstant.DX_MONITOR_DB_QUERY, dXTemplateItem, DXError.DX_DB_QUERY_ERROR, th);
                if (0 != 0) {
                }
            } finally {
                if (0 != 0) {
                    cursorQuery.close();
                }
                this.mDbHelper.closeDatabase();
            }
        }
        if (readableDatabase == null) {
            trackError(str, DXMonitorConstant.DX_MONITOR_DB_QUERY, dXTemplateItem, DXError.DX_DB_QUERY_ERROR, "SQLiteDatabase = null");
            this.mDbHelper.closeDatabase();
            return false;
        }
        cursorQuery = readableDatabase.query(TABLE_NAME, QUERY_COLUMNS, QUERY_WHERE_DEL, strArr, null, null, ORDER_BY);
        if (cursorQuery != null && cursorQuery.getCount() > 0) {
            z = true;
        }
        return z;
    }

    public LinkedList<DXTemplateItem> queryWithDirtyColumn(String str, DXTemplateItem dXTemplateItem) {
        Throwable th;
        SQLiteDatabase readableDatabase;
        String[] strArrSplit;
        int length;
        LinkedList<DXTemplateItem> linkedList = new LinkedList<>();
        String[] strArr = {str, dXTemplateItem.name};
        Cursor cursor = null;
        try {
            readableDatabase = this.mDbHelper.getReadableDatabase();
        } catch (Throwable th2) {
            th = th2;
        }
        if (readableDatabase == null) {
            trackError(str, DXMonitorConstant.DX_MONITOR_DB_QUERY, dXTemplateItem, DXError.DX_DB_QUERY_ERROR, "SQLiteDatabase = null");
            this.mDbHelper.closeDatabase();
            return linkedList;
        }
        Cursor cursorQuery = readableDatabase.query(TABLE_NAME, QUERY_COLUMNS_WITH_DIRTY, QUERY_WHERE, strArr, null, null, ORDER_BY);
        if (cursorQuery != null) {
            while (cursorQuery.moveToNext()) {
                try {
                    DXTemplateItem dXTemplateItem2 = new DXTemplateItem();
                    dXTemplateItem2.packageInfo = new DXTemplatePackageInfo();
                    dXTemplateItem2.name = dXTemplateItem.name;
                    dXTemplateItem2.version = cursorQuery.getLong(2);
                    dXTemplateItem2.packageInfo.mainFilePath = cursorQuery.getString(3);
                    String string = cursorQuery.getString(4);
                    if (!TextUtils.isEmpty(string) && (length = (strArrSplit = string.split(SymbolExpUtil.SYMBOL_COMMA)).length) > 1 && length % 2 == 0) {
                        dXTemplateItem2.packageInfo.initSubFilePathDict();
                        for (int i = 0; i < length; i += 2) {
                            dXTemplateItem2.packageInfo.subFilePathDict.put(strArrSplit[i], strArrSplit[i + 1]);
                        }
                    }
                    dXTemplateItem2.templateUrl = cursorQuery.getString(5);
                    dXTemplateItem2.isDirty = "true".equals(cursorQuery.getString(6));
                    dXTemplateItem2.isPreDownload = "true".equals(cursorQuery.getString(7));
                    linkedList.addFirst(dXTemplateItem2);
                } catch (Throwable th3) {
                    th = th3;
                    cursor = cursorQuery;
                    try {
                        trackError(str, DXMonitorConstant.DX_MONITOR_DB_QUERY, dXTemplateItem, DXError.DX_DB_QUERY_ERROR, th);
                        if (cursor != null) {
                            cursor.close();
                        }
                    } catch (Throwable th4) {
                        if (cursor != null) {
                            cursor.close();
                        }
                        this.mDbHelper.closeDatabase();
                        throw th4;
                    }
                }
            }
        }
        if (cursorQuery != null) {
            cursorQuery.close();
        }
        this.mDbHelper.closeDatabase();
        return linkedList;
    }

    public void delete(String str, DXTemplateItem dXTemplateItem) {
        if (TextUtils.isEmpty(str) || !DXTemplateNamePathUtil.isValid(dXTemplateItem)) {
            return;
        }
        try {
            String[] strArr = {str, dXTemplateItem.name, String.valueOf(dXTemplateItem.version)};
            SQLiteDatabase writableDatabase = this.mDbHelper.getWritableDatabase();
            if (writableDatabase != null) {
                writableDatabase.delete(TABLE_NAME, QUERY_WHERE_DEL, strArr);
                this.mDbHelper.closeDatabase();
            }
        } catch (Throwable th) {
            trackError(str, DXMonitorConstant.DX_MONITOR_DB_DELETE, dXTemplateItem, DXError.DX_DB_DELETE_ERROR, th);
        }
    }

    public boolean delete(String str, List<DXTemplateItem> list) {
        return batchExecuteUpdateOrDelete(str, list, DELETE_SQL, DXMonitorConstant.DX_MONITOR_DB_DELETE, DXError.DX_DB_DELETE_ERROR);
    }

    public boolean updateTemplatesDirty(String str, List<DXTemplateItem> list) {
        return batchExecuteUpdateOrDelete(str, list, UPDATE_DIRTY_SQL, DXMonitorConstant.DX_MONITOR_DB_UPDATE, DXError.DX_DB_UPDATE_ERROR);
    }

    public boolean batchExecuteUpdateOrDelete(String str, List<DXTemplateItem> list, String str2, String str3, int i) {
        boolean z;
        boolean z2 = false;
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && list != null && !list.isEmpty()) {
            SQLiteDatabase writableDatabase = this.mDbHelper.getWritableDatabase();
            if (writableDatabase == null || !writableDatabase.isOpen()) {
                trackError(str, str3, (DXTemplateItem) null, i, "SQLiteDatabase = null");
            } else {
                try {
                    SQLiteStatement sQLiteStatementCompileStatement = writableDatabase.compileStatement(str2);
                    writableDatabase.beginTransaction();
                    loop0: while (true) {
                        z = true;
                        for (DXTemplateItem dXTemplateItem : list) {
                            try {
                                bindString(sQLiteStatementCompileStatement, 1, str);
                                bindString(sQLiteStatementCompileStatement, 2, dXTemplateItem.name);
                                sQLiteStatementCompileStatement.bindLong(3, dXTemplateItem.version);
                                if (sQLiteStatementCompileStatement.executeUpdateDelete() > 0) {
                                    break;
                                }
                                z = false;
                            } catch (Throwable th) {
                                th = th;
                                trackError(str, str3, (DXTemplateItem) null, i, th);
                                this.mDbHelper.closeDatabase();
                                return z2;
                            }
                        }
                    }
                    if (z) {
                        writableDatabase.setTransactionSuccessful();
                    }
                    writableDatabase.endTransaction();
                    z2 = z;
                } catch (Throwable th2) {
                    th = th2;
                }
            }
            this.mDbHelper.closeDatabase();
        }
        return z2;
    }

    private String changeMap2String(Map<String, String> map) {
        if (map != null && !map.isEmpty()) {
            StringBuilder sb = new StringBuilder();
            for (Map.Entry<String, String> entry : map.entrySet()) {
                sb.append(entry.getKey());
                sb.append(DinamicTokenizer.TokenCMA);
                sb.append(entry.getValue());
                sb.append(DinamicTokenizer.TokenCMA);
            }
            if (sb.length() > 0) {
                sb.deleteCharAt(sb.length() - 1);
                return sb.toString();
            }
        }
        return null;
    }

    public void deleteAll() {
        SQLiteDatabase writableDatabase = this.mDbHelper.getWritableDatabase();
        if (writableDatabase != null) {
            try {
                writableDatabase.execSQL("delete from template_info");
            } catch (Throwable th) {
                trackError("DinamicX_db", DXMonitorConstant.DX_MONITOR_DB_DELETE_ALL, DXError.DX_DB_DELETE_ALL_ERROR, th);
            }
        }
        this.mDbHelper.closeDatabase();
    }

    public void closeDatabase() {
        this.mDbHelper.closeDatabaseByEnd();
    }

    public void dropTable() {
        SQLiteDatabase writableDatabase = this.mDbHelper.getWritableDatabase();
        if (writableDatabase != null) {
            DXFileDataBaseEntry.SCHEMA.dropTables(writableDatabase);
        }
        this.mDbHelper.closeDatabase();
    }

    public final class DataBaseHelperManager {
        private String biztype;
        private SQLiteDatabase database;
        private DatabaseHelper helper;

        public void closeDatabase() {
        }

        public DataBaseHelperManager(Context context, String str, String str2) {
            this.database = null;
            DatabaseHelper databaseHelper = DXDataBaseHelper.this.new DatabaseHelper(context, str);
            this.helper = databaseHelper;
            this.biztype = str2;
            try {
                this.database = databaseHelper.getWritableDatabase();
            } catch (Throwable th) {
                DXDataBaseHelper.this.trackError(this.biztype, "DB_Open60025", DXError.DX_DB_OPEN_ERROR, th);
            }
        }

        public SQLiteDatabase getWritableDatabase() {
            if (this.database == null) {
                try {
                    this.database = this.helper.getWritableDatabase();
                } catch (Throwable th) {
                    DXDataBaseHelper.this.trackError(this.biztype, "DB_Open60026", DXError.DX_DB_OPEN_ERROR, th);
                }
            }
            return this.database;
        }

        public SQLiteDatabase getReadableDatabase() {
            if (this.database == null) {
                try {
                    this.database = this.helper.getReadableDatabase();
                } catch (Throwable th) {
                    DXDataBaseHelper.this.trackError(this.biztype, "DB_Open60027", DXError.DX_DB_OPEN_ERROR, th);
                }
            }
            return this.database;
        }

        public void closeDatabaseByEnd() {
            try {
                SQLiteDatabase sQLiteDatabase = this.database;
                if (sQLiteDatabase != null && sQLiteDatabase.isOpen()) {
                    this.database.close();
                }
            } finally {
                try {
                } finally {
                }
            }
        }
    }

    private void bindString(@NonNull SQLiteStatement sQLiteStatement, int i, String str) {
        if (str == null) {
            sQLiteStatement.bindNull(i);
        } else {
            sQLiteStatement.bindString(i, str);
        }
    }

    public final class DatabaseHelper extends SQLiteOpenHelper {
        static final int DATABASE_VERSION = 1;

        public DatabaseHelper(Context context, String str) {
            super(context, str, (SQLiteDatabase.CursorFactory) null, 1);
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onCreate(SQLiteDatabase sQLiteDatabase) {
            long jNanoTime = System.nanoTime();
            DXFileDataBaseEntry.SCHEMA.createTables(sQLiteDatabase);
            DXDataBaseHelper.this.trackerPerform(DXMonitorConstant.DX_MONITOR_DB_CREATE, System.nanoTime() - jNanoTime);
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
            DXFileDataBaseEntry.SCHEMA.dropTables(sQLiteDatabase);
            onCreate(sQLiteDatabase);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void trackError(String str, String str2, int i, Throwable th) {
        trackError(str, str2, (DXTemplateItem) null, i, th);
    }

    private void trackError(String str, String str2, DXTemplateItem dXTemplateItem, int i, Throwable th) {
        trackError(str, str2, dXTemplateItem, i, DXExceptionUtil.getStackTrace(th));
    }

    private void trackError(String str, String str2, DXTemplateItem dXTemplateItem, int i, String str3) {
        DXError dXError = new DXError(str);
        dXError.dxTemplateItem = dXTemplateItem;
        DXError.DXErrorInfo dXErrorInfo = new DXError.DXErrorInfo(DXMonitorConstant.DX_MONITOR_DB, str2, i);
        dXErrorInfo.reason = str3;
        ArrayList arrayList = new ArrayList();
        dXError.dxErrorInfoList = arrayList;
        arrayList.add(dXErrorInfo);
        DXAppMonitor.trackerError(dXError);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void trackerPerform(String str, long j) {
        DXAppMonitor.trackerPerform(2, "DinamicX_db", DXMonitorConstant.DX_MONITOR_DB, str, null, null, j, true);
    }
}
