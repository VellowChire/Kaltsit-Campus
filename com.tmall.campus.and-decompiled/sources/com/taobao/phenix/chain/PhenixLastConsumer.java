package com.taobao.phenix.chain;

import android.text.TextUtils;
import android.util.Pair;
import com.taobao.falco.FalcoTraceX;
import com.taobao.phenix.FullTraceHelper;
import com.taobao.phenix.cache.memory.MemOnlyFailedException;
import com.taobao.phenix.cache.memory.PassableBitmapDrawable;
import com.taobao.phenix.common.UnitedLog;
import com.taobao.phenix.decode.DecodeException;
import com.taobao.phenix.intf.PhenixCreator;
import com.taobao.phenix.intf.event.FailPhenixEvent;
import com.taobao.phenix.intf.event.IPhenixListener;
import com.taobao.phenix.intf.event.IRetryHandlerOnFailure;
import com.taobao.phenix.intf.event.PhenixEvent;
import com.taobao.phenix.intf.event.ProgressPhenixEvent;
import com.taobao.phenix.intf.event.SuccPhenixEvent;
import com.taobao.phenix.loader.network.HttpCodeResponseException;
import com.taobao.phenix.request.ImageFlowMonitor;
import com.taobao.phenix.request.ImageRequest;
import com.taobao.phenix.request.ImageUriInfo;
import com.taobao.rxm.consume.BaseConsumer;
import com.taobao.rxm.consume.Consumer;
import com.taobao.rxm.produce.ProducerListener;
import com.taobao.rxm.schedule.Scheduler;
import com.taobao.rxm.schedule.SchedulerSupplier;

/* JADX INFO: loaded from: classes6.dex */
public class PhenixLastConsumer extends BaseConsumer<PassableBitmapDrawable, ImageRequest> {
    public final PhenixCreator mCreator;
    public ImageRequest mImageRequest;
    public final SchedulerSupplier mSchedulerSupplier;

    public final void statSuccessFlowIfNeed(long j) {
    }

    public PhenixLastConsumer(ImageRequest imageRequest, PhenixCreator phenixCreator, ImageFlowMonitor imageFlowMonitor, SchedulerSupplier schedulerSupplier, ImageDecodingListener imageDecodingListener) {
        super(imageRequest);
        this.mImageRequest = imageRequest;
        this.mCreator = phenixCreator;
        this.mSchedulerSupplier = schedulerSupplier;
        imageRequest.setProducerListener(new PhenixProduceListener(imageRequest, phenixCreator.getMemCacheMissListener(), imageDecodingListener));
    }

