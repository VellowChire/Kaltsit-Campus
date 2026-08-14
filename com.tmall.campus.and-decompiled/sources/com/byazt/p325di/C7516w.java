package com.byazt.p325di;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import com.byazt.p376ft.InterfaceC7877i;
import com.byazt.p505ln.C8831vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p728vu.C10363a;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import java.util.LinkedList;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.di.w */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, TTAdConstant.IMAGE_LIST_SIZE_CODE, 80})
public class C7516w implements InterfaceC7513i {

    /* JADX INFO: renamed from: a */
    public Context f31862a;

    /* JADX INFO: renamed from: vf */
    public InterfaceC7877i f31863vf;

    public C7516w(InterfaceC7877i interfaceC7877i) {
        this.f31862a = interfaceC7877i.getContext();
        this.f31863vf = interfaceC7877i;
    }

    @Override // com.byazt.p325di.InterfaceC7513i
    /* JADX INFO: renamed from: vf */
    public List<C7512dt> mo32132vf() {
        JSONObject jSONObject;
        LinkedList linkedList = new LinkedList();
        Cursor cursorQuery = C10363a.query(this.f31862a, "trackurl", null, null, null, null, null, null, this.f31863vf);
        if (cursorQuery != null) {
            while (cursorQuery.moveToNext()) {
                try {
                    try {
                        String string = cursorQuery.getString(cursorQuery.getColumnIndex("id"));
                        String string2 = cursorQuery.getString(cursorQuery.getColumnIndex("url"));
                        boolean z = cursorQuery.getInt(cursorQuery.getColumnIndex("replaceholder")) > 0;
                        int i = cursorQuery.getInt(cursorQuery.getColumnIndex("retry"));
                        String string3 = cursorQuery.getString(cursorQuery.getColumnIndex("extra"));
                        int i2 = cursorQuery.getInt(cursorQuery.getColumnIndex("encrypt"));
                        if (i2 > 0) {
                            string3 = C8831vf.m41161t(string3);
                        }
                        try {
                            jSONObject = new JSONObject(string3);
                        } catch (Exception unused) {
                            jSONObject = null;
                        }
                        linkedList.add(new C7512dt(string, string2, z, i, jSONObject, i2));
                    } finally {
                        cursorQuery.close();
                    }
                } catch (Throwable unused2) {
                }
            }
        }
        return linkedList;
    }

    @Override // com.byazt.p325di.InterfaceC7513i
    public void insert(C7512dt c7512dt) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("id", c7512dt.m32126a());
        contentValues.put("url", c7512dt.m32129t());
        contentValues.put("replaceholder", Integer.valueOf(c7512dt.m32127dt() ? 1 : 0));
        contentValues.put("retry", Integer.valueOf(c7512dt.m32128i()));
        contentValues.put("extra", C8831vf.m41160a(c7512dt.m32130vf().toString()));
        contentValues.put("encrypt", (Integer) 1);
        C10363a.insert(this.f31862a, "trackurl", contentValues, this.f31863vf);
    }

    @Override // com.byazt.p325di.InterfaceC7513i
    public void update(C7512dt c7512dt) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("id", c7512dt.m32126a());
        contentValues.put("url", c7512dt.m32129t());
        contentValues.put("replaceholder", Integer.valueOf(c7512dt.m32127dt() ? 1 : 0));
        contentValues.put("retry", Integer.valueOf(c7512dt.m32128i()));
        contentValues.put("extra", C8831vf.m41160a(c7512dt.m32130vf().toString()));
        contentValues.put("encrypt", (Integer) 1);
        C10363a.update(this.f31862a, "trackurl", contentValues, "id=?", new String[]{c7512dt.m32126a()}, this.f31863vf);
    }

    @Override // com.byazt.p325di.InterfaceC7513i
    public void delete(C7512dt c7512dt) {
        C10363a.delete(this.f31862a, "trackurl", "id=?", new String[]{c7512dt.m32126a()}, this.f31863vf);
    }

    /* JADX INFO: renamed from: a */
    public static String m32145a() {
        return new StringBuilder("CREATE TABLE IF NOT EXISTS trackurl (_id INTEGER PRIMARY KEY AUTOINCREMENT,id TEXT UNIQUE,url TEXT ,replaceholder INTEGER default 0,retry INTEGER default 0,extra TEXT ,encrypt INTEGER default 0)").toString();
    }

    /* JADX INFO: renamed from: t */
    public static String m32147t() {
        return "ALTER TABLE trackurl ADD COLUMN extra TEXT";
    }

    /* JADX INFO: renamed from: dt */
    public static String m32146dt() {
        return "ALTER TABLE trackurl ADD COLUMN encrypt INTEGER default 0";
    }
}
