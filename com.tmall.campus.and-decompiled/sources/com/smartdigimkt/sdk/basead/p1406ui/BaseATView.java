package com.smartdigimkt.sdk.basead.p1406ui;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.alibaba.wireless.security.SecExceptionCode;
import com.smartdigimkt.p1288a1.C17466a;
import com.smartdigimkt.p1304c3.C17612b;
import com.smartdigimkt.p1304c3.C17613c;
import com.smartdigimkt.p1308d0.C17628a;
import com.smartdigimkt.p1308d0.C17630c;
import com.smartdigimkt.p1308d0.C17639l;
import com.smartdigimkt.p1310d2.InterfaceC17669g0;
import com.smartdigimkt.p1310d2.InterfaceC17672h0;
import com.smartdigimkt.p1330g2.InterfaceC17953e;
import com.smartdigimkt.p1337h3.C18016a;
import com.smartdigimkt.p1343i3.AbstractC18074c;
import com.smartdigimkt.p1343i3.AbstractC18075d;
import com.smartdigimkt.p1343i3.AbstractC18079h;
import com.smartdigimkt.p1343i3.C18080i;
import com.smartdigimkt.p1353k1.C18144c;
import com.smartdigimkt.p1353k1.RunnableC18143b;
import com.smartdigimkt.p1357l.AbstractC18152a;
import com.smartdigimkt.p1359l1.C18183t;
import com.smartdigimkt.p1361l3.C18190a;
import com.smartdigimkt.p1372n2.AbstractC18332n;
import com.smartdigimkt.p1372n2.C18333o;
import com.smartdigimkt.p1377o1.C18395d;
import com.smartdigimkt.p1377o1.RunnableC18394c;
import com.smartdigimkt.p1390q1.C18491c;
import com.smartdigimkt.p1396r1.C18706r;
import com.smartdigimkt.p1396r1.C18720t;
import com.smartdigimkt.p1396r1.C18727u;
import com.smartdigimkt.p1396r1.C18734v;
import com.smartdigimkt.p1396r1.C18741w;
import com.smartdigimkt.p1396r1.C18748x;
import com.smartdigimkt.p1396r1.C18762z;
import com.smartdigimkt.p1396r1.InterfaceC18584b3;
import com.smartdigimkt.p1396r1.RunnableC18713s;
import com.smartdigimkt.p1396r1.RunnableC18755y;
import com.smartdigimkt.p1407t.C18923c;
import com.smartdigimkt.p1407t.C18932l;
import com.smartdigimkt.p1417u3.AbstractC19029h;
import com.smartdigimkt.p1419v.AbstractC19070p;
import com.smartdigimkt.p1419v.C19078x;
import com.smartdigimkt.p1425w.C19131e;
import com.smartdigimkt.p1425w.C19137k;
import com.smartdigimkt.p1429w3.C19175c;
import com.smartdigimkt.p1429w3.C19178f;
import com.smartdigimkt.p1435x3.C19202e;
import com.smartdigimkt.p1439y1.C19221d;
import com.smartdigimkt.p1441y3.C19233c;
import com.smartdigimkt.sdk.api.IOfferClickHandler;
import com.smartdigimkt.sdk.basead.p1406ui.h5template.WTWebViewSplashATView;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;

/* JADX INFO: loaded from: classes6.dex */
public abstract class BaseATView extends RelativeLayout implements InterfaceC17669g0 {

    /* JADX INFO: renamed from: B */
    public static final /* synthetic */ int f69035B = 0;

    /* JADX INFO: renamed from: A */
    public boolean f69036A;

    /* JADX INFO: renamed from: a */
    public final String f69037a;

    /* JADX INFO: renamed from: b */
    public final C18016a f69038b;

    /* JADX INFO: renamed from: c */
    public final AbstractC18074c f69039c;

    /* JADX INFO: renamed from: d */
    public C19175c f69040d;

    /* JADX INFO: renamed from: e */
    public C19078x f69041e;

