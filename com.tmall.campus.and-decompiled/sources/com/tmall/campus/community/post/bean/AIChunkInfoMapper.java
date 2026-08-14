package com.tmall.campus.community.post.bean;

import com.tmall.campus.community.post.bean.AIChunkResponse;
import com.tmall.campus.utils.BaseMapper;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: AIChunkInfoMapper.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0005¢\u0006\u0002\u0010\u0004J\u0018\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH\u0016¨\u0006\t"}, m86443d2 = {"Lcom/tmall/campus/community/post/bean/AIChunkInfoMapper;", "Lcom/tmall/campus/utils/BaseMapper;", "Lcom/tmall/campus/community/post/bean/AIChunkInfo;", "Lcom/tmall/campus/community/post/bean/AIChunkResponse;", "()V", "transform", "data", "index", "", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class AIChunkInfoMapper extends BaseMapper<AIChunkInfo, AIChunkResponse> {
    @Override // com.tmall.campus.utils.BaseMapper
    @NotNull
    public AIChunkInfo transform(@NotNull AIChunkResponse data, int index) {
        String finish_reason;
        List<AIChunkResponse.Message> messages;
        AIChunkResponse.Message message;
        Intrinsics.checkNotNullParameter(data, "data");
        List<AIChunkResponse.Choice> choices = data.getChoices();
        AIChunkResponse.Choice choice = choices != null ? choices.get(0) : null;
        String text = (choice == null || (messages = choice.getMessages()) == null || (message = messages.get(0)) == null) ? null : message.getText();
        String string = (choice == null || (finish_reason = choice.getFinish_reason()) == null) ? null : StringsKt__StringsKt.trim((CharSequence) finish_reason).toString();
        if (string != null && !StringsKt__StringsJVMKt.isBlank(string)) {
            text = "";
        }
        return new AIChunkInfo(true, text, string != null ? Boolean.valueOf(!StringsKt__StringsJVMKt.isBlank(string)) : null);
    }
}
