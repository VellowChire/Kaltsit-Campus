package com.kwad.components.offline.api.core.adInnerEc.fullAdLive;

import androidx.annotation.Keep;

/* JADX INFO: loaded from: classes5.dex */
@Keep
public interface IHostLiveService {
    ILiveBindOwner createLiveBindOwner(String str, String str2);

    IHostLivePlayer createLivePlayer();

    IHostLivePlayer createLivePlayer(String str);

    void initService();
}
