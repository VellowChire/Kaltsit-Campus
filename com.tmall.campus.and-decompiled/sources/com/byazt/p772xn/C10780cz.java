package com.byazt.p772xn;

import android.util.SparseArray;
import com.byazt.p610qo.ATSKeep;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.Map;
import java.util.function.Function;

/* JADX INFO: renamed from: com.byazt.xn.cz */
/* JADX INFO: loaded from: classes4.dex */
@ATSKeep
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_CONFIG_OPTIMIZE, MediaPlayer.MEDIA_PLAYER_OPTION_PREPARE_CACHE_MS})
public class C10780cz implements InterfaceC10800qa, Function {

    /* JADX INFO: renamed from: a */
    public volatile InterfaceC10800qa f49265a;

    /* JADX INFO: renamed from: vf */
    public volatile Function f49266vf;

    public C10780cz(InterfaceC10800qa interfaceC10800qa) {
        this.f49265a = interfaceC10800qa;
    }

    public C10780cz(Function function) {
        this.f49266vf = function;
    }

    @Override // java.util.function.Function
    public Object apply(Object obj) {
        SparseArray sparseArray = (SparseArray) obj;
        switch (((Integer) sparseArray.get(0)).intValue()) {
            case 1:
                return this.f49265a.getCacheKey();
            case 2:
                return this.f49265a.getUrl();
            case 3:
                return this.f49265a.getResult();
            case 4:
                return this.f49265a.getOriginResult();
            case 5:
                this.f49265a.setResult(sparseArray.get(1));
                return null;
            case 6:
                return Integer.valueOf(this.f49265a.getWidth());
            case 7:
                return Integer.valueOf(this.f49265a.getHeight());
            case 8:
                return this.f49265a.getHeaders();
            case 9:
                return Boolean.valueOf(this.f49265a.isGif());
            case 10:
                return Boolean.valueOf(this.f49265a.isLocal());
            case 11:
                InterfaceC10810y httpTime = this.f49265a.getHttpTime();
                return httpTime != null ? new C10785g(httpTime) : httpTime;
            case 12:
                return Integer.valueOf(this.f49265a.getFileSize());
            default:
                return null;
        }
    }

    @Override // com.byazt.p772xn.InterfaceC10800qa
    public String getCacheKey() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 1);
        return (String) this.f49266vf.apply(sparseArray);
    }

    @Override // com.byazt.p772xn.InterfaceC10800qa
    public int getFileSize() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 12);
        return ((Integer) this.f49266vf.apply(sparseArray)).intValue();
    }

    @Override // com.byazt.p772xn.InterfaceC10800qa
    public Map getHeaders() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 8);
        return (Map) this.f49266vf.apply(sparseArray);
    }

    @Override // com.byazt.p772xn.InterfaceC10800qa
    public int getHeight() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 7);
        return ((Integer) this.f49266vf.apply(sparseArray)).intValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, java.util.function.Function] */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5 */
    @Override // com.byazt.p772xn.InterfaceC10800qa
    public InterfaceC10810y getHttpTime() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 11);
        ?? Apply = this.f49266vf.apply(sparseArray);
        ?? c10785g = Apply;
        if (Apply != 0) {
            c10785g = new C10785g((Function) Apply);
        }
        return (InterfaceC10810y) c10785g;
    }

    @Override // com.byazt.p772xn.InterfaceC10800qa
    public Object getOriginResult() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 4);
        return this.f49266vf.apply(sparseArray);
    }

    @Override // com.byazt.p772xn.InterfaceC10800qa
    public Object getResult() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 3);
        return this.f49266vf.apply(sparseArray);
    }

    @Override // com.byazt.p772xn.InterfaceC10800qa
    public String getUrl() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 2);
        return (String) this.f49266vf.apply(sparseArray);
    }

    @Override // com.byazt.p772xn.InterfaceC10800qa
    public int getWidth() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 6);
        return ((Integer) this.f49266vf.apply(sparseArray)).intValue();
    }

    @Override // com.byazt.p772xn.InterfaceC10800qa
    public boolean isGif() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 9);
        return ((Boolean) this.f49266vf.apply(sparseArray)).booleanValue();
    }

    @Override // com.byazt.p772xn.InterfaceC10800qa
    public boolean isLocal() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 10);
        return ((Boolean) this.f49266vf.apply(sparseArray)).booleanValue();
    }

    @Override // com.byazt.p772xn.InterfaceC10800qa
    public void setResult(Object obj) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 5);
        sparseArray.put(1, obj);
        this.f49266vf.apply(sparseArray);
    }
}
