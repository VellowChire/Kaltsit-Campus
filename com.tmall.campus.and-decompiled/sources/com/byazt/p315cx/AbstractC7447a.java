package com.byazt.p315cx;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.anythink.core.api.ATBiddingNotice;
import com.anythink.core.common.p157m.C4902f;
import com.baidu.mobads.sdk.api.SplashAd;
import com.byazt.hel.C8115a;
import com.byazt.p288bt.InterfaceC7273a;
import com.byazt.p291bw.C7299a;
import com.byazt.p291bw.C7302t;
import com.byazt.p291bw.C7303vf;
import com.byazt.p362fc.C7753vf;
import com.byazt.p392gn.InterfaceC8012w;
import com.byazt.p420hs.C8155a;
import com.byazt.p483kk.C8651a;
import com.byazt.p483kk.C8652dt;
import com.byazt.p517md.C8907a;
import com.byazt.p538nc.C9114ju;
import com.byazt.p551nt.C9223cp;
import com.byazt.p551nt.C9224cz;
import com.byazt.p551nt.C9234l;
import com.byazt.p551nt.C9235lg;
import com.byazt.p551nt.C9244td;
import com.byazt.p551nt.C9245tn;
import com.byazt.p622rc.C9709a;
import com.byazt.p622rc.C9711fo;
import com.byazt.p672td.C10105a;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p680tm.C10127a;
import com.byazt.p709ux.AbstractC10288t;
import com.byazt.p738we.C10419a;
import com.byazt.p738we.C10420dt;
import com.byazt.p738we.C10423i;
import com.byazt.p738we.C10424ju;
import com.byazt.p738we.C10425l;
import com.byazt.p738we.C10426mj;
import com.byazt.p738we.C10427t;
import com.byazt.p738we.C10429w;
import com.byazt.p738we.C10430y;
import com.byazt.p738we.C10431z;
import com.byazt.p791yk.C10923w;
import com.byazt.p811zh.InterfaceC11068vf;
import com.byazt.zjs.C11074a;
import com.bytedance.component.sdk.annotation.DungeonFlag;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import java.lang.ref.SoftReference;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.byazt.cx.a */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 217, 63})
public abstract class AbstractC7447a implements InterfaceC11068vf {

    /* JADX INFO: renamed from: dt */
    public AbstractC10288t f31344dt;

    /* JADX INFO: renamed from: g */
    public InterfaceC8012w f31346g;

    /* JADX INFO: renamed from: h */
    public C11074a f31347h;

    /* JADX INFO: renamed from: i */
    public String f31348i;

    /* JADX INFO: renamed from: ju */
    public InterfaceC7273a f31349ju;

    /* JADX INFO: renamed from: mj */
    public C9709a f31352mj;

    /* JADX INFO: renamed from: t */
    public C10127a f31353t;

    /* JADX INFO: renamed from: w */
    public C10105a f31355w;

    /* JADX INFO: renamed from: y */
    public SoftReference<Context> f31356y;

    /* JADX INFO: renamed from: fo */
    public boolean f31345fo = false;

    /* JADX INFO: renamed from: z */
    public int f31357z = 0;

    /* JADX INFO: renamed from: l */
    public volatile boolean f31350l = false;

    /* JADX INFO: renamed from: vf */
    public final Comparator<C9711fo> f31354vf = new Comparator<C9711fo>() { // from class: com.byazt.cx.a.1
        @Override // java.util.Comparator
        /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
        public int compare(C9711fo c9711fo, C9711fo c9711fo2) {
            int iM46732ww;
            int iM46732ww2;
            if (c9711fo.m46732ww() == c9711fo2.m46732ww()) {
                iM46732ww = c9711fo.m46719td();
                iM46732ww2 = c9711fo2.m46719td();
            } else {
                iM46732ww = c9711fo.m46732ww();
                iM46732ww2 = c9711fo2.m46732ww();
            }
            return iM46732ww - iM46732ww2;
        }
    };

    /* JADX INFO: renamed from: lg */
    public final Comparator<C9711fo> f31351lg = new Comparator<C9711fo>() { // from class: com.byazt.cx.a.2
        @Override // java.util.Comparator
        /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
        public int compare(C9711fo c9711fo, C9711fo c9711fo2) {
            if (c9711fo.m46684e() > c9711fo2.m46684e()) {
                return -1;
            }
            return c9711fo.m46684e() < c9711fo2.m46684e() ? 1 : 0;
        }
    };

