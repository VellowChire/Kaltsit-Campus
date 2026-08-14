package com.byazt.p446is;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.byazt.p265ar.C7040fo;
import com.byazt.p265ar.C7043mj;
import com.byazt.p633ro.C9786a;
import com.byazt.p641rw.InterfaceC9850vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p758wy.DynamicBaseWidget;
import com.byazt.p797yu.ShakeAnimationView;
import com.byazt.p823zt.C11201y;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.is.h */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_GET_MASTER_CLOCK_BY_PTS, 417})
public class C8409h implements InterfaceC8414lg, InterfaceC8415mj<ShakeAnimationView> {

    /* JADX INFO: renamed from: a */
    public ShakeAnimationView f37022a;

    /* JADX INFO: renamed from: dt */
    public DynamicBaseWidget f37023dt;

    /* JADX INFO: renamed from: i */
    public C7043mj f37024i;

    /* JADX INFO: renamed from: mj */
    public C7040fo f37025mj;

    /* JADX INFO: renamed from: t */
    public Context f37026t;

    /* JADX INFO: renamed from: vf */
    public int f37027vf;

    /* JADX INFO: renamed from: w */
    public String f37028w;

    /* JADX INFO: renamed from: y */
    public boolean f37029y;

    public C8409h(Context context, DynamicBaseWidget dynamicBaseWidget, C7043mj c7043mj, String str, C7040fo c7040fo, boolean z, int i) {
        this.f37026t = context;
        this.f37023dt = dynamicBaseWidget;
        this.f37024i = c7043mj;
        this.f37028w = str;
        this.f37025mj = c7040fo;
        this.f37029y = z;
        this.f37027vf = i;
        m38500w();
    }

    /* JADX INFO: renamed from: w */
    private void m38500w() {
        final InterfaceC9850vf dynamicClickListener = this.f37023dt.getDynamicClickListener();
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("convertActionType", 1);
            dynamicClickListener.mo39736vf(jSONObject);
        } catch (Throwable unused) {
        }
        if ("16".equals(this.f37028w)) {
            Context context = this.f37026t;
            ShakeAnimationView shakeAnimationView = new ShakeAnimationView(context, C9786a.m47173y(context), this.f37025mj, this.f37029y, this.f37027vf);
            this.f37022a = shakeAnimationView;
            if (shakeAnimationView.getShakeLayout() != null) {
                this.f37022a.getShakeLayout().setOnClickListener((View.OnClickListener) dynamicClickListener);
            }
        } else {
            Context context2 = this.f37026t;
            this.f37022a = new ShakeAnimationView(context2, C9786a.m47169mj(context2), this.f37025mj, this.f37029y, this.f37027vf);
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        this.f37022a.setGravity(17);
        layoutParams.gravity = 17;
        this.f37022a.setLayoutParams(layoutParams);
        this.f37022a.setTranslationY(C11201y.m54956vf(this.f37026t, this.f37024i.m27187x()));
        this.f37022a.setShakeText(this.f37024i.m27151jr());
        this.f37022a.setClipChildren(false);
        this.f37022a.setOnShakeViewListener(new ShakeAnimationView.InterfaceC10986vf() { // from class: com.byazt.is.h.1
            @Override // com.byazt.p797yu.ShakeAnimationView.InterfaceC10986vf
            /* JADX INFO: renamed from: vf */
            public void mo38503vf(boolean z) {
                InterfaceC9850vf interfaceC9850vf = dynamicClickListener;
                if (interfaceC9850vf != null) {
                    interfaceC9850vf.mo39737vf(z, C8409h.this);
                }
                C8409h.this.f37022a.setOnClickListener((View.OnClickListener) dynamicClickListener);
                C8409h.this.f37022a.performClick();
                if (C8409h.this.f37024i == null || !C8409h.this.f37024i.m27180u()) {
                    return;
                }
                C8409h.this.f37022a.setOnClickListener(null);
            }
        });
    }

    @Override // com.byazt.p446is.InterfaceC8415mj
    /* JADX INFO: renamed from: vf */
    public void mo38492vf() {
        this.f37022a.m53687vf();
    }

    @Override // com.byazt.p446is.InterfaceC8415mj
    /* JADX INFO: renamed from: a */
    public void mo38489a() {
        this.f37022a.clearAnimation();
    }

    @Override // com.byazt.p446is.InterfaceC8415mj
    /* JADX INFO: renamed from: dt, reason: merged with bridge method [inline-methods] */
    public ShakeAnimationView mo38491t() {
        return this.f37022a;
    }

    @Override // com.byazt.p446is.InterfaceC8414lg
    /* JADX INFO: renamed from: i */
    public void mo38502i() {
        if (this.f37022a.getParent() != null) {
            ((ViewGroup) this.f37022a.getParent()).setVisibility(8);
        }
    }
}
