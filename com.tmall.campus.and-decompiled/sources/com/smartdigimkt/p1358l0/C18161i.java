package com.smartdigimkt.p1358l0;

import android.media.MediaCodecInfo;
import android.media.MediaCodecList;

/* JADX INFO: renamed from: com.smartdigimkt.l0.i */
/* JADX INFO: loaded from: classes6.dex */
public final class C18161i implements InterfaceC18159g {

    /* JADX INFO: renamed from: a */
    public final int f67540a;

    /* JADX INFO: renamed from: b */
    public MediaCodecInfo[] f67541b;

    public C18161i(boolean z) {
        this.f67540a = z ? 1 : 0;
    }

    @Override // com.smartdigimkt.p1358l0.InterfaceC18159g
    /* JADX INFO: renamed from: a */
    public final boolean mo77254a(String str, MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return codecCapabilities.isFeatureSupported("secure-playback");
    }

    @Override // com.smartdigimkt.p1358l0.InterfaceC18159g
    /* JADX INFO: renamed from: b */
    public final boolean mo77255b() {
        return true;
    }

    @Override // com.smartdigimkt.p1358l0.InterfaceC18159g
    /* JADX INFO: renamed from: a */
    public final int mo77252a() {
        if (this.f67541b == null) {
            this.f67541b = new MediaCodecList(this.f67540a).getCodecInfos();
        }
        return this.f67541b.length;
    }

    @Override // com.smartdigimkt.p1358l0.InterfaceC18159g
    /* JADX INFO: renamed from: a */
    public final MediaCodecInfo mo77253a(int i) {
        if (this.f67541b == null) {
            this.f67541b = new MediaCodecList(this.f67540a).getCodecInfos();
        }
        return this.f67541b[i];
    }
}
