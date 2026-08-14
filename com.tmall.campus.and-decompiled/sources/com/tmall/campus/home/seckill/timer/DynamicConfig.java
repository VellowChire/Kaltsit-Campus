package com.tmall.campus.home.seckill.timer;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: DynamicConfig.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b*\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001:\u0002FGB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\bD\u0010ER\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0013\u0010\b\u001a\u0004\u0018\u00010\u00058F¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\f\u001a\u0004\u0018\u00010\t8F¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u000e\u001a\u0004\u0018\u00010\r8F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u00058F¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0007R\u0013\u0010\u0013\u001a\u0004\u0018\u00010\t8F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u000bR\u0013\u0010\u0014\u001a\u0004\u0018\u00010\r8F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u000fR\u0013\u0010\u0018\u001a\u0004\u0018\u00010\u00158F¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\u001a\u001a\u0004\u0018\u00010\u00158F¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u0017R\u0013\u0010\u001c\u001a\u0004\u0018\u00010\u00158F¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u0017R\u0013\u0010\u001e\u001a\u0004\u0018\u00010\u00158F¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u0017R\u0013\u0010 \u001a\u0004\u0018\u00010\u00158F¢\u0006\u0006\u001a\u0004\b\u001f\u0010\u0017R\u0013\u0010\"\u001a\u0004\u0018\u00010\u00158F¢\u0006\u0006\u001a\u0004\b!\u0010\u0017R\u0013\u0010$\u001a\u0004\u0018\u00010\t8F¢\u0006\u0006\u001a\u0004\b#\u0010\u000bR\u0013\u0010&\u001a\u0004\u0018\u00010\u00058F¢\u0006\u0006\u001a\u0004\b%\u0010\u0007R\u0013\u0010(\u001a\u0004\u0018\u00010\u00058F¢\u0006\u0006\u001a\u0004\b'\u0010\u0007R\u0013\u0010*\u001a\u0004\u0018\u00010\u00058F¢\u0006\u0006\u001a\u0004\b)\u0010\u0007R\u0013\u0010,\u001a\u0004\u0018\u00010\u00058F¢\u0006\u0006\u001a\u0004\b+\u0010\u0007R\u0013\u0010.\u001a\u0004\u0018\u00010\u00058F¢\u0006\u0006\u001a\u0004\b-\u0010\u0007R\u0013\u00100\u001a\u0004\u0018\u00010\u00058F¢\u0006\u0006\u001a\u0004\b/\u0010\u0007R\u0013\u00102\u001a\u0004\u0018\u00010\u00058F¢\u0006\u0006\u001a\u0004\b1\u0010\u0007R\u0013\u00104\u001a\u0004\u0018\u00010\u00058F¢\u0006\u0006\u001a\u0004\b3\u0010\u0007R\u0013\u00106\u001a\u0004\u0018\u00010\u00058F¢\u0006\u0006\u001a\u0004\b5\u0010\u0007R\u0013\u00108\u001a\u0004\u0018\u00010\u00058F¢\u0006\u0006\u001a\u0004\b7\u0010\u0007R\u0011\u00109\u001a\u00020\r8F¢\u0006\u0006\u001a\u0004\b9\u0010:R\u0013\u0010;\u001a\u0004\u0018\u00010\r8F¢\u0006\u0006\u001a\u0004\b;\u0010\u000fR\u0013\u0010<\u001a\u0004\u0018\u00010\r8F¢\u0006\u0006\u001a\u0004\b<\u0010\u000fR\u0013\u0010=\u001a\u0004\u0018\u00010\r8F¢\u0006\u0006\u001a\u0004\b=\u0010\u000fR\u0013\u0010>\u001a\u0004\u0018\u00010\r8F¢\u0006\u0006\u001a\u0004\b>\u0010\u000fR\u0013\u0010?\u001a\u0004\u0018\u00010\r8F¢\u0006\u0006\u001a\u0004\b?\u0010\u000fR\u0013\u0010C\u001a\u0004\u0018\u00010@8F¢\u0006\u0006\u001a\u0004\bA\u0010B¨\u0006H"}, m86443d2 = {"Lcom/tmall/campus/home/seckill/timer/DynamicConfig;", "", "Lcom/tmall/campus/home/seckill/timer/DynamicConfig$Builder;", "mBuilder", "Lcom/tmall/campus/home/seckill/timer/DynamicConfig$Builder;", "", "getTimeTextSize", "()Ljava/lang/Float;", "timeTextSize", "", "getTimeTextColor", "()Ljava/lang/Integer;", "timeTextColor", "", "isTimeTextBold", "()Ljava/lang/Boolean;", "getSuffixTextSize", "suffixTextSize", "getSuffixTextColor", "suffixTextColor", "isSuffixTimeTextBold", "", "getSuffix", "()Ljava/lang/String;", "suffix", "getSuffixDay", "suffixDay", "getSuffixHour", "suffixHour", "getSuffixMinute", "suffixMinute", "getSuffixSecond", "suffixSecond", "getSuffixMillisecond", "suffixMillisecond", "getSuffixGravity", "suffixGravity", "getSuffixLRMargin", "suffixLRMargin", "getSuffixDayLeftMargin", "suffixDayLeftMargin", "getSuffixDayRightMargin", "suffixDayRightMargin", "getSuffixHourLeftMargin", "suffixHourLeftMargin", "getSuffixHourRightMargin", "suffixHourRightMargin", "getSuffixMinuteLeftMargin", "suffixMinuteLeftMargin", "getSuffixMinuteRightMargin", "suffixMinuteRightMargin", "getSuffixSecondLeftMargin", "suffixSecondLeftMargin", "getSuffixSecondRightMargin", "suffixSecondRightMargin", "getSuffixMillisecondLeftMargin", "suffixMillisecondLeftMargin", "isConvertDaysToHours", "()Z", "isShowDay", "isShowHour", "isShowMinute", "isShowSecond", "isShowMillisecond", "Lcom/tmall/campus/home/seckill/timer/DynamicConfig$BackgroundInfo;", "getBackgroundInfo", "()Lcom/tmall/campus/home/seckill/timer/DynamicConfig$BackgroundInfo;", "backgroundInfo", "<init>", "(Lcom/tmall/campus/home/seckill/timer/DynamicConfig$Builder;)V", "BackgroundInfo", "Builder", "biz_home_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public final class DynamicConfig {

    @NotNull
    public final Builder mBuilder;

    /* JADX INFO: compiled from: DynamicConfig.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m86443d2 = {"Lcom/tmall/campus/home/seckill/timer/DynamicConfig$BackgroundInfo;", "", "biz_home_release"}, m86444k = 1, m86445mv = {1, 9, 0})
    public static final class BackgroundInfo {
    }

    public /* synthetic */ DynamicConfig(Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
        this(builder);
    }

    public DynamicConfig(Builder builder) {
        this.mBuilder = builder;
    }

    @Nullable
    public final Float getTimeTextSize() {
        return this.mBuilder.getTimeTextSize();
    }

    @Nullable
    public final Integer getTimeTextColor() {
        return this.mBuilder.getTimeTextColor();
    }

    @Nullable
    public final Boolean isTimeTextBold() {
        return this.mBuilder.getIsTimeTextBold();
    }

    @Nullable
    public final Float getSuffixTextSize() {
        return this.mBuilder.getSuffixTextSize();
    }

    @Nullable
    public final Integer getSuffixTextColor() {
        return this.mBuilder.getSuffixTextColor();
    }

    @Nullable
    public final Boolean isSuffixTimeTextBold() {
        return this.mBuilder.getIsSuffixTimeTextBold();
    }

    @Nullable
    public final String getSuffix() {
        return this.mBuilder.getSuffix();
    }

    @Nullable
    public final String getSuffixDay() {
        return this.mBuilder.getSuffixDay();
    }

    @Nullable
    public final String getSuffixHour() {
        return this.mBuilder.getSuffixHour();
    }

    @Nullable
    public final String getSuffixMinute() {
        return this.mBuilder.getSuffixMinute();
    }

    @Nullable
    public final String getSuffixSecond() {
        return this.mBuilder.getSuffixSecond();
    }

    @Nullable
    public final String getSuffixMillisecond() {
        return this.mBuilder.getSuffixMillisecond();
    }

    @Nullable
    public final Integer getSuffixGravity() {
        return this.mBuilder.getSuffixGravity();
    }

    @Nullable
    public final Float getSuffixLRMargin() {
        return this.mBuilder.getSuffixLRMargin();
    }

    @Nullable
    public final Float getSuffixDayLeftMargin() {
        return this.mBuilder.getSuffixDayLeftMargin();
    }

    @Nullable
    public final Float getSuffixDayRightMargin() {
        return this.mBuilder.getSuffixDayRightMargin();
    }

    @Nullable
    public final Float getSuffixHourLeftMargin() {
        return this.mBuilder.getSuffixHourLeftMargin();
    }

    @Nullable
    public final Float getSuffixHourRightMargin() {
        return this.mBuilder.getSuffixHourRightMargin();
    }

    @Nullable
    public final Float getSuffixMinuteLeftMargin() {
        return this.mBuilder.getSuffixMinuteLeftMargin();
    }

    @Nullable
    public final Float getSuffixMinuteRightMargin() {
        return this.mBuilder.getSuffixMinuteRightMargin();
    }

    @Nullable
    public final Float getSuffixSecondLeftMargin() {
        return this.mBuilder.getSuffixSecondLeftMargin();
    }

    @Nullable
    public final Float getSuffixSecondRightMargin() {
        return this.mBuilder.getSuffixSecondRightMargin();
    }

    @Nullable
    public final Float getSuffixMillisecondLeftMargin() {
        return this.mBuilder.getSuffixMillisecondLeftMargin();
    }

    public final boolean isConvertDaysToHours() {
        return this.mBuilder.getIsConvertDaysToHours();
    }

    @Nullable
    public final Boolean isShowDay() {
        return this.mBuilder.getIsShowDay();
    }

    @Nullable
    public final Boolean isShowHour() {
        return this.mBuilder.getIsShowHour();
    }

    @Nullable
    public final Boolean isShowMinute() {
        return this.mBuilder.getIsShowMinute();
    }

    @Nullable
    public final Boolean isShowSecond() {
        return this.mBuilder.getIsShowSecond();
    }

    @Nullable
    public final Boolean isShowMillisecond() {
        return this.mBuilder.getIsShowMillisecond();
    }

    @Nullable
    public final BackgroundInfo getBackgroundInfo() {
        this.mBuilder.getBackgroundInfo();
        return null;
    }

    /* JADX INFO: compiled from: DynamicConfig.kt */
    @Metadata(m86442d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u001f\n\u0002\u0010\u000e\n\u0002\b3\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\bq\u0010\u0004J\u000f\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\r\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R$\u0010\t\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR$\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R$\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\u0019\"\u0004\b\u001a\u0010\u001bR$\u0010\u001c\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\n\u001a\u0004\b\u001d\u0010\f\"\u0004\b\u001e\u0010\u000eR$\u0010\u001f\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010\u0011\u001a\u0004\b \u0010\u0013\"\u0004\b!\u0010\u0015R$\u0010\"\u001a\u0004\u0018\u00010\u00168\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\"\u0010\u0018\u001a\u0004\b\"\u0010\u0019\"\u0004\b#\u0010\u001bR$\u0010$\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b$\u0010\u0011\u001a\u0004\b%\u0010\u0013\"\u0004\b&\u0010\u0015R$\u0010'\u001a\u0004\u0018\u00010\u00168\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b'\u0010\u0018\u001a\u0004\b'\u0010\u0019\"\u0004\b(\u0010\u001bR$\u0010)\u001a\u0004\u0018\u00010\u00168\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b)\u0010\u0018\u001a\u0004\b)\u0010\u0019\"\u0004\b*\u0010\u001bR$\u0010+\u001a\u0004\u0018\u00010\u00168\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b+\u0010\u0018\u001a\u0004\b+\u0010\u0019\"\u0004\b,\u0010\u001bR$\u0010-\u001a\u0004\u0018\u00010\u00168\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b-\u0010\u0018\u001a\u0004\b-\u0010\u0019\"\u0004\b.\u0010\u001bR$\u0010/\u001a\u0004\u0018\u00010\u00168\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b/\u0010\u0018\u001a\u0004\b/\u0010\u0019\"\u0004\b0\u0010\u001bR\"\u00101\u001a\u00020\u00168\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b1\u00102\u001a\u0004\b1\u00103\"\u0004\b4\u00105R$\u00107\u001a\u0004\u0018\u0001068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b7\u00108\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R$\u0010=\u001a\u0004\u0018\u0001068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b=\u00108\u001a\u0004\b>\u0010:\"\u0004\b?\u0010<R$\u0010@\u001a\u0004\u0018\u0001068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b@\u00108\u001a\u0004\bA\u0010:\"\u0004\bB\u0010<R$\u0010C\u001a\u0004\u0018\u0001068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bC\u00108\u001a\u0004\bD\u0010:\"\u0004\bE\u0010<R$\u0010F\u001a\u0004\u0018\u0001068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bF\u00108\u001a\u0004\bG\u0010:\"\u0004\bH\u0010<R$\u0010I\u001a\u0004\u0018\u0001068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bI\u00108\u001a\u0004\bJ\u0010:\"\u0004\bK\u0010<R$\u0010L\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bL\u0010\n\u001a\u0004\bM\u0010\f\"\u0004\bN\u0010\u000eR$\u0010O\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bO\u0010\n\u001a\u0004\bP\u0010\f\"\u0004\bQ\u0010\u000eR$\u0010R\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bR\u0010\n\u001a\u0004\bS\u0010\f\"\u0004\bT\u0010\u000eR$\u0010U\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bU\u0010\n\u001a\u0004\bV\u0010\f\"\u0004\bW\u0010\u000eR$\u0010X\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bX\u0010\n\u001a\u0004\bY\u0010\f\"\u0004\bZ\u0010\u000eR$\u0010[\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b[\u0010\n\u001a\u0004\b\\\u0010\f\"\u0004\b]\u0010\u000eR$\u0010^\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b^\u0010\n\u001a\u0004\b_\u0010\f\"\u0004\b`\u0010\u000eR$\u0010a\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\ba\u0010\n\u001a\u0004\bb\u0010\f\"\u0004\bc\u0010\u000eR$\u0010d\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bd\u0010\n\u001a\u0004\be\u0010\f\"\u0004\bf\u0010\u000eR$\u0010g\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bg\u0010\n\u001a\u0004\bh\u0010\f\"\u0004\bi\u0010\u000eR$\u0010k\u001a\u0004\u0018\u00010j8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bk\u0010l\u001a\u0004\bm\u0010n\"\u0004\bo\u0010p¨\u0006r"}, m86443d2 = {"Lcom/tmall/campus/home/seckill/timer/DynamicConfig$Builder;", "", "", "checkData", "()V", "Lcom/tmall/campus/home/seckill/timer/DynamicConfig;", "build", "()Lcom/tmall/campus/home/seckill/timer/DynamicConfig;", "", "timeTextSize", "Ljava/lang/Float;", "getTimeTextSize", "()Ljava/lang/Float;", "setTimeTextSize", "(Ljava/lang/Float;)V", "", "timeTextColor", "Ljava/lang/Integer;", "getTimeTextColor", "()Ljava/lang/Integer;", "setTimeTextColor", "(Ljava/lang/Integer;)V", "", "isTimeTextBold", "Ljava/lang/Boolean;", "()Ljava/lang/Boolean;", "setTimeTextBold", "(Ljava/lang/Boolean;)V", "suffixTextSize", "getSuffixTextSize", "setSuffixTextSize", "suffixTextColor", "getSuffixTextColor", "setSuffixTextColor", "isSuffixTimeTextBold", "setSuffixTimeTextBold", "suffixGravity", "getSuffixGravity", "setSuffixGravity", "isShowDay", "setShowDay", "isShowHour", "setShowHour", "isShowMinute", "setShowMinute", "isShowSecond", "setShowSecond", "isShowMillisecond", "setShowMillisecond", "isConvertDaysToHours", "Z", "()Z", "setConvertDaysToHours", "(Z)V", "", "suffix", "Ljava/lang/String;", "getSuffix", "()Ljava/lang/String;", "setSuffix", "(Ljava/lang/String;)V", "suffixDay", "getSuffixDay", "setSuffixDay", "suffixHour", "getSuffixHour", "setSuffixHour", "suffixMinute", "getSuffixMinute", "setSuffixMinute", "suffixSecond", "getSuffixSecond", "setSuffixSecond", "suffixMillisecond", "getSuffixMillisecond", "setSuffixMillisecond", "suffixLRMargin", "getSuffixLRMargin", "setSuffixLRMargin", "suffixDayLeftMargin", "getSuffixDayLeftMargin", "setSuffixDayLeftMargin", "suffixDayRightMargin", "getSuffixDayRightMargin", "setSuffixDayRightMargin", "suffixSecondLeftMargin", "getSuffixSecondLeftMargin", "setSuffixSecondLeftMargin", "suffixSecondRightMargin", "getSuffixSecondRightMargin", "setSuffixSecondRightMargin", "suffixHourLeftMargin", "getSuffixHourLeftMargin", "setSuffixHourLeftMargin", "suffixHourRightMargin", "getSuffixHourRightMargin", "setSuffixHourRightMargin", "suffixMinuteLeftMargin", "getSuffixMinuteLeftMargin", "setSuffixMinuteLeftMargin", "suffixMinuteRightMargin", "getSuffixMinuteRightMargin", "setSuffixMinuteRightMargin", "suffixMillisecondLeftMargin", "getSuffixMillisecondLeftMargin", "setSuffixMillisecondLeftMargin", "Lcom/tmall/campus/home/seckill/timer/DynamicConfig$BackgroundInfo;", "backgroundInfo", "Lcom/tmall/campus/home/seckill/timer/DynamicConfig$BackgroundInfo;", "getBackgroundInfo", "()Lcom/tmall/campus/home/seckill/timer/DynamicConfig$BackgroundInfo;", "setBackgroundInfo", "(Lcom/tmall/campus/home/seckill/timer/DynamicConfig$BackgroundInfo;)V", "<init>", "biz_home_release"}, m86444k = 1, m86445mv = {1, 9, 0})
    public static final class Builder {
        public boolean isConvertDaysToHours;

        @Nullable
        public Boolean isShowDay;

        @Nullable
        public Boolean isShowHour;

        @Nullable
        public Boolean isShowMillisecond;

        @Nullable
        public Boolean isShowMinute;

        @Nullable
        public Boolean isShowSecond;

        @Nullable
        public Boolean isSuffixTimeTextBold;

        @Nullable
        public Boolean isTimeTextBold;

        @Nullable
        public String suffix;

        @Nullable
        public String suffixDay;

        @Nullable
        public Float suffixDayLeftMargin;

        @Nullable
        public Float suffixDayRightMargin;

        @Nullable
        public Integer suffixGravity;

        @Nullable
        public String suffixHour;

        @Nullable
        public Float suffixHourLeftMargin;

        @Nullable
        public Float suffixHourRightMargin;

        @Nullable
        public Float suffixLRMargin;

        @Nullable
        public String suffixMillisecond;

        @Nullable
        public Float suffixMillisecondLeftMargin;

        @Nullable
        public String suffixMinute;

        @Nullable
        public Float suffixMinuteLeftMargin;

        @Nullable
        public Float suffixMinuteRightMargin;

        @Nullable
        public String suffixSecond;

        @Nullable
        public Float suffixSecondLeftMargin;

        @Nullable
        public Float suffixSecondRightMargin;

        @Nullable
        public Integer suffixTextColor;

        @Nullable
        public Float suffixTextSize;

        @Nullable
        public Integer timeTextColor;

        @Nullable
        public Float timeTextSize;

        @Nullable
        public final BackgroundInfo getBackgroundInfo() {
            return null;
        }

        @Nullable
        public final Float getTimeTextSize() {
            return this.timeTextSize;
        }

        @Nullable
        public final Integer getTimeTextColor() {
            return this.timeTextColor;
        }

        public final void setTimeTextColor(@Nullable Integer num) {
            this.timeTextColor = num;
        }

        @Nullable
        /* JADX INFO: renamed from: isTimeTextBold, reason: from getter */
        public final Boolean getIsTimeTextBold() {
            return this.isTimeTextBold;
        }

        @Nullable
        public final Float getSuffixTextSize() {
            return this.suffixTextSize;
        }

        @Nullable
        public final Integer getSuffixTextColor() {
            return this.suffixTextColor;
        }

        @Nullable
        /* JADX INFO: renamed from: isSuffixTimeTextBold, reason: from getter */
        public final Boolean getIsSuffixTimeTextBold() {
            return this.isSuffixTimeTextBold;
        }

        @Nullable
        public final Integer getSuffixGravity() {
            return this.suffixGravity;
        }

        @Nullable
        /* JADX INFO: renamed from: isShowDay, reason: from getter */
        public final Boolean getIsShowDay() {
            return this.isShowDay;
        }

        @Nullable
        /* JADX INFO: renamed from: isShowHour, reason: from getter */
        public final Boolean getIsShowHour() {
            return this.isShowHour;
        }

        @Nullable
        /* JADX INFO: renamed from: isShowMinute, reason: from getter */
        public final Boolean getIsShowMinute() {
            return this.isShowMinute;
        }

        @Nullable
        /* JADX INFO: renamed from: isShowSecond, reason: from getter */
        public final Boolean getIsShowSecond() {
            return this.isShowSecond;
        }

        @Nullable
        /* JADX INFO: renamed from: isShowMillisecond, reason: from getter */
        public final Boolean getIsShowMillisecond() {
            return this.isShowMillisecond;
        }

        /* JADX INFO: renamed from: isConvertDaysToHours, reason: from getter */
        public final boolean getIsConvertDaysToHours() {
            return this.isConvertDaysToHours;
        }

        public final void setConvertDaysToHours(boolean z) {
            this.isConvertDaysToHours = z;
        }

        @Nullable
        public final String getSuffix() {
            return this.suffix;
        }

        @Nullable
        public final String getSuffixDay() {
            return this.suffixDay;
        }

        @Nullable
        public final String getSuffixHour() {
            return this.suffixHour;
        }

        @Nullable
        public final String getSuffixMinute() {
            return this.suffixMinute;
        }

        @Nullable
        public final String getSuffixSecond() {
            return this.suffixSecond;
        }

        @Nullable
        public final String getSuffixMillisecond() {
            return this.suffixMillisecond;
        }

        @Nullable
        public final Float getSuffixLRMargin() {
            return this.suffixLRMargin;
        }

        @Nullable
        public final Float getSuffixDayLeftMargin() {
            return this.suffixDayLeftMargin;
        }

        @Nullable
        public final Float getSuffixDayRightMargin() {
            return this.suffixDayRightMargin;
        }

        @Nullable
        public final Float getSuffixSecondLeftMargin() {
            return this.suffixSecondLeftMargin;
        }

        @Nullable
        public final Float getSuffixSecondRightMargin() {
            return this.suffixSecondRightMargin;
        }

        @Nullable
        public final Float getSuffixHourLeftMargin() {
            return this.suffixHourLeftMargin;
        }

        @Nullable
        public final Float getSuffixHourRightMargin() {
            return this.suffixHourRightMargin;
        }

        @Nullable
        public final Float getSuffixMinuteLeftMargin() {
            return this.suffixMinuteLeftMargin;
        }

        @Nullable
        public final Float getSuffixMinuteRightMargin() {
            return this.suffixMinuteRightMargin;
        }

        @Nullable
        public final Float getSuffixMillisecondLeftMargin() {
            return this.suffixMillisecondLeftMargin;
        }

        public final void checkData() {
            Float f = this.timeTextSize;
            if (f != null) {
                Intrinsics.checkNotNull(f);
                if (f.floatValue() <= 0.0f) {
                    this.timeTextSize = null;
                }
            }
            Float f2 = this.suffixTextSize;
            if (f2 != null) {
                Intrinsics.checkNotNull(f2);
                if (f2.floatValue() <= 0.0f) {
                    this.suffixTextSize = null;
                }
            }
            Integer num = this.suffixGravity;
            if (num != null) {
                Intrinsics.checkNotNull(num);
                if (num.intValue() >= 0) {
                    Integer num2 = this.suffixGravity;
                    Intrinsics.checkNotNull(num2);
                    if (num2.intValue() <= 2) {
                        return;
                    }
                }
                this.suffixGravity = null;
            }
        }

        @NotNull
        public final DynamicConfig build() {
            checkData();
            return new DynamicConfig(this, null);
        }
    }
}
