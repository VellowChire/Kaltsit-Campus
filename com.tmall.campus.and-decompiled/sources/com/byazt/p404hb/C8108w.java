package com.byazt.p404hb;

import android.content.ContentValues;
import android.database.Cursor;
import android.text.TextUtils;
import android.util.LruCache;
import com.byazt.p397gs.C8054a;
import com.byazt.p397gs.C8056t;
import com.byazt.p650sf.C9914vf;
import com.byazt.p675tg.InterfaceC10114vf;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.byazt.hb.w */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 92, 80})
public class C8108w {

    /* JADX INFO: renamed from: a */
    public static volatile C8108w f35069a = null;

    /* JADX INFO: renamed from: vf */
    public static int f35070vf = 2000;

    /* JADX INFO: renamed from: i */
    public volatile ConcurrentHashMap<String, C8056t> f35072i;

    /* JADX INFO: renamed from: dt */
    public final Object f35071dt = new Object();

    /* JADX INFO: renamed from: w */
    public AtomicBoolean f35075w = new AtomicBoolean(false);

    /* JADX INFO: renamed from: mj */
    public LruCache<String, C8054a> f35073mj = new LruCache<String, C8054a>(f35070vf) { // from class: com.byazt.hb.w.1
        @Override // android.util.LruCache
        /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
        public int sizeOf(String str, C8054a c8054a) {
            return 1;
        }
    };

    /* JADX INFO: renamed from: t */
    public Set<String> f35074t = Collections.synchronizedSet(new HashSet());

    /* JADX INFO: renamed from: vf */
    public static C8108w m36455vf() {
        if (f35069a == null) {
            synchronized (C8108w.class) {
                try {
                    if (f35069a == null) {
                        f35069a = new C8108w();
                    }
                } finally {
                }
            }
        }
        return f35069a;
    }

    private C8108w() {
    }

