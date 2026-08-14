package com.byazt.p315cx;

import android.app.Activity;
import android.content.Context;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import com.byazt.p264aq.C7036t;
import com.byazt.p291bw.C7302t;
import com.byazt.p291bw.C7303vf;
import com.byazt.p315cx.AbstractC7449fo;
import com.byazt.p392gn.InterfaceC8007a;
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
import com.byazt.p776xs.InterfaceC10827a;
import com.byazt.p776xs.InterfaceC10828vf;
import com.byazt.p791yk.C10923w;
import com.byazt.p795yr.C10954vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import java.util.Map;

/* JADX INFO: renamed from: com.byazt.cx.y */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 217, MediaPlayer.MEDIA_PLAYER_OPTION_LOOP_START_TIME})
public class C7458y extends AbstractC7448dt implements InterfaceC8007a {

    /* JADX INFO: renamed from: a */
    public InterfaceC10828vf f31476a;

    /* JADX INFO: renamed from: tn */
    public boolean f31477tn;

    /* JADX INFO: renamed from: vf */
    public InterfaceC10827a f31478vf;

    public C7458y(Context context) {
        super(context);
        this.f31477tn = false;
    }

    /* JADX INFO: renamed from: vf */
    public void m31614vf(C10105a c10105a, @NonNull InterfaceC10827a interfaceC10827a) {
        super.m31438a(c10105a);
        this.f31478vf = interfaceC10827a;
        this.f31355w = c10105a;
        this.f31346g = this;
        mo31396g();
    }

    /* JADX INFO: renamed from: vf */
    public void m31613vf(Activity activity) {
        m31612a(activity, null, null);
    }

    /* JADX INFO: renamed from: a */
    public void m31612a(Activity activity, Object obj, String str) {
        mo31443vf(activity, obj, str);
    }

    @Override // com.byazt.p315cx.AbstractC7448dt
    @MainThread
    /* JADX INFO: renamed from: vf */
    public void mo31443vf(Activity activity, Object obj, String str) {
        super.m31452vf(activity, obj, str, new AbstractC7449fo.vf() { // from class: com.byazt.cx.y.1
            @Override // com.byazt.p315cx.AbstractC7449fo.vf
            /* JADX INFO: renamed from: vf */
            public void mo31456vf() {
                C7458y.this.m31609t(new C7303vf(40052, C7303vf.m30599vf(40052)));
            }
        });
        if (this.f31476a == null) {
            C8651a.m40009vf(MediationConstant.TAG, "注意：未设置GMFullVideoAdListener，将收不到广告播放/点击/关闭等回调信息");
        }
        m31408vf(this.f31344dt);
    }

    @Override // com.byazt.p315cx.AbstractC7447a
    /* JADX INFO: renamed from: f_ */
    public C7302t mo31394f_() {
        if (this.f31477tn) {
            return super.mo31394f_();
        }
        return null;
    }

    /* JADX INFO: renamed from: vf */
    public void m31615vf(InterfaceC10828vf interfaceC10828vf) {
        this.f31476a = interfaceC10828vf;
    }

    @Override // com.byazt.p315cx.AbstractC7449fo, com.byazt.p315cx.AbstractC7447a
    /* JADX INFO: renamed from: t */
    public void mo31404t() {
        if (this.f31344dt == null) {
            C10954vf.m53508vf().m53530vf(this.f31353t.m49393vf(false), this.f31348i, this.f31355w, m31398jq(), this.f31344dt);
        }
        super.mo31404t();
        this.f31476a = null;
        this.f31478vf = null;
    }

    @Override // com.byazt.p315cx.AbstractC7447a, com.byazt.p811zh.InterfaceC11068vf
    /* JADX INFO: renamed from: mj */
    public void mo31402mj() {
        InterfaceC10827a interfaceC10827a = this.f31478vf;
        if (interfaceC10827a != null) {
            interfaceC10827a.mo44074vf();
        }
    }

    @Override // com.byazt.p315cx.AbstractC7447a, com.byazt.p811zh.InterfaceC11068vf
    /* JADX INFO: renamed from: a */
    public void mo31390a(C7303vf c7303vf) {
        InterfaceC10827a interfaceC10827a = this.f31478vf;
        if (interfaceC10827a != null) {
            interfaceC10827a.mo44075vf(c7303vf);
        }
    }

