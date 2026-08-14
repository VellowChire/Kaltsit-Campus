package com.byazt.p609ql;

import androidx.annotation.NonNull;
import com.byazt.p432ie.C8273i;
import com.byazt.p498ld.C8782a;
import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: renamed from: com.byazt.ql.a */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 791, 63})
public class C9608a {
    /* JADX INFO: renamed from: vf */
    public void m46045vf(@NonNull final C8782a c8782a, @NonNull final InterfaceC9613mj interfaceC9613mj, int i) {
        C8273i.m37763vf().m37772vf(new Runnable() { // from class: com.byazt.ql.a.1
            @Override // java.lang.Runnable
            public void run() {
                if (C9611g.m46048vf(c8782a)) {
                    interfaceC9613mj.mo37805vf(false);
                } else if (!C9616w.m46078vf(c8782a)) {
                    interfaceC9613mj.mo37805vf(false);
                } else {
                    C9616w.m46077vf(c8782a, new InterfaceC9617y() { // from class: com.byazt.ql.a.1.1
                        @Override // com.byazt.p609ql.InterfaceC9617y
                        /* JADX INFO: renamed from: vf */
                        public void mo46046vf(boolean z) {
                            interfaceC9613mj.mo37805vf(z);
                        }
                    });
                }
            }
        }, i);
    }
}
