package com.smartdigimkt.p1303c2;

import android.content.Context;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.smartdigimkt.p1330g2.InterfaceC17953e;
import com.smartdigimkt.p1337h3.C18016a;
import com.smartdigimkt.p1343i3.AbstractC18074c;
import com.smartdigimkt.p1343i3.AbstractC18075d;
import com.smartdigimkt.p1396r1.C18707r0;
import com.smartdigimkt.p1417u3.AbstractC19029h;
import com.smartdigimkt.p1419v.AbstractC19080z;
import com.smartdigimkt.p1423v3.AbstractC19107d;
import com.smartdigimkt.p1429w3.C19178f;
import com.smartdigimkt.p1442y4.AbstractC19247k;
import com.smartdigimkt.sdk.basead.p1406ui.CloseImageView;
import com.smartdigimkt.sdk.basead.p1406ui.CountDownView;

/* JADX INFO: renamed from: com.smartdigimkt.c2.d */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AbstractC17592d {

    /* JADX INFO: renamed from: a */
    public final Context f65246a;

    /* JADX INFO: renamed from: b */
    public final AbstractC18074c f65247b;

    /* JADX INFO: renamed from: c */
    public final C18016a f65248c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC17953e f65249d;

    /* JADX INFO: renamed from: f */
    public final int f65251f;

    /* JADX INFO: renamed from: g */
    public final ViewGroup f65252g;

    /* JADX INFO: renamed from: h */
    public C18707r0 f65253h;

    /* JADX INFO: renamed from: i */
    public final HandlerC17590b f65254i;

    /* JADX INFO: renamed from: k */
    public Thread f65256k;

    /* JADX INFO: renamed from: l */
    public long f65257l;

    /* JADX INFO: renamed from: m */
    public long f65258m;

    /* JADX INFO: renamed from: n */
    public CountDownView f65259n;

    /* JADX INFO: renamed from: o */
    public final C19178f f65260o;

    /* JADX INFO: renamed from: j */
    public boolean f65255j = false;

    /* JADX INFO: renamed from: e */
    public final C17589a f65250e = new C17589a(this);

    public AbstractC17592d(Context context, AbstractC18074c abstractC18074c, C18016a c18016a, InterfaceC17953e interfaceC17953e, int i, ViewGroup viewGroup) {
        AbstractC18075d abstractC18075d;
        this.f65246a = context.getApplicationContext();
        this.f65247b = abstractC18074c;
        this.f65248c = c18016a;
        this.f65249d = interfaceC17953e;
        this.f65251f = i;
        this.f65252g = viewGroup;
        this.f65260o = new C19178f((abstractC18074c == null || (abstractC18075d = abstractC18074c.f66791w) == null) ? 1 : abstractC18075d.m77098a());
        this.f65254i = new HandlerC17590b(this, Looper.getMainLooper());
    }

    /* JADX INFO: renamed from: a */
    public void mo76568a() {
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo76570a(RelativeLayout relativeLayout);

    /* JADX INFO: renamed from: a */
    public final void m76571a(boolean z) {
        String strValueOf;
        int i;
        int iM77985a = AbstractC19080z.m77985a(this.f65248c, this.f65252g.getContext());
        AbstractC18075d abstractC18075d = this.f65248c.f66605r;
        int i2 = abstractC18075d.f66835N0;
        if (i2 != 3) {
            strValueOf = i2 != 4 ? i2 != 5 ? "" : String.valueOf(abstractC18075d.f66862W0) : String.valueOf(abstractC18075d.f66865X0);
            i = 0;
        } else {
            strValueOf = String.valueOf(abstractC18075d.f66859V0);
            i = abstractC18075d.f66856U0;
        }
        AbstractC18074c abstractC18074c = this.f65247b;
        C18016a c18016a = this.f65248c;
        int i3 = abstractC18075d.f66835N0;
        AbstractC19029h.m77924a(abstractC18074c, c18016a, iM77985a, z, i3, strValueOf, i, i3);
    }

    /* JADX INFO: renamed from: b */
    public final CloseImageView m76572b() {
        C18707r0 c18707r0 = this.f65253h;
        if (c18707r0 != null) {
            return c18707r0.f68690a.getCloseView();
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public View mo76574c() {
        return this.f65252g;
    }

    /* JADX INFO: renamed from: d */
    public void mo76575d() {
    }

    /* JADX INFO: renamed from: b */
    public final void m76573b(long j) {
        CloseImageView closeImageViewM76572b = m76572b();
        if (j > 0) {
            j = Math.min(j, 30L);
        } else if (j < 0) {
            j = Math.max(j, -30L);
        }
        long j2 = j * 1000;
        if (closeImageViewM76572b != null) {
            CountDownView countDownView = new CountDownView(this.f65246a);
            this.f65259n = countDownView;
            Context context = this.f65246a;
            countDownView.setCountDownEndDrawable(AbstractC19107d.m78048a(context, AbstractC19247k.m78322a(context, "myoffer_base_close_icon", "drawable")));
            this.f65259n.setDuration(Math.abs(j2));
            if (Math.abs(j2) > 0) {
                long jAbs = Math.abs(j2);
                if (this.f65256k == null) {
                    this.f65257l = 0L;
                    this.f65258m = jAbs;
                    this.f65255j = true;
                    Thread thread = new Thread(new RunnableC17591c(this));
                    this.f65256k = thread;
                    thread.setName("sdm_type_endcard_improve_progress");
                    this.f65256k.start();
                }
            } else {
                mo76569a(0L);
            }
            if (j2 >= 0) {
                this.f65259n.setVisibility(0);
            } else {
                this.f65259n.setVisibility(8);
            }
            CloseImageView closeImageViewM76572b2 = m76572b();
            if (closeImageViewM76572b2 == null || this.f65259n == null) {
                return;
            }
            ((ViewGroup) closeImageViewM76572b2.getParent()).addView(this.f65259n, closeImageViewM76572b2.getLayoutParams());
            if (m76572b() != null) {
                AbstractC19107d.m78052a(m76572b());
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void mo76569a(long j) {
        CountDownView countDownView = this.f65259n;
        if (countDownView != null) {
            countDownView.refresh(j);
            if (this.f65257l >= this.f65258m) {
                this.f65259n.setVisibility(0);
            }
        }
    }
}
