package com.byazt.p634rp;

import android.util.SparseArray;
import com.byazt.p610qo.ATSKeep;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.xlh.C10748dt;
import com.byazt.xlh.C10753w;
import com.byazt.xlh.C10754y;
import com.byazt.xlh.InterfaceC10749i;
import com.byazt.xlh.InterfaceC10750mj;
import com.byazt.xlh.InterfaceC10751t;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.function.Function;

/* JADX INFO: renamed from: com.byazt.rp.r */
/* JADX INFO: loaded from: classes3.dex */
@ATSKeep
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_TCP_FAST_OPEN_SUCCESS, 474})
public class C9822r implements InterfaceC9816n, Function {

    /* JADX INFO: renamed from: a */
    public volatile InterfaceC9816n f44096a;

    /* JADX INFO: renamed from: vf */
    public volatile Function f44097vf;

    public C9822r(InterfaceC9816n interfaceC9816n) {
        this.f44096a = interfaceC9816n;
    }

    public C9822r(Function function) {
        this.f44097vf = function;
    }

    @Override // java.util.function.Function
    public Object apply(Object obj) {
        Function function;
        SparseArray sparseArray = (SparseArray) obj;
        int iIntValue = ((Integer) sparseArray.get(0)).intValue();
        if (iIntValue == -5) {
            return this.f44096a != null ? this.f44096a : this.f44097vf;
        }
        if (iIntValue == -4 && (function = (Function) sparseArray.get(1)) != null) {
            this.f44096a = null;
            this.f44097vf = function;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v4, types: [java.lang.Object, java.util.function.Function] */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v7 */
    @Override // com.byazt.p634rp.InterfaceC9816n
    public InterfaceC10751t getGlobalStorage(InterfaceC9827vf interfaceC9827vf, String str) {
        if (this.f44096a != null) {
            return this.f44096a.getGlobalStorage(interfaceC9827vf, str);
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 2);
        sparseArray.put(1, interfaceC9827vf != null ? interfaceC9827vf.getAppId() : null);
        sparseArray.put(2, str);
        ?? Apply = this.f44097vf.apply(sparseArray);
        ?? c10748dt = Apply;
        if (Apply != 0) {
            c10748dt = new C10748dt((Function) Apply);
        }
        return (InterfaceC10751t) c10748dt;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v5, types: [java.lang.Object, java.util.function.Function] */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v8 */
    @Override // com.byazt.p634rp.InterfaceC9816n
    public InterfaceC10749i getLayerIsolateStore(InterfaceC9827vf interfaceC9827vf, String str) {
        if (this.f44096a != null) {
            return this.f44096a.getLayerIsolateStore(interfaceC9827vf, str);
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 1);
        sparseArray.put(1, interfaceC9827vf != null ? interfaceC9827vf.getAppId() : null);
        sparseArray.put(2, str);
        ?? Apply = this.f44097vf.apply(sparseArray);
        ?? c10753w = Apply;
        if (Apply != 0) {
            c10753w = new C10753w((Function) Apply);
        }
        return (InterfaceC10749i) c10753w;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v5, types: [java.lang.Object, java.util.function.Function] */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v8 */
    @Override // com.byazt.p634rp.InterfaceC9816n
    public InterfaceC10750mj getVersionIsolateStore(InterfaceC9827vf interfaceC9827vf, String str) {
        if (this.f44096a != null) {
            return this.f44096a.getVersionIsolateStore(interfaceC9827vf, str);
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 3);
        sparseArray.put(1, interfaceC9827vf != null ? interfaceC9827vf.getAppId() : null);
        sparseArray.put(2, str);
        ?? Apply = this.f44097vf.apply(sparseArray);
        ?? c10754y = Apply;
        if (Apply != 0) {
            c10754y = new C10754y((Function) Apply);
        }
        return (InterfaceC10750mj) c10754y;
    }
}
