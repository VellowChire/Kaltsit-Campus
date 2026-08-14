package com.amap.api.trace;

/* JADX INFO: loaded from: classes2.dex */
public class TraceLocation {

    /* JADX INFO: renamed from: a */
    private double f10135a;

    /* JADX INFO: renamed from: b */
    private double f10136b;

    /* JADX INFO: renamed from: c */
    private float f10137c;

    /* JADX INFO: renamed from: d */
    private float f10138d;

    /* JADX INFO: renamed from: e */
    private long f10139e;

    public TraceLocation(double d, double d2, float f, float f2, long j) {
        this.f10135a = m7149a(d);
        this.f10136b = m7149a(d2);
        this.f10137c = (int) ((f * 3600.0f) / 1000.0f);
        this.f10138d = (int) f2;
        this.f10139e = j;
    }

    public TraceLocation() {
    }

    public double getLatitude() {
        return this.f10135a;
    }

    public void setLatitude(double d) {
        this.f10135a = m7149a(d);
    }

    public double getLongitude() {
        return this.f10136b;
    }

    public void setLongitude(double d) {
        this.f10136b = m7149a(d);
    }

    public float getSpeed() {
        return this.f10137c;
    }

    public void setSpeed(float f) {
        this.f10137c = (int) ((f * 3600.0f) / 1000.0f);
    }

    public float getBearing() {
        return this.f10138d;
    }

    public void setBearing(float f) {
        this.f10138d = (int) f;
    }

    public long getTime() {
        return this.f10139e;
    }

    public void setTime(long j) {
        this.f10139e = j;
    }

    /* JADX INFO: renamed from: a */
    private static double m7149a(double d) {
        return Math.round(d * 1000000.0d) / 1000000.0d;
    }

    public TraceLocation copy() {
        TraceLocation traceLocation = new TraceLocation();
        traceLocation.f10138d = this.f10138d;
        traceLocation.f10135a = this.f10135a;
        traceLocation.f10136b = this.f10136b;
        traceLocation.f10137c = this.f10137c;
        traceLocation.f10139e = this.f10139e;
        return traceLocation;
    }

    public String toString() {
        return this.f10135a + ",longtitude " + this.f10136b + ",speed " + this.f10137c + ",bearing " + this.f10138d + ",time " + this.f10139e;
    }
}
