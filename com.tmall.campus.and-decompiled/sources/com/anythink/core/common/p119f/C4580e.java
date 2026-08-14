package com.anythink.core.common.p119f;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import com.anythink.core.common.p117d.C4559i;
import com.anythink.core.common.p117d.C4569s;
import com.anythink.core.common.p119f.C4576a;
import com.anythink.core.common.p119f.C4577b;
import com.anythink.core.common.p119f.C4581f;
import com.anythink.core.common.p119f.C4582g;
import com.anythink.core.common.p119f.C4583h;
import com.anythink.core.common.p119f.C4584i;
import com.anythink.core.common.p119f.C4585j;
import com.anythink.core.common.p119f.C4586k;
import com.anythink.core.common.p119f.C4587l;
import com.anythink.core.common.p119f.C4589n;
import com.anythink.core.common.p119f.C4590o;
import com.anythink.core.common.p119f.C4591p;
import com.anythink.core.common.p119f.C4592q;
import com.anythink.core.common.p119f.C4594s;
import com.anythink.core.p212d.p214b.C5255e;

/* JADX INFO: renamed from: com.anythink.core.common.f.e */
/* JADX INFO: loaded from: classes2.dex */
public class C4580e extends AbstractC4579d {

    /* JADX INFO: renamed from: a */
    private static C4580e f12023a;

    @Override // com.anythink.core.common.p119f.AbstractC4579d
    /* JADX INFO: renamed from: d */
    public final int mo8506d() {
        return 20;
    }

    private C4580e(Context context) {
        super(context);
    }

    /* JADX INFO: renamed from: a */
    public static C4580e m8507a(Context context) {
        if (f12023a == null) {
            synchronized (C4580e.class) {
                try {
                    if (f12023a == null) {
                        f12023a = new C4580e(context.getApplicationContext());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f12023a;
    }

    @Override // com.anythink.core.common.p119f.AbstractC4579d
    /* JADX INFO: renamed from: c */
    public final String mo8505c() {
        return "anythink.db";
    }

    @Override // com.anythink.core.common.p119f.AbstractC4579d
    /* JADX INFO: renamed from: a */
    public final void mo8501a(SQLiteDatabase sQLiteDatabase) {
        m8508c(sQLiteDatabase);
    }

    @Override // com.anythink.core.common.p119f.AbstractC4579d
    /* JADX INFO: renamed from: a */
    public final void mo8502a(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        for (int i3 = i; i3 < i2; i3++) {
            switch (i3) {
                case 1:
                case 2:
                    m8509d(sQLiteDatabase);
                    m8508c(sQLiteDatabase);
                    break;
                case 3:
                    sQLiteDatabase.execSQL(C4592q.a.f12180j);
                    break;
                case 4:
                    sQLiteDatabase.execSQL(C4590o.a.f12155h);
                    sQLiteDatabase.execSQL(C4591p.a.f12168j);
                    break;
                case 5:
                    sQLiteDatabase.execSQL(C4584i.a.f12093h);
                    sQLiteDatabase.execSQL(C4583h.a.f12082f);
                    break;
                case 6:
                    sQLiteDatabase.execSQL(C4587l.a.f12130g);
                    break;
                case 7:
                    sQLiteDatabase.execSQL(C4594s.a.f12191h);
                    break;
                case 8:
                    sQLiteDatabase.execSQL(C4589n.b.f12145i);
                    sQLiteDatabase.execSQL("DROP TABLE IF EXISTS 'request_info'");
                    sQLiteDatabase.execSQL(C4586k.a.f12119i);
                    break;
                case 9:
                    sQLiteDatabase.execSQL(C5255e.a.f18118l);
                    break;
                case 10:
                    try {
                        sQLiteDatabase.execSQL(C5255e.a.f18118l);
                        break;
                    } catch (Throwable unused) {
                    }
                    sQLiteDatabase.execSQL("DROP TABLE IF EXISTS 'offer_data_cache'");
                    sQLiteDatabase.execSQL(C4591p.a.f12168j);
                    break;
                case 11:
                    sQLiteDatabase.execSQL(C5255e.a.f18119m);
                    sQLiteDatabase.execSQL(C5255e.a.f18120n);
                    break;
                case 12:
                    sQLiteDatabase.execSQL(C4582g.a.f12048O);
                    break;
                case 13:
                    sQLiteDatabase.execSQL("DROP TABLE IF EXISTS 'offer_data_cache'");
                    sQLiteDatabase.execSQL(C4591p.a.f12168j);
                    break;
                case 14:
                    sQLiteDatabase.execSQL(C4587l.a.f12131h);
                    break;
                case 15:
                    if (i == 15) {
                        sQLiteDatabase.execSQL(C4587l.a.f12132i);
                    }
                    break;
                case 16:
                    sQLiteDatabase.execSQL(C4585j.a.f12102g);
                    sQLiteDatabase.execSQL(C4585j.a.f12103h);
                    sQLiteDatabase.execSQL(C4585j.a.f12104i);
                    sQLiteDatabase.execSQL(C4585j.a.f12105j);
                    sQLiteDatabase.execSQL(C4585j.a.f12106k);
                    sQLiteDatabase.execSQL(C4585j.a.f12107l);
                    break;
                case 17:
                    sQLiteDatabase.execSQL(C4577b.a.f12019h);
                    break;
                case 18:
                    sQLiteDatabase.execSQL(C4576a.a.f12006r);
                    break;
                case 19:
                    try {
                        sQLiteDatabase.execSQL(C4576a.a.f12007s);
                        sQLiteDatabase.execSQL(C4576a.a.f12008t);
                        sQLiteDatabase.execSQL(C4576a.a.f12009u);
                    } catch (Throwable unused2) {
                    }
                    break;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    private void m8508c(SQLiteDatabase sQLiteDatabase) {
        try {
            sQLiteDatabase.execSQL(C4581f.a.f12031f);
            sQLiteDatabase.execSQL(C4586k.a.f12119i);
            mo8502a(sQLiteDatabase, 3, 20);
            C4569s.m8182b().m8317g();
            String str = C4559i.f11261a;
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: d */
    private static void m8509d(SQLiteDatabase sQLiteDatabase) {
        try {
            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS 'sdkconfig'");
            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS 'request_info'");
            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS 'placement_ad_impression'");
            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS 'offer_action_record'");
            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS 'offer_data_cache'");
            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS 'dsp_offer_show_record'");
            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS 'dsp_offer_install_record'");
            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS 'inspect_info'");
            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS 'video_res_cache_info'");
            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS 'notice_url_fail_info'");
            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS 'user_value_placement'");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.anythink.core.common.p119f.AbstractC4579d
    /* JADX INFO: renamed from: b */
    public final void mo8504b(SQLiteDatabase sQLiteDatabase) {
        m8509d(sQLiteDatabase);
        m8508c(sQLiteDatabase);
    }

    /* JADX INFO: renamed from: e */
    private void m8510e(SQLiteDatabase sQLiteDatabase) {
        m8509d(sQLiteDatabase);
        m8508c(sQLiteDatabase);
    }
}
