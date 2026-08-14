package com.byazt.p258ah;

import android.content.Context;
import com.byazt.aze.C7145z;
import com.byazt.bhj.C7236a;
import com.byazt.bhj.C7238vf;
import com.byazt.p581pe.C9454y;
import com.byazt.p581pe.EnumC9451t;
import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: renamed from: com.byazt.ah.mj */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 110, 120})
public class C6979mj extends AbstractC6980t {
    public C6979mj(Context context, C6976a c6976a, C6977dt c6977dt) {
        super(EnumC9451t.JAVA, context, c6976a, c6977dt);
    }

    @Override // com.byazt.p258ah.AbstractC6980t
    /* JADX INFO: renamed from: vf */
    public C7238vf mo26735vf(C7238vf c7238vf) {
        C7238vf c7238vfMo26735vf = super.mo26735vf(c7238vf);
        c7238vfMo26735vf.m29906vf("app_count", (Object) 1);
        c7238vfMo26735vf.m29906vf("magic_tag", "ss_app_log");
        m26740t(c7238vfMo26735vf);
        C7236a c7236aM29879vf = C7236a.m29879vf(this.f28237a);
        c7236aM29879vf.m29885vf(C9454y.m45125vf().m33119vf());
        c7236aM29879vf.m29884vf(C9454y.m45124t().m33121vf());
        c7236aM29879vf.m29882a(this.f28240t.mo41355t());
        c7238vfMo26735vf.m29900vf(c7236aM29879vf);
        C7145z.m29224vf(c7238vfMo26735vf, c7236aM29879vf, this.f28241vf);
        return c7238vfMo26735vf;
    }
}
