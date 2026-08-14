package com.tmall.campus.assistant.chat;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.alibaba.wireless.security.SecExceptionCode;
import com.bumptech.glide.request.RequestListener;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.assistant.R$drawable;
import com.tmall.campus.assistant.R$id;
import com.tmall.campus.assistant.R$layout;
import com.tmall.campus.assistant.base.view.CategoryTopicCardView;
import com.tmall.campus.assistant.chat.bean.ChatMessage;
import com.tmall.campus.assistant.settings.AITopicResponse;
import com.tmall.campus.assistant.settings.AITopicsProvider;
import com.tmall.campus.assistant.settings.TopicInfo;
import com.tmall.campus.imageloader.ImageViewExtensionsKt;
import com.tmall.campus.p1499ui.widget.FixedPAGView;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: AIChatGuideView.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B/\b\u0007\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\u000e\u0010$\u001a\u00020\u00172\u0006\u0010%\u001a\u00020&J\b\u0010'\u001a\u00020\u0017H\u0002J\b\u0010(\u001a\u00020\u0017H\u0014J\b\u0010)\u001a\u00020\u0017H\u0016R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u000e\u0010\r\u001a\u00020\u000eX\u0082.¢\u0006\u0002\n\u0000RL\u0010\u000f\u001a4\u0012\u0013\u0012\u00110\u0011¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0014\u0012\u0013\u0012\u00110\u0015¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0016\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u001b\u0010\u001c\u001a\u00020\u001d8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\u001e\u0010\u001fR\u000e\u0010\"\u001a\u00020#X\u0082.¢\u0006\u0002\n\u0000¨\u0006*"}, m86443d2 = {"Lcom/tmall/campus/assistant/chat/AIChatGuideView;", "Landroid/widget/FrameLayout;", "fromPage", "", AtomString.ATOM_EXT_context, "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "(Ljava/lang/String;Landroid/content/Context;Landroid/util/AttributeSet;I)V", "getFromPage", "()Ljava/lang/String;", "logoView", "Landroid/widget/ImageView;", "onSendMessage", "Lkotlin/Function2;", "Lcom/tmall/campus/assistant/chat/bean/ChatMessage;", "Lkotlin/ParameterName;", "name", "message", "Lcom/tmall/campus/assistant/settings/TopicInfo;", "question", "", "getOnSendMessage", "()Lkotlin/jvm/functions/Function2;", "setOnSendMessage", "(Lkotlin/jvm/functions/Function2;)V", "pagView", "Lcom/tmall/campus/ui/widget/FixedPAGView;", "getPagView", "()Lcom/tmall/campus/ui/widget/FixedPAGView;", "pagView$delegate", "Lkotlin/Lazy;", "questionView", "Lcom/tmall/campus/assistant/base/view/CategoryTopicCardView;", "bindTopicResponse", "response", "Lcom/tmall/campus/assistant/settings/AITopicResponse;", "initViews", "onAttachedToWindow", "onFinishTemporaryDetach", "biz_assistant_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class AIChatGuideView extends FrameLayout {

    @Nullable
    public final String fromPage;
    public ImageView logoView;

    @Nullable
    public Function2<? super ChatMessage, ? super TopicInfo, Unit> onSendMessage;

    /* JADX INFO: renamed from: pagView$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy pagView;
    public CategoryTopicCardView questionView;

    public /* synthetic */ AIChatGuideView(String str, Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, context, (i2 & 4) != 0 ? null : attributeSet, (i2 & 8) != 0 ? 0 : i);
    }

    @Nullable
    public final String getFromPage() {
        return this.fromPage;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public AIChatGuideView(@Nullable String str, @NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.fromPage = str;
        View.inflate(context, R$layout.view_chat_list_empty, this);
        initViews();
        this.pagView = LazyKt__LazyJVMKt.lazy(new Function0<FixedPAGView>() { // from class: com.tmall.campus.assistant.chat.AIChatGuideView$pagView$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final FixedPAGView invoke() {
                FixedPAGView fixedPAGView = (FixedPAGView) this.this$0.findViewById(R$id.pag_bg_view);
                fixedPAGView.setPath("assets://pag/ai_chat_main_bg.pag");
                fixedPAGView.setRepeatCount(-1);
                fixedPAGView.setScaleMode(1);
                return fixedPAGView;
            }
        });
    }

    private final FixedPAGView getPagView() {
        Object value = this.pagView.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (FixedPAGView) value;
    }

    @Nullable
    public final Function2<ChatMessage, TopicInfo, Unit> getOnSendMessage() {
        return this.onSendMessage;
    }

    public final void setOnSendMessage(@Nullable Function2<? super ChatMessage, ? super TopicInfo, Unit> function2) {
        this.onSendMessage = function2;
    }

    public final void initViews() {
        ImageView imageView;
        View viewFindViewById = findViewById(R$id.preset_question_view);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.questionView = (CategoryTopicCardView) viewFindViewById;
        AITopicResponse topicResponse = AITopicsProvider.INSTANCE.getTopicResponse();
        if (topicResponse != null) {
            CategoryTopicCardView categoryTopicCardView = this.questionView;
            if (categoryTopicCardView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("questionView");
                categoryTopicCardView = null;
            }
            categoryTopicCardView.bindTopicResponse(topicResponse);
        }
        CategoryTopicCardView categoryTopicCardView2 = this.questionView;
        if (categoryTopicCardView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("questionView");
            categoryTopicCardView2 = null;
        }
        categoryTopicCardView2.setOnTopicClickListener(new Function1<TopicInfo, Unit>() { // from class: com.tmall.campus.assistant.chat.AIChatGuideView.initViews.2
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
                ChatMessage chatMessage = new ChatMessage(ChatMessage.MessageType.TEXT, question.getTitle(), null, null, 0, 0, 0L, SecExceptionCode.SEC_ERROR_INIT_LOW_VERSION_DATA, null);
                Function2<ChatMessage, TopicInfo, Unit> onSendMessage = AIChatGuideView.this.getOnSendMessage();
                if (onSendMessage != null) {
                    onSendMessage.mo86887invoke(chatMessage, question);
                }
            }
        });
        View viewFindViewById2 = findViewById(R$id.iv_logo);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        ImageView imageView2 = (ImageView) viewFindViewById2;
        this.logoView = imageView2;
        if (imageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("logoView");
            imageView = null;
        } else {
            imageView = imageView2;
        }
        ImageViewExtensionsKt.load(imageView, R$drawable.ic_ai_logo, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 2) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 4) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 8) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 16) != 0 ? false : false, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 32) == 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 64) != 0 ? null : null, (RequestListener<Drawable>) ((MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 128) == 0 ? null : null));
    }

    public final void bindTopicResponse(@NotNull AITopicResponse response) {
        Intrinsics.checkNotNullParameter(response, "response");
        CategoryTopicCardView categoryTopicCardView = this.questionView;
        if (categoryTopicCardView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("questionView");
            categoryTopicCardView = null;
        }
        categoryTopicCardView.bindTopicResponse(response);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        getPagView().play();
    }

    @Override // android.view.View
    public void onFinishTemporaryDetach() {
        super.onFinishTemporaryDetach();
        getPagView().stop();
    }
}
