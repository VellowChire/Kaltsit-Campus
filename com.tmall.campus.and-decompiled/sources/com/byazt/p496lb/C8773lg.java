package com.byazt.p496lb;

import android.animation.ObjectAnimator;
import android.view.View;
import com.byazt.p265ar.C7045vf;
import com.byazt.p395gq.C8046dt;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p823zt.C11198t;
import com.byazt.p823zt.C11201y;
import com.taobao.android.weex_framework.util.AtomString;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.byazt.lb.lg */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 75, 68})
public class C8773lg extends AbstractC8766dt {
    public C8773lg(View view, C7045vf c7045vf) {
        super(view, c7045vf);
    }

    @Override // com.byazt.p496lb.AbstractC8766dt
    /* JADX INFO: renamed from: vf */
    public List<ObjectAnimator> mo40758vf() {
        float f;
        float fM54956vf = C11201y.m54956vf(C8046dt.getContext(), this.f38888a.m27235w());
        float fM54956vf2 = C11201y.m54956vf(C8046dt.getContext(), this.f38888a.m27221mj());
        float f2 = 0.0f;
        if (AtomString.ATOM_EXT_reverse.equals(this.f38888a.m27224qa())) {
            f = fM54956vf2;
            fM54956vf2 = 0.0f;
            f2 = fM54956vf;
            fM54956vf = 0.0f;
        } else {
            f = 0.0f;
        }
        if (C11198t.m54938vf(this.f38890t.getContext())) {
            fM54956vf = -fM54956vf;
            f2 = -f2;
        }
        this.f38890t.setTranslationX(fM54956vf);
        this.f38890t.setTranslationY(fM54956vf2);
        ObjectAnimator duration = ObjectAnimator.ofFloat(this.f38890t, "translationX", fM54956vf, f2).setDuration((int) (this.f38888a.m27209fo() * 1000.0d));
        ObjectAnimator duration2 = ObjectAnimator.ofFloat(this.f38890t, "translationY", fM54956vf2, f).setDuration((int) (this.f38888a.m27209fo() * 1000.0d));
        ArrayList arrayList = new ArrayList();
        arrayList.add(m40757vf(duration));
        arrayList.add(m40757vf(duration2));
        return arrayList;
    }
}
