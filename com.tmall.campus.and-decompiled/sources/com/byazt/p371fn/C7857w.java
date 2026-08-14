package com.byazt.p371fn;

import com.byazt.p388gh.C7973t;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p772xn.InterfaceC10777a;
import com.byazt.p772xn.InterfaceC10781dt;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: renamed from: com.byazt.fn.w */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_COLOR_SPACE, 80})
public class C7857w extends AbstractC7856vf {
    @Override // com.byazt.p371fn.InterfaceC7849g
    /* JADX INFO: renamed from: vf */
    public void mo34653vf(C7973t c7973t) {
        byte[] bArrM34660vf;
        String rawCacheKey = c7973t.getRawCacheKey();
        InterfaceC10777a interfaceC10777aM35591h = c7973t.m35591h();
        if (c7973t.m35595lg() || interfaceC10777aM35591h.isQueryAll()) {
            bArrM34660vf = m34660vf(c7973t, rawCacheKey);
        } else {
            bArrM34660vf = m34659a(c7973t, rawCacheKey);
        }
        if (bArrM34660vf == null) {
            c7973t.m35605vf(new C7859z());
            return;
        }
        c7973t.m35605vf(new C7846a(bArrM34660vf, null));
        if (interfaceC10777aM35591h.isRawMemoryCache()) {
            c7973t.m35593ju().m35648a(interfaceC10777aM35591h).mo41684vf(rawCacheKey, bArrM34660vf);
        }
    }

    /* JADX INFO: renamed from: vf */
    private byte[] m34660vf(C7973t c7973t, String str) {
        c7973t.m35593ju().m35653t(c7973t.m35591h());
        Collection<InterfaceC10781dt> collectionM35654t = c7973t.m35593ju().m35654t();
        if (collectionM35654t == null) {
            return null;
        }
        Iterator<InterfaceC10781dt> it = collectionM35654t.iterator();
        while (it.hasNext()) {
            byte[] bArrMo41681vf = it.next().mo41681vf(str);
            if (bArrMo41681vf != null) {
                return bArrMo41681vf;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    private byte[] m34659a(C7973t c7973t, String str) {
        InterfaceC10781dt interfaceC10781dtM35653t = c7973t.m35593ju().m35653t(c7973t.m35591h());
        if (interfaceC10781dtM35653t == null) {
            return null;
        }
        return interfaceC10781dtM35653t.mo41681vf(str);
    }

    @Override // com.byazt.p371fn.InterfaceC7849g
    /* JADX INFO: renamed from: vf */
    public String mo34652vf() {
        return "disk_cache";
    }
}
