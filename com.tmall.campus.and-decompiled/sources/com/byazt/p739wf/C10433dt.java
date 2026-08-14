package com.byazt.p739wf;

import android.text.TextUtils;
import android.view.View;
import com.alibaba.wireless.security.SecExceptionCode;
import com.byazt.p518me.ViewPager;
import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: renamed from: com.byazt.wf.dt */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, SecExceptionCode.SEC_ERROR_GENERIC_AVMP_NO_BYTE_CODE, 71})
public class C10433dt implements ViewPager.InterfaceC8915i {

    /* JADX INFO: renamed from: vf */
    public String f47459vf;

    /* JADX INFO: renamed from: vf */
    public void m50944vf(String str) {
        this.f47459vf = str;
    }

    @Override // com.byazt.p518me.ViewPager.InterfaceC8915i
    /* JADX INFO: renamed from: vf */
    public void mo41658vf(View view, float f) {
        if (f >= -1.0f && f <= 1.0f) {
            view.setAlpha(1.0f);
            view.setTranslationX(view.getWidth() * (-f));
            view.setTranslationY(view.getHeight() * f);
        } else {
            view.setAlpha(0.0f);
        }
        if (TextUtils.equals(this.f47459vf, "cube")) {
            float height = f < 0.0f ? view.getHeight() : 0.0f;
            view.setPivotX(view.getWidth() * 0.5f);
            view.setPivotY(height);
            view.setRotationX(f * (-90.0f));
        }
    }
}
