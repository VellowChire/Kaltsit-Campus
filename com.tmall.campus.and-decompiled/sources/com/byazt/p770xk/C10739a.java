package com.byazt.p770xk;

import android.util.SparseArray;
import com.byazt.evl.C7714t;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.openvk.api.proto.ValueSet;
import com.bytedance.sdk.openadsdk.TTNativeAd;
import java.util.function.Function;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.xk.a */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 18, 63})
public class C10739a implements Function<SparseArray<Object>, Object> {

    /* JADX INFO: renamed from: vf */
    public final TTNativeAd.EasyPlayWidgetListener f49151vf;

    public C10739a(TTNativeAd.EasyPlayWidgetListener easyPlayWidgetListener) {
        this.f49151vf = easyPlayWidgetListener;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // java.util.function.Function
    public Object apply(SparseArray<Object> sparseArray) {
        if (this.f49151vf == null) {
            return null;
        }
        ValueSet valueSetM33661a = C7714t.m33660vf(sparseArray).m33661a();
        switch (valueSetM33661a.intValue(-99999987)) {
            case 144101:
                this.f49151vf.onInfo((JSONObject) valueSetM33661a.objectValue(0, JSONObject.class));
                return null;
            case 144102:
                return this.f49151vf.getEstimatedInteractionArea();
            case 144103:
                this.f49151vf.onCanRenderSuccess((JSONObject) valueSetM33661a.objectValue(0, JSONObject.class));
                return null;
            case 144104:
                this.f49151vf.onCanRenderFail((JSONObject) valueSetM33661a.objectValue(0, JSONObject.class));
                return null;
            case 144105:
                this.f49151vf.onClose();
                return null;
            default:
                return null;
        }
    }
}
