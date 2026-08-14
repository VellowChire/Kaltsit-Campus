package com.byazt.p315cx;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.byazt.hqs.C8151vf;
import com.byazt.hwf.C8179dt;
import com.byazt.hwf.InterfaceC8178a;
import com.byazt.hwf.InterfaceC8180t;
import com.byazt.hwf.InterfaceC8181vf;
import com.byazt.p264aq.C7036t;
import com.byazt.p291bw.C7302t;
import com.byazt.p291bw.C7303vf;
import com.byazt.p321de.C7494fo;
import com.byazt.p321de.C7499vf;
import com.byazt.p392gn.InterfaceC8011vf;
import com.byazt.p457je.C8514w;
import com.byazt.p483kk.C8651a;
import com.byazt.p483kk.C8652dt;
import com.byazt.p483kk.C8653i;
import com.byazt.p505ln.C8826qa;
import com.byazt.p517md.C8908t;
import com.byazt.p538nc.C9114ju;
import com.byazt.p538nc.C9115l;
import com.byazt.p538nc.C9121z;
import com.byazt.p551nt.C9224cz;
import com.byazt.p551nt.C9234l;
import com.byazt.p559ob.C9274vf;
import com.byazt.p576oz.C9424dt;
import com.byazt.p622rc.C9711fo;
import com.byazt.p649se.AbstractC9896dt;
import com.byazt.p649se.AbstractC9904mj;
import com.byazt.p672td.C10105a;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p688tw.InterfaceC10159a;
import com.byazt.p688tw.InterfaceC10168mj;
import com.byazt.p709ux.AbstractC10288t;
import com.byazt.p709ux.C10289vf;
import com.byazt.p727vs.C10362vf;
import com.byazt.p730vw.C10374t;
import com.byazt.p791yk.C10923w;
import com.byazt.p795yr.C10954vf;
import com.byazt.p822zs.C11184mj;
import com.byazt.zjs.C11074a;
import com.byazt.zjs.C11075t;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.byazt.cx.w */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 217, 80})
public class C7457w extends AbstractC7447a implements InterfaceC8011vf {

    /* JADX INFO: renamed from: a */
    public InterfaceC8178a f31462a;

    /* JADX INFO: renamed from: cz */
    public C8179dt f31463cz;

    /* JADX INFO: renamed from: qa */
    public boolean f31464qa;

    /* JADX INFO: renamed from: vf */
    public InterfaceC8181vf f31465vf;

    public C7457w(Context context) {
        super(context);
        this.f31464qa = false;
    }

    /* JADX INFO: renamed from: vf */
    public void m31581vf(C10105a c10105a, InterfaceC8178a interfaceC8178a) {
        m31407vf(c10105a);
        this.f31346g = this;
        this.f31462a = interfaceC8178a;
        mo31396g();
    }

    /* JADX INFO: renamed from: vf */
    public void m31579vf(C8179dt c8179dt) {
        this.f31463cz = c8179dt;
    }

    /* JADX INFO: renamed from: vf */
    public void m31580vf(InterfaceC8181vf interfaceC8181vf) {
        this.f31465vf = interfaceC8181vf;
    }

