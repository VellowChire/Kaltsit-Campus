package com.taobao.android.ultron.datamodel.cache.p1466db;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.ultron.datamodel.cache.p1466db.Entry;
import java.lang.reflect.Field;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes6.dex */
public final class EntrySchema {
    private static final String FULL_TEXT_INDEX_SUFFIX = "_fulltext";
    private static final String[] SQLITE_TYPES = {"TEXT", "INTEGER", "INTEGER", "INTEGER", "INTEGER", "REAL", "REAL", "NONE"};
    private static final String TAG = "EntrySchema";
    public static final int TYPE_BLOB = 7;
    public static final int TYPE_BOOLEAN = 1;
    public static final int TYPE_DOUBLE = 6;
    public static final int TYPE_FLOAT = 5;
    public static final int TYPE_INT = 3;
    public static final int TYPE_LONG = 4;
    public static final int TYPE_SHORT = 2;
    public static final int TYPE_STRING = 0;
    private final ColumnInfo[] mColumnInfo;
    private final boolean mHasFullTextIndex;
    private final String[] mProjection;
    private final String mTableName;

    public EntrySchema(Class<? extends Entry> cls) {
        ColumnInfo[] columnInfo = parseColumnInfo(cls);
        this.mTableName = parseTableName(cls);
        this.mColumnInfo = columnInfo;
        boolean z = false;
        String[] strArr = new String[0];
        if (columnInfo != null) {
            strArr = new String[columnInfo.length];
            boolean z2 = false;
            for (int i = 0; i != columnInfo.length; i++) {
                ColumnInfo columnInfo2 = columnInfo[i];
                strArr[i] = columnInfo2.name;
                if (columnInfo2.fullText) {
                    z2 = true;
                }
            }
            z = z2;
        }
        this.mProjection = strArr;
        this.mHasFullTextIndex = z;
    }

    public String getTableName() {
        return this.mTableName;
    }

    public String[] getProjection() {
        return this.mProjection;
    }

    private void logExecSql(SQLiteDatabase sQLiteDatabase, String str) {
        sQLiteDatabase.execSQL(str);
    }

    public <T extends Entry> T cursorToObject(Cursor cursor, T t) {
        int i;
        try {
        } catch (IllegalAccessException e) {
            throw new RuntimeException(e);
        }
        for (ColumnInfo columnInfo : this.mColumnInfo) {
            int i2 = columnInfo.projectionIndex;
            Field field = columnInfo.field;
            Object string = null;
            switch (columnInfo.type) {
                case 0:
                    if (!cursor.isNull(i2)) {
                        string = cursor.getString(i2);
                    }
                    field.set(t, string);
                    continue;
                    break;
                case 1:
                    short s = cursor.getShort(i2);
                    boolean z = true;
                    if (s != 1) {
                        z = false;
                    }
                    field.setBoolean(t, z);
                    continue;
                    break;
                case 2:
                    field.setShort(t, cursor.getShort(i2));
                    continue;
                    break;
                case 3:
                    field.setInt(t, cursor.getInt(i2));
                    continue;
                    break;
                case 4:
                    field.setLong(t, cursor.getLong(i2));
                    continue;
                    break;
                case 5:
                    field.setFloat(t, cursor.getFloat(i2));
                    continue;
                    break;
                case 6:
                    field.setDouble(t, cursor.getDouble(i2));
                    continue;
                    break;
                case 7:
                    if (!cursor.isNull(i2)) {
                        string = cursor.getBlob(i2);
                    }
                    field.set(t, string);
                    continue;
                    break;
                default:
                    continue;
                    break;
            }
            throw new RuntimeException(e);
        }
        return t;
    }

