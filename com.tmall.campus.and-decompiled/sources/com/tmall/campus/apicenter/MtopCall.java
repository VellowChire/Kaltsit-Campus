package com.tmall.campus.apicenter;

import android.os.SystemClock;
import com.taobao.tao.remotebusiness.IRemoteBaseListener;
import com.taobao.tao.remotebusiness.IRemoteListener;
import com.taobao.tao.remotebusiness.MtopBusiness;
import com.taobao.tao.stream.IMtopStreamListener;
import com.taobao.tao.stream.MtopStreamErrorEvent;
import com.taobao.tao.stream.MtopStreamFinishEvent;
import com.taobao.tao.stream.MtopStreamResponse;
import com.tmall.campus.utils.AppInfo;
import mtopsdk.mtop.domain.BaseOutDo;
import mtopsdk.mtop.domain.MethodEnum;
import mtopsdk.mtop.domain.MtopResponse;
import mtopsdk.mtop.intf.Mtop;
import mtopsdk.mtop.util.ErrorConstant;

/* JADX INFO: loaded from: classes7.dex */
public final class MtopCall<T> implements APICall<T> {
    public final Object[] args;
    public volatile boolean canceled;
    public long duration;
    public boolean executed;
    public MtopBusiness rawCall;
    public final RequestFactory requestFactory;
    public final Converter<MtopResponse, T> responseConverter;

    public MtopCall(RequestFactory requestFactory, Object[] objArr, Converter<MtopResponse, T> converter) {
        this.requestFactory = requestFactory;
        this.args = objArr;
        this.responseConverter = converter;
    }

    /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
    public MtopCall<T> m87195clone() {
        return new MtopCall<>(this.requestFactory, this.args, this.responseConverter);
    }

