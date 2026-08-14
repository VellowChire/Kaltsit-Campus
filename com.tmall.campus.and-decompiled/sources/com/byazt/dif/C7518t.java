package com.byazt.dif;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import com.byazt.bvr.C7288dt;
import com.byazt.hel.C8117i;
import com.byazt.kql.AbstractC8688t;
import com.byazt.kql.C8687mj;
import com.byazt.nqo.C9198a;
import com.byazt.p256af.C6965a;
import com.byazt.p271az.C7088k;
import com.byazt.p271az.C7104ox;
import com.byazt.p271az.C7116u;
import com.byazt.p271az.C7127yq;
import com.byazt.p278bf.C7178y;
import com.byazt.p364fe.C7762a;
import com.byazt.p396gr.C8050dt;
import com.byazt.p399gv.C8075y;
import com.byazt.p468js.C8573vf;
import com.byazt.p505ln.C8805a;
import com.byazt.p505ln.C8826qa;
import com.byazt.p521mh.InterfaceC8942vf;
import com.byazt.p575oy.C9389a;
import com.byazt.p575oy.C9390c;
import com.byazt.p575oy.C9407ot;
import com.byazt.p627rh.AbstractC9762w;
import com.byazt.p637rs.C9841t;
import com.byazt.p649se.AbstractC9903lg;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p691tz.AbstractRunnableC10183mj;
import com.byazt.p699ui.C10219vf;
import com.byazt.p721vl.InterfaceC10342vf;
import com.byazt.p746wm.C10473a;
import com.byazt.p746wm.C10474vf;
import com.byazt.p817zn.C11130mg;
import com.byazt.p817zn.C11134ot;
import com.byazt.p817zn.C11136po;
import com.byazt.wuj.C10554vf;
import com.byazt.xft.C10707dt;
import com.byazt.zjs.C11074a;
import com.byazt.zjs.C11075t;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.bytedance.sdk.openadsdk.core.component.reward.activity.TTRewardVideoActivity;
import com.bytedance.sdk.openadsdk.core.component.reward.activity.TTRewardVideoLandscapeActivity;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.byazt.dif.t */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_INDEX_CACHE, 15})
public class C7518t extends AbstractC9903lg {

    /* JADX INFO: renamed from: a */
    public final C7088k f31884a;

    /* JADX INFO: renamed from: cz */
    public String f31887cz;

    /* JADX INFO: renamed from: e */
    public C9841t f31889e;

    /* JADX INFO: renamed from: fo */
    public C10473a f31890fo;

    /* JADX INFO: renamed from: g */
    public C10474vf f31891g;

    /* JADX INFO: renamed from: h */
    public boolean f31892h;

    /* JADX INFO: renamed from: i */
    public String f31893i;

    /* JADX INFO: renamed from: jq */
    public boolean f31894jq;

    /* JADX INFO: renamed from: ju */
    public int f31895ju;

    /* JADX INFO: renamed from: l */
    public String f31896l;

    /* JADX INFO: renamed from: pw */
    public boolean f31901pw;

    /* JADX INFO: renamed from: qa */
    public String f31902qa;

    /* JADX INFO: renamed from: t */
    public final C7762a f31903t;

    /* JADX INFO: renamed from: vf */
    public final Context f31905vf;

    /* JADX INFO: renamed from: w */
    public long f31906w;

    /* JADX INFO: renamed from: y */
    public C10474vf f31907y;

    /* JADX INFO: renamed from: z */
    public InterfaceC8942vf f31908z;

    /* JADX INFO: renamed from: mj */
    public final AtomicBoolean f31898mj = new AtomicBoolean(false);

    /* JADX INFO: renamed from: lg */
    public int f31897lg = 1;

    /* JADX INFO: renamed from: tn */
    public int f31904tn = -1;

    /* JADX INFO: renamed from: c */
    public Double f31885c = null;

