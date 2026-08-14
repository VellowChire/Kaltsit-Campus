package com.byazt.p777xt;

import android.text.TextUtils;
import com.byazt.p265ar.C7038a;
import com.byazt.p265ar.C7041g;
import com.byazt.p265ar.C7046w;
import com.byazt.p265ar.C7047y;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p762xc.C10653ju;
import com.byazt.p777xt.C10829a;
import com.taobao.android.ultron.datamodel.imp.ProtocolConst;
import com.taobao.android.weex_framework.util.AtomString;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.byazt.xt.i */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 313, 73})
public class C10833i {

    /* JADX INFO: renamed from: a */
    public C10829a f49349a;

    /* JADX INFO: renamed from: dt */
    public vf f49350dt;

    /* JADX INFO: renamed from: t */
    public C7047y f49351t;

    /* JADX INFO: renamed from: vf */
    public C7038a f49352vf;

    /* JADX INFO: renamed from: com.byazt.xt.i$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 313, 304})
    public static class vf {

        /* JADX INFO: renamed from: a */
        public float f49353a;

        /* JADX INFO: renamed from: t */
        public float f49354t;

        /* JADX INFO: renamed from: vf */
        public float f49355vf;
    }

    public C10833i(double d, int i, double d2, String str, C10653ju c10653ju) {
        this.f49349a = new C10829a(d, i, d2, str, c10653ju);
    }

    /* JADX INFO: renamed from: vf */
    public void m52948vf(vf vfVar) {
        this.f49350dt = vfVar;
    }

    /* JADX INFO: renamed from: vf */
    public void m52945vf() {
        this.f49349a.m52928vf();
    }

    /* JADX INFO: renamed from: vf */
    public void m52947vf(C7047y c7047y, float f, float f2) {
        if (c7047y != null) {
            this.f49351t = c7047y;
        }
        C7047y c7047y2 = this.f49351t;
        float fM27489y = c7047y2.m27489y();
        float fM27460g = c7047y2.m27460g();
        float f3 = TextUtils.equals(c7047y2.m27459fo().m27112i().m27395td(), AtomString.ATOM_EXT_fixed) ? fM27460g : 65536.0f;
        this.f49349a.m52928vf();
        this.f49349a.m52924t(c7047y2, fM27489y, f3);
        C10829a.t tVarM52925vf = this.f49349a.m52925vf(c7047y2);
        C7038a c7038a = new C7038a();
        c7038a.f28569vf = f;
        c7038a.f28562a = f2;
        if (tVarM52925vf != null) {
            fM27489y = tVarM52925vf.f49345vf;
        }
        c7038a.f28568t = fM27489y;
        if (tVarM52925vf != null) {
            fM27460g = tVarM52925vf.f49344a;
        }
        c7038a.f28563dt = fM27460g;
        c7038a.f28566i = ProtocolConst.KEY_ROOT;
        c7038a.f28565g = 1280.0f;
        c7038a.f28570w = c7047y2;
        c7047y2.m27474t(f);
        c7038a.f28570w.m27457dt(c7038a.f28562a);
        c7038a.f28570w.m27463i(c7038a.f28568t);
        c7038a.f28570w.m27488w(c7038a.f28563dt);
        C7038a c7038aM52944vf = m52944vf(c7038a, 0.0f);
        this.f49352vf = c7038aM52944vf;
        m52946vf(c7038aM52944vf);
    }

    /* JADX INFO: renamed from: vf */
    public void m52946vf(C7038a c7038a) {
        if (c7038a == null) {
            return;
        }
        c7038a.f28570w.m27459fo().getType();
        List<List<C7038a>> list = c7038a.f28567mj;
        if (list == null || list.size() <= 0) {
            return;
        }
        for (List<C7038a> list2 : list) {
            if (list2 != null && list2.size() > 0) {
                Iterator<C7038a> it = list2.iterator();
                while (it.hasNext()) {
                    m52946vf(it.next());
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:135:0x0315  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00d3  */
    /* JADX INFO: renamed from: vf */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C7038a m52944vf(C7038a c7038a, float f) {
        float fM52932vf;
        float fM52932vf2;
        List<List<C7047y>> list;
        float f2;
        float fM52932vf3;
        float fM52932vf4;
        float f3;
        List<C7047y> list2;
        float f4;
        C7038a c7038a2;
        C7041g c7041gM52942vf;
        float f5;
        C7047y c7047y;
        C7041g c7041gM52943vf;
        float f6;
        C7041g c7041g;
        C10829a.t tVarM52925vf;
        C10829a.t tVarM52925vf2;
        C7038a c7038a3 = c7038a;
        C7047y c7047y2 = c7038a3.f28570w;
        if (c7047y2 == null) {
            return c7038a3;
        }
        c7047y2.m27470ot();
        List<List<C7047y>> listM27455cz = c7047y2.m27455cz();
        if (listM27455cz == null || listM27455cz.size() <= 0) {
            return c7038a3;
        }
        C7046w c7046wM27112i = c7047y2.m27459fo().m27112i();
        float fM27267cz = c7046wM27112i.m27267cz();
        float fM27374qa = c7046wM27112i.m27374qa();
        float fM27308h = c7046wM27112i.m27308h();
        float fM27340lg = c7046wM27112i.m27340lg();
        float fM27336l = c7046wM27112i.m27336l();
        String strM27288f = c7046wM27112i.m27288f();
        String strM27346m = c7046wM27112i.m27346m();
        float f7 = c7038a3.f28569vf + fM27340lg;
        float f8 = c7038a3.f28562a + fM27267cz;
        float f9 = fM27336l * 2.0f;
        float f10 = ((c7038a3.f28568t - fM27340lg) - fM27374qa) - f9;
        float f11 = ((c7038a3.f28563dt - fM27267cz) - fM27308h) - f9;
        C7041g c7041g2 = new C7041g(f7, f8);
        if (c7038a3.f28567mj == null) {
            c7038a3.f28567mj = new ArrayList();
        }
        Iterator<List<C7047y>> it = listM27455cz.iterator();
        float f12 = 0.0f;
        while (it.hasNext()) {
            C10829a.t tVarM52927vf = this.f49349a.m52927vf(it.next());
            if (tVarM52927vf != null) {
                f12 += tVarM52927vf.f49344a;
            }
        }
        String str = AtomString.ATOM_EXT_UDL_space_between;
        String str2 = AtomString.ATOM_EXT_UDL_space_around;
        if (f12 >= f11) {
            fM52932vf = 0.0f;
            fM52932vf2 = 0.0f;
        } else {
            if (TextUtils.equals(strM27346m, "center")) {
                fM52932vf2 = (f11 - f12) / 2.0f;
            } else if (TextUtils.equals(strM27346m, AtomString.ATOM_EXT_UDL_flex_end)) {
                fM52932vf2 = f11 - f12;
            } else if (TextUtils.equals(strM27346m, AtomString.ATOM_EXT_UDL_space_around)) {
                fM52932vf2 = C10831fo.m52932vf((f11 - f12) / (listM27455cz.size() + 1));
                fM52932vf = fM52932vf2;
            } else {
                if (TextUtils.equals(strM27346m, AtomString.ATOM_EXT_UDL_space_between) && listM27455cz.size() > 1) {
                    fM52932vf = C10831fo.m52932vf((f11 - f12) / (listM27455cz.size() - 1));
                }
                fM52932vf2 = 0.0f;
            }
            fM52932vf = 0.0f;
        }
        c7041g2.f28586a += fM52932vf2;
        float f13 = f;
        int i = 0;
        while (i < listM27455cz.size()) {
            List<C7047y> list3 = listM27455cz.get(i);
            i++;
            if (i >= c7038a3.f28567mj.size()) {
                int size = (i - c7038a3.f28567mj.size()) + 1;
                list = listM27455cz;
                int i2 = 0;
                while (i2 < size) {
                    c7038a3.f28567mj.add(new ArrayList());
                    i2++;
                    size = size;
                    f13 = f13;
                }
            } else {
                list = listM27455cz;
            }
            float f14 = f13;
            Iterator<C7047y> it2 = list3.iterator();
            float f15 = 0.0f;
            while (true) {
                f2 = fM52932vf;
                if (!it2.hasNext()) {
                    break;
                }
                C7047y next = it2.next();
                C7046w c7046wM27112i2 = next.m27459fo().m27112i();
                String strM27443yz = c7046wM27112i2.m27443yz();
                Iterator<C7047y> it3 = it2;
                int iM27254au = c7046wM27112i2.m27254au();
                if (!TextUtils.equals(strM27443yz, AtomString.ATOM_EXT_flex) && iM27254au != 1 && iM27254au != 2 && (tVarM52925vf2 = this.f49349a.m52925vf(next)) != null) {
                    f15 += tVarM52925vf2.f49345vf;
                }
                fM52932vf = f2;
                it2 = it3;
            }
            float fMax = Math.max(f10 - f15, 0.0f);
            Iterator<C7047y> it4 = list3.iterator();
            float f16 = 0.0f;
            while (it4.hasNext()) {
                C7047y next2 = it4.next();
                C7046w c7046wM27112i3 = next2.m27459fo().m27112i();
                Iterator<C7047y> it5 = it4;
                if (c7046wM27112i3.m27254au() != 1 && c7046wM27112i3.m27254au() != 2 && (tVarM52925vf = this.f49349a.m52925vf(next2)) != null) {
                    f16 += tVarM52925vf.f49345vf;
                }
                it4 = it5;
            }
            if (f16 >= f10) {
                fM52932vf3 = 0.0f;
                fM52932vf4 = 0.0f;
            } else {
                if (TextUtils.equals(strM27288f, "center")) {
                    fM52932vf3 = (f10 - f16) / 2.0f;
                } else if (TextUtils.equals(strM27288f, AtomString.ATOM_EXT_UDL_flex_end)) {
                    fM52932vf3 = f10 - f16;
                } else if (TextUtils.equals(strM27288f, str2)) {
                    fM52932vf3 = C10831fo.m52932vf((f10 - f16) / (list3.size() + 1));
                    fM52932vf4 = fM52932vf3;
                } else {
                    if (TextUtils.equals(strM27288f, str) && list3.size() > 1) {
                        fM52932vf4 = C10831fo.m52932vf((f10 - f16) / (list3.size() - 1.0f));
                        fM52932vf3 = 0.0f;
                    }
                    fM52932vf3 = 0.0f;
                }
                fM52932vf4 = 0.0f;
            }
            c7041g2.f28587vf += fM52932vf3;
            Iterator<C7047y> it6 = list3.iterator();
            float fMax2 = 0.0f;
            while (it6.hasNext()) {
                C7047y next3 = it6.next();
                Iterator<C7047y> it7 = it6;
                float f17 = this.f49349a.m52925vf(next3) != null ? this.f49349a.m52925vf(next3).f49344a : 0.0f;
                C7046w c7046wM27112i4 = next3.m27459fo().m27112i();
                String str3 = str;
                fMax2 = Math.max(fMax2, (c7046wM27112i4.m27254au() == 1 || c7046wM27112i4.m27254au() == 2) ? 0.0f : f17);
                it6 = it7;
                str = str3;
            }
            String str4 = str;
            Iterator<C7047y> it8 = list3.iterator();
            f13 = f14;
            while (it8.hasNext()) {
                C7047y next4 = it8.next();
                Iterator<C7047y> it9 = it8;
                C10829a.t tVarM52925vf3 = this.f49349a.m52925vf(next4);
                String str5 = strM27288f;
                C7046w c7046wM27112i5 = next4.m27459fo().m27112i();
                float f18 = f13;
                float fM27361oi = c7046wM27112i5.m27361oi();
                float f19 = f10;
                float fM27287em = c7046wM27112i5.m27287em();
                String str6 = str2;
                float fM27383sh = c7046wM27112i5.m27383sh();
                float f20 = fM52932vf4;
                float fM27442yq = c7046wM27112i5.m27442yq();
                C7041g c7041g3 = c7041g2;
                float f21 = tVarM52925vf3 == null ? 0.0f : tVarM52925vf3.f49345vf;
                if (tVarM52925vf3 == null) {
                    list2 = list3;
                    f3 = 0.0f;
                } else {
                    f3 = tVarM52925vf3.f49344a;
                    list2 = list3;
                }
                C7047y c7047y3 = c7047y2;
                float f22 = TextUtils.equals(c7047y2.m27473t(), ProtocolConst.KEY_ROOT) ? i : f18;
                int i3 = i;
                if (c7046wM27112i5.m27254au() == 1) {
                    f4 = f22;
                    c7038a2 = c7038a;
                    c7041gM52942vf = m52942vf(c7038a2, c7046wM27112i5, (f21 - fM27287em) - fM27442yq, (f3 - fM27361oi) - fM27383sh);
                } else {
                    f4 = f22;
                    c7038a2 = c7038a;
                    c7041gM52942vf = c7041g3;
                }
                C7041g c7041g4 = c7041gM52942vf;
                if (c7046wM27112i5.m27254au() == 2) {
                    f5 = fMax;
                    c7047y = next4;
                    c7041gM52943vf = m52943vf(c7046wM27112i5, this.f49349a.m52925vf(this.f49351t), new C10829a.t((f21 - fM27287em) - fM27442yq, (f3 - fM27361oi) - fM27383sh));
                } else {
                    f5 = fMax;
                    c7047y = next4;
                    c7041gM52943vf = c7041g4;
                }
                String strM27355mq = c7046wM27112i.m27355mq();
                if (fMax2 <= f3 || TextUtils.equals(strM27355mq, AtomString.ATOM_EXT_UDL_flex_start)) {
                    f6 = 0.0f;
                } else {
                    strM27355mq.hashCode();
                    if (strM27355mq.equals("center")) {
                        f6 = (fMax2 - f3) / 2.0f;
                    } else if (strM27355mq.equals(AtomString.ATOM_EXT_UDL_flex_end)) {
                        f6 = fMax2 - f3;
                    }
                }
                C7038a c7038a4 = new C7038a();
                c7038a4.f28569vf = c7041gM52943vf.f28587vf + fM27442yq;
                c7038a4.f28562a = c7041gM52943vf.f28586a + fM27361oi + f6;
                c7038a4.f28568t = (f21 - fM27287em) - fM27442yq;
                c7038a4.f28563dt = (f3 - fM27361oi) - fM27383sh;
                c7038a4.f28566i = c7038a2.f28566i + "." + c7047y.m27473t();
                c7038a4.f28571y = c7038a2;
                C7047y c7047y4 = c7047y;
                c7038a4.f28570w = c7047y4;
                fMax = f5;
                c7038a4.f28565g = fMax;
                list3 = list2;
                c7038a4.f28564fo = list3;
                c7047y4.m27474t(c7038a4.f28569vf);
                c7038a4.f28570w.m27457dt(c7038a4.f28562a);
                c7038a4.f28570w.m27463i(c7038a4.f28568t);
                c7038a4.f28570w.m27488w(c7038a4.f28563dt);
                float f23 = f4;
                C7038a c7038aM52944vf = m52944vf(c7038a4, f23);
                i = i3;
                c7038a2.f28567mj.get(i).add(c7038aM52944vf);
                if (c7046wM27112i5.m27254au() == 1) {
                    c7041g = c7041g3;
                } else if (c7046wM27112i5.m27254au() != 2) {
                    c7041g = c7041g3;
                    c7041g.f28587vf += f21 + f20;
                } else {
                    c7041g = c7041g3;
                }
                f13 = f23;
                c7041g2 = c7041g;
                it8 = it9;
                strM27288f = str5;
                f10 = f19;
                str2 = str6;
                fM52932vf4 = f20;
                c7047y2 = c7047y3;
            }
            C7041g c7041g5 = c7041g2;
            c7041g5.f28587vf = f7;
            c7041g5.f28586a += fMax2 + f2;
            c7038a3 = c7038a;
            listM27455cz = list;
            fM52932vf = f2;
            str = str4;
            c7047y2 = c7047y2;
        }
        return c7038a3;
    }

    /* JADX INFO: renamed from: vf */
    private C7041g m52943vf(C7046w c7046w, C10829a.t tVar, C10829a.t tVar2) {
        float fM27312hz = c7046w.m27312hz();
        float fM27306gq = c7046w.m27306gq();
        float fM27307gt = c7046w.m27307gt();
        float fM27357my = c7046w.m27357my();
        boolean zM27433xp = c7046w.m27433xp();
        boolean zM27394tc = c7046w.m27394tc();
        boolean zM27274dg = c7046w.m27274dg();
        boolean zM27344ls = c7046w.m27344ls();
        if (!zM27433xp) {
            if (zM27394tc) {
                float f = this.f49350dt.f49355vf;
                fM27312hz = ((f != 0.0f ? Math.min(f, tVar.f49345vf) : tVar.f49345vf) - fM27307gt) - tVar2.f49345vf;
            } else {
                fM27312hz = 0.0f;
            }
        }
        if (!zM27274dg) {
            if (zM27344ls) {
                float f2 = this.f49350dt.f49353a;
                if (f2 == 0.0f) {
                    f2 = tVar.f49344a;
                }
                fM27306gq = (f2 - fM27357my) - tVar2.f49344a;
            } else {
                fM27306gq = 0.0f;
            }
        }
        return new C7041g(fM27312hz, fM27306gq);
    }

    /* JADX INFO: renamed from: vf */
    private C7041g m52942vf(C7038a c7038a, C7046w c7046w, float f, float f2) {
        float f3;
        float f4;
        float f5 = c7038a.f28569vf;
        float f6 = c7038a.f28562a;
        float fM27312hz = c7046w.m27312hz();
        float fM27306gq = c7046w.m27306gq();
        float fM27307gt = c7046w.m27307gt();
        float fM27357my = c7046w.m27357my();
        boolean zM27433xp = c7046w.m27433xp();
        boolean zM27394tc = c7046w.m27394tc();
        boolean zM27274dg = c7046w.m27274dg();
        boolean zM27344ls = c7046w.m27344ls();
        String strM27273dd = c7046w.m27273dd();
        float f7 = c7038a.f28568t;
        float f8 = c7038a.f28563dt;
        if (TextUtils.equals(strM27273dd, "0")) {
            if (zM27433xp) {
                f5 = c7038a.f28569vf + fM27312hz;
            } else if (zM27394tc) {
                f5 = ((c7038a.f28569vf + f7) - fM27307gt) - f;
            }
            if (zM27274dg) {
                f4 = c7038a.f28562a;
                f6 = f4 + fM27306gq;
            } else if (zM27344ls) {
                f3 = c7038a.f28562a;
                f6 = ((f3 + f8) - fM27357my) - f2;
            }
        } else if (TextUtils.equals(strM27273dd, "1")) {
            f5 = c7038a.f28569vf + ((f7 - f) / 2.0f);
            if (zM27274dg) {
                f4 = c7038a.f28562a;
                f6 = f4 + fM27306gq;
            } else if (zM27344ls) {
                f3 = c7038a.f28562a;
                f6 = ((f3 + f8) - fM27357my) - f2;
            }
        } else if (TextUtils.equals(strM27273dd, "2")) {
            f6 = c7038a.f28562a + ((f8 - f2) / 2.0f);
            if (zM27433xp) {
                f5 = c7038a.f28569vf + fM27312hz;
            } else if (zM27394tc) {
                f5 = ((c7038a.f28569vf + f7) - fM27307gt) - f;
            }
        } else if (TextUtils.equals(strM27273dd, "3")) {
            f5 = c7038a.f28569vf + ((f7 - f) / 2.0f);
            f6 = c7038a.f28562a + ((f8 - f2) / 2.0f);
        }
        return new C7041g(f5, f6);
    }
}
