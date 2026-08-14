package com.tmall.campus.apicenter;

import com.taobao.tao.stream.MtopStreamErrorEvent;
import com.taobao.tao.stream.MtopStreamFinishEvent;
import com.taobao.tao.stream.MtopStreamResponse;

/* JADX INFO: loaded from: classes7.dex */
public interface APIStreamCallback<T> {
    void onFailure(APICall<T> aPICall, MtopStreamErrorEvent mtopStreamErrorEvent);

    void onFinish(APICall<T> aPICall, MtopStreamFinishEvent mtopStreamFinishEvent);

    void onReceiveData(APICall<T> aPICall, MtopStreamResponse mtopStreamResponse);
}
