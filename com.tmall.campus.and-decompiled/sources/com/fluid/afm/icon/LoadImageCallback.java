package com.fluid.afm.icon;

import android.graphics.drawable.Drawable;
import android.os.Looper;
import android.widget.TextView;
import com.fluid.afm.func.Callback;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes4.dex */
public class LoadImageCallback implements Callback<Drawable> {
    private final WeakReference<TextView> mReference;

    public LoadImageCallback(TextView textView) {
        this.mReference = new WeakReference<>(textView);
    }

    @Override // com.fluid.afm.func.Callback
    public void onSuccess(Drawable drawable) {
        if (this.mReference.get() != null) {
            TextView textView = this.mReference.get();
            if (Looper.myLooper() == Looper.getMainLooper()) {
                textView.setText(textView.getText());
            } else {
                textView.postInvalidate();
            }
        }
        LoadIconUtil.check();
    }

    @Override // com.fluid.afm.func.Callback
    public void onFail() {
        LoadIconUtil.check();
    }
}
