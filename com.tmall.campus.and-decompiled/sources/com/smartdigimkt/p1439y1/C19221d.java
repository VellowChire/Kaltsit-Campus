package com.smartdigimkt.p1439y1;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import com.alibaba.wireless.security.SecExceptionCode;
import com.smartdigimkt.p1308d0.C17639l;
import com.smartdigimkt.p1308d0.C17640m;
import com.smartdigimkt.p1330g2.AbstractC17949c;
import com.smartdigimkt.p1337h3.C18016a;
import com.smartdigimkt.p1343i3.AbstractC18074c;
import com.smartdigimkt.p1390q1.C18491c;
import com.smartdigimkt.p1413u.C18971a;
import com.smartdigimkt.p1415u1.InterfaceC19011k;
import com.smartdigimkt.p1419v.AbstractC19070p;
import com.smartdigimkt.p1419v.AbstractC19080z;
import com.smartdigimkt.p1435x3.C19202e;
import com.smartdigimkt.p1442y4.AbstractC19247k;
import com.smartdigimkt.sdk.basead.p1406ui.RoundCornerRelativeLayout;
import com.smartdigimkt.sdk.basead.p1406ui.animplayerview.BasePlayerView;
import com.smartdigimkt.sdk.basead.webtemplet.WTWebContainerView;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: com.smartdigimkt.y1.d */
/* JADX INFO: loaded from: classes6.dex */
public final class C19221d {

    /* JADX INFO: renamed from: a */
    public final String f70812a = C19221d.class.getSimpleName();

    /* JADX INFO: renamed from: b */
    public final Context f70813b;

    /* JADX INFO: renamed from: c */
    public final C18016a f70814c;

    /* JADX INFO: renamed from: d */
    public final AbstractC18074c f70815d;

    /* JADX INFO: renamed from: e */
    public final int f70816e;

    /* JADX INFO: renamed from: f */
    public boolean f70817f;

    /* JADX INFO: renamed from: g */
    public AbstractC17949c f70818g;

    /* JADX INFO: renamed from: h */
    public BasePlayerView f70819h;

    /* JADX INFO: renamed from: i */
    public InterfaceC19011k f70820i;

    /* JADX INFO: renamed from: j */
    public InterfaceC19220c f70821j;

    /* JADX INFO: renamed from: k */
    public long f70822k;

    /* JADX INFO: renamed from: l */
    public long f70823l;

    /* JADX INFO: renamed from: m */
    public C19218a f70824m;

    /* JADX INFO: renamed from: n */
    public C18971a f70825n;

    /* JADX INFO: renamed from: o */
    public final boolean f70826o;

    /* JADX INFO: renamed from: p */
    public final View f70827p;

    /* JADX INFO: renamed from: q */
    public WTWebContainerView f70828q;

    /* JADX INFO: renamed from: r */
    public boolean f70829r;

    /* JADX INFO: renamed from: s */
    public ConcurrentHashMap f70830s;