    @Override // com.tmall.campus.apicenter.APICall
    public void enqueue(final APICallback<T> aPICallback) {
        MtopBusiness mtopBusinessCreateRawCall;
        Utils.checkNotNull(aPICallback, "callback == null");
        synchronized (this) {
            try {
                if (this.executed) {
                    throw new IllegalStateException("Already executed.");
                }
                this.executed = true;
                mtopBusinessCreateRawCall = this.rawCall;
                if (mtopBusinessCreateRawCall == null) {
                    mtopBusinessCreateRawCall = createRawCall();
                    this.rawCall = mtopBusinessCreateRawCall;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (mtopBusinessCreateRawCall == null) {
            MtopResponse mtopResponse = new MtopResponse(ErrorConstant.ERRCODE_BUILD_PROTOCOL_PARAMS_ERROR, ErrorConstant.ERRMSG_BUILD_PROTOCOL_PARAMS_ERROR);
            RequestFactory requestFactory = this.requestFactory;
            if (requestFactory != null) {
                mtopResponse.setApi(requestFactory.apiName);
            }
            aPICallback.onFailure(this, new ResponseException(mtopResponse));
            return;
        }
        this.duration = SystemClock.elapsedRealtime();
        mtopBusinessCreateRawCall.registerListener((IRemoteListener) new IRemoteBaseListener() { // from class: com.tmall.campus.apicenter.MtopCall.1
            @Override // com.taobao.tao.remotebusiness.IRemoteListener
            public void onSuccess(int i, MtopResponse mtopResponse2, BaseOutDo baseOutDo, Object obj) {
                try {
                    aPICallback.onResponse(MtopCall.this, MtopCall.this.parseResponse(mtopResponse2));
                } catch (Throwable th2) {
                    callFailure(th2);
                }
            }

            @Override // com.taobao.tao.remotebusiness.IRemoteBaseListener
            public void onSystemError(int i, MtopResponse mtopResponse2, Object obj) {
                callFailure(new ResponseException(mtopResponse2));
            }

            @Override // com.taobao.tao.remotebusiness.IRemoteListener
            public void onError(int i, MtopResponse mtopResponse2, Object obj) {
                callFailure(new ResponseException(mtopResponse2));
            }

            public final void callFailure(Throwable th2) {
                try {
                    aPICallback.onFailure(MtopCall.this, th2);
                } catch (Throwable unused) {
                    th2.printStackTrace();
                }
            }
        });
        mtopBusinessCreateRawCall.startRequest();
    }

    @Override // com.tmall.campus.apicenter.APICall
    public void enqueueStream(final APIStreamCallback<T> aPIStreamCallback) {
        MtopBusiness mtopBusinessCreateRawCall;
        Utils.checkNotNull(aPIStreamCallback, "callback == null");
        synchronized (this) {
            try {
                if (this.executed) {
                    throw new IllegalStateException("Already executed.");
                }
                this.executed = true;
                mtopBusinessCreateRawCall = this.rawCall;
                if (mtopBusinessCreateRawCall == null) {
                    mtopBusinessCreateRawCall = createRawCall();
                    this.rawCall = mtopBusinessCreateRawCall;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (mtopBusinessCreateRawCall == null) {
            MtopStreamErrorEvent mtopStreamErrorEvent = new MtopStreamErrorEvent();
            mtopStreamErrorEvent.retCode = ErrorConstant.ERRCODE_BUILD_PROTOCOL_PARAMS_ERROR;
            mtopStreamErrorEvent.retMsg = ErrorConstant.ERRMSG_BUILD_PROTOCOL_PARAMS_ERROR;
            aPIStreamCallback.onFailure(this, mtopStreamErrorEvent);
            return;
        }
        mtopBusinessCreateRawCall.streamMode(true);
        mtopBusinessCreateRawCall.retryTime(0);
        mtopBusinessCreateRawCall.setSocketTimeoutMilliSecond(90000);
        mtopBusinessCreateRawCall.setSocketTimeoutMilliSecond(90000, 30000);
        this.duration = SystemClock.elapsedRealtime();
        mtopBusinessCreateRawCall.registerListener(new IMtopStreamListener() { // from class: com.tmall.campus.apicenter.MtopCall.2
            @Override // com.taobao.tao.stream.IMtopStreamListener
            public void onReceiveData(MtopStreamResponse mtopStreamResponse, BaseOutDo baseOutDo, int i, Object obj) {
                aPIStreamCallback.onReceiveData(MtopCall.this, mtopStreamResponse);
            }

            @Override // com.taobao.tao.stream.IMtopStreamListener
            public void onError(MtopStreamErrorEvent mtopStreamErrorEvent2, int i, Object obj) {
                aPIStreamCallback.onFailure(MtopCall.this, mtopStreamErrorEvent2);
            }

            @Override // com.taobao.tao.stream.IMtopStreamListener
            public void onFinish(MtopStreamFinishEvent mtopStreamFinishEvent, int i, Object obj) {
                aPIStreamCallback.onFinish(MtopCall.this, mtopStreamFinishEvent);
            }
        });
        mtopBusinessCreateRawCall.startRequest();
    }

    @Override // com.tmall.campus.apicenter.APICall
    public APIResponse<T> execute() throws ResponseException {
        MtopBusiness mtopBusinessCreateRawCall;
        synchronized (this) {
            try {
                if (this.executed) {
                    throw new IllegalStateException("Already executed.");
                }
                this.executed = true;
                mtopBusinessCreateRawCall = this.rawCall;
                if (mtopBusinessCreateRawCall == null) {
                    mtopBusinessCreateRawCall = createRawCall();
                    this.rawCall = mtopBusinessCreateRawCall;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (mtopBusinessCreateRawCall == null) {
            MtopResponse mtopResponse = new MtopResponse(ErrorConstant.ERRCODE_BUILD_PROTOCOL_PARAMS_ERROR, ErrorConstant.ERRMSG_BUILD_PROTOCOL_PARAMS_ERROR);
            RequestFactory requestFactory = this.requestFactory;
            if (requestFactory != null) {
                mtopResponse.setApi(requestFactory.apiName);
            }
            return new APIResponse<>(mtopResponse, null);
        }
        MtopResponse mtopResponseSyncRequest = mtopBusinessCreateRawCall.syncRequest();
        if (!mtopResponseSyncRequest.isApiSuccess()) {
            throw new ResponseException(mtopResponseSyncRequest);
        }
        return parseResponse(mtopResponseSyncRequest);
    }

    public final MtopBusiness createRawCall() {
        MtopBusiness mtopBusinessBuild = null;
        try {
            mtopBusinessBuild = MtopBusiness.build(Mtop.instance(Mtop.InterfaceC25476Id.INNER, this.requestFactory.apiCenter.getContext(), AppInfo.getTTID()), this.requestFactory.create(this.args));
            MethodEnum methodEnum = this.requestFactory.methodEnum;
            if (methodEnum == null) {
                methodEnum = MethodEnum.POST;
            }
            mtopBusinessBuild.reqMethod(methodEnum);
        } catch (Throwable th) {
            Utils.throwIfFatal(th);
        }
        return mtopBusinessBuild;
    }

    public final APIResponse<T> parseResponse(MtopResponse mtopResponse) throws Exception {
        try {
            return new APIResponse<>(mtopResponse, this.responseConverter.convert(mtopResponse));
        } catch (Exception e) {
            APICenterLogger.error(e.getMessage());
            throw e;
        }
    }

    @Override // com.tmall.campus.apicenter.APICall
    public void cancel() {
        MtopBusiness mtopBusiness;
        this.canceled = true;
        synchronized (this) {
            mtopBusiness = this.rawCall;
        }
        if (mtopBusiness == null || mtopBusiness.onBgFinishTime != 0) {
            return;
        }
        mtopBusiness.cancelRequest();
    }

    @Override // com.tmall.campus.apicenter.APICall
    public boolean isCanceled() {
        boolean z = true;
        if (this.canceled) {
            return true;
        }
        synchronized (this) {
            try {
                MtopBusiness mtopBusiness = this.rawCall;
                if (mtopBusiness == null || !mtopBusiness.isTaskCanceled()) {
                    z = false;
                }
            } finally {
            }
        }
        return z;
    }
}
