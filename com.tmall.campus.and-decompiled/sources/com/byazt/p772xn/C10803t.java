package com.byazt.p772xn;

import android.util.SparseArray;
import com.byazt.p610qo.ATSKeep;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.io.File;
import java.util.function.Function;

/* JADX INFO: renamed from: com.byazt.xn.t */
/* JADX INFO: loaded from: classes4.dex */
@ATSKeep
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_CONFIG_OPTIMIZE, 15})
public class C10803t implements InterfaceC10777a, Function {

    /* JADX INFO: renamed from: a */
    public volatile InterfaceC10777a f49283a;

    /* JADX INFO: renamed from: vf */
    public volatile Function f49284vf;

    public C10803t(InterfaceC10777a interfaceC10777a) {
        this.f49283a = interfaceC10777a;
    }

    public C10803t(Function function) {
        this.f49284vf = function;
    }

    @Override // java.util.function.Function
    public Object apply(Object obj) {
        switch (((Integer) ((SparseArray) obj).get(0)).intValue()) {
            case 1:
                return Long.valueOf(this.f49283a.getFileCacheSize());
            case 2:
                return Integer.valueOf(this.f49283a.getMemoryCacheSize());
            case 3:
                return Boolean.valueOf(this.f49283a.isMemoryCache());
            case 4:
                return Boolean.valueOf(this.f49283a.isDiskCache());
            case 5:
                return this.f49283a.getCacheDir();
            case 6:
                return Boolean.valueOf(this.f49283a.isQueryAll());
            case 7:
                return Integer.valueOf(this.f49283a.getRawMemoryCacheSize());
            case 8:
                return Boolean.valueOf(this.f49283a.isRawMemoryCache());
            default:
                return null;
        }
    }

    @Override // com.byazt.p772xn.InterfaceC10777a
    public File getCacheDir() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 5);
        return (File) this.f49284vf.apply(sparseArray);
    }

    @Override // com.byazt.p772xn.InterfaceC10777a
    public long getFileCacheSize() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 1);
        return ((Long) this.f49284vf.apply(sparseArray)).longValue();
    }

    @Override // com.byazt.p772xn.InterfaceC10777a
    public int getMemoryCacheSize() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 2);
        return ((Integer) this.f49284vf.apply(sparseArray)).intValue();
    }

    @Override // com.byazt.p772xn.InterfaceC10777a
    public int getRawMemoryCacheSize() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 7);
        return ((Integer) this.f49284vf.apply(sparseArray)).intValue();
    }

    @Override // com.byazt.p772xn.InterfaceC10777a
    public boolean isDiskCache() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 4);
        return ((Boolean) this.f49284vf.apply(sparseArray)).booleanValue();
    }

    @Override // com.byazt.p772xn.InterfaceC10777a
    public boolean isMemoryCache() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 3);
        return ((Boolean) this.f49284vf.apply(sparseArray)).booleanValue();
    }

    @Override // com.byazt.p772xn.InterfaceC10777a
    public boolean isQueryAll() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 6);
        return ((Boolean) this.f49284vf.apply(sparseArray)).booleanValue();
    }

    @Override // com.byazt.p772xn.InterfaceC10777a
    public boolean isRawMemoryCache() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 8);
        return ((Boolean) this.f49284vf.apply(sparseArray)).booleanValue();
    }
}
