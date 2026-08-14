package com.taobao.android.megadesign.anim.lottie.delegate;

import android.content.Context;
import android.content.res.AssetManager;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.drawable.BitmapDrawable;
import android.util.Base64;
import android.view.View;
import com.airbnb.lottie.ImageAssetDelegate;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.LottieImageAsset;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.p1574uc.webview.internal.interfaces.IWebViewExtension;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.dinamicx.DXError;
import com.taobao.android.dinamicx.DXRenderOptions;
import com.taobao.android.dinamicx.DXResult;
import com.taobao.android.dinamicx.DXRootView;
import com.taobao.android.dinamicx.widget.utils.DXScreenTool;
import com.taobao.android.uilike.p1465dx.DxConfig;
import com.taobao.android.uilike.p1465dx.DxViewWrapper;
import com.taobao.android.uilike.p1465dx.IDxViewWrapperCallback;
import com.taobao.android.weex_framework.util.AtomString;
import com.taobao.phenix.intf.Phenix;
import com.taobao.phenix.intf.event.FailPhenixEvent;
import com.taobao.phenix.intf.event.IPhenixListener;
import com.taobao.phenix.intf.event.SuccPhenixEvent;
import com.taobao.tao.log.TLog;
import io.unicorn.embedding.android.FlutterActivityLaunchConfigs;
import java.io.IOException;
import java.io.InputStream;
import java.math.BigInteger;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.Charsets;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: MAImageDelegate.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(m86441bv = {1, 0, 3}, m86442d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\b\u0016\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\bJ\u0014\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u0016J\u001a\u0010\u001d\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010\u001b\u001a\u00020\u001cH\u0016J\u001c\u0010 \u001a\u0004\u0018\u00010!2\u0006\u0010\"\u001a\u00020\u00052\b\u0010#\u001a\u0004\u0018\u00010\nH\u0002J$\u0010$\u001a\u0004\u0018\u00010\u001a2\b\u0010%\u001a\u0004\u0018\u00010\u001a2\u0006\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020'H\u0016R\u0014\u0010\t\u001a\u00020\nX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018¨\u0006)"}, m86443d2 = {"Lcom/taobao/android/megadesign/anim/lottie/delegate/MAImageDelegate;", "Lcom/airbnb/lottie/ImageAssetDelegate;", AtomString.ATOM_EXT_context, "Landroid/content/Context;", "replacementImages", "Lcom/alibaba/fastjson/JSONArray;", "drawable", "Lcom/airbnb/lottie/LottieDrawable;", "(Landroid/content/Context;Lcom/alibaba/fastjson/JSONArray;Lcom/airbnb/lottie/LottieDrawable;)V", "TAG", "", "getTAG", "()Ljava/lang/String;", "getContext", "()Landroid/content/Context;", "setContext", "(Landroid/content/Context;)V", "getDrawable", "()Lcom/airbnb/lottie/LottieDrawable;", "setDrawable", "(Lcom/airbnb/lottie/LottieDrawable;)V", "getReplacementImages", "()Lcom/alibaba/fastjson/JSONArray;", "setReplacementImages", "(Lcom/alibaba/fastjson/JSONArray;)V", "fetchBitmap", "Landroid/graphics/Bitmap;", FlutterActivityLaunchConfigs.EXTRA_RENDER_TYPE_ASSET, "Lcom/airbnb/lottie/LottieImageAsset;", "getBitmapFormView", "view", "Landroid/view/View;", "getConfigById", "Lcom/alibaba/fastjson/JSONObject;", "data", "id", "resizeBitmapIfNeeded", IWebViewExtension.SNAPSHOT_BUNDLE_KEY_BITMAP, "width", "", "height", "megaDesign_release"}, m86444k = 1, m86445mv = {1, 4, 1})
public class MAImageDelegate implements ImageAssetDelegate {

    @NotNull
    private final String TAG;

    @NotNull
    private Context context;

    @Nullable
    private LottieDrawable drawable;

    @NotNull
    private JSONArray replacementImages;

