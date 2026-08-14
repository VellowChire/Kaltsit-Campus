package com.byazt.p551nt;

import android.content.Context;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.amap.api.services.geocoder.GeocodeSearch;
import com.byazt.p420hs.C8155a;
import com.byazt.p420hs.C8157vf;
import com.byazt.p483kk.C8651a;
import com.byazt.p483kk.C8653i;
import com.byazt.p505ln.C8826qa;
import com.byazt.p602qc.C9566a;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p767xh.C10726dt;
import com.byazt.xlh.InterfaceC10751t;
import com.kuaishou.weapon.p887p0.C12995g;
import java.util.concurrent.Callable;
import java.util.concurrent.FutureTask;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.byazt.nt.w */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 819, 80})
public class C9247w {

    /* JADX INFO: renamed from: a */
    public static Handler f41050a = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: vf */
    public static long f41051vf = 1800000;

    @Nullable
    /* JADX INFO: renamed from: vf */
    public static C9231i m43622vf(Context context) {
        if (!C8157vf.m36867l().m36875cp().mo49557vf()) {
            return null;
        }
        Context context2 = context == null ? C8155a.getContext() : context.getApplicationContext();
        if (context2 == null) {
            return null;
        }
        C9231i c9231iM43619t = m43619t(context2);
        if (!m43616a(context2)) {
            return c9231iM43619t;
        }
        int iM45874vf = C9566a.m45874vf(context2, C12995g.f54646g);
        int iM45874vf2 = C9566a.m45874vf(context2, C12995g.f54647h);
        if (iM45874vf == 0 || iM45874vf2 == 0) {
            return m43618dt(context2);
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    private static boolean m43616a(Context context) {
        long j = C10726dt.m52709vf(null, "gm_tt_ad_mediation_sdk_sp").getLong("lbstime", -1L);
        return j == -1 || System.currentTimeMillis() - j > f41051vf;
    }

    @Nullable
    /* JADX INFO: renamed from: t */
    private static C9231i m43619t(Context context) {
        InterfaceC10751t interfaceC10751tM52709vf = C10726dt.m52709vf(null, "gm_tt_ad_mediation_sdk_sp");
        float f = interfaceC10751tM52709vf.getFloat("latitude", -1.0f);
        float f2 = interfaceC10751tM52709vf.getFloat("longitude", -1.0f);
        if (f == -1.0f || f2 == -1.0f) {
            return null;
        }
        return new C9231i(f, f2);
    }

    /* JADX INFO: renamed from: dt */
    private static C9231i m43618dt(final Context context) {
        final LocationManager locationManager = (LocationManager) context.getSystemService("location");
        C9231i c9231i = null;
        if (locationManager != null) {
            try {
                Location locationM43620vf = m43620vf(locationManager);
                if (locationM43620vf != null && m43617a(locationM43620vf)) {
                    m43613a(context, locationM43620vf);
                    c9231i = new C9231i((float) locationM43620vf.getLatitude(), (float) locationM43620vf.getLongitude());
                }
                if (Looper.myLooper() != Looper.getMainLooper()) {
                    new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.byazt.nt.w.1
                        @Override // java.lang.Runnable
                        public void run() {
                            C9247w.m43614a(context, locationManager);
                        }
                    });
                } else {
                    m43614a(context, locationManager);
                }
            } catch (Throwable th) {
                if (C8651a.m40002a()) {
                    C8826qa.m41139vf(th);
                }
            }
        }
        return c9231i;
    }

    /* JADX INFO: renamed from: vf */
    private static Location m43620vf(LocationManager locationManager) {
        Location locationM43621vf = m43621vf(locationManager, GeocodeSearch.GPS);
        if (locationM43621vf == null) {
            locationM43621vf = m43621vf(locationManager, "network");
        }
        return locationM43621vf == null ? m43621vf(locationManager, "passive") : locationM43621vf;
    }

    /* JADX INFO: renamed from: vf */
    private static Location m43621vf(LocationManager locationManager, String str) {
        try {
            FutureTask futureTask = new FutureTask(new vf(locationManager, str));
            C8653i.m40019dt(futureTask);
            return (Location) futureTask.get(1L, TimeUnit.SECONDS);
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: com.byazt.nt.w$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 819, 480})
    public static class vf implements Callable<Location> {

        /* JADX INFO: renamed from: a */
        public String f41058a;

        /* JADX INFO: renamed from: vf */
        public LocationManager f41059vf;

        public vf(LocationManager locationManager, String str) {
            this.f41059vf = locationManager;
            this.f41058a = str;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.util.concurrent.Callable
        public Location call() throws Exception {
            System.currentTimeMillis();
            Location lastKnownLocation = this.f41059vf.getLastKnownLocation(this.f41058a);
            System.currentTimeMillis();
            return lastKnownLocation;
        }
    }

    /* JADX INFO: renamed from: a */
    private static String m43612a(LocationManager locationManager) {
        if (locationManager.isProviderEnabled(GeocodeSearch.GPS)) {
            return GeocodeSearch.GPS;
        }
        if (locationManager.isProviderEnabled("network")) {
            return "network";
        }
        if (locationManager.isProviderEnabled("passive")) {
            return "passive";
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static void m43614a(final Context context, final LocationManager locationManager) {
        if (context == null || locationManager == null) {
            return;
        }
        final LocationListener locationListener = new LocationListener() { // from class: com.byazt.nt.w.2
            @Override // android.location.LocationListener
            public void onProviderDisabled(String str) {
            }

            @Override // android.location.LocationListener
            public void onProviderEnabled(String str) {
            }

            @Override // android.location.LocationListener
            public void onStatusChanged(String str, int i, Bundle bundle) {
            }

            @Override // android.location.LocationListener
            public void onLocationChanged(Location location) {
                if (location != null && C9247w.m43617a(location)) {
                    C9247w.m43613a(context, location);
                }
                C9247w.m43615a(locationManager, this);
            }
        };
        try {
            String strM43612a = m43612a(locationManager);
            if (TextUtils.isEmpty(strM43612a)) {
                return;
            }
            locationManager.requestSingleUpdate(strM43612a, locationListener, Looper.getMainLooper());
            f41050a.postDelayed(new Runnable() { // from class: com.byazt.nt.w.3
                @Override // java.lang.Runnable
                public void run() {
                    C9247w.m43615a(locationManager, locationListener);
                }
            }, 30000L);
        } catch (Throwable th) {
            if (C8651a.m40002a()) {
                C8826qa.m41139vf(th);
            }
            m43615a(locationManager, locationListener);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static void m43615a(LocationManager locationManager, LocationListener locationListener) {
        if (locationManager == null || locationListener == null) {
            return;
        }
        try {
            locationManager.removeUpdates(locationListener);
        } catch (Throwable th) {
            if (C8651a.m40002a()) {
                C8826qa.m41139vf(th);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static void m43613a(Context context, Location location) {
        if (m43617a(location)) {
            InterfaceC10751t interfaceC10751tM52709vf = C10726dt.m52709vf(null, "gm_tt_ad_mediation_sdk_sp");
            interfaceC10751tM52709vf.put("latitude", (float) location.getLatitude());
            interfaceC10751tM52709vf.put("longitude", (float) location.getLongitude());
            interfaceC10751tM52709vf.put("lbstime", System.currentTimeMillis());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static boolean m43617a(Location location) {
        return (location.getLatitude() == 0.0d || location.getLongitude() == 0.0d) ? false : true;
    }
}
