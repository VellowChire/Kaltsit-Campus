package com.alibaba.ability.impl.mtop;

import com.alibaba.ability.MegaUtils;
import com.alibaba.ability.impl.mtop.MtopAbility;
import com.alibaba.ability.result.FinishResult;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.taobao.tao.stream.MtopStreamResponse;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* JADX INFO: compiled from: MtopAbility.kt */
/* JADX INFO: loaded from: classes2.dex */
public final class MtopAbility$MtopStreamListener$onReceiveData$1 implements Runnable {
    public final /* synthetic */ MtopStreamResponse $response;
    public final /* synthetic */ MtopAbility.MtopStreamListener this$0;

    public MtopAbility$MtopStreamListener$onReceiveData$1(MtopAbility.MtopStreamListener mtopStreamListener, MtopStreamResponse mtopStreamResponse) {
        this.this$0 = mtopStreamListener;
        this.$response = mtopStreamResponse;
    }

    @Override // java.lang.Runnable
    public final void run() {
        MtopStreamResponse mtopStreamResponse = this.$response;
        if (mtopStreamResponse != null) {
            byte[] bArr = mtopStreamResponse.bytedata;
            Intrinsics.checkNotNullExpressionValue(bArr, "response.bytedata");
            final JSONObject result = JSON.parseObject(new String(bArr, Charsets.UTF_8));
            this.this$0.addHeaderForResult(this.$response.headerFields, result);
            Intrinsics.checkNotNullExpressionValue(result, "result");
            result.put("currentId", this.$response.currentId);
            MegaUtils.runOnMain$default(new Runnable() { // from class: com.alibaba.ability.impl.mtop.MtopAbility$MtopStreamListener$onReceiveData$1$$special$$inlined$apply$lambda$1
                @Override // java.lang.Runnable
                public final void run() {
                    this.this$0.callback.callback(new FinishResult(result, "onReceiveData"));
                }
            }, 0L, 2, null);
        }
    }
}
