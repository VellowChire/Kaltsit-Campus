package com.byazt.p815zl;

import com.alibaba.wireless.security.SecExceptionCode;
import com.byazt.p413hl.AbstractViewOnTouchListenerC8137t;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p781xy.AbstractC10861vf;
import com.byazt.p781xy.C10857a;
import com.byazt.p781xy.C10858dt;
import com.byazt.p781xy.C10859i;
import com.byazt.p781xy.C10862w;
import com.byazt.p815zl.C11095w;
import java.util.ArrayList;
import java.util.List;
import p1609qm.p1610qm.p1611qm.C25842a;

/* JADX INFO: renamed from: com.byazt.zl.i */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, SecExceptionCode.SEC_ERROR_MALDETECT_UNSUPPORTED, 73})
public class C11089i implements InterfaceC11093t {
    @Override // com.byazt.p815zl.InterfaceC11093t
    /* JADX INFO: renamed from: vf */
    public List<C11084a> mo45392vf() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new C11084a(C25842a.f78984d) { // from class: com.byazt.zl.i.1
            @Override // com.byazt.p815zl.C11084a
            /* JADX INFO: renamed from: vf */
            public AbstractC10861vf mo45393vf(AbstractViewOnTouchListenerC8137t abstractViewOnTouchListenerC8137t, String str, C11095w.vf vfVar) {
                return new C10862w(abstractViewOnTouchListenerC8137t, str, vfVar);
            }
        });
        arrayList.add(new C11084a("emit") { // from class: com.byazt.zl.i.2
            @Override // com.byazt.p815zl.C11084a
            /* JADX INFO: renamed from: vf */
            public AbstractC10861vf mo45393vf(AbstractViewOnTouchListenerC8137t abstractViewOnTouchListenerC8137t, String str, C11095w.vf vfVar) {
                return new C10857a(abstractViewOnTouchListenerC8137t, str, vfVar);
            }
        });
        arrayList.add(new C11084a("startAnimate") { // from class: com.byazt.zl.i.3
            @Override // com.byazt.p815zl.C11084a
            /* JADX INFO: renamed from: vf */
            public AbstractC10861vf mo45393vf(AbstractViewOnTouchListenerC8137t abstractViewOnTouchListenerC8137t, String str, C11095w.vf vfVar) {
                return new C10858dt(abstractViewOnTouchListenerC8137t, str, vfVar);
            }
        });
        arrayList.add(new C11084a("startTimer") { // from class: com.byazt.zl.i.4
            @Override // com.byazt.p815zl.C11084a
            /* JADX INFO: renamed from: vf */
            public AbstractC10861vf mo45393vf(AbstractViewOnTouchListenerC8137t abstractViewOnTouchListenerC8137t, String str, C11095w.vf vfVar) {
                return new C10859i(abstractViewOnTouchListenerC8137t, str, vfVar);
            }
        });
        return arrayList;
    }
}
