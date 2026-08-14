package com.byazt.p371fn;

import com.byazt.p388gh.C7970dt;
import com.byazt.p388gh.C7973t;
import com.byazt.p651sg.C9915vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p772xn.InterfaceC10777a;
import com.byazt.p772xn.InterfaceC10782e;
import com.byazt.p772xn.InterfaceC10794mj;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.byazt.fn.h */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_COLOR_SPACE, 417})
public class C7850h<T> extends AbstractC7856vf {

    /* JADX INFO: renamed from: a */
    public InterfaceC10794mj f33647a;

    /* JADX INFO: renamed from: dt */
    public byte[] f33648dt;

    /* JADX INFO: renamed from: t */
    public boolean f33649t;

    /* JADX INFO: renamed from: vf */
    public T f33650vf;

    public C7850h(T t, byte[] bArr, InterfaceC10794mj interfaceC10794mj, boolean z) {
        this.f33650vf = t;
        this.f33647a = interfaceC10794mj;
        this.f33649t = z;
        this.f33648dt = bArr;
    }

    @Override // com.byazt.p371fn.InterfaceC7849g
    /* JADX INFO: renamed from: vf */
    public void mo34653vf(C7973t c7973t) {
        String strM35587cz = c7973t.m35587cz();
        Map<String, List<C7973t>> mapM35652mj = c7973t.m35593ju().m35652mj();
        List<C7973t> list = mapM35652mj.get(strM35587cz);
        if (list == null) {
            m34657a(c7973t);
            return;
        }
        synchronized (list) {
            try {
                Iterator<C7973t> it = list.iterator();
                while (it.hasNext()) {
                    m34657a(it.next());
                }
                list.clear();
                mapM35652mj.remove(strM35587cz);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private Map<String, String> m34656a() {
        InterfaceC10794mj interfaceC10794mj = this.f33647a;
        if (interfaceC10794mj != null) {
            return interfaceC10794mj.mo43255i();
        }
        return null;
    }

    @Override // com.byazt.p371fn.InterfaceC7849g
    /* JADX INFO: renamed from: vf */
    public String mo34652vf() {
        return "success";
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    private void m34657a(C7973t c7973t) {
        InterfaceC10782e interfaceC10782eM35598t = c7973t.m35598t();
        int iM35592i = c7973t.m35592i();
        if (interfaceC10782eM35598t != null) {
            T t = this.f33650vf;
            if (iM35592i == 3) {
                InterfaceC10777a interfaceC10777aM35591h = c7973t.m35591h();
                if (this.f33648dt == null && interfaceC10777aM35591h.isRawMemoryCache()) {
                    this.f33648dt = c7973t.m35593ju().m35648a(interfaceC10777aM35591h).mo41681vf(c7973t.getRawCacheKey());
                }
                T tMo41681vf = (T) this.f33648dt;
                if (tMo41681vf == null) {
                    tMo41681vf = this.f33650vf;
                }
                if (!(tMo41681vf instanceof byte[])) {
                    if (c7973t.m35590g()) {
                        tMo41681vf = C9915vf.m47904vf(c7973t);
                    } else {
                        tMo41681vf = c7973t.m35593ju().m35653t(c7973t.m35591h()).mo41681vf(c7973t.getRawCacheKey());
                    }
                    if (!(tMo41681vf instanceof byte[])) {
                        interfaceC10782eM35598t.onFailed(2000, "final data is not raw", new RuntimeException("final data is not raw"));
                    }
                }
                t = (T) tMo41681vf;
            } else if (iM35592i == 2 && (t instanceof byte[])) {
                try {
                    t = (T) c7973t.m35593ju().m35655vf(c7973t).m33742vf((byte[]) t);
                } catch (Throwable th) {
                    interfaceC10782eM35598t.onFailed(2000, "decode failed", th);
                    return;
                }
            }
            interfaceC10782eM35598t.onSuccess(new C7970dt().m35547vf(c7973t, t, m34656a(), this.f33649t));
        }
    }
}
