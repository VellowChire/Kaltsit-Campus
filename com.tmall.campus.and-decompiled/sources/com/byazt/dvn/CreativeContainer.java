package com.byazt.dvn;

import android.content.Context;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import com.byazt.dvn.EffectView;
import com.byazt.enb.AbstractC7655vf;
import com.byazt.p271az.C7088k;
import com.byazt.p271az.C7128yz;
import com.byazt.p575oy.C9415tn;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p726vr.UpieImageView;
import com.byazt.wwl.C10582vf;
import com.bytedance.sdk.openadsdk.TTAdConstant;

/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, TTAdConstant.DEEPLINK_FALL_BACK_CODE, 2197})
public class CreativeContainer extends FrameLayout {

    /* JADX INFO: renamed from: a */
    public final C7088k f32119a;

    /* JADX INFO: renamed from: dt */
    public EffectView f32120dt;

    /* JADX INFO: renamed from: i */
    public UpieImageView f32121i;

    /* JADX INFO: renamed from: t */
    public final C9415tn f32122t;

    /* JADX INFO: renamed from: vf */
    public Context f32123vf;

    public CreativeContainer(@NonNull Context context, C7088k c7088k, C9415tn c9415tn) {
        super(context);
        this.f32123vf = context;
        this.f32119a = c7088k;
        this.f32122t = c9415tn;
        m32377vf();
    }

    /* JADX INFO: renamed from: vf */
    private void m32377vf() {
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 17;
        UpieImageView upieImageView = new UpieImageView(this.f32123vf, C10582vf.m51632g(this.f32119a), AbstractC7655vf.m33171vf(this.f32119a), null);
        this.f32121i = upieImageView;
        addView(upieImageView, layoutParams);
        this.f32121i.setVisibility(4);
        if (C7128yz.m29119i(this.f32119a)) {
            EffectView effectView = new EffectView(this.f32123vf, this.f32119a, this.f32122t);
            this.f32120dt = effectView;
            addView(effectView, layoutParams);
            this.f32120dt.m32392vf(new EffectView.InterfaceC7572vf() { // from class: com.byazt.dvn.CreativeContainer.1
                @Override // com.byazt.dvn.EffectView.InterfaceC7572vf
                /* JADX INFO: renamed from: vf */
                public void mo32379vf() {
                    if (CreativeContainer.this.f32121i != null) {
                        CreativeContainer.this.f32121i.setVisibility(8);
                    }
                }

                @Override // com.byazt.dvn.EffectView.InterfaceC7572vf
                /* JADX INFO: renamed from: vf */
                public void mo32380vf(String str) {
                    if (CreativeContainer.this.f32120dt != null) {
                        CreativeContainer creativeContainer = CreativeContainer.this;
                        creativeContainer.removeView(creativeContainer.f32120dt);
                        CreativeContainer.this.f32120dt = null;
                    }
                    if (CreativeContainer.this.f32121i != null) {
                        CreativeContainer.this.f32121i.setVisibility(0);
                    }
                }
            });
            return;
        }
        UpieImageView upieImageView2 = this.f32121i;
        if (upieImageView2 != null) {
            upieImageView2.setVisibility(0);
        }
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m32378vf(C7088k c7088k) {
        return (!C7088k.m28109vf(c7088k) || C7088k.m28101a(c7088k)) && c7088k != null && !C7088k.m28108t(c7088k) && (C7128yz.m29119i(c7088k) || C10582vf.m51644y(c7088k));
    }
}
