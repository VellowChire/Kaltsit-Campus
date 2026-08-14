package com.taobao.phenix.chain;

import com.taobao.phenix.bitmap.BitmapProcessProducer;
import com.taobao.phenix.bitmap.CacheProcessProducer;
import com.taobao.phenix.builder.ChainBuilders;
import com.taobao.phenix.cache.disk.DiskCacheReader;
import com.taobao.phenix.cache.disk.DiskCacheSupplier;
import com.taobao.phenix.cache.disk.DiskCacheWriter;
import com.taobao.phenix.cache.memory.MemoryCacheProducer;
import com.taobao.phenix.cache.memory.NonOpMemoryCache;
import com.taobao.phenix.cache.memory.PassableBitmapDrawable;
import com.taobao.phenix.common.UnitedLog;
import com.taobao.phenix.decode.DecodeProducer;
import com.taobao.phenix.entity.DecodedImage;
import com.taobao.phenix.loader.file.DefaultFileLoader;
import com.taobao.phenix.loader.file.LocalImageProducer;
import com.taobao.phenix.loader.network.DefaultHttpLoader;
import com.taobao.phenix.loader.network.NetworkImageProducer;
import com.taobao.phenix.request.ImageRequest;
import com.taobao.rxm.common.ChainProducerBuilder;
import com.taobao.rxm.produce.Producer;
import com.taobao.rxm.produce.RequestMultiplexProducer;
import com.taobao.rxm.schedule.SchedulerSupplier;
import com.taobao.tcommon.core.Preconditions;

/* JADX INFO: loaded from: classes6.dex */
public class NormalChainProducerSupplier {
    public final ChainBuilders mChainBuilders;
    public Producer<PassableBitmapDrawable, ImageRequest> mHeadProducer;
    public Producer<PassableBitmapDrawable, ImageRequest> mPreBuildProducer;
    public SchedulerSupplier mSchedulerSupplier;
    public boolean mUseNewThreadModel = false;
    public boolean mLimitMaxDecodeRunning = true;

    public NormalChainProducerSupplier(ChainBuilders chainBuilders) {
        Preconditions.checkNotNull(chainBuilders, "ChainBuilders cannot be NULL when DrawableChainProducerSupplier constructed");
        this.mChainBuilders = chainBuilders;
    }

    public SchedulerSupplier getSchedulerSupplierUsedInProducer() {
        return this.mSchedulerSupplier;
    }

    public synchronized void buildChain() {
        try {
            if (this.mHeadProducer == null) {
                this.mSchedulerSupplier = this.mChainBuilders.schedulerBuilder().limitMaxDecodeRunning(this.mLimitMaxDecodeRunning).build();
                boolean zIsGenericTypeCheckEnabled = this.mChainBuilders.isGenericTypeCheckEnabled();
                if (this.mUseNewThreadModel) {
                    ChainProducerBuilder next = ChainProducerBuilder.newBuilderWithHead(new MemoryCacheProducer(this.mChainBuilders.memCacheBuilder().build()), zIsGenericTypeCheckEnabled).next(new CacheProcessProducer()).next(new RequestMultiplexProducer(DecodedImage.class).produceOn(this.mSchedulerSupplier.forCpuBound()));
                    DiskCacheSupplier diskCacheSupplierBuild = this.mChainBuilders.diskCacheBuilder().build();
                    this.mChainBuilders.diskCacheKVBuilder().build();
                    ChainProducerBuilder next2 = next.next(new DiskCacheWriter(diskCacheSupplierBuild, null)).next(new BitmapProcessProducer()).next(new DecodeProducer().consumeOn(this.mSchedulerSupplier.forDecode())).next(new LocalImageProducer(this.mChainBuilders.fileLoaderBuilder().build()));
                    DiskCacheSupplier diskCacheSupplierBuild2 = this.mChainBuilders.diskCacheBuilder().build();
                    this.mChainBuilders.diskCacheKVBuilder().build();
                    this.mHeadProducer = next2.next(new DiskCacheReader(diskCacheSupplierBuild2, null)).next(new NetworkImageProducer(this.mChainBuilders.httpLoaderBuilder().build())).build();
                } else {
                    ChainProducerBuilder next3 = ChainProducerBuilder.newBuilderWithHead(new MemoryCacheProducer(this.mChainBuilders.memCacheBuilder().build()), zIsGenericTypeCheckEnabled).next(new RequestMultiplexProducer(DecodedImage.class));
                    DiskCacheSupplier diskCacheSupplierBuild3 = this.mChainBuilders.diskCacheBuilder().build();
                    this.mChainBuilders.diskCacheKVBuilder().build();
                    ChainProducerBuilder next4 = next3.next(new DiskCacheWriter(diskCacheSupplierBuild3, null)).next(new BitmapProcessProducer()).next(new DecodeProducer().consumeOn(this.mSchedulerSupplier.forDecode())).next(new LocalImageProducer(this.mChainBuilders.fileLoaderBuilder().build()).produceOn(this.mSchedulerSupplier.forCpuBound()));
                    DiskCacheSupplier diskCacheSupplierBuild4 = this.mChainBuilders.diskCacheBuilder().build();
                    this.mChainBuilders.diskCacheKVBuilder().build();
                    this.mHeadProducer = next4.next(new DiskCacheReader(diskCacheSupplierBuild4, null)).next(new NetworkImageProducer(this.mChainBuilders.httpLoaderBuilder().build())).build();
                }
                this.mPreBuildProducer = null;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized Producer<PassableBitmapDrawable, ImageRequest> get() {
        try {
            Producer<PassableBitmapDrawable, ImageRequest> producer = this.mHeadProducer;
            if (producer != null) {
                return producer;
            }
            if (this.mPreBuildProducer == null) {
                this.mSchedulerSupplier = new DefaultSchedulerSupplier(null, 0, 6, 8, 5, 1500, 3, 5, 2, -1, true);
                this.mPreBuildProducer = ChainProducerBuilder.newBuilderWithHead(new MemoryCacheProducer(new NonOpMemoryCache()), this.mChainBuilders.isGenericTypeCheckEnabled()).next(new RequestMultiplexProducer(DecodedImage.class)).next(new DecodeProducer().consumeOn(this.mSchedulerSupplier.forDecode())).next(new LocalImageProducer(new DefaultFileLoader()).produceOn(this.mSchedulerSupplier.forCpuBound())).next(new NetworkImageProducer(new DefaultHttpLoader())).build();
            }
            UnitedLog.m78579w("NormalChain", "use temporary chain producer before Phenix.instance().build() calling", new Object[0]);
            return this.mPreBuildProducer;
        } catch (Throwable th) {
            throw th;
        }
    }
}