    @Override // com.taobao.rxm.consume.BaseConsumer
    public void onNewResultImpl(PassableBitmapDrawable passableBitmapDrawable, boolean z) {
        int byteCount;
        FalcoTraceX.beginSection("phenix", "ui " + getContext().getId());
        long jCurrentTimeMillis = System.currentTimeMillis();
        IPhenixListener<SuccPhenixEvent> successListener = this.mCreator.getSuccessListener();
        FullTraceHelper.recordRspCbStart(getContext().getStatistics());
        if (successListener != null) {
            SuccPhenixEvent succPhenixEvent = new SuccPhenixEvent(getContext().getPhenixTicket());
            succPhenixEvent.setDrawable(passableBitmapDrawable);
            succPhenixEvent.setUrl(getContext().getPath());
            succPhenixEvent.setImmediate(passableBitmapDrawable.isFromMemory());
            succPhenixEvent.setIntermediate(!z);
            succPhenixEvent.fromDisk(passableBitmapDrawable.isFromDisk());
            succPhenixEvent.fromSecondary(passableBitmapDrawable.isFromSecondary());
            succPhenixEvent.setNeedRefresh(passableBitmapDrawable.isNeedRefresh());
            successListener.onHappen(succPhenixEvent);
        }
        if (passableBitmapDrawable == null || passableBitmapDrawable.getBitmap() == null) {
            byteCount = 0;
        } else {
            byteCount = passableBitmapDrawable.getBitmap().getByteCount();
            getContext().getStatistics().setBitmapByteCount(byteCount);
        }
        UnitedLog.m78571e("Phenix", "UI Thread Process CallBack End. callback duration = " + (System.currentTimeMillis() - jCurrentTimeMillis) + ", bmpByteCount = " + byteCount, getContext());
        FalcoTraceX.endSection();
        FullTraceHelper.recordRspCbEnd(getContext().getStatistics());
        if (z) {
            statSuccessFlowIfNeed(jCurrentTimeMillis);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0084 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0085  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean willRetry(ImageRequest imageRequest, Throwable th) {
        String retryUrl;
        IRetryHandlerOnFailure retryHandlerOnFailure;
        Pair<String, String> defaultRetryUrlPair;
        String str;
        if (imageRequest.isRetrying()) {
            return false;
        }
        String path = imageRequest.getImageUriInfo().getPath();
        IRetryHandlerOnFailure retryHandlerOnFailure2 = this.mCreator.getRetryHandlerOnFailure();
        if (retryHandlerOnFailure2 != null) {
            retryUrl = retryHandlerOnFailure2.getRetryUrl(this.mCreator, th);
            if (TextUtils.isEmpty(retryUrl)) {
            }
            if (!TextUtils.isEmpty(retryUrl)) {
                return false;
            }
            imageRequest.resetBeforeRetry(retryUrl);
            this.mCreator.fetch();
            return true;
        }
        retryUrl = null;
        if (th instanceof DecodeException) {
            DecodeException decodeException = (DecodeException) th;
            ImageUriInfo imageUriInfo = getContext().getImageUriInfo();
            if (!decodeException.isDataFromDisk() || DecodeException.DecodedError.UNLINK_SO_ERROR == decodeException.getDecodedError() || imageUriInfo.isLocalUri()) {
                path = retryUrl;
            } else {
                imageRequest.skipCache();
            }
            retryUrl = ((!TextUtils.isEmpty(path) && !path.endsWith("_.avif")) || (retryHandlerOnFailure = this.mCreator.getRetryHandlerOnFailure()) == null || (defaultRetryUrlPair = retryHandlerOnFailure.getDefaultRetryUrlPair()) == null || (str = (String) defaultRetryUrlPair.first) == null || !str.endsWith("_.avif")) ? path : (String) defaultRetryUrlPair.second;
        }
        if (!TextUtils.isEmpty(retryUrl)) {
        }
    }

    @Override // com.taobao.rxm.consume.BaseConsumer
    public void onFailureImpl(Throwable th) {
        ImageRequest context = getContext();
        if (willRetry(context, th) || (th instanceof MemOnlyFailedException)) {
            return;
        }
        FullTraceHelper.recordRspCbStart(getContext().getStatistics());
        if (this.mCreator.getFailureListener() != null) {
            FailPhenixEvent failPhenixEvent = new FailPhenixEvent(context.getPhenixTicket());
            if (th != null && (th instanceof HttpCodeResponseException)) {
                HttpCodeResponseException httpCodeResponseException = (HttpCodeResponseException) th;
                failPhenixEvent.setHttpCode(httpCodeResponseException.getHttpCode());
                failPhenixEvent.setHttpMessage(httpCodeResponseException.getMessage());
            }
            failPhenixEvent.setResultCode(404);
            failPhenixEvent.setUrl(getContext().getPath());
            this.mCreator.getFailureListener().onHappen(failPhenixEvent);
        }
        FullTraceHelper.recordRspCbEnd(getContext().getStatistics());
    }

    @Override // com.taobao.rxm.consume.BaseConsumer
    public void onCancellationImpl() {
        String path = getContext().getPath();
        System.currentTimeMillis();
        FullTraceHelper.recordRspCbDispatch(getContext().getStatistics());
        FullTraceHelper.recordRspCbStart(getContext().getStatistics());
        if (this.mCreator.getCancelListener() != null) {
            this.mCreator.getCancelListener().onHappen(new PhenixEvent(path, getContext().getPhenixTicket()));
        }
        FullTraceHelper.recordRspCbEnd(getContext().getStatistics());
        getContext().getId();
    }

    @Override // com.taobao.rxm.consume.BaseConsumer
    public void onProgressUpdateImpl(float f) {
        if (this.mCreator.getProgressListener() != null) {
            ProgressPhenixEvent progressPhenixEvent = new ProgressPhenixEvent(getContext().getPhenixTicket(), f);
            progressPhenixEvent.setUrl(getContext().getPath());
            this.mCreator.getProgressListener().onHappen(progressPhenixEvent);
        }
    }

    @Override // com.taobao.rxm.consume.BaseConsumer
    public Consumer<PassableBitmapDrawable, ImageRequest> consumeOn(Scheduler scheduler) {
        super.consumeOn(scheduler);
        ProducerListener producerListener = getContext().getProducerListener();
        if (producerListener != null) {
            ((PhenixProduceListener) producerListener).setMemMissScheduler(scheduler);
        }
        return this;
    }
}
