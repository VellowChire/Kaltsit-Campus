package com.beizi.fusion;

import android.view.View;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;

/* JADX INFO: renamed from: com.beizi.fusion.z9 */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public interface InterfaceC6812z9 extends InterfaceC5998ab {

    /* JADX INFO: renamed from: com.beizi.fusion.z9$a */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public enum a implements InterfaceC6813za {
        AD_CLICK(502, "ad_click"),
        DOWNLOAD_START(510, "download_start"),
        DOWNLOAD_PAUSE(511, "download_pause"),
        DOWNLOAD_CONTINUE(512, "download_continue"),
        DOWNLOAD_COMPLETE(513, "download_complete"),
        DOWNLOAD_FAILED(MediaPlayer.MEDIA_PLAYER_OPTION_TCP_FAST_OPEN_SUCCESS, "download_failed"),
        INSTALL_START(MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_EXPIRED_LICENSE, "install_start"),
        INSTALL_COMPLETE(MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_SEEK_EXACT, "install_complete"),
        APP_LAUNCHED(MediaPlayer.MEDIA_PLAYER_OPTION_FILE_FORMAT, "app_launched"),
        INVOKE_DEEPLINK(MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_CURRENT_DOWNLOAD_INDEX, "start_deeplink"),
        DEEPLINK_INVOKE_SUCCESS(MediaPlayer.MEDIA_PLAYER_OPTION_SIDX_INFOS, "deeplink_success"),
        DEEPLINK_INVOKE_ASSUME_SUCCESS(525, "deeplink_assume_success"),
        DEEPLINK_INVOKE_FAILED(MediaPlayer.MEDIA_PLAYER_OPTION_SIDX_VIDEO_WINDOW_SIZE, "deeplink_failed"),
        DEEPLINK_INVOKE_ASSUME_REFUSE(526, "deeplink_refuse"),
        APP_NOT_INSTALLED(MediaPlayer.MEDIA_PLAYER_OPTION_SIDX_AUDIO_WINDOW_SIZE, "app_not_installed"),
        APP_INSTALLED(524, "app_installed"),
        AD_CLOSE(MediaPlayer.MEDIA_PLAYER_OPTION_DEMUXER_VIDEO_STACK_SIZE, "ad_closed"),
        REWARD_PRIMARY_CLOSE(84, "reward_close"),
        REWARD_TO_PRIVILEGE(85, "reward_to_privilege"),
        REWARD_TO_RETAIN(86, "reward_to_retain"),
        REWARD_TO_END_CARD(87, "reward_to_end_card"),
        COMPLAIN_CONFIRM(900, "complain_confirm");


        /* JADX INFO: renamed from: a */
        private final int f27997a;

        /* JADX INFO: renamed from: b */
        private final String f27998b;

        a(int i, String str) {
            this.f27997a = i;
            this.f27998b = str;
        }

        @Override // com.beizi.fusion.InterfaceC6813za
        public int getEventCode() {
            return this.f27997a;
        }
    }

    /* JADX INFO: renamed from: a */
    void mo26224a(a aVar);

    /* JADX INFO: renamed from: a */
    void mo26225a(InterfaceC6813za interfaceC6813za, View view);

    /* JADX INFO: renamed from: d */
    void mo26226d(InterfaceC6813za interfaceC6813za);

    /* JADX INFO: renamed from: f */
    void mo26227f(InterfaceC6813za interfaceC6813za);
}