    /* JADX INFO: renamed from: a */
    public final Comparator<C9711fo> f31343a = new Comparator<C9711fo>() { // from class: com.byazt.cx.a.3
        @Override // java.util.Comparator
        /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
        public int compare(C9711fo c9711fo, C9711fo c9711fo2) {
            if (c9711fo.m46712pw() > c9711fo2.m46712pw()) {
                return -1;
            }
            return c9711fo.m46712pw() < c9711fo2.m46712pw() ? 1 : 0;
        }
    };

    @Override // com.byazt.p811zh.InterfaceC11068vf
    /* JADX INFO: renamed from: a */
    public void mo31390a(@NonNull C7303vf c7303vf) {
    }

    @Override // com.byazt.p811zh.InterfaceC11068vf
    /* JADX INFO: renamed from: mj */
    public void mo31402mj() {
    }

    @Override // com.byazt.p811zh.InterfaceC11068vf
    /* JADX INFO: renamed from: vf */
    public void mo31411vf(@Nullable String str) {
    }

    @Override // com.byazt.p811zh.InterfaceC11068vf
    /* JADX INFO: renamed from: vf */
    public void mo31413vf(@Nullable List<AbstractC10288t> list, @Nullable C7303vf c7303vf) {
    }

    @Override // com.byazt.p811zh.InterfaceC11068vf
    /* JADX INFO: renamed from: y */
    public void mo31414y() {
    }

    public AbstractC7447a(Context context) {
        this.f31356y = new SoftReference<>(context);
    }

    /* JADX INFO: renamed from: vf */
    public void m31407vf(C10105a c10105a) {
        C10127a c10127aM49337vf = C10127a.m49337vf(this.f31356y, c10105a, this);
        this.f31353t = c10127aM49337vf;
        C10105a c10105aM49378p = c10127aM49337vf.m49378p();
        this.f31355w = c10105aM49378p;
        this.f31348i = c10105aM49378p.mo49178c();
        this.f31353t.m49382r().put("allow_show_close_btn", Boolean.valueOf(c10105a.mo49180cz()));
        this.f31352mj = this.f31353t.m49381qa();
    }

