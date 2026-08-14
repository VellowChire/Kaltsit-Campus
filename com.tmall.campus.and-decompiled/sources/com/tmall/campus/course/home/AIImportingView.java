package com.tmall.campus.course.home;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.bumptech.glide.request.RequestListener;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.taobao.android.abilitykit.utils.AKConst;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.course.R$drawable;
import com.tmall.campus.course.R$id;
import com.tmall.campus.course.R$layout;
import com.tmall.campus.course.R$string;
import com.tmall.campus.course.home.AITaskStatusResult;
import com.tmall.campus.imageloader.ImageViewExtensionsKt;
import com.tmall.campus.p1499ui.ViewExtensionsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: AIImportingView.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0014\u0018\u0000 82\u00020\u0001:\u000289B%\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u001a\u0010\u001f\u001a\u00020\u00102\b\u0010 \u001a\u0004\u0018\u00010!2\u0006\u0010\"\u001a\u00020#H\u0002J\u001a\u0010$\u001a\n\u0012\u0004\u0012\u00020&\u0018\u00010%2\b\u0010'\u001a\u0004\u0018\u00010&H\u0002J\u0006\u0010(\u001a\u00020\fJ\b\u0010)\u001a\u00020\fH\u0002J\u0006\u0010*\u001a\u00020#J\u0012\u0010+\u001a\u00020\f2\b\u0010'\u001a\u0004\u0018\u00010&H\u0002J\u001a\u0010,\u001a\u00020\f2\u0012\u0010-\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\nJ\u001a\u0010.\u001a\u00020\f2\u0012\u0010-\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\nJ\b\u0010/\u001a\u00020\fH\u0002J\b\u00100\u001a\u00020\fH\u0002J\u0012\u00101\u001a\u00020\f2\b\u0010'\u001a\u0004\u0018\u00010&H\u0002J\b\u00102\u001a\u00020\fH\u0002J\u0012\u00103\u001a\u00020\f2\b\u0010'\u001a\u0004\u0018\u00010&H\u0002J\u0012\u00104\u001a\u00020\f2\b\u0010'\u001a\u0004\u0018\u00010&H\u0002J\u0018\u00105\u001a\u00020\f2\b\u0010 \u001a\u0004\u0018\u00010!2\u0006\u0010\"\u001a\u00020#J\u001a\u00106\u001a\u00020\f2\u0006\u00107\u001a\u00020\u00102\b\u0010'\u001a\u0004\u0018\u00010&H\u0003R\u001c\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000bX\u0082.¢\u0006\u0002\n\u0000R\u001a\u0010\u000f\u001a\u00020\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0016X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u001bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u001bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u001bX\u0082.¢\u0006\u0002\n\u0000¨\u0006:"}, m86443d2 = {"Lcom/tmall/campus/course/home/AIImportingView;", "Landroid/widget/FrameLayout;", AtomString.ATOM_EXT_context, "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "actionButtonClickListener", "Lkotlin/Function1;", "Landroid/view/View;", "", "closeButtonClickListener", "contentView", "currentState", "Lcom/tmall/campus/course/home/AIImportingView$ImportState;", "getCurrentState", "()Lcom/tmall/campus/course/home/AIImportingView$ImportState;", "setCurrentState", "(Lcom/tmall/campus/course/home/AIImportingView$ImportState;)V", "ivGuide", "Landroid/widget/ImageView;", "ivProcessing", "llContent", "Landroid/widget/LinearLayout;", "tvClose", "Landroid/widget/TextView;", "tvContent", "tvImportAction", "tvTitle", "determineState", "result", "Lcom/tmall/campus/course/home/AITaskStatusResult;", "hasCourses", "", "getMessageArr", "", "", "message", AKConst.API_HIDE, "initView", "isShowing", "processMessage", "setActionButtonClickListener", "listener", "setCloseButtonClickListener", "setupClickListener", "show", "showFailedUI", "showImportGuideUI", "showProcessingUI", "showSuccessUI", "updateState", "updateUI", "state", "Companion", "ImportState", "biz_course_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
@SourceDebugExtension({"SMAP\nAIImportingView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AIImportingView.kt\ncom/tmall/campus/course/home/AIImportingView\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,316:1\n252#2:317\n*S KotlinDebug\n*F\n+ 1 AIImportingView.kt\ncom/tmall/campus/course/home/AIImportingView\n*L\n314#1:317\n*E\n"})
public final class AIImportingView extends FrameLayout {

    @Nullable
    public Function1<? super View, Unit> actionButtonClickListener;

    @Nullable
    public Function1<? super View, Unit> closeButtonClickListener;
    public View contentView;

    @NotNull
    public ImportState currentState;
    public ImageView ivGuide;
    public ImageView ivProcessing;
    public LinearLayout llContent;
    public TextView tvClose;
    public TextView tvContent;
    public TextView tvImportAction;
    public TextView tvTitle;

    /* JADX INFO: compiled from: AIImportingView.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ImportState.values().length];
            try {
                iArr[ImportState.NO_COURSE_GUIDE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ImportState.AI_PROCESSING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ImportState.AI_FAILED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[ImportState.AI_SUCCESS.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public AIImportingView(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public AIImportingView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ AIImportingView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public AIImportingView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.currentState = ImportState.NO_COURSE_GUIDE;
        initView();
        setupClickListener();
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: AIImportingView.kt */
    @Metadata(m86442d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m86443d2 = {"Lcom/tmall/campus/course/home/AIImportingView$ImportState;", "", "(Ljava/lang/String;I)V", "NO_COURSE_GUIDE", "AI_PROCESSING", "AI_FAILED", "AI_SUCCESS", "biz_course_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final class ImportState {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ ImportState[] $VALUES;
        public static final ImportState NO_COURSE_GUIDE = new ImportState("NO_COURSE_GUIDE", 0);
        public static final ImportState AI_PROCESSING = new ImportState("AI_PROCESSING", 1);
        public static final ImportState AI_FAILED = new ImportState("AI_FAILED", 2);
        public static final ImportState AI_SUCCESS = new ImportState("AI_SUCCESS", 3);

        private static final /* synthetic */ ImportState[] $values() {
            return new ImportState[]{NO_COURSE_GUIDE, AI_PROCESSING, AI_FAILED, AI_SUCCESS};
        }

        @NotNull
        public static EnumEntries<ImportState> getEntries() {
            return $ENTRIES;
        }

        public static ImportState valueOf(String str) {
            return (ImportState) Enum.valueOf(ImportState.class, str);
        }

        public static ImportState[] values() {
            return (ImportState[]) $VALUES.clone();
        }

        private ImportState(String str, int i) {
        }

        static {
            ImportState[] importStateArr$values = $values();
            $VALUES = importStateArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(importStateArr$values);
        }
    }

    @NotNull
    public final ImportState getCurrentState() {
        return this.currentState;
    }

    public final void setCurrentState(@NotNull ImportState importState) {
        Intrinsics.checkNotNullParameter(importState, "<set-?>");
        this.currentState = importState;
    }

    public final void initView() {
        View view = null;
        View viewInflate = LayoutInflater.from(getContext()).inflate(R$layout.view_ai_import, (ViewGroup) null);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        this.contentView = viewInflate;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
        layoutParams.gravity = 17;
        View view2 = this.contentView;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentView");
            view2 = null;
        }
        addView(view2, layoutParams);
        View view3 = this.contentView;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentView");
            view3 = null;
        }
        View viewFindViewById = view3.findViewById(R$id.ll_content);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.llContent = (LinearLayout) viewFindViewById;
        View view4 = this.contentView;
        if (view4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentView");
            view4 = null;
        }
        View viewFindViewById2 = view4.findViewById(R$id.iv_guide);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.ivGuide = (ImageView) viewFindViewById2;
        View view5 = this.contentView;
        if (view5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentView");
            view5 = null;
        }
        View viewFindViewById3 = view5.findViewById(R$id.iv_processing);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.ivProcessing = (ImageView) viewFindViewById3;
        View view6 = this.contentView;
        if (view6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentView");
            view6 = null;
        }
        View viewFindViewById4 = view6.findViewById(R$id.tv_close);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.tvClose = (TextView) viewFindViewById4;
        View view7 = this.contentView;
        if (view7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentView");
            view7 = null;
        }
        View viewFindViewById5 = view7.findViewById(R$id.tv_title);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        this.tvTitle = (TextView) viewFindViewById5;
        View view8 = this.contentView;
        if (view8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentView");
            view8 = null;
        }
        View viewFindViewById6 = view8.findViewById(R$id.tv_content);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
        this.tvContent = (TextView) viewFindViewById6;
        View view9 = this.contentView;
        if (view9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentView");
        } else {
            view = view9;
        }
        View viewFindViewById7 = view.findViewById(R$id.tv_import_action);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "findViewById(...)");
        this.tvImportAction = (TextView) viewFindViewById7;
        setVisibility(8);
    }

    public final void setupClickListener() {
        TextView textView = this.tvImportAction;
        TextView textView2 = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvImportAction");
            textView = null;
        }
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.tmall.campus.course.home.AIImportingView$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AIImportingView.setupClickListener$lambda$0(this.f$0, view);
            }
        });
        TextView textView3 = this.tvClose;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvClose");
        } else {
            textView2 = textView3;
        }
        textView2.setOnClickListener(new View.OnClickListener() { // from class: com.tmall.campus.course.home.AIImportingView$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AIImportingView.setupClickListener$lambda$1(this.f$0, view);
            }
        });
        setOnClickListener(new View.OnClickListener() { // from class: com.tmall.campus.course.home.AIImportingView$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AIImportingView.setupClickListener$lambda$2(this.f$0, view);
            }
        });
    }

    public static final void setupClickListener$lambda$0(AIImportingView this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Function1<? super View, Unit> function1 = this$0.actionButtonClickListener;
        if (function1 != null) {
            function1.invoke(this$0);
        }
    }

    public static final void setupClickListener$lambda$1(AIImportingView this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Function1<? super View, Unit> function1 = this$0.closeButtonClickListener;
        if (function1 != null) {
            function1.invoke(this$0);
        }
        this$0.hide();
    }

    public static final void setupClickListener$lambda$2(AIImportingView this$0, View view) {
        Function1<? super View, Unit> function1;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (this$0.currentState != ImportState.NO_COURSE_GUIDE || (function1 = this$0.actionButtonClickListener) == null) {
            return;
        }
        function1.invoke(this$0);
    }

    public final void setActionButtonClickListener(@NotNull Function1<? super View, Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.actionButtonClickListener = listener;
    }

    public final void setCloseButtonClickListener(@NotNull Function1<? super View, Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.closeButtonClickListener = listener;
    }

    public final void updateState(@Nullable AITaskStatusResult result, boolean hasCourses) {
        ImportState importState;
        if (hasCourses && result == null && ((importState = this.currentState) == ImportState.AI_FAILED || importState == ImportState.AI_SUCCESS)) {
            return;
        }
        ImportState importStateDetermineState = determineState(result, hasCourses);
        this.currentState = importStateDetermineState;
        if (hasCourses && importStateDetermineState == ImportState.NO_COURSE_GUIDE) {
            hide();
        } else {
            updateUI(importStateDetermineState, result != null ? result.getPopMsg() : null);
        }
    }

    public final ImportState determineState(AITaskStatusResult result, boolean hasCourses) {
        if (result != null && result.isPop()) {
            String taskStatus = result.getTaskStatus();
            return (Intrinsics.areEqual(taskStatus, AITaskStatusResult.AITaskStatus.INIT.getCode()) || Intrinsics.areEqual(taskStatus, AITaskStatusResult.AITaskStatus.PROCESSING.getCode())) ? ImportState.AI_PROCESSING : Intrinsics.areEqual(taskStatus, AITaskStatusResult.AITaskStatus.SUCCESS.getCode()) ? ImportState.AI_SUCCESS : Intrinsics.areEqual(taskStatus, AITaskStatusResult.AITaskStatus.FAILED.getCode()) ? ImportState.AI_FAILED : ImportState.NO_COURSE_GUIDE;
        }
        if (!hasCourses) {
            return ImportState.NO_COURSE_GUIDE;
        }
        hide();
        return ImportState.NO_COURSE_GUIDE;
    }

    @SuppressLint({"SetTextI18n"})
    public final void updateUI(ImportState state, String message) {
        int i = WhenMappings.$EnumSwitchMapping$0[state.ordinal()];
        if (i != 1) {
            if (i == 2) {
                showProcessingUI(message);
                return;
            } else if (i == 3) {
                showFailedUI(message);
                return;
            } else {
                if (i != 4) {
                    return;
                }
                showSuccessUI(message);
                return;
            }
        }
        showImportGuideUI();
        TextView textView = this.tvTitle;
        TextView textView2 = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvTitle");
            textView = null;
        }
        textView.setText(getContext().getString(R$string.no_course_schedule_added_yet));
        TextView textView3 = this.tvContent;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvContent");
        } else {
            textView2 = textView3;
        }
        textView2.setText(getContext().getString(R$string.try_course_photo_import));
    }

    public final List<String> getMessageArr(String message) {
        if (message != null) {
            return StringsKt__StringsKt.split$default((CharSequence) message, new String[]{"\n"}, false, 0, 6, (Object) null);
        }
        return null;
    }

    public final void showImportGuideUI() {
        show();
        ImageView imageView = this.ivGuide;
        TextView textView = null;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivGuide");
            imageView = null;
        }
        ViewExtensionsKt.visible(imageView);
        ImageView imageView2 = this.ivProcessing;
        if (imageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivProcessing");
            imageView2 = null;
        }
        ViewExtensionsKt.gone(imageView2);
        ImageView imageView3 = this.ivGuide;
        if (imageView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivGuide");
            imageView3 = null;
        }
        imageView3.setImageResource(R$drawable.icon_guide);
        LinearLayout linearLayout = this.llContent;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("llContent");
            linearLayout = null;
        }
        linearLayout.setVisibility(0);
        TextView textView2 = this.tvClose;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvClose");
            textView2 = null;
        }
        textView2.setVisibility(8);
        TextView textView3 = this.tvTitle;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvTitle");
            textView3 = null;
        }
        textView3.setVisibility(0);
        TextView textView4 = this.tvImportAction;
        if (textView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvImportAction");
        } else {
            textView = textView4;
        }
        textView.setVisibility(0);
    }

    public final void processMessage(String message) {
        List<String> messageArr = getMessageArr(message);
        List<String> list = messageArr;
        if (list == null || list.isEmpty()) {
            return;
        }
        TextView textView = this.tvTitle;
        TextView textView2 = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvTitle");
            textView = null;
        }
        textView.setText(messageArr.get(0));
        if (messageArr.size() > 1) {
            TextView textView3 = this.tvContent;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvContent");
                textView3 = null;
            }
            textView3.setVisibility(0);
            TextView textView4 = this.tvContent;
            if (textView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvContent");
            } else {
                textView2 = textView4;
            }
            textView2.setText(messageArr.get(1));
            return;
        }
        TextView textView5 = this.tvContent;
        if (textView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvContent");
        } else {
            textView2 = textView5;
        }
        textView2.setVisibility(8);
    }

    public final boolean isShowing() {
        return getVisibility() == 0;
    }

    public final void showProcessingUI(String message) {
        ImageView imageView;
        show();
        ImageView imageView2 = this.ivGuide;
        TextView textView = null;
        if (imageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivGuide");
            imageView2 = null;
        }
        ViewExtensionsKt.gone(imageView2);
        ImageView imageView3 = this.ivProcessing;
        if (imageView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivProcessing");
            imageView3 = null;
        }
        ViewExtensionsKt.visible(imageView3);
        ImageView imageView4 = this.ivProcessing;
        if (imageView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivProcessing");
            imageView = null;
        } else {
            imageView = imageView4;
        }
        ImageViewExtensionsKt.load(imageView, R$drawable.icon_processing, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 2) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 4) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 8) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 16) != 0 ? false : false, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 32) == 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 64) != 0 ? null : null, (RequestListener<Drawable>) ((MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 128) == 0 ? null : null));
        LinearLayout linearLayout = this.llContent;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("llContent");
            linearLayout = null;
        }
        linearLayout.setVisibility(0);
        TextView textView2 = this.tvClose;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvClose");
            textView2 = null;
        }
        textView2.setVisibility(8);
        TextView textView3 = this.tvTitle;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvTitle");
            textView3 = null;
        }
        textView3.setVisibility(0);
        TextView textView4 = this.tvImportAction;
        if (textView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvImportAction");
        } else {
            textView = textView4;
        }
        textView.setVisibility(8);
        processMessage(message);
    }

    public final void showFailedUI(String message) {
        show();
        ImageView imageView = this.ivGuide;
        TextView textView = null;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivGuide");
            imageView = null;
        }
        ViewExtensionsKt.visible(imageView);
        ImageView imageView2 = this.ivProcessing;
        if (imageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivProcessing");
            imageView2 = null;
        }
        ViewExtensionsKt.gone(imageView2);
        ImageView imageView3 = this.ivGuide;
        if (imageView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivGuide");
            imageView3 = null;
        }
        imageView3.setImageResource(R$drawable.icon_failed);
        LinearLayout linearLayout = this.llContent;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("llContent");
            linearLayout = null;
        }
        linearLayout.setVisibility(0);
        TextView textView2 = this.tvClose;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvClose");
            textView2 = null;
        }
        textView2.setVisibility(0);
        TextView textView3 = this.tvTitle;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvTitle");
            textView3 = null;
        }
        textView3.setVisibility(0);
        TextView textView4 = this.tvImportAction;
        if (textView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvImportAction");
        } else {
            textView = textView4;
        }
        textView.setVisibility(8);
        processMessage(message);
    }

    public final void showSuccessUI(String message) {
        show();
        ImageView imageView = this.ivGuide;
        TextView textView = null;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivGuide");
            imageView = null;
        }
        ViewExtensionsKt.visible(imageView);
        ImageView imageView2 = this.ivProcessing;
        if (imageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivProcessing");
            imageView2 = null;
        }
        ViewExtensionsKt.gone(imageView2);
        ImageView imageView3 = this.ivGuide;
        if (imageView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivGuide");
            imageView3 = null;
        }
        imageView3.setImageResource(R$drawable.icon_success);
        LinearLayout linearLayout = this.llContent;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("llContent");
            linearLayout = null;
        }
        linearLayout.setVisibility(0);
        TextView textView2 = this.tvClose;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvClose");
            textView2 = null;
        }
        textView2.setVisibility(0);
        TextView textView3 = this.tvTitle;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvTitle");
            textView3 = null;
        }
        textView3.setVisibility(0);
        TextView textView4 = this.tvImportAction;
        if (textView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvImportAction");
        } else {
            textView = textView4;
        }
        textView.setVisibility(8);
        processMessage(message);
    }

    public final void show() {
        setVisibility(0);
    }

    public final void hide() {
        setVisibility(8);
    }
}