    /* JADX INFO: renamed from: ot */
    public boolean f31899ot = false;

    /* JADX INFO: renamed from: cp */
    public boolean f31886cp = false;

    /* JADX INFO: renamed from: p */
    public long f31900p = System.currentTimeMillis();

    /* JADX INFO: renamed from: dt */
    public boolean f31888dt = false;

    public C7518t(Context context, C7088k c7088k, C7762a c7762a) {
        this.f31905vf = context;
        this.f31884a = c7088k;
        this.f31903t = c7762a;
        this.f31896l = c7088k.hashCode() + c7088k.mo28151cp() + hashCode();
        C6965a.m26591vf(c7088k, c7762a, 7, getLifecycleId());
    }

    public void setSecondAdPage(boolean z) {
        this.f31901pw = z;
    }

    public void setInsertAdBundle(C9841t c9841t) {
        this.f31889e = c9841t;
    }

    public void setPreload() {
        if (this.f31898mj.get()) {
            return;
        }
        this.f31888dt = true;
    }

    public void setPlayAgainSourceRit(int i) {
        this.f31895ju = i;
    }

    public void setPlayAgainCount(int i) {
        this.f31897lg = i;
    }

    public void setPlayAgainRewardName(String str) {
        this.f31902qa = str;
    }

    public void setPlayAgainRewardAmount(String str) {
        this.f31887cz = str;
    }

    public void setVideoCacheCallbackResult(int i) {
        this.f31904tn = i;
    }

    @Override // com.byazt.p649se.AbstractC9903lg
    public void setRewardAdInteractionListener(C10474vf c10474vf) {
        if (this.f31898mj.get()) {
            C7519vf.m32177vf(this.f31896l, c10474vf);
        } else {
            this.f31907y = c10474vf;
        }
    }

    @Override // com.byazt.p649se.AbstractC9903lg
    public void setRewardPlayAgainInteractionListener(C10474vf c10474vf) {
        if (this.f31898mj.get()) {
            C7519vf.m32177vf(C7127yq.m29113vf(this.f31896l), c10474vf);
        } else {
            this.f31891g = c10474vf;
        }
    }

    @Override // com.byazt.p649se.AbstractC9903lg
    public void setRewardPlayAgainController(C10473a c10473a) {
        if (this.f31898mj.get()) {
            setCustomPlayAgain(true);
            C7519vf.m32176vf(C7127yq.m29107a(this.f31896l), c10473a);
        } else {
            this.f31890fo = c10473a;
        }
    }

    @Override // com.byazt.p649se.AbstractC9903lg
    public void setDownloadListener(C11075t c11075t) {
        this.f31908z = InterfaceC8942vf.vf.m41824vf(c11075t);
    }

    @Override // com.byazt.p649se.AbstractC9903lg
    public int getInteractionType() {
        C7088k c7088k = this.f31884a;
        if (c7088k == null) {
            return -1;
        }
        return c7088k.mo28209g();
    }

    @Override // com.byazt.p649se.AbstractC9903lg
    public int getRewardVideoAdType() {
        C7088k c7088k = this.f31884a;
        if (c7088k == null) {
            return -1;
        }
        if (C11134ot.m54451t(c7088k)) {
            return 2;
        }
        if (C11134ot.m54448dt(this.f31884a)) {
            return 1;
        }
        return C10554vf.m51549vf(this.f31884a) ? 3 : 0;
    }

    public void setExpirationTimestamp(long j) {
        this.f31906w = j;
    }

    @Override // com.byazt.p649se.AbstractC9903lg
    public long getExpirationTimestamp() {
        return this.f31906w;
    }

    @Override // com.byazt.p649se.AbstractC9903lg
    public AbstractC9762w getMediationManager() {
        return new C8050dt();
    }

