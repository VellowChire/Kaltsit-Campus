package com.byazt.p762xc;

import android.content.Context;
import android.view.View;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.byazt.p454ja.InterfaceC8490dt;
import com.byazt.p598pz.C9541vf;
import com.byazt.p641rw.InterfaceC9850vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p702um.ThemeStatusBroadcastReceiver;
import com.byazt.p762xc.InterfaceC10649fo;
import com.byazt.p777xt.C10834mj;
import com.byazt.p777xt.InterfaceC10838y;

/* JADX INFO: renamed from: com.byazt.xc.a */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, TypedValues.CycleType.TYPE_WAVE_PHASE, 63})
public class C10647a implements InterfaceC10649fo {

    /* JADX INFO: renamed from: a */
    public C9541vf f48493a;

    /* JADX INFO: renamed from: dt */
    public InterfaceC10661y f48494dt;

    /* JADX INFO: renamed from: i */
    public C10653ju f48495i;

    /* JADX INFO: renamed from: t */
    public ThemeStatusBroadcastReceiver f48496t;

    /* JADX INFO: renamed from: vf */
    public Context f48497vf;

    /* JADX INFO: renamed from: w */
    public int f48498w;

    public C10647a(Context context, C10653ju c10653ju, ThemeStatusBroadcastReceiver themeStatusBroadcastReceiver, boolean z, InterfaceC10838y interfaceC10838y, InterfaceC10661y interfaceC10661y, InterfaceC9850vf interfaceC9850vf) {
        this(context, c10653ju, themeStatusBroadcastReceiver, z, interfaceC10838y, interfaceC10661y, interfaceC9850vf, null);
    }

    public C10647a(Context context, C10653ju c10653ju, ThemeStatusBroadcastReceiver themeStatusBroadcastReceiver, boolean z, InterfaceC10838y interfaceC10838y, InterfaceC10661y interfaceC10661y, InterfaceC9850vf interfaceC9850vf, C9541vf c9541vf) {
        this.f48497vf = context;
        this.f48495i = c10653ju;
        this.f48496t = themeStatusBroadcastReceiver;
        this.f48494dt = interfaceC10661y;
        if (c9541vf != null) {
            this.f48493a = c9541vf;
        } else {
            this.f48493a = new C9541vf(context, themeStatusBroadcastReceiver, z, interfaceC10838y, c10653ju, interfaceC9850vf);
        }
        this.f48493a.m45755vf(this.f48494dt);
        if (interfaceC10838y instanceof C10834mj) {
            this.f48498w = 3;
        } else {
            this.f48498w = 2;
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m51951vf(boolean z) {
        this.f48493a.m45751a(z);
    }

    @Override // com.byazt.p762xc.InterfaceC10649fo
    /* JADX INFO: renamed from: vf */
    public boolean mo45324vf(final InterfaceC10649fo.vf vfVar) {
        this.f48495i.m52006mj().mo34490vf(this.f48498w);
        this.f48493a.mo34607vf(new InterfaceC10656mj() { // from class: com.byazt.xc.a.1
            @Override // com.byazt.p762xc.InterfaceC10656mj
            /* JADX INFO: renamed from: vf */
            public void mo30414vf(View view, C10651h c10651h) {
                if (vfVar.mo51954t()) {
                    return;
                }
                C10647a.this.f48495i.m52006mj().mo34483i(C10647a.this.f48498w);
                C10647a.this.f48495i.m52006mj().mo34497w(C10647a.this.f48498w);
                C10647a.this.f48495i.m52006mj().mo34484ju();
                InterfaceC10655lg interfaceC10655lgMo51952a = vfVar.mo51952a();
                if (interfaceC10655lgMo51952a == null) {
                    return;
                }
                interfaceC10655lgMo51952a.mo34447vf(C10647a.this.f48493a, c10651h);
                vfVar.mo51958vf(true);
            }

            @Override // com.byazt.p762xc.InterfaceC10656mj
            /* JADX INFO: renamed from: vf */
            public void mo30413vf(int i, String str) {
                C10647a.this.f48495i.m52006mj().mo34491vf(C10647a.this.f48498w, i, str, vfVar.mo51953a(C10647a.this));
                if (vfVar.mo51953a(C10647a.this)) {
                    vfVar.mo51956vf(C10647a.this);
                    return;
                }
                InterfaceC10655lg interfaceC10655lgMo51952a = vfVar.mo51952a();
                if (interfaceC10655lgMo51952a == null) {
                    return;
                }
                interfaceC10655lgMo51952a.mo34431a_(i);
            }
        });
        return true;
    }

    @Override // com.byazt.p762xc.InterfaceC10649fo
    /* JADX INFO: renamed from: vf */
    public void mo45323vf() {
        C9541vf c9541vf = this.f48493a;
        if (c9541vf != null) {
            c9541vf.m45750a();
        }
    }

    /* JADX INFO: renamed from: a */
    public InterfaceC8490dt m51950a() {
        C9541vf c9541vf = this.f48493a;
        if (c9541vf != null) {
            return c9541vf.m45757w();
        }
        return null;
    }
}
