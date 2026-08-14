package com.anythink.core.common.p186s.p189b;

import com.anythink.core.common.p117d.C4570t;
import com.anythink.core.common.p186s.C5117b;
import com.anythink.core.common.p186s.C5124c;
import com.anythink.core.common.p186s.InterfaceC5100a;
import java.util.Map;

/* JADX INFO: renamed from: com.anythink.core.common.s.b.e */
/* JADX INFO: loaded from: classes2.dex */
public class C5122e implements InterfaceC5100a {

    /* JADX INFO: renamed from: a */
    private static final String f17180a = "e";

    /* JADX INFO: renamed from: b */
    private C5120c f17181b;

    /* JADX INFO: renamed from: c */
    private C5123f f17182c;

    /* JADX INFO: renamed from: d */
    private C5118a f17183d;

    /* JADX INFO: renamed from: e */
    private final C5124c f17184e;

    /* JADX INFO: renamed from: f */
    private String f17185f;

    /* JADX INFO: renamed from: g */
    private int f17186g;

    public C5122e(C5124c c5124c) {
        this.f17184e = c5124c;
        this.f17185f = c5124c.m13855b();
        this.f17186g = c5124c.m13856c();
        this.f17181b = C5121d.m13838a(c5124c);
        C5123f c5123fM13840b = C5121d.m13840b(c5124c);
        this.f17182c = c5123fM13840b;
        this.f17183d = new C5118a(this.f17181b, c5123fM13840b);
    }

    @Override // com.anythink.core.common.p186s.InterfaceC5100a
    /* JADX INFO: renamed from: a */
    public final <V> void mo13603a(String str, V v) {
        C5124c c5124c = this.f17184e;
        if (c5124c != null) {
            mo13604a(str, v, c5124c.m13857d());
        } else {
            mo13604a(str, v, 1);
        }
    }

    @Override // com.anythink.core.common.p186s.InterfaceC5100a
    /* JADX INFO: renamed from: a */
    public final <V> void mo13604a(String str, V v, int i) {
        C5120c c5120c;
        if (m13846c(str)) {
            m13844b(str, v, i);
            return;
        }
        if (this.f17186g == 1 && (c5120c = this.f17181b) != null) {
            c5120c.mo13604a(str, v, i);
            return;
        }
        C5123f c5123f = this.f17182c;
        if (c5123f != null) {
            c5123f.mo13604a(str, v, i);
        }
    }

    @Override // com.anythink.core.common.p186s.InterfaceC5100a
    /* JADX INFO: renamed from: a */
    public final void mo13605a(Map<String, Object> map) {
        C5124c c5124c = this.f17184e;
        if (c5124c != null) {
            mo13606a(map, c5124c.m13857d());
        } else {
            mo13606a(map, 1);
        }
    }

    @Override // com.anythink.core.common.p186s.InterfaceC5100a
    /* JADX INFO: renamed from: a */
    public final void mo13606a(Map<String, Object> map, int i) {
        C5120c c5120c;
        if (this.f17186g == 1 && (c5120c = this.f17181b) != null) {
            c5120c.mo13606a(map, i);
            return;
        }
        C5123f c5123f = this.f17182c;
        if (c5123f != null) {
            c5123f.mo13606a(map, i);
        }
    }

    @Override // com.anythink.core.common.p186s.InterfaceC5100a
    /* JADX INFO: renamed from: b */
    public final <V> V mo13608b(String str, V v) {
        Object objMo13608b;
        C5123f c5123f;
        if (!m13846c(str)) {
            if (this.f17186g == 0 && (c5123f = this.f17182c) != null) {
                objMo13608b = c5123f.mo13608b(str, v);
            } else {
                C5120c c5120c = this.f17181b;
                if (c5120c == null) {
                    return v;
                }
                V v2 = (V) c5120c.mo13608b(str, v);
                if ((v2 != null && v2 != v) || this.f17181b.m13836c()) {
                    return v2;
                }
                C5123f c5123f2 = this.f17182c;
                objMo13608b = c5123f2 != null ? c5123f2.mo13608b(str, v) : null;
            }
            return (V) objMo13608b;
        }
        C5120c c5120cM13850d = m13850d();
        return c5120cM13850d != null ? (V) c5120cM13850d.mo13608b(str, v) : v;
    }

