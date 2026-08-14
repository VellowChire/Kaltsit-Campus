package com.kwad.components.p890ad.interstitial.p929h;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import com.kwad.components.p890ad.interstitial.AlertDialogC13186d;
import com.kwad.sdk.api.KsAdVideoPlayConfig;
import com.kwad.sdk.api.KsInterstitialAd;
import com.kwad.sdk.core.response.model.AdResultData;

/* JADX INFO: renamed from: com.kwad.components.ad.interstitial.h.a */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC13204a extends FrameLayout {

    @NonNull
    public Context mContext;

    /* JADX INFO: renamed from: a */
    public abstract void mo60193a(@NonNull AdResultData adResultData, AlertDialogC13186d alertDialogC13186d, @NonNull KsAdVideoPlayConfig ksAdVideoPlayConfig, KsInterstitialAd.AdInteractionListener adInteractionListener, int i);

    /* JADX INFO: renamed from: a */
    public abstract void mo60194a(@NonNull AdResultData adResultData, AlertDialogC13186d alertDialogC13186d, @NonNull KsAdVideoPlayConfig ksAdVideoPlayConfig, KsInterstitialAd.AdInteractionListener adInteractionListener, int i, boolean z);

    /* JADX INFO: renamed from: dH */
    public abstract void mo60195dH();

    /* JADX INFO: renamed from: dI */
    public abstract void mo60196dI();

    public abstract void setAdInteractionListener(KsInterstitialAd.AdInteractionListener adInteractionListener);

    public AbstractC13204a(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mContext = context;
    }
}
