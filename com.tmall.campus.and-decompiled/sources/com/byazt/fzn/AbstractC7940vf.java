package com.byazt.fzn;

import android.content.ContentValues;
import android.database.sqlite.SQLiteDatabase;
import com.alibaba.wireless.security.SecExceptionCode;
import com.byazt.aze.C7132fo;
import com.byazt.p505ln.C8826qa;
import com.byazt.p675tg.InterfaceC10114vf;
import com.taobao.android.dinamicx.view.richtext.node.TextNode;
import java.util.HashMap;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: renamed from: com.byazt.fzn.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, SecExceptionCode.SEC_ERROR_STA_UNKNOWN_ERROR, 16})
public abstract class AbstractC7940vf<T> {

    /* JADX INFO: renamed from: a */
    public final String f34024a;

    /* JADX INFO: renamed from: vf */
    public final String f34025vf = "_id";

    /* JADX INFO: renamed from: vf */
    public abstract ContentValues mo35198vf(T t);

    /* JADX INFO: renamed from: vf */
    public abstract HashMap<String, String> mo35199vf();

    public AbstractC7940vf(String str) {
        this.f34024a = str;
    }

    /* JADX INFO: renamed from: vf */
    public void m35201vf(SQLiteDatabase sQLiteDatabase) {
        try {
            StringBuilder sb = new StringBuilder();
            sb.append("CREATE TABLE ");
            sb.append(this.f34024a);
            sb.append(" (_id INTEGER PRIMARY KEY AUTOINCREMENT, ");
            HashMap<String, String> mapMo35199vf = mo35199vf();
            if (mapMo35199vf != null) {
                for (String str : mapMo35199vf.keySet()) {
                    sb.append(str);
                    sb.append(TextNode.PADDING_TEXT);
                    sb.append(mapMo35199vf.get(str));
                    sb.append(SymbolExpUtil.SYMBOL_COMMA);
                }
                sb.delete(sb.length() - 1, sb.length());
                sb.append(")");
                sQLiteDatabase.execSQL(sb.toString());
            }
        } catch (Exception e) {
            C8826qa.m41139vf(e);
        }
    }

    public void insert(SQLiteDatabase sQLiteDatabase, T t) {
        if (sQLiteDatabase == null || t == null) {
            return;
        }
        try {
            sQLiteDatabase.insert(this.f34024a, null, mo35198vf(t));
        } catch (Exception e) {
            C7132fo.m29143a(e);
        }
    }
}
