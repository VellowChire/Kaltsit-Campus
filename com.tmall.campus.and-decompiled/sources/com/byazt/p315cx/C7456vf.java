package com.byazt.p315cx;

import android.app.Activity;
import android.content.Context;
import androidx.annotation.NonNull;
import com.byazt.p264aq.C7036t;
import com.byazt.p291bw.C7302t;
import com.byazt.p291bw.C7303vf;
import com.byazt.p315cx.AbstractC7449fo;
import com.byazt.p392gn.InterfaceC8007a;
import com.byazt.p392gn.InterfaceC8010t;
import com.byazt.p438ik.InterfaceC8368vf;
import com.byazt.p483kk.C8651a;
import com.byazt.p483kk.C8652dt;
import com.byazt.p483kk.C8653i;
import com.byazt.p517md.C8908t;
import com.byazt.p538nc.C9114ju;
import com.byazt.p538nc.C9121z;
import com.byazt.p551nt.C9224cz;
import com.byazt.p551nt.C9230h;
import com.byazt.p559ob.C9274vf;
import com.byazt.p576oz.C9424dt;
import com.byazt.p672td.C10105a;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p709ux.AbstractC10288t;
import com.byazt.p709ux.C10289vf;
import com.byazt.p791yk.C10923w;
import com.byazt.p795yr.C10954vf;
import com.byazt.p812zi.InterfaceC11069a;
import com.byazt.p812zi.InterfaceC11070vf;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import java.util.Map;

