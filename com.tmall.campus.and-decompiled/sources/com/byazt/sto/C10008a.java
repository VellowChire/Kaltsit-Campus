package com.byazt.sto;

import android.content.Context;
import android.view.View;
import com.byazt.p271az.C7076fo;
import com.byazt.p271az.C7088k;
import com.byazt.p419hr.C8154vf;
import com.byazt.p658so.C9957vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p698uh.C10216t;

/* JADX INFO: renamed from: com.byazt.sto.a */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 614, 63})
public class C10008a extends AbstractViewOnClickListenerC10009dt {

    /* JADX INFO: renamed from: a */
    public final String f45075a;

    /* JADX INFO: renamed from: dt */
    public int f45076dt;

    /* JADX INFO: renamed from: i */
    public C10216t f45077i;

    /* JADX INFO: renamed from: t */
    public final int f45078t;

    /* JADX INFO: renamed from: vf */
    public final C7088k f45079vf;

    /* JADX INFO: renamed from: vf */
    public boolean mo48343vf() {
        return false;
    }

    public C10008a(Context context, C7088k c7088k, String str, int i) {
        super(context);
        this.f45076dt = 1;
        this.f45079vf = c7088k;
        this.f45075a = str;
        this.f45078t = i;
        m48334i();
    }

    /* JADX INFO: renamed from: i */
    private void m48334i() {
        C10216t c10216tM49866vf = this.f45088y.m49866vf(this.f45079vf, this.f45087w, this, mo48343vf());
        this.f45077i = c10216tM49866vf;
        c10216tM49866vf.m49874vf(this.f45086mj);
        ((C8154vf) m48344vf(C8154vf.class)).m36852vf(this.f45075a);
        ((C9957vf) m48344vf(C9957vf.class)).m48091vf(this.f45075a);
        ((C9957vf) m48344vf(C9957vf.class)).m48082vf(this.f45078t);
        if (mo48343vf()) {
            ((C9957vf) m48344vf(C9957vf.class)).m48078dt(true);
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m48340vf(int i) {
        this.f45076dt = i;
        C7076fo c7076fo = this.f45086mj;
        if (c7076fo != null) {
            c7076fo.m27890vf(i);
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m48342vf(C7076fo c7076fo) {
        this.f45086mj = c7076fo;
    }

    /* JADX INFO: renamed from: a */
    public C7076fo m48335a() {
        return this.f45086mj;
    }

    /* JADX INFO: renamed from: vf */
    public void m48341vf(View view) {
        this.f45086mj.m27857a(view);
    }

    /* JADX INFO: renamed from: a */
    public void m48337a(View view) {
        this.f45086mj.m27893vf(view);
    }

    /* JADX INFO: renamed from: a */
    public void m48336a(int i) {
        this.f45086mj.m27864dt(i);
    }

    /* JADX INFO: renamed from: t */
    public void m48339t(int i) {
        this.f45086mj.m27884t(i);
    }

    /* JADX INFO: renamed from: dt */
    public void m48338dt(int i) {
        this.f45086mj.m27855a(i);
    }

    @Override // com.byazt.sto.AbstractViewOnClickListenerC10009dt
    /* JADX INFO: renamed from: vf */
    public void mo30494vf(View view, C7076fo c7076fo) {
        if (C7088k.m28110w(this.f45079vf)) {
            return;
        }
        ((C9957vf) m48344vf(C9957vf.class)).m48092vf(((C8154vf) m48344vf(C8154vf.class)).m36847i());
        this.f45077i.m49873vf(view);
        if (c7076fo == null) {
            c7076fo = new C7076fo();
        }
        this.f45077i.m49874vf(c7076fo);
        this.f45077i.m49870a();
        C7088k.m28107mj(this.f45079vf);
    }
}
