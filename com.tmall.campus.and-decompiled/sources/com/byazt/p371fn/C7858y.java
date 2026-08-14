package com.byazt.p371fn;

import com.byazt.p388gh.C7973t;
import com.byazt.p388gh.C7974vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p772xn.InterfaceC10782e;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.byazt.fn.y */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_COLOR_SPACE, MediaPlayer.MEDIA_PLAYER_OPTION_LOOP_START_TIME})
public class C7858y extends AbstractC7856vf {

    /* JADX INFO: renamed from: a */
    public int f33653a;

    /* JADX INFO: renamed from: t */
    public String f33654t;

    /* JADX INFO: renamed from: vf */
    public Throwable f33655vf;

    public C7858y(int i, String str, Throwable th) {
        this.f33653a = i;
        this.f33654t = str;
        this.f33655vf = th;
    }

    @Override // com.byazt.p371fn.InterfaceC7849g
    /* JADX INFO: renamed from: vf */
    public void mo34653vf(C7973t c7973t) {
        c7973t.m35601vf(new C7974vf(this.f33653a, this.f33654t, this.f33655vf));
        String strM35587cz = c7973t.m35587cz();
        Map<String, List<C7973t>> mapM35652mj = c7973t.m35593ju().m35652mj();
        List<C7973t> list = mapM35652mj.get(strM35587cz);
        if (list == null) {
            m34661a(c7973t);
            return;
        }
        synchronized (list) {
            try {
                Iterator<C7973t> it = list.iterator();
                while (it.hasNext()) {
                    m34661a(it.next());
                }
                list.clear();
                mapM35652mj.remove(strM35587cz);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.byazt.p371fn.InterfaceC7849g
    /* JADX INFO: renamed from: vf */
    public String mo34652vf() {
        return "failed";
    }

    /* JADX INFO: renamed from: a */
    private void m34661a(C7973t c7973t) {
        InterfaceC10782e interfaceC10782eM35598t = c7973t.m35598t();
        if (interfaceC10782eM35598t != null) {
            interfaceC10782eM35598t.onFailed(this.f33653a, this.f33654t, this.f33655vf);
        }
    }
}
