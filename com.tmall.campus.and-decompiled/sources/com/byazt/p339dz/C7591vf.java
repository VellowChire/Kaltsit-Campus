package com.byazt.p339dz;

import android.app.Activity;
import android.text.TextUtils;
import android.view.View;
import android.webkit.DownloadListener;
import com.byazt.p271az.C7076fo;
import com.byazt.p271az.C7088k;
import com.byazt.p278bf.C7178y;
import com.byazt.p370fm.NativeExpressView;
import com.byazt.p386gf.C7966vf;
import com.byazt.p393go.TTBaseVideoActivity;
import com.byazt.p456jc.C8500vf;
import com.byazt.p468js.C8567dt;
import com.byazt.p505ln.C8826qa;
import com.byazt.p521mh.InterfaceC8941t;
import com.byazt.p521mh.InterfaceC8942vf;
import com.byazt.p575oy.C9390c;
import com.byazt.p575oy.InterfaceC9398h;
import com.byazt.p623rd.InterfaceC9730t;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p691tz.AbstractRunnableC10183mj;
import com.byazt.p691tz.C10182i;
import com.byazt.p759wz.AbstractC10633vf;
import com.byazt.p759wz.C10631mj;
import com.byazt.p759wz.C10635y;
import com.byazt.p817zn.C11136po;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.dz.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 153, 16})
public class C7591vf {

    /* JADX INFO: renamed from: a */
    public InterfaceC8941t f32304a;

    /* JADX INFO: renamed from: i */
    public TTBaseVideoActivity f32309i;

    /* JADX INFO: renamed from: mj */
    public String f32313mj;

    /* JADX INFO: renamed from: w */
    public C7088k f32317w;

    /* JADX INFO: renamed from: y */
    public String f32318y;

    /* JADX INFO: renamed from: vf */
    public final Map<String, InterfaceC8941t> f32316vf = Collections.synchronizedMap(new HashMap());

    /* JADX INFO: renamed from: dt */
    public final t f32305dt = new t();

    /* JADX INFO: renamed from: t */
    public View f32315t = null;

    /* JADX INFO: renamed from: g */
    public long f32307g = 0;

    /* JADX INFO: renamed from: fo */
    public long f32306fo = 0;

    /* JADX INFO: renamed from: z */
    public long f32319z = 0;

    /* JADX INFO: renamed from: l */
    public long f32311l = 0;

    /* JADX INFO: renamed from: ju */
    public long f32310ju = 0;

    /* JADX INFO: renamed from: h */
    public long f32308h = 0;

    /* JADX INFO: renamed from: qa */
    public boolean f32314qa = true;

    /* JADX INFO: renamed from: lg */
    public boolean f32312lg = false;

    /* JADX INFO: renamed from: com.byazt.dz.vf$a */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo32607a(boolean z, long j, long j2, String str, String str2);

        /* JADX INFO: renamed from: t */
        void mo32608t(boolean z, long j, long j2, String str, String str2);

        /* JADX INFO: renamed from: vf */
        void mo32609vf(boolean z);

        /* JADX INFO: renamed from: vf */
        void mo32610vf(boolean z, long j, long j2, String str, String str2);

        /* JADX INFO: renamed from: vf */
        void mo32611vf(boolean z, long j, String str, String str2);

