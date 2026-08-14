package com.byazt.p820zq;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import com.byazt.p420hs.C8155a;
import com.byazt.p505ln.C8826qa;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;

/* JADX INFO: renamed from: com.byazt.zq.mj */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1247, 120})
public class C11173mj {

    /* JADX INFO: renamed from: t */
    public static final Object f51243t = new Object();

    /* JADX INFO: renamed from: a */
    public Context f51244a;

    /* JADX INFO: renamed from: vf */
    public vf f51245vf;

    public C11173mj(Context context) {
        try {
            this.f51244a = context == null ? C8155a.getContext() : context.getApplicationContext();
            if (this.f51245vf == null) {
                this.f51245vf = new vf();
            }
        } catch (Throwable th) {
            C8826qa.m41139vf(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Context getContext() {
        Context context = this.f51244a;
        return context == null ? C8155a.getContext() : context;
    }

    /* JADX INFO: renamed from: com.byazt.zq.mj$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 1247, MediaPlayer.MEDIA_PLAYER_OPTION_SECURE_BUFFER_THRESHOLD})
    public class vf {

        /* JADX INFO: renamed from: a */
        public SQLiteDatabase f51246a = null;

        public vf() {
        }

        /* JADX INFO: renamed from: a */
        private void m54843a() {
            try {
                synchronized (C11173mj.f51243t) {
                    try {
                        SQLiteDatabase sQLiteDatabase = this.f51246a;
                        if (sQLiteDatabase == null || !sQLiteDatabase.isOpen()) {
                            SQLiteDatabase writableDatabase = new C11177y(C11173mj.this.getContext(), "tt_mediation_open_sdk.db", 4).getWritableDatabase();
                            this.f51246a = writableDatabase;
                            writableDatabase.setLockingEnabled(false);
                        }
                    } finally {
                    }
                }
            } catch (Throwable th) {
                C8826qa.m41139vf(th);
                m54844t();
            }
        }

        /* JADX INFO: renamed from: vf */
        public SQLiteDatabase m54845vf() {
            m54843a();
            return this.f51246a;
        }

        /* JADX INFO: renamed from: t */
        private boolean m54844t() {
            SQLiteDatabase sQLiteDatabase = this.f51246a;
            return sQLiteDatabase != null && sQLiteDatabase.isOpen() && sQLiteDatabase.inTransaction();
        }
    }

    /* JADX INFO: renamed from: vf */
    public vf m54842vf() {
        return this.f51245vf;
    }
}
