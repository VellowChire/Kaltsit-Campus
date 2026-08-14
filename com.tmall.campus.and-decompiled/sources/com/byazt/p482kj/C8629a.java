package com.byazt.p482kj;

import com.byazt.p578pa.C9437a;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p729vv.EnumC10370t;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.kj.a */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_CURRENT_DOWNLOAD_INDEX, 63})
public class C8629a extends AbstractC8632cz {
    public C8629a() {
        super(EnumC10370t.DOUBLE_AMP);
    }

    @Override // com.byazt.p717ve.InterfaceC10322vf
    /* JADX INFO: renamed from: vf */
    public Object mo39985vf(Map<String, JSONObject> map) {
        return Boolean.valueOf(C9437a.m45086vf(this.f38265vf.mo39985vf(map)) && C9437a.m45086vf(this.f38263a.mo39985vf(map)));
    }

    @Override // com.byazt.p482kj.AbstractC8632cz
    public String toString() {
        return mo39986a();
    }
}
