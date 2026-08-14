package com.anythink.core.common.p119f;

import android.content.ContentValues;
import android.database.Cursor;
import android.text.TextUtils;
import com.anythink.core.common.p114a.C4534n;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.anythink.core.common.f.s */
/* JADX INFO: loaded from: classes2.dex */
public class C4594s extends C4578c<C4534n> {

    /* JADX INFO: renamed from: b */
    private static volatile C4594s f12182b;

    /* JADX INFO: renamed from: a */
    private final String f12183a;

    /* JADX INFO: renamed from: com.anythink.core.common.f.s$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        public static final String f12184a = "video_res_cache_info";

        /* JADX INFO: renamed from: b */
        public static final String f12185b = "video_url";

        /* JADX INFO: renamed from: c */
        public static final String f12186c = "file_path";

        /* JADX INFO: renamed from: d */
        public static final String f12187d = "ready_rate";

        /* JADX INFO: renamed from: e */
        public static final String f12188e = "download_size";

        /* JADX INFO: renamed from: f */
        public static final String f12189f = "total_size";

        /* JADX INFO: renamed from: g */
        public static final String f12190g = "update_time";

        /* JADX INFO: renamed from: h */
        public static final String f12191h = "CREATE TABLE IF NOT EXISTS video_res_cache_info(video_url TEXT, file_path TEXT, ready_rate INTEGER, download_size INTEGER, total_size INTEGER, update_time INTEGER )";
    }

    private C4594s(AbstractC4579d abstractC4579d) {
        super(abstractC4579d);
        this.f12183a = C4594s.class.getSimpleName();
    }

    /* JADX INFO: renamed from: a */
    public static C4594s m8610a(AbstractC4579d abstractC4579d) {
        if (f12182b == null) {
            synchronized (C4591p.class) {
                try {
                    if (f12182b == null) {
                        f12182b = new C4594s(abstractC4579d);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f12182b;
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m8615a(String str, String str2, long j, long j2, int i) {
        if (!TextUtils.isEmpty(str)) {
            if (!TextUtils.isEmpty(str2)) {
                try {
                    ContentValues contentValues = new ContentValues();
                    contentValues.put(a.f12185b, str);
                    contentValues.put("file_path", str2);
                    contentValues.put(a.f12187d, Integer.valueOf(i));
                    contentValues.put(a.f12188e, Long.valueOf(j2));
                    contentValues.put(a.f12189f, Long.valueOf(j));
                    contentValues.put("update_time", Long.valueOf(System.currentTimeMillis()));
                    if (m8611d(str)) {
                        m8499d().update(a.f12184a, contentValues, "video_url = ? ", new String[]{str});
                    } else {
                        m8499d().insert(a.f12184a, null, contentValues);
                    }
                } catch (Throwable unused) {
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final C4534n m8614a(String str) {
        Cursor cursorQuery;
        try {
            cursorQuery = m8498c().query(a.f12184a, null, "video_url=?", new String[]{str}, null, null, null);
            try {
                if (cursorQuery.moveToNext()) {
                    C4534n c4534n = new C4534n();
                    c4534n.m7906a(str);
                    c4534n.m7909b(cursorQuery.getString(cursorQuery.getColumnIndex("file_path")));
                    c4534n.m7904a(cursorQuery.getInt(cursorQuery.getColumnIndex(a.f12187d)));
                    c4534n.m7908b(cursorQuery.getLong(cursorQuery.getColumnIndex(a.f12188e)));
                    c4534n.m7905a(cursorQuery.getLong(cursorQuery.getColumnIndex(a.f12189f)));
                    c4534n.m7911c(cursorQuery.getLong(cursorQuery.getColumnIndex("update_time")));
                    cursorQuery.close();
                    cursorQuery.close();
                    return c4534n;
                }
            } catch (Throwable unused) {
                if (cursorQuery != null) {
                }
                return null;
            }
        } catch (Throwable unused2) {
            cursorQuery = null;
        }
        cursorQuery.close();
        return null;
    }

    /* JADX INFO: renamed from: b */
    public final void m8617b(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            ContentValues contentValues = new ContentValues();
            contentValues.put("update_time", Long.valueOf(System.currentTimeMillis()));
            m8499d().update(a.f12184a, contentValues, "video_url = ? ", new String[]{str});
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public final long m8613a() {
        Cursor cursorQuery;
        try {
            cursorQuery = m8498c().query(a.f12184a, new String[]{"sum(download_size)"}, null, null, null, null, null);
        } catch (Throwable unused) {
            cursorQuery = null;
        }
        try {
            if (cursorQuery.moveToNext()) {
                long j = cursorQuery.getLong(0);
                cursorQuery.close();
                cursorQuery.close();
                return j;
            }
        } catch (Throwable unused2) {
            if (cursorQuery == null) {
                return 0L;
            }
        }
        cursorQuery.close();
        return 0L;
    }

    /* JADX INFO: renamed from: b */
    public final List<C4534n> m8616b() {
        Cursor cursorQuery;
        ArrayList arrayList = new ArrayList();
        try {
            cursorQuery = m8498c().query(a.f12184a, null, null, null, null, null, "update_time DESC");
        } catch (Throwable unused) {
            cursorQuery = null;
        }
        try {
            if (cursorQuery.getCount() > 0 && cursorQuery.moveToPosition(((int) Math.round(((((double) cursorQuery.getCount()) * 1.0d) + 1.0d) / 2.0d)) - 1)) {
                long j = cursorQuery.getLong(cursorQuery.getColumnIndex("update_time"));
                do {
                    C4534n c4534n = new C4534n();
                    c4534n.m7906a(cursorQuery.getString(cursorQuery.getColumnIndex(a.f12185b)));
                    c4534n.m7909b(cursorQuery.getString(cursorQuery.getColumnIndex("file_path")));
                    c4534n.m7904a(cursorQuery.getInt(cursorQuery.getColumnIndex(a.f12187d)));
                    c4534n.m7908b(cursorQuery.getLong(cursorQuery.getColumnIndex(a.f12188e)));
                    c4534n.m7905a(cursorQuery.getLong(cursorQuery.getColumnIndex(a.f12189f)));
                    c4534n.m7911c(cursorQuery.getLong(cursorQuery.getColumnIndex("update_time")));
                    arrayList.add(c4534n);
                } while (cursorQuery.moveToNext());
                m8499d().delete(a.f12184a, "update_time<=?", new String[]{String.valueOf(j)});
            }
        } catch (Throwable unused2) {
            if (cursorQuery != null) {
            }
            return arrayList;
        }
        cursorQuery.close();
        return arrayList;
    }

    /* JADX INFO: renamed from: e */
    private void m8612e() {
        try {
            Cursor cursorQuery = m8498c().query(a.f12184a, null, null, null, null, null, null);
            if (cursorQuery != null) {
                cursorQuery.close();
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m8618c(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            m8499d().delete(a.f12184a, "video_url=?", new String[]{str});
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: d */
    private boolean m8611d(String str) {
        Cursor cursorQuery;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            cursorQuery = m8498c().query(a.f12184a, new String[]{a.f12185b}, "video_url=?", new String[]{str}, null, null, null);
            if (cursorQuery != null) {
                try {
                    if (cursorQuery.getCount() > 0) {
                        cursorQuery.close();
                        cursorQuery.close();
                        return true;
                    }
                } catch (Throwable unused) {
                    if (cursorQuery != null) {
                    }
                    return false;
                }
            }
        } catch (Throwable unused2) {
            cursorQuery = null;
        }
        if (cursorQuery != null) {
            cursorQuery.close();
        }
        return false;
    }
}
