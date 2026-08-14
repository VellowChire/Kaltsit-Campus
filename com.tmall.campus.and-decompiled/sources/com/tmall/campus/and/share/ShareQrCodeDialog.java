package com.tmall.campus.and.share;

import android.app.Activity;
import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.graphics.Bitmap;
import android.media.MediaScannerConnection;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.provider.MediaStore;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.EncodeHintType;
import com.google.zxing.MultiFormatWriter;
import com.google.zxing.common.BitMatrix;
import com.luck.picture.lib.config.PictureMimeType;
import com.taobao.android.weex_ability.page.WeexContainerFragment;
import com.tmall.campus.p1499ui.R$dimen;
import com.tmall.campus.p1499ui.ViewExtensionsKt;
import com.tmall.campus.p1499ui.base.BaseDialogFragment;
import com.tmall.campus.p1499ui.util.Resource;
import com.tmall.campus.permission.PermissionManager;
import com.tmall.campus.permission.PermissionState;
import com.tmall.campus.permission.RTPermissions;
import com.tmall.campus.utils.ToastUtils;
import com.tmall.campus.utils.extensions.CoroutineExtensionsKt;
import java.io.File;
import java.io.FileOutputStream;
import java.io.OutputStream;
import java.util.Hashtable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.p1590io.CloseableKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import mtopsdk.common.util.SymbolExpUtil;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ShareQrCodeDialog.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u0000 !2\u00020\u0001:\u0001!B\u0005¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0017\u001a\u00020\u0004H\u0002J\b\u0010\u0018\u001a\u00020\u0019H\u0016J\b\u0010\u001a\u001a\u00020\u001bH\u0016J\b\u0010\u001c\u001a\u00020\u001bH\u0016J\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u001bH\u0082@¢\u0006\u0002\u0010\u001dJ\u000e\u0010\u001e\u001a\u00020\u001fH\u0082@¢\u0006\u0002\u0010\u001dJ\b\u0010 \u001a\u00020\u001bH\u0002R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R#\u0010\u0005\u001a\n \u0007*\u0004\u0018\u00010\u00060\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\b\u0010\tR#\u0010\f\u001a\n \u0007*\u0004\u0018\u00010\u00060\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000b\u001a\u0004\b\r\u0010\tR\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R#\u0010\u0011\u001a\n \u0007*\u0004\u0018\u00010\u00120\u00128BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\u000b\u001a\u0004\b\u0013\u0010\u0014¨\u0006\""}, m86443d2 = {"Lcom/tmall/campus/and/share/ShareQrCodeDialog;", "Lcom/tmall/campus/ui/base/BaseDialogFragment;", "()V", "code", "", "ivClose", "Landroidx/appcompat/widget/AppCompatImageView;", "kotlin.jvm.PlatformType", "getIvClose", "()Landroidx/appcompat/widget/AppCompatImageView;", "ivClose$delegate", "Lkotlin/Lazy;", "ivQrCode", "getIvQrCode", "ivQrCode$delegate", "qrCodeBitmap", "Landroid/graphics/Bitmap;", "saveImage", "Landroid/widget/TextView;", "getSaveImage", "()Landroid/widget/TextView;", "saveImage$delegate", "createQRCode", "content", "getDialogLayoutId", "", WeexContainerFragment.KEY_INIT_DATA, "", "initView", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "saveImageBelowVersionQ", "", "saveImageToAlbum", "Companion", "campus_share_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
@SourceDebugExtension({"SMAP\nShareQrCodeDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ShareQrCodeDialog.kt\ncom/tmall/campus/and/share/ShareQrCodeDialog\n+ 2 Bitmap.kt\nandroidx/core/graphics/BitmapKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,180:1\n94#2:181\n1#3:182\n*S KotlinDebug\n*F\n+ 1 ShareQrCodeDialog.kt\ncom/tmall/campus/and/share/ShareQrCodeDialog\n*L\n86#1:181\n*E\n"})
public final class ShareQrCodeDialog extends BaseDialogFragment {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Nullable
    public String code;

    @Nullable
    public Bitmap qrCodeBitmap;

