package p007cj.mobile;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.bykv.p828vk.component.ttvideo.mediakit.medialoader.AVMDLDataLoader;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes.dex */
public class _kr extends ViewGroup implements View.OnClickListener {

    /* JADX INFO: renamed from: _a */
    public LinearLayout f1665_a;

    /* JADX INFO: renamed from: _b */
    public TextView f1666_b;

    /* JADX INFO: renamed from: _c */
    public ImageView f1667_c;

    /* JADX INFO: renamed from: _d */
    public LinearLayout f1668_d;

    /* JADX INFO: renamed from: _e */
    public ImageView f1669_e;

    /* JADX INFO: renamed from: _f */
    public TextView f1670_f;

    /* JADX INFO: renamed from: _g */
    public LinearLayout f1671_g;

    /* JADX INFO: renamed from: _h */
    public TextView f1672_h;

    /* JADX INFO: renamed from: _i */
    public TextView f1673_i;

    /* JADX INFO: renamed from: _j */
    public View f1674_j;

    /* JADX INFO: renamed from: _k */
    public View f1675_k;

    /* JADX INFO: renamed from: _l */
    public boolean f1676_l;

    /* JADX INFO: renamed from: _m */
    public int f1677_m;

    /* JADX INFO: renamed from: _n */
    public int f1678_n;

    /* JADX INFO: renamed from: _o */
    public int f1679_o;

    /* JADX INFO: renamed from: _p */
    public ViewGroup.LayoutParams f1680_p;

    /* JADX INFO: renamed from: _q */
    public int f1681_q;

    /* JADX INFO: renamed from: _r */
    public int f1682_r;

    /* JADX INFO: renamed from: _s */
    public CharSequence f1683_s;

    /* JADX INFO: renamed from: cj.mobile._kr$_a */
    public interface InterfaceC1625_a {
        /* JADX INFO: renamed from: _a */
        void m863_a();
    }

    public _kr(Context context) {
        super(context);
        this.f1681_q = 23;
        m858_a(context);
    }

    public _kr(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f1681_q = 23;
        m858_a(context);
    }

    public _kr(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f1681_q = 23;
        m858_a(context);
    }

    /* JADX INFO: renamed from: _a */
    public static int m854_a(int i) {
        return (int) ((i * Resources.getSystem().getDisplayMetrics().density) + 0.5f);
    }

