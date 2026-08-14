package com.taobao.android.megadesign.anim.lottie.delegate;

import com.airbnb.lottie.LottieAnimationView;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.TextDelegate;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: MATextDelegate.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(m86441bv = {1, 0, 3}, m86442d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004B\u0011\b\u0016\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007J\u0010\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000b¨\u0006\f"}, m86443d2 = {"Lcom/taobao/android/megadesign/anim/lottie/delegate/MATextDelegate;", "Lcom/airbnb/lottie/TextDelegate;", "animationView", "Lcom/airbnb/lottie/LottieAnimationView;", "(Lcom/airbnb/lottie/LottieAnimationView;)V", "drawable", "Lcom/airbnb/lottie/LottieDrawable;", "(Lcom/airbnb/lottie/LottieDrawable;)V", "init", "", "data", "", "megaDesign_release"}, m86444k = 1, m86445mv = {1, 4, 1})
public final class MATextDelegate extends TextDelegate {
    public MATextDelegate(@Nullable LottieAnimationView lottieAnimationView) {
        super(lottieAnimationView);
    }

    public MATextDelegate(@Nullable LottieDrawable lottieDrawable) {
        super(lottieDrawable);
    }

    public final void init(@Nullable String data) {
        JSONArray array;
        try {
            array = JSON.parseArray(data);
        } catch (Throwable unused) {
            array = null;
        }
        if (array != null) {
            for (Object obj : array) {
                boolean z = obj instanceof JSONObject;
                JSONObject jSONObject = (JSONObject) (!z ? null : obj);
                String string = jSONObject != null ? jSONObject.getString("key") : null;
                if (!z) {
                    obj = null;
                }
                JSONObject jSONObject2 = (JSONObject) obj;
                setText(string, jSONObject2 != null ? jSONObject2.getString("value") : null);
            }
        }
    }
}
