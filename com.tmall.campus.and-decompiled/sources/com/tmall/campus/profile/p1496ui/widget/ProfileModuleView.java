package com.tmall.campus.profile.p1496ui.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.text.style.AbsoluteSizeSpan;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.bumptech.glide.request.RequestListener;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.imageloader.ImageViewExtensionsKt;
import com.tmall.campus.logger.Logger;
import com.tmall.campus.p1499ui.R$dimen;
import com.tmall.campus.p1499ui.R$id;
import com.tmall.campus.p1499ui.R$layout;
import com.tmall.campus.p1499ui.ViewExtensionsKt;
import com.tmall.campus.p1499ui.enums.BlockEnum;
import com.tmall.campus.p1499ui.util.BeanUtils;
import com.tmall.campus.p1499ui.util.Resource;
import com.tmall.campus.p1499ui.util.UTDataUtil;
import com.tmall.campus.profile.R$string;
import com.tmall.campus.profile.bean.ProfileFrameworkV2Info;
import com.tmall.campus.utils.DeviceUtils;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ProfileModuleView.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 42\u00020\u0001:\u00014B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u0019\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007B!\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\u0018\u0010&\u001a\u00020\u001b2\u0006\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020\u001aH\u0003J\u0010\u0010*\u001a\u00020\u001a2\u0006\u0010+\u001a\u00020\u001aH\u0002J\b\u0010,\u001a\u00020\u001bH\u0002J\u0014\u0010-\u001a\u00020\u001b2\f\u0010.\u001a\b\u0012\u0004\u0012\u00020\r0/J\u0010\u00100\u001a\u00020\u001b2\u0006\u00101\u001a\u000202H\u0002J\u001c\u00103\u001a\b\u0012\u0004\u0012\u00020\r0/2\f\u0010.\u001a\b\u0012\u0004\u0012\u00020\r0/H\u0002R!\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0012\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u000e\u0010\u0017\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R(\u0010\u0018\u001a\u0010\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u0019X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u001a\u0010 \u001a\u00020!X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%¨\u00065"}, m86443d2 = {"Lcom/tmall/campus/profile/ui/widget/ProfileModuleView;", "Landroid/widget/LinearLayout;", AtomString.ATOM_EXT_context, "Landroid/content/Context;", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyle", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "functions", "", "Lcom/tmall/campus/profile/bean/ProfileFrameworkV2Info$ToolInfoV2;", "getFunctions", "()Ljava/util/List;", "functions$delegate", "Lkotlin/Lazy;", "itemLayout", "getItemLayout", "()I", "setItemLayout", "(I)V", "margin12", "onItemClickListener", "Lkotlin/Function1;", "", "", "getOnItemClickListener", "()Lkotlin/jvm/functions/Function1;", "setOnItemClickListener", "(Lkotlin/jvm/functions/Function1;)V", "singleLineCount", "", "getSingleLineCount", "()F", "setSingleLineCount", "(F)V", "dynamicChangeFontSize", "tvContent", "Landroid/widget/TextView;", "subTitle", "formatNumber", "numberStr", "initView", "setFunctionList", "list", "", "setLayoutParams", "itemView", "Landroid/view/View;", "toolsListFilter", "Companion", "biz_profile_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
@SourceDebugExtension({"SMAP\nProfileModuleView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ProfileModuleView.kt\ncom/tmall/campus/profile/ui/widget/ProfileModuleView\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,212:1\n766#2:213\n857#2,2:214\n1864#2,3:216\n*S KotlinDebug\n*F\n+ 1 ProfileModuleView.kt\ncom/tmall/campus/profile/ui/widget/ProfileModuleView\n*L\n58#1:213\n58#1:214,2\n63#1:216,3\n*E\n"})
public final class ProfileModuleView extends LinearLayout {

    /* JADX INFO: renamed from: functions$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy functions;
    public int itemLayout;
    public final int margin12;

    @Nullable
    public Function1<? super String, Unit> onItemClickListener;
    public float singleLineCount;

    private final List<ProfileFrameworkV2Info.ToolInfoV2> getFunctions() {
        return (List) this.functions.getValue();
    }

    @Nullable
    public final Function1<String, Unit> getOnItemClickListener() {
        return this.onItemClickListener;
    }

    public final void setOnItemClickListener(@Nullable Function1<? super String, Unit> function1) {
        this.onItemClickListener = function1;
    }

    public final float getSingleLineCount() {
        return this.singleLineCount;
    }

    public final void setSingleLineCount(float f) {
        this.singleLineCount = f;
    }

    public final int getItemLayout() {
        return this.itemLayout;
    }

    public final void setItemLayout(int i) {
        this.itemLayout = i;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ProfileModuleView(@NotNull Context context) {
        this(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ProfileModuleView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProfileModuleView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.functions = LazyKt__LazyJVMKt.lazy(new Function0<List<ProfileFrameworkV2Info.ToolInfoV2>>() { // from class: com.tmall.campus.profile.ui.widget.ProfileModuleView$functions$2
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final List<ProfileFrameworkV2Info.ToolInfoV2> invoke() {
                return new ArrayList();
            }
        });
        this.margin12 = (int) Resource.getDimens(R$dimen.dp_12);
        this.singleLineCount = 4.0f;
        this.itemLayout = R$layout.item_personal_function_tab;
    }

    public final void setFunctionList(@NotNull List<ProfileFrameworkV2Info.ToolInfoV2> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        getFunctions().clear();
        getFunctions().addAll(toolsListFilter(list));
        initView();
    }

    public final List<ProfileFrameworkV2Info.ToolInfoV2> toolsListFilter(List<ProfileFrameworkV2Info.ToolInfoV2> list) {
        String subTitle;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            ProfileFrameworkV2Info.ToolInfoV2 toolInfoV2 = (ProfileFrameworkV2Info.ToolInfoV2) obj;
            String icon = toolInfoV2.getIcon();
            if ((icon != null && icon.length() != 0) || ((subTitle = toolInfoV2.getSubTitle()) != null && subTitle.length() != 0)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public final void initView() {
        TextView textView;
        String subTitle;
        removeAllViews();
        final int i = 0;
        for (Object obj : getFunctions()) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            final ProfileFrameworkV2Info.ToolInfoV2 toolInfoV2 = (ProfileFrameworkV2Info.ToolInfoV2) obj;
            View viewInflate = LayoutInflater.from(getContext()).inflate(this.itemLayout, (ViewGroup) this, false);
            TextView textView2 = (TextView) viewInflate.findViewById(R$id.tv_function);
            ImageView imageView = (ImageView) viewInflate.findViewById(R$id.iv_function);
            TextView textView3 = (TextView) viewInflate.findViewById(R$id.tv_corner_content);
            TextView textView4 = (TextView) viewInflate.findViewById(R$id.tv_content);
            View viewFindViewById = viewInflate.findViewById(R$id.iv_red_point);
            String icon = toolInfoV2.getIcon();
            if (icon != null) {
                Intrinsics.checkNotNull(imageView);
                ViewExtensionsKt.visible(imageView);
                textView = textView4;
                ImageViewExtensionsKt.load(imageView, icon, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 2) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 4) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 8) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 16) != 0 ? false : false, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 32) == 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 64) != 0 ? null : null, (RequestListener<Drawable>) ((MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 128) == 0 ? null : null));
            } else {
                textView = textView4;
            }
            String icon2 = toolInfoV2.getIcon();
            if ((icon2 == null || StringsKt__StringsJVMKt.isBlank(icon2)) && (subTitle = toolInfoV2.getSubTitle()) != null) {
                Intrinsics.checkNotNull(textView);
                ViewExtensionsKt.visible(textView);
                if (StringsKt__StringsJVMKt.startsWith$default(subTitle, "¥", false, 2, null)) {
                    dynamicChangeFontSize(textView, subTitle);
                } else {
                    textView.setText(toolInfoV2.getSubTitle());
                }
            }
            String badge = toolInfoV2.getBadge();
            if (badge != null && !StringsKt__StringsJVMKt.isBlank(badge)) {
                Intrinsics.checkNotNull(textView3);
                ViewExtensionsKt.visible(textView3);
                if (toolInfoV2.getBadge().length() > 3) {
                    textView3.setTextSize(0, Resource.getSpDimensPixelSize(R$dimen.sp_9));
                }
                textView3.setText(toolInfoV2.getBadge());
            }
            textView2.setText(toolInfoV2.getTitle());
            if (Intrinsics.areEqual(toolInfoV2.getUnpaid(), Boolean.TRUE)) {
                Intrinsics.checkNotNull(viewFindViewById);
                ViewExtensionsKt.visible(viewFindViewById);
            }
            Intrinsics.checkNotNull(viewInflate);
            ViewExtensionsKt.setOnThrottleClickListener(viewInflate, new Function0<Unit>() { // from class: com.tmall.campus.profile.ui.widget.ProfileModuleView$initView$1$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    BlockEnum blockEnum;
                    Function1<String, Unit> onItemClickListener;
                    String jumpUrl = toolInfoV2.getJumpUrl();
                    if (jumpUrl != null && (onItemClickListener = this.getOnItemClickListener()) != null) {
                        onItemClickListener.invoke(jumpUrl);
                    }
                    Logger logger = Logger.INSTANCE;
                    String block = BlockEnum.PROFILEBLOCK1.getBlock();
                    UTDataUtil uTDataUtil = UTDataUtil.INSTANCE;
                    logger.viewClick("Page_Mine", block, uTDataUtil.getArgsData(Integer.valueOf(i), toolInfoV2));
                    String title = toolInfoV2.getTitle();
                    if (Intrinsics.areEqual(title, Resource.getString(R$string.order_ride))) {
                        blockEnum = BlockEnum.ORDER_CYCLING;
                    } else if (Intrinsics.areEqual(title, Resource.getString(R$string.order_wash_and_care))) {
                        blockEnum = BlockEnum.ORDER_WASH_AND_CARE;
                    } else if (Intrinsics.areEqual(title, Resource.getString(R$string.order_store))) {
                        blockEnum = BlockEnum.ORDER_STORE;
                    } else if (Intrinsics.areEqual(title, Resource.getString(R$string.order_print))) {
                        blockEnum = BlockEnum.ORDER_PRINT;
                    } else {
                        blockEnum = Intrinsics.areEqual(title, Resource.getString(R$string.order_mall)) ? BlockEnum.ORDER_MALL : BlockEnum.ORDER_CYCLING;
                    }
                    logger.viewClick("Page_Mine", blockEnum.getBlock(), uTDataUtil.getArgsData(Integer.valueOf(i), toolInfoV2));
                }
            });
            Logger.INSTANCE.bindExposureTag(viewInflate, BlockEnum.PROFILEBLOCK1.getBlock(), "tmindex" + i, BeanUtils.INSTANCE.beanToMap(toolInfoV2));
            setLayoutParams(viewInflate);
            addView(viewInflate);
            i = i2;
        }
    }

    @SuppressLint({"SetTextI18n"})
    public final void dynamicChangeFontSize(TextView tvContent, String subTitle) {
        try {
            String number = formatNumber(StringsKt__StringsKt.trim((CharSequence) StringsKt__StringsJVMKt.replace$default(subTitle, "¥", "", false, 4, (Object) null)).toString());
            List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) number, new String[]{"."}, false, 0, 6, (Object) null);
            String str = (String) CollectionsKt___CollectionsKt.getOrNull(listSplit$default, 0);
            String str2 = (String) CollectionsKt___CollectionsKt.getOrNull(listSplit$default, 1);
            int length = (str != null ? str.length() : 0) + (str2 != null ? str2.length() : 0);
            if (length > 6) {
                StringBuilder sb = new StringBuilder();
                String strSubstring = number.substring(0, Math.min(6, number.length()));
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                sb.append(strSubstring);
                sb.append("...");
                SpannableString spannableString = new SpannableString((char) 165 + sb.toString());
                spannableString.setSpan(new AbsoluteSizeSpan((int) Resource.getSpDimensPixelSize(R$dimen.sp_14)), 0, 1, 33);
                spannableString.setSpan(new AbsoluteSizeSpan((int) Resource.getSpDimensPixelSize(R$dimen.sp_16)), 1, spannableString.length(), 33);
                tvContent.setText(spannableString);
                return;
            }
            if (length > 5) {
                SpannableString spannableString2 = new SpannableString((char) 165 + number);
                spannableString2.setSpan(new AbsoluteSizeSpan((int) Resource.getSpDimensPixelSize(R$dimen.sp_14)), 0, 1, 33);
                spannableString2.setSpan(new AbsoluteSizeSpan((int) Resource.getSpDimensPixelSize(R$dimen.sp_16)), 1, spannableString2.length(), 33);
                tvContent.setText(spannableString2);
                return;
            }
            SpannableString spannableString3 = new SpannableString((char) 165 + number);
            spannableString3.setSpan(new AbsoluteSizeSpan((int) Resource.getSpDimensPixelSize(R$dimen.sp_14)), 0, 1, 33);
            spannableString3.setSpan(new AbsoluteSizeSpan((int) Resource.getSpDimensPixelSize(R$dimen.sp_20)), 1, spannableString3.length(), 33);
            tvContent.setText(spannableString3);
        } catch (Exception unused) {
            SpannableString spannableString4 = new SpannableString(subTitle);
            spannableString4.setSpan(new AbsoluteSizeSpan((int) Resource.getSpDimensPixelSize(R$dimen.sp_14)), 0, 1, 33);
            spannableString4.setSpan(new AbsoluteSizeSpan((int) Resource.getSpDimensPixelSize(R$dimen.sp_20)), 1, spannableString4.length(), 33);
            tvContent.setText(spannableString4);
        }
    }

    public final String formatNumber(String numberStr) {
        try {
            double d = Double.parseDouble(numberStr);
            long j = (long) d;
            if (d == j) {
                numberStr = String.valueOf(j);
            } else {
                numberStr = StringsKt__StringsKt.trimEnd(StringsKt__StringsKt.trimEnd(String.valueOf(d), '0'), '.');
            }
        } catch (Exception unused) {
        }
        return numberStr;
    }

    private final void setLayoutParams(View itemView) {
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.width = (int) ((DeviceUtils.INSTANCE.getScreenWidth() - (this.margin12 * 2)) / this.singleLineCount);
        itemView.setLayoutParams(layoutParams);
    }
}
