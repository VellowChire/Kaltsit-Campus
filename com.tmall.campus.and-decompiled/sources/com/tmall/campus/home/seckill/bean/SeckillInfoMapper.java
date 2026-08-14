package com.tmall.campus.home.seckill.bean;

import com.tmall.campus.home.seckill.bean.SeckillResourceCode;
import com.tmall.campus.utils.BaseMapper;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: SeckillInfoMapper.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0005¢\u0006\u0002\u0010\u0004J\u0018\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH\u0016¨\u0006\t"}, m86443d2 = {"Lcom/tmall/campus/home/seckill/bean/SeckillInfoMapper;", "Lcom/tmall/campus/utils/BaseMapper;", "Lcom/tmall/campus/home/seckill/bean/SeckillInfo;", "Lcom/tmall/campus/home/seckill/bean/SeckillResourceCode$SeckillActivity;", "()V", "transform", "data", "index", "", "biz_home_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class SeckillInfoMapper extends BaseMapper<SeckillInfo, SeckillResourceCode.SeckillActivity> {
    @Override // com.tmall.campus.utils.BaseMapper
    @NotNull
    public SeckillInfo transform(@NotNull SeckillResourceCode.SeckillActivity data, int index) {
        Intrinsics.checkNotNullParameter(data, "data");
        String imgUrl = data.getImgUrl();
        String countDownColor = data.getCountDownColor();
        String preheatTime = data.getPreheatTime();
        Long longOrNull = preheatTime != null ? StringsKt__StringNumberConversionsKt.toLongOrNull(preheatTime) : null;
        String preheatText = data.getPreheatText();
        String showCountDown = data.getShowCountDown();
        Boolean booleanStrictOrNull = showCountDown != null ? StringsKt__StringsKt.toBooleanStrictOrNull(showCountDown) : null;
        String activeTime = data.getActiveTime();
        Long longOrNull2 = activeTime != null ? StringsKt__StringNumberConversionsKt.toLongOrNull(activeTime) : null;
        String activeText = data.getActiveText();
        String name = data.getName();
        String endTime = data.getEndTime();
        return new SeckillInfo(imgUrl, countDownColor, longOrNull, preheatText, booleanStrictOrNull, longOrNull2, activeText, name, endTime != null ? StringsKt__StringNumberConversionsKt.toLongOrNull(endTime) : null, data.getJumpUrl(), null);
    }
}
