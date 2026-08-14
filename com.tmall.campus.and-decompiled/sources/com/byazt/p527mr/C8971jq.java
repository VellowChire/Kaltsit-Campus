package com.byazt.p527mr;

import android.graphics.Path;
import com.byazt.p320dd.AbstractC7487t;
import com.byazt.p433if.C8318y;
import com.byazt.p448iu.C8430cz;
import com.byazt.p448iu.C8443tn;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p764xe.AbstractC10688vf;
import com.byazt.p764xe.C10682ju;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.byazt.mr.jq */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_AVPTS_DIFF_LIST, 181})
public class C8971jq implements AbstractC10688vf.vf, InterfaceC8972ju {

    /* JADX INFO: renamed from: a */
    public final String f39852a;

    /* JADX INFO: renamed from: dt */
    public final C8318y f39853dt;

    /* JADX INFO: renamed from: i */
    public final C10682ju f39854i;

    /* JADX INFO: renamed from: t */
    public final boolean f39856t;

    /* JADX INFO: renamed from: w */
    public boolean f39858w;

    /* JADX INFO: renamed from: vf */
    public final Path f39857vf = new Path();

    /* JADX INFO: renamed from: mj */
    public final C8963a f39855mj = new C8963a();

    public C8971jq(C8318y c8318y, AbstractC7487t abstractC7487t, C8430cz c8430cz) {
        this.f39852a = c8430cz.m38523vf();
        this.f39856t = c8430cz.m38522t();
        this.f39853dt = c8318y;
        C10682ju c10682juMo31024vf = c8430cz.m38521a().mo31024vf();
        this.f39854i = c10682juMo31024vf;
        abstractC7487t.m31974vf(c10682juMo31024vf);
        c10682juMo31024vf.m52482vf(this);
    }

    @Override // com.byazt.p764xe.AbstractC10688vf.vf
    /* JADX INFO: renamed from: vf */
    public void mo31970vf() {
        m42007a();
    }

    /* JADX INFO: renamed from: a */
    private void m42007a() {
        this.f39858w = false;
        this.f39853dt.invalidateSelf();
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0026  */
    @Override // com.byazt.p527mr.InterfaceC8978t
    /* JADX INFO: renamed from: vf */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void mo31976vf(List<InterfaceC8978t> list, List<InterfaceC8978t> list2) {
        ArrayList arrayList = null;
        for (int i = 0; i < list.size(); i++) {
            InterfaceC8978t interfaceC8978t = list.get(i);
            if (interfaceC8978t instanceof C8976ot) {
                C8976ot c8976ot = (C8976ot) interfaceC8978t;
                if (c8976ot.getType() == C8443tn.vf.SIMULTANEOUSLY) {
                    this.f39855mj.m41987vf(c8976ot);
                    c8976ot.m42015vf(this);
                } else if (interfaceC8978t instanceof InterfaceC8979tn) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add((InterfaceC8979tn) interfaceC8978t);
                }
            }
        }
        this.f39854i.m52462vf((List<InterfaceC8979tn>) arrayList);
    }

    @Override // com.byazt.p527mr.InterfaceC8972ju
    /* JADX INFO: renamed from: dt */
    public Path mo41997dt() {
        if (this.f39858w) {
            return this.f39857vf;
        }
        this.f39857vf.reset();
        if (this.f39856t) {
            this.f39858w = true;
            return this.f39857vf;
        }
        Path pathMo52449mj = this.f39854i.mo52449mj();
        if (pathMo52449mj == null) {
            return this.f39857vf;
        }
        this.f39857vf.set(pathMo52449mj);
        this.f39857vf.setFillType(Path.FillType.EVEN_ODD);
        this.f39855mj.m41986vf(this.f39857vf);
        this.f39858w = true;
        return this.f39857vf;
    }
}
