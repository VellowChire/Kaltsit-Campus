package com.tmall.campus.assistant.chat.adapter;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.load.resource.bitmap.BitmapTransformation;
import com.bumptech.glide.load.resource.bitmap.CenterCrop;
import com.bumptech.glide.load.resource.bitmap.CenterInside;
import com.bumptech.glide.request.RequestListener;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.fluid.afm.markdown.widget.PrinterMarkDownTextView;
import com.fluid.afm.styles.MarkdownStyles;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.assistant.R$id;
import com.tmall.campus.assistant.R$layout;
import com.tmall.campus.assistant.chat.AIChatLogger;
import com.tmall.campus.assistant.chat.adapter.AIChatMessageAdapter;
import com.tmall.campus.assistant.chat.bean.AICardViewComponent;
import com.tmall.campus.assistant.chat.bean.AIChatMessage;
import com.tmall.campus.assistant.chat.card.CardViewProvider;
import com.tmall.campus.assistant.chat.card.IAICardView;
import com.tmall.campus.assistant.session.bean.AICardDataComponent;
import com.tmall.campus.imageloader.ImageViewExtensionsKt;
import com.tmall.campus.logger.Logger;
import com.tmall.campus.p1499ui.R$dimen;
import com.tmall.campus.p1499ui.ViewExtensionsKt;
import com.tmall.campus.p1499ui.adapter.BaseQuickAdapter;
import com.tmall.campus.p1499ui.enums.BlockEnum;
import com.tmall.campus.p1499ui.util.Resource;
import com.tmall.campus.photoselector.PhotoPreviewUtil;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: AIChatMessageAdapter.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 02\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0004/012B\r\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0010\u0010\u001d\u001a\u00020\r2\u0006\u0010\u001e\u001a\u00020\u0002H\u0002J\u0010\u0010\u001f\u001a\u00020\r2\u0006\u0010\u001e\u001a\u00020\u0002H\u0002J\u001e\u0010 \u001a\u00020\r2\u0006\u0010!\u001a\u00020\r2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00020#H\u0014J\"\u0010$\u001a\u00020\u00152\u0006\u0010%\u001a\u00020\u00032\u0006\u0010!\u001a\u00020\r2\b\u0010&\u001a\u0004\u0018\u00010\u0002H\u0014J0\u0010$\u001a\u00020\u00152\u0006\u0010%\u001a\u00020\u00032\u0006\u0010!\u001a\u00020\r2\b\u0010&\u001a\u0004\u0018\u00010\u00022\f\u0010'\u001a\b\u0012\u0004\u0012\u00020(0#H\u0014J \u0010)\u001a\u00020\u00032\u0006\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020\rH\u0014R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR*\u0010\u000b\u001a\u001e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\r0\fj\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\r`\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R7\u0010\u000f\u001a\u001f\u0012\u0013\u0012\u00110\u0011¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0014\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082\u0004¢\u0006\u0002\n\u0000R*\u0010\u001c\u001a\u001e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00020\fj\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u0002`\u000eX\u0082\u0004¢\u0006\u0002\n\u0000¨\u00063"}, m86443d2 = {"Lcom/tmall/campus/assistant/chat/adapter/AIChatMessageAdapter;", "Lcom/tmall/campus/ui/adapter/BaseQuickAdapter;", "Lcom/tmall/campus/assistant/chat/bean/AIChatMessage;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "owner", "Landroidx/lifecycle/LifecycleOwner;", "(Landroidx/lifecycle/LifecycleOwner;)V", "followUpAdapter", "Lcom/tmall/campus/assistant/chat/adapter/FollowUpQuestionAdapter;", "getFollowUpAdapter", "()Lcom/tmall/campus/assistant/chat/adapter/FollowUpQuestionAdapter;", "messageTypeMap", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "onFollowUpQuestionClickListener", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "question", "", "getOnFollowUpQuestionClickListener", "()Lkotlin/jvm/functions/Function1;", "setOnFollowUpQuestionClickListener", "(Lkotlin/jvm/functions/Function1;)V", "streamTypeInCreator", "Ljava/util/concurrent/atomic/AtomicInteger;", "typeMessageMap", "calculateAnswerItemType", "message", "getItemType", "getItemViewType", "position", "list", "", "onBindViewHolder", "holder", "item", "payloads", "", "onCreateViewHolder", AtomString.ATOM_EXT_context, "Landroid/content/Context;", "parent", "Landroid/view/ViewGroup;", "viewType", "AnswerViewHolder", "Companion", "QuestionViewHolder", "StreamViewHolder", "biz_assistant_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
@SourceDebugExtension({"SMAP\nAIChatMessageAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AIChatMessageAdapter.kt\ncom/tmall/campus/assistant/chat/adapter/AIChatMessageAdapter\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,351:1\n1#2:352\n*E\n"})
public final class AIChatMessageAdapter extends BaseQuickAdapter<AIChatMessage, RecyclerView.ViewHolder> {

    @NotNull
    public final FollowUpQuestionAdapter followUpAdapter;

    @NotNull
    public final HashMap<AIChatMessage, Integer> messageTypeMap;

    @Nullable
    public Function1<? super String, Unit> onFollowUpQuestionClickListener;

    @NotNull
    public final LifecycleOwner owner;

    @NotNull
    public final AtomicInteger streamTypeInCreator;

