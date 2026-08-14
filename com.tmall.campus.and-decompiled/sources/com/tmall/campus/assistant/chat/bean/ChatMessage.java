package com.tmall.campus.assistant.chat.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.alibaba.wireless.security.SecExceptionCode;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.util.AtomString;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ChatMessage.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 02\u00020\u0001:\u000201BO\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f¢\u0006\u0002\u0010\rJ\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u001d\u001a\u00020\tHÆ\u0003J\t\u0010\u001e\u001a\u00020\tHÆ\u0003J\t\u0010\u001f\u001a\u00020\fHÆ\u0003JU\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\fHÆ\u0001J\t\u0010!\u001a\u00020\tHÖ\u0001J\u0013\u0010\"\u001a\u00020#2\b\u0010$\u001a\u0004\u0018\u00010%HÖ\u0003J\u0006\u0010&\u001a\u00020#J\u0006\u0010'\u001a\u00020#J\t\u0010(\u001a\u00020\tHÖ\u0001J\u0006\u0010)\u001a\u00020#J\t\u0010*\u001a\u00020\u0005HÖ\u0001J\u0019\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u00020\tHÖ\u0001R\u0011\u0010\n\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0011R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018¨\u00062"}, m86443d2 = {"Lcom/tmall/campus/assistant/chat/bean/ChatMessage;", "Landroid/os/Parcelable;", "type", "Lcom/tmall/campus/assistant/chat/bean/ChatMessage$MessageType;", "text", "", "imagePath", "imageOssKey", "imageWidth", "", "imageHeight", "timestamp", "", "(Lcom/tmall/campus/assistant/chat/bean/ChatMessage$MessageType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IIJ)V", "getImageHeight", "()I", "getImageOssKey", "()Ljava/lang/String;", "getImagePath", "getImageWidth", "getText", "getTimestamp", "()J", "getType", "()Lcom/tmall/campus/assistant/chat/bean/ChatMessage$MessageType;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "describeContents", "equals", "", "other", "", "hasImage", "hasText", "hashCode", "isValid", AtomString.ATOM_toString, "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "Companion", "MessageType", "biz_assistant_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final /* data */ class ChatMessage implements Parcelable {
    private final int imageHeight;

    @Nullable
    private final String imageOssKey;

    @Nullable
    private final String imagePath;
    private final int imageWidth;

    @Nullable
    private final String text;
    private final long timestamp;

    @NotNull
    private final MessageType type;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final Parcelable.Creator<ChatMessage> CREATOR = new Creator();

    /* JADX INFO: compiled from: ChatMessage.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final class Creator implements Parcelable.Creator<ChatMessage> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @NotNull
        public final ChatMessage createFromParcel(@NotNull Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new ChatMessage(MessageType.valueOf(parcel.readString()), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt(), parcel.readInt(), parcel.readLong());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @NotNull
        public final ChatMessage[] newArray(int i) {
            return new ChatMessage[i];
        }
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final MessageType getType() {
        return this.type;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getText() {
        return this.text;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getImagePath() {
        return this.imagePath;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getImageOssKey() {
        return this.imageOssKey;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getImageWidth() {
        return this.imageWidth;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getImageHeight() {
        return this.imageHeight;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final long getTimestamp() {
        return this.timestamp;
    }

    @NotNull
    public final ChatMessage copy(@NotNull MessageType type, @Nullable String text, @Nullable String imagePath, @Nullable String imageOssKey, int imageWidth, int imageHeight, long timestamp) {
        Intrinsics.checkNotNullParameter(type, "type");
        return new ChatMessage(type, text, imagePath, imageOssKey, imageWidth, imageHeight, timestamp);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ChatMessage)) {
            return false;
        }
        ChatMessage chatMessage = (ChatMessage) other;
        return this.type == chatMessage.type && Intrinsics.areEqual(this.text, chatMessage.text) && Intrinsics.areEqual(this.imagePath, chatMessage.imagePath) && Intrinsics.areEqual(this.imageOssKey, chatMessage.imageOssKey) && this.imageWidth == chatMessage.imageWidth && this.imageHeight == chatMessage.imageHeight && this.timestamp == chatMessage.timestamp;
    }

    public int hashCode() {
        int iHashCode = this.type.hashCode() * 31;
        String str = this.text;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.imagePath;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.imageOssKey;
        return ((((((iHashCode3 + (str3 != null ? str3.hashCode() : 0)) * 31) + Integer.hashCode(this.imageWidth)) * 31) + Integer.hashCode(this.imageHeight)) * 31) + Long.hashCode(this.timestamp);
    }

    @NotNull
    public String toString() {
        return "ChatMessage(type=" + this.type + ", text=" + this.text + ", imagePath=" + this.imagePath + ", imageOssKey=" + this.imageOssKey + ", imageWidth=" + this.imageWidth + ", imageHeight=" + this.imageHeight + ", timestamp=" + this.timestamp + DinamicTokenizer.TokenRPR;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel parcel, int flags) {
        Intrinsics.checkNotNullParameter(parcel, "out");
        parcel.writeString(this.type.name());
        parcel.writeString(this.text);
        parcel.writeString(this.imagePath);
        parcel.writeString(this.imageOssKey);
        parcel.writeInt(this.imageWidth);
        parcel.writeInt(this.imageHeight);
        parcel.writeLong(this.timestamp);
    }

    public ChatMessage(@NotNull MessageType type, @Nullable String str, @Nullable String str2, @Nullable String str3, int i, int i2, long j) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.type = type;
        this.text = str;
        this.imagePath = str2;
        this.imageOssKey = str3;
        this.imageWidth = i;
        this.imageHeight = i2;
        this.timestamp = j;
    }

    @NotNull
    public final MessageType getType() {
        return this.type;
    }

    @Nullable
    public final String getText() {
        return this.text;
    }

    @Nullable
    public final String getImagePath() {
        return this.imagePath;
    }

    @Nullable
    public final String getImageOssKey() {
        return this.imageOssKey;
    }

    public final int getImageHeight() {
        return this.imageHeight;
    }

    public final int getImageWidth() {
        return this.imageWidth;
    }

    public /* synthetic */ ChatMessage(MessageType messageType, String str, String str2, String str3, int i, int i2, long j, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(messageType, (i3 & 2) != 0 ? null : str, (i3 & 4) != 0 ? null : str2, (i3 & 8) == 0 ? str3 : null, (i3 & 16) != 0 ? 0 : i, (i3 & 32) == 0 ? i2 : 0, (i3 & 64) != 0 ? System.currentTimeMillis() : j);
    }

    public final long getTimestamp() {
        return this.timestamp;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: ChatMessage.kt */
    @Metadata(m86442d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m86443d2 = {"Lcom/tmall/campus/assistant/chat/bean/ChatMessage$MessageType;", "", "(Ljava/lang/String;I)V", "TEXT", "IMAGE", "TEXT_WITH_IMAGE", "biz_assistant_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final class MessageType {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ MessageType[] $VALUES;
        public static final MessageType TEXT = new MessageType("TEXT", 0);
        public static final MessageType IMAGE = new MessageType("IMAGE", 1);
        public static final MessageType TEXT_WITH_IMAGE = new MessageType("TEXT_WITH_IMAGE", 2);

        private static final /* synthetic */ MessageType[] $values() {
            return new MessageType[]{TEXT, IMAGE, TEXT_WITH_IMAGE};
        }

        @NotNull
        public static EnumEntries<MessageType> getEntries() {
            return $ENTRIES;
        }

        public static MessageType valueOf(String str) {
            return (MessageType) Enum.valueOf(MessageType.class, str);
        }

        public static MessageType[] values() {
            return (MessageType[]) $VALUES.clone();
        }

        private MessageType(String str, int i) {
        }

        static {
            MessageType[] messageTypeArr$values = $values();
            $VALUES = messageTypeArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(messageTypeArr$values);
        }
    }

    public final boolean hasText() {
        String str = this.text;
        return !(str == null || StringsKt__StringsJVMKt.isBlank(str));
    }

    public final boolean hasImage() {
        String str = this.imagePath;
        return !(str == null || StringsKt__StringsJVMKt.isBlank(str));
    }

    public final boolean isValid() {
        return hasText() || hasImage();
    }

    /* JADX INFO: compiled from: ChatMessage.kt */
    @Metadata(m86442d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006J2\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\u00062\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b¨\u0006\r"}, m86443d2 = {"Lcom/tmall/campus/assistant/chat/bean/ChatMessage$Companion;", "", "()V", "createTextMessage", "Lcom/tmall/campus/assistant/chat/bean/ChatMessage;", "text", "", "createTextWithImageMessage", "imagePath", "ossKey", "imageWidth", "", "imageHeight", "biz_assistant_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Companion() {
        }

        @NotNull
        public final ChatMessage createTextMessage(@NotNull String text) {
            Intrinsics.checkNotNullParameter(text, "text");
            return new ChatMessage(MessageType.TEXT, text, null, null, 0, 0, 0L, SecExceptionCode.SEC_ERROR_INIT_LOW_VERSION_DATA, null);
        }

        @NotNull
        public final ChatMessage createTextWithImageMessage(@NotNull String text, @Nullable String imagePath, @Nullable String ossKey, int imageWidth, int imageHeight) {
            Intrinsics.checkNotNullParameter(text, "text");
            return new ChatMessage(MessageType.TEXT_WITH_IMAGE, text, imagePath, ossKey, imageWidth, imageHeight, 0L, 64, null);
        }
    }
}
