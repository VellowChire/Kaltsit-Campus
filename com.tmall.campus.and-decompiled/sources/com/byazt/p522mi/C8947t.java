package com.byazt.p522mi;

import android.view.View;
import com.byazt.p675tg.InterfaceC10114vf;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.byazt.mi.t */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 693, 15})
public class C8947t {

    /* JADX INFO: renamed from: cz */
    public boolean f39716cz;

    /* JADX INFO: renamed from: fo */
    public float f39718fo;

    /* JADX INFO: renamed from: g */
    public int f39719g;

    /* JADX INFO: renamed from: i */
    public int f39721i;

    /* JADX INFO: renamed from: jq */
    public boolean f39722jq;

    /* JADX INFO: renamed from: ju */
    public int f39723ju;

    /* JADX INFO: renamed from: l */
    public int f39724l;

    /* JADX INFO: renamed from: lg */
    public int f39725lg;

    /* JADX INFO: renamed from: mj */
    public int f39726mj;

    /* JADX INFO: renamed from: qa */
    public int f39727qa;

    /* JADX INFO: renamed from: w */
    public int f39730w;

    /* JADX INFO: renamed from: y */
    public int f39731y;

    /* JADX INFO: renamed from: z */
    public float f39732z;

    /* JADX INFO: renamed from: vf */
    public int f39729vf = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: a */
    public int f39715a = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: t */
    public int f39728t = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: dt */
    public int f39717dt = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: h */
    public List<Integer> f39720h = new ArrayList();

    /* JADX INFO: renamed from: vf */
    public int m41936vf() {
        return this.f39726mj;
    }

    /* JADX INFO: renamed from: a */
    public int m41935a() {
        return this.f39731y - this.f39719g;
    }

    /* JADX INFO: renamed from: vf */
    public void m41937vf(View view, int i, int i2, int i3, int i4) {
        InterfaceC8944a interfaceC8944a = (InterfaceC8944a) view.getLayoutParams();
        this.f39729vf = Math.min(this.f39729vf, (view.getLeft() - interfaceC8944a.mo41861ju()) - i);
        this.f39715a = Math.min(this.f39715a, (view.getTop() - interfaceC8944a.mo41859h()) - i2);
        this.f39728t = Math.max(this.f39728t, view.getRight() + interfaceC8944a.mo41863lg() + i3);
        this.f39717dt = Math.max(this.f39717dt, view.getBottom() + interfaceC8944a.mo41865qa() + i4);
    }
}