    @NotNull
    public final HashMap<Integer, AIChatMessage> typeMessageMap;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AIChatMessageAdapter(@NotNull LifecycleOwner owner) {
        super(null, 1, null);
        Intrinsics.checkNotNullParameter(owner, "owner");
        this.owner = owner;
        this.messageTypeMap = new HashMap<>();
        this.typeMessageMap = new HashMap<>();
        this.streamTypeInCreator = new AtomicInteger(0);
        FollowUpQuestionAdapter followUpQuestionAdapter = new FollowUpQuestionAdapter();
        followUpQuestionAdapter.setOnItemClickListener(new Function1<String, Unit>() { // from class: com.tmall.campus.assistant.chat.adapter.AIChatMessageAdapter$followUpAdapter$1$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(String str) {
                invoke2(str);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull String question) {
                Intrinsics.checkNotNullParameter(question, "question");
                Function1<String, Unit> onFollowUpQuestionClickListener = this.this$0.getOnFollowUpQuestionClickListener();
                if (onFollowUpQuestionClickListener != null) {
                    onFollowUpQuestionClickListener.invoke(question);
                }
            }
        });
        this.followUpAdapter = followUpQuestionAdapter;
    }

    @Override // com.tmall.campus.p1499ui.adapter.BaseQuickAdapter
    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i, AIChatMessage aIChatMessage, List list) {
        onBindViewHolder2(viewHolder, i, aIChatMessage, (List<? extends Object>) list);
    }

    @Nullable
    public final Function1<String, Unit> getOnFollowUpQuestionClickListener() {
        return this.onFollowUpQuestionClickListener;
    }

    public final void setOnFollowUpQuestionClickListener(@Nullable Function1<? super String, Unit> function1) {
        this.onFollowUpQuestionClickListener = function1;
    }

    @NotNull
    public final FollowUpQuestionAdapter getFollowUpAdapter() {
        return this.followUpAdapter;
    }

    @Override // com.tmall.campus.p1499ui.adapter.BaseQuickAdapter
    @NotNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NotNull Context context, @NotNull ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (viewType == 2) {
            View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R$layout.item_chat_question, parent, false);
            Intrinsics.checkNotNull(viewInflate);
            return new QuestionViewHolder(viewInflate);
        }
        if (3 <= viewType && viewType < 10000) {
            View viewInflate2 = LayoutInflater.from(parent.getContext()).inflate(R$layout.item_chat_answer, parent, false);
            Intrinsics.checkNotNull(viewInflate2);
            AnswerViewHolder answerViewHolder = new AnswerViewHolder(this, viewInflate2, viewType);
            answerViewHolder.onCreate();
            return answerViewHolder;
        }
        View viewInflate3 = LayoutInflater.from(parent.getContext()).inflate(R$layout.item_chat_answer, parent, false);
        Intrinsics.checkNotNull(viewInflate3);
        StreamViewHolder streamViewHolder = new StreamViewHolder(this, viewInflate3, viewType);
        streamViewHolder.onCreate();
        return streamViewHolder;
    }

    /* JADX INFO: compiled from: AIChatMessageAdapter.kt */
    @Metadata(m86442d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0010\u0000\n\u0000\b\u0086\u0004\u0018\u00002\u00060\u0001R\u00020\u0002B\u0015\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0014J\b\u0010\f\u001a\u00020\tH\u0002J\b\u0010\r\u001a\u00020\tH\u0016J&\u0010\u000e\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u00062\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012H\u0016¨\u0006\u0014"}, m86443d2 = {"Lcom/tmall/campus/assistant/chat/adapter/AIChatMessageAdapter$StreamViewHolder;", "Lcom/tmall/campus/assistant/chat/adapter/AIChatMessageAdapter$AnswerViewHolder;", "Lcom/tmall/campus/assistant/chat/adapter/AIChatMessageAdapter;", "view", "Landroid/view/View;", "viewType", "", "(Lcom/tmall/campus/assistant/chat/adapter/AIChatMessageAdapter;Landroid/view/View;I)V", "generateViews", "", "message", "Lcom/tmall/campus/assistant/chat/bean/AIChatMessage;", "initFollowupQuestions", "onCreate", "refresh", "itemInfo", "position", "payloads", "", "", "biz_assistant_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    @SourceDebugExtension({"SMAP\nAIChatMessageAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AIChatMessageAdapter.kt\ncom/tmall/campus/assistant/chat/adapter/AIChatMessageAdapter$StreamViewHolder\n+ 2 Color.kt\nandroidx/core/graphics/ColorKt\n*L\n1#1,351:1\n441#2:352\n*S KotlinDebug\n*F\n+ 1 AIChatMessageAdapter.kt\ncom/tmall/campus/assistant/chat/adapter/AIChatMessageAdapter$StreamViewHolder\n*L\n110#1:352\n*E\n"})
    public final class StreamViewHolder extends AnswerViewHolder {
        public final /* synthetic */ AIChatMessageAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public StreamViewHolder(@NotNull AIChatMessageAdapter aIChatMessageAdapter, View view, int i) {
            super(aIChatMessageAdapter, view, i);
            Intrinsics.checkNotNullParameter(view, "view");
            this.this$0 = aIChatMessageAdapter;
        }

        @Override // com.tmall.campus.assistant.chat.adapter.AIChatMessageAdapter.AnswerViewHolder
        public void onCreate() {
            initUpdateCallbacks();
            initFollowupQuestions();
        }

        public final void initFollowupQuestions() {
            getRvFollowupQuestions().setLayoutManager(new LinearLayoutManager(this.itemView.getContext()));
            getRvFollowupQuestions().setAdapter(this.this$0.getFollowUpAdapter());
        }

        @Override // com.tmall.campus.assistant.chat.adapter.AIChatMessageAdapter.AnswerViewHolder
        public void refresh(@NotNull AIChatMessage itemInfo, int position, @NotNull List<? extends Object> payloads) {
            Intrinsics.checkNotNullParameter(itemInfo, "itemInfo");
            Intrinsics.checkNotNullParameter(payloads, "payloads");
            generateViews(itemInfo);
            super.refresh(itemInfo, position, payloads);
            if (itemInfo.isDone()) {
                Boolean boolIsRendered = itemInfo.isRendered();
                Boolean bool = Boolean.TRUE;
                if (Intrinsics.areEqual(boolIsRendered, bool)) {
                    return;
                }
                itemInfo.setRendered(bool);
            }
        }

        @Override // com.tmall.campus.assistant.chat.adapter.AIChatMessageAdapter.AnswerViewHolder
        public void generateViews(@NotNull AIChatMessage message) {
            Intrinsics.checkNotNullParameter(message, "message");
            List<AICardViewComponent> viewComponents = message.getViewComponents();
            if (viewComponents == null) {
                AIChatLogger.INSTANCE.m78651d("AIChatMessageAdapter streaming generateViews empty");
                return;
            }
            int childCount = getComponentsContainer().getChildCount();
            if (viewComponents.size() <= childCount) {
                AIChatLogger.INSTANCE.m78651d("AIChatMessageAdapter@" + this + " streaming generateViews: " + viewComponents.size() + " <= " + childCount + ", viewType: " + getViewType());
                return;
            }
            int size = viewComponents.size();
            while (childCount < size) {
                AICardViewComponent aICardViewComponent = viewComponents.get(childCount);
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
                layoutParams.topMargin = childCount > 0 ? (int) Resource.getDimens(R$dimen.dp_12) : 0;
                if (aICardViewComponent.isText()) {
                    final PrinterMarkDownTextView printerMarkDownTextView = new PrinterMarkDownTextView(this.itemView.getContext());
                    MarkdownStyles defaultStyles = MarkdownStyles.getDefaultStyles();
                    printerMarkDownTextView.setTextSize(Resource.getDimens(R$dimen.sp_16));
                    printerMarkDownTextView.setTextColor(Color.parseColor("#ff191919"));
                    printerMarkDownTextView.init(defaultStyles, null);
                    aICardViewComponent.getStreaming().removeObservers(this.this$0.owner);
                    MutableLiveData<String> streaming = aICardViewComponent.getStreaming();
                    LifecycleOwner lifecycleOwner = this.this$0.owner;
                    final Function1<String, Unit> function1 = new Function1<String, Unit>() { // from class: com.tmall.campus.assistant.chat.adapter.AIChatMessageAdapter$StreamViewHolder$generateViews$1
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(String str) {
                            invoke2(str);
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(String str) {
                            printerMarkDownTextView.setMarkdownText(str);
                        }
                    };
                    streaming.observe(lifecycleOwner, new Observer() { // from class: com.tmall.campus.assistant.chat.adapter.AIChatMessageAdapter$StreamViewHolder$$ExternalSyntheticLambda0
                        @Override // androidx.lifecycle.Observer
                        public final void onChanged(Object obj) {
                            AIChatMessageAdapter.StreamViewHolder.generateViews$lambda$2(function1, obj);
                        }
                    });
                    getComponentsContainer().addView(printerMarkDownTextView, layoutParams);
                } else if (aICardViewComponent.isCard()) {
                    CardViewProvider cardViewProvider = CardViewProvider.INSTANCE;
                    Context context = this.itemView.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    getComponentsContainer().addView(cardViewProvider.getTargetCard(context, aICardViewComponent.getCardInfo()), layoutParams);
                }
                childCount++;
            }
        }

        public static final void generateViews$lambda$2(Function1 tmp0, Object obj) {
            Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
            tmp0.invoke(obj);
        }
    }

    /* JADX INFO: compiled from: AIChatMessageAdapter.kt */
    @Metadata(m86442d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0010\u0000\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0096\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010F\u001a\u00020!\u0012\u0006\u0010\u0017\u001a\u00020\u000b¢\u0006\u0004\bG\u0010HJ\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H\u0004¢\u0006\u0004\b\u0005\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\b\u0010\tJ-\u0010\u0010\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000b2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0012\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0014\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0014\u0010\u0013J\u001f\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0016\u0010\u0013R\u0017\u0010\u0017\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001b\u0010 \u001a\u00020\u001b8DX\u0084\u0084\u0002¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u001b\u0010%\u001a\u00020!8DX\u0084\u0084\u0002¢\u0006\f\n\u0004\b\"\u0010\u001d\u001a\u0004\b#\u0010$R\u001b\u0010(\u001a\u00020!8DX\u0084\u0084\u0002¢\u0006\f\n\u0004\b&\u0010\u001d\u001a\u0004\b'\u0010$R\u001b\u0010-\u001a\u00020)8DX\u0084\u0084\u0002¢\u0006\f\n\u0004\b*\u0010\u001d\u001a\u0004\b+\u0010,R\u001b\u00102\u001a\u00020.8DX\u0084\u0084\u0002¢\u0006\f\n\u0004\b/\u0010\u001d\u001a\u0004\b0\u00101R\u001b\u00105\u001a\u00020.8DX\u0084\u0084\u0002¢\u0006\f\n\u0004\b3\u0010\u001d\u001a\u0004\b4\u00101R\u001b\u00108\u001a\u00020.8DX\u0084\u0084\u0002¢\u0006\f\n\u0004\b6\u0010\u001d\u001a\u0004\b7\u00101R\u001b\u0010=\u001a\u0002098DX\u0084\u0084\u0002¢\u0006\f\n\u0004\b:\u0010\u001d\u001a\u0004\b;\u0010<R^\u0010B\u001aF\u0012\u0004\u0012\u00020?\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u0002\u0018\u00010@0>j\"\u0012\u0004\u0012\u00020?\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u0002\u0018\u00010@`A8\u0004X\u0084\u0004¢\u0006\f\n\u0004\bB\u0010C\u001a\u0004\bD\u0010E¨\u0006I"}, m86443d2 = {"Lcom/tmall/campus/assistant/chat/adapter/AIChatMessageAdapter$AnswerViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "", "onCreate", "()V", "initUpdateCallbacks", "Lcom/tmall/campus/assistant/chat/bean/AIChatMessage;", "message", "generateViews", "(Lcom/tmall/campus/assistant/chat/bean/AIChatMessage;)V", "itemInfo", "", "position", "", "", "payloads", "refresh", "(Lcom/tmall/campus/assistant/chat/bean/AIChatMessage;ILjava/util/List;)V", "updateStatus", "(Lcom/tmall/campus/assistant/chat/bean/AIChatMessage;I)V", "updateFull", "item", "renderViewComponents", "viewType", "I", "getViewType", "()I", "Landroid/widget/LinearLayout;", "componentsContainer$delegate", "Lkotlin/Lazy;", "getComponentsContainer", "()Landroid/widget/LinearLayout;", "componentsContainer", "Landroid/view/View;", "llThinking$delegate", "getLlThinking", "()Landroid/view/View;", "llThinking", "llAction$delegate", "getLlAction", "llAction", "Landroid/widget/TextView;", "tvError$delegate", "getTvError", "()Landroid/widget/TextView;", "tvError", "Landroid/widget/ImageView;", "ivRetry$delegate", "getIvRetry", "()Landroid/widget/ImageView;", "ivRetry", "ivCopy$delegate", "getIvCopy", "ivCopy", "ivLogo$delegate", "getIvLogo", "ivLogo", "Landroidx/recyclerview/widget/RecyclerView;", "rvFollowupQuestions$delegate", "getRvFollowupQuestions", "()Landroidx/recyclerview/widget/RecyclerView;", "rvFollowupQuestions", "Ljava/util/HashMap;", "", "Lkotlin/Function2;", "Lkotlin/collections/HashMap;", "updateMap", "Ljava/util/HashMap;", "getUpdateMap", "()Ljava/util/HashMap;", "view", "<init>", "(Lcom/tmall/campus/assistant/chat/adapter/AIChatMessageAdapter;Landroid/view/View;I)V", "biz_assistant_release"}, m86444k = 1, m86445mv = {1, 9, 0})
    @SourceDebugExtension({"SMAP\nAIChatMessageAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AIChatMessageAdapter.kt\ncom/tmall/campus/assistant/chat/adapter/AIChatMessageAdapter$AnswerViewHolder\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Color.kt\nandroidx/core/graphics/ColorKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,351:1\n1864#2,2:352\n1866#2:355\n1855#2,2:356\n1864#2,2:358\n1866#2:361\n441#3:354\n1#4:360\n*S KotlinDebug\n*F\n+ 1 AIChatMessageAdapter.kt\ncom/tmall/campus/assistant/chat/adapter/AIChatMessageAdapter$AnswerViewHolder\n*L\n151#1:352,2\n151#1:355\n235#1:356,2\n240#1:358,2\n240#1:361\n158#1:354\n*E\n"})
    public class AnswerViewHolder extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: componentsContainer$delegate, reason: from kotlin metadata */
        @NotNull
        public final Lazy componentsContainer;

        /* JADX INFO: renamed from: ivCopy$delegate, reason: from kotlin metadata */
        @NotNull
        public final Lazy ivCopy;

        /* JADX INFO: renamed from: ivLogo$delegate, reason: from kotlin metadata */
        @NotNull
        public final Lazy ivLogo;

        /* JADX INFO: renamed from: ivRetry$delegate, reason: from kotlin metadata */
        @NotNull
        public final Lazy ivRetry;

        /* JADX INFO: renamed from: llAction$delegate, reason: from kotlin metadata */
        @NotNull
        public final Lazy llAction;

        /* JADX INFO: renamed from: llThinking$delegate, reason: from kotlin metadata */
        @NotNull
        public final Lazy llThinking;

        /* JADX INFO: renamed from: rvFollowupQuestions$delegate, reason: from kotlin metadata */
        @NotNull
        public final Lazy rvFollowupQuestions;
        public final /* synthetic */ AIChatMessageAdapter this$0;

        /* JADX INFO: renamed from: tvError$delegate, reason: from kotlin metadata */
        @NotNull
        public final Lazy tvError;

        @NotNull
        public final HashMap<String, Function2<AIChatMessage, Integer, Unit>> updateMap;
        public final int viewType;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnswerViewHolder(@NotNull AIChatMessageAdapter aIChatMessageAdapter, final View view, int i) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "view");
            this.this$0 = aIChatMessageAdapter;
            this.viewType = i;
            this.componentsContainer = LazyKt__LazyJVMKt.lazy(new Function0<LinearLayout>() { // from class: com.tmall.campus.assistant.chat.adapter.AIChatMessageAdapter$AnswerViewHolder$componentsContainer$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final LinearLayout invoke() {
                    View viewFindViewById = view.findViewById(R$id.components_container);
                    Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
                    return (LinearLayout) viewFindViewById;
                }
            });
            this.llThinking = LazyKt__LazyJVMKt.lazy(new Function0<View>() { // from class: com.tmall.campus.assistant.chat.adapter.AIChatMessageAdapter$AnswerViewHolder$llThinking$2
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final View invoke() {
                    View viewFindViewById = this.this$0.itemView.findViewById(R$id.ll_thinking);
                    Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
                    return viewFindViewById;
                }
            });
            this.llAction = LazyKt__LazyJVMKt.lazy(new Function0<View>() { // from class: com.tmall.campus.assistant.chat.adapter.AIChatMessageAdapter$AnswerViewHolder$llAction$2
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final View invoke() {
                    View viewFindViewById = this.this$0.itemView.findViewById(R$id.ll_action);
                    Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
                    return viewFindViewById;
                }
            });
            this.tvError = LazyKt__LazyJVMKt.lazy(new Function0<TextView>() { // from class: com.tmall.campus.assistant.chat.adapter.AIChatMessageAdapter$AnswerViewHolder$tvError$2
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final TextView invoke() {
                    View viewFindViewById = this.this$0.itemView.findViewById(R$id.tv_error);
                    Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
                    return (TextView) viewFindViewById;
                }
            });
            this.ivRetry = LazyKt__LazyJVMKt.lazy(new Function0<ImageView>() { // from class: com.tmall.campus.assistant.chat.adapter.AIChatMessageAdapter$AnswerViewHolder$ivRetry$2
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final ImageView invoke() {
                    View viewFindViewById = this.this$0.itemView.findViewById(R$id.iv_retry);
                    Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
                    return (ImageView) viewFindViewById;
                }
            });
            this.ivCopy = LazyKt__LazyJVMKt.lazy(new Function0<ImageView>() { // from class: com.tmall.campus.assistant.chat.adapter.AIChatMessageAdapter$AnswerViewHolder$ivCopy$2
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final ImageView invoke() {
                    View viewFindViewById = this.this$0.itemView.findViewById(R$id.iv_copy);
                    Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
                    return (ImageView) viewFindViewById;
                }
            });
            this.ivLogo = LazyKt__LazyJVMKt.lazy(new Function0<ImageView>() { // from class: com.tmall.campus.assistant.chat.adapter.AIChatMessageAdapter$AnswerViewHolder$ivLogo$2
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final ImageView invoke() {
                    View viewFindViewById = this.this$0.itemView.findViewById(R$id.iv_ai_logo);
                    Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
                    return (ImageView) viewFindViewById;
                }
            });
            this.rvFollowupQuestions = LazyKt__LazyJVMKt.lazy(new Function0<RecyclerView>() { // from class: com.tmall.campus.assistant.chat.adapter.AIChatMessageAdapter$AnswerViewHolder$rvFollowupQuestions$2
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final RecyclerView invoke() {
                    View viewFindViewById = this.this$0.itemView.findViewById(R$id.rv_followup_questions);
                    Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
                    return (RecyclerView) viewFindViewById;
                }
            });
            this.updateMap = new HashMap<>();
        }

        public final int getViewType() {
            return this.viewType;
        }

        @NotNull
        public final LinearLayout getComponentsContainer() {
            return (LinearLayout) this.componentsContainer.getValue();
        }

        @NotNull
        public final View getLlThinking() {
            return (View) this.llThinking.getValue();
        }

        @NotNull
        public final View getLlAction() {
            return (View) this.llAction.getValue();
        }

        @NotNull
        public final TextView getTvError() {
            return (TextView) this.tvError.getValue();
        }

        @NotNull
        public final ImageView getIvRetry() {
            return (ImageView) this.ivRetry.getValue();
        }

        @NotNull
        public final ImageView getIvCopy() {
            return (ImageView) this.ivCopy.getValue();
        }

        @NotNull
        public final ImageView getIvLogo() {
            return (ImageView) this.ivLogo.getValue();
        }

        @NotNull
        public final RecyclerView getRvFollowupQuestions() {
            return (RecyclerView) this.rvFollowupQuestions.getValue();
        }

        public void onCreate() {
            AIChatMessage aIChatMessage = (AIChatMessage) this.this$0.typeMessageMap.get(Integer.valueOf(this.viewType));
            if (aIChatMessage == null) {
                return;
            }
            generateViews(aIChatMessage);
            initUpdateCallbacks();
        }

        public final void initUpdateCallbacks() {
            this.updateMap.put("update_full", new AIChatMessageAdapter$AnswerViewHolder$initUpdateCallbacks$1(this));
            this.updateMap.put("update_status", new AIChatMessageAdapter$AnswerViewHolder$initUpdateCallbacks$2(this));
        }

        public void generateViews(@NotNull AIChatMessage message) {
            Intrinsics.checkNotNullParameter(message, "message");
            List<AICardViewComponent> viewComponents = message.getViewComponents();
            if (viewComponents != null) {
                int i = 0;
                for (Object obj : viewComponents) {
                    int i2 = i + 1;
                    if (i < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    AICardViewComponent aICardViewComponent = (AICardViewComponent) obj;
                    LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
                    layoutParams.topMargin = i > 0 ? (int) Resource.getDimens(R$dimen.dp_12) : 0;
                    if (aICardViewComponent.isText()) {
                        PrinterMarkDownTextView printerMarkDownTextView = new PrinterMarkDownTextView(this.itemView.getContext());
                        MarkdownStyles defaultStyles = MarkdownStyles.getDefaultStyles();
                        printerMarkDownTextView.setTextSize(Resource.getDimens(R$dimen.sp_16));
                        printerMarkDownTextView.setTextColor(Color.parseColor("#ff191919"));
                        printerMarkDownTextView.init(defaultStyles, null);
                        getComponentsContainer().addView(printerMarkDownTextView, layoutParams);
                    } else if (aICardViewComponent.isCard()) {
                        CardViewProvider cardViewProvider = CardViewProvider.INSTANCE;
                        Context context = this.itemView.getContext();
                        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                        getComponentsContainer().addView(cardViewProvider.getTargetCard(context, aICardViewComponent.getCardInfo()), layoutParams);
                    }
                    i = i2;
                }
            }
        }

        public final void updateStatus(AIChatMessage itemInfo, int position) {
            List<String> list;
            if (itemInfo.isThinking()) {
                ViewExtensionsKt.gone(getComponentsContainer());
                ViewExtensionsKt.visible(getLlThinking());
                ViewExtensionsKt.gone(getTvError());
                ViewExtensionsKt.visible(getIvLogo());
                ViewExtensionsKt.gone(getLlAction());
                ViewExtensionsKt.gone(getRvFollowupQuestions());
                return;
            }
            if (itemInfo.isFail()) {
                ViewExtensionsKt.visible(getTvError());
                ViewExtensionsKt.gone(getComponentsContainer());
                ViewExtensionsKt.gone(getLlThinking());
                ViewExtensionsKt.visible(getLlAction());
                ViewExtensionsKt.gone(getIvLogo());
                ViewExtensionsKt.gone(getIvCopy());
                ViewExtensionsKt.visible(getIvRetry());
                ViewExtensionsKt.gone(getRvFollowupQuestions());
                return;
            }
            if (itemInfo.isDone() || itemInfo.isFail()) {
                ViewExtensionsKt.visible(getLlAction());
            } else {
                ViewExtensionsKt.gone(getLlAction());
            }
            ViewExtensionsKt.visible(getComponentsContainer());
            ViewExtensionsKt.gone(getLlThinking());
            ViewExtensionsKt.gone(getIvLogo());
            if (itemInfo.isStopped()) {
                ViewExtensionsKt.gone(getIvCopy());
            } else {
                ViewExtensionsKt.visible(getIvCopy());
            }
            if (position == this.this$0.getItemCount() - 1) {
                ViewExtensionsKt.visible(getIvRetry());
            } else {
                ViewExtensionsKt.gone(getIvRetry());
            }
            List<String> followUpQuestions = itemInfo.getFollowUpQuestions();
            if (itemInfo.isDone() && (list = followUpQuestions) != null && !list.isEmpty() && position == this.this$0.getItemCount() - 1) {
                this.this$0.getFollowUpAdapter().setData(followUpQuestions);
                Logger.bindExposureTag$default(Logger.INSTANCE, getRvFollowupQuestions(), BlockEnum.AI_FOLLOW_UP_QUESTIONS.getBlock(), "0", null, 8, null);
                ViewExtensionsKt.visible(getRvFollowupQuestions());
                return;
            }
            ViewExtensionsKt.gone(getRvFollowupQuestions());
        }

        public final void updateFull(AIChatMessage itemInfo, int position) {
            updateStatus(itemInfo, position);
            renderViewComponents(itemInfo, position);
        }

        public void refresh(@NotNull AIChatMessage itemInfo, int position, @NotNull List<? extends Object> payloads) {
            Intrinsics.checkNotNullParameter(itemInfo, "itemInfo");
            Intrinsics.checkNotNullParameter(payloads, "payloads");
            HashSet hashSet = CollectionsKt___CollectionsKt.toHashSet(payloads);
            if (hashSet.isEmpty() || hashSet.contains("update_full")) {
                updateFull(itemInfo, position);
                return;
            }
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                Function2<AIChatMessage, Integer, Unit> function2 = this.updateMap.get(it.next());
                if (function2 != null) {
                    function2.mo86887invoke(itemInfo, Integer.valueOf(position));
                }
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final void renderViewComponents(AIChatMessage item, int position) {
            String itemData;
            if (!item.isDone()) {
                AIChatLogger.INSTANCE.m78651d("AIChatMessageAdapter renderViewComponents return, item: " + item + ", position: " + position);
                return;
            }
            List<AICardViewComponent> viewComponents = item.getViewComponents();
            if (viewComponents != null) {
                int i = 0;
                for (Object obj : viewComponents) {
                    int i2 = i + 1;
                    if (i < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    AICardViewComponent aICardViewComponent = (AICardViewComponent) obj;
                    if (aICardViewComponent.isText()) {
                        View childAt = getComponentsContainer().getChildAt(i);
                        PrinterMarkDownTextView printerMarkDownTextView = childAt instanceof PrinterMarkDownTextView ? (PrinterMarkDownTextView) childAt : null;
                        String text = aICardViewComponent.getText();
                        if (text != null && printerMarkDownTextView != null) {
                            printerMarkDownTextView.setMarkdownText(text);
                        }
                    } else if (aICardViewComponent.isCard()) {
                        View childAt2 = getComponentsContainer().getChildAt(i);
                        IAICardView iAICardView = childAt2 instanceof IAICardView ? (IAICardView) childAt2 : null;
                        AICardDataComponent cardInfo = aICardViewComponent.getCardInfo();
                        if (cardInfo != null && (itemData = cardInfo.getItemData()) != null && iAICardView != null) {
                            iAICardView.refresh(itemData);
                        }
                    }
                    i = i2;
                }
            }
        }
    }

    /* JADX INFO: compiled from: AIChatMessageAdapter.kt */
    @Metadata(m86442d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u000e\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0019R\u001b\u0010\u0005\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\bR\u001b\u0010\u000b\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\n\u001a\u0004\b\f\u0010\bR\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\u0011\u001a\u00020\u00128BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\n\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u001a"}, m86443d2 = {"Lcom/tmall/campus/assistant/chat/adapter/AIChatMessageAdapter$QuestionViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "view", "Landroid/view/View;", "(Landroid/view/View;)V", "iv", "Landroid/widget/ImageView;", "getIv", "()Landroid/widget/ImageView;", "iv$delegate", "Lkotlin/Lazy;", "ivSendFailed", "getIvSendFailed", "ivSendFailed$delegate", "maxImageSide", "", "minSquareImageSide", "tv", "Landroid/widget/TextView;", "getTv", "()Landroid/widget/TextView;", "tv$delegate", "refresh", "", "itemInfo", "Lcom/tmall/campus/assistant/chat/bean/AIChatMessage;", "biz_assistant_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final class QuestionViewHolder extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: iv$delegate, reason: from kotlin metadata */
        @NotNull
        public final Lazy iv;

        /* JADX INFO: renamed from: ivSendFailed$delegate, reason: from kotlin metadata */
        @NotNull
        public final Lazy ivSendFailed;
        public final float maxImageSide;
        public final float minSquareImageSide;

        /* JADX INFO: renamed from: tv$delegate, reason: from kotlin metadata */
        @NotNull
        public final Lazy tv;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public QuestionViewHolder(@NotNull View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "view");
            this.maxImageSide = Resource.getDimens(R$dimen.dp_250);
            this.minSquareImageSide = Resource.getDimens(R$dimen.dp_45);
            this.iv = LazyKt__LazyJVMKt.lazy(new Function0<ImageView>() { // from class: com.tmall.campus.assistant.chat.adapter.AIChatMessageAdapter$QuestionViewHolder$iv$2
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final ImageView invoke() {
                    View viewFindViewById = this.this$0.itemView.findViewById(R$id.iv_content);
                    Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
                    return (ImageView) viewFindViewById;
                }
            });
            this.tv = LazyKt__LazyJVMKt.lazy(new Function0<TextView>() { // from class: com.tmall.campus.assistant.chat.adapter.AIChatMessageAdapter$QuestionViewHolder$tv$2
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final TextView invoke() {
                    View viewFindViewById = this.this$0.itemView.findViewById(R$id.tv_content);
                    Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
                    return (TextView) viewFindViewById;
                }
            });
            this.ivSendFailed = LazyKt__LazyJVMKt.lazy(new Function0<ImageView>() { // from class: com.tmall.campus.assistant.chat.adapter.AIChatMessageAdapter$QuestionViewHolder$ivSendFailed$2
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final ImageView invoke() {
                    View viewFindViewById = this.this$0.itemView.findViewById(R$id.iv_send_failed);
                    Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
                    return (ImageView) viewFindViewById;
                }
            });
        }

        private final ImageView getIv() {
            return (ImageView) this.iv.getValue();
        }

        private final TextView getTv() {
            return (TextView) this.tv.getValue();
        }

        public final ImageView getIvSendFailed() {
            return (ImageView) this.ivSendFailed.getValue();
        }

        public final void refresh(@NotNull AIChatMessage itemInfo) {
            float f;
            BitmapTransformation centerCrop;
            float f2;
            Intrinsics.checkNotNullParameter(itemInfo, "itemInfo");
            getTv().setText(itemInfo.getContent());
            if (itemInfo.hasImage()) {
                ViewExtensionsKt.visible(getIv());
                try {
                    float fIntValue = itemInfo.getWidth() != null ? r0.intValue() : this.maxImageSide;
                    float fIntValue2 = itemInfo.getHeight() != null ? r1.intValue() : this.minSquareImageSide;
                    if (fIntValue <= fIntValue2 || fIntValue2 <= 0.0f) {
                        if (fIntValue > fIntValue2 || fIntValue > 0.0f) {
                            f = this.maxImageSide;
                            centerCrop = new CenterCrop();
                        } else {
                            f = this.maxImageSide;
                            centerCrop = new CenterCrop();
                        }
                        f2 = f;
                    } else {
                        float f3 = fIntValue2 / fIntValue;
                        f = this.maxImageSide;
                        f2 = f3 * f;
                        centerCrop = new CenterInside();
                    }
                    BitmapTransformation bitmapTransformation = centerCrop;
                    ViewGroup.LayoutParams layoutParams = getIv().getLayoutParams();
                    layoutParams.width = (int) f;
                    layoutParams.height = (int) f2;
                    getIv().setLayoutParams(layoutParams);
                    final String imageLocalPath = itemInfo.getImageLocalPath();
                    if (imageLocalPath == null && (imageLocalPath = itemInfo.getImageUrl()) == null) {
                        return;
                    }
                    ImageViewExtensionsKt.load(getIv(), imageLocalPath, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 2) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 4) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 8) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 16) != 0 ? false : false, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 32) == 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 64) != 0 ? null : bitmapTransformation, (RequestListener<Drawable>) ((MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 128) == 0 ? null : null));
                    getIv().setOnClickListener(new View.OnClickListener() { // from class: com.tmall.campus.assistant.chat.adapter.AIChatMessageAdapter$QuestionViewHolder$$ExternalSyntheticLambda0
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            AIChatMessageAdapter.QuestionViewHolder.refresh$lambda$0(this.f$0, imageLocalPath, view);
                        }
                    });
                } catch (Exception e) {
                    e.printStackTrace();
                }
            } else {
                ViewExtensionsKt.gone(getIv());
            }
            if (itemInfo.isFail()) {
                ViewExtensionsKt.visible(getIvSendFailed());
            } else {
                ViewExtensionsKt.gone(getIvSendFailed());
            }
        }

        public static final void refresh$lambda$0(QuestionViewHolder this$0, String imageUrl, View view) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            Intrinsics.checkNotNullParameter(imageUrl, "$imageUrl");
            PhotoPreviewUtil.previewPicture$default(PhotoPreviewUtil.INSTANCE, this$0.getIv().getContext(), 0, CollectionsKt__CollectionsJVMKt.listOf(imageUrl), false, null, 16, null);
        }
    }

    /* JADX INFO: renamed from: onBindViewHolder, reason: avoid collision after fix types in other method */
    public void onBindViewHolder2(@NotNull RecyclerView.ViewHolder holder, int position, @Nullable AIChatMessage item, @NotNull List<? extends Object> payloads) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        AIChatMessage item2 = getItem(position);
        if (item2 == null) {
            return;
        }
        if (holder instanceof AnswerViewHolder) {
            ((AnswerViewHolder) holder).refresh(item2, position, payloads);
        } else if (holder instanceof QuestionViewHolder) {
            ((QuestionViewHolder) holder).refresh(item2);
        }
    }

    @Override // com.tmall.campus.p1499ui.adapter.BaseQuickAdapter
    public void onBindViewHolder(@NotNull RecyclerView.ViewHolder holder, int position, @Nullable AIChatMessage item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        onBindViewHolder2(holder, position, item, CollectionsKt__CollectionsKt.emptyList());
    }

    @Override // com.tmall.campus.p1499ui.adapter.BaseQuickAdapter
    public int getItemViewType(int position, @NotNull List<? extends AIChatMessage> list) {
        String content;
        Intrinsics.checkNotNullParameter(list, "list");
        AIChatMessage item = getItem(position);
        if ((item == null || !item.isQuestion() || (content = item.getContent()) == null || content.length() <= 0) && item != null && item.isAnswer()) {
            return getItemType(item);
        }
        return 2;
    }

    public final int getItemType(AIChatMessage message) {
        if (message.isQuestion()) {
            return 2;
        }
        Integer num = this.messageTypeMap.get(message);
        if (num == null) {
            num = 0;
        }
        int iIntValue = num.intValue();
        if (iIntValue != 0) {
            return iIntValue;
        }
        int iCalculateAnswerItemType = calculateAnswerItemType(message);
        this.messageTypeMap.put(message, Integer.valueOf(iCalculateAnswerItemType));
        this.typeMessageMap.put(Integer.valueOf(iCalculateAnswerItemType), message);
        return iCalculateAnswerItemType;
    }

    public final int calculateAnswerItemType(AIChatMessage message) {
        int cardTypeId;
        if (message.isThinking() || message.isOutputting()) {
            return this.streamTypeInCreator.getAndIncrement() + 10000;
        }
        List<AICardViewComponent> viewComponents = message.getViewComponents();
        int i = 0;
        if (viewComponents != null) {
            for (AICardViewComponent aICardViewComponent : viewComponents) {
                if (aICardViewComponent.isText()) {
                    cardTypeId = 100;
                } else {
                    CardViewProvider cardViewProvider = CardViewProvider.INSTANCE;
                    AICardDataComponent cardInfo = aICardViewComponent.getCardInfo();
                    cardTypeId = cardViewProvider.getCardTypeId(cardInfo != null ? cardInfo.getItemType() : null);
                }
                i += cardTypeId;
            }
        }
        return 3 + i;
    }
}