    /* JADX INFO: renamed from: vf */
    private View m31562vf(Context context, AbstractC10288t abstractC10288t) {
        this.f31344dt = abstractC10288t;
        this.f31353t.m49357dt(abstractC10288t);
        this.f31344dt.setHasShown(true);
        this.f31344dt.setTTAdatperCallback(this.f31346g);
        if (this.f31344dt.canAdReuse() && C10954vf.m53508vf().m53518dt(this.f31348i, this.f31344dt.getAdNetworkSlotId(), this.f31355w.mo49192i())) {
            AbstractC10288t abstractC10288t2 = this.f31344dt;
            C8514w.m39018vf(abstractC10288t2, this.f31348i, abstractC10288t2.getAdNetworkSlotId());
        }
        m31564vf(false);
        C8651a.m40009vf(MediationConstant.TAG, C8652dt.m40015vf(this.f31348i, "show") + "展示的广告类型：" + C10289vf.m50330vf(this.f31344dt.getAdNetworkPlatformId()) + ",slotId：" + this.f31344dt.getAdNetworkSlotId() + ",slotType:" + this.f31344dt.getAdNetworkSlotType());
        final View adView = this.f31344dt.getAdView();
        if (!this.f31344dt.isCustomAd() && this.f31344dt.getSubAdType() == 4 && !this.f31344dt.isExpressAd()) {
            C8179dt c8179dt = this.f31463cz;
            if (c8179dt == null) {
                C8651a.m40009vf(MediationConstant.TAG, "--==-- banner混出自渲染信息流，但未提供GMNativeToBannerListener，将无法展示该广告");
            } else {
                try {
                    adView = c8179dt.mo37048vf(m31560t(this.f31344dt));
                    if (adView == null) {
                        C8651a.m40009vf(MediationConstant.TAG, "--==-- banner混出自渲染信息流，getGMBannerViewFromNativeAd()返回null，将无法展示该广告");
                    }
                } catch (Throwable th) {
                    C8651a.m40009vf(MediationConstant.TAG, "--==-- banner混出自渲染信息流，getGMBannerViewFromNativeAd()发生异常，将无法展示该广告，信息如下：");
                    C8826qa.m41139vf(th);
                }
            }
        }
        if (this.f31344dt.hasDislike() && context != null) {
            this.f31344dt.setDislikeCallback((Activity) context, new C8151vf(null) { // from class: com.byazt.cx.w.1
                @Override // com.byazt.hqs.C8151vf
                /* JADX INFO: renamed from: vf */
                public void mo31585vf(int i, String str, boolean z) {
                    View view = adView;
                    if (view != null) {
                        View view2 = (View) view.getParent();
                        if (view2 instanceof ViewGroup) {
                            ((ViewGroup) view2).removeViewInLayout(adView);
                        }
                    }
                }
            });
        }
        return adView;
    }

