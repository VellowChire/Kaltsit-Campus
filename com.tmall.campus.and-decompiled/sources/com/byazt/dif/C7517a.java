package com.byazt.dif;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import com.byazt.bvr.C7288dt;
import com.byazt.hel.C8117i;
import com.byazt.kql.AbstractC8688t;
import com.byazt.kql.C8684a;
import com.byazt.nqo.C9198a;
import com.byazt.p256af.C6965a;
import com.byazt.p271az.C7088k;
import com.byazt.p271az.C7104ox;
import com.byazt.p278bf.C7178y;
import com.byazt.p364fe.C7762a;
import com.byazt.p396gr.C8049a;
import com.byazt.p399gv.C8075y;
import com.byazt.p468js.C8573vf;
import com.byazt.p505ln.C8805a;
import com.byazt.p505ln.C8826qa;
import com.byazt.p521mh.InterfaceC8942vf;
import com.byazt.p575oy.C9389a;
import com.byazt.p575oy.C9390c;
import com.byazt.p575oy.C9407ot;
import com.byazt.p627rh.AbstractC9757dt;
import com.byazt.p637rs.C9841t;
import com.byazt.p649se.AbstractC9909z;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p691tz.AbstractRunnableC10183mj;
import com.byazt.p699ui.C10219vf;
import com.byazt.p721vl.InterfaceC10342vf;
import com.byazt.p817zn.C11130mg;
import com.byazt.p817zn.C11134ot;
import com.byazt.p817zn.C11136po;
import com.byazt.wuj.C10554vf;
import com.byazt.xft.C10707dt;
import com.byazt.ygc.C10905vf;
import com.byazt.zjs.C11074a;
import com.byazt.zjs.C11075t;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.bytedance.sdk.openadsdk.core.component.reward.activity.TTFullScreenVideoActivity;
import com.bytedance.sdk.openadsdk.core.component.reward.activity.TTFullScreenVideoLandscapeActivity;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.byazt.dif.a */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_INDEX_CACHE, 63})
public class C7517a extends AbstractC9909z {

    /* JADX INFO: renamed from: a */
    public final C7088k f31864a;

    /* JADX INFO: renamed from: cz */
    public boolean f31865cz;

    /* JADX INFO: renamed from: dt */
    public String f31866dt;

    /* JADX INFO: renamed from: h */
    public C10905vf f31869h;

    /* JADX INFO: renamed from: i */
    public long f31870i;

    /* JADX INFO: renamed from: ju */
    public C7762a f31871ju;

    /* JADX INFO: renamed from: lg */
    public InterfaceC8942vf f31873lg;

    /* JADX INFO: renamed from: mj */
    public final String f31874mj;

    /* JADX INFO: renamed from: qa */
    public C9841t f31875qa;

    /* JADX INFO: renamed from: vf */
    public final Context f31877vf;

    /* JADX INFO: renamed from: w */
    public final AtomicBoolean f31878w = new AtomicBoolean(false);

    /* JADX INFO: renamed from: y */
    public int f31879y = -1;

    /* JADX INFO: renamed from: g */
    public Double f31868g = null;

    /* JADX INFO: renamed from: fo */
    public boolean f31867fo = false;

    /* JADX INFO: renamed from: z */
    public boolean f31880z = false;

    /* JADX INFO: renamed from: l */
    public long f31872l = System.currentTimeMillis();

    /* JADX INFO: renamed from: t */
    public boolean f31876t = false;

    public C7517a(Context context, C7088k c7088k, C7762a c7762a) {
        this.f31877vf = context;
        this.f31864a = c7088k;
        this.f31871ju = c7762a;
        this.f31874mj = c7088k.hashCode() + c7088k.mo28151cp() + hashCode();
        C6965a.m26591vf(c7088k, c7762a, 8, getLifecycleId());
    }

    public void setSecondAdPage(boolean z) {
        this.f31865cz = z;
    }

    public void setInsertAdBundle(C9841t c9841t) {
        this.f31875qa = c9841t;
    }

    public void setPreload() {
        if (this.f31878w.get()) {
            return;
        }
        this.f31876t = true;
    }

    public void setVideoCacheCallbackResult(int i) {
        this.f31879y = i;
    }

    @Override // com.byazt.p649se.AbstractC9909z
    public void setFullScreenVideoAdInteractionListener(C10905vf c10905vf) {
        if (this.f31878w.get()) {
            C7519vf.m32178vf(this.f31874mj, c10905vf);
        }
        this.f31869h = c10905vf;
    }

    @Override // com.byazt.p649se.AbstractC9909z
    public void setDownloadListener(C11075t c11075t) {
        this.f31873lg = InterfaceC8942vf.vf.m41824vf(c11075t);
    }

    @Override // com.byazt.p649se.AbstractC9909z
    public int getInteractionType() {
        C7088k c7088k = this.f31864a;
        if (c7088k == null) {
            return -1;
        }
        return c7088k.mo28209g();
    }

