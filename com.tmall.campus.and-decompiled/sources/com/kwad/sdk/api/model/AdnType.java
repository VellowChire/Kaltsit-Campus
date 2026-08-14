package com.kwad.sdk.api.model;

import androidx.annotation.Keep;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes5.dex */
@Keep
@Retention(RetentionPolicy.SOURCE)
public @interface AdnType {
    public static final int EMPTY_DATA = -9999;
    public static final int INDIVIDUAL_AD = 3;
    public static final int KS_AD = 1;
    public static final int THIRD_PARTY_AD = 2;
}
