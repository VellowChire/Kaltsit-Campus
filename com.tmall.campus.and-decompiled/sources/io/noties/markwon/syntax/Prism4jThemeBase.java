package io.noties.markwon.syntax;

import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import androidx.annotation.ColorInt;
import androidx.annotation.FloatRange;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.amap.api.maps.model.WeightedLatLng;
import io.noties.prism4j.Prism4j;
import java.util.HashMap;

/* JADX INFO: loaded from: classes8.dex */
public abstract class Prism4jThemeBase implements Prism4jTheme {
    private final ColorHashMap colorHashMap = init();

    @ColorInt
    public static int applyAlpha(@IntRange(from = 0, m29to = 255) int i, @ColorInt int i2) {
        return (i << 24) | (i2 & 16777215);
    }

    @NonNull
    public abstract ColorHashMap init();

    @ColorInt
    public static int applyAlpha(@FloatRange(from = 0.0d, m28to = WeightedLatLng.DEFAULT_INTENSITY) float f, @ColorInt int i) {
        return applyAlpha((int) ((f * 255.0f) + 0.5f), i);
    }

    public static boolean isOfType(@NonNull String str, @NonNull String str2, @Nullable String str3) {
        return str.equals(str2) || str.equals(str3);
    }

    @ColorInt
    public int color(@NonNull String str, @NonNull String str2, @Nullable String str3) {
        Color color = this.colorHashMap.get(str2);
        if (color == null && str3 != null) {
            color = this.colorHashMap.get(str3);
        }
        if (color != null) {
            return color.color;
        }
        return 0;
    }

    @Override // io.noties.markwon.syntax.Prism4jTheme
    public void apply(@NonNull String str, @NonNull Prism4j.Syntax syntax, @NonNull SpannableStringBuilder spannableStringBuilder, int i, int i2) {
        String strType = syntax.type();
        String strAlias = syntax.alias();
        int iColor = color(str, strType, strAlias);
        if (iColor != 0) {
            applyColor(str, strType, strAlias, iColor, spannableStringBuilder, i, i2);
        }
    }

    public void applyColor(@NonNull String str, @NonNull String str2, @Nullable String str3, @ColorInt int i, @NonNull SpannableStringBuilder spannableStringBuilder, int i2, int i3) {
        spannableStringBuilder.setSpan(new ForegroundColorSpan(i), i2, i3, 33);
    }

    public static class Color {

        @ColorInt
        protected final int color;

        @NonNull
        /* JADX INFO: renamed from: of */
        public static Color m86424of(@ColorInt int i) {
            return new Color(i);
        }

        public Color(@ColorInt int i) {
            this.color = i;
        }
    }

    public static class ColorHashMap extends HashMap<String, Color> {
        @NonNull
        public ColorHashMap add(@ColorInt int i, String str) {
            put(str, Color.m86424of(i));
            return this;
        }

        @NonNull
        public ColorHashMap add(@ColorInt int i, @NonNull String str, @NonNull String str2) {
            Color colorM86424of = Color.m86424of(i);
            put(str, colorM86424of);
            put(str2, colorM86424of);
            return this;
        }

        @NonNull
        public ColorHashMap add(@ColorInt int i, @NonNull String str, @NonNull String str2, @NonNull String str3) {
            Color colorM86424of = Color.m86424of(i);
            put(str, colorM86424of);
            put(str2, colorM86424of);
            put(str3, colorM86424of);
            return this;
        }

        @NonNull
        public ColorHashMap add(@ColorInt int i, String... strArr) {
            Color colorM86424of = Color.m86424of(i);
            for (String str : strArr) {
                put(str, colorM86424of);
            }
            return this;
        }
    }
}
