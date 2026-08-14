package com.byazt.p685tt;

import android.content.Context;
import android.text.TextUtils;
import com.byazt.p291bw.C7303vf;
import com.byazt.p299cf.InterfaceC7338i;
import com.byazt.p315cx.C7453l;
import com.byazt.p507lq.InterfaceC8848a;
import com.byazt.p672td.C10105a;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p786yd.C10885vf;
import com.byazt.qrv.C9658mj;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.HashMap;

/* JADX INFO: renamed from: com.byazt.tt.t */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_LIVE_AVPH_STREAM_INFO, 15})
public class C10153t implements InterfaceC7338i {

    /* JADX INFO: renamed from: a */
    public C10885vf f45890a;

    /* JADX INFO: renamed from: dt */
    public C10154vf f45891dt;

    /* JADX INFO: renamed from: t */
    public C9658mj f45892t;

    /* JADX INFO: renamed from: vf */
    public C7453l f45893vf;

    public C10153t(Context context, C10885vf c10885vf, C9658mj c9658mj) {
        this.f45890a = c10885vf;
        if (c10885vf != null) {
            this.f45893vf = new C7453l(context);
            this.f45892t = c9658mj;
        }
    }

    @Override // com.byazt.p299cf.InterfaceC7338i
    /* JADX INFO: renamed from: vf */
    public void mo27501vf() {
        HashMap map = new HashMap();
        String strMo28817ju = this.f45890a.mo28817ju();
        if (!TextUtils.isEmpty(strMo28817ju)) {
            map.put("gdt", strMo28817ju);
        }
        this.f45893vf.m31513vf(new C10105a(7, this.f45890a.m53107n(), this.f45890a.m34116s()), new InterfaceC8848a() { // from class: com.byazt.tt.t.1
            @Override // com.byazt.p507lq.InterfaceC8848a
            /* JADX INFO: renamed from: vf */
            public void mo41210vf(C7303vf c7303vf) {
                if (c7303vf == null || C10153t.this.f45892t == null) {
                    return;
                }
                C10153t.this.f45892t.mo36139vf(c7303vf.f30746vf, c7303vf.f30742a);
            }

            @Override // com.byazt.p507lq.InterfaceC8848a
            /* JADX INFO: renamed from: vf */
            public void mo41209vf() {
                if (C10153t.this.f45892t != null) {
                    if (C10153t.this.f45891dt == null) {
                        C10153t c10153t = C10153t.this;
                        c10153t.f45891dt = new C10154vf(c10153t.f45893vf);
                    }
                    C10153t.this.f45892t.mo36140vf(C10153t.this.f45891dt);
                }
            }

            @Override // com.byazt.p507lq.InterfaceC8848a
            /* JADX INFO: renamed from: a */
            public void mo41208a() {
                if (C10153t.this.f45892t != null) {
                    C10153t.this.f45892t.mo36138vf();
                    if (C10153t.this.f45891dt == null) {
                        C10153t c10153t = C10153t.this;
                        c10153t.f45891dt = new C10154vf(c10153t.f45893vf);
                    }
                    C10153t.this.f45892t.mo36137a(C10153t.this.f45891dt);
                }
            }
        });
    }
}
