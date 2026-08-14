package com.byazt.p666sx;

import android.util.SparseArray;
import com.byazt.evl.C7714t;
import com.byazt.p652sh.C9924l;
import com.byazt.p652sh.C9925lg;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.openvk.api.proto.ValueSet;
import com.bytedance.sdk.openadsdk.TTAdNative;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.function.Function;

/* JADX INFO: renamed from: com.byazt.sx.dt */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 2240, 71})
public class C10070dt implements Function<SparseArray<Object>, Object> {

    /* JADX INFO: renamed from: vf */
    public final TTAdNative.NativeAdListener f45494vf;

    public C10070dt(TTAdNative.NativeAdListener nativeAdListener) {
        this.f45494vf = nativeAdListener;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // java.util.function.Function
    public Object apply(SparseArray<Object> sparseArray) {
        if (this.f45494vf == null) {
            return null;
        }
        ValueSet valueSetM33661a = C7714t.m33660vf(sparseArray).m33661a();
        switch (valueSetM33661a.intValue(-99999987)) {
            case 143101:
                this.f45494vf.onError(valueSetM33661a.intValue(0), valueSetM33661a.stringValue(1));
                return null;
            case 143102:
                List arrayList = (List) valueSetM33661a.objectValue(0, List.class);
                if (arrayList == null) {
                    arrayList = new ArrayList(0);
                }
                ArrayList arrayList2 = new ArrayList();
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    arrayList2.add(new C9924l(C9925lg.m47917vf(it.next())));
                }
                this.f45494vf.onNativeAdLoad(arrayList2);
                return null;
            default:
                return null;
        }
    }
}
