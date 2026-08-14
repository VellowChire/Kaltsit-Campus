package com.kwad.components.p890ad.reward.monitor;

import androidx.annotation.Keep;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes5.dex */
@Keep
@Retention(RetentionPolicy.SOURCE)
public @interface FraudVerifyCode {
    public static final int RerwardFraudRepeatRequest = 150006;
    public static final int RerwardFraudUnknown = 100001;
    public static final int RerwardFraudValid = 1;
    public static final int RerwardNoEffectiveExposure = 150007;
}
