package com.byazt.p482kj;

import com.byazt.p464jo.C8542a;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p729vv.EnumC10370t;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.kj.h */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_CURRENT_DOWNLOAD_INDEX, 417})
public class C8636h extends AbstractC8632cz {
    public C8636h() {
        super(EnumC10370t.NOT_EQ);
    }

    @Override // com.byazt.p717ve.InterfaceC10322vf
    /* JADX INFO: renamed from: vf */
    public Object mo39985vf(Map<String, JSONObject> map) {
        Object objMo39985vf = this.f38265vf.mo39985vf(map);
        Object objMo39985vf2 = this.f38263a.mo39985vf(map);
        if (objMo39985vf == null && objMo39985vf2 == null) {
            return Boolean.FALSE;
        }
        if (objMo39985vf == null && objMo39985vf2 != null) {
            return Boolean.TRUE;
        }
        if (objMo39985vf != null && objMo39985vf2 == null) {
            return Boolean.TRUE;
        }
        if ((objMo39985vf instanceof Number) && (objMo39985vf2 instanceof Number)) {
            return Boolean.valueOf(!C8542a.m39388vf((Number) objMo39985vf, (Number) objMo39985vf2));
        }
        return Boolean.valueOf(!objMo39985vf.equals(objMo39985vf2));
    }
}
