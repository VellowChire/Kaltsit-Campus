package com.byazt.p692u;

import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteStatement;
import com.byazt.p356et.C7698g;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;

/* JADX INFO: renamed from: com.byazt.u.mj */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_OPEN_SUB_RETRY_TIMES, 120})
public class C10192mj {

    /* JADX INFO: renamed from: a */
    public final String f46093a;

    /* JADX INFO: renamed from: dt */
    public final String[] f46094dt;

    /* JADX INFO: renamed from: i */
    public SQLiteStatement f46095i;

    /* JADX INFO: renamed from: mj */
    public SQLiteStatement f46096mj;

    /* JADX INFO: renamed from: t */
    public final String[] f46097t;

    /* JADX INFO: renamed from: vf */
    public final SQLiteDatabase f46098vf;

    /* JADX INFO: renamed from: w */
    public SQLiteStatement f46099w;

    /* JADX INFO: renamed from: y */
    public SQLiteStatement f46100y;

    public C10192mj(SQLiteDatabase sQLiteDatabase, String str, String[] strArr, String[] strArr2) {
        this.f46098vf = sQLiteDatabase;
        this.f46093a = str;
        this.f46097t = strArr;
        this.f46094dt = strArr2;
    }

    /* JADX INFO: renamed from: vf */
    public SQLiteStatement m49793vf() {
        if (this.f46095i == null) {
            SQLiteStatement sQLiteStatementCompileStatement = this.f46098vf.compileStatement(C7698g.m33345vf("INSERT INTO ", this.f46093a, this.f46097t));
            synchronized (this) {
                try {
                    if (this.f46095i == null) {
                        this.f46095i = sQLiteStatementCompileStatement;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (this.f46095i != sQLiteStatementCompileStatement) {
                sQLiteStatementCompileStatement.close();
            }
        }
        return this.f46095i;
    }

    /* JADX INFO: renamed from: a */
    public SQLiteStatement m49790a() {
        if (this.f46096mj == null) {
            SQLiteStatement sQLiteStatementCompileStatement = this.f46098vf.compileStatement(C7698g.m33346vf(this.f46093a, this.f46094dt));
            synchronized (this) {
                try {
                    if (this.f46096mj == null) {
                        this.f46096mj = sQLiteStatementCompileStatement;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (this.f46096mj != sQLiteStatementCompileStatement) {
                sQLiteStatementCompileStatement.close();
            }
        }
        return this.f46096mj;
    }

    /* JADX INFO: renamed from: t */
    public SQLiteStatement m49792t() {
        if (this.f46099w == null) {
            SQLiteStatement sQLiteStatementCompileStatement = this.f46098vf.compileStatement(C7698g.m33347vf(this.f46093a, this.f46097t, this.f46094dt));
            synchronized (this) {
                try {
                    if (this.f46099w == null) {
                        this.f46099w = sQLiteStatementCompileStatement;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (this.f46099w != sQLiteStatementCompileStatement) {
                sQLiteStatementCompileStatement.close();
            }
        }
        return this.f46099w;
    }

    /* JADX INFO: renamed from: dt */
    public SQLiteStatement m49791dt() {
        if (this.f46100y == null) {
            SQLiteStatement sQLiteStatementCompileStatement = this.f46098vf.compileStatement(C7698g.m33343a(this.f46093a, this.f46097t, this.f46094dt));
            synchronized (this) {
                try {
                    if (this.f46100y == null) {
                        this.f46100y = sQLiteStatementCompileStatement;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (this.f46100y != sQLiteStatementCompileStatement) {
                sQLiteStatementCompileStatement.close();
            }
        }
        return this.f46100y;
    }
}
