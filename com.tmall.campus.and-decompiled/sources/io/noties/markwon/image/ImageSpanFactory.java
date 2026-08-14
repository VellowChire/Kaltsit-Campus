package io.noties.markwon.image;

import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.fluid.afm.func.IImageClickCallback;
import io.noties.markwon.MarkwonConfiguration;
import io.noties.markwon.Prop;
import io.noties.markwon.RenderProps;
import io.noties.markwon.SpanFactory;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes8.dex */
public class ImageSpanFactory implements SpanFactory {
    public static final String TAG = "MD_ImageSpanFactory";
    public ConcurrentHashMap<String, AsyncDrawableSpan> cacheAsyncDrawableSpan = new ConcurrentHashMap<>();
    private IImageClickCallback mClickCallback;
    private boolean mIsStreamOutput;

    @Override // io.noties.markwon.SpanFactory
    @Nullable
    public Object getSpans(@NonNull MarkwonConfiguration markwonConfiguration, @NonNull RenderProps renderProps) {
        Prop<String> prop = ImageProps.DESTINATION;
        String strRequire = prop.require(renderProps);
        ConcurrentHashMap<String, AsyncDrawableSpan> concurrentHashMap = this.cacheAsyncDrawableSpan;
        AsyncDrawableSpan asyncDrawableSpan = concurrentHashMap.get(strRequire);
        Log.d(TAG, " destination = " + strRequire + " cacheSpan = " + asyncDrawableSpan + "isStreamOutput = " + this.mIsStreamOutput);
        if (isIsStreamOutput() && asyncDrawableSpan != null) {
            Log.d(TAG, "ready to set cacheSpan");
            return asyncDrawableSpan;
        }
        Log.d(TAG, "set new AsyncDrawableSpan");
        AsyncDrawableSpan asyncDrawableSpan2 = new AsyncDrawableSpan(markwonConfiguration.theme(), new AsyncDrawable(prop.require(renderProps), markwonConfiguration.asyncDrawableLoader(), markwonConfiguration.imageSizeResolver(), ImageProps.IMAGE_SIZE.get(renderProps)), 2, ImageProps.REPLACEMENT_TEXT_IS_LINK.get(renderProps, Boolean.FALSE).booleanValue(), this.mClickCallback);
        concurrentHashMap.put(strRequire, asyncDrawableSpan2);
        return asyncDrawableSpan2;
    }

    public void setImageCallback(IImageClickCallback iImageClickCallback) {
        this.mClickCallback = iImageClickCallback;
    }

    private boolean isIsStreamOutput() {
        return this.mIsStreamOutput;
    }

    public void onStreamOutStateChanged(boolean z) {
        this.mIsStreamOutput = z;
    }
}
