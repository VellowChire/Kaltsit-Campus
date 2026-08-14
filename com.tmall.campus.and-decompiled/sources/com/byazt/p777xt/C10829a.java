package com.byazt.p777xt;

import android.text.TextUtils;
import com.byazt.p265ar.C7042i;
import com.byazt.p265ar.C7046w;
import com.byazt.p265ar.C7047y;
import com.byazt.p505ln.C8826qa;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p762xc.C10653ju;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.util.AtomString;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.xt.a */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 313, 63})
public class C10829a {

    /* JADX INFO: renamed from: g */
    public C10653ju f49332g;

    /* JADX INFO: renamed from: i */
    public double f49333i;

    /* JADX INFO: renamed from: mj */
    public double f49334mj;

    /* JADX INFO: renamed from: w */
    public int f49337w;

    /* JADX INFO: renamed from: y */
    public String f49338y;

    /* JADX INFO: renamed from: vf */
    public Map<String, t> f49336vf = new HashMap();

    /* JADX INFO: renamed from: a */
    public Map<String, t> f49330a = new HashMap();

    /* JADX INFO: renamed from: t */
    public Map<String, t> f49335t = new HashMap();

    /* JADX INFO: renamed from: dt */
    public double f49331dt = Math.random();

    public C10829a(double d, int i, double d2, String str, C10653ju c10653ju) {
        this.f49333i = d;
        this.f49337w = i;
        this.f49334mj = d2;
        this.f49338y = str;
        this.f49332g = c10653ju;
    }

    /* JADX INFO: renamed from: vf */
    public t m52926vf(C7047y c7047y, float f, float f2) {
        float f3;
        if (TextUtils.isEmpty(c7047y.m27459fo().m27107a()) && c7047y.m27459fo().m27112i().m27430x() == null) {
            return new t(0.0f, 0.0f);
        }
        if (TextUtils.equals(c7047y.m27459fo().getType(), "creative-playable-bait")) {
            return new t(0.0f, 0.0f);
        }
        float fM27489y = c7047y.m27489y();
        float fM27460g = c7047y.m27460g();
        C7046w c7046wM27112i = c7047y.m27459fo().m27112i();
        String strM27443yz = c7046wM27112i.m27443yz();
        String strM27395td = c7046wM27112i.m27395td();
        float fM27465ju = c7047y.m27465ju();
        float fM27461h = c7047y.m27461h();
        float fM27467lg = c7047y.m27467lg();
        float fM27472qa = c7047y.m27472qa();
        if (TextUtils.equals(strM27443yz, AtomString.ATOM_EXT_fixed)) {
            f = Math.min(fM27489y, f);
            if (TextUtils.equals(strM27395td, "auto")) {
                f3 = m52922a(c7047y, f - fM27467lg, f2 - fM27472qa).f49344a;
                fM27460g = f3 + fM27472qa;
            }
        } else if (TextUtils.equals(strM27443yz, "auto")) {
            t tVarM52922a = m52922a(c7047y, f - fM27467lg, f2 - fM27472qa);
            f = tVarM52922a.f49345vf + fM27467lg;
            if (TextUtils.equals(strM27395td, "auto")) {
                f3 = tVarM52922a.f49344a;
                fM27460g = f3 + fM27472qa;
            }
        } else if (!TextUtils.equals(strM27443yz, AtomString.ATOM_EXT_flex)) {
            f = fM27489y;
        } else if (TextUtils.equals(strM27395td, "auto")) {
            f3 = m52922a(c7047y, f - fM27467lg, f2 - fM27472qa).f49344a;
            fM27460g = f3 + fM27472qa;
        }
        if (TextUtils.equals(strM27395td, "scale")) {
            float fRound = Math.round((f - fM27465ju) / fM27460g) + fM27461h;
            if (fRound > f2) {
                f = Math.round((f2 - fM27461h) * fM27460g) + fM27465ju;
            } else {
                f2 = fRound;
            }
        } else if (TextUtils.equals(strM27395td, AtomString.ATOM_EXT_fixed)) {
            f2 = Math.min(fM27460g + fM27461h, f2);
        } else if (!TextUtils.equals(strM27395td, AtomString.ATOM_EXT_flex)) {
            f2 = fM27460g;
        }
        t tVar = new t();
        tVar.f49345vf = f;
        tVar.f49344a = f2;
        return tVar;
    }

