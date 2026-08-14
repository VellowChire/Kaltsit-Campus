package com.smartdigimkt.p1341i1;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.smartdigimkt.p1292a5.C17511u;
import com.smartdigimkt.p1308d0.C17639l;
import com.smartdigimkt.p1337h3.C18016a;
import com.smartdigimkt.p1343i3.AbstractC18075d;
import com.smartdigimkt.p1343i3.AbstractC18079h;
import com.smartdigimkt.p1359l1.C18180q;
import com.smartdigimkt.p1359l1.InterfaceC18164a;
import com.smartdigimkt.p1419v.AbstractC19080z;
import com.smartdigimkt.p1429w3.C19178f;
import java.util.List;
import org.json.JSONArray;

/* JADX INFO: renamed from: com.smartdigimkt.i1.t */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AbstractC18055t {

    /* JADX INFO: renamed from: a */
    public final Context f66701a;

    /* JADX INFO: renamed from: b */
    public final AbstractC18079h f66702b;

    /* JADX INFO: renamed from: c */
    public final C18016a f66703c;

    /* JADX INFO: renamed from: d */
    public final boolean f66704d;

    /* JADX INFO: renamed from: e */
    public InterfaceC18164a f66705e;

    /* JADX INFO: renamed from: f */
    public boolean f66706f;

    /* JADX INFO: renamed from: g */
    public String f66707g;

    /* JADX INFO: renamed from: h */
    public int f66708h;

    /* JADX INFO: renamed from: i */
    public int f66709i;

    /* JADX INFO: renamed from: j */
    public int f66710j;

    /* JADX INFO: renamed from: k */
    public JSONArray f66711k;

    /* JADX INFO: renamed from: l */
    public long f66712l;

    /* JADX INFO: renamed from: m */
    public final boolean f66713m;

    /* JADX INFO: renamed from: n */
    public boolean f66714n = false;

    public AbstractC18055t(Context context, AbstractC18079h abstractC18079h, C18016a c18016a, boolean z) {
        AbstractC18075d abstractC18075d;
        this.f66708h = 1;
        this.f66701a = context.getApplicationContext();
        this.f66702b = abstractC18079h;
        this.f66703c = c18016a;
        this.f66704d = z;
        if (c18016a != null && (abstractC18075d = c18016a.f66605r) != null) {
            this.f66713m = abstractC18075d.f66913o == 0;
        }
        this.f66708h = AbstractC19080z.m77995e(abstractC18079h, c18016a) ? 1 : 2;
    }

    /* JADX INFO: renamed from: a */
    public abstract View mo77060a(Context context, C17511u c17511u);

    /* JADX INFO: renamed from: a */
    public void mo77065a(int i, int i2) {
        this.f66709i = i;
        this.f66710j = i2;
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo77046a(View view, List list, List list2, FrameLayout.LayoutParams layoutParams, View view2);

    /* JADX INFO: renamed from: a */
    public abstract void mo77048a(boolean z);

    /* JADX INFO: renamed from: b */
    public abstract void mo77049b();

    /* JADX INFO: renamed from: c */
    public View mo77062c() {
        return null;
    }

    /* JADX INFO: renamed from: d */
    public abstract ViewGroup mo77063d();

    /* JADX INFO: renamed from: e */
    public abstract View mo77050e();

    /* JADX INFO: renamed from: f */
    public long mo77051f() {
        return 0L;
    }

    /* JADX INFO: renamed from: g */
    public boolean mo77069g() {
        return this.f66704d;
    }

    /* JADX INFO: renamed from: h */
    public void mo77070h() {
        mo77052j();
    }

    /* JADX INFO: renamed from: i */
    public void mo77071i() {
        mo77053k();
    }

    /* JADX INFO: renamed from: j */
    public void mo77052j() {
    }

    /* JADX INFO: renamed from: k */
    public void mo77053k() {
    }

    /* JADX INFO: renamed from: l */
    public void mo77054l() {
    }

    /* JADX INFO: renamed from: a */
    public void mo77066a(C18180q c18180q) {
        this.f66705e = c18180q;
    }

    /* JADX INFO: renamed from: a */
    public void mo77067a(String str) {
        this.f66707g = str;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m77068a(boolean z, boolean z2) {
        AbstractC18079h abstractC18079h = this.f66702b;
        if (abstractC18079h.f66784p != 67) {
            return false;
        }
        if (!z2) {
            if (this.f66714n) {
                return false;
            }
            this.f66714n = true;
        }
        return abstractC18079h.m77163a(z, z2);
    }

    /* JADX INFO: renamed from: a */
    public final C17639l m77064a() {
        C17639l c17639l = new C17639l(this.f66703c, "");
        View viewMo77050e = mo77050e();
        if (viewMo77050e != null) {
            c17639l.f65416e = viewMo77050e.getWidth();
            c17639l.f65417f = viewMo77050e.getHeight();
            try {
                int[] iArr = new int[2];
                viewMo77050e.getLocationOnScreen(iArr);
                c17639l.f65423l = iArr[0];
                c17639l.f65424m = iArr[1];
            } catch (Throwable unused) {
            }
            c17639l.f65425n = C19178f.m78109a(viewMo77050e);
            long j = this.f66712l;
            if (j > 0) {
                c17639l.f65426o = j;
            }
        }
        return c17639l;
    }
}
