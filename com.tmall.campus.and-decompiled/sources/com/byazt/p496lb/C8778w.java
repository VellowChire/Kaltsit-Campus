package com.byazt.p496lb;

import android.animation.ObjectAnimator;
import android.view.View;
import com.byazt.p265ar.C7045vf;
import com.byazt.p675tg.InterfaceC10114vf;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.byazt.lb.w */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 75, 80})
public class C8778w extends AbstractC8766dt {
    public C8778w(View view, C7045vf c7045vf) {
        super(view, c7045vf);
    }

    @Override // com.byazt.p496lb.AbstractC8766dt
    /* JADX INFO: renamed from: vf */
    public List<ObjectAnimator> mo40758vf() {
        float f = this.f38890t.getLayoutParams().width;
        this.f38890t.setTranslationX(f);
        ObjectAnimator duration = ObjectAnimator.ofFloat(this.f38890t, "translationX", f, 0.0f).setDuration((int) (this.f38888a.m27209fo() * 1000.0d));
        ObjectAnimator duration2 = ObjectAnimator.ofFloat(this.f38890t, "alpha", 0.0f, 1.0f).setDuration((int) (this.f38888a.m27209fo() * 1000.0d));
        ArrayList arrayList = new ArrayList();
        arrayList.add(m40757vf(duration));
        arrayList.add(m40757vf(duration2));
        return arrayList;
    }
}
