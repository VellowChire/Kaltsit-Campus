package com.tmall.campus.community.post.config;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.taobao.android.weex_framework.common.MUSConstants;
import com.tmall.campus.community.post.config.ConfigInfo;
import com.tmall.campus.p1499ui.bean.PostInfo;
import com.tmall.campus.utils.p1502kv.KVPreferences;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: PublishConfig.kt */
/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(m86442d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 /2\u00020\u0001:\u0002./B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010(\u001a\u00020\u000eHÖ\u0001J\u0019\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020\u000eHÖ\u0001R\u0011\u0010\u0005\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0013\u0010\t\u001a\u0004\u0018\u00010\n8F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\r\u001a\u00020\u000e8F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0011\u001a\u00020\u000e8F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0010R\u0011\u0010\u0013\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\bR\u0013\u0010\u0015\u001a\u0004\u0018\u00010\u00168F¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u0019\u001a\u00020\u00168F¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u0018R\u0013\u0010\u001b\u001a\u0004\u0018\u00010\u00168F¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u0018R\u0011\u0010\u001d\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b\u001e\u0010\bR\u0011\u0010\u001f\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b \u0010\bR\u0011\u0010!\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b\"\u0010\bR\u0019\u0010#\u001a\n\u0012\u0004\u0012\u00020%\u0018\u00010$8F¢\u0006\u0006\u001a\u0004\b&\u0010'¨\u00060"}, m86443d2 = {"Lcom/tmall/campus/community/post/config/PublishConfig;", "Landroid/os/Parcelable;", "configInfo", "Lcom/tmall/campus/community/post/config/ConfigInfo;", "(Lcom/tmall/campus/community/post/config/ConfigInfo;)V", "backToMainPage", "", "getBackToMainPage", "()Z", "linkTag", "Lcom/tmall/campus/ui/bean/PostInfo$LinkTag;", "getLinkTag", "()Lcom/tmall/campus/ui/bean/PostInfo$LinkTag;", "minContentNumber", "", "getMinContentNumber", "()I", "minPicSize", "getMinPicSize", "onlySameSchool", "getOnlySameSchool", MUSConstants.PLACE_HOLDER, "", "getPlaceholder", "()Ljava/lang/String;", "publisherTitle", "getPublisherTitle", "serverExtra", "getServerExtra", "supportAI", "getSupportAI", "supportSystemPost", "getSupportSystemPost", "sync", "getSync", "topicList", "", "Lcom/tmall/campus/community/post/config/ConfigInfo$TopicInfo;", "getTopicList", "()Ljava/util/List;", "describeContents", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "Builder", "Companion", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
@SourceDebugExtension({"SMAP\nPublishConfig.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PublishConfig.kt\ncom/tmall/campus/community/post/config/PublishConfig\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,178:1\n1#2:179\n*E\n"})
public final class PublishConfig implements Parcelable {
    public static final boolean DEFAULT_BACK_TO_MAIN_PAGE = false;
    public static final int DEFAULT_MIN_CONTENT_NUMBER = 5;
    public static final int DEFAULT_MIN_PIC_SIZE = 0;
    public static final boolean DEFAULT_ONLY_SAME_SCHOOL = true;

    @NotNull
    public static final String DEFAULT_PUBLISHER_TITLE = "";
    public static final boolean DEFAULT_SUPPORT_AI = true;
    public static final boolean DEFAULT_SUPPORT_SYSTEM_POST = true;
    public static final boolean DEFAULT_SYNC_MODE = false;

    @NotNull
    private final ConfigInfo configInfo;

    @NotNull
    public static final Parcelable.Creator<PublishConfig> CREATOR = new Creator();

    /* JADX INFO: compiled from: PublishConfig.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final class Creator implements Parcelable.Creator<PublishConfig> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @NotNull
        public final PublishConfig createFromParcel(@NotNull Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new PublishConfig(ConfigInfo.CREATOR.createFromParcel(parcel), null);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @NotNull
        public final PublishConfig[] newArray(int i) {
            return new PublishConfig[i];
        }
    }

    public /* synthetic */ PublishConfig(ConfigInfo configInfo, DefaultConstructorMarker defaultConstructorMarker) {
        this(configInfo);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel parcel, int flags) {
        Intrinsics.checkNotNullParameter(parcel, "out");
        this.configInfo.writeToParcel(parcel, flags);
    }

    private PublishConfig(ConfigInfo configInfo) {
        this.configInfo = configInfo;
    }

    public final boolean getSupportAI() {
        Boolean supportAI = this.configInfo.getSupportAI();
        if (supportAI != null) {
            return supportAI.booleanValue();
        }
        return true;
    }

    public final boolean getSupportSystemPost() {
        Boolean supportSystemPost = this.configInfo.getSupportSystemPost();
        if (supportSystemPost != null) {
            return supportSystemPost.booleanValue();
        }
        return true;
    }

    public final boolean getOnlySameSchool() {
        Boolean onlySameSchool = this.configInfo.getOnlySameSchool();
        if (onlySameSchool != null) {
            return onlySameSchool.booleanValue();
        }
        return true;
    }

    public final int getMinContentNumber() {
        Integer minContentNumber = this.configInfo.getMinContentNumber();
        if (minContentNumber != null) {
            if (minContentNumber.intValue() <= 0) {
                minContentNumber = null;
            }
            if (minContentNumber != null) {
                return minContentNumber.intValue();
            }
        }
        return 5;
    }

    @Nullable
    public final String getPlaceholder() {
        return this.configInfo.getPlaceholder();
    }

    public final int getMinPicSize() {
        Integer minPicSize = this.configInfo.getMinPicSize();
        if (minPicSize != null) {
            return minPicSize.intValue();
        }
        return 0;
    }

    @NotNull
    public final String getPublisherTitle() {
        String publisherTitle = this.configInfo.getPublisherTitle();
        return publisherTitle == null ? "" : publisherTitle;
    }

    @Nullable
    public final List<ConfigInfo.TopicInfo> getTopicList() {
        return this.configInfo.getTopicList();
    }

    @Nullable
    public final PostInfo.LinkTag getLinkTag() {
        return this.configInfo.getLinkTag();
    }

    public final boolean getSync() {
        Boolean sync = this.configInfo.getSync();
        if (sync != null) {
            return sync.booleanValue();
        }
        return false;
    }

    @Nullable
    public final String getServerExtra() {
        return this.configInfo.getServerExtra();
    }

    public final boolean getBackToMainPage() {
        Boolean backToMainPage = this.configInfo.getBackToMainPage();
        if (backToMainPage != null) {
            return backToMainPage.booleanValue();
        }
        return false;
    }

    /* JADX INFO: compiled from: PublishConfig.kt */
    @Metadata(m86442d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b&\u0010'J\u001d\u0010\u0005\u001a\u00020\u00002\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\t\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011R\u0018\u0010\b\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\b\u0010\u0012R\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0014R\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0014R\u0018\u0010\u0018\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0018\u0010\u001b\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u0019R\u0018\u0010\u001e\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001cR\u001e\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0018\u0010\"\u001a\u0004\u0018\u00010!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R\u0018\u0010$\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010\u0014R\u0018\u0010%\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010\u001cR\u0018\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010\u0014¨\u0006("}, m86443d2 = {"Lcom/tmall/campus/community/post/config/PublishConfig$Builder;", "", "", "Lcom/tmall/campus/community/post/config/ConfigInfo$TopicInfo;", "topics", "setTopicList", "(Ljava/util/List;)Lcom/tmall/campus/community/post/config/PublishConfig$Builder;", "Lcom/tmall/campus/community/post/config/ConfigInfo;", "configInfo", "setConfigInfo", "(Lcom/tmall/campus/community/post/config/ConfigInfo;)Lcom/tmall/campus/community/post/config/PublishConfig$Builder;", "", "backToMainPage", "setBackToMainPage", "(Z)Lcom/tmall/campus/community/post/config/PublishConfig$Builder;", "Lcom/tmall/campus/community/post/config/PublishConfig;", "build", "()Lcom/tmall/campus/community/post/config/PublishConfig;", "Lcom/tmall/campus/community/post/config/ConfigInfo;", "supportAI", "Ljava/lang/Boolean;", "supportSystemPost", "onlySameSchool", "", "minContentNumber", "Ljava/lang/Integer;", "", MUSConstants.PLACE_HOLDER, "Ljava/lang/String;", "minPicSize", "publisherTitle", "topicList", "Ljava/util/List;", "Lcom/tmall/campus/ui/bean/PostInfo$LinkTag;", "linkTag", "Lcom/tmall/campus/ui/bean/PostInfo$LinkTag;", "sync", "serverExtra", "<init>", "()V", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0})
    public static final class Builder {

        @Nullable
        public Boolean backToMainPage;

        @Nullable
        public ConfigInfo configInfo;

        @Nullable
        public PostInfo.LinkTag linkTag;

        @Nullable
        public Integer minContentNumber;

        @Nullable
        public Integer minPicSize;

        @Nullable
        public Boolean onlySameSchool;

        @Nullable
        public String placeholder;

        @Nullable
        public String publisherTitle;

        @Nullable
        public String serverExtra;

        @Nullable
        public Boolean supportAI;

        @Nullable
        public Boolean supportSystemPost;

        @Nullable
        public Boolean sync;

        @Nullable
        public List<ConfigInfo.TopicInfo> topicList;

        @NotNull
        public final Builder setTopicList(@Nullable List<ConfigInfo.TopicInfo> topics) {
            this.topicList = topics;
            return this;
        }

        @NotNull
        public final Builder setConfigInfo(@NotNull ConfigInfo configInfo) {
            Intrinsics.checkNotNullParameter(configInfo, "configInfo");
            this.configInfo = configInfo;
            KVPreferences.INSTANCE.put("ai_switch_publish_config", configInfo.getSupportAI());
            return this;
        }

        @NotNull
        public final Builder setBackToMainPage(boolean backToMainPage) {
            this.backToMainPage = Boolean.valueOf(backToMainPage);
            return this;
        }

        @NotNull
        public final PublishConfig build() {
            ConfigInfo configInfo = this.configInfo;
            DefaultConstructorMarker defaultConstructorMarker = null;
            if (configInfo != null) {
                return new PublishConfig(new ConfigInfo(configInfo.getSupportAI(), configInfo.getSupportSystemPost(), configInfo.getOnlySameSchool(), configInfo.getMinContentNumber(), configInfo.getPlaceholder(), configInfo.getMinPicSize(), configInfo.getPublisherTitle(), configInfo.getTopicList(), configInfo.getLinkTag(), configInfo.getSync(), configInfo.getServerExtra(), configInfo.getBackToMainPage()), defaultConstructorMarker);
            }
            return new PublishConfig(new ConfigInfo(this.supportAI, this.supportSystemPost, this.onlySameSchool, this.minContentNumber, this.placeholder, this.minPicSize, this.publisherTitle, this.topicList, this.linkTag, this.sync, this.serverExtra, this.backToMainPage), defaultConstructorMarker);
        }
    }
}