    /* JADX INFO: renamed from: ivQrCode$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy ivQrCode = LazyKt__LazyJVMKt.lazy(new Function0<AppCompatImageView>() { // from class: com.tmall.campus.and.share.ShareQrCodeDialog$ivQrCode$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final AppCompatImageView invoke() {
            return (AppCompatImageView) this.this$0.getRootView().findViewById(R$id.iv_qrcode);
        }
    });

    /* JADX INFO: renamed from: ivClose$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy ivClose = LazyKt__LazyJVMKt.lazy(new Function0<AppCompatImageView>() { // from class: com.tmall.campus.and.share.ShareQrCodeDialog$ivClose$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final AppCompatImageView invoke() {
            return (AppCompatImageView) this.this$0.getRootView().findViewById(R$id.iv_close);
        }
    });

    /* JADX INFO: renamed from: saveImage$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy saveImage = LazyKt__LazyJVMKt.lazy(new Function0<TextView>() { // from class: com.tmall.campus.and.share.ShareQrCodeDialog.saveImage.2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final TextView invoke() {
            return (TextView) ShareQrCodeDialog.this.getRootView().findViewById(R$id.tv_save_img);
        }
    });

    /* JADX INFO: compiled from: ShareQrCodeDialog.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[PermissionState.values().length];
            try {
                iArr[PermissionState.DENY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PermissionState.UNKNOWN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[PermissionState.ALLOWED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public final AppCompatImageView getIvQrCode() {
        return (AppCompatImageView) this.ivQrCode.getValue();
    }

    public final AppCompatImageView getIvClose() {
        return (AppCompatImageView) this.ivClose.getValue();
    }

    public final TextView getSaveImage() {
        return (TextView) this.saveImage.getValue();
    }

    /* JADX INFO: compiled from: ShareQrCodeDialog.kt */
    @Metadata(m86442d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0004R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\b"}, m86443d2 = {"Lcom/tmall/campus/and/share/ShareQrCodeDialog$Companion;", "", "()V", "KEY_QRCODE", "", "newInstance", "Lcom/tmall/campus/and/share/ShareQrCodeDialog;", "code", "campus_share_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Companion() {
        }

        @NotNull
        public final ShareQrCodeDialog newInstance(@NotNull String code) {
            Intrinsics.checkNotNullParameter(code, "code");
            ShareQrCodeDialog shareQrCodeDialog = new ShareQrCodeDialog();
            Bundle bundle = new Bundle();
            bundle.putString("qrcode", code);
            shareQrCodeDialog.setArguments(bundle);
            return shareQrCodeDialog;
        }
    }

    @Override // com.tmall.campus.p1499ui.base.BaseDialogFragment
    public void initData() {
        super.initData();
        Bundle arguments = getArguments();
        this.code = arguments != null ? arguments.getString("qrcode") : null;
    }

