package com.kwad.sdk.p1084c.p1085a;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Insets;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.os.Build;
import android.os.SystemClock;
import android.text.SpannableString;
import android.text.TextPaint;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.Display;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowInsets;
import android.view.WindowManager;
import android.view.WindowMetrics;
import android.view.inputmethod.InputMethodManager;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.annotation.ColorInt;
import androidx.annotation.ColorRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwad.sdk.core.view.C15215b;
import com.kwad.sdk.utils.C15547ab;
import com.taobao.android.dinamicx.view.richtext.node.TextNode;
import com.taobao.android.weex_framework.util.AtomString;

/* JADX INFO: renamed from: com.kwad.sdk.c.a.a */
/* JADX INFO: loaded from: classes5.dex */
public final class C14445a {
    private static int aJb;
    private static long alz;

    /* JADX INFO: renamed from: a */
    public static int m66635a(Context context, float f) {
        return (int) ((f * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    public static int px2dip(Context context, float f) {
        return (int) ((f / context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    /* JADX INFO: renamed from: h */
    public static int m66659h(Context context, int i) {
        return context.getResources().getDimensionPixelSize(i);
    }

    /* JADX INFO: renamed from: b */
    public static int m66640b(Context context, float f) {
        return m66634a(2, f, context);
    }

    /* JADX INFO: renamed from: a */
    private static int m66634a(int i, float f, Context context) {
        float fApplyDimension = TypedValue.applyDimension(2, f, context.getResources().getDisplayMetrics());
        int i2 = (int) (fApplyDimension >= 0.0f ? fApplyDimension + 0.5f : fApplyDimension - 0.5f);
        if (i2 != 0) {
            return i2;
        }
        if (f == 0.0f) {
            return 0;
        }
        return f > 0.0f ? 1 : -1;
    }

    /* JADX INFO: renamed from: J */
    public static boolean m66630J(View view) {
        return (view.getSystemUiVisibility() & 1024) == 1024;
    }

    /* JADX INFO: renamed from: f */
    public static boolean m66656f(Activity activity) {
        return m66653e(activity.getWindow());
    }

    /* JADX INFO: renamed from: e */
    private static boolean m66653e(Window window) {
        return (window.getAttributes().flags & 1024) == 1024;
    }

    /* JADX INFO: renamed from: a */
    public static void m66637a(View.OnClickListener onClickListener, View... viewArr) {
        for (View view : viewArr) {
            view.setOnClickListener(onClickListener);
        }
    }

    /* JADX INFO: renamed from: by */
    public static int m66648by(Context context) {
        try {
            Integer num = (Integer) C15547ab.callMethod((InputMethodManager) context.getSystemService("input_method"), "getInputMethodWindowVisibleHeight", new Object[0]);
            if (num == null) {
                return -1;
            }
            return num.intValue();
        } catch (Exception unused) {
            return -1;
        }
    }

    /* JADX INFO: renamed from: bz */
    public static int m66649bz(@Nullable Context context) {
        return px2dip(context, getStatusBarHeight(context));
    }

    public static int getStatusBarHeight(@Nullable Context context) {
        int i = aJb;
        if (i > 0 || context == null) {
            return i;
        }
        int identifier = context.getResources().getIdentifier("status_bar_height", "dimen", "android");
        if (identifier > 0) {
            aJb = context.getResources().getDimensionPixelSize(identifier);
        } else {
            try {
                aJb = context.getResources().getDimensionPixelSize(((Integer) C15547ab.getField("com.android.internal.R$dimen", "status_bar_height")).intValue());
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        if (aJb <= 0) {
            aJb = m66635a(context, 25.0f);
        }
        return aJb;
    }

    @Deprecated
    /* JADX INFO: renamed from: g */
    public static int m66657g(@NonNull Activity activity) {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        activity.getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
        return displayMetrics.heightPixels;
    }

    @Deprecated
    /* JADX INFO: renamed from: h */
    public static int m66658h(@NonNull Activity activity) {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        activity.getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
        return displayMetrics.widthPixels;
    }

    @Deprecated
    public static int getScreenHeight(@Nullable Context context) {
        if (context == null) {
            return 0;
        }
        try {
            DisplayMetrics displayMetrics = new DisplayMetrics();
            WindowManager windowManager = (WindowManager) context.getSystemService(AtomString.ATOM_EXT_window);
            if (Build.VERSION.SDK_INT >= 35) {
                WindowMetrics currentWindowMetrics = windowManager.getCurrentWindowMetrics();
                Rect bounds = currentWindowMetrics.getBounds();
                Insets insets = currentWindowMetrics.getWindowInsets().getInsets(WindowInsets.Type.systemBars());
                return (bounds.height() - insets.top) - insets.bottom;
            }
            windowManager.getDefaultDisplay().getMetrics(displayMetrics);
            return displayMetrics.heightPixels;
        } catch (Exception unused) {
            return 0;
        }
    }

    @Deprecated
    /* JADX INFO: renamed from: bA */
    public static int m66643bA(@Nullable Context context) {
        if (context == null) {
            return 0;
        }
        WindowManager windowManager = (WindowManager) context.getSystemService(AtomString.ATOM_EXT_window);
        DisplayMetrics displayMetrics = new DisplayMetrics();
        windowManager.getDefaultDisplay().getRealMetrics(displayMetrics);
        return displayMetrics.heightPixels;
    }

    @Deprecated
    public static int getScreenWidth(@Nullable Context context) {
        if (context == null) {
            return 0;
        }
        try {
            DisplayMetrics displayMetrics = new DisplayMetrics();
            WindowManager windowManager = (WindowManager) context.getSystemService(AtomString.ATOM_EXT_window);
            if (Build.VERSION.SDK_INT >= 35) {
                WindowMetrics currentWindowMetrics = windowManager.getCurrentWindowMetrics();
                Rect bounds = currentWindowMetrics.getBounds();
                Insets insets = currentWindowMetrics.getWindowInsets().getInsets(WindowInsets.Type.systemBars());
                return (bounds.width() - insets.left) - insets.right;
            }
            windowManager.getDefaultDisplay().getMetrics(displayMetrics);
            return displayMetrics.widthPixels;
        } catch (Exception unused) {
            return 0;
        }
    }

    /* JADX INFO: renamed from: i */
    private static View m66660i(@NonNull Activity activity) {
        return m66654f(activity.getWindow());
    }

    /* JADX INFO: renamed from: f */
    private static View m66654f(@NonNull Window window) {
        return window.getDecorView().findViewById(R.id.content);
    }

    /* JADX INFO: renamed from: j */
    public static int m66661j(@NonNull Activity activity) {
        return m66660i(activity).getWidth();
    }

    /* JADX INFO: renamed from: k */
    public static int m66662k(@NonNull Activity activity) {
        return m66660i(activity).getHeight();
    }

    /* JADX INFO: renamed from: bB */
    public static float m66644bB(@NonNull Context context) {
        return context.getResources().getDisplayMetrics().density;
    }

    /* JADX INFO: renamed from: a */
    private static boolean m66639a(Point point, Point point2) {
        return point.x < point2.x;
    }

    /* JADX INFO: renamed from: b */
    private static boolean m66642b(Point point, Point point2) {
        return point.y < point2.y;
    }

    /* JADX INFO: renamed from: bC */
    public static Point m66645bC(Context context) {
        Point pointM66646bD = m66646bD(context);
        Point pointM66647bE = m66647bE(context);
        if (m66639a(pointM66646bD, pointM66647bE)) {
            return new Point(pointM66647bE.x - pointM66646bD.x, pointM66646bD.y);
        }
        if (m66642b(pointM66646bD, pointM66647bE)) {
            return new Point(pointM66646bD.x, pointM66647bE.y - pointM66646bD.y);
        }
        return new Point();
    }

    /* JADX INFO: renamed from: bD */
    private static Point m66646bD(Context context) {
        Display defaultDisplay = ((WindowManager) context.getSystemService(AtomString.ATOM_EXT_window)).getDefaultDisplay();
        Point point = new Point();
        defaultDisplay.getSize(point);
        return point;
    }

    /* JADX INFO: renamed from: bE */
    public static Point m66647bE(Context context) {
        Display defaultDisplay = ((WindowManager) context.getSystemService(AtomString.ATOM_EXT_window)).getDefaultDisplay();
        Point point = new Point();
        defaultDisplay.getRealSize(point);
        return point;
    }

    /* JADX INFO: renamed from: l */
    public static int m66663l(Activity activity) {
        if (activity == null) {
            return 0;
        }
        return activity.getResources().getDimensionPixelSize(activity.getResources().getIdentifier("navigation_bar_height", "dimen", "android"));
    }

    /* JADX INFO: renamed from: HW */
    public static boolean m66629HW() {
        long jUptimeMillis = SystemClock.uptimeMillis();
        if (Math.abs(jUptimeMillis - alz) < 500) {
            alz = jUptimeMillis;
            return true;
        }
        alz = jUptimeMillis;
        return false;
    }

    /* JADX INFO: renamed from: a */
    public static View m66636a(ViewGroup viewGroup, int i, boolean z) {
        return LayoutInflater.from(viewGroup.getContext()).inflate(i, viewGroup, true);
    }

    /* JADX INFO: renamed from: d */
    public static void m66651d(View view, int i, int i2) {
        View view2;
        if (view == null || i == 0 || i2 == 0 || (view2 = (View) view.getParent()) == null) {
            return;
        }
        int width = view2.getWidth();
        int height = view2.getHeight();
        if (width == 0 || height == 0) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (width > height) {
            if (i > i2) {
                layoutParams.width = -1;
                layoutParams.height = -1;
            } else {
                layoutParams.width = (int) ((i / (i2 * 1.0f)) * height);
                layoutParams.height = height;
            }
        } else if (i2 > i) {
            layoutParams.width = -1;
            layoutParams.height = -1;
        } else {
            layoutParams.width = width;
            layoutParams.height = (int) ((i2 / (i * 1.0f)) * width);
        }
        view.setLayoutParams(layoutParams);
    }

    /* JADX INFO: renamed from: K */
    public static void m66631K(View view) {
        if (view == null || ((View) view.getParent()) == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        layoutParams.width = -1;
        layoutParams.height = -1;
        view.setLayoutParams(layoutParams);
    }

    /* JADX INFO: renamed from: e */
    public static void m66652e(View view, int i, int i2) {
        View view2;
        if (view == null || i == 0 || i2 == 0 || (view2 = (View) view.getParent()) == null) {
            return;
        }
        int width = view2.getWidth();
        int height = view2.getHeight();
        if (width == 0 || height == 0) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (i > i2) {
            layoutParams.width = width;
            layoutParams.height = (int) ((i2 / (i * 1.0f)) * width);
        } else {
            layoutParams.width = (int) ((i / (i2 * 1.0f)) * height);
            layoutParams.height = height;
        }
        view.setLayoutParams(layoutParams);
    }

    /* JADX INFO: renamed from: f */
    public static void m66655f(View view, int i, int i2) {
        View view2;
        if (view == null || i == 0 || i2 == 0 || (view2 = (View) view.getParent()) == null) {
            return;
        }
        int width = view2.getWidth();
        int height = view2.getHeight();
        if (width == 0 || height == 0) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (width > height && i <= i2) {
            layoutParams.width = (int) ((i / (i2 * 1.0f)) * height);
            layoutParams.height = height;
        } else {
            layoutParams.width = width;
            layoutParams.height = (int) ((i2 / (i * 1.0f)) * width);
        }
        view.setLayoutParams(layoutParams);
    }

    /* JADX INFO: renamed from: b */
    public static void m66641b(View view, float f, float f2) {
        View view2;
        if (view == null || f == 0.0f || f2 == 0.0f || (view2 = (View) view.getParent()) == null) {
            return;
        }
        float width = view2.getWidth();
        float height = view2.getHeight();
        if (width == 0.0f || height == 0.0f) {
            return;
        }
        float f3 = height / width;
        float f4 = f2 / f;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (f4 > f3) {
            layoutParams.width = (int) width;
            layoutParams.height = (int) (width * f4);
        } else {
            layoutParams.height = (int) height;
            layoutParams.width = (int) (height / f4);
        }
        view.setLayoutParams(layoutParams);
    }

    /* JADX INFO: renamed from: a */
    public static void m66638a(TextView textView, String str, Bitmap bitmap) {
        String str2 = str + TextNode.PADDING_TEXT;
        TextPaint paint = textView.getPaint();
        Paint.FontMetrics fontMetrics = paint.getFontMetrics();
        int iCeil = ((int) Math.ceil(fontMetrics.descent - fontMetrics.top)) + 2;
        BitmapDrawable bitmapDrawable = new BitmapDrawable(textView.getContext().getResources(), bitmap);
        int intrinsicWidth = (bitmapDrawable.getIntrinsicWidth() * iCeil) / bitmapDrawable.getIntrinsicHeight();
        bitmapDrawable.setBounds(0, m66635a(textView.getContext(), 1.0f), intrinsicWidth, iCeil);
        float width = textView.getWidth();
        if (paint.measureText(str2) > width) {
            int i = 1;
            int i2 = 1;
            int i3 = 0;
            boolean z = false;
            while (true) {
                float fMeasureText = paint.measureText(str2.substring(i3, i));
                if (fMeasureText >= width) {
                    i3 = i - 1;
                    i2++;
                } else if (i2 == textView.getMaxLines()) {
                    float f = fMeasureText + intrinsicWidth;
                    if (paint.measureText(TextNode.PADDING_TEXT) + f >= width || f + paint.measureText("...") + paint.measureText(TextNode.PADDING_TEXT) >= width) {
                        i--;
                        z = true;
                    } else {
                        if (z) {
                            str2 = str2.substring(0, i) + "..." + TextNode.PADDING_TEXT;
                            break;
                        }
                        i++;
                    }
                } else {
                    i++;
                }
                if (i > str2.length() || i2 > textView.getMaxLines()) {
                    break;
                }
            }
        }
        String str3 = str2 + AtomString.ATOM__star_;
        SpannableString spannableString = new SpannableString(str3);
        spannableString.setSpan(new C15215b(textView.getContext(), bitmap), str3.length() - 1, str3.length(), 33);
        textView.setText(spannableString);
    }

    @ColorInt
    public static int getColor(Context context, @ColorRes int i) {
        return context.getResources().getColor(i);
    }

    /* JADX INFO: renamed from: c */
    public static void m66650c(View view, int i, int i2, int i3, int i4) {
        if (view.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
            ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).setMargins(i, i2, i3, 0);
            view.requestLayout();
        }
    }

    @Nullable
    /* JADX INFO: renamed from: L */
    public static int[] m66632L(View view) {
        if (view == null) {
            return null;
        }
        int[] iArr = new int[2];
        view.getLocationInWindow(iArr);
        int width = view.getWidth();
        int height = view.getHeight();
        iArr[0] = iArr[0] + (width / 2);
        iArr[1] = iArr[1] + (height / 2);
        return iArr;
    }

    /* JADX INFO: renamed from: p */
    public static void m66664p(View view, int i) {
        if (view == null || i == 0) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        layoutParams.height = i;
        view.setLayoutParams(layoutParams);
    }

    /* JADX INFO: renamed from: M */
    public static int m66633M(View view) {
        if (view == null) {
            return 0;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams instanceof FrameLayout.LayoutParams) {
            return ((FrameLayout.LayoutParams) layoutParams).gravity;
        }
        return 0;
    }

    /* JADX INFO: renamed from: q */
    public static void m66665q(View view, int i) {
        if (view == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams instanceof FrameLayout.LayoutParams) {
            ((FrameLayout.LayoutParams) layoutParams).gravity = i;
        }
    }
}