    @Override // com.byazt.p649se.AbstractC9909z
    public void showFullScreenVideoAd(Activity activity) {
        Intent intent;
        C6965a.m26583a(getLifecycleId());
        C7088k c7088k = this.f31864a;
        String strMo28488w_ = c7088k != null ? c7088k.mo28488w_() : "";
        C7088k c7088k2 = this.f31864a;
        new C8573vf.vf().m39622i(c7088k2 != null ? c7088k2.mo28171dt() : "0").m39625vf("fullscreen_interstitial_ad").m39620a("show_start").m39621dt(strMo28488w_).m39627vf((InterfaceC10342vf) null);
        if (activity != null && activity.isFinishing()) {
            C8826qa.m41125dt("TTFullScreenVideoAdImpl", "showFullScreenVideoAd error1: activity is finishing");
            activity = null;
        }
        if (this.f31878w.get()) {
            return;
        }
        C7088k c7088k3 = this.f31864a;
        if (c7088k3 != null) {
            C9198a.m43284vf(c7088k3, "fullscreen_interstitial_ad", activity, this.f31866dt, this.f31876t);
        }
        this.f31878w.set(true);
        C7088k c7088k4 = this.f31864a;
        if (c7088k4 != null) {
            if (C7104ox.m28719lg(c7088k4) == null && this.f31864a.m28346pv() == null) {
                return;
            }
            if (getInteractionType() == 4) {
                C8075y.m36204vf(new AbstractRunnableC10183mj("full_register_download") { // from class: com.byazt.dif.a.1
                    @Override // java.lang.Runnable
                    public void run() {
                        C7178y.m29416vf(C7517a.this.f31877vf, C7517a.this.f31864a, "fullscreen_interstitial_ad").mo41819vf(C7517a.this.f31873lg);
                    }
                });
            }
            C9389a.m44356vf().get("full_video_show_time", System.currentTimeMillis());
            Context context = activity == null ? this.f31877vf : activity;
            if (context == null) {
                context = C9390c.getContext();
            }
            m32152vf();
            if (this.f31864a.m28362qw() == 2) {
                intent = new Intent(context, (Class<?>) TTFullScreenVideoLandscapeActivity.class);
            } else {
                intent = new Intent(context, (Class<?>) TTFullScreenVideoActivity.class);
            }
            if (activity == null) {
                intent.addFlags(268435456);
            }
            if (this.f31871ju != null) {
                intent.putExtra("is_adm", !TextUtils.isEmpty(r7.mo28821ot()));
            }
            intent.putExtra("is_preload", this.f31876t);
            intent.putExtra("object_create_ts", this.f31872l);
            Double d = this.f31868g;
            intent.putExtra("_client_bidding_aution_price", d != null ? String.valueOf(d) : "");
            if (!TextUtils.isEmpty(this.f31866dt)) {
                intent.putExtra("rit_scene", this.f31866dt);
            }
            int i = this.f31879y;
            if (i != -1) {
                intent.putExtra("key_video_cache_callback", i);
            }
            if (this.f31865cz) {
                intent.putExtra("is_second_page", true);
            }
            C11136po.m54564vf(intent, this.f31864a);
            intent.putExtra("multi_process_key", this.f31874mj);
            C9841t c9841t = this.f31875qa;
            if (c9841t != null) {
                intent.putExtra("insert_ad_bundle", c9841t.m47295g().toString());
            }
            m32153vf(context, intent);
            C10707dt.m52517vf().m52520vf(this.f31864a).m52519vf(8);
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m32152vf() {
        if (this.f31869h != null) {
            C7519vf.m32178vf(this.f31874mj, new C10905vf(null) { // from class: com.byazt.dif.a.2
                @Override // com.byazt.ygc.C10905vf
                /* JADX INFO: renamed from: vf */
                public void mo32158vf(Bundle bundle) {
                    C6965a.m26596vf(C7517a.this.getLifecycleId(), false, bundle != null ? bundle.getBoolean("has_show_event") : false);
                    if (C7517a.this.f31869h != null) {
                        C7517a.this.f31869h.mo32158vf(bundle);
                    }
                }

                @Override // com.byazt.ygc.C10905vf
                /* JADX INFO: renamed from: vf */
                public void mo32157vf() {
                    C6965a.m26588t(C7517a.this.getLifecycleId());
                    if (C7517a.this.f31869h != null) {
                        C7517a.this.f31869h.mo32157vf();
                    }
                }

                @Override // com.byazt.ygc.C10905vf
                /* JADX INFO: renamed from: a */
                public void mo32154a() {
                    C6965a.m26589t(C7517a.this.getLifecycleId(), 1);
                    if (C7517a.this.f31869h != null) {
                        C7517a.this.f31869h.mo32154a();
                    }
                }

                @Override // com.byazt.ygc.C10905vf
                /* JADX INFO: renamed from: t */
                public void mo32156t() {
                    if (C7517a.this.f31869h != null) {
                        C7517a.this.f31869h.mo32156t();
                    }
                }

                @Override // com.byazt.ygc.C10905vf
                /* JADX INFO: renamed from: dt */
                public void mo32155dt() {
                    if (C7517a.this.f31869h != null) {
                        C7517a.this.f31869h.mo32155dt();
                    }
                }
            });
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m32153vf(Context context, Intent intent) {
        C8805a.m40974vf(context, intent, new C8805a.vf() { // from class: com.byazt.dif.a.3
            @Override // com.byazt.p505ln.C8805a.vf
            /* JADX INFO: renamed from: vf */
            public void mo32159vf() {
            }

            @Override // com.byazt.p505ln.C8805a.vf
            /* JADX INFO: renamed from: vf */
            public void mo32160vf(Throwable th) {
                C8826qa.m41128t("TTFullScreenVideoAdImpl", "show full screen video error: ", th);
            }
        });
        if (this.f31871ju == null) {
            return;
        }
        C10219vf c10219vfM49880vf = C10219vf.m49880vf();
        C7762a c7762a = this.f31871ju;
        c10219vfM49880vf.m49887vf(c7762a, c7762a.mo28810dt());
        if (!this.f31865cz) {
            AbstractC8688t.m40277vf(8, this.f31864a);
        }
        preloadNextVideo();
    }

    public void preloadNextVideo() {
        if (this.f31864a == null || this.f31871ju == null || this.f31865cz || C9390c.m44357a().m52335ni() != 0) {
            return;
        }
        try {
            boolean z = this.f31876t;
            if (this.f31871ju == null || !z) {
                return;
            }
            C8684a.m40251vf().m40284vf(this.f31871ju);
        } catch (Throwable unused) {
        }
    }

    @Override // com.byazt.p649se.AbstractC9909z
    public void showFullScreenVideoAd(Activity activity, Object obj, String str) {
        if (obj == null) {
            C8826qa.m41125dt("TTFullScreenVideoAdImpl", "The param ritScenes can not be null!");
            return;
        }
        String strM36494vf = C8117i.m36494vf(obj);
        if ("customize_scenes".equalsIgnoreCase(strM36494vf)) {
            this.f31866dt = str;
        } else {
            this.f31866dt = strM36494vf;
        }
        showFullScreenVideoAd(activity);
    }

    @Override // com.byazt.p649se.AbstractC9909z
    public Map<String, Object> getMediaExtraInfo() {
        C7088k c7088k = this.f31864a;
        if (c7088k == null) {
            return null;
        }
        Map<String, Object> mapM28372rm = c7088k.m28372rm();
        mapM28372rm.put("expireTimestamp", Long.valueOf(getExpirationTimestamp()));
        mapM28372rm.put("adSceneType", Integer.valueOf(C7288dt.m30330vf(this.f31864a)));
        return mapM28372rm;
    }

    @Override // com.byazt.p649se.AbstractC9909z
    public int getFullVideoAdType() {
        C7088k c7088k = this.f31864a;
        if (c7088k == null) {
            return -1;
        }
        if (C11134ot.m54451t(c7088k)) {
            return 2;
        }
        if (C11134ot.m54448dt(this.f31864a)) {
            return 1;
        }
        return C10554vf.m51549vf(this.f31864a) ? 3 : 0;
    }

    public void setExpirationTimestamp(long j) {
        this.f31870i = j;
    }

    @Override // com.byazt.p649se.AbstractC9909z
    public long getExpirationTimestamp() {
        return this.f31870i;
    }

    @Override // com.byazt.p649se.AbstractC9909z
    public AbstractC9757dt getMediationManager() {
        return new C8049a();
    }

    @Override // com.byazt.p649se.AbstractC9908y
    public void win(Double d) {
        if (this.f31867fo) {
            return;
        }
        C11130mg.m54433vf(this.f31864a, d);
        this.f31867fo = true;
    }

    @Override // com.byazt.p649se.AbstractC9908y
    public void loss(Double d, String str, String str2) {
        if (this.f31880z) {
            return;
        }
        C11130mg.m54434vf(this.f31864a, d, str, str2);
        this.f31880z = true;
    }

    @Override // com.byazt.p649se.AbstractC9908y
    public void setPrice(Double d) {
        this.f31868g = d;
    }

    @Override // com.byazt.p649se.AbstractC9908y
    public void setAdInteractionListener(C11074a c11074a) {
        C7088k c7088k = this.f31864a;
        if (c7088k != null) {
            C9407ot.m44700vf(c7088k.mo28330ot(), c11074a, C11074a.class);
        }
    }

    public String getLifecycleId() {
        C7088k c7088k = this.f31864a;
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
