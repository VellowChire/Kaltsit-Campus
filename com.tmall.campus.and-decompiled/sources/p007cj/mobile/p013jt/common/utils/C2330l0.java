package p007cj.mobile.p013jt.common.utils;

import android.content.Context;
import android.content.SharedPreferences;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Bundle;
import p007cj.mobile.p013jt.core.JuTuiAdSdk;

/* JADX INFO: renamed from: cj.mobile.jt.common.utils.l0 */
/* JADX INFO: loaded from: classes.dex */
public final class C2330l0 implements LocationListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C2336n0 f3294a;

    public C2330l0(C2336n0 c2336n0) {
        this.f3294a = c2336n0;
    }

    @Override // android.location.LocationListener
    public final void onLocationChanged(Location location) {
        try {
            this.f3294a.f3311b = String.valueOf(location.getLatitude());
            this.f3294a.f3312c = String.valueOf(location.getLongitude());
            C2336n0 c2336n0 = this.f3294a;
            C2336n0.m1535a(c2336n0.f3311b, c2336n0.f3312c);
            Context appContext = JuTuiAdSdk.getAppContext();
            long jCurrentTimeMillis = System.currentTimeMillis();
            SharedPreferences.Editor editorEdit = appContext.getSharedPreferences("jutui_sp", 0).edit();
            editorEdit.putLong("last_check_location", jCurrentTimeMillis);
            editorEdit.commit();
            C2336n0 c2336n02 = this.f3294a;
            LocationManager locationManager = c2336n02.f3310a;
            if (locationManager != null) {
                locationManager.removeUpdates(c2336n02.f3313d);
            }
        } catch (Exception unused) {
        }
    }

    @Override // android.location.LocationListener
    public final void onProviderDisabled(String str) {
    }

    @Override // android.location.LocationListener
    public final void onProviderEnabled(String str) {
    }

    @Override // android.location.LocationListener
    public final void onStatusChanged(String str, int i, Bundle bundle) {
    }
}
