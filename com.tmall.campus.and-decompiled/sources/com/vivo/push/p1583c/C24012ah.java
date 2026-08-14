package com.vivo.push.p1583c;

import com.vivo.push.AbstractC24057o;
import com.vivo.push.AbstractRunnableC24052l;
import com.vivo.push.C24045e;
import com.vivo.push.model.C24055b;
import com.vivo.push.p1581a.C23975a;
import com.vivo.push.p1582b.C23979c;
import com.vivo.push.p1582b.C23981e;
import com.vivo.push.util.C24080r;
import com.vivo.push.util.C24081s;

/* JADX INFO: renamed from: com.vivo.push.c.ah */
/* JADX INFO: compiled from: UnbindAppSendCommandTask.java */
/* JADX INFO: loaded from: classes8.dex */
final class C24012ah extends AbstractRunnableC24052l {
    public C24012ah(AbstractC24057o abstractC24057o) {
        super(abstractC24057o);
    }

    @Override // com.vivo.push.AbstractRunnableC24052l
    /* JADX INFO: renamed from: a */
    public final void mo83440a(AbstractC24057o abstractC24057o) {
        C23979c c23979c = (C23979c) abstractC24057o;
        C24055b c24055bM83652a = C24081s.m83652a(this.f75759a);
        if (c24055bM83652a == null) {
            C24045e.m83498a().m83518a(c23979c.m83406h(), 1005, new Object[0]);
            return;
        }
        String strM83552a = c24055bM83652a.m83552a();
        if (c24055bM83652a.m83559c()) {
            C24045e.m83498a().m83518a(c23979c.m83406h(), 1004, new Object[0]);
            abstractC24057o = new C23981e();
        } else {
            int iM83651a = C24080r.m83651a(c23979c);
            if (iM83651a != 0) {
                C24045e.m83498a().m83518a(c23979c.m83406h(), iM83651a, new Object[0]);
                return;
            }
        }
        C23975a.m83383a(this.f75759a, strM83552a, abstractC24057o);
    }
}
