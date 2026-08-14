package com.byazt.p271az;

import android.os.Build;
import com.byazt.p675tg.InterfaceC10114vf;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.az.my */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 315, 1396})
public class C7098my {

    /* JADX INFO: renamed from: a */
    public static int f29417a = 0;

    /* JADX INFO: renamed from: t */
    public static int f29418t = 1;

    /* JADX INFO: renamed from: vf */
    public static int f29419vf;

    /* JADX INFO: renamed from: vf */
    public static void m28614vf(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("app_common_config");
        if (jSONObjectOptJSONObject2 == null || (jSONObjectOptJSONObject = jSONObjectOptJSONObject2.optJSONObject("ugen_image_load_config")) == null) {
            return;
        }
        f29419vf = jSONObjectOptJSONObject.optInt("api", 0);
        f29417a = jSONObjectOptJSONObject.optInt("size_limit", 0);
        f29418t = jSONObjectOptJSONObject.optInt("zip_level", 1);
    }

    /* JADX INFO: renamed from: vf */
    public static int m28613vf(int i, int i2) {
        if (f29419vf <= 0 || Build.VERSION.SDK_INT > f29419vf || i == 0 || i2 == 0) {
            return 1;
        }
        int i3 = f29417a;
        if (i >= i3 || i2 >= i3) {
            return Math.max(1, f29418t);
        }
        return 1;
    }
}
