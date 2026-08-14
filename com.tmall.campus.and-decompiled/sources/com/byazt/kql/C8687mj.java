package com.byazt.kql;

import android.content.Context;
import com.byazt.gsp.C8059t;
import com.byazt.p364fe.C7762a;
import com.byazt.p575oy.C9390c;
import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: renamed from: com.byazt.kql.mj */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 576, 120})
public class C8687mj extends AbstractC8688t {

    /* JADX INFO: renamed from: t */
    public static final C8687mj f38488t = new C8687mj(C9390c.getContext());

    @Override // com.byazt.kql.AbstractC8688t
    /* JADX INFO: renamed from: a */
    public int mo40252a() {
        return 7;
    }

    private C8687mj(Context context) {
        super(context);
    }

    /* JADX INFO: renamed from: vf */
    public static C8687mj m40272vf() {
        return f38488t;
    }

    /* JADX INFO: renamed from: vf */
    public void m40273vf(C7762a c7762a, String str, int i, C8685dt c8685dt) {
        C8059t c8059t = new C8059t();
        c8059t.m36145vf(str);
        c8059t.m36144vf(i + 1);
        m40286vf(c7762a, c8685dt, c8059t, null, null, null);
    }
}
