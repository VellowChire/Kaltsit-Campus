package com.byazt.p482kj;

import com.byazt.p464jo.C8543dt;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p729vv.EnumC10370t;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.kj.i */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_CURRENT_DOWNLOAD_INDEX, 73})
public class C8637i extends AbstractC8632cz {
    public C8637i() {
        super(EnumC10370t.GT_EQ);
    }

    @Override // com.byazt.p717ve.InterfaceC10322vf
    /* JADX INFO: renamed from: vf */
    public Object mo39985vf(Map<String, JSONObject> map) {
        Object objMo39985vf;
        if (this.f38265vf.mo39985vf(map) == null || (objMo39985vf = this.f38263a.mo39985vf(map)) == null) {
            return null;
        }
        return Boolean.valueOf(!((Boolean) C8543dt.m39393vf(r0, (Number) objMo39985vf)).booleanValue());
    }
}
