package com.amap.api.col.p0933l;

import android.content.Context;
import android.location.Location;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import com.amap.api.col.p0933l.C3953fo;
import com.amap.api.location.AMapLocationClientOption;
import com.amap.api.location.AMapLocationListener;
import com.amap.api.maps.LocationSource;
import com.amap.api.maps.model.MyLocationStyle;
import com.autonavi.base.p230ae.gmap.glyph.ReflectUtil;
import com.p1574uc.webview.export.media.MessageID;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;

/* JADX INFO: renamed from: com.amap.api.col.3l.aw */
/* JADX INFO: compiled from: AMapReflectionLocationSource.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C3828aw implements LocationSource {

    /* JADX INFO: renamed from: A */
    public Method f5943A;

    /* JADX INFO: renamed from: B */
    public Method f5944B;

    /* JADX INFO: renamed from: C */
    public Method f5945C;

    /* JADX INFO: renamed from: D */
    public Method f5946D;

    /* JADX INFO: renamed from: E */
    public Method f5947E;

    /* JADX INFO: renamed from: F */
    public Method f5948F;

    /* JADX INFO: renamed from: G */
    public Method f5949G;

    /* JADX INFO: renamed from: H */
    public Method f5950H;

    /* JADX INFO: renamed from: I */
    public Method f5951I;

    /* JADX INFO: renamed from: J */
    public boolean f5952J = false;

    /* JADX INFO: renamed from: K */
    public long f5953K = 2000;

    /* JADX INFO: renamed from: L */
    public InvocationHandler f5954L = new InvocationHandler() { // from class: com.amap.api.col.3l.aw.1
        @Override // java.lang.reflect.InvocationHandler
        public final Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
            if (!TextUtils.equals(method.getName(), "onLocationChanged") || C3828aw.this.f5956b == null || objArr == null || objArr.length != 1) {
                return null;
            }
            Object obj2 = objArr[0];
            Location location = (Location) obj2;
            Bundle extras = location.getExtras();
            if (extras == null) {
                extras = new Bundle();
            }
            Object objInvokeMethod = ReflectUtil.invokeMethod(obj2, C3828aw.this.f5970p, new Object[0]);
            if (objInvokeMethod instanceof Integer) {
                extras.putInt("errorCode", ((Integer) objInvokeMethod).intValue());
            }
            Object objInvokeMethod2 = ReflectUtil.invokeMethod(obj2, C3828aw.this.f5971q, new Object[0]);
            if (objInvokeMethod2 instanceof String) {
                extras.putString(MyLocationStyle.ERROR_INFO, (String) objInvokeMethod2);
            }
            Object objInvokeMethod3 = ReflectUtil.invokeMethod(obj2, C3828aw.this.f5972r, new Object[0]);
            if (objInvokeMethod3 instanceof Integer) {
                extras.putInt(MyLocationStyle.LOCATION_TYPE, ((Integer) objInvokeMethod3).intValue());
            }
            Object objInvokeMethod4 = ReflectUtil.invokeMethod(obj2, C3828aw.this.f5973s, new Object[0]);
            if (objInvokeMethod4 instanceof Float) {
                extras.putFloat("Accuracy", ((Float) objInvokeMethod4).floatValue());
            }
            Object objInvokeMethod5 = ReflectUtil.invokeMethod(obj2, C3828aw.this.f5974t, new Object[0]);
            if (objInvokeMethod5 instanceof String) {
                extras.putString("AdCode", (String) objInvokeMethod5);
            }
            Object objInvokeMethod6 = ReflectUtil.invokeMethod(obj2, C3828aw.this.f5975u, new Object[0]);
            if (objInvokeMethod6 instanceof String) {
                extras.putString("Address", (String) objInvokeMethod6);
            }
            Object objInvokeMethod7 = ReflectUtil.invokeMethod(obj2, C3828aw.this.f5976v, new Object[0]);
            if (objInvokeMethod7 instanceof String) {
                extras.putString("AoiName", (String) objInvokeMethod7);
            }
            Object objInvokeMethod8 = ReflectUtil.invokeMethod(obj2, C3828aw.this.f5977w, new Object[0]);
            if (objInvokeMethod8 instanceof String) {
                extras.putString("City", (String) objInvokeMethod8);
            }
            Object objInvokeMethod9 = ReflectUtil.invokeMethod(obj2, C3828aw.this.f5978x, new Object[0]);
            if (objInvokeMethod9 instanceof String) {
                extras.putString("CityCode", (String) objInvokeMethod9);
            }
            Object objInvokeMethod10 = ReflectUtil.invokeMethod(obj2, C3828aw.this.f5979y, new Object[0]);
            if (objInvokeMethod10 instanceof String) {
                extras.putString("Country", (String) objInvokeMethod10);
            }
            Object objInvokeMethod11 = ReflectUtil.invokeMethod(obj2, C3828aw.this.f5980z, new Object[0]);
            if (objInvokeMethod11 instanceof String) {
                extras.putString("District", (String) objInvokeMethod11);
            }
            Object objInvokeMethod12 = ReflectUtil.invokeMethod(obj2, C3828aw.this.f5943A, new Object[0]);
            if (objInvokeMethod12 instanceof String) {
                extras.putString("Street", (String) objInvokeMethod12);
            }
            Object objInvokeMethod13 = ReflectUtil.invokeMethod(obj2, C3828aw.this.f5944B, new Object[0]);
            if (objInvokeMethod13 instanceof String) {
                extras.putString("StreetNum", (String) objInvokeMethod13);
            }
            Object objInvokeMethod14 = ReflectUtil.invokeMethod(obj2, C3828aw.this.f5945C, new Object[0]);
            if (objInvokeMethod14 instanceof String) {
                extras.putString("PoiName", (String) objInvokeMethod14);
            }
            Object objInvokeMethod15 = ReflectUtil.invokeMethod(obj2, C3828aw.this.f5946D, new Object[0]);
            if (objInvokeMethod15 instanceof String) {
                extras.putString("Province", (String) objInvokeMethod15);
            }
            Object objInvokeMethod16 = ReflectUtil.invokeMethod(obj2, C3828aw.this.f5947E, new Object[0]);
            if (objInvokeMethod16 instanceof Float) {
                extras.putFloat("Speed", ((Float) objInvokeMethod16).floatValue());
            }
            Object objInvokeMethod17 = ReflectUtil.invokeMethod(obj2, C3828aw.this.f5948F, new Object[0]);
            if (objInvokeMethod17 instanceof String) {
                extras.putString("Floor", (String) objInvokeMethod17);
            }
            Object objInvokeMethod18 = ReflectUtil.invokeMethod(obj2, C3828aw.this.f5949G, new Object[0]);
            if (objInvokeMethod18 instanceof Float) {
                extras.putFloat("Bearing", ((Float) objInvokeMethod18).floatValue());
            }
            Object objInvokeMethod19 = ReflectUtil.invokeMethod(obj2, C3828aw.this.f5950H, new Object[0]);
            if (objInvokeMethod19 instanceof String) {
                extras.putString("BuildingId", (String) objInvokeMethod19);
            }
            Object objInvokeMethod20 = ReflectUtil.invokeMethod(obj2, C3828aw.this.f5951I, new Object[0]);
            if (objInvokeMethod20 instanceof Double) {
                extras.putDouble("Altitude", ((Double) objInvokeMethod20).doubleValue());
            }
            location.setExtras(extras);
            C3828aw.this.f5956b.onLocationChanged(location);
            return null;
        }
    };

    /* JADX INFO: renamed from: a */
    public Context f5955a;

    /* JADX INFO: renamed from: b */
    public LocationSource.OnLocationChangedListener f5956b;

    /* JADX INFO: renamed from: c */
    public Object f5957c;

    /* JADX INFO: renamed from: d */
    public Object f5958d;

    /* JADX INFO: renamed from: e */
    public Object f5959e;

    /* JADX INFO: renamed from: f */
    public Method f5960f;

    /* JADX INFO: renamed from: g */
    public Method f5961g;

    /* JADX INFO: renamed from: h */
    public Method f5962h;

    /* JADX INFO: renamed from: i */
    public Method f5963i;

    /* JADX INFO: renamed from: j */
    public Method f5964j;

    /* JADX INFO: renamed from: k */
    public Method f5965k;

    /* JADX INFO: renamed from: l */
    public Method f5966l;

    /* JADX INFO: renamed from: m */
    public Method f5967m;

    /* JADX INFO: renamed from: n */
    public Method f5968n;

    /* JADX INFO: renamed from: o */
    public Method f5969o;

    /* JADX INFO: renamed from: p */
    public Method f5970p;

    /* JADX INFO: renamed from: q */
    public Method f5971q;

    /* JADX INFO: renamed from: r */
    public Method f5972r;

    /* JADX INFO: renamed from: s */
    public Method f5973s;

    /* JADX INFO: renamed from: t */
    public Method f5974t;

    /* JADX INFO: renamed from: u */
    public Method f5975u;

    /* JADX INFO: renamed from: v */
    public Method f5976v;

    /* JADX INFO: renamed from: w */
    public Method f5977w;

    /* JADX INFO: renamed from: x */
    public Method f5978x;

    /* JADX INFO: renamed from: y */
    public Method f5979y;

    /* JADX INFO: renamed from: z */
    public Method f5980z;

    public C3828aw(Context context) {
        this.f5955a = context;
        m3378a();
        m3382b();
        m3383c();
    }

    @Override // com.amap.api.maps.LocationSource
    public final void activate(LocationSource.OnLocationChangedListener onLocationChangedListener) {
        this.f5956b = onLocationChangedListener;
        if (C3953fo.m4472a(this.f5955a, C3908dx.m3941a()).f6884a == C3953fo.c.SuccessCode && this.f5957c == null) {
            try {
                Object objNewInstance = ReflectUtil.newInstance("com.amap.api.location.AMapLocationClient", new Class[]{Context.class}, new Object[]{this.f5955a});
                this.f5957c = objNewInstance;
                if (objNewInstance == null) {
                    return;
                }
                this.f5958d = ReflectUtil.newInstance("com.amap.api.location.AMapLocationClientOption", null, null);
                Object objNewProxyInstance = Proxy.newProxyInstance(C3828aw.class.getClassLoader(), new Class[]{AMapLocationListener.class}, this.f5954L);
                this.f5959e = objNewProxyInstance;
                ReflectUtil.invokeMethod(this.f5957c, this.f5960f, objNewProxyInstance);
                ReflectUtil.invokeMethod(this.f5958d, this.f5965k, Long.valueOf(this.f5953K));
                ReflectUtil.invokeMethod(this.f5958d, this.f5966l, Boolean.valueOf(this.f5952J));
                ReflectUtil.invokeMethod(this.f5958d, this.f5967m, ReflectUtil.getField("com.amap.api.location.AMapLocationClientOption$AMapLocationMode", null, "Hight_Accuracy"));
                ReflectUtil.invokeMethod(this.f5958d, this.f5968n, Boolean.FALSE);
                ReflectUtil.invokeMethod(this.f5957c, this.f5961g, this.f5958d);
                ReflectUtil.invokeMethod(this.f5957c, this.f5962h, new Object[0]);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    @Override // com.amap.api.maps.LocationSource
    public final void deactivate() {
        this.f5956b = null;
        Object obj = this.f5957c;
        if (obj != null) {
            ReflectUtil.invokeMethod(obj, this.f5963i, new Object[0]);
            ReflectUtil.invokeMethod(this.f5957c, this.f5964j, new Object[0]);
        }
        this.f5957c = null;
    }

    /* JADX INFO: renamed from: a */
    public final void m3380a(long j) {
        Object obj = this.f5958d;
        if (obj != null && this.f5957c != null) {
            Object objInvokeMethod = ReflectUtil.invokeMethod(obj, this.f5969o, new Object[0]);
            if ((objInvokeMethod instanceof Long) && ((Long) objInvokeMethod).longValue() != j) {
                ReflectUtil.invokeMethod(this.f5958d, this.f5965k, Long.valueOf(j));
                ReflectUtil.invokeMethod(this.f5957c, this.f5961g, this.f5958d);
            }
        }
        this.f5953K = j;
    }

    /* JADX INFO: renamed from: a */
    public final void m3379a(int i) {
        if (i == 1 || i == 0) {
            m3381a(true);
        } else {
            m3381a(false);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m3381a(boolean z) {
        Object obj;
        if (this.f5958d != null && (obj = this.f5957c) != null) {
            try {
                ReflectUtil.invokeMethod(obj, this.f5964j, new Object[0]);
                this.f5957c = ReflectUtil.newInstance("com.amap.api.location.AMapLocationClient", new Class[]{Context.class}, new Object[]{this.f5955a});
                Object objNewProxyInstance = Proxy.newProxyInstance(C3828aw.class.getClassLoader(), new Class[]{AMapLocationListener.class}, this.f5954L);
                this.f5959e = objNewProxyInstance;
                ReflectUtil.invokeMethod(this.f5957c, this.f5960f, objNewProxyInstance);
                ReflectUtil.invokeMethod(this.f5958d, this.f5966l, Boolean.valueOf(z));
                ReflectUtil.invokeMethod(this.f5958d, this.f5968n, Boolean.FALSE);
                if (!z) {
                    ReflectUtil.invokeMethod(this.f5958d, this.f5965k, Long.valueOf(this.f5953K));
                }
                ReflectUtil.invokeMethod(this.f5957c, this.f5961g, this.f5958d);
                ReflectUtil.invokeMethod(this.f5957c, this.f5962h, new Object[0]);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        this.f5952J = z;
    }

    /* JADX INFO: renamed from: a */
    public final void m3378a() {
        try {
            this.f5960f = ReflectUtil.getMethod("com.amap.api.location.AMapLocationClient", "setLocationListener", AMapLocationListener.class);
            Parcelable.Creator<AMapLocationClientOption> creator = AMapLocationClientOption.CREATOR;
            this.f5961g = ReflectUtil.getMethod("com.amap.api.location.AMapLocationClient", "setLocationOption", AMapLocationClientOption.class);
            this.f5962h = ReflectUtil.getMethod("com.amap.api.location.AMapLocationClient", "startLocation", new Class[0]);
            this.f5963i = ReflectUtil.getMethod("com.amap.api.location.AMapLocationClient", "stopLocation", new Class[0]);
            this.f5964j = ReflectUtil.getMethod("com.amap.api.location.AMapLocationClient", MessageID.onDestroy, new Class[0]);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m3382b() {
        try {
            this.f5965k = ReflectUtil.getMethod("com.amap.api.location.AMapLocationClientOption", "setInterval", Long.TYPE);
            Class cls = Boolean.TYPE;
            this.f5966l = ReflectUtil.getMethod("com.amap.api.location.AMapLocationClientOption", "setOnceLocation", cls);
            AMapLocationClientOption.AMapLocationMode aMapLocationMode = AMapLocationClientOption.AMapLocationMode.Battery_Saving;
            this.f5967m = ReflectUtil.getMethod("com.amap.api.location.AMapLocationClientOption", "setLocationMode", AMapLocationClientOption.AMapLocationMode.class);
            this.f5968n = ReflectUtil.getMethod("com.amap.api.location.AMapLocationClientOption", "setNeedAddress", cls);
            this.f5969o = ReflectUtil.getMethod("com.amap.api.location.AMapLocationClientOption", "getInterval", new Class[0]);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m3383c() {
        try {
            this.f5970p = ReflectUtil.getMethod("com.amap.api.location.AMapLocation", "getErrorCode", new Class[0]);
            this.f5971q = ReflectUtil.getMethod("com.amap.api.location.AMapLocation", "getErrorInfo", new Class[0]);
            this.f5972r = ReflectUtil.getMethod("com.amap.api.location.AMapLocation", "getLocationType", new Class[0]);
            this.f5973s = ReflectUtil.getMethod("com.amap.api.location.AMapLocation", "getAccuracy", new Class[0]);
            this.f5974t = ReflectUtil.getMethod("com.amap.api.location.AMapLocation", "getAdCode", new Class[0]);
            this.f5975u = ReflectUtil.getMethod("com.amap.api.location.AMapLocation", "getAddress", new Class[0]);
            this.f5976v = ReflectUtil.getMethod("com.amap.api.location.AMapLocation", "getAoiName", new Class[0]);
            this.f5977w = ReflectUtil.getMethod("com.amap.api.location.AMapLocation", "getCity", new Class[0]);
            this.f5978x = ReflectUtil.getMethod("com.amap.api.location.AMapLocation", "getCityCode", new Class[0]);
            this.f5979y = ReflectUtil.getMethod("com.amap.api.location.AMapLocation", "getCountry", new Class[0]);
            this.f5980z = ReflectUtil.getMethod("com.amap.api.location.AMapLocation", "getDistrict", new Class[0]);
            this.f5943A = ReflectUtil.getMethod("com.amap.api.location.AMapLocation", "getStreet", new Class[0]);
            this.f5944B = ReflectUtil.getMethod("com.amap.api.location.AMapLocation", "getStreetNum", new Class[0]);
            this.f5945C = ReflectUtil.getMethod("com.amap.api.location.AMapLocation", "getPoiName", new Class[0]);
            this.f5946D = ReflectUtil.getMethod("com.amap.api.location.AMapLocation", "getProvince", new Class[0]);
            this.f5947E = ReflectUtil.getMethod("com.amap.api.location.AMapLocation", "getSpeed", new Class[0]);
            this.f5948F = ReflectUtil.getMethod("com.amap.api.location.AMapLocation", "getFloor", new Class[0]);
            this.f5949G = ReflectUtil.getMethod("com.amap.api.location.AMapLocation", "getBearing", new Class[0]);
            this.f5950H = ReflectUtil.getMethod("com.amap.api.location.AMapLocation", "getBuildingId", new Class[0]);
            this.f5951I = ReflectUtil.getMethod("com.amap.api.location.AMapLocation", "getAltitude", new Class[0]);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
