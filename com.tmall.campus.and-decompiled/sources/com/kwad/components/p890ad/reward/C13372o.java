package com.kwad.components.p890ad.reward;

import com.kwad.components.p890ad.reward.model.C13345c;
import com.kwad.sdk.core.adlog.C14552c;

/* JADX INFO: renamed from: com.kwad.components.ad.reward.o */
/* JADX INFO: loaded from: classes5.dex */
public final class C13372o {
    /* JADX INFO: renamed from: a */
    public static void m61504a(int i, int i2, C13290g c13290g, C13345c c13345c) {
        if (i == 0) {
            C14552c.m67194p(c13345c.getAdTemplate(), 1);
            return;
        }
        if (i == 1) {
            if (i2 == 0) {
                if (c13290g.f56643tj.m61234lh()) {
                    C14552c.m67194p(c13345c.getAdTemplate(), 1);
                    return;
                }
                return;
            } else if (c13290g.f56643tj.m61234lh()) {
                C14552c.m67194p(c13345c.getAdTemplate(), 5);
                return;
            } else {
                C14552c.m67194p(c13345c.getAdTemplate(), 4);
                return;
            }
        }
        if (i != 2) {
            return;
        }
        if (i2 == 0) {
            if (c13290g.f56642ti.m61245lh()) {
                C14552c.m67194p(c13345c.getAdTemplate(), 1);
            }
        } else if (c13290g.f56642ti.m61245lh()) {
            C14552c.m67194p(c13345c.getAdTemplate(), 3);
        } else {
            C14552c.m67194p(c13345c.getAdTemplate(), 2);
        }
    }
}
