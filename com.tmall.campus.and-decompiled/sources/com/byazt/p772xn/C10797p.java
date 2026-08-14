package com.byazt.p772xn;

import android.util.SparseArray;
import com.byazt.p610qo.ATSKeep;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.io.InputStream;
import java.util.function.Function;

/* JADX INFO: renamed from: com.byazt.xn.p */
/* JADX INFO: loaded from: classes4.dex */
@ATSKeep
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_CONFIG_OPTIMIZE, 751})
public class C10797p implements InterfaceC10779cp, Function {

    /* JADX INFO: renamed from: a */
    public volatile InterfaceC10779cp f49277a;

    /* JADX INFO: renamed from: vf */
    public volatile Function f49278vf;

    public C10797p(InterfaceC10779cp interfaceC10779cp) {
        this.f49277a = interfaceC10779cp;
    }

    public C10797p(Function function) {
        this.f49278vf = function;
    }

    @Override // java.util.function.Function
    public Object apply(Object obj) {
        Function function;
        SparseArray sparseArray = (SparseArray) obj;
        int iIntValue = ((Integer) sparseArray.get(0)).intValue();
        if (iIntValue == -5) {
            return this.f49277a != null ? this.f49277a : this.f49278vf;
        }
        if (iIntValue == -4 && (function = (Function) sparseArray.get(1)) != null) {
            this.f49277a = null;
            this.f49278vf = function;
        }
        return null;
    }

    @Override // com.byazt.p772xn.InterfaceC10779cp
    public void clearAllCache() {
        if (this.f49277a != null) {
            this.f49277a.clearAllCache();
            return;
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 5);
        this.f49278vf.apply(sparseArray);
    }

    @Override // com.byazt.p772xn.InterfaceC10779cp
    public void clearCache(double d) {
        if (this.f49277a != null) {
            this.f49277a.clearCache(d);
            return;
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 2);
        sparseArray.put(1, Double.valueOf(d));
        this.f49278vf.apply(sparseArray);
    }

    @Override // com.byazt.p772xn.InterfaceC10779cp
    public void clearDiskCache(double d) {
        if (this.f49277a != null) {
            this.f49277a.clearDiskCache(d);
            return;
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 4);
        sparseArray.put(1, Double.valueOf(d));
        this.f49278vf.apply(sparseArray);
    }

    @Override // com.byazt.p772xn.InterfaceC10779cp
    public void clearMemoryCache(double d) {
        if (this.f49277a != null) {
            this.f49277a.clearMemoryCache(d);
            return;
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 3);
        sparseArray.put(1, Double.valueOf(d));
        this.f49278vf.apply(sparseArray);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.lang.Object, java.util.function.Function] */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v7 */
    @Override // com.byazt.p772xn.InterfaceC10779cp
    public InterfaceC10787h from(String str) {
        if (this.f49277a != null) {
            return this.f49277a.from(str);
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 1);
        sparseArray.put(1, str);
        ?? Apply = this.f49278vf.apply(sparseArray);
        ?? c10792lg = Apply;
        if (Apply != 0) {
            c10792lg = new C10792lg((Function) Apply);
        }
        return (InterfaceC10787h) c10792lg;
    }

    @Override // com.byazt.p772xn.InterfaceC10779cp
    public InputStream getCacheStream(String str, String str2) {
        if (this.f49277a != null) {
            return this.f49277a.getCacheStream(str, str2);
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 6);
        sparseArray.put(1, str);
        sparseArray.put(2, str2);
        return (InputStream) this.f49278vf.apply(sparseArray);
    }

    @Override // com.byazt.p772xn.InterfaceC10779cp
    public InputStream getDiskCacheStream(String str, String str2, String str3) {
        if (this.f49277a != null) {
            return this.f49277a.getDiskCacheStream(str, str2, str3);
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 7);
        sparseArray.put(1, str);
        sparseArray.put(2, str2);
        sparseArray.put(3, str3);
        return (InputStream) this.f49278vf.apply(sparseArray);
    }

    @Override // com.byazt.p772xn.InterfaceC10779cp
    public boolean hasDiskCache(String str, String str2, String str3) {
        if (this.f49277a != null) {
            return this.f49277a.hasDiskCache(str, str2, str3);
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 8);
        sparseArray.put(1, str);
        sparseArray.put(2, str2);
        sparseArray.put(3, str3);
        return ((Boolean) this.f49278vf.apply(sparseArray)).booleanValue();
    }
}
