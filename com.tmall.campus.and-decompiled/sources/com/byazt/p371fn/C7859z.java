package com.byazt.p371fn;

import com.byazt.p388gh.C7973t;
import com.byazt.p388gh.C7975w;
import com.byazt.p547nn.C9190t;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p772xn.InterfaceC10777a;
import com.byazt.p772xn.InterfaceC10788i;
import com.byazt.p772xn.InterfaceC10794mj;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;

/* JADX INFO: renamed from: com.byazt.fn.z */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_COLOR_SPACE, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_OPEN_RESULT})
public class C7859z extends AbstractC7856vf {
    @Override // com.byazt.p371fn.InterfaceC7849g
    /* JADX INFO: renamed from: vf */
    public void mo34653vf(final C7973t c7973t) {
        final C7975w c7975wM35593ju = c7973t.m35593ju();
        InterfaceC10788i interfaceC10788iM35650dt = c7975wM35593ju.m35650dt();
        c7973t.m35604vf(false);
        try {
            InterfaceC10794mj interfaceC10794mjCall = interfaceC10788iM35650dt.call(new C9190t(c7973t.getUrl(), c7973t.m35606w(), c7973t.m35596mj(), c7973t.m35597qa()));
            int iMo43253a = interfaceC10794mjCall.mo43253a();
            c7973t.m35602vf(interfaceC10794mjCall.mo43257vf());
            if (interfaceC10794mjCall.mo43253a() == 200) {
                final byte[] bArr = (byte[]) interfaceC10794mjCall.mo43256t();
                c7973t.m35605vf(new C7846a(bArr, interfaceC10794mjCall));
                final String rawCacheKey = c7973t.getRawCacheKey();
                final InterfaceC10777a interfaceC10777aM35591h = c7973t.m35591h();
                if (interfaceC10777aM35591h.isRawMemoryCache()) {
                    c7975wM35593ju.m35648a(c7973t.m35591h()).mo41684vf(rawCacheKey, bArr);
                }
                c7975wM35593ju.m35659w().submit(new Runnable() { // from class: com.byazt.fn.z.1
                    @Override // java.lang.Runnable
                    public void run() {
                        if (interfaceC10777aM35591h.isDiskCache()) {
                            c7975wM35593ju.m35653t(c7973t.m35591h()).mo41684vf(rawCacheKey, bArr);
                        }
                    }
                });
                return;
            }
            c7975wM35593ju.m35660y();
            String.valueOf(interfaceC10794mjCall);
            Object objMo43256t = interfaceC10794mjCall.mo43256t();
            m34662vf(iMo43253a, interfaceC10794mjCall.mo43254dt(), objMo43256t instanceof Throwable ? (Throwable) objMo43256t : null, c7973t);
        } catch (Throwable th) {
            m34662vf(1004, "net request failed!", th, c7973t);
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m34662vf(int i, String str, Throwable th, C7973t c7973t) {
        c7973t.m35605vf(new C7858y(i, str, th));
    }

    @Override // com.byazt.p371fn.InterfaceC7849g
    /* JADX INFO: renamed from: vf */
    public String mo34652vf() {
        return "net_request";
    }
}
