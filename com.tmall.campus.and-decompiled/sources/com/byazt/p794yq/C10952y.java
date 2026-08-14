package com.byazt.p794yq;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import com.byazt.p343ed.C7622dt;
import com.byazt.p343ed.C7623t;
import com.byazt.p376ft.InterfaceC7881w;
import com.byazt.p575oy.C9390c;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;

/* JADX INFO: renamed from: com.byazt.yq.y */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 737, MediaPlayer.MEDIA_PLAYER_OPTION_LOOP_START_TIME})
public class C10952y implements InterfaceC7881w {

    /* JADX INFO: renamed from: vf */
    public static final C10952y f50045vf = new C10952y();

    /* JADX INFO: renamed from: a */
    public volatile SQLiteDatabase f50046a;

    @Override // com.byazt.p376ft.InterfaceC7881w
    /* JADX INFO: renamed from: t */
    public String mo34840t() {
        return null;
    }

    @Override // com.byazt.p376ft.InterfaceC7881w
    /* JADX INFO: renamed from: w */
    public String mo34843w() {
        return null;
    }

    @Override // com.byazt.p376ft.InterfaceC7881w
    /* JADX INFO: renamed from: vf */
    public SQLiteDatabase mo34841vf(Context context) {
        if (this.f50046a == null) {
            synchronized (C10952y.class) {
                try {
                    if (this.f50046a == null) {
                        C7622dt c7622dtM33000vf = C7623t.m33008vf(C9390c.getContext()).m33000vf();
                        c7622dtM33000vf.m33006vf();
                        this.f50046a = c7622dtM33000vf.m33002a();
                    }
                } finally {
                }
            }
        }
        return this.f50046a;
    }

    @Override // com.byazt.p376ft.InterfaceC7881w
    /* JADX INFO: renamed from: vf */
    public String mo34842vf() {
        return "loghighpriority";
    }

    @Override // com.byazt.p376ft.InterfaceC7881w
    /* JADX INFO: renamed from: a */
    public String mo34837a() {
        return "adevent";
    }

    @Override // com.byazt.p376ft.InterfaceC7881w
    /* JADX INFO: renamed from: dt */
    public String mo34838dt() {
        return "logstats";
    }

    @Override // com.byazt.p376ft.InterfaceC7881w
    /* JADX INFO: renamed from: i */
    public String mo34839i() {
        return "logstatsbatch";
    }
}
