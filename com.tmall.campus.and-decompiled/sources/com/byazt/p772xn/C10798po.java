package com.byazt.p772xn;

import android.util.SparseArray;
import com.byazt.p388gh.C7971i;
import com.byazt.p388gh.C7973t;
import com.byazt.p388gh.C7975w;
import com.byazt.p610qo.ATSKeep;
import com.byazt.p651sg.C9915vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.io.File;
import java.util.Collection;
import java.util.function.Function;

/* JADX INFO: renamed from: com.byazt.xn.po */
/* JADX INFO: loaded from: classes4.dex */
@ATSKeep
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_CONFIG_OPTIMIZE, 1459})
public class C10798po implements InterfaceC10808ww, Function {
    public C7975w loadFactory = new C7975w(null, C7971i.m35548fo());

    @Override // java.util.function.Function
    public Object apply(Object obj) {
        SparseArray sparseArray = (SparseArray) obj;
        int iIntValue = ((Integer) sparseArray.get(0)).intValue();
        if (iIntValue == 1) {
            Object c10793mg = sparseArray.get(1);
            if (c10793mg != null) {
                c10793mg = new C10793mg((Function) c10793mg);
            }
            InterfaceC10787h interfaceC10787hFrom = from((InterfaceC10811yz) c10793mg);
            return interfaceC10787hFrom != null ? new C10792lg(interfaceC10787hFrom) : interfaceC10787hFrom;
        }
        if (iIntValue == 2) {
            Object c10793mg2 = sparseArray.get(1);
            if (c10793mg2 != null) {
                c10793mg2 = new C10793mg((Function) c10793mg2);
            }
            clearMemoryBitmapCache((InterfaceC10811yz) c10793mg2);
            return null;
        }
        if (iIntValue != 3) {
            if (iIntValue != 4) {
                return null;
            }
            clearAllMemoryCache();
            return null;
        }
        Object c10793mg3 = sparseArray.get(1);
        if (c10793mg3 != null) {
            c10793mg3 = new C10793mg((Function) c10793mg3);
        }
        clearMemoryRawCache((InterfaceC10811yz) c10793mg3);
        return null;
    }

    @Override // com.byazt.p772xn.InterfaceC10808ww
    public InterfaceC10787h from(InterfaceC10811yz interfaceC10811yz) {
        String cacheDir = interfaceC10811yz.getCacheDir();
        String name = interfaceC10811yz.getName();
        InterfaceC10787h interfaceC10787hFrom = new C7973t.a(this.loadFactory).from(name);
        interfaceC10787hFrom.key(C9915vf.m47903vf(cacheDir, name));
        interfaceC10787hFrom.cacheDir(cacheDir);
        interfaceC10787hFrom.cache(m52859vf(interfaceC10811yz));
        return interfaceC10787hFrom;
    }

    @Override // com.byazt.p772xn.InterfaceC10808ww
    public void clearMemoryBitmapCache(InterfaceC10811yz interfaceC10811yz) {
        InterfaceC10795n interfaceC10795nM35657vf;
        C7975w c7975w = this.loadFactory;
        if (c7975w == null || (interfaceC10795nM35657vf = c7975w.m35657vf(m52859vf(interfaceC10811yz))) == null) {
            return;
        }
        interfaceC10795nM35657vf.mo41682vf();
    }

    @Override // com.byazt.p772xn.InterfaceC10808ww
    public void clearMemoryRawCache(InterfaceC10811yz interfaceC10811yz) {
        InterfaceC10801r interfaceC10801rM35648a;
        C7975w c7975w = this.loadFactory;
        if (c7975w == null || (interfaceC10801rM35648a = c7975w.m35648a(m52859vf(interfaceC10811yz))) == null) {
            return;
        }
        interfaceC10801rM35648a.mo41682vf();
    }

    @Override // com.byazt.p772xn.InterfaceC10808ww
    public void clearAllMemoryCache() {
        m52860vf(this.loadFactory.m35658vf(), 0.0d);
        m52860vf(this.loadFactory.m35649a(), 0.0d);
    }

    /* JADX INFO: renamed from: vf */
    private void m52860vf(Collection<? extends InterfaceC10806vf> collection, double d) {
        if (collection == null) {
            return;
        }
        for (InterfaceC10806vf interfaceC10806vf : collection) {
            if (interfaceC10806vf != null) {
                interfaceC10806vf.mo41683vf(d);
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    private InterfaceC10777a m52859vf(final InterfaceC10811yz interfaceC10811yz) {
        return new InterfaceC10777a() { // from class: com.byazt.xn.po.1
            @Override // com.byazt.p772xn.InterfaceC10777a
            public long getFileCacheSize() {
                return 0L;
            }

            @Override // com.byazt.p772xn.InterfaceC10777a
            public boolean isDiskCache() {
                return false;
            }

            @Override // com.byazt.p772xn.InterfaceC10777a
            public boolean isQueryAll() {
                return false;
            }

            @Override // com.byazt.p772xn.InterfaceC10777a
            public int getMemoryCacheSize() {
                return interfaceC10811yz.getMemoryCacheSize();
            }

            @Override // com.byazt.p772xn.InterfaceC10777a
            public boolean isMemoryCache() {
                return interfaceC10811yz.getMemoryCacheSize() > 0;
            }

            @Override // com.byazt.p772xn.InterfaceC10777a
            public File getCacheDir() {
                return new File(interfaceC10811yz.getCacheDir());
            }

            @Override // com.byazt.p772xn.InterfaceC10777a
            public boolean isRawMemoryCache() {
                return interfaceC10811yz.getRawCacheSize() > 0;
            }

            @Override // com.byazt.p772xn.InterfaceC10777a
            public int getRawMemoryCacheSize() {
                return interfaceC10811yz.getRawCacheSize();
            }
        };
    }
}
