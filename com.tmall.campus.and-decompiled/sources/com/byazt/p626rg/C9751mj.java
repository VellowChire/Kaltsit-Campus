package com.byazt.p626rg;

import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: renamed from: com.byazt.rg.mj */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1354, 120})
public class C9751mj {

    /* JADX INFO: renamed from: a */
    public final float f43857a;

    /* JADX INFO: renamed from: t */
    public final String f43858t;

    /* JADX INFO: renamed from: vf */
    public final float f43859vf;

    public C9751mj(String str, float f, float f2) {
        this.f43858t = str;
        this.f43857a = f2;
        this.f43859vf = f;
    }

    /* JADX INFO: renamed from: vf */
    public boolean m46987vf(String str) {
        if (this.f43858t.equalsIgnoreCase(str)) {
            return true;
        }
        if (this.f43858t.endsWith("\r")) {
            String str2 = this.f43858t;
            if (str2.substring(0, str2.length() - 1).equalsIgnoreCase(str)) {
                return true;
            }
        }
        return false;
    }
}
