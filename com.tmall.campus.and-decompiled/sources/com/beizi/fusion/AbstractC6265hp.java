package com.beizi.fusion;

import java.io.IOException;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: renamed from: com.beizi.fusion.hp */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC6265hp {

    /* JADX INFO: renamed from: a */
    public static final AbstractC6209fp f24487a;

    /* JADX INFO: renamed from: b */
    public static final InterfaceC6237gp f24488b;

    /* JADX INFO: renamed from: c */
    public static final AbstractC6209fp f24489c;

    /* JADX INFO: renamed from: d */
    public static final AbstractC6209fp f24490d;

    /* JADX INFO: renamed from: e */
    public static final InterfaceC6237gp f24491e;

    /* JADX INFO: renamed from: f */
    public static final AbstractC6209fp f24492f;

    /* JADX INFO: renamed from: g */
    public static final InterfaceC6237gp f24493g;

    /* JADX INFO: renamed from: h */
    public static final AbstractC6209fp f24494h;

    /* JADX INFO: renamed from: i */
    public static final InterfaceC6237gp f24495i;

    /* JADX INFO: renamed from: j */
    public static final AbstractC6209fp f24496j;

    /* JADX INFO: renamed from: k */
    public static final InterfaceC6237gp f24497k;

    /* JADX INFO: renamed from: l */
    public static final AbstractC6209fp f24498l;

    /* JADX INFO: renamed from: m */
    public static final AbstractC6209fp f24499m;

    /* JADX INFO: renamed from: n */
    public static final AbstractC6209fp f24500n;

    /* JADX INFO: renamed from: o */
    public static final AbstractC6209fp f24501o;

    /* JADX INFO: renamed from: p */
    public static final InterfaceC6237gp f24502p;

    /* JADX INFO: renamed from: q */
    public static final AbstractC6209fp f24503q;

    /* JADX INFO: renamed from: r */
    public static final AbstractC6209fp f24504r;

    /* JADX INFO: renamed from: s */
    public static final InterfaceC6237gp f24505s;

    /* JADX INFO: renamed from: t */
    public static final AbstractC6209fp f24506t;

    /* JADX INFO: renamed from: u */
    public static final InterfaceC6237gp f24507u;

    /* JADX INFO: renamed from: v */
    public static final InterfaceC6237gp f24508v;

    /* JADX INFO: renamed from: com.beizi.fusion.hp$a */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class a extends AbstractC6209fp {
        @Override // com.beizi.fusion.AbstractC6209fp
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void mo21250a(C6550rg c6550rg, Character ch) throws IOException {
            c6550rg.m24165c(ch == null ? null : String.valueOf(ch));
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.hp$b */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class b extends AbstractC6209fp {
        @Override // com.beizi.fusion.AbstractC6209fp
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void mo21250a(C6550rg c6550rg, String str) throws IOException {
            c6550rg.m24165c(str);
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.hp$c */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class c extends AbstractC6209fp {
        @Override // com.beizi.fusion.AbstractC6209fp
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void mo21250a(C6550rg c6550rg, C6690wg c6690wg) throws IOException {
            c6550rg.m24158a(c6690wg);
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.hp$d */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class d extends AbstractC6209fp {
        @Override // com.beizi.fusion.AbstractC6209fp
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void mo21250a(C6550rg c6550rg, AbstractC6283ig abstractC6283ig) throws IOException {
            if (abstractC6283ig == null || abstractC6283ig.m22098e()) {
                c6550rg.m24173k();
                return;
            }
            if (abstractC6283ig.m22100g()) {
                C6467og c6467ogM22096c = abstractC6283ig.m22096c();
                if (c6467ogM22096c.m23510o()) {
                    c6550rg.m24158a(c6467ogM22096c.m23507l());
                    return;
                } else if (c6467ogM22096c.m23509n()) {
                    c6550rg.m24166c(c6467ogM22096c.m23505j());
                    return;
                } else {
                    c6550rg.m24165c(c6467ogM22096c.m23508m());
                    return;
                }
            }
            if (abstractC6283ig.m22097d()) {
                c6550rg.m24164c();
                Iterator it = abstractC6283ig.m22094a().iterator();
                while (it.hasNext()) {
                    mo21250a(c6550rg, (AbstractC6283ig) it.next());
                }
                c6550rg.m24168e();
                return;
            }
            if (!abstractC6283ig.m22099f()) {
                throw new IllegalArgumentException("Couldn't write " + abstractC6283ig.getClass());
            }
            c6550rg.m24167d();
            for (Map.Entry entry : abstractC6283ig.m22095b().m22759h()) {
                c6550rg.m24159a((String) entry.getKey());
                mo21250a(c6550rg, (AbstractC6283ig) entry.getValue());
            }
            c6550rg.m24169f();
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.hp$e */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class e implements InterfaceC6237gp {
    }

    /* JADX INFO: renamed from: com.beizi.fusion.hp$f */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class f implements InterfaceC6237gp {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Class f24509a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ AbstractC6209fp f24510b;

        public f(Class cls, AbstractC6209fp abstractC6209fp) {
            this.f24509a = cls;
            this.f24510b = abstractC6209fp;
        }

        public String toString() {
            return "Factory[type=" + this.f24509a.getName() + ",adapter=" + this.f24510b + "]";
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.hp$g */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class g implements InterfaceC6237gp {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Class f24511a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ Class f24512b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ AbstractC6209fp f24513c;

        public g(Class cls, Class cls2, AbstractC6209fp abstractC6209fp) {
            this.f24511a = cls;
            this.f24512b = cls2;
            this.f24513c = abstractC6209fp;
        }

        public String toString() {
            return "Factory[type=" + this.f24512b.getName() + "+" + this.f24511a.getName() + ",adapter=" + this.f24513c + "]";
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.hp$h */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class h implements InterfaceC6237gp {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Class f24514a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ AbstractC6209fp f24515b;

        public h(Class cls, AbstractC6209fp abstractC6209fp) {
            this.f24514a = cls;
            this.f24515b = abstractC6209fp;
        }

        public String toString() {
            return "Factory[typeHierarchy=" + this.f24514a.getName() + ",adapter=" + this.f24515b + "]";
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.hp$i */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class i extends AbstractC6209fp {
        @Override // com.beizi.fusion.AbstractC6209fp
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void mo21250a(C6550rg c6550rg, Class cls) {
            throw new UnsupportedOperationException("Attempted to serialize java.lang.Class: " + cls.getName() + ". Forgot to register a type adapter?");
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.hp$j */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class j extends AbstractC6209fp {
        @Override // com.beizi.fusion.AbstractC6209fp
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void mo21250a(C6550rg c6550rg, Boolean bool) throws IOException {
            c6550rg.m24157a(bool);
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.hp$k */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class k extends AbstractC6209fp {
        @Override // com.beizi.fusion.AbstractC6209fp
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void mo21250a(C6550rg c6550rg, Boolean bool) throws IOException {
            c6550rg.m24165c(bool == null ? "null" : bool.toString());
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.hp$l */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class l extends AbstractC6209fp {
        @Override // com.beizi.fusion.AbstractC6209fp
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void mo21250a(C6550rg c6550rg, Number number) throws IOException {
            if (number == null) {
                c6550rg.m24173k();
            } else {
                c6550rg.m24156a(number.byteValue());
            }
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.hp$m */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class m extends AbstractC6209fp {
        @Override // com.beizi.fusion.AbstractC6209fp
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void mo21250a(C6550rg c6550rg, Number number) throws IOException {
            if (number == null) {
                c6550rg.m24173k();
            } else {
                c6550rg.m24156a(number.shortValue());
            }
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.hp$n */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class n extends AbstractC6209fp {
        @Override // com.beizi.fusion.AbstractC6209fp
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void mo21250a(C6550rg c6550rg, Number number) throws IOException {
            if (number == null) {
                c6550rg.m24173k();
            } else {
                c6550rg.m24156a(number.intValue());
            }
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.hp$o */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class o extends AbstractC6209fp {
        @Override // com.beizi.fusion.AbstractC6209fp
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void mo21250a(C6550rg c6550rg, Number number) throws IOException {
            if (number == null) {
                c6550rg.m24173k();
            } else {
                c6550rg.m24156a(number.longValue());
            }
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.hp$p */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class p extends AbstractC6209fp {
        @Override // com.beizi.fusion.AbstractC6209fp
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void mo21250a(C6550rg c6550rg, Number number) throws IOException {
            if (number == null) {
                c6550rg.m24173k();
                return;
            }
            if (!(number instanceof Float)) {
                number = Float.valueOf(number.floatValue());
            }
            c6550rg.m24158a(number);
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.hp$q */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class q extends AbstractC6209fp {
        @Override // com.beizi.fusion.AbstractC6209fp
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void mo21250a(C6550rg c6550rg, Number number) throws IOException {
            if (number == null) {
                c6550rg.m24173k();
            } else {
                c6550rg.m24155a(number.doubleValue());
            }
        }
    }

    static {
        AbstractC6209fp abstractC6209fpM21249a = new i().m21249a();
        f24487a = abstractC6209fpM21249a;
        f24488b = m21957a(Class.class, abstractC6209fpM21249a);
        j jVar = new j();
        f24489c = jVar;
        f24490d = new k();
        f24491e = m21958a(Boolean.TYPE, Boolean.class, jVar);
        l lVar = new l();
        f24492f = lVar;
        f24493g = m21958a(Byte.TYPE, Byte.class, lVar);
        m mVar = new m();
        f24494h = mVar;
        f24495i = m21958a(Short.TYPE, Short.class, mVar);
        n nVar = new n();
        f24496j = nVar;
        f24497k = m21958a(Integer.TYPE, Integer.class, nVar);
        f24498l = new o();
        f24499m = new p();
        f24500n = new q();
        a aVar = new a();
        f24501o = aVar;
        f24502p = m21958a(Character.TYPE, Character.class, aVar);
        b bVar = new b();
        f24503q = bVar;
        f24504r = new c();
        f24505s = m21957a(String.class, bVar);
        d dVar = new d();
        f24506t = dVar;
        f24507u = m21959b(AbstractC6283ig.class, dVar);
        f24508v = new e();
    }

    /* JADX INFO: renamed from: a */
    public static InterfaceC6237gp m21957a(Class cls, AbstractC6209fp abstractC6209fp) {
        return new f(cls, abstractC6209fp);
    }

    /* JADX INFO: renamed from: b */
    public static InterfaceC6237gp m21959b(Class cls, AbstractC6209fp abstractC6209fp) {
        return new h(cls, abstractC6209fp);
    }

    /* JADX INFO: renamed from: a */
    public static InterfaceC6237gp m21958a(Class cls, Class cls2, AbstractC6209fp abstractC6209fp) {
        return new g(cls, cls2, abstractC6209fp);
    }
}
