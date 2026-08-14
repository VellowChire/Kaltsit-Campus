package com.smartdigimkt.p1331g3;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;
import com.anythink.core.common.p119f.C4582g;
import com.smartdigimkt.p1343i3.C18076e;
import com.taobao.android.dinamicx.bindingx.DXBindingXConstant;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.smartdigimkt.g3.g */
/* JADX INFO: loaded from: classes6.dex */
public final class C17983g extends AbstractC17978b {

    /* JADX INFO: renamed from: b */
    public static volatile C17983g f66539b;

    public C17983g(C17980d c17980d) {
        super(c17980d);
    }

    /* JADX INFO: renamed from: a */
    public static C17983g m76963a(Context context) {
        if (f66539b == null) {
            synchronized (C17983g.class) {
                try {
                    if (f66539b == null) {
                        f66539b = new C17983g(C17980d.m76955a(context));
                    }
                } finally {
                }
            }
        }
        return f66539b;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m76967b(C18076e c18076e) {
        SQLiteDatabase sQLiteDatabaseM76957a;
        synchronized (this) {
            sQLiteDatabaseM76957a = this.f66530a.m76957a();
        }
        Cursor cursorQuery = sQLiteDatabaseM76957a.query(C4582g.a.f12049a, new String[]{"unique_id"}, "unique_id = ?", new String[]{c18076e.f66962a}, null, null, null);
        if (cursorQuery != null && cursorQuery.getCount() > 0) {
            cursorQuery.close();
            return true;
        }
        if (cursorQuery == null) {
            return false;
        }
        cursorQuery.close();
        return false;
    }

    /* JADX INFO: renamed from: c */
    public final synchronized void m76968c() {
        try {
            m76954b().delete(C4582g.a.f12049a, "download_start_timestamp <= " + System.currentTimeMillis() + " - offer_cache_time", null);
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    /* JADX INFO: renamed from: d */
    public final synchronized ArrayList m76969d() {
        ArrayList arrayList;
        arrayList = new ArrayList();
        Cursor cursorQuery = null;
        try {
            cursorQuery = m76953a().query(C4582g.a.f12049a, null, "download_start_timestamp <= " + System.currentTimeMillis() + " - offer_cache_time", null, null, null, C4582g.a.f12070v);
            while (cursorQuery.moveToNext()) {
                arrayList.add(m76964a(cursorQuery));
            }
        } catch (Throwable th) {
            try {
                th.getMessage();
            } finally {
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m76966a(C18076e c18076e) {
        try {
        } catch (Throwable th) {
            th.getMessage();
        }
        if (TextUtils.isEmpty(c18076e.f66962a)) {
            return;
        }
        SQLiteDatabase sQLiteDatabaseM76954b = m76954b();
        ContentValues contentValues = new ContentValues();
        contentValues.put("unique_id", c18076e.f66962a);
        contentValues.put("click_id", c18076e.f66963b);
        contentValues.put("request_id", c18076e.f66964c);
        contentValues.put("offer_id", c18076e.f66965d);
        contentValues.put(C4582g.a.f12055g, c18076e.f66967f);
        contentValues.put("url", c18076e.f66966e);
        contentValues.put("title", c18076e.f66968g);
        contentValues.put(C4582g.a.f12057i, c18076e.f66969h);
        contentValues.put(C4582g.a.f12064p, c18076e.f66978q);
        contentValues.put(C4582g.a.f12065q, c18076e.f66979r);
        contentValues.put("file_path", c18076e.f66984w);
        contentValues.put(AbstractC17982f.f66535a, Integer.valueOf(c18076e.f66975n));
        contentValues.put(C4582g.a.f12059k, Integer.valueOf(c18076e.f66970i));
        contentValues.put(C4582g.a.f12060l, Integer.valueOf(c18076e.f66971j));
        contentValues.put(C4582g.a.f12061m, Integer.valueOf(c18076e.f66972k));
        contentValues.put(C4582g.a.f12062n, Integer.valueOf(c18076e.f66973l));
        contentValues.put(C4582g.a.f12063o, Integer.valueOf(c18076e.f66974m));
        contentValues.put(C4582g.a.f12066r, Integer.valueOf(c18076e.f66980s));
        contentValues.put(C4582g.a.f12068t, Integer.valueOf(c18076e.f66985x));
        contentValues.put(C4582g.a.f12069u, Integer.valueOf(c18076e.f66986y ? 1 : 0));
        contentValues.put(C4582g.a.f12070v, Long.valueOf(c18076e.f66987z));
        contentValues.put(C4582g.a.f12071w, Long.valueOf(c18076e.f66949A));
        contentValues.put("status", Integer.valueOf(c18076e.f66950B));
        contentValues.put(C4582g.a.f12073y, Integer.valueOf(c18076e.f66951C));
        contentValues.put("placement_id", c18076e.f66956H);
        contentValues.put("ad_source_id", c18076e.f66957I);
        contentValues.put("network_firm_id", c18076e.f66958J);
        contentValues.put("progress", Long.valueOf(c18076e.f66959K));
        contentValues.put(C4582g.a.f12037D, Long.valueOf(c18076e.f66960L));
        contentValues.put(AbstractC17982f.f66536b, Integer.valueOf(c18076e.f66976o));
        contentValues.put(AbstractC17982f.f66537c, Integer.valueOf(c18076e.f66977p));
        contentValues.put(C4582g.a.f12040G, Long.valueOf(c18076e.f66961M));
        contentValues.put("app_name", c18076e.f66981t);
        contentValues.put(C4582g.a.f12042I, Integer.valueOf(c18076e.f66952D));
        contentValues.put(C4582g.a.f12043J, Integer.valueOf(c18076e.f66953E));
        contentValues.put(C4582g.a.f12044K, c18076e.f66954F);
        contentValues.put("dsp_id", c18076e.f66954F);
        contentValues.put(C4582g.a.f12046M, c18076e.f66955G);
        contentValues.put(C4582g.a.f12047N, c18076e.f66983v);
        if (m76967b(c18076e)) {
            sQLiteDatabaseM76954b.update(C4582g.a.f12049a, contentValues, "unique_id = ?", new String[]{c18076e.f66962a});
        } else {
            sQLiteDatabaseM76954b.insertOrThrow(C4582g.a.f12049a, null, contentValues);
        }
    }

    /* JADX INFO: renamed from: a */
    public final synchronized C18076e m76965a(String str) {
        Cursor cursorQuery;
        try {
            C18076e c18076e = new C18076e();
            cursorQuery = m76953a().query(C4582g.a.f12049a, null, "download_start_timestamp > " + System.currentTimeMillis() + " - offer_cache_time AND unique_id = '" + str + DXBindingXConstant.SINGLE_QUOTE, null, null, null, C4582g.a.f12070v);
            try {
                if (cursorQuery.moveToFirst()) {
                    c18076e = m76964a(cursorQuery);
                }
                cursorQuery.close();
                return c18076e;
            } catch (Throwable th) {
                th = th;
                try {
                    th.getMessage();
                    return null;
                } finally {
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                }
            }
        } catch (Throwable th2) {
            th = th2;
            cursorQuery = null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static C18076e m76964a(Cursor cursor) {
        int columnIndex;
        C18076e c18076e = new C18076e();
        try {
            columnIndex = cursor.getColumnIndex("unique_id");
        } catch (Throwable th) {
            th.getMessage();
        }
        if (columnIndex >= 0) {
            c18076e.f66962a = cursor.getString(columnIndex);
            int columnIndex2 = cursor.getColumnIndex("click_id");
            if (columnIndex2 >= 0) {
                c18076e.f66963b = cursor.getString(columnIndex2);
                int columnIndex3 = cursor.getColumnIndex("request_id");
                if (columnIndex3 >= 0) {
                    c18076e.f66964c = cursor.getString(columnIndex3);
                    int columnIndex4 = cursor.getColumnIndex("offer_id");
                    if (columnIndex4 >= 0) {
                        c18076e.f66965d = cursor.getString(columnIndex4);
                        int columnIndex5 = cursor.getColumnIndex("url");
                        if (columnIndex5 >= 0) {
                            c18076e.f66966e = cursor.getString(columnIndex5);
                            int columnIndex6 = cursor.getColumnIndex(C4582g.a.f12055g);
                            if (columnIndex6 >= 0) {
                                c18076e.f66967f = cursor.getString(columnIndex6);
                                int columnIndex7 = cursor.getColumnIndex("title");
                                if (columnIndex7 >= 0) {
                                    c18076e.f66968g = cursor.getString(columnIndex7);
                                    int columnIndex8 = cursor.getColumnIndex(C4582g.a.f12057i);
                                    if (columnIndex8 >= 0) {
                                        c18076e.f66969h = cursor.getString(columnIndex8);
                                        int columnIndex9 = cursor.getColumnIndex(C4582g.a.f12064p);
                                        if (columnIndex9 >= 0) {
                                            c18076e.f66978q = cursor.getString(columnIndex9);
                                            int columnIndex10 = cursor.getColumnIndex(C4582g.a.f12065q);
                                            if (columnIndex10 >= 0) {
                                                c18076e.f66979r = cursor.getString(columnIndex10);
                                                int columnIndex11 = cursor.getColumnIndex("file_path");
                                                if (columnIndex11 >= 0) {
                                                    c18076e.f66984w = cursor.getString(columnIndex11);
                                                    int columnIndex12 = cursor.getColumnIndex("placement_id");
                                                    if (columnIndex12 >= 0) {
                                                        c18076e.f66956H = cursor.getString(columnIndex12);
                                                        int columnIndex13 = cursor.getColumnIndex("ad_source_id");
                                                        if (columnIndex13 >= 0) {
                                                            c18076e.f66957I = cursor.getString(columnIndex13);
                                                            int columnIndex14 = cursor.getColumnIndex("network_firm_id");
                                                            if (columnIndex14 >= 0) {
                                                                c18076e.f66958J = cursor.getString(columnIndex14);
                                                                int columnIndex15 = cursor.getColumnIndex("app_name");
                                                                if (columnIndex15 >= 0) {
                                                                    c18076e.f66981t = cursor.getString(columnIndex15);
                                                                    int columnIndex16 = cursor.getColumnIndex(C4582g.a.f12044K);
                                                                    if (columnIndex16 >= 0) {
                                                                        c18076e.f66954F = cursor.getString(columnIndex16);
                                                                        int columnIndex17 = cursor.getColumnIndex("dsp_id");
                                                                        if (columnIndex17 >= 0) {
                                                                            c18076e.f66982u = cursor.getString(columnIndex17);
                                                                            int columnIndex18 = cursor.getColumnIndex(C4582g.a.f12046M);
                                                                            if (columnIndex18 >= 0) {
                                                                                c18076e.f66955G = cursor.getString(columnIndex18);
                                                                                int columnIndex19 = cursor.getColumnIndex(C4582g.a.f12047N);
                                                                                if (columnIndex19 >= 0) {
                                                                                    c18076e.f66983v = cursor.getString(columnIndex19);
                                                                                    int columnIndex20 = cursor.getColumnIndex(AbstractC17982f.f66535a);
                                                                                    if (columnIndex20 >= 0) {
                                                                                        c18076e.f66975n = cursor.getInt(columnIndex20);
                                                                                        int columnIndex21 = cursor.getColumnIndex(C4582g.a.f12059k);
                                                                                        if (columnIndex21 >= 0) {
                                                                                            c18076e.f66970i = cursor.getInt(columnIndex21);
                                                                                            int columnIndex22 = cursor.getColumnIndex(C4582g.a.f12060l);
                                                                                            if (columnIndex22 >= 0) {
                                                                                                c18076e.f66971j = cursor.getInt(columnIndex22);
                                                                                                int columnIndex23 = cursor.getColumnIndex(C4582g.a.f12061m);
                                                                                                if (columnIndex23 >= 0) {
                                                                                                    c18076e.f66972k = cursor.getInt(columnIndex23);
                                                                                                    int columnIndex24 = cursor.getColumnIndex(C4582g.a.f12062n);
                                                                                                    if (columnIndex24 >= 0) {
                                                                                                        c18076e.f66973l = cursor.getInt(columnIndex24);
                                                                                                        int columnIndex25 = cursor.getColumnIndex(C4582g.a.f12063o);
                                                                                                        if (columnIndex25 >= 0) {
                                                                                                            c18076e.f66974m = cursor.getInt(columnIndex25);
                                                                                                            int columnIndex26 = cursor.getColumnIndex(C4582g.a.f12066r);
                                                                                                            if (columnIndex26 >= 0) {
                                                                                                                c18076e.f66980s = cursor.getInt(columnIndex26);
                                                                                                                int columnIndex27 = cursor.getColumnIndex(C4582g.a.f12068t);
                                                                                                                if (columnIndex27 >= 0) {
                                                                                                                    c18076e.f66985x = cursor.getInt(columnIndex27);
                                                                                                                    int columnIndex28 = cursor.getColumnIndex(C4582g.a.f12069u);
                                                                                                                    if (columnIndex28 >= 0) {
                                                                                                                        boolean z = true;
                                                                                                                        if (cursor.getInt(columnIndex28) != 1) {
                                                                                                                            z = false;
                                                                                                                        }
                                                                                                                        c18076e.f66986y = z;
                                                                                                                        int columnIndex29 = cursor.getColumnIndex(C4582g.a.f12070v);
                                                                                                                        if (columnIndex29 >= 0) {
                                                                                                                            c18076e.f66987z = cursor.getLong(columnIndex29);
                                                                                                                            int columnIndex30 = cursor.getColumnIndex(C4582g.a.f12071w);
                                                                                                                            if (columnIndex30 >= 0) {
                                                                                                                                c18076e.f66949A = cursor.getLong(columnIndex30);
                                                                                                                                int columnIndex31 = cursor.getColumnIndex("status");
                                                                                                                                if (columnIndex31 >= 0) {
                                                                                                                                    c18076e.f66950B = cursor.getInt(columnIndex31);
                                                                                                                                    int columnIndex32 = cursor.getColumnIndex(C4582g.a.f12073y);
                                                                                                                                    if (columnIndex32 >= 0) {
                                                                                                                                        c18076e.f66951C = cursor.getInt(columnIndex32);
                                                                                                                                        int columnIndex33 = cursor.getColumnIndex("progress");
                                                                                                                                        if (columnIndex33 >= 0) {
                                                                                                                                            c18076e.f66959K = cursor.getLong(columnIndex33);
                                                                                                                                            int columnIndex34 = cursor.getColumnIndex(C4582g.a.f12037D);
                                                                                                                                            if (columnIndex34 >= 0) {
                                                                                                                                                c18076e.f66960L = cursor.getLong(columnIndex34);
                                                                                                                                                int columnIndex35 = cursor.getColumnIndex(AbstractC17982f.f66536b);
                                                                                                                                                if (columnIndex35 >= 0) {
                                                                                                                                                    c18076e.f66976o = cursor.getInt(columnIndex35);
                                                                                                                                                    int columnIndex36 = cursor.getColumnIndex(AbstractC17982f.f66537c);
                                                                                                                                                    if (columnIndex36 >= 0) {
                                                                                                                                                        c18076e.f66977p = cursor.getInt(columnIndex36);
                                                                                                                                                        int columnIndex37 = cursor.getColumnIndex(C4582g.a.f12040G);
                                                                                                                                                        if (columnIndex37 >= 0) {
                                                                                                                                                            c18076e.f66961M = cursor.getLong(columnIndex37);
                                                                                                                                                            int columnIndex38 = cursor.getColumnIndex(C4582g.a.f12042I);
                                                                                                                                                            if (columnIndex38 >= 0) {
                                                                                                                                                                c18076e.f66952D = cursor.getInt(columnIndex38);
                                                                                                                                                                int columnIndex39 = cursor.getColumnIndex(C4582g.a.f12043J);
                                                                                                                                                                if (columnIndex39 >= 0) {
                                                                                                                                                                    c18076e.f66953E = cursor.getInt(columnIndex39);
                                                                                                                                                                    return c18076e;
                                                                                                                                                                }
                                                                                                                                                                throw new IllegalArgumentException("columnIndex must >= 0.");
                                                                                                                                                            }
                                                                                                                                                            throw new IllegalArgumentException("columnIndex must >= 0.");
                                                                                                                                                        }
                                                                                                                                                        throw new IllegalArgumentException("columnIndex must >= 0.");
                                                                                                                                                    }
                                                                                                                                                    throw new IllegalArgumentException("columnIndex must >= 0.");
                                                                                                                                                }
                                                                                                                                                throw new IllegalArgumentException("columnIndex must >= 0.");
                                                                                                                                            }
                                                                                                                                            throw new IllegalArgumentException("columnIndex must >= 0.");
                                                                                                                                        }
                                                                                                                                        throw new IllegalArgumentException("columnIndex must >= 0.");
                                                                                                                                    }
                                                                                                                                    throw new IllegalArgumentException("columnIndex must >= 0.");
                                                                                                                                }
                                                                                                                                throw new IllegalArgumentException("columnIndex must >= 0.");
                                                                                                                            }
                                                                                                                            throw new IllegalArgumentException("columnIndex must >= 0.");
                                                                                                                        }
                                                                                                                        throw new IllegalArgumentException("columnIndex must >= 0.");
                                                                                                                    }
                                                                                                                    throw new IllegalArgumentException("columnIndex must >= 0.");
                                                                                                                }
                                                                                                                throw new IllegalArgumentException("columnIndex must >= 0.");
                                                                                                            }
                                                                                                            throw new IllegalArgumentException("columnIndex must >= 0.");
                                                                                                        }
                                                                                                        throw new IllegalArgumentException("columnIndex must >= 0.");
                                                                                                    }
                                                                                                    throw new IllegalArgumentException("columnIndex must >= 0.");
                                                                                                }
                                                                                                throw new IllegalArgumentException("columnIndex must >= 0.");
                                                                                            }
                                                                                            throw new IllegalArgumentException("columnIndex must >= 0.");
                                                                                        }
                                                                                        throw new IllegalArgumentException("columnIndex must >= 0.");
                                                                                    }
                                                                                    throw new IllegalArgumentException("columnIndex must >= 0.");
                                                                                }
                                                                                throw new IllegalArgumentException("columnIndex must >= 0.");
                                                                            }
                                                                            throw new IllegalArgumentException("columnIndex must >= 0.");
                                                                        }
                                                                        throw new IllegalArgumentException("columnIndex must >= 0.");
                                                                    }
                                                                    throw new IllegalArgumentException("columnIndex must >= 0.");
                                                                }
                                                                throw new IllegalArgumentException("columnIndex must >= 0.");
                                                            }
                                                            throw new IllegalArgumentException("columnIndex must >= 0.");
                                                        }
                                                        throw new IllegalArgumentException("columnIndex must >= 0.");
                                                    }
                                                    throw new IllegalArgumentException("columnIndex must >= 0.");
                                                }
                                                throw new IllegalArgumentException("columnIndex must >= 0.");
                                            }
                                            throw new IllegalArgumentException("columnIndex must >= 0.");
                                        }
                                        throw new IllegalArgumentException("columnIndex must >= 0.");
                                    }
                                    throw new IllegalArgumentException("columnIndex must >= 0.");
                                }
                                throw new IllegalArgumentException("columnIndex must >= 0.");
                            }
                            throw new IllegalArgumentException("columnIndex must >= 0.");
                        }
                        throw new IllegalArgumentException("columnIndex must >= 0.");
                    }
                    throw new IllegalArgumentException("columnIndex must >= 0.");
                }
                throw new IllegalArgumentException("columnIndex must >= 0.");
            }
            throw new IllegalArgumentException("columnIndex must >= 0.");
        }
        throw new IllegalArgumentException("columnIndex must >= 0.");
    }
}
