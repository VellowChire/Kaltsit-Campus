package com.ubix.ssp.p1504ad.p1509e.p1555w;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import com.ubix.ssp.p1504ad.p1509e.p1531v.C23329t;
import com.ubix.ssp.p1504ad.p1509e.p1531v.p1549x.C23334b;
import com.ubix.ssp.p1504ad.p1509e.p1555w.p1560i.C23394a;
import com.ubix.ssp.p1504ad.p1509e.p1555w.p1560i.InterfaceC23395b;
import com.ubix.ssp.p1504ad.p1565g.p1566h.InterfaceC23420j;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.ubix.ssp.ad.e.w.g */
/* JADX INFO: loaded from: classes7.dex */
public class C23361g extends AbstractViewOnClickListenerC23359e implements InterfaceC23395b {

    /* JADX INFO: renamed from: H */
    private AtomicBoolean f73180H;

    /* JADX INFO: renamed from: I */
    private AtomicBoolean f73181I;

    /* JADX INFO: renamed from: J */
    private HashMap<String, String> f73182J;

    /* JADX INFO: renamed from: K */
    private boolean f73183K;

    /* JADX INFO: renamed from: L */
    private long f73184L;

    /* JADX INFO: renamed from: M */
    private long f73185M;

    public C23361g(Context context) {
        super(context, 1);
        this.f73180H = new AtomicBoolean(true);
        this.f73181I = new AtomicBoolean(true);
        this.f73182J = new HashMap<>();
        this.f73183K = true;
        this.f73184L = 300L;
        this.f73185M = 0L;
        setAutoPlay(true);
    }

    public C23361g(Context context, int i) {
        super(context, i);
        this.f73180H = new AtomicBoolean(true);
        this.f73181I = new AtomicBoolean(true);
        this.f73182J = new HashMap<>();
        this.f73183K = true;
        this.f73184L = 300L;
        this.f73185M = 0L;
        C23329t.m80222e("user specified type=" + i);
        setAutoPlay(true);
    }

    /* JADX INFO: renamed from: q */
    private void m80387q() {
        if (this.f73148D == null) {
            this.f73148D = new ArrayList<>();
        }
        this.f73148D.add(900102);
        this.f73148D.add(900131);
        this.f73148D.add(900130);
    }

    /* JADX INFO: renamed from: a */
    public void m80388a(MotionEvent motionEvent) {
        HashMap<String, String> map;
        String str;
        String str2;
        try {
            if (motionEvent.getAction() == 0) {
                this.f73182J.put("__DOWN_X__", motionEvent.getX() + "");
                this.f73182J.put("__DOWN_Y__", motionEvent.getY() + "");
                this.f73182J.put("__RAW_DOWN_X__", motionEvent.getRawX() + "");
                map = this.f73182J;
                str = motionEvent.getRawY() + "";
                str2 = "__RAW_DOWN_Y__";
            } else {
                if (motionEvent.getAction() != 1) {
                    return;
                }
                this.f73182J.put("__UP_X__", motionEvent.getX() + "");
                this.f73182J.put("__UP_Y__", motionEvent.getY() + "");
                this.f73182J.put("__WIDTH__", getWidth() + "");
                this.f73182J.put("__HEIGHT__", getHeight() + "");
                this.f73182J.put("__RAW_UP_X__", motionEvent.getRawX() + "");
                this.f73182J.put("__RAW_UP_Y__", motionEvent.getRawY() + "");
                map = this.f73182J;
                str = motionEvent.getX() + "_" + motionEvent.getY();
                str2 = "__CLICK_XY__";
            }
            map.put(str2, str);
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public void m80389a(boolean z) {
        this.f73183K = z;
    }

    @Override // com.ubix.ssp.p1504ad.p1509e.p1555w.p1560i.InterfaceC23395b
    /* JADX INFO: renamed from: a */
    public boolean mo80345a() {
        return hasWindowFocus() && getWindowVisibility() == 0 && !C23334b.m80251a(this);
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
        if (this.f73150F) {
            C23394a.m80510b().m80513b(hashCode());
        }
    }

    @Override // com.ubix.ssp.p1504ad.p1509e.p1555w.AbstractViewOnClickListenerC23359e
    /* JADX INFO: renamed from: h */
    public void mo80349h() {
        super.mo80349h();
        m80387q();
        setOnClickListener(this);
        setOnTouchListener(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        InterfaceC23420j interfaceC23420j = this.f73146B;
        if (interfaceC23420j != null) {
            interfaceC23420j.mo78846a(0, view, this.f73182J);
        }
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        m80388a(motionEvent);
        return false;
    }

    @Override // android.view.View
    public void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
        try {
            if (i == 0) {
                if (this.f73183K) {
                    C23394a.m80510b().m80512a(hashCode(), this);
                }
                if (this.f73180H.get() && isShown()) {
                    this.f73180H.set(false);
                    InterfaceC23420j interfaceC23420j = this.f73146B;
                    if (interfaceC23420j != null) {
                        interfaceC23420j.mo78845a(0, this);
                    }
                }
            } else {
                if (this.f73156h != null && 0 != getCurrentPositionWhenPlaying()) {
                    C23360f.m80386a(getContext(), this.f73156h.m80324a(), getCurrentPositionWhenPlaying());
                }
                m80363i();
                if (this.f73183K) {
                    C23394a.m80510b().m80513b(hashCode());
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        InterfaceC23420j interfaceC23420j2 = this.f73146B;
        if (interfaceC23420j2 != null) {
            interfaceC23420j2.mo78864b(0, i);
        }
    }

    /* JADX INFO: renamed from: p */
    public void m80390p() {
        C23394a.m80510b().m80513b(hashCode());
        try {
            AbstractTextureViewSurfaceTextureListenerC23356b abstractTextureViewSurfaceTextureListenerC23356b = this.f73159k;
            if (abstractTextureViewSurfaceTextureListenerC23356b != null) {
                abstractTextureViewSurfaceTextureListenerC23356b.mo80334e();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
