package com.byazt.p758wy;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.GradientDrawable;
import com.byazt.p265ar.C7047y;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bytedance.component.sdk.annotation.ColorInt;

/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 65, 2192})
public class DynamicRoot extends DynamicBaseWidgetImp {

    /* JADX INFO: renamed from: vf */
    public C10623a f48280vf;

    public DynamicRoot(Context context, DynamicRootView dynamicRootView, C7047y c7047y) {
        super(context, dynamicRootView, c7047y);
    }

    @Override // com.byazt.p758wy.DynamicBaseWidgetImp, com.byazt.p758wy.InterfaceC10624dt
    /* JADX INFO: renamed from: y */
    public boolean mo51708y() {
        return super.mo51708y();
    }

    @Override // com.byazt.p758wy.DynamicBaseWidget
    /* JADX INFO: renamed from: vf */
    public C10623a mo51692vf(Bitmap bitmap) {
        C10627vf c10627vf = new C10627vf(bitmap, this.f48280vf);
        this.f48280vf = c10627vf;
        return c10627vf;
    }

    @Override // com.byazt.p758wy.DynamicBaseWidget
    public GradientDrawable getDrawable() {
        C10623a c10623a = new C10623a();
        this.f48280vf = c10623a;
        return c10623a;
    }

    @Override // com.byazt.p758wy.DynamicBaseWidget
    /* JADX INFO: renamed from: vf */
    public GradientDrawable mo51691vf(GradientDrawable.Orientation orientation, @ColorInt int[] iArr) {
        C10623a c10623a = new C10623a(orientation, iArr);
        this.f48280vf = c10623a;
        return c10623a;
    }
}
