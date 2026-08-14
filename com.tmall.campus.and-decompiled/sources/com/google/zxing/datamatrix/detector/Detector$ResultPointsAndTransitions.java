package com.google.zxing.datamatrix.detector;

import com.google.zxing.ResultPoint;
import com.taobao.android.dinamicx.template.utils.DXTemplateNamePathUtil;

/* JADX INFO: loaded from: classes4.dex */
public final class Detector$ResultPointsAndTransitions {
    public final ResultPoint from;

    /* JADX INFO: renamed from: to */
    public final ResultPoint f52572to;
    public final int transitions;

    public int getTransitions() {
        return this.transitions;
    }

    public String toString() {
        return this.from + "/" + this.f52572to + DXTemplateNamePathUtil.DIR + this.transitions;
    }
}
