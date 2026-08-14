package com.taobao.phenix.loader.file;

import com.taobao.phenix.FullTraceHelper;
import com.taobao.phenix.common.UnitedLog;
import com.taobao.phenix.entity.EncodedData;
import com.taobao.phenix.entity.EncodedImage;
import com.taobao.phenix.entity.ResponseData;
import com.taobao.phenix.loader.StreamResultHandler;
import com.taobao.phenix.request.ImageRequest;
import com.taobao.phenix.request.ImageUriInfo;
import com.taobao.phenix.request.SchemeInfo;
import com.taobao.rxm.consume.Consumer;
import com.taobao.rxm.produce.BaseChainProducer;

/* JADX INFO: loaded from: classes6.dex */
public class LocalImageProducer extends BaseChainProducer<EncodedImage, EncodedImage, ImageRequest> {
    public final FileLoader mFileLoader;

    public LocalImageProducer(FileLoader fileLoader) {
        super(1, 0);
        this.mFileLoader = fileLoader;
    }

    public final EncodedData readLocalData(Consumer<EncodedImage, ImageRequest> consumer, boolean z, SchemeInfo schemeInfo, String str) throws Exception {
        ImageRequest context = consumer.getContext();
        ResponseData responseDataLoad = this.mFileLoader.load(schemeInfo, str, context.getLoaderExtras());
        if (context.isCancelled()) {
            UnitedLog.m78575i("LocalFile", context, "Request is cancelled before reading file", new Object[0]);
            consumer.onCancellation();
            responseDataLoad.release();
            return null;
        }
        StreamResultHandler streamResultHandler = new StreamResultHandler(consumer, responseDataLoad.length, z ? 0 : context.getProgressUpdateStep());
        EncodedData encodedDataTransformFrom = EncodedData.transformFrom(responseDataLoad, streamResultHandler);
        if (streamResultHandler.isCancellationCalled()) {
            return null;
        }
        return encodedDataTransformFrom;
    }

    @Override // com.taobao.rxm.produce.ChainProducer
    public boolean conductResult(Consumer<EncodedImage, ImageRequest> consumer) {
        boolean z;
        ImageRequest context = consumer.getContext();
        ImageUriInfo imageUriInfo = context.getImageUriInfo();
        ImageUriInfo secondaryUriInfo = context.getSecondaryUriInfo();
        SchemeInfo schemeInfo = imageUriInfo.getSchemeInfo();
        char c = schemeInfo.isLocalUri() ? (char) 1 : (secondaryUriInfo == null || !secondaryUriInfo.getSchemeInfo().isLocalUri()) ? (char) 0 : (char) 2;
        if (c == 0) {
            return false;
        }
        String path = imageUriInfo.getPath();
        onConductStart(consumer);
        UnitedLog.m78571e("Phenix", "LocalImage started.", context);
        EncodedData localData = null;
        if (c != 1) {
            if (c == 2) {
                try {
                    path = secondaryUriInfo.getPath();
                    localData = readLocalData(consumer, true, secondaryUriInfo.getSchemeInfo(), path);
                    consumer.getContext().disableSecondary();
                    Object[] objArr = new Object[1];
                    objArr[0] = Boolean.valueOf(localData != null && localData.isAvailable());
                    UnitedLog.m78569dp("LocalFile", path, "load file(secondary) result=%B", objArr);
                } catch (Exception e) {
                    UnitedLog.m78574ep("LocalFile", path, "load file(secondary) error=%s", e);
                }
            }
            z = false;
        } else {
            try {
                localData = readLocalData(consumer, false, schemeInfo, path);
                Object[] objArr2 = new Object[1];
                objArr2[0] = Boolean.valueOf(localData != null && localData.isAvailable());
                UnitedLog.m78569dp("LocalFile", path, "load file result=%B", objArr2);
            } catch (Exception e2) {
                UnitedLog.m78574ep("LocalFile", path, "load file error=%s", e2);
                consumer.onFailure(e2);
            }
            z = true;
        }
        String str = path;
        onConductFinish(consumer, z);
        UnitedLog.m78571e("Phenix", "LocalImage Finished.", context);
        if (localData != null) {
            if (z) {
                context.getStatistics().setSize(localData.length);
                context.getStatistics().mRspDeflateSize = localData.length;
                FullTraceHelper.recordRspProcessStart(context.getStatistics());
            }
            EncodedImage encodedImage = new EncodedImage(localData, str, 1, true, imageUriInfo.getImageExtension());
            encodedImage.isSecondary = c == 2;
            consumer.onNewResult(encodedImage, z);
        }
        return z;
    }
}
