package com.byazt.p496lb;

import android.animation.ObjectAnimator;
import android.view.View;
import com.byazt.p265ar.C7045vf;
import com.byazt.p395gq.C8046dt;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p823zt.C11201y;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.byazt.lb.qa */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 75, 50})
public class C8775qa extends AbstractC8766dt {
    public C8775qa(View view, C7045vf c7045vf) {
        super(view, c7045vf);
    }

    @Override // com.byazt.p496lb.AbstractC8766dt
    /* JADX INFO: renamed from: vf */
    public List<ObjectAnimator> mo40758vf() {
        ObjectAnimator duration = ObjectAnimator.ofFloat(this.f38890t, "translationX", 0.0f, C11201y.m54956vf(C8046dt.getContext(), 20.0f), 0.0f, -C11201y.m54956vf(C8046dt.getContext(), 20.0f), 0.0f).setDuration((int) (this.f38888a.m27209fo() * 1000.0d));
        ArrayList arrayList = new ArrayList();
        arrayList.add(m40757vf(duration));
        return arrayList;
    }
}
