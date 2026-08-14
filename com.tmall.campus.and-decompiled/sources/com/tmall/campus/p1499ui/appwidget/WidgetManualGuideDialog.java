package com.tmall.campus.p1499ui.appwidget;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.taobao.android.weex_ability.page.WeexContainerFragment;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.p1499ui.R$color;
import com.tmall.campus.p1499ui.R$dimen;
import com.tmall.campus.p1499ui.R$drawable;
import com.tmall.campus.p1499ui.R$id;
import com.tmall.campus.p1499ui.R$layout;
import com.tmall.campus.p1499ui.R$string;
import com.tmall.campus.p1499ui.ViewExtensionsKt;
import com.tmall.campus.p1499ui.base.BaseBottomDialog;
import com.tmall.campus.p1499ui.bean.WidgetType;
import com.tmall.campus.p1499ui.util.Resource;
import com.tmall.campus.p1499ui.widget.banner.Banner;
import com.tmall.campus.p1499ui.widget.banner.BannerConfig;
import com.tmall.campus.p1499ui.widget.banner.OnBackgroundChangeCallback;
import com.tmall.campus.p1499ui.widget.banner.indicator.BaseIndicator;
import com.tmall.campus.p1499ui.widget.banner.indicator.CircleIndicator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: WidgetManualGuideDialog.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 +2\u00020\u0001:\u0001+B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001dH\u0002J\b\u0010\u001e\u001a\u00020\u001fH\u0016J\n\u0010 \u001a\u0004\u0018\u00010!H\u0002J\b\u0010\"\u001a\u00020\u0005H\u0016J\b\u0010#\u001a\u00020\u001bH\u0016J\u0010\u0010$\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001dH\u0002J\u0010\u0010%\u001a\u00020\u001b2\u0006\u0010&\u001a\u00020'H\u0016J\b\u0010(\u001a\u00020\u001bH\u0002J\b\u0010)\u001a\u00020\u001bH\u0002J\b\u0010*\u001a\u00020\u001bH\u0002R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00050\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0014X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0014X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0014X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006,"}, m86443d2 = {"Lcom/tmall/campus/ui/appwidget/WidgetManualGuideDialog;", "Lcom/tmall/campus/ui/base/BaseBottomDialog;", "()V", "banner", "Lcom/tmall/campus/ui/widget/banner/Banner;", "", "bannerAdapter", "Lcom/tmall/campus/ui/appwidget/WidgetGuideBannerAdapter;", "currentStep", "flIndicator", "Landroid/widget/FrameLayout;", "flLeftArrow", "flRightArrow", "imgResList", "", "indicator", "Lcom/tmall/campus/ui/widget/banner/indicator/BaseIndicator;", "ivClose", "Landroid/widget/ImageView;", "tvBtn", "Landroid/widget/TextView;", "tvDescription", "tvStep", "tvTitle", "widgetType", "Lcom/tmall/campus/ui/bean/WidgetType;", "backToHome", "", AtomString.ATOM_EXT_context, "Landroid/content/Context;", "canCancelableOutside", "", "getDescriptionText", "Landroid/text/SpannableString;", "getDialogLayoutId", WeexContainerFragment.KEY_INIT_DATA, "initIndicator", "initView", "view", "Landroid/view/View;", "registerListener", "updateContent", "updateSubTitle", "Companion", "campus_ui_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
@SourceDebugExtension({"SMAP\nWidgetManualGuideDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WidgetManualGuideDialog.kt\ncom/tmall/campus/ui/appwidget/WidgetManualGuideDialog\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,213:1\n1#2:214\n*E\n"})
public final class WidgetManualGuideDialog extends BaseBottomDialog {
    public Banner<Integer> banner;

    @Nullable
    public WidgetGuideBannerAdapter bannerAdapter;
    public int currentStep;
    public FrameLayout flIndicator;
    public FrameLayout flLeftArrow;
    public FrameLayout flRightArrow;

    @NotNull
    public final List<Integer> imgResList = CollectionsKt__CollectionsKt.mutableListOf(Integer.valueOf(R$drawable.ic_widget_guide_first), Integer.valueOf(R$drawable.ic_widget_guide_second), Integer.valueOf(R$drawable.ic_widget_guide_third), Integer.valueOf(R$drawable.ic_widget_guide_forth), Integer.valueOf(R$drawable.ic_widget_guide_fifth), Integer.valueOf(R$drawable.ic_widget_guide_final));

    @Nullable
    public BaseIndicator indicator;
    public ImageView ivClose;
    public TextView tvBtn;
    public TextView tvDescription;
    public TextView tvStep;
    public TextView tvTitle;

    @Nullable
    public WidgetType widgetType;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final float dp6 = Resource.getDimens(R$dimen.dp_6);
    public static final float dp3 = Resource.getDimens(R$dimen.dp_3);

    /* JADX INFO: compiled from: WidgetManualGuideDialog.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[WidgetType.values().length];
            try {
                iArr[WidgetType.AI_ASSISTANT_SMALL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[WidgetType.AI_ASSISTANT_MEDIUM.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[WidgetType.AI_FORTUNE_TELLING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Override // com.tmall.campus.p1499ui.base.BaseBottomDialog
    public boolean canCancelableOutside() {
        return false;
    }

    /* JADX INFO: compiled from: WidgetManualGuideDialog.kt */
    @Metadata(m86442d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, m86443d2 = {"Lcom/tmall/campus/ui/appwidget/WidgetManualGuideDialog$Companion;", "", "()V", "KEY_WIDGET_TYPE", "", "dp3", "", "dp6", "newInstance", "Lcom/tmall/campus/ui/appwidget/WidgetManualGuideDialog;", "widgetType", "Lcom/tmall/campus/ui/bean/WidgetType;", "campus_ui_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Companion() {
        }

        @NotNull
        public final WidgetManualGuideDialog newInstance(@NotNull WidgetType widgetType) {
            Intrinsics.checkNotNullParameter(widgetType, "widgetType");
            WidgetManualGuideDialog widgetManualGuideDialog = new WidgetManualGuideDialog();
            Bundle bundle = new Bundle();
            bundle.putParcelable("widget_type", widgetType);
            widgetManualGuideDialog.setArguments(bundle);
            return widgetManualGuideDialog;
        }
    }

    @Override // com.tmall.campus.p1499ui.base.BaseBottomDialog
    public void initData() {
        Bundle arguments = getArguments();
        WidgetType widgetType = arguments != null ? (WidgetType) arguments.getParcelable("widget_type") : null;
        this.widgetType = widgetType;
        if (widgetType == null) {
            dismiss();
        }
    }

    @Override // com.tmall.campus.p1499ui.base.BaseBottomDialog
    public void initView(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        View viewFindViewById = view.findViewById(R$id.banner);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.banner = (Banner) viewFindViewById;
        View viewFindViewById2 = view.findViewById(R$id.tv_title);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.tvTitle = (TextView) viewFindViewById2;
        View viewFindViewById3 = view.findViewById(R$id.tv_description);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.tvDescription = (TextView) viewFindViewById3;
        View viewFindViewById4 = view.findViewById(R$id.fl_indicator);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.flIndicator = (FrameLayout) viewFindViewById4;
        View viewFindViewById5 = view.findViewById(R$id.fl_left_arrow);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        this.flLeftArrow = (FrameLayout) viewFindViewById5;
        View viewFindViewById6 = view.findViewById(R$id.fl_right_arrow);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
        this.flRightArrow = (FrameLayout) viewFindViewById6;
        View viewFindViewById7 = view.findViewById(R$id.tv_btn);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "findViewById(...)");
        this.tvBtn = (TextView) viewFindViewById7;
        View viewFindViewById8 = view.findViewById(R$id.tv_step);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById8, "findViewById(...)");
        this.tvStep = (TextView) viewFindViewById8;
        View viewFindViewById9 = view.findViewById(R$id.iv_close);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById9, "findViewById(...)");
        this.ivClose = (ImageView) viewFindViewById9;
        WidgetGuideBannerAdapter widgetGuideBannerAdapter = new WidgetGuideBannerAdapter();
        this.bannerAdapter = widgetGuideBannerAdapter;
        Banner<Integer> banner = this.banner;
        Banner<Integer> banner2 = null;
        if (banner == null) {
            Intrinsics.throwUninitializedPropertyAccessException("banner");
            banner = null;
        }
        banner.setAdapter(widgetGuideBannerAdapter);
        Banner<Integer> banner3 = this.banner;
        if (banner3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("banner");
        } else {
            banner2 = banner3;
        }
        banner2.setData(this.imgResList);
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        initIndicator(context);
        updateContent();
        registerListener();
    }

    public final void updateContent() {
        WidgetType widgetType = this.widgetType;
        int i = widgetType == null ? -1 : WhenMappings.$EnumSwitchMapping$0[widgetType.ordinal()];
        TextView textView = null;
        if (i == 1 || i == 2) {
            TextView textView2 = this.tvTitle;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvTitle");
            } else {
                textView = textView2;
            }
            textView.setText(Resource.getString(R$string.widget_add_title, Resource.getString(R$string.ai_assistant_widget_title)));
        } else if (i == 3) {
            TextView textView3 = this.tvTitle;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvTitle");
            } else {
                textView = textView3;
            }
            textView.setText(Resource.getString(R$string.widget_add_title, Resource.getString(R$string.ai_fortune_telling_widget_title)));
        }
        updateSubTitle();
    }

    public final void updateSubTitle() {
        String str;
        int i = this.currentStep;
        if (i == 0) {
            str = "一";
        } else if (i == 1) {
            str = "二";
        } else if (i == 2) {
            str = "三";
        } else if (i == 3) {
            str = "四";
        } else if (i == 4) {
            str = "五";
        } else {
            str = "";
        }
        TextView textView = null;
        if (i >= 0 && i < 5) {
            TextView textView2 = this.tvStep;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvStep");
                textView2 = null;
            }
            textView2.setText(Resource.getString(R$string.widget_which_step, str));
        } else {
            TextView textView3 = this.tvStep;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvStep");
                textView3 = null;
            }
            textView3.setText(Resource.getString(R$string.widget_final_step));
        }
        TextView textView4 = this.tvDescription;
        if (textView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvDescription");
        } else {
            textView = textView4;
        }
        textView.setText(getDescriptionText());
    }

    private final void initIndicator(Context context) {
        CircleIndicator circleIndicator = new CircleIndicator(context);
        this.indicator = circleIndicator;
        BannerConfig config = circleIndicator.getConfig();
        if (config != null) {
            float f = dp6;
            config.setIndicatorHeight(f);
            config.setIndicatorRadius(dp3);
            config.setIndicatorSpan(f);
            Resource resource = Resource.INSTANCE;
            config.setNormalColor(resource.getColor(R$color.color_F4F4F4));
            config.setSelectedColor(resource.getColor(R$color.color_FF2842));
        }
        FrameLayout frameLayout = this.flIndicator;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("flIndicator");
            frameLayout = null;
        }
        BaseIndicator baseIndicator = this.indicator;
        frameLayout.addView(baseIndicator != null ? baseIndicator.getIndicatorView() : null);
        WidgetGuideBannerAdapter widgetGuideBannerAdapter = this.bannerAdapter;
        if (widgetGuideBannerAdapter != null) {
            int realCount = widgetGuideBannerAdapter.getRealCount();
            BaseIndicator baseIndicator2 = this.indicator;
            if (baseIndicator2 != null) {
                baseIndicator2.onPageChange(realCount);
            }
        }
    }

    public final SpannableString getDescriptionText() {
        String string;
        int i = this.currentStep;
        if (i < 0 || i >= 6) {
            return null;
        }
        if (i == 0) {
            string = Resource.getString(R$string.widget_add_first_description);
        } else if (i == 1) {
            string = Resource.getString(R$string.widget_add_second_description);
        } else if (i == 2) {
            string = Resource.getString(R$string.widget_add_third_description);
        } else if (i == 3) {
            string = Resource.getString(R$string.widget_add_forth_description);
        } else if (i != 4) {
            string = "";
            if (i == 5) {
                WidgetType widgetType = this.widgetType;
                int i2 = widgetType == null ? -1 : WhenMappings.$EnumSwitchMapping$0[widgetType.ordinal()];
                if (i2 == 1 || i2 == 2) {
                    string = Resource.getString(R$string.ai_assistant_widget_add_final_description);
                } else if (i2 == 3) {
                    string = Resource.getString(R$string.ai_fortune_widget_add_final_description);
                }
            }
        } else {
            string = Resource.getString(R$string.widget_add_fifth_description);
        }
        if (StringsKt__StringsJVMKt.isBlank(string)) {
            return null;
        }
        SpannableString spannableString = new SpannableString(string);
        Resource resource = Resource.INSTANCE;
        ForegroundColorSpan foregroundColorSpan = new ForegroundColorSpan(resource.getColor(R$color.color_FF2842));
        if (this.currentStep == 0) {
            spannableString.setSpan(foregroundColorSpan, 8, 10, 33);
            spannableString.setSpan(new ForegroundColorSpan(resource.getColor(R$color.color_FF2842)), 11, 15, 33);
        } else {
            String str = string;
            spannableString.setSpan(foregroundColorSpan, StringsKt__StringsKt.indexOf$default((CharSequence) str, (char) 12300, 0, false, 6, (Object) null), StringsKt__StringsKt.indexOf$default((CharSequence) str, (char) 12301, 0, false, 6, (Object) null) + 1, 33);
        }
        return spannableString;
    }

    private final void registerListener() {
        FrameLayout frameLayout = this.flLeftArrow;
        Banner<Integer> banner = null;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("flLeftArrow");
            frameLayout = null;
        }
        ViewExtensionsKt.setOnThrottleClickListener(frameLayout, new Function0<Unit>() { // from class: com.tmall.campus.ui.appwidget.WidgetManualGuideDialog.registerListener.1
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
                if (WidgetManualGuideDialog.this.currentStep <= 0) {
                    return;
                }
                Banner banner2 = WidgetManualGuideDialog.this.banner;
                if (banner2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("banner");
                    banner2 = null;
                }
                r1.currentStep--;
                banner2.setCurrentItem(WidgetManualGuideDialog.this.currentStep);
            }
        });
        FrameLayout frameLayout2 = this.flRightArrow;
        if (frameLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("flRightArrow");
            frameLayout2 = null;
        }
        ViewExtensionsKt.setOnThrottleClickListener(frameLayout2, new Function0<Unit>() { // from class: com.tmall.campus.ui.appwidget.WidgetManualGuideDialog.registerListener.2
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
                if (WidgetManualGuideDialog.this.currentStep >= 5) {
                    return;
                }
                Banner banner2 = WidgetManualGuideDialog.this.banner;
                if (banner2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("banner");
                    banner2 = null;
                }
                WidgetManualGuideDialog widgetManualGuideDialog = WidgetManualGuideDialog.this;
                widgetManualGuideDialog.currentStep++;
                banner2.setCurrentItem(widgetManualGuideDialog.currentStep);
            }
        });
        TextView textView = this.tvBtn;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvBtn");
            textView = null;
        }
        ViewExtensionsKt.setOnThrottleClickListener(textView, new Function0<Unit>() { // from class: com.tmall.campus.ui.appwidget.WidgetManualGuideDialog.registerListener.3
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
                Context context = WidgetManualGuideDialog.this.getContext();
                if (context != null) {
                    WidgetManualGuideDialog widgetManualGuideDialog = WidgetManualGuideDialog.this;
                    widgetManualGuideDialog.dismiss();
                    widgetManualGuideDialog.backToHome(context);
                }
            }
        });
        ImageView imageView = this.ivClose;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivClose");
            imageView = null;
        }
        ViewExtensionsKt.setOnThrottleClickListener(imageView, new Function0<Unit>() { // from class: com.tmall.campus.ui.appwidget.WidgetManualGuideDialog.registerListener.4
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
                WidgetManualGuideDialog.this.dismiss();
            }
        });
        Banner<Integer> banner2 = this.banner;
        if (banner2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("banner");
        } else {
            banner = banner2;
        }
        banner.setOnBackgroundChangeListener(new OnBackgroundChangeCallback<Integer>() { // from class: com.tmall.campus.ui.appwidget.WidgetManualGuideDialog.registerListener.5
            @Override // com.tmall.campus.p1499ui.widget.banner.OnBackgroundChangeCallback
            public void onPageScrolled(int realPosition, float positionOffset, int positionOffsetPixels) {
            }

            @Override // com.tmall.campus.p1499ui.widget.banner.OnBackgroundChangeCallback
            public void onPageScrolledFinish() {
            }

            @Override // com.tmall.campus.p1499ui.widget.banner.OnBackgroundChangeCallback
            public void onPageSelected(int realPosition, @NotNull List<? extends Integer> pageResList) {
                Intrinsics.checkNotNullParameter(pageResList, "pageResList");
                WidgetManualGuideDialog.this.currentStep = realPosition;
                BaseIndicator baseIndicator = WidgetManualGuideDialog.this.indicator;
                if (baseIndicator != null) {
                    baseIndicator.onPageSelected(realPosition);
                }
                WidgetManualGuideDialog.this.updateContent();
            }
        });
    }

    public final void backToHome(Context context) {
        Intent intent = new Intent("android.intent.action.MAIN");
        intent.addCategory("android.intent.category.HOME");
        intent.setFlags(268435456);
        context.startActivity(intent);
    }

    @Override // com.tmall.campus.p1499ui.base.BaseBottomDialog
    public int getDialogLayoutId() {
        return R$layout.dialog_app_widget_guide;
    }
}
