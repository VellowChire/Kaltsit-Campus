package com.byazt.p739wf;

import android.view.View;
import com.alibaba.wireless.security.SecExceptionCode;
import com.byazt.p518me.ViewPager;
import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: renamed from: com.byazt.wf.t */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, SecExceptionCode.SEC_ERROR_GENERIC_AVMP_NO_BYTE_CODE, 15})
public class C10434t implements ViewPager.InterfaceC8915i {

    /* JADX INFO: renamed from: vf */
    public final float f47461vf = 0.8f;

    /* JADX INFO: renamed from: a */
    public final float f47460a = 0.5f;

    @Override // com.byazt.p518me.ViewPager.InterfaceC8915i
    /* JADX INFO: renamed from: vf */
    public void mo41658vf(View view, float f) {
        float f2 = ((f < 0.0f ? 0.19999999f : -0.19999999f) * f) + 1.0f;
        float f3 = (f * (f < 0.0f ? 0.5f : -0.5f)) + 1.0f;
        if (f < 0.0f) {
            view.setPivotX(view.getWidth());
            view.setPivotY(view.getHeight() / 2);
        } else {
            view.setPivotX(0.0f);
            view.setPivotY(view.getHeight() / 2);
        }
        view.setScaleX(f2);
        view.setScaleY(f2);
        view.setAlpha(Math.abs(f3));
    }
}
