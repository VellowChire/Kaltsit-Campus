package p007cj.mobile;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.widget.FrameLayout;

/* JADX INFO: loaded from: classes.dex */
public final class _ax {
    /* JADX INFO: renamed from: _a */
    public static void m426_a(Context context, Bitmap bitmap, FrameLayout frameLayout) {
        Bitmap bitmapM391_a;
        if (context == null || bitmap == null || frameLayout == null) {
            return;
        }
        try {
            bitmapM391_a = _ac.m391_a(bitmap);
        } catch (Exception unused) {
            bitmapM391_a = null;
        }
        if (bitmapM391_a != null) {
            frameLayout.setBackground(new BitmapDrawable(context.getResources(), bitmapM391_a));
        } else {
            frameLayout.setBackgroundColor(-16777216);
        }
    }
}
