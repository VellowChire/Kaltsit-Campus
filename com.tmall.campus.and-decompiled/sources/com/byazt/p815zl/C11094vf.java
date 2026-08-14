package com.byazt.p815zl;

import android.content.Context;
import com.alibaba.wireless.security.SecExceptionCode;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p802yz.AbstractC11027a;
import com.byazt.p802yz.C11028dt;
import com.byazt.p802yz.C11029fo;
import com.byazt.p802yz.C11030g;
import com.byazt.p802yz.C11031i;
import com.byazt.p802yz.C11034vf;
import com.byazt.p802yz.C11035w;
import com.byazt.p802yz.C11036y;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.byazt.zl.vf */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, SecExceptionCode.SEC_ERROR_MALDETECT_UNSUPPORTED, 16})
public class C11094vf implements InterfaceC11096y {
    @Override // com.byazt.p815zl.InterfaceC11096y
    /* JADX INFO: renamed from: vf */
    public List<C11092mj> mo45390vf() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new C11092mj("slide") { // from class: com.byazt.zl.vf.1
            @Override // com.byazt.p815zl.C11092mj
            /* JADX INFO: renamed from: vf */
            public AbstractC11027a mo45391vf(Context context) {
                return new C11028dt(context);
            }
        });
        arrayList.add(new C11092mj("tap") { // from class: com.byazt.zl.vf.2
            @Override // com.byazt.p815zl.C11092mj
            /* JADX INFO: renamed from: vf */
            public AbstractC11027a mo45391vf(Context context) {
                return new C11031i(context);
            }
        });
        arrayList.add(new C11092mj("timer") { // from class: com.byazt.zl.vf.3
            @Override // com.byazt.p815zl.C11092mj
            /* JADX INFO: renamed from: vf */
            public AbstractC11027a mo45391vf(Context context) {
                return new C11035w(context);
            }
        });
        arrayList.add(new C11092mj("touchStart") { // from class: com.byazt.zl.vf.4
            @Override // com.byazt.p815zl.C11092mj
            /* JADX INFO: renamed from: vf */
            public AbstractC11027a mo45391vf(Context context) {
                return new C11029fo(context);
            }
        });
        arrayList.add(new C11092mj("touchEnd") { // from class: com.byazt.zl.vf.5
            @Override // com.byazt.p815zl.C11092mj
            /* JADX INFO: renamed from: vf */
            public AbstractC11027a mo45391vf(Context context) {
                return new C11030g(context);
            }
        });
        arrayList.add(new C11092mj("animateState") { // from class: com.byazt.zl.vf.6
            @Override // com.byazt.p815zl.C11092mj
            /* JADX INFO: renamed from: vf */
            public AbstractC11027a mo45391vf(Context context) {
                return new C11034vf(context);
            }
        });
        arrayList.add(new C11092mj("timerState") { // from class: com.byazt.zl.vf.7
            @Override // com.byazt.p815zl.C11092mj
            /* JADX INFO: renamed from: vf */
            public AbstractC11027a mo45391vf(Context context) {
                return new C11036y(context);
            }
        });
        return arrayList;
    }
}