    /* JADX INFO: renamed from: _a */
    public static boolean m855_a(Window window) {
        if (window != null) {
            try {
                WindowManager.LayoutParams attributes = window.getAttributes();
                Field declaredField = WindowManager.LayoutParams.class.getDeclaredField("MEIZU_FLAG_DARK_STATUS_BAR_ICON");
                Field declaredField2 = WindowManager.LayoutParams.class.getDeclaredField("meizuFlags");
                declaredField.setAccessible(true);
                declaredField2.setAccessible(true);
                declaredField2.setInt(attributes, declaredField.getInt(null) | declaredField2.getInt(attributes));
                window.setAttributes(attributes);
                return true;
            } catch (Exception unused) {
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: _b */
    public static boolean m856_b(Window window) {
        if (window == null) {
            return false;
        }
        Class<?> cls = window.getClass();
        try {
            Class<?> cls2 = Class.forName("android.view.MiuiWindowManager$LayoutParams");
            int i = cls2.getField("EXTRA_FLAG_STATUS_BAR_DARK_MODE").getInt(cls2);
            Class<?> cls3 = Integer.TYPE;
            cls.getMethod("setExtraFlags", cls3, cls3).invoke(window, Integer.valueOf(i), Integer.valueOf(i));
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    public static int getStatusBarHeight() {
        Resources system = Resources.getSystem();
        int identifier = system.getIdentifier("status_bar_height", "dimen", "android");
        if (identifier > 0) {
            return system.getDimensionPixelSize(identifier);
        }
        return 0;
    }

    /* JADX INFO: renamed from: _a */
    public void mo857_a() {
        this.f1671_g.addView(this.f1672_h);
        this.f1671_g.addView(this.f1673_i);
        addView(this.f1671_g);
    }

    /* JADX INFO: renamed from: _a */
    public final void m858_a(Context context) {
        this.f1677_m = getResources().getDisplayMetrics().widthPixels;
        if (this.f1676_l) {
            this.f1678_n = getStatusBarHeight();
        }
        this.f1679_o = m854_a(50);
        this.f1665_a = new LinearLayout(context);
        this.f1666_b = new TextView(context);
        this.f1667_c = new ImageView(context);
        this.f1671_g = new LinearLayout(context);
        this.f1669_e = new ImageView(context);
        this.f1670_f = new TextView(context);
        this.f1668_d = new LinearLayout(context);
        this.f1675_k = new View(context);
        this.f1680_p = new ViewGroup.LayoutParams(-2, -1);
        this.f1671_g.setGravity(17);
        this.f1671_g.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        this.f1665_a.setGravity(16);
        this.f1666_b.setTextSize(16.0f);
        this.f1666_b.setSingleLine();
        this.f1666_b.setGravity(16);
        this.f1666_b.setPadding(m854_a(10), 0, m854_a(15), 0);
        this.f1666_b.setIncludeFontPadding(false);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(m854_a(44), m854_a(22));
        layoutParams.setMargins(m854_a(10), 0, 0, 0);
        this.f1667_c.setScaleType(ImageView.ScaleType.FIT_START);
        this.f1667_c.setLayoutParams(layoutParams);
        this.f1668_d.setGravity(16);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(m854_a(19), m854_a(19));
        layoutParams2.setMargins(0, 0, m854_a(4), 0);
        this.f1669_e.setScaleType(ImageView.ScaleType.CENTER_CROP);
        this.f1669_e.setLayoutParams(layoutParams2);
        this.f1669_e.setVisibility(8);
        this.f1670_f.setTextSize(16.0f);
        this.f1670_f.setTextColor(-11908534);
        this.f1670_f.setSingleLine();
        this.f1670_f.setGravity(16);
        this.f1672_h = new TextView(context);
        this.f1673_i = new TextView(context);
        this.f1672_h.setTextSize(18.0f);
        this.f1672_h.setSingleLine();
        this.f1672_h.setGravity(17);
        TextView textView = this.f1672_h;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        this.f1673_i.setTextSize(12.0f);
        this.f1673_i.setSingleLine();
        this.f1673_i.setGravity(17);
        this.f1673_i.setEllipsize(truncateAt);
        this.f1668_d.setPadding(0, 0, m854_a(15), 0);
        mo860_b();
        mo857_a();
        mo861_c();
        addView(this.f1675_k, new ViewGroup.LayoutParams(-1, 1));
    }

    /* JADX INFO: renamed from: _b */
    public void mo860_b() {
        this.f1665_a.addView(this.f1667_c);
        addView(this.f1665_a, this.f1680_p);
    }

    /* JADX INFO: renamed from: _c */
    public void mo861_c() {
        this.f1668_d.addView(this.f1669_e);
        this.f1668_d.addView(this.f1670_f);
        addView(this.f1668_d, this.f1680_p);
    }

    /* JADX INFO: renamed from: _c */
    public final void m862_c(Window window) {
        if (Build.VERSION.SDK_INT < this.f1681_q) {
            if (m856_b(window)) {
                return;
            }
            m855_a(window);
        } else if (window != null) {
            Class<?> cls = window.getClass();
            try {
                try {
                    Class<?> cls2 = Class.forName("android.view.MiuiWindowManager$LayoutParams");
                    int i = cls2.getField("EXTRA_FLAG_STATUS_BAR_DARK_MODE").getInt(cls2);
                    Class<?> cls3 = Integer.TYPE;
                    cls.getMethod("setExtraFlags", cls3, cls3).invoke(window, Integer.valueOf(i), Integer.valueOf(i));
                    window.getDecorView().setSystemUiVisibility(AVMDLDataLoader.KeyIsLoaderCacheSize);
                } catch (Exception unused) {
                    View decorView = window.getDecorView();
                    decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() | 8192);
                }
            } catch (Exception unused2) {
            }
        }
    }

    public int getActionCount() {
        return this.f1668_d.getChildCount();
    }

    public int getDefaultTitleBarHeight() {
        return ((int) ((this.f1678_n / Resources.getSystem().getDisplayMetrics().density) + 0.5f)) + 50;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Object tag = view.getTag();
        if (tag instanceof InterfaceC1625_a) {
            ((InterfaceC1625_a) tag).m863_a();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        LinearLayout linearLayout;
        int measuredWidth;
        int i5;
        int i6;
        LinearLayout linearLayout2;
        LinearLayout linearLayout3 = this.f1665_a;
        linearLayout3.layout(0, this.f1678_n, linearLayout3.getMeasuredWidth(), this.f1665_a.getMeasuredHeight() + this.f1678_n);
        LinearLayout linearLayout4 = this.f1668_d;
        linearLayout4.layout(this.f1677_m - linearLayout4.getMeasuredWidth(), this.f1678_n, this.f1677_m, this.f1668_d.getMeasuredHeight() + this.f1678_n);
        if (this.f1665_a.getMeasuredWidth() > this.f1668_d.getMeasuredWidth()) {
            linearLayout = this.f1671_g;
            measuredWidth = this.f1665_a.getMeasuredWidth();
            i5 = this.f1678_n;
            i6 = this.f1677_m;
            linearLayout2 = this.f1665_a;
        } else {
            linearLayout = this.f1671_g;
            measuredWidth = this.f1668_d.getMeasuredWidth();
            i5 = this.f1678_n;
            i6 = this.f1677_m;
            linearLayout2 = this.f1668_d;
        }
        linearLayout.layout(measuredWidth, i5, i6 - linearLayout2.getMeasuredWidth(), getMeasuredHeight());
        this.f1675_k.layout(0, getMeasuredHeight() - this.f1675_k.getMeasuredHeight(), getMeasuredWidth(), getMeasuredHeight());
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        int size;
        LinearLayout linearLayout;
        int i3;
        LinearLayout linearLayout2;
        if (View.MeasureSpec.getMode(i2) != 1073741824) {
            int i4 = this.f1679_o;
            size = this.f1678_n + i4;
            i2 = View.MeasureSpec.makeMeasureSpec(i4, 1073741824);
        } else {
            size = View.MeasureSpec.getSize(i2) + this.f1678_n;
        }
        measureChild(this.f1665_a, i, i2);
        measureChild(this.f1668_d, i, i2);
        if (this.f1665_a.getMeasuredWidth() > this.f1668_d.getMeasuredWidth()) {
            linearLayout = this.f1671_g;
            i3 = this.f1677_m;
            linearLayout2 = this.f1665_a;
        } else {
            linearLayout = this.f1671_g;
            i3 = this.f1677_m;
            linearLayout2 = this.f1668_d;
        }
        linearLayout.measure(View.MeasureSpec.makeMeasureSpec(i3 - (linearLayout2.getMeasuredWidth() * 2), 1073741824), i2);
        measureChild(this.f1675_k, i, i2);
        setMeasuredDimension(View.MeasureSpec.getSize(i), size);
    }

    public void setActionImageViewVisibility(int i) {
    }

    public void setActionText(String str) {
        TextUtils.isEmpty(str);
    }

    public void setActionTextColor(int i) {
    }

    public void setActionTextVisibility(int i) {
    }

    public void setCenterClickListener(View.OnClickListener onClickListener) {
        this.f1671_g.setOnClickListener(onClickListener);
    }

    public void setCustomTitle(View view) {
        if (view == null) {
            this.f1672_h.setVisibility(0);
            View view2 = this.f1674_j;
            if (view2 != null) {
                this.f1671_g.removeView(view2);
                return;
            }
            return;
        }
        View view3 = this.f1674_j;
        if (view3 != null) {
            this.f1671_g.removeView(view3);
        }
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        this.f1674_j = view;
        this.f1671_g.addView(view, layoutParams);
        this.f1672_h.setVisibility(8);
    }

    public void setDivider(Drawable drawable) {
        this.f1675_k.setBackgroundDrawable(drawable);
    }

    public void setDividerColor(int i) {
        this.f1675_k.setBackgroundColor(i);
    }

    public void setDividerHeight(int i) {
        this.f1675_k.getLayoutParams().height = i;
    }

    public void setHeight(int i) {
        this.f1679_o = i;
        setMeasuredDimension(getMeasuredWidth(), this.f1679_o);
    }

    public void setImmersive(boolean z) {
        this.f1676_l = z;
        this.f1678_n = z ? getStatusBarHeight() : 0;
    }

    public void setLeftClickListener(View.OnClickListener onClickListener) {
        this.f1665_a.setOnClickListener(onClickListener);
    }

    public void setLeftImageResource(int i) {
        this.f1682_r = i;
        ImageView imageView = this.f1667_c;
        if (imageView != null) {
            imageView.setImageResource(i);
        }
    }

    public void setLeftStatus(boolean z) {
        TextView textView = this.f1666_b;
        if (textView == null) {
            return;
        }
        if (z) {
            textView.setText(this.f1683_s);
            this.f1666_b.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
        } else {
            textView.setText("");
            this.f1666_b.setCompoundDrawablesWithIntrinsicBounds(this.f1682_r, 0, 0, 0);
        }
    }

    public void setLeftText(int i) {
        this.f1666_b.setText(i);
    }

    public void setLeftText(CharSequence charSequence) {
        this.f1683_s = charSequence;
        this.f1666_b.setText(charSequence);
    }

    public void setLeftTextColor(int i) {
        this.f1666_b.setTextColor(i);
    }

    public void setLeftTextColorByDrawable(int i) {
        ColorStateList colorStateList = getContext().getResources().getColorStateList(i);
        if (colorStateList != null) {
            this.f1666_b.setTextColor(colorStateList);
        }
    }

    public void setLeftTextSize(float f) {
        this.f1666_b.setTextSize(f);
    }

    public void setLeftVisible(boolean z) {
        this.f1666_b.setVisibility(z ? 0 : 8);
    }

    public void setOnTitleClickListener(View.OnClickListener onClickListener) {
        this.f1672_h.setOnClickListener(onClickListener);
    }

    public void setRightClickListener(View.OnClickListener onClickListener) {
        this.f1668_d.setOnClickListener(onClickListener);
    }

    public void setRightImageResource(int i) {
        ImageView imageView = this.f1669_e;
        if (imageView == null || i <= 0) {
            imageView.setVisibility(8);
        } else {
            imageView.setImageResource(i);
            this.f1669_e.setVisibility(0);
        }
    }

    public void setRightText(CharSequence charSequence) {
        this.f1670_f.setText(charSequence);
    }

    public void setRightTextColor(int i) {
        this.f1670_f.setTextColor(i);
    }

    public void setRightTextColorByDrawable(int i) {
        ColorStateList colorStateList = getContext().getResources().getColorStateList(i);
        if (colorStateList != null) {
            this.f1670_f.setTextColor(colorStateList);
        }
    }

    public void setRightTextSize(float f) {
        this.f1670_f.setTextSize(f);
    }

    public void setSubTitleColor(int i) {
        this.f1673_i.setTextColor(i);
    }

    public void setSubTitleSize(float f) {
        this.f1673_i.setTextSize(f);
    }

    public void setTitle(int i) {
        setTitle(getResources().getString(i));
    }

    public void setTitle(CharSequence charSequence) {
        CharSequence charSequenceSubSequence;
        CharSequence string;
        if (TextUtils.isEmpty(charSequence)) {
            charSequence = "";
        }
        int iIndexOf = charSequence.toString().indexOf("\n");
        int i = 1;
        if (iIndexOf > 0) {
            charSequenceSubSequence = charSequence.subSequence(0, iIndexOf);
            string = charSequence.subSequence(iIndexOf + 1, charSequence.length());
        } else {
            int iIndexOf2 = charSequence.toString().indexOf("\t");
            if (iIndexOf2 <= 0) {
                this.f1672_h.setText(charSequence);
                this.f1673_i.setVisibility(8);
                return;
            } else {
                charSequenceSubSequence = charSequence.subSequence(0, iIndexOf2);
                StringBuilder sbM779_a = _ib.m779_a("  ");
                sbM779_a.append((Object) charSequence.subSequence(iIndexOf2 + 1, charSequence.length()));
                string = sbM779_a.toString();
                i = 0;
            }
        }
        this.f1671_g.setOrientation(i);
        this.f1672_h.setText(charSequenceSubSequence);
        this.f1673_i.setText(string);
        this.f1673_i.setVisibility(0);
    }

    public void setTitleBackground(int i) {
        this.f1672_h.setBackgroundResource(i);
    }

    public void setTitleColor(int i) {
        this.f1672_h.setTextColor(i);
    }

    public void setTitleSize(float f) {
        this.f1672_h.setTextSize(f);
    }

    /* JADX INFO: renamed from: _a */
    public final void m859_a(Window window, boolean z) {
        setImmersive(z);
        try {
            m862_c(window);
        } catch (Exception unused) {
        }
    }
}
