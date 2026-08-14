package com.byazt.p739wf;

import android.view.View;
import com.alibaba.wireless.security.SecExceptionCode;
import com.byazt.p518me.ViewPager;
import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: renamed from: com.byazt.wf.a */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, SecExceptionCode.SEC_ERROR_GENERIC_AVMP_NO_BYTE_CODE, 63})
public class C10432a implements ViewPager.InterfaceC8915i {
    @Override // com.byazt.p518me.ViewPager.InterfaceC8915i
    /* JADX INFO: renamed from: vf */
    public void mo41658vf(View view, float f) {
        int width = view.getWidth();
        if (f >= -1.0f && f <= 1.0f) {
            if (f < 0.0f) {
                view.setTranslationX((-width) * f);
            } else {
                view.setTranslationX(width);
                view.setTranslationX((-width) * f);
            }
            view.setAlpha(Math.max(0.0f, 1.0f - Math.abs(f)));
            return;
        }
        view.setAlpha(0.0f);
    }
}
