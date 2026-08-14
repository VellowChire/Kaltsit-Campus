package com.byazt.p482kj;

import com.byazt.p464jo.C8549y;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p729vv.EnumC10370t;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.kj.jq */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_CURRENT_DOWNLOAD_INDEX, 181})
public class C8638jq extends AbstractC8632cz {

    /* JADX INFO: renamed from: dt */
    public static final ThreadLocal<StringBuilder> f38270dt = new ThreadLocal<StringBuilder>() { // from class: com.byazt.kj.jq.1
        @Override // java.lang.ThreadLocal
        /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
        public StringBuilder initialValue() {
            return new StringBuilder();
        }
    };

    public C8638jq() {
        super(EnumC10370t.PLUS);
    }

    @Override // com.byazt.p717ve.InterfaceC10322vf
    /* JADX INFO: renamed from: vf */
    public Object mo39985vf(Map<String, JSONObject> map) {
        Object objMo39985vf;
        Object objMo39985vf2 = this.f38265vf.mo39985vf(map);
        if (objMo39985vf2 == null || (objMo39985vf = this.f38263a.mo39985vf(map)) == null) {
            return null;
        }
        if ((objMo39985vf2 instanceof String) || (objMo39985vf instanceof String)) {
            StringBuilder sb = f38270dt.get();
            sb.append(objMo39985vf2);
            sb.append(objMo39985vf);
            String string = sb.toString();
            sb.setLength(0);
            return string;
        }
        return C8549y.m39423vf((Number) objMo39985vf2, (Number) objMo39985vf);
    }
}
