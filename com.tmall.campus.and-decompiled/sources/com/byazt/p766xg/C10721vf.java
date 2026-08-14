package com.byazt.p766xg;

import android.content.Context;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Bundle;
import android.os.Looper;
import android.text.TextUtils;
import com.amap.api.services.geocoder.GeocodeSearch;
import com.byazt.p350em.InterfaceC7653vf;
import com.byazt.p505ln.C8811fo;
import com.byazt.p505ln.C8826qa;
import com.byazt.p505ln.C8831vf;
import com.byazt.p610qo.C9619dt;
import com.byazt.p634rp.InterfaceC9804fj;
import com.byazt.p634rp.InterfaceC9827vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p691tz.AbstractRunnableC10183mj;
import com.byazt.p691tz.C10186w;
import com.byazt.p731vx.C10380vf;
import com.byazt.p765xf.InterfaceC10696dt;
import com.byazt.p765xf.InterfaceC10702vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.xg.vf */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 317, 16})
public class C10721vf {

    /* JADX INFO: renamed from: a */
    public static long f49102a = 60000;

    /* JADX INFO: renamed from: dt */
    public static volatile long f49103dt = 0;

    /* JADX INFO: renamed from: i */
    public static volatile long f49104i = 0;

    /* JADX INFO: renamed from: t */
    public static volatile C10380vf f49105t = null;

    /* JADX INFO: renamed from: vf */
    public static long f49106vf = 1800000;

    /* JADX INFO: renamed from: vf */
    public static InterfaceC7653vf m52669vf(Context context, boolean z, InterfaceC9827vf interfaceC9827vf, int i) {
        return m52659a(context, z, interfaceC9827vf, i);
    }

    /* JADX INFO: renamed from: a */
    public static C10380vf m52659a(Context context, boolean z, InterfaceC9827vf interfaceC9827vf, int i) {
        if ((f49105t != null && !m52676vf()) || !m52663a()) {
            return f49105t;
        }
        String strM41161t = C8831vf.m41161t(C10723y.m52690a("new_sdk_ad_location", 2147483647L, interfaceC9827vf));
        if (strM41161t != null) {
            try {
                JSONObject jSONObject = new JSONObject(strM41161t);
                String strOptString = jSONObject.optString("latitude");
                String strOptString2 = jSONObject.optString("longitude");
                long jOptLong = jSONObject.optLong("lbstime");
                if (!TextUtils.isEmpty(strOptString) && !TextUtils.isEmpty(strOptString2)) {
                    f49105t = new C10380vf(Float.valueOf(strOptString).floatValue(), Float.valueOf(strOptString2).floatValue(), jOptLong);
                    f49104i = jOptLong;
                }
            } catch (Throwable th) {
                C8826qa.m41139vf(th);
            }
            if (z) {
                return f49105t;
            }
        }
        if (f49105t != null && !m52676vf()) {
            return f49105t;
        }
        InterfaceC10702vf customController = interfaceC9827vf.getCustomController();
        if (!customController.isCanUseLocation()) {
            InterfaceC10696dt tTLocation = customController.getTTLocation();
            if (tTLocation != null) {
                f49104i = System.currentTimeMillis();
                f49105t = new C10380vf((float) tTLocation.getLatitude(), (float) tTLocation.getLongitude(), System.currentTimeMillis());
            }
            try {
                JSONObject jSONObject2 = new JSONObject();
                if (f49105t != null) {
                    jSONObject2.put("latitude", Float.toString(f49105t.f47126vf));
                    jSONObject2.put("longitude", Float.toString(f49105t.f47124a));
                    jSONObject2.put("lbstime", f49105t.f47125t);
                }
                C10723y.m52699vf("new_sdk_ad_location", C8831vf.m41160a(jSONObject2.toString()), interfaceC9827vf, i);
            } catch (Exception e) {
                C8826qa.m41139vf(e);
            }
            return f49105t;
        }
        f49104i = System.currentTimeMillis();
        f49103dt = System.currentTimeMillis();
        m52674vf(context, interfaceC9827vf, i);
        return f49105t;
    }

