package com.kwad.components.core.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.AttributeSet;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.kwad.components.core.p976e.p980d.C13609d;
import com.kwad.sdk.api.KsAppDownloadListener;
import com.kwad.sdk.core.response.helper.C15132a;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.model.AdTemplate;

/* JADX INFO: loaded from: classes5.dex */
@SuppressLint({"AppCompatCustomView"})
public class KsConvertButton extends KSCornerButton implements KsAppDownloadListener {

    @Nullable
    private AdTemplate mAdTemplate;

    @Nullable
    private C13609d mApkDownloadHelper;

    @Override // com.kwad.sdk.api.KsAppDownloadListener
    public void onDownloadFinished() {
    }

    @Override // com.kwad.sdk.api.KsAppDownloadListener
    public void onDownloadStarted() {
    }

    public KsConvertButton(Context context) {
        super(context);
    }

    public KsConvertButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public KsConvertButton(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    @RequiresApi(api = 21)
    public KsConvertButton(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
    }

    /* JADX INFO: renamed from: a */
    public final void m65449a(@Nullable C13609d c13609d, AdTemplate adTemplate) {
        this.mApkDownloadHelper = c13609d;
        this.mAdTemplate = adTemplate;
        if (c13609d != null) {
            c13609d.m63299b(this);
        }
        m65448bS(getAdActionDesc());
    }

    @Nullable
    private String getAdActionDesc() {
        AdTemplate adTemplate = this.mAdTemplate;
        if (adTemplate != null) {
            return C15132a.m68801aK(C15136e.m69168eO(adTemplate));
        }
        return null;
    }

    /* JADX INFO: renamed from: bS */
    private void m65448bS(@Nullable String str) {
        if (str != null) {
            setText(str);
        }
    }

    @Override // com.kwad.sdk.api.KsAppDownloadListener
    public void onIdle() {
        m65448bS(getAdActionDesc());
    }

    @Override // com.kwad.sdk.api.KsAppDownloadListener
    public void onProgressUpdate(int i) {
        m65448bS("下载中..." + i + "%");
    }

    @Override // com.kwad.sdk.api.KsAppDownloadListener
    public void onInstalled() {
        String strM68822af;
        AdTemplate adTemplate = this.mAdTemplate;
        if (adTemplate == null) {
            strM68822af = "立即打开";
        } else {
            strM68822af = C15132a.m68822af(C15136e.m69168eO(adTemplate));
        }
        m65448bS(strM68822af);
    }

    @Override // com.kwad.sdk.api.KsAppDownloadListener
    public void onDownloadFailed() {
        String strM68801aK;
        AdTemplate adTemplate = this.mAdTemplate;
        if (adTemplate == null) {
            strM68801aK = "立即下载";
        } else {
            strM68801aK = C15132a.m68801aK(C15136e.m69168eO(adTemplate));
        }
        m65448bS(strM68801aK);
    }
}
