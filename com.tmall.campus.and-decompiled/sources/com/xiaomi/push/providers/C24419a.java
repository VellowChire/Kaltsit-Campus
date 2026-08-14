package com.xiaomi.push.providers;

import android.content.Context;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import com.taobao.android.dinamicx.view.richtext.node.TextNode;
import com.xiaomi.channel.commonutils.logger.AbstractC24090b;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: renamed from: com.xiaomi.push.providers.a */
/* JADX INFO: loaded from: classes8.dex */
public class C24419a extends SQLiteOpenHelper {

    /* JADX INFO: renamed from: a */
    public static int f77801a = 1;

    /* JADX INFO: renamed from: a */
    public static final Object f77802a = new Object();

    /* JADX INFO: renamed from: a */
    public static final String[] f77803a = {"package_name", "TEXT", "message_ts", " LONG DEFAULT 0 ", "bytes", " LONG DEFAULT 0 ", "network_type", " INT DEFAULT -1 ", "rcv", " INT DEFAULT -1 ", "imsi", "TEXT"};

    public C24419a(Context context) {
        super(context, "traffic.db", (SQLiteDatabase.CursorFactory) null, f77801a);
    }

    /* JADX INFO: renamed from: a */
    public final void m85872a(SQLiteDatabase sQLiteDatabase) {
        StringBuilder sb = new StringBuilder("CREATE TABLE traffic(_id INTEGER  PRIMARY KEY ,");
        int i = 0;
        while (true) {
            String[] strArr = f77803a;
            if (i >= strArr.length - 1) {
                sb.append(");");
                sQLiteDatabase.execSQL(sb.toString());
                return;
            }
            if (i != 0) {
                sb.append(SymbolExpUtil.SYMBOL_COMMA);
            }
            sb.append(strArr[i]);
            sb.append(TextNode.PADDING_TEXT);
            sb.append(strArr[i + 1]);
            i += 2;
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) {
        synchronized (f77802a) {
            try {
                m85872a(sQLiteDatabase);
            } catch (SQLException e) {
                AbstractC24090b.m83713a(e);
            }
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
    }
}
