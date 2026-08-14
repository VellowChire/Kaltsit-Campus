package com.anythink.core.p109c;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import android.util.Pair;
import com.anythink.core.api.ATAdRealTimeFilter;
import com.anythink.core.api.ATCustomRange;
import com.anythink.core.api.ATSDK;
import com.anythink.core.api.AdError;
import com.anythink.core.api.ErrorCode;
import com.anythink.core.api.bridge.ATBaseAdAdapter;
import com.anythink.core.common.C4520a;
import com.anythink.core.common.C4600h;
import com.anythink.core.common.C4600h.a;
import com.anythink.core.common.C4808j;
import com.anythink.core.common.p117d.C4553c;
import com.anythink.core.common.p117d.C4561k;
import com.anythink.core.common.p117d.C4569s;
import com.anythink.core.common.p121h.C4601a;
import com.anythink.core.common.p121h.C4605ad;
import com.anythink.core.common.p121h.C4613al;
import com.anythink.core.common.p121h.C4619ar;
import com.anythink.core.common.p121h.C4625ax;
import com.anythink.core.common.p121h.C4652bx;
import com.anythink.core.common.p121h.C4653by;
import com.anythink.core.common.p121h.C4655c;
import com.anythink.core.common.p121h.C4668j;
import com.anythink.core.common.p121h.C4672n;
import com.anythink.core.common.p190t.C5129d;
import com.anythink.core.common.p190t.InterfaceRunnableC5127b;
import com.anythink.core.common.p191u.C5160f;
import com.anythink.core.common.p202v.AbstractC5181b;
import com.anythink.core.common.p202v.C5177ah;
import com.anythink.core.common.p202v.C5178ai;
import com.anythink.core.common.p202v.C5190d;
import com.anythink.core.common.p202v.C5197k;
import com.anythink.core.common.p202v.C5201o;
import com.anythink.core.common.p202v.C5202p;
import com.anythink.core.common.p202v.p204b.C5185d;
import com.anythink.core.common.p205w.p206a.C5215a;
import com.anythink.core.common.p205w.p206a.p207a.C5219d;
import com.anythink.core.common.p205w.p206a.p208b.InterfaceC5224d;
import com.anythink.core.p102a.C4441c;
import com.anythink.core.p109c.p111b.InterfaceC4506b;
import com.anythink.core.p109c.p113d.C4515c;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: com.anythink.core.c.b */
/* JADX INFO: loaded from: classes2.dex */
public class C4504b extends AbstractC5181b implements C4808j.b {

    /* JADX INFO: renamed from: a */
    public static final String f10744a = "b";

    /* JADX INFO: renamed from: d */
    protected C4600h f10747d;

    /* JADX INFO: renamed from: e */
    protected long f10748e;

    /* JADX INFO: renamed from: g */
    private String f10750g;

    /* JADX INFO: renamed from: h */
    private C4808j.a f10751h;

    /* JADX INFO: renamed from: i */
    private String f10752i;

    /* JADX INFO: renamed from: j */
    private long f10753j;

    /* JADX INFO: renamed from: k */
    private boolean f10754k;

    /* JADX INFO: renamed from: l */
    private C4601a f10755l;

    /* JADX INFO: renamed from: m */
    private Map<Integer, AbstractC4512d> f10756m;

    /* JADX INFO: renamed from: n */
    private long f10757n;

    /* JADX INFO: renamed from: o */
    private long f10758o;

    /* JADX INFO: renamed from: p */
    private List<C4652bx> f10759p;

    /* JADX INFO: renamed from: r */
    private InterfaceRunnableC5127b f10761r;

    /* JADX INFO: renamed from: s */
    private List<C4652bx> f10762s;

    /* JADX INFO: renamed from: b */
    Map<String, C4672n> f10745b = new ConcurrentHashMap(3);

    /* JADX INFO: renamed from: c */
    InterfaceRunnableC5127b f10746c = new InterfaceRunnableC5127b() { // from class: com.anythink.core.c.b.1
        @Override // java.lang.Runnable
        public final void run() {
            C5185d.m14395a().m14404a(new Runnable() { // from class: com.anythink.core.c.b.1.1
                @Override // java.lang.Runnable
                public final void run() {
                    C4504b.this.m7610f();
                }
            });
        }
    };

    /* JADX INFO: renamed from: q */
    private boolean f10760q = false;

