package com.xiaomi.push;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Random;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.xiaomi.push.ch */
/* JADX INFO: loaded from: classes8.dex */
public class C24224ch {

    /* JADX INFO: renamed from: a */
    public static volatile C24224ch f76199a;

    /* JADX INFO: renamed from: a */
    public Context f76200a;

    /* JADX INFO: renamed from: a */
    public final HashMap<String, AbstractC24223cf> f76202a = new HashMap<>();

    /* JADX INFO: renamed from: a */
    public ThreadPoolExecutor f76203a = new ThreadPoolExecutor(1, 1, 15, TimeUnit.SECONDS, new LinkedBlockingQueue());

    /* JADX INFO: renamed from: a */
    public final ArrayList<a> f76201a = new ArrayList<>();

    /* JADX INFO: renamed from: com.xiaomi.push.ch$a */
    public static abstract class a implements Runnable {

        /* JADX INFO: renamed from: a */
        public a f76206a;

        /* JADX INFO: renamed from: a */
        public String f76207a;

        /* JADX INFO: renamed from: a */
        public WeakReference<Context> f76208a;

        /* JADX INFO: renamed from: b */
        public String f76210b;

        /* JADX INFO: renamed from: a */
        public AbstractC24223cf f76205a = null;

        /* JADX INFO: renamed from: a */
        public Random f76209a = new Random();

        /* JADX INFO: renamed from: a */
        public int f76204a = 0;

        public a(String str) {
            this.f76207a = str;
        }

        /* JADX INFO: renamed from: a */
        public SQLiteDatabase mo84299a() {
            return this.f76205a.getWritableDatabase();
        }

        /* JADX INFO: renamed from: a */
        public Object mo84289a() {
            return null;
        }

        /* JADX INFO: renamed from: a */
        public String m84300a() {
            return this.f76207a;
        }

        /* JADX INFO: renamed from: a */
        public void m84301a(Context context) {
            a aVar = this.f76206a;
            if (aVar != null) {
                aVar.mo84286a(context, mo84289a());
            }
            m84304b(context);
        }

        /* JADX INFO: renamed from: a */
        public abstract void mo84302a(Context context, SQLiteDatabase sQLiteDatabase);

        /* JADX INFO: renamed from: a */
        public void mo84286a(Context context, Object obj) {
            C24224ch.m84294a(context).m84297a(this);
        }

        /* JADX INFO: renamed from: a */
        public void m84303a(a aVar) {
            this.f76206a = aVar;
        }

        /* JADX INFO: renamed from: b */
        public void m84304b(Context context) {
        }

        @Override // java.lang.Runnable
        public final void run() {
            Context context;
            WeakReference<Context> weakReference = this.f76208a;
            if (weakReference == null || (context = weakReference.get()) == null || context.getFilesDir() == null || this.f76205a == null || TextUtils.isEmpty(this.f76207a)) {
                return;
            }
            File file = new File(this.f76207a);
            AbstractRunnableC24529w.m86365a(context, new File(file.getParentFile(), C24203bm.m84192b(file.getAbsolutePath())), new RunnableC24225cj(this, context));
        }
    }

    /* JADX INFO: renamed from: com.xiaomi.push.ch$b */
    public static abstract class b<T> extends a {

        /* JADX INFO: renamed from: a */
        public int f76211a;

        /* JADX INFO: renamed from: a */
        public String f76212a;

        /* JADX INFO: renamed from: a */
        public List<String> f76213a;

        /* JADX INFO: renamed from: a */
        public String[] f76214a;

        /* JADX INFO: renamed from: b */
        public List<T> f76215b;

        /* JADX INFO: renamed from: c */
        public String f76216c;

        /* JADX INFO: renamed from: d */
        public String f76217d;

        /* JADX INFO: renamed from: e */
        public String f76218e;

        public b(String str, List<String> list, String str2, String[] strArr, String str3, String str4, String str5, int i) {
            super(str);
            this.f76215b = new ArrayList();
            this.f76213a = list;
            this.f76212a = str2;
            this.f76214a = strArr;
            this.f76216c = str3;
            this.f76217d = str4;
            this.f76218e = str5;
            this.f76211a = i;
        }

