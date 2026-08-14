package com.tmall.campus.community.post.bean;

import androidx.annotation.Keep;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.util.AtomString;
import com.taobao.aranger.constant.Constants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: AIChunkResponse.kt */
/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(m86442d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001:\u0002\u001b\u001cB5\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0010\u0010\u0006\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\u0007¢\u0006\u0002\u0010\tJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0013\u0010\u0013\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\u0007HÆ\u0003JA\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\u0012\b\u0002\u0010\u0006\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u001b\u0010\u0006\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\r¨\u0006\u001d"}, m86443d2 = {"Lcom/tmall/campus/community/post/bean/AIChunkResponse;", "", "model", "", "created", Constants.PARAM_REPLY, "choices", "", "Lcom/tmall/campus/community/post/bean/AIChunkResponse$Choice;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getChoices", "()Ljava/util/List;", "getCreated", "()Ljava/lang/String;", "getModel", "getReply", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", AtomString.ATOM_toString, "Choice", "Message", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final /* data */ class AIChunkResponse {

    @Nullable
    private final List<Choice> choices;

    @Nullable
    private final String created;

    @Nullable
    private final String model;

    @Nullable
    private final String reply;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AIChunkResponse copy$default(AIChunkResponse aIChunkResponse, String str, String str2, String str3, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = aIChunkResponse.model;
        }
        if ((i & 2) != 0) {
            str2 = aIChunkResponse.created;
        }
        if ((i & 4) != 0) {
            str3 = aIChunkResponse.reply;
        }
        if ((i & 8) != 0) {
            list = aIChunkResponse.choices;
        }
        return aIChunkResponse.copy(str, str2, str3, list);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getModel() {
        return this.model;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getCreated() {
        return this.created;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getReply() {
        return this.reply;
    }

    @Nullable
    public final List<Choice> component4() {
        return this.choices;
    }

    @NotNull
    public final AIChunkResponse copy(@Nullable String model, @Nullable String created, @Nullable String reply, @Nullable List<Choice> choices) {
        return new AIChunkResponse(model, created, reply, choices);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AIChunkResponse)) {
            return false;
        }
        AIChunkResponse aIChunkResponse = (AIChunkResponse) other;
        return Intrinsics.areEqual(this.model, aIChunkResponse.model) && Intrinsics.areEqual(this.created, aIChunkResponse.created) && Intrinsics.areEqual(this.reply, aIChunkResponse.reply) && Intrinsics.areEqual(this.choices, aIChunkResponse.choices);
    }

    public int hashCode() {
        String str = this.model;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.created;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.reply;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        List<Choice> list = this.choices;
        return iHashCode3 + (list != null ? list.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "AIChunkResponse(model=" + this.model + ", created=" + this.created + ", reply=" + this.reply + ", choices=" + this.choices + DinamicTokenizer.TokenRPR;
    }

    public AIChunkResponse(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable List<Choice> list) {
        this.model = str;
        this.created = str2;
        this.reply = str3;
        this.choices = list;
    }

    @Nullable
    public final String getModel() {
        return this.model;
    }

    @Nullable
    public final String getCreated() {
        return this.created;
    }

    @Nullable
    public final String getReply() {
        return this.reply;
    }

    @Nullable
    public final List<Choice> getChoices() {
        return this.choices;
    }

    /* JADX INFO: compiled from: AIChunkResponse.kt */
    @Keep
    @Metadata(m86442d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0010\u0010\u0004\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u0005¢\u0006\u0002\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0013\u0010\r\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u0005HÆ\u0003J)\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0012\b\u0002\u0010\u0004\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u001b\u0010\u0004\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, m86443d2 = {"Lcom/tmall/campus/community/post/bean/AIChunkResponse$Choice;", "", "finish_reason", "", "messages", "", "Lcom/tmall/campus/community/post/bean/AIChunkResponse$Message;", "(Ljava/lang/String;Ljava/util/List;)V", "getFinish_reason", "()Ljava/lang/String;", "getMessages", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", AtomString.ATOM_toString, "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final /* data */ class Choice {

        @Nullable
        private final String finish_reason;

        @Nullable
        private final List<Message> messages;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Choice copy$default(Choice choice, String str, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                str = choice.finish_reason;
            }
            if ((i & 2) != 0) {
                list = choice.messages;
            }
            return choice.copy(str, list);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getFinish_reason() {
            return this.finish_reason;
        }

        @Nullable
        public final List<Message> component2() {
            return this.messages;
        }

        @NotNull
        public final Choice copy(@Nullable String finish_reason, @Nullable List<Message> messages) {
            return new Choice(finish_reason, messages);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Choice)) {
                return false;
            }
            Choice choice = (Choice) other;
            return Intrinsics.areEqual(this.finish_reason, choice.finish_reason) && Intrinsics.areEqual(this.messages, choice.messages);
        }

        public int hashCode() {
            String str = this.finish_reason;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            List<Message> list = this.messages;
            return iHashCode + (list != null ? list.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Choice(finish_reason=" + this.finish_reason + ", messages=" + this.messages + DinamicTokenizer.TokenRPR;
        }

        public Choice(@Nullable String str, @Nullable List<Message> list) {
            this.finish_reason = str;
            this.messages = list;
        }

        @Nullable
        public final String getFinish_reason() {
            return this.finish_reason;
        }

        @Nullable
        public final List<Message> getMessages() {
            return this.messages;
        }
    }

    /* JADX INFO: compiled from: AIChunkResponse.kt */
    @Keep
    @Metadata(m86442d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0006J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J-\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\b¨\u0006\u0015"}, m86443d2 = {"Lcom/tmall/campus/community/post/bean/AIChunkResponse$Message;", "", "sender_type", "", "sender_name", "text", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getSender_name", "()Ljava/lang/String;", "getSender_type", "getText", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", AtomString.ATOM_toString, "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final /* data */ class Message {

        @Nullable
        private final String sender_name;

        @Nullable
        private final String sender_type;

        @Nullable
        private final String text;

        public static /* synthetic */ Message copy$default(Message message, String str, String str2, String str3, int i, Object obj) {
            if ((i & 1) != 0) {
                str = message.sender_type;
            }
            if ((i & 2) != 0) {
                str2 = message.sender_name;
            }
            if ((i & 4) != 0) {
                str3 = message.text;
            }
            return message.copy(str, str2, str3);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getSender_type() {
            return this.sender_type;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getSender_name() {
            return this.sender_name;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getText() {
            return this.text;
        }

        @NotNull
        public final Message copy(@Nullable String sender_type, @Nullable String sender_name, @Nullable String text) {
            return new Message(sender_type, sender_name, text);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Message)) {
                return false;
            }
            Message message = (Message) other;
            return Intrinsics.areEqual(this.sender_type, message.sender_type) && Intrinsics.areEqual(this.sender_name, message.sender_name) && Intrinsics.areEqual(this.text, message.text);
        }

        public int hashCode() {
            String str = this.sender_type;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.sender_name;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.text;
            return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Message(sender_type=" + this.sender_type + ", sender_name=" + this.sender_name + ", text=" + this.text + DinamicTokenizer.TokenRPR;
        }

        public Message(@Nullable String str, @Nullable String str2, @Nullable String str3) {
            this.sender_type = str;
            this.sender_name = str2;
            this.text = str3;
        }

        @Nullable
        public final String getSender_type() {
            return this.sender_type;
        }

        @Nullable
        public final String getSender_name() {
            return this.sender_name;
        }

        @Nullable
        public final String getText() {
            return this.text;
        }
    }
}
