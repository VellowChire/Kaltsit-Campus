package p007cj.mobile.p013jt.core.nativead;

import android.view.View;
import p007cj.mobile.p013jt.common.log.C2168a;
import p007cj.mobile.p013jt.common.utils.C2343q0;

/* JADX INFO: renamed from: cj.mobile.jt.core.nativead.g */
/* JADX INFO: loaded from: classes.dex */
public final class ViewOnClickListenerC2515g implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    public int f3814a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ boolean f3815b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C2517i f3816c;

    public ViewOnClickListenerC2515g(C2517i c2517i, boolean z) {
        this.f3816c = c2517i;
        this.f3815b = z;
        this.f3814a = c2517i.f3837p.m1694h().m1699a();
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = 1;
        int i2 = this.f3814a - 1;
        this.f3814a = i2;
        boolean z = i2 <= 0;
        String str = this.f3816c.f3837p.f3684a;
        if (this.f3815b && !z) {
            i = 6;
        }
        C2343q0.m1543a(str, i);
        if (!z && this.f3815b) {
            this.f3816c.m1721a();
            return;
        }
        if (this.f3816c.f3838q != null) {
            C2168a.m1335a("onAdClose");
            this.f3816c.f3838q.onAdClose();
        }
        this.f3816c.destroy();
    }
}