    /* JADX INFO: renamed from: vf */
    public synchronized View m31572vf(Context context) {
        List<C9711fo> listM31389a;
        View viewM31562vf;
        AbstractC10288t next;
        AbstractC10288t abstractC10288t;
        C10923w.m53305vf(this.f31355w);
        if (this.f31350l) {
            C10923w.m53337vf((List<AbstractC10288t>) null, this.f31355w, 0);
            m31561t(new C7303vf(40052, C7303vf.m30599vf(40052)));
            return null;
        }
        int iM31380a = AbstractC7447a.m31380a(this.f31348i);
        if (iM31380a != 0) {
            C10923w.m53337vf((List<AbstractC10288t>) null, this.f31355w, iM31380a);
            m31561t(new C7303vf(iM31380a, C7303vf.m30599vf(iM31380a)));
            return null;
        }
        List<AbstractC10288t> listM49393vf = this.f31353t.m49393vf(true);
        this.f31353t.m49404vf(listM49393vf);
        try {
            listM31389a = m31389a();
        } catch (Throwable th) {
            C8826qa.m41139vf(th);
            listM31389a = null;
        }
        if (listM31389a != null && listM31389a.size() > 0) {
            HashMap<String, AbstractC10288t> mapM31388a = m31388a(listM49393vf);
            viewM31562vf = null;
            for (C9711fo c9711fo : listM31389a) {
                if (c9711fo != null) {
                    String strM46698jq = c9711fo.m46698jq();
                    AbstractC10288t abstractC10288t2 = mapM31388a.get(strM46698jq);
                    if (abstractC10288t2 != null && abstractC10288t2.isReady(this.f31348i) && !abstractC10288t2.isHasShown() && (viewM31562vf = m31562vf(context, abstractC10288t2)) != null) {
                        break;
                    }
                    if (c9711fo.m46678c() && C10954vf.m53508vf().m53518dt(this.f31348i, strM46698jq, this.f31355w.mo49192i()) && C10954vf.m53508vf().m53524vf(strM46698jq, this.f31355w, false) == 3) {
                        C10954vf c10954vfM53508vf = C10954vf.m53508vf();
                        C10105a c10105a = this.f31355w;
                        List<C11184mj> listM53526vf = c10954vfM53508vf.m53526vf(strM46698jq, c10105a, c10105a.mo49192i());
                        if (listM53526vf != null && listM53526vf.size() > 0 && (abstractC10288t = listM53526vf.get(0).f51292vf) != null && abstractC10288t.isReady(this.f31348i) && !abstractC10288t.isHasShown()) {
                            m31391a(abstractC10288t);
                            viewM31562vf = m31562vf(context, abstractC10288t);
                            if (viewM31562vf != null) {
                                break;
                            }
                        }
                    }
                }
            }
        } else {
            viewM31562vf = null;
        }
        if (viewM31562vf == null && listM49393vf != null && listM49393vf.size() > 0) {
            Iterator<AbstractC10288t> it = listM49393vf.iterator();
            while (it.hasNext() && ((next = it.next()) == null || !next.isReady(this.f31348i) || next.isHasShown() || (viewM31562vf = m31562vf(context, next)) == null)) {
            }
        }
        if (viewM31562vf != null) {
            this.f31350l = true;
            List<AbstractC10288t> listM49393vf2 = this.f31353t.m49393vf(true);
            C10954vf c10954vfM53508vf2 = C10954vf.m53508vf();
            String str = this.f31348i;
            C10105a c10105a2 = this.f31355w;
            c10954vfM53508vf2.m53530vf(listM49393vf2, str, c10105a2, c10105a2.mo49192i(), this.f31344dt);
            if (this.f31344dt != null) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(this.f31344dt);
                C10362vf c10362vfM50603vf = C10362vf.m50603vf();
                C10105a c10105a3 = this.f31355w;
                c10362vfM50603vf.m50609vf(c10105a3, C10362vf.m50604vf(c10105a3, arrayList, listM49393vf2));
                m31412vf(arrayList);
            }
            C10923w.m53330vf(this.f31344dt, this.f31355w, false, 0);
            return viewM31562vf;
        }
        C10923w.m53337vf(listM49393vf, this.f31355w, 0);
        m31561t(new C7303vf(40052, C7303vf.m30599vf(40052)));
        return null;
    }

    /* JADX INFO: renamed from: vf */
    private void m31564vf(boolean z) {
        AbstractC10288t abstractC10288t = this.f31344dt;
        if (abstractC10288t != null && abstractC10288t.canAdReuse() && C10954vf.m53508vf().m53518dt(this.f31348i, this.f31344dt.getAdNetworkSlotId(), this.f31355w.mo49192i())) {
            C10954vf.m53508vf().m53527vf(this.f31344dt.getAdNetworkSlotId(), this.f31355w, this.f31353t.m49382r(), z, this.f31353t.m49383s(), this.f31353t.m49352ab(), this.f31356y.get());
        }
    }

    /* JADX INFO: renamed from: dt */
    public boolean m31569dt() {
        List<C9711fo> listM31389a;
        try {
            listM31389a = m31389a();
        } catch (Throwable th) {
            C8826qa.m41139vf(th);
            listM31389a = null;
        }
        return C9234l.m43537vf(this.f31353t.m49412z(), this.f31353t.m49366h(), this.f31353t.m49371l(), this.f31355w, this.f31350l, this.f31348i, this.f31355w.mo49192i(), listM31389a);
    }

    /* JADX INFO: renamed from: i */
    public int m31570i() {
        AbstractC10288t abstractC10288t = this.f31344dt;
        if (abstractC10288t != null) {
            return abstractC10288t.getImageMode();
        }
        return 0;
    }

    /* JADX INFO: renamed from: w */
    public void m31584w() {
        AbstractC10288t abstractC10288t = this.f31344dt;
        if (abstractC10288t != null) {
            abstractC10288t.onResume();
        }
    }

    /* JADX INFO: renamed from: ot */
    public void m31571ot() {
        AbstractC10288t abstractC10288t = this.f31344dt;
        if (abstractC10288t != null) {
            abstractC10288t.onPause();
        }
    }

    @Override // com.byazt.p315cx.AbstractC7447a
    /* JADX INFO: renamed from: t */
    public void mo31404t() {
        if (!this.f31350l) {
            C10954vf c10954vfM53508vf = C10954vf.m53508vf();
            List<AbstractC10288t> listM49393vf = this.f31353t.m49393vf(false);
            String str = this.f31348i;
            C10105a c10105a = this.f31355w;
            c10954vfM53508vf.m53530vf(listM49393vf, str, c10105a, c10105a.mo49192i(), this.f31344dt);
        }
        super.mo31404t();
        this.f31465vf = null;
        this.f31462a = null;
    }

    @Override // com.byazt.p315cx.AbstractC7447a, com.byazt.p811zh.InterfaceC11068vf
    /* JADX INFO: renamed from: a */
    public void mo31390a(@NonNull C7303vf c7303vf) {
        InterfaceC8178a interfaceC8178a = this.f31462a;
        if (interfaceC8178a != null) {
            interfaceC8178a.mo37047vf(c7303vf);
        }
    }

    @Override // com.byazt.p315cx.AbstractC7447a, com.byazt.p811zh.InterfaceC11068vf
    /* JADX INFO: renamed from: mj */
    public void mo31402mj() {
        InterfaceC8178a interfaceC8178a = this.f31462a;
        if (interfaceC8178a != null) {
            interfaceC8178a.mo37046vf();
        }
    }

    @Override // com.byazt.hwf.InterfaceC8181vf
    /* JADX INFO: renamed from: vf */
    public void mo31574vf() {
        InterfaceC8181vf interfaceC8181vf = this.f31465vf;
        if (interfaceC8181vf != null) {
            interfaceC8181vf.mo31574vf();
        }
    }

    @Override // com.byazt.hwf.InterfaceC8181vf
    /* JADX INFO: renamed from: vf */
    public void mo31577vf(View view) {
        String strM43492a;
        long jCurrentTimeMillis;
        InterfaceC8181vf interfaceC8181vf = this.f31465vf;
        if (interfaceC8181vf != null) {
            interfaceC8181vf.mo31577vf(view);
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        if (C9224cz.m43499vf(this.f31344dt)) {
            strM43492a = C9224cz.m43492a();
            jCurrentTimeMillis = System.currentTimeMillis() - jCurrentTimeMillis2;
        } else {
            strM43492a = null;
            jCurrentTimeMillis = -1;
        }
        String str = strM43492a;
        long j = jCurrentTimeMillis;
        C9274vf.m43820i(this.f31355w.mo49178c());
        AbstractC10288t abstractC10288t = this.f31344dt;
        C10923w.m53320vf(abstractC10288t, this.f31355w, 0, str, j, abstractC10288t.isClickListenRepeatOnce());
    }

    @Override // com.byazt.hwf.InterfaceC8181vf
    /* JADX INFO: renamed from: a */
    public void mo31565a(View view) {
        String strM43492a;
        long jCurrentTimeMillis;
        this.f31464qa = true;
        if (this.f31465vf != null) {
            C9114ju.m42779vf().m42791mj(this.f31348i);
            C9114ju.m42779vf().m42786a(this.f31348i);
            this.f31465vf.mo31565a(view);
        }
        if (this.f31344dt != null) {
            C8651a.m40009vf(MediationConstant.TAG, C8652dt.m40015vf(this.f31348i, "show_listen") + "adSlotId：" + this.f31344dt.getAdNetworkSlotId() + "，广告类型：" + C10289vf.m50330vf(this.f31344dt.getAdNetworkPlatformId()));
            C9121z.m42840vf().m42845a(this.f31348i, this.f31344dt.getAdNetworkSlotId());
            C9115l.m42801vf().m42805a(this.f31348i, this.f31344dt.getAdNetworkSlotId());
        }
        AbstractC10288t abstractC10288t = this.f31344dt;
        if (abstractC10288t != null) {
            C7036t.m27075vf(abstractC10288t.getAdnName(), this.f31348i, this.f31344dt.getAdNetworkSlotId());
        }
        m31564vf(true);
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        if (C9224cz.m43499vf(this.f31344dt)) {
            strM43492a = C9224cz.m43492a();
            jCurrentTimeMillis = System.currentTimeMillis() - jCurrentTimeMillis2;
        } else {
            strM43492a = null;
            jCurrentTimeMillis = -1;
        }
        C10923w.m53321vf(this.f31344dt, this.f31355w, 0, strM43492a, jCurrentTimeMillis, false, m31392c());
        C9274vf.m43822mj(this.f31355w.mo49178c());
        C9274vf.m43824t(this.f31355w.mo49178c());
        C9424dt.m44994vf(1, this.f31355w.mo49178c(), this.f31344dt.getAdType(), this.f31344dt.getCpm());
        C8908t.m41601vf(this.f31348i, this.f31344dt);
    }

    @Override // com.byazt.hwf.InterfaceC8181vf
    /* JADX INFO: renamed from: vf */
    public void mo31578vf(@NonNull C7303vf c7303vf) {
        String strM43492a;
        long jCurrentTimeMillis;
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        if (C9224cz.m43499vf(this.f31344dt)) {
            strM43492a = C9224cz.m43492a();
            jCurrentTimeMillis = System.currentTimeMillis() - jCurrentTimeMillis2;
        } else {
            strM43492a = null;
            jCurrentTimeMillis = -1;
        }
        C10923w.m53322vf(this.f31344dt, this.f31355w, c7303vf, 1, 0, strM43492a, jCurrentTimeMillis);
        m31561t(c7303vf);
    }

    /* JADX INFO: renamed from: t */
    private void m31561t(final C7303vf c7303vf) {
        C8653i.m40024t(new Runnable() { // from class: com.byazt.cx.w.2
            @Override // java.lang.Runnable
            public void run() {
                if (C7457w.this.f31465vf != null) {
                    C7457w.this.f31465vf.mo31578vf(c7303vf);
                }
            }
        });
    }

    @Override // com.byazt.p315cx.AbstractC7447a
    /* JADX INFO: renamed from: f_ */
    public C7302t mo31394f_() {
        if (this.f31464qa) {
            return super.mo31394f_();
        }
        return null;
    }

    /* JADX INFO: renamed from: vf */
    public void m31575vf(Activity activity, C8151vf c8151vf) {
        AbstractC10288t abstractC10288t = this.f31344dt;
        if (abstractC10288t != null) {
            abstractC10288t.setDislikeCallback(activity, c8151vf);
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m31576vf(Dialog dialog, Integer[] numArr) {
        AbstractC10288t abstractC10288t = this.f31344dt;
        if (abstractC10288t != null) {
            abstractC10288t.setDislikeDialog(dialog, numArr);
        }
    }

    /* JADX INFO: renamed from: vf */
    public AbstractC9904mj m31573vf(Activity activity) {
        AbstractC10288t abstractC10288t = this.f31344dt;
        if (abstractC10288t != null) {
            return abstractC10288t.getDislikeDialog(activity);
        }
        return null;
    }

    /* JADX INFO: renamed from: cp */
    public AbstractC9896dt m31567cp() {
        AbstractC10288t abstractC10288t = this.f31344dt;
        if (abstractC10288t != null) {
            return abstractC10288t.getDislikeInfo();
        }
        return null;
    }

    /* JADX INFO: renamed from: t */
    private InterfaceC8180t m31560t(final AbstractC10288t abstractC10288t) {
        return new InterfaceC8180t() { // from class: com.byazt.cx.w.3
            @Override // com.byazt.hwf.InterfaceC8180t
            @Nullable
            /* JADX INFO: renamed from: vf */
            public String mo31598vf() {
                return abstractC10288t.getAdTitle();
            }

            @Override // com.byazt.hwf.InterfaceC8180t
            @Nullable
            /* JADX INFO: renamed from: a */
            public String mo31588a() {
                return abstractC10288t.getIconUrl();
            }

            @Override // com.byazt.hwf.InterfaceC8180t
            @Nullable
            /* JADX INFO: renamed from: t */
            public String mo31595t() {
                return abstractC10288t.getImageUrl();
            }

            @Override // com.byazt.hwf.InterfaceC8180t
            @Nullable
            /* JADX INFO: renamed from: dt */
            public String mo31589dt() {
                return abstractC10288t.getActionText();
            }

            @Override // com.byazt.hwf.InterfaceC8180t
            /* JADX INFO: renamed from: i */
            public double mo31592i() {
                return abstractC10288t.getStarRating();
            }

            @Override // com.byazt.hwf.InterfaceC8180t
            @Nullable
            /* JADX INFO: renamed from: w */
            public List<String> mo31602w() {
                return abstractC10288t.getImages();
            }

            @Override // com.byazt.hwf.InterfaceC8180t
            @Nullable
            /* JADX INFO: renamed from: mj */
            public String mo31594mj() {
                return abstractC10288t.getSource();
            }

            @Override // com.byazt.hwf.InterfaceC8180t
            /* JADX INFO: renamed from: y */
            public int mo31603y() {
                return abstractC10288t.getImageMode();
            }

            @Override // com.byazt.hwf.InterfaceC8180t
            /* JADX INFO: renamed from: g */
            public int mo31591g() {
                return abstractC10288t.getInteractionType();
            }

            @Override // com.byazt.hwf.InterfaceC8180t
            /* JADX INFO: renamed from: vf */
            public void mo31599vf(@NonNull Activity activity, @NonNull ViewGroup viewGroup, @NonNull List<View> list, @Nullable List<View> list2, @Nullable List<View> list3, C7494fo c7494fo) {
                abstractC10288t.registerViewForInteraction(activity, viewGroup, list, list2, list3, c7494fo, null);
            }

            @Override // com.byazt.hwf.InterfaceC8180t
            /* JADX INFO: renamed from: fo */
            public C7499vf mo31590fo() {
                if (!abstractC10288t.hasAppInfo()) {
                    return null;
                }
                C7499vf c7499vf = new C7499vf();
                c7499vf.m32069dt(abstractC10288t.getAppName());
                c7499vf.m32073i(abstractC10288t.getAuthorName());
                c7499vf.m32079vf(abstractC10288t.getPackageSizeBytes());
                c7499vf.m32083w(abstractC10288t.getPermissionsUrl());
                c7499vf.m32075mj(abstractC10288t.getPrivacyAgreement());
                c7499vf.m32085y(abstractC10288t.getVersionName());
                c7499vf.m32081vf(abstractC10288t.getPermissionsMap());
                c7499vf.m32067a(abstractC10288t.getAppInfoExtra());
                c7499vf.m32077t(abstractC10288t.getFunctionDescUrl());
                c7499vf.m32080vf(abstractC10288t.getRegUrl());
                c7499vf.m32066a(abstractC10288t.getRegNumber());
                return c7499vf;
            }

            @Override // com.byazt.hwf.InterfaceC8180t
            /* JADX INFO: renamed from: z */
            public boolean mo31604z() {
                return abstractC10288t.hasDislike();
            }

            @Override // com.byazt.hwf.InterfaceC8180t
            @Nullable
            /* JADX INFO: renamed from: vf */
            public InterfaceC10159a mo31596vf(Activity activity) {
                return mo31597vf(activity, (Map<String, Object>) null);
            }

            @Override // com.byazt.hwf.InterfaceC8180t
            @Nullable
            /* JADX INFO: renamed from: vf */
            public InterfaceC10159a mo31597vf(Activity activity, Map<String, Object> map) {
                final AbstractC9904mj dislikeDialog = abstractC10288t.getDislikeDialog(activity);
                return new InterfaceC10159a() { // from class: com.byazt.cx.w.3.1
                    @Override // com.byazt.p688tw.InterfaceC10159a
                    /* JADX INFO: renamed from: vf */
                    public void mo31605vf() {
                        AbstractC9904mj abstractC9904mj = dislikeDialog;
                        if (abstractC9904mj != null) {
                            abstractC9904mj.showDislikeDialog();
                        }
                    }

                    @Override // com.byazt.p688tw.InterfaceC10159a
                    /* JADX INFO: renamed from: vf */
                    public void mo31606vf(final InterfaceC10168mj interfaceC10168mj) {
                        AbstractC9904mj abstractC9904mj = dislikeDialog;
                        if (abstractC9904mj != null) {
                            abstractC9904mj.setDislikeInteractionCallback(new C8151vf(null) { // from class: com.byazt.cx.w.3.1.1
                                @Override // com.byazt.hqs.C8151vf
                                /* JADX INFO: renamed from: vf */
                                public void mo31608vf() {
                                    InterfaceC10168mj interfaceC10168mj2 = interfaceC10168mj;
                                    if (interfaceC10168mj2 != null) {
                                        interfaceC10168mj2.mo49586a();
                                    }
                                }

                                @Override // com.byazt.hqs.C8151vf
                                /* JADX INFO: renamed from: vf */
                                public void mo31585vf(int i, String str, boolean z) {
                                    InterfaceC10168mj interfaceC10168mj2 = interfaceC10168mj;
                                    if (interfaceC10168mj2 != null) {
                                        interfaceC10168mj2.mo49588vf(i, str);
                                    }
                                }

                                @Override // com.byazt.hqs.C8151vf
                                /* JADX INFO: renamed from: a */
                                public void mo31607a() {
                                    InterfaceC10168mj interfaceC10168mj2 = interfaceC10168mj;
                                    if (interfaceC10168mj2 != null) {
                                        interfaceC10168mj2.mo49587vf();
                                    }
                                }
                            });
                        }
                    }
                };
            }

            @Override // com.byazt.hwf.InterfaceC8180t
            /* JADX INFO: renamed from: vf */
            public void mo31600vf(Activity activity, C8151vf c8151vf) {
                AbstractC10288t abstractC10288t2 = abstractC10288t;
                if (abstractC10288t2 != null) {
                    abstractC10288t2.setDislikeCallback(activity, c8151vf);
                }
            }

            @Override // com.byazt.hwf.InterfaceC8180t
            /* JADX INFO: renamed from: vf */
            public void mo31601vf(Dialog dialog, Integer[] numArr) {
                AbstractC10288t abstractC10288t2 = abstractC10288t;
                if (abstractC10288t2 != null) {
                    abstractC10288t2.setDislikeDialog(dialog, numArr);
                }
            }

            @Override // com.byazt.hwf.InterfaceC8180t
            /* JADX INFO: renamed from: a */
            public AbstractC9904mj mo31586a(Activity activity) {
                AbstractC10288t abstractC10288t2 = abstractC10288t;
                if (abstractC10288t2 != null) {
                    return abstractC10288t2.getDislikeDialog(activity);
                }
                return null;
            }

            @Override // com.byazt.hwf.InterfaceC8180t
            /* JADX INFO: renamed from: a */
            public AbstractC9904mj mo31587a(Dialog dialog, Integer[] numArr) {
                AbstractC10288t abstractC10288t2 = abstractC10288t;
                if (abstractC10288t2 != null) {
                    return abstractC10288t2.getDislikeDialog(dialog, numArr);
                }
                return null;
            }

            @Override // com.byazt.hwf.InterfaceC8180t
            /* JADX INFO: renamed from: l */
            public AbstractC9896dt mo31593l() {
                AbstractC10288t abstractC10288t2 = abstractC10288t;
                if (abstractC10288t2 != null) {
                    return abstractC10288t2.getDislikeInfo();
                }
                return null;
            }
        };
    }

    /* JADX INFO: renamed from: dt */
    public void m31568dt(String str) {
        AbstractC10288t abstractC10288t = this.f31344dt;
        if (abstractC10288t != null) {
            abstractC10288t.uploadDislikeEvent(str);
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m31583vf(C11075t c11075t) {
        AbstractC10288t abstractC10288t = this.f31344dt;
        if (abstractC10288t != null) {
            abstractC10288t.setDownloadListener(c11075t);
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m31582vf(C10374t c10374t) {
        AbstractC10288t abstractC10288t = this.f31344dt;
        if (abstractC10288t != null) {
            abstractC10288t.setVideoAdListener(c10374t);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m31566a(C11074a c11074a) {
        AbstractC10288t abstractC10288t = this.f31344dt;
        if (abstractC10288t != null) {
            abstractC10288t.setAdInteractionListener(c11074a);
        }
    }
}
