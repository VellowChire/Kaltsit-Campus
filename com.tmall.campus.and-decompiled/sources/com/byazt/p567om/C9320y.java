package com.byazt.p567om;

import com.byazt.evl.C7715vf;
import com.byazt.ezw.AbstractC7729dt;
import com.byazt.p423hv.C8169t;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.bykv.p828vk.openvk.api.proto.PluginValueSet;
import java.util.HashMap;

/* JADX INFO: renamed from: com.byazt.om.y */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_DECODER_STALL_THRESHOLD, MediaPlayer.MEDIA_PLAYER_OPTION_LOOP_START_TIME})
public class C9320y extends AbstractC7729dt {

    /* JADX INFO: renamed from: vf */
    public C8169t f41296vf;

    public C9320y(C8169t c8169t) {
        this.f41296vf = c8169t;
    }

    public PluginValueSet values() {
        C7715vf c7715vfM33669vf = C7715vf.m33669vf();
        C8169t c8169t = this.f41296vf;
        c7715vfM33669vf.m33677vf(8468, c8169t != null ? c8169t.m36998vf() : new HashMap<>());
        C8169t c8169t2 = this.f41296vf;
        c7715vfM33669vf.m33676vf(8469, c8169t2 != null ? c8169t2.m36995i() : 0);
        C8169t c8169t3 = this.f41296vf;
        c7715vfM33669vf.m33678vf(8470, c8169t3 != null ? c8169t3.m36997t() : "");
        C8169t c8169t4 = this.f41296vf;
        c7715vfM33669vf.m33678vf(8471, c8169t4 != null ? c8169t4.m36994dt() : "");
        C8169t c8169t5 = this.f41296vf;
        c7715vfM33669vf.m33678vf(8472, c8169t5 != null ? c8169t5.m36993a() : "");
        C8169t c8169t6 = this.f41296vf;
        c7715vfM33669vf.m33678vf(8473, c8169t6 != null ? c8169t6.m36999w() : "");
        C8169t c8169t7 = this.f41296vf;
        c7715vfM33669vf.m33678vf(8474, c8169t7 != null ? c8169t7.m36996mj() : "");
        return c7715vfM33669vf.m33673a();
    }

    @Override // com.byazt.ezw.AbstractC7729dt
    public <T> T applyFunction(int i, PluginValueSet pluginValueSet, Class<T> cls) {
        if (i == -99999986) {
            return (T) values().sparseArray();
        }
        return null;
    }
}
