package com.autonavi.base.p230ae.gmap.bean;

import com.autonavi.base.amap.mapcore.jbinding.JBindingExclude;
import com.autonavi.base.amap.mapcore.jbinding.JBindingInclude;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;

/* JADX INFO: loaded from: classes2.dex */
@JBindingInclude
public class TileSourceReq {
    public int sourceType;

    /* JADX INFO: renamed from: x */
    public int f20904x;

    /* JADX INFO: renamed from: y */
    public int f20905y;
    public int zoom;

    @JBindingExclude
    public String toString() {
        return "TileSourceReq{x=" + this.f20904x + ", y=" + this.f20905y + ", zoom=" + this.zoom + ", sourceId=" + this.sourceType + DinamicTokenizer.TokenRBR;
    }
}
