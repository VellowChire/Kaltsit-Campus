package com.octopus.p1218ad.internal.p1264e;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import com.octopus.p1218ad.AdActivity;
import com.octopus.p1218ad.C17080R;
import com.octopus.p1218ad.internal.C17232c;
import com.octopus.p1218ad.internal.C17306q;
import com.octopus.p1218ad.internal.EnumC17305p;
import com.octopus.p1218ad.internal.p1259b.C17225a;
import com.octopus.p1218ad.internal.p1260c.C17234b;
import com.octopus.p1218ad.internal.p1260c.C17238f;
import com.octopus.p1218ad.p1232d.p1256b.C17177f;
import com.taobao.wireless.security.sdk.securesignature.SecureSignatureDefine;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Queue;

/* JADX INFO: renamed from: com.octopus.ad.internal.e.f */
/* JADX INFO: compiled from: InterstitialAdViewImpl.java */
/* JADX INFO: loaded from: classes6.dex */
public class C17292f extends AbstractViewTreeObserverOnGlobalLayoutListenerC17287a {

    /* JADX INFO: renamed from: t */
    public static C17292f f64105t;

    /* JADX INFO: renamed from: A */
    private final Queue<InterfaceC17291e> f64106A;

    /* JADX INFO: renamed from: B */
    private AdActivity.InterfaceC17073a f64107B;

    /* JADX INFO: renamed from: u */
    protected boolean f64108u;

    /* JADX INFO: renamed from: v */
    protected boolean f64109v;

    /* JADX INFO: renamed from: w */
    private int f64110w;

    /* JADX INFO: renamed from: x */
    private int f64111x;

    /* JADX INFO: renamed from: y */
    private boolean f64112y;

    /* JADX INFO: renamed from: z */
    private final String f64113z;

    @Override // com.octopus.p1218ad.internal.p1264e.AbstractViewTreeObserverOnGlobalLayoutListenerC17287a
    /* JADX INFO: renamed from: k */
    public boolean mo75454k() {
        return true;
    }

