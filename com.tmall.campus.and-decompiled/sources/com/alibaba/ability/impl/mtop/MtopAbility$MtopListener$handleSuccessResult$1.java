package com.alibaba.ability.impl.mtop;

import com.alibaba.ability.MegaUtils;
import com.alibaba.ability.impl.mtop.MtopAbility;
import com.alibaba.ability.result.FinishResult;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import mtopsdk.mtop.domain.MtopResponse;

/* JADX INFO: compiled from: MtopAbility.kt */
/* JADX INFO: loaded from: classes2.dex */
public final class MtopAbility$MtopListener$handleSuccessResult$1 implements Runnable {
    public final /* synthetic */ MtopResponse $response;
    public final /* synthetic */ MtopAbility.MtopListener this$0;

    public MtopAbility$MtopListener$handleSuccessResult$1(MtopAbility.MtopListener mtopListener, MtopResponse mtopResponse) {
        this.this$0 = mtopListener;
        this.$response = mtopResponse;
    }

    @Override // java.lang.Runnable
    public final void run() {
        MtopResponse mtopResponse = this.$response;
        if (mtopResponse != null) {
            byte[] bytedata = mtopResponse.getBytedata();
            Intrinsics.checkNotNullExpressionValue(bytedata, "response.bytedata");
            final JSONObject object = JSON.parseObject(new String(bytedata, Charsets.UTF_8));
            this.this$0.addHeaderForResult(this.$response, object);
            this.this$0.addStatInfo(this.$response, object);
            MegaUtils.runOnMain$default(new Runnable() { // from class: com.alibaba.ability.impl.mtop.MtopAbility$MtopListener$handleSuccessResult$1$$special$$inlined$apply$lambda$1
                @Override // java.lang.Runnable
                public final void run() {
                    this.this$0.callback.callback(new FinishResult(object, "onReceiveData"));
                }
            }, 0L, 2, null);
        }
    }
}
