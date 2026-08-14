package com.byazt.xek;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import com.byazt.bhi.C7234t;
import com.byazt.p325di.C7516w;
import com.byazt.p404hb.C8102a;
import com.byazt.p505ln.C8826qa;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p700uj.C10221dt;
import com.byazt.p700uj.C10223mj;
import com.byazt.p700uj.C10225vf;
import com.byazt.p700uj.C10226w;
import com.byazt.p794yq.C10940a;
import com.byazt.wft.C10438t;

/* JADX INFO: renamed from: com.byazt.xek.a */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 14, 63})
public class C10692a extends AbstractC10693t {

    /* JADX INFO: renamed from: a */
    public final String f48991a;

    public C10692a(Context context, int i) {
        super(context, "ttopensdk.db", i);
        this.f48991a = "OldSqliteDatabase";
    }

    @Override // com.byazt.xek.AbstractC10693t
    /* JADX INFO: renamed from: vf */
    public void mo52502vf(SQLiteDatabase sQLiteDatabase, Context context) {
        C10940a.f49817t.get();
        sQLiteDatabase.execSQL(C10226w.m49917dt("adevent"));
        sQLiteDatabase.execSQL(C10221dt.m49899a("loghighpriority"));
        sQLiteDatabase.execSQL(C10223mj.m49903dt("logstats"));
        sQLiteDatabase.execSQL(C10225vf.m49915a("logstatsbatch"));
        sQLiteDatabase.execSQL(C7516w.m32145a());
        sQLiteDatabase.execSQL(C8102a.m36389t());
        sQLiteDatabase.execSQL(C10438t.m50955t());
        sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS setting_base_info (_id INTEGER PRIMARY KEY,value TEXT)");
        sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS setting_global_info (_id INTEGER PRIMARY KEY,value TEXT)");
        sQLiteDatabase.execSQL(C7234t.m29850t());
    }

    @Override // com.byazt.xek.AbstractC10693t
    /* JADX INFO: renamed from: vf */
    public void mo52501vf(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        while (i < i2) {
            switch (i) {
                case 1:
                    m52499a(sQLiteDatabase, i, i2);
                    break;
                case 2:
                    sQLiteDatabase.execSQL("DROP TABLE IF EXISTS 'ad_video_info';");
                    m52499a(sQLiteDatabase, i, i2);
                    break;
                case 3:
                    sQLiteDatabase.execSQL(C10223mj.m49903dt("logstats"));
                    m52499a(sQLiteDatabase, i, i2);
                    break;
                case 4:
                    sQLiteDatabase.execSQL(C8102a.m36389t());
                    m52499a(sQLiteDatabase, i, i2);
                    break;
                case 5:
                    sQLiteDatabase.execSQL(C10225vf.m49915a("logstatsbatch"));
                    m52499a(sQLiteDatabase, i, i2);
                    break;
                case 6:
                case 8:
                case 9:
                    m52499a(sQLiteDatabase, i, i2);
                    break;
                case 7:
                    sQLiteDatabase.execSQL(C10438t.m50955t());
                    sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS setting_base_info (_id INTEGER PRIMARY KEY,value TEXT)");
                    sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS setting_global_info (_id INTEGER PRIMARY KEY,value TEXT)");
                    m52499a(sQLiteDatabase, i, i2);
                    break;
                case 10:
                case 11:
                    try {
                        m52500t(sQLiteDatabase, i, i2);
                    } catch (Exception e) {
                        C8826qa.m41125dt("OldSqliteDatabase", "database onUpgrade error version: " + i + ", msg: " + e.getMessage());
                    }
                    break;
            }
            i++;
        }
    }

    /* JADX INFO: renamed from: a */
    private void m52499a(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        sQLiteDatabase.execSQL(C10226w.m49919i("adevent"));
        sQLiteDatabase.execSQL(C10221dt.m49900t("loghighpriority"));
        sQLiteDatabase.execSQL(C10223mj.m49905i("logstats"));
        sQLiteDatabase.execSQL(C10225vf.m49916t("logstatsbatch"));
        m52500t(sQLiteDatabase, i, i2);
    }

    /* JADX INFO: renamed from: t */
    private void m52500t(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        sQLiteDatabase.execSQL(C7516w.m32147t());
        sQLiteDatabase.execSQL(C7516w.m32146dt());
    }
}
