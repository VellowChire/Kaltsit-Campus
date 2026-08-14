package com.autonavi.base.p230ae.gmap;

import com.autonavi.base.amap.mapcore.jbinding.JBindingExclude;
import com.autonavi.base.amap.mapcore.jbinding.JBindingInclude;

/* JADX INFO: loaded from: classes2.dex */
@JBindingInclude
public class MapPoi {
    private String extendInfo;
    private long iconXMax;
    private long iconXMin;
    private long iconYMax;
    private long iconYMin;
    private boolean isFocus;
    private double latitude;
    private double longitude;
    private long mainKey;
    private String name;
    private long poiType;
    private String poiid;
    private float screenX;
    private float screenY;
    private long subKey;
    private long subType;
    private long timestamp;

    /* JADX INFO: renamed from: z */
    private double f20903z;

    @JBindingExclude
    public String getName() {
        return this.name;
    }

    @JBindingExclude
    public void setName(String str) {
        this.name = str;
    }

    @JBindingExclude
    public String getPoiid() {
        return this.poiid;
    }

    @JBindingExclude
    public void setPoiid(String str) {
        this.poiid = str;
    }

    @JBindingExclude
    public long getMainKey() {
        return this.mainKey;
    }

    @JBindingExclude
    public void setMainKey(long j) {
        this.mainKey = j;
    }

    @JBindingExclude
    public long getSubKey() {
        return this.subKey;
    }

    @JBindingExclude
    public void setSubKey(long j) {
        this.subKey = j;
    }

    @JBindingExclude
    public long getPoiType() {
        return this.poiType;
    }

    @JBindingExclude
    public void setPoiType(long j) {
        this.poiType = j;
    }

    @JBindingExclude
    public long getSubType() {
        return this.subType;
    }

    @JBindingExclude
    public void setSubType(long j) {
        this.subType = j;
    }

    @JBindingExclude
    public boolean isFocus() {
        return this.isFocus;
    }

    @JBindingExclude
    public void setFocus(boolean z) {
        this.isFocus = z;
    }

    @JBindingExclude
    public long getTimestamp() {
        return this.timestamp;
    }

    @JBindingExclude
    public void setTimestamp(long j) {
        this.timestamp = j;
    }

    @JBindingExclude
    public String getExtendInfo() {
        return this.extendInfo;
    }

    @JBindingExclude
    public void setExtendInfo(String str) {
        this.extendInfo = str;
    }

    @JBindingExclude
    public float getScreenX() {
        return this.screenX;
    }

    @JBindingExclude
    public void setScreenX(float f) {
        this.screenX = f;
    }

    @JBindingExclude
    public float getScreenY() {
        return this.screenY;
    }

    @JBindingExclude
    public void setScreenY(float f) {
        this.screenY = f;
    }

    @JBindingExclude
    public double getLongitude() {
        return this.longitude;
    }

    @JBindingExclude
    public void setLongitude(double d) {
        this.longitude = d;
    }

    @JBindingExclude
    public double getLatitude() {
        return this.latitude;
    }

    @JBindingExclude
    public void setLatitude(double d) {
        this.latitude = d;
    }

    @JBindingExclude
    public double getZ() {
        return this.f20903z;
    }

    @JBindingExclude
    public void setZ(double d) {
        this.f20903z = d;
    }

    @JBindingExclude
    public long getIconXMin() {
        return this.iconXMin;
    }

    @JBindingExclude
    public void setIconXMin(long j) {
        this.iconXMin = j;
    }

    @JBindingExclude
    public long getIconXMax() {
        return this.iconXMax;
    }

    @JBindingExclude
    public void setIconXMax(long j) {
        this.iconXMax = j;
    }

    @JBindingExclude
    public long getIconYMin() {
        return this.iconYMin;
    }

    @JBindingExclude
    public void setIconYMin(long j) {
        this.iconYMin = j;
    }

    @JBindingExclude
    public long getIconYMax() {
        return this.iconYMax;
    }

    @JBindingExclude
    public void setIconYMax(long j) {
        this.iconYMax = j;
    }
}
