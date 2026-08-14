package com.beizi.fusion;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.text.TextUtils;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.dinamicx.view.richtext.node.TextNode;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: renamed from: com.beizi.fusion.na */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC6433na implements InterfaceC6361la {

    /* JADX INFO: renamed from: a */
    private SQLiteDatabase f25425a;

    /* JADX INFO: renamed from: b */
    private final String f25426b = m23300g();

    /* JADX INFO: renamed from: c */
    private final List f25427c;

    /* JADX INFO: renamed from: d */
    private final Map f25428d;

    /* JADX INFO: renamed from: e */
    private final b f25429e;

    /* JADX INFO: renamed from: com.beizi.fusion.na$b */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class b extends SQLiteOpenHelper {
        /* JADX INFO: renamed from: a */
        private void m23321a(SQLiteDatabase sQLiteDatabase, Map map) {
            if (map == null || map.isEmpty()) {
                return;
            }
            AbstractC6556rm.m24192a("IBaseDbHelper", "建表..." + map.size());
            for (Map.Entry entry : map.entrySet()) {
                try {
                    InterfaceC6629ub interfaceC6629ub = (InterfaceC6629ub) ((Class) entry.getKey()).newInstance();
                    if (interfaceC6629ub.getColumns() != null) {
                        AbstractC6433na.this.m23293a(sQLiteDatabase, (String) entry.getValue(), interfaceC6629ub.getColumns());
                    }
                } catch (IllegalAccessException | InstantiationException e) {
                    AbstractC6556rm.m24193a(e);
                }
            }
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onCreate(SQLiteDatabase sQLiteDatabase) {
            AbstractC6556rm.m24192a("IBaseDbHelper", "数据库创建...");
            m23321a(sQLiteDatabase, AbstractC6433na.this.f25428d);
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
            AbstractC6556rm.m24192a("IBaseDbHelper", "数据库更新... old " + i + " new " + i2);
            if (i < i2) {
                m23321a(sQLiteDatabase, AbstractC6433na.this.f25428d);
            }
            AbstractC6433na.this.mo22627a(sQLiteDatabase, i, i2);
        }

        private b(Context context) {
            super(context, AbstractC6433na.this.f25426b, AbstractC6433na.this.m23319f(), AbstractC6433na.this.mo22629e());
            AbstractC6556rm.m24192a("IBaseDbHelper", "数据库版本 " + AbstractC6433na.this.mo22629e() + " 名称 " + AbstractC6433na.this.f25426b);
        }
    }

    public AbstractC6433na(Context context) {
        Context applicationContext = context.getApplicationContext();
        List listMo22626a = mo22626a();
        this.f25427c = listMo22626a;
        this.f25428d = m23292a(listMo22626a);
        b bVar = new b(applicationContext);
        this.f25429e = bVar;
        try {
            this.f25425a = bVar.getWritableDatabase();
        } catch (SQLException unused) {
        }
    }

    /* JADX INFO: renamed from: c */
    private boolean m23299c(InterfaceC6629ub interfaceC6629ub) {
        return (interfaceC6629ub == null || interfaceC6629ub.getContentValuesStruct() == null || interfaceC6629ub.getContentValuesStruct().size() <= 0) ? false : true;
    }

    /* JADX INFO: renamed from: g */
    private String m23300g() {
        StringBuilder sb = new StringBuilder();
        String strMo22628c = mo22628c();
        if (!TextUtils.isEmpty(strMo22628c) && strMo22628c.lastIndexOf(".") > 0) {
            strMo22628c = strMo22628c.substring(strMo22628c.lastIndexOf(".") + 1);
        }
        sb.append("scope_");
        sb.append(strMo22628c);
        sb.append("_");
        sb.append(".db");
        return sb.toString();
    }

    /* JADX INFO: renamed from: a */
    public abstract List mo22626a();

    /* JADX INFO: renamed from: c */
    public abstract String mo22628c();

    /* JADX INFO: renamed from: d */
    public void m23317d() {
        SQLiteDatabase sQLiteDatabase = this.f25425a;
        if (sQLiteDatabase != null) {
            sQLiteDatabase.endTransaction();
        }
    }

    /* JADX INFO: renamed from: e */
    public int mo22629e() {
        return 4;
    }

    /* JADX INFO: renamed from: e */
    public String m23318e(String str) {
        return String.format(" %s %s ? ", str, " < ");
    }

    /* JADX INFO: renamed from: f */
    public SQLiteDatabase.CursorFactory m23319f() {
        return null;
    }

    /* JADX INFO: renamed from: h */
    public void m23320h() {
        SQLiteDatabase sQLiteDatabase = this.f25425a;
        if (sQLiteDatabase != null) {
            sQLiteDatabase.setTransactionSuccessful();
        }
    }

    /* JADX INFO: renamed from: b */
    public String m23311b(Class cls) {
        return String.format("t_%s_%s", mo22628c(), cls.getSimpleName());
    }

    /* JADX INFO: renamed from: c */
    public synchronized int m23314c(Class cls) {
        return m23302a(cls, (String) null, (String[]) null, (String) null);
    }

    /* JADX INFO: renamed from: a */
    private Map m23292a(List list) {
        AbstractC6556rm.m24192a("IBaseDbHelper", "创建数据库映射..." + list.size());
        if (!list.isEmpty()) {
            HashMap map = new HashMap();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                Class cls = (Class) it.next();
                map.put(cls, m23311b(cls));
            }
            return map;
        }
        return new HashMap();
    }

    /* JADX INFO: renamed from: b */
    private boolean m23298b(InterfaceC6629ub interfaceC6629ub) {
        if (interfaceC6629ub != null) {
            return m23296a(interfaceC6629ub.getClass());
        }
        return false;
    }

    /* JADX INFO: renamed from: c */
    public String m23315c(String str) {
        return String.format("%s BETWEEN ? AND ? ", str);
    }

    /* JADX INFO: renamed from: d */
    public String m23316d(String str) {
        return String.format(" %s %s ? ", str, " = ");
    }

    /* JADX INFO: renamed from: b */
    public void m23313b() {
        SQLiteDatabase sQLiteDatabase = this.f25425a;
        if (sQLiteDatabase != null) {
            sQLiteDatabase.beginTransaction();
        }
    }

    /* JADX INFO: renamed from: b */
    public synchronized int m23310b(Class cls, long[] jArr) {
        if (jArr != null) {
            try {
                if (jArr.length > 0) {
                    String[] strArr = new String[jArr.length];
                    for (int i = 0; i < jArr.length; i++) {
                        strArr[i] = String.valueOf(jArr[i]);
                    }
                    return m23301a(cls, m23305a("id", jArr.length), strArr);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: a */
    private boolean m23296a(Class cls) {
        List list;
        return (this.f25425a == null || (list = this.f25427c) == null || !list.contains(cls)) ? false : true;
    }

    @Override // com.beizi.fusion.InterfaceC6361la
    /* JADX INFO: renamed from: a */
    public synchronized long mo22719a(InterfaceC6629ub interfaceC6629ub) {
        SQLiteDatabase sQLiteDatabase;
        if (m23298b(interfaceC6629ub) && m23299c(interfaceC6629ub) && (sQLiteDatabase = this.f25425a) != null) {
            return sQLiteDatabase.insert((String) this.f25428d.get(interfaceC6629ub.getClass()), null, interfaceC6629ub.getContentValuesStruct());
        }
        return -1L;
    }

    /* JADX INFO: renamed from: b */
    public String m23312b(String str) {
        return str + TextNode.PADDING_TEXT + "desc";
    }

    /* JADX INFO: renamed from: a */
    public int m23304a(Class cls, String[] strArr, String[] strArr2, List list) {
        if (!m23296a(cls) || list == null || list.isEmpty() || this.f25425a == null) {
            return 0;
        }
        ContentValues contentValues = new ContentValues();
        for (int i = 0; i < strArr.length; i++) {
            contentValues.put(strArr[i], strArr2[i]);
        }
        String str = "id IN (" + TextUtils.join(SymbolExpUtil.SYMBOL_COMMA, Collections.nCopies(list.size(), "?")) + ")";
        String[] strArr3 = new String[list.size()];
        for (int i2 = 0; i2 < list.size(); i2++) {
            strArr3[i2] = String.valueOf(list.get(i2));
        }
        return this.f25425a.update((String) this.f25428d.get(cls), contentValues, str, strArr3);
    }

    /* JADX INFO: renamed from: a */
    public synchronized int m23301a(Class cls, String str, String[] strArr) {
        SQLiteDatabase sQLiteDatabase;
        if (!m23296a(cls) || (sQLiteDatabase = this.f25425a) == null) {
            return -1;
        }
        return sQLiteDatabase.delete((String) this.f25428d.get(cls), str, strArr);
    }

    @Override // com.beizi.fusion.InterfaceC6361la
    /* JADX INFO: renamed from: a */
    public int mo22718a(Class cls, String str, String str2) {
        SQLiteDatabase sQLiteDatabase;
        if (!m23296a(cls) || (sQLiteDatabase = this.f25425a) == null) {
            return -1;
        }
        return sQLiteDatabase.delete((String) this.f25428d.get(cls), m23318e(str), new String[]{str2});
    }

    @Override // com.beizi.fusion.InterfaceC6361la
    /* JADX INFO: renamed from: a */
    public synchronized int mo22717a(Class cls, long j) {
        return m23301a(cls, m23316d("id"), new String[]{String.valueOf(j)});
    }

    /* JADX INFO: renamed from: a */
    public synchronized int m23303a(Class cls, long[] jArr) {
        if (jArr == null) {
            return -1;
        }
        if (jArr.length >= 2) {
            Arrays.sort(jArr);
            return m23301a(cls, m23315c("id"), new String[]{String.valueOf(jArr[0]), String.valueOf(jArr[jArr.length - 1])});
        }
        return m23310b(cls, jArr);
    }

    /* JADX INFO: renamed from: a */
    public synchronized long[] m23309a(Class cls, int i) {
        if (m23296a(cls) && this.f25425a != null) {
            try {
                Cursor cursorQuery = this.f25425a.query((String) this.f25428d.get(cls), new String[]{"id"}, null, null, null, null, null, String.valueOf(i));
                if (cursorQuery != null) {
                    try {
                        long[] jArr = new long[cursorQuery.getCount()];
                        int i2 = 0;
                        while (cursorQuery.moveToNext()) {
                            int i3 = i2 + 1;
                            jArr[i2] = cursorQuery.getLong(0);
                            i2 = i3;
                        }
                        cursorQuery.close();
                        return jArr;
                    } catch (Throwable th) {
                        try {
                            cursorQuery.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                        throw th;
                    }
                }
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
            } catch (SQLException unused) {
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public synchronized int m23302a(Class cls, String str, String[] strArr, String str2) {
        if (m23296a(cls) && this.f25425a != null) {
            try {
                Cursor cursorQuery = this.f25425a.query((String) this.f25428d.get(cls), new String[]{"id"}, str, strArr, null, null, str2, null);
                if (cursorQuery != null) {
                    try {
                        int count = cursorQuery.getCount();
                        cursorQuery.close();
                        return count;
                    } catch (Throwable th) {
                        try {
                            cursorQuery.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                        throw th;
                    }
                }
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
            } catch (SQLException unused) {
            }
        }
        return 0;
    }

    @Override // com.beizi.fusion.InterfaceC6361la
    /* JADX INFO: renamed from: a */
    public synchronized List mo22721a(Class cls, String str) {
        return m23307a(cls, null, null, null, str, -1);
    }

    /* JADX INFO: renamed from: a */
    public synchronized List m23306a(Class cls, String str, String[] strArr, String str2, int i) {
        return m23307a(cls, null, str, strArr, str2, i);
    }

    /* JADX INFO: renamed from: a */
    public synchronized List m23307a(Class cls, String[] strArr, String str, String[] strArr2, String str2, int i) {
        return m23308a(cls, strArr, str, strArr2, null, str2, null, i);
    }

    /* JADX INFO: renamed from: a */
    public synchronized List m23308a(Class cls, String[] strArr, String str, String[] strArr2, String str2, String str3, String str4, int i) {
        if (m23296a(cls) && this.f25425a != null) {
            try {
                Cursor cursorQuery = this.f25425a.query((String) this.f25428d.get(cls), strArr, str, strArr2, str2, str4, str3, i > 0 ? String.valueOf(i) : null);
                if (cursorQuery != null) {
                    try {
                        ArrayList arrayList = new ArrayList();
                        while (cursorQuery.moveToNext()) {
                            try {
                                InterfaceC6629ub interfaceC6629ub = (InterfaceC6629ub) cls.newInstance();
                                interfaceC6629ub.parseFromDb(cursorQuery);
                                arrayList.add(interfaceC6629ub);
                            } catch (IllegalAccessException | InstantiationException e) {
                                AbstractC6556rm.m24193a(e);
                            }
                        }
                        cursorQuery.close();
                        return arrayList;
                    } finally {
                    }
                } else if (cursorQuery != null) {
                    cursorQuery.close();
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
        return null;
    }

    @Override // com.beizi.fusion.InterfaceC6361la
    /* JADX INFO: renamed from: a */
    public String mo22720a(String str) {
        return str + TextNode.PADDING_TEXT + "asc";
    }

    /* JADX INFO: renamed from: a */
    public String m23305a(String str, int i) {
        StringBuilder sb = new StringBuilder(str + " IN ");
        sb.append("(");
        for (int i2 = 0; i2 < i; i2++) {
            sb.append("?");
            if (i2 < i - 1) {
                sb.append(SymbolExpUtil.SYMBOL_COMMA);
            }
        }
        sb.append(")");
        return sb.toString();
    }

    /* JADX INFO: renamed from: a */
    public void mo22627a(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        AbstractC6556rm.m24195b("IBaseDbHelper", "各自处理 " + i + TextNode.PADDING_TEXT + i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m23293a(SQLiteDatabase sQLiteDatabase, String str, String[] strArr) {
        if (m23295a(sQLiteDatabase, str)) {
            AbstractC6556rm.m24192a("IBaseDbHelper", "表 " + str + " 已存在, 不再创建");
            return;
        }
        if (sQLiteDatabase == null || strArr == null || strArr.length <= 0) {
            return;
        }
        try {
            AbstractC6556rm.m24192a("IBaseDbHelper", "表 " + str + " 创建中...");
            sQLiteDatabase.beginTransaction();
            StringBuilder sb = new StringBuilder();
            sb.append("create table ");
            sb.append(str);
            sb.append("(");
            sb.append("id");
            sb.append(" integer primary key autoincrement, ");
            for (String str2 : strArr) {
                sb.append(TextNode.PADDING_TEXT);
                sb.append(str2);
                sb.append(" nvarchar, ");
            }
            sb.setCharAt(sb.lastIndexOf(SymbolExpUtil.SYMBOL_COMMA), DinamicTokenizer.TokenRPR);
            sQLiteDatabase.execSQL(sb.toString());
            sQLiteDatabase.setTransactionSuccessful();
        } catch (Throwable th) {
            try {
                AbstractC6556rm.m24193a(th);
            } finally {
                sQLiteDatabase.endTransaction();
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private boolean m23295a(SQLiteDatabase sQLiteDatabase, String str) {
        boolean z = false;
        if (sQLiteDatabase != null) {
            Cursor cursorQuery = null;
            try {
                if (sQLiteDatabase.isOpen() && !TextUtils.isEmpty(str)) {
                    cursorQuery = sQLiteDatabase.query("sqlite_master", new String[]{"name"}, "type = ? and name = ?", new String[]{"table", str}, null, null, null);
                    if (cursorQuery != null) {
                        if (cursorQuery.getCount() > 0) {
                            z = true;
                        }
                    }
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                    return z;
                }
            } catch (Exception unused) {
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
            } catch (Throwable th) {
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                throw th;
            }
        }
        return false;
    }
}
