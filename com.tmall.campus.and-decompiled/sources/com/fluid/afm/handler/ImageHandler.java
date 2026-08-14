package com.fluid.afm.handler;

import android.content.Context;
import android.graphics.drawable.Drawable;
import com.fluid.afm.func.Callback;

/* JADX INFO: loaded from: classes4.dex */
public interface ImageHandler {
    void loadImage(Context context, String str, int i, int i2, Callback<Drawable> callback);

    void loadImage(Context context, String str, Callback<Drawable> callback);

    Drawable loadImageSync(Context context, String str);

    Drawable loadImageSync(Context context, String str, int i, int i2);
}
