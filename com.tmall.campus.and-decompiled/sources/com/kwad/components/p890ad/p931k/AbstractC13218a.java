package com.kwad.components.p890ad.p931k;

import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.WorkerThread;
import com.kwad.components.core.video.InterfaceC14008i;
import com.kwad.sdk.core.response.model.AdTemplate;

/* JADX INFO: renamed from: com.kwad.components.ad.k.a */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC13218a<L extends InterfaceC14008i> {
    public AdTemplate mAdTemplate;

    @MainThread
    /* JADX INFO: renamed from: a */
    public abstract void mo60549a(L l);

    @MainThread
    /* JADX INFO: renamed from: b */
    public abstract void mo60550b(L l);

    public long getPlayDuration() {
        return 0L;
    }

    /* JADX INFO: renamed from: ln */
    public boolean mo60551ln() {
        return false;
    }

    public abstract void pause();

    @WorkerThread
    public void release() {
    }

    public abstract void resume();

    public void setAudioEnabled(boolean z, boolean z2) {
    }

    public void skipToEnd() {
    }

    public AbstractC13218a(@NonNull AdTemplate adTemplate) {
        this.mAdTemplate = adTemplate;
    }
}
