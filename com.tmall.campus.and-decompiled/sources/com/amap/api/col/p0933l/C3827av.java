package com.amap.api.col.p0933l;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.RemoteException;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.amap.api.maps.AMap;
import com.amap.api.maps.InfoWindowParams;
import com.amap.api.maps.model.BaseOverlay;
import com.amap.api.maps.model.BasePointOverlay;
import com.amap.api.maps.model.Marker;
import com.amap.api.maps.model.MarkerOptions;
import com.autonavi.base.amap.api.mapcore.BaseOverlayImp;
import com.autonavi.base.amap.api.mapcore.infowindow.IInfoWindowAction;

/* JADX INFO: renamed from: com.amap.api.col.3l.av */
/* JADX INFO: compiled from: InfoWindowDelegate.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C3827av {

    /* JADX INFO: renamed from: c */
    public Context f5929c;

    /* JADX INFO: renamed from: e */
    public View f5931e;

    /* JADX INFO: renamed from: f */
    public TextView f5932f;

    /* JADX INFO: renamed from: g */
    public TextView f5933g;

    /* JADX INFO: renamed from: i */
    public IInfoWindowAction f5935i;

    /* JADX INFO: renamed from: j */
    public IInfoWindowAction f5936j;

    /* JADX INFO: renamed from: k */
    public BaseOverlay f5937k;

    /* JADX INFO: renamed from: a */
    public AMap.InfoWindowAdapter f5927a = null;

    /* JADX INFO: renamed from: b */
    public AMap.CommonInfoWindowAdapter f5928b = null;

    /* JADX INFO: renamed from: d */
    public boolean f5930d = true;

    /* JADX INFO: renamed from: h */
    public Drawable f5934h = null;

    /* JADX INFO: renamed from: l */
    public AMap.InfoWindowAdapter f5938l = new AMap.InfoWindowAdapter() { // from class: com.amap.api.col.3l.av.1
        @Override // com.amap.api.maps.AMap.InfoWindowAdapter
        public final View getInfoContents(Marker marker) {
            return null;
        }

        @Override // com.amap.api.maps.AMap.InfoWindowAdapter
        public final View getInfoWindow(Marker marker) {
            try {
                if (C3827av.this.f5934h == null) {
                    C3827av c3827av = C3827av.this;
                    c3827av.f5934h = C3897dm.m3856a(c3827av.f5929c, "infowindow_bg.9.png");
                }
                if (C3827av.this.f5931e == null) {
                    C3827av.this.f5931e = new LinearLayout(C3827av.this.f5929c);
                    C3827av.this.f5931e.setBackground(C3827av.this.f5934h);
                    C3827av.this.f5932f = new TextView(C3827av.this.f5929c);
                    C3827av.this.f5932f.setText(marker.getTitle());
                    C3827av.this.f5932f.setTextColor(-16777216);
                    C3827av.this.f5933g = new TextView(C3827av.this.f5929c);
                    C3827av.this.f5933g.setTextColor(-16777216);
                    C3827av.this.f5933g.setText(marker.getSnippet());
                    ((LinearLayout) C3827av.this.f5931e).setOrientation(1);
                    ((LinearLayout) C3827av.this.f5931e).addView(C3827av.this.f5932f);
                    ((LinearLayout) C3827av.this.f5931e).addView(C3827av.this.f5933g);
                }
            } catch (Throwable th) {
                C3987gv.m4789b(th, "InfoWindowDelegate", "showInfoWindow decodeDrawableFromAsset");
                th.printStackTrace();
            }
            return C3827av.this.f5931e;
        }
    };

    /* JADX INFO: renamed from: m */
    public AMap.CommonInfoWindowAdapter f5939m = new AMap.CommonInfoWindowAdapter() { // from class: com.amap.api.col.3l.av.2

        /* JADX INFO: renamed from: b */
        public InfoWindowParams f5942b = null;

        @Override // com.amap.api.maps.AMap.CommonInfoWindowAdapter
        public final InfoWindowParams getInfoWindowParams(BasePointOverlay basePointOverlay) {
            try {
                if (this.f5942b == null) {
                    this.f5942b = new InfoWindowParams();
                    if (C3827av.this.f5934h == null) {
                        C3827av c3827av = C3827av.this;
                        c3827av.f5934h = C3897dm.m3856a(c3827av.f5929c, "infowindow_bg.9.png");
                    }
                    C3827av.this.f5931e = new LinearLayout(C3827av.this.f5929c);
                    C3827av.this.f5931e.setBackground(C3827av.this.f5934h);
                    C3827av.this.f5932f = new TextView(C3827av.this.f5929c);
                    C3827av.this.f5932f.setText("标题");
                    C3827av.this.f5932f.setTextColor(-16777216);
                    C3827av.this.f5933g = new TextView(C3827av.this.f5929c);
                    C3827av.this.f5933g.setTextColor(-16777216);
                    C3827av.this.f5933g.setText("内容");
                    ((LinearLayout) C3827av.this.f5931e).setOrientation(1);
                    ((LinearLayout) C3827av.this.f5931e).addView(C3827av.this.f5932f);
                    ((LinearLayout) C3827av.this.f5931e).addView(C3827av.this.f5933g);
                    this.f5942b.setInfoWindowType(2);
                    this.f5942b.setInfoWindow(C3827av.this.f5931e);
                }
                return this.f5942b;
            } catch (Throwable th) {
                C3987gv.m4789b(th, "InfoWindowDelegate", "showInfoWindow decodeDrawableFromAsset");
                th.printStackTrace();
                return null;
            }
        }
    };

    public C3827av(Context context) {
        this.f5929c = context;
    }

    /* JADX INFO: renamed from: a */
    public final void m3348a(IInfoWindowAction iInfoWindowAction) {
        synchronized (this) {
            try {
                this.f5935i = iInfoWindowAction;
                if (iInfoWindowAction != null) {
                    iInfoWindowAction.setInfoWindowAdapterManager(this);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m3353b(IInfoWindowAction iInfoWindowAction) {
        synchronized (this) {
            try {
                this.f5936j = iInfoWindowAction;
                if (iInfoWindowAction != null) {
                    iInfoWindowAction.setInfoWindowAdapterManager(this);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final synchronized boolean m3350a() {
        return this.f5930d;
    }

    /* JADX INFO: renamed from: a */
    public final void m3349a(String str, String str2) {
        TextView textView = this.f5932f;
        if (textView != null) {
            textView.requestLayout();
            this.f5932f.setText(str);
        }
        TextView textView2 = this.f5933g;
        if (textView2 != null) {
            textView2.requestLayout();
            this.f5933g.setText(str2);
        }
        View view = this.f5931e;
        if (view != null) {
            view.requestLayout();
        }
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m3345a(AMap.InfoWindowAdapter infoWindowAdapter) {
        try {
            this.f5927a = infoWindowAdapter;
            this.f5928b = null;
            if (m3339b(infoWindowAdapter)) {
                this.f5927a = this.f5938l;
                this.f5930d = true;
            } else {
                this.f5930d = false;
            }
            IInfoWindowAction iInfoWindowAction = this.f5936j;
            if (iInfoWindowAction != null) {
                iInfoWindowAction.hideInfoWindow();
            }
            IInfoWindowAction iInfoWindowAction2 = this.f5935i;
            if (iInfoWindowAction2 != null) {
                iInfoWindowAction2.hideInfoWindow();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: b */
    public static boolean m3339b(AMap.InfoWindowAdapter infoWindowAdapter) {
        if (infoWindowAdapter == null) {
            return true;
        }
        Marker marker = new Marker(null, new MarkerOptions(), "check");
        return infoWindowAdapter.getInfoWindow(marker) == null && infoWindowAdapter.getInfoContents(marker) == null;
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m3344a(AMap.CommonInfoWindowAdapter commonInfoWindowAdapter) {
        try {
            this.f5928b = commonInfoWindowAdapter;
            this.f5927a = null;
            if (commonInfoWindowAdapter == null) {
                this.f5928b = this.f5939m;
                this.f5930d = true;
            } else {
                this.f5930d = false;
            }
            IInfoWindowAction iInfoWindowAction = this.f5936j;
            if (iInfoWindowAction != null) {
                iInfoWindowAction.hideInfoWindow();
            }
            IInfoWindowAction iInfoWindowAction2 = this.f5935i;
            if (iInfoWindowAction2 != null) {
                iInfoWindowAction2.hideInfoWindow();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m3336a(View view, BasePointOverlay basePointOverlay) {
        if (view == null || basePointOverlay == null || basePointOverlay.getPosition() == null || !C3896dl.m3848c()) {
            return;
        }
        String strM3973b = C3908dx.m3973b(view);
        if (TextUtils.isEmpty(strM3973b)) {
            return;
        }
        C3896dl.m3845a().m3850a(basePointOverlay.getPosition(), strM3973b, "");
    }

    /* JADX INFO: renamed from: a */
    public final View m3342a(BasePointOverlay basePointOverlay) {
        InfoWindowParams infoWindowParams;
        AMap.InfoWindowAdapter infoWindowAdapter = this.f5927a;
        if (infoWindowAdapter != null) {
            View infoWindow = infoWindowAdapter.getInfoWindow((Marker) basePointOverlay);
            m3336a(infoWindow, basePointOverlay);
            return infoWindow;
        }
        AMap.CommonInfoWindowAdapter commonInfoWindowAdapter = this.f5928b;
        if (commonInfoWindowAdapter != null && (infoWindowParams = commonInfoWindowAdapter.getInfoWindowParams(basePointOverlay)) != null) {
            View infoWindow2 = infoWindowParams.getInfoWindow();
            m3336a(infoWindow2, basePointOverlay);
            return infoWindow2;
        }
        InfoWindowParams infoWindowParams2 = this.f5939m.getInfoWindowParams(basePointOverlay);
        if (infoWindowParams2 != null) {
            return infoWindowParams2.getInfoWindow();
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public final View m3351b(BasePointOverlay basePointOverlay) {
        InfoWindowParams infoWindowParams;
        AMap.InfoWindowAdapter infoWindowAdapter = this.f5927a;
        if (infoWindowAdapter != null) {
            View infoContents = infoWindowAdapter.getInfoContents((Marker) basePointOverlay);
            m3336a(infoContents, basePointOverlay);
            return infoContents;
        }
        AMap.CommonInfoWindowAdapter commonInfoWindowAdapter = this.f5928b;
        if (commonInfoWindowAdapter != null && (infoWindowParams = commonInfoWindowAdapter.getInfoWindowParams(basePointOverlay)) != null) {
            View infoContents2 = infoWindowParams.getInfoContents();
            m3336a(infoContents2, basePointOverlay);
            return infoContents2;
        }
        InfoWindowParams infoWindowParams2 = this.f5939m.getInfoWindowParams(basePointOverlay);
        if (infoWindowParams2 != null) {
            return infoWindowParams2.getInfoContents();
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public final long m3354c(BasePointOverlay basePointOverlay) {
        InfoWindowParams infoWindowParams;
        AMap.InfoWindowAdapter infoWindowAdapter = this.f5927a;
        if (infoWindowAdapter != null && (infoWindowAdapter instanceof AMap.ImageInfoWindowAdapter)) {
            return ((AMap.ImageInfoWindowAdapter) infoWindowAdapter).getInfoWindowUpdateTime();
        }
        AMap.CommonInfoWindowAdapter commonInfoWindowAdapter = this.f5928b;
        if (commonInfoWindowAdapter == null || (infoWindowParams = commonInfoWindowAdapter.getInfoWindowParams(basePointOverlay)) == null) {
            return 0L;
        }
        return infoWindowParams.getInfoWindowUpdateTime();
    }

    /* JADX INFO: renamed from: b */
    public final void m3352b() {
        IInfoWindowAction iInfoWindowActionM3356d = m3356d();
        if (iInfoWindowActionM3356d != null) {
            iInfoWindowActionM3356d.redrawInfoWindow();
        }
    }

    /* JADX INFO: renamed from: d */
    public final synchronized IInfoWindowAction m3356d() {
        AMap.InfoWindowAdapter infoWindowAdapter = this.f5927a;
        if (infoWindowAdapter != null) {
            if (infoWindowAdapter instanceof AMap.ImageInfoWindowAdapter) {
                return this.f5936j;
            }
            if (infoWindowAdapter instanceof AMap.MultiPositionInfoWindowAdapter) {
                return this.f5936j;
            }
        }
        AMap.CommonInfoWindowAdapter commonInfoWindowAdapter = this.f5928b;
        if (commonInfoWindowAdapter != null && commonInfoWindowAdapter.getInfoWindowParams(null).getInfoWindowType() == 1) {
            return this.f5936j;
        }
        return this.f5935i;
    }

    /* JADX INFO: renamed from: a */
    public final BaseOverlay m3343a(MotionEvent motionEvent) {
        IInfoWindowAction iInfoWindowActionM3356d = m3356d();
        if (iInfoWindowActionM3356d == null || !iInfoWindowActionM3356d.onInfoWindowTap(motionEvent)) {
            return null;
        }
        return this.f5937k;
    }

    /* JADX INFO: renamed from: c */
    public final void m3355c() {
        IInfoWindowAction iInfoWindowActionM3356d = m3356d();
        if (iInfoWindowActionM3356d != null) {
            iInfoWindowActionM3356d.hideInfoWindow();
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m3347a(BaseOverlayImp baseOverlayImp) throws RemoteException {
        IInfoWindowAction iInfoWindowActionM3356d = m3356d();
        if (iInfoWindowActionM3356d != null) {
            iInfoWindowActionM3356d.showInfoWindow(baseOverlayImp);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m3346a(BaseOverlay baseOverlay) throws RemoteException {
        IInfoWindowAction iInfoWindowActionM3356d = m3356d();
        if (iInfoWindowActionM3356d == null || !(baseOverlay instanceof BasePointOverlay)) {
            return;
        }
        iInfoWindowActionM3356d.showInfoWindow((BasePointOverlay) baseOverlay);
        this.f5937k = baseOverlay;
    }
}
