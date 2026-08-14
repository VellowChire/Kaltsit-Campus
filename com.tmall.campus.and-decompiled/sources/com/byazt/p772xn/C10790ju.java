package com.byazt.p772xn;

import android.graphics.Bitmap;
import android.util.SparseArray;
import android.widget.ImageView;
import com.byazt.p610qo.ATSKeep;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.function.Function;

/* JADX INFO: renamed from: com.byazt.xn.ju */
/* JADX INFO: loaded from: classes4.dex */
@ATSKeep
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_CONFIG_OPTIMIZE, 3})
public class C10790ju implements InterfaceC10791l, Function {

    /* JADX INFO: renamed from: a */
    public volatile InterfaceC10791l f49269a;

    /* JADX INFO: renamed from: vf */
    public volatile Function f49270vf;

    public C10790ju(InterfaceC10791l interfaceC10791l) {
        this.f49269a = interfaceC10791l;
    }

    public C10790ju(Function function) {
        this.f49270vf = function;
    }

    @Override // java.util.function.Function
    public Object apply(Object obj) {
        switch (((Integer) ((SparseArray) obj).get(0)).intValue()) {
            case 1:
                return Boolean.valueOf(this.f49269a.cancelRequest());
            case 2:
                return this.f49269a.getUrl();
            case 3:
                return Integer.valueOf(this.f49269a.getWidth());
            case 4:
                return Integer.valueOf(this.f49269a.getHeight());
            case 5:
                return this.f49269a.getScaleType();
            case 6:
                return this.f49269a.getRawCacheKey();
            case 7:
                return this.f49269a.getMemoryCacheKey();
            case 8:
                return this.f49269a.getBitmapConfig();
            default:
                return null;
        }
    }

    @Override // com.byazt.p772xn.InterfaceC10791l
    public boolean cancelRequest() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 1);
        return ((Boolean) this.f49270vf.apply(sparseArray)).booleanValue();
    }

    @Override // com.byazt.p772xn.InterfaceC10791l
    public Bitmap.Config getBitmapConfig() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 8);
        return (Bitmap.Config) this.f49270vf.apply(sparseArray);
    }

    @Override // com.byazt.p772xn.InterfaceC10791l
    public int getHeight() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 4);
        return ((Integer) this.f49270vf.apply(sparseArray)).intValue();
    }

    @Override // com.byazt.p772xn.InterfaceC10791l
    public String getMemoryCacheKey() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 7);
        return (String) this.f49270vf.apply(sparseArray);
    }

    @Override // com.byazt.p772xn.InterfaceC10791l
    public String getRawCacheKey() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 6);
        return (String) this.f49270vf.apply(sparseArray);
    }

    @Override // com.byazt.p772xn.InterfaceC10791l
    public ImageView.ScaleType getScaleType() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 5);
        return (ImageView.ScaleType) this.f49270vf.apply(sparseArray);
    }

    @Override // com.byazt.p772xn.InterfaceC10791l
    public String getUrl() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 2);
        return (String) this.f49270vf.apply(sparseArray);
    }

    @Override // com.byazt.p772xn.InterfaceC10791l
    public int getWidth() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 3);
        return ((Integer) this.f49270vf.apply(sparseArray)).intValue();
    }
}
