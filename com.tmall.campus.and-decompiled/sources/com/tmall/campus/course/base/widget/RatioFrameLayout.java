package com.tmall.campus.course.base.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.ali.user.mobile.app.constant.UTConstant;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.p1499ui.R$styleable;
import java.util.List;
import java.util.ListIterator;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;
import mtopsdk.common.util.SymbolExpUtil;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: RatioFrameLayout.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0014\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u0006\u0010\u0007R$\u0010\n\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR$\u0010\u000e\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u000e\u0010\u000b\u001a\u0004\b\u000f\u0010\rR\u0011\u0010\u0011\u001a\u00020\b8F¢\u0006\u0006\u001a\u0004\b\u0010\u0010\r¨\u0006\u0019"}, m86443d2 = {"Lcom/tmall/campus/course/base/widget/RatioFrameLayout;", "Landroid/widget/FrameLayout;", "", "widthMeasureSpec", "heightMeasureSpec", "", "onMeasure", "(II)V", "", "<set-?>", "widthRatio", UTConstant.Args.UT_SUCCESS_F, "getWidthRatio", "()F", "heightRatio", "getHeightRatio", "getSizeRatio", "sizeRatio", "Landroid/content/Context;", AtomString.ATOM_EXT_context, "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "biz_course_release"}, m86444k = 1, m86445mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nRatioFrameLayout.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RatioFrameLayout.kt\ncom/tmall/campus/course/base/widget/RatioFrameLayout\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,116:1\n731#2,9:117\n37#3,2:126\n*S KotlinDebug\n*F\n+ 1 RatioFrameLayout.kt\ncom/tmall/campus/course/base/widget/RatioFrameLayout\n*L\n34#1:117,9\n34#1:126,2\n*E\n"})
public final class RatioFrameLayout extends FrameLayout {
    public float heightRatio;
    public float widthRatio;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public RatioFrameLayout(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public RatioFrameLayout(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ RatioFrameLayout(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Removed duplicated region for block: B:16:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x008a  */
    @JvmOverloads
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public RatioFrameLayout(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        List listEmptyList;
        int length;
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.RatioFrameLayout);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        String strValueOf = String.valueOf(typedArrayObtainStyledAttributes.getString(R$styleable.RatioFrameLayout_sizeRatio));
        if (!TextUtils.isEmpty(strValueOf)) {
            List<String> listSplit = new Regex(SymbolExpUtil.SYMBOL_COLON).split(strValueOf, 0);
            if (!listSplit.isEmpty()) {
                ListIterator<String> listIterator = listSplit.listIterator(listSplit.size());
                while (listIterator.hasPrevious()) {
                    if (listIterator.previous().length() != 0) {
                        listEmptyList = CollectionsKt___CollectionsKt.take(listSplit, listIterator.nextIndex() + 1);
                        break;
                    }
                }
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                String[] strArr = (String[]) listEmptyList.toArray(new String[0]);
                length = strArr.length;
                if (length != 1) {
                    this.widthRatio = Float.parseFloat(strArr[0]);
                    this.heightRatio = 1.0f;
                } else if (length == 2) {
                    this.widthRatio = Float.parseFloat(strArr[0]);
                    this.heightRatio = Float.parseFloat(strArr[1]);
                } else {
                    throw new IllegalArgumentException("are you ok?");
                }
            } else {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                String[] strArr2 = (String[]) listEmptyList.toArray(new String[0]);
                length = strArr2.length;
                if (length != 1) {
                }
            }
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public final float getWidthRatio() {
        return this.widthRatio;
    }

    public final float getHeightRatio() {
        return this.heightRatio;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (this.widthRatio != 0.0f && this.heightRatio != 0.0f) {
            float sizeRatio = getSizeRatio();
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            int mode = View.MeasureSpec.getMode(widthMeasureSpec);
            int size = View.MeasureSpec.getSize(widthMeasureSpec);
            int mode2 = View.MeasureSpec.getMode(heightMeasureSpec);
            int size2 = View.MeasureSpec.getSize(heightMeasureSpec);
            int i = layoutParams.width;
            if (i != -2 && layoutParams.height != -2 && mode == 1073741824 && mode2 == 1073741824) {
                float f = size;
                float f2 = f / sizeRatio;
                float f3 = size2;
                if (f2 <= f3) {
                    heightMeasureSpec = View.MeasureSpec.makeMeasureSpec((int) f2, 1073741824);
                } else {
                    float f4 = f3 * sizeRatio;
                    if (f4 <= f) {
                        widthMeasureSpec = View.MeasureSpec.makeMeasureSpec((int) f4, 1073741824);
                    }
                }
            } else if (i != -2 && mode == 1073741824 && mode2 != 1073741824) {
                heightMeasureSpec = View.MeasureSpec.makeMeasureSpec((int) (size / sizeRatio), 1073741824);
            } else if (layoutParams.height != -2 && mode2 == 1073741824 && mode != 1073741824) {
                widthMeasureSpec = View.MeasureSpec.makeMeasureSpec((int) (size2 * sizeRatio), 1073741824);
            }
        }
        super.onMeasure(widthMeasureSpec, heightMeasureSpec);
    }

    public final float getSizeRatio() {
        return this.widthRatio / this.heightRatio;
    }
}
