package com.byazt.p752ws;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.view.DisplayCutout;
import android.view.View;
import android.view.Window;
import android.view.WindowInsets;
import com.byazt.p271az.C7088k;
import com.byazt.p429ia.AbstractC8219i;
import com.byazt.p429ia.C8213cz;
import com.byazt.p429ia.C8232w;
import com.byazt.p575oy.C9397gn;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import java.lang.ref.WeakReference;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.ws.lg */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, TTAdConstant.VALUE_CLICK_AREA_OTHER, 68})
public class C10524lg extends AbstractC8219i<JSONObject, JSONObject> {

    /* JADX INFO: renamed from: a */
    public C7088k f48008a;

    /* JADX INFO: renamed from: vf */
    public WeakReference<C9397gn> f48009vf;

    /* JADX INFO: renamed from: vf */
    public static void m51456vf(C8213cz c8213cz, C7088k c7088k, C9397gn c9397gn) {
        c8213cz.m37276vf("getDeviceInfo", (AbstractC8219i<?, ?>) new C10524lg(c9397gn, c7088k));
    }

    public C10524lg(C9397gn c9397gn, C7088k c7088k) {
        this.f48009vf = new WeakReference<>(c9397gn);
        this.f48008a = c7088k;
    }

    @Override // com.byazt.p429ia.AbstractC8219i
    /* JADX INFO: renamed from: vf, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public JSONObject mo34650vf(JSONObject jSONObject, C8232w c8232w) throws Exception {
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.putOpt("safeArea", m51455t());
        C7088k c7088k = this.f48008a;
        if (c7088k != null) {
            jSONObject2.put("disableSafeArea", c7088k.m28222gn());
        }
        return jSONObject2;
    }

    /* JADX INFO: renamed from: t */
    private JSONObject m51455t() {
        C9397gn c9397gn;
        Context context;
        Window window;
        View decorView;
        WindowInsets rootWindowInsets;
        WeakReference<C9397gn> weakReference = this.f48009vf;
        if (weakReference == null || (c9397gn = weakReference.get()) == null || (context = c9397gn.getContext()) == null || !(context instanceof Activity) || (window = ((Activity) context).getWindow()) == null || (decorView = window.getDecorView()) == null || Build.VERSION.SDK_INT < 28 || (rootWindowInsets = decorView.getRootWindowInsets()) == null) {
            return null;
        }
        DisplayCutout displayCutout = rootWindowInsets.getDisplayCutout();
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("top", displayCutout.getSafeInsetTop());
            jSONObject.put("bottom", displayCutout.getSafeInsetBottom());
            jSONObject.put("left", displayCutout.getSafeInsetLeft());
            jSONObject.put("right", displayCutout.getSafeInsetRight());
            return jSONObject;
        } catch (JSONException e) {
            throw new RuntimeException(e);
        }
    }
}
