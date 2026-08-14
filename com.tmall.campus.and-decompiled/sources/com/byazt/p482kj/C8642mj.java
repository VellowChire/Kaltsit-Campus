package com.byazt.p482kj;

import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p717ve.InterfaceC10322vf;
import com.byazt.p729vv.EnumC10372w;
import com.byazt.p729vv.InterfaceC10369i;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.kj.mj */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_CURRENT_DOWNLOAD_INDEX, 120})
public class C8642mj implements InterfaceC10322vf {

    /* JADX INFO: renamed from: vf */
    public final Object f38272vf;

    public C8642mj(String str) {
        if (str.equalsIgnoreCase("true")) {
            this.f38272vf = Boolean.TRUE;
        } else if (str.equalsIgnoreCase("false")) {
            this.f38272vf = Boolean.FALSE;
        } else {
            if (str.equalsIgnoreCase("null")) {
                this.f38272vf = null;
                return;
            }
            throw new IllegalArgumentException();
        }
    }

    @Override // com.byazt.p717ve.InterfaceC10322vf
    /* JADX INFO: renamed from: vf */
    public Object mo39985vf(Map<String, JSONObject> map) {
        return this.f38272vf;
    }

    @Override // com.byazt.p717ve.InterfaceC10322vf
    /* JADX INFO: renamed from: vf */
    public InterfaceC10369i mo39987vf() {
        return EnumC10372w.CONSTANT;
    }

    public String toString() {
        return "KeywordNode [keywordValue=" + this.f38272vf + "]";
    }

    @Override // com.byazt.p717ve.InterfaceC10322vf
    /* JADX INFO: renamed from: a */
    public String mo39986a() {
        Object obj = this.f38272vf;
        if (obj != null) {
            return obj.toString();
        }
        return "NULL";
    }
}
