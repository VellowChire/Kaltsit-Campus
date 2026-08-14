package com.anythink.core.common.p202v;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.TouchDelegate;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.Toast;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import com.anythink.core.common.p117d.C4569s;
import com.anythink.core.common.p202v.p203a.C5169f;

/* JADX INFO: renamed from: com.anythink.core.common.v.ak */
/* JADX INFO: loaded from: classes2.dex */
public final class C5180ak {

    /* JADX INFO: renamed from: a */
    private static boolean f17573a = false;

    /* JADX INFO: renamed from: b */
    private static final Object f17574b = new Object();

    /* JADX INFO: renamed from: c */
    private static TypedValue f17575c;

    /* JADX INFO: renamed from: a */
    private static void m14361a(final View view, final int i) {
        final View view2 = (View) view.getParent();
        if (view2 != null) {
            view2.post(new Runnable() { // from class: com.anythink.core.common.v.ak.1
                @Override // java.lang.Runnable
                public final void run() {
                    Rect rect = new Rect();
                    view.getHitRect(rect);
                    int i2 = rect.top;
                    int i3 = i;
                    rect.top = i2 - i3;
                    rect.bottom += i3;
                    rect.left -= i3;
                    rect.right += i3;
                    view2.setTouchDelegate(new TouchDelegate(rect, view));
                }
            });
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m14360a(final View view, final float f) {
        final View view2 = (View) view.getParent();
        if (view2 != null) {
            view2.post(new Runnable() { // from class: com.anythink.core.common.v.ak.2
                @Override // java.lang.Runnable
                public final void run() {
                    Rect rect = new Rect();
                    view.getHitRect(rect);
                    int iWidth = ((int) (rect.width() * (f - 1.0f))) / 2;
                    int iHeight = ((int) (rect.height() * (f - 1.0f))) / 2;
                    int i = rect.top;
                    if (i - iHeight < 0) {
                        rect.top = 0;
                    } else {
                        rect.top = i - iHeight;
                    }
                    if (rect.bottom + iHeight > view2.getHeight()) {
                        rect.bottom = view2.getHeight();
                    } else {
                        rect.bottom += iHeight;
                    }
                    int i2 = rect.left;
                    if (i2 - iWidth < 0) {
                        rect.left = 0;
                    } else {
                        rect.left = i2 - iWidth;
                    }
                    if (rect.right + iWidth > view2.getWidth()) {
                        rect.right = view2.getWidth();
                    } else {
                        rect.right += iWidth;
                    }
                    view2.setTouchDelegate(new TouchDelegate(rect, view));
                }
            });
        }
    }

    /* JADX INFO: renamed from: a */
    private static Path m14355a(int i, int i2, int i3) {
        Path path = new Path();
        float f = i;
        path.moveTo(f, 0.0f);
        float f2 = i2 - i;
        path.lineTo(f2, 0.0f);
        float f3 = i2;
        path.quadTo(f3, 0.0f, f3, f);
        float f4 = i3 - i;
        path.lineTo(f3, f4);
        float f5 = i3;
        path.quadTo(f3, f5, f2, f5);
        path.lineTo(f, f5);
        path.quadTo(0.0f, f5, 0.0f, f4);
        path.lineTo(0.0f, f);
        path.quadTo(0.0f, 0.0f, f, 0.0f);
        path.close();
        return path;
    }

    /* JADX INFO: renamed from: a */
    public static void m14357a(Canvas canvas, int i, int i2, int i3) {
        try {
            Paint paint = new Paint(1);
            paint.setColor(-1);
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
            Canvas canvas2 = new Canvas(bitmapCreateBitmap);
            Path path = new Path();
            float f = i3;
            path.moveTo(f, 0.0f);
            float f2 = i - i3;
            path.lineTo(f2, 0.0f);
            float f3 = i;
            path.quadTo(f3, 0.0f, f3, f);
            float f4 = i2 - i3;
            path.lineTo(f3, f4);
            float f5 = i2;
            path.quadTo(f3, f5, f2, f5);
            path.lineTo(f, f5);
            path.quadTo(0.0f, f5, 0.0f, f4);
            path.lineTo(0.0f, f);
            path.quadTo(0.0f, 0.0f, f, 0.0f);
            path.close();
            canvas2.drawPath(path, paint);
            paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
            canvas.drawBitmap(bitmapCreateBitmap, 0.0f, 0.0f, paint);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m14358a(Canvas canvas, int i, int i2, RectF rectF) {
        try {
            Paint paint = new Paint(1);
            paint.setColor(-1);
            paint.setStyle(Paint.Style.FILL);
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
            new Canvas(bitmapCreateBitmap).drawArc(rectF, 0.0f, 180.0f, true, paint);
            paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
            canvas.drawBitmap(bitmapCreateBitmap, 0.0f, 0.0f, paint);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    public static int[] m14366a(int i, int i2, float f) {
        if (f > i / i2) {
            i2 = (int) Math.ceil(r0 / f);
        } else {
            i = (int) Math.ceil(r1 * f);
        }
        return new int[]{i, i2};
    }

    /* JADX INFO: renamed from: a */
    public static void m14359a(View view) {
        if (view != null) {
            try {
                ViewParent parent = view.getParent();
                if (parent instanceof ViewGroup) {
                    ((ViewGroup) parent).removeView(view);
                }
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: renamed from: b */
    private static boolean m14367b(View view, float f) {
        if (view != null) {
            Rect rect = new Rect();
            if (view.getLocalVisibleRect(rect) && rect.top >= 0 && rect.bottom <= view.getHeight() && rect.height() > view.getHeight() * f) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    private static void m14364a(boolean z) {
        f17573a = z;
    }

    /* JADX INFO: renamed from: b */
    private static boolean m14368b(View view, C5169f.b bVar) {
        if (view != null && view.getParent() != null && bVar != null) {
            Object parent = view.getParent();
            if ((parent instanceof View) && bVar.m14273a((View) parent, view, 80, 0) && !f17573a) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    private static Drawable m14356a(@NonNull Context context, @DrawableRes int i) {
        if (context == null) {
            return null;
        }
        return context.getDrawable(i);
    }

    /* JADX INFO: renamed from: a */
    private static void m14362a(View view, int i, int i2) {
        if (view != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            layoutParams.width = i;
            layoutParams.height = i2;
            view.setLayoutParams(layoutParams);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m14363a(final ViewGroup viewGroup) {
        if (viewGroup == null) {
            return;
        }
        try {
            viewGroup.postDelayed(new Runnable() { // from class: com.anythink.core.common.v.ak.3
                @Override // java.lang.Runnable
                public final void run() {
                    Rect rect = new Rect();
                    viewGroup.getGlobalVisibleRect(rect);
                    int iWidth = rect.width() * rect.height();
                    DisplayMetrics displayMetrics = viewGroup.getContext().getResources().getDisplayMetrics();
                    if (iWidth / (displayMetrics.widthPixels * displayMetrics.heightPixels) >= 0.8f) {
                        return;
                    }
                    Context contextM8317g = C4569s.m8182b().m8317g();
                    try {
                        String string = contextM8317g.getString(C5202p.m14641a(contextM8317g, "splash_ad_container_error", "string"));
                        if (TextUtils.isEmpty(string)) {
                            return;
                        }
                        Toast.makeText(contextM8317g, string, 1).show();
                    } catch (Throwable unused) {
                    }
                }
            }, 500L);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m14365a(View view, C5169f.b bVar) {
        if (view != null && view.getParent() != null && bVar != null) {
            Object parent = view.getParent();
            if ((parent instanceof View) && bVar.m14273a((View) parent, view, 80, 0) && !f17573a) {
                return true;
            }
        }
        return false;
    }
}
