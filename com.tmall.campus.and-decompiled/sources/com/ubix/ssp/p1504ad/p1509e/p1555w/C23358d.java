package com.ubix.ssp.p1504ad.p1509e.p1555w;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import com.ubix.ssp.p1504ad.p1509e.p1531v.p1549x.C23334b;
import com.ubix.ssp.p1504ad.p1509e.p1555w.p1560i.C23394a;
import com.ubix.ssp.p1504ad.p1509e.p1555w.p1560i.InterfaceC23395b;
import com.ubix.ssp.p1504ad.p1565g.p1566h.InterfaceC23420j;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: com.ubix.ssp.ad.e.w.d */
/* JADX INFO: loaded from: classes7.dex */
public class C23358d extends AbstractViewOnClickListenerC23359e implements InterfaceC23395b {

    /* JADX INFO: renamed from: H */
    private HashMap<String, String> f73138H;

    /* JADX INFO: renamed from: I */
    private AtomicInteger f73139I;

    /* JADX INFO: renamed from: J */
    private int f73140J;

    /* JADX INFO: renamed from: K */
    private boolean f73141K;

    public C23358d(Context context, boolean z, int i) {
        super(context, i);
        this.f73138H = new HashMap<>();
        this.f73139I = new AtomicInteger();
        this.f73140J = 0;
        this.f73141K = z;
        super.setAutoPlay(z);
    }

    /* JADX INFO: renamed from: a */
    public void m80343a(int i) {
        this.f73140J = i;
    }

    /* JADX INFO: renamed from: a */
    public void m80344a(MotionEvent motionEvent) {
        HashMap<String, String> map;
        String str;
        String str2;
        try {
            if (motionEvent.getAction() == 0) {
                this.f73138H.put("__DOWN_X__", motionEvent.getX() + "");
                this.f73138H.put("__DOWN_Y__", motionEvent.getY() + "");
                this.f73138H.put("__RAW_DOWN_X__", motionEvent.getRawX() + "");
                map = this.f73138H;
                str = motionEvent.getRawY() + "";
                str2 = "__RAW_DOWN_Y__";
            } else {
                if (motionEvent.getAction() != 1) {
                    return;
                }
                this.f73138H.put("__UP_X__", motionEvent.getX() + "");
                this.f73138H.put("__UP_Y__", motionEvent.getY() + "");
                this.f73138H.put("__WIDTH__", getWidth() + "");
                this.f73138H.put("__HEIGHT__", getHeight() + "");
                this.f73138H.put("__RAW_UP_X__", motionEvent.getRawX() + "");
                this.f73138H.put("__RAW_UP_Y__", motionEvent.getRawY() + "");
                map = this.f73138H;
                str = motionEvent.getX() + "_" + motionEvent.getY();
                str2 = "__CLICK_XY__";
            }
            map.put(str2, str);
        } catch (Exception unused) {
        }
    }

    @Override // com.ubix.ssp.p1504ad.p1509e.p1555w.p1560i.InterfaceC23395b
    /* JADX INFO: renamed from: a */
    public boolean mo80345a() {
        if (getState() != 6) {
            return getState() == 4 ? this.f73141K && mo80348f() && !C23334b.m80252a((View) this, 0.3f, false, (List<Integer>) null) && !C23334b.m80251a(this) : this.f73141K && mo80348f() && !C23334b.m80252a((View) this, 0.75f, false, (List<Integer>) null) && !C23334b.m80251a(this);
        }
        C23394a.m80510b().m80513b(hashCode());
        return false;
    }

    @Override // com.ubix.ssp.p1504ad.p1509e.p1555w.p1560i.InterfaceC23395b
    /* JADX INFO: renamed from: b */
    public void mo80346b() {
        m80364j();
    }

    @Override // com.ubix.ssp.p1504ad.p1509e.p1555w.p1560i.InterfaceC23395b
    /* JADX INFO: renamed from: c */
    public void mo80347c() {
        m80363i();
    }

    @Override // com.ubix.ssp.p1504ad.p1509e.p1555w.AbstractViewOnClickListenerC23359e
    /* JADX INFO: renamed from: f */
    public boolean mo80348f() {
        return getWindowVisibility() == 0 && isShown();
    }

    @Override // com.ubix.ssp.p1504ad.p1509e.p1555w.AbstractViewOnClickListenerC23359e
    /* JADX INFO: renamed from: h */
    public void mo80349h() {
        super.mo80349h();
        setOnClickListener(this);
        setOnTouchListener(this);
    }

    @Override // com.ubix.ssp.p1504ad.p1509e.p1555w.AbstractViewOnClickListenerC23359e
    /* JADX INFO: renamed from: m */
    public void mo80350m() {
        super.mo80350m();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f73150F) {
            return;
        }
        C23394a.m80510b().m80512a(hashCode(), this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        InterfaceC23420j interfaceC23420j = this.f73146B;
        if (interfaceC23420j != null) {
            interfaceC23420j.mo78846a(0, view, this.f73138H);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f73140J = 0;
        C23394a.m80510b().m80513b(hashCode());
        mo80347c();
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        m80344a(motionEvent);
        return false;
    }

    @Override // android.view.View
    public void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
        if (i == 8) {
            m80363i();
        }
    }

    @Override // com.ubix.ssp.p1504ad.p1509e.p1555w.AbstractViewOnClickListenerC23359e
    public void setAutoPlay(boolean z) {
        super.setAutoPlay(z);
        this.f73141K = z;
    }

    @Override // com.ubix.ssp.p1504ad.p1509e.p1555w.AbstractViewOnClickListenerC23359e
    public void setMute(boolean z) {
        super.setMute(z);
    }
}
