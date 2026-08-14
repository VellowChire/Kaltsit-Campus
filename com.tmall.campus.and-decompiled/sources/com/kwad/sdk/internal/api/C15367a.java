package com.kwad.sdk.internal.api;

import android.location.Location;
import androidx.annotation.Nullable;
import com.kwad.sdk.api.KsLocation;
import com.kwad.sdk.core.p1107d.C14994c;

/* JADX INFO: renamed from: com.kwad.sdk.internal.api.a */
/* JADX INFO: loaded from: classes5.dex */
public final class C15367a {
    private double mLatitude = 0.0d;
    private double mLongitude = 0.0d;
    private double mAltitude = 0.0d;
    private float mSpeed = 0.0f;
    private float mBearing = 0.0f;

    @Nullable
    /* JADX INFO: renamed from: p */
    public static C15367a m70053p(Object obj) {
        try {
            if (!(obj instanceof KsLocation)) {
                return null;
            }
            KsLocation ksLocation = (KsLocation) obj;
            C15367a c15367a = new C15367a();
            c15367a.mLatitude = ksLocation.getLatitude();
            c15367a.mLongitude = ksLocation.getLongitude();
            c15367a.mAltitude = ksLocation.getAltitude();
            c15367a.mSpeed = ksLocation.getSpeed();
            c15367a.mBearing = ksLocation.getBearing();
            return c15367a;
        } catch (Throwable th) {
            C14994c.printStackTraceOnly(th);
            return null;
        }
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public static C15367a m70052a(Location location) {
        if (location == null) {
            return null;
        }
        C15367a c15367a = new C15367a();
        c15367a.mLatitude = location.getLatitude();
        c15367a.mLongitude = location.getLongitude();
        c15367a.mAltitude = location.getAltitude();
        c15367a.mSpeed = location.getSpeed();
        c15367a.mBearing = location.getBearing();
        return c15367a;
    }

    public final double getLatitude() {
        return this.mLatitude;
    }

    public final double getLongitude() {
        return this.mLongitude;
    }
}
