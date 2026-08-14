package com.byazt.orr;

import com.byazt.p364fe.C7763dt;
import com.byazt.p575oy.C9420y;
import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: renamed from: com.byazt.orr.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1096, 16})
public class C9363vf {

    /* JADX INFO: renamed from: vf */
    public Boolean f41522vf = null;

    /* JADX INFO: renamed from: a */
    public Boolean f41520a = null;

    /* JADX INFO: renamed from: t */
    public Boolean f41521t = null;

    /* JADX INFO: renamed from: vf */
    public boolean m44253vf() {
        if (this.f41522vf == null) {
            C7763dt c7763dtM44880cz = C9420y.m44864qa().m44880cz();
            this.f41522vf = Boolean.valueOf(c7763dtM44880cz == null || c7763dtM44880cz.isCanUsePhoneState());
        }
        return this.f41522vf.booleanValue();
    }

    /* JADX INFO: renamed from: a */
    public boolean m44251a() {
        if (this.f41520a == null) {
            C7763dt c7763dtM44880cz = C9420y.m44864qa().m44880cz();
            this.f41520a = Boolean.valueOf(c7763dtM44880cz == null || c7763dtM44880cz.isCanUseWifiState());
        }
        return this.f41520a.booleanValue();
    }

    /* JADX INFO: renamed from: t */
    public boolean m44252t() {
        if (this.f41521t == null) {
            C7763dt c7763dtM44880cz = C9420y.m44864qa().m44880cz();
            this.f41521t = Boolean.valueOf(c7763dtM44880cz == null || c7763dtM44880cz.isCanUseLocation());
        }
        return this.f41521t.booleanValue();
    }
}
