package com.byazt.p398gu;

import android.util.SparseArray;
import com.byazt.evl.C7714t;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.openvk.api.proto.ValueSet;
import com.bytedance.sdk.openadsdk.TTAppDownloadListener;
import java.util.function.Function;

/* JADX INFO: renamed from: com.byazt.gu.t */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 2247, 15})
public class C8062t implements Function<SparseArray<Object>, Object> {

    /* JADX INFO: renamed from: vf */
    public final TTAppDownloadListener f34831vf;

    public C8062t(TTAppDownloadListener tTAppDownloadListener) {
        this.f34831vf = tTAppDownloadListener;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // java.util.function.Function
    public Object apply(SparseArray<Object> sparseArray) {
        if (this.f34831vf == null) {
            return null;
        }
        ValueSet valueSetM33661a = C7714t.m33660vf(sparseArray).m33661a();
        switch (valueSetM33661a.intValue(-99999987)) {
            case 221101:
                this.f34831vf.onIdle();
                return null;
            case 221102:
                this.f34831vf.onDownloadActive(valueSetM33661a.longValue(0), valueSetM33661a.longValue(1), valueSetM33661a.stringValue(2), valueSetM33661a.stringValue(3));
                return null;
            case 221103:
                this.f34831vf.onDownloadPaused(valueSetM33661a.longValue(0), valueSetM33661a.longValue(1), valueSetM33661a.stringValue(2), valueSetM33661a.stringValue(3));
                return null;
            case 221104:
                this.f34831vf.onDownloadFailed(valueSetM33661a.longValue(0), valueSetM33661a.longValue(1), valueSetM33661a.stringValue(2), valueSetM33661a.stringValue(3));
                return null;
            case 221105:
                this.f34831vf.onDownloadFinished(valueSetM33661a.longValue(0), valueSetM33661a.stringValue(1), valueSetM33661a.stringValue(2));
                return null;
            case 221106:
                this.f34831vf.onInstalled(valueSetM33661a.stringValue(0), valueSetM33661a.stringValue(1));
                return null;
            default:
                return null;
        }
    }
}
