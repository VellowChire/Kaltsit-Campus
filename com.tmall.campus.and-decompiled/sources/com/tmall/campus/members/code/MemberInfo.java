package com.tmall.campus.members.code;

import androidx.annotation.Keep;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.util.AtomString;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: MemberInfo.kt */
/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(m86442d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001:\u0002*+BE\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\u0010\u0010\n\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\f\u0018\u00010\u000b¢\u0006\u0002\u0010\rJ\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0005HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\tHÆ\u0003J\u0013\u0010!\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\f\u0018\u00010\u000bHÆ\u0003JU\u0010\"\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\u0012\b\u0002\u0010\n\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\f\u0018\u00010\u000bHÆ\u0001J\u0013\u0010#\u001a\u00020$2\b\u0010%\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010&\u001a\u00020'HÖ\u0001J\u0006\u0010(\u001a\u00020$J\t\u0010)\u001a\u00020\u0003HÖ\u0001R\u001c\u0010\b\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0007\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0013\"\u0004\b\u0015\u0010\u0016R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0018R\u001b\u0010\n\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\f\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001b¨\u0006,"}, m86443d2 = {"Lcom/tmall/campus/members/code/MemberInfo;", "", "memberCode", "", "freshTime", "", "guidePic", "generateTime", "activityPic", "Lcom/tmall/campus/members/code/MemberInfo$ActivityPic;", "payChannelActivityList", "", "Lcom/tmall/campus/members/code/MemberInfo$PayChannelInfo;", "(Ljava/lang/String;JLjava/lang/String;JLcom/tmall/campus/members/code/MemberInfo$ActivityPic;Ljava/util/List;)V", "getActivityPic", "()Lcom/tmall/campus/members/code/MemberInfo$ActivityPic;", "setActivityPic", "(Lcom/tmall/campus/members/code/MemberInfo$ActivityPic;)V", "getFreshTime", "()J", "getGenerateTime", "setGenerateTime", "(J)V", "getGuidePic", "()Ljava/lang/String;", "getMemberCode", "getPayChannelActivityList", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "isExpire", AtomString.ATOM_toString, "ActivityPic", "PayChannelInfo", "biz_members_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final /* data */ class MemberInfo {

    @Nullable
    private ActivityPic activityPic;
    private final long freshTime;
    private long generateTime;

    @Nullable
    private final String guidePic;

    @Nullable
    private final String memberCode;

    @Nullable
    private final List<PayChannelInfo> payChannelActivityList;

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getMemberCode() {
        return this.memberCode;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final long getFreshTime() {
        return this.freshTime;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getGuidePic() {
        return this.guidePic;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final long getGenerateTime() {
        return this.generateTime;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final ActivityPic getActivityPic() {
        return this.activityPic;
    }

    @Nullable
    public final List<PayChannelInfo> component6() {
        return this.payChannelActivityList;
    }

    @NotNull
    public final MemberInfo copy(@Nullable String memberCode, long freshTime, @Nullable String guidePic, long generateTime, @Nullable ActivityPic activityPic, @Nullable List<PayChannelInfo> payChannelActivityList) {
        return new MemberInfo(memberCode, freshTime, guidePic, generateTime, activityPic, payChannelActivityList);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MemberInfo)) {
            return false;
        }
        MemberInfo memberInfo = (MemberInfo) other;
        return Intrinsics.areEqual(this.memberCode, memberInfo.memberCode) && this.freshTime == memberInfo.freshTime && Intrinsics.areEqual(this.guidePic, memberInfo.guidePic) && this.generateTime == memberInfo.generateTime && Intrinsics.areEqual(this.activityPic, memberInfo.activityPic) && Intrinsics.areEqual(this.payChannelActivityList, memberInfo.payChannelActivityList);
    }

    public int hashCode() {
        String str = this.memberCode;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + Long.hashCode(this.freshTime)) * 31;
        String str2 = this.guidePic;
        int iHashCode2 = (((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + Long.hashCode(this.generateTime)) * 31;
        ActivityPic activityPic = this.activityPic;
        int iHashCode3 = (iHashCode2 + (activityPic == null ? 0 : activityPic.hashCode())) * 31;
        List<PayChannelInfo> list = this.payChannelActivityList;
        return iHashCode3 + (list != null ? list.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "MemberInfo(memberCode=" + this.memberCode + ", freshTime=" + this.freshTime + ", guidePic=" + this.guidePic + ", generateTime=" + this.generateTime + ", activityPic=" + this.activityPic + ", payChannelActivityList=" + this.payChannelActivityList + DinamicTokenizer.TokenRPR;
    }

    public MemberInfo(@Nullable String str, long j, @Nullable String str2, long j2, @Nullable ActivityPic activityPic, @Nullable List<PayChannelInfo> list) {
        this.memberCode = str;
        this.freshTime = j;
        this.guidePic = str2;
        this.generateTime = j2;
        this.activityPic = activityPic;
        this.payChannelActivityList = list;
    }

    @Nullable
    public final String getMemberCode() {
        return this.memberCode;
    }

    public final long getFreshTime() {
        return this.freshTime;
    }

    @Nullable
    public final String getGuidePic() {
        return this.guidePic;
    }

    public final long getGenerateTime() {
        return this.generateTime;
    }

    public final void setGenerateTime(long j) {
        this.generateTime = j;
    }

    @Nullable
    public final ActivityPic getActivityPic() {
        return this.activityPic;
    }

    public final void setActivityPic(@Nullable ActivityPic activityPic) {
        this.activityPic = activityPic;
    }

    @Nullable
    public final List<PayChannelInfo> getPayChannelActivityList() {
        return this.payChannelActivityList;
    }

    public final boolean isExpire() {
        return this.generateTime + this.freshTime < System.currentTimeMillis();
    }

    /* JADX INFO: compiled from: MemberInfo.kt */
    @Keep
    @Metadata(m86442d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0007J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\tJ\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\tJ2\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u0012J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\r\u0010\t¨\u0006\u0018"}, m86443d2 = {"Lcom/tmall/campus/members/code/MemberInfo$ActivityPic;", "", "url", "", "width", "", "height", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;)V", "getHeight", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getUrl", "()Ljava/lang/String;", "getWidth", "component1", "component2", "component3", "copy", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;)Lcom/tmall/campus/members/code/MemberInfo$ActivityPic;", "equals", "", "other", "hashCode", AtomString.ATOM_toString, "biz_members_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final /* data */ class ActivityPic {

        @Nullable
        private final Integer height;

        @Nullable
        private final String url;

        @Nullable
        private final Integer width;

        public static /* synthetic */ ActivityPic copy$default(ActivityPic activityPic, String str, Integer num, Integer num2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = activityPic.url;
            }
            if ((i & 2) != 0) {
                num = activityPic.width;
            }
            if ((i & 4) != 0) {
                num2 = activityPic.height;
            }
            return activityPic.copy(str, num, num2);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getUrl() {
            return this.url;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final Integer getWidth() {
            return this.width;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final Integer getHeight() {
            return this.height;
        }

        @NotNull
        public final ActivityPic copy(@Nullable String url, @Nullable Integer width, @Nullable Integer height) {
            return new ActivityPic(url, width, height);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ActivityPic)) {
                return false;
            }
            ActivityPic activityPic = (ActivityPic) other;
            return Intrinsics.areEqual(this.url, activityPic.url) && Intrinsics.areEqual(this.width, activityPic.width) && Intrinsics.areEqual(this.height, activityPic.height);
        }

        public int hashCode() {
            String str = this.url;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            Integer num = this.width;
            int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
            Integer num2 = this.height;
            return iHashCode2 + (num2 != null ? num2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "ActivityPic(url=" + this.url + ", width=" + this.width + ", height=" + this.height + DinamicTokenizer.TokenRPR;
        }

        public ActivityPic(@Nullable String str, @Nullable Integer num, @Nullable Integer num2) {
            this.url = str;
            this.width = num;
            this.height = num2;
        }

        @Nullable
        public final String getUrl() {
            return this.url;
        }

        @Nullable
        public final Integer getWidth() {
            return this.width;
        }

        @Nullable
        public final Integer getHeight() {
            return this.height;
        }
    }

    /* JADX INFO: compiled from: MemberInfo.kt */
    @Keep
    @Metadata(m86442d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BA\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\tJ\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003JQ\u0010\u0017\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000b¨\u0006\u001e"}, m86443d2 = {"Lcom/tmall/campus/members/code/MemberInfo$PayChannelInfo;", "", RemoteMessageConst.Notification.ICON, "", "name", "desc", "jumpFailTip", "jumpUrl", "jumpTip", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getDesc", "()Ljava/lang/String;", "getIcon", "getJumpFailTip", "getJumpTip", "getJumpUrl", "getName", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", AtomString.ATOM_toString, "biz_members_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final /* data */ class PayChannelInfo {

        @Nullable
        private final String desc;

        @Nullable
        private final String icon;

        @Nullable
        private final String jumpFailTip;

        @Nullable
        private final String jumpTip;

        @Nullable
        private final String jumpUrl;

        @Nullable
        private final String name;

        public static /* synthetic */ PayChannelInfo copy$default(PayChannelInfo payChannelInfo, String str, String str2, String str3, String str4, String str5, String str6, int i, Object obj) {
            if ((i & 1) != 0) {
                str = payChannelInfo.icon;
            }
            if ((i & 2) != 0) {
                str2 = payChannelInfo.name;
            }
            String str7 = str2;
            if ((i & 4) != 0) {
                str3 = payChannelInfo.desc;
            }
            String str8 = str3;
            if ((i & 8) != 0) {
                str4 = payChannelInfo.jumpFailTip;
            }
            String str9 = str4;
            if ((i & 16) != 0) {
                str5 = payChannelInfo.jumpUrl;
            }
            String str10 = str5;
            if ((i & 32) != 0) {
                str6 = payChannelInfo.jumpTip;
            }
            return payChannelInfo.copy(str, str7, str8, str9, str10, str6);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getIcon() {
            return this.icon;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getName() {
            return this.name;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getDesc() {
            return this.desc;
        }

        @Nullable
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getJumpFailTip() {
            return this.jumpFailTip;
        }

        @Nullable
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getJumpUrl() {
            return this.jumpUrl;
        }

        @Nullable
        /* JADX INFO: renamed from: component6, reason: from getter */
        public final String getJumpTip() {
            return this.jumpTip;
        }

        @NotNull
        public final PayChannelInfo copy(@Nullable String icon, @Nullable String name, @Nullable String desc, @Nullable String jumpFailTip, @Nullable String jumpUrl, @Nullable String jumpTip) {
            return new PayChannelInfo(icon, name, desc, jumpFailTip, jumpUrl, jumpTip);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PayChannelInfo)) {
                return false;
            }
            PayChannelInfo payChannelInfo = (PayChannelInfo) other;
            return Intrinsics.areEqual(this.icon, payChannelInfo.icon) && Intrinsics.areEqual(this.name, payChannelInfo.name) && Intrinsics.areEqual(this.desc, payChannelInfo.desc) && Intrinsics.areEqual(this.jumpFailTip, payChannelInfo.jumpFailTip) && Intrinsics.areEqual(this.jumpUrl, payChannelInfo.jumpUrl) && Intrinsics.areEqual(this.jumpTip, payChannelInfo.jumpTip);
        }

        public int hashCode() {
            String str = this.icon;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.name;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.desc;
            int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.jumpFailTip;
            int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
            String str5 = this.jumpUrl;
            int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
            String str6 = this.jumpTip;
            return iHashCode5 + (str6 != null ? str6.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "PayChannelInfo(icon=" + this.icon + ", name=" + this.name + ", desc=" + this.desc + ", jumpFailTip=" + this.jumpFailTip + ", jumpUrl=" + this.jumpUrl + ", jumpTip=" + this.jumpTip + DinamicTokenizer.TokenRPR;
        }

        public PayChannelInfo(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6) {
            this.icon = str;
            this.name = str2;
            this.desc = str3;
            this.jumpFailTip = str4;
            this.jumpUrl = str5;
            this.jumpTip = str6;
        }

        @Nullable
        public final String getIcon() {
            return this.icon;
        }

        @Nullable
        public final String getName() {
            return this.name;
        }

        @Nullable
        public final String getDesc() {
            return this.desc;
        }

        @Nullable
        public final String getJumpFailTip() {
            return this.jumpFailTip;
        }

        @Nullable
        public final String getJumpUrl() {
            return this.jumpUrl;
        }

        @Nullable
        public final String getJumpTip() {
            return this.jumpTip;
        }
    }
}
