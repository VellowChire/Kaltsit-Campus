package com.byazt.p371fn;

import android.graphics.Bitmap;
import com.byazt.p388gh.C7973t;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p772xn.InterfaceC10777a;
import com.byazt.p772xn.InterfaceC10795n;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: renamed from: com.byazt.fn.fo */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_COLOR_SPACE, 88})
public class C7848fo extends AbstractC7856vf {
    @Override // com.byazt.p371fn.InterfaceC7849g
    /* JADX INFO: renamed from: vf */
    public void mo34653vf(C7973t c7973t) {
        Bitmap bitmapM34654a;
        int iM35592i = c7973t.m35592i();
        if (iM35592i != 2 && iM35592i != 1) {
            bitmapM34654a = null;
        } else if (c7973t.m35595lg() || c7973t.m35591h().isQueryAll()) {
            bitmapM34654a = m34654a(c7973t);
        } else {
            bitmapM34654a = m34655t(c7973t);
        }
        if (bitmapM34654a == null) {
            InterfaceC10777a interfaceC10777aM35591h = c7973t.m35591h();
            if (c7973t.m35590g()) {
                if (interfaceC10777aM35591h.isRawMemoryCache()) {
                    c7973t.m35605vf(new C7853l());
                    return;
                } else {
                    c7973t.m35605vf(new C7852ju());
                    return;
                }
            }
            if (interfaceC10777aM35591h.isRawMemoryCache()) {
                c7973t.m35605vf(new C7853l());
                return;
            } else {
                c7973t.m35605vf(new C7857w());
                return;
            }
        }
        c7973t.m35605vf(new C7850h(bitmapM34654a, null, null, false));
    }

    @Override // com.byazt.p371fn.InterfaceC7849g
    /* JADX INFO: renamed from: vf */
    public String mo34652vf() {
        return "memory_cache";
    }

    /* JADX INFO: renamed from: a */
    private Bitmap m34654a(C7973t c7973t) {
        Collection<InterfaceC10795n> collectionM35658vf = c7973t.m35593ju().m35658vf();
        Bitmap bitmapMo41681vf = null;
        if (collectionM35658vf == null) {
            return null;
        }
        Iterator<InterfaceC10795n> it = collectionM35658vf.iterator();
        while (it.hasNext() && (bitmapMo41681vf = it.next().mo41681vf(c7973t.getMemoryCacheKey())) == null) {
        }
        return bitmapMo41681vf;
    }

    /* JADX INFO: renamed from: t */
    private Bitmap m34655t(C7973t c7973t) {
        return c7973t.m35593ju().m35657vf(c7973t.m35591h()).mo41681vf(c7973t.getMemoryCacheKey());
    }
}
