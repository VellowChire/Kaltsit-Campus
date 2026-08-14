package com.byazt.p533my;

import android.text.TextUtils;
import com.byazt.p505ln.C8826qa;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;

/* JADX INFO: renamed from: com.byazt.my.l */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1396, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_CHLO_COUNT})
public class C9032l {

    /* JADX INFO: renamed from: com.byazt.my.l$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 1396, 846})
    public static class vf {

        /* JADX INFO: renamed from: vf */
        public static C9032l f40153vf = new C9032l();
    }

    /* JADX INFO: renamed from: vf */
    public static C9032l m42428vf() {
        return vf.f40153vf;
    }

    private C9032l() {
    }

    /* JADX INFO: renamed from: vf */
    public void m42430vf(String str, String str2, String str3) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        String.format("sdk:%s.%s:", str, str2);
    }

    /* JADX INFO: renamed from: a */
    public void m42429a(String str, String str2, String str3) {
        String str4;
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            str4 = String.format("sdk:%s.%s:", str, str2);
        } else {
            str4 = "";
        }
        C8826qa.m41125dt("[TTDownloaderLogger]", str4 + str3);
    }
}