    public void objectToValues(Entry entry, ContentValues contentValues) {
        int i;
        try {
        } catch (IllegalAccessException e) {
            throw new RuntimeException(e);
        }
        for (ColumnInfo columnInfo : this.mColumnInfo) {
            String str = columnInfo.name;
            Field field = columnInfo.field;
            switch (columnInfo.type) {
                case 0:
                    contentValues.put(str, (String) field.get(entry));
                    continue;
                    break;
                case 1:
                    contentValues.put(str, Boolean.valueOf(field.getBoolean(entry)));
                    continue;
                    break;
                case 2:
                    contentValues.put(str, Short.valueOf(field.getShort(entry)));
                    continue;
                    break;
                case 3:
                    contentValues.put(str, Integer.valueOf(field.getInt(entry)));
                    continue;
                    break;
                case 4:
                    contentValues.put(str, Long.valueOf(field.getLong(entry)));
                    continue;
                    break;
                case 5:
                    contentValues.put(str, Float.valueOf(field.getFloat(entry)));
                    continue;
                    break;
                case 6:
                    contentValues.put(str, Double.valueOf(field.getDouble(entry)));
                    continue;
                    break;
                case 7:
                    contentValues.put(str, (byte[]) field.get(entry));
                    continue;
                    break;
                default:
                    continue;
                    break;
            }
            throw new RuntimeException(e);
        }
    }

    public long insertOrReplace(SQLiteDatabase sQLiteDatabase, Entry entry) {
        ContentValues contentValues = new ContentValues();
        objectToValues(entry, contentValues);
        if (entry.f71261id == 0) {
            contentValues.remove("_id");
        }
        long jReplace = sQLiteDatabase.replace(this.mTableName, "_id", contentValues);
        entry.f71261id = jReplace;
        return jReplace;
    }

    public void createTables(SQLiteDatabase sQLiteDatabase) {
        String str = this.mTableName;
        Utils.assertTrue(str != null);
        StringBuilder sb = new StringBuilder("CREATE TABLE ");
        sb.append(str);
        sb.append(" (_id INTEGER PRIMARY KEY AUTOINCREMENT");
        for (ColumnInfo columnInfo : this.mColumnInfo) {
            if (!columnInfo.isId()) {
                sb.append(DinamicTokenizer.TokenCMA);
                sb.append(columnInfo.name);
                sb.append(' ');
                sb.append(SQLITE_TYPES[columnInfo.type]);
                if (!TextUtils.isEmpty(columnInfo.defaultValue)) {
                    sb.append(" DEFAULT ");
                    sb.append(columnInfo.defaultValue);
                }
            }
        }
        sb.append(");");
        logExecSql(sQLiteDatabase, sb.toString());
        sb.setLength(0);
        for (ColumnInfo columnInfo2 : this.mColumnInfo) {
            if (columnInfo2.indexed) {
                sb.append("CREATE INDEX ");
                sb.append(str);
                sb.append("_index_");
                sb.append(columnInfo2.name);
                sb.append(" ON ");
                sb.append(str);
                sb.append(" (");
                sb.append(columnInfo2.name);
                sb.append(");");
                logExecSql(sQLiteDatabase, sb.toString());
                sb.setLength(0);
            }
        }
        if (this.mHasFullTextIndex) {
            String str2 = str + FULL_TEXT_INDEX_SUFFIX;
            sb.append("CREATE VIRTUAL TABLE ");
            sb.append(str2);
            sb.append(" USING FTS3 (_id INTEGER PRIMARY KEY");
            for (ColumnInfo columnInfo3 : this.mColumnInfo) {
                if (columnInfo3.fullText) {
                    String str3 = columnInfo3.name;
                    sb.append(DinamicTokenizer.TokenCMA);
                    sb.append(str3);
                    sb.append(" TEXT");
                }
            }
            sb.append(");");
            logExecSql(sQLiteDatabase, sb.toString());
            sb.setLength(0);
            StringBuilder sb2 = new StringBuilder("INSERT OR REPLACE INTO ");
            sb2.append(str2);
            sb2.append(" (_id");
            for (ColumnInfo columnInfo4 : this.mColumnInfo) {
                if (columnInfo4.fullText) {
                    sb2.append(DinamicTokenizer.TokenCMA);
                    sb2.append(columnInfo4.name);
                }
            }
            sb2.append(") VALUES (new._id");
            for (ColumnInfo columnInfo5 : this.mColumnInfo) {
                if (columnInfo5.fullText) {
                    sb2.append(",new.");
                    sb2.append(columnInfo5.name);
                }
            }
            sb2.append(");");
            String string = sb2.toString();
            sb.append("CREATE TRIGGER ");
            sb.append(str);
            sb.append("_insert_trigger AFTER INSERT ON ");
            sb.append(str);
            sb.append(" FOR EACH ROW BEGIN ");
            sb.append(string);
            sb.append("END;");
            logExecSql(sQLiteDatabase, sb.toString());
            sb.setLength(0);
            sb.append("CREATE TRIGGER ");
            sb.append(str);
            sb.append("_update_trigger AFTER UPDATE ON ");
            sb.append(str);
            sb.append(" FOR EACH ROW BEGIN ");
            sb.append(string);
            sb.append("END;");
            logExecSql(sQLiteDatabase, sb.toString());
            sb.setLength(0);
            sb.append("CREATE TRIGGER ");
            sb.append(str);
            sb.append("_delete_trigger AFTER DELETE ON ");
            sb.append(str);
            sb.append(" FOR EACH ROW BEGIN DELETE FROM ");
            sb.append(str2);
            sb.append(" WHERE _id = old._id; END;");
            logExecSql(sQLiteDatabase, sb.toString());
            sb.setLength(0);
        }
    }

