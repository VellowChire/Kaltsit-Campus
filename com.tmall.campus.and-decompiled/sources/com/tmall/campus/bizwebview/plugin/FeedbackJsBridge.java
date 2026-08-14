package com.tmall.campus.bizwebview.plugin;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.taobao.windvane.jsbridge.WVApiPlugin;
import android.taobao.windvane.jsbridge.WVCallBackContext;
import android.util.Base64;
import com.taobao.android.weex_framework.adapter.IMUSWeexWatchAdapter;
import com.tmall.campus.logger.Logger;
import com.tmall.campus.utils.FileUtils;
import com.tmall.campus.utils.extensions.WindVaneExtensionsKt;
import com.tmall.campus.utils.p1502kv.KVPreferences;
import com.tmall.campus.webview.annotations.Version;
import java.io.ByteArrayOutputStream;
import java.io.FileNotFoundException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: compiled from: FeedbackJsBridge.kt */
/* JADX INFO: loaded from: classes7.dex */
@Version(1)
@Metadata(m86442d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0003\b\u0007\u0018\u0000 \u000f2\u00020\u0001:\u0001\u000fB\u0005¢\u0006\u0002\u0010\u0002J&\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0016J\u0012\u0010\n\u001a\u00020\u000b2\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0002J\u0012\u0010\f\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000e\u001a\u00020\u0006H\u0002¨\u0006\u0010"}, m86443d2 = {"Lcom/tmall/campus/bizwebview/plugin/FeedbackJsBridge;", "Landroid/taobao/windvane/jsbridge/WVApiPlugin;", "()V", IMUSWeexWatchAdapter.RECORD_EXECUTE, "", "action", "", "params", "callback", "Landroid/taobao/windvane/jsbridge/WVCallBackContext;", "getScreenshot", "", "loadAndCompressBitmap", "", "filePath", "Companion", "biz_webview_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class FeedbackJsBridge extends WVApiPlugin {
    @Override // android.taobao.windvane.jsbridge.WVApiPlugin
    public boolean execute(@Nullable String action, @Nullable String params, @Nullable WVCallBackContext callback) {
        Logger.d$default(Logger.INSTANCE, "FeedbackJsBridge", "execute: " + action, null, 4, null);
        if (Intrinsics.areEqual(action, "getScreenshot")) {
            getScreenshot(callback);
            return true;
        }
        if (callback == null) {
            return true;
        }
        WindVaneExtensionsKt.safeError$default(callback, "the method: " + action + " is not supported!", null, null, 6, null);
        return true;
    }

    /* JADX INFO: renamed from: com.tmall.campus.bizwebview.plugin.FeedbackJsBridge$getScreenshot$1 */
    /* JADX INFO: compiled from: FeedbackJsBridge.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.bizwebview.plugin.FeedbackJsBridge$getScreenshot$1", m86453f = "FeedbackJsBridge.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C215351 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ WVCallBackContext $callback;
        int label;
        final /* synthetic */ FeedbackJsBridge this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C215351(WVCallBackContext wVCallBackContext, FeedbackJsBridge feedbackJsBridge, Continuation<? super C215351> continuation) {
            super(2, continuation);
            this.$callback = wVCallBackContext;
            this.this$0 = feedbackJsBridge;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C215351(this.$callback, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C215351) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            JSONObject jSONObject = new JSONObject();
            try {
                String str = (String) KVPreferences.INSTANCE.get("last_screenshot_uri", "");
                FileUtils fileUtils = FileUtils.INSTANCE;
                Context context = this.$callback.getWebview().getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                Uri uri = Uri.parse(str);
                Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
                String fileFromUri$default = FileUtils.readFileFromUri$default(fileUtils, context, uri, null, null, 12, null);
                if (fileFromUri$default != null && fileFromUri$default.length() != 0) {
                    String strEncodeToString = Base64.encodeToString(this.this$0.loadAndCompressBitmap(fileFromUri$default), 0);
                    if (strEncodeToString == null) {
                        WindVaneExtensionsKt.safeError$default(this.$callback, "result is null", null, null, 6, null);
                        return Unit.INSTANCE;
                    }
                    jSONObject.put("screenshot", strEncodeToString);
                    WindVaneExtensionsKt.safeSuccess(this.$callback, jSONObject);
                    return Unit.INSTANCE;
                }
                WindVaneExtensionsKt.safeError$default(this.$callback, "file path is null or empty", null, null, 6, null);
                return Unit.INSTANCE;
            } catch (FileNotFoundException unused) {
                WindVaneExtensionsKt.safeError$default(this.$callback, "file not found", null, null, 6, null);
                return Unit.INSTANCE;
            } catch (Exception e) {
                e.printStackTrace();
                WindVaneExtensionsKt.safeError$default(this.$callback, "read file error", null, null, 6, null);
                return Unit.INSTANCE;
            }
        }
    }

    public final void getScreenshot(WVCallBackContext callback) {
        if (callback != null) {
            WindVaneExtensionsKt.launch$default(callback, Dispatchers.getIO(), null, new C215351(callback, this, null), 2, null);
        }
    }

    public final byte[] loadAndCompressBitmap(String filePath) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeFile(filePath, options);
        options.inSampleSize = 2;
        options.inJustDecodeBounds = false;
        Bitmap bitmapDecodeFile = BitmapFactory.decodeFile(filePath, options);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        bitmapDecodeFile.compress(Bitmap.CompressFormat.JPEG, 100, byteArrayOutputStream);
        return byteArrayOutputStream.toByteArray();
    }
}
