package com.byazt.p659sp;

import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import com.byazt.kun.InterfaceC8702a;
import com.byazt.p505ln.C8826qa;
import com.byazt.p659sp.C9976pw;
import com.byazt.p659sp.InterfaceC9962cz;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;

/* JADX INFO: renamed from: com.byazt.sp.l */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 4, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_CHLO_COUNT})
public class C9971l extends AbstractC9978t<InterfaceC8702a> {

    /* JADX INFO: renamed from: a */
    public final BinderC9984z f44859a;

    /* JADX INFO: renamed from: vf */
    public final BinderC9965fo f44860vf;

    @Override // com.byazt.p659sp.AbstractC9978t, com.byazt.p659sp.InterfaceC9962cz
    /* JADX INFO: renamed from: a */
    public /* bridge */ /* synthetic */ boolean mo48100a(Context context) {
        return super.mo48100a(context);
    }

    public C9971l() {
        super("com.hihonor.id");
        this.f44860vf = new BinderC9965fo();
        this.f44859a = new BinderC9984z();
    }

    @Override // com.byazt.p659sp.AbstractC9978t
    /* JADX INFO: renamed from: vf */
    public C9976pw.a<InterfaceC8702a, String> mo48109vf() {
        return new C9976pw.a<InterfaceC8702a, String>() { // from class: com.byazt.sp.l.1
            @Override // com.byazt.p659sp.C9976pw.a
            /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
            public InterfaceC8702a mo48103a(IBinder iBinder) {
                return InterfaceC8702a.vf.m40343vf(iBinder);
            }

            @Override // com.byazt.p659sp.C9976pw.a
            /* JADX INFO: renamed from: vf, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public String mo48105vf(InterfaceC8702a interfaceC8702a) throws Exception {
                if (interfaceC8702a == null) {
                    C8826qa.m41125dt("honor# ", "service is null");
                    return null;
                }
                interfaceC8702a.mo40341vf(C9971l.this.f44860vf);
                interfaceC8702a.mo40339a(C9971l.this.f44859a);
                return "";
            }
        };
    }

    @Override // com.byazt.p659sp.AbstractC9978t
    /* JADX INFO: renamed from: vf */
    public Intent mo48108vf(Context context) {
        Intent intent = new Intent();
        intent.setAction("com.hihonor.id.HnOaIdService");
        intent.setPackage("com.hihonor.id");
        return intent;
    }

    @Override // com.byazt.p659sp.AbstractC9978t, com.byazt.p659sp.InterfaceC9962cz
    /* JADX INFO: renamed from: t */
    public InterfaceC9962cz.vf mo48101t(Context context) {
        new C9976pw(context, mo48108vf(context), mo48109vf()).m48140vf();
        InterfaceC9962cz.vf vfVar = new InterfaceC9962cz.vf();
        vfVar.f44846a = this.f44860vf.m48111vf();
        vfVar.f44847t = this.f44859a.m48167vf();
        return vfVar;
    }
}