    public MAImageDelegate(@NotNull Context context, @NotNull JSONArray replacementImages, @Nullable LottieDrawable lottieDrawable) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(replacementImages, "replacementImages");
        this.context = context;
        this.replacementImages = replacementImages;
        this.drawable = lottieDrawable;
        this.TAG = "MAImageDelegate";
    }

    @NotNull
    public final Context getContext() {
        return this.context;
    }

    @Nullable
    public final LottieDrawable getDrawable() {
        return this.drawable;
    }

    @NotNull
    public final JSONArray getReplacementImages() {
        return this.replacementImages;
    }

    public final void setContext(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "<set-?>");
        this.context = context;
    }

    public final void setDrawable(@Nullable LottieDrawable lottieDrawable) {
        this.drawable = lottieDrawable;
    }

    public final void setReplacementImages(@NotNull JSONArray jSONArray) {
        Intrinsics.checkNotNullParameter(jSONArray, "<set-?>");
        this.replacementImages = jSONArray;
    }

    @NotNull
    public final String getTAG() {
        return this.TAG;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [T, com.alibaba.fastjson.JSONObject] */
    @Nullable
    public Bitmap fetchBitmap(@Nullable final LottieImageAsset asset) {
        Bitmap bitmapDecodeStream;
        if (asset == null) {
            return null;
        }
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        ?? configById = getConfigById(this.replacementImages, asset.getId());
        objectRef.element = configById;
        if (configById == 0) {
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inScaled = true;
            options.inDensity = 160;
            String filename = asset.getFileName();
            Intrinsics.checkNotNullExpressionValue(filename, "filename");
            if (StringsKt__StringsJVMKt.startsWith$default(filename, "data:", false, 2, null) && StringsKt__StringsKt.indexOf$default((CharSequence) filename, "base64,", 0, false, 6, (Object) null) > 0) {
                try {
                    String strSubstring = filename.substring(StringsKt__StringsKt.indexOf$default((CharSequence) filename, DinamicTokenizer.TokenCMA, 0, false, 6, (Object) null) + 1);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "(this as java.lang.String).substring(startIndex)");
                    byte[] bArrDecode = Base64.decode(strSubstring, 0);
                    return BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length, options);
                } catch (IllegalArgumentException e) {
                    String str = this.TAG;
                    TLog.loge(str, str, "Unable to decode image. " + e);
                    return null;
                }
            }
            try {
                LottieDrawable lottieDrawable = this.drawable;
                String imageAssetsFolder = lottieDrawable != null ? lottieDrawable.getImageAssetsFolder() : null;
                if (!(true ^ (imageAssetsFolder == null || StringsKt__StringsJVMKt.isBlank(imageAssetsFolder)))) {
                    throw new IllegalStateException("You must set an images folder before loading an image. Set it with LottieComposition#setImagesFolder or LottieDrawable#setImagesFolder".toString());
                }
                AssetManager assets = this.context.getAssets();
                LottieDrawable lottieDrawable2 = this.drawable;
                try {
                    return resizeBitmapIfNeeded(BitmapFactory.decodeStream(assets.open(Intrinsics.stringPlus(lottieDrawable2 != null ? lottieDrawable2.getImageAssetsFolder() : null, filename)), null, options), asset.getWidth(), asset.getHeight());
                } catch (IllegalArgumentException e2) {
                    TLog.loge(this.TAG, this.TAG, "Unable to decode image. " + e2);
                    return null;
                }
            } catch (IOException e3) {
                String str2 = this.TAG;
                TLog.loge(str2, str2, "Unable to open asset. " + e3);
                return null;
            }
        }
        try {
            String string = configById.getString("type");
            if (string == null) {
                return null;
            }
            int iHashCode = string.hashCode();
            if (iHashCode == 3220) {
                if (!string.equals("dx")) {
                    return null;
                }
                final Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
                objectRef2.element = null;
                JSONObject jSONObject = new JSONObject();
                JSONObject jSONObject2 = new JSONObject();
                MessageDigest messageDigest = MessageDigest.getInstance("MD5");
                String string2 = ((JSONObject) objectRef.element).getString("source");
                Intrinsics.checkNotNullExpressionValue(string2, "result.getString(\"source\")");
                Charset charset = Charsets.UTF_8;
                if (string2 == null) {
                    throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
                }
                byte[] bytes = string2.getBytes(charset);
                Intrinsics.checkNotNullExpressionValue(bytes, "(this as java.lang.String).getBytes(charset)");
                jSONObject2.put("name", new BigInteger(1, messageDigest.digest(bytes)).toString(16));
                jSONObject2.put("version", 1);
                jSONObject2.put("url", ((JSONObject) objectRef.element).getString("source"));
                jSONObject.put("template", jSONObject2);
                final DxViewWrapper dxViewWrapper = new DxViewWrapper(this.context, new DxConfig(jSONObject), "megaDesign", null, null, null);
                final DXRenderOptions dXRenderOptionsBuild = new DXRenderOptions.Builder().build();
                dxViewWrapper.createView(new IDxViewWrapperCallback() { // from class: com.taobao.android.megadesign.anim.lottie.delegate.MAImageDelegate.fetchBitmap.3
                    /* JADX WARN: Type inference failed for: r9v6, types: [T, android.graphics.Bitmap] */
                    @Override // com.taobao.android.uilike.p1465dx.IDxViewWrapperCallback
                    public void onCreateView(@NotNull DXRootView dxRootView) {
                        Intrinsics.checkNotNullParameter(dxRootView, "dxRootView");
                        DXResult<DXRootView> dXResultRenderTemplate = dxViewWrapper.getDxEngine().renderTemplate(MAImageDelegate.this.getContext(), dxRootView, dxRootView.getDxTemplateItem(), (JSONObject) null, -1, dXRenderOptionsBuild);
                        Intrinsics.checkNotNullExpressionValue(dXResultRenderTemplate, "wrapper.getDxEngine().re…                    opts)");
                        if (dXResultRenderTemplate.result == null || dXResultRenderTemplate.hasError()) {
                            return;
                        }
                        try {
                            Ref.ObjectRef objectRef3 = objectRef2;
                            MAImageDelegate mAImageDelegate = MAImageDelegate.this;
                            DXRootView dXRootView = dXResultRenderTemplate.result;
                            Intrinsics.checkNotNull(dXRootView);
                            objectRef3.element = mAImageDelegate.getBitmapFormView(dXRootView, asset);
                        } catch (Throwable th) {
                            TLog.loge(MAImageDelegate.this.getTAG(), MAImageDelegate.this.getTAG(), "Unable to decode view to bitmap. " + th);
                        }
                    }

                    @Override // com.taobao.android.uilike.p1465dx.IDxViewWrapperCallback
                    public void onError(@NotNull String msg, @Nullable DXError dxError) {
                        Intrinsics.checkNotNullParameter(msg, "msg");
                        TLog.loge(MAImageDelegate.this.getTAG(), MAImageDelegate.this.getTAG(), "create dx view error. " + dxError);
                    }
                });
                return (Bitmap) objectRef2.element;
            }
            if (iHashCode == 116079) {
                if (!string.equals("url")) {
                    return null;
                }
                final Ref.ObjectRef objectRef3 = new Ref.ObjectRef();
                objectRef3.element = null;
                Phenix.instance().load(((JSONObject) objectRef.element).getString("source")).succListener(new IPhenixListener<SuccPhenixEvent>() { // from class: com.taobao.android.megadesign.anim.lottie.delegate.MAImageDelegate.fetchBitmap.1
                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Type inference failed for: r6v6, types: [T, android.graphics.Bitmap] */
                    @Override // com.taobao.phenix.intf.event.IPhenixListener
                    public final boolean onHappen(SuccPhenixEvent it) {
                        try {
                            Ref.ObjectRef objectRef4 = objectRef3;
                            MAImageDelegate mAImageDelegate = MAImageDelegate.this;
                            Intrinsics.checkNotNullExpressionValue(it, "it");
                            BitmapDrawable drawable = it.getDrawable();
                            Intrinsics.checkNotNullExpressionValue(drawable, "it.drawable");
                            objectRef4.element = mAImageDelegate.resizeBitmapIfNeeded(drawable.getBitmap(), asset.getWidth(), asset.getHeight());
                            return true;
                        } catch (Throwable th) {
                            TLog.loge(MAImageDelegate.this.getTAG(), MAImageDelegate.this.getTAG(), "resize image (" + ((JSONObject) objectRef.element).getString("source") + ") failed. " + th);
                            return true;
                        }
                    }
                }).failListener(new IPhenixListener<FailPhenixEvent>() { // from class: com.taobao.android.megadesign.anim.lottie.delegate.MAImageDelegate.fetchBitmap.2
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // com.taobao.phenix.intf.event.IPhenixListener
                    public final boolean onHappen(FailPhenixEvent failPhenixEvent) {
                        TLog.loge(MAImageDelegate.this.getTAG(), MAImageDelegate.this.getTAG(), "load url (" + ((JSONObject) objectRef.element).getString("source") + ") failed.");
                        return false;
                    }
                }).fetch();
                return (Bitmap) objectRef3.element;
            }
            if (iHashCode != 93121264 || !string.equals(FlutterActivityLaunchConfigs.EXTRA_RENDER_TYPE_ASSET)) {
                return null;
            }
            BitmapFactory.Options options2 = new BitmapFactory.Options();
            options2.inScaled = true;
            options2.inDensity = 160;
            try {
                InputStream inputStreamOpen = this.context.getAssets().open(((JSONObject) objectRef.element).getString("source"));
                Intrinsics.checkNotNullExpressionValue(inputStreamOpen, "context.assets.open(result.getString(\"source\"))");
                try {
                    bitmapDecodeStream = BitmapFactory.decodeStream(inputStreamOpen, null, options2);
                } catch (IllegalArgumentException e4) {
                    TLog.loge(this.TAG, this.TAG, "Unable to decode image. " + e4);
                    bitmapDecodeStream = null;
                }
                return resizeBitmapIfNeeded(bitmapDecodeStream, asset.getWidth(), asset.getHeight());
            } catch (IOException e5) {
                String str3 = this.TAG;
                TLog.loge(str3, str3, "open asset (" + ((JSONObject) objectRef.element).getString("source") + ") failed. " + e5);
                return null;
            }
        } catch (Throwable th) {
            String str4 = this.TAG;
            TLog.loge(str4, str4, "fetchBitmap image (" + ((JSONObject) objectRef.element).toString() + ") error. " + th);
            return null;
        }
    }

    @Nullable
    public Bitmap resizeBitmapIfNeeded(@Nullable Bitmap bitmap, int width, int height) {
        if (bitmap == null) {
            return null;
        }
        if (bitmap.getWidth() == width && bitmap.getHeight() == height) {
            return bitmap;
        }
        Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap, width, height, true);
        bitmap.recycle();
        return bitmapCreateScaledBitmap;
    }

    @Nullable
    public Bitmap getBitmapFormView(@NotNull View view, @NotNull LottieImageAsset asset) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(asset, "asset");
        view.measure(View.MeasureSpec.makeMeasureSpec(DXScreenTool.getScreenWidth(this.context), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(DXScreenTool.getScreenHeight(this.context), Integer.MIN_VALUE));
        view.layout(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight());
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(view.getWidth(), view.getHeight(), Bitmap.Config.ARGB_8888);
        view.draw(new Canvas(bitmapCreateBitmap));
        return resizeBitmapIfNeeded(bitmapCreateBitmap, asset.getWidth(), asset.getHeight());
    }

    private final JSONObject getConfigById(JSONArray data, String id) {
        if (id != null && id.length() != 0) {
            for (Object obj : data) {
                JSONObject jSONObject = (JSONObject) (!(obj instanceof JSONObject) ? null : obj);
                if (jSONObject != null && jSONObject.containsKey(id)) {
                    return (JSONObject) obj;
                }
            }
        }
        return null;
    }
}
