package com.tmall.campus.course.home;

import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.ColorDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import com.bumptech.glide.Glide;
import com.didi.drouter.api.DRouter;
import com.didi.drouter.router.Request;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.configcenter.ConfigUtils;
import com.tmall.campus.course.R$dimen;
import com.tmall.campus.course.R$id;
import com.tmall.campus.course.R$layout;
import com.tmall.campus.course.R$string;
import com.tmall.campus.course.base.utils.CourseToast;
import com.tmall.campus.course.edit.CourseEditActivity;
import com.tmall.campus.course.semester.SemesterManageActivity;
import com.tmall.campus.p1499ui.ViewExtensionsKt;
import com.tmall.campus.p1499ui.util.Resource;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsJVMKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ImportOptionsPopupWindow.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0016\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010*\u001a\u00020\u0016H\u0002J\u0006\u0010+\u001a\u00020\u0016J\b\u0010,\u001a\u00020\u0016H\u0002J\b\u0010-\u001a\u00020\u0016H\u0002J\b\u0010.\u001a\u00020\u0016H\u0002J\u0014\u0010/\u001a\u00020\u00162\f\u00100\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015J\b\u00101\u001a\u00020\u0016H\u0002J\u000e\u00102\u001a\u00020\u00162\u0006\u00103\u001a\u00020\u000eJ\u000e\u00104\u001a\u00020\u00162\u0006\u00105\u001a\u00020\u0006R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u0007\u001a\u00020\b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\t\u0010\nR\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0011\u001a\u00020\u00128F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0013R\u0016\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\u001a\u001a\u00020\u000e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001d\u0010\f\u001a\u0004\b\u001b\u0010\u001cR\u000e\u0010\u001e\u001a\u00020\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u001f\u001a\u0004\u0018\u00010 X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010!\u001a\u00020\u00188BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b$\u0010\f\u001a\u0004\b\"\u0010#R\u000e\u0010%\u001a\u00020\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010'\u001a\u00020\u000e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b)\u0010\f\u001a\u0004\b(\u0010\u001c¨\u00066"}, m86443d2 = {"Lcom/tmall/campus/course/home/ImportOptionsPopupWindow;", "", AtomString.ATOM_EXT_context, "Landroid/content/Context;", "(Landroid/content/Context;)V", "aiImportPhotoConfig", "", "aiImportPhotoIv", "Landroidx/appcompat/widget/AppCompatImageView;", "getAiImportPhotoIv", "()Landroidx/appcompat/widget/AppCompatImageView;", "aiImportPhotoIv$delegate", "Lkotlin/Lazy;", "contentView", "Landroid/view/View;", "dp22", "", "isShowing", "", "()Z", "onPhotoImportListener", "Lkotlin/Function0;", "", "otherImportSemesterTv", "Landroid/widget/TextView;", "otherImportTitleTv", "otherImportView", "getOtherImportView", "()Landroid/view/View;", "otherImportView$delegate", "photoTv", "popupWindow", "Landroid/widget/PopupWindow;", "scanAddTv", "getScanAddTv", "()Landroid/widget/TextView;", "scanAddTv$delegate", "selfAddTv", "semesterSwitchTv", "systemImportView", "getSystemImportView", "systemImportView$delegate", "dismiss", "dismissPopup", "initOtherImportView", "initPopupWindow", "initSystemImportView", "setOnPhotoImportListener", "listener", "setupClickListeners", "showBelowAnchor", AtomString.ATOM_EXT_anchor, "updateSemester", "text", "biz_course_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
@SourceDebugExtension({"SMAP\nImportOptionsPopupWindow.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ImportOptionsPopupWindow.kt\ncom/tmall/campus/course/home/ImportOptionsPopupWindow\n+ 2 View.kt\nandroidx/core/view/ViewKt\n+ 3 ColorDrawable.kt\nandroidx/core/graphics/drawable/ColorDrawableKt\n+ 4 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,173:1\n254#2,2:174\n254#2,2:176\n27#3:178\n215#4,2:179\n*S KotlinDebug\n*F\n+ 1 ImportOptionsPopupWindow.kt\ncom/tmall/campus/course/home/ImportOptionsPopupWindow\n*L\n62#1:174,2\n67#1:176,2\n82#1:178\n114#1:179,2\n*E\n"})
public final class ImportOptionsPopupWindow {

    @NotNull
    public String aiImportPhotoConfig;

    /* JADX INFO: renamed from: aiImportPhotoIv$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy aiImportPhotoIv;

    @NotNull
    public View contentView;

    @NotNull
    public final Context context;
    public final int dp22;

    @Nullable
    public Function0<Unit> onPhotoImportListener;

    @NotNull
    public final TextView otherImportSemesterTv;

    @NotNull
    public final TextView otherImportTitleTv;

    /* JADX INFO: renamed from: otherImportView$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy otherImportView;

    @NotNull
    public final TextView photoTv;

    @Nullable
    public PopupWindow popupWindow;

    /* JADX INFO: renamed from: scanAddTv$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy scanAddTv;

    @NotNull
    public final TextView selfAddTv;

    @NotNull
    public final TextView semesterSwitchTv;

    /* JADX INFO: renamed from: systemImportView$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy systemImportView;

    public ImportOptionsPopupWindow(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        View viewInflate = LayoutInflater.from(context).inflate(R$layout.pop_switch_semester, (ViewGroup) null);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        this.contentView = viewInflate;
        View viewFindViewById = viewInflate.findViewById(R$id.semester_switch_tv);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.semesterSwitchTv = (TextView) viewFindViewById;
        View viewFindViewById2 = this.contentView.findViewById(R$id.photo_tv);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.photoTv = (TextView) viewFindViewById2;
        View viewFindViewById3 = this.contentView.findViewById(R$id.self_add_tv);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.selfAddTv = (TextView) viewFindViewById3;
        View viewFindViewById4 = this.contentView.findViewById(R$id.other_import_title_tv);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.otherImportTitleTv = (TextView) viewFindViewById4;
        View viewFindViewById5 = this.contentView.findViewById(R$id.other_import_tv);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        this.otherImportSemesterTv = (TextView) viewFindViewById5;
        this.systemImportView = LazyKt__LazyJVMKt.lazy(new Function0<View>() { // from class: com.tmall.campus.course.home.ImportOptionsPopupWindow$systemImportView$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final View invoke() {
                View viewFindViewById6 = this.this$0.contentView.findViewById(R$id.system_import_container);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
                return viewFindViewById6;
            }
        });
        this.otherImportView = LazyKt__LazyJVMKt.lazy(new Function0<View>() { // from class: com.tmall.campus.course.home.ImportOptionsPopupWindow$otherImportView$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final View invoke() {
                View viewFindViewById6 = this.this$0.contentView.findViewById(R$id.other_course_container);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
                return viewFindViewById6;
            }
        });
        this.scanAddTv = LazyKt__LazyJVMKt.lazy(new Function0<TextView>() { // from class: com.tmall.campus.course.home.ImportOptionsPopupWindow$scanAddTv$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final TextView invoke() {
                View viewFindViewById6 = this.this$0.contentView.findViewById(R$id.scan_add_tv);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
                return (TextView) viewFindViewById6;
            }
        });
        this.aiImportPhotoIv = LazyKt__LazyJVMKt.lazy(new Function0<AppCompatImageView>() { // from class: com.tmall.campus.course.home.ImportOptionsPopupWindow$aiImportPhotoIv$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final AppCompatImageView invoke() {
                View viewFindViewById6 = this.this$0.contentView.findViewById(R$id.iv_ai_import_photo);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
                return (AppCompatImageView) viewFindViewById6;
            }
        });
        this.aiImportPhotoConfig = ConfigUtils.readStringConfig("course_ai_import_photo_config", "");
        this.dp22 = (int) Resource.getDimens(R$dimen.dp_22);
        initPopupWindow();
        setupClickListeners();
        initSystemImportView();
        initOtherImportView();
    }

    public final View getSystemImportView() {
        return (View) this.systemImportView.getValue();
    }

    public final View getOtherImportView() {
        return (View) this.otherImportView.getValue();
    }

    public final TextView getScanAddTv() {
        return (TextView) this.scanAddTv.getValue();
    }

    public final AppCompatImageView getAiImportPhotoIv() {
        return (AppCompatImageView) this.aiImportPhotoIv.getValue();
    }

    public final void initSystemImportView() {
        getSystemImportView().setVisibility(ConfigUtils.readBoolConfig("course_system_import_show", true) ? 0 : 8);
    }

    public final void initOtherImportView() {
        getOtherImportView().setVisibility(ConfigUtils.readBoolConfig("course_other_import_show", false) ? 0 : 8);
        this.otherImportTitleTv.setText(ConfigUtils.readStringConfig("course_other_import_tips", ""));
    }

    public final void initPopupWindow() {
        PopupWindow popupWindow = new PopupWindow(this.context);
        popupWindow.setContentView(this.contentView);
        popupWindow.setWidth(-2);
        popupWindow.setHeight(-2);
        popupWindow.setFocusable(true);
        popupWindow.setOutsideTouchable(true);
        popupWindow.setBackgroundDrawable(new ColorDrawable(0));
        this.popupWindow = popupWindow;
        if (!StringsKt__StringsJVMKt.isBlank(this.aiImportPhotoConfig)) {
            ViewExtensionsKt.visible(getAiImportPhotoIv());
            Glide.with(getAiImportPhotoIv()).load(this.aiImportPhotoConfig).override(Integer.MIN_VALUE, this.dp22).into(getAiImportPhotoIv());
        } else {
            ViewExtensionsKt.gone(getAiImportPhotoIv());
        }
    }

    public final void setupClickListeners() {
        for (Map.Entry entry : MapsKt__MapsKt.mapOf(TuplesKt.m86450to(Integer.valueOf(R$id.semester_switch_container), new Function0<Unit>() { // from class: com.tmall.campus.course.home.ImportOptionsPopupWindow$setupClickListeners$clickActions$1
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
                this.this$0.context.startActivity(new Intent(this.this$0.context, (Class<?>) SemesterManageActivity.class));
                this.this$0.dismiss();
            }
        }), TuplesKt.m86450to(Integer.valueOf(R$id.photo_container), new Function0<Unit>() { // from class: com.tmall.campus.course.home.ImportOptionsPopupWindow$setupClickListeners$clickActions$2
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
                Function0 function0 = this.this$0.onPhotoImportListener;
                if (function0 != null) {
                    function0.invoke();
                }
                this.this$0.dismiss();
            }
        }), TuplesKt.m86450to(Integer.valueOf(R$id.self_add_container), new Function0<Unit>() { // from class: com.tmall.campus.course.home.ImportOptionsPopupWindow$setupClickListeners$clickActions$3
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
                this.this$0.context.startActivity(new Intent(this.this$0.context, (Class<?>) CourseEditActivity.class));
                this.this$0.dismiss();
            }
        }), TuplesKt.m86450to(Integer.valueOf(R$id.system_import_container), new Function0<Unit>() { // from class: com.tmall.campus.course.home.ImportOptionsPopupWindow$setupClickListeners$clickActions$4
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
                String string = this.this$0.context.getString(R$string.course_system_import_tooltips);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                CourseToast.showToast(string);
            }
        }), TuplesKt.m86450to(Integer.valueOf(R$id.other_course_container), new Function0<Unit>() { // from class: com.tmall.campus.course.home.ImportOptionsPopupWindow$setupClickListeners$clickActions$5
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
                OtherImportGuideActivity.INSTANCE.start(this.this$0.context);
                this.this$0.dismiss();
            }
        }), TuplesKt.m86450to(Integer.valueOf(R$id.scan_container), new Function0<Unit>() { // from class: com.tmall.campus.course.home.ImportOptionsPopupWindow$setupClickListeners$clickActions$6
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
                ((Request) DRouter.build("/tools/scan").putExtra("from", "course")).start();
                this.this$0.dismiss();
            }
        })).entrySet()) {
            int iIntValue = ((Number) entry.getKey()).intValue();
            final Function0 function0 = (Function0) entry.getValue();
            LinearLayout linearLayout = (LinearLayout) this.contentView.findViewById(iIntValue);
            if (linearLayout != null) {
                linearLayout.setOnClickListener(new View.OnClickListener() { // from class: com.tmall.campus.course.home.ImportOptionsPopupWindow$$ExternalSyntheticLambda0
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        ImportOptionsPopupWindow.setupClickListeners$lambda$2$lambda$1(function0, view);
                    }
                });
            }
        }
    }

    public static final void setupClickListeners$lambda$2$lambda$1(Function0 action, View view) {
        Intrinsics.checkNotNullParameter(action, "$action");
        action.invoke();
    }

    public final void updateSemester(@NotNull String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.semesterSwitchTv.setText(text);
        this.photoTv.setText(text);
        this.selfAddTv.setText(text);
        this.otherImportSemesterTv.setText(text);
        getScanAddTv().setText(text);
    }

    public final void setOnPhotoImportListener(@NotNull Function0<Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.onPhotoImportListener = listener;
    }

    public final void showBelowAnchor(@NotNull View anchor) {
        Intrinsics.checkNotNullParameter(anchor, "anchor");
        PopupWindow popupWindow = this.popupWindow;
        if (popupWindow == null || popupWindow.isShowing()) {
            return;
        }
        popupWindow.showAsDropDown(anchor);
    }

    public final boolean isShowing() {
        PopupWindow popupWindow = this.popupWindow;
        if (popupWindow != null) {
            return popupWindow.isShowing();
        }
        return false;
    }

    public final void dismissPopup() {
        PopupWindow popupWindow = this.popupWindow;
        if (popupWindow == null || !popupWindow.isShowing()) {
            return;
        }
        popupWindow.dismiss();
    }

    public final void dismiss() {
        dismissPopup();
    }
}
