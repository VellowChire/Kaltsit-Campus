package com.byazt.p490kt;

import android.text.TextUtils;
import com.byazt.mgv.InterfaceC8933a;
import com.byazt.p271az.C7058a;
import com.byazt.p271az.C7118vf;
import com.byazt.p575oy.C9390c;
import com.byazt.p575oy.InterfaceC9408p;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p704uq.C10257i;
import com.byazt.p704uq.C10258mj;
import com.byazt.p704uq.C10261w;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;

/* JADX INFO: renamed from: com.byazt.kt.t */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_SET_FORCE_DECODE_MS_GAPS, 15})
public class C8696t {

    /* JADX INFO: renamed from: vf */
    public C10258mj f38539vf = new C10258mj();

    /* JADX INFO: renamed from: t */
    public int f38538t = 3;

    /* JADX INFO: renamed from: a */
    public final InterfaceC9408p f38537a = C9390c.m44358vf();

    /* JADX INFO: renamed from: vf */
    public void m40309vf(final C10257i c10257i, final InterfaceC8933a<C10261w, C10258mj> interfaceC8933a) {
        if (this.f38537a == null || c10257i == null) {
            return;
        }
        this.f38539vf.m50189a(false);
        this.f38537a.mo44458vf(c10257i.m50184dt(), c10257i.m50185i(), this.f38538t, new InterfaceC9408p.a() { // from class: com.byazt.kt.t.1
            @Override // com.byazt.p575oy.InterfaceC9408p.a
            /* JADX INFO: renamed from: vf */
            public void mo38803vf(int i, String str, C7058a c7058a) {
                C8696t.this.f38539vf.m50188a(i);
                C8696t.this.f38539vf.m50196t(c7058a != null ? c7058a.m27563t() : 0);
                if (TextUtils.isEmpty(str)) {
                    str = "load ad error";
                }
                C8696t.this.f38539vf.m50199vf(str);
                interfaceC8933a.mo29806vf(C8696t.this.f38539vf);
            }

            @Override // com.byazt.p575oy.InterfaceC9408p.a
            /* JADX INFO: renamed from: vf */
            public void mo38804vf(C7118vf c7118vf, C7058a c7058a) {
                if (c7118vf == null || c7118vf.m28914a() == null) {
                    C8696t.this.f38539vf.m50188a(1);
                    C8696t.this.f38539vf.m50199vf("no ad or material");
                    interfaceC8933a.mo29806vf(C8696t.this.f38539vf);
                    return;
                }
                C10261w c10261w = new C10261w(c7118vf, false);
                c10261w.m50214a(c7058a.m27559g());
                c10261w.m50221t(c7058a.m27558fo());
                c10261w.m50216dt(c7058a.m27575z());
                c10261w.m50218i(c7058a.m27561l());
                c10261w.mo50212vf(c10257i.mo50211vf());
                c10261w.mo50197vf(c10257i.mo50195t());
                interfaceC8933a.mo29804a(c10261w);
            }
        });
    }
}
