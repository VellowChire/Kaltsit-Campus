package com.tmall.campus.photoselector.widget;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.appcompat.widget.AppCompatSeekBar;
import androidx.core.content.ContextCompat;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.p1499ui.R$dimen;
import com.tmall.campus.p1499ui.util.Resource;
import com.tmall.campus.photoselector.R$drawable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ExpendProgressBar.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B%\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\b\u0010\u0018\u001a\u00020\u0019H\u0002J\b\u0010\u001a\u001a\u00020\u0019H\u0002J\u0010\u0010\u001b\u001a\u00020\u00102\u0006\u0010\u001c\u001a\u00020\u001dH\u0016J\b\u0010\u001e\u001a\u00020\u0019H\u0002R\u001d\u0010\t\u001a\u0004\u0018\u00010\n8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000b\u0010\fR\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u001d\u0010\u0011\u001a\u0004\u0018\u00010\n8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\u000e\u001a\u0004\b\u0012\u0010\fR\u001d\u0010\u0014\u001a\u0004\u0018\u00010\n8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\u000e\u001a\u0004\b\u0015\u0010\fR\u000e\u0010\u0017\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001f"}, m86443d2 = {"Lcom/tmall/campus/photoselector/widget/ExpendProgressBar;", "Landroidx/appcompat/widget/AppCompatSeekBar;", AtomString.ATOM_EXT_context, "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "expandedThumb", "Landroid/graphics/drawable/Drawable;", "getExpandedThumb", "()Landroid/graphics/drawable/Drawable;", "expandedThumb$delegate", "Lkotlin/Lazy;", "isExpanded", "", "normalProgressDrawable", "getNormalProgressDrawable", "normalProgressDrawable$delegate", "normalThumb", "getNormalThumb", "normalThumb$delegate", "touchPadding", "collapseProgressBar", "", "expandProgressBar", "onTouchEvent", "event", "Landroid/view/MotionEvent;", "setupProgressBar", "campus_photoselector_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class ExpendProgressBar extends AppCompatSeekBar {

    /* JADX INFO: renamed from: expandedThumb$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy expandedThumb;
    public boolean isExpanded;

    /* JADX INFO: renamed from: normalProgressDrawable$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy normalProgressDrawable;

    /* JADX INFO: renamed from: normalThumb$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy normalThumb;
    public final int touchPadding;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ExpendProgressBar(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ExpendProgressBar(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ ExpendProgressBar(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ExpendProgressBar(@NotNull final Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.touchPadding = (int) Resource.getDimens(R$dimen.dp_11);
        this.normalProgressDrawable = LazyKt__LazyJVMKt.lazy(new Function0<Drawable>() { // from class: com.tmall.campus.photoselector.widget.ExpendProgressBar$normalProgressDrawable$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @Nullable
            public final Drawable invoke() {
                return ContextCompat.getDrawable(context, R$drawable.custom_progress_bar);
            }
        });
        this.normalThumb = LazyKt__LazyJVMKt.lazy(new Function0<Drawable>() { // from class: com.tmall.campus.photoselector.widget.ExpendProgressBar$normalThumb$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @Nullable
            public final Drawable invoke() {
                return ContextCompat.getDrawable(context, R$drawable.drawable_play_point);
            }
        });
        this.expandedThumb = LazyKt__LazyJVMKt.lazy(new Function0<Drawable>() { // from class: com.tmall.campus.photoselector.widget.ExpendProgressBar$expandedThumb$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @Nullable
            public final Drawable invoke() {
                return ContextCompat.getDrawable(context, R$drawable.drawable_play_point_expanded);
            }
        });
        setupProgressBar();
    }

    private final Drawable getNormalProgressDrawable() {
        return (Drawable) this.normalProgressDrawable.getValue();
    }

    private final Drawable getNormalThumb() {
        return (Drawable) this.normalThumb.getValue();
    }

    private final Drawable getExpandedThumb() {
        return (Drawable) this.expandedThumb.getValue();
    }

    public final void setupProgressBar() {
        setProgressDrawable(getNormalProgressDrawable());
        setThumb(getNormalThumb());
        setThumbOffset(0);
        setSplitTrack(false);
        setMax(1000);
        int i = this.touchPadding;
        setPadding(0, i, 0, i);
    }

    @Override // android.widget.AbsSeekBar, android.view.View
    public boolean onTouchEvent(@NotNull MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        int action = event.getAction();
        if (action == 0) {
            expandProgressBar();
        } else if (action == 1 || action == 3) {
            collapseProgressBar();
        }
        return super.onTouchEvent(event);
    }

    public final void expandProgressBar() {
        if (this.isExpanded) {
            return;
        }
        this.isExpanded = true;
        setThumb(getExpandedThumb());
        setScaleY(2.0f);
        invalidate();
    }

    public final void collapseProgressBar() {
        if (this.isExpanded) {
            this.isExpanded = false;
            setThumb(getNormalThumb());
            setScaleY(1.0f);
            invalidate();
        }
    }
}
