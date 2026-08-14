package com.bytedance.sdk.openadsdk;

import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 94, 95, 96, 2475})
public class TTLocation implements LocationProvider {

    /* JADX INFO: renamed from: a */
    private double f52029a;

    /* JADX INFO: renamed from: vf */
    private double f52030vf;

    public TTLocation(double d, double d2) {
        this.f52030vf = d;
        this.f52029a = d2;
    }

    @Override // com.bytedance.sdk.openadsdk.LocationProvider
    public double getLatitude() {
        return this.f52030vf;
    }

    public void setLatitude(double d) {
        this.f52030vf = d;
    }

    @Override // com.bytedance.sdk.openadsdk.LocationProvider
    public double getLongitude() {
        return this.f52029a;
    }

    public void setLongitude(double d) {
        this.f52029a = d;
    }
}
