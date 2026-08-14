package com.byazt.bhi;

import android.content.ContentValues;
import android.database.Cursor;
import android.text.TextUtils;
import android.util.LruCache;
import com.byazt.cxp.C7460a;
import com.byazt.p336dv.C7567vf;
import com.byazt.p397gs.C8056t;
import com.byazt.p575oy.C9390c;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.byazt.bhi.t */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEIDA_PLAYER_OPTION_NATIVE_RENDER_ROTATION_ADAPT, 15})
public class C7234t {

    /* JADX INFO: renamed from: a */
    public static volatile C7234t f30337a = null;

    /* JADX INFO: renamed from: vf */
    public static int f30338vf = 20;

    /* JADX INFO: renamed from: i */
    public volatile ConcurrentHashMap<String, C8056t> f30340i;

    /* JADX INFO: renamed from: t */
    public final Object f30341t = new Object();

    /* JADX INFO: renamed from: dt */
    public final LruCache<String, C7235vf> f30339dt = new LruCache<String, C7235vf>(f30338vf) { // from class: com.byazt.bhi.t.1
        @Override // android.util.LruCache
        /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
        public int sizeOf(String str, C7235vf c7235vf) {
            return 1;
        }
    };

    /* JADX INFO: renamed from: w */
    public AtomicBoolean f30342w = new AtomicBoolean(false);

    private C7234t() {
    }

    /* JADX INFO: renamed from: vf */
    public static C7234t m29852vf() {
        if (f30337a == null) {
            synchronized (C7234t.class) {
                try {
                    if (f30337a == null) {
                        f30337a = new C7234t();
                    }
                } finally {
                }
            }
        }
        return f30337a;
    }

