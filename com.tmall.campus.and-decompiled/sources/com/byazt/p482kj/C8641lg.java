package com.byazt.p482kj;

import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p717ve.InterfaceC10322vf;
import com.byazt.p729vv.EnumC10372w;
import com.byazt.p729vv.InterfaceC10369i;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.kj.lg */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_CURRENT_DOWNLOAD_INDEX, 68})
public class C8641lg implements InterfaceC10322vf {

    /* JADX INFO: renamed from: vf */
    public Number f38271vf;

    public C8641lg(String str) {
        if (str.indexOf(46) >= 0) {
            Float fValueOf = Float.valueOf(str);
            this.f38271vf = fValueOf;
            if (Float.isInfinite(fValueOf.floatValue())) {
                this.f38271vf = Double.valueOf(str);
                return;
            }
            return;
        }
        try {
            this.f38271vf = Integer.valueOf(str);
        } catch (NumberFormatException unused) {
            this.f38271vf = Long.valueOf(str);
        }
    }

    @Override // com.byazt.p717ve.InterfaceC10322vf
    /* JADX INFO: renamed from: vf */
    public Object mo39985vf(Map<String, JSONObject> map) {
        return this.f38271vf;
    }

    @Override // com.byazt.p717ve.InterfaceC10322vf
    /* JADX INFO: renamed from: vf */
    public InterfaceC10369i mo39987vf() {
        return EnumC10372w.NUMBER;
    }

    @Override // com.byazt.p717ve.InterfaceC10322vf
    /* JADX INFO: renamed from: a */
    public String mo39986a() {
        return this.f38271vf.toString();
    }

    public String toString() {
        return mo39986a();
    }
}
