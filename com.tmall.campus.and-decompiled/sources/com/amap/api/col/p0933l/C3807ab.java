package com.amap.api.col.p0933l;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.amap.api.maps.AMapOptions;
import com.amap.api.maps.CameraUpdateFactory;
import com.amap.api.maps.UiSettings;
import com.amap.api.maps.model.CameraPosition;
import com.autonavi.amap.mapcore.interfaces.IAMap;
import com.autonavi.amap.mapcore.interfaces.IMapFragmentDelegate;
import com.baidu.mobads.sdk.internal.p231a.C5691c;

/* JADX INFO: renamed from: com.amap.api.col.3l.ab */
/* JADX INFO: compiled from: MapFragmentDelegateImp.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C3807ab implements IMapFragmentDelegate {

    /* JADX INFO: renamed from: a */
    public static volatile Context f5798a;

    /* JADX INFO: renamed from: f */
    public static String f5799f;

    /* JADX INFO: renamed from: b */
    public int f5800b = 0;

    /* JADX INFO: renamed from: c */
    public boolean f5801c = true;

    /* JADX INFO: renamed from: d */
    public IAMap f5802d;

    /* JADX INFO: renamed from: e */
    public int f5803e;

    /* JADX INFO: renamed from: g */
    public AMapOptions f5804g;

    @Override // com.autonavi.amap.mapcore.interfaces.IMapFragmentDelegate
    public final boolean isReady() throws RemoteException {
        return false;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IMapFragmentDelegate
    public final void onCreate(Bundle bundle) throws RemoteException {
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IMapFragmentDelegate
    public final void onDestroyView() throws RemoteException {
    }

    public C3807ab(int i) {
        this.f5803e = i % 3;
        m3224b();
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IMapFragmentDelegate
    public final void setContext(Context context) {
        m3223a(context);
    }

    /* JADX INFO: renamed from: a */
    public static void m3223a(Context context) {
        if (context != null) {
            f5798a = context.getApplicationContext();
        }
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IMapFragmentDelegate
    public final void setOptions(AMapOptions aMapOptions) {
        this.f5804g = aMapOptions;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IMapFragmentDelegate
    public final IAMap getMap() throws RemoteException {
        if (this.f5802d == null) {
            if (f5798a == null) {
                Log.w("MapFragmentDelegateImp", "Context 为 null 请在地图调用之前 使用 MapsInitializer.initialize(Context paramContext) 来设置Context");
                return null;
            }
            int i = f5798a.getResources().getDisplayMetrics().densityDpi;
            if (i <= 120) {
                C4112w.f7976a = 0.5f;
            } else if (i <= 160) {
                C4112w.f7976a = 0.8f;
            } else if (i <= 240) {
                C4112w.f7976a = 0.87f;
            } else if (i <= 320) {
                C4112w.f7976a = 1.0f;
            } else if (i <= 480) {
                C4112w.f7976a = 1.5f;
            } else if (i <= 640) {
                C4112w.f7976a = 1.8f;
            } else {
                C4112w.f7976a = 0.9f;
            }
            int i2 = this.f5803e;
            if (i2 == 0) {
                this.f5802d = new C4103n(f5798a, this.f5801c).m5554a();
            } else if (i2 == 1) {
                this.f5802d = new C4104o(f5798a, this.f5801c).m5556a();
            } else {
                this.f5802d = new C4102m(f5798a).m5552a();
            }
        }
        return this.f5802d;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IMapFragmentDelegate
    public final void onInflate(Activity activity, AMapOptions aMapOptions, Bundle bundle) throws RemoteException {
        setContext(activity.getApplicationContext());
        this.f5804g = aMapOptions;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IMapFragmentDelegate
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) throws RemoteException {
        byte[] byteArray;
        if (f5798a == null && layoutInflater != null) {
            setContext(layoutInflater.getContext().getApplicationContext());
        }
        try {
            IAMap map = getMap();
            this.f5802d = map;
            map.setVisibilityEx(this.f5800b);
            if (this.f5804g == null && bundle != null && (byteArray = bundle.getByteArray("MAP_OPTIONS")) != null) {
                Parcel parcelObtain = Parcel.obtain();
                parcelObtain.unmarshall(byteArray, 0, byteArray.length);
                parcelObtain.setDataPosition(0);
                this.f5804g = AMapOptions.CREATOR.createFromParcel(parcelObtain);
            }
            m3226a(this.f5804g);
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return this.f5802d.getView();
    }

    /* JADX INFO: renamed from: a */
    public final void m3226a(AMapOptions aMapOptions) throws RemoteException {
        if (aMapOptions == null || this.f5802d == null) {
            return;
        }
        CameraPosition camera = aMapOptions.getCamera();
        if (camera != null) {
            this.f5802d.moveCamera(CameraUpdateFactory.newCameraPosition(camera));
        }
        UiSettings aMapUiSettings = this.f5802d.getAMapUiSettings();
        aMapUiSettings.setRotateGesturesEnabled(aMapOptions.getRotateGesturesEnabled());
        aMapUiSettings.setScrollGesturesEnabled(aMapOptions.getScrollGesturesEnabled());
        aMapUiSettings.setTiltGesturesEnabled(aMapOptions.getTiltGesturesEnabled());
        aMapUiSettings.setZoomControlsEnabled(aMapOptions.getZoomControlsEnabled());
        aMapUiSettings.setZoomGesturesEnabled(aMapOptions.getZoomGesturesEnabled());
        aMapUiSettings.setCompassEnabled(aMapOptions.getCompassEnabled());
        aMapUiSettings.setScaleControlsEnabled(aMapOptions.getScaleControlsEnabled());
        aMapUiSettings.setLogoPosition(aMapOptions.getLogoPosition());
        this.f5802d.setMapType(aMapOptions.getMapType());
        this.f5802d.setZOrderOnTop(aMapOptions.getZOrderOnTop());
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IMapFragmentDelegate
    public final void onResume() throws RemoteException {
        IAMap iAMap = this.f5802d;
        if (iAMap != null) {
            iAMap.onActivityResume();
        }
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IMapFragmentDelegate
    public final void onPause() throws RemoteException {
        IAMap iAMap = this.f5802d;
        if (iAMap != null) {
            iAMap.onActivityPause();
        }
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IMapFragmentDelegate
    public final void onDestroy() throws RemoteException {
        m3222a();
        IAMap iAMap = this.f5802d;
        if (iAMap != null) {
            iAMap.clear();
            this.f5802d.destroy();
            this.f5802d = null;
        }
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IMapFragmentDelegate
    public final void onLowMemory() throws RemoteException {
        Log.d("onLowMemory", "onLowMemory run");
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IMapFragmentDelegate
    public final void onSaveInstanceState(Bundle bundle) throws RemoteException {
        if (this.f5802d != null) {
            if (this.f5804g == null) {
                this.f5804g = new AMapOptions();
            }
            try {
                Parcel parcelObtain = Parcel.obtain();
                AMapOptions aMapOptionsCamera = this.f5804g.camera(getMap().getCameraPosition());
                this.f5804g = aMapOptionsCamera;
                aMapOptionsCamera.writeToParcel(parcelObtain, 0);
                bundle.putByteArray("MAP_OPTIONS", parcelObtain.marshall());
            } catch (Throwable unused) {
            }
        }
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IMapFragmentDelegate
    public final void setVisibility(int i) {
        this.f5800b = i;
        IAMap iAMap = this.f5802d;
        if (iAMap != null) {
            iAMap.setVisibilityEx(i);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m3222a() {
        try {
            StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
            boolean z = false;
            boolean z2 = false;
            boolean z3 = false;
            for (int i = 0; i < stackTrace.length; i++) {
                if (stackTrace[i].getClassName() != null && stackTrace[i].getClassName().endsWith("TextureMapView")) {
                    z2 = true;
                }
                if (stackTrace[i].getClassName() != null && stackTrace[i].getClassName().endsWith(C5691c.f20992e)) {
                    z = true;
                }
                if ("OnDestroyView".equalsIgnoreCase(stackTrace[i].getMethodName())) {
                    z3 = true;
                }
            }
            if (z && z2 && !z3) {
                m3225c();
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m3224b() {
        try {
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < 80; i++) {
                sb.append("=");
            }
            f5799f = sb.toString();
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m3225c() {
        Log.i("errorLog", f5799f);
        Log.i("errorLog", "OnDestroy 方法需要在OnDestroyView中调用");
        Log.i("errorLog", f5799f);
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IMapFragmentDelegate
    public final void loadWorldVectorMap(boolean z) {
        this.f5801c = z;
        IAMap iAMap = this.f5802d;
        if (iAMap != null) {
            iAMap.loadWorldVectorMap(z);
        }
    }
}
