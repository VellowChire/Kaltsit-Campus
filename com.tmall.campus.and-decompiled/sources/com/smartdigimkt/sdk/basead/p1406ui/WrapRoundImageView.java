package com.smartdigimkt.sdk.basead.p1406ui;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.AttributeSet;
import android.view.ViewGroup;
import com.smartdigimkt.p1423v3.AbstractC19107d;
import com.smartdigimkt.sdk.basead.p1406ui.component.RoundImageView;

/* JADX INFO: loaded from: classes6.dex */
public class WrapRoundImageView extends RoundImageView {
    public WrapRoundImageView(Context context) {
        super(context);
    }

    public int[] setBitmapAndResize(Bitmap bitmap, int i, int i2) {
        if (bitmap == null) {
            return null;
        }
        setImageBitmap(bitmap);
        if (i > 0 && i2 > 0) {
            try {
                int[] iArrM78053a = AbstractC19107d.m78053a(i, i2, bitmap.getWidth() / bitmap.getHeight());
                ViewGroup.LayoutParams layoutParams = getLayoutParams();
                if (layoutParams != null) {
                    layoutParams.width = iArrM78053a[0];
                    layoutParams.height = iArrM78053a[1];
                    setLayoutParams(layoutParams);
                    return iArrM78053a;
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        return null;
    }

    public WrapRoundImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}
