package com.byazt.p586pk;

import android.content.Context;
import android.view.View;
import com.byazt.fim.C7773a;
import com.byazt.hwf.C8179dt;
import com.byazt.hwf.InterfaceC8178a;
import com.byazt.hwf.InterfaceC8180t;
import com.byazt.p291bw.C7303vf;
import com.byazt.p299cf.InterfaceC7338i;
import com.byazt.p315cx.C7459z;
import com.byazt.p672td.C10105a;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p701ul.C10231dt;
import com.byazt.p701ul.C10233vf;
import com.byazt.p786yd.C10881a;
import com.byazt.p786yd.C10885vf;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.byazt.pk.t */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1036, 15})
public class C9484t implements InterfaceC7338i {

    /* JADX INFO: renamed from: a */
    public final C10233vf f42361a;

    /* JADX INFO: renamed from: dt */
    public boolean f42362dt;

    /* JADX INFO: renamed from: t */
    public C7459z f42363t;

    /* JADX INFO: renamed from: vf */
    public final C10885vf f42364vf;

    public C9484t(Context context, C10885vf c10885vf, C10233vf c10233vf, boolean z) {
        this.f42364vf = c10885vf;
        this.f42361a = c10233vf;
        this.f42362dt = z;
        if (c10885vf != null) {
            this.f42363t = new C7459z(context);
        }
    }

    @Override // com.byazt.p299cf.InterfaceC7338i
    /* JADX INFO: renamed from: vf */
    public void mo27501vf() {
        final C7773a c7773aM53083fo;
        C10105a c10105a = new C10105a(1, this.f42364vf.m53107n(), this.f42364vf.m34116s());
        c10105a.m49229vf(this.f42362dt);
        C10881a c10881aM53109yz = this.f42364vf.m53109yz();
        if (c10881aM53109yz != null && (c7773aM53083fo = c10881aM53109yz.m53083fo()) != null) {
            this.f42363t.m31647vf(new C8179dt() { // from class: com.byazt.pk.t.1
                @Override // com.byazt.hwf.C8179dt
                /* JADX INFO: renamed from: vf */
                public View mo37048vf(InterfaceC8180t interfaceC8180t) {
                    if (interfaceC8180t != null) {
                        return c7773aM53083fo.m34263vf(new C10231dt(interfaceC8180t));
                    }
                    return null;
                }
            });
        }
        this.f42363t.m31649vf(c10105a, new InterfaceC8178a() { // from class: com.byazt.pk.t.2
            @Override // com.byazt.hwf.InterfaceC8178a
            /* JADX INFO: renamed from: vf */
            public void mo37047vf(C7303vf c7303vf) {
                if (C9484t.this.f42361a != null) {
                    C9484t.this.f42361a.mo39118vf(c7303vf.f30746vf, c7303vf.f30742a);
                }
            }

            @Override // com.byazt.hwf.InterfaceC8178a
            /* JADX INFO: renamed from: vf */
            public void mo37046vf() {
                if (C9484t.this.f42361a != null) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(new C9485vf(C9484t.this.f42363t));
                    C9484t.this.f42361a.mo39119vf(arrayList);
                }
            }
        });
    }
}
