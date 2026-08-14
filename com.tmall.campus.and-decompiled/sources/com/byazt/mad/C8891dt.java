package com.byazt.mad;

import android.text.TextUtils;
import com.byazt.p479kg.InterfaceC8604i;
import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: renamed from: com.byazt.mad.dt */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 478, 71})
public class C8891dt {

    /* JADX INFO: renamed from: a */
    public InterfaceC8604i.vf f39302a;

    /* JADX INFO: renamed from: vf */
    public String f39303vf;

    public C8891dt(InterfaceC8604i.vf vfVar) {
        this.f39302a = vfVar;
        if (vfVar == null || TextUtils.isEmpty(vfVar.f38158vf) || TextUtils.equals("00000000-0000-0000-0000-000000000000", vfVar.f38158vf)) {
            this.f39303vf = "error";
        }
    }

    public C8891dt(String str) {
        this.f39303vf = str;
    }

    /* JADX INFO: renamed from: vf */
    public InterfaceC8604i.vf m41317vf() {
        return this.f39302a;
    }

    public String getType() {
        return this.f39303vf;
    }
}
