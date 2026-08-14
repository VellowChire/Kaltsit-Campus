package io.noties.markwon.ext.latex;

import android.graphics.drawable.Drawable;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.Px;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import ru.noties.jlatexmath.JLatexMathDrawable;

/* JADX INFO: loaded from: classes8.dex */
public abstract class JLatexMathTheme {

    public interface BackgroundProvider {
        @NonNull
        Drawable provide();
    }

    @Nullable
    public abstract BackgroundProvider blockBackgroundProvider();

    public abstract boolean blockFitCanvas();

    @JLatexMathDrawable.Align
    public abstract int blockHorizontalAlignment();

    @Nullable
    public abstract Padding blockPadding();

    @ColorInt
    public abstract int blockTextColor();

    @Px
    public abstract float blockTextSize();

    @Nullable
    public abstract BackgroundProvider inlineBackgroundProvider();

    @Nullable
    public abstract Padding inlinePadding();

    @ColorInt
    public abstract int inlineTextColor();

    @Px
    public abstract float inlineTextSize();

    @NonNull
    public static JLatexMathTheme create(@Px float f) {
        return builder(f).build();
    }

    @NonNull
    public static JLatexMathTheme create(@Px float f, @Px float f2) {
        return builder(f, f2).build();
    }

    @NonNull
    public static Builder builder(@Px float f) {
        return new Builder(f, 0.0f, 0.0f);
    }

    @NonNull
    public static Builder builder(@Px float f, @Px float f2) {
        return new Builder(0.0f, f, f2);
    }

    public static class Padding {
        public final int bottom;
        public final int left;
        public final int right;

        /* JADX INFO: renamed from: top, reason: collision with root package name */
        public final int f79132top;

        public Padding(int i, int i2, int i3, int i4) {
            this.left = i;
            this.f79132top = i2;
            this.right = i3;
            this.bottom = i4;
        }

        @NonNull
        public String toString() {
            return "Padding{left=" + this.left + ", top=" + this.f79132top + ", right=" + this.right + ", bottom=" + this.bottom + DinamicTokenizer.TokenRBR;
        }

        @NonNull
        public static Padding all(int i) {
            return new Padding(i, i, i, i);
        }

        @NonNull
        public static Padding symmetric(int i, int i2) {
            return new Padding(i2, i, i2, i);
        }

        @NonNull
        /* JADX INFO: renamed from: of */
        public static Padding m86423of(int i, int i2, int i3, int i4) {
            return new Padding(i, i2, i3, i4);
        }
    }

    public static class Builder {
        private BackgroundProvider backgroundProvider;
        private BackgroundProvider blockBackgroundProvider;
        private boolean blockFitCanvas = true;
        private int blockHorizontalAlignment = 1;
        private Padding blockPadding;
        private int blockTextColor;
        private final float blockTextSize;
        private BackgroundProvider inlineBackgroundProvider;
        private Padding inlinePadding;
        private int inlineTextColor;
        private final float inlineTextSize;
        private Padding padding;
        private int textColor;
        private final float textSize;

        public Builder(float f, float f2, float f3) {
            this.textSize = f;
            this.inlineTextSize = f2;
            this.blockTextSize = f3;
        }

        @NonNull
        public Builder backgroundProvider(@Nullable BackgroundProvider backgroundProvider) {
            this.backgroundProvider = backgroundProvider;
            this.inlineBackgroundProvider = backgroundProvider;
            this.blockBackgroundProvider = backgroundProvider;
            return this;
        }

        @NonNull
        public Builder inlineBackgroundProvider(@Nullable BackgroundProvider backgroundProvider) {
            this.inlineBackgroundProvider = backgroundProvider;
            return this;
        }

        @NonNull
        public Builder blockBackgroundProvider(@Nullable BackgroundProvider backgroundProvider) {
            this.blockBackgroundProvider = backgroundProvider;
            return this;
        }

        @NonNull
        public Builder blockFitCanvas(boolean z) {
            this.blockFitCanvas = z;
            return this;
        }

        @NonNull
        public Builder blockHorizontalAlignment(@JLatexMathDrawable.Align int i) {
            this.blockHorizontalAlignment = i;
            return this;
        }

        @NonNull
        public Builder padding(@Nullable Padding padding) {
            this.padding = padding;
            this.inlinePadding = padding;
            this.blockPadding = padding;
            return this;
        }

