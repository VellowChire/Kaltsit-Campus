package com.meizu.cloud.pushsdk.p1195d.p1200d;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.DatabaseUtils;
import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;
import com.meizu.cloud.pushsdk.p1195d.p1196a.C16628c;
import com.meizu.cloud.pushsdk.p1195d.p1196a.InterfaceC16626a;
import com.meizu.cloud.pushsdk.p1195d.p1197b.C16633c;
import com.meizu.cloud.pushsdk.p1195d.p1203f.C16651c;
import com.meizu.cloud.pushsdk.util.MzSystemUtils;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.meizu.cloud.pushsdk.d.d.a */
/* JADX INFO: loaded from: classes5.dex */
public class C16641a implements InterfaceC16644d {

    /* JADX INFO: renamed from: a */
    public static final String f61956a = "a";

    /* JADX INFO: renamed from: b */
    public SQLiteDatabase f61957b;

    /* JADX INFO: renamed from: c */
    public final C16642b f61958c;

    /* JADX INFO: renamed from: d */
    public final String[] f61959d = {"id", "eventData", "dateCreated"};

    /* JADX INFO: renamed from: e */
    public long f61960e = -1;

    /* JADX INFO: renamed from: f */
    public final int f61961f;

    public C16641a(Context context, int i) {
        this.f61958c = C16642b.m72881a(context, m72870a(context));
        m72877b();
        this.f61961f = i;
    }

    /* JADX INFO: renamed from: a */
    public static Map<String, String> m72868a(byte[] bArr) {
        try {
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
            ObjectInputStream objectInputStream = new ObjectInputStream(byteArrayInputStream);
            HashMap map = (HashMap) objectInputStream.readObject();
            objectInputStream.close();
            byteArrayInputStream.close();
            return map;
        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static byte[] m72869a(Map<String, String> map) {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            ObjectOutputStream objectOutputStream = new ObjectOutputStream(byteArrayOutputStream);
            objectOutputStream.writeObject(map);
            objectOutputStream.close();
            byteArrayOutputStream.close();
            return byteArrayOutputStream.toByteArray();
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public final String m72870a(Context context) {
        String processName = MzSystemUtils.getProcessName(context);
        if (TextUtils.isEmpty(processName)) {
            return "PushEvents.db";
        }
        return processName + "_PushEvents.db";
    }

    /* JADX INFO: renamed from: a */
    public List<Map<String, Object>> m72871a(int i) {
        return m72872a(null, "id ASC LIMIT " + i);
    }

    /* JADX INFO: renamed from: a */
    public List<Map<String, Object>> m72872a(String str, String str2) {
        ArrayList arrayList = new ArrayList();
        if (m72880e()) {
            Cursor cursorQuery = this.f61957b.query("events", this.f61959d, str, null, null, null, str2);
            cursorQuery.moveToFirst();
            while (!cursorQuery.isAfterLast()) {
                HashMap map = new HashMap(4);
                map.put("id", Long.valueOf(cursorQuery.getLong(0)));
                map.put("eventData", m72868a(cursorQuery.getBlob(1)));
                map.put("dateCreated", cursorQuery.getString(2));
                cursorQuery.moveToNext();
                arrayList.add(map);
            }
            cursorQuery.close();
        }
        return arrayList;
    }

    @Override // com.meizu.cloud.pushsdk.p1195d.p1200d.InterfaceC16644d
    /* JADX INFO: renamed from: a */
    public void mo72873a(InterfaceC16626a interfaceC16626a) {
        m72876b(interfaceC16626a);
    }

    @Override // com.meizu.cloud.pushsdk.p1195d.p1200d.InterfaceC16644d
    /* JADX INFO: renamed from: a */
    public boolean mo72874a() {
        return m72880e();
    }

    @Override // com.meizu.cloud.pushsdk.p1195d.p1200d.InterfaceC16644d
    /* JADX INFO: renamed from: a */
    public boolean mo72875a(long j) {
        int iDelete;
        if (m72880e()) {
            iDelete = this.f61957b.delete("events", "id=" + j, null);
        } else {
            iDelete = -1;
        }
        C16651c.m72925b(f61956a, "Removed event from database: " + j, new Object[0]);
        return iDelete == 1;
    }

    /* JADX INFO: renamed from: b */
    public long m72876b(InterfaceC16626a interfaceC16626a) {
        if (m72880e()) {
            byte[] bArrM72869a = m72869a((Map<String, String>) interfaceC16626a.mo72790a());
            ContentValues contentValues = new ContentValues(2);
            contentValues.put("eventData", bArrM72869a);
            this.f61960e = this.f61957b.insert("events", null, contentValues);
        }
        C16651c.m72925b(f61956a, "Added event to database: " + this.f61960e, new Object[0]);
        return this.f61960e;
    }

    /* JADX INFO: renamed from: b */
    public void m72877b() {
        if (m72880e()) {
            return;
        }
        try {
            SQLiteDatabase writableDatabase = this.f61958c.getWritableDatabase();
            this.f61957b = writableDatabase;
            writableDatabase.enableWriteAheadLogging();
        } catch (Exception e) {
            C16651c.m72924a(f61956a, " open database error " + e.getMessage(), new Object[0]);
        }
    }

    @Override // com.meizu.cloud.pushsdk.p1195d.p1200d.InterfaceC16644d
    /* JADX INFO: renamed from: c */
    public long mo72878c() {
        if (m72880e()) {
            return DatabaseUtils.queryNumEntries(this.f61957b, "events");
        }
        return 0L;
    }

    @Override // com.meizu.cloud.pushsdk.p1195d.p1200d.InterfaceC16644d
    /* JADX INFO: renamed from: d */
    public C16633c mo72879d() {
        LinkedList linkedList = new LinkedList();
        ArrayList arrayList = new ArrayList();
        for (Map<String, Object> map : m72871a(this.f61961f)) {
            C16628c c16628c = new C16628c();
            c16628c.m72796a((Map) map.get("eventData"));
            linkedList.add((Long) map.get("id"));
            arrayList.add(c16628c);
        }
        return new C16633c(arrayList, linkedList);
    }

    /* JADX INFO: renamed from: e */
    public boolean m72880e() {
        SQLiteDatabase sQLiteDatabase = this.f61957b;
        return sQLiteDatabase != null && sQLiteDatabase.isOpen();
    }
}
