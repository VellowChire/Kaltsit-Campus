package com.byazt.p482kj;

import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p717ve.InterfaceC10322vf;
import com.byazt.p729vv.EnumC10368dt;
import com.byazt.p729vv.InterfaceC10369i;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.kj.ot */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_CURRENT_DOWNLOAD_INDEX, 5})
public class C8643ot implements InterfaceC10322vf {

    /* JADX INFO: renamed from: vf */
    public EnumC10368dt f38273vf;

    public C8643ot(EnumC10368dt enumC10368dt) {
        this.f38273vf = enumC10368dt;
    }

    @Override // com.byazt.p717ve.InterfaceC10322vf
    /* JADX INFO: renamed from: vf */
    public Object mo39985vf(Map<String, JSONObject> map) {
        throw new UnsupportedOperationException();
    }

    @Override // com.byazt.p717ve.InterfaceC10322vf
    /* JADX INFO: renamed from: vf */
    public InterfaceC10369i mo39987vf() {
        return this.f38273vf;
    }

    public String toString() {
        return mo39986a();
    }

    @Override // com.byazt.p717ve.InterfaceC10322vf
    /* JADX INFO: renamed from: a */
    public String mo39986a() {
        return this.f38273vf.m50623vf();
    }
}
