package com.meizu.cloud.pushsdk.p1186c.p1189c;

import com.meizu.cloud.pushsdk.p1186c.p1193g.C16609b;
import com.meizu.cloud.pushsdk.p1186c.p1193g.InterfaceC16610c;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.meizu.cloud.pushsdk.c.c.b */
/* JADX INFO: loaded from: classes5.dex */
public class C16590b extends AbstractC16598j {

    /* JADX INFO: renamed from: a */
    public static final C16595g f61724a = C16595g.m72628a("application/x-www-form-urlencoded");

    /* JADX INFO: renamed from: b */
    public final List<String> f61725b;

    /* JADX INFO: renamed from: c */
    public final List<String> f61726c;

    /* JADX INFO: renamed from: com.meizu.cloud.pushsdk.c.c.b$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final List<String> f61727a = new ArrayList();

        /* JADX INFO: renamed from: b */
        public final List<String> f61728b = new ArrayList();

        /* JADX INFO: renamed from: a */
        public a m72558a(String str, String str2) {
            this.f61727a.add(C16594f.m72588a(str, " \"':;<=>@[]^`{}|/\\?#&!$(),~", false, false, true, true));
            this.f61728b.add(C16594f.m72588a(str2, " \"':;<=>@[]^`{}|/\\?#&!$(),~", false, false, true, true));
            return this;
        }

        /* JADX INFO: renamed from: a */
        public C16590b m72559a() {
            return new C16590b(this.f61727a, this.f61728b);
        }

        /* JADX INFO: renamed from: b */
        public a m72560b(String str, String str2) {
            this.f61727a.add(C16594f.m72588a(str, " \"':;<=>@[]^`{}|/\\?#&!$(),~", true, false, true, true));
            this.f61728b.add(C16594f.m72588a(str2, " \"':;<=>@[]^`{}|/\\?#&!$(),~", true, false, true, true));
            return this;
        }
    }

    public C16590b(List<String> list, List<String> list2) {
        this.f61725b = C16601m.m72687a(list);
        this.f61726c = C16601m.m72687a(list2);
    }

    /* JADX INFO: renamed from: a */
    public final long m72554a(InterfaceC16610c interfaceC16610c, boolean z) {
        C16609b c16609b = z ? new C16609b() : interfaceC16610c.mo72715b();
        int size = this.f61725b.size();
        for (int i = 0; i < size; i++) {
            if (i > 0) {
                c16609b.m72716b(38);
            }
            c16609b.mo72720b(this.f61725b.get(i));
            c16609b.m72716b(61);
            c16609b.mo72720b(this.f61726c.get(i));
        }
        if (!z) {
            return 0L;
        }
        long jM72705a = c16609b.m72705a();
        c16609b.m72735j();
        return jM72705a;
    }

    @Override // com.meizu.cloud.pushsdk.p1186c.p1189c.AbstractC16598j
    /* JADX INFO: renamed from: a */
    public C16595g mo72555a() {
        return f61724a;
    }

    @Override // com.meizu.cloud.pushsdk.p1186c.p1189c.AbstractC16598j
    /* JADX INFO: renamed from: a */
    public void mo72556a(InterfaceC16610c interfaceC16610c) {
        m72554a(interfaceC16610c, false);
    }

    @Override // com.meizu.cloud.pushsdk.p1186c.p1189c.AbstractC16598j
    /* JADX INFO: renamed from: b */
    public long mo72557b() {
        return m72554a((InterfaceC16610c) null, true);
    }
}