    /* JADX INFO: renamed from: g */
    public C10426mj mo31396g() {
        C8651a.m40000a(MediationConstant.TAG, "ad load start.....");
        if (C8155a.m36855a().m41494m()) {
            C10923w.m53328vf((AbstractC10288t) null, this.f31353t.m49378p(), C9224cz.m43495vf(), 3);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(new C10431z());
        arrayList.add(new C10425l());
        arrayList.add(new C10423i());
        arrayList.add(new C10427t());
        arrayList.add(new C10424ju());
        arrayList.add(new C10429w());
        arrayList.add(new C10430y());
        arrayList.add(new C10419a());
        arrayList.add(new C10420dt());
        C10426mj c10426mj = new C10426mj(arrayList);
        c10426mj.mo50935vf(this.f31353t);
        return c10426mj;
    }

    /* JADX INFO: renamed from: t */
    public void mo31404t() {
        AbstractC10288t abstractC10288t = this.f31344dt;
        if (abstractC10288t != null) {
            abstractC10288t.onDestroy();
        }
        this.f31353t.m49361f();
        this.f31346g = null;
    }

    /* JADX INFO: renamed from: fo */
    public List<C7299a> m31395fo() {
        return this.f31353t.m49411yz();
    }

    /* JADX INFO: renamed from: z */
    public List<C7302t> m31415z() {
        if (!C8155a.m36855a().m41508s()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (AbstractC10288t abstractC10288t : this.f31353t.m49366h()) {
            if (abstractC10288t != null) {
                arrayList.add(C9234l.m43532vf(this.f31355w, abstractC10288t, false));
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: l */
    public List<C7302t> m31400l() {
        if (!C8155a.m36855a().m41508s()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (AbstractC10288t abstractC10288t : this.f31353t.m49393vf(false)) {
            if (abstractC10288t != null) {
                arrayList.add(C9234l.m43532vf(this.f31355w, abstractC10288t, false));
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: vf */
    public void m31408vf(AbstractC10288t abstractC10288t) {
        if (C8155a.m36855a().m41494m()) {
            C10923w.m53328vf(abstractC10288t, this.f31355w, C9224cz.m43495vf(), 2);
        }
    }

    /* JADX INFO: renamed from: a */
    public static int m31380a(String str) {
        if (!C9114ju.m42779vf().m42798y(str)) {
            C8651a.m40009vf(MediationConstant.TAG, "--==--: 命中展示频次");
            return 840041;
        }
        if (C9114ju.m42779vf().m42792t(str)) {
            return 0;
        }
        C8651a.m40009vf(MediationConstant.TAG, "--==--: 命中展示间隔");
        return 840042;
    }

    /* JADX INFO: renamed from: ju */
    public boolean m31399ju() {
        boolean zM43488t = C9223cp.m43488t(C8155a.getContext());
        boolean zM43486a = C9223cp.m43486a(C8155a.getContext());
        C8651a.m40000a(MediationConstant.TAG, C8652dt.m40014vf(this.f31348i) + "setting 下发是否为弱网执行：" + C8155a.m36855a().m41506qa() + "，当前网络环境：2G-type=" + zM43488t + ",3G-type=" + zM43486a);
        if (C8155a.m36855a().m41506qa()) {
            return zM43488t || zM43486a;
        }
        return false;
    }

    @DungeonFlag
    /* JADX INFO: renamed from: vf */
    public void m31412vf(List<AbstractC10288t> list) {
        if (list == null || list.size() == 0) {
            return;
        }
        C7753vf.m34057vf(this.f31355w, this.f31352mj, list, this.f31353t.m49366h());
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(list);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            m31381dt((AbstractC10288t) it.next());
        }
        if (this.f31353t.m49366h().size() == 0) {
            return;
        }
        ArrayList<AbstractC10288t> arrayList2 = new ArrayList();
        arrayList2.addAll(this.f31353t.m49366h());
        AbstractC10288t abstractC10288tM31385t = m31385t(list);
        for (AbstractC10288t abstractC10288t : arrayList2) {
            Iterator<AbstractC10288t> it2 = list.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    m31409vf(abstractC10288tM31385t, abstractC10288t, 1);
                    break;
                }
                AbstractC10288t next = it2.next();
                if (next == null || abstractC10288t == null || next != abstractC10288t) {
                }
            }
        }
    }

    /* JADX INFO: renamed from: t */
    private AbstractC10288t m31384t(AbstractC10288t abstractC10288t) {
        LinkedList<AbstractC10288t> linkedList = new LinkedList();
        C10127a c10127a = this.f31353t;
        if (c10127a != null) {
            if (c10127a.m49366h() != null && this.f31353t.m49366h().size() != 0) {
                linkedList.addAll(this.f31353t.m49366h());
            }
            if (this.f31353t.m49371l() != null && this.f31353t.m49371l().size() != 0) {
                linkedList.addAll(this.f31353t.m49371l());
            }
            if (this.f31353t.m49412z() != null && this.f31353t.m49412z().size() != 0) {
                linkedList.addAll(this.f31353t.m49412z());
            }
        }
        AbstractC10288t abstractC10288t2 = null;
        if (linkedList.size() != 0 && abstractC10288t != null) {
            double cpm = Double.MIN_NORMAL;
            for (AbstractC10288t abstractC10288t3 : linkedList) {
                if (abstractC10288t3.getCpm() < abstractC10288t.getCpm() && abstractC10288t3.getCpm() > cpm) {
                    cpm = abstractC10288t3.getCpm();
                    abstractC10288t2 = abstractC10288t3;
                }
            }
        }
        return abstractC10288t2;
    }

    /* JADX INFO: renamed from: t */
    private AbstractC10288t m31385t(List<AbstractC10288t> list) {
        AbstractC10288t abstractC10288t = null;
        if (list != null && list.size() != 0) {
            if (list.size() == 1) {
                return list.get(0);
            }
            double cpm = Double.MIN_NORMAL;
            for (AbstractC10288t abstractC10288t2 : list) {
                if (abstractC10288t2.getCpm() > cpm) {
                    cpm = abstractC10288t2.getCpm();
                    abstractC10288t = abstractC10288t2;
                }
            }
        }
        return abstractC10288t;
    }

    @DungeonFlag
    /* JADX INFO: renamed from: dt */
    private void m31381dt(AbstractC10288t abstractC10288t) {
        HashMap map;
        if (abstractC10288t == null || this.f31355w == null) {
            return;
        }
        if (TextUtils.equals(abstractC10288t.getAdnName(), "xiaomi")) {
            HashMap map2 = new HashMap();
            map2.put("ecpm", Long.valueOf((long) abstractC10288t.getCpm()));
            abstractC10288t.bidWinNotify(map2);
            return;
        }
        if (this.f31355w.mo49215s()) {
            if (abstractC10288t.isMultiBiddingAd() || abstractC10288t.isClientBiddingAd() || abstractC10288t.isServerBiddingAd()) {
                if (TextUtils.equals(abstractC10288t.getAdnName(), "baidu")) {
                    map = new HashMap();
                    if (C8155a.m36855a().m41470dh()) {
                        AbstractC10288t abstractC10288tM31384t = m31384t(abstractC10288t);
                        map.put("ecpm", Integer.valueOf(abstractC10288tM31384t != null ? (int) abstractC10288tM31384t.getCpm() : 0));
                        map.put(SplashAd.KEY_BIDFAIL_ADN, 10);
                        map.put("ad_t", 7);
                        map.put("ad_time", Long.valueOf(System.currentTimeMillis() / 1000));
                        map.put("bid_t", 3);
                    } else if (C8155a.m36855a().m41490kn()) {
                        AbstractC10288t abstractC10288tM31384t2 = m31384t(abstractC10288t);
                        int cpm = abstractC10288tM31384t2 != null ? (int) abstractC10288tM31384t2.getCpm() : 0;
                        int cpm2 = (int) abstractC10288t.getCpm();
                        int iNextInt = new SecureRandom().nextInt(21) + 10;
                        C8651a.m40000a(MediationConstant.TAG, "-------baidu_bid_win firstAdEcpm = " + cpm2 + " secondAdEcpm =" + cpm + " randomNumber = " + iNextInt);
                        map.put("ecpm", Integer.valueOf(Math.max(cpm2 - iNextInt, cpm)));
                        map.put(SplashAd.KEY_BIDFAIL_ADN, 10);
                        map.put("ad_t", 7);
                        map.put("ad_time", Long.valueOf(System.currentTimeMillis() / 1000));
                        map.put("bid_t", 4);
                    } else {
                        map.put("ecpm", 0);
                        map.put(SplashAd.KEY_BIDFAIL_ADN, 10);
                        map.put("ad_t", 7);
                        map.put("ad_time", Long.valueOf(System.currentTimeMillis() / 1000));
                        map.put("bid_t", 4);
                    }
                } else if (TextUtils.equals(abstractC10288t.getAdnName(), "ks")) {
                    map = new HashMap();
                    if (C8155a.m36855a().m41482hz()) {
                        AbstractC10288t abstractC10288tM31384t3 = m31384t(abstractC10288t);
                        map.put("bidEcpm", Double.valueOf(abstractC10288t.getCpm()));
                        map.put("lossBidEcpm", Double.valueOf(abstractC10288tM31384t3 != null ? abstractC10288tM31384t3.getCpm() : 0.0d));
                    } else {
                        map.put("bidEcpm", 0);
                        map.put("lossBidEcpm", 0);
                    }
                } else {
                    map = null;
                }
                abstractC10288t.bidWinNotify(map);
            }
        }
    }

    @DungeonFlag
    /* JADX INFO: renamed from: vf */
    public void m31409vf(AbstractC10288t abstractC10288t, AbstractC10288t abstractC10288t2, int i) {
        if (abstractC10288t2 == null || this.f31355w == null || i <= 0) {
            return;
        }
        if (TextUtils.equals(abstractC10288t2.getAdnName(), "xiaomi")) {
            HashMap map = new HashMap();
            map.put("ecpm", Long.valueOf(abstractC10288t != null ? (long) abstractC10288t.getCpm() : 0L));
            map.put("reason", "其他");
            map.put(ATBiddingNotice.ADN_ID, 1);
            abstractC10288t2.bidLoseNotify(map);
            return;
        }
        if (this.f31355w.mo49215s()) {
            HashMap map2 = new HashMap();
            map2.put(MediationConstant.BIDDING_LOSE_REASON, C8115a.m36488vf(i));
            map2.put("bidding_lose_reason_NUM", Integer.valueOf(i));
            if (TextUtils.equals(abstractC10288t2.getAdnName(), "baidu")) {
                if (C8155a.m36855a().m41470dh()) {
                    map2.put("ecpm", Integer.valueOf(abstractC10288t != null ? (int) abstractC10288t.getCpm() : 0));
                    map2.put(SplashAd.KEY_BIDFAIL_ADN, 10);
                    map2.put("ad_t", 7);
                    map2.put("ad_time", Long.valueOf(System.currentTimeMillis() / 1000));
                    map2.put("bid_t", 3);
                    map2.put("reason", 203);
                    map2.put(C4902f.f15211bh, 1);
                    map2.put("is_c", 2);
                } else if (C8155a.m36855a().m41490kn()) {
                    map2.put("ecpm", Integer.valueOf(abstractC10288t != null ? (int) abstractC10288t.getCpm() : 0));
                    map2.put(SplashAd.KEY_BIDFAIL_ADN, 10);
                    map2.put("ad_t", 7);
                    map2.put("ad_time", Long.valueOf(System.currentTimeMillis() / 1000));
                    map2.put("bid_t", 4);
                    map2.put("reason", 203);
                    map2.put(C4902f.f15211bh, 1);
                    map2.put("is_c", 2);
                } else {
                    map2.put("ecpm", 0);
                    map2.put(SplashAd.KEY_BIDFAIL_ADN, 10);
                    map2.put("ad_t", 7);
                    map2.put("ad_time", Long.valueOf(System.currentTimeMillis() / 1000));
                    map2.put("bid_t", 4);
                    map2.put("reason", 203);
                    map2.put(C4902f.f15211bh, 1);
                    map2.put("is_c", 2);
                }
            } else if (TextUtils.equals(abstractC10288t2.getAdnName(), "ks")) {
                if (C8155a.m36855a().m41482hz()) {
                    map2.put("failureCode", 2);
                    map2.put("bidEcpm", Double.valueOf(abstractC10288t != null ? abstractC10288t.getCpm() : 0.0d));
                    map2.put("adType", 2);
                    map2.put(MediationConstant.KEY_ADN_NAME, "other");
                } else {
                    map2.put("failureCode", 0);
                    map2.put("bidEcpm", 0);
                    map2.put("adType", 2);
                    map2.put(MediationConstant.KEY_ADN_NAME, "other");
                }
            }
            abstractC10288t2.bidLoseNotify(map2);
        }
    }

    /* JADX INFO: renamed from: a */
    public HashMap<String, AbstractC10288t> m31388a(List<AbstractC10288t> list) {
        HashMap<String, AbstractC10288t> map = new HashMap<>();
        if (list != null && list.size() > 0) {
            for (AbstractC10288t abstractC10288t : list) {
                if (abstractC10288t != null) {
                    map.put(abstractC10288t.getAdNetworkSlotId(), abstractC10288t);
                }
            }
        }
        return map;
    }

    /* JADX INFO: renamed from: a */
    public void m31391a(AbstractC10288t abstractC10288t) {
        C10105a c10105a = this.f31355w;
        int mediationRitReqType = abstractC10288t.getMediationRitReqType(c10105a != null ? c10105a.mo49223vf() : null);
        abstractC10288t.setMediationRitReqType(3);
        abstractC10288t.setMediationRitReqTypeSrc(mediationRitReqType);
    }

    /* JADX INFO: renamed from: a */
    public List<C9711fo> m31389a() {
        boolean z;
        List<C9711fo> arrayList = new ArrayList<>();
        C10127a c10127a = this.f31353t;
        if (c10127a == null || this.f31352mj == null || c10127a.m49363fo()) {
            return arrayList;
        }
        Map<Integer, List<C9711fo>> mapM46664yz = this.f31352mj.m46664yz();
        ArrayList arrayList2 = new ArrayList();
        for (Integer num : mapM46664yz.keySet()) {
            if (num != null) {
                arrayList2.add(num);
            }
        }
        C8907a.m41587vf(arrayList2);
        int i = 0;
        if (arrayList2.size() > 0) {
            int i2 = 0;
            z = false;
            while (i < arrayList2.size()) {
                Integer num2 = (Integer) arrayList2.get(i);
                if (num2 != null) {
                    int iIntValue = num2.intValue();
                    if (iIntValue == -100) {
                        i2 = 1;
                    }
                    if (iIntValue < -100) {
                        z = true;
                    }
                    if (mapM46664yz.get(num2) != null) {
                        arrayList.addAll(mapM46664yz.get(num2));
                    }
                }
                i++;
            }
            i = i2;
        } else {
            z = false;
        }
        if (i == 0 && this.f31352mj.m46634s() && !C9244td.m43602a(this.f31353t.m49366h())) {
            for (AbstractC10288t abstractC10288t : this.f31353t.m49366h()) {
                if (this.f31352mj != null && (abstractC10288t.isMultiBiddingAd() || abstractC10288t.isClientBiddingAd())) {
                    C9711fo c9711foM46655w = this.f31352mj.m46655w(abstractC10288t.getAdNetworkSlotId());
                    if (c9711foM46655w != null) {
                        arrayList.add(c9711foM46655w);
                    }
                }
            }
        }
        if (!z) {
            List<C9711fo> listM31397h = m31397h();
            if (!C9244td.m43603vf(listM31397h)) {
                arrayList.addAll(listM31397h);
            }
        }
        Iterator<C9711fo> it = arrayList.iterator();
        while (it.hasNext()) {
            if (it.next() == null) {
                it.remove();
            }
        }
        if (this.f31352mj.m46633r() || this.f31352mj.m46634s()) {
            return m31383i(arrayList);
        }
        if (m31382dt(arrayList)) {
            Collections.sort(arrayList, this.f31343a);
            return arrayList;
        }
        Collections.sort(arrayList, this.f31354vf);
        return arrayList;
    }

    /* JADX INFO: renamed from: dt */
    private boolean m31382dt(List<C9711fo> list) {
        Iterator<C9711fo> it = list.iterator();
        while (it.hasNext()) {
            if (!TextUtils.isEmpty(it.next().m46710p())) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: i */
    private List<C9711fo> m31383i(List<C9711fo> list) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Iterator<C9711fo> it = list.iterator();
        while (it.hasNext()) {
            C9711fo next = it.next();
            if (next.m46733xj()) {
                it.remove();
                arrayList2.add(next);
            } else if (next.m46714r() || next.m46686fj() || next.m46715s()) {
                it.remove();
                C9711fo c9711fo = new C9711fo();
                c9711fo.m46697i(next.m46698jq());
                c9711fo.m46688fo(next.m46720tn());
                c9711fo.m46718t(next.m46702lg());
                c9711fo.m46681dt(next.m46734y());
                c9711fo.m46727vf(next.m46704mj());
                c9711fo.m46739z(next.m46732ww());
                c9711fo.m46701l(next.m46719td());
                c9711fo.m46691g(next.m46699ju());
                StringBuilder sb = new StringBuilder();
                sb.append(next.m46684e());
                c9711fo.m46706mj(sb.toString());
                c9711fo.m46676a(next.m46694h());
                c9711fo.m46736y(next.m46737yz());
                c9711fo.m46692g(next.m46703mg());
                c9711fo.m46726vf(next.m46693gn());
                c9711fo.m46731w(next.m46710p());
                AbstractC10288t abstractC10288tM31387vf = m31387vf(c9711fo);
                if (abstractC10288tM31387vf != null) {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(abstractC10288tM31387vf.getBiddingCpmWithOutExchangeRate());
                    c9711fo.m46706mj(sb2.toString());
                }
                arrayList.add(c9711fo);
            }
        }
        list.addAll(arrayList);
        Collections.sort(list, this.f31343a);
        Collections.sort(arrayList2, this.f31354vf);
        list.addAll(0, arrayList2);
        return list;
    }

    /* JADX INFO: renamed from: vf */
    private AbstractC10288t m31387vf(C9711fo c9711fo) {
        if (c9711fo == null) {
            return null;
        }
        String strM46698jq = c9711fo.m46698jq();
        String strM46802t = c9711fo.m46693gn() != null ? c9711fo.m46693gn().m46802t() : null;
        if (TextUtils.isEmpty(strM46698jq)) {
            return null;
        }
        for (AbstractC10288t abstractC10288t : this.f31353t.m49412z()) {
            if (abstractC10288t != null && strM46698jq.equals(abstractC10288t.getAdNetworkSlotId())) {
                return abstractC10288t;
            }
        }
        for (AbstractC10288t abstractC10288t2 : this.f31353t.m49371l()) {
            if (abstractC10288t2 != null && strM46698jq.equals(abstractC10288t2.getAdNetworkSlotId())) {
                return abstractC10288t2;
            }
        }
        for (AbstractC10288t abstractC10288t3 : this.f31353t.m49366h()) {
            if (abstractC10288t3 != null) {
                if (abstractC10288t3.isServerBiddingAd() && !TextUtils.isEmpty(strM46802t) && !TextUtils.isEmpty(abstractC10288t3.getAid())) {
                    if (strM46698jq.equals(abstractC10288t3.getAdNetworkSlotId()) && strM46802t.equals(abstractC10288t3.getAid())) {
                        return abstractC10288t3;
                    }
                } else if (strM46698jq.equals(abstractC10288t3.getAdNetworkSlotId())) {
                    return abstractC10288t3;
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: h */
    public List<C9711fo> m31397h() {
        C9709a c9709a = this.f31352mj;
        if (c9709a == null || c9709a.m46663yq() == null || this.f31352mj.m46663yq().size() == 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (C9711fo c9711fo : this.f31352mj.m46663yq()) {
            if (c9711fo != null && c9711fo.m46720tn() == 100) {
                arrayList.add(c9711fo);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: f_ */
    public C7302t mo31394f_() {
        if (this.f31344dt == null || C9235lg.m43543vf()) {
            return null;
        }
        return C9234l.m43532vf(this.f31355w, this.f31344dt, true);
    }

    /* JADX INFO: renamed from: lg */
    public C7302t m31401lg() {
        List<AbstractC10288t> listM49393vf;
        C10105a c10105a = this.f31355w;
        if ((c10105a != null && !c10105a.m49207o() && !C8155a.m36855a().m41508s()) || (listM49393vf = this.f31353t.m49393vf(true)) == null || listM49393vf.size() == 0) {
            return null;
        }
        return C9234l.m43532vf(this.f31355w, listM49393vf.get(0), false);
    }

    /* JADX INFO: renamed from: qa */
    public int m31403qa() {
        AbstractC10288t abstractC10288t = this.f31344dt;
        if (abstractC10288t != null) {
            return abstractC10288t.getInteractionType();
        }
        return -1;
    }

    /* JADX INFO: renamed from: cz */
    public Map<String, Object> m31393cz() {
        AbstractC10288t abstractC10288t = this.f31344dt;
        Map<String, Object> mediaExtraInfo = abstractC10288t != null ? abstractC10288t.getMediaExtraInfo() : null;
        if (mediaExtraInfo == null) {
            mediaExtraInfo = m31386t(this.f31348i);
        }
        AbstractC10288t abstractC10288t2 = this.f31344dt;
        if (abstractC10288t2 != null && abstractC10288t2.getExtraMsg() != null) {
            mediaExtraInfo.putAll(this.f31344dt.getExtraMsg());
        }
        if (this.f31355w.mo49233xj() != null) {
            mediaExtraInfo.putAll(this.f31355w.mo49233xj());
        }
        if (C9235lg.m43543vf()) {
            String strM43541vf = C9235lg.m43541vf(C9234l.m43532vf(this.f31355w, this.f31344dt, true));
            if (!TextUtils.isEmpty(strM43541vf)) {
                mediaExtraInfo.put("get_show_ecpm_info", strM43541vf);
            }
        }
        return mediaExtraInfo;
    }

    /* JADX INFO: renamed from: t */
    public static Map<String, Object> m31386t(String str) {
        C9245tn c9245tn = new C9245tn();
        c9245tn.put(MediationConstant.KEY_GM_PRIME_RIT, str);
        return c9245tn;
    }

    /* JADX INFO: renamed from: jq */
    public int m31398jq() {
        C10105a c10105a = this.f31355w;
        if (c10105a != null) {
            return c10105a.mo49192i();
        }
        return 0;
    }

    /* JADX INFO: renamed from: tn */
    public C10105a m31405tn() {
        return this.f31355w;
    }

    /* JADX INFO: renamed from: vf */
    public void m31406vf(InterfaceC7273a interfaceC7273a) {
        this.f31349ju = interfaceC7273a;
    }

    /* JADX INFO: renamed from: vf */
    public void m31410vf(C11074a c11074a) {
        this.f31347h = c11074a;
    }

    /* JADX INFO: renamed from: c */
    public int m31392c() {
        AbstractC10288t abstractC10288t = this.f31344dt;
        if (abstractC10288t == null || this.f31353t == null) {
            return 0;
        }
        return TextUtils.equals(abstractC10288t.getAdNetworkSlotId(), this.f31353t.m49345a()) ? 1 : 0;
    }
}
