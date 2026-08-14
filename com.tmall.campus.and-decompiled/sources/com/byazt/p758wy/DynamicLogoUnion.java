package com.byazt.p758wy;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.graphics.drawable.BitmapDrawable;
import android.widget.ImageView;
import com.byazt.p265ar.C7047y;
import com.byazt.p395gq.C8046dt;
import com.byazt.p505ln.C8819lg;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p743wj.InterfaceC10458vf;

/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 65, 2418})
public class DynamicLogoUnion extends DynamicBaseWidgetImp {
    public DynamicLogoUnion(Context context, DynamicRootView dynamicRootView, C7047y c7047y) {
        super(context, dynamicRootView, c7047y);
        ImageView imageView = new ImageView(context);
        this.f48222lg = imageView;
        imageView.setTag(Integer.valueOf(getClickArea()));
        if (C8046dt.m36050vf()) {
            this.f48230y = Math.max(dynamicRootView.getLogoUnionHeight(), this.f48230y);
        }
        addView(this.f48222lg, getWidgetLayoutParams());
    }

    @Override // com.byazt.p758wy.DynamicBaseWidgetImp, com.byazt.p758wy.InterfaceC10624dt
    /* JADX INFO: renamed from: y */
    public boolean mo51708y() {
        super.mo51708y();
        if (C8046dt.m36050vf()) {
            ((ImageView) this.f48222lg).setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        }
        C8819lg.m41043vf(getContext(), "tt_ad_logo", new InterfaceC10458vf<Bitmap>() { // from class: com.byazt.wy.DynamicLogoUnion.1
            @Override // com.byazt.p743wj.InterfaceC10458vf
            /* JADX INFO: renamed from: vf, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public void mo26956vf(Bitmap bitmap) {
                ((ImageView) DynamicLogoUnion.this.f48222lg).setImageDrawable(new BitmapDrawable(DynamicLogoUnion.this.getContext().getResources(), bitmap));
                DynamicLogoUnion dynamicLogoUnion = DynamicLogoUnion.this;
                ((ImageView) dynamicLogoUnion.f48222lg).setColorFilter(dynamicLogoUnion.f48221l.m27160mj(), PorterDuff.Mode.SRC_IN);
            }
        }, 320);
        return true;
    }
}
