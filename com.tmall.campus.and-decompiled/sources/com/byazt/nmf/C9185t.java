package com.byazt.nmf;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteStatement;
import android.text.TextUtils;
import android.util.SparseArray;
import com.byazt.p403ha.C8097dt;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p691tz.ThreadFactoryC10187y;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import java.util.Collection;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.TimeUnit;
import p007cj.mobile.utils.videocache.sourcestorage.DatabaseSourceInfoStorage;

/* JADX INFO: renamed from: com.byazt.nmf.t */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, TTAdConstant.STYLE_SIZE_RADIO_16_9, 15})
public final class C9185t {

    /* JADX INFO: renamed from: a */
    public static volatile C9185t f40846a;

    /* JADX INFO: renamed from: dt */
    public final Executor f40847dt;

    /* JADX INFO: renamed from: i */
    public volatile SQLiteStatement f40848i;

    /* JADX INFO: renamed from: t */
    public final C9184dt f40849t;

    /* JADX INFO: renamed from: vf */
    public final SparseArray<Map<String, C9186vf>> f40850vf;

    private C9185t(Context context) {
        SparseArray<Map<String, C9186vf>> sparseArray = new SparseArray<>(2);
        this.f40850vf = sparseArray;
        this.f40847dt = new C8097dt(0, 1, 60L, TimeUnit.SECONDS, new LinkedBlockingDeque(), new ThreadFactoryC10187y("/VideoProxyDB"));
        this.f40849t = new C9184dt(context.getApplicationContext());
        sparseArray.put(0, new ConcurrentHashMap());
        sparseArray.put(1, new ConcurrentHashMap());
    }

    /* JADX INFO: renamed from: vf */
    public static C9185t m43249vf(Context context) {
        if (f40846a == null) {
            synchronized (C9185t.class) {
                try {
                    if (f40846a == null) {
                        f40846a = new C9185t(context);
                    }
                } finally {
                }
            }
        }
        return f40846a;
    }

    public C9186vf query(String str, int i) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        Map<String, C9186vf> map = this.f40850vf.get(i);
        C9186vf c9186vf = map == null ? null : map.get(str);
        if (c9186vf != null) {
            return c9186vf;
        }
        try {
            Cursor cursorQuery = this.f40849t.getReadableDatabase().query("video_http_header_t", null, "key=? AND flag=?", new String[]{str, String.valueOf(i)}, null, null, null, "1");
            if (cursorQuery != null) {
                if (cursorQuery.getCount() > 0 && cursorQuery.moveToNext()) {
                    int columnIndex = cursorQuery.getColumnIndex("key");
                    String string = columnIndex != -1 ? cursorQuery.getString(columnIndex) : null;
                    int columnIndex2 = cursorQuery.getColumnIndex(DatabaseSourceInfoStorage.COLUMN_MIME);
                    String string2 = columnIndex2 != -1 ? cursorQuery.getString(columnIndex2) : null;
                    int columnIndex3 = cursorQuery.getColumnIndex("contentLength");
                    int i2 = columnIndex3 != -1 ? cursorQuery.getInt(columnIndex3) : -1;
                    int columnIndex4 = cursorQuery.getColumnIndex("extra");
                    c9186vf = new C9186vf(string, string2, i2, i, columnIndex4 != -1 ? cursorQuery.getString(columnIndex4) : null);
                }
                cursorQuery.close();
            }
            if (c9186vf != null && map != null) {
                map.put(str, c9186vf);
            }
            return c9186vf;
        } catch (Throwable unused) {
            return null;
        }
    }

    public void insert(final C9186vf c9186vf) {
        if (c9186vf != null) {
            Map<String, C9186vf> map = this.f40850vf.get(c9186vf.f40859dt);
            if (map != null) {
                map.put(c9186vf.f40862vf, c9186vf);
            }
            this.f40847dt.execute(new Runnable() { // from class: com.byazt.nmf.t.1
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        if (C9185t.this.f40848i != null) {
                            C9185t.this.f40848i.clearBindings();
                        } else {
                            C9185t c9185t = C9185t.this;
                            c9185t.f40848i = c9185t.f40849t.getWritableDatabase().compileStatement("INSERT INTO video_http_header_t (key,mime,contentLength,flag,extra) VALUES(?,?,?,?,?)");
                        }
                        C9185t.this.f40848i.bindString(1, c9186vf.f40862vf);
                        C9185t.this.f40848i.bindString(2, c9186vf.f40858a);
                        C9185t.this.f40848i.bindLong(3, c9186vf.f40861t);
                        C9185t.this.f40848i.bindLong(4, c9186vf.f40859dt);
                        C9185t.this.f40848i.bindString(5, c9186vf.f40860i);
                        C9185t.this.f40848i.executeInsert();
                    } catch (Throwable unused) {
                    }
                }
            });
        }
    }

    public void delete(final String str, final int i) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        Map<String, C9186vf> map = this.f40850vf.get(i);
        if (map != null) {
            map.remove(str);
        }
        this.f40847dt.execute(new Runnable() { // from class: com.byazt.nmf.t.2
            @Override // java.lang.Runnable
            public void run() {
                try {
                    C9185t.this.f40849t.getWritableDatabase().delete("video_http_header_t", "key=? AND flag=?", new String[]{str, String.valueOf(i)});
                } catch (Throwable unused) {
                }
            }
        });
    }

    /* JADX INFO: renamed from: vf */
    public void m43251vf(Collection<String> collection, int i) {
        if (collection == null || collection.isEmpty()) {
            return;
        }
        int size = collection.size() + 1;
        String[] strArr = new String[size];
        Map<String, C9186vf> map = this.f40850vf.get(i);
        int i2 = -1;
        for (String str : collection) {
            if (map != null) {
                map.remove(str);
            }
            i2++;
            strArr[i2] = str;
        }
        strArr[i2 + 1] = String.valueOf(i);
        try {
            this.f40849t.getWritableDatabase().delete("video_http_header_t", "key IN(" + m43246a(size) + ") AND flag=?", strArr);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    private String m43246a(int i) {
        if (i <= 0) {
            return "";
        }
        StringBuilder sb = new StringBuilder(i << 1);
        sb.append("?");
        for (int i2 = 1; i2 < i; i2++) {
            sb.append(",?");
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: vf */
    public void m43250vf(final int i) {
        Map<String, C9186vf> map = this.f40850vf.get(i);
        if (map != null) {
            map.clear();
        }
        this.f40847dt.execute(new Runnable() { // from class: com.byazt.nmf.t.3
            @Override // java.lang.Runnable
            public void run() {
                try {
                    C9185t.this.f40849t.getWritableDatabase().delete("video_http_header_t", "flag=?", new String[]{String.valueOf(i)});
                } catch (Throwable unused) {
                }
            }
        });
    }
}
