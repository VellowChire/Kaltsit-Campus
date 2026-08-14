package com.taobao.rxm.common;

import com.taobao.rxm.produce.ChainProducer;
import com.taobao.rxm.produce.Producer;
import com.taobao.rxm.request.RequestContext;
import com.taobao.tcommon.core.Preconditions;
import java.lang.reflect.Type;

/* JADX INFO: loaded from: classes6.dex */
public class ChainProducerBuilder<OUT, CONTEXT extends RequestContext> {
    public final boolean mEnableGenericTypeCheck;
    public final Producer<OUT, CONTEXT> mHeadProducer;
    public ChainProducer mTailProducer;

    public <NEXT_OUT extends Releasable> ChainProducerBuilder(ChainProducer<OUT, NEXT_OUT, CONTEXT> chainProducer, boolean z) {
        Preconditions.checkNotNull(chainProducer);
        this.mEnableGenericTypeCheck = z;
        if (z && chainProducer.maySkipResultConsume() && chainProducer.getOutType() != chainProducer.getNextOutType()) {
            throwConsumeTypeError(chainProducer.getName());
        }
        this.mHeadProducer = chainProducer;
        this.mTailProducer = chainProducer;
    }

    public void throwConsumeTypeError(String str) {
        throw new IllegalArgumentException(str + " skip to consume new result, require OUT class must equal NEXT_OUT class");
    }

    public static <O, NEXT_O extends Releasable, CONTEXT extends RequestContext> ChainProducerBuilder<O, CONTEXT> newBuilderWithHead(ChainProducer<O, NEXT_O, CONTEXT> chainProducer, boolean z) {
        return new ChainProducerBuilder<>(chainProducer, z);
    }

    public <NEXT_O, NN_O extends Releasable> ChainProducerBuilder<OUT, CONTEXT> next(ChainProducer<NEXT_O, NN_O, CONTEXT> chainProducer) {
        Preconditions.checkNotNull(chainProducer);
        if (this.mEnableGenericTypeCheck) {
            Type outType = chainProducer.getOutType();
            if (chainProducer.maySkipResultConsume() && outType != chainProducer.getNextOutType()) {
                throwConsumeTypeError(chainProducer.getName());
            }
            Type nextOutType = this.mTailProducer.getNextOutType();
            if (nextOutType != outType) {
                throw new RuntimeException("NEXT_OUT " + nextOutType + " of last producer(" + this.mTailProducer.getClass().getSimpleName() + ") not equal OUT " + outType + " of next producer(" + chainProducer.getClass().getSimpleName() + ")");
            }
        }
        this.mTailProducer = this.mTailProducer.setNextProducer(chainProducer);
        return this;
    }

    public Producer<OUT, CONTEXT> build() {
        return this.mHeadProducer;
    }
}