    @Override // com.tmall.campus.p1499ui.base.BaseDialogFragment
    public void initView() {
        super.initView();
        getRootView();
        AppCompatImageView ivClose = getIvClose();
        Intrinsics.checkNotNullExpressionValue(ivClose, "<get-ivClose>(...)");
        ViewExtensionsKt.setOnThrottleClickListener(ivClose, new Function0<Unit>() { // from class: com.tmall.campus.and.share.ShareQrCodeDialog$initView$1$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                this.this$0.dismiss();
            }
        });
        String str = this.code;
        if (str != null) {
            this.qrCodeBitmap = createQRCode(str);
            getIvQrCode().setImageBitmap(this.qrCodeBitmap);
        }
        TextView saveImage = getSaveImage();
        Intrinsics.checkNotNullExpressionValue(saveImage, "<get-saveImage>(...)");
        ViewExtensionsKt.setOnThrottleClickListener(saveImage, new Function0<Unit>() { // from class: com.tmall.campus.and.share.ShareQrCodeDialog$initView$1$3
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                this.this$0.saveImageToAlbum();
            }
        });
    }

    public final Bitmap createQRCode(String content) {
        try {
            MultiFormatWriter multiFormatWriter = new MultiFormatWriter();
            Hashtable hashtable = new Hashtable();
            hashtable.put(EncodeHintType.CHARACTER_SET, SymbolExpUtil.CHARSET_UTF8);
            hashtable.put(EncodeHintType.MARGIN, 0);
            BitMatrix bitMatrixEncode = multiFormatWriter.encode(content, BarcodeFormat.QR_CODE, (int) Resource.getDimens(R$dimen.dp_200), (int) Resource.getDimens(R$dimen.dp_200), hashtable);
            int width = bitMatrixEncode.getWidth();
            int height = bitMatrixEncode.getHeight();
            int[] iArr = new int[width * height];
            for (int i = 0; i < height; i++) {
                int i2 = i * width;
                for (int i3 = 0; i3 < width; i3++) {
                    iArr[i2 + i3] = bitMatrixEncode.get(i3, i) ? -16777216 : -1;
                }
            }
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.RGB_565);
            Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(width, height, config)");
            bitmapCreateBitmap.setPixels(iArr, 0, width, 0, 0, width, height);
            return bitmapCreateBitmap;
        } catch (Exception unused) {
            return null;
        }
    }

    public final void saveImageToAlbum() {
        Context context;
        if (Build.VERSION.SDK_INT < 29) {
            Context context2 = getContext();
            Activity activity = context2 instanceof Activity ? (Activity) context2 : null;
            PermissionState permissionState = activity != null ? RTPermissions.getPermissionState(activity, PermissionManager.INSTANCE.getStoragePermissions()) : null;
            int i = permissionState == null ? -1 : WhenMappings.$EnumSwitchMapping$0[permissionState.ordinal()];
            if (i == 1) {
                ToastUtils.showToast$default(Resource.getString(R$string.save_album_permission), 0, 2, null);
                return;
            }
            if (i == 2) {
                RTPermissions.requestAlbum(new Function1<Boolean, Unit>() { // from class: com.tmall.campus.and.share.ShareQrCodeDialog.saveImageToAlbum.2
                    {
                        super(1);
                    }

                    /* JADX INFO: renamed from: com.tmall.campus.and.share.ShareQrCodeDialog$saveImageToAlbum$2$1, reason: invalid class name */
                    /* JADX INFO: compiled from: ShareQrCodeDialog.kt */
                    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
                    @DebugMetadata(m86452c = "com.tmall.campus.and.share.ShareQrCodeDialog$saveImageToAlbum$2$1", m86453f = "ShareQrCodeDialog.kt", m86454i = {}, m86455l = {102}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
                    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                        int label;
                        final /* synthetic */ ShareQrCodeDialog this$0;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        public AnonymousClass1(ShareQrCodeDialog shareQrCodeDialog, Continuation<? super AnonymousClass1> continuation) {
                            super(2, continuation);
                            this.this$0 = shareQrCodeDialog;
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        @NotNull
                        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                            return new AnonymousClass1(this.this$0, continuation);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        @Nullable
                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
                        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
                            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        @Nullable
                        public final Object invokeSuspend(@NotNull Object obj) {
                            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                            int i = this.label;
                            if (i == 0) {
                                ResultKt.throwOnFailure(obj);
                                ShareQrCodeDialog shareQrCodeDialog = this.this$0;
                                this.label = 1;
                                if (shareQrCodeDialog.saveImageBelowVersionQ(this) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                            } else {
                                if (i != 1) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                ResultKt.throwOnFailure(obj);
                            }
                            return Unit.INSTANCE;
                        }
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                        invoke(bool.booleanValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(boolean z) {
                        if (z) {
                            Context context3 = ShareQrCodeDialog.this.getContext();
                            if (context3 != null) {
                                CoroutineExtensionsKt.launch$default(context3, (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1(ShareQrCodeDialog.this, null), 3, (Object) null);
                                return;
                            }
                            return;
                        }
                        ToastUtils.showToast$default(Resource.getString(R$string.save_album_permission), 0, 2, null);
                    }
                });
                return;
            } else {
                if (i == 3 && (context = getContext()) != null) {
                    CoroutineExtensionsKt.launch$default(context, (CoroutineContext) null, (CoroutineStart) null, new C212993(null), 3, (Object) null);
                    return;
                }
                return;
            }
        }
        Context context3 = getContext();
        if (context3 != null) {
            CoroutineExtensionsKt.launch$default(context3, (CoroutineContext) null, (CoroutineStart) null, new C213004(null), 3, (Object) null);
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.and.share.ShareQrCodeDialog$saveImageToAlbum$3 */
    /* JADX INFO: compiled from: ShareQrCodeDialog.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.and.share.ShareQrCodeDialog$saveImageToAlbum$3", m86453f = "ShareQrCodeDialog.kt", m86454i = {}, m86455l = {108}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C212993 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C212993(Continuation<? super C212993> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return ShareQrCodeDialog.this.new C212993(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C212993) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ShareQrCodeDialog shareQrCodeDialog = ShareQrCodeDialog.this;
                this.label = 1;
                if (shareQrCodeDialog.saveImageBelowVersionQ(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.and.share.ShareQrCodeDialog$saveImageToAlbum$4 */
    /* JADX INFO: compiled from: ShareQrCodeDialog.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.and.share.ShareQrCodeDialog$saveImageToAlbum$4", m86453f = "ShareQrCodeDialog.kt", m86454i = {}, m86455l = {113}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C213004 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C213004(Continuation<? super C213004> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return ShareQrCodeDialog.this.new C213004(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C213004) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ShareQrCodeDialog shareQrCodeDialog = ShareQrCodeDialog.this;
                this.label = 1;
                if (shareQrCodeDialog.saveImage(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.and.share.ShareQrCodeDialog$saveImageBelowVersionQ$2 */
    /* JADX INFO: compiled from: ShareQrCodeDialog.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.and.share.ShareQrCodeDialog$saveImageBelowVersionQ$2", m86453f = "ShareQrCodeDialog.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C212972 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Object>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        public C212972(Continuation<? super C212972> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            C212972 c212972 = ShareQrCodeDialog.this.new C212972(continuation);
            c212972.L$0 = obj;
            return c212972;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Object mo86887invoke(CoroutineScope coroutineScope, Continuation<? super Object> continuation) {
            return invoke2(coroutineScope, (Continuation<Object>) continuation);
        }

        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<Object> continuation) {
            return ((C212972) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            try {
                String str = "course_qrcode_" + System.currentTimeMillis() + PictureMimeType.PNG;
                File externalStoragePublicDirectory = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_PICTURES);
                if (!externalStoragePublicDirectory.exists()) {
                    externalStoragePublicDirectory.mkdirs();
                }
                File file = new File(externalStoragePublicDirectory, str);
                FileOutputStream fileOutputStream = new FileOutputStream(file);
                ShareQrCodeDialog shareQrCodeDialog = ShareQrCodeDialog.this;
                try {
                    Bitmap bitmap = shareQrCodeDialog.qrCodeBitmap;
                    if (bitmap != null) {
                        Boxing.boxBoolean(bitmap.compress(Bitmap.CompressFormat.JPEG, 100, fileOutputStream));
                    }
                    fileOutputStream.flush();
                    MediaScannerConnection.scanFile(shareQrCodeDialog.getContext(), new String[]{file.getAbsolutePath()}, new String[]{"image/png"}, null);
                    Job jobLaunch$default = BuildersKt__Builders_commonKt.launch$default(coroutineScope, Dispatchers.getMain(), null, new ShareQrCodeDialog$saveImageBelowVersionQ$2$1$1(null), 2, null);
                    CloseableKt.closeFinally(fileOutputStream, null);
                    return jobLaunch$default;
                } finally {
                }
            } catch (Exception unused) {
                ToastUtils.showToast$default(Resource.getString(R$string.save_qrcode_failed), 0, 2, null);
                return Unit.INSTANCE;
            }
        }
    }

    public final Object saveImageBelowVersionQ(Continuation<Object> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C212972(null), continuation);
    }

    /* JADX INFO: renamed from: com.tmall.campus.and.share.ShareQrCodeDialog$saveImage$5 */
    /* JADX INFO: compiled from: ShareQrCodeDialog.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.and.share.ShareQrCodeDialog$saveImage$5", m86453f = "ShareQrCodeDialog.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C212965 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C212965(Continuation<? super C212965> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return ShareQrCodeDialog.this.new C212965(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C212965) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            ContentResolver contentResolver;
            ContentResolver contentResolver2;
            OutputStream outputStreamOpenOutputStream;
            ContentResolver contentResolver3;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            try {
                long jCurrentTimeMillis = System.currentTimeMillis();
                ContentValues contentValues = new ContentValues();
                contentValues.put("_display_name", "course_qrcode_" + jCurrentTimeMillis + PictureMimeType.PNG);
                contentValues.put("mime_type", "image/png");
                contentValues.put("relative_path", "Pictures");
                contentValues.put("is_pending", Boxing.boxInt(1));
                Context context = ShareQrCodeDialog.this.getContext();
                Uri uriInsert = (context == null || (contentResolver3 = context.getContentResolver()) == null) ? null : contentResolver3.insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, contentValues);
                if (uriInsert == null) {
                    return null;
                }
                ShareQrCodeDialog shareQrCodeDialog = ShareQrCodeDialog.this;
                Context context2 = shareQrCodeDialog.getContext();
                if (context2 != null && (contentResolver2 = context2.getContentResolver()) != null && (outputStreamOpenOutputStream = contentResolver2.openOutputStream(uriInsert)) != null) {
                    try {
                        Bitmap bitmap = shareQrCodeDialog.qrCodeBitmap;
                        if (bitmap != null) {
                            Boxing.boxBoolean(bitmap.compress(Bitmap.CompressFormat.PNG, 100, outputStreamOpenOutputStream));
                        }
                        CloseableKt.closeFinally(outputStreamOpenOutputStream, null);
                    } finally {
                    }
                }
                contentValues.clear();
                contentValues.put("is_pending", Boxing.boxInt(0));
                Context context3 = shareQrCodeDialog.getContext();
                if (context3 != null && (contentResolver = context3.getContentResolver()) != null) {
                    Boxing.boxInt(contentResolver.update(uriInsert, contentValues, null, null));
                }
                ToastUtils.showToast$default(Resource.getString(R$string.save_qrcode_success), 0, 2, null);
                return Unit.INSTANCE;
            } catch (Exception unused) {
                ToastUtils.showToast$default(Resource.getString(R$string.save_qrcode_failed), 0, 2, null);
                return Unit.INSTANCE;
            }
        }
    }

    public final Object saveImage(Continuation<? super Unit> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C212965(null), continuation);
    }

    @Override // com.tmall.campus.p1499ui.base.BaseDialogFragment
    public int getDialogLayoutId() {
        return R$layout.dialog_share_qrcode;
    }
}