        @Override // com.xiaomi.push.C24224ch.a
        /* JADX INFO: renamed from: a */
        public SQLiteDatabase mo84299a() {
            return ((a) this).f76205a.getReadableDatabase();
        }

        /* JADX INFO: renamed from: a */
        public abstract T mo84288a(Context context, Cursor cursor);

        @Override // com.xiaomi.push.C24224ch.a
        /* JADX INFO: renamed from: a */
        public void mo84302a(Context context, SQLiteDatabase sQLiteDatabase) {
            String[] strArr;
            this.f76215b.clear();
            List<String> list = this.f76213a;
            if (list == null || list.size() <= 0) {
                strArr = null;
            } else {
                String[] strArr2 = new String[this.f76213a.size()];
                this.f76213a.toArray(strArr2);
                strArr = strArr2;
            }
            int i = this.f76211a;
            Cursor cursorQuery = sQLiteDatabase.query(super.f76210b, strArr, this.f76212a, this.f76214a, this.f76216c, this.f76217d, this.f76218e, i > 0 ? String.valueOf(i) : null);
            if (cursorQuery != null && cursorQuery.moveToFirst()) {
                do {
                    T tMo84288a = mo84288a(context, cursorQuery);
                    if (tMo84288a != null) {
                        this.f76215b.add(tMo84288a);
                    }
                } while (cursorQuery.moveToNext());
                cursorQuery.close();
            }
            mo84290a(context, (List) this.f76215b);
        }

        /* JADX INFO: renamed from: a */
        public abstract void mo84290a(Context context, List<T> list);
    }

    /* JADX INFO: renamed from: com.xiaomi.push.ch$d */
    public static class d extends a {

        /* JADX INFO: renamed from: a */
        public String f76219a;

        /* JADX INFO: renamed from: a */
        public String[] f76220a;

        public d(String str, String str2, String[] strArr) {
            super(str);
            this.f76219a = str2;
            this.f76220a = strArr;
        }

        @Override // com.xiaomi.push.C24224ch.a
        /* JADX INFO: renamed from: a */
        public void mo84302a(Context context, SQLiteDatabase sQLiteDatabase) {
            sQLiteDatabase.delete(this.f76210b, this.f76219a, this.f76220a);
        }
    }

    /* JADX INFO: renamed from: com.xiaomi.push.ch$e */
    public static class e extends a {

        /* JADX INFO: renamed from: a */
        public ContentValues f76221a;

        public e(String str, ContentValues contentValues) {
            super(str);
            this.f76221a = contentValues;
        }

        @Override // com.xiaomi.push.C24224ch.a
        /* JADX INFO: renamed from: a */
        public void mo84302a(Context context, SQLiteDatabase sQLiteDatabase) {
            sQLiteDatabase.insert(this.f76210b, null, this.f76221a);
        }
    }

    public C24224ch(Context context) {
        this.f76200a = context;
    }

    /* JADX INFO: renamed from: a */
    public static C24224ch m84294a(Context context) {
        if (f76199a == null) {
            synchronized (C24224ch.class) {
                try {
                    if (f76199a == null) {
                        f76199a = new C24224ch(context);
                    }
                } finally {
                }
            }
        }
        return f76199a;
    }

    /* JADX INFO: renamed from: a */
    public final AbstractC24223cf m84295a(String str) {
        AbstractC24223cf abstractC24223cf = this.f76202a.get(str);
        if (abstractC24223cf == null) {
            synchronized (this.f76202a) {
                try {
                    if (abstractC24223cf == null) {
                        throw null;
                    }
                } finally {
                }
            }
        }
        return abstractC24223cf;
    }

    /* JADX INFO: renamed from: a */
    public String m84296a(String str) {
        return m84295a(str).m84293a();
    }

    /* JADX INFO: renamed from: a */
    public void m84297a(a aVar) {
        if (aVar != null) {
            throw new IllegalStateException("should exec init method first!");
        }
    }

    /* JADX INFO: renamed from: a */
    public void m84298a(Runnable runnable) {
        if (this.f76203a.isShutdown()) {
            return;
        }
        this.f76203a.execute(runnable);
    }
}
