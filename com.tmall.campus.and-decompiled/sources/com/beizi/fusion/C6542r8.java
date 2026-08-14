package com.beizi.fusion;

import com.alipay.sdk.p048m.p087u.C3781i;
import java.io.IOException;
import java.io.Writer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: renamed from: com.beizi.fusion.r8 */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public final class C6542r8 {

    /* JADX INFO: renamed from: A */
    static final C6276i8 f26022A = C6276i8.f24568d;

    /* JADX INFO: renamed from: B */
    static final String f26023B = null;

    /* JADX INFO: renamed from: C */
    static final InterfaceC6080b8 f26024C = EnumC5995a8.f22770a;

    /* JADX INFO: renamed from: D */
    static final InterfaceC6152dp f26025D = EnumC6125cp.f23381a;

    /* JADX INFO: renamed from: E */
    static final InterfaceC6152dp f26026E = EnumC6125cp.f23382b;

    /* JADX INFO: renamed from: z */
    static final EnumC6503po f26027z = null;

    /* JADX INFO: renamed from: a */
    private final ThreadLocal f26028a;

    /* JADX INFO: renamed from: b */
    private final ConcurrentMap f26029b;

    /* JADX INFO: renamed from: c */
    private final C6106c6 f26030c;

    /* JADX INFO: renamed from: d */
    private final C6228gg f26031d;

    /* JADX INFO: renamed from: e */
    final List f26032e;

    /* JADX INFO: renamed from: f */
    final C6754x7 f26033f;

    /* JADX INFO: renamed from: g */
    final InterfaceC6080b8 f26034g;

    /* JADX INFO: renamed from: h */
    final Map f26035h;

    /* JADX INFO: renamed from: i */
    final boolean f26036i;

    /* JADX INFO: renamed from: j */
    final boolean f26037j;

    /* JADX INFO: renamed from: k */
    final boolean f26038k;

    /* JADX INFO: renamed from: l */
    final boolean f26039l;

    /* JADX INFO: renamed from: m */
    final C6276i8 f26040m;

    /* JADX INFO: renamed from: n */
    final EnumC6503po f26041n;

    /* JADX INFO: renamed from: o */
    final boolean f26042o;

    /* JADX INFO: renamed from: p */
    final boolean f26043p;

    /* JADX INFO: renamed from: q */
    final String f26044q;

    /* JADX INFO: renamed from: r */
    final int f26045r;

    /* JADX INFO: renamed from: s */
    final int f26046s;

    /* JADX INFO: renamed from: t */
    final EnumC6468oh f26047t;

    /* JADX INFO: renamed from: u */
    final List f26048u;

    /* JADX INFO: renamed from: v */
    final List f26049v;

    /* JADX INFO: renamed from: w */
    final InterfaceC6152dp f26050w;

    /* JADX INFO: renamed from: x */
    final InterfaceC6152dp f26051x;

    /* JADX INFO: renamed from: y */
    final List f26052y;

    /* JADX INFO: renamed from: com.beizi.fusion.r8$a */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class a extends AbstractC6209fp {
        public a() {
        }

        @Override // com.beizi.fusion.AbstractC6209fp
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void mo21250a(C6550rg c6550rg, Number number) throws IOException {
            if (number == null) {
                c6550rg.m24173k();
                return;
            }
            double dDoubleValue = number.doubleValue();
            C6542r8.m24098a(dDoubleValue);
            c6550rg.m24155a(dDoubleValue);
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.r8$b */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class b extends AbstractC6209fp {
        public b() {
        }

        @Override // com.beizi.fusion.AbstractC6209fp
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void mo21250a(C6550rg c6550rg, Number number) throws IOException {
            if (number == null) {
                c6550rg.m24173k();
                return;
            }
            float fFloatValue = number.floatValue();
            C6542r8.m24098a(fFloatValue);
            if (!(number instanceof Float)) {
                number = Float.valueOf(fFloatValue);
            }
            c6550rg.m24158a(number);
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.r8$c */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class c extends AbstractC6209fp {
        @Override // com.beizi.fusion.AbstractC6209fp
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void mo21250a(C6550rg c6550rg, Number number) throws IOException {
            if (number == null) {
                c6550rg.m24173k();
            } else {
                c6550rg.m24165c(number.toString());
            }
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C6542r8() {
        C6754x7 c6754x7 = C6754x7.f27564e;
        InterfaceC6080b8 interfaceC6080b8 = f26024C;
        Map map = Collections.EMPTY_MAP;
        C6276i8 c6276i8 = f26022A;
        EnumC6503po enumC6503po = f26027z;
        EnumC6468oh enumC6468oh = EnumC6468oh.f25563a;
        String str = f26023B;
        List list = Collections.EMPTY_LIST;
        this(c6754x7, interfaceC6080b8, map, false, false, false, true, c6276i8, enumC6503po, false, true, enumC6468oh, str, 2, 2, list, list, list, f26025D, f26026E, list);
    }

    /* JADX INFO: renamed from: a */
    private AbstractC6209fp m24097a(boolean z) {
        return z ? AbstractC6265hp.f24500n : new a();
    }

    /* JADX INFO: renamed from: b */
    private AbstractC6209fp m24099b(boolean z) {
        return z ? AbstractC6265hp.f24499m : new b();
    }

    public String toString() {
        return "{serializeNulls:" + this.f26036i + ",factories:" + this.f26032e + ",instanceCreators:" + this.f26030c + C3781i.f5608d;
    }

    /* JADX INFO: renamed from: a */
    public static void m24098a(double d) {
        if (Double.isNaN(d) || Double.isInfinite(d)) {
            throw new IllegalArgumentException(d + " is not a valid double value as per JSON specification. To override this behavior, use GsonBuilder.serializeSpecialFloatingPointValues() method.");
        }
    }

    /* JADX INFO: renamed from: a */
    private static AbstractC6209fp m24096a(EnumC6468oh enumC6468oh) {
        if (enumC6468oh == EnumC6468oh.f25563a) {
            return AbstractC6265hp.f24498l;
        }
        return new c();
    }

    /* JADX INFO: renamed from: a */
    public void m24102a(AbstractC6283ig abstractC6283ig, Appendable appendable) {
        try {
            m24101a(abstractC6283ig, m24100a(AbstractC6475oo.m23545a(appendable)));
        } catch (IOException e) {
            throw new C6311jg(e);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m24101a(AbstractC6283ig abstractC6283ig, C6550rg c6550rg) {
        EnumC6503po enumC6503poM24171h = c6550rg.m24171h();
        boolean zM24172i = c6550rg.m24172i();
        boolean zM24170g = c6550rg.m24170g();
        c6550rg.m24162a(this.f26039l);
        c6550rg.m24163b(this.f26036i);
        EnumC6503po enumC6503po = this.f26041n;
        if (enumC6503po != null) {
            c6550rg.m24161a(enumC6503po);
        } else if (c6550rg.m24171h() == EnumC6503po.LEGACY_STRICT) {
            c6550rg.m24161a(EnumC6503po.LENIENT);
        }
        try {
            try {
                AbstractC6475oo.m23546a(abstractC6283ig, c6550rg);
            } catch (IOException e) {
                throw new C6311jg(e);
            } catch (AssertionError e2) {
                throw new AssertionError("AssertionError (GSON ): " + e2.getMessage(), e2);
            }
        } finally {
            c6550rg.m24161a(enumC6503poM24171h);
            c6550rg.m24162a(zM24172i);
            c6550rg.m24163b(zM24170g);
        }
    }

    public C6542r8(C6754x7 c6754x7, InterfaceC6080b8 interfaceC6080b8, Map map, boolean z, boolean z2, boolean z3, boolean z4, C6276i8 c6276i8, EnumC6503po enumC6503po, boolean z5, boolean z6, EnumC6468oh enumC6468oh, String str, int i, int i2, List list, List list2, List list3, InterfaceC6152dp interfaceC6152dp, InterfaceC6152dp interfaceC6152dp2, List list4) {
        this.f26028a = new ThreadLocal();
        this.f26029b = new ConcurrentHashMap();
        this.f26033f = c6754x7;
        this.f26034g = interfaceC6080b8;
        this.f26035h = map;
        C6106c6 c6106c6 = new C6106c6(map, z6, list4);
        this.f26030c = c6106c6;
        this.f26036i = z;
        this.f26037j = z2;
        this.f26038k = z3;
        this.f26039l = z4;
        this.f26040m = c6276i8;
        this.f26041n = enumC6503po;
        this.f26042o = z5;
        this.f26043p = z6;
        this.f26047t = enumC6468oh;
        this.f26044q = str;
        this.f26045r = i;
        this.f26046s = i2;
        this.f26048u = list;
        this.f26049v = list2;
        this.f26050w = interfaceC6152dp;
        this.f26051x = interfaceC6152dp2;
        this.f26052y = list4;
        ArrayList arrayList = new ArrayList();
        arrayList.add(AbstractC6265hp.f24507u);
        arrayList.add(AbstractC6343kk.m22595a(interfaceC6152dp));
        arrayList.add(c6754x7);
        arrayList.addAll(list3);
        arrayList.add(AbstractC6265hp.f24505s);
        arrayList.add(AbstractC6265hp.f24497k);
        arrayList.add(AbstractC6265hp.f24491e);
        arrayList.add(AbstractC6265hp.f24493g);
        arrayList.add(AbstractC6265hp.f24495i);
        arrayList.add(AbstractC6265hp.m21958a(Long.TYPE, Long.class, m24096a(enumC6468oh)));
        arrayList.add(AbstractC6265hp.m21958a(Double.TYPE, Double.class, m24097a(z5)));
        arrayList.add(AbstractC6265hp.m21958a(Float.TYPE, Float.class, m24099b(z5)));
        arrayList.add(C6637uj.m24774a(interfaceC6152dp2));
        arrayList.add(AbstractC6265hp.f24502p);
        arrayList.add(AbstractC6265hp.m21957a(C6690wg.class, AbstractC6265hp.f24504r));
        arrayList.add(AbstractC6592t2.f26418a);
        arrayList.add(AbstractC6265hp.f24488b);
        arrayList.add(new C6384m5(c6106c6));
        arrayList.add(new C6663vh(c6106c6, z2));
        C6228gg c6228gg = new C6228gg(c6106c6);
        this.f26031d = c6228gg;
        arrayList.add(c6228gg);
        arrayList.add(new C6611tl(c6106c6, interfaceC6080b8, c6754x7, c6228gg, list4));
        this.f26032e = Collections.unmodifiableList(arrayList);
    }

    /* JADX INFO: renamed from: a */
    public C6550rg m24100a(Writer writer) throws IOException {
        if (this.f26038k) {
            writer.write(")]}'\n");
        }
        C6550rg c6550rg = new C6550rg(writer);
        c6550rg.m24160a(this.f26040m);
        c6550rg.m24162a(this.f26039l);
        EnumC6503po enumC6503po = this.f26041n;
        if (enumC6503po == null) {
            enumC6503po = EnumC6503po.LEGACY_STRICT;
        }
        c6550rg.m24161a(enumC6503po);
        c6550rg.m24163b(this.f26036i);
        return c6550rg;
    }
}
