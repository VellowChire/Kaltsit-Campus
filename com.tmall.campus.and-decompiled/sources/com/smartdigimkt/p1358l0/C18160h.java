package com.smartdigimkt.p1358l0;

import android.media.MediaCodecInfo;
import android.media.MediaCodecList;

/* JADX INFO: renamed from: com.smartdigimkt.l0.h */
/* JADX INFO: loaded from: classes6.dex */
public final class C18160h implements InterfaceC18159g {
    @Override // com.smartdigimkt.p1358l0.InterfaceC18159g
    /* JADX INFO: renamed from: a */
    public final int mo77252a() {
        return MediaCodecList.getCodecCount();
    }

    @Override // com.smartdigimkt.p1358l0.InterfaceC18159g
    /* JADX INFO: renamed from: b */
    public final boolean mo77255b() {
        return false;
    }

    @Override // com.smartdigimkt.p1358l0.InterfaceC18159g
    /* JADX INFO: renamed from: a */
    public final MediaCodecInfo mo77253a(int i) {
        return MediaCodecList.getCodecInfoAt(i);
    }

    @Override // com.smartdigimkt.p1358l0.InterfaceC18159g
    /* JADX INFO: renamed from: a */
    public final boolean mo77254a(String str, MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return "video/avc".equals(str);
    }
}
