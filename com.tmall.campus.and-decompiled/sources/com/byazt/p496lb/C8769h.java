package com.byazt.p496lb;

import android.animation.ObjectAnimator;
import android.view.View;
import androidx.constraintlayout.motion.widget.Key;
import com.byazt.p265ar.C7045vf;
import com.byazt.p675tg.InterfaceC10114vf;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.byazt.lb.h */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 75, 417})
public class C8769h extends AbstractC8766dt {
    public C8769h(View view, C7045vf c7045vf) {
        super(view, c7045vf);
    }

    @Override // com.byazt.p496lb.AbstractC8766dt
    /* JADX INFO: renamed from: vf */
    public List<ObjectAnimator> mo40758vf() {
        ObjectAnimator duration = ObjectAnimator.ofFloat(this.f38890t, Key.ROTATION, 0.0f, this.f38888a.m27213i(), 0.0f, this.f38888a.m27213i(), 0.0f).setDuration((int) (this.f38888a.m27209fo() * 1000.0d));
        ArrayList arrayList = new ArrayList();
        arrayList.add(m40757vf(duration));
        return arrayList;
    }
}
