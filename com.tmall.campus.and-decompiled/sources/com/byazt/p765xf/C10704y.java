package com.byazt.p765xf;

import android.util.SparseArray;
import com.byazt.p610qo.ATSKeep;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.Map;
import java.util.function.Function;

/* JADX INFO: renamed from: com.byazt.xf.y */
/* JADX INFO: loaded from: classes4.dex */
@ATSKeep
@InterfaceC10114vf(m49241vf = {0, 1, 1773, MediaPlayer.MEDIA_PLAYER_OPTION_LOOP_START_TIME})
public class C10704y implements InterfaceC10700mj, Function {

    /* JADX INFO: renamed from: a */
    public volatile InterfaceC10700mj f49000a;

    /* JADX INFO: renamed from: vf */
    public volatile Function f49001vf;

    public C10704y(InterfaceC10700mj interfaceC10700mj) {
        this.f49000a = interfaceC10700mj;
    }

    public C10704y(Function function) {
        this.f49001vf = function;
    }

    @Override // java.util.function.Function
    public Object apply(Object obj) {
        switch (((Integer) ((SparseArray) obj).get(0)).intValue()) {
            case 1:
                return this.f49000a.getUserId();
            case 2:
                return this.f49000a.getChannel();
            case 3:
                return this.f49000a.getSubChannel();
            case 4:
                return Integer.valueOf(this.f49000a.getAge());
            case 5:
                return this.f49000a.getGender();
            case 6:
                return this.f49000a.getUserValueGroup();
            case 7:
                return this.f49000a.getCustomInfos();
            default:
                return null;
        }
    }

    @Override // com.byazt.p765xf.InterfaceC10700mj
    public int getAge() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 4);
        return ((Integer) this.f49001vf.apply(sparseArray)).intValue();
    }

    @Override // com.byazt.p765xf.InterfaceC10700mj
    public String getChannel() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 2);
        return (String) this.f49001vf.apply(sparseArray);
    }

    @Override // com.byazt.p765xf.InterfaceC10700mj
    public Map getCustomInfos() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 7);
        return (Map) this.f49001vf.apply(sparseArray);
    }

    @Override // com.byazt.p765xf.InterfaceC10700mj
    public String getGender() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 5);
        return (String) this.f49001vf.apply(sparseArray);
    }

    @Override // com.byazt.p765xf.InterfaceC10700mj
    public String getSubChannel() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 3);
        return (String) this.f49001vf.apply(sparseArray);
    }

    @Override // com.byazt.p765xf.InterfaceC10700mj
    public String getUserId() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 1);
        return (String) this.f49001vf.apply(sparseArray);
    }

    @Override // com.byazt.p765xf.InterfaceC10700mj
    public String getUserValueGroup() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 6);
        return (String) this.f49001vf.apply(sparseArray);
    }
}
