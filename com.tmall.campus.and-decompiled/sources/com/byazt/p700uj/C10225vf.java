package com.byazt.p700uj;

import android.content.Context;
import com.byazt.p254ad.C6963vf;
import com.byazt.p376ft.InterfaceC7873a;
import com.byazt.p376ft.InterfaceC7877i;
import com.byazt.p589pn.C9501vf;
import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: renamed from: com.byazt.uj.vf */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1985, 16})
public class C10225vf extends C10223mj {
    @Override // com.byazt.p700uj.C10223mj
    /* JADX INFO: renamed from: a */
    public byte mo49909a() {
        return (byte) 1;
    }

    @Override // com.byazt.p700uj.C10223mj
    /* JADX INFO: renamed from: t */
    public byte mo49910t() {
        return (byte) 3;
    }

    public C10225vf(Context context, C9501vf c9501vf, InterfaceC7877i interfaceC7877i) {
        super(context, c9501vf, interfaceC7877i);
    }

    @Override // com.byazt.p700uj.C10223mj, com.byazt.p700uj.AbstractC10220a
    /* JADX INFO: renamed from: vf */
    public String mo49896vf() {
        return ((C10223mj) this).f46217a.mo34784a().mo34839i();
    }

    @Override // com.byazt.p700uj.C10223mj, com.byazt.p629rj.AbstractC9768vf
    /* JADX INFO: renamed from: vf */
    public boolean mo38743vf(InterfaceC7873a interfaceC7873a) {
        return C6963vf.m26551mj(interfaceC7873a);
    }

    /* JADX INFO: renamed from: a */
    public static String m49915a(String str) {
        return "CREATE TABLE IF NOT EXISTS " + str + " (_id INTEGER PRIMARY KEY AUTOINCREMENT,id TEXT UNIQUE,value TEXT ,gen_time TEXT , retry INTEGER default 0 , encrypt INTEGER default 0)";
    }

    /* JADX INFO: renamed from: t */
    public static String m49916t(String str) {
        return "ALTER TABLE " + str + " ADD COLUMN encrypt INTEGER default 0";
    }
}
