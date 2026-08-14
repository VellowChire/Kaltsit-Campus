package com.tmall.campus.course;

import androidx.annotation.Keep;
import com.alibaba.fastjson.JSON;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_ability.page.WeexContainerFragment;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.configcenter.ConfigUtils;
import com.tmall.campus.configcenter.Configuration;
import com.tmall.campus.configcenter.IConfigListener;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: CourseOnlineConfigs.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001:\u0002\u0019\u001aB\t\b\u0002¢\u0006\u0004\b\u0018\u0010\u0004J\r\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0003\u0010\u0004J!\u0010\b\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u000f\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0010\u0010\u0004J\u000f\u0010\u0011\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0011\u0010\u0004R\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0016\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u001b"}, m86443d2 = {"Lcom/tmall/campus/course/CourseOnlineConfigs;", "Lcom/tmall/campus/configcenter/IConfigListener;", "", "init", "()V", "", WeexContainerFragment.KEY_CONFIG, "value", "onConfigChanged", "(Ljava/lang/String;Ljava/lang/String;)V", "Lcom/tmall/campus/course/CourseOnlineConfigs$CourseQuickLink;", "getCourseQuickLink", "()Lcom/tmall/campus/course/CourseOnlineConfigs$CourseQuickLink;", "getContactId", "()Ljava/lang/String;", "getMineTabBadge", "parseSwitch", "parseConfig", "Lcom/tmall/campus/course/CourseOnlineConfigs$OnlineConfig;", "onlineConfig", "Lcom/tmall/campus/course/CourseOnlineConfigs$OnlineConfig;", "", "courseSwitch", "Z", "<init>", "CourseQuickLink", "OnlineConfig", "biz_course_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public final class CourseOnlineConfigs implements IConfigListener {

    @NotNull
    public static final CourseOnlineConfigs INSTANCE = new CourseOnlineConfigs();
    public static boolean courseSwitch;

    @Nullable
    public static OnlineConfig onlineConfig;

    public final void init() {
        parseSwitch();
        parseConfig();
    }

    /* JADX INFO: compiled from: CourseOnlineConfigs.kt */
    @Keep
    @Metadata(m86442d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J1\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0007HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\n¨\u0006\u0019"}, m86443d2 = {"Lcom/tmall/campus/course/CourseOnlineConfigs$CourseQuickLink;", "", "title", "", RemoteMessageConst.Notification.ICON, "jumpUrl", "index", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V", "getIcon", "()Ljava/lang/String;", "getIndex", "()I", "getJumpUrl", "getTitle", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", AtomString.ATOM_toString, "biz_course_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final /* data */ class CourseQuickLink {

        @NotNull
        private final String icon;
        private final int index;

        @NotNull
        private final String jumpUrl;

        @NotNull
        private final String title;

        public static /* synthetic */ CourseQuickLink copy$default(CourseQuickLink courseQuickLink, String str, String str2, String str3, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = courseQuickLink.title;
            }
            if ((i2 & 2) != 0) {
                str2 = courseQuickLink.icon;
            }
            if ((i2 & 4) != 0) {
                str3 = courseQuickLink.jumpUrl;
            }
            if ((i2 & 8) != 0) {
                i = courseQuickLink.index;
            }
            return courseQuickLink.copy(str, str2, str3, i);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getIcon() {
            return this.icon;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getJumpUrl() {
            return this.jumpUrl;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final int getIndex() {
            return this.index;
        }

        @NotNull
        public final CourseQuickLink copy(@NotNull String title, @NotNull String icon, @NotNull String jumpUrl, int index) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(icon, "icon");
            Intrinsics.checkNotNullParameter(jumpUrl, "jumpUrl");
            return new CourseQuickLink(title, icon, jumpUrl, index);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CourseQuickLink)) {
                return false;
            }
            CourseQuickLink courseQuickLink = (CourseQuickLink) other;
            return Intrinsics.areEqual(this.title, courseQuickLink.title) && Intrinsics.areEqual(this.icon, courseQuickLink.icon) && Intrinsics.areEqual(this.jumpUrl, courseQuickLink.jumpUrl) && this.index == courseQuickLink.index;
        }

        public int hashCode() {
            return (((((this.title.hashCode() * 31) + this.icon.hashCode()) * 31) + this.jumpUrl.hashCode()) * 31) + Integer.hashCode(this.index);
        }

        @NotNull
        public String toString() {
            return "CourseQuickLink(title=" + this.title + ", icon=" + this.icon + ", jumpUrl=" + this.jumpUrl + ", index=" + this.index + DinamicTokenizer.TokenRPR;
        }

        public CourseQuickLink(@NotNull String title, @NotNull String icon, @NotNull String jumpUrl, int i) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(icon, "icon");
            Intrinsics.checkNotNullParameter(jumpUrl, "jumpUrl");
            this.title = title;
            this.icon = icon;
            this.jumpUrl = jumpUrl;
            this.index = i;
        }

        @NotNull
        public final String getIcon() {
            return this.icon;
        }

        public final int getIndex() {
            return this.index;
        }

        @NotNull
        public final String getJumpUrl() {
            return this.jumpUrl;
        }

        @NotNull
        public final String getTitle() {
            return this.title;
        }
    }

    /* JADX INFO: compiled from: CourseOnlineConfigs.kt */
    @Keep
    @Metadata(m86442d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0007J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J-\u0010\u0010\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0005HÖ\u0001R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\t¨\u0006\u0017"}, m86443d2 = {"Lcom/tmall/campus/course/CourseOnlineConfigs$OnlineConfig;", "", "courseQuickLink", "Lcom/tmall/campus/course/CourseOnlineConfigs$CourseQuickLink;", "mineTabBadge", "", "contactId", "(Lcom/tmall/campus/course/CourseOnlineConfigs$CourseQuickLink;Ljava/lang/String;Ljava/lang/String;)V", "getContactId", "()Ljava/lang/String;", "getCourseQuickLink", "()Lcom/tmall/campus/course/CourseOnlineConfigs$CourseQuickLink;", "getMineTabBadge", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", AtomString.ATOM_toString, "biz_course_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final /* data */ class OnlineConfig {

        @Nullable
        private final String contactId;

        @Nullable
        private final CourseQuickLink courseQuickLink;

        @Nullable
        private final String mineTabBadge;

        public static /* synthetic */ OnlineConfig copy$default(OnlineConfig onlineConfig, CourseQuickLink courseQuickLink, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                courseQuickLink = onlineConfig.courseQuickLink;
            }
            if ((i & 2) != 0) {
                str = onlineConfig.mineTabBadge;
            }
            if ((i & 4) != 0) {
                str2 = onlineConfig.contactId;
            }
            return onlineConfig.copy(courseQuickLink, str, str2);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final CourseQuickLink getCourseQuickLink() {
            return this.courseQuickLink;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getMineTabBadge() {
            return this.mineTabBadge;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getContactId() {
            return this.contactId;
        }

        @NotNull
        public final OnlineConfig copy(@Nullable CourseQuickLink courseQuickLink, @Nullable String mineTabBadge, @Nullable String contactId) {
            return new OnlineConfig(courseQuickLink, mineTabBadge, contactId);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OnlineConfig)) {
                return false;
            }
            OnlineConfig onlineConfig = (OnlineConfig) other;
            return Intrinsics.areEqual(this.courseQuickLink, onlineConfig.courseQuickLink) && Intrinsics.areEqual(this.mineTabBadge, onlineConfig.mineTabBadge) && Intrinsics.areEqual(this.contactId, onlineConfig.contactId);
        }

        public int hashCode() {
            CourseQuickLink courseQuickLink = this.courseQuickLink;
            int iHashCode = (courseQuickLink == null ? 0 : courseQuickLink.hashCode()) * 31;
            String str = this.mineTabBadge;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.contactId;
            return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "OnlineConfig(courseQuickLink=" + this.courseQuickLink + ", mineTabBadge=" + this.mineTabBadge + ", contactId=" + this.contactId + DinamicTokenizer.TokenRPR;
        }

        public OnlineConfig(@Nullable CourseQuickLink courseQuickLink, @Nullable String str, @Nullable String str2) {
            this.courseQuickLink = courseQuickLink;
            this.mineTabBadge = str;
            this.contactId = str2;
        }

        @Nullable
        public final String getContactId() {
            return this.contactId;
        }

        @Nullable
        public final CourseQuickLink getCourseQuickLink() {
            return this.courseQuickLink;
        }

        @Nullable
        public final String getMineTabBadge() {
            return this.mineTabBadge;
        }
    }

    @Override // com.tmall.campus.configcenter.IConfigListener
    public void onConfigChanged(@NotNull String config, @Nullable String value) {
        Intrinsics.checkNotNullParameter(config, "config");
        if (Intrinsics.areEqual(config, "course_config")) {
            onlineConfig = (OnlineConfig) JSON.parseObject(value, OnlineConfig.class);
        } else if (Intrinsics.areEqual(config, "course_config_enable")) {
            courseSwitch = ConfigUtils.readBoolConfig("course_config_enable", false);
        }
    }

    @Nullable
    public final CourseQuickLink getCourseQuickLink() {
        OnlineConfig onlineConfig2;
        if (!courseSwitch || (onlineConfig2 = onlineConfig) == null) {
            return null;
        }
        return onlineConfig2.getCourseQuickLink();
    }

    @Nullable
    public final String getContactId() {
        OnlineConfig onlineConfig2;
        if (!courseSwitch || (onlineConfig2 = onlineConfig) == null) {
            return null;
        }
        return onlineConfig2.getContactId();
    }

    @Nullable
    public final String getMineTabBadge() {
        OnlineConfig onlineConfig2;
        if (!courseSwitch || (onlineConfig2 = onlineConfig) == null) {
            return null;
        }
        return onlineConfig2.getMineTabBadge();
    }

    public final void parseSwitch() {
        try {
            courseSwitch = ConfigUtils.readBoolConfig("course_config_enable", false);
            Configuration.INSTANCE.observe("course_config_enable", this);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final void parseConfig() {
        try {
            onlineConfig = (OnlineConfig) JSON.parseObject(ConfigUtils.readStringConfig("course_config", ""), OnlineConfig.class);
            Configuration.INSTANCE.observe("course_config", this);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
