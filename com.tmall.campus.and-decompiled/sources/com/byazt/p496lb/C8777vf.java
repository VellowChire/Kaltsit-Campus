package com.byazt.p496lb;

import android.animation.ObjectAnimator;
import android.view.View;
import com.byazt.p265ar.C7045vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.taobao.android.weex_framework.util.AtomString;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.byazt.lb.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 75, 16})
public class C8777vf extends AbstractC8766dt {
    public C8777vf(View view, C7045vf c7045vf) {
        super(view, c7045vf);
    }

    @Override // com.byazt.p496lb.AbstractC8766dt
    /* JADX INFO: renamed from: vf */
    public List<ObjectAnimator> mo40758vf() {
        float fM27217jq = this.f38888a.m27217jq() / 100.0f;
        float fM27229tn = this.f38888a.m27229tn() / 100.0f;
        if (AtomString.ATOM_EXT_reverse.equals(this.f38888a.m27224qa()) && this.f38888a.m27212h() <= 0.0d) {
            fM27229tn = fM27217jq;
            fM27217jq = fM27229tn;
        }
        this.f38890t.setAlpha(fM27217jq);
        ObjectAnimator duration = ObjectAnimator.ofFloat(this.f38890t, "alpha", fM27217jq, fM27229tn).setDuration((int) (this.f38888a.m27209fo() * 1000.0d));
        ArrayList arrayList = new ArrayList();
        arrayList.add(m40757vf(duration));
        return arrayList;
    }
}
