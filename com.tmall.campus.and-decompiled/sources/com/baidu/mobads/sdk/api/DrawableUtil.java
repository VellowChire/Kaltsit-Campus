package com.baidu.mobads.sdk.api;

import com.baidu.mobads.proxy.C5662R;
import com.baidu.mobads.sdk.internal.p232b.C5721a;

/* JADX INFO: loaded from: classes2.dex */
public class DrawableUtil {
    public static Integer getDrawableId(String str) {
        if ("blur_bg_white".equals(str)) {
            return Integer.valueOf(C5662R.drawable.bd_bg_blur_white);
        }
        if (C5721a.a.f21214b.equals(str)) {
            return Integer.valueOf(C5662R.drawable.bd_rsp_small_red_heart);
        }
        if (C5721a.a.f21170a.equals(str)) {
            return Integer.valueOf(C5662R.drawable.bd_rsp_big_red_heart);
        }
        return null;
    }
}
