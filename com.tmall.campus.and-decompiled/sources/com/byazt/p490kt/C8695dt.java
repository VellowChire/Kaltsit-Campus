package com.byazt.p490kt;

import android.os.SystemClock;
import android.text.TextUtils;
import com.byazt.hey.AbstractC8121vf;
import com.byazt.mgv.InterfaceC8936t;
import com.byazt.p271az.C7088k;
import com.byazt.p271az.C7104ox;
import com.byazt.p307co.InterfaceC7409vf;
import com.byazt.p309cr.C7415t;
import com.byazt.p399gv.C8076z;
import com.byazt.p427hz.C8192dt;
import com.byazt.p427hz.C8196w;
import com.byazt.p505ln.C8816jq;
import com.byazt.p505ln.C8832w;
import com.byazt.p575oy.C9390c;
import com.byazt.p611qp.InterfaceC9639ju;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p704uq.C10254a;
import com.byazt.p704uq.C10258mj;
import com.byazt.p704uq.C10262y;
import com.byazt.p800yx.C11023vf;
import com.byazt.p809zf.C11065a;
import com.byazt.xft.C10710vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;

/* JADX INFO: renamed from: com.byazt.kt.dt */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_SET_FORCE_DECODE_MS_GAPS, 71})
public class C8695dt implements InterfaceC7409vf {

    /* JADX INFO: renamed from: vf */
    public C10258mj f38533vf = new C10258mj();

    @Override // com.byazt.p307co.InterfaceC7409vf
    /* JADX INFO: renamed from: vf */
    public void mo31192vf(C10254a c10254a, InterfaceC8936t<C10262y, C10258mj> interfaceC8936t) {
        m40305a(c10254a, interfaceC8936t);
    }

    /* JADX INFO: renamed from: a */
    private void m40305a(C10254a c10254a, InterfaceC8936t<C10262y, C10258mj> interfaceC8936t) {
        C8196w c8196wM28724vf;
        if (c10254a == null || interfaceC8936t == null) {
            return;
        }
        this.f38533vf.m50189a(c10254a.m50152ju());
        this.f38533vf.mo50213vf(c10254a.mo50210a());
        int iM50158y = c10254a.m50158y();
        C8192dt c8192dtM50154mj = c10254a.m50154mj();
        this.f38533vf.m50200vf(true);
        if (c8192dtM50154mj == null) {
            this.f38533vf.m50188a(2);
            this.f38533vf.m50199vf("no video info");
            interfaceC8936t.mo29810vf(this.f38533vf);
            return;
        }
        String video_url = c8192dtM50154mj.getVideo_url();
        if (TextUtils.isEmpty(video_url)) {
            this.f38533vf.m50188a(2);
            this.f38533vf.m50199vf("no video url");
            interfaceC8936t.mo29810vf(this.f38533vf);
            return;
        }
        String fileHash = c8192dtM50154mj.getFileHash();
        if (TextUtils.isEmpty(fileHash)) {
            fileHash = C8832w.m41168a(video_url);
        }
        if (TextUtils.isEmpty(fileHash)) {
            this.f38533vf.m50188a(2);
            this.f38533vf.m50199vf("no video cahce filename");
            interfaceC8936t.mo29810vf(this.f38533vf);
            return;
        }
        C10710vf.m52546vf("Splash_FullLink", "加载视频素材");
        C7088k c7088kMo50210a = c10254a.mo50210a();
        if (c7088kMo50210a == null) {
            return;
        }
        boolean zM50150g = c10254a.m50150g();
        c8192dtM50154mj.setRewardVideoCachedType(1);
        if (c8192dtM50154mj.getVideoPreloadSize() == 0) {
            c8192dtM50154mj.setVideoPreloadSize(307200);
        }
        if (zM50150g) {
            c8196wM28724vf = C7104ox.m28724vf(2, c7088kMo50210a);
        } else {
            c8196wM28724vf = C7104ox.m28724vf(3, c7088kMo50210a);
        }
        c8196wM28724vf.putExtra("material_meta", c7088kMo50210a);
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (C8076z.m36216vf(c7088kMo50210a.m28133ay()).isVideoCached(c8196wM28724vf)) {
            C10262y c10262y = new C10262y(c10254a.mo50210a(), c10254a.m50152ju());
            c10262y.m50246vf(true);
            c10262y.m50241t(true);
            c10262y.mo50212vf(c10254a.mo50211vf());
            c10262y.m50233i(c10254a.mo50195t());
            interfaceC8936t.mo29807a(c10262y);
            c8196wM28724vf.setSourceType(1);
            C7415t.m31220vf(c8196wM28724vf, c7088kMo50210a, SystemClock.elapsedRealtime() - jElapsedRealtime);
            return;
        }
        if (C9390c.m44357a().m52327mj(String.valueOf(iM50158y)) && !C8816jq.m41017dt(C9390c.getContext())) {
            this.f38533vf.m50188a(2);
            this.f38533vf.m50199vf("network error");
            interfaceC8936t.mo29810vf(this.f38533vf);
        } else {
            if (c10254a.mo50210a() != null && c10254a.mo50210a().m28479vi() == 3) {
                C10262y c10262y2 = new C10262y(c10254a.mo50210a(), c10254a.m50152ju());
                c10262y2.m50246vf(true);
                c10262y2.m50241t(false);
                c10262y2.mo50212vf(c10254a.mo50211vf());
                c10262y2.m50233i(c10254a.mo50195t());
                c10262y2.m50244vf(C7104ox.m28725vf(c10254a.mo50210a()));
                interfaceC8936t.mo29807a(c10262y2);
                return;
            }
            C11023vf.m53813vf();
            m40307vf(c8196wM28724vf, c10254a, c10254a.mo50210a(), interfaceC8936t);
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m40307vf(C8196w c8196w, final C10254a c10254a, C7088k c7088k, final InterfaceC8936t<C10262y, C10258mj> interfaceC8936t) {
        if (c7088k == null || interfaceC8936t == null || c10254a == null || c8196w == null || C7104ox.m28719lg(c7088k) == null) {
            return;
        }
        C7415t.m31222vf(c8196w, new AbstractC8121vf() { // from class: com.byazt.kt.dt.1
            @Override // com.byazt.p611qp.InterfaceC9635fo.vf
            public void onVideoPreloadSuccess(InterfaceC9639ju interfaceC9639ju, int i) {
                if (interfaceC8936t != null) {
                    C10262y c10262y = new C10262y(c10254a.mo50210a(), c10254a.m50152ju());
                    c10262y.m50246vf(true);
                    c10262y.m50241t(false);
                    c10262y.m50243vf((C11065a) null);
                    c10262y.mo50212vf(c10254a.mo50211vf());
                    c10262y.m50233i(c10254a.mo50195t());
                    interfaceC8936t.mo29807a(c10262y);
                }
            }

            @Override // com.byazt.p611qp.InterfaceC9635fo.vf
            public void onVideoPreloadFail(InterfaceC9639ju interfaceC9639ju, int i, String str) {
                if (interfaceC8936t != null) {
                    C8695dt.this.f38533vf.m50188a(2);
                    C8695dt.this.f38533vf.m50199vf("preload video fail");
                    interfaceC8936t.mo29810vf(C8695dt.this.f38533vf);
                }
            }
        });
    }
}
