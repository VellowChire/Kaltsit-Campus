package com.vivo.push.p1583c;

import com.vivo.push.AbstractC24057o;
import com.vivo.push.AbstractRunnableC24052l;
import com.vivo.push.model.C24055b;
import com.vivo.push.p1581a.C23975a;
import com.vivo.push.p1582b.C23980d;
import com.vivo.push.p1582b.C23982f;
import com.vivo.push.p1582b.C24001y;
import com.vivo.push.util.C24081s;

/* JADX INFO: renamed from: com.vivo.push.c.b */
/* JADX INFO: compiled from: ChangeNetPermissionTask.java */
/* JADX INFO: loaded from: classes8.dex */
final class C24013b extends AbstractRunnableC24052l {
    public C24013b(AbstractC24057o abstractC24057o) {
        super(abstractC24057o);
    }

    @Override // com.vivo.push.AbstractRunnableC24052l
    /* JADX INFO: renamed from: a */
    public final void mo83440a(AbstractC24057o abstractC24057o) {
        boolean zM83447b;
        C24055b c24055bM83652a = C24081s.m83652a(this.f75759a);
        try {
            if (((C23980d) abstractC24057o).m83407d()) {
                zM83447b = C24017f.m83446a(this.f75759a);
            } else {
                zM83447b = C24017f.m83447b(this.f75759a);
            }
            if (zM83447b) {
                C24055b c24055bM83652a2 = C24081s.m83652a(this.f75759a);
                if (c24055bM83652a == null || c24055bM83652a2 == null || c24055bM83652a2.m83552a() == null || !c24055bM83652a2.m83552a().equals(c24055bM83652a.m83552a())) {
                    if (c24055bM83652a != null && c24055bM83652a.m83552a() != null) {
                        C23975a.m83383a(this.f75759a, c24055bM83652a.m83552a(), new C24001y(c24055bM83652a.m83552a()));
                    }
                    if (c24055bM83652a2 == null || c24055bM83652a2.m83552a() == null) {
                        return;
                    }
                    C23975a.m83383a(this.f75759a, c24055bM83652a2.m83552a(), new C23982f());
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