    /* JADX INFO: renamed from: vf */
    private static void m52674vf(final Context context, final InterfaceC9827vf interfaceC9827vf, final int i) {
        ((InterfaceC9804fj) C9619dt.getService("thread_service")).getIoExecutor().execute(new AbstractRunnableC10183mj("getLocation c") { // from class: com.byazt.xg.vf.1
            @Override // java.lang.Runnable
            public void run() {
                C10380vf c10380vfM52658a = C10721vf.m52658a(context.getApplicationContext(), interfaceC9827vf);
                long unused = C10721vf.f49103dt = 0L;
                if (c10380vfM52658a != null) {
                    C10380vf unused2 = C10721vf.f49105t = c10380vfM52658a;
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("latitude", Float.toString(c10380vfM52658a.f47126vf));
                        jSONObject.put("longitude", Float.toString(c10380vfM52658a.f47124a));
                        jSONObject.put("lbstime", c10380vfM52658a.f47125t);
                        C10723y.m52699vf("new_sdk_ad_location", C8831vf.m41160a(jSONObject.toString()), interfaceC9827vf, i);
                    } catch (JSONException e) {
                        C8826qa.m41139vf(e);
                    }
                }
            }
        });
    }

    /* JADX INFO: renamed from: vf */
    private static boolean m52676vf() {
        return System.currentTimeMillis() - f49104i > f49106vf;
    }

    /* JADX INFO: renamed from: a */
    private static boolean m52663a() {
        return System.currentTimeMillis() - f49103dt > f49102a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static C10380vf m52658a(final Context context, InterfaceC9827vf interfaceC9827vf) {
        C10380vf c10380vf = null;
        if (!interfaceC9827vf.getCustomController().isCanUseLocation()) {
            try {
                InterfaceC10696dt interfaceC10696dtM52672vf = m52672vf(interfaceC9827vf);
                if (interfaceC10696dtM52672vf != null) {
                    return new C10380vf(Double.valueOf(interfaceC10696dtM52672vf.getLatitude()).floatValue(), Double.valueOf(interfaceC10696dtM52672vf.getLongitude()).floatValue(), System.currentTimeMillis());
                }
            } catch (Throwable unused) {
            }
            return null;
        }
        final LocationManager locationManagerM52668vf = m52668vf(context);
        if (locationManagerM52668vf != null) {
            try {
                Location locationM52666vf = m52666vf(locationManagerM52668vf);
                if (locationM52666vf != null && m52664a(locationM52666vf)) {
                    c10380vf = new C10380vf((float) locationM52666vf.getLatitude(), (float) locationM52666vf.getLongitude(), System.currentTimeMillis());
                }
                C8811fo.m41000vf().post(new Runnable() { // from class: com.byazt.xg.vf.2
                    @Override // java.lang.Runnable
                    public void run() {
                        C10721vf.m52661a(context, locationManagerM52668vf);
                    }
                });
            } catch (Throwable th) {
                if (C8826qa.m41130t()) {
                    C8826qa.m41139vf(th);
                }
            }
        }
        return c10380vf;
    }

    /* JADX INFO: renamed from: vf */
    private static LocationManager m52668vf(Context context) {
        try {
            return (LocationManager) context.getSystemService("location");
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: vf */
    private static Location m52666vf(LocationManager locationManager) {
        Location locationM52667vf = m52667vf(locationManager, GeocodeSearch.GPS);
        if (locationM52667vf == null) {
            locationM52667vf = m52667vf(locationManager, "network");
        }
        return locationM52667vf == null ? m52667vf(locationManager, "passive") : locationM52667vf;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: vf */
    private static Location m52667vf(LocationManager locationManager, String str) {
        try {
            final C10186w c10186w = new C10186w(new a(locationManager, str), 1, 2);
            ((InterfaceC9804fj) C9619dt.getService("thread_service")).getIoExecutor().execute(new AbstractRunnableC10183mj("getLastKnownLocation") { // from class: com.byazt.xg.vf.3
                @Override // java.lang.Runnable
                public void run() {
                    c10186w.run();
                }
            });
            return (Location) c10186w.get(1L, TimeUnit.SECONDS);
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: vf */
    private static InterfaceC10696dt m52672vf(InterfaceC9827vf interfaceC9827vf) {
        try {
            final C10186w c10186w = new C10186w(new vf(interfaceC9827vf), 1, 2);
            ((InterfaceC9804fj) C9619dt.getService("thread_service")).getIoExecutor().execute(new AbstractRunnableC10183mj("getLastKnownLocation") { // from class: com.byazt.xg.vf.4
                @Override // java.lang.Runnable
                public void run() {
                    c10186w.run();
                }
            });
            return (InterfaceC10696dt) c10186w.get(1L, TimeUnit.SECONDS);
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: com.byazt.xg.vf$a */
    @InterfaceC10114vf(m49241vf = {0, 1, 317, MediaPlayer.MEDIA_PLAYER_OPTION_MEDIA_CODEC_SIDE_DATA})
    public static class a implements Callable<Location> {

        /* JADX INFO: renamed from: a */
        public String f49117a;

        /* JADX INFO: renamed from: vf */
        public LocationManager f49118vf;

        public a(LocationManager locationManager, String str) {
            this.f49118vf = locationManager;
            this.f49117a = str;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.util.concurrent.Callable
        public Location call() throws Exception {
            System.currentTimeMillis();
            Location lastKnownLocation = this.f49118vf.getLastKnownLocation(this.f49117a);
            System.currentTimeMillis();
            return lastKnownLocation;
        }
    }

    /* JADX INFO: renamed from: com.byazt.xg.vf$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 317, 303})
    public static class vf implements Callable<InterfaceC10696dt> {

        /* JADX INFO: renamed from: vf */
        public InterfaceC9827vf f49119vf;

        public vf(InterfaceC9827vf interfaceC9827vf) {
            this.f49119vf = interfaceC9827vf;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.util.concurrent.Callable
        public InterfaceC10696dt call() throws Exception {
            return this.f49119vf.getCustomController().getTTLocation();
        }
    }

    /* JADX INFO: renamed from: a */
    private static String m52660a(LocationManager locationManager) {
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
    public static void m52661a(Context context, final LocationManager locationManager) {
        if (context == null || locationManager == null) {
            return;
        }
        final LocationListener locationListener = new LocationListener() { // from class: com.byazt.xg.vf.5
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
                if (location != null) {
                    C10721vf.m52664a(location);
                }
                C10721vf.m52662a(locationManager, this);
            }
        };
        try {
            String strM52660a = m52660a(locationManager);
            if (TextUtils.isEmpty(strM52660a)) {
                return;
            }
            locationManager.requestSingleUpdate(strM52660a, locationListener, Looper.myLooper());
            C8811fo.m41000vf().postDelayed(new Runnable() { // from class: com.byazt.xg.vf.6
                @Override // java.lang.Runnable
                public void run() {
                    C10721vf.m52662a(locationManager, locationListener);
                }
            }, 30000L);
        } catch (Throwable th) {
            if (C8826qa.m41130t()) {
                C8826qa.m41139vf(th);
            }
            m52662a(locationManager, locationListener);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static void m52662a(LocationManager locationManager, LocationListener locationListener) {
        if (locationManager == null || locationListener == null) {
            return;
        }
        try {
            locationManager.removeUpdates(locationListener);
        } catch (Throwable th) {
            if (C8826qa.m41130t()) {
                C8826qa.m41139vf(th);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static boolean m52664a(Location location) {
        return (location.getLatitude() == 0.0d || location.getLongitude() == 0.0d) ? false : true;
    }
}