    @Override // com.anythink.core.common.p186s.InterfaceC5100a
    /* JADX INFO: renamed from: b */
    public final void mo13610b(String str) {
        C5120c c5120c;
        if (!m13846c(str)) {
            if (this.f17186g == 1 && (c5120c = this.f17181b) != null && c5120c.m13836c()) {
                this.f17181b.mo13610b(str);
                return;
            }
            C5123f c5123f = this.f17182c;
            if (c5123f != null) {
                c5123f.mo13610b(str);
                return;
            }
            return;
        }
        C5120c c5120cM13850d = m13850d();
        if (c5120cM13850d != null) {
            c5120cM13850d.mo13610b(str);
        }
    }

    @Override // com.anythink.core.common.p186s.InterfaceC5100a
    /* JADX INFO: renamed from: b */
    public final void mo13609b() {
        C5120c c5120c;
        if (this.f17186g == 1 && (c5120c = this.f17181b) != null && c5120c.m13836c()) {
            this.f17181b.mo13609b();
            return;
        }
        C5123f c5123f = this.f17182c;
        if (c5123f != null) {
            c5123f.mo13609b();
        }
    }

    @Override // com.anythink.core.common.p186s.InterfaceC5100a
    /* JADX INFO: renamed from: a */
    public final Map<String, Object> mo13602a() {
        C5120c c5120c;
        if (this.f17186g == 1 && (c5120c = this.f17181b) != null && c5120c.m13836c()) {
            return this.f17181b.mo13602a();
        }
        C5123f c5123f = this.f17182c;
        if (c5123f != null) {
            return c5123f.mo13602a();
        }
        return null;
    }

    @Override // com.anythink.core.common.p186s.InterfaceC5100a
    /* JADX INFO: renamed from: a */
    public final boolean mo13607a(String str) {
        C5120c c5120c;
        if (!m13846c(str)) {
            if (this.f17186g == 1 && (c5120c = this.f17181b) != null && c5120c.m13836c()) {
                return this.f17181b.mo13607a(str);
            }
            C5123f c5123f = this.f17182c;
            if (c5123f != null) {
                return c5123f.mo13607a(str);
            }
            return false;
        }
        C5120c c5120cM13850d = m13850d();
        return c5120cM13850d != null && c5120cM13850d.mo13607a(str);
    }

    /* JADX INFO: renamed from: a */
    private void m13843a(C5124c c5124c) {
        this.f17185f = c5124c.m13855b();
        this.f17186g = c5124c.m13856c();
        this.f17181b = C5121d.m13838a(c5124c);
        C5123f c5123fM13840b = C5121d.m13840b(c5124c);
        this.f17182c = c5123fM13840b;
        this.f17183d = new C5118a(this.f17181b, c5123fM13840b);
    }

    /* JADX INFO: renamed from: c */
    public final void m13849c() {
        C5118a c5118a = this.f17183d;
        if (c5118a == null || this.f17186g != 1) {
            return;
        }
        c5118a.m13833a();
    }

    /* JADX INFO: renamed from: c */
    private boolean m13846c(String str) {
        C5117b.m13825a();
        return C5117b.m13827a(str) && C4570t.b.f11855a.equals(this.f17185f);
    }

    /* JADX INFO: renamed from: a */
    private C5120c m13842a(int i) {
        if (this.f17184e == null) {
            return null;
        }
        return C5121d.m13838a(new C5124c.a().m13860a(this.f17184e.m13854a()).m13861a(C4570t.b.f11872r).m13859a(this.f17184e.m13856c()).m13863b(i).m13862a());
    }

    /* JADX INFO: renamed from: d */
    public final C5120c m13850d() {
        C5124c c5124c = this.f17184e;
        if (c5124c != null) {
            return m13842a(c5124c.m13857d());
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    private <V> void m13844b(String str, V v, int i) {
        C5120c c5120cM13842a = m13842a(i);
        if (c5120cM13842a != null) {
            c5120cM13842a.mo13603a(str, v);
        }
    }

    /* JADX INFO: renamed from: d */
    private void m13847d(String str) {
        C5120c c5120cM13850d = m13850d();
        if (c5120cM13850d != null) {
            c5120cM13850d.mo13610b(str);
        }
    }

    /* JADX INFO: renamed from: c */
    private <V> V m13845c(String str, V v) {
        C5120c c5120cM13850d = m13850d();
        return c5120cM13850d != null ? (V) c5120cM13850d.mo13608b(str, v) : v;
    }

    /* JADX INFO: renamed from: e */
    private boolean m13848e(String str) {
        C5120c c5120cM13850d = m13850d();
        return c5120cM13850d != null && c5120cM13850d.mo13607a(str);
    }
}
