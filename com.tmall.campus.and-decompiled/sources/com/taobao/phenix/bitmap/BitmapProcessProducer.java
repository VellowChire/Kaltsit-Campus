package com.taobao.phenix.bitmap;

import android.graphics.Bitmap;
import android.os.Build;
import android.text.TextUtils;
import com.taobao.pexode.Pexode;
import com.taobao.pexode.PexodeResult;
import com.taobao.pexode.mimetype.DefaultMimeTypes;
import com.taobao.pexode.mimetype.MimeType;
import com.taobao.phenix.common.UnitedLog;
import com.taobao.phenix.entity.DecodedImage;
import com.taobao.phenix.entity.EncodedData;
import com.taobao.phenix.entity.EncodedImage;
import com.taobao.phenix.intf.Phenix;
import com.taobao.phenix.manager.CacheManager;
import com.taobao.phenix.manager.HomePageCacheManager;
import com.taobao.phenix.manager.TradeCacheManager;
import com.taobao.phenix.request.ImageRequest;
import com.taobao.phenix.request.ImageStatistics;
import com.taobao.rxm.common.Releasable;
import com.taobao.rxm.consume.Consumer;
import com.taobao.rxm.produce.BaseChainProducer;
import java.io.ByteArrayOutputStream;

/* JADX INFO: loaded from: classes6.dex */
public class BitmapProcessProducer extends BaseChainProducer<DecodedImage, DecodedImage, ImageRequest> {
    @Override // com.taobao.rxm.produce.BaseChainProducer
    public /* bridge */ /* synthetic */ void consumeNewResult(Consumer consumer, boolean z, Releasable releasable) {
        consumeNewResult((Consumer<DecodedImage, ImageRequest>) consumer, z, (DecodedImage) releasable);
    }

    public BitmapProcessProducer() {
        super(1, 2);
    }

    public final Bitmap scaleLargeBitmap(Bitmap bitmap, EncodedImage encodedImage) {
        int i;
        int i2;
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        if (width > height) {
            i2 = encodedImage.targetWidth;
            i = (height * i2) / width;
        } else {
            i = encodedImage.targetHeight;
            i2 = (width * i) / height;
        }
        UnitedLog.m78573e("Phenix", "BitmapProcessProducer outWidth " + i2 + ", outHeight " + i + ", actualW " + width + ", actualH " + height + ", path = " + encodedImage.path, new Object[0]);
        if (width <= i2 && height <= i) {
            return null;
        }
        try {
            return Bitmap.createScaledBitmap(bitmap, i2, i, true);
        } catch (Throwable unused) {
            return null;
        }
    }

