package com.taobao.android;

import android.content.Context;
import android.graphics.drawable.BitmapDrawable;
import com.taobao.phenix.builder.BitmapPoolBuilder;
import com.taobao.phenix.builder.BytesPoolBuilder;
import com.taobao.phenix.builder.DiskCacheBuilder;
import com.taobao.phenix.builder.FileLoaderBuilder;
import com.taobao.phenix.builder.HttpLoaderBuilder;
import com.taobao.phenix.builder.MemCacheBuilder;
import com.taobao.phenix.builder.SchedulerBuilder;
import com.taobao.phenix.cache.CacheKeyInspector;
import com.taobao.phenix.chain.ImageDecodingListener;
import com.taobao.phenix.decode.EncodedDataInspector;
import com.taobao.phenix.entity.ResponseData;
import com.taobao.phenix.intf.ImageInfo;
import com.taobao.phenix.intf.Phenix;
import com.taobao.phenix.intf.PhenixTicket;
import com.taobao.phenix.intf.PrefetchCreator;
import com.taobao.phenix.loader.LocalSchemeHandler;
import com.taobao.phenix.request.ImageFlowMonitor;
import com.taobao.phenix.strategy.ModuleStrategySupplier;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class PhenixAdapter implements AliImageInterface {
    private final Phenix mPhenix;

    public PhenixAdapter(Phenix phenix) {
        this.mPhenix = phenix;
    }

    public static Phenix instance() {
        return Phenix.instance();
    }

    public boolean isGenericTypeCheckEnabled() {
        return this.mPhenix.isGenericTypeCheckEnabled();
    }

    public void skipGenericTypeCheck(boolean skip) {
        this.mPhenix.skipGenericTypeCheck(skip);
    }

    public Context applicationContext() {
        return this.mPhenix.applicationContext();
    }

    public EncodedDataInspector getEncodedDataInspector() {
        this.mPhenix.getEncodedDataInspector();
        return null;
    }

    public void setCacheKeyInspector(CacheKeyInspector inspector) {
        this.mPhenix.setCacheKeyInspector(inspector);
    }

    public void setImageFlowMonitor(ImageFlowMonitor imageFlowMonitor) {
        this.mPhenix.setImageFlowMonitor(imageFlowMonitor);
    }

    public void setModuleStrategySupplier(ModuleStrategySupplier supplier) {
        this.mPhenix.setModuleStrategySupplier(supplier);
    }

    public void setEncodedDataInspector(EncodedDataInspector inspector) {
        this.mPhenix.setEncodedDataInspector(inspector);
    }

    public boolean registerLocalSchemeHandler(LocalSchemeHandler handler) {
        return this.mPhenix.registerLocalSchemeHandler(handler);
    }

    public boolean unregisterLocalSchemeHandler(LocalSchemeHandler handler) {
        return this.mPhenix.unregisterLocalSchemeHandler(handler);
    }

    public List<LocalSchemeHandler> getExtendedSchemeHandlers() {
        return this.mPhenix.getExtendedSchemeHandlers();
    }

    public MemCacheBuilder memCacheBuilder() {
        return this.mPhenix.memCacheBuilder();
    }

    public DiskCacheBuilder diskCacheBuilder() {
        return this.mPhenix.diskCacheBuilder();
    }

    public FileLoaderBuilder fileLoaderBuilder() {
        return this.mPhenix.fileLoaderBuilder();
    }

    public SchedulerBuilder schedulerBuilder() {
        return this.mPhenix.schedulerBuilder();
    }

    public HttpLoaderBuilder httpLoaderBuilder() {
        return this.mPhenix.httpLoaderBuilder();
    }

    public BytesPoolBuilder bytesPoolBuilder() {
        return this.mPhenix.bytesPoolBuilder();
    }

    public BitmapPoolBuilder bitmapPoolBuilder() {
        return this.mPhenix.bitmapPoolBuilder();
    }

    public Phenix with(Context context) {
        return this.mPhenix.with(context);
    }

    public void build() {
        this.mPhenix.build();
    }

    public Phenix scaleWithLargeImage(boolean isOpen) {
        return this.mPhenix.scaleWithLargeImage(isOpen);
    }

    public Phenix preloadWithLowImage(boolean isOpen) {
        return this.mPhenix.preloadWithLowImage(isOpen);
    }

    public AliImageCreatorInterface load(String moduleName, String url, CacheKeyInspector inspector) {
        return new PhenixCreatorAdapter(this.mPhenix.load(moduleName, url, inspector));
    }

    public AliImageCreatorInterface load(String url, CacheKeyInspector inspector) {
        return new PhenixCreatorAdapter(this.mPhenix.load(url, inspector));
    }

    public AliImageCreatorInterface load(String moduleName, String url) {
        return new PhenixCreatorAdapter(this.mPhenix.load(moduleName, url));
    }

    @Override // com.taobao.android.AliImageInterface
    public AliImageCreatorInterface load(String url) {
        return new PhenixCreatorAdapter(this.mPhenix.load(url));
    }

    public PrefetchCreator preload(String moduleName, List<String> urls) {
        return this.mPhenix.preload(moduleName, urls);
    }

    public boolean clearMemory(String urlOrKey, boolean isKey) {
        return this.mPhenix.clearMemory(urlOrKey, isKey);
    }

    public boolean clearCache(String moduleName, String url) {
        return this.mPhenix.clearCache(moduleName, url);
    }

    @Deprecated
    public void clearCache(String url) {
        this.mPhenix.clearCache(url);
    }

    public void clearAll() {
        this.mPhenix.clearAll();
    }

    @Deprecated
    public void cancel(PhenixTicket t) {
        this.mPhenix.cancel(t);
    }

    @Deprecated
    public BitmapDrawable fetchMemCache(String url) {
        return this.mPhenix.fetchMemCache(url);
    }

    public ResponseData fetchDiskCache(String moduleName, String urlOrDirectKey, int directCatalog, boolean isDirectKey) {
        return this.mPhenix.fetchDiskCache(moduleName, urlOrDirectKey, directCatalog, isDirectKey);
    }

    @Deprecated
    public List<ImageInfo> hasCategorys(String url) {
        return this.mPhenix.hasCategorys(url);
    }

    public void setImageDecodingListener(ImageDecodingListener listener) {
        this.mPhenix.setImageDecodingListener(listener);
    }

    @Deprecated
    public void shutdown() {
        this.mPhenix.shutdown();
    }
}
