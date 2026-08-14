package com.amap.api.fence;

import android.app.PendingIntent;
import android.content.Context;
import com.amap.api.col.p0933l.C3805a;
import com.amap.api.location.DPoint;
import com.autonavi.aps.amapapi.utils.C5628b;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class GeoFenceClient {
    public static final int GEOFENCE_IN = 1;
    public static final int GEOFENCE_OUT = 2;
    public static final int GEOFENCE_STAYED = 4;

    /* JADX INFO: renamed from: a */
    Context f9051a;

    /* JADX INFO: renamed from: b */
    C3805a f9052b;

    public GeoFenceClient(Context context) {
        this.f9051a = null;
        this.f9052b = null;
        try {
            if (context == null) {
                throw new IllegalArgumentException("Context参数不能为null");
            }
            Context applicationContext = context.getApplicationContext();
            this.f9051a = applicationContext;
            this.f9052b = m6779a(applicationContext);
        } catch (Throwable th) {
            C5628b.m17647a(th, "GeoFenceClient", "<init>");
        }
    }

    /* JADX INFO: renamed from: a */
    private static C3805a m6779a(Context context) {
        return new C3805a(context);
    }

    public PendingIntent createPendingIntent(String str) {
        try {
            return this.f9052b.m3173a(str);
        } catch (Throwable th) {
            C5628b.m17647a(th, "GeoFenceClient", "creatPendingIntent");
            return null;
        }
    }

    public void setActivateAction(int i) {
        try {
            this.f9052b.m3176a(i);
        } catch (Throwable th) {
            C5628b.m17647a(th, "GeoFenceClient", "setActivatesAction");
        }
    }

    public void setGeoFenceListener(GeoFenceListener geoFenceListener) {
        try {
            this.f9052b.m3180a(geoFenceListener);
        } catch (Throwable th) {
            C5628b.m17647a(th, "GeoFenceClient", "setGeoFenceListener");
        }
    }

    public void addGeoFence(DPoint dPoint, float f, String str) {
        try {
            this.f9052b.m3182a(dPoint, f, str);
        } catch (Throwable th) {
            C5628b.m17647a(th, "GeoFenceClient", "addGeoFence round");
        }
    }

    public void addGeoFence(List<DPoint> list, String str) {
        try {
            this.f9052b.m3187a(list, str);
        } catch (Throwable th) {
            C5628b.m17647a(th, "GeoFenceClient", "addGeoFence polygon");
        }
    }

    public void addGeoFence(String str, String str2, DPoint dPoint, float f, int i, String str3) {
        try {
            this.f9052b.m3184a(str, str2, dPoint, f, i, str3);
        } catch (Throwable th) {
            C5628b.m17647a(th, "GeoFenceClient", "addGeoFence searche");
        }
    }

    public void addGeoFence(String str, String str2, String str3, int i, String str4) {
        try {
            this.f9052b.m3185a(str, str2, str3, i, str4);
        } catch (Throwable th) {
            C5628b.m17647a(th, "GeoFenceClient", "addGeoFence searche");
        }
    }

    public void addGeoFence(String str, String str2) {
        try {
            this.f9052b.m3183a(str, str2);
        } catch (Throwable th) {
            C5628b.m17647a(th, "GeoFenceClient", "addGeoFence district");
        }
    }

    public void removeGeoFence() {
        try {
            this.f9052b.m3175a();
        } catch (Throwable th) {
            C5628b.m17647a(th, "GeoFenceClient", "removeGeoFence");
        }
    }

    public boolean removeGeoFence(GeoFence geoFence) {
        try {
            return this.f9052b.m3188a(geoFence);
        } catch (Throwable th) {
            C5628b.m17647a(th, "GeoFenceClient", "removeGeoFence1");
            return false;
        }
    }

    public List<GeoFence> getAllGeoFence() {
        ArrayList arrayList = new ArrayList();
        try {
            return this.f9052b.m3189b();
        } catch (Throwable th) {
            C5628b.m17647a(th, "GeoFenceClient", "getGeoFenceList");
            return arrayList;
        }
    }

    public void setGeoFenceAble(String str, boolean z) {
        try {
            this.f9052b.m3186a(str, z);
        } catch (Throwable th) {
            C5628b.m17647a(th, "GeoFenceClient", "setGeoFenceAble");
        }
    }

    public void pauseGeoFence() {
        try {
            this.f9052b.m3203f();
        } catch (Throwable th) {
            C5628b.m17647a(th, "GeoFenceClient", "pauseGeoFence");
        }
    }

    public void resumeGeoFence() {
        try {
            this.f9052b.m3207h();
        } catch (Throwable th) {
            C5628b.m17647a(th, "GeoFenceClient", "resumeGeoFence");
        }
    }

    public boolean isPause() {
        try {
            return this.f9052b.m3210i();
        } catch (Throwable th) {
            C5628b.m17647a(th, "GeoFenceClient", "isPause");
            return true;
        }
    }
}
