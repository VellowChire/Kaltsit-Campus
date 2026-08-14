package com.byazt.gsp;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.FrameLayout;
import com.anythink.core.common.p119f.C4577b;
import com.byazt.dif.C7518t;
import com.byazt.gsp.InterfaceC8060vf;
import com.byazt.ivl.C8456i;
import com.byazt.kql.C8685dt;
import com.byazt.kql.C8687mj;
import com.byazt.p271az.C7127yq;
import com.byazt.p363fd.AbstractC7758vf;
import com.byazt.p363fd.C7755a;
import com.byazt.p399gv.C8075y;
import com.byazt.p440im.TTProgressBar;
import com.byazt.p456jc.C8500vf;
import com.byazt.p468js.C8567dt;
import com.byazt.p505ln.C8819lg;
import com.byazt.p505ln.C8820mg;
import com.byazt.p575oy.C9390c;
import com.byazt.p575oy.InterfaceC9398h;
import com.byazt.p649se.AbstractC9903lg;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p691tz.AbstractRunnableC10183mj;
import com.byazt.p691tz.C10182i;
import com.byazt.p699ui.C10219vf;
import com.byazt.p743wj.InterfaceC10458vf;
import com.byazt.p817zn.C11112ab;
import com.byazt.p817zn.C11136po;
import com.byazt.qrv.C9658mj;
import com.byazt.tpb.AbstractC10135fo;
import java.util.concurrent.atomic.AtomicBoolean;
import org.android.agoo.common.AgooConstants;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.gsp.a */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 613, 63})
public class C8058a implements InterfaceC8060vf {

    /* JADX INFO: renamed from: a */
    public AbstractC7758vf f34800a;

    /* JADX INFO: renamed from: vf */
    public final InterfaceC8060vf.vf f34810vf;

    /* JADX INFO: renamed from: w */
    public int f34811w;

    /* JADX INFO: renamed from: y */
    public boolean f34812y;

    /* JADX INFO: renamed from: t */
    public final AtomicBoolean f34809t = new AtomicBoolean(false);

    /* JADX INFO: renamed from: dt */
    public final AtomicBoolean f34801dt = new AtomicBoolean(false);

    /* JADX INFO: renamed from: i */
    public final AtomicBoolean f34805i = new AtomicBoolean(false);

    /* JADX INFO: renamed from: mj */
    public int f34808mj = 0;

    /* JADX INFO: renamed from: g */
    public boolean f34803g = true;

    /* JADX INFO: renamed from: fo */
    public String f34802fo = "";

    /* JADX INFO: renamed from: z */
    public String f34813z = "";

    /* JADX INFO: renamed from: l */
    public String f34807l = "";

    /* JADX INFO: renamed from: ju */
    public String f34806ju = "";

    /* JADX INFO: renamed from: h */
    public String f34804h = "";

    public C8058a(InterfaceC8060vf.vf vfVar) {
        this.f34810vf = vfVar;
    }

    @Override // com.byazt.gsp.InterfaceC8060vf
    /* JADX INFO: renamed from: vf */
    public void mo36133vf(boolean z) {
        this.f34805i.set(z);
    }

    @Override // com.byazt.gsp.InterfaceC8060vf
    /* JADX INFO: renamed from: vf */
    public void mo36131vf(int i) {
        this.f34808mj = i;
    }

    @Override // com.byazt.gsp.InterfaceC8060vf
    /* JADX INFO: renamed from: a */
    public void mo36123a(boolean z) {
        this.f34812y = z;
    }

    @Override // com.byazt.gsp.InterfaceC8060vf
    /* JADX INFO: renamed from: a */
    public void mo36121a(int i) {
        this.f34811w = i;
    }

    @Override // com.byazt.gsp.InterfaceC8060vf
    /* JADX INFO: renamed from: vf */
    public boolean mo36134vf() {
        return this.f34805i.get();
    }

    @Override // com.byazt.gsp.InterfaceC8060vf
    /* JADX INFO: renamed from: t */
    public boolean mo36130t(int i) {
        InterfaceC8060vf.vf vfVar = this.f34810vf;
        if (vfVar == null || vfVar.getActivity() == null || this.f34810vf.mo35978vf() == null || this.f34809t.get() || !this.f34803g) {
            return false;
        }
        if (i == 1) {
            InterfaceC8060vf.vf vfVar2 = this.f34810vf;
            vfVar2.mo35979vf(0, m36114vf(vfVar2.getActivity()));
            m36109g();
            C8567dt.m39493vf(this.f34810vf.mo35978vf(), "reward_endcard", "reward_again", "endcard");
        } else {
            if (i == 2) {
                return m36107fo();
            }
            if (i == 3) {
                InterfaceC8060vf.vf vfVar3 = this.f34810vf;
                vfVar3.mo35979vf(0, m36114vf(vfVar3.getActivity()));
                m36109g();
                C8567dt.m39493vf(this.f34810vf.mo35978vf(), "reward_endcard", "reward_again", "videoplaying");
            }
        }
        return true;
    }

