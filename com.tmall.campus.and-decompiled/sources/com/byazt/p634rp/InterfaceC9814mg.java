package com.byazt.p634rp;

import android.content.Context;
import android.os.Looper;
import com.byazt.p611qp.InterfaceC9635fo;
import com.byazt.p611qp.InterfaceC9641mj;
import com.byazt.p611qp.InterfaceC9643vf;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.rp.mg */
/* JADX INFO: loaded from: classes3.dex */
public interface InterfaceC9814mg {
    InterfaceC9641mj createTTLiveVideoPlayer(Context context, boolean z, long j, JSONObject jSONObject, Looper looper);

    InterfaceC9641mj createTTVideoPlayer(Context context, String str);

    InterfaceC9643vf createVideoCacheDir();

    InterfaceC9635fo createVideoPreload();

    int getLiveSupportCode();

    boolean isTTVideoOk();

    void openDebugLog(boolean z);

    void preloadTTVideo(Context context, String str, int i, String[] strArr, long[] jArr, boolean z);
}
