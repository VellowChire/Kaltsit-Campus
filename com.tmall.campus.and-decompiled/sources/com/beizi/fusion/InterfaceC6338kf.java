package com.beizi.fusion;

import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;

/* JADX INFO: renamed from: com.beizi.fusion.kf */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public interface InterfaceC6338kf extends InterfaceC5998ab {

    /* JADX INFO: renamed from: com.beizi.fusion.kf$a */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public enum a implements InterfaceC6813za {
        VIDEO_CACHE_FAILED(32, "cache_failed"),
        VIDEO_START(MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_NATIVE_YV12_RENDER, "play_start"),
        VIDEO_PROCESS(33, "play_process"),
        VIDEO_FINISHED(MediaPlayer.MEDIA_PLAYER_OPTION_ROTATION, "play_end"),
        VIDEO_PLAY_VALID(MediaPlayer.MEDIA_PLAYER_OPTION_CLIP_HEAACV2_FIRSTPTS_PACKET, "video play valid"),
        VIDEO_ERROR(MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_DEBUG_UI_NOTIFY, "video play error"),
        VIDEO_PREPARED(MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_VIDEO_TIMESTAMP_MONOTONIC, "video prepared");


        /* JADX INFO: renamed from: a */
        private final int f24866a;

        /* JADX INFO: renamed from: b */
        private final String f24867b;

        a(int i, String str) {
            this.f24866a = i;
            this.f24867b = str;
        }

        @Override // com.beizi.fusion.InterfaceC6813za
        public int getEventCode() {
            return this.f24866a;
        }
    }

    /* JADX INFO: renamed from: a */
    void mo22566a(InterfaceC6813za interfaceC6813za, int i);

    /* JADX INFO: renamed from: b */
    void mo22567b(InterfaceC6813za interfaceC6813za, int i);

    /* JADX INFO: renamed from: c */
    void mo22568c(InterfaceC6813za interfaceC6813za);

    /* JADX INFO: renamed from: e */
    void mo22569e(InterfaceC6813za interfaceC6813za);

    /* JADX INFO: renamed from: i */
    void mo22570i(InterfaceC6813za interfaceC6813za);

    /* JADX INFO: renamed from: j */
    void mo22571j(InterfaceC6813za interfaceC6813za);
}
