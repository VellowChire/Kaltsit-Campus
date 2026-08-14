package com.byazt.p482kj;

import com.byazt.p464jo.C8544i;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p729vv.EnumC10370t;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.kj.z */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_CURRENT_DOWNLOAD_INDEX, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_OPEN_RESULT})
public class C8650z extends AbstractC8632cz {
    public C8650z() {
        super(EnumC10370t.MINUS);
    }

    @Override // com.byazt.p717ve.InterfaceC10322vf
    /* JADX INFO: renamed from: vf */
    public Object mo39985vf(Map<String, JSONObject> map) {
        Object objMo39985vf;
        Object objMo39985vf2 = this.f38265vf.mo39985vf(map);
        if (objMo39985vf2 == null || (objMo39985vf = this.f38263a.mo39985vf(map)) == null) {
            return null;
        }
        return C8544i.m39398vf((Number) objMo39985vf2, (Number) objMo39985vf);
    }
}
