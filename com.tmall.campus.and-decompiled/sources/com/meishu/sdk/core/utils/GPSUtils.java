package com.meishu.sdk.core.utils;

import android.content.Context;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Bundle;
import androidx.core.content.ContextCompat;
import com.amap.api.services.geocoder.GeocodeSearch;
import com.kuaishou.weapon.p887p0.C12995g;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class GPSUtils {
    public LocationListener locationListener = new C16053a();
    private LocationManager locationManager;
    private Context mContext;
    private InterfaceC16054b mOnLocationListener;

    /* JADX INFO: renamed from: com.meishu.sdk.core.utils.GPSUtils$a */
    public class C16053a implements LocationListener {
        public C16053a() {
        }

        @Override // android.location.LocationListener
        public void onLocationChanged(Location location) {
            if (GPSUtils.this.mOnLocationListener != null) {
                GPSUtils.this.mOnLocationListener.m71800a(location);
            }
        }

        @Override // android.location.LocationListener
        public void onProviderDisabled(String str) {
        }

        @Override // android.location.LocationListener
        public void onProviderEnabled(String str) {
        }

        @Override // android.location.LocationListener
        public void onStatusChanged(String str, int i, Bundle bundle) {
        }
    }

    /* JADX INFO: renamed from: com.meishu.sdk.core.utils.GPSUtils$b */
    public interface InterfaceC16054b {
        /* JADX INFO: renamed from: a */
        void m71800a(Location location);
    }

    public GPSUtils(Context context) {
        this.mContext = context;
    }

    public double[] getL() {
        Location location = getLocation();
        return location != null ? new double[]{location.getLatitude(), location.getLongitude()} : new double[]{0.0d, 0.0d};
    }

    public Location getLocation() {
        try {
            if (ContextCompat.checkSelfPermission(this.mContext, C12995g.f54646g) != 0 && ContextCompat.checkSelfPermission(this.mContext, C12995g.f54647h) != 0) {
                return null;
            }
            LocationManager locationManager = (LocationManager) this.mContext.getSystemService("location");
            this.locationManager = locationManager;
            List<String> providers = locationManager.getProviders(true);
            if (!providers.contains(GeocodeSearch.GPS) && !providers.contains("network")) {
                return null;
            }
            Iterator<String> it = providers.iterator();
            Location location = null;
            while (it.hasNext()) {
                Location lastKnownLocation = this.locationManager.getLastKnownLocation(it.next());
                if (lastKnownLocation != null && (location == null || lastKnownLocation.getAccuracy() < location.getAccuracy())) {
                    location = lastKnownLocation;
                }
            }
            return location;
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }

    public void removeListener() {
        this.locationManager.removeUpdates(this.locationListener);
    }
}
