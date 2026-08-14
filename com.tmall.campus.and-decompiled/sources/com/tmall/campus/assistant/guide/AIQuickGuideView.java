package com.tmall.campus.assistant.guide;

import android.app.Activity;
import android.content.Context;
import android.graphics.Color;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.didi.drouter.api.DRouter;
import com.didi.drouter.router.Request;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.assistant.R$id;
import com.tmall.campus.assistant.R$layout;
import com.tmall.campus.assistant.base.view.ChatSendPanelView;
import com.tmall.campus.assistant.base.view.TopicView;
import com.tmall.campus.assistant.chat.bean.ChatMessage;
import com.tmall.campus.assistant.settings.AITopicsProvider;
import com.tmall.campus.assistant.settings.TopicInfo;
import com.tmall.campus.logger.Logger;
import com.tmall.campus.p1499ui.ViewExtensionsKt;
import com.tmall.campus.p1499ui.enums.BlockEnum;
import com.tmall.campus.p1499ui.util.BeanUtils;
import com.tmall.campus.p1499ui.util.UTDataUtil;
import com.tmall.campus.utils.SoftKeyBoardHelper;
import com.tmall.campus.utils.StatusBarUtil;
import com.tmall.campus.utils.ViewPositionUtils;
import com.tmall.campus.utils.extensions.CoroutineExtensionsKt;
import com.tmall.campus.utils.p1502kv.KVPreferences;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: AIQuickGuideView.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u0098\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 g2\u00020\u00012\u00020\u0002:\u0002ghB/\b\u0007\u0012\u0006\u0010,\u001a\u00020+\u0012\u0006\u0010a\u001a\u00020`\u0012\n\b\u0002\u0010c\u001a\u0004\u0018\u00010b\u0012\b\b\u0002\u0010d\u001a\u000200¢\u0006\u0004\be\u0010fJ\u000f\u0010\u0004\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0006\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0006\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0007\u0010\u0005J\u000f\u0010\b\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\b\u0010\u0005J\u000f\u0010\t\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\t\u0010\u0005J\u0017\u0010\f\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J!\u0010\u0019\u001a\u00020\u00142\b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u001b\u0010\u0005J\u000f\u0010\u001c\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u001c\u0010\u0005J\u001d\u0010\u001f\u001a\u00020\u00032\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00030\u001dH\u0002¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u0003H\u0002¢\u0006\u0004\b!\u0010\u0005J\u000f\u0010\"\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\"\u0010\u0005J\u000f\u0010#\u001a\u00020\u0003H\u0002¢\u0006\u0004\b#\u0010\u0005J\u000f\u0010$\u001a\u00020\u0003H\u0002¢\u0006\u0004\b$\u0010\u0005J\u000f\u0010%\u001a\u00020\u0003H\u0002¢\u0006\u0004\b%\u0010\u0005J\u000f\u0010&\u001a\u00020\u0003H\u0002¢\u0006\u0004\b&\u0010\u0005J\u0017\u0010)\u001a\u00020\u00142\u0006\u0010(\u001a\u00020'H\u0002¢\u0006\u0004\b)\u0010*J\u0015\u0010-\u001a\u00020\u00032\u0006\u0010,\u001a\u00020+¢\u0006\u0004\b-\u0010.J\u0019\u0010/\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b/\u0010\u0016J\u0017\u00102\u001a\u00020\u00032\u0006\u00101\u001a\u000200H\u0016¢\u0006\u0004\b2\u00103J\u0017\u00104\u001a\u00020\u00032\u0006\u00101\u001a\u000200H\u0016¢\u0006\u0004\b4\u00103R\"\u0010,\u001a\u00020+8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b,\u00105\u001a\u0004\b6\u00107\"\u0004\b8\u0010.R\u0016\u0010:\u001a\u0002098\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b:\u0010;R\u0016\u0010=\u001a\u00020<8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b=\u0010>R\u0016\u0010@\u001a\u00020?8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b@\u0010AR\u0016\u0010B\u001a\u00020\u00178\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bB\u0010CR\u0018\u0010E\u001a\u0004\u0018\u00010D8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010FR\u0016\u0010H\u001a\u00020G8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bH\u0010IR\u0016\u0010J\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bJ\u0010KR\u0018\u0010L\u001a\u0004\u0018\u0001008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u0010MR\u0016\u0010N\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bN\u0010KR\u0016\u0010O\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bO\u0010KR0\u0010Q\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010P8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bQ\u0010R\u001a\u0004\bS\u0010T\"\u0004\bU\u0010VR0\u0010W\u001a\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u0003\u0018\u00010P8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bW\u0010R\u001a\u0004\bX\u0010T\"\u0004\bY\u0010VR*\u0010Z\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bZ\u0010[\u001a\u0004\b\\\u0010]\"\u0004\b^\u0010 R\u0016\u0010_\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b_\u0010K¨\u0006i"}, m86443d2 = {"Lcom/tmall/campus/assistant/guide/AIQuickGuideView;", "Landroid/widget/FrameLayout;", "Lcom/tmall/campus/utils/SoftKeyBoardHelper$OnSoftKeyBoardChangeListener;", "", "setupAIMainView", "()V", "initView", "setupPresetQuestionView", "reloadQuestions", "setupChatSendPanelView", "Lcom/tmall/campus/assistant/settings/TopicInfo;", "question", "handleQuestionClick", "(Lcom/tmall/campus/assistant/settings/TopicInfo;)V", "Lcom/tmall/campus/assistant/chat/bean/ChatMessage;", "message", "handleSendMessage", "(Lcom/tmall/campus/assistant/chat/bean/ChatMessage;)V", "Landroid/view/MotionEvent;", "event", "", "isClickInTransparentArea", "(Landroid/view/MotionEvent;)Z", "Landroid/view/View;", "v", "isShouldHideInput", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", "onGuideModeExit", "startEnterAnimations", "Lkotlin/Function0;", "onAnimationEnd", "startExitAnimations", "(Lkotlin/jvm/functions/Function0;)V", "switchToMainMode", "tryShowGuide", "switchToGuideMode", "changeStatusBarColor", "restoreStatusBarColor", "checkStatusBarMode", "Landroid/app/Activity;", "activity", "isImmersiveStatusBar", "(Landroid/app/Activity;)Z", "", "fromPage", "updateFromPage", "(Ljava/lang/String;)V", "dispatchTouchEvent", "", "height", "keyBoardShow", "(I)V", "keyBoardHide", "Ljava/lang/String;", "getFromPage", "()Ljava/lang/String;", "setFromPage", "Lcom/tmall/campus/assistant/base/view/TopicView;", "presetQuestionView", "Lcom/tmall/campus/assistant/base/view/TopicView;", "Lcom/tmall/campus/assistant/base/view/ChatSendPanelView;", "chatSendPanelView", "Lcom/tmall/campus/assistant/base/view/ChatSendPanelView;", "Lcom/tmall/campus/assistant/guide/AIMainView;", "aiMainView", "Lcom/tmall/campus/assistant/guide/AIMainView;", "llMainGuide", "Landroid/view/View;", "Lcom/tmall/campus/utils/SoftKeyBoardHelper;", "keyboardHelper", "Lcom/tmall/campus/utils/SoftKeyBoardHelper;", "Lcom/tmall/campus/assistant/guide/AIQuickGuideView$DisplayMode;", "currentMode", "Lcom/tmall/campus/assistant/guide/AIQuickGuideView$DisplayMode;", "isLongPressing", "Z", "originalStatusBarColor", "Ljava/lang/Integer;", "canModifyStatusBar", "isAnimationPlaying", "Lkotlin/Function1;", "onQuestionClickListener", "Lkotlin/jvm/functions/Function1;", "getOnQuestionClickListener", "()Lkotlin/jvm/functions/Function1;", "setOnQuestionClickListener", "(Lkotlin/jvm/functions/Function1;)V", "onSendMessageListener", "getOnSendMessageListener", "setOnSendMessageListener", "onCloseClickListener", "Lkotlin/jvm/functions/Function0;", "getOnCloseClickListener", "()Lkotlin/jvm/functions/Function0;", "setOnCloseClickListener", "isClicked", "Landroid/content/Context;", AtomString.ATOM_EXT_context, "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Ljava/lang/String;Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Companion", "DisplayMode", "biz_assistant_release"}, m86444k = 1, m86445mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nAIQuickGuideView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AIQuickGuideView.kt\ncom/tmall/campus/assistant/guide/AIQuickGuideView\n+ 2 Color.kt\nandroidx/core/graphics/ColorKt\n*L\n1#1,454:1\n441#2:455\n441#2:456\n*S KotlinDebug\n*F\n+ 1 AIQuickGuideView.kt\ncom/tmall/campus/assistant/guide/AIQuickGuideView\n*L\n382#1:455\n419#1:456\n*E\n"})
public final class AIQuickGuideView extends FrameLayout implements SoftKeyBoardHelper.OnSoftKeyBoardChangeListener {
    public AIMainView aiMainView;
    public boolean canModifyStatusBar;
    public ChatSendPanelView chatSendPanelView;

    @NotNull
    public DisplayMode currentMode;

    @NotNull
    public String fromPage;
    public boolean isAnimationPlaying;
    public boolean isClicked;
    public boolean isLongPressing;

    @Nullable
    public SoftKeyBoardHelper keyboardHelper;
    public View llMainGuide;

    @Nullable
    public Function0<Unit> onCloseClickListener;

    @Nullable
    public Function1<? super TopicInfo, Unit> onQuestionClickListener;

    @Nullable
    public Function1<? super ChatMessage, Unit> onSendMessageListener;

    @Nullable
    public Integer originalStatusBarColor;
    public TopicView presetQuestionView;

    @Override // com.tmall.campus.utils.SoftKeyBoardHelper.OnSoftKeyBoardChangeListener
    public void keyBoardHide(int height) {
    }

    @Override // com.tmall.campus.utils.SoftKeyBoardHelper.OnSoftKeyBoardChangeListener
    public void keyBoardShow(int height) {
    }

    public /* synthetic */ AIQuickGuideView(String str, Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, context, (i2 & 4) != 0 ? null : attributeSet, (i2 & 8) != 0 ? 0 : i);
    }

    @NotNull
    public final String getFromPage() {
        return this.fromPage;
    }

    public final void setFromPage(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.fromPage = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public AIQuickGuideView(@NotNull String fromPage, @NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(fromPage, "fromPage");
        Intrinsics.checkNotNullParameter(context, "context");
        this.fromPage = fromPage;
        this.currentMode = DisplayMode.DEFAULT;
        this.canModifyStatusBar = true;
        initView();
        setupPresetQuestionView();
        setupChatSendPanelView();
        setupAIMainView();
        checkStatusBarMode();
        switchToMainMode();
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: AIQuickGuideView.kt */
    @Metadata(m86442d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, m86443d2 = {"Lcom/tmall/campus/assistant/guide/AIQuickGuideView$DisplayMode;", "", "(Ljava/lang/String;I)V", "DEFAULT", "FULL", "biz_assistant_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final class DisplayMode {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ DisplayMode[] $VALUES;
        public static final DisplayMode DEFAULT = new DisplayMode("DEFAULT", 0);
        public static final DisplayMode FULL = new DisplayMode("FULL", 1);

        private static final /* synthetic */ DisplayMode[] $values() {
            return new DisplayMode[]{DEFAULT, FULL};
        }

        @NotNull
        public static EnumEntries<DisplayMode> getEntries() {
            return $ENTRIES;
        }

        public static DisplayMode valueOf(String str) {
            return (DisplayMode) Enum.valueOf(DisplayMode.class, str);
        }

        public static DisplayMode[] values() {
            return (DisplayMode[]) $VALUES.clone();
        }

        private DisplayMode(String str, int i) {
        }

        static {
            DisplayMode[] displayModeArr$values = $values();
            $VALUES = displayModeArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(displayModeArr$values);
        }
    }

    @Nullable
    public final Function1<TopicInfo, Unit> getOnQuestionClickListener() {
        return this.onQuestionClickListener;
    }

    public final void setOnQuestionClickListener(@Nullable Function1<? super TopicInfo, Unit> function1) {
        this.onQuestionClickListener = function1;
    }

    @Nullable
    public final Function1<ChatMessage, Unit> getOnSendMessageListener() {
        return this.onSendMessageListener;
    }

    public final void setOnSendMessageListener(@Nullable Function1<? super ChatMessage, Unit> function1) {
        this.onSendMessageListener = function1;
    }

    @Nullable
    public final Function0<Unit> getOnCloseClickListener() {
        return this.onCloseClickListener;
    }

    public final void setOnCloseClickListener(@Nullable Function0<Unit> function0) {
        this.onCloseClickListener = function0;
    }

    public final void setupAIMainView() {
        AIMainView aIMainView = this.aiMainView;
        AIMainView aIMainView2 = null;
        if (aIMainView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("aiMainView");
            aIMainView = null;
        }
        aIMainView.setOnLongClickListener(new View.OnLongClickListener() { // from class: com.tmall.campus.assistant.guide.AIQuickGuideView$$ExternalSyntheticLambda1
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                return AIQuickGuideView.setupAIMainView$lambda$0(this.f$0, view);
            }
        });
        AIMainView aIMainView3 = this.aiMainView;
        if (aIMainView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("aiMainView");
        } else {
            aIMainView2 = aIMainView3;
        }
        aIMainView2.setOnClickListener(new View.OnClickListener() { // from class: com.tmall.campus.assistant.guide.AIQuickGuideView$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AIQuickGuideView.setupAIMainView$lambda$1(this.f$0, view);
            }
        });
    }

    public static final boolean setupAIMainView$lambda$0(AIQuickGuideView this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        CoroutineExtensionsKt.launch$default(context, Dispatchers.getMain(), (CoroutineStart) null, new AIQuickGuideView$setupAIMainView$1$1(this$0, null), 2, (Object) null);
        return true;
    }

    public static final void setupAIMainView$lambda$1(AIQuickGuideView this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (this$0.currentMode == DisplayMode.DEFAULT) {
            String recentSessionId = GuideShortcut.INSTANCE.getRecentSessionId();
            Logger.viewClick$default(Logger.INSTANCE, this$0.fromPage, BlockEnum.AI_MAIN_ENTRY.getBlock(), null, 4, null);
            ((Request) DRouter.build("/aiassistant/chat").putExtra("aiSessionId", recentSessionId)).start(this$0.getContext());
            if (!this$0.isClicked) {
                KVPreferences.INSTANCE.put("ai_main_guide_clicked", Boolean.TRUE);
            }
            View view2 = this$0.llMainGuide;
            if (view2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("llMainGuide");
                view2 = null;
            }
            ViewExtensionsKt.gone(view2);
        }
    }

    private final void initView() {
        setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        setBackgroundColor(0);
        LayoutInflater.from(getContext()).inflate(R$layout.view_ai_quick_guide, (ViewGroup) this, true);
        View viewFindViewById = findViewById(R$id.preset_question_view);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.presetQuestionView = (TopicView) viewFindViewById;
        View viewFindViewById2 = findViewById(R$id.chat_send_panel_view);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.chatSendPanelView = (ChatSendPanelView) viewFindViewById2;
        View viewFindViewById3 = findViewById(R$id.ai_main_view);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.aiMainView = (AIMainView) viewFindViewById3;
        View viewFindViewById4 = findViewById(R$id.ll_main_guide);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.llMainGuide = viewFindViewById4;
    }

    public final void updateFromPage(@NotNull String fromPage) {
        Intrinsics.checkNotNullParameter(fromPage, "fromPage");
        this.fromPage = fromPage;
        reloadQuestions();
    }

    public final void setupPresetQuestionView() {
        TopicView topicView = this.presetQuestionView;
        TopicView topicView2 = null;
        if (topicView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("presetQuestionView");
            topicView = null;
        }
        topicView.setTitle("我是你的AI小助手，你遇到什么问题了？");
        TopicView topicView3 = this.presetQuestionView;
        if (topicView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("presetQuestionView");
            topicView3 = null;
        }
        topicView3.getGroupView().setOnQuestionClickListener(new Function1<TopicInfo, Unit>() { // from class: com.tmall.campus.assistant.guide.AIQuickGuideView.setupPresetQuestionView.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(TopicInfo topicInfo) {
                invoke2(topicInfo);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull TopicInfo question) {
                Intrinsics.checkNotNullParameter(question, "question");
                AIQuickGuideView.this.handleQuestionClick(question);
            }
        });
        TopicView topicView4 = this.presetQuestionView;
        if (topicView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("presetQuestionView");
            topicView4 = null;
        }
        topicView4.setOnCloseClickListener(new Function0<Unit>() { // from class: com.tmall.campus.assistant.guide.AIQuickGuideView.setupPresetQuestionView.2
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
                Logger.viewClick$default(Logger.INSTANCE, AIQuickGuideView.this.getFromPage(), BlockEnum.AI_CLOSE_BUTTON.getBlock(), null, 4, null);
                AIQuickGuideView.this.onGuideModeExit();
            }
        });
        TopicView topicView5 = this.presetQuestionView;
        if (topicView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("presetQuestionView");
        } else {
            topicView2 = topicView5;
        }
        topicView2.setOnFullScreenClickListener(new Function0<Unit>() { // from class: com.tmall.campus.assistant.guide.AIQuickGuideView.setupPresetQuestionView.3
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
                Logger.viewClick$default(Logger.INSTANCE, AIQuickGuideView.this.getFromPage(), BlockEnum.AI_FULL_SCREEN_BUTTON.getBlock(), null, 4, null);
                DRouter.build("/aiassistant/chat").start(AIQuickGuideView.this.getContext());
                AIQuickGuideView.this.switchToMainMode();
            }
        });
        reloadQuestions();
    }

    public final void reloadQuestions() {
        List<TopicInfo> listFilterNotNull;
        List<TopicInfo> topicsByPage = AITopicsProvider.INSTANCE.getTopicsByPage(this.fromPage);
        if (topicsByPage == null || (listFilterNotNull = CollectionsKt___CollectionsKt.filterNotNull(topicsByPage)) == null) {
            return;
        }
        TopicView topicView = this.presetQuestionView;
        TopicView topicView2 = null;
        if (topicView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("presetQuestionView");
            topicView = null;
        }
        topicView.getGroupView().updateTopics(listFilterNotNull);
        Logger logger = Logger.INSTANCE;
        TopicView topicView3 = this.presetQuestionView;
        if (topicView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("presetQuestionView");
        } else {
            topicView2 = topicView3;
        }
        logger.bindExposureTag(topicView2, BlockEnum.AI_RECOMMENDED_QUESTIONS.getBlock(), "0", BeanUtils.INSTANCE.beanListToMap(listFilterNotNull));
    }

    public final void setupChatSendPanelView() {
        ChatSendPanelView chatSendPanelView = this.chatSendPanelView;
        ChatSendPanelView chatSendPanelView2 = null;
        if (chatSendPanelView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("chatSendPanelView");
            chatSendPanelView = null;
        }
        chatSendPanelView.setOnSendListener(new Function1<ChatMessage, Unit>() { // from class: com.tmall.campus.assistant.guide.AIQuickGuideView.setupChatSendPanelView.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(ChatMessage chatMessage) {
                invoke2(chatMessage);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull ChatMessage message) {
                Intrinsics.checkNotNullParameter(message, "message");
                AIQuickGuideView.this.handleSendMessage(message);
            }
        });
        ChatSendPanelView chatSendPanelView3 = this.chatSendPanelView;
        if (chatSendPanelView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("chatSendPanelView");
        } else {
            chatSendPanelView2 = chatSendPanelView3;
        }
        chatSendPanelView2.setQuickMode();
    }

    public final void handleQuestionClick(TopicInfo question) {
        String title = question.getTitle();
        if (title != null) {
            handleSendMessage(ChatMessage.INSTANCE.createTextMessage(title));
            Logger.INSTANCE.viewClick(this.fromPage, BlockEnum.AI_RECOMMENDED_QUESTIONS.getBlock(), UTDataUtil.INSTANCE.getArgsData(null, question));
            Function1<? super TopicInfo, Unit> function1 = this.onQuestionClickListener;
            if (function1 != null) {
                function1.invoke(question);
            }
        }
    }

    public final void handleSendMessage(ChatMessage message) {
        Function1<? super ChatMessage, Unit> function1 = this.onSendMessageListener;
        if (function1 != null) {
            function1.invoke(message);
        }
        ((Request) DRouter.build("/aiassistant/chat").putExtra("initialMessage", message)).start(getContext());
        onGuideModeExit();
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0061  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean dispatchTouchEvent(@Nullable MotionEvent event) {
        if (event == null) {
            return super.dispatchTouchEvent(event);
        }
        int action = event.getAction();
        ChatSendPanelView chatSendPanelView = null;
        if (action == 0) {
            View viewFindFocus = findFocus();
            DisplayMode displayMode = this.currentMode;
            DisplayMode displayMode2 = DisplayMode.FULL;
            if (displayMode == displayMode2 && isClickInTransparentArea(event)) {
                onGuideModeExit();
                return true;
            }
            if (this.currentMode == displayMode2 && isShouldHideInput(viewFindFocus, event)) {
                ChatSendPanelView chatSendPanelView2 = this.chatSendPanelView;
                if (chatSendPanelView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("chatSendPanelView");
                    chatSendPanelView2 = null;
                }
                chatSendPanelView2.hideAttachmentSelectorIfVisible();
                SoftKeyBoardHelper softKeyBoardHelper = this.keyboardHelper;
                if (softKeyBoardHelper != null) {
                    ChatSendPanelView chatSendPanelView3 = this.chatSendPanelView;
                    if (chatSendPanelView3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("chatSendPanelView");
                    } else {
                        chatSendPanelView = chatSendPanelView3;
                    }
                    softKeyBoardHelper.hideKeyboard(chatSendPanelView.getWindowToken());
                }
            }
        } else if (action == 1) {
            if (this.isLongPressing && this.currentMode == DisplayMode.FULL) {
                ChatSendPanelView chatSendPanelView4 = this.chatSendPanelView;
                if (chatSendPanelView4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("chatSendPanelView");
                } else {
                    chatSendPanelView = chatSendPanelView4;
                }
                chatSendPanelView.stopExternalVoiceRecording();
                this.isLongPressing = false;
                return true;
            }
        } else if (action != 2) {
            if (action == 3) {
            }
        } else if (this.isLongPressing && this.currentMode == DisplayMode.FULL) {
            MotionEvent motionEventObtain = MotionEvent.obtain(event);
            motionEventObtain.setAction(2);
            int[] iArr = new int[2];
            ChatSendPanelView chatSendPanelView5 = this.chatSendPanelView;
            if (chatSendPanelView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("chatSendPanelView");
                chatSendPanelView5 = null;
            }
            chatSendPanelView5.getLocationOnScreen(iArr);
            motionEventObtain.setLocation(event.getRawX() - iArr[0], event.getRawY() - iArr[1]);
            ChatSendPanelView chatSendPanelView6 = this.chatSendPanelView;
            if (chatSendPanelView6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("chatSendPanelView");
            } else {
                chatSendPanelView = chatSendPanelView6;
            }
            Intrinsics.checkNotNull(motionEventObtain);
            boolean zDispatchTouchEventToRecordView = chatSendPanelView.dispatchTouchEventToRecordView(motionEventObtain);
            motionEventObtain.recycle();
            return zDispatchTouchEventToRecordView;
        }
        return super.dispatchTouchEvent(event);
    }

    public final boolean isClickInTransparentArea(MotionEvent event) {
        if (this.currentMode != DisplayMode.FULL) {
            return false;
        }
        ViewPositionUtils viewPositionUtils = ViewPositionUtils.INSTANCE;
        TopicView topicView = this.presetQuestionView;
        ChatSendPanelView chatSendPanelView = null;
        if (topicView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("presetQuestionView");
            topicView = null;
        }
        boolean zIsClickInView = viewPositionUtils.isClickInView(topicView, event);
        ChatSendPanelView chatSendPanelView2 = this.chatSendPanelView;
        if (chatSendPanelView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("chatSendPanelView");
        } else {
            chatSendPanelView = chatSendPanelView2;
        }
        return (zIsClickInView || viewPositionUtils.isClickInView(chatSendPanelView, event)) ? false : true;
    }

    private final boolean isShouldHideInput(View v, MotionEvent event) {
        ViewPositionUtils viewPositionUtils = ViewPositionUtils.INSTANCE;
        ChatSendPanelView chatSendPanelView = this.chatSendPanelView;
        if (chatSendPanelView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("chatSendPanelView");
            chatSendPanelView = null;
        }
        return !viewPositionUtils.isClickInView(chatSendPanelView, event);
    }

    public final void onGuideModeExit() {
        if (this.isAnimationPlaying) {
            return;
        }
        this.isAnimationPlaying = true;
        startExitAnimations(new Function0<Unit>() { // from class: com.tmall.campus.assistant.guide.AIQuickGuideView.onGuideModeExit.1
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
                Function0<Unit> onCloseClickListener = AIQuickGuideView.this.getOnCloseClickListener();
                if (onCloseClickListener != null) {
                    onCloseClickListener.invoke();
                }
                AIQuickGuideView.this.switchToMainMode();
                AIQuickGuideView.this.isAnimationPlaying = false;
            }
        });
    }

    public final void startEnterAnimations() {
        if (this.isAnimationPlaying) {
            return;
        }
        this.isAnimationPlaying = true;
        AIGuideAnimators aIGuideAnimators = AIGuideAnimators.INSTANCE;
        TopicView topicView = this.presetQuestionView;
        if (topicView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("presetQuestionView");
            topicView = null;
        }
        ChatSendPanelView chatSendPanelView = this.chatSendPanelView;
        if (chatSendPanelView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("chatSendPanelView");
            chatSendPanelView = null;
        }
        AIGuideAnimators.playEnterAnimations$default(aIGuideAnimators, topicView, chatSendPanelView, 0L, new Function0<Unit>() { // from class: com.tmall.campus.assistant.guide.AIQuickGuideView.startEnterAnimations.1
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
                TopicView topicView2 = AIQuickGuideView.this.presetQuestionView;
                ChatSendPanelView chatSendPanelView2 = null;
                if (topicView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("presetQuestionView");
                    topicView2 = null;
                }
                topicView2.clearAnimation();
                ChatSendPanelView chatSendPanelView3 = AIQuickGuideView.this.chatSendPanelView;
                if (chatSendPanelView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("chatSendPanelView");
                } else {
                    chatSendPanelView2 = chatSendPanelView3;
                }
                chatSendPanelView2.clearAnimation();
                AIQuickGuideView.this.isAnimationPlaying = false;
            }
        }, 4, null);
    }

    public final void startExitAnimations(final Function0<Unit> onAnimationEnd) {
        AIGuideAnimators aIGuideAnimators = AIGuideAnimators.INSTANCE;
        TopicView topicView = this.presetQuestionView;
        ChatSendPanelView chatSendPanelView = null;
        if (topicView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("presetQuestionView");
            topicView = null;
        }
        ChatSendPanelView chatSendPanelView2 = this.chatSendPanelView;
        if (chatSendPanelView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("chatSendPanelView");
        } else {
            chatSendPanelView = chatSendPanelView2;
        }
        AIGuideAnimators.playExitAnimations$default(aIGuideAnimators, topicView, chatSendPanelView, 0L, new Function0<Unit>() { // from class: com.tmall.campus.assistant.guide.AIQuickGuideView.startExitAnimations.1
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
                onAnimationEnd.invoke();
            }
        }, 4, null);
    }

    public final void switchToMainMode() {
        this.currentMode = DisplayMode.DEFAULT;
        setBackgroundColor(0);
        restoreStatusBarColor();
        TopicView topicView = this.presetQuestionView;
        AIMainView aIMainView = null;
        if (topicView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("presetQuestionView");
            topicView = null;
        }
        topicView.clearAnimation();
        ChatSendPanelView chatSendPanelView = this.chatSendPanelView;
        if (chatSendPanelView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("chatSendPanelView");
            chatSendPanelView = null;
        }
        chatSendPanelView.clearAnimation();
        TopicView topicView2 = this.presetQuestionView;
        if (topicView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("presetQuestionView");
            topicView2 = null;
        }
        ViewExtensionsKt.gone(topicView2);
        ChatSendPanelView chatSendPanelView2 = this.chatSendPanelView;
        if (chatSendPanelView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("chatSendPanelView");
            chatSendPanelView2 = null;
        }
        ViewExtensionsKt.gone(chatSendPanelView2);
        TopicView topicView3 = this.presetQuestionView;
        if (topicView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("presetQuestionView");
            topicView3 = null;
        }
        topicView3.setAlpha(1.0f);
        ChatSendPanelView chatSendPanelView3 = this.chatSendPanelView;
        if (chatSendPanelView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("chatSendPanelView");
            chatSendPanelView3 = null;
        }
        chatSendPanelView3.setAlpha(1.0f);
        ChatSendPanelView chatSendPanelView4 = this.chatSendPanelView;
        if (chatSendPanelView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("chatSendPanelView");
            chatSendPanelView4 = null;
        }
        chatSendPanelView4.hideKeyboard();
        AIMainView aIMainView2 = this.aiMainView;
        if (aIMainView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("aiMainView");
        } else {
            aIMainView = aIMainView2;
        }
        ViewExtensionsKt.visible(aIMainView);
        tryShowGuide();
    }

    public final void tryShowGuide() {
        if (this.isClicked) {
            return;
        }
        KVPreferences kVPreferences = KVPreferences.INSTANCE;
        Boolean bool = Boolean.FALSE;
        boolean zBooleanValue = ((Boolean) kVPreferences.get("ai_main_guide_long_clicked", bool)).booleanValue();
        boolean zBooleanValue2 = ((Boolean) kVPreferences.get("ai_main_guide_clicked", bool)).booleanValue();
        this.isClicked = zBooleanValue2;
        View view = null;
        if (zBooleanValue && !zBooleanValue2) {
            View view2 = this.llMainGuide;
            if (view2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("llMainGuide");
            } else {
                view = view2;
            }
            ViewExtensionsKt.visible(view);
            return;
        }
        View view3 = this.llMainGuide;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("llMainGuide");
        } else {
            view = view3;
        }
        ViewExtensionsKt.gone(view);
    }

    public final void switchToGuideMode() {
        TopicView topicView;
        this.currentMode = DisplayMode.FULL;
        setBackgroundColor(Color.parseColor("#b3000000"));
        changeStatusBarColor();
        AIMainView aIMainView = this.aiMainView;
        ChatSendPanelView chatSendPanelView = null;
        if (aIMainView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("aiMainView");
            aIMainView = null;
        }
        ViewExtensionsKt.gone(aIMainView);
        TopicView topicView2 = this.presetQuestionView;
        if (topicView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("presetQuestionView");
            topicView2 = null;
        }
        ViewExtensionsKt.visible(topicView2);
        ChatSendPanelView chatSendPanelView2 = this.chatSendPanelView;
        if (chatSendPanelView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("chatSendPanelView");
            chatSendPanelView2 = null;
        }
        ViewExtensionsKt.visible(chatSendPanelView2);
        TopicView topicView3 = this.presetQuestionView;
        if (topicView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("presetQuestionView");
            topicView3 = null;
        }
        topicView3.setAlpha(0.0f);
        ChatSendPanelView chatSendPanelView3 = this.chatSendPanelView;
        if (chatSendPanelView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("chatSendPanelView");
            chatSendPanelView3 = null;
        }
        chatSendPanelView3.setAlpha(0.0f);
        View view = this.llMainGuide;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("llMainGuide");
            view = null;
        }
        ViewExtensionsKt.gone(view);
        Logger logger = Logger.INSTANCE;
        TopicView topicView4 = this.presetQuestionView;
        if (topicView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("presetQuestionView");
            topicView = null;
        } else {
            topicView = topicView4;
        }
        Logger.bindExposureTag$default(logger, topicView, BlockEnum.AI_LAYER_OVERLAY.getBlock(), "0", null, 8, null);
        reloadQuestions();
        startEnterAnimations();
        ChatSendPanelView chatSendPanelView4 = this.chatSendPanelView;
        if (chatSendPanelView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("chatSendPanelView");
        } else {
            chatSendPanelView = chatSendPanelView4;
        }
        chatSendPanelView.post(new Runnable() { // from class: com.tmall.campus.assistant.guide.AIQuickGuideView$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                AIQuickGuideView.switchToGuideMode$lambda$3(this.f$0);
            }
        });
    }

    public static final void switchToGuideMode$lambda$3(AIQuickGuideView this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        ChatSendPanelView chatSendPanelView = this$0.chatSendPanelView;
        if (chatSendPanelView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("chatSendPanelView");
            chatSendPanelView = null;
        }
        chatSendPanelView.startVoiceRecord();
    }

    public final void changeStatusBarColor() {
        if (this.canModifyStatusBar) {
            Context context = getContext();
            Activity activity = context instanceof Activity ? (Activity) context : null;
            if (activity != null) {
                if (this.originalStatusBarColor == null) {
                    this.originalStatusBarColor = Integer.valueOf(activity.getWindow().getStatusBarColor());
                }
                StatusBarUtil.INSTANCE.setStatusBarColor(activity, Color.parseColor("#b3000000"));
            }
        }
    }

    public final void restoreStatusBarColor() {
        Integer num;
        if (this.canModifyStatusBar) {
            Context context = getContext();
            Activity activity = context instanceof Activity ? (Activity) context : null;
            if (activity == null || (num = this.originalStatusBarColor) == null) {
                return;
            }
            StatusBarUtil.INSTANCE.setStatusBarColor(activity, num.intValue());
        }
    }

    public final void checkStatusBarMode() {
        Context context = getContext();
        if ((context instanceof Activity ? (Activity) context : null) != null) {
            this.canModifyStatusBar = !isImmersiveStatusBar(r0);
        }
    }

    public final boolean isImmersiveStatusBar(Activity activity) {
        View decorView = activity.getWindow().getDecorView();
        Intrinsics.checkNotNullExpressionValue(decorView, "getDecorView(...)");
        return (decorView.getSystemUiVisibility() & 1024) != 0;
    }
}