    /* JADX INFO: renamed from: a */
    public t m52922a(C7047y c7047y, float f, float f2) {
        t tVar = new t();
        if (c7047y.m27459fo().m27112i() == null) {
            return tVar;
        }
        t tVarM52910i = m52910i(c7047y, f, f2);
        float f3 = tVarM52910i.f49345vf;
        float f4 = tVarM52910i.f49344a;
        tVar.f49345vf = Math.min(f3, f);
        tVar.f49344a = Math.min(f4, f2);
        return tVar;
    }

    /* JADX INFO: renamed from: i */
    private t m52910i(C7047y c7047y, float f, float f2) {
        String str = c7047y.m27473t() + "_" + f + "_" + f2;
        if (this.f49335t.containsKey(str)) {
            return this.f49335t.get(str);
        }
        t tVarM52921w = m52921w(c7047y, f, f2);
        this.f49335t.put(str, tVarM52921w);
        return tVarM52921w;
    }

    /* JADX INFO: renamed from: w */
    private t m52921w(C7047y c7047y, float f, float f2) {
        C7046w c7046wM27112i = c7047y.m27459fo().m27112i();
        float fM27323jq = c7046wM27112i.m27323jq();
        int iM27327jr = c7046wM27112i.m27327jr();
        double dM27320if = c7046wM27112i.m27320if();
        int iM27360o = c7046wM27112i.m27360o();
        boolean zM27333k = c7046wM27112i.m27333k();
        boolean zM27403u = c7046wM27112i.m27403u();
        int iM27257bp = c7046wM27112i.m27257bp();
        a aVar = new a();
        aVar.f49343vf = fM27323jq;
        aVar.f49339a = iM27327jr;
        aVar.f49342t = iM27360o;
        aVar.f49340dt = dM27320if;
        aVar.f49341i = f;
        return m52915vf(c7047y.m27459fo().m27107a(), aVar, zM27333k, zM27403u, iM27257bp, c7047y);
    }

    /* JADX INFO: renamed from: vf */
    private t m52915vf(String str, a aVar, boolean z, boolean z2, int i, C7047y c7047y) {
        return C10839z.m52971vf(str, c7047y.m27459fo().getType(), a.m52929vf(aVar).toString(), z, z2, i, c7047y, this.f49333i, this.f49337w, this.f49334mj, this.f49338y, this.f49332g);
    }

    /* JADX INFO: renamed from: t */
    public t m52924t(C7047y c7047y, float f, float f2) {
        if (c7047y == null) {
            return null;
        }
        t tVarM52925vf = m52925vf(c7047y);
        if (tVarM52925vf != null && (tVarM52925vf.f49345vf != 0.0f || tVarM52925vf.f49344a != 0.0f)) {
            return tVarM52925vf;
        }
        t tVarM52923dt = m52923dt(c7047y, f, f2);
        m52916vf(c7047y, tVarM52923dt);
        return tVarM52923dt;
    }