    @Override // com.byazt.p315cx.AbstractC7447a, com.byazt.p811zh.InterfaceC11068vf
    /* JADX INFO: renamed from: y */
    public void mo31414y() {
        InterfaceC10827a interfaceC10827a = this.f31478vf;
        if (interfaceC10827a != null) {
            interfaceC10827a.mo44073a();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0056  */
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
        this.f31477tn = true;
        m31439cp();
        if (!C9230h.m43522vf() || (abstractC10288t = this.f31344dt) == null || !MediationConstant.ADN_PANGLE.equals(abstractC10288t.getAdNetWorkName())) {
            strM43495vf = null;
        } else {
            if (!C9230h.m43519t()) {
                m31454vf(true);
                C7303vf c7303vf = new C7303vf(40063, C7303vf.m30599vf(40063));
                C10923w.m53323vf(this.f31344dt, this.f31355w, c7303vf, 1, mo31441ot() ? 1 : 0, (String) null, 0L, C9224cz.m43495vf());
                m31609t(c7303vf);
                return;
            }
            if (C9230h.m43518mj()) {
                strM43495vf = C9224cz.m43495vf();
            }
        }
        InterfaceC10828vf interfaceC10828vf = this.f31476a;
        if (interfaceC10828vf != null) {
            interfaceC10828vf.mo31534vf();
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
        C10923w.m53319vf(this.f31344dt, this.f31355w, mo31441ot() ? 1 : 0, str, jCurrentTimeMillis, strM43495vf, false, m31392c());
        C9274vf.m43822mj(this.f31355w.mo49178c());
        C9274vf.m43824t(this.f31355w.mo49178c());
        C9424dt.m44994vf(1, this.f31355w.mo49178c(), this.f31344dt.getAdType(), this.f31344dt.getCpm());
        C8908t.m41601vf(this.f31348i, this.f31344dt);
    }

    @Override // com.byazt.p776xs.InterfaceC10828vf
    /* JADX INFO: renamed from: vf */
    public void mo31535vf(C7303vf c7303vf) {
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
        C10923w.m53322vf(this.f31344dt, this.f31355w, c7303vf, 1, mo31441ot() ? 1 : 0, strM43492a, jCurrentTimeMillis);
        m31609t(c7303vf);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x003d  */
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
        InterfaceC10828vf interfaceC10828vf;
        m31440e();
        if (C9230h.m43522vf()) {
            AbstractC10288t abstractC10288t = this.f31344dt;
            if (abstractC10288t != null && MediationConstant.ADN_PANGLE.equals(abstractC10288t.getAdNetWorkName())) {
                if (!C9230h.m43519t()) {
                    C10923w.m53316vf(this.f31344dt, this.f31355w, 5, 1, mo31441ot() ? 1 : 0, C9224cz.m43495vf());
                    return;
                }
                if (C9230h.m43526y()) {
                    strM43495vf = C9224cz.m43495vf();
                }
                if (!m31449pw()) {
                    interfaceC10828vf.mo31530g_();
                }
                str = strM43495vf;
            } else {
                strM43495vf = null;
                if (!m31449pw() && (interfaceC10828vf = this.f31476a) != null) {
                    interfaceC10828vf.mo31530g_();
                }
                str = strM43495vf;
            }
        } else {
            InterfaceC10828vf interfaceC10828vf2 = this.f31476a;
            if (interfaceC10828vf2 != null) {
                interfaceC10828vf2.mo31530g_();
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
        C9274vf.m43820i(this.f31355w.mo49178c());
        C10923w.m53318vf(this.f31344dt, this.f31355w, mo31441ot() ? 1 : 0, str2, jCurrentTimeMillis, str, this.f31344dt.isClickListenRepeatOnce());
    }

    @Override // com.byazt.p776xs.InterfaceC10828vf
    /* JADX INFO: renamed from: h_ */
    public void mo31531h_() {
        m31442p();
        if (this.f31369qa) {
            if (C9230h.m43522vf()) {
                AbstractC10288t abstractC10288t = this.f31344dt;
                if (abstractC10288t != null && MediationConstant.ADN_PANGLE.equals(abstractC10288t.getAdNetWorkName())) {
                    if (!C9230h.m43519t()) {
                        C10923w.m53316vf(this.f31344dt, this.f31355w, 2, 1, mo31441ot() ? 1 : 0, C9224cz.m43495vf());
                        return;
                    }
                    C10923w.m53316vf(this.f31344dt, this.f31355w, 2, 0, mo31441ot() ? 1 : 0, (String) null);
                }
                if (m31449pw()) {
                    return;
                }
                m31455ww();
                InterfaceC10828vf interfaceC10828vf = this.f31476a;
                if (interfaceC10828vf != null) {
                    interfaceC10828vf.mo31531h_();
                    return;
                }
                return;
            }
            m31455ww();
            InterfaceC10828vf interfaceC10828vf2 = this.f31476a;
            if (interfaceC10828vf2 != null) {
                interfaceC10828vf2.mo31531h_();
            }
        }
    }

    @Override // com.byazt.p776xs.InterfaceC10828vf
    /* JADX INFO: renamed from: dt */
    public void mo31529dt() {
        if (C9230h.m43522vf()) {
            AbstractC10288t abstractC10288t = this.f31344dt;
            if (abstractC10288t != null && MediationConstant.ADN_PANGLE.equals(abstractC10288t.getAdNetWorkName())) {
                if (!C9230h.m43519t()) {
                    C10923w.m53316vf(this.f31344dt, this.f31355w, 1, 1, mo31441ot() ? 1 : 0, C9224cz.m43495vf());
                    return;
                }
                C10923w.m53316vf(this.f31344dt, this.f31355w, 1, 0, mo31441ot() ? 1 : 0, (String) null);
            }
            if (m31449pw()) {
                return;
            }
            m31455ww();
            InterfaceC10828vf interfaceC10828vf = this.f31476a;
            if (interfaceC10828vf != null) {
                interfaceC10828vf.mo31529dt();
                return;
            }
            return;
        }
        m31455ww();
        InterfaceC10828vf interfaceC10828vf2 = this.f31476a;
        if (interfaceC10828vf2 != null) {
            interfaceC10828vf2.mo31529dt();
        }
    }

    @Override // com.byazt.p776xs.InterfaceC10828vf
    /* JADX INFO: renamed from: i */
    public void mo31532i() {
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
        C10923w.m53322vf(this.f31344dt, this.f31355w, (C7303vf) null, 2, mo31441ot() ? 1 : 0, strM43492a, jCurrentTimeMillis);
        InterfaceC10828vf interfaceC10828vf = this.f31476a;
        if (interfaceC10828vf != null) {
            interfaceC10828vf.mo31532i();
        }
    }

    @Override // com.byazt.p776xs.InterfaceC10828vf
    /* JADX INFO: renamed from: w */
    public void mo31537w() {
        if (C9230h.m43522vf()) {
            AbstractC10288t abstractC10288t = this.f31344dt;
            if (abstractC10288t != null && MediationConstant.ADN_PANGLE.equals(abstractC10288t.getAdNetWorkName())) {
                if (!C9230h.m43519t()) {
                    C10923w.m53316vf(this.f31344dt, this.f31355w, 3, 1, mo31441ot() ? 1 : 0, C9224cz.m43495vf());
                    return;
                }
                C10923w.m53316vf(this.f31344dt, this.f31355w, 3, 0, mo31441ot() ? 1 : 0, (String) null);
            }
            if (m31449pw()) {
                return;
            }
            m31455ww();
            InterfaceC10828vf interfaceC10828vf = this.f31476a;
            if (interfaceC10828vf != null) {
                interfaceC10828vf.mo31537w();
                return;
            }
            return;
        }
        m31455ww();
        InterfaceC10828vf interfaceC10828vf2 = this.f31476a;
        if (interfaceC10828vf2 != null) {
            interfaceC10828vf2.mo31537w();
        }
    }

    @Override // com.byazt.p776xs.InterfaceC10828vf
    /* JADX INFO: renamed from: vf */
    public void mo31536vf(@NonNull InterfaceC8368vf interfaceC8368vf) {
        InterfaceC10828vf interfaceC10828vf = this.f31476a;
        if (interfaceC10828vf != null) {
            interfaceC10828vf.mo31536vf(C7453l.m31497vf(this.f31355w, interfaceC8368vf, this.f31344dt, (Map<String, Object>) null));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: t */
    public void m31609t(final C7303vf c7303vf) {
        C8653i.m40024t(new Runnable() { // from class: com.byazt.cx.y.2
            @Override // java.lang.Runnable
            public void run() {
                if (C7458y.this.f31476a != null) {
                    C7458y.this.f31476a.mo31535vf(c7303vf);
                }
            }
        });
    }
}
