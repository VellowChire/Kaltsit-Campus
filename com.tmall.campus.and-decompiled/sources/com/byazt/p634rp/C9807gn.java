package com.byazt.p634rp;

import android.content.Context;
import android.os.Looper;
import android.util.SparseArray;
import com.byazt.p610qo.ATSKeep;
import com.byazt.p611qp.C9633a;
import com.byazt.p611qp.C9636g;
import com.byazt.p611qp.C9640l;
import com.byazt.p611qp.InterfaceC9635fo;
import com.byazt.p611qp.InterfaceC9641mj;
import com.byazt.p611qp.InterfaceC9643vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.function.Function;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.rp.gn */
/* JADX INFO: loaded from: classes3.dex */
@ATSKeep
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_TCP_FAST_OPEN_SUCCESS, 1750})
public class C9807gn implements InterfaceC9814mg, Function {

    /* JADX INFO: renamed from: a */
    public volatile InterfaceC9814mg f44082a;

    /* JADX INFO: renamed from: vf */
    public volatile Function f44083vf;

    public C9807gn(InterfaceC9814mg interfaceC9814mg) {
        this.f44082a = interfaceC9814mg;
    }

    public C9807gn(Function function) {
        this.f44083vf = function;
    }

    @Override // java.util.function.Function
    public Object apply(Object obj) {
        Function function;
        SparseArray sparseArray = (SparseArray) obj;
        int iIntValue = ((Integer) sparseArray.get(0)).intValue();
        if (iIntValue == -5) {
            return this.f44082a != null ? this.f44082a : this.f44083vf;
        }
        if (iIntValue == -4 && (function = (Function) sparseArray.get(1)) != null) {
            this.f44082a = null;
            this.f44083vf = function;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v11 */
    /* JADX WARN: Type inference failed for: r9v6, types: [java.lang.Object, java.util.function.Function] */
    /* JADX WARN: Type inference failed for: r9v7 */
    /* JADX WARN: Type inference failed for: r9v9 */
    @Override // com.byazt.p634rp.InterfaceC9814mg
    public InterfaceC9641mj createTTLiveVideoPlayer(Context context, boolean z, long j, JSONObject jSONObject, Looper looper) {
        if (this.f44082a != null) {
            return this.f44082a.createTTLiveVideoPlayer(context, z, j, jSONObject, looper);
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 1);
        sparseArray.put(1, context);
        sparseArray.put(2, Boolean.valueOf(z));
        sparseArray.put(3, Long.valueOf(j));
        sparseArray.put(4, jSONObject);
        sparseArray.put(5, looper);
        ?? Apply = this.f44083vf.apply(sparseArray);
        ?? c9636g = Apply;
        if (Apply != 0) {
            c9636g = new C9636g((Function) Apply);
        }
        return (InterfaceC9641mj) c9636g;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.lang.Object, java.util.function.Function] */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v7 */
    @Override // com.byazt.p634rp.InterfaceC9814mg
    public InterfaceC9641mj createTTVideoPlayer(Context context, String str) {
        if (this.f44082a != null) {
            return this.f44082a.createTTVideoPlayer(context, str);
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 2);
        sparseArray.put(1, context);
        sparseArray.put(2, str);
        ?? Apply = this.f44083vf.apply(sparseArray);
        ?? c9636g = Apply;
        if (Apply != 0) {
            c9636g = new C9636g((Function) Apply);
        }
        return (InterfaceC9641mj) c9636g;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, java.util.function.Function] */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v8 */
    @Override // com.byazt.p634rp.InterfaceC9814mg
    public InterfaceC9643vf createVideoCacheDir() {
        if (this.f44082a != null) {
            return this.f44082a.createVideoCacheDir();
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 7);
        ?? Apply = this.f44083vf.apply(sparseArray);
        ?? c9633a = Apply;
        if (Apply != 0) {
            c9633a = new C9633a((Function) Apply);
        }
        return (InterfaceC9643vf) c9633a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, java.util.function.Function] */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v8 */
    @Override // com.byazt.p634rp.InterfaceC9814mg
    public InterfaceC9635fo createVideoPreload() {
        if (this.f44082a != null) {
            return this.f44082a.createVideoPreload();
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 6);
        ?? Apply = this.f44083vf.apply(sparseArray);
        ?? c9640l = Apply;
        if (Apply != 0) {
            c9640l = new C9640l((Function) Apply);
        }
        return (InterfaceC9635fo) c9640l;
    }

    @Override // com.byazt.p634rp.InterfaceC9814mg
    public int getLiveSupportCode() {
        if (this.f44082a != null) {
            return this.f44082a.getLiveSupportCode();
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 8);
        return ((Integer) this.f44083vf.apply(sparseArray)).intValue();
    }

    @Override // com.byazt.p634rp.InterfaceC9814mg
    public boolean isTTVideoOk() {
        if (this.f44082a != null) {
            return this.f44082a.isTTVideoOk();
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 4);
        return ((Boolean) this.f44083vf.apply(sparseArray)).booleanValue();
    }

    @Override // com.byazt.p634rp.InterfaceC9814mg
    public void openDebugLog(boolean z) {
        if (this.f44082a != null) {
            this.f44082a.openDebugLog(z);
            return;
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 5);
        sparseArray.put(1, Boolean.valueOf(z));
        this.f44083vf.apply(sparseArray);
    }

    @Override // com.byazt.p634rp.InterfaceC9814mg
    public void preloadTTVideo(Context context, String str, int i, String[] strArr, long[] jArr, boolean z) {
        if (this.f44082a != null) {
            this.f44082a.preloadTTVideo(context, str, i, strArr, jArr, z);
            return;
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 3);
        sparseArray.put(1, context);
        sparseArray.put(2, str);
        sparseArray.put(3, Integer.valueOf(i));
        sparseArray.put(4, strArr);
        sparseArray.put(5, jArr);
        sparseArray.put(6, Boolean.valueOf(z));
        this.f44083vf.apply(sparseArray);
    }
}
