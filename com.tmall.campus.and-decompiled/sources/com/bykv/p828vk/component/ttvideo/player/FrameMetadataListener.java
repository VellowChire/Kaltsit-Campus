package com.bykv.p828vk.component.ttvideo.player;

import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public interface FrameMetadataListener {
    void frameDTSNotify(int i, long j, long j2);

    void onFrameAboutToBeRendered(int i, long j, long j2, Map<Integer, String> map);

    void updateFrameTerminatedDTS(int i, long j, long j2);
}
