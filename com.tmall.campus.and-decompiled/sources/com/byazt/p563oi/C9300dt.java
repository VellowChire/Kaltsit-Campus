package com.byazt.p563oi;

import android.view.View;
import android.view.ViewParent;
import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: renamed from: com.byazt.oi.dt */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1576, 71})
public class C9300dt {

    /* JADX INFO: renamed from: a */
    public ViewParent f41250a;

    /* JADX INFO: renamed from: dt */
    public boolean f41251dt;

    /* JADX INFO: renamed from: i */
    public int[] f41252i;

    /* JADX INFO: renamed from: t */
    public final View f41253t;

    /* JADX INFO: renamed from: vf */
    public ViewParent f41254vf;

    public C9300dt(View view) {
        this.f41253t = view;
    }

    /* JADX INFO: renamed from: vf */
    public void m43940vf(boolean z) {
        if (this.f41251dt) {
            C9302mj.m43954fo(this.f41253t);
        }
        this.f41251dt = z;
    }

    /* JADX INFO: renamed from: vf */
    public boolean m43941vf() {
        return this.f41251dt;
    }

    /* JADX INFO: renamed from: a */
    public boolean m43936a() {
        return m43944vf(0);
    }

    /* JADX INFO: renamed from: vf */
    public boolean m43944vf(int i) {
        return m43934dt(i) != null;
    }

    /* JADX INFO: renamed from: a */
    public boolean m43937a(int i) {
        return m43945vf(i, 0);
    }

    /* JADX INFO: renamed from: vf */
    public boolean m43945vf(int i, int i2) {
        if (m43944vf(i2)) {
            return true;
        }
        if (!m43941vf()) {
            return false;
        }
        View view = this.f41253t;
        for (ViewParent parent = this.f41253t.getParent(); parent != null; parent = parent.getParent()) {
            if (C9306y.m43977vf(parent, view, this.f41253t, i, i2)) {
                m43935vf(i2, parent);
                C9306y.m43971a(parent, view, this.f41253t, i, i2);
                return true;
            }
            if (parent instanceof View) {
                view = (View) parent;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: t */
    public void m43938t() {
        m43939t(0);
    }

    /* JADX INFO: renamed from: t */
    public void m43939t(int i) {
        ViewParent viewParentM43934dt = m43934dt(i);
        if (viewParentM43934dt != null) {
            C9306y.m43972vf(viewParentM43934dt, this.f41253t, i);
            m43935vf(i, (ViewParent) null);
        }
    }

    /* JADX INFO: renamed from: vf */
    public boolean m43946vf(int i, int i2, int i3, int i4, int[] iArr) {
        return m43947vf(i, i2, i3, i4, iArr, 0);
    }

    /* JADX INFO: renamed from: vf */
    public boolean m43947vf(int i, int i2, int i3, int i4, int[] iArr, int i5) {
        ViewParent viewParentM43934dt;
        int i6;
        int i7;
        if (!m43941vf() || (viewParentM43934dt = m43934dt(i5)) == null) {
            return false;
        }
        if (i == 0 && i2 == 0 && i3 == 0 && i4 == 0) {
            if (iArr != null) {
                iArr[0] = 0;
                iArr[1] = 0;
            }
            return false;
        }
        if (iArr != null) {
            this.f41253t.getLocationInWindow(iArr);
            i6 = iArr[0];
            i7 = iArr[1];
        } else {
            i6 = 0;
            i7 = 0;
        }
        C9306y.m43973vf(viewParentM43934dt, this.f41253t, i, i2, i3, i4, i5);
        if (iArr != null) {
            this.f41253t.getLocationInWindow(iArr);
            iArr[0] = iArr[0] - i6;
            iArr[1] = iArr[1] - i7;
        }
        return true;
    }

    /* JADX INFO: renamed from: vf */
    public boolean m43948vf(int i, int i2, int[] iArr, int[] iArr2) {
        return m43949vf(i, i2, iArr, iArr2, 0);
    }

    /* JADX INFO: renamed from: vf */
    public boolean m43949vf(int i, int i2, int[] iArr, int[] iArr2, int i3) {
        ViewParent viewParentM43934dt;
        int i4;
        int i5;
        if (!m43941vf() || (viewParentM43934dt = m43934dt(i3)) == null) {
            return false;
        }
        if (i == 0 && i2 == 0) {
            if (iArr2 != null) {
                iArr2[0] = 0;
                iArr2[1] = 0;
            }
            return false;
        }
        if (iArr2 != null) {
            this.f41253t.getLocationInWindow(iArr2);
            i4 = iArr2[0];
            i5 = iArr2[1];
        } else {
            i4 = 0;
            i5 = 0;
        }
        if (iArr == null) {
            if (this.f41252i == null) {
                this.f41252i = new int[2];
            }
            iArr = this.f41252i;
        }
        iArr[0] = 0;
        iArr[1] = 0;
        C9306y.m43974vf(viewParentM43934dt, this.f41253t, i, i2, iArr, i3);
        if (iArr2 != null) {
            this.f41253t.getLocationInWindow(iArr2);
            iArr2[0] = iArr2[0] - i4;
            iArr2[1] = iArr2[1] - i5;
        }
        return (iArr[0] == 0 && iArr[1] == 0) ? false : true;
    }

    /* JADX INFO: renamed from: vf */
    public boolean m43943vf(float f, float f2, boolean z) {
        ViewParent viewParentM43934dt;
        if (!m43941vf() || (viewParentM43934dt = m43934dt(0)) == null) {
            return false;
        }
        return C9306y.m43976vf(viewParentM43934dt, this.f41253t, f, f2, z);
    }

    /* JADX INFO: renamed from: vf */
    public boolean m43942vf(float f, float f2) {
        ViewParent viewParentM43934dt;
        if (!m43941vf() || (viewParentM43934dt = m43934dt(0)) == null) {
            return false;
        }
        return C9306y.m43975vf(viewParentM43934dt, this.f41253t, f, f2);
    }

    /* JADX INFO: renamed from: dt */
    private ViewParent m43934dt(int i) {
        if (i == 0) {
            return this.f41254vf;
        }
        if (i != 1) {
            return null;
        }
        return this.f41250a;
    }

    /* JADX INFO: renamed from: vf */
    private void m43935vf(int i, ViewParent viewParent) {
        if (i == 0) {
            this.f41254vf = viewParent;
        } else {
            if (i != 1) {
                return;
            }
            this.f41250a = viewParent;
        }
    }
}
