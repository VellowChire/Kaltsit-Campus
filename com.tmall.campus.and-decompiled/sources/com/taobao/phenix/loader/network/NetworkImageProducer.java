package com.taobao.phenix.loader.network;

import android.text.TextUtils;
import com.taobao.falco.FalcoTraceX;
import com.taobao.phenix.FullTraceHelper;
import com.taobao.phenix.common.UnitedLog;
import com.taobao.phenix.entity.EncodedData;
import com.taobao.phenix.entity.EncodedImage;
import com.taobao.phenix.entity.ResponseData;
import com.taobao.phenix.intf.Phenix;
import com.taobao.phenix.loader.StreamResultHandler;
import com.taobao.phenix.loader.network.HttpLoader;
import com.taobao.phenix.request.ImageRequest;
import com.taobao.phenix.request.ImageStatistics;
import com.taobao.phenix.request.ImageUriInfo;
import com.taobao.rxm.common.Releasable;
import com.taobao.rxm.consume.Consumer;
import com.taobao.rxm.produce.BaseChainProducer;
import com.taobao.rxm.request.RequestCancelListener;
import com.taobao.rxm.schedule.PairingThrottlingScheduler;
import com.taobao.rxm.schedule.ScheduledAction;
import com.taobao.rxm.schedule.Scheduler;
import com.taobao.tcommon.core.Preconditions;
import java.util.Arrays;
import java.util.Map;
import java.util.concurrent.Future;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: loaded from: classes6.dex */
public class NetworkImageProducer extends BaseChainProducer<EncodedImage, ResponseData, ImageRequest> implements RequestCancelListener<ImageRequest> {
    public HttpLoader mHttpLoader;

    @Override // com.taobao.rxm.produce.BaseChainProducer
    public /* bridge */ /* synthetic */ void consumeNewResult(Consumer consumer, boolean z, Releasable releasable) {
        consumeNewResult((Consumer<EncodedImage, ImageRequest>) consumer, z, (ResponseData) releasable);
    }

    public NetworkImageProducer(HttpLoader httpLoader) {
        super(2, 0);
        Preconditions.checkNotNull(httpLoader);
        this.mHttpLoader = httpLoader;
    }

    public void consumeNewResult(Consumer<EncodedImage, ImageRequest> consumer, boolean z, ResponseData responseData) {
        onConsumeStart(consumer, z);
        ImageRequest context = consumer.getContext();
        UnitedLog.m78571e("Phenix", "Network Read Started.", context);
        FalcoTraceX.beginSection("phenix", "network_write " + context.getId());
        FullTraceHelper.recordRspProcessStart(context.getStatistics());
        if (context.isCancelled()) {
            UnitedLog.m78575i("Network", context, "request is cancelled before reading response stream", new Object[0]);
            consumer.onCancellation();
            responseData.release();
            return;
        }
        StreamResultHandler streamResultHandler = new StreamResultHandler(consumer, responseData.length, context.getProgressUpdateStep());
        try {
            EncodedData encodedDataTransformFrom = EncodedData.transformFrom(responseData, streamResultHandler);
            if (streamResultHandler.isCancellationCalled()) {
                return;
            }
            context.getStatistics().setSize(encodedDataTransformFrom.length);
            if (!encodedDataTransformFrom.completed) {
                UnitedLog.m78570e("Network", context, "miss bytes while reading response[type:%d], read=%d, content=%d", Integer.valueOf(responseData.type), Integer.valueOf(streamResultHandler.getReadLength()), Integer.valueOf(streamResultHandler.contentLength));
                consumer.onFailure(new IncompleteResponseException());
                return;
            }
            context.unregisterCancelListener(this);
            ImageUriInfo imageUriInfo = context.getImageUriInfo();
            onConsumeFinish(consumer, true, z);
            UnitedLog.m78571e("Phenix", "Network Read Finished.", context);
            FalcoTraceX.endSection();
            consumer.onNewResult(new EncodedImage(encodedDataTransformFrom, imageUriInfo.getPath(), 1, false, imageUriInfo.getImageExtension()), z);
        } catch (Exception e) {
            UnitedLog.m78570e("Network", context, "transform data from response[type:%d] error, read=%d, content=%d, throwable=%s", Integer.valueOf(responseData.type), Integer.valueOf(streamResultHandler.getReadLength()), Integer.valueOf(streamResultHandler.contentLength), e);
            consumer.onFailure(e);
        }
    }