    /* JADX INFO: renamed from: dt */
    public t m52923dt(C7047y c7047y, float f, float f2) {
        float fMin;
        t tVar = new t();
        float f3 = 0.0f;
        if (f2 <= 0.0f || f <= 0.0f) {
            tVar.f49345vf = 0.0f;
            tVar.f49344a = 0.0f;
            return tVar;
        }
        if (c7047y.m27464jq()) {
            return m52926vf(c7047y, f, f2);
        }
        float fM27489y = c7047y.m27489y();
        float fM27460g = c7047y.m27460g();
        float fM27467lg = c7047y.m27467lg();
        float fM27472qa = c7047y.m27472qa();
        C7046w c7046wM27112i = c7047y.m27459fo().m27112i();
        String strM27443yz = c7046wM27112i.m27443yz();
        String strM27395td = c7046wM27112i.m27395td();
        float fMin2 = ((TextUtils.equals(strM27443yz, AtomString.ATOM_EXT_flex) || TextUtils.equals(strM27443yz, "auto")) ? f : Math.min(fM27489y, f)) - fM27467lg;
        if (TextUtils.equals(strM27395td, "scale")) {
            fMin = Math.round(fMin2 / fM27460g) + fM27472qa;
            if (fMin > f2) {
                fMin2 = Math.round((f2 - fM27472qa) * fM27460g);
            }
        } else {
            fMin = (TextUtils.equals(strM27395td, "auto") || TextUtils.equals(strM27395td, AtomString.ATOM_EXT_flex)) ? f2 : Math.min(fM27460g, f2);
        }
        float f4 = fMin - fM27472qa;
        List<List<C7047y>> listM27455cz = c7047y.m27455cz();
        Iterator<List<C7047y>> it = listM27455cz.iterator();
        float fMax = 0.0f;
        float fMax2 = 0.0f;
        while (it.hasNext()) {
            Iterator<List<C7047y>> it2 = it;
            List<C7047y> next = it.next();
            t tVar2 = tVar;
            t tVarM52905a = m52905a(next, fMin2, f4);
            if (m52907a(next)) {
                f3 += 1.0f;
            } else {
                fMax = Math.max(fMax, tVarM52905a.f49345vf);
            }
            float f5 = f3;
            if (c7047y.m27459fo().getType().equals("carousel")) {
                fMax2 = Math.max(c7047y.m27460g(), tVarM52905a.f49344a);
            } else {
                fMax2 += tVarM52905a.f49344a;
            }
            tVar = tVar2;
            it = it2;
            f3 = f5;
        }
        t tVar3 = tVar;
        if (TextUtils.equals(strM27443yz, "auto")) {
            if (f3 == listM27455cz.size()) {
                fMin2 = f;
            } else {
                for (List<C7047y> list : listM27455cz) {
                    m52913t(list);
                    m52905a(list, fMax, f4);
                }
                fMin2 = fMax;
            }
        }
        if (TextUtils.equals(strM27395td, "auto")) {
            if (fMax2 <= f2) {
                f4 = fMax2;
            } else {
                m52917vf(listM27455cz, fMin2, f4);
            }
        } else if ((TextUtils.equals(strM27395td, AtomString.ATOM_EXT_fixed) || TextUtils.equals(strM27395td, AtomString.ATOM_EXT_flex)) && f4 < fMax2) {
            m52917vf(listM27455cz, fMin2, f4);
        }
        tVar3.f49345vf = Math.min(fMin2 + fM27467lg, f);
        tVar3.f49344a = Math.min(f4 + fM27472qa, f2);
        return tVar3;
    }

