package com.byazt.p802yz;

import android.content.Context;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p769xj.C10731a;
import com.byazt.p769xj.C10734vf;
import com.byazt.p769xj.InterfaceC10732dt;
import com.byazt.p769xj.InterfaceC10733t;

/* JADX INFO: renamed from: com.byazt.yz.t */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 434, 15})
public class C11033t extends AbstractC11027a implements InterfaceC10732dt {

    /* JADX INFO: renamed from: z */
    public InterfaceC10733t f50537z;

    public C11033t(Context context) {
        super(context);
    }

    @Override // com.byazt.p802yz.AbstractC11027a
    /* JADX INFO: renamed from: vf */
    public boolean mo36952vf(Object... objArr) {
        C10734vf c10734vfM36692mp = this.f50509a.m36692mp();
        if (c10734vfM36692mp == null) {
            return false;
        }
        InterfaceC10733t interfaceC10733tM52723vf = c10734vfM36692mp.m52723vf(this.f50517w);
        this.f50537z = interfaceC10733tM52723vf;
        if (interfaceC10733tM52723vf != null) {
            interfaceC10733tM52723vf.mo52720vf(this);
            return false;
        }
        c10734vfM36692mp.m52724vf(this.f50517w, new C10731a());
        return false;
    }

    @Override // com.byazt.p769xj.InterfaceC10732dt
    /* JADX INFO: renamed from: vf */
    public void mo52722vf(String str) {
        this.f50516vf.mo54112vf(this.f50509a, this.f50517w, this.f50515t.m54126a(), this.f50515t);
    }
}
