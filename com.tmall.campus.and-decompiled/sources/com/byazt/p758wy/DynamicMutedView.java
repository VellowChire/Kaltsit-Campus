package com.byazt.p758wy;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import com.byazt.p265ar.C7047y;
import com.byazt.p395gq.C8046dt;
import com.byazt.p454ja.InterfaceC8489a;
import com.byazt.p505ln.C8819lg;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p743wj.InterfaceC10458vf;
import com.byazt.p823zt.C11193dt;
import com.byazt.p823zt.C11195g;

/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 65, 1103})
public class DynamicMutedView extends DynamicBaseWidgetImp implements InterfaceC8489a {
    @Override // com.byazt.p758wy.DynamicBaseWidget
    /* JADX INFO: renamed from: dt */
    public boolean mo51685dt() {
        return true;
    }

    public DynamicMutedView(Context context, DynamicRootView dynamicRootView, C7047y c7047y) {
        super(context, dynamicRootView, c7047y);
        ImageView imageView = new ImageView(context);
        this.f48222lg = imageView;
        imageView.setTag(5);
        addView(this.f48222lg, getWidgetLayoutParams());
        dynamicRootView.setMuteListener(this);
        if (dynamicRootView.getRenderRequest() == null || dynamicRootView.getRenderRequest().m52012td()) {
            return;
        }
        this.f48222lg.setVisibility(8);
        setVisibility(8);
    }

    @Override // com.byazt.p758wy.DynamicBaseWidgetImp, com.byazt.p758wy.InterfaceC10624dt
    /* JADX INFO: renamed from: y */
    public boolean mo51708y() {
        super.mo51708y();
        if (C8046dt.m36050vf()) {
            ((ImageView) this.f48222lg).setScaleType(ImageView.ScaleType.FIT_CENTER);
        } else {
            ((ImageView) this.f48222lg).setScaleType(ImageView.ScaleType.CENTER);
        }
        setSoundMute(this.f48217h.f48281a);
        if (C8046dt.m36050vf()) {
            Drawable drawableM54929vf = C11193dt.m54929vf(getContext(), this.f48221l);
            if (drawableM54929vf == null) {
                return true;
            }
            ((ImageView) this.f48222lg).setBackground(drawableM54929vf);
            return true;
        }
        ((ImageView) this.f48222lg).setBackgroundDrawable(C11195g.m54932vf(0, Integer.valueOf(this.f48221l.m27193yz()), new int[]{this.f48230y / 2}, null, null, null));
        return true;
    }

    @Override // com.byazt.p454ja.InterfaceC8489a
    public void setSoundMute(boolean z) {
        C8819lg.m41043vf(getContext(), z ? "tt_mute" : "tt_unmute", new InterfaceC10458vf<Bitmap>() { // from class: com.byazt.wy.DynamicMutedView.1
            @Override // com.byazt.p743wj.InterfaceC10458vf
            /* JADX INFO: renamed from: vf, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public void mo26956vf(Bitmap bitmap) {
                ((ImageView) DynamicMutedView.this.f48222lg).setImageDrawable(new BitmapDrawable(DynamicMutedView.this.getContext().getResources(), bitmap));
                if (((ImageView) DynamicMutedView.this.f48222lg).getDrawable() != null) {
                    ((ImageView) DynamicMutedView.this.f48222lg).getDrawable().setAutoMirrored(true);
                }
            }
        }, 320);
    }
}
