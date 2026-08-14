package com.autonavi.base.p230ae.gmap.bean;

import com.amap.api.maps.model.Tile;
import com.autonavi.base.amap.mapcore.jbinding.JBindingInclude;

/* JADX INFO: loaded from: classes2.dex */
@JBindingInclude
public class TileReqTaskHandle {

    @JBindingInclude
    long nativeObj;

    @JBindingInclude
    int status;

    @JBindingInclude
    Tile tile;

    public void finish(Tile tile) {
        this.tile = tile;
    }

    @JBindingInclude
    public TileReqTaskHandle() {
    }
}
