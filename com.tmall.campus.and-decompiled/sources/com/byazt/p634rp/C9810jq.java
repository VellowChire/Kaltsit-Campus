package com.byazt.p634rp;

import android.util.SparseArray;
import com.byazt.p610qo.ATSKeep;
import com.byazt.p657sn.C9950dt;
import com.byazt.p657sn.C9954w;
import com.byazt.p657sn.InterfaceC9952t;
import com.byazt.p657sn.InterfaceSharedPreferencesC9951i;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.function.Function;

/* JADX INFO: renamed from: com.byazt.rp.jq */
/* JADX INFO: loaded from: classes3.dex */
@ATSKeep
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_TCP_FAST_OPEN_SUCCESS, 181})
public class C9810jq implements InterfaceC9801cz, Function {

    /* JADX INFO: renamed from: a */
    public volatile InterfaceC9801cz f44086a;

    /* JADX INFO: renamed from: vf */
    public volatile Function f44087vf;

    public C9810jq(InterfaceC9801cz interfaceC9801cz) {
        this.f44086a = interfaceC9801cz;
    }

    public C9810jq(Function function) {
        this.f44087vf = function;
    }

    @Override // java.util.function.Function
    public Object apply(Object obj) {
        Function function;
        SparseArray sparseArray = (SparseArray) obj;
        int iIntValue = ((Integer) sparseArray.get(0)).intValue();
        if (iIntValue == -5) {
            return this.f44086a != null ? this.f44086a : this.f44087vf;
        }
        if (iIntValue == -4 && (function = (Function) sparseArray.get(1)) != null) {
            this.f44086a = null;
            this.f44087vf = function;
        }
        return null;
    }

    @Override // com.byazt.p634rp.InterfaceC9801cz
    public void clear() {
        if (this.f44086a != null) {
            this.f44086a.clear();
            return;
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 5);
        this.f44087vf.apply(sparseArray);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.lang.Object, java.util.function.Function] */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v7 */
    @Override // com.byazt.p634rp.InterfaceC9801cz
    public InterfaceSharedPreferencesC9951i get(String str) {
        if (this.f44086a != null) {
            return this.f44086a.get(str);
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 1);
        sparseArray.put(1, str);
        ?? Apply = this.f44087vf.apply(sparseArray);
        ?? c9954w = Apply;
        if (Apply != 0) {
            c9954w = new C9954w((Function) Apply);
        }
        return (InterfaceSharedPreferencesC9951i) c9954w;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v3, types: [java.lang.Object, java.util.function.Function] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v8 */
    @Override // com.byazt.p634rp.InterfaceC9801cz
    public InterfaceSharedPreferencesC9951i get(String str, int i) {
        if (this.f44086a != null) {
            return this.f44086a.get(str, i);
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 2);
        sparseArray.put(1, str);
        sparseArray.put(2, Integer.valueOf(i));
        ?? Apply = this.f44087vf.apply(sparseArray);
        ?? c9954w = Apply;
        if (Apply != 0) {
            c9954w = new C9954w((Function) Apply);
        }
        return (InterfaceSharedPreferencesC9951i) c9954w;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v3, types: [java.lang.Object, java.util.function.Function] */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v8 */
    @Override // com.byazt.p634rp.InterfaceC9801cz
    public InterfaceC9952t getEncrypt(int i) {
        if (this.f44086a != null) {
            return this.f44086a.getEncrypt(i);
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 3);
        sparseArray.put(1, Integer.valueOf(i));
        ?? Apply = this.f44087vf.apply(sparseArray);
        ?? c9950dt = Apply;
        if (Apply != 0) {
            c9950dt = new C9950dt((Function) Apply);
        }
        return (InterfaceC9952t) c9950dt;
    }

    @Override // com.byazt.p634rp.InterfaceC9801cz
    public void store() {
        if (this.f44086a != null) {
            this.f44086a.store();
            return;
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 4);
        this.f44087vf.apply(sparseArray);
    }
}
