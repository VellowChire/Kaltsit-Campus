package com.tmall.campus.assistant.chat.bean;

import androidx.annotation.Keep;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.dinamicx.widget.XQRichTextView;
import com.taobao.android.weex_framework.util.AtomString;
import com.taobao.tao.log.statistics.TLogEventConst;
import com.tmall.campus.assistant.session.bean.AICardDataComponent;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: AIChatMessage.kt */
/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(m86442d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0000\n\u0002\u0010\u000b\n\u0002\b^\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B¯\u0002\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0000\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0012\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\t\u0012\u0010\b\u0002\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u0015\u0012\u0010\b\u0002\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u0015\u0012\u0012\b\u0002\u0010\u0019\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u001a\u0018\u00010\u0015\u0012\u0010\b\u0002\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u001c\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001e\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u001e\u0012\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010!\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0015\u0012\b\b\u0002\u0010\"\u001a\u00020\u001e¢\u0006\u0002\u0010#J\u000b\u0010Y\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010Z\u001a\u0004\u0018\u00010\u000eHÆ\u0003J\u000b\u0010[\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\\\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010]\u001a\u0004\u0018\u00010\u0012HÆ\u0003¢\u0006\u0002\u00100J\u0010\u0010^\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u00107J\u0011\u0010_\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u0015HÆ\u0003J\u0011\u0010`\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u0015HÆ\u0003J\u0013\u0010a\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u001a\u0018\u00010\u0015HÆ\u0003J\u0011\u0010b\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u001cHÆ\u0003J\u0010\u0010c\u001a\u0004\u0018\u00010\u001eHÆ\u0003¢\u0006\u0002\u0010>J\u000b\u0010d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010e\u001a\u0004\u0018\u00010\u001eHÆ\u0003¢\u0006\u0002\u0010>J\u000b\u0010f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010g\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0015HÆ\u0003J\t\u0010h\u001a\u00020\u001eHÆ\u0003J\u000b\u0010i\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010j\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010k\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010l\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u00107J\u0010\u0010m\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u00107J\u000b\u0010n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010o\u001a\u0004\u0018\u00010\u0000HÆ\u0003JÀ\u0002\u0010p\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00002\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\t2\u0010\b\u0002\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u00152\u0010\b\u0002\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u00152\u0012\b\u0002\u0010\u0019\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u001a\u0018\u00010\u00152\u0010\b\u0002\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u001c2\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001e2\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010!\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00152\b\b\u0002\u0010\"\u001a\u00020\u001eHÆ\u0001¢\u0006\u0002\u0010qJ\u0013\u0010r\u001a\u00020\u001e2\b\u0010s\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\u0006\u0010t\u001a\u00020\u001eJ\b\u0010u\u001a\u00020\tH\u0016J\u0006\u0010v\u001a\u00020\u001eJ\u0006\u0010w\u001a\u00020\u001eJ\u0006\u0010x\u001a\u00020\u001eJ\u0006\u0010y\u001a\u00020\u001eJ\u0006\u0010z\u001a\u00020\u001eJ\u0006\u0010{\u001a\u00020\u001eJ\u0006\u0010|\u001a\u00020}J\t\u0010~\u001a\u00020\u0003HÖ\u0001R\u0019\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u0015¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\"\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u0015X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010%\"\u0004\b'\u0010(R\u001b\u0010\u0019\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u001a\u0018\u00010\u0015¢\u0006\b\n\u0000\u001a\u0004\b)\u0010%R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b*\u0010+R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010+\"\u0004\b-\u0010.R\u0015\u0010\u0011\u001a\u0004\u0018\u00010\u0012¢\u0006\n\n\u0002\u00101\u001a\u0004\b/\u00100R\u001c\u0010 \u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b2\u0010+\"\u0004\b3\u0010.R\"\u0010!\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0015X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b4\u0010%\"\u0004\b5\u0010(R\u001e\u0010\b\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u0010\n\u0002\u0010:\u001a\u0004\b6\u00107\"\u0004\b8\u00109R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b;\u0010+R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b<\u0010+\"\u0004\b=\u0010.R\u001e\u0010\u001f\u001a\u0004\u0018\u00010\u001eX\u0086\u000e¢\u0006\u0010\n\u0002\u0010A\u001a\u0004\b\u001f\u0010>\"\u0004\b?\u0010@R\u001e\u0010\u001d\u001a\u0004\u0018\u00010\u001eX\u0086\u000e¢\u0006\u0010\n\u0002\u0010A\u001a\u0004\b\u001d\u0010>\"\u0004\bB\u0010@R\u001a\u0010\"\u001a\u00020\u001eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010C\"\u0004\bD\u0010ER\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bF\u0010+\"\u0004\bG\u0010.R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bH\u0010+R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bI\u0010+\"\u0004\bJ\u0010.R\u001c\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bK\u0010L\"\u0004\bM\u0010NR\u001c\u0010\f\u001a\u0004\u0018\u00010\u0000X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bO\u0010P\"\u0004\bQ\u0010RR\u0015\u0010\u0013\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010:\u001a\u0004\bS\u00107R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bT\u0010+R\"\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u001cX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bU\u0010%\"\u0004\bV\u0010(R\u001e\u0010\n\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u0010\n\u0002\u0010:\u001a\u0004\bW\u00107\"\u0004\bX\u00109¨\u0006\u007f"}, m86443d2 = {"Lcom/tmall/campus/assistant/chat/bean/AIChatMessage;", "", "conversationId", "", "content", "role", "type", XQRichTextView.IMAGE_URL, "height", "", "width", "imageLocalPath", "targetQuestion", "status", "Lcom/tmall/campus/assistant/chat/bean/MessageStatus;", "messageId", "localMsgId", "createTime", "", "tokens", "attachments", "", "Lcom/tmall/campus/assistant/chat/bean/AttachmentInfo;", "cardList", "Lcom/tmall/campus/assistant/chat/bean/AICardViewComponent;", "components", "Lcom/tmall/campus/assistant/session/bean/AICardDataComponent;", "viewComponents", "", TLogEventConst.PARAM_IS_RETRY, "", "isRendered", MediationConstant.KEY_EXTRA_INFO, "followUpQuestions", "isStopped", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Lcom/tmall/campus/assistant/chat/bean/AIChatMessage;Lcom/tmall/campus/assistant/chat/bean/MessageStatus;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Integer;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/util/List;Z)V", "getAttachments", "()Ljava/util/List;", "getCardList", "setCardList", "(Ljava/util/List;)V", "getComponents", "getContent", "()Ljava/lang/String;", "getConversationId", "setConversationId", "(Ljava/lang/String;)V", "getCreateTime", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getExtraInfo", "setExtraInfo", "getFollowUpQuestions", "setFollowUpQuestions", "getHeight", "()Ljava/lang/Integer;", "setHeight", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getImageLocalPath", "getImageUrl", "setImageUrl", "()Ljava/lang/Boolean;", "setRendered", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "setRetry", "()Z", "setStopped", "(Z)V", "getLocalMsgId", "setLocalMsgId", "getMessageId", "getRole", "setRole", "getStatus", "()Lcom/tmall/campus/assistant/chat/bean/MessageStatus;", "setStatus", "(Lcom/tmall/campus/assistant/chat/bean/MessageStatus;)V", "getTargetQuestion", "()Lcom/tmall/campus/assistant/chat/bean/AIChatMessage;", "setTargetQuestion", "(Lcom/tmall/campus/assistant/chat/bean/AIChatMessage;)V", "getTokens", "getType", "getViewComponents", "setViewComponents", "getWidth", "setWidth", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component2", "component20", "component21", "component22", "component23", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Lcom/tmall/campus/assistant/chat/bean/AIChatMessage;Lcom/tmall/campus/assistant/chat/bean/MessageStatus;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Integer;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/util/List;Z)Lcom/tmall/campus/assistant/chat/bean/AIChatMessage;", "equals", "other", "hasImage", "hashCode", "isAnswer", "isDone", "isFail", "isOutputting", "isQuestion", "isThinking", "markResend", "", AtomString.ATOM_toString, "biz_assistant_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final /* data */ class AIChatMessage {

    @Nullable
    private final List<AttachmentInfo> attachments;

    @Nullable
    private List<AICardViewComponent> cardList;

    @Nullable
    private final List<AICardDataComponent> components;

    @Nullable
    private final String content;

    @Nullable
    private String conversationId;

    @Nullable
    private final Long createTime;

    @Nullable
    private String extraInfo;

    @Nullable
    private List<String> followUpQuestions;

    @Nullable
    private Integer height;

    @Nullable
    private final String imageLocalPath;

    @Nullable
    private String imageUrl;

    @Nullable
    private Boolean isRendered;

    @Nullable
    private Boolean isRetry;
    private boolean isStopped;

    @Nullable
    private String localMsgId;

    @Nullable
    private final String messageId;

    @Nullable
    private String role;

    @Nullable
    private MessageStatus status;

    @Nullable
    private AIChatMessage targetQuestion;

    @Nullable
    private final Integer tokens;

    @Nullable
    private final String type;

    @Nullable
    private List<AICardViewComponent> viewComponents;

    @Nullable
    private Integer width;

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getConversationId() {
        return this.conversationId;
    }

    @Nullable
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final MessageStatus getStatus() {
        return this.status;
    }

    @Nullable
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getMessageId() {
        return this.messageId;
    }

    @Nullable
    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getLocalMsgId() {
        return this.localMsgId;
    }

    @Nullable
    /* JADX INFO: renamed from: component13, reason: from getter */
    public final Long getCreateTime() {
        return this.createTime;
    }

    @Nullable
    /* JADX INFO: renamed from: component14, reason: from getter */
    public final Integer getTokens() {
        return this.tokens;
    }

    @Nullable
    public final List<AttachmentInfo> component15() {
        return this.attachments;
    }

    @Nullable
    public final List<AICardViewComponent> component16() {
        return this.cardList;
    }

    @Nullable
    public final List<AICardDataComponent> component17() {
        return this.components;
    }

    @Nullable
    public final List<AICardViewComponent> component18() {
        return this.viewComponents;
    }

    @Nullable
    /* JADX INFO: renamed from: component19, reason: from getter */
    public final Boolean getIsRetry() {
        return this.isRetry;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getContent() {
        return this.content;
    }

    @Nullable
    /* JADX INFO: renamed from: component20, reason: from getter */
    public final Boolean getIsRendered() {
        return this.isRendered;
    }

    @Nullable
    /* JADX INFO: renamed from: component21, reason: from getter */
    public final String getExtraInfo() {
        return this.extraInfo;
    }

    @Nullable
    public final List<String> component22() {
        return this.followUpQuestions;
    }

    /* JADX INFO: renamed from: component23, reason: from getter */
    public final boolean getIsStopped() {
        return this.isStopped;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getRole() {
        return this.role;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getType() {
        return this.type;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getImageUrl() {
        return this.imageUrl;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Integer getHeight() {
        return this.height;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Integer getWidth() {
        return this.width;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getImageLocalPath() {
        return this.imageLocalPath;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final AIChatMessage getTargetQuestion() {
        return this.targetQuestion;
    }

    @NotNull
    public final AIChatMessage copy(@Nullable String conversationId, @Nullable String content, @Nullable String role, @Nullable String type, @Nullable String imageUrl, @Nullable Integer height, @Nullable Integer width, @Nullable String imageLocalPath, @Nullable AIChatMessage targetQuestion, @Nullable MessageStatus status, @Nullable String messageId, @Nullable String localMsgId, @Nullable Long createTime, @Nullable Integer tokens, @Nullable List<AttachmentInfo> attachments, @Nullable List<AICardViewComponent> cardList, @Nullable List<AICardDataComponent> components, @Nullable List<AICardViewComponent> viewComponents, @Nullable Boolean isRetry, @Nullable Boolean isRendered, @Nullable String extraInfo, @Nullable List<String> followUpQuestions, boolean isStopped) {
        return new AIChatMessage(conversationId, content, role, type, imageUrl, height, width, imageLocalPath, targetQuestion, status, messageId, localMsgId, createTime, tokens, attachments, cardList, components, viewComponents, isRetry, isRendered, extraInfo, followUpQuestions, isStopped);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AIChatMessage)) {
            return false;
        }
        AIChatMessage aIChatMessage = (AIChatMessage) other;
        return Intrinsics.areEqual(this.conversationId, aIChatMessage.conversationId) && Intrinsics.areEqual(this.content, aIChatMessage.content) && Intrinsics.areEqual(this.role, aIChatMessage.role) && Intrinsics.areEqual(this.type, aIChatMessage.type) && Intrinsics.areEqual(this.imageUrl, aIChatMessage.imageUrl) && Intrinsics.areEqual(this.height, aIChatMessage.height) && Intrinsics.areEqual(this.width, aIChatMessage.width) && Intrinsics.areEqual(this.imageLocalPath, aIChatMessage.imageLocalPath) && Intrinsics.areEqual(this.targetQuestion, aIChatMessage.targetQuestion) && this.status == aIChatMessage.status && Intrinsics.areEqual(this.messageId, aIChatMessage.messageId) && Intrinsics.areEqual(this.localMsgId, aIChatMessage.localMsgId) && Intrinsics.areEqual(this.createTime, aIChatMessage.createTime) && Intrinsics.areEqual(this.tokens, aIChatMessage.tokens) && Intrinsics.areEqual(this.attachments, aIChatMessage.attachments) && Intrinsics.areEqual(this.cardList, aIChatMessage.cardList) && Intrinsics.areEqual(this.components, aIChatMessage.components) && Intrinsics.areEqual(this.viewComponents, aIChatMessage.viewComponents) && Intrinsics.areEqual(this.isRetry, aIChatMessage.isRetry) && Intrinsics.areEqual(this.isRendered, aIChatMessage.isRendered) && Intrinsics.areEqual(this.extraInfo, aIChatMessage.extraInfo) && Intrinsics.areEqual(this.followUpQuestions, aIChatMessage.followUpQuestions) && this.isStopped == aIChatMessage.isStopped;
    }

    @NotNull
    public String toString() {
        return "AIChatMessage(conversationId=" + this.conversationId + ", content=" + this.content + ", role=" + this.role + ", type=" + this.type + ", imageUrl=" + this.imageUrl + ", height=" + this.height + ", width=" + this.width + ", imageLocalPath=" + this.imageLocalPath + ", targetQuestion=" + this.targetQuestion + ", status=" + this.status + ", messageId=" + this.messageId + ", localMsgId=" + this.localMsgId + ", createTime=" + this.createTime + ", tokens=" + this.tokens + ", attachments=" + this.attachments + ", cardList=" + this.cardList + ", components=" + this.components + ", viewComponents=" + this.viewComponents + ", isRetry=" + this.isRetry + ", isRendered=" + this.isRendered + ", extraInfo=" + this.extraInfo + ", followUpQuestions=" + this.followUpQuestions + ", isStopped=" + this.isStopped + DinamicTokenizer.TokenRPR;
    }

    public AIChatMessage(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable Integer num, @Nullable Integer num2, @Nullable String str6, @Nullable AIChatMessage aIChatMessage, @Nullable MessageStatus messageStatus, @Nullable String str7, @Nullable String str8, @Nullable Long l, @Nullable Integer num3, @Nullable List<AttachmentInfo> list, @Nullable List<AICardViewComponent> list2, @Nullable List<AICardDataComponent> list3, @Nullable List<AICardViewComponent> list4, @Nullable Boolean bool, @Nullable Boolean bool2, @Nullable String str9, @Nullable List<String> list5, boolean z) {
        this.conversationId = str;
        this.content = str2;
        this.role = str3;
        this.type = str4;
        this.imageUrl = str5;
        this.height = num;
        this.width = num2;
        this.imageLocalPath = str6;
        this.targetQuestion = aIChatMessage;
        this.status = messageStatus;
        this.messageId = str7;
        this.localMsgId = str8;
        this.createTime = l;
        this.tokens = num3;
        this.attachments = list;
        this.cardList = list2;
        this.components = list3;
        this.viewComponents = list4;
        this.isRetry = bool;
        this.isRendered = bool2;
        this.extraInfo = str9;
        this.followUpQuestions = list5;
        this.isStopped = z;
    }

    @Nullable
    public final String getConversationId() {
        return this.conversationId;
    }

    public final void setConversationId(@Nullable String str) {
        this.conversationId = str;
    }

    @Nullable
    public final String getContent() {
        return this.content;
    }

    @Nullable
    public final String getRole() {
        return this.role;
    }

    public final void setRole(@Nullable String str) {
        this.role = str;
    }

    @Nullable
    public final String getType() {
        return this.type;
    }

    @Nullable
    public final String getImageUrl() {
        return this.imageUrl;
    }

    public final void setImageUrl(@Nullable String str) {
        this.imageUrl = str;
    }

    @Nullable
    public final Integer getHeight() {
        return this.height;
    }

    public final void setHeight(@Nullable Integer num) {
        this.height = num;
    }

    @Nullable
    public final Integer getWidth() {
        return this.width;
    }

    public final void setWidth(@Nullable Integer num) {
        this.width = num;
    }

    @Nullable
    public final String getImageLocalPath() {
        return this.imageLocalPath;
    }

    @Nullable
    public final AIChatMessage getTargetQuestion() {
        return this.targetQuestion;
    }

    public final void setTargetQuestion(@Nullable AIChatMessage aIChatMessage) {
        this.targetQuestion = aIChatMessage;
    }

    public /* synthetic */ AIChatMessage(String str, String str2, String str3, String str4, String str5, Integer num, Integer num2, String str6, AIChatMessage aIChatMessage, MessageStatus messageStatus, String str7, String str8, Long l, Integer num3, List list, List list2, List list3, List list4, Boolean bool, Boolean bool2, String str9, List list5, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, (i & 16) != 0 ? null : str5, (i & 32) != 0 ? null : num, (i & 64) != 0 ? null : num2, (i & 128) != 0 ? null : str6, (i & 256) != 0 ? null : aIChatMessage, (i & 512) != 0 ? MessageStatus.THINKING : messageStatus, (i & 1024) != 0 ? null : str7, (i & 2048) != 0 ? null : str8, (i & 4096) != 0 ? null : l, (i & 8192) != 0 ? null : num3, (i & 16384) != 0 ? null : list, (32768 & i) != 0 ? null : list2, (65536 & i) != 0 ? null : list3, (131072 & i) != 0 ? null : list4, (262144 & i) != 0 ? Boolean.FALSE : bool, (524288 & i) != 0 ? Boolean.FALSE : bool2, (1048576 & i) != 0 ? null : str9, (2097152 & i) != 0 ? null : list5, (i & 4194304) != 0 ? false : z);
    }

    @Nullable
    public final MessageStatus getStatus() {
        return this.status;
    }

    public final void setStatus(@Nullable MessageStatus messageStatus) {
        this.status = messageStatus;
    }

    @Nullable
    public final String getMessageId() {
        return this.messageId;
    }

    @Nullable
    public final String getLocalMsgId() {
        return this.localMsgId;
    }

    public final void setLocalMsgId(@Nullable String str) {
        this.localMsgId = str;
    }

    @Nullable
    public final Long getCreateTime() {
        return this.createTime;
    }

    @Nullable
    public final Integer getTokens() {
        return this.tokens;
    }

    @Nullable
    public final List<AttachmentInfo> getAttachments() {
        return this.attachments;
    }

    @Nullable
    public final List<AICardViewComponent> getCardList() {
        return this.cardList;
    }

    public final void setCardList(@Nullable List<AICardViewComponent> list) {
        this.cardList = list;
    }

    @Nullable
    public final List<AICardDataComponent> getComponents() {
        return this.components;
    }

    @Nullable
    public final List<AICardViewComponent> getViewComponents() {
        return this.viewComponents;
    }

    public final void setViewComponents(@Nullable List<AICardViewComponent> list) {
        this.viewComponents = list;
    }

    @Nullable
    public final Boolean isRetry() {
        return this.isRetry;
    }

    public final void setRetry(@Nullable Boolean bool) {
        this.isRetry = bool;
    }

    @Nullable
    public final Boolean isRendered() {
        return this.isRendered;
    }

    public final void setRendered(@Nullable Boolean bool) {
        this.isRendered = bool;
    }

    @Nullable
    public final String getExtraInfo() {
        return this.extraInfo;
    }

    public final void setExtraInfo(@Nullable String str) {
        this.extraInfo = str;
    }

    @Nullable
    public final List<String> getFollowUpQuestions() {
        return this.followUpQuestions;
    }

    public final void setFollowUpQuestions(@Nullable List<String> list) {
        this.followUpQuestions = list;
    }

    public final boolean isStopped() {
        return this.isStopped;
    }

    public final void setStopped(boolean z) {
        this.isStopped = z;
    }

    public final boolean isQuestion() {
        return Intrinsics.areEqual(this.role, Role.USER.getValue());
    }

    public final boolean isAnswer() {
        return Intrinsics.areEqual(this.role, Role.ASSISTANT.getValue());
    }

    public final boolean isDone() {
        return this.status == MessageStatus.DONE;
    }

    public final boolean isFail() {
        return this.status == MessageStatus.FAIL;
    }

    public final boolean isThinking() {
        return this.status == MessageStatus.THINKING;
    }

    public final boolean isOutputting() {
        return this.status == MessageStatus.OUTPUTTING;
    }

    public final boolean hasImage() {
        String str;
        String str2 = this.imageUrl;
        return (str2 != null && str2.length() > 0) || ((str = this.imageLocalPath) != null && str.length() > 0);
    }

    public final void markResend() {
        this.isRetry = Boolean.TRUE;
        this.isRendered = Boolean.FALSE;
    }

    public int hashCode() {
        String str = this.localMsgId;
        return str != null ? str.hashCode() : super.hashCode();
    }
}