    /* JADX INFO: renamed from: f */
    C4600h.b f10749f = new C4600h.b() { // from class: com.anythink.core.c.b.4
        @Override // com.anythink.core.common.C4600h.b
        /* JADX INFO: renamed from: a */
        public final void mo7618a(AbstractC4512d abstractC4512d, int i) {
            C4504b.m7592a(C4504b.this, abstractC4512d, i);
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public synchronized void m7610f() {
        try {
            C4808j.a aVar = this.f10751h;
            if (aVar != null) {
                aVar.mo8467a(this.f10752i);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public synchronized void m7611g() {
        try {
            if (this.f10760q) {
                this.f10760q = false;
                List<C4652bx> list = this.f10759p;
                if (list != null && list.size() != 0) {
                    ArrayList arrayList = new ArrayList(this.f10759p);
                    this.f10759p.clear();
                    C4808j.a aVar = this.f10751h;
                    if (aVar != null) {
                        aVar.mo8468a(this.f10752i, arrayList, new ArrayList(1), false);
                    }
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public C4504b(C4601a c4601a) {
        this.f10755l = c4601a;
        this.f10750g = c4601a.f12358e;
        this.f10752i = c4601a.f12357d;
        this.f10753j = c4601a.f12360g;
        this.f10747d = c4601a.f12351F;
        List<C4652bx> list = c4601a.f12363j;
        int size = list.size();
        List<C4652bx> listM14941a = c4601a.f12378y.m14941a();
        if (listM14941a.size() > 0) {
            this.f10755l.f12379z = listM14941a.size() + size;
        } else {
            this.f10755l.f12379z = size;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = null;
        ArrayList arrayList4 = null;
        ArrayList arrayList5 = null;
        for (int i = 0; i < size; i++) {
            C4652bx c4652bx = list.get(i);
            if (c4652bx.m9830y() == 1 || c4652bx.m9830y() == 3) {
                if (this.f10755l.f12350E == 1 && c4652bx.m9830y() == 3) {
                    arrayList3 = arrayList3 == null ? new ArrayList() : arrayList3;
                    arrayList3.add(c4652bx);
                } else {
                    arrayList.add(c4652bx);
                }
            } else if (c4652bx.m9830y() == 2) {
                arrayList4 = arrayList4 == null ? new ArrayList(size) : arrayList4;
                arrayList4.add(c4652bx);
            } else if (c4652bx.m9830y() == 6) {
                arrayList5 = arrayList5 == null ? new ArrayList(size) : arrayList5;
                arrayList5.add(c4652bx);
            } else if (c4652bx.m9830y() == 7) {
                arrayList2.add(c4652bx);
            }
        }
        this.f10756m = new HashMap(5);
        if (arrayList.size() > 0 || arrayList2.size() > 0) {
            this.f10756m.put(1, new C4508c(c4601a.m8818a(arrayList, arrayList2), list));
        }
        if (arrayList3 != null && arrayList3.size() > 0) {
            this.f10756m.put(3, new C4508c(c4601a.m8818a(arrayList3, null), list));
        }
        if (arrayList4 != null && arrayList4.size() > 0) {
            this.f10756m.put(2, new C4501a(c4601a.m8817a(arrayList4)));
        }
        if (arrayList5 == null || arrayList5.size() <= 0) {
            return;
        }
        this.f10756m.put(6, new C4518g(c4601a.m8819b(arrayList5)));
    }

    @Override // com.anythink.core.common.C4808j.b
    /* JADX INFO: renamed from: a */
    public final void mo7614a(boolean z) {
        this.f10754k = z;
    }

    @Override // com.anythink.core.common.p202v.AbstractC5181b
    /* JADX INFO: renamed from: e */
    public final void mo7616e() {
        m7605b(true);
        C4600h c4600h = this.f10747d;
        if (c4600h != null) {
            c4600h.m8807b();
        }
    }

    /* JADX INFO: renamed from: b */
    private void m7605b(boolean z) {
        ArrayList arrayList;
        C4808j.a aVar;
        try {
            ArrayList arrayList2 = new ArrayList();
            List<C4652bx> list = this.f10762s;
            if (list == null || list.isEmpty()) {
                arrayList = null;
            } else {
                synchronized (this) {
                    arrayList = new ArrayList(this.f10762s);
                    this.f10762s.clear();
                }
                if (arrayList.size() > 1) {
                    Collections.sort(arrayList, new Comparator<C4652bx>() { // from class: com.anythink.core.c.b.2
                        @Override // java.util.Comparator
                        public final /* synthetic */ int compare(C4652bx c4652bx, C4652bx c4652bx2) {
                            return C5197k.m14479a(c4652bx, c4652bx2);
                        }

                        /* JADX INFO: renamed from: a */
                        private static int m7617a(C4652bx c4652bx, C4652bx c4652bx2) {
                            return C5197k.m14479a(c4652bx, c4652bx2);
                        }
                    });
                }
            }
            boolean z2 = (arrayList == null || arrayList.isEmpty()) ? false : true;
            ATAdRealTimeFilter.RLFilterListener rLFilterListener = ATAdRealTimeFilter.getInstance().getRLFilterListener();
            if (rLFilterListener != null) {
                if (z2) {
                    for (int i = 0; i < arrayList.size(); i++) {
                        C4652bx c4652bx = (C4652bx) arrayList.get(i);
                        C4672n c4672nM10210ag = this.f10755l.f12372s.m10210ag();
                        C5177ah.m14337a(c4672nM10210ag, c4652bx, 0, false);
                        arrayList2.add(C4561k.m8136a(c4672nM10210ag, (ATBaseAdAdapter) null, 1));
                    }
                }
                C4569s.m8182b().m8294b(this.f10755l.f12358e, rLFilterListener.filterAdByBiddingResult(arrayList2, z));
            }
            if (!z2 || (aVar = this.f10751h) == null) {
                return;
            }
            aVar.mo8468a(this.f10752i, arrayList, new ArrayList(1), false);
        } catch (Throwable unused) {
        }
    }

    @Override // com.anythink.core.common.C4808j.b
    /* JADX INFO: renamed from: a */
    public final void mo7613a(C4808j.a aVar) {
        this.f10751h = aVar;
        C4600h c4600h = this.f10747d;
        long jM8808c = c4600h == null ? 0L : c4600h.m8808c();
        super.m14375a(this.f10753j + jM8808c);
        long j = this.f10755l.f12353H;
        if (j >= 0) {
            super.m14377b(j);
        }
        C4601a c4601a = this.f10755l;
        this.f10748e = c4601a.f12362i;
        C4619ar c4619ar = c4601a.f12356c;
        if (c4619ar.f12591j) {
            int i = c4619ar.f12589h;
            int iM15714bv = c4601a.f12367n.m9907a().m15714bv();
            if (iM15714bv > 0 && i > iM15714bv) {
                this.f10748e = i - iM15714bv;
            }
        }
        if (this.f10748e <= 0) {
            this.f10748e = 2000L;
        }
        this.f10748e += jM8808c;
        C5129d.m13894a().mo13889a(this.f10746c, this.f10748e, false);
        boolean z = this.f10755l.f12349D > 0;
        this.f10760q = z;
        if (z) {
            this.f10759p = Collections.synchronizedList(new ArrayList());
            this.f10761r = new AnonymousClass7();
            C5129d.m13894a().mo13889a(this.f10761r, this.f10755l.f12349D, false);
        }
        this.f10757n = System.currentTimeMillis();
        this.f10758o = SystemClock.elapsedRealtime();
        HashMap map = new HashMap(this.f10756m);
        C4600h c4600h2 = this.f10747d;
        if (c4600h2 != null) {
            c4600h2.m8804a(this.f10749f);
        }
        for (Map.Entry entry : map.entrySet()) {
            final Integer num = (Integer) entry.getKey();
            final AbstractC4512d abstractC4512d = (AbstractC4512d) entry.getValue();
            C5185d.m14395a().m14404a(new Runnable() { // from class: com.anythink.core.c.b.3
                @Override // java.lang.Runnable
                public final void run() {
                    AbstractC4512d abstractC4512d2 = abstractC4512d;
                    if (abstractC4512d2 != null) {
                        abstractC4512d2.m7655a(C4504b.this.f10748e);
                        abstractC4512d.mo7657a(C4504b.this.f10754k);
                        C4504b c4504b = C4504b.this;
                        C4600h c4600h3 = c4504b.f10747d;
                        if (c4600h3 != null) {
                            AbstractC4512d abstractC4512d3 = abstractC4512d;
                            int iIntValue = num.intValue();
                            if (abstractC4512d3 != null) {
                                c4600h3.new a(abstractC4512d3, iIntValue);
                                return;
                            }
                            return;
                        }
                        C4504b.m7592a(c4504b, abstractC4512d, num.intValue());
                    }
                }
            });
        }
    }

    /* JADX INFO: renamed from: com.anythink.core.c.b$5, reason: invalid class name */
    public class AnonymousClass5 implements InterfaceC4506b {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ int f10770a;

        public AnonymousClass5(int i) {
            this.f10770a = i;
        }

        @Override // com.anythink.core.p109c.p111b.InterfaceC4506b
        /* JADX INFO: renamed from: a */
        public final void mo7619a(C4652bx c4652bx, ATBaseAdAdapter aTBaseAdAdapter) {
            C4504b.m7593a(C4504b.this, c4652bx, aTBaseAdAdapter);
        }

        @Override // com.anythink.core.p109c.p111b.InterfaceC4506b
        /* JADX INFO: renamed from: a */
        public final void mo7620a(List<C4652bx> list, List<C4652bx> list2) {
            C4504b.this.m7604b(Integer.valueOf(this.f10770a), list, list2);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m7595a(AbstractC4512d abstractC4512d, int i) {
        abstractC4512d.mo7584a(new AnonymousClass5(i));
    }

    /* JADX INFO: renamed from: a */
    private void m7601a(List<C4652bx> list) {
        Pair<ATCustomRange.CustomContentListener, List<ATCustomRange.RangeObject>> adCustomContentInfo;
        try {
            if (list.isEmpty()) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < list.size(); i++) {
                C4652bx c4652bx = list.get(i);
                if (c4652bx != null && c4652bx.m9795n() == 2) {
                    arrayList.add(c4652bx);
                }
            }
            if (arrayList.isEmpty() || (adCustomContentInfo = ATCustomRange.getInstance().getAdCustomContentInfo(this.f10755l.f12358e)) == null) {
                return;
            }
            ATCustomRange.CustomContentListener customContentListener = (ATCustomRange.CustomContentListener) adCustomContentInfo.first;
            List list2 = (List) adCustomContentInfo.second;
            if (customContentListener == null || list2 == null) {
                return;
            }
            ArrayList arrayList2 = new ArrayList();
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                C4652bx c4652bx2 = (C4652bx) arrayList.get(i2);
                double dM14603a = C5201o.m14603a(c4652bx2);
                String strM9576G = c4652bx2.m9576G();
                ATCustomRange.RangeObject rangeObject = new ATCustomRange.RangeObject(dM14603a);
                rangeObject.setAdSourceId(strM9576G);
                rangeObject.setTag(new Object());
                arrayList2.add(rangeObject);
            }
            for (int i3 = 0; i3 < list2.size(); i3++) {
                ATCustomRange.RangeObject rangeObject2 = (ATCustomRange.RangeObject) list2.get(i3);
                if (rangeObject2 != null) {
                    rangeObject2.setTag(null);
                }
            }
            arrayList2.addAll(list2);
            Collections.sort(arrayList2, new Comparator<ATCustomRange.RangeObject>() { // from class: com.anythink.core.c.b.6
                @Override // java.util.Comparator
                public final /* synthetic */ int compare(ATCustomRange.RangeObject rangeObject3, ATCustomRange.RangeObject rangeObject4) {
                    return Double.compare(rangeObject4.getCustomMsg(), rangeObject3.getCustomMsg());
                }

                /* JADX INFO: renamed from: a */
                private static int m7621a(ATCustomRange.RangeObject rangeObject3, ATCustomRange.RangeObject rangeObject4) {
                    return Double.compare(rangeObject4.getCustomMsg(), rangeObject3.getCustomMsg());
                }
            });
            for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                ATCustomRange.RangeObject rangeObject3 = (ATCustomRange.RangeObject) arrayList2.get(i4);
                if (rangeObject3.getTag() != null) {
                    rangeObject3.setTag(null);
                    rangeObject3.setCustomMsg(0.0d);
                }
            }
            customContentListener.callBackResult(arrayList2);
        } catch (Throwable th) {
            if (ATSDK.isNetworkLogDebug()) {
                Log.e("anythink", "handleCustomContent: error", th);
            }
        }
    }

    /* JADX INFO: renamed from: c */
    private void m7607c(long j) {
        C4601a c4601a = this.f10755l;
        this.f10748e = c4601a.f12362i;
        C4619ar c4619ar = c4601a.f12356c;
        if (c4619ar.f12591j) {
            int i = c4619ar.f12589h;
            int iM15714bv = c4601a.f12367n.m9907a().m15714bv();
            if (iM15714bv > 0 && i > iM15714bv) {
                this.f10748e = i - iM15714bv;
            }
        }
        if (this.f10748e <= 0) {
            this.f10748e = 2000L;
        }
        this.f10748e += j;
        C5129d.m13894a().mo13889a(this.f10746c, this.f10748e, false);
    }

    /* JADX INFO: renamed from: h */
    private void m7612h() {
        boolean z = this.f10755l.f12349D > 0;
        this.f10760q = z;
        if (z) {
            this.f10759p = Collections.synchronizedList(new ArrayList());
            this.f10761r = new AnonymousClass7();
            C5129d.m13894a().mo13889a(this.f10761r, this.f10755l.f12349D, false);
        }
    }

    /* JADX INFO: renamed from: com.anythink.core.c.b$7, reason: invalid class name */
    public class AnonymousClass7 implements InterfaceRunnableC5127b {
        public AnonymousClass7() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            C5185d.m14395a().m14404a(new Runnable() { // from class: com.anythink.core.c.b.7.1
                @Override // java.lang.Runnable
                public final void run() {
                    C4504b.this.m7611g();
                }
            });
        }
    }

    /* JADX INFO: renamed from: a */
    private boolean m7602a(Integer num) {
        AbstractC4512d abstractC4512d = this.f10756m.get(num);
        if (abstractC4512d != null && abstractC4512d.m7660c()) {
            this.f10756m.remove(num);
        }
        if (this.f10756m.size() != 0) {
            return false;
        }
        m14374a();
        C5129d.m13894a().mo13887a(this.f10746c);
        this.f10760q = false;
        if (this.f10761r != null) {
            C5129d.m13894a().mo13887a(this.f10761r);
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public synchronized void m7604b(Integer num, List<C4652bx> list, List<C4652bx> list2) {
        m7599a(num, list, list2);
    }

    @Override // com.anythink.core.common.p202v.AbstractC5181b
    /* JADX INFO: renamed from: d */
    public final void mo7615d() {
        HashMap map;
        synchronized (this) {
            map = new HashMap(this.f10756m);
        }
        Iterator it = map.entrySet().iterator();
        while (it.hasNext()) {
            AbstractC4512d abstractC4512d = (AbstractC4512d) ((Map.Entry) it.next()).getValue();
            if (abstractC4512d != null) {
                abstractC4512d.mo7583a();
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private void m7600a(String str, C4652bx c4652bx, boolean z) {
        if (c4652bx.m9832z() == 2) {
            C4653by c4653byM7792a = C4520a.m7776a().m7792a(str, c4652bx);
            C4605ad c4605adM9612Y = c4652bx.m9612Y();
            int iM10040d = 0;
            C4655c c4655cM10038b = null;
            if (c4653byM7792a != null) {
                C4668j c4668jM9836a = c4653byM7792a.m9836a((C4605ad) null);
                c4655cM10038b = c4668jM9836a.m10038b();
                iM10040d = c4668jM9836a.m10040d();
            }
            if (c4655cM10038b == null || iM10040d < c4652bx.m9641aG()) {
                return;
            }
            try {
                double dM14603a = C5201o.m14603a(c4655cM10038b.m9859e().getUnitGroupInfo());
                if (C5197k.m14479a(c4652bx, c4655cM10038b.m9859e().getUnitGroupInfo()) < 0) {
                    c4652bx.m9628a(c4652bx, 2, c4652bx.m9566B(), 1);
                    return;
                }
                try {
                    C4652bx unitGroupInfo = c4655cM10038b.m9859e().getUnitGroupInfo();
                    String str2 = unitGroupInfo.m9612Y() != null ? unitGroupInfo.m9612Y().token : "";
                    if (c4605adM9612Y != null && !TextUtils.equals(c4605adM9612Y.token, str2)) {
                        C4515c.m7690a(c4605adM9612Y, new C4625ax(2, c4652bx, this.f10755l.f12372s, dM14603a), true, 26);
                    }
                } catch (Throwable th) {
                    th.printStackTrace();
                }
                c4652bx.m9628a(c4655cM10038b.m9859e().getUnitGroupInfo(), 1, c4652bx.m9566B(), z ? 1 : 0);
            } catch (Exception unused) {
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private void m7597a(C4652bx c4652bx, ATBaseAdAdapter aTBaseAdAdapter) {
        C4672n c4672nM10210ag;
        String internalNetworkSDKVersion;
        String strValueOf;
        try {
            c4672nM10210ag = this.f10755l.f12372s.m10210ag();
            try {
                C5177ah.m14337a(c4672nM10210ag, c4652bx, 0, false);
                c4672nM10210ag.m10306m(C5178ai.m14347a(c4652bx, (ATBaseAdAdapter) null));
                String str = "";
                if (aTBaseAdAdapter == null) {
                    strValueOf = "";
                } else {
                    try {
                        internalNetworkSDKVersion = aTBaseAdAdapter.getInternalNetworkSDKVersion();
                        try {
                            strValueOf = String.valueOf(aTBaseAdAdapter.internalBaseOnAdapterBridgeVersion());
                            str = internalNetworkSDKVersion;
                        } catch (Throwable unused) {
                        }
                    } catch (Throwable unused2) {
                        internalNetworkSDKVersion = "";
                    }
                }
                String str2 = strValueOf;
                internalNetworkSDKVersion = str;
                str = str2;
                c4652bx.f12970B = internalNetworkSDKVersion;
                c4652bx.f12971C = str;
                this.f10745b.put(c4652bx.m9576G(), c4672nM10210ag);
            } catch (Throwable unused3) {
            }
        } catch (Throwable unused4) {
            c4672nM10210ag = null;
        }
        if (c4652bx.m9830y() != 7 && aTBaseAdAdapter != null) {
            try {
                if (this.f10755l.f12356c.f12585d != null) {
                    C5177ah.m14334a(c4672nM10210ag);
                    this.f10755l.f12356c.f12585d.onAdSourceBiddingAttempt(c4672nM10210ag);
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        m7598a(c4672nM10210ag, (AdError) null, C5215a.b.f17884a, c4652bx);
        C5190d.m14431a().m14441a(c4672nM10210ag, c4652bx, 1);
    }

    /* JADX INFO: renamed from: a */
    private void m7596a(C4652bx c4652bx) {
        C4672n c4672n = this.f10745b.get(c4652bx.m9576G());
        if (c4672n != null) {
            AdError errorCode = ErrorCode.getErrorCode(ErrorCode.adSourceBidError, "", c4652bx.m9588M());
            C4553c c4553c = this.f10755l.f12356c.f12585d;
            if (c4553c != null) {
                c4553c.onAdSourceBiddingFail(c4672n, errorCode);
                this.f10745b.remove(c4652bx.m9576G());
            }
            m7598a(c4672n, errorCode, C5215a.b.f17886c, c4652bx);
        }
    }

    /* JADX INFO: renamed from: b */
    private void m7603b(C4652bx c4652bx) {
        C4672n c4672n = this.f10745b.get(c4652bx.m9576G());
        if (c4672n != null) {
            C5185d.m14395a().m14404a(new AnonymousClass9(c4672n, c4652bx));
        }
        C5190d.m14431a().m14441a(c4672n, c4652bx, 2);
    }

    /* JADX INFO: renamed from: com.anythink.core.c.b$9, reason: invalid class name */
    public class AnonymousClass9 implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ C4672n f10776a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ C4652bx f10777b;

        public AnonymousClass9(C4672n c4672n, C4652bx c4652bx) {
            this.f10776a = c4672n;
            this.f10777b = c4652bx;
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (C4504b.this.f10755l.f12356c.f12585d != null) {
                C4672n c4672n = this.f10776a;
                if (c4672n != null) {
                    C5177ah.m14337a(c4672n, this.f10777b, 0, false);
                    C4504b.this.f10755l.f12356c.f12585d.onAdSourceBiddingFilled(this.f10776a);
                }
                C4504b.this.f10745b.remove(this.f10777b.m9576G());
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private void m7598a(C4672n c4672n, AdError adError, int i, C4652bx c4652bx) {
        String platformCode;
        String platformMSG;
        if (c4672n == null) {
            return;
        }
        InterfaceC5224d interfaceC5224d = (InterfaceC5224d) C5219d.m14794a(c4672n.m9532aO(), InterfaceC5224d.class);
        if (interfaceC5224d != null) {
            if (adError == null) {
                platformCode = "";
                platformMSG = "";
            } else {
                platformCode = adError.getPlatformCode();
                platformMSG = adError.getPlatformMSG();
            }
            C4613al c4613alM9002a = C4613al.m9002a(c4672n, platformCode, platformMSG, i);
            c4613alM9002a.m9006a(adError != null);
            interfaceC5224d.mo14787a(c4613alM9002a);
        }
        C4601a c4601a = this.f10755l;
        Context contextM8317g = c4601a != null ? c4601a.f12355b : C4569s.m8182b().m8317g();
        C4441c.m7356a();
        if (i == C5215a.b.f17884a) {
            C4441c.m7360a(contextM8317g, c4652bx, c4672n.m9532aO());
        } else if (i == C5215a.b.f17886c) {
            C4441c.m7363b(contextM8317g, c4652bx, c4672n.m9532aO());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:119:0x0143 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x010a A[Catch: all -> 0x001f, TryCatch #1 {all -> 0x001f, blocks: (B:4:0x0009, B:6:0x0013, B:8:0x0019, B:11:0x0022, B:13:0x002c, B:15:0x003e, B:19:0x004c, B:22:0x0054, B:26:0x005e, B:30:0x0072, B:32:0x0091, B:33:0x009d, B:34:0x00a8, B:38:0x00b0, B:54:0x0143, B:42:0x00ed, B:44:0x00fc, B:46:0x0106, B:48:0x010d, B:50:0x011e, B:52:0x0132, B:53:0x013e, B:47:0x010a, B:55:0x0147, B:56:0x014a, B:58:0x016a, B:60:0x0170, B:62:0x0174, B:63:0x0177, B:64:0x017a, B:66:0x0180, B:70:0x0188, B:72:0x0192, B:74:0x0196, B:76:0x019f, B:78:0x01a9, B:83:0x01b3, B:85:0x01b7, B:87:0x01bd, B:88:0x01c7, B:90:0x01cb, B:93:0x01d3, B:94:0x01d9, B:96:0x01df, B:97:0x01e7, B:99:0x01eb, B:101:0x01f2, B:103:0x01f6, B:104:0x01f9), top: B:112:0x0009 }] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x011e A[Catch: all -> 0x001f, TryCatch #1 {all -> 0x001f, blocks: (B:4:0x0009, B:6:0x0013, B:8:0x0019, B:11:0x0022, B:13:0x002c, B:15:0x003e, B:19:0x004c, B:22:0x0054, B:26:0x005e, B:30:0x0072, B:32:0x0091, B:33:0x009d, B:34:0x00a8, B:38:0x00b0, B:54:0x0143, B:42:0x00ed, B:44:0x00fc, B:46:0x0106, B:48:0x010d, B:50:0x011e, B:52:0x0132, B:53:0x013e, B:47:0x010a, B:55:0x0147, B:56:0x014a, B:58:0x016a, B:60:0x0170, B:62:0x0174, B:63:0x0177, B:64:0x017a, B:66:0x0180, B:70:0x0188, B:72:0x0192, B:74:0x0196, B:76:0x019f, B:78:0x01a9, B:83:0x01b3, B:85:0x01b7, B:87:0x01bd, B:88:0x01c7, B:90:0x01cb, B:93:0x01d3, B:94:0x01d9, B:96:0x01df, B:97:0x01e7, B:99:0x01eb, B:101:0x01f2, B:103:0x01f6, B:104:0x01f9), top: B:112:0x0009 }] */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private synchronized void m7599a(Integer num, List<C4652bx> list, List<C4652bx> list2) {
        boolean z;
        C4672n c4672n;
        try {
            AbstractC4512d abstractC4512d = this.f10756m.get(num);
            if (abstractC4512d != null && abstractC4512d.m7660c()) {
                this.f10756m.remove(num);
            }
            if (this.f10756m.size() == 0) {
                m14374a();
                C5129d.m13894a().mo13887a(this.f10746c);
                this.f10760q = false;
                if (this.f10761r != null) {
                    C5129d.m13894a().mo13887a(this.f10761r);
                }
                z = true;
            } else {
                z = false;
            }
            int size = list != null ? list.size() : 0;
            int size2 = list2 != null ? list2.size() : 0;
            if (size > 0 || size2 > 0) {
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                if (size > 0) {
                    for (int i = 0; i < size; i++) {
                        C4652bx c4652bx = list.get(i);
                        m7600a(this.f10750g, c4652bx, true);
                        arrayList.add(c4652bx);
                        arrayList3.add(c4652bx);
                        C4672n c4672n2 = this.f10745b.get(c4652bx.m9576G());
                        if (c4672n2 != null) {
                            C5185d.m14395a().m14404a(new AnonymousClass9(c4672n2, c4652bx));
                        }
                        C5190d.m14431a().m14441a(c4672n2, c4652bx, 2);
                    }
                    list.clear();
                }
                if (size2 > 0) {
                    for (int i2 = 0; i2 < size2; i2++) {
                        C4652bx c4652bx2 = list2.get(i2);
                        if (c4652bx2 == null) {
                            try {
                                C5160f.m14180b("Bid Fail AdSource Object is null, currentSize:" + list2.size() + "\n" + C5202p.m14647a(new Throwable().getStackTrace()), "Bidding inner error", C4569s.m8182b().m8338r());
                            } catch (Throwable unused) {
                                m7600a(this.f10750g, c4652bx2, false);
                                if (C5201o.m14603a(c4652bx2) <= 0.0d) {
                                    arrayList2.add(c4652bx2);
                                    arrayList3.add(c4652bx2);
                                    c4672n = this.f10745b.get(c4652bx2.m9576G());
                                    if (c4672n == null) {
                                    }
                                }
                            }
                        } else {
                            m7600a(this.f10750g, c4652bx2, false);
                            if (C5201o.m14603a(c4652bx2) <= 0.0d && !TextUtils.isEmpty(c4652bx2.m9586L())) {
                                arrayList.add(c4652bx2);
                            } else {
                                arrayList2.add(c4652bx2);
                            }
                            arrayList3.add(c4652bx2);
                            c4672n = this.f10745b.get(c4652bx2.m9576G());
                            if (c4672n == null) {
                                AdError errorCode = ErrorCode.getErrorCode(ErrorCode.adSourceBidError, "", c4652bx2.m9588M());
                                C4553c c4553c = this.f10755l.f12356c.f12585d;
                                if (c4553c != null) {
                                    c4553c.onAdSourceBiddingFail(c4672n, errorCode);
                                    this.f10745b.remove(c4652bx2.m9576G());
                                }
                                m7598a(c4672n, errorCode, C5215a.b.f17886c, c4652bx2);
                            }
                        }
                    }
                    list2.clear();
                }
                C4672n c4672nM10210ag = this.f10755l.f12372s.m10210ag();
                long j = this.f10757n;
                long j2 = this.f10758o;
                C4601a c4601a = this.f10755l;
                C4515c.m7697a(c4672nM10210ag, arrayList3, j, j2, c4601a.f12373t, c4601a.f12359f);
                m7601a(arrayList);
                if (this.f10760q) {
                    if (arrayList.size() > 0) {
                        List<C4652bx> list3 = this.f10759p;
                        if (list3 != null) {
                            list3.addAll(arrayList);
                        }
                        arrayList.clear();
                    }
                    if (arrayList.size() == 0 && arrayList2.size() == 0) {
                        return;
                    }
                }
                boolean zM14378c = m14378c();
                if (this.f10755l.f12352G) {
                    if (this.f10762s == null) {
                        this.f10762s = new ArrayList();
                    }
                    if (!zM14378c) {
                        this.f10762s.addAll(arrayList);
                        arrayList.clear();
                    }
                    if (!z && arrayList2.isEmpty()) {
                        return;
                    }
                }
                if (z) {
                    List<C4652bx> list4 = this.f10759p;
                    if (list4 != null && !list4.isEmpty()) {
                        arrayList.addAll(0, this.f10759p);
                        this.f10759p.clear();
                    }
                    List<C4652bx> list5 = this.f10762s;
                    if (list5 != null && !list5.isEmpty() && !zM14378c) {
                        super.m14376b();
                        m7605b(false);
                    }
                }
                if (arrayList.size() > 1) {
                    Collections.sort(arrayList, new Comparator<C4652bx>() { // from class: com.anythink.core.c.b.8
                        @Override // java.util.Comparator
                        public final /* synthetic */ int compare(C4652bx c4652bx3, C4652bx c4652bx4) {
                            return C5197k.m14479a(c4652bx3, c4652bx4);
                        }

                        /* JADX INFO: renamed from: a */
                        private static int m7622a(C4652bx c4652bx3, C4652bx c4652bx4) {
                            return C5197k.m14479a(c4652bx3, c4652bx4);
                        }
                    });
                }
                C4808j.a aVar = this.f10751h;
                if (aVar != null) {
                    aVar.mo8468a(this.f10752i, arrayList, arrayList2, z);
                }
                if (z) {
                    C4600h c4600h = this.f10747d;
                    if (c4600h != null) {
                        c4600h.m8807b();
                    }
                    this.f10751h = null;
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m7592a(C4504b c4504b, AbstractC4512d abstractC4512d, int i) {
        abstractC4512d.mo7584a(c4504b.new AnonymousClass5(i));
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m7593a(C4504b c4504b, C4652bx c4652bx, ATBaseAdAdapter aTBaseAdAdapter) {
        C4672n c4672nM10210ag;
        String internalNetworkSDKVersion;
        String strValueOf;
        try {
            c4672nM10210ag = c4504b.f10755l.f12372s.m10210ag();
            try {
                C5177ah.m14337a(c4672nM10210ag, c4652bx, 0, false);
                c4672nM10210ag.m10306m(C5178ai.m14347a(c4652bx, (ATBaseAdAdapter) null));
                String str = "";
                if (aTBaseAdAdapter == null) {
                    strValueOf = "";
                } else {
                    try {
                        internalNetworkSDKVersion = aTBaseAdAdapter.getInternalNetworkSDKVersion();
                        try {
                            strValueOf = String.valueOf(aTBaseAdAdapter.internalBaseOnAdapterBridgeVersion());
                            str = internalNetworkSDKVersion;
                        } catch (Throwable unused) {
                        }
                    } catch (Throwable unused2) {
                        internalNetworkSDKVersion = "";
                    }
                }
                String str2 = strValueOf;
                internalNetworkSDKVersion = str;
                str = str2;
                c4652bx.f12970B = internalNetworkSDKVersion;
                c4652bx.f12971C = str;
                c4504b.f10745b.put(c4652bx.m9576G(), c4672nM10210ag);
            } catch (Throwable unused3) {
            }
        } catch (Throwable unused4) {
            c4672nM10210ag = null;
        }
        if (c4652bx.m9830y() != 7 && aTBaseAdAdapter != null) {
            try {
                if (c4504b.f10755l.f12356c.f12585d != null) {
                    C5177ah.m14334a(c4672nM10210ag);
                    c4504b.f10755l.f12356c.f12585d.onAdSourceBiddingAttempt(c4672nM10210ag);
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        c4504b.m7598a(c4672nM10210ag, (AdError) null, C5215a.b.f17884a, c4652bx);
        C5190d.m14431a().m14441a(c4672nM10210ag, c4652bx, 1);
    }
}
