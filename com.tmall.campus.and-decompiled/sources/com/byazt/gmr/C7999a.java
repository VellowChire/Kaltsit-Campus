package com.byazt.gmr;

import android.content.Context;
import com.byazt.p271az.C7081h;
import com.byazt.p587pl.C9488fo;
import com.byazt.p608qk.InterfaceC9607vf;
import com.byazt.p632rn.C9785vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p753wt.C10552vf;
import com.byazt.p806zc.C11053t;
import com.byazt.uwb.InterfaceC10279g;
import com.byazt.wuu.C10556t;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: renamed from: com.byazt.gmr.a */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_AE_SRC_PEAK, 63})
public class C7999a implements InterfaceC9607vf {

    /* JADX INFO: renamed from: a */
    public Context f34523a;

    /* JADX INFO: renamed from: dt */
    public InterfaceC9607vf f34524dt;

    /* JADX INFO: renamed from: i */
    public C10552vf f34525i;

    /* JADX INFO: renamed from: t */
    public String f34526t;

    /* JADX INFO: renamed from: vf */
    public InterfaceC10279g f34527vf;

    /* JADX INFO: renamed from: w */
    public Map<String, Object> f34528w;

    public C7999a(InterfaceC9607vf interfaceC9607vf, Context context, InterfaceC10279g interfaceC10279g, String str, Map<String, Object> map, C10552vf c10552vf) {
        this.f34524dt = interfaceC9607vf;
        this.f34523a = context;
        this.f34527vf = interfaceC10279g;
        this.f34526t = str;
        this.f34525i = c10552vf;
        this.f34528w = map;
    }

    @Override // com.byazt.p608qk.InterfaceC9607vf
    /* JADX INFO: renamed from: vf */
    public boolean mo35721vf(final Map<String, Object> map) {
        C7081h c7081hMo28407tn;
        if (this.f34527vf.mo28235i() == 9 && Objects.equals(this.f34528w.get("saas_status_while_click"), 2)) {
            c7081hMo28407tn = this.f34527vf.mo28115D_() != null ? this.f34527vf.mo28115D_().m29015a() : null;
        } else {
            c7081hMo28407tn = this.f34527vf.mo28407tn();
        }
        if (!C11053t.m53964vf(c7081hMo28407tn, false)) {
            InterfaceC9607vf interfaceC9607vf = this.f34524dt;
            return interfaceC9607vf != null && interfaceC9607vf.mo35721vf(map);
        }
        if (C9488fo.m45368i(C10556t.m51574vf(this.f34527vf, this.f34528w))) {
            InterfaceC9607vf interfaceC9607vf2 = this.f34524dt;
            return interfaceC9607vf2 != null && interfaceC9607vf2.mo35721vf(map);
        }
        if (C9488fo.m45366dt(C10556t.m51574vf(this.f34527vf, this.f34528w))) {
            InterfaceC9607vf interfaceC9607vf3 = this.f34524dt;
            return interfaceC9607vf3 != null && interfaceC9607vf3.mo35721vf(map);
        }
        new C11053t(this.f34527vf, c7081hMo28407tn, this.f34523a, this.f34528w).m53967vf(this.f34526t).m53966vf(new C11053t.vf() { // from class: com.byazt.gmr.a.1
            @Override // com.byazt.p806zc.C11053t.vf
            /* JADX INFO: renamed from: vf */
            public void mo35722vf() {
                if (C7999a.this.f34524dt.mo35721vf(map)) {
                    return;
                }
                C7999a.this.f34525i.m51537vf(C7999a.this.f34528w, (C9785vf) null);
            }
        });
        return true;
    }
}
