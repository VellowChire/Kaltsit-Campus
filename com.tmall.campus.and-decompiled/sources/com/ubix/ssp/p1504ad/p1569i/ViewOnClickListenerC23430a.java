package com.ubix.ssp.p1504ad.p1569i;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Base64;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.ubix.ssp.p1504ad.AbstractC23137b;
import com.ubix.ssp.p1504ad.p1508d.C23158b;
import com.ubix.ssp.p1504ad.p1509e.p1531v.C23326q;
import com.ubix.ssp.p1504ad.p1509e.p1531v.C23327r;
import com.ubix.ssp.p1504ad.p1509e.p1531v.p1549x.C23334b;
import com.ubix.ssp.p1504ad.p1565g.p1566h.InterfaceC23412b;
import com.ubix.ssp.p1504ad.p1565g.p1566h.InterfaceC23416f;
import com.ubix.ssp.p1504ad.p1569i.p1570e.AbstractViewOnClickListenerC23434a;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.ubix.ssp.ad.i.a */
/* JADX INFO: loaded from: classes7.dex */
public class ViewOnClickListenerC23430a extends AbstractC23137b implements View.OnClickListener {

    /* JADX INFO: renamed from: l */
    private boolean f73378l;

    /* JADX INFO: renamed from: m */
    private InterfaceC23416f f73379m;

    /* JADX INFO: renamed from: n */
    private AbstractViewOnClickListenerC23434a f73380n;

    /* JADX INFO: renamed from: o */
    private boolean f73381o;

    /* JADX INFO: renamed from: p */
    private AtomicBoolean f73382p;

    /* JADX INFO: renamed from: q */
    public boolean f73383q;

    /* JADX INFO: renamed from: com.ubix.ssp.ad.i.a$a */
    public class a implements C23327r.d {
        public a() {
        }