    public final byte[] compressScaledBitmap(ImageRequest imageRequest, Bitmap bitmap, EncodedImage encodedImage) {
        MimeType mimeType = encodedImage.getMimeType();
        boolean z = Build.VERSION.SDK_INT == 28 && Phenix.NO_USE_WEBP_FORMAT;
        if (mimeType == null || z) {
            return null;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(10240);
        if (DefaultMimeTypes.PNG.isSame(mimeType) || DefaultMimeTypes.PNG_A.isSame(mimeType)) {
            bitmap.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
            return byteArrayOutputStream.toByteArray();
        }
        if (DefaultMimeTypes.JPEG.isSame(mimeType)) {
            bitmap.compress(Bitmap.CompressFormat.JPEG, 100, byteArrayOutputStream);
            return byteArrayOutputStream.toByteArray();
        }
        if ((!DefaultMimeTypes.WEBP.isSame(mimeType) && !DefaultMimeTypes.WEBP_A.isSame(mimeType)) || !Pexode.canSystemSupport(mimeType)) {
            return null;
        }
        bitmap.compress(Bitmap.CompressFormat.WEBP, 100, byteArrayOutputStream);
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        MimeType mimeType2 = DefaultMimeTypes.WEBP_A;
        if (!mimeType2.isSame(mimeType) || mimeType2.isMyHeader(byteArray)) {
            return byteArray;
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0060  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void resultImage(Consumer<DecodedImage, ImageRequest> consumer, DecodedImage decodedImage, boolean z) {
        Bitmap bitmapProcess;
        DecodedImage decodedImage2;
        ImageRequest context = consumer.getContext();
        EncodedImage encodedImage = decodedImage.getEncodedImage();
        boolean zSupportIntermediate = context.supportIntermediate();
        onConsumeStart(consumer, z);
        if ((z || zSupportIntermediate) && decodedImage.isStaticBitmap()) {
            Bitmap bitmap = decodedImage.getBitmap();
            BitmapProcessor[] bitmapProcessors = context.getBitmapProcessors();
            if (bitmapProcessors == null || bitmapProcessors.length <= 0) {
                bitmapProcess = bitmap;
            } else {
                bitmapProcess = bitmap;
                for (BitmapProcessor bitmapProcessor : bitmapProcessors) {
                    if (bitmapProcessor != null && (bitmapProcess = bitmapProcessor.process(context.getPath(), BitmapSupplier.getInstance(), bitmapProcess)) == null) {
                        decodedImage.release();
                        consumer.onFailure(new Throwable("processed result bitmap cannot be null!"));
                        return;
                    }
                }
            }
            decodedImage2 = bitmap != bitmapProcess ? new DecodedImage(decodedImage.getEncodedImage(), bitmapProcess) : decodedImage;
        }
        onConsumeFinish(consumer, decodedImage2 != decodedImage, z);
        consumer.onNewResult(decodedImage2, z);
        if (!Phenix.instance().readDecodedCache() || encodedImage == null) {
            return;
        }
        if (Phenix.instance().readDecodedCacheForCards() && TextUtils.equals("32001", context.getStatistics().mBizId)) {
            TradeCacheManager.getInstance().saveBitmapToCache(context.getStatistics().mBizId, context.getMemoryCacheKey(), decodedImage2.getBitmap());
        } else if (Phenix.instance().optHomeDecodeCache()) {
            HomePageCacheManager.getInstance().saveBitmapToCache(consumer.getContext().getSceneName(), context.getMemoryCacheKey(), decodedImage2.getBitmap());
        } else {
            CacheManager.getInstance().saveBitmapToCache(consumer.getContext().getModuleName(), context.getMemoryCacheKey(), decodedImage2.getBitmap());
        }
    }

    public void consumeNewResult(Consumer<DecodedImage, ImageRequest> consumer, boolean z, DecodedImage decodedImage) {
        EncodedImage encodedImage = decodedImage.getEncodedImage();
        if (encodedImage == null || !decodedImage.isStaticBitmap() || encodedImage.sizeLevel != 4) {
            resultImage(consumer, decodedImage, z);
            return;
        }
        ImageRequest context = consumer.getContext();
        if (z) {
            onConductStart(consumer);
        }
        Bitmap bitmap = decodedImage.getBitmap();
        Bitmap bitmapScaleLargeBitmap = context.getStatistics().mHighQuality ? null : scaleLargeBitmap(bitmap, encodedImage);
        if (bitmapScaleLargeBitmap != null) {
            if (bitmapScaleLargeBitmap != bitmap) {
                bitmap.recycle();
            }
            byte[] bArrCompressScaledBitmap = compressScaledBitmap(context, bitmapScaleLargeBitmap, encodedImage);
            if (bArrCompressScaledBitmap != null && bArrCompressScaledBitmap.length > 0) {
                encodedImage.release();
                encodedImage = encodedImage.cloneExcept(new EncodedData(bArrCompressScaledBitmap, 0, bArrCompressScaledBitmap.length), 1, true);
            }
            decodedImage = new DecodedImage(encodedImage, bitmapScaleLargeBitmap);
        }
        if (z) {
            onConductFinish(consumer, bitmapScaleLargeBitmap != null);
        }
        resultImage(consumer, decodedImage, z);
    }

    @Override // com.taobao.rxm.produce.ChainProducer
    public boolean conductResult(Consumer<DecodedImage, ImageRequest> consumer) {
        Bitmap bitmapFromCache;
        if (Phenix.instance().isUseNewThreadModel() || !Phenix.instance().readDecodedCache()) {
            return false;
        }
        ImageRequest context = consumer.getContext();
        String memoryCacheKey = context.getMemoryCacheKey();
        String str = context.getStatistics().mBizId;
        String moduleName = consumer.getContext().getModuleName();
        if (Phenix.instance().readDecodedCacheForCards() && "32001".equals(str)) {
            bitmapFromCache = TradeCacheManager.getInstance().getBitmapFromCache(str, memoryCacheKey);
        } else if (Phenix.instance().optHomeDecodeCache()) {
            bitmapFromCache = HomePageCacheManager.getInstance().getBitmapFromCache(consumer.getContext().getSceneName(), context.getMemoryCacheKey());
            if (bitmapFromCache != null) {
                UnitedLog.m78572e("Phenix", "BitmapProcessProducer hit local cache from HomePageCacheManager " + context.getSceneName() + ", " + context.getMemoryCacheKey(), context, true);
            }
        } else {
            bitmapFromCache = CacheManager.getInstance().getBitmapFromCache(moduleName, memoryCacheKey);
            if (bitmapFromCache != null) {
                UnitedLog.m78572e("Phenix", "BitmapProcessProducer hit local cache from CacheManager " + moduleName + ", " + context.getMemoryCacheKey(), context, true);
            }
        }
        if (bitmapFromCache == null) {
            return false;
        }
        if (bitmapFromCache.isRecycled()) {
            UnitedLog.m78572e("Phenix", "BitmapProcessProducer bitmap is recycle " + context.getSceneName() + ", " + context.getMemoryCacheKey(), context, true);
            return false;
        }
        DecodedImage decodedImage = new DecodedImage(null, PexodeResult.wrap(bitmapFromCache).bitmap);
        context.getStatistics().fromType(ImageStatistics.FromType.FROM_FAST_DISK_CACHE);
        createFullTrack(consumer);
        consumer.onNewResult(decodedImage, true);
        if (Phenix.instance().readDecodedCacheForCards() && TextUtils.equals("32001", context.getStatistics().mBizId)) {
            TradeCacheManager.getInstance().saveBitmapToCache(str, context.getMemoryCacheKey(), bitmapFromCache);
        } else {
            CacheManager.getInstance().saveBitmapToCache(moduleName, context.getMemoryCacheKey(), bitmapFromCache);
        }
        return true;
    }

    public final void createFullTrack(Consumer<DecodedImage, ImageRequest> consumer) {
        Phenix.instance().getImageFlowMonitor();
    }
}
