package com.tmall.campus.home.store;

import android.graphics.Paint;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RoundRectShape;
import android.text.SpannableString;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.StyleSpan;
import android.widget.TextView;
import com.ali.user.mobile.app.constant.UTConstant;
import com.anythink.core.p212d.p214b.C5255e;
import com.tmall.campus.home.store.StoreOperateResourceCode;
import com.tmall.campus.p1499ui.R$dimen;
import com.tmall.campus.p1499ui.ViewExtensionsKt;
import com.tmall.campus.p1499ui.util.Resource;
import com.tmall.campus.utils.extensions.UnitExtensionsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: StoreUIExtensions.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b9\u001a;\u0010\n\u001a\u00020\t*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000b\u001a?\u0010\u000f\u001a\u00020\t*\u00020\u00002\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00010\f2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00010\f2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u0015\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u0005¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u001b\u0010\u0016\u001a\u00020\t*\u00020\u00002\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b\u0016\u0010\u0017\u001a#\u0010\u0018\u001a\u00020\t*\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u0018\u0010\u0019\"\u0017\u0010\u001b\u001a\u00020\u001a8\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0017\u0010\u001f\u001a\u00020\u001a8\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u001c\u001a\u0004\b \u0010\u001e\"\u0017\u0010!\u001a\u00020\u001a8\u0006¢\u0006\f\n\u0004\b!\u0010\u001c\u001a\u0004\b\"\u0010\u001e\"\u0017\u0010#\u001a\u00020\u001a8\u0006¢\u0006\f\n\u0004\b#\u0010\u001c\u001a\u0004\b$\u0010\u001e\"\u0017\u0010%\u001a\u00020\u001a8\u0006¢\u0006\f\n\u0004\b%\u0010\u001c\u001a\u0004\b&\u0010\u001e\"\u0017\u0010'\u001a\u00020\u001a8\u0006¢\u0006\f\n\u0004\b'\u0010\u001c\u001a\u0004\b(\u0010\u001e\"\u0017\u0010)\u001a\u00020\u001a8\u0006¢\u0006\f\n\u0004\b)\u0010\u001c\u001a\u0004\b*\u0010\u001e\"\u0017\u0010+\u001a\u00020\u001a8\u0006¢\u0006\f\n\u0004\b+\u0010\u001c\u001a\u0004\b,\u0010\u001e\"\u0017\u0010-\u001a\u00020\u001a8\u0006¢\u0006\f\n\u0004\b-\u0010\u001c\u001a\u0004\b.\u0010\u001e\"\u0017\u0010/\u001a\u00020\u001a8\u0006¢\u0006\f\n\u0004\b/\u0010\u001c\u001a\u0004\b0\u0010\u001e\"\u0017\u00101\u001a\u00020\u001a8\u0006¢\u0006\f\n\u0004\b1\u0010\u001c\u001a\u0004\b2\u0010\u001e\"\u0017\u00103\u001a\u00020\u001a8\u0006¢\u0006\f\n\u0004\b3\u0010\u001c\u001a\u0004\b4\u0010\u001e\"\u0017\u00105\u001a\u00020\u001a8\u0006¢\u0006\f\n\u0004\b5\u0010\u001c\u001a\u0004\b6\u0010\u001e\"\u0017\u00107\u001a\u00020\u001a8\u0006¢\u0006\f\n\u0004\b7\u0010\u001c\u001a\u0004\b8\u0010\u001e\"\u0017\u00109\u001a\u00020\u001a8\u0006¢\u0006\f\n\u0004\b9\u0010\u001c\u001a\u0004\b:\u0010\u001e\"\u0017\u0010;\u001a\u00020\u001a8\u0006¢\u0006\f\n\u0004\b;\u0010\u001c\u001a\u0004\b<\u0010\u001e\"\u0017\u0010=\u001a\u00020\u001a8\u0006¢\u0006\f\n\u0004\b=\u0010\u001c\u001a\u0004\b>\u0010\u001e\"\u0017\u0010?\u001a\u00020\u001a8\u0006¢\u0006\f\n\u0004\b?\u0010\u001c\u001a\u0004\b@\u0010\u001e\"\u0017\u0010A\u001a\u00020\u001a8\u0006¢\u0006\f\n\u0004\bA\u0010\u001c\u001a\u0004\bB\u0010\u001e\"\u0017\u0010C\u001a\u00020\u001a8\u0006¢\u0006\f\n\u0004\bC\u0010\u001c\u001a\u0004\bD\u0010\u001e\"\u0017\u0010E\u001a\u00020\u001a8\u0006¢\u0006\f\n\u0004\bE\u0010\u001c\u001a\u0004\bF\u0010\u001e\"\u0017\u0010G\u001a\u00020\u001a8\u0006¢\u0006\f\n\u0004\bG\u0010\u001c\u001a\u0004\bH\u0010\u001e\"\u0017\u0010I\u001a\u00020\u001a8\u0006¢\u0006\f\n\u0004\bI\u0010\u001c\u001a\u0004\bJ\u0010\u001e\"\u0017\u0010K\u001a\u00020\u001a8\u0006¢\u0006\f\n\u0004\bK\u0010\u001c\u001a\u0004\bL\u0010\u001e\"\u0017\u0010M\u001a\u00020\u001a8\u0006¢\u0006\f\n\u0004\bM\u0010\u001c\u001a\u0004\bN\u0010\u001e\"\u0017\u0010O\u001a\u00020\u001a8\u0006¢\u0006\f\n\u0004\bO\u0010\u001c\u001a\u0004\bP\u0010\u001e\"\u0017\u0010Q\u001a\u00020\u001a8\u0006¢\u0006\f\n\u0004\bQ\u0010\u001c\u001a\u0004\bR\u0010\u001e¨\u0006S"}, m86443d2 = {"Landroid/widget/TextView;", "", "beforeSize", "afterSize", "splitIndex", "", "wholeText", "", "needBoldStyle", "", "splitDifferentSizeByIndex", "(Landroid/widget/TextView;IIILjava/lang/String;Z)V", "", "textSizeList", "indexList", "splitDifferentSizeByIndexList", "(Landroid/widget/TextView;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Z)V", C5255e.a.f18114h, "integerMoreThanThreeDigits", "(Ljava/lang/String;)Z", "Lcom/tmall/campus/home/store/StoreOperateResourceCode$PromotionDesc;", "promotionDesc", "initOperationText", "(Landroid/widget/TextView;Lcom/tmall/campus/home/store/StoreOperateResourceCode$PromotionDesc;)V", "handlePriceUI", "(Landroid/widget/TextView;Ljava/lang/String;Z)V", "", "margin0_5", UTConstant.Args.UT_SUCCESS_F, "getMargin0_5", "()F", "margin1", "getMargin1", "margin2", "getMargin2", "margin4", "getMargin4", "margin5", "getMargin5", "margin6", "getMargin6", "margin7_5", "getMargin7_5", "margin8", "getMargin8", "margin8_5", "getMargin8_5", "margin9_5", "getMargin9_5", "margin12", "getMargin12", "margin16", "getMargin16", "margin13_5", "getMargin13_5", "margin20", "getMargin20", "margin24", "getMargin24", "margin25", "getMargin25", "margin28", "getMargin28", "margin32", "getMargin32", "margin40", "getMargin40", "margin50", "getMargin50", "margin68", "getMargin68", "margin75", "getMargin75", "margin78", "getMargin78", "margin101", "getMargin101", "margin113", "getMargin113", "margin120", "getMargin120", "margin250", "getMargin250", "biz_home_release"}, m86444k = 2, m86445mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nStoreUIExtensions.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StoreUIExtensions.kt\ncom/tmall/campus/home/store/StoreUIExtensionsKt\n+ 2 _Strings.kt\nkotlin/text/StringsKt___StringsKt\n*L\n1#1,182:1\n151#2,6:183\n151#2,6:189\n151#2,6:195\n*S KotlinDebug\n*F\n+ 1 StoreUIExtensions.kt\ncom/tmall/campus/home/store/StoreUIExtensionsKt\n*L\n140#1:183,6\n142#1:189,6\n170#1:195,6\n*E\n"})
public final class StoreUIExtensionsKt {
    public static final float margin0_5 = Resource.getDimens(R$dimen.dp_0_5);
    public static final float margin1 = Resource.getDimens(R$dimen.dp_1);
    public static final float margin2 = UnitExtensionsKt.getCorrectDp(2);
    public static final float margin4 = UnitExtensionsKt.getCorrectDp(4);
    public static final float margin5 = UnitExtensionsKt.getCorrectDp(5);
    public static final float margin6 = UnitExtensionsKt.getCorrectDp(6);
    public static final float margin7_5 = UnitExtensionsKt.getCorrectDp(7.5f);
    public static final float margin8 = Resource.getDimens(R$dimen.dp_8);
    public static final float margin8_5 = Resource.getDimens(R$dimen.dp_8_5);
    public static final float margin9_5 = UnitExtensionsKt.getCorrectDp(9.5f);
    public static final float margin12 = Resource.getDimens(R$dimen.dp_12);
    public static final float margin16 = Resource.getDimens(R$dimen.dp_16);
    public static final float margin13_5 = UnitExtensionsKt.getCorrectDp(13.5f);
    public static final float margin20 = UnitExtensionsKt.getCorrectDp(20);
    public static final float margin24 = Resource.getDimens(R$dimen.dp_24);
    public static final float margin25 = UnitExtensionsKt.getCorrectDp(25);
    public static final float margin28 = UnitExtensionsKt.getCorrectDp(28);
    public static final float margin32 = UnitExtensionsKt.getCorrectDp(32);
    public static final float margin40 = UnitExtensionsKt.getCorrectDp(40);
    public static final float margin50 = UnitExtensionsKt.getCorrectDp(50);
    public static final float margin68 = Resource.getDimens(R$dimen.dp_68);
    public static final float margin75 = Resource.getDimens(R$dimen.dp_75);
    public static final float margin78 = Resource.getDimens(R$dimen.dp_78);
    public static final float margin101 = UnitExtensionsKt.getCorrectDp(101);
    public static final float margin113 = Resource.getDimens(R$dimen.dp_113);
    public static final float margin120 = UnitExtensionsKt.getCorrectDp(120);
    public static final float margin250 = UnitExtensionsKt.getCorrectDp(250);

