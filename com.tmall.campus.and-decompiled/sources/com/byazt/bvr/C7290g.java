package com.byazt.bvr;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.byazt.ogx.C9285a;
import com.byazt.p271az.C7061b;
import com.byazt.p271az.C7077g;
import com.byazt.p271az.C7088k;
import com.byazt.p271az.C7096mp;
import com.byazt.p271az.C7104ox;
import com.byazt.p271az.C7116u;
import com.byazt.p337dw.C7577a;
import com.byazt.p393go.TTBaseVideoActivity;
import com.byazt.p399gv.C8075y;
import com.byazt.p468js.C8567dt;
import com.byazt.p487kp.C8673a;
import com.byazt.p487kp.C8676g;
import com.byazt.p487kp.C8677i;
import com.byazt.p505ln.C8826qa;
import com.byazt.p575oy.C9390c;
import com.byazt.p575oy.C9420y;
import com.byazt.p610qo.C9619dt;
import com.byazt.p634rp.InterfaceC9811ju;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p759wz.C10635y;
import com.byazt.p817zn.C11112ab;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.byazt.bvr.g */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 188, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_SCFG_ADDRESS})
public class C7290g extends AbstractC7295vf {

    /* JADX INFO: renamed from: gn */
    public boolean f30618gn;

    /* JADX INFO: renamed from: n */
    public boolean f30619n;

    /* JADX INFO: renamed from: vf */
    public static int m30364vf(C7088k c7088k) {
        return 9;
    }

    @Override // com.byazt.bvr.AbstractC7287a
    /* JADX INFO: renamed from: au */
    public boolean mo30316au() {
        return false;
    }

    @Override // com.byazt.bvr.AbstractC7287a
    /* JADX INFO: renamed from: d */
    public void mo30318d() {
    }

    @Override // com.byazt.bvr.AbstractC7287a
    /* JADX INFO: renamed from: dd */
    public boolean mo30319dd() {
        return false;
    }

    @Override // com.byazt.bvr.AbstractC7295vf
    /* JADX INFO: renamed from: w */
    public boolean mo30356w() {
        return false;
    }

    @Override // com.byazt.bvr.AbstractC7287a
    /* JADX INFO: renamed from: xp */
    public boolean mo30327xp() {
        return false;
    }

