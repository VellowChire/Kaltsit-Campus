package com.kwad.sdk.core.response.helper;

import androidx.annotation.NonNull;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.p1084c.p1085a.C14445a;
import com.kwad.sdk.service.ServiceProvider;

/* JADX INFO: loaded from: classes5.dex */
public final class SlideConvertHelper {
    /* JADX INFO: renamed from: a */
    public static boolean m68772a(@NonNull AdTemplate adTemplate, float f, float f2, float f3, float f4) {
        SlideDirection slideDirection;
        AdInfo adInfoM69168eO = C15136e.m69168eO(adTemplate);
        boolean zM69152eD = C15135d.m69152eD(adTemplate);
        String strM68835as = C15132a.m68835as(adInfoM69168eO);
        int iM68834ar = C15132a.m68834ar(adInfoM69168eO);
        double d = f3 - f;
        double d2 = f4 - f2;
        float fPx2dip = C14445a.px2dip(ServiceProvider.getContext(), (float) Math.sqrt(Math.pow(d, 2.0d) + Math.pow(d2, 2.0d)));
        if (Math.abs(d) >= Math.abs(d2)) {
            slideDirection = d > 0.0d ? SlideDirection.RIGHT : SlideDirection.LEFT;
        } else {
            slideDirection = d2 > 0.0d ? SlideDirection.DOWN : SlideDirection.UP;
        }
        return zM69152eD && fPx2dip > ((float) iM68834ar) && strM68835as.charAt(slideDirection.value) == '1';
    }

    public enum SlideDirection {
        UP(0),
        DOWN(1),
        LEFT(2),
        RIGHT(3);

        public int value;

        SlideDirection(int i) {
            this.value = i;
        }
    }
}
