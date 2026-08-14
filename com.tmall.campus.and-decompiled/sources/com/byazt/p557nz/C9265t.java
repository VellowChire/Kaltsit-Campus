package com.byazt.p557nz;

import android.content.Context;
import android.view.View;
import com.alibaba.wireless.security.SecExceptionCode;
import com.byazt.p505ln.C8826qa;
import com.byazt.p664sv.C10049g;
import com.byazt.p664sv.C10051i;
import com.byazt.p664sv.RecyclerView;
import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: renamed from: com.byazt.nz.t */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, SecExceptionCode.SEC_ERROR_ATLAS_ENC_UNKNOWN_ERROR, 15})
public class C9265t extends C10051i {

    /* JADX INFO: renamed from: c */
    public int f41148c;

    /* JADX INFO: renamed from: cp */
    public boolean f41149cp;

    /* JADX INFO: renamed from: e */
    public vf f41150e;

    /* JADX INFO: renamed from: jq */
    public boolean f41151jq;

    /* JADX INFO: renamed from: ot */
    public int f41152ot;

    /* JADX INFO: renamed from: p */
    public int f41153p;

    /* JADX INFO: renamed from: pw */
    public final RecyclerView.InterfaceC10045z f41154pw;

    /* JADX INFO: renamed from: tn */
    public final C10049g f41155tn;

    /* JADX INFO: renamed from: com.byazt.nz.t$vf */
    public interface vf {
        /* JADX INFO: renamed from: vf */
        void mo30419vf();

        /* JADX INFO: renamed from: vf */
        void mo30420vf(boolean z, int i);

        /* JADX INFO: renamed from: vf */
        void mo30421vf(boolean z, int i, boolean z2);
    }

    public C9265t(Context context, int i, boolean z) {
        super(context, i, z);
        this.f41149cp = false;
        this.f41151jq = true;
        this.f41154pw = new RecyclerView.InterfaceC10045z() { // from class: com.byazt.nz.t.1
            @Override // com.byazt.p664sv.RecyclerView.InterfaceC10045z
            /* JADX INFO: renamed from: vf */
            public void mo43761vf(View view) {
                if (C9265t.this.f41150e == null || C9265t.this.m48594tn() != 1) {
                    return;
                }
                C9265t.this.f41150e.mo30419vf();
            }

            @Override // com.byazt.p664sv.RecyclerView.InterfaceC10045z
            /* JADX INFO: renamed from: a */
            public void mo43760a(View view) {
                if (C9265t.this.f41150e != null) {
                    C9265t.this.f41150e.mo30420vf(C9265t.this.f41148c >= 0, C9265t.this.m48551dt(view));
                }
            }
        };
        this.f41155tn = new C10049g();
    }

    @Override // com.byazt.p664sv.RecyclerView.AbstractC10029g
    /* JADX INFO: renamed from: t */
    public void mo43755t(RecyclerView recyclerView) {
        super.mo43755t(recyclerView);
        this.f41155tn.m48941vf(recyclerView);
        recyclerView.m48465vf(this.f41154pw);
    }

    @Override // com.byazt.p664sv.C10051i, com.byazt.p664sv.RecyclerView.AbstractC10029g
    /* JADX INFO: renamed from: vf */
    public void mo43758vf(RecyclerView recyclerView, RecyclerView.C10039qa c10039qa) {
        super.mo43758vf(recyclerView, c10039qa);
        try {
            C9264i c9264i = (C9264i) recyclerView.m48444t(this.f41153p);
            if (c9264i != null) {
                c9264i.m43732mg();
            }
        } catch (Exception e) {
            C8826qa.m41126t("cubic detached exception:" + e.getMessage());
        }
    }

    @Override // com.byazt.p664sv.RecyclerView.AbstractC10029g
    /* JADX INFO: renamed from: z */
    public void mo43759z(int i) {
        boolean z;
        vf vfVar;
        this.f41152ot = i;
        if (i == 0) {
            View viewMo48842vf = this.f41155tn.mo48842vf(this);
            if (viewMo48842vf != null) {
                int iM48551dt = m48551dt(viewMo48842vf);
                z = this.f41153p == iM48551dt;
                this.f41153p = iM48551dt;
            } else {
                z = true;
            }
            if (this.f41149cp) {
                this.f41149cp = false;
                if (!z && (vfVar = this.f41150e) != null) {
                    boolean z2 = this.f41148c >= 0;
                    int i2 = this.f41153p;
                    vfVar.mo30421vf(z2, i2, i2 == m48576mg() - 1);
                }
            }
        }
        if (i == 2) {
            this.f41149cp = true;
        }
    }

    /* JADX INFO: renamed from: a */
    public void m43754a(boolean z) {
        this.f41151jq = z;
    }

    @Override // com.byazt.p664sv.C10051i, com.byazt.p664sv.RecyclerView.AbstractC10029g
    /* JADX INFO: renamed from: a */
    public int mo43753a(int i, RecyclerView.C10039qa c10039qa, RecyclerView.C10024c c10024c) {
        this.f41148c = i;
        return super.mo43753a(i, c10039qa, c10024c);
    }

    @Override // com.byazt.p664sv.C10051i, com.byazt.p664sv.RecyclerView.AbstractC10029g
    /* JADX INFO: renamed from: vf */
    public int mo43756vf(int i, RecyclerView.C10039qa c10039qa, RecyclerView.C10024c c10024c) {
        this.f41148c = i;
        return super.mo43756vf(i, c10039qa, c10024c);
    }

    /* JADX INFO: renamed from: vf */
    public void m43757vf(vf vfVar) {
        this.f41150e = vfVar;
    }
}