    public static final float getMargin4() {
        return margin4;
    }

    public static final float getMargin8() {
        return margin8;
    }

    public static final float getMargin8_5() {
        return margin8_5;
    }

    public static final float getMargin9_5() {
        return margin9_5;
    }

    public static final float getMargin12() {
        return margin12;
    }

    public static final float getMargin16() {
        return margin16;
    }

    public static final float getMargin13_5() {
        return margin13_5;
    }

    public static final float getMargin24() {
        return margin24;
    }

    public static final float getMargin32() {
        return margin32;
    }

    public static final float getMargin40() {
        return margin40;
    }

    public static final float getMargin50() {
        return margin50;
    }

    public static final float getMargin75() {
        return margin75;
    }

    public static final float getMargin78() {
        return margin78;
    }

    public static final void splitDifferentSizeByIndex(TextView textView, int i, int i2, int i3, String str, boolean z) {
        if (str.length() < i3) {
            return;
        }
        try {
            SpannableString spannableString = new SpannableString(str);
            spannableString.setSpan(new AbsoluteSizeSpan(i), 0, i3, 33);
            spannableString.setSpan(new AbsoluteSizeSpan(i2), i3, str.length(), 33);
            if (z) {
                spannableString.setSpan(new StyleSpan(1), 1, str.length(), 33);
            }
            textView.setText(spannableString);
        } catch (Exception unused) {
        }
    }

