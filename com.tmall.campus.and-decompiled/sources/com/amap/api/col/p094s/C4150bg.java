package com.amap.api.col.p094s;

import android.content.Context;
import android.os.Handler;
import android.os.Message;
import com.amap.api.col.p094s.C4171ca;
import com.amap.api.col.p094s.HandlerC4260u;
import com.amap.api.services.core.AMapException;
import com.amap.api.services.geocoder.GeocodeAddress;
import com.amap.api.services.geocoder.GeocodeQuery;
import com.amap.api.services.geocoder.GeocodeResult;
import com.amap.api.services.geocoder.GeocodeSearch;
import com.amap.api.services.geocoder.RegeocodeAddress;
import com.amap.api.services.geocoder.RegeocodeQuery;
import com.amap.api.services.geocoder.RegeocodeResult;
import com.amap.api.services.interfaces.IGeocodeSearch;
import java.util.List;

/* JADX INFO: renamed from: com.amap.api.col.s.bg */
/* JADX INFO: compiled from: GeocodeSearchCore.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C4150bg implements IGeocodeSearch {

    /* JADX INFO: renamed from: a */
    public Context f8198a;

    /* JADX INFO: renamed from: b */
    public GeocodeSearch.OnGeocodeSearchListener f8199b;

    /* JADX INFO: renamed from: c */
    public Handler f8200c;

    public C4150bg(Context context) throws AMapException {
        C4172cb c4172cbM6099a = C4171ca.m6099a(context, C4248i.m6603a(false));
        if (c4172cbM6099a.f8524a != C4171ca.c.SuccessCode) {
            String str = c4172cbM6099a.f8525b;
            throw new AMapException(str, 1, str, c4172cbM6099a.f8524a.m6124a());
        }
        this.f8198a = context.getApplicationContext();
        this.f8200c = HandlerC4260u.m6747a();
    }

    @Override // com.amap.api.services.interfaces.IGeocodeSearch
    public final RegeocodeAddress getFromLocation(RegeocodeQuery regeocodeQuery) throws AMapException {
        try {
            C4258s.m6737a(this.f8198a);
            if (!m5848a(regeocodeQuery)) {
                throw new AMapException("无效的参数 - IllegalArgumentException");
            }
            return new C4129am(this.f8198a, regeocodeQuery).m5702b();
        } catch (AMapException e) {
            C4249j.m6618a(e, "GeocodeSearch", "getFromLocationAsyn");
            throw e;
        }
    }

    @Override // com.amap.api.services.interfaces.IGeocodeSearch
    public final List<GeocodeAddress> getFromLocationName(GeocodeQuery geocodeQuery) throws AMapException {
        try {
            C4258s.m6737a(this.f8198a);
            if (geocodeQuery == null) {
                throw new AMapException("无效的参数 - IllegalArgumentException");
            }
            return new C4255p(this.f8198a, geocodeQuery).m5702b();
        } catch (AMapException e) {
            C4249j.m6618a(e, "GeocodeSearch", "getFromLocationName");
            throw e;
        }
    }

    @Override // com.amap.api.services.interfaces.IGeocodeSearch
    public final void setOnGeocodeSearchListener(GeocodeSearch.OnGeocodeSearchListener onGeocodeSearchListener) {
        this.f8199b = onGeocodeSearchListener;
    }

    @Override // com.amap.api.services.interfaces.IGeocodeSearch
    public final void getFromLocationAsyn(final RegeocodeQuery regeocodeQuery) {
        try {
            C4136at.m5798a().m5800a(new Runnable() { // from class: com.amap.api.col.s.bg.1
                @Override // java.lang.Runnable
                public final void run() {
                    Message messageObtainMessage = HandlerC4260u.m6747a().obtainMessage();
                    try {
                        try {
                            messageObtainMessage.arg1 = 2;
                            messageObtainMessage.what = 201;
                            HandlerC4260u.k kVar = new HandlerC4260u.k();
                            kVar.f9015b = C4150bg.this.f8199b;
                            messageObtainMessage.obj = kVar;
                            kVar.f9014a = new RegeocodeResult(regeocodeQuery, C4150bg.this.getFromLocation(regeocodeQuery));
                            messageObtainMessage.arg2 = 1000;
                        } catch (AMapException e) {
                            messageObtainMessage.arg2 = e.getErrorCode();
                        }
                    } finally {
                        C4150bg.this.f8200c.sendMessage(messageObtainMessage);
                    }
                }
            });
        } catch (Throwable th) {
            C4249j.m6618a(th, "GeocodeSearch", "getFromLocationAsyn_threadcreate");
        }
    }

    @Override // com.amap.api.services.interfaces.IGeocodeSearch
    public final void getFromLocationNameAsyn(final GeocodeQuery geocodeQuery) {
        try {
            C4136at.m5798a().m5800a(new Runnable() { // from class: com.amap.api.col.s.bg.2
                @Override // java.lang.Runnable
                public final void run() {
                    Message messageObtainMessage = HandlerC4260u.m6747a().obtainMessage();
                    try {
                        try {
                            messageObtainMessage.what = 200;
                            messageObtainMessage.arg1 = 2;
                            messageObtainMessage.arg2 = 1000;
                            HandlerC4260u.e eVar = new HandlerC4260u.e();
                            eVar.f9003b = C4150bg.this.f8199b;
                            messageObtainMessage.obj = eVar;
                            eVar.f9002a = new GeocodeResult(geocodeQuery, C4150bg.this.getFromLocationName(geocodeQuery));
                        } catch (AMapException e) {
                            messageObtainMessage.arg2 = e.getErrorCode();
                        }
                    } finally {
                        C4150bg.this.f8200c.sendMessage(messageObtainMessage);
                    }
                }
            });
        } catch (Throwable th) {
            C4249j.m6618a(th, "GeocodeSearch", "getFromLocationNameAsynThrowable");
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m5848a(RegeocodeQuery regeocodeQuery) {
        return (regeocodeQuery == null || regeocodeQuery.getPoint() == null || regeocodeQuery.getLatLonType() == null) ? false : true;
    }
}
