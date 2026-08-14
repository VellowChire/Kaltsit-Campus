package com.byazt.p315cx;

import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.byazt.p264aq.C7036t;
import com.byazt.p291bw.C7302t;
import com.byazt.p291bw.C7303vf;
import com.byazt.p315cx.AbstractC7449fo;
import com.byazt.p392gn.InterfaceC8007a;
import com.byazt.p392gn.InterfaceC8008dt;
import com.byazt.p392gn.InterfaceC8010t;
import com.byazt.p438ik.InterfaceC8368vf;
import com.byazt.p483kk.C8651a;
import com.byazt.p483kk.C8652dt;
import com.byazt.p483kk.C8653i;
import com.byazt.p507lq.InterfaceC8848a;
import com.byazt.p507lq.InterfaceC8849vf;
import com.byazt.p517md.C8908t;
import com.byazt.p538nc.C9114ju;
import com.byazt.p538nc.C9121z;
import com.byazt.p551nt.C9224cz;
import com.byazt.p551nt.C9230h;
import com.byazt.p551nt.C9234l;
import com.byazt.p559ob.C9274vf;
import com.byazt.p576oz.C9424dt;
import com.byazt.p628ri.C9763vf;
import com.byazt.p672td.C10105a;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p709ux.AbstractC10288t;
import com.byazt.p709ux.C10289vf;
import com.byazt.p791yk.C10923w;
import com.byazt.p795yr.C10954vf;
import com.byazt.vog.C10348a;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.byazt.cx.l */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 217, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_CHLO_COUNT})
public class C7453l extends AbstractC7449fo implements InterfaceC8008dt {

    /* JADX INFO: renamed from: a */
    public InterfaceC8849vf f31418a;

    /* JADX INFO: renamed from: c */
    public final InterfaceC8010t f31419c;

    /* JADX INFO: renamed from: ot */
    public final InterfaceC8007a f31420ot;

    /* JADX INFO: renamed from: qa */
    public C9763vf f31421qa;

    /* JADX INFO: renamed from: tn */
    public boolean f31422tn;

    /* JADX INFO: renamed from: vf */
    public InterfaceC8848a f31423vf;

    public C7453l(Context context) {
        super(context);
        this.f31422tn = false;
        this.f31419c = new InterfaceC8010t() { // from class: com.byazt.cx.l.4

            /* JADX INFO: renamed from: a */
            public final vf f31431a;

            @Override // com.byazt.p723vn.InterfaceC10344vf
            /* JADX INFO: renamed from: dt */
            public void mo31520dt() {
            }

            @Override // com.byazt.p723vn.InterfaceC10344vf
            /* JADX INFO: renamed from: i */
            public void mo31521i() {
            }

            {
                this.f31431a = new vf();
            }

            @Override // com.byazt.p723vn.InterfaceC10344vf
            /* JADX INFO: renamed from: vf */
            public void mo31523vf() {
                C7453l.this.f31422tn = true;
                this.f31431a.mo31534vf();
            }

            @Override // com.byazt.p723vn.InterfaceC10344vf
            /* JADX INFO: renamed from: vf */
            public void mo31524vf(@NonNull C7303vf c7303vf) {
                this.f31431a.mo31535vf(c7303vf);
            }

            @Override // com.byazt.p723vn.InterfaceC10344vf
            /* JADX INFO: renamed from: a */
            public void mo31519a() {
                this.f31431a.mo31530g_();
            }

            @Override // com.byazt.p723vn.InterfaceC10344vf
            /* JADX INFO: renamed from: t */
            public void mo31522t() {
                this.f31431a.mo31531h_();
            }
        };
        this.f31420ot = new vf();
    }

    /* JADX INFO: renamed from: vf */
    public void m31513vf(C10105a c10105a, @NonNull InterfaceC8848a interfaceC8848a) {
        m31407vf(c10105a);
        this.f31421qa = new C9763vf(this.f31348i);
        this.f31423vf = interfaceC8848a;
        this.f31346g = this;
        mo31396g();
    }

    @Override // com.byazt.p315cx.AbstractC7447a, com.byazt.p811zh.InterfaceC11068vf
    /* JADX INFO: renamed from: a */
    public void mo31390a(@NonNull C7303vf c7303vf) {
        InterfaceC8848a interfaceC8848a = this.f31423vf;
        if (interfaceC8848a != null) {
            interfaceC8848a.mo41210vf(c7303vf);
        }
    }

    @Override // com.byazt.p315cx.AbstractC7447a, com.byazt.p811zh.InterfaceC11068vf
    /* JADX INFO: renamed from: mj */
    public void mo31402mj() {
        InterfaceC8848a interfaceC8848a = this.f31423vf;
        if (interfaceC8848a != null) {
            interfaceC8848a.mo41209vf();
        }
    }

