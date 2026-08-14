package com.byazt.p688tw;

import androidx.annotation.Nullable;
import com.byazt.p284bn.C7255t;
import com.byazt.p284bn.InterfaceC7254dt;
import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: renamed from: com.byazt.tw.h */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 845, 417})
public class C10163h {
    @Nullable
    /* JADX INFO: renamed from: a */
    public C10162g mo49555a() {
        return null;
    }

    /* JADX INFO: renamed from: t */
    public boolean mo49556t() {
        return true;
    }

    /* JADX INFO: renamed from: vf */
    public boolean mo49557vf() {
        return true;
    }

    /* JADX INFO: renamed from: vf */
    public static C10163h m49554vf(final C7255t c7255t) {
        return new C10163h() { // from class: com.byazt.tw.h.1
            @Override // com.byazt.p688tw.C10163h
            /* JADX INFO: renamed from: vf */
            public boolean mo49557vf() {
                C7255t c7255t2 = c7255t;
                if (c7255t2 != null) {
                    return c7255t2.m30034g();
                }
                return super.mo49557vf();
            }

            @Override // com.byazt.p688tw.C10163h
            /* JADX INFO: renamed from: a */
            public C10162g mo49555a() {
                InterfaceC7254dt interfaceC7254dtM30042lg;
                C7255t c7255t2 = c7255t;
                if (c7255t2 != null && (interfaceC7254dtM30042lg = c7255t2.m30042lg()) != null && interfaceC7254dtM30042lg.mo30015vf() != 0.0d && interfaceC7254dtM30042lg.mo30014a() != 0.0d) {
                    return new C10162g(interfaceC7254dtM30042lg.mo30015vf(), interfaceC7254dtM30042lg.mo30014a());
                }
                return super.mo49555a();
            }

            @Override // com.byazt.p688tw.C10163h
            /* JADX INFO: renamed from: t */
            public boolean mo49556t() {
                C7255t c7255t2 = c7255t;
                if (c7255t2 != null) {
                    return c7255t2.m30064y();
                }
                return super.mo49556t();
            }
        };
    }
}
