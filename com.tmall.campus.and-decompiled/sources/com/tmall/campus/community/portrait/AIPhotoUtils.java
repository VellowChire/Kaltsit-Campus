package com.tmall.campus.community.portrait;

import com.alibaba.fastjson.JSON;
import com.tmall.campus.community.portrait.bean.MyAITaskList;
import com.tmall.campus.utils.p1502kv.KVPreferences;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: AIPhotoUtils.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\r\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0004J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\n\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\u0002¢\u0006\u0004\b\u000f\u0010\u0004¨\u0006\u0012"}, m86443d2 = {"Lcom/tmall/campus/community/portrait/AIPhotoUtils;", "", "", "hasCheckedAgreement", "()Z", "hasGeneratedAIPhoto", "", "getResidualTimes", "()I", "", "getLastQueryTime", "()J", "Lcom/tmall/campus/community/portrait/bean/MyAITaskList;", "getLastMyTaskList", "()Lcom/tmall/campus/community/portrait/bean/MyAITaskList;", "hasAlreadyShowPortraitGuide", "<init>", "()V", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public final class AIPhotoUtils {

    @NotNull
    public static final AIPhotoUtils INSTANCE = new AIPhotoUtils();

    public final boolean hasCheckedAgreement() {
        return ((Boolean) KVPreferences.INSTANCE.get("ai_agreement_confirmed", Boolean.FALSE)).booleanValue();
    }

    public final boolean hasGeneratedAIPhoto() {
        return ((Boolean) KVPreferences.INSTANCE.get("already_generate_photo", Boolean.FALSE)).booleanValue();
    }

    public final int getResidualTimes() {
        return ((Number) KVPreferences.INSTANCE.get("residual_generate_times", 0)).intValue();
    }

    public final long getLastQueryTime() {
        return ((Number) KVPreferences.INSTANCE.get("last_query_task_time", 0L)).longValue();
    }

    @Nullable
    public final MyAITaskList getLastMyTaskList() {
        try {
            return (MyAITaskList) JSON.parseObject((String) KVPreferences.INSTANCE.get("last_my_task_list", ""), MyAITaskList.class);
        } catch (Exception unused) {
            return null;
        }
    }

    public final boolean hasAlreadyShowPortraitGuide() {
        return ((Boolean) KVPreferences.INSTANCE.get("already_show_portrait_guide", Boolean.FALSE)).booleanValue();
    }
}
