package com.byazt.gpz;

import android.text.TextUtils;
import com.byazt.nrl.C9210a;
import com.byazt.nrl.C9214t;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.rfk.AbstractC9741dt;
import com.byazt.rfk.C9742i;
import com.byazt.rfk.InterfaceC9740a;
import com.byazt.rzg.EnumC9862a;
import com.byazt.zsh.C11190t;

/* JADX INFO: renamed from: com.byazt.gpz.mj */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1027, 120})
public abstract class AbstractC8040mj {

    /* JADX INFO: renamed from: a */
    public String f34750a;

    /* JADX INFO: renamed from: vf */
    public C9210a f34751vf;

    /* JADX INFO: renamed from: vf */
    public void m35984vf() {
        C9210a c9210a = this.f34751vf;
        if (c9210a != null) {
            c9210a.m43441vf(this.f34750a, EnumC9862a.STARTED);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m35983a() {
        C9210a c9210a = this.f34751vf;
        if (c9210a != null) {
            c9210a.m43441vf(this.f34750a, EnumC9862a.REQED);
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m35986vf(final boolean z) {
        C9210a c9210a = this.f34751vf;
        if (c9210a != null) {
            c9210a.m46970vf(this.f34750a, new AbstractC9741dt.vf() { // from class: com.byazt.gpz.mj.1
                @Override // com.byazt.rfk.AbstractC9741dt.vf
                /* JADX INFO: renamed from: vf */
                public void mo26597vf(InterfaceC9740a interfaceC9740a) {
                    if (interfaceC9740a instanceof C8037a) {
                        ((C8037a) interfaceC9740a).f34740a = z;
                    }
                }
            });
            this.f34751vf.m43441vf(this.f34750a, EnumC9862a.RECEIVED);
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m35985vf(final String str, final boolean z, final C11190t c11190t) {
        C9210a c9210a = this.f34751vf;
        if (c9210a != null) {
            c9210a.m46970vf(this.f34750a, new AbstractC9741dt.vf() { // from class: com.byazt.gpz.mj.2
                @Override // com.byazt.rfk.AbstractC9741dt.vf
                /* JADX INFO: renamed from: vf */
                public void mo26597vf(InterfaceC9740a interfaceC9740a) {
                    if (interfaceC9740a instanceof C8037a) {
                        C8037a c8037a = (C8037a) interfaceC9740a;
                        c8037a.f34743t = z;
                        c8037a.f34741dt = c11190t;
                        if (TextUtils.isEmpty(str)) {
                            return;
                        }
                        c8037a.f34742i.add(str);
                    }
                }
            });
            if (!TextUtils.isEmpty(str)) {
                ((C9214t) C9742i.m46974vf(1)).m46970vf(str, new AbstractC9741dt.vf() { // from class: com.byazt.gpz.mj.3
                    @Override // com.byazt.rfk.AbstractC9741dt.vf
                    /* JADX INFO: renamed from: vf */
                    public void mo26597vf(InterfaceC9740a interfaceC9740a) {
                        if (interfaceC9740a instanceof C8041t) {
                            ((C8041t) interfaceC9740a).f34763vf = AbstractC8040mj.this.f34750a;
                        }
                    }
                });
            }
            this.f34751vf.m43441vf(this.f34750a, EnumC9862a.LOADED);
        }
    }
}
