package ru.noties.jlatexmath;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.Px;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import org.scilab.forge.jlatexmath.TeXFormula;
import org.scilab.forge.jlatexmath.TeXFormula.TeXIconBuilder;
import org.scilab.forge.jlatexmath.TeXIcon;
import ru.noties.jlatexmath.awt.AndroidGraphics2D;
import ru.noties.jlatexmath.awt.Color;
import ru.noties.jlatexmath.awt.Insets;

/* JADX INFO: loaded from: classes9.dex */
public class JLatexMathDrawable extends Drawable {
    public static final int ALIGN_CENTER = 1;
    public static final int ALIGN_LEFT = 0;
    public static final int ALIGN_RIGHT = 2;
    private final int align;
    private final Drawable background;
    private final AndroidGraphics2D graphics2D;
    private final TeXIcon icon;
    private final int iconHeight;
    private final int iconWidth;

    @Retention(RetentionPolicy.CLASS)
    public @interface Align {
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -1;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(@Nullable ColorFilter colorFilter) {
    }

    @NonNull
    public static Builder builder(@NonNull String str) {
        return new Builder(str);
    }

    public JLatexMathDrawable(@NonNull Builder builder) {
        TeXIcon teXIconBuild = new TeXFormula(builder.latex).new TeXIconBuilder().setFGColor(new Color(builder.color)).setSize(builder.textSize).setStyle(0).build();
        this.icon = teXIconBuild;
        if (builder.insets != null) {
            teXIconBuild.setInsets(builder.insets);
        }
        this.align = builder.align;
        this.background = builder.background;
        this.graphics2D = new AndroidGraphics2D();
        int iconWidth = teXIconBuild.getIconWidth();
        this.iconWidth = iconWidth;
        int iconHeight = teXIconBuild.getIconHeight();
        this.iconHeight = iconHeight;
        setBounds(0, 0, iconWidth, iconHeight);
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        Drawable drawable = this.background;
        if (drawable != null) {
            drawable.setBounds(rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(@NonNull Canvas canvas) {
        int i;
        Rect bounds = getBounds();
        int iSave = canvas.save();
        try {
            Drawable drawable = this.background;
            if (drawable != null) {
                drawable.draw(canvas);
            }
            int iWidth = bounds.width();
            int iHeight = bounds.height();
            int i2 = this.iconWidth;
            float fMin = (i2 > iWidth || this.iconHeight > iHeight) ? Math.min(iWidth / i2, iHeight / this.iconHeight) : 1.0f;
            int i3 = (int) ((this.iconWidth * fMin) + 0.5f);
            int i4 = (iHeight - ((int) ((this.iconHeight * fMin) + 0.5f))) / 2;
            int i5 = this.align;
            if (i5 == 1) {
                i = (iWidth - i3) / 2;
            } else {
                i = i5 == 2 ? iWidth - i3 : 0;
            }
            if (i4 != 0 || i != 0) {
                canvas.translate(i, i4);
            }
            if (Float.compare(fMin, 1.0f) != 0) {
                canvas.scale(fMin, fMin);
            }
            this.graphics2D.setCanvas(canvas);
            this.icon.paintIcon(null, this.graphics2D, 0, 0);
            canvas.restoreToCount(iSave);
        } catch (Throwable th) {
            canvas.restoreToCount(iSave);
            throw th;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.iconWidth;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.iconHeight;
    }

    @NonNull
    public TeXIcon icon() {
        return this.icon;
    }

    public static class Builder {
        private int align;
        private Drawable background;
        private int color = -16777216;
        private Insets insets;
        private final String latex;
        private float textSize;

        @NonNull
        @Deprecated
        public Builder fitCanvas(boolean z) {
            return this;
        }

        public Builder(@NonNull String str) {
            this.latex = str;
        }

        @NonNull
        public Builder textSize(@Px float f) {
            this.textSize = f;
            return this;
        }

        @NonNull
        public Builder color(@ColorInt int i) {
            this.color = i;
            return this;
        }

        @NonNull
        public Builder align(@Align int i) {
            this.align = i;
            return this;
        }

        @NonNull
        public Builder background(@Nullable Drawable drawable) {
            this.background = drawable;
            return this;
        }

        @NonNull
        public Builder background(@ColorInt int i) {
            this.background = new ColorDrawable(i);
            return this;
        }

        @NonNull
        public Builder padding(@Px int i) {
            this.insets = new Insets(i, i, i, i);
            return this;
        }

        @NonNull
        public Builder padding(@Px int i, @Px int i2, @Px int i3, @Px int i4) {
            this.insets = new Insets(i2, i, i4, i3);
            return this;
        }

        @NonNull
        public JLatexMathDrawable build() {
            return new JLatexMathDrawable(this);
        }
    }
}
