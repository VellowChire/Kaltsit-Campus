package com.google.zxing.datamatrix.detector;

import java.io.Serializable;
import java.util.Comparator;

/* JADX INFO: loaded from: classes4.dex */
final class Detector$ResultPointsAndTransitionsComparator implements Serializable, Comparator<Detector$ResultPointsAndTransitions> {
    private Detector$ResultPointsAndTransitionsComparator() {
    }

    @Override // java.util.Comparator
    public int compare(Detector$ResultPointsAndTransitions detector$ResultPointsAndTransitions, Detector$ResultPointsAndTransitions detector$ResultPointsAndTransitions2) {
        return detector$ResultPointsAndTransitions.getTransitions() - detector$ResultPointsAndTransitions2.getTransitions();
    }
}