        @Override // com.ubix.ssp.p1504ad.p1509e.p1531v.C23327r.d
        /* JADX INFO: renamed from: a */
        public void mo80143a(float f, float f2) {
            try {
                if (!ViewOnClickListenerC23430a.this.isShown() || C23334b.m80252a(ViewOnClickListenerC23430a.this.findViewById(2010003), 0.75f, false, (List<Integer>) null) || C23334b.m80251a(ViewOnClickListenerC23430a.this)) {
                    return;
                }
                ViewOnClickListenerC23430a.this.m80646o();
                ((AbstractC23137b) ViewOnClickListenerC23430a.this).f71630a.put("__TRI_VAL__", Base64.encodeToString((f + "").getBytes(), 10));
                ((AbstractC23137b) ViewOnClickListenerC23430a.this).f71630a.put("__CLICK_AREA__", "3");
                ((AbstractC23137b) ViewOnClickListenerC23430a.this).f71630a.put("__CLICK_TRIGGER__", "3");
                if (ViewOnClickListenerC23430a.this.f73379m != null) {
                    ViewOnClickListenerC23430a.this.f73379m.mo78846a(((AbstractC23137b) ViewOnClickListenerC23430a.this).f71631b, ViewOnClickListenerC23430a.this.findViewById(2010003), ((AbstractC23137b) ViewOnClickListenerC23430a.this).f71630a);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        @Override // com.ubix.ssp.p1504ad.p1509e.p1531v.C23327r.d
        /* JADX INFO: renamed from: a */
        public void mo80144a(Bundle bundle) {
            try {
                if (!ViewOnClickListenerC23430a.this.isShown() || C23334b.m80252a(ViewOnClickListenerC23430a.this.findViewById(2010003), 0.75f, false, (List<Integer>) null) || C23334b.m80251a(ViewOnClickListenerC23430a.this)) {
                    return;
                }
                if (bundle.getInt("__SENSOR_INFO_TYPE__") == 1) {
                    ((AbstractC23137b) ViewOnClickListenerC23430a.this).f71630a.put("__X_MAX_ACC__", String.format("%.2f", Float.valueOf(bundle.getFloat("__X_MAX_ACC__"))));
                    ((AbstractC23137b) ViewOnClickListenerC23430a.this).f71630a.put("__Y_MAX_ACC__", String.format("%.2f", Float.valueOf(bundle.getFloat("__Y_MAX_ACC__"))));
                    ((AbstractC23137b) ViewOnClickListenerC23430a.this).f71630a.put("__Z_MAX_ACC__", String.format("%.2f", Float.valueOf(bundle.getFloat("__Z_MAX_ACC__"))));
                    ((AbstractC23137b) ViewOnClickListenerC23430a.this).f71630a.put("__TURN_X__", String.format("%.2f", Float.valueOf(bundle.getFloat("__TURN_X__"))));
                    ((AbstractC23137b) ViewOnClickListenerC23430a.this).f71630a.put("__TURN_Y__", String.format("%.2f", Float.valueOf(bundle.getFloat("__TURN_Y__"))));
                    ((AbstractC23137b) ViewOnClickListenerC23430a.this).f71630a.put("__TURN_Z__", String.format("%.2f", Float.valueOf(bundle.getFloat("__TURN_Z__"))));
                    ((AbstractC23137b) ViewOnClickListenerC23430a.this).f71630a.put("__UBIX_TURN_TARGET__", bundle.getInt("__UBIX_TURN_TARGET__") + "");
                    ((AbstractC23137b) ViewOnClickListenerC23430a.this).f71630a.put("__TURN_TIME__", bundle.getLong("__TURN_TIME__") + "");
                }
                if (ViewOnClickListenerC23430a.this.f73379m != null) {
                    ViewOnClickListenerC23430a.this.f73379m.mo78863a(((AbstractC23137b) ViewOnClickListenerC23430a.this).f71631b, bundle);
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: com.ubix.ssp.ad.i.a$b */
    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (ViewOnClickListenerC23430a.this.f73379m != null) {
                ViewOnClickListenerC23430a.this.f73379m.mo80544d(((AbstractC23137b) ViewOnClickListenerC23430a.this).f71631b);
            }
            ViewOnClickListenerC23430a.this.requestLayout();
            if (ViewOnClickListenerC23430a.this.f73380n != null) {
                ViewOnClickListenerC23430a.this.f73380n.m80751a();
            }
        }
    }

    public ViewOnClickListenerC23430a(Context context) {
        super(context);
        this.f73382p = new AtomicBoolean(false);
        this.f73383q = false;
    }

    @Override // com.ubix.ssp.p1504ad.AbstractC23137b
    /* JADX INFO: renamed from: a */
    public void mo78796a(int i, int i2, double d, int i3, int[] iArr, int i4, String str, String str2, int i5, double d2) {
        String str3;
        String str4;
        ViewGroup viewGroupM80747a = this.f73380n.m80747a(i);
        if (viewGroupM80747a != null && viewGroupM80747a.findViewById(2030001) == null) {
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
            if (i == 2) {
                AbstractViewOnClickListenerC23434a abstractViewOnClickListenerC23434a = this.f73380n;
                if (TextUtils.isEmpty(str + str2)) {
                    str3 = "摇动或点击了解更多";
                } else {
                    str3 = str + str2;
                }
                View viewM80749a = abstractViewOnClickListenerC23434a.m80749a(str3, true);
                viewM80749a.setVisibility(4);
                if (this.f73380n.getTemplateId() == 2003 || this.f73380n.getTemplateId() == 2004 || this.f73380n.getTemplateId() == 2005) {
                    layoutParams.addRule(13);
                } else {
                    layoutParams.addRule(12);
                }
                viewM80749a.setLayoutParams(layoutParams);
                m78806a(viewGroupM80747a, viewM80749a, false, i2, true, true, d, iArr, i4, i5, d2);
                if (m78820h()) {
                    return;
                }
                viewM80749a.setVisibility(0);
                return;
            }
            if (i != 8) {
                if (i != 256) {
                    return;
                }
                if (C23158b.f71806y == 1 && this.f73381o) {
                    this.f73380n.m80762c();
                    return;
                } else {
                    this.f73380n.m80768g();
                    return;
                }
            }
            RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, -2);
            layoutParams.addRule(12);
            layoutParams2.addRule(2, 2030001);
            AbstractViewOnClickListenerC23434a abstractViewOnClickListenerC23434a2 = this.f73380n;
            if (TextUtils.isEmpty(str + str2)) {
                str4 = "滑动或点击了解更多";
            } else {
                str4 = str + str2;
            }
            viewGroupM80747a.addView(abstractViewOnClickListenerC23434a2.m80749a(str4, false), layoutParams);
            viewGroupM80747a.addView(this.f73380n.m80748a(d, i3), layoutParams2);
        }
    }

    @Override // com.ubix.ssp.p1504ad.AbstractC23137b
    /* JADX INFO: renamed from: a */
    public void mo78802a(Context context, Bundle bundle) {
        this.f71631b = bundle.getInt("AD_INDEX", 0);
        this.f73381o = bundle.getBoolean("isSlided", false);
        bundle.putSerializable("CLICK_MAP", this.f71630a);
        AbstractViewOnClickListenerC23434a abstractViewOnClickListenerC23434aM80735a = AbstractViewOnClickListenerC23434a.m80735a(context, bundle);
        this.f73380n = abstractViewOnClickListenerC23434aM80735a;
        if (abstractViewOnClickListenerC23434aM80735a != null) {
            abstractViewOnClickListenerC23434aM80735a.m80759b(context, bundle);
            int i = bundle.getInt("AD_WIDTH");
            if (i <= 0) {
                i = -1;
            }
            int i2 = bundle.getInt("AD_HEIGHT");
            if (i2 <= 0) {
                i2 = -1;
            }
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams((int) (i == -1 ? -1.0f : i * C23326q.m80161a().m80168a(context)), (int) (i2 != -1 ? i2 * C23326q.m80161a().m80168a(context) : -1.0f));
            int iM80160a = C23326q.m80160a(bundle.getFloat("AD_MARGIN_LEFT"));
            int iM80160a2 = C23326q.m80160a(bundle.getFloat("AD_MARGIN_TOP"));
            int iM80160a3 = C23326q.m80160a(bundle.getFloat("AD_MARGIN_RIGHT"));
            int iM80160a4 = C23326q.m80160a(bundle.getFloat("AD_MARGIN_BOTTOM"));
            layoutParams.setMargins(iM80160a, iM80160a2, iM80160a3, iM80160a4);
            if (iM80160a + iM80160a2 + iM80160a3 + iM80160a4 > 0) {
                setOnClickListener(this);
            }
            addView(this.f73380n, layoutParams);
        }
    }

    @Override // com.ubix.ssp.p1504ad.AbstractC23137b
    /* JADX INFO: renamed from: a */
    public void mo78809a(String str, String str2, String str3, String str4, String str5, String str6, long j) {
        super.mo78809a(str, str2, str3, str4, str5, str6, j);
        this.f73380n.m80754a(str, str2, str3, str4, str5, str6, j);
    }

    @Override // com.ubix.ssp.p1504ad.AbstractC23137b
    /* JADX INFO: renamed from: a */
    public boolean mo78813a(Bundle bundle) {
        try {
            this.f73380n.m80765d(bundle);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    /* JADX INFO: renamed from: c */
    public void m80645c(int i, int i2) {
    }

    @Override // com.ubix.ssp.p1504ad.AbstractC23137b
    /* JADX INFO: renamed from: f */
    public void mo78818f() {
        super.mo78818f();
        removeAllViews();
        this.f73380n.mo80757b();
    }

    @Override // com.ubix.ssp.p1504ad.AbstractC23137b
    public InterfaceC23412b getInterface() {
        return null;
    }

    /* JADX INFO: renamed from: o */
    public void m80646o() {
        if (m78820h() && this.f71635f != null && findViewById(2030001) != null) {
            findViewById(2030001).setVisibility(4);
        }
        C23327r c23327r = this.f71635f;
        if (c23327r != null) {
            c23327r.m80194f();
        }
        AtomicBoolean atomicBoolean = this.f73382p;
        if (atomicBoolean != null) {
            atomicBoolean.set(false);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (!this.f73378l) {
            this.f73378l = true;
            post(new b());
            InterfaceC23416f interfaceC23416f = this.f73379m;
            if (interfaceC23416f != null) {
                interfaceC23416f.mo78845a(this.f71631b, this);
            }
        }
        setShakeSensor((ImageView) findViewById(910101));
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        try {
            this.f71630a.put("__CLICK_AREA__", "1");
            this.f71630a.put("__CLICK_TRIGGER__", "1");
            InterfaceC23416f interfaceC23416f = this.f73379m;
            if (interfaceC23416f != null) {
                interfaceC23416f.mo78846a(this.f71631b, findViewById(2010003), this.f71630a);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        m80646o();
    }

    @Override // com.ubix.ssp.p1504ad.AbstractC23137b, android.view.View
    public void onVisibilityChanged(View view, int i) {
        super.onVisibilityChanged(view, i);
        AbstractViewOnClickListenerC23434a abstractViewOnClickListenerC23434a = this.f73380n;
        if (abstractViewOnClickListenerC23434a != null) {
            if (i == 0) {
                abstractViewOnClickListenerC23434a.m80751a();
            } else {
                abstractViewOnClickListenerC23434a.m80773l();
            }
        }
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        if (z) {
            setShakeSensor((ImageView) findViewById(910101));
        } else {
            m80646o();
        }
    }

    @Override // com.ubix.ssp.p1504ad.AbstractC23137b, android.view.View
    public void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
        if (i == 0) {
            setShakeSensor((ImageView) findViewById(910101));
        }
    }

    @Override // com.ubix.ssp.p1504ad.AbstractC23137b
    public void setInnerListener(InterfaceC23412b interfaceC23412b) {
        this.f73379m = (InterfaceC23416f) interfaceC23412b;
        this.f73380n.setInnerListener(interfaceC23412b);
    }

    @Override // com.ubix.ssp.p1504ad.AbstractC23137b
    public void setShakeSensor(ImageView imageView) {
        if (m78820h() && this.f71635f != null) {
            if (findViewById(2030001) != null) {
                findViewById(2030001).setVisibility(4);
                return;
            }
            return;
        }
        super.setShakeSensor(imageView);
        synchronized (this) {
            try {
                if (this.f71635f != null && !this.f73382p.get() && !this.f73383q) {
                    this.f73382p.set(true);
                    this.f71635f.m80193a(new a());
                }
            } finally {
            }
        }
    }
}