        /* JADX INFO: renamed from: vf */
        void mo32612vf(boolean z, String str, String str2);
    }

    /* JADX INFO: renamed from: com.byazt.dz.vf$vf */
    public interface vf {
        /* JADX INFO: renamed from: vf */
        void mo32614vf(View view, C7076fo c7076fo);

        /* JADX INFO: renamed from: vf */
        void mo32615vf(String str, JSONObject jSONObject);
    }

    public C7591vf(TTBaseVideoActivity tTBaseVideoActivity) {
        this.f32309i = tTBaseVideoActivity;
    }

    /* JADX INFO: renamed from: vf */
    public void m32600vf(C7088k c7088k, String str, String str2) {
        if (this.f32312lg) {
            return;
        }
        this.f32312lg = true;
        this.f32317w = c7088k;
        this.f32313mj = str;
        m32592y();
        this.f32318y = str2;
    }

    /* JADX INFO: renamed from: y */
    private void m32592y() {
        C7088k c7088k = this.f32317w;
        if (c7088k == null || c7088k.mo28209g() != 4) {
            return;
        }
        this.f32304a = C7178y.m29416vf(this.f32309i, this.f32317w, this.f32313mj);
    }

    /* JADX INFO: renamed from: vf */
    public void m32598vf() {
        C7088k c7088k;
        if (this.f32304a == null && (c7088k = this.f32317w) != null && c7088k.mo28209g() == 4) {
            this.f32304a = C7178y.m29416vf(this.f32309i, this.f32317w, this.f32313mj);
        }
    }

    /* JADX INFO: renamed from: a */
    public InterfaceC8941t m32593a() {
        return this.f32304a;
    }

    /* JADX INFO: renamed from: t */
    public boolean m32597t() {
        return this.f32304a != null;
    }

    /* JADX INFO: renamed from: dt */
    public void m32594dt() {
        InterfaceC8941t interfaceC8941t = this.f32304a;
        if (interfaceC8941t != null) {
            interfaceC8941t.mo41816vf((Activity) this.f32309i, false);
            this.f32304a.mo41805a();
        }
        for (Map.Entry<String, InterfaceC8941t> entry : this.f32316vf.entrySet()) {
            if (entry.getValue() != null) {
                entry.getValue().mo41805a();
            }
        }
    }

    /* JADX INFO: renamed from: i */
    public void m32595i() {
        for (Map.Entry<String, InterfaceC8941t> entry : this.f32316vf.entrySet()) {
            if (entry.getValue() != null) {
                entry.getValue();
            }
        }
    }

    /* JADX INFO: renamed from: w */
    public void m32605w() {
        InterfaceC8941t interfaceC8941t = this.f32304a;
        if (interfaceC8941t != null) {
            interfaceC8941t.mo41811t();
        }
        for (Map.Entry<String, InterfaceC8941t> entry : this.f32316vf.entrySet()) {
            if (entry.getValue() != null) {
                entry.getValue().mo41811t();
            }
        }
        try {
            m32588vf(this.f32318y);
        } catch (Throwable th) {
            C8826qa.m41128t("RewardFullDownloadManager", "remove from ITTAppDownloadListener throw Exception : ", th);
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m32588vf(String str) {
        C10182i.m49720a(new dt("executeMultiProcessAppDownloadCallBack", str), 5);
    }

    /* JADX INFO: renamed from: vf */
    public static InterfaceC9398h m32587vf(int i) {
        return InterfaceC9398h.vf.m44647vf(C8500vf.m38931vf(C9390c.getContext()).m38934vf(i));
    }

    /* JADX INFO: renamed from: vf */
    public void m32601vf(final a aVar) {
        InterfaceC8941t interfaceC8941t = this.f32304a;
        if (interfaceC8941t == null) {
            return;
        }
        interfaceC8941t.mo41819vf(new InterfaceC8942vf() { // from class: com.byazt.dz.vf.1
            @Override // com.byazt.p521mh.InterfaceC8942vf
            /* JADX INFO: renamed from: vf */
            public void mo29633vf() {
                boolean z;
                if (System.currentTimeMillis() - C7591vf.this.f32307g > NativeExpressView.f33328tn) {
                    C7591vf.this.f32307g = System.currentTimeMillis();
                    z = true;
                } else {
                    z = false;
                }
                a aVar2 = aVar;
                if (aVar2 != null) {
                    aVar2.mo32609vf(z);
                }
            }

            @Override // com.byazt.p521mh.InterfaceC8942vf
            /* JADX INFO: renamed from: vf */
            public void mo29634vf(long j, long j2, String str, String str2) {
                boolean z;
                if (System.currentTimeMillis() - C7591vf.this.f32319z > NativeExpressView.f33328tn) {
                    C7591vf.this.f32319z = System.currentTimeMillis();
                    z = true;
                } else {
                    z = false;
                }
                boolean z2 = z;
                a aVar2 = aVar;
                if (aVar2 != null) {
                    aVar2.mo32610vf(z2, j, j2, str, str2);
                }
            }

            @Override // com.byazt.p521mh.InterfaceC8942vf
            /* JADX INFO: renamed from: a */
            public void mo29631a(long j, long j2, String str, String str2) {
                boolean z;
                if (System.currentTimeMillis() - C7591vf.this.f32306fo > NativeExpressView.f33328tn) {
                    C7591vf.this.f32306fo = System.currentTimeMillis();
                    z = true;
                } else {
                    z = false;
                }
                boolean z2 = z;
                a aVar2 = aVar;
                if (aVar2 != null) {
                    aVar2.mo32607a(z2, j, j2, str, str2);
                }
            }

            @Override // com.byazt.p521mh.InterfaceC8942vf
            /* JADX INFO: renamed from: t */
            public void mo29632t(long j, long j2, String str, String str2) {
                boolean z;
                if (System.currentTimeMillis() - C7591vf.this.f32311l > NativeExpressView.f33328tn) {
                    C7591vf.this.f32311l = System.currentTimeMillis();
                    z = true;
                } else {
                    z = false;
                }
                boolean z2 = z;
                a aVar2 = aVar;
                if (aVar2 != null) {
                    aVar2.mo32608t(z2, j, j2, str, str2);
                }
            }

            @Override // com.byazt.p521mh.InterfaceC8942vf
            /* JADX INFO: renamed from: vf */
            public void mo29635vf(long j, String str, String str2) {
                boolean z;
                if (System.currentTimeMillis() - C7591vf.this.f32310ju > NativeExpressView.f33328tn) {
                    C7591vf.this.f32310ju = System.currentTimeMillis();
                    z = true;
                } else {
                    z = false;
                }
                boolean z2 = z;
                a aVar2 = aVar;
                if (aVar2 != null) {
                    aVar2.mo32611vf(z2, j, str, str2);
                }
            }

            @Override // com.byazt.p521mh.InterfaceC8942vf
            /* JADX INFO: renamed from: vf */
            public void mo29636vf(String str, String str2) {
                boolean z;
                if (System.currentTimeMillis() - C7591vf.this.f32308h > NativeExpressView.f33328tn) {
                    C7591vf.this.f32308h = System.currentTimeMillis();
                    z = true;
                } else {
                    z = false;
                }
                a aVar2 = aVar;
                if (aVar2 != null) {
                    aVar2.mo32612vf(z, str, str2);
                }
            }
        });
    }

    /* JADX INFO: renamed from: vf */
    public void m32604vf(String str, boolean z) {
        if (this.f32316vf.containsKey(str)) {
            InterfaceC8941t interfaceC8941t = this.f32316vf.get(str);
            if (interfaceC8941t != null) {
                if (z) {
                    interfaceC8941t.mo41814vf(C10635y.m51845vf(this.f32317w));
                }
                if (interfaceC8941t instanceof AbstractC10633vf) {
                    ((AbstractC10633vf) interfaceC8941t).m51827y().m39930vf(this.f32314qa);
                } else if (interfaceC8941t instanceof C10631mj) {
                    ((C10631mj) interfaceC8941t).m51793y().m39930vf(this.f32314qa);
                }
                interfaceC8941t.mo41821vf(C11136po.m54482cp(this.f32317w), false);
                return;
            }
            return;
        }
        InterfaceC8941t interfaceC8941tM29415vf = C7178y.m29415vf(this.f32309i, str, this.f32317w, this.f32313mj);
        if (z) {
            interfaceC8941tM29415vf.mo41814vf(C10635y.m51845vf(this.f32317w));
        }
        if (interfaceC8941tM29415vf instanceof AbstractC10633vf) {
            ((AbstractC10633vf) interfaceC8941tM29415vf).m51827y().m39930vf(this.f32314qa);
        } else if (interfaceC8941tM29415vf instanceof C10631mj) {
            ((C10631mj) interfaceC8941tM29415vf).m51793y().m39930vf(this.f32314qa);
        }
        this.f32316vf.put(str, interfaceC8941tM29415vf);
        interfaceC8941tM29415vf.mo41821vf(C11136po.m54482cp(this.f32317w), false);
    }

    /* JADX INFO: renamed from: vf */
    public void m32602vf(final vf vfVar) {
        this.f32304a.mo41815vf(1, new InterfaceC9730t.vf() { // from class: com.byazt.dz.vf.2
            @Override // com.byazt.p623rd.InterfaceC9730t.vf
            /* JADX INFO: renamed from: vf */
            public boolean mo32606vf(int i, String str, String str2, String str3, Object obj) {
                if (i == 1 && !TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
                    boolean z = str2.equals("rewarded_video") || str2.equals("fullscreen_interstitial_ad");
                    if (z && str3.equals("click_start")) {
                        vfVar.mo32614vf(C7591vf.this.f32315t, new C7076fo());
                        C7591vf.this.f32315t = null;
                        return true;
                    }
                    if (z) {
                        str3.hashCode();
                        if (str3.equals("click_continue")) {
                            C8567dt.m39455a(C7591vf.this.f32317w, str2, "click_play_continue", (Map<String, Object>) null);
                        } else if (str3.equals("click_pause")) {
                            C8567dt.m39455a(C7591vf.this.f32317w, str2, "click_play_pause", (Map<String, Object>) null);
                            return true;
                        }
                    }
                }
                return true;
            }
        });
    }

    /* JADX INFO: renamed from: vf */
    public void m32599vf(View view, vf vfVar, C7076fo c7076fo) {
        if (this.f32304a != null && view != null) {
            if (view.getId() == 2114387609) {
                vfVar.mo32615vf("click_play_star_level", (JSONObject) null);
                return;
            }
            if (view.getId() == 2114387630) {
                vfVar.mo32615vf("click_play_star_nums", (JSONObject) null);
                return;
            } else if (view.getId() == 2114387875) {
                vfVar.mo32615vf("click_play_source", (JSONObject) null);
                return;
            } else {
                if (view.getId() == 2114387793) {
                    vfVar.mo32615vf("click_play_logo", (JSONObject) null);
                    return;
                }
                return;
            }
        }
        vfVar.mo32614vf(view, c7076fo);
    }

    /* JADX INFO: renamed from: mj */
    public t m32596mj() {
        return this.f32305dt;
    }

    /* JADX INFO: renamed from: vf */
    public void m32603vf(C7966vf.vf vfVar) {
        InterfaceC8941t interfaceC8941t = this.f32304a;
        if (interfaceC8941t != null) {
            interfaceC8941t.mo41818vf(vfVar);
        }
    }

    /* JADX INFO: renamed from: com.byazt.dz.vf$dt */
    @InterfaceC10114vf(m49241vf = {0, 1, 153, 1292})
    public static class dt extends AbstractRunnableC10183mj {

        /* JADX INFO: renamed from: vf */
        public final String f32324vf;

        public dt(String str, String str2) {
            super(str);
            this.f32324vf = str2;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                C7591vf.m32587vf(3).mo44644vf(this.f32324vf, "recycleRes", 0L, 0L, "", "");
            } catch (Throwable th) {
                C8826qa.m41128t("RewardFullDownloadManager", "executeAppDownloadCallback execute throw Exception : ", th);
            }
        }
    }

    /* JADX INFO: renamed from: com.byazt.dz.vf$t */
    @InterfaceC10114vf(m49241vf = {0, 1, 153, MediaPlayer.MEDIA_PLAYER_OPTION_RENDER_DEVICE})
    public class t implements DownloadListener {

        /* JADX INFO: renamed from: a */
        public boolean f32325a = true;

        public t() {
        }

        /* JADX INFO: renamed from: vf */
        public void m32613vf(boolean z) {
            this.f32325a = z;
        }

        @Override // android.webkit.DownloadListener
        public void onDownloadStart(String str, String str2, String str3, String str4, long j) {
            m32613vf(this.f32325a);
            C7591vf.this.m32604vf(str, true);
            C7591vf.this.f32309i.mo31124vf(1);
        }
    }
}
