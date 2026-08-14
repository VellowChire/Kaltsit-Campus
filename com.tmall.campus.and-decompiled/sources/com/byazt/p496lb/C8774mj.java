package com.byazt.p496lb;

import android.animation.ObjectAnimator;
import android.annotation.SuppressLint;
import android.view.View;
import com.byazt.p265ar.C7045vf;
import com.byazt.p675tg.InterfaceC10114vf;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.byazt.lb.mj */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 75, 120})
public class C8774mj extends AbstractC8766dt {
    public C8774mj(View view, C7045vf c7045vf) {
        super(view, c7045vf);
    }

    @Override // com.byazt.p496lb.AbstractC8766dt
    @SuppressLint({"ObjectAnimatorBinding"})
    /* JADX INFO: renamed from: vf */
    public List<ObjectAnimator> mo40758vf() {
        this.f38890t.setTag(2097610709, Integer.valueOf(this.f38888a.m27225t()));
        ObjectAnimator duration = ObjectAnimator.ofFloat(this.f38890t, "marqueeValue", 0.0f, 1.0f).setDuration((int) (this.f38888a.m27209fo() * 1000.0d));
        ArrayList arrayList = new ArrayList();
        arrayList.add(m40757vf(duration));
        return arrayList;
    }
}
