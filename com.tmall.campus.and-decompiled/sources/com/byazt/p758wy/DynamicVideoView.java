package com.byazt.p758wy;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.byazt.p265ar.C7047y;
import com.byazt.p395gq.C8046dt;
import com.byazt.p454ja.C8493vf;
import com.byazt.p454ja.InterfaceC8491i;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p823zt.C11198t;
import com.byazt.p823zt.C11201y;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.google.android.material.badge.BadgeDrawable;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 65, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_SEEK_EXACT})
public class DynamicVideoView extends DynamicBaseWidgetImp implements InterfaceC8491i {

    /* JADX INFO: renamed from: a */
    public FrameLayout f48329a;

    /* JADX INFO: renamed from: c */
    public boolean f48330c;

    /* JADX INFO: renamed from: vf */
    public TextView f48331vf;

    @Override // com.byazt.p758wy.DynamicBaseWidget
    /* JADX INFO: renamed from: dt */
    public boolean mo51685dt() {
        return true;
    }

    public DynamicVideoView(Context context, DynamicRootView dynamicRootView, C7047y c7047y) {
        super(context, dynamicRootView, c7047y);
        this.f48330c = false;
        View view = new View(context);
        this.f48222lg = view;
        view.setTag(Integer.valueOf(getClickArea()));
        this.f48331vf = new TextView(context);
        this.f48329a = new FrameLayout(context);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int) C11201y.m54956vf(context, 40.0f), (int) C11201y.m54956vf(context, 15.0f));
        layoutParams.gravity = BadgeDrawable.BOTTOM_END;
        layoutParams.rightMargin = 20;
        layoutParams.bottomMargin = 20;
        this.f48331vf.setLayoutParams(layoutParams);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setCornerRadius(25.0f);
        gradientDrawable.setColor(Color.parseColor("#57000000"));
        this.f48331vf.setBackground(gradientDrawable);
        this.f48331vf.setTextSize(10.0f);
        this.f48331vf.setGravity(17);
        this.f48331vf.setTextColor(-1);
        this.f48331vf.setVisibility(8);
        if (C8046dt.m36050vf()) {
            addView(this.f48329a, new FrameLayout.LayoutParams(-1, -1));
        }
        addView(this.f48331vf);
        addView(this.f48222lg, getWidgetLayoutParams());
        if (!C8046dt.m36050vf()) {
            addView(this.f48329a, getWidgetLayoutParams());
        }
        dynamicRootView.f48294t = this.f48329a;
        dynamicRootView.setVideoListener(this);
    }

    @Override // com.byazt.p758wy.DynamicBaseWidgetImp, com.byazt.p758wy.InterfaceC10624dt
    /* JADX INFO: renamed from: y */
    public boolean mo51708y() {
        super.mo51708y();
        double dM27462i = 0.0d;
        double dM27456dt = 0.0d;
        for (C7047y c7047yM27466l = this.f48220ju; c7047yM27466l != null; c7047yM27466l = c7047yM27466l.m27466l()) {
            double dM27487w = dM27456dt + ((double) c7047yM27466l.m27487w());
            double dM27468mj = dM27462i + ((double) c7047yM27466l.m27468mj());
            dM27456dt = dM27487w - ((double) c7047yM27466l.m27456dt());
            dM27462i = dM27468mj - ((double) c7047yM27466l.m27462i());
        }
        try {
            float f = (float) dM27456dt;
            int iM54956vf = (int) C11201y.m54956vf(getContext(), f);
            int iM54956vf2 = (int) C11201y.m54956vf(getContext(), f + this.f48218i);
            if (C11198t.m54938vf(getContext())) {
                int dynamicWidth = ((DynamicRoot) this.f48217h.getChildAt(0)).getDynamicWidth();
                int i = dynamicWidth - iM54956vf2;
                iM54956vf2 = dynamicWidth - iM54956vf;
                iM54956vf = i;
            }
            if (!"open_ad".equals(this.f48217h.getRenderRequest().m52016w())) {
                float f2 = (float) dM27462i;
                ((DynamicRoot) this.f48217h.getChildAt(0)).f48280vf.update(iM54956vf, (int) C11201y.m54956vf(getContext(), f2), iM54956vf2, (int) C11201y.m54956vf(getContext(), f2 + this.f48229w));
            } else {
                this.f48217h.f48294t = this.f48329a;
            }
        } catch (Exception unused) {
        }
        this.f48217h.m51721vf(dM27456dt, dM27462i, this.f48218i, this.f48229w, this.f48221l.m27156lg());
        return true;
    }

    @Override // com.byazt.p454ja.InterfaceC8491i
    public void setTimeUpdate(int i) {
        if (this.f48220ju.m27459fo().m27112i().m27417vi() && i > 0 && !this.f48330c) {
            String str = (i >= 60 ? "0" + (i / 60) : "00") + SymbolExpUtil.SYMBOL_COLON;
            int i2 = i % 60;
            this.f48331vf.setText(i2 > 9 ? str + i2 : str + "0" + i2);
            this.f48331vf.setVisibility(0);
            return;
        }
        this.f48330c = true;
        for (int i3 = 0; i3 < getChildCount(); i3++) {
            m51735t(getChildAt(i3));
        }
        this.f48331vf.setVisibility(8);
    }

    /* JADX INFO: renamed from: t */
    private void m51735t(View view) {
        if (view == this.f48331vf || view == ((DynamicBaseWidgetImp) this).f48238tn) {
            return;
        }
        try {
            if (((Integer) view.getTag(C8493vf.f37414w)).intValue() == 1) {
                return;
            }
        } catch (Throwable unused) {
        }
        int i = 0;
        view.setVisibility(0);
        if (!(view instanceof ViewGroup)) {
            return;
        }
        while (true) {
            ViewGroup viewGroup = (ViewGroup) view;
            if (i >= viewGroup.getChildCount()) {
                return;
            }
            m51735t(viewGroup.getChildAt(i));
            i++;
        }
    }
}
