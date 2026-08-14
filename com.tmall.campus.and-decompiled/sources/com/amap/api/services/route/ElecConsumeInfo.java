package com.amap.api.services.route;

import com.amap.api.services.core.LatLonPoint;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class ElecConsumeInfo {

    /* JADX INFO: renamed from: a */
    private int f9833a;

    /* JADX INFO: renamed from: b */
    private int f9834b;

    /* JADX INFO: renamed from: c */
    private LatLonPoint f9835c;

    /* JADX INFO: renamed from: d */
    private List<Integer> f9836d = new ArrayList();

    public int getConsumeEnergy() {
        return this.f9833a;
    }

    public void setConsumeEnergy(int i) {
        this.f9833a = i;
    }

    public int getRunOutStepIndex() {
        return this.f9834b;
    }

    public void setRunOutStepIndex(int i) {
        this.f9834b = i;
    }

    public LatLonPoint getRunOutPoint() {
        return this.f9835c;
    }

    public void setRunOutPoint(LatLonPoint latLonPoint) {
        this.f9835c = latLonPoint;
    }

    public List<Integer> getLeftEnergy() {
        return this.f9836d;
    }

    public void setLeftEnergy(List<Integer> list) {
        this.f9836d = list;
    }
}