    /* JADX INFO: renamed from: f */
    public volatile boolean f69042f;

    /* JADX INFO: renamed from: g */
    public volatile boolean f69043g;

    /* JADX INFO: renamed from: h */
    public boolean f69044h;

    /* JADX INFO: renamed from: i */
    public final String f69045i;

    /* JADX INFO: renamed from: j */
    public final ArrayList f69046j;

    /* JADX INFO: renamed from: k */
    public View f69047k;

    /* JADX INFO: renamed from: l */
    public boolean f69048l;

    /* JADX INFO: renamed from: m */
    public View f69049m;

    /* JADX INFO: renamed from: n */
    public C19221d f69050n;

    /* JADX INFO: renamed from: o */
    public C18706r f69051o;

    /* JADX INFO: renamed from: p */
    public InterfaceC17672h0 f69052p;

    /* JADX INFO: renamed from: q */
    public final C18734v f69053q;

    /* JADX INFO: renamed from: r */
    public final C18748x f69054r;

    /* JADX INFO: renamed from: s */
    public final C18333o f69055s;

    /* JADX INFO: renamed from: t */
    public MCView f69056t;

    /* JADX INFO: renamed from: u */
    public long f69057u;

    /* JADX INFO: renamed from: v */
    public long f69058v;

    /* JADX INFO: renamed from: w */
    public boolean f69059w;

    /* JADX INFO: renamed from: x */
    public boolean f69060x;

    /* JADX INFO: renamed from: y */
    public final C18491c f69061y;

    /* JADX INFO: renamed from: z */
    public final C18741w f69062z;

    public BaseATView(Context context, C18016a c18016a, AbstractC18074c abstractC18074c, String str) {
        super(context);
        this.f69037a = "BaseATView";
        this.f69042f = false;
        this.f69043g = false;
        this.f69044h = false;
        this.f69048l = false;
        this.f69036A = false;
        this.f69038b = c18016a;
        this.f69039c = abstractC18074c;
        this.f69045i = str;
        this.f69046j = new ArrayList();
        this.f69055s = new C18333o();
        this.f69061y = new C18491c(abstractC18074c, c18016a);
        mo77721a();
        mo77712d();
        mo77732c();
        if (abstractC18074c != null) {
            setFocusable(true);
            setClickable(true);
        }
        if (abstractC18074c != null && abstractC18074c.m77083h()) {
            C18734v c18734v = new C18734v(this, abstractC18074c);
            this.f69053q = c18734v;
            C18923c.m77861a().addDataFetchListener(c18734v);
        }
        C18741w c18741w = new C18741w(this);
        this.f69062z = c18741w;
        C18932l.m77862a().f69954s.add(c18741w);
        if (abstractC18074c != null && !TextUtils.isEmpty(abstractC18074c.f66781m) && abstractC18074c.f66783o == 1) {
            C18748x c18748x = new C18748x(this, abstractC18074c);
            this.f69054r = c18748x;
            C18923c.m77861a().addDataFetchListenerV2(c18748x);
        }
        post(new RunnableC18755y(this, abstractC18074c));
    }