/* JADX INFO: renamed from: com.byazt.cx.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 217, 16})
public class C7456vf extends AbstractC7448dt {

    /* JADX INFO: renamed from: a */
    public InterfaceC8010t f31452a;

    /* JADX INFO: renamed from: c */
    public InterfaceC11070vf f31453c;

    /* JADX INFO: renamed from: ot */
    public boolean f31454ot;

    /* JADX INFO: renamed from: tn */
    public InterfaceC11069a f31455tn;

    /* JADX INFO: renamed from: vf */
    public InterfaceC8007a f31456vf;

    public C7456vf(Context context) {
        super(context);
        this.f31454ot = false;
        this.f31456vf = new InterfaceC8007a() { // from class: com.byazt.cx.vf.3
            /* JADX WARN: Removed duplicated region for block: B:15:0x0063  */
            @Override // com.byazt.p776xs.InterfaceC10828vf
            /* JADX INFO: renamed from: vf */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public void mo31534vf() {
                String strM43495vf;
                String str;
                long jCurrentTimeMillis;
                AbstractC10288t abstractC10288t;
                C7456vf.this.f31454ot = true;
                C7456vf.this.m31439cp();
                if (!C9230h.m43522vf() || (abstractC10288t = C7456vf.this.f31344dt) == null || !MediationConstant.ADN_PANGLE.equals(abstractC10288t.getAdNetWorkName())) {
                    strM43495vf = null;
                } else {
                    if (!C9230h.m43519t()) {
                        C7456vf.this.m31454vf(true);
                        C7303vf c7303vf = new C7303vf(40063, C7303vf.m30599vf(40063));
                        String strM43495vf2 = C9224cz.m43495vf();
                        C7456vf c7456vf = C7456vf.this;
                        C10923w.m53323vf(c7456vf.f31344dt, c7456vf.f31355w, c7303vf, 1, c7456vf.mo31441ot() ? 1 : 0, (String) null, 0L, strM43495vf2);
                        C7456vf.this.m31554vf(c7303vf);
                        return;
                    }
                    if (C9230h.m43518mj()) {
                        strM43495vf = C9224cz.m43495vf();
                    }
                }
                if (C7456vf.this.f31453c != null) {
                    C7456vf.this.f31453c.mo44057vf();
                }
                C9114ju.m42779vf().m42791mj(C7456vf.this.f31348i);
                if (C7456vf.this.f31344dt != null) {
                    C8651a.m40009vf(MediationConstant.TAG, C8652dt.m40015vf(C7456vf.this.f31348i, "show_listen") + "adSlotId：" + C7456vf.this.f31344dt.getAdNetworkSlotId() + "，广告类型：" + C10289vf.m50330vf(C7456vf.this.f31344dt.getAdNetworkPlatformId()));
                    C9121z c9121zM42840vf = C9121z.m42840vf();
                    C7456vf c7456vf2 = C7456vf.this;
                    c9121zM42840vf.m42845a(c7456vf2.f31348i, c7456vf2.f31344dt.getAdNetworkSlotId());
                }
                C7456vf c7456vf3 = C7456vf.this;
                c7456vf3.m31453vf(c7456vf3.f31353t);
                C7456vf c7456vf4 = C7456vf.this;
                c7456vf4.m31450t(c7456vf4.f31344dt);
                AbstractC10288t abstractC10288t2 = C7456vf.this.f31344dt;
                if (abstractC10288t2 != null) {
                    String adnName = abstractC10288t2.getAdnName();
                    C7456vf c7456vf5 = C7456vf.this;
                    C7036t.m27075vf(adnName, c7456vf5.f31348i, c7456vf5.f31344dt.getAdNetworkSlotId());
                }
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                if (C9224cz.m43499vf(C7456vf.this.f31344dt)) {
                    String strM43492a = C9224cz.m43492a();
                    jCurrentTimeMillis = System.currentTimeMillis() - jCurrentTimeMillis2;
                    str = strM43492a;
                } else {
                    str = null;
                    jCurrentTimeMillis = -1;
                }
                C7456vf c7456vf6 = C7456vf.this;
                C10923w.m53319vf(c7456vf6.f31344dt, c7456vf6.f31355w, c7456vf6.mo31441ot() ? 1 : 0, str, jCurrentTimeMillis, strM43495vf, false, C7456vf.this.m31392c());
                C9274vf.m43822mj(C7456vf.this.f31348i);
                C9274vf.m43824t(C7456vf.this.f31348i);
                C9424dt.m44994vf(1, C7456vf.this.f31355w.mo49178c(), C7456vf.this.f31344dt.getAdType(), C7456vf.this.f31344dt.getCpm());
                C7456vf c7456vf7 = C7456vf.this;
                C8908t.m41601vf(c7456vf7.f31348i, c7456vf7.f31344dt);
            }

            @Override // com.byazt.p776xs.InterfaceC10828vf
            /* JADX INFO: renamed from: vf */
            public void mo31535vf(@NonNull C7303vf c7303vf) {
                String strM43492a;
                long jCurrentTimeMillis;
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                if (C9224cz.m43499vf(C7456vf.this.f31344dt)) {
                    strM43492a = C9224cz.m43492a();
                    jCurrentTimeMillis = System.currentTimeMillis() - jCurrentTimeMillis2;
                } else {
                    strM43492a = null;
                    jCurrentTimeMillis = -1;
                }
                String str = strM43492a;
                long j = jCurrentTimeMillis;
                C7456vf c7456vf = C7456vf.this;
                C10923w.m53322vf(c7456vf.f31344dt, c7456vf.f31355w, c7303vf, 1, c7456vf.mo31441ot() ? 1 : 0, str, j);
                C7456vf.this.m31554vf(c7303vf);
            }

            /* JADX WARN: Removed duplicated region for block: B:15:0x0043  */
            @Override // com.byazt.p776xs.InterfaceC10828vf
            /* JADX INFO: renamed from: g_ */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public void mo31530g_() {
                String str;
                String str2;
                long jCurrentTimeMillis;
                String strM43495vf;
                C7456vf.this.m31440e();
                if (!C9230h.m43522vf()) {
                    if (C7456vf.this.f31453c != null) {
                        C7456vf.this.f31453c.mo44052a();
                    }
                    str = null;
                } else {
                    AbstractC10288t abstractC10288t = C7456vf.this.f31344dt;
                    if (abstractC10288t != null && MediationConstant.ADN_PANGLE.equals(abstractC10288t.getAdNetWorkName())) {
                        if (!C9230h.m43519t()) {
                            String strM43495vf2 = C9224cz.m43495vf();
                            C7456vf c7456vf = C7456vf.this;
                            C10923w.m53316vf(c7456vf.f31344dt, c7456vf.f31355w, 5, 1, c7456vf.mo31441ot() ? 1 : 0, strM43495vf2);
                            return;
                        } else {
                            if (C9230h.m43526y()) {
                                strM43495vf = C9224cz.m43495vf();
                            }
                            if (!C7456vf.this.m31449pw()) {
                                C7456vf.this.f31453c.mo44052a();
                            }
                            str = strM43495vf;
                        }
                    } else {
                        strM43495vf = null;
                        if (!C7456vf.this.m31449pw() && C7456vf.this.f31453c != null) {
                            C7456vf.this.f31453c.mo44052a();
                        }
                        str = strM43495vf;
                    }
                }
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                if (C9224cz.m43499vf(C7456vf.this.f31344dt)) {
                    String strM43492a = C9224cz.m43492a();
                    jCurrentTimeMillis = System.currentTimeMillis() - jCurrentTimeMillis2;
                    str2 = strM43492a;
                } else {
                    str2 = null;
                    jCurrentTimeMillis = -1;
                }
                C9274vf.m43820i(C7456vf.this.f31348i);
                C7456vf c7456vf2 = C7456vf.this;
                C10923w.m53318vf(c7456vf2.f31344dt, c7456vf2.f31355w, c7456vf2.mo31441ot() ? 1 : 0, str2, jCurrentTimeMillis, str, C7456vf.this.f31344dt.isClickListenRepeatOnce());
            }

            @Override // com.byazt.p776xs.InterfaceC10828vf
            /* JADX INFO: renamed from: h_ */
            public void mo31531h_() {
                C7456vf.this.m31442p();
                if (C7456vf.this.f31369qa) {
                    if (C9230h.m43522vf()) {
                        AbstractC10288t abstractC10288t = C7456vf.this.f31344dt;
                        if (abstractC10288t != null && MediationConstant.ADN_PANGLE.equals(abstractC10288t.getAdNetWorkName())) {
                            if (!C9230h.m43519t()) {
                                String strM43495vf = C9224cz.m43495vf();
                                C7456vf c7456vf = C7456vf.this;
                                C10923w.m53316vf(c7456vf.f31344dt, c7456vf.f31355w, 2, 1, c7456vf.mo31441ot() ? 1 : 0, strM43495vf);
                                return;
                            }
                            C7456vf c7456vf2 = C7456vf.this;
                            C10923w.m53316vf(c7456vf2.f31344dt, c7456vf2.f31355w, 2, 0, c7456vf2.mo31441ot() ? 1 : 0, (String) null);
                        }
                        if (C7456vf.this.m31449pw()) {
                            return;
                        }
                        C7456vf.this.m31455ww();
                        if (C7456vf.this.f31453c != null) {
                            C7456vf.this.f31453c.mo44056t();
                            return;
                        }
                        return;
                    }
                    C7456vf.this.m31455ww();
                    if (C7456vf.this.f31453c != null) {
                        C7456vf.this.f31453c.mo44056t();
                    }
                }
            }

            @Override // com.byazt.p776xs.InterfaceC10828vf
            /* JADX INFO: renamed from: dt */
            public void mo31529dt() {
                if (C9230h.m43522vf()) {
                    AbstractC10288t abstractC10288t = C7456vf.this.f31344dt;
                    if (abstractC10288t != null && MediationConstant.ADN_PANGLE.equals(abstractC10288t.getAdNetWorkName())) {
                        if (!C9230h.m43519t()) {
                            String strM43495vf = C9224cz.m43495vf();
                            C7456vf c7456vf = C7456vf.this;
                            C10923w.m53316vf(c7456vf.f31344dt, c7456vf.f31355w, 1, 1, c7456vf.mo31441ot() ? 1 : 0, strM43495vf);
                            return;
                        }
                        C7456vf c7456vf2 = C7456vf.this;
                        C10923w.m53316vf(c7456vf2.f31344dt, c7456vf2.f31355w, 1, 0, c7456vf2.mo31441ot() ? 1 : 0, (String) null);
                    }
                    if (C7456vf.this.m31449pw()) {
                        return;
                    }
                    C7456vf.this.m31455ww();
                    if (C7456vf.this.f31453c != null) {
                        C7456vf.this.f31453c.mo44053dt();
                        return;
                    }
                    return;
                }
                C7456vf.this.m31455ww();
                if (C7456vf.this.f31453c != null) {
                    C7456vf.this.f31453c.mo44053dt();
                }
            }

            @Override // com.byazt.p776xs.InterfaceC10828vf
            /* JADX INFO: renamed from: i */
            public void mo31532i() {
                String strM43492a;
                long jCurrentTimeMillis;
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                if (C9224cz.m43499vf(C7456vf.this.f31344dt)) {
                    strM43492a = C9224cz.m43492a();
                    jCurrentTimeMillis = System.currentTimeMillis() - jCurrentTimeMillis2;
                } else {
                    strM43492a = null;
                    jCurrentTimeMillis = -1;
                }
                String str = strM43492a;
                long j = jCurrentTimeMillis;
                C7456vf c7456vf = C7456vf.this;
                C10923w.m53322vf(c7456vf.f31344dt, c7456vf.f31355w, (C7303vf) null, 2, c7456vf.mo31441ot() ? 1 : 0, str, j);
                if (C7456vf.this.f31453c != null) {
                    C7456vf.this.f31453c.mo44054i();
                }
            }

            @Override // com.byazt.p776xs.InterfaceC10828vf
            /* JADX INFO: renamed from: w */
            public void mo31537w() {
                if (C9230h.m43522vf()) {
                    AbstractC10288t abstractC10288t = C7456vf.this.f31344dt;
                    if (abstractC10288t != null && MediationConstant.ADN_PANGLE.equals(abstractC10288t.getAdNetWorkName())) {
                        if (!C9230h.m43519t()) {
                            String strM43495vf = C9224cz.m43495vf();
                            C7456vf c7456vf = C7456vf.this;
                            C10923w.m53316vf(c7456vf.f31344dt, c7456vf.f31355w, 3, 1, c7456vf.mo31441ot() ? 1 : 0, strM43495vf);
                            return;
                        }
                        C7456vf c7456vf2 = C7456vf.this;
                        C10923w.m53316vf(c7456vf2.f31344dt, c7456vf2.f31355w, 3, 0, c7456vf2.mo31441ot() ? 1 : 0, (String) null);
                    }
                    if (C7456vf.this.m31449pw()) {
                        return;
                    }
                    C7456vf.this.m31455ww();
                    if (C7456vf.this.f31453c != null) {
                        C7456vf.this.f31453c.mo44060w();
                        return;
                    }
                    return;
                }
                C7456vf.this.m31455ww();
                if (C7456vf.this.f31453c != null) {
                    C7456vf.this.f31453c.mo44060w();
                }
            }

            @Override // com.byazt.p776xs.InterfaceC10828vf
            /* JADX INFO: renamed from: vf */
            public void mo31536vf(@NonNull InterfaceC8368vf interfaceC8368vf) {
                if (C7456vf.this.f31453c != null) {
                    InterfaceC11070vf interfaceC11070vf = C7456vf.this.f31453c;
                    C7456vf c7456vf = C7456vf.this;
                    interfaceC11070vf.mo44059vf(C7453l.m31497vf(c7456vf.f31355w, interfaceC8368vf, c7456vf.f31344dt, (Map<String, Object>) null));
                }
            }
        };
        this.f31452a = new InterfaceC8010t() { // from class: com.byazt.cx.vf.4
            @Override // com.byazt.p723vn.InterfaceC10344vf
            /* JADX INFO: renamed from: vf */
            public void mo31523vf() {
                String strM43492a;
                long jCurrentTimeMillis;
                C7456vf.this.f31454ot = true;
                C7456vf.this.m31439cp();
                if (C7456vf.this.f31453c != null) {
                    C7456vf.this.f31453c.mo44057vf();
                }
                C9114ju.m42779vf().m42791mj(C7456vf.this.f31348i);
                if (C7456vf.this.f31344dt != null) {
                    C8651a.m40009vf(MediationConstant.TAG, C8652dt.m40015vf(C7456vf.this.f31348i, "show_listen") + "adSlotId：" + C7456vf.this.f31344dt.getAdNetworkSlotId() + "，广告类型：" + C10289vf.m50330vf(C7456vf.this.f31344dt.getAdNetworkPlatformId()));
                    C9121z c9121zM42840vf = C9121z.m42840vf();
                    C7456vf c7456vf = C7456vf.this;
                    c9121zM42840vf.m42845a(c7456vf.f31348i, c7456vf.f31344dt.getAdNetworkSlotId());
                }
                C7456vf c7456vf2 = C7456vf.this;
                c7456vf2.m31453vf(c7456vf2.f31353t);
                C7456vf c7456vf3 = C7456vf.this;
                c7456vf3.m31450t(c7456vf3.f31344dt);
                AbstractC10288t abstractC10288t = C7456vf.this.f31344dt;
                if (abstractC10288t != null) {
                    String adnName = abstractC10288t.getAdnName();
                    C7456vf c7456vf4 = C7456vf.this;
                    C7036t.m27075vf(adnName, c7456vf4.f31348i, c7456vf4.f31344dt.getAdNetworkSlotId());
                }
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                if (C9224cz.m43499vf(C7456vf.this.f31344dt)) {
                    strM43492a = C9224cz.m43492a();
                    jCurrentTimeMillis = System.currentTimeMillis() - jCurrentTimeMillis2;
                } else {
                    strM43492a = null;
                    jCurrentTimeMillis = -1;
                }
                String str = strM43492a;
                long j = jCurrentTimeMillis;
                C7456vf c7456vf5 = C7456vf.this;
                C10923w.m53321vf(c7456vf5.f31344dt, c7456vf5.f31355w, c7456vf5.mo31441ot() ? 1 : 0, str, j, false, C7456vf.this.m31392c());
                C7456vf c7456vf6 = C7456vf.this;
                C8908t.m41601vf(c7456vf6.f31348i, c7456vf6.f31344dt);
            }

            @Override // com.byazt.p723vn.InterfaceC10344vf
            /* JADX INFO: renamed from: vf */
            public void mo31524vf(@NonNull C7303vf c7303vf) {
                String strM43492a;
                long jCurrentTimeMillis;
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                if (C9224cz.m43499vf(C7456vf.this.f31344dt)) {
                    strM43492a = C9224cz.m43492a();
                    jCurrentTimeMillis = System.currentTimeMillis() - jCurrentTimeMillis2;
                } else {
                    strM43492a = null;
                    jCurrentTimeMillis = -1;
                }
                String str = strM43492a;
                long j = jCurrentTimeMillis;
                C7456vf c7456vf = C7456vf.this;
                C10923w.m53322vf(c7456vf.f31344dt, c7456vf.f31355w, c7303vf, 1, c7456vf.mo31441ot() ? 1 : 0, str, j);
                C7456vf.this.m31554vf(c7303vf);
            }

            @Override // com.byazt.p723vn.InterfaceC10344vf
            /* JADX INFO: renamed from: a */
            public void mo31519a() {
                String strM43492a;
                long jCurrentTimeMillis;
                C7456vf.this.m31440e();
                if (C7456vf.this.f31453c != null) {
                    C7456vf.this.f31453c.mo44052a();
                }
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                if (C9224cz.m43499vf(C7456vf.this.f31344dt)) {
                    strM43492a = C9224cz.m43492a();
                    jCurrentTimeMillis = System.currentTimeMillis() - jCurrentTimeMillis2;
                } else {
                    strM43492a = null;
                    jCurrentTimeMillis = -1;
                }
                String str = strM43492a;
                long j = jCurrentTimeMillis;
                C7456vf c7456vf = C7456vf.this;
                AbstractC10288t abstractC10288t = c7456vf.f31344dt;
                C10105a c10105a = c7456vf.f31355w;
                boolean zMo31441ot = c7456vf.mo31441ot();
                C10923w.m53320vf(abstractC10288t, c10105a, zMo31441ot ? 1 : 0, str, j, C7456vf.this.f31344dt.isClickListenRepeatOnce());
            }

            @Override // com.byazt.p723vn.InterfaceC10344vf
            /* JADX INFO: renamed from: t */
            public void mo31522t() {
                C7456vf.this.m31442p();
                C7456vf c7456vf = C7456vf.this;
                if (c7456vf.f31369qa) {
                    c7456vf.m31455ww();
                    if (C7456vf.this.f31453c != null) {
                        C7456vf.this.f31453c.mo44056t();
                    }
                }
            }

            @Override // com.byazt.p723vn.InterfaceC10344vf
            /* JADX INFO: renamed from: dt */
            public void mo31520dt() {
                if (C7456vf.this.f31453c != null) {
                    C7456vf.this.f31453c.mo44055mj();
                }
            }

            @Override // com.byazt.p723vn.InterfaceC10344vf
            /* JADX INFO: renamed from: i */
            public void mo31521i() {
                if (C7456vf.this.f31453c != null) {
                    C7456vf.this.f31453c.mo44061y();
                }
            }
        };
    }

    /* JADX INFO: renamed from: vf */
    public void m31558vf(C10105a c10105a, InterfaceC11069a interfaceC11069a) {
        super.m31438a(c10105a);
        this.f31355w = c10105a;
        this.f31455tn = interfaceC11069a;
        this.f31346g = this.f31456vf;
        mo31396g();
    }

    /* JADX INFO: renamed from: vf */
    public void m31557vf(Activity activity) {
        mo31443vf(activity, (Object) null, (String) null);
    }

    @Override // com.byazt.p315cx.AbstractC7448dt
    /* JADX INFO: renamed from: vf */
    public void mo31443vf(Activity activity, Object obj, String str) {
        if (activity == null) {
            C8651a.m40003dt(MediationConstant.TAG, "activity can not be null !");
        } else {
            m31552a(activity, obj, str);
            m31408vf(this.f31344dt);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m31552a(Activity activity, Object obj, String str) {
        super.m31452vf(activity, obj, str, new AbstractC7449fo.vf() { // from class: com.byazt.cx.vf.1
            @Override // com.byazt.p315cx.AbstractC7449fo.vf
            /* JADX INFO: renamed from: vf */
            public void mo31456vf() {
                C7456vf.this.m31554vf(new C7303vf(40052, C7303vf.m30599vf(40052)));
            }
        });
    }

    @Override // com.byazt.p315cx.AbstractC7447a
    /* JADX INFO: renamed from: f_ */
    public C7302t mo31394f_() {
        if (this.f31454ot) {
            return super.mo31394f_();
        }
        return null;
    }

    /* JADX INFO: renamed from: vf */
    public void m31559vf(InterfaceC11070vf interfaceC11070vf) {
        this.f31453c = interfaceC11070vf;
    }

    @Override // com.byazt.p315cx.AbstractC7449fo, com.byazt.p315cx.AbstractC7447a
    /* JADX INFO: renamed from: t */
    public void mo31404t() {
        if (this.f31344dt == null) {
            C10954vf.m53508vf().m53530vf(this.f31353t.m49393vf(false), this.f31348i, this.f31355w, m31398jq(), this.f31344dt);
        }
        super.mo31404t();
        this.f31453c = null;
        this.f31455tn = null;
    }

    @Override // com.byazt.p315cx.AbstractC7447a, com.byazt.p811zh.InterfaceC11068vf
    /* JADX INFO: renamed from: mj */
    public void mo31402mj() {
        InterfaceC11069a interfaceC11069a = this.f31455tn;
        if (interfaceC11069a != null) {
            interfaceC11069a.mo44067vf();
        }
    }

    @Override // com.byazt.p315cx.AbstractC7447a, com.byazt.p811zh.InterfaceC11068vf
    /* JADX INFO: renamed from: a */
    public void mo31390a(C7303vf c7303vf) {
        InterfaceC11069a interfaceC11069a = this.f31455tn;
        if (interfaceC11069a != null) {
            interfaceC11069a.mo44068vf(c7303vf);
        }
    }

    @Override // com.byazt.p315cx.AbstractC7447a, com.byazt.p811zh.InterfaceC11068vf
    /* JADX INFO: renamed from: y */
    public void mo31414y() {
        InterfaceC11069a interfaceC11069a = this.f31455tn;
        if (interfaceC11069a != null) {
            interfaceC11069a.mo44066a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m31554vf(final C7303vf c7303vf) {
        C8653i.m40024t(new Runnable() { // from class: com.byazt.cx.vf.2
            @Override // java.lang.Runnable
            public void run() {
                if (C7456vf.this.f31453c != null) {
                    C7456vf.this.f31453c.mo44058vf(c7303vf);
                }
            }
        });
    }

    @Override // com.byazt.p315cx.AbstractC7448dt, com.byazt.p315cx.AbstractC7449fo
    /* JADX INFO: renamed from: vf */
    public void mo31444vf(AbstractC10288t abstractC10288t, Activity activity, Object obj, String str) {
        if (abstractC10288t != null) {
            if (abstractC10288t.getSubAdType() == 1) {
                this.f31346g = this.f31452a;
            } else if (abstractC10288t.getSubAdType() == 2) {
                this.f31346g = this.f31456vf;
            }
        }
        super.mo31444vf(abstractC10288t, activity, obj, str);
    }
}
