package com.byazt.p700uj;

import android.content.Context;
import com.byazt.p254ad.C6963vf;
import com.byazt.p376ft.InterfaceC7873a;
import com.byazt.p376ft.InterfaceC7877i;
import com.byazt.p376ft.InterfaceC7881w;
import com.byazt.p589pn.C9501vf;
import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: renamed from: com.byazt.uj.dt */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1985, 71})
public class C10221dt extends C10226w {
    @Override // com.byazt.p700uj.C10226w
    /* JADX INFO: renamed from: a */
    public byte mo49901a() {
        return (byte) 1;
    }

    @Override // com.byazt.p700uj.C10226w
    /* JADX INFO: renamed from: t */
    public byte mo49902t() {
        return (byte) 0;
    }

    public C10221dt(Context context, C9501vf c9501vf, InterfaceC7877i interfaceC7877i) {
        super(context, c9501vf, interfaceC7877i);
    }

    @Override // com.byazt.p700uj.C10226w, com.byazt.p700uj.AbstractC10220a
    /* JADX INFO: renamed from: vf */
    public String mo49896vf() {
        InterfaceC7881w interfaceC7881wMo34784a = ((C10226w) this).f46220a.mo34784a();
        if (interfaceC7881wMo34784a != null) {
            return interfaceC7881wMo34784a.mo34842vf();
        }
        return null;
    }

    @Override // com.byazt.p700uj.C10226w, com.byazt.p629rj.AbstractC9768vf
    /* JADX INFO: renamed from: vf */
    public boolean mo38743vf(InterfaceC7873a interfaceC7873a) {
        return C6963vf.m26554t(interfaceC7873a);
    }

    /* JADX INFO: renamed from: a */
    public static String m49899a(String str) {
        return "CREATE TABLE IF NOT EXISTS " + str + " (_id INTEGER PRIMARY KEY AUTOINCREMENT,id TEXT UNIQUE,value TEXT ,gen_time TEXT , retry INTEGER default 0 , encrypt INTEGER default 0)";
    }

    /* JADX INFO: renamed from: t */
    public static String m49900t(String str) {
        return "ALTER TABLE " + str + " ADD COLUMN encrypt INTEGER default 0";
    }
}
