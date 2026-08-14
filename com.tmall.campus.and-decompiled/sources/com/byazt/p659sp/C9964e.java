package com.byazt.p659sp;

import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import com.byazt.p286bp.InterfaceC7262a;
import com.byazt.p659sp.C9976pw;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;

/* JADX INFO: renamed from: com.byazt.sp.e */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 4, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_INIT_MTU})
public final class C9964e extends AbstractC9978t<InterfaceC7262a> {
    public C9964e() {
        super("com.samsung.android.deviceidservice");
    }

    @Override // com.byazt.p659sp.AbstractC9978t
    /* JADX INFO: renamed from: vf */
    public C9976pw.a<InterfaceC7262a, String> mo48109vf() {
        return new C9976pw.a<InterfaceC7262a, String>() { // from class: com.byazt.sp.e.1
            @Override // com.byazt.p659sp.C9976pw.a
            /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
            public InterfaceC7262a mo48103a(IBinder iBinder) {
                return InterfaceC7262a.vf.m30073vf(iBinder);
            }

            @Override // com.byazt.p659sp.C9976pw.a
            /* JADX INFO: renamed from: vf, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public String mo48105vf(InterfaceC7262a interfaceC7262a) throws Exception {
                return interfaceC7262a.mo30071vf();
            }
        };
    }

    @Override // com.byazt.p659sp.AbstractC9978t
    /* JADX INFO: renamed from: vf */
    public Intent mo48108vf(Context context) {
        Intent intent = new Intent();
        intent.setClassName("com.samsung.android.deviceidservice", "com.samsung.android.deviceidservice.DeviceIdService");
        return intent;
    }
}