    /* JADX INFO: renamed from: a */
    public void mo77721a() {
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo77726a(C18183t c18183t);

    /* JADX INFO: renamed from: a */
    public abstract void mo77728a(boolean z);

    /* JADX INFO: renamed from: a */
    public boolean mo77730a(String str, IOfferClickHandler iOfferClickHandler) {
        return false;
    }

    /* JADX INFO: renamed from: b */
    public C17639l mo77731b() {
        C17639l c17639l = new C17639l(this.f69038b, "");
        c17639l.f65416e = getWidth();
        c17639l.f65417f = getHeight();
        try {
            int[] iArr = new int[2];
            getLocationOnScreen(iArr);
            c17639l.f65423l = iArr[0];
            c17639l.f65424m = iArr[1];
        } catch (Throwable unused) {
        }
        c17639l.f65425n = 100;
        C18016a c18016a = this.f69038b;
        if (c18016a != null && c18016a.f66589b == 2) {
            c17639l.f65425n = C19178f.m78109a(this);
        }
        c17639l.f65426o = this.f69057u;
        return c17639l;
    }

    /* JADX INFO: renamed from: c */
    public void mo77732c() {
        this.f69051o = new C18706r(this, this, this.f69039c, this.f69038b, getATViewType(), getImproveClickCallback());
    }

    /* JADX INFO: renamed from: d */
    public abstract void mo77712d();

    public void destroy() {
        C19175c c19175c;
        mo77722a(112);
        C19078x c19078x = this.f69041e;
        if (c19078x != null) {
            c19078x.f70311b = true;
            C19131e c19131e = c19078x.f70315f;
            if (c19131e != null) {
                c19131e.f70463a = null;
                c19131e.f70467e.set(false);
                c19131e.f70468f = true;
                c19078x.f70315f = null;
            }
            C19137k c19137k = c19078x.f70317h;
            if (c19137k != null && (c19175c = c19137k.f70482h) != null) {
                c19175c.m78107a();
                c19137k.f70482h = null;
            }
        }
        C19175c c19175c2 = this.f69040d;
        if (c19175c2 != null) {
            c19175c2.m78107a();
        }
        if (this.f69053q != null) {
            C18923c.m77861a().removeDataFetchListener(this.f69053q);
        }
        if (this.f69062z != null) {
            C18932l.m77862a().f69954s.remove(this.f69062z);
        }
        if (this.f69054r != null) {
            C18923c.m77861a().removeDataFetchListenerV2(this.f69054r);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0034  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        C18333o c18333o;
        int action = motionEvent.getAction();
        if (action == 0) {
            C18333o c18333o2 = this.f69055s;
            if (c18333o2 != null) {
                c18333o2.m77349a((int) motionEvent.getRawX(), (int) motionEvent.getRawY(), (int) motionEvent.getX(), (int) motionEvent.getY());
            }
        } else if (action == 1) {
            c18333o = this.f69055s;
            if (c18333o != null) {
                int rawX = (int) motionEvent.getRawX();
                int rawY = (int) motionEvent.getRawY();
                int x = (int) motionEvent.getX();
                int y = (int) motionEvent.getY();
                c18333o.f67943c = rawX;
                c18333o.f67944d = rawY;
                c18333o.f67947g = x;
                c18333o.f67948h = y;
                c18333o.f67950j = System.currentTimeMillis();
            }
        } else {
            if (action == 2) {
                C18333o c18333o3 = this.f69055s;
                if (c18333o3 != null) {
                    int rawX2 = (int) motionEvent.getRawX();
                    int rawY2 = (int) motionEvent.getRawY();
                    int x2 = (int) motionEvent.getX();
                    int y2 = (int) motionEvent.getY();
                    c18333o3.f67956p = rawX2;
                    c18333o3.f67957q = rawY2;
                    c18333o3.f67958r = x2;
                    c18333o3.f67959s = y2;
                }
            } else if (action == 3) {
            }
            c18333o = this.f69055s;
            if (c18333o != null) {
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    /* JADX INFO: renamed from: e */
    public boolean mo77733e() {
        return !(this instanceof WTWebViewSplashATView);
    }

    /* JADX INFO: renamed from: f */
    public void mo77734f() {
    }

    /* JADX INFO: renamed from: g */
    public abstract void mo77735g();

    public int getATViewType() {
        return 0;
    }

    public C17628a getAdClickRecord() {
        C18333o c18333o = this.f69055s;
        if (c18333o != null) {
            return c18333o.m77347a(0, 13);
        }
        return null;
    }

    public boolean getHasPerformClick() {
        return this.f69044h;
    }

    public InterfaceC17953e getImproveClickCallback() {
        return new C18762z(this);
    }

    public View getOmsdkMeasureView() {
        return this;
    }

    public RelativeLayout.LayoutParams getSpecialNoteViewLayoutParams() {
        return null;
    }

    /* JADX INFO: renamed from: h */
    public void mo77736h() {
    }

    /* JADX INFO: renamed from: i */
    public void mo77737i() {
    }

    public boolean isShowingEndCardAfterVideoPlay() {
        return this.f69048l;
    }

    /* JADX INFO: renamed from: j */
    public final synchronized void m77738j() {
        if (this.f69042f) {
            return;
        }
        this.f69042f = true;
        AbstractC18074c abstractC18074c = this.f69039c;
        if ((abstractC18074c instanceof AbstractC18079h) && ((AbstractC18079h) abstractC18074c).m77164k()) {
            AbstractC19029h.m77940b(3, this.f69038b, this.f69039c);
            mo77734f();
            this.f69043g = true;
            return;
        }
        m77739k();
        mo77722a(114);
        AbstractC19070p.m77974a(8, this.f69039c, mo77731b());
        mo77735g();
    }

    /* JADX INFO: renamed from: k */
    public final void m77739k() {
        AbstractC18074c abstractC18074c = this.f69039c;
        if (abstractC18074c instanceof C18190a) {
            C18395d c18395dM77391a = C18395d.m77391a(getContext());
            C18190a c18190a = (C18190a) this.f69039c;
            c18395dM77391a.getClass();
            long jCurrentTimeMillis = System.currentTimeMillis();
            String str = c18395dM77391a.f68087b.format(new Date(jCurrentTimeMillis));
            C17630c c17630cM77392a = c18395dM77391a.m77392a(c18190a);
            if (c17630cM77392a.f65388f.equals(str)) {
                c17630cM77392a.f65386d++;
            } else {
                c17630cM77392a.f65386d = 1;
                c17630cM77392a.f65388f = str;
            }
            c17630cM77392a.f65387e = jCurrentTimeMillis;
            C19202e.m78157a().m78165c(new RunnableC18394c(c18395dM77391a, c17630cM77392a));
        } else if (abstractC18074c instanceof AbstractC18079h) {
            if (C18144c.f67428c == null) {
                synchronized (C18144c.class) {
                    try {
                        if (C18144c.f67428c == null) {
                            C18144c.f67428c = new C18144c();
                        }
                    } finally {
                    }
                }
            }
            C18144c c18144c = C18144c.f67428c;
            Context context = getContext();
            C18016a c18016a = this.f69038b;
            String strM77238a = AbstractC18152a.m77238a(c18016a.f66588a, c18016a.f66592e);
            AbstractC18074c abstractC18074c2 = this.f69039c;
            AbstractC18075d abstractC18075d = this.f69038b.f66605r;
            c18144c.getClass();
            if (abstractC18074c2.mo76847e() == 3 && (abstractC18075d instanceof C18080i)) {
                C18080i c18080i = (C18080i) abstractC18075d;
                if (c18080i.f67017Z1 > 0) {
                    C19202e.m78157a().m78165c(new RunnableC18143b(c18144c, c18080i, strM77238a, context, abstractC18074c2));
                }
            }
        }
        AbstractC18074c abstractC18074c3 = this.f69039c;
        if ((abstractC18074c3 instanceof AbstractC18079h) && this.f69038b.f66597j == 67) {
            if (((AbstractC18079h) abstractC18074c3).m77163a(true, true)) {
                C17613c.m76582a(getContext()).m76578a(this.f69039c.f66765a, 0, 1);
            }
            if (((AbstractC18079h) this.f69039c).m77163a(false, true)) {
                C17612b.m76581a(getContext()).m76578a(this.f69039c.f66767b, 0, 1);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        C18016a c18016a;
        super.onAttachedToWindow();
        if (this.f69056t == null && (c18016a = this.f69038b) != null && c18016a.f66605r.f66834N == 1) {
            this.f69056t = new MCView(getContext());
            addView(this.f69056t, getChildCount(), new RelativeLayout.LayoutParams(-1, -1));
        }
        if (this.f69057u == 0) {
            this.f69057u = System.currentTimeMillis();
            if (!this.f69061y.m77478a()) {
                mo77722a(201);
            }
        }
        mo77722a(SecExceptionCode.SEC_ERROR_INIT_NULL_APPLICTION_CONTEXT);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        mo77722a(SecExceptionCode.SEC_ERROR_INIT_RESERVE_DEPENDENCY_NOT_MEET);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        m77729a(motionEvent);
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (m77729a(motionEvent)) {
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // com.smartdigimkt.p1310d2.InterfaceC17669g0
    public void setCallback(InterfaceC17672h0 interfaceC17672h0) {
        synchronized (this) {
            this.f69052p = interfaceC17672h0;
        }
    }

    public void setHasPerformClick(boolean z) {
        this.f69044h = z;
    }

    public void setShowingEndCardAfterVideoPlay(boolean z) {
        this.f69048l = z;
    }

    public void setTrackClickAreaView(View view) {
        this.f69047k = view;
    }

    /* JADX INFO: renamed from: a */
    public void mo77723a(int i, int i2) {
        this.f69044h = true;
        m77738j();
        if (this.f69041e == null) {
            this.f69041e = new C19078x(getContext(), this.f69038b, this.f69039c, this);
        }
        C19131e c19131e = this.f69041e.f70315f;
        if (c19131e == null || !c19131e.f70467e.get()) {
            if (this.f69039c.m77083h() && i == 1 && ((i2 == 1 || i2 == 6) && this.f69039c.f66746H == 4 && this.f69038b.f66605r.f66826K0)) {
                C18923c.m77861a().pause(this.f69039c);
                return;
            }
            if (i != 5 && i != 6 && i != 7) {
                int iM77346b = C18333o.m77346b(i, i2);
                if (iM77346b == 0 || iM77346b == 1) {
                    this.f69060x = true;
                } else if (iM77346b == 2) {
                    this.f69059w = true;
                }
            }
            if (this.f69048l) {
                if (i2 == 1) {
                    i2 = 6;
                } else if (i2 == 2 || i2 == 3) {
                    i2 = 7;
                } else if (i2 == 4) {
                    i2 = 8;
                } else if (i2 == 5) {
                    i2 = 9;
                }
            }
            C18183t c18183t = new C18183t();
            c18183t.f67577a = i;
            c18183t.f67578b = i2;
            if ((i == 4 || i == 19) && this.f69056t != null) {
                WeakReference weakReference = C19233c.m78233a().f70906c;
                Activity activity = weakReference != null ? (Activity) weakReference.get() : null;
                if (activity != null) {
                    this.f69056t.runMC(activity, new RunnableC18713s(this, c18183t, i, i2));
                    return;
                }
            }
            m77727a(c18183t, i, i2);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m77727a(C18183t c18183t, int i, int i2) {
        long j;
        C19078x c19078x = this.f69041e;
        C18720t c18720t = new C18720t(this, c18183t);
        C19131e c19131e = c19078x.f70315f;
        if (c19131e != null) {
            c19131e.f70463a = c18720t;
        }
        C17639l c17639lMo77731b = mo77731b();
        C18333o c18333o = this.f69055s;
        if (c18333o != null) {
            if (i == 18) {
                c18333o.f67943c = c18333o.f67956p;
                c18333o.f67944d = c18333o.f67957q;
                c18333o.f67947g = c18333o.f67958r;
                c18333o.f67948h = c18333o.f67959s;
                c18333o.f67950j = System.currentTimeMillis();
            }
            if (i == 19) {
                C18333o c18333o2 = this.f69055s;
                c18333o2.getClass();
                C17466a c17466aM76471a = C17466a.m76471a();
                synchronized (c17466aM76471a) {
                    j = c17466aM76471a.f64998d;
                }
                if (j >= 0) {
                    c18333o2.f67951k = c17466aM76471a.m76473b();
                    c18333o2.f67952l = c17466aM76471a.m76474c();
                    c18333o2.f67953m = c17466aM76471a.m76475d();
                    c18333o2.f67954n = j;
                    c18333o2.f67955o = c17466aM76471a.m76476e();
                    c17466aM76471a.m76477f();
                } else {
                    c18333o2.f67954n = -1L;
                    c18333o2.f67955o = -1L;
                }
            }
            if (i != 1) {
                View view = this.f69047k;
                if (view != null) {
                    c17639lMo77731b.f65418g = this.f69055s.m77348a(i, i2, view);
                } else {
                    c17639lMo77731b.f65418g = this.f69055s.m77348a(i, i2, this);
                }
            } else {
                c17639lMo77731b.f65418g = this.f69055s.m77347a(0, i2);
            }
        }
        this.f69041e.m77981a(c17639lMo77731b);
        if (this.f69051o != null) {
            HashMap map = new HashMap();
            map.put("click_type", Integer.valueOf(i));
            map.put("click_area", Integer.valueOf(i2));
            this.f69051o.m76932a(map);
        }
        mo77722a(113);
    }

    /* JADX INFO: renamed from: a */
    public final void m77724a(int i, Runnable runnable) {
        AbstractC18075d abstractC18075d;
        AbstractC18074c abstractC18074c = this.f69039c;
        int iM77098a = (abstractC18074c == null || (abstractC18075d = abstractC18074c.f66791w) == null) ? 1 : abstractC18075d.m77098a();
        if (i > 0) {
            getContext();
            this.f69040d = new C19175c(iM77098a, i);
        } else {
            getContext();
            this.f69040d = new C19175c(iM77098a);
        }
        this.f69040d.m78108a(this, new C18727u(runnable));
    }

    /* JADX INFO: renamed from: a */
    public final float m77720a(InterfaceC18584b3 interfaceC18584b3, boolean z) {
        return AbstractC18332n.m77343a(interfaceC18584b3, z, this.f69038b, true);
    }

    /* JADX INFO: renamed from: a */
    public void mo77722a(int i) {
        if (i == 114) {
            this.f69058v = System.currentTimeMillis();
        }
        C18491c c18491c = this.f69061y;
        if (c18491c != null) {
            c18491c.m77477a(getOmsdkMeasureView(), i);
        }
        C18706r c18706r = this.f69051o;
        if (c18706r != null) {
            c18706r.m76931a(i);
        }
    }

    /* JADX INFO: renamed from: a */
    public final boolean m77729a(MotionEvent motionEvent) {
        synchronized (this) {
            try {
                try {
                    InterfaceC17672h0 interfaceC17672h0 = this.f69052p;
                    if (interfaceC17672h0 != null) {
                        if (interfaceC17672h0.mo76615a(motionEvent)) {
                            return true;
                        }
                    }
                } catch (Throwable unused) {
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m77725a(View view) {
        if (this.f69061y == null || view == null || !(view instanceof ViewGroup)) {
            return;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        for (int i = 0; i < viewGroup.getChildCount(); i++) {
            View childAt = viewGroup.getChildAt(i);
            C18491c c18491c = this.f69061y;
            if (childAt != null) {
                if (c18491c.f68336g == null) {
                    c18491c.f68336g = new ArrayList();
                }
                c18491c.f68336g.add(new WeakReference(childAt));
            } else {
                c18491c.getClass();
            }
        }
    }

    public BaseATView(Context context, C18016a c18016a, AbstractC18074c abstractC18074c) {
        this(context, c18016a, abstractC18074c, "");
    }

    public BaseATView(Context context) {
        super(context);
        this.f69037a = "BaseATView";
        this.f69042f = false;
        this.f69043g = false;
        this.f69044h = false;
        this.f69048l = false;
        this.f69036A = false;
    }
}