    @Override // com.byazt.p649se.AbstractC9903lg
    public void showRewardVideoAd(Activity activity) {
        Intent intent;
        C6965a.m26583a(getLifecycleId());
        C7088k c7088k = this.f31884a;
        String strMo28488w_ = c7088k != null ? c7088k.mo28488w_() : "";
        C7088k c7088k2 = this.f31884a;
        new C8573vf.vf().m39622i(c7088k2 != null ? c7088k2.mo28171dt() : "0").m39625vf("rewarded_video").m39620a("show_start").m39621dt(strMo28488w_).m39627vf((InterfaceC10342vf) null);
        if (activity != null && activity.isFinishing()) {
            C8826qa.m41125dt("TTRewardVideoAdImpl", "showRewardVideoAd error1: activity is finishing");
            activity = null;
        }
        if (this.f31898mj.get()) {
            return;
        }
        C7088k c7088k3 = this.f31884a;
        if (c7088k3 != null) {
            C9198a.m43284vf(c7088k3, "rewarded_video", activity, this.f31893i, this.f31888dt);
        }
        this.f31898mj.set(true);
        C7088k c7088k4 = this.f31884a;
        if (c7088k4 == null || C7104ox.m28719lg(c7088k4) == null) {
            return;
        }
        if (getInteractionType() == 4) {
            C8075y.m36204vf(new AbstractRunnableC10183mj("reward_register_download") { // from class: com.byazt.dif.t.1
                @Override // java.lang.Runnable
                public void run() {
                    C7178y.m29416vf(C7518t.this.f31905vf, C7518t.this.f31884a, "rewarded_video").mo41819vf(C7518t.this.f31908z);
                }
            });
        }
        C9389a.m44356vf().put("reward_video_show_time", System.currentTimeMillis());
        Context context = activity == null ? this.f31905vf : activity;
        if (context == null) {
            context = C9390c.getContext();
        }
        m32165vf();
        if (this.f31884a.m28362qw() == 2) {
            intent = new Intent(context, (Class<?>) TTRewardVideoLandscapeActivity.class);
        } else {
            intent = new Intent(context, (Class<?>) TTRewardVideoActivity.class);
        }
        if (activity == null) {
            intent.addFlags(268435456);
        }
        if (this.f31892h) {
            intent.putExtra("is_play_again", true);
            intent.putExtra("play_again_count", this.f31897lg);
        } else {
            this.f31895ju = C11136po.m54514l(this.f31884a);
        }
        if (this.f31901pw) {
            intent.putExtra("is_second_page", true);
        }
        intent.putExtra("source_rit_id", this.f31895ju);
        intent.putExtra("custom_play_again", this.f31894jq);
        C7762a c7762a = this.f31903t;
        if (c7762a != null) {
            intent.putExtra("media_extra", c7762a.mo28817ju());
            intent.putExtra("userData", this.f31903t.mo28808cp());
            intent.putExtra("user_id", this.f31903t.mo28814h());
            intent.putExtra("reward_name", this.f31903t.mo28811e());
            intent.putExtra("reward_amount", this.f31903t.mo28823pw());
            intent.putExtra("is_adm", !TextUtils.isEmpty(this.f31903t.mo28821ot()));
        }
        if (this.f31892h && !TextUtils.isEmpty(this.f31902qa) && !TextUtils.isEmpty(this.f31887cz)) {
            intent.putExtra("reward_again_name", this.f31902qa);
            intent.putExtra("reward_again_amount", this.f31887cz);
        }
        intent.putExtra("is_preload", this.f31888dt);
        intent.putExtra("object_create_ts", this.f31900p);
        Double d = this.f31885c;
        intent.putExtra("_client_bidding_aution_price", d != null ? String.valueOf(d) : "");
        if (!TextUtils.isEmpty(this.f31893i)) {
            intent.putExtra("rit_scene", this.f31893i);
        }
        int i = this.f31904tn;
        if (i != -1) {
            intent.putExtra("key_video_cache_callback", i);
        }
        C11136po.m54564vf(intent, this.f31884a);
        intent.putExtra("multi_process_key", this.f31896l);
        C9841t c9841t = this.f31889e;
        if (c9841t != null) {
            intent.putExtra("insert_ad_bundle", c9841t.m47295g().toString());
        }
        m32166vf(context, intent);
        C10707dt.m52517vf().m52520vf(this.f31884a).m52519vf(7);
    }

