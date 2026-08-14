package com.anythink.core.common.p119f;

import android.content.ContentValues;
import android.database.Cursor;
import com.anythink.core.common.p114a.C4530j;
import com.anythink.core.common.p114a.C4531k;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.anythink.core.common.f.h */
/* JADX INFO: loaded from: classes2.dex */
public class C4583h extends C4578c<C4531k> {

    /* JADX INFO: renamed from: b */
    private static volatile C4583h f12075b;

    /* JADX INFO: renamed from: a */
    private final String f12076a;

    /* JADX INFO: renamed from: com.anythink.core.common.f.h$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        public static final String f12077a = "dsp_offer_install_record";

        /* JADX INFO: renamed from: b */
        public static final String f12078b = "dsp_id";

        /* JADX INFO: renamed from: c */
        public static final String f12079c = "dsp_offer_id";

        /* JADX INFO: renamed from: d */
        public static final String f12080d = "package_name";

        /* JADX INFO: renamed from: e */
        public static final String f12081e = "last_update_time";

        /* JADX INFO: renamed from: f */
        public static final String f12082f = "CREATE TABLE IF NOT EXISTS dsp_offer_install_record(dsp_id TEXT ,dsp_offer_id TEXT ,package_name TEXT ,last_update_time INTEGER)";
    }

    private C4583h(AbstractC4579d abstractC4579d) {
        super(abstractC4579d);
        this.f12076a = C4583h.class.getName();
    }

    /* JADX INFO: renamed from: a */
    public static C4583h m8537a(AbstractC4579d abstractC4579d) {
        if (f12075b == null) {
            synchronized (C4583h.class) {
                try {
                    if (f12075b == null) {
                        f12075b = new C4583h(abstractC4579d);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f12075b;
    }

    /* JADX INFO: renamed from: a */
    public final synchronized long m8540a(C4531k c4531k) {
        if (m8499d() == null) {
            return -1L;
        }
        if (!m8539a(c4531k.m7883a(), c4531k.m7885b())) {
            try {
                ContentValues contentValues = new ContentValues();
                contentValues.put("dsp_id", c4531k.m7883a());
                contentValues.put("dsp_offer_id", c4531k.m7885b());
                contentValues.put("package_name", c4531k.m7887c());
                contentValues.put("last_update_time", Long.valueOf(System.currentTimeMillis()));
                return m8499d().insert(a.f12077a, null, contentValues);
            } catch (Exception unused) {
            }
        }
        return -1L;
    }

    /* JADX INFO: renamed from: a */
    private synchronized boolean m8539a(String str, String str2) {
        Cursor cursorQuery = null;
        try {
            try {
                cursorQuery = m8498c().query(a.f12077a, null, "dsp_id = ?  AND dsp_offer_id = ? ", new String[]{str, str2}, null, null, null);
            } finally {
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
            }
        } catch (Exception unused) {
            if (cursorQuery != null) {
            }
        } catch (OutOfMemoryError unused2) {
            System.gc();
            if (cursorQuery != null) {
            }
        } catch (Throwable unused3) {
            if (cursorQuery != null) {
            }
        }
        if (cursorQuery == null || cursorQuery.getCount() <= 0) {
            return false;
        }
        cursorQuery.close();
        cursorQuery.close();
        return true;
        return false;
    }

    /* JADX INFO: renamed from: a */
    public final synchronized List<C4530j> m8541a(int i) {
        ArrayList arrayList = new ArrayList();
        if (i <= 0) {
            return arrayList;
        }
        Cursor cursorQuery = null;
        try {
            try {
                cursorQuery = m8498c().query(a.f12077a, null, null, null, null, null, "last_update_time DESC", String.valueOf(i));
                List<C4531k> listM8538a = m8538a(cursorQuery);
                cursorQuery.close();
                arrayList.addAll(listM8538a);
            } catch (Throwable th) {
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                throw th;
            }
        } catch (Exception unused) {
            if (cursorQuery != null) {
            }
            return arrayList;
        } catch (OutOfMemoryError unused2) {
            System.gc();
            if (cursorQuery != null) {
            }
            return arrayList;
        } catch (Throwable unused3) {
            if (cursorQuery != null) {
            }
            return arrayList;
        }
        cursorQuery.close();
        return arrayList;
    }

    /* JADX INFO: renamed from: a */
    private synchronized List<C4531k> m8538a(Cursor cursor) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        if (cursor != null) {
            if (cursor.getCount() > 0) {
                while (cursor.moveToNext()) {
                    try {
                        C4531k c4531k = new C4531k();
                        c4531k.m7884a(cursor.getString(cursor.getColumnIndex("dsp_id")));
                        c4531k.m7886b(cursor.getString(cursor.getColumnIndex("dsp_offer_id")));
                        c4531k.m7888c(cursor.getString(cursor.getColumnIndex("package_name")));
                        arrayList.add(c4531k);
                    } catch (Throwable unused) {
                    }
                }
            }
        }
        return arrayList;
    }
}
