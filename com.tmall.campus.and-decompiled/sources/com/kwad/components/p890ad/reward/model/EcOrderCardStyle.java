package com.kwad.components.p890ad.reward.model;

import androidx.annotation.Nullable;
import com.kwad.components.p890ad.reward.p938a.C13256b;
import com.kwad.sdk.core.response.helper.C15132a;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdProductInfo;

/* JADX INFO: loaded from: classes5.dex */
public enum EcOrderCardStyle {
    SPIKE_AND_COUPON(1),
    SPIKE(2),
    COUPON(3),
    NO_SPIKE_AND_NO_COUPON(4),
    DEFAULT(5);

    private int value;

    EcOrderCardStyle(int i) {
        this.value = i;
    }

    public final int getValue() {
        return this.value;
    }

    @Nullable
    public static EcOrderCardStyle createFromAdInfo(AdInfo adInfo) {
        if (!C13256b.m60913l(adInfo) && !C13256b.m60912k(adInfo)) {
            return null;
        }
        AdProductInfo adProductInfoM68963dc = C15132a.m68963dc(adInfo);
        boolean zHasSpike = adProductInfoM68963dc.hasSpike();
        boolean zHasCoupon = adProductInfoM68963dc.hasCoupon();
        boolean zHasOriginalPrice = adProductInfoM68963dc.hasOriginalPrice();
        if (zHasSpike && zHasCoupon) {
            return SPIKE_AND_COUPON;
        }
        if (zHasSpike) {
            return SPIKE;
        }
        if (zHasCoupon) {
            return COUPON;
        }
        if (zHasOriginalPrice) {
            return NO_SPIKE_AND_NO_COUPON;
        }
        return DEFAULT;
    }
}