    /* JADX INFO: renamed from: vf */
    public C8054a m36459vf(String str) {
        C8054a c8054a;
        C8054a c8054aM36061vf;
        if (TextUtils.isEmpty(str) || C9914vf.m47892vf().m47893a() == null) {
            return null;
        }
        synchronized (this.f35071dt) {
            c8054a = this.f35073mj.get(String.valueOf(str));
        }
        if (c8054a != null) {
            return c8054a;
        }
        Cursor cursorQuery = C9914vf.m47892vf().m47893a().query("template_diff_new", null, "id=?", new String[]{str}, null, null, null);
        if (cursorQuery != null) {
            try {
                if (cursorQuery.moveToFirst()) {
                    do {
                        String string = cursorQuery.getString(cursorQuery.getColumnIndex("rit"));
                        String string2 = cursorQuery.getString(cursorQuery.getColumnIndex("id"));
                        String string3 = cursorQuery.getString(cursorQuery.getColumnIndex("md5"));
                        String string4 = cursorQuery.getString(cursorQuery.getColumnIndex("url"));
                        String string5 = cursorQuery.getString(cursorQuery.getColumnIndex("data"));
                        String string6 = cursorQuery.getString(cursorQuery.getColumnIndex("version"));
                        c8054aM36061vf = new C8054a().m36062vf(string).m36052a(string2).m36059t(string3).m36054dt(string4).m36056i(string5).m36064w(string6).m36061vf(Long.valueOf(cursorQuery.getLong(cursorQuery.getColumnIndex("update_time"))));
                        synchronized (this.f35071dt) {
                            this.f35073mj.put(string2, c8054aM36061vf);
                        }
                        this.f35074t.add(string2);
                    } while (cursorQuery.moveToNext());
                    return c8054aM36061vf;
                }
            } finally {
                try {
                } finally {
                }
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00de  */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Set<C8054a> m36457a(String str) {
        C8054a c8054a;
        if (TextUtils.isEmpty(str) || C9914vf.m47892vf().m47893a() == null) {
            return Collections.emptySet();
        }
        Cursor cursorQuery = C9914vf.m47892vf().m47893a().query("template_diff_new", null, "rit=?", new String[]{str}, null, null, null);
        if (cursorQuery != null) {
            try {
                if (cursorQuery.getCount() > 0) {
                    HashSet hashSet = new HashSet();
                    if (cursorQuery.moveToFirst()) {
                        do {
                            String string = cursorQuery.getString(cursorQuery.getColumnIndex("id"));
                            if (!TextUtils.isEmpty(string)) {
                                synchronized (this.f35071dt) {
                                    c8054a = this.f35073mj.get(string);
                                }
                                if (c8054a != null) {
                                    hashSet.add(c8054a);
                                } else {
                                    String string2 = cursorQuery.getString(cursorQuery.getColumnIndex("md5"));
                                    String string3 = cursorQuery.getString(cursorQuery.getColumnIndex("url"));
                                    String string4 = cursorQuery.getString(cursorQuery.getColumnIndex("data"));
                                    String string5 = cursorQuery.getString(cursorQuery.getColumnIndex("version"));
                                    C8054a c8054aM36061vf = new C8054a().m36062vf(str).m36052a(string).m36059t(string2).m36054dt(string3).m36056i(string4).m36064w(string5).m36061vf(Long.valueOf(cursorQuery.getLong(cursorQuery.getColumnIndex("update_time"))));
                                    hashSet.add(c8054aM36061vf);
                                    synchronized (this.f35071dt) {
                                        this.f35073mj.put(string, c8054aM36061vf);
                                    }
                                    this.f35074t.add(string);
                                }
                            }
                        } while (cursorQuery.moveToNext());
                    }
                    cursorQuery.close();
                    return hashSet;
                }
            } catch (Exception unused) {
            } catch (Throwable th) {
                cursorQuery.close();
                throw th;
            }
            if (cursorQuery != null) {
                cursorQuery.close();
            }
        } else if (cursorQuery != null) {
        }
        return Collections.emptySet();
    }

    /* JADX INFO: renamed from: a */
    public List<C8054a> m36456a() {
        if (C9914vf.m47892vf().m47893a() == null) {
            return null;
        }
        boolean z = this.f35075w.get();
        this.f35075w.set(true);
        ArrayList arrayList = new ArrayList();
        Cursor cursorQuery = C9914vf.m47892vf().m47893a().query("template_diff_new", null, null, null, null, null, null);
        if (cursorQuery != null) {
            while (cursorQuery.moveToNext()) {
                try {
                    String string = cursorQuery.getString(cursorQuery.getColumnIndex("rit"));
                    String string2 = cursorQuery.getString(cursorQuery.getColumnIndex("id"));
                    String string3 = cursorQuery.getString(cursorQuery.getColumnIndex("md5"));
                    String string4 = cursorQuery.getString(cursorQuery.getColumnIndex("url"));
                    String string5 = cursorQuery.getString(cursorQuery.getColumnIndex("data"));
                    String string6 = cursorQuery.getString(cursorQuery.getColumnIndex("version"));
                    arrayList.add(new C8054a().m36062vf(string).m36052a(string2).m36059t(string3).m36054dt(string4).m36056i(string5).m36064w(string6).m36061vf(Long.valueOf(cursorQuery.getLong(cursorQuery.getColumnIndex("update_time")))));
                    synchronized (this.f35071dt) {
                        this.f35073mj.put(string2, (C8054a) arrayList.get(arrayList.size() - 1));
                    }
                    this.f35074t.add(string2);
                    if (!z && C9914vf.m47892vf().m47902w() != null) {
                        if (this.f35072i == null) {
                            this.f35072i = new ConcurrentHashMap<>();
                        }
                        if (string2 != null && !this.f35072i.contains(string2)) {
                            this.f35072i.put(string2, new C8056t(string, string2, string3));
                        }
                    }
                } finally {
                    try {
                    } finally {
                    }
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: vf */
    public void m36460vf(C8054a c8054a, boolean z) {
        if (c8054a == null || C9914vf.m47892vf().m47893a() == null || TextUtils.isEmpty(c8054a.m36053a())) {
            return;
        }
        Cursor cursorQuery = C9914vf.m47892vf().m47893a().query("template_diff_new", null, "id=?", new String[]{c8054a.m36053a()}, null, null, null);
        boolean z2 = cursorQuery != null && cursorQuery.getCount() > 0;
        if (cursorQuery != null) {
            try {
                string = cursorQuery.moveToFirst() ? cursorQuery.getString(cursorQuery.getColumnIndex("rit")) : null;
                cursorQuery.close();
            } catch (Throwable unused) {
            }
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("rit", c8054a.m36063vf());
        contentValues.put("id", c8054a.m36053a());
        contentValues.put("md5", c8054a.m36060t());
        contentValues.put("url", c8054a.m36055dt());
        contentValues.put("data", c8054a.m36057i());
        contentValues.put("version", c8054a.m36065w());
        contentValues.put("update_time", c8054a.m36058mj());
        if (z2) {
            C9914vf.m47892vf().m47893a().update("template_diff_new", contentValues, "id=?", new String[]{c8054a.m36053a()});
        } else {
            C9914vf.m47892vf().m47893a().insert("template_diff_new", contentValues);
        }
        synchronized (this.f35071dt) {
            this.f35073mj.put(c8054a.m36053a(), c8054a);
        }
        this.f35074t.add(c8054a.m36053a());
        if (z) {
            return;
        }
        try {
            if (C9914vf.m47892vf().m47902w() == null) {
                return;
            }
            if (this.f35072i == null) {
                this.f35072i = new ConcurrentHashMap<>();
            }
            C8056t c8056t = new C8056t(c8054a.m36063vf(), c8054a.m36053a(), c8054a.m36060t());
            this.f35072i.put(c8054a.m36053a(), c8056t);
            if (string != null) {
                C9914vf.m47892vf().m47902w().delete(string, c8056t.m36074a());
            }
            C9914vf.m47892vf().m47902w().update(c8054a.m36063vf(), c8056t);
        } catch (Throwable unused2) {
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m36461vf(Set<String> set) {
        if (set == null || set.isEmpty() || C9914vf.m47892vf().m47893a() == null) {
            return;
        }
        String[] strArr = (String[]) set.toArray(new String[set.size()]);
        if (strArr.length > 0) {
            for (int i = 0; i < strArr.length; i++) {
                m36453dt(strArr[i]);
                C9914vf.m47892vf().m47893a().delete("template_diff_new", "id=?", new String[]{strArr[i]});
                m36458t(strArr[i]);
            }
        }
    }

    /* JADX INFO: renamed from: t */
    public void m36458t(String str) {
        C8056t c8056t;
        try {
            if (this.f35072i == null || this.f35072i.isEmpty() || (c8056t = this.f35072i.get(str)) == null) {
                return;
            }
            String strM36076vf = c8056t.m36076vf();
            if (!TextUtils.isEmpty(strM36076vf) && C9914vf.m47892vf().m47902w() != null) {
                C9914vf.m47892vf().m47902w().delete(strM36076vf, str);
            }
            this.f35072i.remove(str);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: dt */
    private void m36453dt(String str) {
        LruCache<String, C8054a> lruCache;
        if (TextUtils.isEmpty(str) || (lruCache = this.f35073mj) == null || lruCache.size() <= 0) {
            return;
        }
        synchronized (this.f35071dt) {
            this.f35073mj.remove(str);
        }
    }

    /* JADX INFO: renamed from: t */
    public static String m36454t() {
        return new StringBuilder("CREATE TABLE IF NOT EXISTS template_diff_new (_id INTEGER PRIMARY KEY AUTOINCREMENT,rit TEXT ,id TEXT UNIQUE,md5 TEXT ,url TEXT , data TEXT , version TEXT , update_time TEXT)").toString();
    }
}
