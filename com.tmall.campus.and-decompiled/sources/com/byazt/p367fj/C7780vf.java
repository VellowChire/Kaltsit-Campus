package com.byazt.p367fj;

import android.util.SparseArray;
import com.byazt.evl.C7714t;
import com.byazt.p652sh.C9920g;
import com.byazt.p652sh.C9925lg;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.openvk.api.proto.ValueSet;
import com.bytedance.sdk.openadsdk.TTFeedAd;
import java.util.function.Function;

/* JADX INFO: renamed from: com.byazt.fj.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 937, 16})
public class C7780vf implements Function<SparseArray<Object>, Object> {

    /* JADX INFO: renamed from: a */
    public final TTFeedAd.VideoAdListener f33259a;

    /* JADX INFO: renamed from: vf */
    public ValueSet f33260vf = C7714t.f32900vf;

    public C7780vf(TTFeedAd.VideoAdListener videoAdListener) {
        this.f33259a = videoAdListener;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // java.util.function.Function
    public Object apply(SparseArray<Object> sparseArray) {
        if (this.f33259a == null) {
            return null;
        }
        ValueSet valueSetM33661a = C7714t.m33660vf(sparseArray).m33661a();
        switch (valueSetM33661a.intValue(-99999987)) {
            case 161101:
                this.f33259a.onVideoLoad(new C9920g(C9925lg.m47917vf(valueSetM33661a.objectValue(0, Object.class))));
                return null;
            case 161102:
                this.f33259a.onVideoError(valueSetM33661a.intValue(0), valueSetM33661a.intValue(1));
                return null;
            case 161103:
                this.f33259a.onVideoAdPaused(new C9920g(C9925lg.m47917vf(valueSetM33661a.objectValue(0, Object.class))));
                return null;
            case 161104:
                this.f33259a.onVideoAdStartPlay(new C9920g(C9925lg.m47917vf(valueSetM33661a.objectValue(0, Object.class))));
                return null;
            case 161105:
                this.f33259a.onVideoAdContinuePlay(new C9920g(C9925lg.m47917vf(valueSetM33661a.objectValue(0, Object.class))));
                return null;
            case 161106:
                this.f33259a.onProgressUpdate(valueSetM33661a.longValue(0), valueSetM33661a.longValue(1));
                return null;
            case 161107:
                this.f33259a.onVideoAdComplete(new C9920g(C9925lg.m47917vf(valueSetM33661a.objectValue(0, Object.class))));
                return null;
            default:
                return null;
        }
    }
}
