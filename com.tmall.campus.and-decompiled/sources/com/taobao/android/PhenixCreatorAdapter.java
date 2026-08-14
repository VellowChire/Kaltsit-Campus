package com.taobao.android;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import com.taobao.phenix.bitmap.BitmapProcessor;
import com.taobao.phenix.intf.PhenixCreator;
import com.taobao.phenix.intf.event.IRetryHandlerOnFailure;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class PhenixCreatorAdapter implements AliImageCreatorInterface {
    private final PhenixCreator mPhenixCreator;

    public PhenixCreatorAdapter(PhenixCreator phenixCreator) {
        this.mPhenixCreator = phenixCreator;
    }

    public static BitmapProcessor[] genBitmapProcessors(AliBitmapProcessor... bitmapProcessors) {
        BitmapProcessor[] bitmapProcessorArr = new BitmapProcessor[bitmapProcessors.length];
        for (int i = 0; i < bitmapProcessors.length; i++) {
            bitmapProcessorArr[i] = new AliBitmapProcessorAdapter(bitmapProcessors[i]);
        }
        return bitmapProcessorArr;
    }

    public String url() {
        return this.mPhenixCreator.url();
    }

    @Override // com.taobao.android.AliImageCreatorInterface
    public AliImageCreatorInterface placeholder(int placeholderResId) {
        this.mPhenixCreator.placeholder(placeholderResId);
        return this;
    }

    @Override // com.taobao.android.AliImageCreatorInterface
    public AliImageCreatorInterface placeholder(Drawable placeholderDrawable) {
        this.mPhenixCreator.placeholder(placeholderDrawable);
        return this;
    }

    @Override // com.taobao.android.AliImageCreatorInterface
    public AliImageCreatorInterface error(int errorResId) {
        this.mPhenixCreator.error(errorResId);
        return this;
    }

    @Override // com.taobao.android.AliImageCreatorInterface
    public AliImageCreatorInterface error(Drawable errorDrawable) {
        this.mPhenixCreator.error(errorDrawable);
        return this;
    }

    public AliImageCreatorInterface onlyCache() {
        this.mPhenixCreator.onlyCache();
        return this;
    }

    public static int[] getScreenSize(Context context) {
        return PhenixCreator.getScreenSize(context);
    }

    public AliImageCreatorInterface memOnly(boolean memOnly) {
        this.mPhenixCreator.memOnly(memOnly);
        return this;
    }

    public AliImageCreatorInterface skipCache() {
        this.mPhenixCreator.skipCache();
        return this;
    }

    public AliImageCreatorInterface preloadWithSmall(boolean allowed) {
        this.mPhenixCreator.preloadWithSmall(allowed);
        return this;
    }

    public AliImageCreatorInterface scaleFromLarge(boolean allowed) {
        this.mPhenixCreator.scaleFromLarge(allowed);
        return this;
    }

    public AliImageCreatorInterface memoryCachePriority(int priority) {
        this.mPhenixCreator.memoryCachePriority(priority);
        return this;
    }

    public AliImageCreatorInterface diskCachePriority(int priority) {
        this.mPhenixCreator.diskCachePriority(priority);
        return this;
    }

    public AliImageCreatorInterface schedulePriority(int priority) {
        this.mPhenixCreator.schedulePriority(priority);
        return this;
    }

    @Deprecated
    public AliImageCreatorInterface notSharedDrawable(boolean isNotShared) {
        this.mPhenixCreator.notSharedDrawable(isNotShared);
        return this;
    }

    public AliImageCreatorInterface releasableDrawable(boolean releasable) {
        this.mPhenixCreator.releasableDrawable(releasable);
        return this;
    }

    public AliImageCreatorInterface asThumbnail(int type, boolean useOriginIfNotExist) {
        this.mPhenixCreator.asThumbnail(type, useOriginIfNotExist);
        return this;
    }

    public AliImageCreatorInterface bitmapProcessors(AliBitmapProcessor... processors) {
        this.mPhenixCreator.bitmapProcessors(genBitmapProcessors(processors));
        return this;
    }

    public AliImageCreatorInterface forceAnimationToBeStatic(boolean forced) {
        this.mPhenixCreator.forceAnimationToBeStatic(forced);
        return this;
    }

    public AliImageCreatorInterface secondary(String path) {
        this.mPhenixCreator.secondary(path);
        return this;
    }

    public AliImageCreatorInterface setOpenTraceContext(Map<String, String> contextMap) {
        this.mPhenixCreator.setOpenTraceContext(contextMap);
        return this;
    }

    @Deprecated
    public AliImageCreatorInterface setCacheKey4PlaceHolder(String cacheKey4PlaceHolder) {
        this.mPhenixCreator.setCacheKey4PlaceHolder(cacheKey4PlaceHolder);
        return this;
    }

    public AliImageCreatorInterface addLoaderExtra(String key, String value) {
        this.mPhenixCreator.addLoaderExtra(key, value);
        return this;
    }

    @Override // com.taobao.android.AliImageCreatorInterface
    public AliImageCreatorInterface failListener(AliImageListener<AliImageFailEvent> listener) {
        this.mPhenixCreator.failListener(new AliImageFailListenerAdapter(listener));
        return this;
    }

    @Override // com.taobao.android.AliImageCreatorInterface
    public AliImageCreatorInterface succListener(AliImageListener<AliImageSuccEvent> listener) {
        this.mPhenixCreator.succListener(new AliImageSuccListenerAdapter(listener));
        return this;
    }

    public AliImageCreatorInterface retryHandler(IRetryHandlerOnFailure handlerOnFailure) {
        this.mPhenixCreator.retryHandler(handlerOnFailure);
        return this;
    }

    @Override // com.taobao.android.AliImageCreatorInterface
    public AliImageTicketInterface into(ImageView view) {
        return new PhenixTicketAdapter(this.mPhenixCreator.into(view));
    }

    @Override // com.taobao.android.AliImageCreatorInterface
    public AliImageTicketInterface into(ImageView view, float scaleRatio) {
        return new PhenixTicketAdapter(this.mPhenixCreator.into(view, scaleRatio));
    }

    @Override // com.taobao.android.AliImageCreatorInterface
    public AliImageTicketInterface into(ImageView view, int defaultMaxWidth, int defaultMaxHeight) {
        return new PhenixTicketAdapter(this.mPhenixCreator.into(view, defaultMaxWidth, defaultMaxHeight));
    }

    public AliImageCreatorInterface limitSize(View view) {
        this.mPhenixCreator.limitSize(view);
        return this;
    }

    public AliImageCreatorInterface limitSize(View view, int defaultMaxWidth, int defaultMaxHeight) {
        this.mPhenixCreator.limitSize(view, defaultMaxWidth, defaultMaxHeight);
        return this;
    }

    @Override // com.taobao.android.AliImageCreatorInterface
    public AliImageTicketInterface fetch() {
        return new PhenixTicketAdapter(this.mPhenixCreator.fetch());
    }

    public IRetryHandlerOnFailure getRetryHandlerOnFailure() {
        return this.mPhenixCreator.getRetryHandlerOnFailure();
    }

    @Deprecated
    public AliImageCreatorInterface setImageStrategyInfo(Object info) {
        this.mPhenixCreator.setImageStrategyInfo(info);
        return this;
    }
}
