package com.byazt.p482kj;

import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p717ve.InterfaceC10321a;
import com.byazt.p717ve.InterfaceC10322vf;
import com.byazt.p729vv.EnumC10372w;
import com.byazt.p729vv.InterfaceC10369i;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.Map;
import mtopsdk.common.util.SymbolExpUtil;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.kj.tn */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_CURRENT_DOWNLOAD_INDEX, 86})
public class C8646tn implements InterfaceC10321a {

    /* JADX INFO: renamed from: a */
    public InterfaceC10322vf f38275a;

    /* JADX INFO: renamed from: t */
    public InterfaceC10322vf f38276t;

    /* JADX INFO: renamed from: vf */
    public InterfaceC10322vf f38277vf;

    @Override // com.byazt.p717ve.InterfaceC10322vf
    /* JADX INFO: renamed from: vf */
    public Object mo39985vf(Map<String, JSONObject> map) {
        Object objMo39985vf = this.f38277vf.mo39985vf(map);
        if (objMo39985vf == null) {
            return null;
        }
        if (((Boolean) objMo39985vf).booleanValue()) {
            return this.f38275a.mo39985vf(map);
        }
        return this.f38276t.mo39985vf(map);
    }

    @Override // com.byazt.p717ve.InterfaceC10322vf
    /* JADX INFO: renamed from: vf */
    public InterfaceC10369i mo39987vf() {
        return EnumC10372w.OPERATOR_RESULT;
    }

    @Override // com.byazt.p717ve.InterfaceC10321a
    /* JADX INFO: renamed from: vf */
    public void mo39998vf(InterfaceC10322vf interfaceC10322vf) {
        this.f38277vf = interfaceC10322vf;
    }

    @Override // com.byazt.p717ve.InterfaceC10321a
    /* JADX INFO: renamed from: a */
    public void mo39996a(InterfaceC10322vf interfaceC10322vf) {
        this.f38275a = interfaceC10322vf;
    }

    @Override // com.byazt.p717ve.InterfaceC10321a
    /* JADX INFO: renamed from: t */
    public void mo39997t(InterfaceC10322vf interfaceC10322vf) {
        this.f38276t = interfaceC10322vf;
    }

    @Override // com.byazt.p717ve.InterfaceC10322vf
    /* JADX INFO: renamed from: a */
    public String mo39986a() {
        return this.f38277vf.mo39986a() + "?" + this.f38275a.mo39986a() + SymbolExpUtil.SYMBOL_COLON + this.f38276t.mo39986a();
    }

    public String toString() {
        return mo39986a();
    }
}
