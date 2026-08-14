package com.byazt.p482kj;

import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p717ve.InterfaceC10322vf;
import com.byazt.p729vv.EnumC10372w;
import com.byazt.p729vv.InterfaceC10369i;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.taobao.android.dinamicx.bindingx.DXBindingXConstant;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.kj.c */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_CURRENT_DOWNLOAD_INDEX, 527})
public class C8630c implements InterfaceC10322vf {

    /* JADX INFO: renamed from: vf */
    public final String f38261vf;

    public C8630c(String str) {
        this.f38261vf = str;
    }

    @Override // com.byazt.p717ve.InterfaceC10322vf
    /* JADX INFO: renamed from: vf */
    public Object mo39985vf(Map<String, JSONObject> map) {
        return this.f38261vf;
    }

    @Override // com.byazt.p717ve.InterfaceC10322vf
    /* JADX INFO: renamed from: vf */
    public InterfaceC10369i mo39987vf() {
        return EnumC10372w.STRING;
    }

    @Override // com.byazt.p717ve.InterfaceC10322vf
    /* JADX INFO: renamed from: a */
    public String mo39986a() {
        return DXBindingXConstant.SINGLE_QUOTE + this.f38261vf + DXBindingXConstant.SINGLE_QUOTE;
    }

    public String toString() {
        return mo39986a();
    }
}
