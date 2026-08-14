package com.byazt.qov;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import com.byazt.p376ft.InterfaceC7881w;
import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: renamed from: com.byazt.qov.a */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 2493, 63})
public class C9631a implements InterfaceC7881w {

    /* JADX INFO: renamed from: vf */
    public static final C9631a f43267vf = new C9631a();

    /* JADX INFO: renamed from: a */
    public volatile SQLiteDatabase f43268a;

    @Override // com.byazt.p376ft.InterfaceC7881w
    /* JADX INFO: renamed from: t */
    public String mo34840t() {
        return null;
    }

    @Override // com.byazt.p376ft.InterfaceC7881w
    /* JADX INFO: renamed from: w */
    public String mo34843w() {
        return null;
    }

    @Override // com.byazt.p376ft.InterfaceC7881w
    /* JADX INFO: renamed from: vf */
    public SQLiteDatabase mo34841vf(Context context) {
        if (this.f43268a == null) {
            synchronized (this) {
                try {
                    if (this.f43268a == null) {
                        this.f43268a = new C9632vf(context, this).getWritableDatabase();
                    }
                } finally {
                }
            }
        }
        return this.f43268a;
    }

    @Override // com.byazt.p376ft.InterfaceC7881w
    /* JADX INFO: renamed from: vf */
    public String mo34842vf() {
        return "loghighpriority";
    }

    @Override // com.byazt.p376ft.InterfaceC7881w
    /* JADX INFO: renamed from: a */
    public String mo34837a() {
        return "adevent";
    }

    @Override // com.byazt.p376ft.InterfaceC7881w
    /* JADX INFO: renamed from: dt */
    public String mo34838dt() {
        return "logstats";
    }

    @Override // com.byazt.p376ft.InterfaceC7881w
    /* JADX INFO: renamed from: i */
    public String mo34839i() {
        return "logstatsbatch";
    }
}