    /* JADX INFO: renamed from: vf */
    public C7235vf m29855vf(String str, String str2) {
        C7235vf c7235vf;
        C7235vf c7235vfM29868vf;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        synchronized (this.f30341t) {
            c7235vf = this.f30339dt.get(str);
        }
        if (c7235vf != null) {
            if (TextUtils.equals(str2, c7235vf.m29861a())) {
                return c7235vf;
            }
            m29851t(str2);
            return null;
        }
        Cursor cursorQuery = C7567vf.query(C9390c.getContext(), "ugen_template", null, "id=? AND md5=?", new String[]{str, str2}, null, null, null);
        if (cursorQuery == null) {
            return null;
        }
        try {
            if (cursorQuery.moveToFirst()) {
                do {
                    int columnIndex = cursorQuery.getColumnIndex("id");
                    int columnIndex2 = cursorQuery.getColumnIndex("md5");
                    int columnIndex3 = cursorQuery.getColumnIndex("url");
                    int columnIndex4 = cursorQuery.getColumnIndex("data");
                    int columnIndex5 = cursorQuery.getColumnIndex("update_time");
                    if (columnIndex != -1 && columnIndex2 != -1 && columnIndex3 != -1 && columnIndex5 != -1 && columnIndex4 != -1) {
                        int columnIndex6 = cursorQuery.getColumnIndex("rit");
                        String string = cursorQuery.getString(columnIndex);
                        String string2 = cursorQuery.getString(columnIndex2);
                        String string3 = cursorQuery.getString(columnIndex3);
                        String string4 = cursorQuery.getString(columnIndex4);
                        c7235vfM29868vf = new C7235vf().m29869vf(string).m29860a(string2).m29862dt(string4).m29866t(string3).m29864i(columnIndex6 != -1 ? cursorQuery.getString(columnIndex6) : null).m29868vf(Long.valueOf(cursorQuery.getLong(columnIndex5)));
                        synchronized (this.f30341t) {
                            this.f30339dt.put(string, c7235vfM29868vf);
                        }
                    }
                    return null;
                } while (cursorQuery.moveToNext());
                return c7235vfM29868vf;
            }
        } finally {
            try {
                return null;
            } finally {
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: vf */
    public void m29857vf(C7235vf c7235vf, boolean z) {
        if (c7235vf == null || TextUtils.isEmpty(c7235vf.m29870vf())) {
            return;
        }
        Cursor cursorQuery = C7567vf.query(C9390c.getContext(), "ugen_template", null, "id=?", new String[]{c7235vf.m29870vf()}, null, null, null);
        boolean z2 = cursorQuery != null && cursorQuery.getCount() > 0;
        if (z2) {
            try {
                string = cursorQuery.moveToFirst() ? cursorQuery.getString(cursorQuery.getColumnIndex("rit")) : null;
                cursorQuery.close();
            } catch (Throwable unused) {
            }
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("id", c7235vf.m29870vf());
        contentValues.put("md5", c7235vf.m29861a());
        contentValues.put("url", c7235vf.m29867t());
        contentValues.put("data", c7235vf.m29865i());
        contentValues.put("rit", c7235vf.m29871w());
        contentValues.put("update_time", c7235vf.m29863dt());
        if (z2) {
            C7567vf.update(C9390c.getContext(), "ugen_template", contentValues, "id=?", new String[]{c7235vf.m29870vf()});
        } else {
            C7567vf.insert(C9390c.getContext(), "ugen_template", contentValues);
        }
        synchronized (this.f30341t) {
            this.f30339dt.put(c7235vf.m29870vf(), c7235vf);
        }
        if (z) {
            return;
        }
        try {
            if (this.f30340i == null) {
                this.f30340i = new ConcurrentHashMap<>();
            }
            C8056t c8056t = new C8056t(c7235vf.m29871w(), c7235vf.m29870vf(), c7235vf.m29861a());
            this.f30340i.put(c7235vf.m29870vf(), c8056t);
            if (string != null) {
                C7460a.m31658vf().delete(string, c8056t.m36074a(), true);
            }
            C7460a.m31658vf().update(c7235vf.m29871w(), c8056t, true);
        } catch (Throwable unused2) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x00d6 A[DONT_GENERATE] */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public List<C7235vf> m29853a() {
        boolean z = this.f30342w.get();
        this.f30342w.set(true);
        ArrayList arrayList = new ArrayList();
        Cursor cursorQuery = C7567vf.query(C9390c.getContext(), "ugen_template", null, null, null, null, null, null);
        if (cursorQuery != null) {
            try {
                if (cursorQuery.moveToFirst()) {
                    do {
                        int columnIndex = cursorQuery.getColumnIndex("id");
                        int columnIndex2 = cursorQuery.getColumnIndex("md5");
                        int columnIndex3 = cursorQuery.getColumnIndex("url");
                        int columnIndex4 = cursorQuery.getColumnIndex("data");
                        int columnIndex5 = cursorQuery.getColumnIndex("update_time");
                        if (columnIndex != -1 && columnIndex2 != -1 && columnIndex3 != -1 && columnIndex5 != -1 && columnIndex4 != -1) {
                            int columnIndex6 = cursorQuery.getColumnIndex("rit");
                            String string = columnIndex6 != -1 ? cursorQuery.getString(columnIndex6) : null;
                            String string2 = cursorQuery.getString(columnIndex);
                            String string3 = cursorQuery.getString(columnIndex2);
                            String string4 = cursorQuery.getString(columnIndex3);
                            C7235vf c7235vfM29868vf = new C7235vf().m29869vf(string2).m29860a(string3).m29866t(string4).m29862dt(cursorQuery.getString(columnIndex4)).m29864i(string).m29868vf(Long.valueOf(cursorQuery.getLong(columnIndex5)));
                            arrayList.add(c7235vfM29868vf);
                            synchronized (this.f30341t) {
                                this.f30339dt.put(string2, c7235vfM29868vf);
                            }
                            if (!z) {
                                if (this.f30340i == null) {
                                    this.f30340i = new ConcurrentHashMap<>();
                                }
                                if (string2 != null && !this.f30340i.contains(string2)) {
                                    this.f30340i.put(string2, new C8056t(string, string2, string3));
                                }
                            }
                        }
                    } while (cursorQuery.moveToNext());
                }
            } finally {
                try {
                } finally {
                }
            }
            if (cursorQuery != null) {
            }
        } else if (cursorQuery != null) {
        }
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x00c2 A[DONT_GENERATE] */
    /* JADX INFO: renamed from: vf */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Set<C7235vf> m29856vf(String str) {
        C7235vf c7235vf;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        HashSet hashSet = new HashSet();
        Cursor cursorQuery = C7567vf.query(C9390c.getContext(), "ugen_template", null, "rit=?", new String[]{str}, null, null, null);
        if (cursorQuery != null) {
            try {
                if (cursorQuery.moveToFirst()) {
                    do {
                        int columnIndex = cursorQuery.getColumnIndex("id");
                        if (columnIndex != -1) {
                            String string = cursorQuery.getString(columnIndex);
                            if (!TextUtils.isEmpty(string)) {
                                synchronized (this.f30341t) {
                                    c7235vf = this.f30339dt.get(string);
                                }
                                if (c7235vf != null) {
                                    hashSet.add(c7235vf);
                                } else {
                                    C7235vf c7235vf2 = new C7235vf();
                                    int columnIndex2 = cursorQuery.getColumnIndex("data");
                                    if (columnIndex2 != -1) {
                                        String string2 = cursorQuery.getString(columnIndex2);
                                        if (!TextUtils.isEmpty(string2)) {
                                            c7235vf2.m29862dt(string2);
                                            c7235vf2.m29869vf(string);
                                            c7235vf2.m29864i(str);
                                            int columnIndex3 = cursorQuery.getColumnIndex("md5");
                                            int columnIndex4 = cursorQuery.getColumnIndex("url");
                                            int columnIndex5 = cursorQuery.getColumnIndex("update_time");
                                            if (columnIndex3 != -1) {
                                                c7235vf2.m29860a(cursorQuery.getString(columnIndex3));
                                            }
                                            if (columnIndex4 != -1) {
                                                c7235vf2.m29866t(cursorQuery.getString(columnIndex4));
                                            }
                                            if (columnIndex5 != -1) {
                                                c7235vf2.m29868vf(Long.valueOf(cursorQuery.getLong(columnIndex5)));
                                            }
                                            hashSet.add(c7235vf2);
                                            synchronized (this.f30341t) {
                                                this.f30339dt.put(string, c7235vf2);
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    } while (cursorQuery.moveToNext());
                }
            } finally {
                try {
                } finally {
                }
            }
            if (cursorQuery != null) {
            }
        } else if (cursorQuery != null) {
        }
        return hashSet;
    }

    /* JADX INFO: renamed from: vf */
    public void m29858vf(Set<String> set) {
        if (set == null || set.isEmpty()) {
            return;
        }
        String[] strArr = (String[]) set.toArray(new String[set.size()]);
        if (strArr.length > 0) {
            for (int i = 0; i < strArr.length; i++) {
                m29851t(strArr[i]);
                C7567vf.delete(C9390c.getContext(), "ugen_template", "id=?", new String[]{strArr[i]});
                m29854a(strArr[i]);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m29854a(String str) {
        C8056t c8056t;
        try {
            if (this.f30340i == null || this.f30340i.isEmpty() || (c8056t = this.f30340i.get(str)) == null) {
                return;
            }
            String strM36076vf = c8056t.m36076vf();
            if (!TextUtils.isEmpty(strM36076vf)) {
                C7460a.m31658vf().delete(strM36076vf, str, true);
            }
            this.f30340i.remove(str);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: t */
    private void m29851t(String str) {
        if (!TextUtils.isEmpty(str) && this.f30339dt.size() > 0) {
            synchronized (this.f30341t) {
                this.f30339dt.remove(str);
            }
        }
    }

    /* JADX INFO: renamed from: t */
    public static String m29850t() {
        return new StringBuilder("CREATE TABLE IF NOT EXISTS ugen_template (_id INTEGER PRIMARY KEY AUTOINCREMENT,id TEXT UNIQUE,md5 TEXT ,url TEXT , data TEXT , rit TEXT , update_time TEXT)").toString();
    }
}