    public C7290g(TTBaseVideoActivity tTBaseVideoActivity, C7088k c7088k) {
        super(tTBaseVideoActivity, c7088k);
        this.f30618gn = false;
        this.f30619n = false;
        this.f30619n = C7577a.m32423vf(c7088k) == 1;
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m30366vf(Context context, C7088k c7088k) {
        long jM28720mj;
        if (!C7061b.m27598dt(c7088k)) {
            return false;
        }
        if (C7096mp.m28597vf(c7088k)) {
            jM28720mj = ((long) C7096mp.m28587a(c7088k)) * 1000;
        } else {
            jM28720mj = C7104ox.m28719lg(c7088k) != null ? (long) (C7104ox.m28720mj(c7088k) * 1000.0d) : 0L;
        }
        long jMin = Math.min(C7116u.m28896vf(), (long) (jM28720mj * (c7088k.m28170dq() / 100.0f)));
        HashMap map = new HashMap(3);
        map.put("reward_countdown", Long.valueOf(jMin));
        map.put("event_tag", "rewarded_video");
        map.put("reward_live_scene", Integer.valueOf(C7577a.m32423vf(c7088k)));
        return C9285a.m43852vf().m43863vf(context, c7088k, (Map<String, Object>) map) == 0;
    }

    @Override // com.byazt.bvr.AbstractC7295vf
    /* JADX INFO: renamed from: vf */
    public C8673a mo30351vf(boolean z) {
        C8676g c8676g = new C8676g(this.f30678vf, this.f30654a, z);
        this.f30661g = c8676g;
        return c8676g;
    }

    @Override // com.byazt.bvr.AbstractC7295vf, com.byazt.bvr.AbstractC7287a
    /* JADX INFO: renamed from: t */
    public void mo30324t() {
        C8677i c8677i;
        this.f30678vf.m35867a(true, true);
        this.f30661g.m40137t(true);
        this.f30660fo.m40181t(false);
        this.f30665jq.m32555vf(false);
        int displayDpi = ((InterfaceC9811ju) C9619dt.getService("device_info_new")).getDisplayDpi();
        C7077g.vf vfVarM27930a = new C7077g.vf().m27957w(-1.0f).m27940i(-1.0f).m27935dt(-1.0f).m27944t(-1.0f).m27932a(-1L).m27951vf(-1L).m27936dt(-1).m27941i(-1).m27958w(-1024).m27945t(C9420y.m44864qa().m44872a() ? 1 : 2).m27931a(displayDpi).m27949vf(C11112ab.m54288w(C9390c.getContext())).m27930a(C11112ab.m54251mj(C9390c.getContext()));
        C7088k c7088k = this.f30654a;
        if (c7088k != null && c7088k.m28362qw() == 1 && (c8677i = this.f30660fo) != null) {
            vfVarM27930a.m27948vf(c8677i.m40194w() ? this.f30660fo.m40173fo() : (byte) 0);
        }
        vfVarM27930a.m27950vf(C10635y.m51835a(this.f30654a));
        C8567dt.m39506vf("click", this.f30654a, vfVarM27930a.m27956vf(), this.f30667l, true, this.f30678vf.m35901k(), -1, false, false);
    }

    @Override // com.byazt.bvr.AbstractC7295vf
    /* JADX INFO: renamed from: vf */
    public void mo30368vf(int i, int i2, Intent intent) {
        super.mo30368vf(i, i2, intent);
        if (i != 1) {
            this.f30678vf.finish();
            return;
        }
        if (intent == null || intent.getExtras() == null) {
            this.f30678vf.finish();
            return;
        }
        if (intent.getExtras().getLong("csj.reward_countdown_duration_ms") <= 0) {
            int i3 = intent.getExtras().getInt("csj.reward_auth_status", 0);
            if (this.f30619n && i3 == 1) {
                this.f30678vf.finish();
                return;
            }
            C8826qa.m41125dt("rewardAuthFlag", "verify rew....");
            this.f30678vf.mo35880dt(0);
            m30362g(true);
            this.f30678vf.m35917po().postDelayed(new Runnable() { // from class: com.byazt.bvr.g.1
                @Override // java.lang.Runnable
                public void run() {
                    C7290g.this.m30363kn();
                }
            }, 2000L);
            return;
        }
        this.f30678vf.finish();
    }

    @Override // com.byazt.bvr.AbstractC7295vf
    /* JADX INFO: renamed from: vf */
    public void mo30367vf(int i) {
        super.mo30367vf(i);
        if (i == 0) {
            m30363kn();
        }
    }

    @Override // com.byazt.bvr.AbstractC7295vf
    /* JADX INFO: renamed from: g */
    public View mo30339g() {
        FrameLayout frameLayout = new FrameLayout(this.f30678vf);
        frameLayout.setId(2114387959);
        frameLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        return frameLayout;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: kn */
    public void m30363kn() {
        if (this.f30618gn) {
            return;
        }
        this.f30618gn = true;
        m30362g(false);
        this.f30678vf.finish();
    }

    /* JADX INFO: renamed from: g */
    private void m30362g(final boolean z) {
        if (this.f30661g instanceof C8676g) {
            C8075y.m36205vf(new Runnable() { // from class: com.byazt.bvr.g.2
                @Override // java.lang.Runnable
                public void run() {
                    C8673a c8673a = C7290g.this.f30661g;
                    if (c8673a == null) {
                        return;
                    }
                    C8676g c8676g = (C8676g) c8673a;
                    if (z) {
                        c8676g.m40163a();
                    } else {
                        c8676g.m40164t();
                    }
                }
            });
        }
    }

    @Override // com.byazt.bvr.AbstractC7295vf
    /* JADX INFO: renamed from: n */
    public int mo30347n() {
        return m30364vf(this.f30654a);
    }
}