    /* JADX WARN: Removed duplicated region for block: B:12:0x0057  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C19221d(View view, C18016a c18016a, AbstractC18074c abstractC18074c, int i) {
        boolean zM77995e;
        this.f70829r = true;
        Context context = view.getContext();
        this.f70813b = context;
        this.f70814c = c18016a;
        this.f70815d = abstractC18074c;
        this.f70816e = i;
        this.f70819h = (BasePlayerView) view.findViewById(AbstractC19247k.m78322a(context, "myoffer_player_view_id", "id"));
        if (c18016a == null || abstractC18074c == null) {
            zM77995e = false;
        } else {
            String strValueOf = String.valueOf(c18016a.f66589b);
            strValueOf.getClass();
            if (strValueOf.equals("1")) {
                zM77995e = !TextUtils.isEmpty(abstractC18074c.f66777i);
            } else if (strValueOf.equals("3")) {
                zM77995e = AbstractC19080z.m77995e(abstractC18074c, c18016a);
            }
        }
        this.f70826o = zM77995e;
        View viewFindViewById = view.findViewById(AbstractC19247k.m78322a(context, "myoffer_player_view_container_id", "id"));
        this.f70827p = viewFindViewById;
        if (viewFindViewById != null && (viewFindViewById instanceof RoundCornerRelativeLayout)) {
            ((RoundCornerRelativeLayout) viewFindViewById).setRadius(0);
        }
        this.f70829r = true;
    }

    /* JADX INFO: renamed from: a */
    public final void m78201a(boolean z, List list, C18491c c18491c) {
        this.f70817f = z;
        BasePlayerView basePlayerView = this.f70819h;
        if (basePlayerView != null) {
            C19218a c19218a = new C19218a(this);
            this.f70824m = c19218a;
            basePlayerView.setListener(c19218a);
            this.f70819h.init(this.f70815d, this.f70814c, this.f70817f, list, c18491c);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m78202b() {
        InterfaceC19220c interfaceC19220c;
        BasePlayerView basePlayerView = this.f70819h;
        if (basePlayerView != null) {
            if (basePlayerView.isPlaying() && (interfaceC19220c = this.f70821j) != null) {
                AbstractC19070p.m77974a(11, this.f70815d, interfaceC19220c.mo77040a());
            }
            this.f70819h.pause();
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m78205c() {
        BasePlayerView basePlayerView;
        if (this.f70829r && (basePlayerView = this.f70819h) != null && basePlayerView.hasVideo()) {
            if (!this.f70819h.isPlaying() && this.f70821j != null) {
                this.f70822k = System.currentTimeMillis();
                long currentPosition = this.f70819h.getCurrentPosition();
                this.f70823l = currentPosition;
                if (currentPosition != 0) {
                    AbstractC19070p.m77974a(15, this.f70815d, this.f70821j.mo77040a());
                }
            }
            this.f70819h.start();
            if (this.f70817f || !this.f70826o) {
                return;
            }
            if (this.f70825n == null) {
                C18971a c18971a = new C18971a();
                this.f70825n = c18971a;
                c18971a.m77888a(this.f70813b);
            }
            this.f70825n.m77889b();
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m78206d() {
        m78200a(SecExceptionCode.SEC_ERROR_INIT_LOW_VERSION_DATA);
        BasePlayerView basePlayerView = this.f70819h;
        if (basePlayerView == null || !basePlayerView.isPlaying()) {
            return;
        }
        this.f70819h.stop();
        this.f70819h.removeAllViews();
        InterfaceC19220c interfaceC19220c = this.f70821j;
        if (interfaceC19220c != null) {
            C17639l c17639lMo77040a = interfaceC19220c.mo77040a();
            c17639lMo77040a.f65418g = this.f70821j.mo77041b();
            AbstractC19070p.m77974a(16, this.f70815d, c17639lMo77040a);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m78203b(int i) {
        BasePlayerView basePlayerView = this.f70819h;
        boolean zIsPlaying = basePlayerView != null ? basePlayerView.isPlaying() : false;
        m78202b();
        if (zIsPlaying) {
            C19202e.m78157a().m78163a(new RunnableC19219b(this, i), 0L, 8);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m78204b(boolean z) {
        if (!z && this.f70826o) {
            if (this.f70825n == null) {
                C18971a c18971a = new C18971a();
                this.f70825n = c18971a;
                c18971a.m77888a(this.f70813b);
            }
            this.f70825n.m77889b();
        }
        this.f70817f = z;
        BasePlayerView basePlayerView = this.f70819h;
        if (basePlayerView != null) {
            basePlayerView.setMute(z);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m78200a(int i) {
        AbstractC17949c abstractC17949c = this.f70818g;
        if (abstractC17949c != null) {
            abstractC17949c.m76931a(i);
        }
        WTWebContainerView wTWebContainerView = this.f70828q;
        if (wTWebContainerView != null) {
            AbstractC17949c abstractC17949c2 = this.f70818g;
            wTWebContainerView.notifyInnerAdEvent(i, abstractC17949c2 != null ? abstractC17949c2.f66455f : null);
        }
    }

    /* JADX INFO: renamed from: a */
    public final long m78198a() {
        BasePlayerView basePlayerView = this.f70819h;
        if (basePlayerView != null) {
            return basePlayerView.getCurrentPosition();
        }
        return 0L;
    }

    /* JADX INFO: renamed from: a */
    public final C17640m m78199a(boolean z) {
        BasePlayerView basePlayerView = this.f70819h;
        if (basePlayerView == null || !basePlayerView.hasVideo()) {
            return null;
        }
        C17640m c17640m = new C17640m();
        c17640m.f65436i = this.f70816e == 2 ? 4 : 1;
        c17640m.f65438k = 1;
        BasePlayerView basePlayerView2 = this.f70819h;
        c17640m.f65428a = basePlayerView2 != null ? basePlayerView2.getVideoLength() / 1000 : 0L;
        c17640m.f65429b = this.f70823l / 1000;
        BasePlayerView basePlayerView3 = this.f70819h;
        c17640m.f65430c = basePlayerView3 != null ? basePlayerView3.getCurrentPosition() / 1000 : 0L;
        long j = this.f70823l;
        c17640m.f65431d = j == 0 ? 1 : 0;
        c17640m.f65437j = j == 0 ? 1 : 2;
        BasePlayerView basePlayerView4 = this.f70819h;
        c17640m.f65432e = (basePlayerView4 == null || basePlayerView4.getCurrentPosition() != this.f70819h.getVideoLength()) ? 0 : 1;
        c17640m.f65439l = z ? 0 : 2;
        c17640m.f65433f = this.f70822k;
        System.currentTimeMillis();
        BasePlayerView basePlayerView5 = this.f70819h;
        c17640m.f65434g = basePlayerView5 != null ? basePlayerView5.getCurrentPosition() : 0L;
        c17640m.toString();
        return c17640m;
    }
}
