package com.byazt.p679tl;

import android.content.Context;
import android.os.Looper;
import android.util.SparseArray;
import com.byazt.hia.C8133vf;
import com.byazt.p473jz.C8582a;
import com.byazt.p473jz.C8583vf;
import com.byazt.p610qo.ATSKeep;
import com.byazt.p611qp.C9633a;
import com.byazt.p611qp.C9636g;
import com.byazt.p611qp.C9640l;
import com.byazt.p611qp.InterfaceC9635fo;
import com.byazt.p611qp.InterfaceC9641mj;
import com.byazt.p611qp.InterfaceC9643vf;
import com.byazt.p634rp.InterfaceC9814mg;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p684ts.C10151vf;
import com.byazt.wsb.C10550vf;
import java.util.function.Function;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.tl.vf */
/* JADX INFO: loaded from: classes4.dex */
@ATSKeep
@InterfaceC10114vf(m49241vf = {0, 1, 1537, 16})
public class C10126vf implements InterfaceC9814mg, Function {
    @Override // java.util.function.Function
    public Object apply(Object obj) {
        SparseArray sparseArray = (SparseArray) obj;
        switch (((Integer) sparseArray.get(0)).intValue()) {
            case 1:
                InterfaceC9641mj interfaceC9641mjCreateTTLiveVideoPlayer = createTTLiveVideoPlayer((Context) sparseArray.get(1), ((Boolean) sparseArray.get(2)).booleanValue(), ((Long) sparseArray.get(3)).longValue(), (JSONObject) sparseArray.get(4), (Looper) sparseArray.get(5));
                return interfaceC9641mjCreateTTLiveVideoPlayer != null ? new C9636g(interfaceC9641mjCreateTTLiveVideoPlayer) : interfaceC9641mjCreateTTLiveVideoPlayer;
            case 2:
                InterfaceC9641mj interfaceC9641mjCreateTTVideoPlayer = createTTVideoPlayer((Context) sparseArray.get(1), (String) sparseArray.get(2));
                return interfaceC9641mjCreateTTVideoPlayer != null ? new C9636g(interfaceC9641mjCreateTTVideoPlayer) : interfaceC9641mjCreateTTVideoPlayer;
            case 3:
                preloadTTVideo((Context) sparseArray.get(1), (String) sparseArray.get(2), ((Integer) sparseArray.get(3)).intValue(), (String[]) sparseArray.get(4), (long[]) sparseArray.get(5), ((Boolean) sparseArray.get(6)).booleanValue());
                return null;
            case 4:
                return Boolean.valueOf(isTTVideoOk());
            case 5:
                openDebugLog(((Boolean) sparseArray.get(1)).booleanValue());
                return null;
            case 6:
                InterfaceC9635fo interfaceC9635foCreateVideoPreload = createVideoPreload();
                return interfaceC9635foCreateVideoPreload != null ? new C9640l(interfaceC9635foCreateVideoPreload) : interfaceC9635foCreateVideoPreload;
            case 7:
                InterfaceC9643vf interfaceC9643vfCreateVideoCacheDir = createVideoCacheDir();
                return interfaceC9643vfCreateVideoCacheDir != null ? new C9633a(interfaceC9643vfCreateVideoCacheDir) : interfaceC9643vfCreateVideoCacheDir;
            case 8:
                return Integer.valueOf(getLiveSupportCode());
            default:
                return null;
        }
    }

    @Override // com.byazt.p634rp.InterfaceC9814mg
    public int getLiveSupportCode() {
        return 0;
    }

    @Override // com.byazt.p634rp.InterfaceC9814mg
    public InterfaceC9641mj createTTLiveVideoPlayer(Context context, boolean z, long j, JSONObject jSONObject, Looper looper) {
        return new C8133vf(context, z, j, jSONObject, looper);
    }

    @Override // com.byazt.p634rp.InterfaceC9814mg
    public InterfaceC9641mj createTTVideoPlayer(Context context, String str) {
        return new C8582a(context, str);
    }

    @Override // com.byazt.p634rp.InterfaceC9814mg
    public void preloadTTVideo(Context context, String str, int i, String[] strArr, long[] jArr, boolean z) {
        C8582a.m39716vf(context, str, i, strArr, jArr, z);
    }

    @Override // com.byazt.p634rp.InterfaceC9814mg
    public boolean isTTVideoOk() {
        return C8582a.m39720vf();
    }

    @Override // com.byazt.p634rp.InterfaceC9814mg
    public void openDebugLog(boolean z) {
        C8583vf.m39728vf(z);
    }

    @Override // com.byazt.p634rp.InterfaceC9814mg
    public InterfaceC9635fo createVideoPreload() {
        return new C10151vf();
    }

    @Override // com.byazt.p634rp.InterfaceC9814mg
    public InterfaceC9643vf createVideoCacheDir() {
        return new C10550vf();
    }
}