    /* JADX INFO: renamed from: vf */
    private void m52917vf(List<List<C7047y>> list, float f, float f2) {
        if (list == null || list.size() <= 0) {
            return;
        }
        Iterator<List<C7047y>> it = list.iterator();
        boolean z = false;
        while (it.hasNext()) {
            if (m52920vf(it.next(), false)) {
                z = true;
            }
        }
        ArrayList arrayList = new ArrayList();
        for (List<C7047y> list2 : list) {
            vf vfVar = new vf();
            boolean zM52920vf = m52920vf(list2, !z);
            vfVar.f49348vf = zM52920vf ? 1.0f : m52905a(list2, f, f2).f49344a;
            vfVar.f49346a = !zM52920vf;
            arrayList.add(vfVar);
        }
        List<vf> listM52933vf = C10831fo.m52933vf(f2, arrayList);
        for (int i = 0; i < list.size(); i++) {
            if (((vf) arrayList.get(i)).f49348vf != listM52933vf.get(i).f49348vf) {
                List<C7047y> list3 = list.get(i);
                m52913t(list3);
                m52905a(list3, f, listM52933vf.get(i).f49348vf);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private boolean m52907a(List<C7047y> list) {
        List<List<C7047y>> listM27455cz;
        Iterator<C7047y> it = list.iterator();
        while (it.hasNext()) {
            if (TextUtils.equals(it.next().m27459fo().m27112i().m27443yz(), AtomString.ATOM_EXT_flex)) {
                return true;
            }
        }
        while (true) {
            boolean z = false;
            for (C7047y c7047y : list) {
                if (TextUtils.equals(c7047y.m27459fo().m27112i().m27443yz(), "auto") && (listM27455cz = c7047y.m27455cz()) != null) {
                    int i = 0;
                    for (List<C7047y> list2 : listM27455cz) {
                        i++;
                        if (!m52907a(list2)) {
                            break;
                        }
                        if (i == list2.size()) {
                            z = true;
                        }
                    }
                }
            }
            return z;
        }
    }

    /* JADX INFO: renamed from: a */
    private t m52905a(List<C7047y> list, float f, float f2) {
        t tVarM52927vf = m52927vf(list);
        if (tVarM52927vf != null && (tVarM52927vf.f49345vf != 0.0f || tVarM52927vf.f49344a != 0.0f)) {
            return tVarM52927vf;
        }
        t tVarM52912t = m52912t(list, f, f2);
        m52919vf(list, tVarM52912t);
        return tVarM52912t;
    }

    /* JADX INFO: renamed from: t */
    private t m52912t(List<C7047y> list, float f, float f2) {
        float fMax;
        m52908dt(list);
        t tVar = new t();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (C7047y c7047y : list) {
            C7046w c7046wM27112i = c7047y.m27459fo().m27112i();
            if (c7046wM27112i.m27254au() == 1 || c7046wM27112i.m27254au() == 2) {
                arrayList.add(c7047y);
            }
            if (c7046wM27112i.m27254au() != 1 && c7046wM27112i.m27254au() != 2) {
                arrayList2.add(c7047y);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            m52924t((C7047y) it.next(), f, f2);
        }
        if (arrayList2.size() <= 0) {
            return tVar;
        }
        ArrayList arrayList3 = new ArrayList();
        Iterator<C7047y> it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            arrayList3.add(Float.valueOf(m52924t(it2.next(), f, f2).f49345vf));
        }
        ArrayList arrayList4 = new ArrayList();
        int i = 0;
        while (true) {
            if (i >= arrayList2.size()) {
                break;
            }
            C7047y c7047y2 = arrayList2.get(i);
            String strM27443yz = c7047y2.m27459fo().m27112i().m27443yz();
            float fM27489y = c7047y2.m27489y();
            boolean zEquals = TextUtils.equals(strM27443yz, AtomString.ATOM_EXT_flex);
            if (TextUtils.equals(strM27443yz, "auto")) {
                List<List<C7047y>> listM27455cz = c7047y2.m27455cz();
                if (listM27455cz == null || listM27455cz.size() <= 0) {
                    zEquals = false;
                } else {
                    Iterator<List<C7047y>> it3 = listM27455cz.iterator();
                    while (it3.hasNext()) {
                        if (m52907a(it3.next())) {
                            zEquals = true;
                            break;
                        }
                    }
                    zEquals = false;
                }
            }
            vf vfVar = new vf();
            if (!zEquals) {
                fM27489y = ((Float) arrayList3.get(i)).floatValue();
            }
            vfVar.f49348vf = fM27489y;
            vfVar.f49346a = !zEquals;
            if (zEquals) {
                fMax = ((Float) arrayList3.get(i)).floatValue();
            }
            vfVar.f49347t = fMax;
            arrayList4.add(vfVar);
            i++;
        }
        m52918vf(arrayList4, f, arrayList2);
        List<vf> listM52933vf = C10831fo.m52933vf(f, arrayList4);
        float f3 = 0.0f;
        for (int i2 = 0; i2 < arrayList2.size(); i2++) {
            f3 += listM52933vf.get(i2).f49348vf;
            if (((Float) arrayList3.get(i2)).floatValue() != listM52933vf.get(i2).f49348vf) {
                m52909dt(arrayList2.get(i2));
            }
        }
        Iterator<C7047y> it4 = arrayList2.iterator();
        int i3 = 0;
        boolean z = false;
        while (true) {
            if (!it4.hasNext()) {
                break;
            }
            i3++;
            if (!m52906a(it4.next())) {
                z = false;
                break;
            }
            if (i3 == arrayList2.size()) {
                z = true;
            }
        }
        fMax = z ? f2 : 0.0f;
        ArrayList arrayList5 = new ArrayList();
        for (int i4 = 0; i4 < arrayList2.size(); i4++) {
            C7047y c7047y3 = arrayList2.get(i4);
            t tVarM52924t = m52924t(c7047y3, listM52933vf.get(i4).f49348vf, f2);
            if (!m52906a(c7047y3)) {
                fMax = Math.max(fMax, tVarM52924t.f49344a);
            }
            arrayList5.add(tVarM52924t);
        }
        ArrayList arrayList6 = new ArrayList();
        Iterator it5 = arrayList5.iterator();
        while (it5.hasNext()) {
            arrayList6.add(Float.valueOf(((t) it5.next()).f49344a));
        }
        if (!z) {
            for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                C7047y c7047y4 = arrayList2.get(i5);
                if (m52906a(c7047y4) && ((Float) arrayList6.get(i5)).floatValue() != fMax) {
                    m52909dt(c7047y4);
                    m52924t(c7047y4, listM52933vf.get(i5).f49348vf, fMax);
                }
            }
        }
        tVar.f49345vf = f3;
        tVar.f49344a = fMax;
        return tVar;
    }

    /* JADX INFO: renamed from: a */
    private boolean m52906a(C7047y c7047y) {
        if (c7047y == null) {
            return false;
        }
        if (TextUtils.equals(c7047y.m27459fo().m27112i().m27395td(), AtomString.ATOM_EXT_flex)) {
            return true;
        }
        return m52914t(c7047y);
    }

    /* JADX INFO: renamed from: t */
    private boolean m52914t(C7047y c7047y) {
        List<List<C7047y>> listM27455cz;
        if (!c7047y.m27464jq() && TextUtils.equals(c7047y.m27459fo().m27112i().m27395td(), "auto") && (listM27455cz = c7047y.m27455cz()) != null && listM27455cz.size() > 0) {
            if (listM27455cz.size() == 1) {
                Iterator<C7047y> it = listM27455cz.get(0).iterator();
                while (it.hasNext()) {
                    if (!m52906a(it.next())) {
                        return false;
                    }
                }
                return true;
            }
            Iterator<List<C7047y>> it2 = listM27455cz.iterator();
            while (it2.hasNext()) {
                if (m52920vf(it2.next(), true)) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: vf */
    private boolean m52920vf(List<C7047y> list, boolean z) {
        for (C7047y c7047y : list) {
            C7046w c7046wM27112i = c7047y.m27459fo().m27112i();
            String strM27395td = c7046wM27112i.m27395td();
            if (TextUtils.equals(strM27395td, AtomString.ATOM_EXT_flex) || (z && ((TextUtils.equals(c7046wM27112i.m27443yz(), AtomString.ATOM_EXT_flex) && TextUtils.equals(c7046wM27112i.m27395td(), "scale") && C7042i.f28588vf.get(c7047y.m27459fo().getType()).intValue() == 7) || TextUtils.equals(strM27395td, AtomString.ATOM_EXT_flex)))) {
                return true;
            }
        }
        Iterator<C7047y> it = list.iterator();
        while (it.hasNext()) {
            if (m52914t(it.next())) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: vf */
    private void m52918vf(List<vf> list, float f, List<C7047y> list2) {
        float f2 = 0.0f;
        for (vf vfVar : list) {
            if (vfVar.f49346a) {
                f2 += vfVar.f49348vf;
            }
        }
        if (f2 > f) {
            int i = 0;
            for (int i2 = 0; i2 < list2.size(); i2++) {
                if (list.get(i2).f49346a && list2.get(i2).m27454cp()) {
                    i++;
                }
            }
            if (i > 0) {
                float fCeil = (float) (Math.ceil(((f2 - f) / i) * 1000.0f) / 1000.0d);
                for (int i3 = 0; i3 < list2.size(); i3++) {
                    vf vfVar2 = list.get(i3);
                    if (vfVar2.f49346a && list2.get(i3).m27454cp()) {
                        vfVar2.f49348vf -= fCeil;
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m52928vf() {
        this.f49335t.clear();
        this.f49336vf.clear();
        this.f49330a.clear();
    }

    /* JADX INFO: renamed from: vf */
    public t m52925vf(C7047y c7047y) {
        return this.f49336vf.get(m52911i(c7047y));
    }

    /* JADX INFO: renamed from: vf */
    public t m52927vf(List<C7047y> list) {
        return this.f49330a.get(m52908dt(list));
    }

    /* JADX INFO: renamed from: dt */
    private void m52909dt(C7047y c7047y) {
        this.f49336vf.remove(m52911i(c7047y));
        List<List<C7047y>> listM27455cz = c7047y.m27455cz();
        if (listM27455cz == null || listM27455cz.size() <= 0) {
            return;
        }
        Iterator<List<C7047y>> it = listM27455cz.iterator();
        while (it.hasNext()) {
            m52913t(it.next());
        }
    }

    /* JADX INFO: renamed from: t */
    private void m52913t(List<C7047y> list) {
        if (list == null || list.size() <= 0) {
            return;
        }
        this.f49330a.remove(m52908dt(list));
        Iterator<C7047y> it = list.iterator();
        while (it.hasNext()) {
            m52909dt(it.next());
        }
    }

    /* JADX INFO: renamed from: i */
    private String m52911i(C7047y c7047y) {
        return c7047y.m27473t();
    }

    /* JADX INFO: renamed from: dt */
    private String m52908dt(List<C7047y> list) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < list.size(); i++) {
            String strM27473t = list.get(i).m27473t();
            if (i < list.size() - 1) {
                sb.append(strM27473t);
                sb.append("-");
            } else {
                sb.append(strM27473t);
            }
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: vf */
    private void m52916vf(C7047y c7047y, t tVar) {
        this.f49336vf.put(m52911i(c7047y), tVar);
    }

    /* JADX INFO: renamed from: vf */
    private void m52919vf(List<C7047y> list, t tVar) {
        this.f49330a.put(m52908dt(list), tVar);
    }

    /* JADX INFO: renamed from: com.byazt.xt.a$t */
    @InterfaceC10114vf(m49241vf = {0, 1, 313, 1085})
    public static class t {

        /* JADX INFO: renamed from: a */
        public float f49344a;

        /* JADX INFO: renamed from: vf */
        public float f49345vf;

        public t() {
        }

        public t(float f, float f2) {
            this.f49345vf = f;
            this.f49344a = f2;
        }

        public String toString() {
            return "UnitSize{width=" + this.f49345vf + ", height=" + this.f49344a + DinamicTokenizer.TokenRBR;
        }
    }

    /* JADX INFO: renamed from: com.byazt.xt.a$a */
    @InterfaceC10114vf(m49241vf = {0, 1, 313, MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_DECODER_OPENED_TIME})
    public static class a {

        /* JADX INFO: renamed from: a */
        public int f49339a;

        /* JADX INFO: renamed from: dt */
        public double f49340dt;

        /* JADX INFO: renamed from: i */
        public float f49341i;

        /* JADX INFO: renamed from: t */
        public int f49342t;

        /* JADX INFO: renamed from: vf */
        public float f49343vf;

        /* JADX INFO: renamed from: vf */
        public static JSONObject m52929vf(a aVar) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("fontSize", aVar.f49343vf);
                jSONObject.put(AtomString.ATOM_EXT_letterSpacing, aVar.f49339a);
                jSONObject.put("lineHeight", aVar.f49340dt);
                jSONObject.put("maxWidth", aVar.f49341i);
                jSONObject.put("fontWeight", aVar.f49342t);
            } catch (JSONException e) {
                C8826qa.m41139vf(e);
            }
            return jSONObject;
        }
    }

    /* JADX INFO: renamed from: com.byazt.xt.a$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 313, 108})
    public static class vf implements Cloneable {

        /* JADX INFO: renamed from: a */
        public boolean f49346a;

        /* JADX INFO: renamed from: t */
        public float f49347t;

        /* JADX INFO: renamed from: vf */
        public float f49348vf;

        public Object clone() {
            try {
                return (vf) super.clone();
            } catch (CloneNotSupportedException e) {
                C8826qa.m41139vf(e);
                return null;
            }
        }
    }
}
