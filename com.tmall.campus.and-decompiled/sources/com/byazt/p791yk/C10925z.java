package com.byazt.p791yk;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import com.byazt.p376ft.InterfaceC7881w;
import com.byazt.p483kk.C8651a;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p820zq.C11176w;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;

/* JADX INFO: renamed from: com.byazt.yk.z */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1012, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_OPEN_RESULT})
public class C10925z implements InterfaceC7881w {

    /* JADX INFO: renamed from: vf */
    public static final C10925z f49734vf = new C10925z();

    /* JADX INFO: renamed from: a */
    public volatile SQLiteDatabase f49735a;

    @Override // com.byazt.p376ft.InterfaceC7881w
    /* JADX INFO: renamed from: dt */
    public String mo34838dt() {
        return null;
    }

    @Override // com.byazt.p376ft.InterfaceC7881w
    /* JADX INFO: renamed from: i */
    public String mo34839i() {
        return null;
    }

    @Override // com.byazt.p376ft.InterfaceC7881w
    /* JADX INFO: renamed from: vf */
    public String mo34842vf() {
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
        if (this.f49735a == null) {
            synchronized (this) {
                try {
                    if (this.f49735a == null) {
                        this.f49735a = C11176w.m54846vf(context).m54842vf().m54845vf();
                        C8651a.m40008vf("---------------DB CREATE  SUCCESS new------------");
                    }
                } finally {
                }
            }
        }
        return this.f49735a;
    }

    @Override // com.byazt.p376ft.InterfaceC7881w
    /* JADX INFO: renamed from: a */
    public String mo34837a() {
        return "adevent";
    }

    @Override // com.byazt.p376ft.InterfaceC7881w
    /* JADX INFO: renamed from: t */
    public String mo34840t() {
        return "adevent_applog";
    }
}
