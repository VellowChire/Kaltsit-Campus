package com.ubix.ssp.p1504ad.p1509e.p1531v;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.ubix.ssp.p1504ad.p1509e.C23176h;
import com.ubix.ssp.p1504ad.p1509e.p1531v.C23327r;
import com.ubix.ssp.p1504ad.p1509e.p1531v.p1549x.C23334b;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.ubix.ssp.ad.e.v.n */
/* JADX INFO: loaded from: classes7.dex */
public class C23323n extends RelativeLayout {

    /* JADX INFO: renamed from: a */
    C23176h f72912a;

    /* JADX INFO: renamed from: b */
    int f72913b;

    /* JADX INFO: renamed from: c */
    int f72914c;

    /* JADX INFO: renamed from: d */
    private e f72915d;

    /* JADX INFO: renamed from: e */
    private boolean f72916e;

    /* JADX INFO: renamed from: f */
    private C23327r f72917f;

    /* JADX INFO: renamed from: g */
    private AtomicBoolean f72918g;

    /* JADX INFO: renamed from: com.ubix.ssp.ad.e.v.n$a */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C23323n.this.setShakeSensor(null);
        }
    }

    /* JADX INFO: renamed from: com.ubix.ssp.ad.e.v.n$b */
    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C23323n.this.m80142b();
        }
    }

    /* JADX INFO: renamed from: com.ubix.ssp.ad.e.v.n$c */
    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                C23323n c23323n = C23323n.this;
                c23323n.setShakeSensor((ImageView) c23323n.findViewById(910101));
            } catch (Exception unused) {
            }
        }
    }

    /* JADX INFO: renamed from: com.ubix.ssp.ad.e.v.n$d */
    public class d implements C23327r.d {
        public d() {
        }

        @Override // com.ubix.ssp.p1504ad.p1509e.p1531v.C23327r.d
        /* JADX INFO: renamed from: a */
        public void mo80143a(float f, float f2) {
            try {
                if (!C23323n.this.isShown() || C23334b.m80252a(C23323n.this.findViewById(910100), 0.75f, false, (List<Integer>) null) || C23334b.m80251a(C23323n.this)) {
                    return;
                }
                C23323n.this.m80142b();
                if (C23323n.this.f72915d != null) {
                    C23323n.this.f72915d.mo80145a(f, f2);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        @Override // com.ubix.ssp.p1504ad.p1509e.p1531v.C23327r.d
        /* JADX INFO: renamed from: a */
        public void mo80144a(Bundle bundle) {
            if (!C23323n.this.isShown() || C23334b.m80252a(C23323n.this.findViewById(910100), 0.75f, false, (List<Integer>) null) || C23334b.m80251a(C23323n.this) || C23323n.this.f72915d == null) {
                return;
            }
            C23323n.this.f72915d.mo80146a(bundle);
        }
    }

    /* JADX INFO: renamed from: com.ubix.ssp.ad.e.v.n$e */
    public interface e {
        /* JADX INFO: renamed from: a */
        void mo80145a(float f, float f2);

        /* JADX INFO: renamed from: a */
        void mo80146a(Bundle bundle);

        /* JADX INFO: renamed from: a */
        boolean mo80147a();
    }

    public C23323n(Context context, String str, String str2) {
        super(context);
        this.f72912a = null;
        this.f72913b = 80;
        this.f72914c = 150;
        this.f72916e = false;
        this.f72918g = new AtomicBoolean(false);
        setId(910100);
        if (str == null && str2 == null) {
            this.f72912a = new C23176h(getContext(), 0, true, true);
        } else {
            this.f72912a = new C23176h(getContext(), 0, true, true, true, str, str2);
        }
        this.f72912a.setId(910104);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(13);
        addView(this.f72912a, layoutParams);
        setBackgroundColor(0);
        this.f72913b = (int) (this.f72913b * C23326q.m80161a().m80168a(context));
        this.f72914c = (int) (this.f72914c * C23326q.m80161a().m80168a(context));
    }

    /* JADX INFO: renamed from: a */
    public void m80140a() {
        setVisibility(8);
    }

    /* JADX INFO: renamed from: a */
    public void m80141a(int i, double d2, int[] iArr, int i2, int i3, double d3) {
        try {
            this.f72917f = i == 1 ? new C23327r(getContext(), d2, iArr, i3, d3) : new C23327r(getContext(), d2, iArr[0], d3);
            postDelayed(new c(), 0L);
            this.f72917f.m80192a((ImageView) findViewById(910101));
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: b */
    public void m80142b() {
        try {
            e eVar = this.f72915d;
            if (eVar != null && eVar.mo80147a() && this.f72917f != null) {
                setVisibility(8);
            }
            C23327r c23327r = this.f72917f;
            if (c23327r != null) {
                c23327r.m80194f();
            }
            AtomicBoolean atomicBoolean = this.f72918g;
            if (atomicBoolean != null) {
                atomicBoolean.set(false);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        post(new a());
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        post(new b());
    }

    @Override // android.widget.RelativeLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        View viewFindViewById = findViewById(910104);
        if (viewFindViewById != null) {
            int i5 = i3 - i;
            int measuredWidth = (i5 - viewFindViewById.getMeasuredWidth()) / 2;
            int measuredWidth2 = (i5 + viewFindViewById.getMeasuredWidth()) / 2;
            int i6 = i4 - i2;
            int i7 = this.f72913b;
            viewFindViewById.layout(measuredWidth, (i6 - i7) / 2, measuredWidth2, (i6 + i7) / 2);
        }
    }

    @Override // android.widget.RelativeLayout, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int height = (((ViewGroup) getParent()).getHeight() - ((ViewGroup) getParent()).getPaddingTop()) - ((ViewGroup) getParent()).getPaddingBottom();
        if (height < 0) {
            height = ((ViewGroup) getParent()).getHeight();
        }
        int width = (((ViewGroup) getParent()).getWidth() - ((ViewGroup) getParent()).getPaddingLeft()) - ((ViewGroup) getParent()).getPaddingRight();
        this.f72912a.m79228a(width, this.f72913b);
        setMeasuredDimension(width, height);
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z) {
        e eVar;
        super.onWindowFocusChanged(z);
        if (!z || (eVar = this.f72915d) == null || !eVar.mo80147a() || this.f72917f == null) {
            return;
        }
        setVisibility(8);
        m80142b();
    }

    @Override // android.view.View
    public void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
        if (i == 0) {
            setShakeSensor((ImageView) findViewById(910101));
        } else {
            m80142b();
        }
    }

    public void setCallback(e eVar) {
        this.f72915d = eVar;
    }

    public void setShakeSensor(ImageView imageView) {
        e eVar = this.f72915d;
        if (eVar != null && eVar.mo80147a() && this.f72917f != null) {
            setVisibility(8);
            return;
        }
        synchronized (this) {
            try {
                if (this.f72917f != null && !this.f72918g.get() && !this.f72916e) {
                    setVisibility(0);
                    this.f72918g.set(true);
                    this.f72917f.m80193a(new d());
                }
            } finally {
            }
        }
    }
}
