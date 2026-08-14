package com.p1574uc.webview.export.extension;

import android.location.LocationListener;
import com.p1574uc.webview.base.Log;
import com.p1574uc.webview.base.annotations.Api;

/* JADX INFO: compiled from: U4Source */
/* JADX INFO: loaded from: classes8.dex */
@Api
public interface ILocationManager {
    void removeUpdates(LocationListener locationListener);

    void requestLocationUpdates(String str, long j, float f, LocationListener locationListener);

    void requestLocationUpdatesWithUrl(String str, long j, float f, LocationListener locationListener, String str2);

    /* JADX INFO: compiled from: U4Source */
    @Api
    public static final class Instance {
        public static void set(ILocationManager iLocationManager) {
            try {
                Sdk2CoreHost.impl().setLocationManager(iLocationManager);
            } catch (Throwable th) {
                Log.m81522w("ILocationManager", "set failed", th);
            }
        }
    }
}