    public static final void splitDifferentSizeByIndexList(TextView textView, List<Integer> list, List<Integer> list2, String str, boolean z) {
        int iIntValue;
        if (list.size() == list2.size() + 1 && str.length() >= list2.get(list2.size() - 1).intValue()) {
            try {
                SpannableString spannableString = new SpannableString(str);
                int size = list.size();
                int iIntValue2 = 0;
                for (int i = 0; i < size; i++) {
                    if (i == list.size() - 1) {
                        iIntValue = str.length();
                    } else {
                        iIntValue = list2.get(i).intValue();
                    }
                    if (iIntValue != -1) {
                        spannableString.setSpan(new AbsoluteSizeSpan(list.get(i).intValue()), iIntValue2, iIntValue, 33);
                        if (i == list.size() - 1) {
                            break;
                        } else {
                            iIntValue2 = list2.get(i).intValue();
                        }
                    }
                }
                if (z) {
                    spannableString.setSpan(new StyleSpan(1), 1, str.length(), 33);
                }
                textView.setText(spannableString);
            } catch (Exception e) {
                e.getMessage();
            }
        }
    }

    public static final boolean integerMoreThanThreeDigits(@NotNull String price) {
        Intrinsics.checkNotNullParameter(price, "price");
        List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) price, new String[]{"."}, false, 0, 6, (Object) null);
        return listSplit$default.size() > 1 && ((String) listSplit$default.get(0)).length() >= 3;
    }

    public static final void initOperationText(@NotNull TextView textView, @Nullable StoreOperateResourceCode.PromotionDesc promotionDesc) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        Unit unit = null;
        if (promotionDesc != null) {
            ViewExtensionsKt.visible(textView);
            String description = promotionDesc.getDescription();
            if (description == null || StringsKt__StringsJVMKt.isBlank(description)) {
                return;
            }
            float dimens = Resource.getDimens(R$dimen.dp_2);
            ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape(new float[]{dimens, dimens, dimens, dimens, dimens, dimens, dimens, dimens}, null, null));
            Paint paint = shapeDrawable.getPaint();
            Resource resource = Resource.INSTANCE;
            paint.setColor(Resource.safeParseColor$default(resource, promotionDesc.getBgColorHex(), 0, 2, null));
            textView.setBackground(shapeDrawable);
            textView.setText(promotionDesc.getDescription());
            textView.setTextColor(Resource.safeParseColor$default(resource, promotionDesc.getFontColorHex(), 0, 2, null));
            unit = Unit.INSTANCE;
        }
        if (unit == null) {
            ViewExtensionsKt.gone(textView);
        }
    }

    public static /* synthetic */ void handlePriceUI$default(TextView textView, String str, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = true;
        }
        handlePriceUI(textView, str, z);
    }

    public static final void handlePriceUI(@NotNull TextView textView, @NotNull String price, boolean z) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        Intrinsics.checkNotNullParameter(price, "price");
        String string = textView.getText().toString();
        if (integerMoreThanThreeDigits(price)) {
            List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf((int) Resource.getSpDimens(R$dimen.sp_8)), Integer.valueOf((int) Resource.getSpDimens(R$dimen.sp_12)), Integer.valueOf((int) Resource.getSpDimens(R$dimen.sp_8))});
            Integer[] numArr = new Integer[2];
            int i = 0;
            numArr[0] = 1;
            int length = string.length();
            while (true) {
                if (i >= length) {
                    i = -1;
                    break;
                } else if (string.charAt(i) == '.') {
                    break;
                } else {
                    i++;
                }
            }
            numArr[1] = Integer.valueOf(i);
            splitDifferentSizeByIndexList(textView, listListOf, CollectionsKt__CollectionsKt.listOf((Object[]) numArr), string, z);
            return;
        }
        splitDifferentSizeByIndex(textView, (int) Resource.getSpDimens(R$dimen.sp_8), (int) Resource.getSpDimens(R$dimen.sp_12), 1, string, z);
    }
}
