package com.amap.api.col.p0933l;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import com.autonavi.base.amap.api.mapcore.IAMapDelegate;
import com.autonavi.base.amap.api.mapcore.IUiSettingsDelegate;

/* JADX INFO: renamed from: com.amap.api.col.3l.ag */
/* JADX INFO: compiled from: UiSettingsDelegateImp.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C3812ag implements IUiSettingsDelegate {

    /* JADX INFO: renamed from: b */
    public IAMapDelegate f5827b;

    /* JADX INFO: renamed from: c */
    public boolean f5828c = true;

    /* JADX INFO: renamed from: d */
    public boolean f5829d = true;

    /* JADX INFO: renamed from: e */
    public boolean f5830e = true;

    /* JADX INFO: renamed from: f */
    public boolean f5831f = false;

    /* JADX INFO: renamed from: g */
    public boolean f5832g = true;

    /* JADX INFO: renamed from: h */
    public boolean f5833h = true;

    /* JADX INFO: renamed from: i */
    public boolean f5834i = true;

    /* JADX INFO: renamed from: j */
    public boolean f5835j = false;

    /* JADX INFO: renamed from: k */
    public boolean f5836k = true;

    /* JADX INFO: renamed from: l */
    public int f5837l = 0;

    /* JADX INFO: renamed from: m */
    public int f5838m = 1;

    /* JADX INFO: renamed from: n */
    public boolean f5839n = true;

    /* JADX INFO: renamed from: o */
    public boolean f5840o = false;

    /* JADX INFO: renamed from: p */
    public boolean f5841p = false;

    /* JADX INFO: renamed from: a */
    public final Handler f5826a = new Handler(Looper.getMainLooper()) { // from class: com.amap.api.col.3l.ag.1
        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            if (message == null || C3812ag.this.f5827b == null) {
                return;
            }
            try {
                switch (message.what) {
                    case 0:
                        C3812ag.this.f5827b.showZoomControlsEnabled(C3812ag.this.f5833h);
                        break;
                    case 1:
                        C3812ag.this.f5827b.showScaleEnabled(C3812ag.this.f5835j);
                        break;
                    case 2:
                        C3812ag.this.f5827b.showCompassEnabled(C3812ag.this.f5834i);
                        break;
                    case 3:
                        C3812ag.this.f5827b.showMyLocationButtonEnabled(C3812ag.this.f5831f);
                        break;
                    case 4:
                        C3812ag.this.f5827b.showIndoorSwitchControlsEnabled(C3812ag.this.f5839n);
                        break;
                    case 5:
                        C3812ag.this.f5827b.showLogoEnabled(C3812ag.this.f5836k);
                        break;
                    case 6:
                        C3812ag.this.f5827b.refreshLogo();
                        break;
                }
            } catch (Throwable th) {
                C3987gv.m4789b(th, "UiSettingsDelegateImp", "handleMessage");
            }
        }
    };

    public C3812ag(IAMapDelegate iAMapDelegate) {
        this.f5827b = iAMapDelegate;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IUiSettings
    public final boolean isIndoorSwitchEnabled() throws RemoteException {
        return this.f5839n;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IUiSettings
    public final void setIndoorSwitchEnabled(boolean z) throws RemoteException {
        this.f5839n = z;
        this.f5826a.obtainMessage(4).sendToTarget();
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IUiSettings
    public final void setScaleControlsEnabled(boolean z) throws RemoteException {
        this.f5835j = z;
        this.f5826a.obtainMessage(1).sendToTarget();
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IUiSettings
    public final void setZoomControlsEnabled(boolean z) throws RemoteException {
        this.f5833h = z;
        this.f5826a.obtainMessage(0).sendToTarget();
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IUiSettings
    public final void setCompassEnabled(boolean z) throws RemoteException {
        this.f5834i = z;
        this.f5826a.obtainMessage(2).sendToTarget();
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IUiSettings
    public final void setMyLocationButtonEnabled(boolean z) throws RemoteException {
        this.f5831f = z;
        this.f5826a.obtainMessage(3).sendToTarget();
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IUiSettings
    public final void setScrollGesturesEnabled(boolean z) throws RemoteException {
        this.f5829d = z;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IUiSettings
    public final void setZoomGesturesEnabled(boolean z) throws RemoteException {
        this.f5832g = z;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IUiSettings
    public final void setTiltGesturesEnabled(boolean z) throws RemoteException {
        this.f5830e = z;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IUiSettings
    public final void setRotateGesturesEnabled(boolean z) throws RemoteException {
        this.f5828c = z;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IUiSettings
    public final void setAllGesturesEnabled(boolean z) throws RemoteException {
        setRotateGesturesEnabled(z);
        setTiltGesturesEnabled(z);
        setZoomGesturesEnabled(z);
        setScrollGesturesEnabled(z);
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IUiSettings
    public final void setLogoPosition(int i) throws RemoteException {
        this.f5837l = i;
        this.f5827b.setLogoPosition(i);
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IUiSettings
    public final void setZoomPosition(int i) throws RemoteException {
        this.f5838m = i;
        this.f5827b.setZoomPosition(i);
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IUiSettings
    public final boolean isScaleControlsEnabled() throws RemoteException {
        return this.f5835j;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IUiSettings
    public final boolean isZoomControlsEnabled() throws RemoteException {
        return this.f5833h;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IUiSettings
    public final boolean isCompassEnabled() throws RemoteException {
        return this.f5834i;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IUiSettings
    public final boolean isMyLocationButtonEnabled() throws RemoteException {
        return this.f5831f;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IUiSettings
    public final boolean isScrollGesturesEnabled() throws RemoteException {
        return this.f5829d;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IUiSettings
    public final boolean isZoomGesturesEnabled() throws RemoteException {
        return this.f5832g;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IUiSettings
    public final boolean isTiltGesturesEnabled() throws RemoteException {
        return this.f5830e;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IUiSettings
    public final boolean isRotateGesturesEnabled() throws RemoteException {
        return this.f5828c;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IUiSettings
    public final int getLogoPosition() throws RemoteException {
        return this.f5837l;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IUiSettings
    public final int getZoomPosition() throws RemoteException {
        return this.f5838m;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IUiSettings
    public final void setZoomInByScreenCenter(boolean z) {
        this.f5840o = z;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IUiSettings
    public final boolean isZoomInByScreenCenter() {
        return this.f5840o;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IUiSettings
    public final void setLogoBottomMargin(int i) {
        this.f5827b.setLogoBottomMargin(i);
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IUiSettings
    public final void setLogoLeftMargin(int i) {
        this.f5827b.setLogoLeftMargin(i);
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IUiSettings
    public final float getLogoMarginRate(int i) {
        return this.f5827b.getLogoMarginRate(i);
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IUiSettings
    public final void setLogoMarginRate(int i, float f) {
        this.f5827b.setLogoMarginRate(i, f);
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IUiSettings
    public final void setGestureScaleByMapCenter(boolean z) throws RemoteException {
        this.f5841p = z;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IUiSettings
    public final boolean isGestureScaleByMapCenter() throws RemoteException {
        return this.f5841p;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IUiSettings
    public final void setLogoEnable(boolean z) {
        this.f5836k = z;
        this.f5826a.obtainMessage(5).sendToTarget();
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IUiSettings
    public final void requestRefreshLogo() {
        this.f5826a.obtainMessage(6).sendToTarget();
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IUiSettings
    public final boolean isLogoEnable() {
        return this.f5836k;
    }
}
