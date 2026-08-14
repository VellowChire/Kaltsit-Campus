package com.byazt.p806zc;

import android.content.Context;
import android.text.TextUtils;
import com.byazt.p271az.C7081h;
import com.byazt.p271az.C7088k;
import com.byazt.p399gv.C8075y;
import com.byazt.p468js.C8567dt;
import com.byazt.p505ln.C8820mg;
import com.byazt.p505ln.C8826qa;
import com.byazt.p575oy.C9390c;
import com.byazt.p575oy.C9400jq;
import com.byazt.p575oy.InterfaceC9408p;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p809zf.C11065a;
import com.byazt.uwb.InterfaceC10279g;
import com.byazt.wuu.C10556t;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.zc.t */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_SET_LIVE_ABR_CHECK_ENHANCE, 15})
public class C11053t {

    /* JADX INFO: renamed from: a */
    public final C7081h f50692a;

    /* JADX INFO: renamed from: dt */
    public String f50693dt;

    /* JADX INFO: renamed from: i */
    public final AtomicBoolean f50694i = new AtomicBoolean(true);

    /* JADX INFO: renamed from: mj */
    public Map<String, Object> f50695mj;

    /* JADX INFO: renamed from: t */
    public final Context f50696t;

    /* JADX INFO: renamed from: vf */
    public InterfaceC10279g f50697vf;

    /* JADX INFO: renamed from: w */
    public a f50698w;

    /* JADX INFO: renamed from: com.byazt.zc.t$a */
    public interface a {
        /* JADX INFO: renamed from: vf */
        void mo48319vf();

        /* JADX INFO: renamed from: vf */
        void mo48320vf(String str, boolean z);
    }

    /* JADX INFO: renamed from: com.byazt.zc.t$vf */
    public interface vf {
        /* JADX INFO: renamed from: vf */
        void mo35722vf();
    }

    public C11053t(InterfaceC10279g interfaceC10279g, C7081h c7081h, Context context, Map<String, Object> map) {
        this.f50697vf = interfaceC10279g;
        this.f50696t = context;
        this.f50692a = c7081h;
        this.f50695mj = map;
    }

    /* JADX INFO: renamed from: vf */
    public C11053t m53967vf(String str) {
        this.f50693dt = str;
        return this;
    }

    /* JADX INFO: renamed from: vf */
    public void m53968vf(a aVar) {
        this.f50698w = aVar;
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m53965vf(InterfaceC10279g interfaceC10279g, boolean z) {
        C7081h c7081hMo28407tn = interfaceC10279g != null ? interfaceC10279g.mo28407tn() : null;
        return c7081hMo28407tn != null && c7081hMo28407tn.m28002a(z);
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m53964vf(C7081h c7081h, boolean z) {
        return c7081h != null && c7081h.m28002a(z);
    }

    /* JADX INFO: renamed from: vf */
    public int m53966vf(final vf vfVar) {
        C7081h c7081h = this.f50692a;
        m53960vf(c7081h);
        m53954a(c7081h);
        C9400jq.m44657w().postDelayed(new Runnable() { // from class: com.byazt.zc.t.1
            @Override // java.lang.Runnable
            public void run() {
                vf vfVar2 = vfVar;
                if (vfVar2 != null) {
                    vfVar2.mo35722vf();
                }
            }
        }, 500L);
        return 1;
    }

    /* JADX INFO: renamed from: vf */
    private void m53960vf(C7081h c7081h) {
        if (c7081h == null || TextUtils.isEmpty(c7081h.m28003dt())) {
            return;
        }
        final String strM28003dt = c7081h.m28003dt();
        C8075y.m36205vf(new Runnable() { // from class: com.byazt.zc.t.2
            @Override // java.lang.Runnable
            public void run() {
                try {
                    C8820mg.m41050a(C11053t.this.f50696t.getApplicationContext(), strM28003dt, 0, 17, 0, 0);
                } catch (Throwable th) {
                    C8826qa.m41139vf(th);
                }
            }
        });
    }

    /* JADX INFO: renamed from: a */
    private void m53954a(final C7081h c7081h) {
        if (c7081h == null) {
            return;
        }
        try {
            C9390c.m44358vf().mo44466vf(c7081h.m28001a(), new InterfaceC9408p.t<C11065a>() { // from class: com.byazt.zc.t.3
                @Override // com.byazt.p575oy.InterfaceC9408p.t
                /* JADX INFO: renamed from: vf */
                public void mo44703vf(int i, String str) {
                    C11053t.this.m53959vf();
                    C11053t.this.m53957t(c7081h);
                }

                @Override // com.byazt.p575oy.InterfaceC9408p.t
                /* JADX INFO: renamed from: vf, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
                public void mo44704vf(C11065a c11065a) {
                    if (c11065a == null || !c11065a.m53977g() || TextUtils.isEmpty(c11065a.m53978i())) {
                        C11053t.this.m53959vf();
                        C11053t.this.m53957t(c7081h);
                    } else {
                        try {
                            C11053t.this.m53963vf(new JSONObject(c11065a.m53978i()));
                        } catch (Throwable unused) {
                        }
                    }
                }
            });
        } catch (Throwable th) {
            C8826qa.m41139vf(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m53959vf() {
        C8567dt.m39450a(C10556t.m51574vf(this.f50697vf, this.f50695mj), this.f50693dt, 4);
        a aVar = this.f50698w;
        if (aVar != null) {
            aVar.mo48320vf("net_fail", false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m53963vf(JSONObject jSONObject) {
        try {
            if (jSONObject.has("is_apply_coupon")) {
                m53956a(jSONObject);
            }
        } catch (Throwable unused) {
            m53959vf();
        }
    }

    /* JADX INFO: renamed from: a */
    private void m53956a(JSONObject jSONObject) {
        boolean zOptBoolean = jSONObject.optBoolean("is_apply_coupon");
        String strOptString = jSONObject.optString("error_type");
        C7088k c7088kM51574vf = C10556t.m51574vf(this.f50697vf, this.f50695mj);
        if (zOptBoolean && "success".equals(strOptString)) {
            C8567dt.m39450a(c7088kM51574vf, this.f50693dt, 1);
        } else if (zOptBoolean && "has_applied".equals(strOptString)) {
            C8567dt.m39450a(c7088kM51574vf, this.f50693dt, 2);
        } else if (!zOptBoolean) {
            C8567dt.m39450a(c7088kM51574vf, this.f50693dt, 3);
        }
        if (this.f50698w != null) {
            if (zOptBoolean && "success".equals(strOptString)) {
                this.f50698w.mo48319vf();
            } else {
                this.f50698w.mo48320vf(strOptString, zOptBoolean);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: t */
    public void m53957t(C7081h c7081h) {
        if (this.f50694i.getAndSet(false)) {
            m53954a(c7081h);
        }
    }
}
