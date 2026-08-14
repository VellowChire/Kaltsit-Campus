package com.byazt.kuh;

import android.content.Context;
import android.text.TextUtils;
import com.byazt.p635rq.C9834a;
import com.byazt.p635rq.UGTextView;
import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: renamed from: com.byazt.kuh.a */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1006, 63})
public class C8700a extends C9834a {
    public C8700a(Context context) {
        super(context);
    }

    @Override // com.byazt.p635rq.C9834a, com.byazt.p413hl.AbstractViewOnTouchListenerC8137t
    /* JADX INFO: renamed from: a */
    public void mo27545a() {
        super.mo27545a();
        if (TextUtils.isEmpty(((C9834a) this).f44135vf)) {
            ((UGTextView) this.f35261i).setText("跳过");
        }
    }

    /* JADX INFO: renamed from: dt */
    public void m40336dt(boolean z) {
        if (z) {
            m36660a(0);
            m36730vf(true, true);
        } else {
            m36671dt(0);
            m36682i(0);
        }
    }
}
