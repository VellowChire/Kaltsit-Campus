package com.byazt.p666sx;

import android.util.SparseArray;
import com.byazt.evl.C7714t;
import com.byazt.p652sh.C9930y;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.openvk.api.proto.ValueSet;
import com.bytedance.sdk.openadsdk.TTAdNative;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.function.Function;

/* JADX INFO: renamed from: com.byazt.sx.vf */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 2240, 16})
public class C10073vf implements Function<SparseArray<Object>, Object> {

    /* JADX INFO: renamed from: vf */
    public final TTAdNative.DrawFeedAdListener f45497vf;

    public C10073vf(TTAdNative.DrawFeedAdListener drawFeedAdListener) {
        this.f45497vf = drawFeedAdListener;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // java.util.function.Function
    public Object apply(SparseArray<Object> sparseArray) {
        if (this.f45497vf == null) {
            return null;
        }
        ValueSet valueSetM33661a = C7714t.m33660vf(sparseArray).m33661a();
        switch (valueSetM33661a.intValue(-99999987)) {
            case 172101:
                this.f45497vf.onError(valueSetM33661a.intValue(0), valueSetM33661a.stringValue(1));
                return null;
            case 172102:
                List arrayList = (List) valueSetM33661a.objectValue(0, List.class);
                if (arrayList == null) {
                    arrayList = new ArrayList(0);
                }
                ArrayList arrayList2 = new ArrayList();
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    arrayList2.add(new C9930y((Function) it.next()));
                }
                this.f45497vf.onDrawFeedAdLoad(arrayList2);
                return null;
            default:
                return null;
        }
    }
}