    @Override // com.octopus.p1218ad.internal.p1264e.AbstractViewTreeObserverOnGlobalLayoutListenerC17287a, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
    }

    public C17292f(Context context, EnumC17305p enumC17305p, boolean z, String str) {
        super(context, str);
        this.f64110w = 0;
        this.f64111x = 10000;
        this.f64106A = new LinkedList();
        this.f64107B = null;
        this.f64108u = false;
        this.f64109v = false;
        this.f63977f = enumC17305p;
        this.f63978g = z;
        this.f64113z = str;
        this.f63974c.m75167a(enumC17305p);
        if (m75445d()) {
            this.f64110w = -16777216;
        } else if (z) {
            this.f64110w = 0;
        } else {
            this.f64110w = Color.argb(8, 0, 0, 0);
        }
    }

    public void setDismissOnClick(boolean z) {
        this.f64112y = z;
    }

    @Override // com.octopus.p1218ad.internal.p1264e.AbstractViewTreeObserverOnGlobalLayoutListenerC17287a
    /* JADX INFO: renamed from: a */
    public void mo75423a(Context context, AttributeSet attributeSet) {
        super.mo75423a(context, attributeSet);
        try {
            this.f63976e.m75041a(-1, this.f64113z);
            DisplayMetrics displayMetricsM75053b = C17234b.m75053b(context);
            int top2 = displayMetricsM75053b.heightPixels;
            int i = displayMetricsM75053b.widthPixels;
            try {
                Activity activity = (Activity) context;
                activity.getWindow().getDecorView().getWindowVisibleDisplayFrame(new Rect());
                top2 -= activity.getWindow().findViewById(R.id.content).getTop();
            } catch (Exception e) {
                C17177f.m74450a("OctopusAd", "An Exception Caught", e);
            }
            C17306q c17306qM75560a = C17306q.m75560a();
            int iM75603q = (int) ((top2 / c17306qM75560a.m75603q()) + 0.5f);
            this.f63974c.m75171b((int) ((i / c17306qM75560a.m75602p()) + 0.5f));
            this.f63974c.m75176c(iM75603q);
        } catch (Exception e2) {
            C17177f.m74450a("OctopusAd", "An Exception Caught", e2);
        }
    }

    @Override // com.octopus.p1218ad.internal.InterfaceC17194a
    public EnumC17305p getMediaType() {
        return this.f63977f;
    }

    @Override // com.octopus.p1218ad.internal.p1264e.AbstractViewTreeObserverOnGlobalLayoutListenerC17287a
    /* JADX INFO: renamed from: a */
    public boolean mo75435a(C17225a.a aVar) {
        C17232c c17232c;
        m75451h();
        getAdParameters().m75169a(false);
        this.f63975d = aVar;
        C17238f.m75098b(C17238f.f63734c, C17238f.m75089a(C17080R.string.load_ad_int));
        if (!mo74627a() || (c17232c = this.f63976e) == null) {
            return false;
        }
        c17232c.m75040a();
        this.f63976e.m75042a(this.f64113z);
        this.f63979h = 1;
        this.f63980i = 0;
        return true;
    }

    @Override // com.octopus.p1218ad.internal.p1264e.AbstractViewTreeObserverOnGlobalLayoutListenerC17287a
    /* JADX INFO: renamed from: a */
    public boolean mo75436a(InterfaceC17289c interfaceC17289c) {
        if (!m75501b(interfaceC17289c)) {
            m75438b(80102);
            return false;
        }
        InterfaceC17289c interfaceC17289c2 = this.f63962b;
        if (interfaceC17289c2 != null) {
            interfaceC17289c2.mo74309k();
        }
        if (!this.f64108u && !this.f64109v) {
            this.f63962b = interfaceC17289c;
            this.f64106A.add(new C17290d(interfaceC17289c, Long.valueOf(System.currentTimeMillis()), false));
            return true;
        }
        if (interfaceC17289c == null) {
            return true;
        }
        interfaceC17289c.mo74309k();
        return true;
    }

    /* JADX INFO: renamed from: b */
    private boolean m75501b(InterfaceC17289c interfaceC17289c) {
        if (interfaceC17289c != null && !interfaceC17289c.mo74308j()) {
            return true;
        }
        C17238f.m75102e(C17238f.f63732a, "Loaded an ad with an invalid displayable");
        return false;
    }

    /* JADX INFO: renamed from: a */
    private boolean m75500a(long j) {
        boolean z;
        ArrayList arrayList = new ArrayList();
        Iterator<InterfaceC17291e> it = this.f64106A.iterator();
        while (true) {
            if (!it.hasNext()) {
                z = false;
                break;
            }
            InterfaceC17291e next = it.next();
            if (next != null && j - next.mo75497a() <= C17306q.f64216y && j - next.mo75497a() >= 0 && !next.mo75498b()) {
                z = true;
                break;
            }
            arrayList.add(next);
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            this.f64106A.remove((InterfaceC17291e) it2.next());
        }
        return z;
    }

    @Override // com.octopus.p1218ad.internal.p1264e.AbstractViewTreeObserverOnGlobalLayoutListenerC17287a
    /* JADX INFO: renamed from: a */
    public void mo75422a(Context context) {
        if (context == null) {
            return;
        }
        if ((this.f63986o && !this.f63985n) || !this.f63989r) {
            this.f63987p = true;
            this.f63990s = context;
            return;
        }
        C17238f.m75098b(C17238f.f63734c, C17238f.m75089a(C17080R.string.show_int));
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (m75500a(jCurrentTimeMillis) && !this.f64108u) {
            Intent intent = new Intent(context, AdActivity.m73414a());
            intent.addFlags(268435456);
            intent.putExtra("ACTIVITY_TYPE", "INTERSTITIAL");
            intent.putExtra(SecureSignatureDefine.SG_KEY_SIGN_TIME, jCurrentTimeMillis);
            intent.putExtra("CLOSE_BUTTON_DELAY", this.f64111x);
            f64105t = this;
            try {
                context.startActivity(intent);
                return;
            } catch (Exception unused) {
                f64105t = null;
                return;
            }
        }
        C17238f.m75101d(C17238f.f63732a, C17238f.m75089a(C17080R.string.empty_queue));
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        C17238f.m75098b(C17238f.f63734c, C17238f.m75089a(C17080R.string.set_bg));
        this.f64110w = i;
    }

    public int getBackgroundColor() {
        C17238f.m75098b(C17238f.f63734c, C17238f.m75089a(C17080R.string.get_bg));
        return this.f64110w;
    }

    @Override // com.octopus.p1218ad.internal.p1264e.AbstractViewTreeObserverOnGlobalLayoutListenerC17287a, com.octopus.p1218ad.AdLifeControl
    public void destroy() {
        super.destroy();
        C17238f.m75098b(C17238f.f63734c, C17238f.m75089a(C17080R.string.destroy_int));
        C17232c c17232c = this.f63976e;
        if (c17232c != null) {
            c17232c.m75040a();
        }
        this.f64106A.clear();
        f64105t = null;
    }

    public int getCloseButtonDelay() {
        return this.f64111x;
    }

    public void setCloseButtonDelay(int i) {
        this.f64111x = Math.min(i, 10000);
    }

    public void setAdImplementation(AdActivity.InterfaceC17073a interfaceC17073a) {
        this.f64107B = interfaceC17073a;
    }

    public AdActivity.InterfaceC17073a getAdImplementation() {
        return this.f64107B;
    }

    public Queue<InterfaceC17291e> getAdQueue() {
        return this.f64106A;
    }

    @Override // com.octopus.p1218ad.internal.p1264e.AbstractViewTreeObserverOnGlobalLayoutListenerC17287a
    /* JADX INFO: renamed from: r */
    public void mo75461r() {
        this.f64108u = true;
    }

    /* JADX INFO: renamed from: t */
    public void m75502t() {
        this.f64109v = true;
    }

    /* JADX INFO: renamed from: u */
    public void m75503u() {
        this.f64109v = false;
    }

    @Override // com.octopus.p1218ad.internal.p1264e.AbstractViewTreeObserverOnGlobalLayoutListenerC17287a, com.octopus.p1218ad.AdLifeControl
    public void cancel() {
        super.cancel();
        f64105t = null;
        this.f64106A.clear();
    }

    @Override // com.octopus.p1218ad.internal.p1264e.AbstractViewTreeObserverOnGlobalLayoutListenerC17287a, com.octopus.p1218ad.AdLifeControl
    public void onCreateLifeCycle() {
        super.onCreateLifeCycle();
    }

    @Override // com.octopus.p1218ad.internal.p1264e.AbstractViewTreeObserverOnGlobalLayoutListenerC17287a, com.octopus.p1218ad.AdLifeControl
    public void onRestartLifeCycle() {
        super.onRestartLifeCycle();
    }

    @Override // com.octopus.p1218ad.internal.p1264e.AbstractViewTreeObserverOnGlobalLayoutListenerC17287a, com.octopus.p1218ad.AdLifeControl
    public void onStartLifeCycle() {
        super.onStartLifeCycle();
    }

    @Override // com.octopus.p1218ad.internal.p1264e.AbstractViewTreeObserverOnGlobalLayoutListenerC17287a, com.octopus.p1218ad.AdLifeControl
    public void onResumeLifeCycle() {
        super.onResumeLifeCycle();
    }

    @Override // com.octopus.p1218ad.internal.p1264e.AbstractViewTreeObserverOnGlobalLayoutListenerC17287a, com.octopus.p1218ad.AdLifeControl
    public void onPauseLifeCycle() {
        super.onPauseLifeCycle();
    }

    @Override // com.octopus.p1218ad.internal.p1264e.AbstractViewTreeObserverOnGlobalLayoutListenerC17287a, com.octopus.p1218ad.AdLifeControl
    public void onStopLifeCycle() {
        super.onStopLifeCycle();
    }

    @Override // com.octopus.p1218ad.internal.p1264e.AbstractViewTreeObserverOnGlobalLayoutListenerC17287a, com.octopus.p1218ad.AdLifeControl
    public void onDestroyLifeCycle() {
        super.onDestroyLifeCycle();
    }
}
