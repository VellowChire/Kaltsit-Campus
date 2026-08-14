package com.tmall.campus.bizwebview.p1486ui;

import android.annotation.SuppressLint;
import android.content.ActivityNotFoundException;
import android.content.ClipData;
import android.content.ContentValues;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.provider.MediaStore;
import android.util.Log;
import android.view.View;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentManager;
import com.alibaba.dingpaas.aim.AIMFileMimeType;
import com.didi.drouter.annotation.Router;
import com.luck.picture.lib.config.PictureMimeType;
import com.tmall.campus.bizwebview.R$id;
import com.tmall.campus.bizwebview.R$layout;
import com.tmall.campus.bizwebview.plugin.Navigator;
import com.tmall.campus.p1499ui.R$string;
import com.tmall.campus.p1499ui.util.Resource;
import com.tmall.campus.p1499ui.widget.CampusTitleBar;
import com.tmall.campus.p1499ui.widget.dialog.NormalConfirmDialog;
import com.tmall.campus.permission.PermissionState;
import com.tmall.campus.permission.RTPermissions;
import com.tmall.campus.route.JumpPathUtils;
import com.unionpay.tsmservice.mini.data.Constant;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsJVMKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: NativeWebActivity.kt */
/* JADX INFO: loaded from: classes7.dex */
@Router(path = "/system/web")
@Metadata(m86442d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 #2\u00020\u0001:\u0001#B\u0005¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0014\u001a\u00020\u0015H\u0002J\b\u0010\u0016\u001a\u00020\u0017H\u0002J\"\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001a2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dH\u0014J\u0012\u0010\u001e\u001a\u00020\u00172\b\u0010\u001f\u001a\u0004\u0018\u00010 H\u0015J\b\u0010!\u001a\u00020\u0017H\u0002J\b\u0010\"\u001a\u00020\u0017H\u0002R\u001c\u0010\u0003\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\b\u001a\u00020\t8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\n\u0010\u000bR\u001b\u0010\u000e\u001a\u00020\u000f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\r\u001a\u0004\b\u0010\u0010\u0011¨\u0006$"}, m86443d2 = {"Lcom/tmall/campus/bizwebview/ui/NativeWebActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "()V", "fileUpLoadCallback", "Landroid/webkit/ValueCallback;", "", "Landroid/net/Uri;", "imageUri", "titleBar", "Lcom/tmall/campus/ui/widget/CampusTitleBar;", "getTitleBar", "()Lcom/tmall/campus/ui/widget/CampusTitleBar;", "titleBar$delegate", "Lkotlin/Lazy;", "webView", "Landroid/webkit/WebView;", "getWebView", "()Landroid/webkit/WebView;", "webView$delegate", "createImageUri", "fileName", "", "noResultForCallback", "", "onActivityResult", "requestCode", "", Constant.KEY_RESULT_CODE, "data", "Landroid/content/Intent;", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "openFileSelection", "showPermissionDialog", "Companion", "biz_webview_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
@SourceDebugExtension({"SMAP\nNativeWebActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NativeWebActivity.kt\ncom/tmall/campus/bizwebview/ui/NativeWebActivity\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,200:1\n1#2:201\n37#3,2:202\n*S KotlinDebug\n*F\n+ 1 NativeWebActivity.kt\ncom/tmall/campus/bizwebview/ui/NativeWebActivity\n*L\n196#1:202,2\n*E\n"})
public final class NativeWebActivity extends AppCompatActivity {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final Lazy<String[]> TAKE_PHOTO_PERMISSION$delegate = LazyKt__LazyJVMKt.lazy(new Function0<String[]>() { // from class: com.tmall.campus.bizwebview.ui.NativeWebActivity$Companion$TAKE_PHOTO_PERMISSION$2
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final String[] invoke() {
            return new String[]{"android.permission.CAMERA", "android.permission.READ_EXTERNAL_STORAGE"};
        }
    });

    @Nullable
    public ValueCallback<Uri[]> fileUpLoadCallback;

    @Nullable
    public Uri imageUri;

    /* JADX INFO: renamed from: webView$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy webView = LazyKt__LazyJVMKt.lazy(new Function0<WebView>() { // from class: com.tmall.campus.bizwebview.ui.NativeWebActivity$webView$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final WebView invoke() {
            View viewFindViewById = this.this$0.findViewById(R$id.web_container);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            return (WebView) viewFindViewById;
        }
    });

    /* JADX INFO: renamed from: titleBar$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy titleBar = LazyKt__LazyJVMKt.lazy(new Function0<CampusTitleBar>() { // from class: com.tmall.campus.bizwebview.ui.NativeWebActivity$titleBar$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final CampusTitleBar invoke() {
            View viewFindViewById = this.this$0.findViewById(R$id.title_bar);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            return (CampusTitleBar) viewFindViewById;
        }
    });

    /* JADX INFO: compiled from: NativeWebActivity.kt */
    @Metadata(m86442d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R!\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\t8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\n\u0010\u000b¨\u0006\u000e"}, m86443d2 = {"Lcom/tmall/campus/bizwebview/ui/NativeWebActivity$Companion;", "", "()V", "CHOOSER_REQUEST_CODE", "", "KEY_URL", "", "TAG", "TAKE_PHOTO_PERMISSION", "", "getTAKE_PHOTO_PERMISSION", "()[Ljava/lang/String;", "TAKE_PHOTO_PERMISSION$delegate", "Lkotlin/Lazy;", "biz_webview_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Companion() {
        }

        public final String[] getTAKE_PHOTO_PERMISSION() {
            return (String[]) NativeWebActivity.TAKE_PHOTO_PERMISSION$delegate.getValue();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final WebView getWebView() {
        return (WebView) this.webView.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final CampusTitleBar getTitleBar() {
        return (CampusTitleBar) this.titleBar.getValue();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    @SuppressLint({"SetJavaScriptEnabled"})
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R$layout.system_webview);
        String stringExtra = getIntent().getStringExtra("url");
        if (stringExtra == null || stringExtra.length() == 0) {
            finish();
            return;
        }
        getWebView().getSettings().setJavaScriptEnabled(true);
        getWebView().getSettings().setDomStorageEnabled(true);
        getWebView().getSettings().setBuiltInZoomControls(false);
        getWebView().getSettings().setMixedContentMode(0);
        getWebView().getSettings().setLoadWithOverviewMode(true);
        getWebView().setWebViewClient(new WebViewClient() { // from class: com.tmall.campus.bizwebview.ui.NativeWebActivity.onCreate.1
            @Override // android.webkit.WebViewClient
            public boolean shouldOverrideUrlLoading(@Nullable WebView view, @Nullable WebResourceRequest request) {
                Uri url = request != null ? request.getUrl() : null;
                String scheme = url != null ? url.getScheme() : null;
                if (Intrinsics.areEqual(scheme, "http") || Intrinsics.areEqual(scheme, "https")) {
                    NativeWebActivity.this.getWebView().loadUrl(request.getUrl().toString());
                    return true;
                }
                if (url == null) {
                    return true;
                }
                Navigator.openPage$default(Navigator.INSTANCE, NativeWebActivity.this, url, null, 4, null);
                return true;
            }
        });
        getWebView().setWebChromeClient(new WebChromeClient() { // from class: com.tmall.campus.bizwebview.ui.NativeWebActivity.onCreate.2

            /* JADX INFO: renamed from: com.tmall.campus.bizwebview.ui.NativeWebActivity$onCreate$2$WhenMappings */
            /* JADX INFO: compiled from: NativeWebActivity.kt */
            @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
            public /* synthetic */ class WhenMappings {
                public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                static {
                    int[] iArr = new int[PermissionState.values().length];
                    try {
                        iArr[PermissionState.ALLOWED.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[PermissionState.DENY.ordinal()] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    $EnumSwitchMapping$0 = iArr;
                }
            }

            @Override // android.webkit.WebChromeClient
            public void onReceivedTitle(@Nullable WebView view, @Nullable String title) {
                super.onReceivedTitle(view, title);
                if (title == null || title.length() <= 0 || StringsKt__StringsJVMKt.startsWith$default(title, "http", false, 2, null)) {
                    return;
                }
                NativeWebActivity.this.getTitleBar().setTitle(title);
            }

            @Override // android.webkit.WebChromeClient
            public boolean onShowFileChooser(@Nullable WebView webView, @Nullable ValueCallback<Uri[]> filePathCallback, @Nullable WebChromeClient.FileChooserParams fileChooserParams) {
                try {
                    NativeWebActivity nativeWebActivity = NativeWebActivity.this;
                    Companion companion = NativeWebActivity.INSTANCE;
                    Log.d("NativeWebActivity", "onShowFileChooser: " + RTPermissions.getPermissionState(nativeWebActivity, companion.getTAKE_PHOTO_PERMISSION()));
                    NativeWebActivity.this.fileUpLoadCallback = filePathCallback;
                    int i = WhenMappings.$EnumSwitchMapping$0[RTPermissions.getPermissionState(NativeWebActivity.this, companion.getTAKE_PHOTO_PERMISSION()).ordinal()];
                    if (i == 1) {
                        NativeWebActivity.this.openFileSelection();
                    } else if (i == 2) {
                        NativeWebActivity.this.showPermissionDialog();
                    } else {
                        String[] take_photo_permission = companion.getTAKE_PHOTO_PERMISSION();
                        String string = Resource.getString(R$string.camera_and_storage_permission_content);
                        final NativeWebActivity nativeWebActivity2 = NativeWebActivity.this;
                        RTPermissions.requestPermissions(take_photo_permission, string, new Function1<Boolean, Unit>() { // from class: com.tmall.campus.bizwebview.ui.NativeWebActivity$onCreate$2$onShowFileChooser$1
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                                invoke(bool.booleanValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(boolean z) {
                                if (z) {
                                    nativeWebActivity2.openFileSelection();
                                } else {
                                    nativeWebActivity2.noResultForCallback();
                                }
                            }
                        });
                    }
                    return true;
                } catch (ActivityNotFoundException e) {
                    Log.d("NativeWebActivity", "onShowFileChooser: exception: " + e.getMessage());
                    return false;
                }
            }
        });
        getWebView().loadUrl(stringExtra);
        getTitleBar().setOnLeftClickListener(new View.OnClickListener() { // from class: com.tmall.campus.bizwebview.ui.NativeWebActivity$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                NativeWebActivity.onCreate$lambda$0(this.f$0, view);
            }
        });
    }

    public static final void onCreate$lambda$0(NativeWebActivity this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showPermissionDialog() {
        NormalConfirmDialog normalConfirmDialogNewInstance$default = NormalConfirmDialog.Companion.newInstance$default(NormalConfirmDialog.INSTANCE, Resource.getString(R$string.camera_and_storage_permission_title), Resource.getString(R$string.camera_and_storage_permission_content), null, null, 12, null);
        normalConfirmDialogNewInstance$default.setOnDismissListener(new Function1<Boolean, Unit>() { // from class: com.tmall.campus.bizwebview.ui.NativeWebActivity.showPermissionDialog.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                invoke(bool.booleanValue());
                return Unit.INSTANCE;
            }

            public final void invoke(boolean z) {
                if (z) {
                    JumpPathUtils.openSettings(NativeWebActivity.this);
                }
                NativeWebActivity.this.noResultForCallback();
            }
        });
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        normalConfirmDialogNewInstance$default.show(supportFragmentManager, (String) null);
    }

    public final void openFileSelection() {
        Uri uriFromFile;
        String str = "IMG_" + new SimpleDateFormat("yyyyMMdd_hhmmss", Locale.CHINA).format(Long.valueOf(System.currentTimeMillis())) + PictureMimeType.JPG;
        if (Build.VERSION.SDK_INT >= 29) {
            uriFromFile = createImageUri(str);
        } else {
            uriFromFile = Uri.fromFile(new File(Environment.getExternalStorageDirectory().getAbsolutePath() + File.separator + str));
        }
        this.imageUri = uriFromFile;
        Intent intent = new Intent("android.media.action.IMAGE_CAPTURE");
        intent.putExtra("output", this.imageUri);
        Intent intentCreateChooser = Intent.createChooser(new Intent("android.intent.action.PICK", MediaStore.Images.Media.EXTERNAL_CONTENT_URI), "选择上传方式");
        intentCreateChooser.putExtra("android.intent.extra.INITIAL_INTENTS", new Intent[]{intent});
        startActivityForResult(intentCreateChooser, 0);
    }

    public final Uri createImageUri(String fileName) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("_display_name", fileName);
        contentValues.put("mime_type", AIMFileMimeType.MT_IMAGE_JPG);
        contentValues.put("title", fileName);
        return getContentResolver().insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, contentValues);
    }

    public final void noResultForCallback() {
        ValueCallback<Uri[]> valueCallback = this.fileUpLoadCallback;
        if (valueCallback != null) {
            valueCallback.onReceiveValue(null);
        }
        this.fileUpLoadCallback = null;
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        ClipData.Item itemAt;
        Uri uri;
        super.onActivityResult(requestCode, resultCode, data);
        if (resultCode != -1) {
            noResultForCallback();
            return;
        }
        if (requestCode != 0 || this.fileUpLoadCallback == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        if ((data != null ? data.getData() : null) != null) {
            Uri data2 = data.getData();
            if (data2 != null) {
                arrayList.add(data2);
            }
        } else if ((data != null ? data.getClipData() : null) != null) {
            ClipData clipData = data.getClipData();
            int itemCount = clipData != null ? clipData.getItemCount() : 0;
            for (int i = 0; i < itemCount; i++) {
                ClipData clipData2 = data.getClipData();
                if (clipData2 != null && (itemAt = clipData2.getItemAt(i)) != null && (uri = itemAt.getUri()) != null) {
                    arrayList.add(uri);
                }
            }
        } else {
            Uri uri2 = this.imageUri;
            if (uri2 != null && uri2 != null) {
                arrayList.add(uri2);
            }
        }
        ValueCallback<Uri[]> valueCallback = this.fileUpLoadCallback;
        if (valueCallback != null) {
            valueCallback.onReceiveValue((Uri[]) arrayList.toArray(new Uri[0]));
        }
        this.fileUpLoadCallback = null;
    }
}
