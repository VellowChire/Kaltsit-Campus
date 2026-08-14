package com.alibaba.android.umbrella.export;

import androidx.annotation.NonNull;
import com.alibaba.android.umbrella.export.FetcherCore;
import com.alibaba.android.umbrella.link.UMLinkLogInterface;

/* JADX INFO: loaded from: classes2.dex */
public class UmbrellaServiceFetcher {
    public static final FetcherCore<UMLinkLogInterface> umCore = new FetcherCore<>(UMLinkLogInterface.class);

    public static UMLinkLogInterface getUmbrella() {
        return umCore.get(new FetcherCore.FetchCallback<UMLinkLogInterface>() { // from class: com.alibaba.android.umbrella.export.UmbrellaServiceFetcher.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.alibaba.android.umbrella.export.FetcherCore.FetchCallback
            @NonNull
            public UMLinkLogInterface call() {
                return new UMLinkLogFallbackImpl();
            }
        });
    }
}
