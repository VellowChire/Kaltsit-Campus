package com.kwad.components.core.offline.moitor;

import com.kwad.sdk.commercial.p1090c.AbstractC14472a;
import java.io.Serializable;

/* JADX INFO: loaded from: classes5.dex */
public class AdLivePlayMonitorInfo extends AbstractC14472a implements Serializable {
    private static final long serialVersionUID = -3833408862294416903L;
    public String appId;
    public String authorId;
    public int scene;
    public Long userId;

    public AdLivePlayMonitorInfo setScene(int i) {
        this.scene = i;
        return this;
    }

    public AdLivePlayMonitorInfo setAppId(String str) {
        this.appId = str;
        return this;
    }

    public AdLivePlayMonitorInfo setAuthorId(String str) {
        this.authorId = str;
        return this;
    }

    public AdLivePlayMonitorInfo setUserId(Long l) {
        this.userId = l;
        return this;
    }
}