    @Override // com.byazt.gsp.InterfaceC8060vf
    /* JADX INFO: renamed from: a */
    public boolean mo36124a() {
        return this.f34801dt.get();
    }

    @Override // com.byazt.gsp.InterfaceC8060vf
    /* JADX INFO: renamed from: t */
    public void mo36128t() {
        AbstractC7758vf abstractC7758vf = this.f34800a;
        if (abstractC7758vf != null) {
            abstractC7758vf.mo34071t();
        }
        m36120z();
    }

    @Override // com.byazt.gsp.InterfaceC8060vf
    /* JADX INFO: renamed from: dt */
    public void mo36125dt() {
        InterfaceC8060vf.vf vfVar = this.f34810vf;
        if (vfVar == null || vfVar.getActivity() == null || this.f34810vf.mo35978vf() == null || !C7127yq.m29114vf(this.f34810vf.mo35978vf())) {
            return;
        }
        if (!this.f34812y) {
            boolean z = this.f34808mj == 0;
            this.f34810vf.mo35980vf(z, null, null);
            this.f34803g = z;
        } else {
            this.f34803g = false;
            this.f34810vf.mo35980vf(false, this.f34802fo, this.f34813z);
            final int i = this.f34808mj + 1;
            C10182i.m49720a(new AbstractRunnableC10183mj("executeMultiProcessCallback") { // from class: com.byazt.gsp.a.1
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        InterfaceC9398h interfaceC9398hM44647vf = InterfaceC9398h.vf.m44647vf(C8500vf.m38931vf(C9390c.getContext()).m38934vf(5));
                        Bundle bundle = new Bundle();
                        bundle.putInt("callback_extra_key_next_play_again_count", i);
                        C8058a.this.m36115vf(interfaceC9398hM44647vf.mo44635t(C7127yq.m29107a(C8058a.this.f34810vf.mo35974a()), "getPlayAgainCondition", bundle));
                    } catch (Throwable unused) {
                    }
                }
            }, 5);
        }
    }

    @Override // com.byazt.gsp.InterfaceC8060vf
    /* JADX INFO: renamed from: i */
    public boolean mo36126i() {
        AbstractC7758vf abstractC7758vf = this.f34800a;
        if (abstractC7758vf == null) {
            return false;
        }
        return abstractC7758vf.mo34068a();
    }

    @Override // com.byazt.gsp.InterfaceC8060vf
    /* JADX INFO: renamed from: vf */
    public void mo36132vf(String str) {
        this.f34807l = str;
    }

    @Override // com.byazt.gsp.InterfaceC8060vf
    /* JADX INFO: renamed from: a */
    public void mo36122a(String str) {
        this.f34806ju = str;
    }

    @Override // com.byazt.gsp.InterfaceC8060vf
    /* JADX INFO: renamed from: mj */
    public String mo36127mj() {
        return this.f34806ju;
    }

    @Override // com.byazt.gsp.InterfaceC8060vf
    /* JADX INFO: renamed from: w */
    public String mo36135w() {
        return this.f34807l;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m36115vf(Bundle bundle) {
        boolean z = bundle.getBoolean("play_again_allow");
        this.f34802fo = bundle.getString("play_again_reward_name");
        this.f34813z = bundle.getString("play_again_reward_amount");
        this.f34804h = bundle.getString(C4577b.a.f12017f);
        this.f34803g = z;
        if (z) {
            C8075y.m36205vf(new Runnable() { // from class: com.byazt.gsp.a.2
                @Override // java.lang.Runnable
                public void run() {
                    C8058a.this.f34810vf.mo35980vf(true, C8058a.this.f34802fo, C8058a.this.f34813z);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public void m36109g() {
        try {
            this.f34809t.set(true);
            String strM29109dt = C7127yq.m29109dt(this.f34810vf.mo35978vf());
            if (TextUtils.isEmpty(strM29109dt)) {
                strM29109dt = String.valueOf(this.f34811w);
            }
            if (TextUtils.isEmpty(strM29109dt)) {
                strM29109dt = String.valueOf(C11136po.m54514l(this.f34810vf.mo35978vf()));
            }
            C8687mj.m40272vf().m40273vf(C10219vf.m49880vf().m49885vf(this.f34810vf.mo35978vf(), strM29109dt), C7127yq.m29111t(this.f34810vf.mo35978vf()), this.f34808mj, new C8685dt(new C9658mj(null) { // from class: com.byazt.gsp.a.3
                @Override // com.byazt.qrv.C9658mj
                /* JADX INFO: renamed from: a */
                public void mo36137a(AbstractC9903lg abstractC9903lg) {
                }

                @Override // com.byazt.qrv.C9658mj
                /* JADX INFO: renamed from: vf */
                public void mo36138vf() {
                }

                @Override // com.byazt.qrv.C9658mj
                /* JADX INFO: renamed from: vf */
                public void mo36139vf(int i, String str) {
                    C8075y.m36205vf(new Runnable() { // from class: com.byazt.gsp.a.3.1
                        @Override // java.lang.Runnable
                        public void run() {
                            C8058a.this.m36105dt("当前无新视频，请点击重试");
                            C8058a.this.f34809t.set(false);
                            if (C8058a.this.f34800a != null) {
                                C8058a.this.f34800a.mo34070i();
                            }
                            C8058a.this.f34810vf.mo35979vf(8, null);
                        }
                    });
                }

                @Override // com.byazt.qrv.C9658mj
                /* JADX INFO: renamed from: vf */
                public void mo36140vf(final AbstractC9903lg abstractC9903lg) {
                    C8075y.m36205vf(new Runnable() { // from class: com.byazt.gsp.a.3.2
                        @Override // java.lang.Runnable
                        public void run() {
                            AbstractC9903lg abstractC9903lg2 = abstractC9903lg;
                            if (!(abstractC9903lg2 instanceof C7518t)) {
                                C8058a.this.m36105dt("当前无新视频，请点击重试");
                                C8058a.this.f34809t.set(false);
                            } else {
                                C7518t c7518t = (C7518t) abstractC9903lg2;
                                c7518t.setPlayAgain(true);
                                c7518t.setPlayAgainSourceRit(C8058a.this.f34811w);
                                c7518t.setPlayAgainCount(C8058a.this.f34808mj + 1);
                                c7518t.setMetaMd5(C8058a.this.f34810vf.mo35974a());
                                if (!TextUtils.isEmpty(C8058a.this.f34802fo) && !TextUtils.isEmpty(C8058a.this.f34813z)) {
                                    c7518t.setPlayAgainRewardAmount(C8058a.this.f34813z);
                                    c7518t.setPlayAgainRewardName(C8058a.this.f34802fo);
                                }
                                c7518t.setCustomPlayAgain(C8058a.this.f34812y);
                                c7518t.showRewardVideoAd(C8058a.this.f34810vf.getActivity());
                                C8058a.this.f34810vf.mo35976i();
                                C8058a.this.f34801dt.set(true);
                            }
                            C8058a.this.f34810vf.mo35979vf(8, null);
                        }
                    });
                }
            }));
        } catch (Throwable unused) {
            this.f34809t.set(false);
            m36105dt("当前无新视频，请退出后重试");
        }
    }

    /* JADX INFO: renamed from: fo */
    private boolean m36107fo() {
        if (!C7127yq.m29108a(this.f34810vf.mo35978vf())) {
            return false;
        }
        if (this.f34809t.get()) {
            return true;
        }
        AbstractC10135fo abstractC10135fo = new AbstractC10135fo() { // from class: com.byazt.gsp.a.4
            @Override // com.byazt.tpb.AbstractC10135fo
            /* JADX INFO: renamed from: vf */
            public void mo30361vf() {
                if (C8058a.this.f34809t.get()) {
                    return;
                }
                if (C8058a.this.f34800a != null) {
                    C8058a.this.f34800a.mo34069dt();
                }
                C8058a.this.m36109g();
                C8567dt.m39493vf(C8058a.this.f34810vf.mo35978vf(), "reward_endcard", "reward_again", AgooConstants.MESSAGE_POPUP);
            }

            @Override // com.byazt.tpb.AbstractC10135fo
            /* JADX INFO: renamed from: a */
            public void mo30359a() {
                if (C8058a.this.f34809t.get()) {
                    return;
                }
                C8567dt.m39493vf(C8058a.this.f34810vf.mo35978vf(), "reward_endcard", "popup_cancel", (String) null);
                C8058a.this.f34810vf.mo35977t();
            }
        };
        C7755a c7755a = new C7755a(this.f34810vf.getActivity(), this.f34810vf.mo35978vf());
        this.f34800a = c7755a;
        c7755a.m49468dt(this.f34802fo);
        this.f34800a.m49470t(this.f34813z);
        this.f34800a.m34079vf(this.f34804h);
        this.f34810vf.mo35975dt();
        return this.f34800a.mo34072vf(abstractC10135fo).m49480t();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: dt */
    public void m36105dt(final String str) {
        InterfaceC8060vf.vf vfVar = this.f34810vf;
        if (vfVar == null || vfVar.getActivity() == null) {
            return;
        }
        C8075y.m36205vf(new Runnable() { // from class: com.byazt.gsp.a.5
            @Override // java.lang.Runnable
            public void run() {
                C8820mg.m41054vf(C8058a.this.f34810vf.getActivity(), str, 0);
            }
        });
    }

    /* JADX INFO: renamed from: vf */
    private TTProgressBar m36114vf(final Context context) {
        final TTProgressBar tTProgressBar = new TTProgressBar(context);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(240, 240);
        layoutParams.gravity = 17;
        tTProgressBar.setLayoutParams(layoutParams);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(Color.parseColor("#77000000"));
        gradientDrawable.setCornerRadius(C11112ab.m54256t(context, 2.0f));
        tTProgressBar.setBackground(gradientDrawable);
        int iM54256t = C11112ab.m54256t(context, 10.0f);
        tTProgressBar.setPadding(iM54256t, iM54256t, iM54256t, iM54256t);
        C8819lg.m41043vf(context, "tt_normalscreen_loading", new InterfaceC10458vf<Bitmap>() { // from class: com.byazt.gsp.a.6
            @Override // com.byazt.p743wj.InterfaceC10458vf
            /* JADX INFO: renamed from: vf, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public void mo26956vf(Bitmap bitmap) {
                tTProgressBar.setIndeterminateDrawable(C8456i.m38669vf(context, new BitmapDrawable(context.getResources(), bitmap), 0, 360, 0.5f, 0.5f));
            }
        }, 320);
        return tTProgressBar;
    }

    @Override // com.byazt.gsp.InterfaceC8060vf
    /* JADX INFO: renamed from: y */
    public String mo36136y() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("isPlayAgain", this.f34805i.get());
            jSONObject.put("mSourceRitId", this.f34811w);
            jSONObject.put("mNowPlayAgainCount", this.f34808mj);
            jSONObject.put("isCustomPlayAgain", this.f34812y);
            jSONObject.put("isCanPlayAgain", this.f34803g);
            jSONObject.put("mPlayAgainRewardName", this.f34802fo);
            jSONObject.put("mPlayAgainRewardAmount", this.f34813z);
            jSONObject.put("mLastRewardName", this.f34807l);
            jSONObject.put("mLastRewardAmount", this.f34806ju);
        } catch (Exception unused) {
        }
        return jSONObject.toString();
    }

    @Override // com.byazt.gsp.InterfaceC8060vf
    /* JADX INFO: renamed from: t */
    public void mo36129t(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            this.f34805i.set(jSONObject.getBoolean("isPlayAgain"));
            this.f34811w = jSONObject.optInt("mSourceRitId");
            this.f34808mj = jSONObject.optInt("mNowPlayAgainCount");
            this.f34812y = jSONObject.optBoolean("isCustomPlayAgain");
            this.f34803g = jSONObject.optBoolean("isCanPlayAgain");
            this.f34802fo = jSONObject.optString("mPlayAgainRewardName");
            this.f34813z = jSONObject.optString("mPlayAgainRewardAmount");
            this.f34807l = jSONObject.optString("mLastRewardName");
            this.f34813z = jSONObject.optString("mPlayAgainRewardAmount");
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: z */
    private void m36120z() {
        C10182i.m49720a(new AbstractRunnableC10183mj("executeMultiProcessCallback") { // from class: com.byazt.gsp.a.7
            @Override // java.lang.Runnable
            public void run() {
                try {
                    InterfaceC9398h.vf.m44647vf(C8500vf.m38931vf(C9390c.getContext()).m38934vf(5)).mo44635t(C7127yq.m29107a(C8058a.this.f34810vf.mo35974a()), "recycleRes", null);
                } catch (Throwable unused) {
                }
            }
        }, 5);
    }
}
