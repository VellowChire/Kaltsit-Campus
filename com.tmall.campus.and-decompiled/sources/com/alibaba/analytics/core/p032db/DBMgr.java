package com.alibaba.analytics.core.p032db;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;
import com.alibaba.analytics.core.p032db.annotation.Column;
import com.alibaba.analytics.core.p032db.annotation.Ingore;
import com.alibaba.analytics.core.p032db.annotation.TableName;
import com.alibaba.analytics.utils.Logger;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.taobao.android.dinamicx.view.richtext.node.TextNode;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: loaded from: classes2.dex */
public class DBMgr {
    public String mDbName;
    public SqliteHelper mHelper;
    public HashMap<String, Boolean> mCheckdbMap = new HashMap<>();
    public HashMap<Class<?>, List<Field>> mClsFieldsMap = new HashMap<>();
    public HashMap<Field, String> mFieldNameMap = new HashMap<>();
    public HashMap<Class<?>, String> mClsTableNameMap = new HashMap<>();

    public DBMgr(Context context, String str) {
        this.mHelper = new SqliteHelper(context, str);
        this.mDbName = str;
    }

    public SQLiteDatabase getDB() {
        return this.mHelper.getWritableDatabase();
    }

    public synchronized List<? extends Entity> find(Class<? extends Entity> cls, String str, String str2, int i) {
        List<? extends Entity> arrayList;
        Object objValueOf;
        List<? extends Entity> list = Collections.EMPTY_LIST;
        if (cls == null) {
            return list;
        }
        String tablename = getTablename(cls);
        SQLiteDatabase sQLiteDatabaseCheckTableAvailable = checkTableAvailable(cls, tablename);
        if (sQLiteDatabaseCheckTableAvailable == null) {
            Logger.m1865d("DBMgr", "[find] db is null. tableName", tablename);
            return list;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("SELECT * FROM ");
        sb.append(tablename);
        sb.append(TextUtils.isEmpty(str) ? "" : " WHERE " + str);
        sb.append(TextUtils.isEmpty(str2) ? "" : " ORDER BY " + str2);
        sb.append(i <= 0 ? "" : " LIMIT " + i);
        String string = sb.toString();
        Logger.m1871sd("DBMgr", "sql", string);
        Cursor cursorRawQuery = null;
        try {
            cursorRawQuery = sQLiteDatabaseCheckTableAvailable.rawQuery(string, null);
            arrayList = new ArrayList<>();
        } catch (Throwable th) {
            th = th;
        }
        try {
            List<Field> allFields = getAllFields(cls);
            while (cursorRawQuery != null) {
                if (!cursorRawQuery.moveToNext()) {
                    break;
                }
                Entity entityNewInstance = cls.newInstance();
                for (int i2 = 0; i2 < allFields.size(); i2++) {
                    Field field = allFields.get(i2);
                    Class<?> type = field.getType();
                    String columnName = getColumnName(field);
                    int columnIndex = cursorRawQuery.getColumnIndex(columnName);
                    if (columnIndex != -1) {
                        if (type == Long.class || type == Long.TYPE) {
                            objValueOf = Long.valueOf(cursorRawQuery.getLong(columnIndex));
                        } else if (type == Integer.class || type == Integer.TYPE) {
                            objValueOf = Integer.valueOf(cursorRawQuery.getInt(columnIndex));
                        } else if (type == Double.TYPE || type == Double.class) {
                            objValueOf = Double.valueOf(cursorRawQuery.getDouble(columnIndex));
                        } else {
                            objValueOf = cursorRawQuery.getString(columnIndex);
                        }
                        try {
                            field.set(entityNewInstance, objValueOf);
                        } catch (Exception e) {
                            try {
                                if ((e instanceof IllegalArgumentException) && (objValueOf instanceof String)) {
                                    field.set(entityNewInstance, Boolean.valueOf((String) objValueOf));
                                }
                            } catch (Throwable unused) {
                            }
                        }
                    } else {
                        Logger.m1873w("DBMgr", "can not get field", columnName);
                    }
                }
                arrayList.add(entityNewInstance);
            }
        } catch (Throwable th2) {
            th = th2;
            list = arrayList;
            try {
                Logger.m1873w("DBMgr", "[get]", th);
                this.mHelper.closeCursor(cursorRawQuery);
                this.mHelper.closeWritableDatabase(sQLiteDatabaseCheckTableAvailable);
                arrayList = list;
            } finally {
                this.mHelper.closeCursor(cursorRawQuery);
                this.mHelper.closeWritableDatabase(sQLiteDatabaseCheckTableAvailable);
            }
        }
        return arrayList;
    }

    public void insert(Entity entity) {
        if (entity != null) {
            ArrayList arrayList = new ArrayList(1);
            arrayList.add(entity);
            insert(arrayList);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public synchronized void insert(List<? extends Entity> list) {
        SqliteHelper sqliteHelper;
        if (list != null) {
            if (list.size() != 0) {
                String tablename = getTablename(list.get(0).getClass());
                SQLiteDatabase sQLiteDatabaseCheckTableAvailable = checkTableAvailable(list.get(0).getClass(), tablename);
                if (sQLiteDatabaseCheckTableAvailable == null) {
                    Logger.m1873w("DBMgr", "[insert]can not get available db. tableName", tablename);
                    return;
                }
                Logger.m1865d("DBMgr", "entities.size", Integer.valueOf(list.size()));
                try {
                    try {
                        List<Field> allFields = getAllFields(list.get(0).getClass());
                        ContentValues contentValues = new ContentValues();
                        sQLiteDatabaseCheckTableAvailable.beginTransaction();
                        for (int i = 0; i < list.size(); i++) {
                            Entity entity = list.get(i);
                            for (int i2 = 0; i2 < allFields.size(); i2++) {
                                Field field = allFields.get(i2);
                                String columnName = getColumnName(field);
                                try {
                                    Object obj = field.get(entity);
                                    if (obj != null) {
                                        contentValues.put(columnName, obj + "");
                                    } else {
                                        contentValues.put(columnName, "");
                                    }
                                } catch (Exception e) {
                                    Logger.m1873w("DBMgr", "get field failed", e);
                                }
                            }
                            long j = entity._id;
                            if (j == -1) {
                                contentValues.remove("_id");
                                long jInsert = sQLiteDatabaseCheckTableAvailable.insert(tablename, null, contentValues);
                                if (jInsert != -1) {
                                    entity._id = jInsert;
                                }
                            } else {
                                sQLiteDatabaseCheckTableAvailable.update(tablename, contentValues, "_id=?", new String[]{String.valueOf(j)});
                            }
                            contentValues.clear();
                        }
                        try {
                            sQLiteDatabaseCheckTableAvailable.setTransactionSuccessful();
                        } catch (Exception unused) {
                        }
                        try {
                            sQLiteDatabaseCheckTableAvailable.endTransaction();
                        } catch (Exception unused2) {
                        }
                        sqliteHelper = this.mHelper;
                    } catch (Throwable unused3) {
                        sQLiteDatabaseCheckTableAvailable.setTransactionSuccessful();
                        try {
                            sQLiteDatabaseCheckTableAvailable.endTransaction();
                        } catch (Exception unused4) {
                        }
                        sqliteHelper = this.mHelper;
                        sqliteHelper.closeWritableDatabase(sQLiteDatabaseCheckTableAvailable);
                    }
                } catch (Exception unused5) {
                    sQLiteDatabaseCheckTableAvailable.endTransaction();
                    sqliteHelper = this.mHelper;
                    sqliteHelper.closeWritableDatabase(sQLiteDatabaseCheckTableAvailable);
                }
                sqliteHelper.closeWritableDatabase(sQLiteDatabaseCheckTableAvailable);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public synchronized int delete(List<? extends Entity> list) {
        SqliteHelper sqliteHelper;
        if (list != null) {
            if (list.size() != 0) {
                String tablename = getTablename(list.get(0).getClass());
                SQLiteDatabase sQLiteDatabaseCheckTableAvailable = checkTableAvailable(list.get(0).getClass(), tablename);
                if (sQLiteDatabaseCheckTableAvailable == null) {
                    Logger.m1865d("DBMgr", "[delete] db is null. tableName", tablename);
                    return 0;
                }
                try {
                    sQLiteDatabaseCheckTableAvailable.beginTransaction();
                    StringBuffer stringBuffer = new StringBuffer();
                    ArrayList arrayList = new ArrayList();
                    for (int i = 0; i < list.size(); i++) {
                        if (arrayList.size() > 0) {
                            stringBuffer.append(" OR ");
                        }
                        stringBuffer.append("_id=?");
                        arrayList.add(String.valueOf(list.get(i)._id));
                        if (arrayList.size() == 20) {
                            String[] strArr = new String[arrayList.size()];
                            arrayList.toArray(strArr);
                            long jDelete = sQLiteDatabaseCheckTableAvailable.delete(tablename, stringBuffer.toString(), strArr);
                            if (jDelete == arrayList.size()) {
                                Logger.m1865d("DBMgr", "delete success. DbName", this.mDbName, "tableName", tablename, "whereArgs size", Integer.valueOf(arrayList.size()), "ret size", Long.valueOf(jDelete));
                            } else {
                                Logger.m1865d("DBMgr", "delete fail. DbName", this.mDbName, "tableName", tablename, "whereArgs size", Integer.valueOf(arrayList.size()), "ret size", Long.valueOf(jDelete));
                            }
                            stringBuffer.delete(0, stringBuffer.length());
                            arrayList.clear();
                        }
                    }
                    if (arrayList.size() > 0) {
                        String[] strArr2 = new String[arrayList.size()];
                        arrayList.toArray(strArr2);
                        long jDelete2 = sQLiteDatabaseCheckTableAvailable.delete(tablename, stringBuffer.toString(), strArr2);
                        if (jDelete2 == arrayList.size()) {
                            Logger.m1865d("DBMgr", "delete success. DbName", this.mDbName, "tableName", tablename, "whereArgs size", Integer.valueOf(arrayList.size()), "ret size", Long.valueOf(jDelete2));
                        } else {
                            Logger.m1865d("DBMgr", "delete fail. DbName", this.mDbName, "tableName", tablename, "whereArgs size", Integer.valueOf(arrayList.size()), "ret size", Long.valueOf(jDelete2));
                        }
                    }
                    try {
                        sQLiteDatabaseCheckTableAvailable.setTransactionSuccessful();
                    } catch (Throwable unused) {
                    }
                    try {
                        sQLiteDatabaseCheckTableAvailable.endTransaction();
                    } catch (Throwable unused2) {
                    }
                    sqliteHelper = this.mHelper;
                } catch (Throwable th) {
                    try {
                        Logger.m1873w("DBMgr", "db delete error", th);
                        try {
                            sQLiteDatabaseCheckTableAvailable.setTransactionSuccessful();
                        } catch (Throwable unused3) {
                        }
                        try {
                            sQLiteDatabaseCheckTableAvailable.endTransaction();
                        } catch (Throwable unused4) {
                        }
                        sqliteHelper = this.mHelper;
                    } catch (Throwable th2) {
                        try {
                            sQLiteDatabaseCheckTableAvailable.setTransactionSuccessful();
                        } catch (Throwable unused5) {
                        }
                        try {
                            sQLiteDatabaseCheckTableAvailable.endTransaction();
                        } catch (Throwable unused6) {
                        }
                        this.mHelper.closeWritableDatabase(sQLiteDatabaseCheckTableAvailable);
                        throw th2;
                    }
                }
                sqliteHelper.closeWritableDatabase(sQLiteDatabaseCheckTableAvailable);
                return list.size();
            }
        }
        return 0;
    }

    public int delete(Entity entity) {
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(entity);
        return delete(arrayList);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public synchronized void update(List<? extends Entity> list) {
        SqliteHelper sqliteHelper;
        if (list != null) {
            if (list.size() != 0) {
                String tablename = getTablename(list.get(0).getClass());
                SQLiteDatabase sQLiteDatabaseCheckTableAvailable = checkTableAvailable(list.get(0).getClass(), tablename);
                if (sQLiteDatabaseCheckTableAvailable == null) {
                    Logger.m1865d("DBMgr", "[update] db is null. tableName", tablename);
                    return;
                }
                try {
                    try {
                        try {
                            sQLiteDatabaseCheckTableAvailable.beginTransaction();
                            List<Field> allFields = getAllFields(list.get(0).getClass());
                            for (int i = 0; i < list.size(); i++) {
                                ContentValues contentValues = new ContentValues();
                                for (int i2 = 0; i2 < allFields.size(); i2++) {
                                    Field field = allFields.get(i2);
                                    try {
                                        field.setAccessible(true);
                                        contentValues.put(getColumnName(field), field.get(list.get(i)) + "");
                                    } catch (Exception e) {
                                        e.printStackTrace();
                                    }
                                }
                                sQLiteDatabaseCheckTableAvailable.update(tablename, contentValues, "_id=?", new String[]{list.get(i)._id + ""});
                            }
                            try {
                                sQLiteDatabaseCheckTableAvailable.setTransactionSuccessful();
                            } catch (Exception unused) {
                            }
                            try {
                                sQLiteDatabaseCheckTableAvailable.endTransaction();
                            } catch (Exception unused2) {
                            }
                            sqliteHelper = this.mHelper;
                        } catch (Exception unused3) {
                            try {
                                sQLiteDatabaseCheckTableAvailable.endTransaction();
                            } catch (Exception unused4) {
                            }
                            sqliteHelper = this.mHelper;
                            sqliteHelper.closeWritableDatabase(sQLiteDatabaseCheckTableAvailable);
                        }
                    } catch (Throwable th) {
                        try {
                            sQLiteDatabaseCheckTableAvailable.setTransactionSuccessful();
                        } catch (Exception unused5) {
                        }
                        try {
                            sQLiteDatabaseCheckTableAvailable.endTransaction();
                        } catch (Exception unused6) {
                        }
                        this.mHelper.closeWritableDatabase(sQLiteDatabaseCheckTableAvailable);
                        throw th;
                    }
                } catch (Exception unused7) {
                    sQLiteDatabaseCheckTableAvailable.setTransactionSuccessful();
                    sQLiteDatabaseCheckTableAvailable.endTransaction();
                    sqliteHelper = this.mHelper;
                    sqliteHelper.closeWritableDatabase(sQLiteDatabaseCheckTableAvailable);
                }
                sqliteHelper.closeWritableDatabase(sQLiteDatabaseCheckTableAvailable);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public synchronized void updateLogPriority(List<? extends Entity> list) {
        SqliteHelper sqliteHelper;
        if (list != null) {
            if (list.size() != 0) {
                String tablename = getTablename(list.get(0).getClass());
                SQLiteDatabase sQLiteDatabaseCheckTableAvailable = checkTableAvailable(list.get(0).getClass(), tablename);
                if (sQLiteDatabaseCheckTableAvailable == null) {
                    Logger.m1865d("DBMgr", "[updateLogPriority] db is null. tableName", tablename);
                    return;
                }
                try {
                    try {
                        try {
                            sQLiteDatabaseCheckTableAvailable.beginTransaction();
                            List<Field> allFields = getAllFields(list.get(0).getClass());
                            for (int i = 0; i < list.size(); i++) {
                                ContentValues contentValues = new ContentValues();
                                for (int i2 = 0; i2 < allFields.size(); i2++) {
                                    Field field = allFields.get(i2);
                                    String columnName = getColumnName(field);
                                    if (columnName != null && columnName.equalsIgnoreCase(RemoteMessageConst.Notification.PRIORITY)) {
                                        try {
                                            field.setAccessible(true);
                                            contentValues.put(columnName, field.get(list.get(i)) + "");
                                            sQLiteDatabaseCheckTableAvailable.update(tablename, contentValues, "_id=?", new String[]{list.get(i)._id + ""});
                                            break;
                                        } catch (Exception e) {
                                            e.printStackTrace();
                                        }
                                    }
                                }
                            }
                            try {
                                sQLiteDatabaseCheckTableAvailable.setTransactionSuccessful();
                            } catch (Exception unused) {
                            }
                            try {
                                sQLiteDatabaseCheckTableAvailable.endTransaction();
                            } catch (Exception unused2) {
                            }
                            sqliteHelper = this.mHelper;
                        } catch (Exception unused3) {
                            try {
                                sQLiteDatabaseCheckTableAvailable.endTransaction();
                            } catch (Exception unused4) {
                            }
                            sqliteHelper = this.mHelper;
                            sqliteHelper.closeWritableDatabase(sQLiteDatabaseCheckTableAvailable);
                        }
                    } catch (Exception unused5) {
                        sQLiteDatabaseCheckTableAvailable.setTransactionSuccessful();
                        sQLiteDatabaseCheckTableAvailable.endTransaction();
                        sqliteHelper = this.mHelper;
                        sqliteHelper.closeWritableDatabase(sQLiteDatabaseCheckTableAvailable);
                    }
                    sqliteHelper.closeWritableDatabase(sQLiteDatabaseCheckTableAvailable);
                } catch (Throwable th) {
                    try {
                        sQLiteDatabaseCheckTableAvailable.setTransactionSuccessful();
                    } catch (Exception unused6) {
                    }
                    try {
                        sQLiteDatabaseCheckTableAvailable.endTransaction();
                    } catch (Exception unused7) {
                    }
                    this.mHelper.closeWritableDatabase(sQLiteDatabaseCheckTableAvailable);
                    throw th;
                }
            }
        }
    }

    public synchronized int delete(Class<? extends Entity> cls, String str, String[] strArr) {
        SqliteHelper sqliteHelper;
        int iDelete = 0;
        if (cls != null) {
            SQLiteDatabase sQLiteDatabaseCheckTableAvailable = checkTableAvailable(cls, getTablename(cls));
            if (sQLiteDatabaseCheckTableAvailable == null) {
                return 0;
            }
            try {
                iDelete = sQLiteDatabaseCheckTableAvailable.delete(getTablename(cls), str, strArr);
                sqliteHelper = this.mHelper;
            } catch (Throwable th) {
                try {
                    Logger.m1872w("DBMgr", th, new Object[0]);
                    sqliteHelper = this.mHelper;
                } catch (Throwable th2) {
                    this.mHelper.closeWritableDatabase(sQLiteDatabaseCheckTableAvailable);
                    throw th2;
                }
            }
            sqliteHelper.closeWritableDatabase(sQLiteDatabaseCheckTableAvailable);
        }
        return iDelete;
    }

    public String getTablename(Class<?> cls) {
        String strReplace;
        if (cls == null) {
            Logger.m1868e("DBMgr", "cls is null");
            return null;
        }
        if (this.mClsTableNameMap.containsKey(cls)) {
            return this.mClsTableNameMap.get(cls);
        }
        TableName tableName = (TableName) cls.getAnnotation(TableName.class);
        if (tableName != null && !TextUtils.isEmpty(tableName.value())) {
            strReplace = tableName.value();
        } else {
            strReplace = cls.getName().replace(".", "_");
        }
        this.mClsTableNameMap.put(cls, strReplace);
        return strReplace;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x009a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final SQLiteDatabase checkTableAvailable(Class<? extends Entity> cls, String str) {
        SQLiteDatabase writableDatabase = this.mHelper.getWritableDatabase();
        Boolean bool = Boolean.TRUE;
        if (this.mCheckdbMap.get(str) == null || !this.mCheckdbMap.get(str).booleanValue()) {
            bool = Boolean.FALSE;
        }
        if (cls != null && !bool.booleanValue() && writableDatabase != null) {
            List<Field> allFields = getAllFields(cls);
            ArrayList<Field> arrayList = new ArrayList<>();
            String str2 = " SELECT * FROM " + str + " LIMIT 0";
            if (allFields != null) {
                Cursor cursorRawQuery = null;
                try {
                    cursorRawQuery = writableDatabase.rawQuery(str2, null);
                } catch (Exception unused) {
                    Logger.m1865d("DBMgr", "has not create table", str);
                }
                boolean z = cursorRawQuery == null;
                for (int i = 0; i < allFields.size(); i++) {
                    Field field = allFields.get(i);
                    if (!"_id".equalsIgnoreCase(getColumnName(field)) && (z || (cursorRawQuery != null && cursorRawQuery.getColumnIndex(getColumnName(field)) == -1))) {
                        arrayList.add(field);
                    }
                }
                this.mHelper.closeCursor(cursorRawQuery);
                if (z) {
                    createTable(writableDatabase, str, arrayList);
                } else if (arrayList.size() > 0) {
                    updateTable(writableDatabase, str, arrayList);
                }
                this.mCheckdbMap.put(str, Boolean.TRUE);
            }
        }
        return writableDatabase;
    }

    public final void updateTable(SQLiteDatabase sQLiteDatabase, String str, ArrayList<Field> arrayList) {
        String str2 = "ALTER TABLE " + str + " ADD COLUMN ";
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < arrayList.size(); i++) {
            sb.append(str2);
            sb.append(getColumnName(arrayList.get(i)));
            sb.append(TextNode.PADDING_TEXT);
            sb.append(getSQLType(arrayList.get(i).getType()));
            String string = sb.toString();
            try {
                sQLiteDatabase.execSQL(string);
            } catch (Exception e) {
                Logger.m1873w("DBMgr", "update db error...", e);
            }
            sb.delete(0, string.length());
            Logger.m1865d("DBMgr", null, "excute sql:", string);
        }
    }

    public final void createTable(SQLiteDatabase sQLiteDatabase, String str, ArrayList<Field> arrayList) {
        StringBuilder sb = new StringBuilder();
        sb.append("CREATE TABLE IF NOT EXISTS " + str + " (_id INTEGER PRIMARY KEY AUTOINCREMENT ,");
        if (arrayList.size() > 0) {
            for (int i = 0; i < arrayList.size(); i++) {
                if (i != 0) {
                    sb.append(SymbolExpUtil.SYMBOL_COMMA);
                }
                Class<?> type = arrayList.get(i).getType();
                sb.append(TextNode.PADDING_TEXT);
                sb.append(getColumnName(arrayList.get(i)));
                sb.append(TextNode.PADDING_TEXT);
                sb.append(getSQLType(type));
                sb.append(TextNode.PADDING_TEXT);
                sb.append(getDefaultValue(type));
            }
        }
        sb.append(" );");
        String string = sb.toString();
        Logger.m1865d("DBMgr", "excute sql:", string);
        try {
            sQLiteDatabase.execSQL(string);
        } catch (Exception e) {
            Logger.m1873w("DBMgr", "create db error", e);
        }
    }

    public final String getSQLType(Class<?> cls) {
        if (cls == Long.TYPE || cls == Integer.TYPE || cls == Long.class) {
            return "INTEGER";
        }
        return "TEXT";
    }

    public synchronized int count(Class<? extends Entity> cls) {
        SqliteHelper sqliteHelper;
        int i = 0;
        if (cls == null) {
            return 0;
        }
        String tablename = getTablename(cls);
        SQLiteDatabase sQLiteDatabaseCheckTableAvailable = checkTableAvailable(cls, tablename);
        if (sQLiteDatabaseCheckTableAvailable != null) {
            Cursor cursorRawQuery = null;
            try {
                cursorRawQuery = sQLiteDatabaseCheckTableAvailable.rawQuery("SELECT count(*) FROM " + tablename, null);
                if (cursorRawQuery != null) {
                    cursorRawQuery.moveToFirst();
                    i = cursorRawQuery.getInt(0);
                }
                this.mHelper.closeCursor(cursorRawQuery);
                sqliteHelper = this.mHelper;
            } catch (Throwable th) {
                try {
                    if (Logger.isDebug()) {
                        Logger.m1868e("DBMgr", th.toString());
                    }
                    this.mHelper.closeCursor(cursorRawQuery);
                    sqliteHelper = this.mHelper;
                } catch (Throwable th2) {
                    this.mHelper.closeCursor(cursorRawQuery);
                    this.mHelper.closeWritableDatabase(sQLiteDatabaseCheckTableAvailable);
                    throw th2;
                }
            }
            sqliteHelper.closeWritableDatabase(sQLiteDatabaseCheckTableAvailable);
        } else {
            Logger.m1865d("DBMgr", "[count] db is null. tableName", tablename);
        }
        return i;
    }

    public synchronized void clear(Class<? extends Entity> cls) {
        if (cls == null) {
            return;
        }
        clear(getTablename(cls));
    }

    public synchronized void clear(String str) {
        if (str == null) {
            return;
        }
        try {
            SQLiteDatabase writableDatabase = this.mHelper.getWritableDatabase();
            if (writableDatabase != null) {
                writableDatabase.delete(str, null, null);
                this.mHelper.closeWritableDatabase(writableDatabase);
            }
        } catch (Exception e) {
            Logger.m1867e("delete db data", e, new Object[0]);
        }
    }

    public final List<Field> getAllFields(Class cls) {
        if (this.mClsFieldsMap.containsKey(cls)) {
            return this.mClsFieldsMap.get(cls);
        }
        List<Field> listEmptyList = Collections.emptyList();
        if (cls != null) {
            listEmptyList = new ArrayList<>();
            for (Field field : cls.getDeclaredFields()) {
                if (field.getAnnotation(Ingore.class) == null && !field.isSynthetic()) {
                    field.setAccessible(true);
                    listEmptyList.add(field);
                }
            }
            if (cls.getSuperclass() != null && cls.getSuperclass() != Object.class) {
                listEmptyList.addAll(getAllFields(cls.getSuperclass()));
            }
            this.mClsFieldsMap.put(cls, listEmptyList);
        }
        return listEmptyList;
    }

    public final String getColumnName(Field field) {
        String name;
        if (this.mFieldNameMap.containsKey(field)) {
            return this.mFieldNameMap.get(field);
        }
        Column column = (Column) field.getAnnotation(Column.class);
        if (column != null && !TextUtils.isEmpty(column.value())) {
            name = column.value();
        } else {
            name = field.getName();
        }
        this.mFieldNameMap.put(field, name);
        return name;
    }

    public final String getDefaultValue(Class cls) {
        if (cls == Long.TYPE || cls == Integer.TYPE || cls == Long.class) {
            return "default 0";
        }
        return "default \"\"";
    }
}
