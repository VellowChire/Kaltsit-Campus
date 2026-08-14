package com.beizi.fusion;

import com.anythink.core.common.p117d.C4559i;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.beizi.fusion.v */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public final class C6645v {

    /* JADX INFO: renamed from: a */
    private final String f26677a;

    /* JADX INFO: renamed from: b */
    private final String f26678b;

    /* JADX INFO: renamed from: c */
    private final boolean f26679c;

    /* JADX INFO: renamed from: d */
    private final boolean f26680d;

    /* JADX INFO: renamed from: e */
    private final String f26681e;

    /* JADX INFO: renamed from: f */
    private final List f26682f;

    /* JADX INFO: renamed from: g */
    private final int f26683g;

    /* JADX INFO: renamed from: h */
    private final EnumC6267i f26684h;

    /* JADX INFO: renamed from: i */
    private final boolean f26685i;

    /* JADX INFO: renamed from: j */
    private final AbstractC6543r9 f26686j;

    /* JADX INFO: renamed from: k */
    private final Map f26687k;

    /* JADX INFO: renamed from: l */
    private final Map f26688l;

    /* JADX INFO: renamed from: m */
    private final String f26689m;

    /* JADX INFO: renamed from: com.beizi.fusion.v$b */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public static class b {

        /* JADX INFO: renamed from: a */
        private final String f26690a;

        /* JADX INFO: renamed from: b */
        private String f26691b;

        /* JADX INFO: renamed from: c */
        private boolean f26692c;

        /* JADX INFO: renamed from: d */
        private boolean f26693d;

        /* JADX INFO: renamed from: e */
        private String f26694e;

        /* JADX INFO: renamed from: f */
        private final List f26695f;

        /* JADX INFO: renamed from: h */
        private boolean f26697h;

        /* JADX INFO: renamed from: j */
        private AbstractC6543r9 f26699j;

        /* JADX INFO: renamed from: k */
        private Map f26700k;

        /* JADX INFO: renamed from: l */
        private String f26701l;

        /* JADX INFO: renamed from: m */
        private Map f26702m;

        /* JADX INFO: renamed from: g */
        private int f26696g = 1;

        /* JADX INFO: renamed from: i */
        private EnumC6267i f26698i = EnumC6267i.UI_MODEL_LIGHT;

        public b(String str) {
            this.f26690a = str;
            ArrayList arrayList = new ArrayList();
            this.f26695f = arrayList;
            arrayList.add(C4559i.k.f11438b);
        }

        /* JADX INFO: renamed from: a */
        public C6645v m24859a() {
            return new C6645v(this);
        }

        /* JADX INFO: renamed from: a */
        public b m24856a(AbstractC6543r9 abstractC6543r9) {
            this.f26699j = abstractC6543r9;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public b m24858a(boolean z) {
            this.f26693d = z;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public b m24857a(Map map) {
            this.f26700k = map;
            return this;
        }
    }

    /* JADX INFO: renamed from: a */
    private boolean m24817a() {
        AbstractC6543r9 abstractC6543r9 = this.f26686j;
        return abstractC6543r9 == null || abstractC6543r9.mo24112g();
    }

    /* JADX INFO: renamed from: u */
    private boolean m24818u() {
        AbstractC6543r9 abstractC6543r9 = this.f26686j;
        return abstractC6543r9 == null || abstractC6543r9.mo24116k();
    }

    /* JADX INFO: renamed from: b */
    public boolean m24819b() {
        AbstractC6543r9 abstractC6543r9 = this.f26686j;
        return abstractC6543r9 == null || abstractC6543r9.mo24113h();
    }

    /* JADX INFO: renamed from: c */
    public boolean m24820c() {
        AbstractC6543r9 abstractC6543r9 = this.f26686j;
        return abstractC6543r9 == null || abstractC6543r9.mo24114i();
    }

    /* JADX INFO: renamed from: d */
    public boolean m24821d() {
        return m24817a() && m24818u();
    }

    /* JADX INFO: renamed from: e */
    public String m24822e() {
        return this.f26677a;
    }

    /* JADX INFO: renamed from: f */
    public int m24823f() {
        AbstractC6543r9 abstractC6543r9 = this.f26686j;
        return (abstractC6543r9 == null || abstractC6543r9.m24110e().m24118b() != 1) ? 0 : 1;
    }

    /* JADX INFO: renamed from: g */
    public int m24824g() {
        AbstractC6543r9 abstractC6543r9 = this.f26686j;
        return (abstractC6543r9 == null || abstractC6543r9.m24110e().m24118b() != 1) ? 0 : 1;
    }

    /* JADX INFO: renamed from: h */
    public int m24825h() {
        return this.f26683g;
    }

    /* JADX INFO: renamed from: i */
    public List m24826i() {
        return this.f26682f;
    }

    /* JADX INFO: renamed from: j */
    public String m24827j() {
        AbstractC6543r9 abstractC6543r9 = this.f26686j;
        return abstractC6543r9 != null ? abstractC6543r9.mo24107b() : "";
    }

    /* JADX INFO: renamed from: k */
    public String m24828k() {
        AbstractC6543r9 abstractC6543r9 = this.f26686j;
        return abstractC6543r9 != null ? abstractC6543r9.m24108c() : "";
    }

    /* JADX INFO: renamed from: l */
    public InterfaceC6100c0 m24829l() {
        AbstractC6543r9 abstractC6543r9 = this.f26686j;
        if (abstractC6543r9 != null) {
            return abstractC6543r9.mo24106a();
        }
        return null;
    }

    /* JADX INFO: renamed from: m */
    public String m24830m() {
        AbstractC6543r9 abstractC6543r9 = this.f26686j;
        return abstractC6543r9 != null ? abstractC6543r9.mo24109d() : "";
    }

    /* JADX INFO: renamed from: n */
    public String m24831n() {
        AbstractC6543r9 abstractC6543r9 = this.f26686j;
        return abstractC6543r9 != null ? abstractC6543r9.mo24111f() : "";
    }

    /* JADX INFO: renamed from: o */
    public String m24832o() {
        Map map = this.f26688l;
        return map != null ? (String) map.get("darkColor") : "";
    }

    /* JADX INFO: renamed from: p */
    public Map m24833p() {
        return this.f26687k;
    }

    /* JADX INFO: renamed from: q */
    public int m24834q() {
        AbstractC6543r9 abstractC6543r9 = this.f26686j;
        return (abstractC6543r9 == null || abstractC6543r9.m24110e().m24118b() != 1) ? 0 : 1;
    }

    /* JADX INFO: renamed from: r */
    public String m24835r() {
        Map map = this.f26688l;
        return map != null ? (String) map.get("lightColor") : "";
    }

    /* JADX INFO: renamed from: s */
    public Map m24836s() {
        return this.f26688l;
    }

    /* JADX INFO: renamed from: t */
    public String m24837t() {
        return this.f26689m;
    }

    /* JADX INFO: renamed from: v */
    public EnumC6267i m24838v() {
        return this.f26684h;
    }

    /* JADX INFO: renamed from: w */
    public String m24839w() {
        return this.f26681e;
    }

    /* JADX INFO: renamed from: x */
    public boolean m24840x() {
        AbstractC6543r9 abstractC6543r9 = this.f26686j;
        return abstractC6543r9 == null || abstractC6543r9.mo24115j();
    }

    /* JADX INFO: renamed from: y */
    public boolean m24841y() {
        return this.f26685i;
    }

    /* JADX INFO: renamed from: z */
    public boolean m24842z() {
        return this.f26680d;
    }

    private C6645v(b bVar) {
        this.f26677a = bVar.f26690a;
        this.f26678b = bVar.f26691b;
        this.f26679c = bVar.f26692c;
        this.f26680d = bVar.f26693d;
        this.f26681e = bVar.f26694e;
        this.f26682f = bVar.f26695f;
        this.f26683g = bVar.f26696g;
        this.f26685i = bVar.f26697h;
        this.f26686j = bVar.f26699j;
        this.f26684h = bVar.f26698i;
        this.f26687k = bVar.f26700k;
        this.f26689m = bVar.f26701l;
        this.f26688l = bVar.f26702m;
    }
}
