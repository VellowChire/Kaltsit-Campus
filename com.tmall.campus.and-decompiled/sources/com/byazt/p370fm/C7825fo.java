package com.byazt.p370fm;

import com.byazt.egh.InterfaceC7631vf;
import com.byazt.p271az.C7088k;
import com.byazt.p468js.C8567dt;
import com.byazt.p537nb.C9100ot;
import com.byazt.p537nb.InterfaceC9088cp;
import com.byazt.p592pr.C9518y;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p691tz.AbstractRunnableC10183mj;
import com.byazt.p691tz.C10182i;
import com.byazt.p762xc.InterfaceC10650g;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.fm.fo */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 29, 88})
public class C7825fo implements InterfaceC9088cp, InterfaceC10650g {

    /* JADX INFO: renamed from: a */
    public String f33463a;

    /* JADX INFO: renamed from: dt */
    public String f33464dt;

    /* JADX INFO: renamed from: i */
    public long f33465i;

    /* JADX INFO: renamed from: mj */
    public C9518y f33466mj;

    /* JADX INFO: renamed from: t */
    public C7088k f33467t;

    /* JADX INFO: renamed from: vf */
    public InterfaceC7631vf f33468vf;

    /* JADX INFO: renamed from: w */
    public long f33469w;

    @Override // com.byazt.p537nb.InterfaceC9088cp
    /* JADX INFO: renamed from: dt */
    public void mo34478dt() {
    }

    @Override // com.byazt.p537nb.InterfaceC9088cp
    /* JADX INFO: renamed from: i */
    public void mo34482i() {
    }

    @Override // com.byazt.p537nb.InterfaceC9088cp
    /* JADX INFO: renamed from: vf */
    public void mo34495vf(boolean z) {
    }

    public C7825fo(InterfaceC7631vf interfaceC7631vf, String str, C7088k c7088k, String str2) {
        this.f33468vf = interfaceC7631vf;
        this.f33463a = str;
        this.f33464dt = str2;
        this.f33467t = c7088k;
    }

    @Override // com.byazt.p762xc.InterfaceC10650g
    /* JADX INFO: renamed from: w */
    public void mo34496w() {
        this.f33468vf.mo39558vf();
    }

    @Override // com.byazt.p762xc.InterfaceC10650g
    /* JADX INFO: renamed from: a */
    public void mo34477a(boolean z) {
        this.f33468vf.mo39559vf(z ? 1 : 0);
    }

    @Override // com.byazt.p762xc.InterfaceC10650g
    /* JADX INFO: renamed from: mj */
    public void mo34486mj() {
        C9518y c9518y = this.f33466mj;
        if (c9518y == null) {
            return;
        }
        c9518y.m45612w(C7843ww.m34628vf(this.f33467t));
    }

    @Override // com.byazt.p762xc.InterfaceC10650g
    /* JADX INFO: renamed from: y */
    public void mo34498y() {
        this.f33468vf.mo39537a();
        C9518y c9518y = this.f33466mj;
        if (c9518y == null) {
            return;
        }
        c9518y.m45581mj(C7843ww.m34628vf(this.f33467t));
    }

    @Override // com.byazt.p762xc.InterfaceC10650g
    /* JADX INFO: renamed from: vf */
    public void mo34492vf(int i, String str) {
        this.f33468vf.mo39560vf(i, str);
        C7826g.m34522vf(i, this.f33463a, this.f33464dt, this.f33467t);
        C9518y c9518y = this.f33466mj;
        if (c9518y == null) {
            return;
        }
        c9518y.m45610vf(true, C7843ww.m34628vf(this.f33467t), 105);
    }

    @Override // com.byazt.p762xc.InterfaceC10650g
    /* JADX INFO: renamed from: vf */
    public void mo34490vf(int i) {
        this.f33465i = System.currentTimeMillis();
        if (i == 3) {
            this.f33468vf.mo39561vf("dynamic_render2_start");
        } else {
            this.f33468vf.mo39561vf("dynamic_render_start");
        }
    }

    @Override // com.byazt.p762xc.InterfaceC10650g
    /* JADX INFO: renamed from: a */
    public void mo34476a(int i) {
        if (i == 3) {
            this.f33468vf.mo39540a("dynamic_sub_analysis2_start");
        } else {
            this.f33468vf.mo39540a("dynamic_sub_analysis_start");
        }
    }

    @Override // com.byazt.p762xc.InterfaceC10650g
    /* JADX INFO: renamed from: t */
    public void mo34488t(int i) {
        if (i == 3) {
            this.f33468vf.mo39540a("dynamic_sub_analysis2_end");
        } else {
            this.f33468vf.mo39540a("dynamic_sub_analysis_end");
        }
    }

    @Override // com.byazt.p762xc.InterfaceC10650g
    /* JADX INFO: renamed from: dt */
    public void mo34479dt(int i) {
        if (i == 3) {
            this.f33468vf.mo39540a("dynamic_sub_render2_start");
        } else {
            this.f33468vf.mo39540a("dynamic_sub_render_start");
        }
    }

