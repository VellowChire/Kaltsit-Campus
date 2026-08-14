package com.byazt.p739wf;

import android.view.View;
import com.alibaba.wireless.security.SecExceptionCode;
import com.byazt.p518me.ViewPager;
import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: renamed from: com.byazt.wf.vf */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, SecExceptionCode.SEC_ERROR_GENERIC_AVMP_NO_BYTE_CODE, 16})
public class C10435vf implements ViewPager.InterfaceC8915i {
    @Override // com.byazt.p518me.ViewPager.InterfaceC8915i
    /* JADX INFO: renamed from: vf */
    public void mo41658vf(View view, float f) {
        view.setPivotX(f < 0.0f ? view.getWidth() : 0.0f);
        view.setPivotY(view.getHeight() * 0.5f);
        view.setRotationY(f * 90.0f);
    }
}