    public void dropTables(SQLiteDatabase sQLiteDatabase) {
        String str = this.mTableName;
        StringBuilder sb = new StringBuilder("DROP TABLE IF EXISTS ");
        sb.append(str);
        sb.append(DinamicTokenizer.TokenSEM);
        logExecSql(sQLiteDatabase, sb.toString());
        sb.setLength(0);
        if (this.mHasFullTextIndex) {
            sb.append("DROP TABLE IF EXISTS ");
            sb.append(str);
            sb.append(FULL_TEXT_INDEX_SUFFIX);
            sb.append(DinamicTokenizer.TokenSEM);
            logExecSql(sQLiteDatabase, sb.toString());
        }
    }

    public void deleteAll(SQLiteDatabase sQLiteDatabase) {
        logExecSql(sQLiteDatabase, "DELETE FROM " + this.mTableName + ";");
    }

    private String parseTableName(Class<?> cls) {
        Entry.Table table = (Entry.Table) cls.getAnnotation(Entry.Table.class);
        if (table == null) {
            return null;
        }
        return table.value();
    }

    private ColumnInfo[] parseColumnInfo(Class<?> cls) {
        ArrayList<ColumnInfo> arrayList = new ArrayList<>();
        while (cls != null) {
            parseColumnInfo(cls, arrayList);
            cls = cls.getSuperclass();
        }
        ColumnInfo[] columnInfoArr = new ColumnInfo[arrayList.size()];
        arrayList.toArray(columnInfoArr);
        return columnInfoArr;
    }

    private void parseColumnInfo(Class<?> cls, ArrayList<ColumnInfo> arrayList) {
        int i;
        int i2;
        Field[] declaredFields = cls.getDeclaredFields();
        for (int i3 = 0; i3 != declaredFields.length; i3++) {
            Field field = declaredFields[i3];
            Entry.Column column = (Entry.Column) field.getAnnotation(Entry.Column.class);
            if (column != null) {
                Class<?> type = field.getType();
                if (type == String.class) {
                    i2 = 0;
                } else {
                    if (type == Boolean.TYPE) {
                        i = 1;
                    } else if (type == Short.TYPE) {
                        i = 2;
                    } else if (type == Integer.TYPE) {
                        i = 3;
                    } else if (type == Long.TYPE) {
                        i = 4;
                    } else if (type == Float.TYPE) {
                        i = 5;
                    } else if (type == Double.TYPE) {
                        i = 6;
                    } else {
                        if (type != byte[].class) {
                            throw new IllegalArgumentException("Unsupported field type for column: " + type.getName());
                        }
                        i = 7;
                    }
                    i2 = i;
                }
                arrayList.add(new ColumnInfo(column.value(), i2, column.indexed(), column.fullText(), column.defaultValue(), field, arrayList.size()));
            }
        }
    }

    public static final class ColumnInfo {
        private static final String ID_KEY = "_id";
        public final String defaultValue;
        public final Field field;
        public final boolean fullText;
        public final boolean indexed;
        public final String name;
        public final int projectionIndex;
        public final int type;

        public ColumnInfo(String str, int i, boolean z, boolean z2, String str2, Field field, int i2) {
            this.name = str.toLowerCase();
            this.type = i;
            this.indexed = z;
            this.fullText = z2;
            this.defaultValue = str2;
            this.field = field;
            this.projectionIndex = i2;
            field.setAccessible(true);
        }

        public boolean isId() {
            return "_id".equals(this.name);
        }
    }
}