    @Override // com.byazt.p762xc.InterfaceC10650g
    /* JADX INFO: renamed from: i */
    public void mo34483i(int i) {
        if (i == 3) {
            this.f33468vf.mo39540a("dynamic_sub_render2_end");
        } else {
            this.f33468vf.mo39540a("dynamic_sub_render_end");
        }
    }

    @Override // com.byazt.p762xc.InterfaceC10650g
    /* JADX INFO: renamed from: w */
    public void mo34497w(int i) {
        final String str;
        this.f33469w = System.currentTimeMillis();
        if (i == 3) {
            this.f33468vf.mo39556t("dynamic_render2_success");
            str = "dynamic2_render";
        } else {
            this.f33468vf.mo39556t("dynamic_render_success");
            str = "dynamic_backup_native_render";
        }
        this.f33468vf.mo33055vf(true);
        C10182i.m49725t(new AbstractRunnableC10183mj("dynamic_success") { // from class: com.byazt.fm.fo.1
            @Override // java.lang.Runnable
            public void run() {
                C8567dt.m39465mj(C7825fo.this.f33467t, C7825fo.this.f33463a, str, null);
            }
        });
    }

    @Override // com.byazt.p762xc.InterfaceC10650g
    /* JADX INFO: renamed from: vf */
    public void mo34491vf(int i, int i2, String str, boolean z) {
        this.f33468vf.mo33055vf(true);
        if (i == 3) {
            this.f33468vf.mo39539a(i2, "dynamic_render2_error");
        } else {
            this.f33468vf.mo39539a(i2, "dynamic_render_error");
        }
        C7826g.m34522vf(i2, this.f33463a, this.f33464dt, this.f33467t);
    }

    @Override // com.byazt.p762xc.InterfaceC10650g
    /* JADX INFO: renamed from: g */
    public void mo34481g() {
        this.f33468vf.mo39554t();
    }

    @Override // com.byazt.p762xc.InterfaceC10650g
    /* JADX INFO: renamed from: fo */
    public void mo34480fo() {
        this.f33468vf.mo33055vf(true);
        this.f33468vf.mo39548i();
        C10182i.m49725t(new AbstractRunnableC10183mj("native_success") { // from class: com.byazt.fm.fo.2
            @Override // java.lang.Runnable
            public void run() {
                C7826g.m34523vf(C7825fo.this.f33463a, C7825fo.this.f33464dt, C7825fo.this.f33467t);
                C8567dt.m39465mj(C7825fo.this.f33467t, C7825fo.this.f33463a, "dynamic_backup_render", null);
            }
        });
    }

    @Override // com.byazt.p762xc.InterfaceC10650g
    /* JADX INFO: renamed from: z */
    public void mo34499z() {
        this.f33468vf.mo33055vf(true);
        this.f33468vf.mo39550ju();
    }

    @Override // com.byazt.p762xc.InterfaceC10650g
    /* JADX INFO: renamed from: l */
    public void mo34485l() {
        this.f33468vf.mo39547h();
    }

    @Override // com.byazt.p762xc.InterfaceC10650g
    /* JADX INFO: renamed from: ju */
    public void mo34484ju() {
        this.f33468vf.mo39537a();
    }

    /* JADX INFO: renamed from: h */
    public void m34519h() {
        this.f33468vf.mo33052lg();
        this.f33468vf.mo33053qa();
    }

    /* JADX INFO: renamed from: vf */
    public void m34520vf(C9518y c9518y) {
        this.f33466mj = c9518y;
    }

    @Override // com.byazt.p537nb.InterfaceC9088cp
    /* JADX INFO: renamed from: vf */
    public void mo34489vf() {
        this.f33468vf.mo39544dt("ugen_render_start");
        this.f33468vf.mo39544dt("ugen_sub_analysis_start");
    }

    @Override // com.byazt.p537nb.InterfaceC9088cp
    /* JADX INFO: renamed from: a */
    public void mo34475a() {
        this.f33468vf.mo39544dt("ugen_sub_analysis_end");
    }

    @Override // com.byazt.p537nb.InterfaceC9088cp
    /* JADX INFO: renamed from: t */
    public void mo34487t() {
        this.f33468vf.mo39544dt("ugen_sub_render_start");
    }

    @Override // com.byazt.p537nb.InterfaceC9088cp
    /* JADX INFO: renamed from: vf */
    public void mo34493vf(C9100ot c9100ot) {
        if (c9100ot.m42680vf() == 0) {
            this.f33468vf.mo39544dt("ugen_sub_render_end");
            this.f33468vf.mo39549i("ugen_render_success");
        } else {
            this.f33468vf.mo39555t(c9100ot.m42680vf(), "ugen_render_error");
        }
        this.f33468vf.mo33055vf(true);
    }

    @Override // com.byazt.p537nb.InterfaceC9088cp
    /* JADX INFO: renamed from: vf */
    public void mo34494vf(JSONObject jSONObject) {
        this.f33468vf.mo39563vf(jSONObject);
    }
}
