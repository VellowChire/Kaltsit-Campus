package com.taobao.android.weex;

/* JADX INFO: loaded from: classes6.dex */
public class WeexExternalEvent {
    private WeexExternalEventType mExternalEventType;
    private float mHeight;
    private long mTimeStampInMills;
    private WeexExternalType mType;
    private float mWidth;

    /* JADX INFO: renamed from: mX */
    private float f71266mX;

    /* JADX INFO: renamed from: mY */
    private float f71267mY;

    public WeexExternalEvent(WeexExternalType weexExternalType, float f, float f2, float f3, float f4, WeexExternalEventType weexExternalEventType, long j) {
        this.mType = weexExternalType;
        this.f71266mX = f;
        this.f71267mY = f2;
        this.mWidth = f3;
        this.mHeight = f4;
        this.mExternalEventType = weexExternalEventType;
        this.mTimeStampInMills = j;
    }

    public WeexExternalType getType() {
        return this.mType;
    }

    public void setType(WeexExternalType weexExternalType) {
        this.mType = weexExternalType;
    }

    public float getX() {
        return this.f71266mX;
    }

    public void setX(float f) {
        this.f71266mX = f;
    }

    public float getY() {
        return this.f71267mY;
    }

    public void setY(float f) {
        this.f71267mY = f;
    }

    public float getWidth() {
        return this.mWidth;
    }

    public void setWidth(float f) {
        this.mWidth = f;
    }

    public float getHeight() {
        return this.mHeight;
    }

    public void setHeight(float f) {
        this.mHeight = f;
    }

    public WeexExternalEventType getExternalEventType() {
        return this.mExternalEventType;
    }

    public void setExternalEventType(WeexExternalEventType weexExternalEventType) {
        this.mExternalEventType = weexExternalEventType;
    }

    public long getTimeStamp() {
        return this.mTimeStampInMills;
    }

    public void setTimeStamp(long j) {
        this.mTimeStampInMills = j;
    }
}
