package com.kwad.sdk.contentalliance.p1098a.p1099a;

import androidx.annotation.NonNull;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.core.response.model.VideoPlayerStatus;

/* JADX INFO: renamed from: com.kwad.sdk.contentalliance.a.a.b */
/* JADX INFO: loaded from: classes5.dex */
public final class C14531b {
    public C14530a aKK;
    public AdTemplate adTemplate;
    public boolean isNoCache;
    public String manifest;
    public VideoPlayerStatus videoPlayerStatus;
    public String videoUrl;

    public /* synthetic */ C14531b(a aVar, byte b) {
        this(aVar);
    }

    private C14531b(a aVar) {
        this.aKK = new C14530a();
        this.isNoCache = false;
        this.adTemplate = aVar.adTemplate;
        this.videoUrl = aVar.videoUrl;
        this.manifest = aVar.manifest;
        this.videoPlayerStatus = aVar.videoPlayerStatus;
        if (aVar.aKK != null) {
            this.aKK.photoId = aVar.aKK.photoId;
            this.aKK.clickTime = aVar.aKK.clickTime;
            this.aKK.adStyle = aVar.aKK.adStyle;
            this.aKK.contentType = aVar.aKK.contentType;
        }
        this.isNoCache = aVar.isNoCache;
    }

    /* JADX INFO: renamed from: com.kwad.sdk.contentalliance.a.a.b$a */
    public static class a {
        private C14530a aKK;
        private AdTemplate adTemplate;
        private boolean isNoCache = false;
        private String manifest;
        private VideoPlayerStatus videoPlayerStatus;
        private String videoUrl;

        public a(AdTemplate adTemplate) {
            this.adTemplate = adTemplate;
        }

        public a(String str) {
            this.videoUrl = str;
        }

        /* JADX INFO: renamed from: dQ */
        public final a m67017dQ(String str) {
            this.videoUrl = str;
            return this;
        }

        /* JADX INFO: renamed from: dR */
        public final a m67018dR(String str) {
            this.manifest = str;
            return this;
        }

        /* JADX INFO: renamed from: b */
        public final a m67015b(@NonNull C14530a c14530a) {
            this.aKK = c14530a;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public final a m67014a(VideoPlayerStatus videoPlayerStatus) {
            this.videoPlayerStatus = videoPlayerStatus;
            return this;
        }

        /* JADX INFO: renamed from: bD */
        public final a m67016bD(boolean z) {
            this.isNoCache = z;
            return this;
        }

        /* JADX INFO: renamed from: IG */
        public final C14531b m67013IG() {
            return new C14531b(this, (byte) 0);
        }
    }
}
