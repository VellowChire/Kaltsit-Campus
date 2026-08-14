package com.alibaba.fastjson2.reader;

import com.alibaba.fastjson2.function.Function;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ObjectReaderImplList$$ExternalSyntheticLambda1 implements Function {
    @Override // com.alibaba.fastjson2.function.Function
    public final Object apply(Object obj) {
        return Collections.unmodifiableList((List) obj);
    }
}