        @NonNull
        public Builder inlinePadding(@Nullable Padding padding) {
            this.inlinePadding = padding;
            return this;
        }

        @NonNull
        public Builder blockPadding(@Nullable Padding padding) {
            this.blockPadding = padding;
            return this;
        }

        @NonNull
        public Builder textColor(@ColorInt int i) {
            this.textColor = i;
            return this;
        }

        @NonNull
        public Builder inlineTextColor(@ColorInt int i) {
            this.inlineTextColor = i;
            return this;
        }

        @NonNull
        public Builder blockTextColor(@ColorInt int i) {
            this.blockTextColor = i;
            return this;
        }

        @NonNull
        public JLatexMathTheme build() {
            return new Impl(this);
        }
    }

    public static class Impl extends JLatexMathTheme {
        private final BackgroundProvider backgroundProvider;
        private final BackgroundProvider blockBackgroundProvider;
        private final boolean blockFitCanvas;
        private int blockHorizontalAlignment;
        private final Padding blockPadding;
        private final int blockTextColor;
        private final float blockTextSize;
        private final BackgroundProvider inlineBackgroundProvider;
        private final Padding inlinePadding;
        private final int inlineTextColor;
        private final float inlineTextSize;
        private final Padding padding;
        private final int textColor;
        private final float textSize;

        public Impl(@NonNull Builder builder) {
            this.textSize = builder.textSize;
            this.inlineTextSize = builder.inlineTextSize;
            this.blockTextSize = builder.blockTextSize;
            this.backgroundProvider = builder.backgroundProvider;
            this.inlineBackgroundProvider = builder.inlineBackgroundProvider;
            this.blockBackgroundProvider = builder.blockBackgroundProvider;
            this.blockFitCanvas = builder.blockFitCanvas;
            this.blockHorizontalAlignment = builder.blockHorizontalAlignment;
            this.padding = builder.padding;
            this.inlinePadding = builder.inlinePadding;
            this.blockPadding = builder.blockPadding;
            this.textColor = builder.textColor;
            this.inlineTextColor = builder.inlineTextColor;
            this.blockTextColor = builder.blockTextColor;
        }

        @Override // io.noties.markwon.ext.latex.JLatexMathTheme
        public float inlineTextSize() {
            float f = this.inlineTextSize;
            return f > 0.0f ? f : this.textSize;
        }

        @Override // io.noties.markwon.ext.latex.JLatexMathTheme
        public float blockTextSize() {
            float f = this.blockTextSize;
            return f > 0.0f ? f : this.textSize;
        }

        @Override // io.noties.markwon.ext.latex.JLatexMathTheme
        @Nullable
        public BackgroundProvider inlineBackgroundProvider() {
            BackgroundProvider backgroundProvider = this.inlineBackgroundProvider;
            return backgroundProvider != null ? backgroundProvider : this.backgroundProvider;
        }

        @Override // io.noties.markwon.ext.latex.JLatexMathTheme
        @Nullable
        public BackgroundProvider blockBackgroundProvider() {
            BackgroundProvider backgroundProvider = this.blockBackgroundProvider;
            return backgroundProvider != null ? backgroundProvider : this.backgroundProvider;
        }

        @Override // io.noties.markwon.ext.latex.JLatexMathTheme
        public boolean blockFitCanvas() {
            return this.blockFitCanvas;
        }

        @Override // io.noties.markwon.ext.latex.JLatexMathTheme
        public int blockHorizontalAlignment() {
            return this.blockHorizontalAlignment;
        }

        @Override // io.noties.markwon.ext.latex.JLatexMathTheme
        @Nullable
        public Padding inlinePadding() {
            Padding padding = this.inlinePadding;
            return padding != null ? padding : this.padding;
        }

        @Override // io.noties.markwon.ext.latex.JLatexMathTheme
        @Nullable
        public Padding blockPadding() {
            Padding padding = this.blockPadding;
            return padding != null ? padding : this.padding;
        }

        @Override // io.noties.markwon.ext.latex.JLatexMathTheme
        public int inlineTextColor() {
            int i = this.inlineTextColor;
            return i != 0 ? i : this.textColor;
        }

        @Override // io.noties.markwon.ext.latex.JLatexMathTheme
        public int blockTextColor() {
            int i = this.blockTextColor;
            return i != 0 ? i : this.textColor;
        }
    }
}
