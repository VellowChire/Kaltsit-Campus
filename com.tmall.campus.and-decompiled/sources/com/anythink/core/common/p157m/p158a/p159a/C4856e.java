package com.anythink.core.common.p157m.p158a.p159a;

import android.text.TextUtils;
import com.anythink.core.common.p157m.p158a.AbstractC4851a;
import com.anythink.core.common.p157m.p158a.C4862f;
import com.anythink.core.common.p157m.p158a.C4865i;
import com.anythink.core.common.p157m.p158a.C4866j;
import com.anythink.core.common.p157m.p158a.InterfaceC4859c;
import com.anythink.core.common.p164n.p166b.AbstractC5003ae;
import com.anythink.core.common.p164n.p166b.AbstractC5005ag;
import com.anythink.core.common.p164n.p166b.C5002ad;
import com.anythink.core.common.p164n.p166b.C5004af;
import com.anythink.core.common.p164n.p166b.C5029u;
import com.anythink.core.common.p164n.p166b.C5032x;
import com.anythink.core.common.p164n.p166b.C5034z;
import com.anythink.core.common.p164n.p166b.InterfaceC5013e;
import com.anythink.core.common.p164n.p166b.InterfaceC5014f;
import com.anythink.core.common.p202v.C5198l;
import com.kwad.sdk.api.core.RequestParamsUtils;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: renamed from: com.anythink.core.common.m.a.a.e */
/* JADX INFO: loaded from: classes2.dex */
public final class C4856e extends AbstractC4851a {

    /* JADX INFO: renamed from: b */
    private InterfaceC5013e f14883b;

    /* JADX INFO: renamed from: b */
    private static void m11572b() {
    }

    /* JADX INFO: renamed from: c */
    private static /* synthetic */ void m11573c() {
    }

    public C4856e(C4862f c4862f) {
        super(c4862f);
    }

    @Override // com.anythink.core.common.p157m.p158a.InterfaceC4858b
    /* JADX INFO: renamed from: a */
    public final C4866j mo11558a(C4865i c4865i) {
        try {
            InterfaceC5013e interfaceC5013eMo12674a = C4855d.m11565a().m11566a(this.f14865a).mo12674a(m11571b(c4865i));
            this.f14883b = interfaceC5013eMo12674a;
            return m11570b(c4865i, interfaceC5013eMo12674a.mo12501b(), null);
        } catch (Throwable th) {
            return m11570b(c4865i, null, th);
        }
    }

    @Override // com.anythink.core.common.p157m.p158a.InterfaceC4858b
    /* JADX INFO: renamed from: a */
    public final void mo11560a(final C4865i c4865i, final InterfaceC4859c interfaceC4859c) {
        try {
            InterfaceC5013e interfaceC5013eMo12674a = C4855d.m11565a().m11566a(this.f14865a).mo12674a(m11571b(c4865i));
            this.f14883b = interfaceC5013eMo12674a;
            interfaceC5013eMo12674a.mo12500a(new InterfaceC5014f() { // from class: com.anythink.core.common.m.a.a.e.1
                @Override // com.anythink.core.common.p164n.p166b.InterfaceC5014f
                /* JADX INFO: renamed from: a */
                public final void mo11575a(IOException iOException) {
                    C4856e.m11570b(c4865i, null, iOException);
                }

                @Override // com.anythink.core.common.p164n.p166b.InterfaceC5014f
                /* JADX INFO: renamed from: a */
                public final void mo11574a(C5004af c5004af) {
                    C4856e.m11570b(c4865i, c5004af, null);
                }
            });
        } catch (Throwable th) {
            m11570b(c4865i, null, th);
        }
    }

    @Override // com.anythink.core.common.p157m.p158a.InterfaceC4858b
    /* JADX INFO: renamed from: a */
    public final void mo11559a() {
        try {
            InterfaceC5013e interfaceC5013e = this.f14883b;
            if (interfaceC5013e == null || interfaceC5013e.mo12504e()) {
                return;
            }
            this.f14883b.mo12502c();
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    private static C5034z m11569a(C4862f c4862f) {
        return C4855d.m11565a().m11566a(c4862f);
    }

    /* JADX INFO: renamed from: b */
    private static C5002ad m11571b(C4865i c4865i) {
        C5029u.a aVar = new C5029u.a();
        Map<String, String> map = c4865i.f14916e;
        if (map != null && !map.isEmpty()) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                aVar.m12831a(entry.getKey(), entry.getValue());
            }
            if (!map.containsKey(RequestParamsUtils.USER_AGENT_KEY)) {
                String strM14548k = C5198l.m14548k();
                if (!TextUtils.isEmpty(strM14548k)) {
                    aVar.m12831a(RequestParamsUtils.USER_AGENT_KEY, strM14548k);
                }
            }
        } else {
            String strM14548k2 = C5198l.m14548k();
            if (!TextUtils.isEmpty(strM14548k2)) {
                aVar.m12831a(RequestParamsUtils.USER_AGENT_KEY, strM14548k2);
            }
        }
        if (Objects.equals(c4865i.f14913b, "GET")) {
            return new C5002ad.a().m12541a(c4865i.f14912a).m12538a().m12539a(aVar.m12832a()).m12545b();
        }
        return new C5002ad.a().m12541a(c4865i.f14912a).m12542a(c4865i.f14913b, AbstractC5003ae.m12549a(C5032x.m12926b(c4865i.f14915d), c4865i.f14914c)).m12539a(aVar.m12832a()).m12545b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static C4866j m11570b(C4865i c4865i, C5004af c5004af, Throwable th) {
        C4866j.a aVarM11603a = new C4866j.a().m11600a(c4865i).m11603a(th);
        if (c5004af != null) {
            try {
                aVarM11603a.m11599a(c5004af.m12567c());
                aVarM11603a.m11602a(c5004af.m12568d());
                HashMap map = new HashMap();
                C5029u c5029uM12570f = c5004af.m12570f();
                for (int i = 0; i < c5029uM12570f.m12818a(); i++) {
                    String strM12819a = c5029uM12570f.m12819a(i);
                    String strM12822b = c5029uM12570f.m12822b(i);
                    List<String> list = map.get(strM12819a);
                    if (list != null) {
                        if (!list.contains(strM12822b)) {
                            list.add(strM12822b);
                        }
                    } else {
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(strM12822b);
                        map.put(strM12819a, arrayList);
                    }
                }
                aVarM11603a.m11604a(map);
                AbstractC5005ag abstractC5005agM12571g = c5004af.m12571g();
                if (abstractC5005agM12571g != null) {
                    aVarM11603a.m11601a(new C4857f(abstractC5005agM12571g));
                }
            } catch (Throwable th2) {
                aVarM11603a.m11603a(th2);
            }
        }
        return aVarM11603a.m11605a();
    }
}
