package androidx.core.graphics;

import android.graphics.Rect;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;

/* JADX INFO: loaded from: classes.dex */
public final class Insets {

    @NonNull
    public static final Insets NONE = new Insets(0, 0, 0, 0);
    public final int bottom;
    public final int left;
    public final int right;

    /* JADX INFO: renamed from: top, reason: collision with root package name */
    public final int f79079top;

    private Insets(int left, int top2, int right, int bottom) {
        this.left = left;
        this.f79079top = top2;
        this.right = right;
        this.bottom = bottom;
    }

    @NonNull
    /* JADX INFO: renamed from: of */
    public static Insets m147of(int left, int top2, int right, int bottom) {
        if (left == 0 && top2 == 0 && right == 0 && bottom == 0) {
            return NONE;
        }
        return new Insets(left, top2, right, bottom);
    }

    @NonNull
    /* JADX INFO: renamed from: of */
    public static Insets m148of(@NonNull Rect r) {
        return m147of(r.left, r.top, r.right, r.bottom);
    }

    @NonNull
    public static Insets add(@NonNull Insets a, @NonNull Insets b) {
        return m147of(a.left + b.left, a.f79079top + b.f79079top, a.right + b.right, a.bottom + b.bottom);
    }

    @NonNull
    public static Insets subtract(@NonNull Insets a, @NonNull Insets b) {
        return m147of(a.left - b.left, a.f79079top - b.f79079top, a.right - b.right, a.bottom - b.bottom);
    }

    @NonNull
    public static Insets max(@NonNull Insets a, @NonNull Insets b) {
        return m147of(Math.max(a.left, b.left), Math.max(a.f79079top, b.f79079top), Math.max(a.right, b.right), Math.max(a.bottom, b.bottom));
    }

    @NonNull
    public static Insets min(@NonNull Insets a, @NonNull Insets b) {
        return m147of(Math.min(a.left, b.left), Math.min(a.f79079top, b.f79079top), Math.min(a.right, b.right), Math.min(a.bottom, b.bottom));
    }

    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || Insets.class != o.getClass()) {
            return false;
        }
        Insets insets = (Insets) o;
        return this.bottom == insets.bottom && this.left == insets.left && this.right == insets.right && this.f79079top == insets.f79079top;
    }

    public int hashCode() {
        return (((((this.left * 31) + this.f79079top) * 31) + this.right) * 31) + this.bottom;
    }

    public String toString() {
        return "Insets{left=" + this.left + ", top=" + this.f79079top + ", right=" + this.right + ", bottom=" + this.bottom + DinamicTokenizer.TokenRBR;
    }

    @NonNull
    @Deprecated
    @RequiresApi(api = 29)
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public static Insets wrap(@NonNull android.graphics.Insets insets) {
        return toCompatInsets(insets);
    }

    @NonNull
    @RequiresApi(api = 29)
    public static Insets toCompatInsets(@NonNull android.graphics.Insets insets) {
        return m147of(insets.left, insets.top, insets.right, insets.bottom);
    }

    @NonNull
    @RequiresApi(api = 29)
    public android.graphics.Insets toPlatformInsets() {
        return android.graphics.Insets.of(this.left, this.f79079top, this.right, this.bottom);
    }
}
