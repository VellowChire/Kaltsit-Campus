package com.byazt.p772xn;

import android.util.SparseArray;
import com.byazt.p610qo.ATSKeep;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.function.Function;

/* JADX INFO: renamed from: com.byazt.xn.td */
/* JADX INFO: loaded from: classes4.dex */
@ATSKeep
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_CONFIG_OPTIMIZE, 84})
public class C10804td implements InterfaceC10808ww, Function {

    /* JADX INFO: renamed from: a */
    public volatile InterfaceC10808ww f49285a;

    /* JADX INFO: renamed from: vf */
    public volatile Function f49286vf;

    public C10804td(InterfaceC10808ww interfaceC10808ww) {
        this.f49285a = interfaceC10808ww;
    }

    public C10804td(Function function) {
        this.f49286vf = function;
    }

    @Override // java.util.function.Function
    public Object apply(Object obj) {
        Function function;
        SparseArray sparseArray = (SparseArray) obj;
        int iIntValue = ((Integer) sparseArray.get(0)).intValue();
        if (iIntValue == -5) {
            return this.f49285a != null ? this.f49285a : this.f49286vf;
        }
        if (iIntValue == -4 && (function = (Function) sparseArray.get(1)) != null) {
            this.f49285a = null;
            this.f49286vf = function;
        }
        return null;
    }

    @Override // com.byazt.p772xn.InterfaceC10808ww
    public void clearAllMemoryCache() {
        if (this.f49285a != null) {
            this.f49285a.clearAllMemoryCache();
            return;
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 4);
        this.f49286vf.apply(sparseArray);
    }

    @Override // com.byazt.p772xn.InterfaceC10808ww
    public void clearMemoryBitmapCache(InterfaceC10811yz interfaceC10811yz) {
        if (this.f49285a != null) {
            this.f49285a.clearMemoryBitmapCache(interfaceC10811yz);
            return;
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 2);
        if (interfaceC10811yz != null) {
            interfaceC10811yz = new C10793mg(interfaceC10811yz);
        }
        sparseArray.put(1, interfaceC10811yz);
        this.f49286vf.apply(sparseArray);
    }

    @Override // com.byazt.p772xn.InterfaceC10808ww
    public void clearMemoryRawCache(InterfaceC10811yz interfaceC10811yz) {
        if (this.f49285a != null) {
            this.f49285a.clearMemoryRawCache(interfaceC10811yz);
            return;
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 3);
        if (interfaceC10811yz != null) {
            interfaceC10811yz = new C10793mg(interfaceC10811yz);
        }
        sparseArray.put(1, interfaceC10811yz);
        this.f49286vf.apply(sparseArray);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v3, types: [java.lang.Object, java.util.function.Function] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v9 */
    @Override // com.byazt.p772xn.InterfaceC10808ww
    public InterfaceC10787h from(InterfaceC10811yz interfaceC10811yz) {
        if (this.f49285a != null) {
            return this.f49285a.from(interfaceC10811yz);
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 1);
        if (interfaceC10811yz != null) {
            interfaceC10811yz = new C10793mg(interfaceC10811yz);
        }
        sparseArray.put(1, interfaceC10811yz);
        ?? Apply = this.f49286vf.apply(sparseArray);
        ?? c10792lg = Apply;
        if (Apply != 0) {
            c10792lg = new C10792lg((Function) Apply);
        }
        return (InterfaceC10787h) c10792lg;
    }
}