    @Override // com.byazt.p315cx.AbstractC7447a, com.byazt.p811zh.InterfaceC11068vf
    /* JADX INFO: renamed from: y */
    public void mo31414y() {
        InterfaceC8848a interfaceC8848a = this.f31423vf;
        if (interfaceC8848a != null) {
            interfaceC8848a.mo41208a();
        }
    }

    @MainThread
    /* JADX INFO: renamed from: vf */
    public void m31509vf(Activity activity, Object obj, String str) {
        m31452vf(activity, obj, str, new AbstractC7449fo.vf() { // from class: com.byazt.cx.l.1
            @Override // com.byazt.p315cx.AbstractC7449fo.vf
            /* JADX INFO: renamed from: vf */
            public void mo31456vf() {
                C7453l.this.m31496t(new C7303vf(40052, C7303vf.m30599vf(40052)));
            }
        });
        if (this.f31418a == null) {
            C8651a.m40009vf(MediationConstant.TAG, "注意：未设置GMRewardedAdListener，将收不到广告播放/点击/关闭等回调信息");
        }
        m31408vf(this.f31344dt);
    }

    @MainThread
    /* JADX INFO: renamed from: vf */
    public void m31508vf(Activity activity) {
        m31509vf(activity, (Object) null, (String) null);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0022  */
    @Override // com.byazt.p315cx.AbstractC7449fo
    /* JADX INFO: renamed from: vf */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void mo31444vf(AbstractC10288t abstractC10288t, Activity activity, Object obj, String str) {
        if (abstractC10288t != null) {
            if (abstractC10288t.getSubAdType() != 6) {
                if (abstractC10288t.getSubAdType() == 7) {
                    this.f31346g = this.f31420ot;
                } else if (abstractC10288t.getSubAdType() == 8) {
                    this.f31346g = this.f31419c;
                }
            } else {
                this.f31346g = this;
            }
        }
        super.mo31444vf(abstractC10288t, activity, obj, str);
    }

    @Override // com.byazt.p315cx.AbstractC7447a
    /* JADX INFO: renamed from: f_ */
    public C7302t mo31394f_() {
        if (this.f31422tn) {
            return super.mo31394f_();
        }
        return null;
    }

    /* JADX INFO: renamed from: vf */
    public void m31512vf(InterfaceC8849vf interfaceC8849vf) {
        this.f31418a = interfaceC8849vf;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m31501vf(InterfaceC8368vf interfaceC8368vf, int i) {
        String strM43492a;
        long jCurrentTimeMillis;
        int i2;
        int iIntValue;
        String str;
        Map<String, Object> mapMo31516dt;
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        if (C9224cz.m43499vf(this.f31344dt)) {
            strM43492a = C9224cz.m43492a();
            jCurrentTimeMillis = System.currentTimeMillis() - jCurrentTimeMillis2;
        } else {
            strM43492a = null;
            jCurrentTimeMillis = -1;
        }
        String str2 = strM43492a;
        long j = jCurrentTimeMillis;
        if (interfaceC8368vf != null && (mapMo31516dt = interfaceC8368vf.mo31516dt()) != null) {
            Integer num = (Integer) mapMo31516dt.get("reason");
            int iIntValue2 = num != null ? num.intValue() : 0;
            Integer num2 = (Integer) mapMo31516dt.get("errorCode");
            iIntValue = num2 != null ? num2.intValue() : 0;
            str = (String) mapMo31516dt.get(MediationConstant.KEY_ERROR_MSG);
            i2 = iIntValue2;
        } else {
            i2 = 0;
            iIntValue = 0;
            str = "";
        }
        C10923w.m53317vf(this.f31344dt, this.f31355w, i, str2, j, i2, iIntValue, str);
    }

    /* JADX INFO: renamed from: vf */
    public static InterfaceC8368vf m31497vf(final C10105a c10105a, final InterfaceC8368vf interfaceC8368vf, final AbstractC10288t abstractC10288t, final Map<String, Object> map) {
        if (interfaceC8368vf == null) {
            return null;
        }
        return new InterfaceC8368vf() { // from class: com.byazt.cx.l.2
            @Override // com.byazt.p438ik.InterfaceC8368vf
            /* JADX INFO: renamed from: vf */
            public boolean mo31518vf() {
                return interfaceC8368vf.mo31518vf();
            }

            @Override // com.byazt.p438ik.InterfaceC8368vf
            /* JADX INFO: renamed from: a */
            public float mo31515a() {
                return interfaceC8368vf.mo31515a();
            }

            @Override // com.byazt.p438ik.InterfaceC8368vf
            /* JADX INFO: renamed from: t */
            public String mo31517t() {
                return interfaceC8368vf.mo31517t();
            }

            @Override // com.byazt.p438ik.InterfaceC8368vf
            /* JADX INFO: renamed from: dt */
            public Map<String, Object> mo31516dt() {
                HashMap map2;
                Map<String, Object> mapMo31516dt = interfaceC8368vf.mo31516dt();
                if (mapMo31516dt != null && mapMo31516dt.size() > 0) {
                    map2 = new HashMap(mapMo31516dt);
                } else {
                    map2 = new HashMap();
                }
                Map map3 = map;
                if (map3 != null && !map3.isEmpty()) {
                    map2.putAll(map);
                }
                C7302t c7302tM43532vf = C9234l.m43532vf(c10105a, abstractC10288t, true);
                String strM30578ju = "";
                map2.put(MediationConstant.KEY_ADN_NAME, c7302tM43532vf != null ? c7302tM43532vf.m30580l() : "");
                if (c7302tM43532vf != null) {
                    strM30578ju = c7302tM43532vf.m30578ju();
                }
                map2.put("ecpm", strM30578ju);
                return map2;
            }
        };
    }

    @Override // com.byazt.p315cx.AbstractC7449fo, com.byazt.p315cx.AbstractC7447a
    /* JADX INFO: renamed from: t */
    public void mo31404t() {
        if (this.f31344dt == null) {
            C10954vf c10954vfM53508vf = C10954vf.m53508vf();
            List<AbstractC10288t> listM49393vf = this.f31353t.m49393vf(false);
            String str = this.f31348i;
            C10105a c10105a = this.f31355w;
            c10954vfM53508vf.m53530vf(listM49393vf, str, c10105a, c10105a.mo49192i(), this.f31344dt);
        }
        super.mo31404t();
        this.f31421qa.m47068t();
        this.f31423vf = null;
        this.f31418a = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: t */
    public void m31496t(final C7303vf c7303vf) {
        C8653i.m40024t(new Runnable() { // from class: com.byazt.cx.l.3
            @Override // java.lang.Runnable
            public void run() {
                if (C7453l.this.f31418a != null) {
                    C7453l.this.f31418a.mo31510vf(c7303vf);
                }
            }
        });
    }

    /* JADX INFO: renamed from: com.byazt.cx.l$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 217, 846})
    public class vf implements InterfaceC8007a {

        /* JADX INFO: renamed from: a */
        public volatile boolean f31436a;

        /* JADX INFO: renamed from: dt */
        public final Handler f31437dt;

        /* JADX INFO: renamed from: t */
        public volatile boolean f31438t;

        @Override // com.byazt.p776xs.InterfaceC10828vf
        /* JADX INFO: renamed from: vf */
        public void mo31536vf(@NonNull InterfaceC8368vf interfaceC8368vf) {
        }

        private vf() {
            this.f31436a = false;
            this.f31438t = false;
            this.f31437dt = new Handler(Looper.getMainLooper());
        }

        /* JADX WARN: Removed duplicated region for block: B:15:0x005e  */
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
            C7453l.this.f31422tn = true;
            m31528y();
            if (!C9230h.m43522vf() || (abstractC10288t = C7453l.this.f31344dt) == null || !MediationConstant.ADN_PANGLE.equals(abstractC10288t.getAdNetWorkName())) {
                strM43495vf = null;
            } else {
                if (!C9230h.m43519t()) {
                    C7453l.this.m31454vf(true);
                    C7303vf c7303vf = new C7303vf(40063, C7303vf.m30599vf(40063));
                    String strM43495vf2 = C9224cz.m43495vf();
                    C7453l c7453l = C7453l.this;
                    C10923w.m53323vf(c7453l.f31344dt, c7453l.f31355w, c7303vf, 1, 0, (String) null, 0L, strM43495vf2);
                    C7453l.this.m31496t(c7303vf);
                    return;
                }
                if (C9230h.m43518mj()) {
                    strM43495vf = C9224cz.m43495vf();
                }
            }
            if (C7453l.this.f31418a != null) {
                C7453l.this.f31418a.mo31507vf();
            }
            if (C7453l.this.f31421qa.m47072vf()) {
                C7453l.this.f31421qa.m47070vf(new C9763vf.a() { // from class: com.byazt.cx.l.vf.1
                    @Override // com.byazt.p628ri.C9763vf.a
                    /* JADX INFO: renamed from: vf */
                    public void mo31525vf(final InterfaceC8368vf interfaceC8368vf) {
                        C8653i.m40024t(new Runnable() { // from class: com.byazt.cx.l.vf.1.1
                            @Override // java.lang.Runnable
                            public void run() {
                                if (C7453l.this.f31418a != null) {
                                    C7453l.this.f31418a.mo31511vf(interfaceC8368vf);
                                    C7453l.this.m31501vf(interfaceC8368vf, 0);
                                }
                            }
                        });
                    }
                });
                C9763vf c9763vf = C7453l.this.f31421qa;
                C7453l c7453l2 = C7453l.this;
                c9763vf.m47071vf(c7453l2.f31355w, c7453l2.f31344dt);
            }
            C9114ju.m42779vf().m42791mj(C7453l.this.f31348i);
            if (C7453l.this.f31344dt != null) {
                C8651a.m40009vf(MediationConstant.TAG, C8652dt.m40015vf(C7453l.this.f31348i, "show_listen") + "adSlotId：" + C7453l.this.f31344dt.getAdNetworkSlotId() + "，广告类型：" + C10289vf.m50330vf(C7453l.this.f31344dt.getAdNetworkPlatformId()));
                C9121z c9121zM42840vf = C9121z.m42840vf();
                C7453l c7453l3 = C7453l.this;
                c9121zM42840vf.m42845a(c7453l3.f31348i, c7453l3.f31344dt.getAdNetworkSlotId());
            }
            C7453l c7453l4 = C7453l.this;
            c7453l4.m31453vf(c7453l4.f31353t);
            C7453l c7453l5 = C7453l.this;
            c7453l5.m31450t(c7453l5.f31344dt);
            AbstractC10288t abstractC10288t2 = C7453l.this.f31344dt;
            if (abstractC10288t2 != null) {
                String adnName = abstractC10288t2.getAdnName();
                C7453l c7453l6 = C7453l.this;
                C7036t.m27075vf(adnName, c7453l6.f31348i, c7453l6.f31344dt.getAdNetworkSlotId());
            }
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            if (C9224cz.m43499vf(C7453l.this.f31344dt)) {
                String strM43492a = C9224cz.m43492a();
                jCurrentTimeMillis = System.currentTimeMillis() - jCurrentTimeMillis2;
                str = strM43492a;
            } else {
                str = null;
                jCurrentTimeMillis = -1;
            }
            C7453l c7453l7 = C7453l.this;
            C10923w.m53319vf(c7453l7.f31344dt, c7453l7.f31355w, 0, str, jCurrentTimeMillis, strM43495vf, false, c7453l7.m31392c());
            C9274vf.m43822mj(C7453l.this.f31348i);
            C9274vf.m43824t(C7453l.this.f31348i);
            C9424dt.m44994vf(1, C7453l.this.f31355w.mo49178c(), C7453l.this.f31344dt.getAdType(), C7453l.this.f31344dt.getCpm());
            C7453l c7453l8 = C7453l.this;
            C8908t.m41601vf(c7453l8.f31348i, c7453l8.f31344dt);
        }

        @Override // com.byazt.p776xs.InterfaceC10828vf
        /* JADX INFO: renamed from: vf */
        public void mo31535vf(@NonNull C7303vf c7303vf) {
            String strM43492a;
            long jCurrentTimeMillis;
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            if (C9224cz.m43499vf(C7453l.this.f31344dt)) {
                strM43492a = C9224cz.m43492a();
                jCurrentTimeMillis = System.currentTimeMillis() - jCurrentTimeMillis2;
            } else {
                strM43492a = null;
                jCurrentTimeMillis = -1;
            }
            String str = strM43492a;
            long j = jCurrentTimeMillis;
            C7453l c7453l = C7453l.this;
            C10923w.m53322vf(c7453l.f31344dt, c7453l.f31355w, c7303vf, 1, 0, str, j);
            C7453l.this.m31496t(c7303vf);
        }

        /* JADX WARN: Removed duplicated region for block: B:15:0x003b  */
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
            if (!C9230h.m43522vf()) {
                if (C7453l.this.f31418a != null) {
                    C7453l.this.f31418a.mo31505i_();
                }
                str = null;
            } else {
                AbstractC10288t abstractC10288t = C7453l.this.f31344dt;
                if (abstractC10288t != null && MediationConstant.ADN_PANGLE.equals(abstractC10288t.getAdNetWorkName())) {
                    if (!C9230h.m43519t()) {
                        String strM43495vf2 = C9224cz.m43495vf();
                        C7453l c7453l = C7453l.this;
                        C10923w.m53316vf(c7453l.f31344dt, c7453l.f31355w, 5, 1, 0, strM43495vf2);
                        return;
                    } else {
                        if (C9230h.m43526y()) {
                            strM43495vf = C9224cz.m43495vf();
                        }
                        if (!C7453l.this.m31449pw()) {
                            C7453l.this.f31418a.mo31505i_();
                        }
                        str = strM43495vf;
                    }
                } else {
                    strM43495vf = null;
                    if (!C7453l.this.m31449pw() && C7453l.this.f31418a != null) {
                        C7453l.this.f31418a.mo31505i_();
                    }
                    str = strM43495vf;
                }
            }
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            if (C9224cz.m43499vf(C7453l.this.f31344dt)) {
                String strM43492a = C9224cz.m43492a();
                jCurrentTimeMillis = System.currentTimeMillis() - jCurrentTimeMillis2;
                str2 = strM43492a;
            } else {
                str2 = null;
                jCurrentTimeMillis = -1;
            }
            C9274vf.m43820i(C7453l.this.f31348i);
            C7453l c7453l2 = C7453l.this;
            AbstractC10288t abstractC10288t2 = c7453l2.f31344dt;
            C10923w.m53318vf(abstractC10288t2, c7453l2.f31355w, 0, str2, jCurrentTimeMillis, str, abstractC10288t2.isClickListenRepeatOnce());
        }

        @Override // com.byazt.p776xs.InterfaceC10828vf
        /* JADX INFO: renamed from: h_ */
        public void mo31531h_() {
            m31533mj();
            this.f31438t = true;
            if (C9230h.m43522vf()) {
                AbstractC10288t abstractC10288t = C7453l.this.f31344dt;
                if (abstractC10288t != null && MediationConstant.ADN_PANGLE.equals(abstractC10288t.getAdNetWorkName())) {
                    if (!C9230h.m43519t()) {
                        String strM43495vf = C9224cz.m43495vf();
                        C7453l c7453l = C7453l.this;
                        C10923w.m53316vf(c7453l.f31344dt, c7453l.f31355w, 2, 1, 0, strM43495vf);
                        return;
                    }
                    C7453l c7453l2 = C7453l.this;
                    C10923w.m53316vf(c7453l2.f31344dt, c7453l2.f31355w, 2, 0, 0, (String) null);
                }
                if (C7453l.this.m31449pw()) {
                    return;
                }
                C7453l.this.m31455ww();
                if (C7453l.this.f31418a != null) {
                    C7453l.this.f31418a.mo31506j_();
                    return;
                }
                return;
            }
            C7453l.this.m31455ww();
            if (C7453l.this.f31418a != null) {
                C7453l.this.f31418a.mo31506j_();
            }
        }

        @Override // com.byazt.p776xs.InterfaceC10828vf
        /* JADX INFO: renamed from: dt */
        public void mo31529dt() {
            if (C9230h.m43522vf()) {
                AbstractC10288t abstractC10288t = C7453l.this.f31344dt;
                if (abstractC10288t != null && MediationConstant.ADN_PANGLE.equals(abstractC10288t.getAdNetWorkName())) {
                    if (!C9230h.m43519t()) {
                        String strM43495vf = C9224cz.m43495vf();
                        C7453l c7453l = C7453l.this;
                        C10923w.m53316vf(c7453l.f31344dt, c7453l.f31355w, 1, 1, 0, strM43495vf);
                        return;
                    }
                    C7453l c7453l2 = C7453l.this;
                    C10923w.m53316vf(c7453l2.f31344dt, c7453l2.f31355w, 1, 0, 0, (String) null);
                }
                if (C7453l.this.m31449pw()) {
                    return;
                }
                C7453l.this.m31455ww();
                if (C7453l.this.f31421qa.m47072vf()) {
                    C7453l.this.f31421qa.m47067i();
                }
                if (C7453l.this.f31418a != null) {
                    C7453l.this.f31418a.mo31503dt();
                    return;
                }
                return;
            }
            C7453l.this.m31455ww();
            if (C7453l.this.f31421qa.m47072vf()) {
                C7453l.this.f31421qa.m47067i();
            }
            if (C7453l.this.f31418a != null) {
                C7453l.this.f31418a.mo31503dt();
            }
        }

        @Override // com.byazt.p776xs.InterfaceC10828vf
        /* JADX INFO: renamed from: i */
        public void mo31532i() {
            C7453l.this.mo31504i();
        }

        @Override // com.byazt.p776xs.InterfaceC10828vf
        /* JADX INFO: renamed from: w */
        public void mo31537w() {
            m31533mj();
            this.f31436a = true;
            if (C9230h.m43522vf()) {
                AbstractC10288t abstractC10288t = C7453l.this.f31344dt;
                if (abstractC10288t != null && MediationConstant.ADN_PANGLE.equals(abstractC10288t.getAdNetWorkName())) {
                    if (!C9230h.m43519t()) {
                        String strM43495vf = C9224cz.m43495vf();
                        C7453l c7453l = C7453l.this;
                        C10923w.m53316vf(c7453l.f31344dt, c7453l.f31355w, 3, 1, 0, strM43495vf);
                        return;
                    }
                    C7453l c7453l2 = C7453l.this;
                    C10923w.m53316vf(c7453l2.f31344dt, c7453l2.f31355w, 3, 0, 0, (String) null);
                }
                if (C7453l.this.m31449pw()) {
                    return;
                }
                C7453l.this.m31455ww();
                if (C7453l.this.f31421qa.m47072vf()) {
                    C7453l.this.f31421qa.m47065a();
                }
                if (C7453l.this.f31418a != null) {
                    C7453l.this.f31418a.mo31514w();
                    return;
                }
                return;
            }
            C7453l.this.m31455ww();
            if (C7453l.this.f31421qa.m47072vf()) {
                C7453l.this.f31421qa.m47065a();
            }
            if (C7453l.this.f31418a != null) {
                C7453l.this.f31418a.mo31514w();
            }
        }

        /* JADX INFO: renamed from: y */
        private void m31528y() {
            this.f31437dt.postDelayed(new Runnable() { // from class: com.byazt.cx.l.vf.2
                @Override // java.lang.Runnable
                public void run() {
                    if (vf.this.f31438t || vf.this.f31436a) {
                        vf.this.m31533mj();
                        return;
                    }
                    C7453l.this.mo31511vf(new InterfaceC8368vf() { // from class: com.byazt.cx.l.vf.2.1
                        @Override // com.byazt.p438ik.InterfaceC8368vf
                        /* JADX INFO: renamed from: vf */
                        public boolean mo31518vf() {
                            return true;
                        }

                        @Override // com.byazt.p438ik.InterfaceC8368vf
                        /* JADX INFO: renamed from: a */
                        public float mo31515a() {
                            if (C7453l.this.f31355w != null) {
                                return r0.mo49220td();
                            }
                            return 0.0f;
                        }

                        @Override // com.byazt.p438ik.InterfaceC8368vf
                        @Nullable
                        /* JADX INFO: renamed from: t */
                        public String mo31517t() {
                            C10105a c10105a = C7453l.this.f31355w;
                            return c10105a != null ? c10105a.mo49232ww() : "";
                        }

                        @Override // com.byazt.p438ik.InterfaceC8368vf
                        @Nullable
                        /* JADX INFO: renamed from: dt */
                        public Map<String, Object> mo31516dt() {
                            return new HashMap();
                        }
                    });
                    vf.this.m31533mj();
                }
            }, C10348a.m50529vf().m50537w());
        }

        /* JADX INFO: renamed from: mj */
        public void m31533mj() {
            this.f31437dt.removeCallbacksAndMessages(null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0050  */
    @Override // com.byazt.p507lq.InterfaceC8849vf
    /* JADX INFO: renamed from: vf */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void mo31507vf() {
        String strM43495vf;
        String str;
        long jCurrentTimeMillis;
        AbstractC10288t abstractC10288t;
        this.f31422tn = true;
        if (!C9230h.m43522vf() || (abstractC10288t = this.f31344dt) == null || !MediationConstant.ADN_PANGLE.equals(abstractC10288t.getAdNetWorkName())) {
            strM43495vf = null;
        } else {
            if (!C9230h.m43515a()) {
                m31454vf(true);
                C7303vf c7303vf = new C7303vf(40063, C7303vf.m30599vf(40063));
                C10923w.m53323vf(this.f31344dt, this.f31355w, c7303vf, 1, 0, (String) null, 0L, C9224cz.m43495vf());
                m31496t(c7303vf);
                return;
            }
            if (C9230h.m43516dt()) {
                strM43495vf = C9224cz.m43495vf();
            }
        }
        InterfaceC8849vf interfaceC8849vf = this.f31418a;
        if (interfaceC8849vf != null) {
            interfaceC8849vf.mo31507vf();
        }
        if (this.f31421qa.m47072vf()) {
            this.f31421qa.m47070vf(new C9763vf.a() { // from class: com.byazt.cx.l.5
                @Override // com.byazt.p628ri.C9763vf.a
                /* JADX INFO: renamed from: vf */
                public void mo31525vf(final InterfaceC8368vf interfaceC8368vf) {
                    C8653i.m40024t(new Runnable() { // from class: com.byazt.cx.l.5.1
                        @Override // java.lang.Runnable
                        public void run() {
                            if (C7453l.this.f31418a != null) {
                                C7453l.this.f31418a.mo31511vf(interfaceC8368vf);
                                C7453l.this.m31501vf(interfaceC8368vf, 0);
                            }
                        }
                    });
                }
            });
            this.f31421qa.m47071vf(this.f31355w, this.f31344dt);
        }
        C9114ju.m42779vf().m42791mj(this.f31348i);
        if (this.f31344dt != null) {
            C8651a.m40009vf(MediationConstant.TAG, C8652dt.m40015vf(this.f31348i, "show_listen") + "adSlotId：" + this.f31344dt.getAdNetworkSlotId() + "，广告类型：" + C10289vf.m50330vf(this.f31344dt.getAdNetworkPlatformId()));
            C9121z.m42840vf().m42845a(this.f31348i, this.f31344dt.getAdNetworkSlotId());
        }
        m31453vf(this.f31353t);
        m31450t(this.f31344dt);
        AbstractC10288t abstractC10288t2 = this.f31344dt;
        if (abstractC10288t2 != null) {
            C7036t.m27075vf(abstractC10288t2.getAdnName(), this.f31348i, this.f31344dt.getAdNetworkSlotId());
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        if (C9224cz.m43499vf(this.f31344dt)) {
            String strM43492a = C9224cz.m43492a();
            jCurrentTimeMillis = System.currentTimeMillis() - jCurrentTimeMillis2;
            str = strM43492a;
        } else {
            str = null;
            jCurrentTimeMillis = -1;
        }
        C10923w.m53319vf(this.f31344dt, this.f31355w, 0, str, jCurrentTimeMillis, strM43495vf, false, m31392c());
        C9274vf.m43822mj(this.f31355w.mo49178c());
        C9274vf.m43824t(this.f31355w.mo49178c());
        C9424dt.m44994vf(1, this.f31355w.mo49178c(), this.f31344dt.getAdType(), this.f31344dt.getCpm());
        C8908t.m41601vf(this.f31348i, this.f31344dt);
    }

    @Override // com.byazt.p507lq.InterfaceC8849vf
    /* JADX INFO: renamed from: vf */
    public void mo31510vf(@NonNull C7303vf c7303vf) {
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
        m31496t(c7303vf);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0040  */
    @Override // com.byazt.p507lq.InterfaceC8849vf
    /* JADX INFO: renamed from: i_ */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void mo31505i_() {
        String str;
        String str2;
        long jCurrentTimeMillis;
        String strM43495vf;
        InterfaceC8849vf interfaceC8849vf;
        C9274vf.m43820i(this.f31355w.mo49178c());
        if (C9230h.m43522vf()) {
            AbstractC10288t abstractC10288t = this.f31344dt;
            if (abstractC10288t != null && MediationConstant.ADN_PANGLE.equals(abstractC10288t.getAdNetWorkName())) {
                if (!C9230h.m43515a()) {
                    C10923w.m53316vf(this.f31344dt, this.f31355w, 5, 1, 0, C9224cz.m43495vf());
                    return;
                }
                if (C9230h.m43517i()) {
                    strM43495vf = C9224cz.m43495vf();
                }
                if (!m31449pw()) {
                    interfaceC8849vf.mo31505i_();
                }
                str = strM43495vf;
            } else {
                strM43495vf = null;
                if (!m31449pw() && (interfaceC8849vf = this.f31418a) != null) {
                    interfaceC8849vf.mo31505i_();
                }
                str = strM43495vf;
            }
        } else {
            InterfaceC8849vf interfaceC8849vf2 = this.f31418a;
            if (interfaceC8849vf2 != null) {
                interfaceC8849vf2.mo31505i_();
            }
            str = null;
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        if (C9224cz.m43499vf(this.f31344dt)) {
            String strM43492a = C9224cz.m43492a();
            jCurrentTimeMillis = System.currentTimeMillis() - jCurrentTimeMillis2;
            str2 = strM43492a;
        } else {
            str2 = null;
            jCurrentTimeMillis = -1;
        }
        AbstractC10288t abstractC10288t2 = this.f31344dt;
        C10923w.m53318vf(abstractC10288t2, this.f31355w, 0, str2, jCurrentTimeMillis, str, abstractC10288t2.isClickListenRepeatOnce());
    }

    @Override // com.byazt.p507lq.InterfaceC8849vf
    /* JADX INFO: renamed from: j_ */
    public void mo31506j_() {
        if (C9230h.m43522vf()) {
            AbstractC10288t abstractC10288t = this.f31344dt;
            if (abstractC10288t != null && MediationConstant.ADN_PANGLE.equals(abstractC10288t.getAdNetWorkName())) {
                if (!C9230h.m43515a()) {
                    C10923w.m53316vf(this.f31344dt, this.f31355w, 2, 1, 0, C9224cz.m43495vf());
                    return;
                }
                C10923w.m53316vf(this.f31344dt, this.f31355w, 2, 0, 0, (String) null);
            }
            if (m31449pw()) {
                return;
            }
            m31455ww();
            InterfaceC8849vf interfaceC8849vf = this.f31418a;
            if (interfaceC8849vf != null) {
                interfaceC8849vf.mo31506j_();
                return;
            }
            return;
        }
        m31455ww();
        InterfaceC8849vf interfaceC8849vf2 = this.f31418a;
        if (interfaceC8849vf2 != null) {
            interfaceC8849vf2.mo31506j_();
        }
    }

    @Override // com.byazt.p507lq.InterfaceC8849vf
    /* JADX INFO: renamed from: dt */
    public void mo31503dt() {
        if (C9230h.m43522vf()) {
            AbstractC10288t abstractC10288t = this.f31344dt;
            if (abstractC10288t != null && MediationConstant.ADN_PANGLE.equals(abstractC10288t.getAdNetWorkName())) {
                if (!C9230h.m43515a()) {
                    C10923w.m53316vf(this.f31344dt, this.f31355w, 1, 1, 0, C9224cz.m43495vf());
                    return;
                }
                C10923w.m53316vf(this.f31344dt, this.f31355w, 1, 0, 0, (String) null);
            }
            if (m31449pw()) {
                return;
            }
            m31455ww();
            if (this.f31421qa.m47072vf()) {
                this.f31421qa.m47067i();
            }
            InterfaceC8849vf interfaceC8849vf = this.f31418a;
            if (interfaceC8849vf != null) {
                interfaceC8849vf.mo31503dt();
                return;
            }
            return;
        }
        m31455ww();
        if (this.f31421qa.m47072vf()) {
            C8651a.m40000a("GROMORE_SS_REWARD_VERIFY", "onVideoComplete回调，M客户端调用M服务端激励回调.....");
            this.f31421qa.m47067i();
        }
        InterfaceC8849vf interfaceC8849vf2 = this.f31418a;
        if (interfaceC8849vf2 != null) {
            interfaceC8849vf2.mo31503dt();
        }
    }

    @Override // com.byazt.p507lq.InterfaceC8849vf
    /* JADX INFO: renamed from: i */
    public void mo31504i() {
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
        C10923w.m53322vf(this.f31344dt, this.f31355w, (C7303vf) null, 2, 0, strM43492a, jCurrentTimeMillis);
        InterfaceC8849vf interfaceC8849vf = this.f31418a;
        if (interfaceC8849vf != null) {
            interfaceC8849vf.mo31504i();
        }
    }

    @Override // com.byazt.p507lq.InterfaceC8849vf
    /* JADX INFO: renamed from: vf */
    public void mo31511vf(@NonNull InterfaceC8368vf interfaceC8368vf) {
        if (C9230h.m43522vf()) {
            AbstractC10288t abstractC10288t = this.f31344dt;
            if (abstractC10288t != null && MediationConstant.ADN_PANGLE.equals(abstractC10288t.getAdNetWorkName())) {
                if (!C9230h.m43515a()) {
                    C10923w.m53316vf(this.f31344dt, this.f31355w, 4, 1, 0, C9224cz.m43495vf());
                    return;
                }
                C10923w.m53316vf(this.f31344dt, this.f31355w, 4, 0, 0, C9230h.m43525w() ? C9224cz.m43495vf() : null);
            }
            if (m31449pw()) {
                return;
            }
            m31495a(interfaceC8368vf);
            return;
        }
        m31495a(interfaceC8368vf);
    }

    /* JADX INFO: renamed from: a */
    private void m31495a(InterfaceC8368vf interfaceC8368vf) {
        if (this.f31421qa.m47072vf()) {
            this.f31421qa.m47069vf(interfaceC8368vf, this.f31344dt);
            return;
        }
        InterfaceC8849vf interfaceC8849vf = this.f31418a;
        if (interfaceC8849vf != null) {
            interfaceC8849vf.mo31511vf(m31497vf(this.f31355w, interfaceC8368vf, this.f31344dt, (Map<String, Object>) null));
            m31501vf((InterfaceC8368vf) null, 0);
        }
    }

    @Override // com.byazt.p507lq.InterfaceC8849vf
    /* JADX INFO: renamed from: w */
    public void mo31514w() {
        if (C9230h.m43522vf()) {
            AbstractC10288t abstractC10288t = this.f31344dt;
            if (abstractC10288t != null && MediationConstant.ADN_PANGLE.equals(abstractC10288t.getAdNetWorkName())) {
                if (!C9230h.m43515a()) {
                    C10923w.m53316vf(this.f31344dt, this.f31355w, 3, 1, 0, C9224cz.m43495vf());
                    return;
                }
                C10923w.m53316vf(this.f31344dt, this.f31355w, 3, 0, 0, (String) null);
            }
            if (m31449pw()) {
                return;
            }
            m31455ww();
            if (this.f31421qa.m47072vf()) {
                this.f31421qa.m47065a();
            }
            InterfaceC8849vf interfaceC8849vf = this.f31418a;
            if (interfaceC8849vf != null) {
                interfaceC8849vf.mo31514w();
                return;
            }
            return;
        }
        m31455ww();
        if (this.f31421qa.m47072vf()) {
            this.f31421qa.m47065a();
        }
        InterfaceC8849vf interfaceC8849vf2 = this.f31418a;
        if (interfaceC8849vf2 != null) {
            interfaceC8849vf2.mo31514w();
        }
    }
}