    @Override // com.taobao.rxm.produce.ChainProducer
    public boolean conductResult(final Consumer<EncodedImage, ImageRequest> consumer, ScheduledAction scheduledAction) {
        Map<String, String> loaderExtras;
        String str;
        final ImageRequest context = consumer.getContext();
        final long id = Thread.currentThread().getId();
        onConductStart(consumer);
        FalcoTraceX.beginSection("phenix", "network_read " + context.getId());
        UnitedLog.m78571e("Phenix", "Network Connect Started.", context);
        context.addLoaderExtra("inner_network_start_time", String.valueOf(System.currentTimeMillis()));
        if (Phenix.instance().imageGrayTraffic()) {
            context.addLoaderExtra("Image-Gray-Traffic", "true");
        }
        context.registerCancelListener(this);
        ImageStatistics statistics = context.getStatistics();
        if (!TextUtils.isEmpty(statistics.mFullTraceId)) {
            context.addLoaderExtra("f-traceId", statistics.mFullTraceId);
        }
        if (statistics.getOpenTraceContext() != null && statistics.getOpenTraceContext().size() > 0) {
            context.addLoaderExtra("open_trace_context", convertMap2Str(statistics.getOpenTraceContext()));
        }
        context.setBlockingFuture(this.mHttpLoader.load(context.getPath(), context.getLoaderExtras(), new HttpLoader.FinishCallback() { // from class: com.taobao.phenix.loader.network.NetworkImageProducer.1
            @Override // com.taobao.phenix.loader.network.HttpLoader.FinishCallback
            public void onFinished(ResponseData responseData) {
                boolean z = id != Thread.currentThread().getId();
                ImageRequest imageRequest = (ImageRequest) consumer.getContext();
                imageRequest.addLoaderExtra("inner_is_async_http", Boolean.toString(z));
                if (imageRequest.isCancelled()) {
                    UnitedLog.m78571e("Phenix", "request is cancelled before consuming response data", context);
                    consumer.onCancellation();
                    responseData.release();
                    NetworkImageProducer.this.notifyPairingScheduler(imageRequest.getId());
                    return;
                }
                UnitedLog.m78571e("Phenix", "Network Connect Finished.", context);
                NetworkImageProducer.this.onConductFinish(consumer, true);
                if (z) {
                    NetworkImageProducer.this.scheduleNewResult(consumer, true, responseData, false);
                } else {
                    NetworkImageProducer.this.consumeNewResult(consumer, true, responseData);
                }
            }

            @Override // com.taobao.phenix.loader.network.HttpLoader.FinishCallback
            public void onFinished(ResponseData responseData, boolean z, boolean z2) {
                ImageRequest imageRequest = (ImageRequest) consumer.getContext();
                if (z) {
                    UnitedLog.m78571e("Phenix", "Network data receive Started.", context);
                    imageRequest.getStatistics().mRecDataStart = System.currentTimeMillis();
                }
                imageRequest.addLoaderExtra("inner_is_async_http", Boolean.toString(id != Thread.currentThread().getId()));
                if (imageRequest.isCancelled()) {
                    UnitedLog.m78571e("Phenix", "request is cancelled before consuming response data", context);
                    consumer.onCancellation();
                    if (responseData != null) {
                        responseData.release();
                    }
                    NetworkImageProducer.this.notifyPairingScheduler(imageRequest.getId());
                    return;
                }
                if (responseData == null || !z2) {
                    return;
                }
                UnitedLog.m78571e("Phenix", "Network data receive Finished.", context);
                imageRequest.getStatistics().mRecDataEnd = System.currentTimeMillis();
                UnitedLog.m78571e("Phenix", "Network Connect Finished.", context);
                NetworkImageProducer.this.onConductFinish(consumer, true);
                NetworkImageProducer.this.consumeNewResult(consumer, true, responseData);
            }

            @Override // com.taobao.phenix.loader.network.HttpLoader.FinishCallback
            public void onError(Exception exc) {
                if (exc != null) {
                    UnitedLog.m78571e("Phenix", "Network Connect Error." + exc.getMessage(), context);
                }
                NetworkImageProducer.this.notifyPairingScheduler(((ImageRequest) consumer.getContext()).getId());
                consumer.onFailure(exc);
            }
        }));
        if (scheduledAction != null && ((loaderExtras = context.getLoaderExtras()) == null || (str = loaderExtras.get("inner_is_async_http")) == null || Boolean.valueOf(str).booleanValue())) {
            scheduledAction.notConsumeAction(true);
        }
        FalcoTraceX.endSection();
        return true;
    }

    public final String convertMap2Str(Map<String, String> map) {
        String[] strArr = (String[]) map.keySet().toArray(new String[0]);
        Arrays.sort(strArr);
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < strArr.length; i++) {
            if (String.valueOf(map.get(strArr[i])).trim().length() > 0) {
                sb.append(strArr[i]);
                sb.append(SymbolExpUtil.SYMBOL_COLON);
                sb.append(String.valueOf(map.get(strArr[i])).trim());
            }
            if (i != strArr.length - 1) {
                sb.append(SymbolExpUtil.SYMBOL_COMMA);
            }
        }
        return sb.toString();
    }

    public final void notifyPairingScheduler(int i) {
        Scheduler consumeScheduler = getConsumeScheduler();
        if (consumeScheduler instanceof PairingThrottlingScheduler) {
            ((PairingThrottlingScheduler) consumeScheduler).completePairActions(i);
        }
    }

    @Override // com.taobao.rxm.request.RequestCancelListener
    public void onCancel(ImageRequest imageRequest) {
        notifyPairingScheduler(imageRequest.getId());
        UnitedLog.m78571e("Phenix", "received cancellation.", imageRequest);
        Future<?> blockingFuture = imageRequest.getBlockingFuture();
        if (blockingFuture != null) {
            imageRequest.setBlockingFuture(null);
            try {
                blockingFuture.cancel(true);
                UnitedLog.m78567d("Network", imageRequest, "cancelled blocking future(%s), result=%b", blockingFuture, Boolean.valueOf(blockingFuture.isCancelled()));
            } catch (Exception e) {
                UnitedLog.m78570e("Network", imageRequest, "cancel blocking future error=%s", e);
            }
        }
    }
}
