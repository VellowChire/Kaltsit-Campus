package com.byazt.p348ek;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.byazt.p545nl.C9151a;
import com.byazt.p581pe.C9454y;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;

/* JADX INFO: renamed from: com.byazt.ek.y */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_PAD_HELLO, MediaPlayer.MEDIA_PLAYER_OPTION_LOOP_START_TIME})
public final class C7644y {

    /* JADX INFO: renamed from: vf */
    public SharedPreferences f32573vf;

    public C7644y(Context context) {
        this.f32573vf = C9151a.m42942a(context, "npth", 0);
    }

    /* JADX INFO: renamed from: vf */
    public void m33122vf(String str) {
        this.f32573vf.edit().putString("device_id", str).apply();
    }

    /* JADX INFO: renamed from: vf */
    public String m33121vf() {
        String strM33117i = C9454y.m45125vf().m33117i();
        return (TextUtils.isEmpty(strM33117i) || "0".equals(strM33117i)) ? this.f32573vf.getString("device_id", "0") : strM33117i;
    }
}