    /* JADX INFO: renamed from: vf */
    private void m32165vf() {
        C7519vf.m32177vf(this.f31896l, new C10474vf(null) { // from class: com.byazt.dif.t.2
            @Override // com.byazt.p746wm.C10474vf
            /* JADX INFO: renamed from: vf */
            public void mo32172vf(Bundle bundle) {
                C6965a.m26596vf(C7518t.this.getLifecycleId(), false, bundle != null ? bundle.getBoolean("has_show_event") : false);
                if (C7518t.this.f31907y != null) {
                    C7518t.this.f31907y.mo32172vf(bundle);
                }
            }

            @Override // com.byazt.p746wm.C10474vf
            /* JADX INFO: renamed from: vf */
            public void mo32171vf() {
                C6965a.m26588t(C7518t.this.getLifecycleId());
                if (C7518t.this.f31907y != null) {
                    C7518t.this.f31907y.mo32171vf();
                }
            }

            @Override // com.byazt.p746wm.C10474vf
            /* JADX INFO: renamed from: a */
            public void mo32167a() {
                C6965a.m26589t(C7518t.this.getLifecycleId(), 1);
                if (C7518t.this.f31907y != null) {
                    C7518t.this.f31907y.mo32167a();
                }
            }

            @Override // com.byazt.p746wm.C10474vf
            /* JADX INFO: renamed from: t */
            public void mo32170t() {
                if (C7518t.this.f31907y != null) {
                    C7518t.this.f31907y.mo32170t();
                }
            }

            @Override // com.byazt.p746wm.C10474vf
            /* JADX INFO: renamed from: dt */
            public void mo32168dt() {
                if (C7518t.this.f31907y != null) {
                    C7518t.this.f31907y.mo32168dt();
                }
            }

            @Override // com.byazt.p746wm.C10474vf
            /* JADX INFO: renamed from: vf */
            public void mo32174vf(boolean z, int i, String str, int i2, String str2) {
                if (C7518t.this.f31907y != null) {
                    C7518t.this.f31907y.mo32174vf(z, i, str, i2, str2);
                }
            }

            @Override // com.byazt.p746wm.C10474vf
            /* JADX INFO: renamed from: vf */
            public void mo32173vf(boolean z, int i, Bundle bundle) {
                if (C7518t.this.f31907y != null) {
                    C7518t.this.f31907y.mo32173vf(z, i, bundle);
                }
            }

            @Override // com.byazt.p746wm.C10474vf
            /* JADX INFO: renamed from: i */
            public void mo32169i() {
                if (C7518t.this.f31907y != null) {
                    C7518t.this.f31907y.mo32169i();
                }
            }
        });
        if (this.f31891g != null) {
            C7519vf.m32177vf(C7127yq.m29113vf(this.f31896l), this.f31891g);
        }
        if (this.f31890fo != null) {
            setCustomPlayAgain(true);
            C7519vf.m32176vf(C7127yq.m29107a(this.f31896l), this.f31890fo);
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m32166vf(Context context, Intent intent) {
        C8805a.m40974vf(context, intent, new C8805a.vf() { // from class: com.byazt.dif.t.3
            @Override // com.byazt.p505ln.C8805a.vf
            /* JADX INFO: renamed from: vf */
            public void mo32159vf() {
            }

            @Override // com.byazt.p505ln.C8805a.vf
            /* JADX INFO: renamed from: vf */
            public void mo32160vf(Throwable th) {
                C8826qa.m41128t("TTRewardVideoAdImpl", "show reward video error: ", th);
            }
        });
        if (this.f31903t == null) {
            return;
        }
        C10219vf c10219vfM49880vf = C10219vf.m49880vf();
        C7762a c7762a = this.f31903t;
        c10219vfM49880vf.m49887vf(c7762a, c7762a.mo28810dt());
        if (C7127yq.m29114vf(this.f31884a)) {
            C10219vf.m49880vf().m49884a(this.f31903t, C7127yq.m29109dt(this.f31884a));
        }
        if (!this.f31901pw && !this.f31892h) {
            AbstractC8688t.m40277vf(7, this.f31884a);
        }
        preloadNextVideo();
    }

    public void preloadNextVideo() {
        if (this.f31884a == null || this.f31903t == null || this.f31892h || this.f31901pw || C9390c.m44357a().m52335ni() != 0) {
            return;
        }
        try {
            if (this.f31888dt) {
                C8687mj.m40272vf().m40284vf(this.f31903t);
            }
        } catch (Throwable unused) {
        }
    }

    @Override // com.byazt.p649se.AbstractC9903lg
    public Map<String, Object> getMediaExtraInfo() {
        C7088k c7088k = this.f31884a;
        if (c7088k == null) {
            return null;
        }
        Map<String, Object> mapM28372rm = c7088k.m28372rm();
        if (mapM28372rm == null) {
            mapM28372rm = new HashMap<>();
        }
        mapM28372rm.put("expireTimestamp", Long.valueOf(getExpirationTimestamp()));
        mapM28372rm.put("isRDEnable", Boolean.valueOf(C7116u.m28874dt(this.f31884a)));
        mapM28372rm.put("isPangle", Boolean.TRUE);
        mapM28372rm.put("adSceneType", Integer.valueOf(C7288dt.m30330vf(this.f31884a)));
        return mapM28372rm;
    }

    @Override // com.byazt.p649se.AbstractC9903lg
    public void showRewardVideoAd(Activity activity, Object obj, String str) {
        if (obj == null) {
            C8826qa.m41125dt("TTRewardVideoAdImpl", "The param ritScenes can not be null!");
            return;
        }
        String strM36494vf = C8117i.m36494vf(obj);
        if ("customize_scenes".equalsIgnoreCase(strM36494vf)) {
            this.f31893i = str;
        } else {
            this.f31893i = strM36494vf;
        }
        showRewardVideoAd(activity);
    }

    public void setPlayAgain(boolean z) {
        this.f31892h = z;
    }

    public void setMetaMd5(String str) {
        this.f31896l = str;
    }

    public void setCustomPlayAgain(boolean z) {
        this.f31894jq = z;
    }

    @Override // com.byazt.p649se.AbstractC9908y
    public void win(Double d) {
        if (this.f31899ot) {
            return;
        }
        C11130mg.m54433vf(this.f31884a, d);
        this.f31899ot = true;
    }

    @Override // com.byazt.p649se.AbstractC9908y
    public void loss(Double d, String str, String str2) {
        if (this.f31886cp) {
            return;
        }
        C11130mg.m54434vf(this.f31884a, d, str, str2);
        this.f31886cp = true;
    }

    @Override // com.byazt.p649se.AbstractC9908y
    public void setPrice(Double d) {
        this.f31885c = d;
    }

    @Override // com.byazt.p649se.AbstractC9908y
    public void setAdInteractionListener(C11074a c11074a) {
        C7088k c7088k = this.f31884a;
        if (c7088k != null) {
            C9407ot.m44700vf(c7088k.mo28330ot(), c11074a, C11074a.class);
        }
    }

    public String getLifecycleId() {
        C7088k c7088k = this.f31884a;
        if (c7088k == null) {
            return null;
        }
        return c7088k.m28347pw();
    }

    public void finalize() throws Throwable {
        super.finalize();
        C6965a.m26589t(getLifecycleId(), 3);
    }
}
