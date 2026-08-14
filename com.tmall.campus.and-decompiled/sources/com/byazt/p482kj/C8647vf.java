package com.byazt.p482kj;

import com.byazt.p464jo.C8547vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p729vv.EnumC10370t;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.kj.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_CURRENT_DOWNLOAD_INDEX, 16})
public class C8647vf extends AbstractC8632cz {
    public C8647vf() {
        super(EnumC10370t.DIVISION);
    }

    @Override // com.byazt.p717ve.InterfaceC10322vf
    /* JADX INFO: renamed from: vf */
    public Object mo39985vf(Map<String, JSONObject> map) {
        Object objMo39985vf;
        Object objMo39985vf2 = this.f38265vf.mo39985vf(map);
        if (objMo39985vf2 == null || (objMo39985vf = this.f38263a.mo39985vf(map)) == null) {
            return null;
        }
        return C8547vf.m39413vf((Number) objMo39985vf2, (Number) objMo39985vf);
    }
}
