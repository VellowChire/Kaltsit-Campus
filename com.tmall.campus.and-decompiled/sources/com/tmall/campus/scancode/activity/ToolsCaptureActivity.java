package com.tmall.campus.scancode.activity;

import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.hardware.Camera;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.OrientationEventListener;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.ali.user.mobile.app.constant.UTConstant;
import com.alipay.mobile.bqcscanservice.BQCCameraParam;
import com.alipay.mobile.bqcscanservice.BQCScanCallback;
import com.alipay.mobile.bqcscanservice.BQCScanEngine;
import com.alipay.mobile.bqcscanservice.BQCScanResult;
import com.alipay.mobile.bqcscanservice.CameraHandler;
import com.alipay.mobile.bqcscanservice.Constants;
import com.alipay.mobile.bqcscanservice.MPaasScanService;
import com.alipay.mobile.bqcscanservice.impl.MPaasScanServiceImpl;
import com.alipay.mobile.mascanengine.IOnMaSDKDecodeInfo;
import com.alipay.mobile.mascanengine.MaScanCallback;
import com.alipay.mobile.mascanengine.MaScanResult;
import com.alipay.mobile.mascanengine.MultiMaScanResult;
import com.alipay.sdk.p048m.p075n.C3734a;
import com.alipay.sdk.p048m.p087u.C3774b;
import com.bumptech.glide.Glide;
import com.bumptech.glide.request.RequestListener;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.didi.drouter.annotation.Router;
import com.didi.drouter.api.DRouter;
import com.didi.drouter.router.Request;
import com.luck.picture.lib.config.SelectMimeType;
import com.p1450ta.utdid2.android.utils.StringUtils;
import com.p1574uc.webview.export.media.MessageID;
import com.taobao.tao.log.TLogConstant;
import com.tmall.campus.configcenter.ConfigUtils;
import com.tmall.campus.fileuploader.FileUploader;
import com.tmall.campus.fileuploader.OssResult;
import com.tmall.campus.imageloader.ImageViewExtensionsKt;
import com.tmall.campus.launcher.provider.GrandPromotionConfigProvider;
import com.tmall.campus.launcher.review.VersionManager;
import com.tmall.campus.logger.Logger;
import com.tmall.campus.p1481ad.CampusAd;
import com.tmall.campus.p1481ad.enums.AdConfigNode;
import com.tmall.campus.p1481ad.enums.AdNode;
import com.tmall.campus.p1481ad.ubixad.utils.ProgramConfigUtils;
import com.tmall.campus.p1499ui.R$dimen;
import com.tmall.campus.p1499ui.ViewExtensionsKt;
import com.tmall.campus.p1499ui.base.BaseActivity;
import com.tmall.campus.p1499ui.enums.BlockEnum;
import com.tmall.campus.p1499ui.util.Resource;
import com.tmall.campus.p1499ui.widget.dialog.NormalConfirmDialog;
import com.tmall.campus.permission.PermissionManager;
import com.tmall.campus.permission.PermissionScene;
import com.tmall.campus.permission.PermissionState;
import com.tmall.campus.permission.RTPermissions;
import com.tmall.campus.route.INavigator;
import com.tmall.campus.route.IUserCenter;
import com.tmall.campus.route.JumpPathUtils;
import com.tmall.campus.route.LocalUrlConfig;
import com.tmall.campus.route.MegaCallbackManager;
import com.tmall.campus.route.WVCallbackManager;
import com.tmall.campus.scancode.R$drawable;
import com.tmall.campus.scancode.R$id;
import com.tmall.campus.scancode.R$layout;
import com.tmall.campus.scancode.R$string;
import com.tmall.campus.scancode.ScanEngine;
import com.tmall.campus.scancode.ScanExecutor;
import com.tmall.campus.scancode.ScanHandler;
import com.tmall.campus.scancode.util.AutoZoomOperator;
import com.tmall.campus.scancode.util.ImageUtils;
import com.tmall.campus.scancode.widget.APTextureView;
import com.tmall.campus.scancode.widget.CropView;
import com.tmall.campus.scancode.widget.ScanType;
import com.tmall.campus.scancode.widget.p1497ma.ToolScanTopView;
import com.tmall.campus.utils.AppInfo;
import com.tmall.campus.utils.CameraUtil;
import com.tmall.campus.utils.DeviceUtils;
import com.tmall.campus.utils.FileUtils;
import com.tmall.campus.utils.ImageUtil;
import com.tmall.campus.utils.StatusBarUtil;
import com.tmall.campus.utils.ToastUtils;
import com.tmall.campus.utils.extensions.CoroutineExtensionsKt;
import com.tmall.campus.utils.p1502kv.ConfigKVPreferences;
import com.unionpay.tsmservice.mini.data.Constant;
import java.io.File;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p007cj.mobile.p015wm.permission.androidsupport.FileProvider;

/* JADX INFO: compiled from: ToolsCaptureActivity.kt */
/* JADX INFO: loaded from: classes7.dex */
@Router(path = "/tools/scan")
@Metadata(m86442d1 = {"\u0000®\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010%\n\u0002\u0010\u0000\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b.\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 ¢\u00022\u00020\u00012\u00020\u0002:\u0002¢\u0002B\b¢\u0006\u0005\b¡\u0002\u0010\u0014J\u0019\u0010\u0006\u001a\u00020\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u0014¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\u0005¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0015\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0016\u0010\u0014J\u000f\u0010\u0017\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0017\u0010\u0014J)\u0010\u001c\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\b2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0014¢\u0006\u0004\b\u001c\u0010\u001dJ\u0015\u0010\u001f\u001a\u00020\u00052\u0006\u0010\u001e\u001a\u00020\b¢\u0006\u0004\b\u001f\u0010 J\u0015\u0010!\u001a\u00020\u00052\u0006\u0010\u001e\u001a\u00020\b¢\u0006\u0004\b!\u0010 J\r\u0010\"\u001a\u00020\u0005¢\u0006\u0004\b\"\u0010\u0014J\u000f\u0010#\u001a\u00020\u0005H\u0016¢\u0006\u0004\b#\u0010\u0014J\u000f\u0010$\u001a\u00020\u0005H\u0002¢\u0006\u0004\b$\u0010\u0014J\u000f\u0010%\u001a\u00020\u0005H\u0002¢\u0006\u0004\b%\u0010\u0014J\u000f\u0010&\u001a\u00020\u0005H\u0002¢\u0006\u0004\b&\u0010\u0014J\u000f\u0010'\u001a\u00020\u0005H\u0002¢\u0006\u0004\b'\u0010\u0014J\u000f\u0010(\u001a\u00020\u0005H\u0002¢\u0006\u0004\b(\u0010\u0014J\u000f\u0010)\u001a\u00020\u0005H\u0002¢\u0006\u0004\b)\u0010\u0014J\u000f\u0010*\u001a\u00020\u0005H\u0002¢\u0006\u0004\b*\u0010\u0014J\u000f\u0010+\u001a\u00020\u0005H\u0002¢\u0006\u0004\b+\u0010\u0014J\u000f\u0010,\u001a\u00020\u0005H\u0002¢\u0006\u0004\b,\u0010\u0014J\u000f\u0010-\u001a\u00020\u0005H\u0002¢\u0006\u0004\b-\u0010\u0014J\u000f\u0010.\u001a\u00020\u0005H\u0002¢\u0006\u0004\b.\u0010\u0014J\u0017\u00101\u001a\u00020\u00052\u0006\u00100\u001a\u00020/H\u0002¢\u0006\u0004\b1\u00102J'\u00107\u001a\u00020\u00052\u0006\u00104\u001a\u0002032\u0006\u00105\u001a\u00020\b2\u0006\u00106\u001a\u00020\bH\u0002¢\u0006\u0004\b7\u00108J'\u0010;\u001a\u00020\u00052\u0006\u00104\u001a\u0002032\u0006\u00109\u001a\u00020\b2\u0006\u0010:\u001a\u00020\bH\u0002¢\u0006\u0004\b;\u00108J\u0017\u0010=\u001a\u00020/2\u0006\u0010<\u001a\u00020\bH\u0002¢\u0006\u0004\b=\u0010>J\u000f\u0010?\u001a\u00020\u0005H\u0002¢\u0006\u0004\b?\u0010\u0014J\u000f\u0010@\u001a\u00020\u0005H\u0002¢\u0006\u0004\b@\u0010\u0014J\u000f\u0010A\u001a\u00020\u0005H\u0002¢\u0006\u0004\bA\u0010\u0014J\u000f\u0010B\u001a\u00020\u0005H\u0002¢\u0006\u0004\bB\u0010\u0014J\u000f\u0010C\u001a\u00020\u0005H\u0002¢\u0006\u0004\bC\u0010\u0014J\u000f\u0010D\u001a\u00020\u0005H\u0002¢\u0006\u0004\bD\u0010\u0014J\u000f\u0010E\u001a\u00020\u0005H\u0002¢\u0006\u0004\bE\u0010\u0014J\u000f\u0010F\u001a\u00020\u0005H\u0002¢\u0006\u0004\bF\u0010\u0014J'\u0010L\u001a\u00020\u00052\u0006\u0010G\u001a\u00020\u000e2\u0006\u0010I\u001a\u00020H2\u0006\u0010K\u001a\u00020JH\u0002¢\u0006\u0004\bL\u0010MJ\u000f\u0010N\u001a\u00020\u0005H\u0002¢\u0006\u0004\bN\u0010\u0014J\u000f\u0010O\u001a\u00020\u0005H\u0002¢\u0006\u0004\bO\u0010\u0014J\u001b\u0010R\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020Q0PH\u0002¢\u0006\u0004\bR\u0010SJ\u000f\u0010T\u001a\u00020\u0005H\u0002¢\u0006\u0004\bT\u0010\u0014J\u000f\u0010U\u001a\u00020\u0005H\u0002¢\u0006\u0004\bU\u0010\u0014J\u001f\u0010X\u001a\u00020\u00052\u0006\u0010V\u001a\u00020\u000b2\u0006\u0010W\u001a\u00020\u000bH\u0002¢\u0006\u0004\bX\u0010YJ\u000f\u0010Z\u001a\u00020\u0005H\u0002¢\u0006\u0004\bZ\u0010\u0014J\u0017\u0010\\\u001a\u00020\u00052\u0006\u0010[\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\\\u0010]J\u000f\u0010^\u001a\u00020\u0005H\u0002¢\u0006\u0004\b^\u0010\u0014J\u000f\u0010_\u001a\u00020\u0005H\u0002¢\u0006\u0004\b_\u0010\u0014J\u0019\u0010b\u001a\u00020\u00052\b\u0010a\u001a\u0004\u0018\u00010`H\u0002¢\u0006\u0004\bb\u0010cJ\u001f\u0010e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u000b2\u0006\u0010d\u001a\u00020\u000bH\u0002¢\u0006\u0004\be\u0010YJ\u0017\u0010g\u001a\u00020\u00052\u0006\u0010f\u001a\u00020\u000bH\u0002¢\u0006\u0004\bg\u0010]J\u0017\u0010h\u001a\u00020J2\u0006\u0010f\u001a\u00020\u000bH\u0002¢\u0006\u0004\bh\u0010iJ\u0017\u0010j\u001a\u00020J2\u0006\u0010f\u001a\u00020\u000bH\u0002¢\u0006\u0004\bj\u0010iR\u0014\u0010k\u001a\u00020\u000b8\u0002X\u0082D¢\u0006\u0006\n\u0004\bk\u0010lR\u0016\u0010m\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bm\u0010nR\u0016\u0010o\u001a\u00020H8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bo\u0010pR\u001b\u0010v\u001a\u00020q8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\br\u0010s\u001a\u0004\bt\u0010uR\u001b\u0010{\u001a\u00020w8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bx\u0010s\u001a\u0004\by\u0010zR\u001c\u0010\u0080\u0001\u001a\u00020|8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b}\u0010s\u001a\u0004\b~\u0010\u007fR \u0010\u0085\u0001\u001a\u00030\u0081\u00018BX\u0082\u0084\u0002¢\u0006\u000f\n\u0005\b\u0082\u0001\u0010s\u001a\u0006\b\u0083\u0001\u0010\u0084\u0001R \u0010\u008a\u0001\u001a\u00030\u0086\u00018BX\u0082\u0084\u0002¢\u0006\u000f\n\u0005\b\u0087\u0001\u0010s\u001a\u0006\b\u0088\u0001\u0010\u0089\u0001R \u0010\u008d\u0001\u001a\u00030\u0086\u00018BX\u0082\u0084\u0002¢\u0006\u000f\n\u0005\b\u008b\u0001\u0010s\u001a\u0006\b\u008c\u0001\u0010\u0089\u0001R\u001f\u0010\u0091\u0001\u001a\u0002038BX\u0082\u0084\u0002¢\u0006\u000f\n\u0005\b\u008e\u0001\u0010s\u001a\u0006\b\u008f\u0001\u0010\u0090\u0001R\u001f\u0010\u0094\u0001\u001a\u0002038BX\u0082\u0084\u0002¢\u0006\u000f\n\u0005\b\u0092\u0001\u0010s\u001a\u0006\b\u0093\u0001\u0010\u0090\u0001R \u0010\u0099\u0001\u001a\u00030\u0095\u00018BX\u0082\u0084\u0002¢\u0006\u000f\n\u0005\b\u0096\u0001\u0010s\u001a\u0006\b\u0097\u0001\u0010\u0098\u0001R\u001f\u0010\u009c\u0001\u001a\u0002038BX\u0082\u0084\u0002¢\u0006\u000f\n\u0005\b\u009a\u0001\u0010s\u001a\u0006\b\u009b\u0001\u0010\u0090\u0001R\u001f\u0010\u009f\u0001\u001a\u0002038BX\u0082\u0084\u0002¢\u0006\u000f\n\u0005\b\u009d\u0001\u0010s\u001a\u0006\b\u009e\u0001\u0010\u0090\u0001R\u001f\u0010¢\u0001\u001a\u0002038BX\u0082\u0084\u0002¢\u0006\u000f\n\u0005\b \u0001\u0010s\u001a\u0006\b¡\u0001\u0010\u0090\u0001R\u001f\u0010¥\u0001\u001a\u0002038BX\u0082\u0084\u0002¢\u0006\u000f\n\u0005\b£\u0001\u0010s\u001a\u0006\b¤\u0001\u0010\u0090\u0001R\u001f\u0010¨\u0001\u001a\u0002038BX\u0082\u0084\u0002¢\u0006\u000f\n\u0005\b¦\u0001\u0010s\u001a\u0006\b§\u0001\u0010\u0090\u0001R\u001f\u0010«\u0001\u001a\u0002038BX\u0082\u0084\u0002¢\u0006\u000f\n\u0005\b©\u0001\u0010s\u001a\u0006\bª\u0001\u0010\u0090\u0001R \u0010®\u0001\u001a\u00030\u0095\u00018BX\u0082\u0084\u0002¢\u0006\u000f\n\u0005\b¬\u0001\u0010s\u001a\u0006\b\u00ad\u0001\u0010\u0098\u0001R\u001f\u0010±\u0001\u001a\u0002038BX\u0082\u0084\u0002¢\u0006\u000f\n\u0005\b¯\u0001\u0010s\u001a\u0006\b°\u0001\u0010\u0090\u0001R\u001f\u0010´\u0001\u001a\u0002038BX\u0082\u0084\u0002¢\u0006\u000f\n\u0005\b²\u0001\u0010s\u001a\u0006\b³\u0001\u0010\u0090\u0001R\u001f\u0010·\u0001\u001a\u0002038BX\u0082\u0084\u0002¢\u0006\u000f\n\u0005\bµ\u0001\u0010s\u001a\u0006\b¶\u0001\u0010\u0090\u0001R\u001f\u0010º\u0001\u001a\u0002038BX\u0082\u0084\u0002¢\u0006\u000f\n\u0005\b¸\u0001\u0010s\u001a\u0006\b¹\u0001\u0010\u0090\u0001R\u001f\u0010½\u0001\u001a\u0002038BX\u0082\u0084\u0002¢\u0006\u000f\n\u0005\b»\u0001\u0010s\u001a\u0006\b¼\u0001\u0010\u0090\u0001R\u001f\u0010À\u0001\u001a\u0002038BX\u0082\u0084\u0002¢\u0006\u000f\n\u0005\b¾\u0001\u0010s\u001a\u0006\b¿\u0001\u0010\u0090\u0001R\u001f\u0010Ã\u0001\u001a\u0002038BX\u0082\u0084\u0002¢\u0006\u000f\n\u0005\bÁ\u0001\u0010s\u001a\u0006\bÂ\u0001\u0010\u0090\u0001R \u0010È\u0001\u001a\u00030Ä\u00018BX\u0082\u0084\u0002¢\u0006\u000f\n\u0005\bÅ\u0001\u0010s\u001a\u0006\bÆ\u0001\u0010Ç\u0001R\u001f\u0010Ë\u0001\u001a\u0002038BX\u0082\u0084\u0002¢\u0006\u000f\n\u0005\bÉ\u0001\u0010s\u001a\u0006\bÊ\u0001\u0010\u0090\u0001R\u001f\u0010Î\u0001\u001a\u0002038BX\u0082\u0084\u0002¢\u0006\u000f\n\u0005\bÌ\u0001\u0010s\u001a\u0006\bÍ\u0001\u0010\u0090\u0001R\u001f\u0010Ñ\u0001\u001a\u0002038BX\u0082\u0084\u0002¢\u0006\u000f\n\u0005\bÏ\u0001\u0010s\u001a\u0006\bÐ\u0001\u0010\u0090\u0001R \u0010Ô\u0001\u001a\u00030\u0095\u00018BX\u0082\u0084\u0002¢\u0006\u000f\n\u0005\bÒ\u0001\u0010s\u001a\u0006\bÓ\u0001\u0010\u0098\u0001R \u0010×\u0001\u001a\u00030\u0095\u00018BX\u0082\u0084\u0002¢\u0006\u000f\n\u0005\bÕ\u0001\u0010s\u001a\u0006\bÖ\u0001\u0010\u0098\u0001R\u0018\u0010Ù\u0001\u001a\u00030Ø\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÙ\u0001\u0010Ú\u0001R\"\u0010ß\u0001\u001a\u0005\u0018\u00010Û\u00018BX\u0082\u0084\u0002¢\u0006\u000f\n\u0005\bÜ\u0001\u0010s\u001a\u0006\bÝ\u0001\u0010Þ\u0001R\u0019\u0010à\u0001\u001a\u00020J8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bà\u0001\u0010á\u0001R\u001c\u0010ã\u0001\u001a\u0005\u0018\u00010â\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bã\u0001\u0010ä\u0001R\u001a\u0010æ\u0001\u001a\u00030å\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bæ\u0001\u0010ç\u0001R\u0017\u0010K\u001a\u00020J8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bK\u0010á\u0001R\u001c\u0010é\u0001\u001a\u0005\u0018\u00010è\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bé\u0001\u0010ê\u0001R\u0019\u0010ë\u0001\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bë\u0001\u0010ì\u0001R\u0019\u0010í\u0001\u001a\u00020J8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bí\u0001\u0010á\u0001R\u001c\u0010ï\u0001\u001a\u0005\u0018\u00010î\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bï\u0001\u0010ð\u0001R\u001a\u0010ò\u0001\u001a\u00030ñ\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bò\u0001\u0010ó\u0001R\u001c\u0010õ\u0001\u001a\u0005\u0018\u00010ô\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bõ\u0001\u0010ö\u0001R\u0019\u0010÷\u0001\u001a\u00020J8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b÷\u0001\u0010á\u0001R\u001c\u0010ù\u0001\u001a\u0005\u0018\u00010ø\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bù\u0001\u0010ú\u0001R\u0019\u0010û\u0001\u001a\u00020J8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bû\u0001\u0010á\u0001R\u001a\u0010ü\u0001\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bü\u0001\u0010lR\u0019\u0010ý\u0001\u001a\u00020J8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bý\u0001\u0010á\u0001R\u001a\u0010þ\u0001\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bþ\u0001\u0010lR\u0019\u0010ÿ\u0001\u001a\u00020J8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÿ\u0001\u0010á\u0001R\u001e\u0010\u0081\u0002\u001a\t\u0012\u0004\u0012\u00020\u000b0\u0080\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0081\u0002\u0010\u0082\u0002R\u001e\u0010\u0083\u0002\u001a\t\u0012\u0004\u0012\u00020\u000b0\u0080\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0083\u0002\u0010\u0082\u0002R\"\u0010\u0088\u0002\u001a\u0005\u0018\u00010\u0084\u00028BX\u0082\u0084\u0002¢\u0006\u000f\n\u0005\b\u0085\u0002\u0010s\u001a\u0006\b\u0086\u0002\u0010\u0087\u0002R\u0018\u0010\u0089\u0002\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0089\u0002\u0010lR\u001c\u0010\u008b\u0002\u001a\u0005\u0018\u00010\u008a\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008b\u0002\u0010\u008c\u0002R\u0019\u0010\u008d\u0002\u001a\u00020/8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008d\u0002\u0010\u008e\u0002R\u0019\u0010\u008f\u0002\u001a\u00020/8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008f\u0002\u0010\u008e\u0002R)\u0010\u0092\u0002\u001a\u0014\u0012\u0004\u0012\u0002030\u0090\u0002j\t\u0012\u0004\u0012\u000203`\u0091\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0092\u0002\u0010\u0093\u0002R\u001c\u0010\u0095\u0002\u001a\u0005\u0018\u00010\u0094\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0095\u0002\u0010\u0096\u0002R\u0019\u0010\u0097\u0002\u001a\u00020J8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0097\u0002\u0010á\u0001R\u001a\u0010\u0098\u0002\u001a\u0005\u0018\u00010Û\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0098\u0002\u0010\u0099\u0002R\u0017\u0010\u009a\u0002\u001a\u00020/8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009a\u0002\u0010\u008e\u0002R\u0018\u0010\u009c\u0002\u001a\u00030\u009b\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009c\u0002\u0010\u009d\u0002R\u0018\u0010\u009f\u0002\u001a\u00030\u009e\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009f\u0002\u0010 \u0002¨\u0006£\u0002"}, m86443d2 = {"Lcom/tmall/campus/scancode/activity/ToolsCaptureActivity;", "Lcom/tmall/campus/ui/base/BaseActivity;", "Lcom/tmall/campus/scancode/ScanHandler$ScanResultCallbackProducer;", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "", "getLayoutId", "()I", "", "getTrackPageName", "()Ljava/lang/String;", "Lcom/tmall/campus/scancode/widget/ScanType;", "type", "Lcom/alipay/mobile/bqcscanservice/BQCScanEngine$EngineCallback;", "makeScanResultCallback", "(Lcom/tmall/campus/scancode/widget/ScanType;)Lcom/alipay/mobile/bqcscanservice/BQCScanEngine$EngineCallback;", "restartScan", "()V", "onResume", MessageID.onPause, MessageID.onDestroy, "requestCode", Constant.KEY_RESULT_CODE, "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", Constants.EXT_INFO_KEY_ZOOM, "startContinueZoom", "(I)V", "setZoom", "revertZoom", "onBackPressed", "initViews", "initConfig", "initGrandPromotion", "initTabs", "checkNotShowAI", "rotateImageview", "calculateRect", "takePhoto", "showPhoto", "enterEditMode", "enterPreviewMode", "", "targetAngle", "rotateButtons", "(F)V", "Landroid/view/View;", "target", "targetWidth", "targetHeight", "transBoarderView", "(Landroid/view/View;II)V", "width", "height", "updateViewSize", com.mobile.auth.gatewayauth.Constant.PROTOCOL_WEB_VIEW_ORIENTATION, "calculateRotationAngle", "(I)F", "initTorch", "switchTorch", "selectScan", "startScanAnim", "stopScanAnim", "selectShotForAnswer", "showAd", "configPreviewAndRecognitionEngine", "scanType", "Lcom/alipay/mobile/bqcscanservice/BQCCameraParam$MaEngineType;", "engineType", "", "firstAutoStarted", "setScanType", "(Lcom/tmall/campus/scancode/widget/ScanType;Lcom/alipay/mobile/bqcscanservice/BQCCameraParam$MaEngineType;Z)V", "autoStartScan", "startPreview", "", "", "initCameraControlParams", "()Ljava/util/Map;", "realStopPreview", "initScanRect", "title", "content", "showPermissionGuideDialog", "(Ljava/lang/String;Ljava/lang/String;)V", "resumeInner", "msg", "showAlertDialog", "(Ljava/lang/String;)V", "doSelectPic", "openAlbum", "Lcom/alipay/mobile/bqcscanservice/BQCScanResult;", "multiMaScanResult", "setScanResult", "(Lcom/alipay/mobile/bqcscanservice/BQCScanResult;)V", "scanResult", "onScanResult", "result", "executeScanAction", "processDx", "(Ljava/lang/String;)Z", "startWithScanPCCodeUrl", "TAG", "Ljava/lang/String;", "mScanType", "Lcom/tmall/campus/scancode/widget/ScanType;", "mEngineType", "Lcom/alipay/mobile/bqcscanservice/BQCCameraParam$MaEngineType;", "Lcom/tmall/campus/scancode/widget/APTextureView;", "mTextureView$delegate", "Lkotlin/Lazy;", "getMTextureView", "()Lcom/tmall/campus/scancode/widget/APTextureView;", "mTextureView", "Landroid/view/SurfaceView;", "mSurfaceView$delegate", "getMSurfaceView", "()Landroid/view/SurfaceView;", "mSurfaceView", "Lcom/tmall/campus/scancode/widget/ma/ToolScanTopView;", "mScanTopView$delegate", "getMScanTopView", "()Lcom/tmall/campus/scancode/widget/ma/ToolScanTopView;", "mScanTopView", "Landroid/widget/FrameLayout;", "flAdContainer$delegate", "getFlAdContainer", "()Landroid/widget/FrameLayout;", "flAdContainer", "Landroid/widget/TextView;", "tvScan$delegate", "getTvScan", "()Landroid/widget/TextView;", "tvScan", "tvShotForAnswer$delegate", "getTvShotForAnswer", "tvShotForAnswer", "tvAiNotSel$delegate", "getTvAiNotSel", "()Landroid/view/View;", "tvAiNotSel", "tvAiSel$delegate", "getTvAiSel", "tvAiSel", "Landroid/widget/ImageView;", "ivTorch$delegate", "getIvTorch", "()Landroid/widget/ImageView;", "ivTorch", "llOp$delegate", "getLlOp", "llOp", "tvRecords$delegate", "getTvRecords", "tvRecords", "ivTakeAShot$delegate", "getIvTakeAShot", "ivTakeAShot", "tvImportAlbum$delegate", "getTvImportAlbum", "tvImportAlbum", "tvReshot$delegate", "getTvReshot", "tvReshot", "tvRotate$delegate", "getTvRotate", "tvRotate", "imageView$delegate", "getImageView", "imageView", "llTab$delegate", "getLlTab", "llTab", "rlTabSelector$delegate", "getRlTabSelector", "rlTabSelector", "tvEditTip$delegate", "getTvEditTip", "tvEditTip", "boarderView$delegate", "getBoarderView", "boarderView", "clAd$delegate", "getClAd", "clAd", "ivBack$delegate", "getIvBack", "ivBack", "ivAlbum$delegate", "getIvAlbum", "ivAlbum", "Lcom/tmall/campus/scancode/widget/CropView;", "cropView$delegate", "getCropView", "()Lcom/tmall/campus/scancode/widget/CropView;", "cropView", "cardView$delegate", "getCardView", "cardView", "ivConfirm$delegate", "getIvConfirm", "ivConfirm", "ivScan$delegate", "getIvScan", "ivScan", "ivGif$delegate", "getIvGif", "ivGif", "ivConfig$delegate", "getIvConfig", "ivConfig", "Lcom/alipay/mobile/bqcscanservice/MPaasScanService;", "bqcScanService", "Lcom/alipay/mobile/bqcscanservice/MPaasScanService;", "Lcom/tmall/campus/route/IUserCenter;", "userCenter$delegate", "getUserCenter", "()Lcom/tmall/campus/route/IUserCenter;", "userCenter", "bqcServiceSetup", "Z", "Lcom/alipay/mobile/bqcscanservice/CameraHandler;", "cameraScanHandler", "Lcom/alipay/mobile/bqcscanservice/CameraHandler;", "Lcom/tmall/campus/scancode/ScanHandler;", "scanHandler", "Lcom/tmall/campus/scancode/ScanHandler;", "Landroid/animation/ObjectAnimator;", "scanAnimator", "Landroid/animation/ObjectAnimator;", "pauseOrResume", "I", "scanSuccess", "Landroid/graphics/Rect;", "scanRect", "Landroid/graphics/Rect;", "", "postcode", "J", "Lcom/tmall/campus/scancode/util/AutoZoomOperator;", "autoZoomOperator", "Lcom/tmall/campus/scancode/util/AutoZoomOperator;", "albumRecognizing", "Landroid/view/SurfaceHolder;", "mSurfaceHolder", "Landroid/view/SurfaceHolder;", "mUseNewSurface", "scanTips", "needNoAction", "processType", "isCameraRequested", "", "cameraPermission", "[Ljava/lang/String;", "storagePermission", "Lcom/tmall/campus/route/INavigator;", "navigator$delegate", "getNavigator", "()Lcom/tmall/campus/route/INavigator;", "navigator", "tab", "Landroid/view/OrientationEventListener;", "orientationListener", "Landroid/view/OrientationEventListener;", "lastTargetAngle", UTConstant.Args.UT_SUCCESS_F, "shotAngle", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "rotateViews", "Ljava/util/ArrayList;", "Landroid/graphics/Bitmap;", "sourceBitmap", "Landroid/graphics/Bitmap;", "showIvConfig", "service", "Lcom/tmall/campus/route/IUserCenter;", "alpha", "Lcom/alipay/mobile/bqcscanservice/BQCScanCallback;", "bqcCallback", "Lcom/alipay/mobile/bqcscanservice/BQCScanCallback;", "Lcom/tmall/campus/scancode/widget/ma/ToolScanTopView$TopViewCallback;", "topViewCallback", "Lcom/tmall/campus/scancode/widget/ma/ToolScanTopView$TopViewCallback;", "<init>", "Companion", "campus_scancode_release"}, m86444k = 1, m86445mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nToolsCaptureActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ToolsCaptureActivity.kt\ncom/tmall/campus/scancode/activity/ToolsCaptureActivity\n+ 2 Uri.kt\nandroidx/core/net/UriKt\n*L\n1#1,1222:1\n29#2:1223\n29#2:1224\n29#2:1225\n*S KotlinDebug\n*F\n+ 1 ToolsCaptureActivity.kt\ncom/tmall/campus/scancode/activity/ToolsCaptureActivity\n*L\n1123#1:1223\n1136#1:1224\n288#1:1225\n*E\n"})
public final class ToolsCaptureActivity extends BaseActivity implements ScanHandler.ScanResultCallbackProducer {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public boolean albumRecognizing;

    @Nullable
    public AutoZoomOperator autoZoomOperator;
    public boolean bqcServiceSetup;

    @Nullable
    public CameraHandler cameraScanHandler;
    public boolean firstAutoStarted;
    public boolean isCameraRequested;
    public float lastTargetAngle;

    @Nullable
    public SurfaceHolder mSurfaceHolder;
    public boolean mUseNewSurface;
    public boolean needNoAction;

    @Nullable
    public OrientationEventListener orientationListener;
    public int pauseOrResume;

    @Nullable
    public String processType;

    @Nullable
    public ObjectAnimator scanAnimator;

    @Nullable
    public Rect scanRect;
    public boolean scanSuccess;
    public float shotAngle;
    public boolean showIvConfig;

    @Nullable
    public Bitmap sourceBitmap;

    @NotNull
    public final String TAG = "ToolsCaptureActivity";

    @NotNull
    public ScanType mScanType = ScanType.SCAN_MA;

    @NotNull
    public BQCCameraParam.MaEngineType mEngineType = BQCCameraParam.MaEngineType.DEFAULT;

    /* JADX INFO: renamed from: mTextureView$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy mTextureView = LazyKt__LazyJVMKt.lazy(new Function0<APTextureView>() { // from class: com.tmall.campus.scancode.activity.ToolsCaptureActivity$mTextureView$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final APTextureView invoke() {
            View viewFindViewById = this.this$0.findViewById(R$id.textureView);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            return (APTextureView) viewFindViewById;
        }
    });

    /* JADX INFO: renamed from: mSurfaceView$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy mSurfaceView = LazyKt__LazyJVMKt.lazy(new Function0<SurfaceView>() { // from class: com.tmall.campus.scancode.activity.ToolsCaptureActivity$mSurfaceView$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final SurfaceView invoke() {
            View viewFindViewById = this.this$0.findViewById(R$id.surfaceView);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            return (SurfaceView) viewFindViewById;
        }
    });

    /* JADX INFO: renamed from: mScanTopView$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy mScanTopView = LazyKt__LazyJVMKt.lazy(new Function0<ToolScanTopView>() { // from class: com.tmall.campus.scancode.activity.ToolsCaptureActivity$mScanTopView$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final ToolScanTopView invoke() {
            View viewFindViewById = this.this$0.findViewById(R$id.top_view);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            return (ToolScanTopView) viewFindViewById;
        }
    });

    /* JADX INFO: renamed from: flAdContainer$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy flAdContainer = LazyKt__LazyJVMKt.lazy(new Function0<FrameLayout>() { // from class: com.tmall.campus.scancode.activity.ToolsCaptureActivity$flAdContainer$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final FrameLayout invoke() {
            View viewFindViewById = this.this$0.findViewById(R$id.fl_ad_container);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            return (FrameLayout) viewFindViewById;
        }
    });

    /* JADX INFO: renamed from: tvScan$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy tvScan = LazyKt__LazyJVMKt.lazy(new Function0<TextView>() { // from class: com.tmall.campus.scancode.activity.ToolsCaptureActivity$tvScan$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final TextView invoke() {
            View viewFindViewById = this.this$0.findViewById(R$id.tv_scan);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            return (TextView) viewFindViewById;
        }
    });

    /* JADX INFO: renamed from: tvShotForAnswer$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy tvShotForAnswer = LazyKt__LazyJVMKt.lazy(new Function0<TextView>() { // from class: com.tmall.campus.scancode.activity.ToolsCaptureActivity$tvShotForAnswer$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final TextView invoke() {
            View viewFindViewById = this.this$0.findViewById(R$id.tv_shot_for_answer);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            return (TextView) viewFindViewById;
        }
    });

    /* JADX INFO: renamed from: tvAiNotSel$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy tvAiNotSel = LazyKt__LazyJVMKt.lazy(new Function0<View>() { // from class: com.tmall.campus.scancode.activity.ToolsCaptureActivity$tvAiNotSel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final View invoke() {
            View viewFindViewById = this.this$0.findViewById(R$id.tv_ai_not_sel);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            return viewFindViewById;
        }
    });

    /* JADX INFO: renamed from: tvAiSel$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy tvAiSel = LazyKt__LazyJVMKt.lazy(new Function0<View>() { // from class: com.tmall.campus.scancode.activity.ToolsCaptureActivity$tvAiSel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final View invoke() {
            View viewFindViewById = this.this$0.findViewById(R$id.tv_ai_sel);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            return viewFindViewById;
        }
    });

    /* JADX INFO: renamed from: ivTorch$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy ivTorch = LazyKt__LazyJVMKt.lazy(new Function0<ImageView>() { // from class: com.tmall.campus.scancode.activity.ToolsCaptureActivity$ivTorch$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final ImageView invoke() {
            View viewFindViewById = this.this$0.findViewById(R$id.iv_torch);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            return (ImageView) viewFindViewById;
        }
    });

    /* JADX INFO: renamed from: llOp$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy llOp = LazyKt__LazyJVMKt.lazy(new Function0<View>() { // from class: com.tmall.campus.scancode.activity.ToolsCaptureActivity$llOp$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final View invoke() {
            View viewFindViewById = this.this$0.findViewById(R$id.ll_op);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            return viewFindViewById;
        }
    });

    /* JADX INFO: renamed from: tvRecords$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy tvRecords = LazyKt__LazyJVMKt.lazy(new Function0<View>() { // from class: com.tmall.campus.scancode.activity.ToolsCaptureActivity$tvRecords$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final View invoke() {
            View viewFindViewById = this.this$0.findViewById(R$id.tv_records);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            return viewFindViewById;
        }
    });

    /* JADX INFO: renamed from: ivTakeAShot$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy ivTakeAShot = LazyKt__LazyJVMKt.lazy(new Function0<View>() { // from class: com.tmall.campus.scancode.activity.ToolsCaptureActivity$ivTakeAShot$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final View invoke() {
            View viewFindViewById = this.this$0.findViewById(R$id.iv_take_a_shot);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            return viewFindViewById;
        }
    });

    /* JADX INFO: renamed from: tvImportAlbum$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy tvImportAlbum = LazyKt__LazyJVMKt.lazy(new Function0<View>() { // from class: com.tmall.campus.scancode.activity.ToolsCaptureActivity$tvImportAlbum$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final View invoke() {
            View viewFindViewById = this.this$0.findViewById(R$id.tv_import_album);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            return viewFindViewById;
        }
    });

    /* JADX INFO: renamed from: tvReshot$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy tvReshot = LazyKt__LazyJVMKt.lazy(new Function0<View>() { // from class: com.tmall.campus.scancode.activity.ToolsCaptureActivity$tvReshot$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final View invoke() {
            View viewFindViewById = this.this$0.findViewById(R$id.tv_reshot);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            return viewFindViewById;
        }
    });

    /* JADX INFO: renamed from: tvRotate$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy tvRotate = LazyKt__LazyJVMKt.lazy(new Function0<View>() { // from class: com.tmall.campus.scancode.activity.ToolsCaptureActivity$tvRotate$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final View invoke() {
            View viewFindViewById = this.this$0.findViewById(R$id.tv_rotate);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            return viewFindViewById;
        }
    });

    /* JADX INFO: renamed from: imageView$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy imageView = LazyKt__LazyJVMKt.lazy(new Function0<ImageView>() { // from class: com.tmall.campus.scancode.activity.ToolsCaptureActivity$imageView$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final ImageView invoke() {
            View viewFindViewById = this.this$0.findViewById(R$id.imageview);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            return (ImageView) viewFindViewById;
        }
    });

    /* JADX INFO: renamed from: llTab$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy llTab = LazyKt__LazyJVMKt.lazy(new Function0<View>() { // from class: com.tmall.campus.scancode.activity.ToolsCaptureActivity$llTab$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final View invoke() {
            View viewFindViewById = this.this$0.findViewById(R$id.ll_tab);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            return viewFindViewById;
        }
    });

    /* JADX INFO: renamed from: rlTabSelector$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy rlTabSelector = LazyKt__LazyJVMKt.lazy(new Function0<View>() { // from class: com.tmall.campus.scancode.activity.ToolsCaptureActivity$rlTabSelector$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final View invoke() {
            View viewFindViewById = this.this$0.findViewById(R$id.rl_tab_selector);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            return viewFindViewById;
        }
    });

    /* JADX INFO: renamed from: tvEditTip$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy tvEditTip = LazyKt__LazyJVMKt.lazy(new Function0<View>() { // from class: com.tmall.campus.scancode.activity.ToolsCaptureActivity$tvEditTip$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final View invoke() {
            View viewFindViewById = this.this$0.findViewById(R$id.tv_edit_tip);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            return viewFindViewById;
        }
    });

    /* JADX INFO: renamed from: boarderView$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy boarderView = LazyKt__LazyJVMKt.lazy(new Function0<View>() { // from class: com.tmall.campus.scancode.activity.ToolsCaptureActivity$boarderView$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final View invoke() {
            View viewFindViewById = this.this$0.findViewById(R$id.border_view);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            return viewFindViewById;
        }
    });

    /* JADX INFO: renamed from: clAd$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy clAd = LazyKt__LazyJVMKt.lazy(new Function0<View>() { // from class: com.tmall.campus.scancode.activity.ToolsCaptureActivity$clAd$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final View invoke() {
            View viewFindViewById = this.this$0.findViewById(R$id.cl_ad);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            return viewFindViewById;
        }
    });

    /* JADX INFO: renamed from: ivBack$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy ivBack = LazyKt__LazyJVMKt.lazy(new Function0<View>() { // from class: com.tmall.campus.scancode.activity.ToolsCaptureActivity$ivBack$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final View invoke() {
            View viewFindViewById = this.this$0.findViewById(R$id.iv_back);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            return viewFindViewById;
        }
    });

    /* JADX INFO: renamed from: ivAlbum$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy ivAlbum = LazyKt__LazyJVMKt.lazy(new Function0<View>() { // from class: com.tmall.campus.scancode.activity.ToolsCaptureActivity$ivAlbum$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final View invoke() {
            View viewFindViewById = this.this$0.findViewById(R$id.iv_album);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            return viewFindViewById;
        }
    });

    /* JADX INFO: renamed from: cropView$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy cropView = LazyKt__LazyJVMKt.lazy(new Function0<CropView>() { // from class: com.tmall.campus.scancode.activity.ToolsCaptureActivity$cropView$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final CropView invoke() {
            View viewFindViewById = this.this$0.findViewById(R$id.crop_view);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            return (CropView) viewFindViewById;
        }
    });

    /* JADX INFO: renamed from: cardView$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy cardView = LazyKt__LazyJVMKt.lazy(new Function0<View>() { // from class: com.tmall.campus.scancode.activity.ToolsCaptureActivity$cardView$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final View invoke() {
            View viewFindViewById = this.this$0.findViewById(R$id.cardview);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            return viewFindViewById;
        }
    });

    /* JADX INFO: renamed from: ivConfirm$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy ivConfirm = LazyKt__LazyJVMKt.lazy(new Function0<View>() { // from class: com.tmall.campus.scancode.activity.ToolsCaptureActivity$ivConfirm$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final View invoke() {
            View viewFindViewById = this.this$0.findViewById(R$id.iv_confirm);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            return viewFindViewById;
        }
    });

    /* JADX INFO: renamed from: ivScan$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy ivScan = LazyKt__LazyJVMKt.lazy(new Function0<View>() { // from class: com.tmall.campus.scancode.activity.ToolsCaptureActivity$ivScan$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final View invoke() {
            View viewFindViewById = this.this$0.findViewById(R$id.iv_scan);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            return viewFindViewById;
        }
    });

    /* JADX INFO: renamed from: ivGif$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy ivGif = LazyKt__LazyJVMKt.lazy(new Function0<ImageView>() { // from class: com.tmall.campus.scancode.activity.ToolsCaptureActivity$ivGif$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final ImageView invoke() {
            View viewFindViewById = this.this$0.findViewById(R$id.iv_gif);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            return (ImageView) viewFindViewById;
        }
    });

    /* JADX INFO: renamed from: ivConfig$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy ivConfig = LazyKt__LazyJVMKt.lazy(new Function0<ImageView>() { // from class: com.tmall.campus.scancode.activity.ToolsCaptureActivity$ivConfig$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final ImageView invoke() {
            View viewFindViewById = this.this$0.findViewById(R$id.iv_config);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            return (ImageView) viewFindViewById;
        }
    });

    @NotNull
    public final MPaasScanService bqcScanService = new MPaasScanServiceImpl();

    /* JADX INFO: renamed from: userCenter$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy userCenter = LazyKt__LazyJVMKt.lazy(new Function0<IUserCenter>() { // from class: com.tmall.campus.scancode.activity.ToolsCaptureActivity$userCenter$2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final IUserCenter invoke() {
            return (IUserCenter) DRouter.build(IUserCenter.class).getService(new Object[0]);
        }
    });

    @NotNull
    public ScanHandler scanHandler = new ScanHandler();
    public long postcode = -1;

    @Nullable
    public String scanTips = "";

    @NotNull
    public final String[] cameraPermission = {"android.permission.CAMERA"};

    @NotNull
    public final String[] storagePermission = {"android.permission.READ_EXTERNAL_STORAGE"};

    /* JADX INFO: renamed from: navigator$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy navigator = LazyKt__LazyJVMKt.lazy(new Function0<INavigator>() { // from class: com.tmall.campus.scancode.activity.ToolsCaptureActivity$navigator$2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final INavigator invoke() {
            return (INavigator) DRouter.build(INavigator.class).getService(new Object[0]);
        }
    });

    @NotNull
    public String tab = "scan";

    @NotNull
    public final ArrayList<View> rotateViews = new ArrayList<>();

    @Nullable
    public final IUserCenter service = (IUserCenter) DRouter.build(IUserCenter.class).getService(new Object[0]);
    public final float alpha = DeviceUtils.INSTANCE.getScreenWidth() / Resource.getDimens(R$dimen.dp_350);

    @NotNull
    public final BQCScanCallback bqcCallback = new ToolsCaptureActivity$bqcCallback$1(this);

    @NotNull
    public final ToolScanTopView.TopViewCallback topViewCallback = new ToolScanTopView.TopViewCallback() { // from class: com.tmall.campus.scancode.activity.ToolsCaptureActivity$topViewCallback$1
        @Override // com.tmall.campus.scancode.widget.ma.ToolScanTopView.TopViewCallback
        public void selectPic() {
            this.this$0.doSelectPic();
        }

        @Override // com.tmall.campus.scancode.widget.ma.ToolScanTopView.TopViewCallback
        public void onAlbumResult(@Nullable MaScanResult maScanResult) {
            this.this$0.scanSuccess = true;
            this.this$0.albumRecognizing = false;
            this.this$0.scanHandler.disableScan();
            this.this$0.setScanResult(maScanResult);
        }
    };

    public final float calculateRotationAngle(int orientation) {
        if (orientation < 315 && orientation > 45) {
            if (46 <= orientation && orientation < 135) {
                return -90.0f;
            }
            if (135 <= orientation && orientation < 226) {
                return 180.0f;
            }
            if (226 <= orientation && orientation < 315) {
                return 90.0f;
            }
        }
        return 0.0f;
    }

    @Override // com.tmall.campus.p1499ui.base.BaseActivity
    public int getLayoutId() {
        return 0;
    }

    public final APTextureView getMTextureView() {
        return (APTextureView) this.mTextureView.getValue();
    }

    public final SurfaceView getMSurfaceView() {
        return (SurfaceView) this.mSurfaceView.getValue();
    }

    public final ToolScanTopView getMScanTopView() {
        return (ToolScanTopView) this.mScanTopView.getValue();
    }

    public final FrameLayout getFlAdContainer() {
        return (FrameLayout) this.flAdContainer.getValue();
    }

    public final TextView getTvScan() {
        return (TextView) this.tvScan.getValue();
    }

    public final TextView getTvShotForAnswer() {
        return (TextView) this.tvShotForAnswer.getValue();
    }

    public final View getTvAiNotSel() {
        return (View) this.tvAiNotSel.getValue();
    }

    public final View getTvAiSel() {
        return (View) this.tvAiSel.getValue();
    }

    public final ImageView getIvTorch() {
        return (ImageView) this.ivTorch.getValue();
    }

    public final View getLlOp() {
        return (View) this.llOp.getValue();
    }

    public final View getTvRecords() {
        return (View) this.tvRecords.getValue();
    }

    public final View getIvTakeAShot() {
        return (View) this.ivTakeAShot.getValue();
    }

    public final View getTvImportAlbum() {
        return (View) this.tvImportAlbum.getValue();
    }

    public final View getTvReshot() {
        return (View) this.tvReshot.getValue();
    }

    public final View getTvRotate() {
        return (View) this.tvRotate.getValue();
    }

    public final ImageView getImageView() {
        return (ImageView) this.imageView.getValue();
    }

    public final View getLlTab() {
        return (View) this.llTab.getValue();
    }

    public final View getRlTabSelector() {
        return (View) this.rlTabSelector.getValue();
    }

    public final View getTvEditTip() {
        return (View) this.tvEditTip.getValue();
    }

    public final View getBoarderView() {
        return (View) this.boarderView.getValue();
    }

    public final View getClAd() {
        return (View) this.clAd.getValue();
    }

    public final View getIvBack() {
        return (View) this.ivBack.getValue();
    }

    public final View getIvAlbum() {
        return (View) this.ivAlbum.getValue();
    }

    public final CropView getCropView() {
        return (CropView) this.cropView.getValue();
    }

    public final View getIvConfirm() {
        return (View) this.ivConfirm.getValue();
    }

    public final View getIvScan() {
        return (View) this.ivScan.getValue();
    }

    public final ImageView getIvGif() {
        return (ImageView) this.ivGif.getValue();
    }

    public final ImageView getIvConfig() {
        return (ImageView) this.ivConfig.getValue();
    }

    public final IUserCenter getUserCenter() {
        return (IUserCenter) this.userCenter.getValue();
    }

    private final INavigator getNavigator() {
        return (INavigator) this.navigator.getValue();
    }

    @Override // com.tmall.campus.p1499ui.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        try {
            this.scanTips = getIntent().getStringExtra("title");
            String str = "scan";
            if (ConfigKVPreferences.INSTANCE.getBoolean("enablePhotoSolving", false)) {
                String stringExtra = getIntent().getStringExtra("bootTab");
                if (stringExtra != null) {
                    str = stringExtra;
                }
                this.tab = str;
            } else {
                this.tab = "scan";
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        StatusBarUtil statusBarUtil = StatusBarUtil.INSTANCE;
        statusBarUtil.setStatusBarColor(this, -16777216);
        statusBarUtil.setStatusBarDarkTheme(this, false);
        setContentView(R$layout.activity_tools_capture);
        this.needNoAction = Intrinsics.areEqual("true", getIntent().getStringExtra("needNoAction"));
        this.processType = getIntent().getStringExtra("type");
        this.mUseNewSurface = INSTANCE.isSkiaGlOpen();
        ScanExecutor.open();
        this.autoZoomOperator = new AutoZoomOperator(this);
        this.bqcScanService.serviceInit(null);
        try {
            Field declaredField = this.bqcScanService.getClass().getDeclaredField("mPreviewViewSize");
            declaredField.setAccessible(true);
            declaredField.set(this.bqcScanService, new Point(750, 1000));
        } catch (Exception e2) {
            Logger.i$default(Logger.INSTANCE, this.TAG, String.valueOf(e2.getMessage()), null, 4, null);
        }
        HashMap map = new HashMap();
        map.put(BQCCameraParam.ServicePropertyParam.USE_NEW_SURFACE, this.mUseNewSurface ? BQCCameraParam.VALUE_YES : BQCCameraParam.VALUE_NO);
        this.bqcScanService.setServiceParameters(map);
        this.cameraScanHandler = this.bqcScanService.getCameraHandler();
        this.scanHandler.setBqcScanService(this.bqcScanService);
        initViews();
    }

    private final void initViews() {
        if (this.mUseNewSurface) {
            getMSurfaceView().setVisibility(0);
            getMSurfaceView().getHolder().addCallback(new SurfaceHolder.Callback() { // from class: com.tmall.campus.scancode.activity.ToolsCaptureActivity.initViews.1
                @Override // android.view.SurfaceHolder.Callback
                public void surfaceChanged(@NotNull SurfaceHolder holder, int format, int width, int height) {
                    Intrinsics.checkNotNullParameter(holder, "holder");
                }

                @Override // android.view.SurfaceHolder.Callback
                public void surfaceCreated(@NotNull SurfaceHolder holder) {
                    Intrinsics.checkNotNullParameter(holder, "holder");
                    ToolsCaptureActivity.this.mSurfaceHolder = holder;
                    ToolsCaptureActivity.this.configPreviewAndRecognitionEngine();
                }

                @Override // android.view.SurfaceHolder.Callback
                public void surfaceDestroyed(@NotNull SurfaceHolder holder) {
                    Intrinsics.checkNotNullParameter(holder, "holder");
                    ToolsCaptureActivity.this.mSurfaceHolder = null;
                }
            });
        } else {
            getMTextureView().setVisibility(0);
        }
        configPreviewAndRecognitionEngine();
        if (!TextUtils.isEmpty(this.scanTips)) {
            getMScanTopView().setTips(this.scanTips);
        }
        getMScanTopView().setTopViewCallback(this.topViewCallback);
        getMScanTopView().attachActivity(this);
        getIvBack().setOnClickListener(new View.OnClickListener() { // from class: com.tmall.campus.scancode.activity.ToolsCaptureActivity$$ExternalSyntheticLambda4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ToolsCaptureActivity.initViews$lambda$0(this.f$0, view);
            }
        });
        getIvAlbum().setOnClickListener(new View.OnClickListener() { // from class: com.tmall.campus.scancode.activity.ToolsCaptureActivity$$ExternalSyntheticLambda5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ToolsCaptureActivity.initViews$lambda$1(this.f$0, view);
            }
        });
        initTabs();
        showAd();
        initConfig();
    }

    public static final void initViews$lambda$0(ToolsCaptureActivity this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.finish();
    }

    public static final void initViews$lambda$1(ToolsCaptureActivity this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.doSelectPic();
    }

    public final void initConfig() {
        GrandPromotionConfigProvider.INSTANCE.getGrandPromotionConfig();
        initGrandPromotion();
    }

    public final void initGrandPromotion() {
        ConfigKVPreferences configKVPreferences = ConfigKVPreferences.INSTANCE;
        String string = configKVPreferences.getString("scanPicUrl", "");
        final String string2 = configKVPreferences.getString("scanLinkUrl", "");
        if (string == null || StringsKt__StringsJVMKt.isBlank(string)) {
            this.showIvConfig = false;
            ViewExtensionsKt.gone(getIvConfig());
        } else {
            this.showIvConfig = true;
            if (Intrinsics.areEqual(this.tab, "scan")) {
                ImageViewExtensionsKt.load(getIvConfig(), string, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 2) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 4) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 8) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 16) != 0 ? false : false, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 32) == 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 64) != 0 ? null : null, (RequestListener<Drawable>) ((MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 128) == 0 ? null : null));
                ViewExtensionsKt.visible(getIvConfig());
            } else {
                ViewExtensionsKt.gone(getIvConfig());
            }
        }
        getIvConfig().setOnClickListener(new View.OnClickListener() { // from class: com.tmall.campus.scancode.activity.ToolsCaptureActivity$$ExternalSyntheticLambda7
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ToolsCaptureActivity.initGrandPromotion$lambda$2(this.f$0, string2, view);
            }
        });
    }

    public static final void initGrandPromotion$lambda$2(ToolsCaptureActivity this$0, String str, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        INavigator navigator = this$0.getNavigator();
        if (navigator == null || str == null) {
            return;
        }
        Uri uri = Uri.parse(str);
        Intrinsics.checkNotNullExpressionValue(uri, "parse(this)");
        if (uri == null) {
            return;
        }
        navigator.openPage(this$0, uri);
    }

    public final void initTabs() {
        checkNotShowAI();
        this.rotateViews.add(getTvRecords());
        this.rotateViews.add(getTvReshot());
        this.rotateViews.add(getTvRotate());
        this.rotateViews.add(getIvTakeAShot());
        this.rotateViews.add(getTvImportAlbum());
        this.rotateViews.add(getIvTorch());
        this.rotateViews.add(getBoarderView());
        this.rotateViews.add(getIvConfirm());
        this.rotateViews.add(getIvGif());
        if (Intrinsics.areEqual(this.tab, "photoSolve")) {
            selectShotForAnswer();
        } else {
            selectScan();
        }
        enterPreviewMode();
        ViewExtensionsKt.setOnThrottleClickListener(getTvScan(), new Function0<Unit>() { // from class: com.tmall.campus.scancode.activity.ToolsCaptureActivity.initTabs.1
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
                ToolsCaptureActivity.this.selectScan();
            }
        });
        ViewExtensionsKt.setOnThrottleClickListener(getTvShotForAnswer(), new Function0<Unit>() { // from class: com.tmall.campus.scancode.activity.ToolsCaptureActivity.initTabs.2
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
                Logger.viewClick$default(Logger.INSTANCE, "Page_ScanCode", BlockEnum.PHOTO_QA.getBlock(), null, 4, null);
                ToolsCaptureActivity.this.selectShotForAnswer();
            }
        });
        ViewExtensionsKt.setOnThrottleClickListener(getIvTorch(), new Function0<Unit>() { // from class: com.tmall.campus.scancode.activity.ToolsCaptureActivity.initTabs.3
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
                ToolsCaptureActivity.this.switchTorch();
            }
        });
        ViewExtensionsKt.setOnThrottleClickListener(getTvImportAlbum(), new Function0<Unit>() { // from class: com.tmall.campus.scancode.activity.ToolsCaptureActivity.initTabs.4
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
                ToolsCaptureActivity.this.doSelectPic();
            }
        });
        ViewExtensionsKt.setOnThrottleClickListener(getTvRecords(), new Function0<Unit>() { // from class: com.tmall.campus.scancode.activity.ToolsCaptureActivity.initTabs.5
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                DRouter.build("/photoSolve/history").start();
            }
        });
        ViewExtensionsKt.setOnThrottleClickListener(getIvTakeAShot(), new Function0<Unit>() { // from class: com.tmall.campus.scancode.activity.ToolsCaptureActivity.initTabs.6
            {
                super(0);
            }

            /* JADX INFO: renamed from: com.tmall.campus.scancode.activity.ToolsCaptureActivity$initTabs$6$1, reason: invalid class name */
            /* JADX INFO: compiled from: ToolsCaptureActivity.kt */
            @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
            @DebugMetadata(m86452c = "com.tmall.campus.scancode.activity.ToolsCaptureActivity$initTabs$6$1", m86453f = "ToolsCaptureActivity.kt", m86454i = {}, m86455l = {MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_RENDER_STALL, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_FLV_ABR}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
            public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                int label;
                final /* synthetic */ ToolsCaptureActivity this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass1(ToolsCaptureActivity toolsCaptureActivity, Continuation<? super AnonymousClass1> continuation) {
                    super(2, continuation);
                    this.this$0 = toolsCaptureActivity;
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

                /* JADX WARN: Removed duplicated region for block: B:21:0x004a  */
                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @Nullable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final Object invokeSuspend(@NotNull Object obj) {
                    IUserCenter userCenter;
                    Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        IUserCenter userCenter2 = this.this$0.getUserCenter();
                        if (userCenter2 != null) {
                            this.label = 1;
                            obj = userCenter2.isLogin(this);
                            if (obj == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        }
                        userCenter = this.this$0.getUserCenter();
                        if (userCenter != null) {
                            this.label = 2;
                            if (userCenter.startLogin(this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        }
                        return Unit.INSTANCE;
                    }
                    if (i != 1) {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                        return Unit.INSTANCE;
                    }
                    ResultKt.throwOnFailure(obj);
                    if (((Boolean) obj).booleanValue()) {
                        this.this$0.takePhoto();
                        return Unit.INSTANCE;
                    }
                    userCenter = this.this$0.getUserCenter();
                    if (userCenter != null) {
                    }
                    return Unit.INSTANCE;
                }
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                CoroutineExtensionsKt.launch$default((AppCompatActivity) ToolsCaptureActivity.this, (CoroutineContext) Dispatchers.getMain(), (CoroutineStart) null, (Function2) new AnonymousClass1(ToolsCaptureActivity.this, null), 2, (Object) null);
            }
        });
        ViewExtensionsKt.setOnThrottleClickListener(getTvReshot(), new Function0<Unit>() { // from class: com.tmall.campus.scancode.activity.ToolsCaptureActivity.initTabs.7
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
                try {
                    ToolsCaptureActivity.this.enterPreviewMode();
                } catch (Exception e) {
                    Logger.i$default(Logger.INSTANCE, ToolsCaptureActivity.this.TAG, String.valueOf(e.getMessage()), null, 4, null);
                }
            }
        });
        ViewExtensionsKt.setOnThrottleClickListener(getTvRotate(), new Function0<Unit>() { // from class: com.tmall.campus.scancode.activity.ToolsCaptureActivity.initTabs.8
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
                ToolsCaptureActivity.this.rotateImageview();
            }
        });
        ViewExtensionsKt.setOnThrottleClickListener(getIvConfirm(), new Function0<Unit>() { // from class: com.tmall.campus.scancode.activity.ToolsCaptureActivity.initTabs.9
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: com.tmall.campus.scancode.activity.ToolsCaptureActivity$initTabs$9$1, reason: invalid class name */
            /* JADX INFO: compiled from: ToolsCaptureActivity.kt */
            @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
            @DebugMetadata(m86452c = "com.tmall.campus.scancode.activity.ToolsCaptureActivity$initTabs$9$1", m86453f = "ToolsCaptureActivity.kt", m86454i = {}, m86455l = {MediaPlayer.MEDIA_PLAYER_OPTION_GET_FIRST_VIDEO_POS, MediaPlayer.MEDIA_PLAYER_OPTION_GET_FIRST_AUDIO_POS, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_DECODER_STALL}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
            public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                int label;
                final /* synthetic */ ToolsCaptureActivity this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass1(ToolsCaptureActivity toolsCaptureActivity, Continuation<? super AnonymousClass1> continuation) {
                    super(2, continuation);
                    this.this$0 = toolsCaptureActivity;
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

                /* JADX WARN: Removed duplicated region for block: B:47:0x0106  */
                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @Nullable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final Object invokeSuspend(@NotNull Object obj) {
                    IUserCenter userCenter;
                    Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        IUserCenter userCenter2 = this.this$0.getUserCenter();
                        if (userCenter2 != null) {
                            this.label = 1;
                            obj = userCenter2.isLogin(this);
                            if (obj == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        }
                        userCenter = this.this$0.getUserCenter();
                        if (userCenter != null) {
                            this.label = 2;
                            if (userCenter.startLogin(this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        }
                        return Unit.INSTANCE;
                    }
                    if (i != 1) {
                        if (i == 2) {
                            ResultKt.throwOnFailure(obj);
                            return Unit.INSTANCE;
                        }
                        if (i != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                        return Unit.INSTANCE;
                    }
                    ResultKt.throwOnFailure(obj);
                    if (((Boolean) obj).booleanValue()) {
                        ImageUtil imageUtil = ImageUtil.INSTANCE;
                        ImageView imageView = this.this$0.getImageView();
                        Bitmap bitmap = this.this$0.sourceBitmap;
                        if (bitmap == null) {
                            return Unit.INSTANCE;
                        }
                        Bitmap bitmapCropImage = imageUtil.cropImage(imageView, bitmap, this.this$0.getCropView().getCropRect());
                        if (bitmapCropImage == null) {
                            String string = this.this$0.getString(R$string.image_upload_fail);
                            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                            ToastUtils.showToast$default(string, 0, 2, null);
                            return Unit.INSTANCE;
                        }
                        Matrix matrix = new Matrix();
                        if (this.this$0.shotAngle == 90.0f || this.this$0.shotAngle == -90.0f) {
                            matrix.postRotate(-this.this$0.shotAngle);
                        }
                        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmapCropImage, 0, 0, bitmapCropImage.getWidth(), bitmapCropImage.getHeight(), matrix, true);
                        File fileSaveBitmapToCacheFile = FileUtils.INSTANCE.saveBitmapToCacheFile(bitmapCreateBitmap, "cropped_" + System.currentTimeMillis());
                        if (fileSaveBitmapToCacheFile == null || !fileSaveBitmapToCacheFile.exists()) {
                            String string2 = this.this$0.getString(R$string.image_upload_fail);
                            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                            ToastUtils.showToast$default(string2, 0, 2, null);
                            return Unit.INSTANCE;
                        }
                        CoroutineDispatcher io2 = Dispatchers.getIO();
                        C262921 c262921 = new C262921(fileSaveBitmapToCacheFile, this.this$0, bitmapCreateBitmap, null);
                        this.label = 3;
                        if (BuildersKt.withContext(io2, c262921, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        return Unit.INSTANCE;
                    }
                    userCenter = this.this$0.getUserCenter();
                    if (userCenter != null) {
                    }
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: com.tmall.campus.scancode.activity.ToolsCaptureActivity$initTabs$9$1$1, reason: invalid class name and collision with other inner class name */
                /* JADX INFO: compiled from: ToolsCaptureActivity.kt */
                @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
                @DebugMetadata(m86452c = "com.tmall.campus.scancode.activity.ToolsCaptureActivity$initTabs$9$1$1", m86453f = "ToolsCaptureActivity.kt", m86454i = {}, m86455l = {MediaPlayer.MEDIA_PLAYER_OPTION_DEMUXER_STALL_THRESHOLD, MediaPlayer.MEDIA_PLAYER_OPTION_LAST_VIDEO_DEMUX_TIME}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
                public static final class C262921 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                    final /* synthetic */ File $file;
                    final /* synthetic */ Bitmap $rotateCroppedBitmap;
                    int label;
                    final /* synthetic */ ToolsCaptureActivity this$0;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C262921(File file, ToolsCaptureActivity toolsCaptureActivity, Bitmap bitmap, Continuation<? super C262921> continuation) {
                        super(2, continuation);
                        this.$file = file;
                        this.this$0 = toolsCaptureActivity;
                        this.$rotateCroppedBitmap = bitmap;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    @NotNull
                    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                        return new C262921(this.$file, this.this$0, this.$rotateCroppedBitmap, continuation);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    @Nullable
                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
                    public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
                        return ((C262921) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    @Nullable
                    public final Object invokeSuspend(@NotNull Object obj) {
                        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        int i = this.label;
                        if (i == 0) {
                            ResultKt.throwOnFailure(obj);
                            FileUploader fileUploader = FileUploader.INSTANCE;
                            String path = this.$file.getPath();
                            Intrinsics.checkNotNullExpressionValue(path, "getPath(...)");
                            this.label = 1;
                            obj = FileUploader.upload$default(fileUploader, path, false, false, null, this, 8, null);
                            if (obj == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        } else {
                            if (i != 1) {
                                if (i != 2) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                ResultKt.throwOnFailure(obj);
                                return Unit.INSTANCE;
                            }
                            ResultKt.throwOnFailure(obj);
                        }
                        OssResult ossResult = (OssResult) obj;
                        String objectKey = ossResult != null ? ossResult.getObjectKey() : null;
                        MainCoroutineDispatcher main = Dispatchers.getMain();
                        C262931 c262931 = new C262931(objectKey, this.this$0, this.$file, this.$rotateCroppedBitmap, null);
                        this.label = 2;
                        if (BuildersKt.withContext(main, c262931, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: com.tmall.campus.scancode.activity.ToolsCaptureActivity$initTabs$9$1$1$1, reason: invalid class name and collision with other inner class name */
                    /* JADX INFO: compiled from: ToolsCaptureActivity.kt */
                    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
                    @DebugMetadata(m86452c = "com.tmall.campus.scancode.activity.ToolsCaptureActivity$initTabs$9$1$1$1", m86453f = "ToolsCaptureActivity.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
                    public static final class C262931 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                        final /* synthetic */ File $file;
                        final /* synthetic */ String $key;
                        final /* synthetic */ Bitmap $rotateCroppedBitmap;
                        int label;
                        final /* synthetic */ ToolsCaptureActivity this$0;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        public C262931(String str, ToolsCaptureActivity toolsCaptureActivity, File file, Bitmap bitmap, Continuation<? super C262931> continuation) {
                            super(2, continuation);
                            this.$key = str;
                            this.this$0 = toolsCaptureActivity;
                            this.$file = file;
                            this.$rotateCroppedBitmap = bitmap;
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        @NotNull
                        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                            return new C262931(this.$key, this.this$0, this.$file, this.$rotateCroppedBitmap, continuation);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        @Nullable
                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
                        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
                            return ((C262931) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        @Nullable
                        public final Object invokeSuspend(@NotNull Object obj) {
                            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                            if (this.label != 0) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            ResultKt.throwOnFailure(obj);
                            String str = this.$key;
                            if (str == null || str.length() == 0) {
                                String string = this.this$0.getString(R$string.image_upload_fail);
                                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                                ToastUtils.showToast$default(string, 0, 2, null);
                            } else {
                                ((Request) ((Request) ((Request) ((Request) ((Request) DRouter.build("/photoSolve/page").putExtra(FileProvider.ATTR_PATH, this.$file.getPath())).putExtra("key", this.$key)).putExtra("width", this.$rotateCroppedBitmap.getWidth())).putExtra("height", this.$rotateCroppedBitmap.getHeight())).putExtra("loginRequired", true)).start();
                                this.this$0.finish();
                            }
                            return Unit.INSTANCE;
                        }
                    }
                }
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                Logger.viewClick$default(Logger.INSTANCE, "Page_ScanCode", BlockEnum.PHOTO_SOLVE_SEND.getBlock(), null, 4, null);
                CoroutineExtensionsKt.launch$default((AppCompatActivity) ToolsCaptureActivity.this, (CoroutineContext) Dispatchers.getMain(), (CoroutineStart) null, (Function2) new AnonymousClass1(ToolsCaptureActivity.this, null), 2, (Object) null);
            }
        });
        this.orientationListener = new OrientationEventListener() { // from class: com.tmall.campus.scancode.activity.ToolsCaptureActivity.initTabs.10
            {
                super(ToolsCaptureActivity.this);
            }

            @Override // android.view.OrientationEventListener
            public void onOrientationChanged(int orientation) {
                if (orientation == -1) {
                    return;
                }
                float fCalculateRotationAngle = ToolsCaptureActivity.this.calculateRotationAngle(orientation);
                if (fCalculateRotationAngle == ToolsCaptureActivity.this.lastTargetAngle) {
                    return;
                }
                ToolsCaptureActivity.this.lastTargetAngle = fCalculateRotationAngle;
                ToolsCaptureActivity.this.rotateButtons(fCalculateRotationAngle);
            }
        };
        Logger.bindExposureTag$default(Logger.INSTANCE, getImageView(), "page_photosolve_crop", "0", null, 8, null);
    }

    public final void checkNotShowAI() {
        String value = VersionManager.INSTANCE.getLatestVersionInfo().getValue();
        boolean z = ConfigKVPreferences.INSTANCE.getBoolean("enablePhotoSolving", false);
        if (Intrinsics.areEqual(value, AppInfo.INSTANCE.getAppVersionName()) || !z) {
            ViewExtensionsKt.gone(getRlTabSelector());
        } else {
            ViewExtensionsKt.visible(getRlTabSelector());
        }
    }

    public final void rotateImageview() {
        Bitmap bitmap = this.sourceBitmap;
        if (bitmap != null) {
            Matrix matrix = new Matrix();
            matrix.postRotate(-90.0f);
            this.sourceBitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
            getImageView().setImageBitmap(this.sourceBitmap);
            RectF displayedRectF = ImageUtil.INSTANCE.getDisplayedRectF(getImageView());
            if (displayedRectF == null) {
                return;
            }
            getCropView().setLimitRect(displayedRectF);
        }
    }

    public final void calculateRect() {
        float rotation = getBoarderView().getRotation();
        RectF rectF = new RectF(getBoarderView().getLeft(), getBoarderView().getTop(), getBoarderView().getRight(), getBoarderView().getBottom());
        float fCenterX = rectF.centerX();
        float fCenterY = rectF.centerY();
        Matrix matrix = new Matrix();
        matrix.setRotate(rotation, fCenterX, fCenterY);
        RectF rectF2 = new RectF(rectF);
        matrix.mapRect(rectF2);
        getCropView().setCropRect(rectF2);
    }

    public final void takePhoto() {
        try {
            try {
                Camera camera = this.bqcScanService.getCamera();
                Camera.Parameters parameters = camera != null ? camera.getParameters() : null;
                if (parameters != null) {
                    parameters.set("camera-sound-forced", "0");
                }
                if (parameters != null) {
                    parameters.setFlashMode(TLogConstant.TLOG_MODULE_OFF);
                }
                Camera camera2 = this.bqcScanService.getCamera();
                if (camera2 != null) {
                    camera2.setParameters(parameters);
                }
                Camera camera3 = this.bqcScanService.getCamera();
                if (camera3 != null) {
                    camera3.enableShutterSound(false);
                }
            } catch (Exception e) {
                Logger.i$default(Logger.INSTANCE, this.TAG, String.valueOf(e.getMessage()), null, 4, null);
            }
            Camera camera4 = this.bqcScanService.getCamera();
            if (camera4 != null) {
                camera4.takePicture(null, null, new Camera.PictureCallback() { // from class: com.tmall.campus.scancode.activity.ToolsCaptureActivity$$ExternalSyntheticLambda3
                    @Override // android.hardware.Camera.PictureCallback
                    public final void onPictureTaken(byte[] bArr, Camera camera5) {
                        ToolsCaptureActivity.takePhoto$lambda$4(this.f$0, bArr, camera5);
                    }
                });
            }
        } catch (Exception e2) {
            Logger.i$default(Logger.INSTANCE, this.TAG, String.valueOf(e2.getMessage()), null, 4, null);
        }
    }

    public static final void takePhoto$lambda$4(ToolsCaptureActivity this$0, byte[] data, Camera camera) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(data, "data");
        try {
            this$0.shotAngle = this$0.lastTargetAngle;
            int iCalculateRotationAngle = CameraUtil.INSTANCE.calculateRotationAngle();
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inSampleSize = 2;
            Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(data, 0, data.length, options);
            Matrix matrix = new Matrix();
            matrix.postRotate(iCalculateRotationAngle);
            this$0.sourceBitmap = Bitmap.createBitmap(bitmapDecodeByteArray, 0, 0, bitmapDecodeByteArray.getWidth(), bitmapDecodeByteArray.getHeight(), matrix, true);
            this$0.showPhoto();
            this$0.bqcScanService.getCamera().startPreview();
        } catch (Exception e) {
            Logger.i$default(Logger.INSTANCE, this$0.TAG, String.valueOf(e.getMessage()), null, 4, null);
        }
    }

    public final void showPhoto() {
        runOnUiThread(new Runnable() { // from class: com.tmall.campus.scancode.activity.ToolsCaptureActivity$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                ToolsCaptureActivity.showPhoto$lambda$5(this.f$0);
            }
        });
    }

    public static final void showPhoto$lambda$5(ToolsCaptureActivity this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.enterEditMode();
        Glide.with((FragmentActivity) this$0).load(this$0.sourceBitmap).into(this$0.getImageView());
        ImageUtil imageUtil = ImageUtil.INSTANCE;
        Bitmap bitmap = this$0.sourceBitmap;
        CropView.Companion companion = CropView.INSTANCE;
        RectF displayedRectF = imageUtil.getDisplayedRectF(bitmap, companion.getCropViewWidth(), companion.getCropViewHeight());
        if (displayedRectF == null) {
            return;
        }
        this$0.getCropView().setLimitRect(displayedRectF);
        this$0.calculateRect();
    }

    public final void enterEditMode() {
        getImageView().setVisibility(0);
        getTvReshot().setVisibility(0);
        getTvRotate().setVisibility(0);
        getTvImportAlbum().setVisibility(8);
        getIvTakeAShot().setVisibility(8);
        getTvRecords().setVisibility(8);
        getLlTab().setVisibility(4);
        getTvEditTip().setVisibility(0);
        getCropView().setVisibility(0);
        getIvConfirm().setVisibility(0);
    }

    public final void enterPreviewMode() {
        getImageView().setVisibility(8);
        getTvReshot().setVisibility(8);
        getTvRotate().setVisibility(8);
        getTvImportAlbum().setVisibility(0);
        getIvTakeAShot().setVisibility(0);
        getTvRecords().setVisibility(0);
        getLlTab().setVisibility(0);
        getTvEditTip().setVisibility(8);
        getCropView().setVisibility(8);
        getIvConfirm().setVisibility(8);
        getImageView().setImageBitmap(null);
    }

    public final void rotateButtons(float targetAngle) {
        Iterator<View> it = this.rotateViews.iterator();
        while (it.hasNext()) {
            it.next().animate().rotation(targetAngle).setDuration(300L).setInterpolator(new DecelerateInterpolator()).start();
        }
        if (targetAngle == 0.0f || targetAngle == 180.0f) {
            transBoarderView(getBoarderView(), (int) Resource.getDimens(R$dimen.dp_350), (int) Resource.getDimens(R$dimen.dp_150));
        } else {
            transBoarderView(getBoarderView(), (int) Resource.getDimens(R$dimen.dp_467), (int) Resource.getDimens(R$dimen.dp_140));
        }
    }

    public final void transBoarderView(final View target, final int targetWidth, final int targetHeight) {
        final int width = target.getWidth();
        final int height = target.getHeight();
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(300L);
        valueAnimatorOfFloat.setInterpolator(new DecelerateInterpolator());
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.tmall.campus.scancode.activity.ToolsCaptureActivity$$ExternalSyntheticLambda8
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                ToolsCaptureActivity.transBoarderView$lambda$6(width, targetWidth, height, targetHeight, this, target, valueAnimator);
            }
        });
        valueAnimatorOfFloat.start();
    }

    public static final void transBoarderView$lambda$6(int i, int i2, int i3, int i4, ToolsCaptureActivity this$0, View target, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(target, "$target");
        Intrinsics.checkNotNullParameter(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        this$0.updateViewSize(target, (int) (i + ((i2 - i) * fFloatValue)), (int) (i3 + ((i4 - i3) * fFloatValue)));
    }

    public final void updateViewSize(View target, int width, int height) {
        ViewGroup.LayoutParams layoutParams = target.getLayoutParams();
        layoutParams.width = width;
        layoutParams.height = height;
        target.setLayoutParams(layoutParams);
    }

    public final void initTorch() {
        if (this.bqcScanService.isTorchOn()) {
            getIvTorch().setBackgroundResource(R$drawable.bg_circle_white);
            getIvTorch().setImageResource(R$drawable.ic_torch_on);
        } else {
            getIvTorch().setBackgroundResource(R$drawable.bg_circle_trans);
            getIvTorch().setImageResource(R$drawable.ic_torch_off);
        }
    }

    public final void switchTorch() {
        this.bqcScanService.setTorch(!this.bqcScanService.isTorchOn());
        initTorch();
    }

    public final void selectScan() {
        this.tab = "scan";
        this.scanHandler.enableScan();
        getIvAlbum().setVisibility(0);
        getMScanTopView().setVisibility(0);
        getTvScan().setBackground(getDrawable(com.tmall.campus.p1499ui.R$drawable.bg_white_50));
        getTvScan().setTextColor(-16777216);
        getTvShotForAnswer().setBackground(null);
        getTvShotForAnswer().setTextColor(-1);
        getTvAiNotSel().setVisibility(0);
        getTvAiSel().setVisibility(8);
        getLlOp().setVisibility(8);
        getClAd().setVisibility(0);
        getBoarderView().setVisibility(8);
        getIvGif().setVisibility(8);
        if (this.showIvConfig) {
            ViewExtensionsKt.visible(getIvConfig());
        }
        startScanAnim();
    }

    public final void startScanAnim() {
        getIvScan().post(new Runnable() { // from class: com.tmall.campus.scancode.activity.ToolsCaptureActivity$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                ToolsCaptureActivity.startScanAnim$lambda$7(this.f$0);
            }
        });
    }

    public static final void startScanAnim$lambda$7(ToolsCaptureActivity this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.getIvScan().setVisibility(0);
        Object parent = this$0.getIvScan().getParent();
        if ((parent instanceof View ? (View) parent : null) == null) {
            return;
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this$0.getIvScan(), "translationY", 0.0f, r1.getHeight() + (this$0.getIvScan().getHeight() * 2));
        this$0.scanAnimator = objectAnimatorOfFloat;
        if (objectAnimatorOfFloat != null) {
            objectAnimatorOfFloat.setDuration(C3774b.f5560a);
        }
        ObjectAnimator objectAnimator = this$0.scanAnimator;
        if (objectAnimator != null) {
            objectAnimator.setInterpolator(new LinearInterpolator());
        }
        ObjectAnimator objectAnimator2 = this$0.scanAnimator;
        if (objectAnimator2 != null) {
            objectAnimator2.setRepeatCount(-1);
        }
        ObjectAnimator objectAnimator3 = this$0.scanAnimator;
        if (objectAnimator3 != null) {
            objectAnimator3.start();
        }
    }

    public final void stopScanAnim() {
        getIvScan().setVisibility(8);
        ObjectAnimator objectAnimator = this.scanAnimator;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
    }

    public final void selectShotForAnswer() {
        this.tab = "photoSolve";
        this.scanHandler.disableScan();
        getIvAlbum().setVisibility(8);
        getMScanTopView().setVisibility(8);
        getTvScan().setBackground(null);
        getTvScan().setTextColor(-1);
        getTvShotForAnswer().setBackground(getDrawable(com.tmall.campus.p1499ui.R$drawable.bg_white_50));
        getTvShotForAnswer().setTextColor(-16777216);
        getTvAiNotSel().setVisibility(8);
        getTvAiSel().setVisibility(0);
        getLlOp().setVisibility(0);
        getClAd().setVisibility(8);
        getBoarderView().setVisibility(0);
        ViewExtensionsKt.gone(getIvConfig());
        stopScanAnim();
    }

    private final void showAd() {
        AdNode adNode = AdNode.SCANBANNER;
        String node = adNode.getNode();
        AdConfigNode adConfigNode = AdConfigNode.SCANBANNER;
        if (StringUtils.isBlank(CampusAd.getAdid(node, adConfigNode.getProgramNode(), null, null))) {
            getFlAdContainer().setVisibility(8);
        } else {
            getFlAdContainer().setVisibility(0);
            CampusAd.showMixAd(this, getFlAdContainer(), adNode.getNode(), adConfigNode.getProgramNode(), new Function1<Boolean, Unit>() { // from class: com.tmall.campus.scancode.activity.ToolsCaptureActivity.showAd.1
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
                        ProgramConfigUtils.handleCloseStatus(AdConfigNode.SCANBANNER.getProgramNode(), null);
                    }
                    ToolsCaptureActivity.this.getFlAdContainer().setVisibility(8);
                }
            });
        }
    }

    public final void configPreviewAndRecognitionEngine() {
        if (!this.mUseNewSurface) {
            if (this.bqcServiceSetup) {
                this.bqcScanService.setDisplay(getMTextureView());
                CameraHandler cameraHandler = this.cameraScanHandler;
                if (cameraHandler != null) {
                    cameraHandler.onSurfaceViewAvailable();
                }
                this.scanHandler.registerAllEngine();
                setScanType(this.mScanType, this.mEngineType, true);
                return;
            }
            return;
        }
        if (!this.bqcServiceSetup || this.mSurfaceHolder == null) {
            return;
        }
        this.bqcScanService.setDisplay(getMSurfaceView());
        CameraHandler cameraHandler2 = this.cameraScanHandler;
        if (cameraHandler2 != null) {
            cameraHandler2.onSurfaceViewAvailable();
        }
        this.scanHandler.registerAllEngine();
        setScanType(this.mScanType, this.mEngineType, true);
    }

    public final void setScanType(ScanType scanType, BQCCameraParam.MaEngineType engineType, boolean firstAutoStarted) {
        if (firstAutoStarted || this.mScanType != scanType) {
            this.scanHandler.disableScan();
            this.mScanType = scanType;
            this.mEngineType = engineType;
            this.scanHandler.setScanType(scanType, engineType);
            if (this.albumRecognizing || this.scanSuccess) {
                return;
            }
            this.scanHandler.enableScan();
        }
    }

    public final void autoStartScan() {
        CameraHandler cameraHandler = this.cameraScanHandler;
        if (cameraHandler != null) {
            cameraHandler.init(this, this.bqcCallback);
        }
        this.scanHandler.setContext(this, this);
        startPreview();
    }

    @Override // com.tmall.campus.p1499ui.base.IPageTracker
    @NotNull
    public String getTrackPageName() {
        return "Page_ScanCode";
    }

    /* JADX INFO: renamed from: com.tmall.campus.scancode.activity.ToolsCaptureActivity$makeScanResultCallback$1 */
    /* JADX INFO: compiled from: ToolsCaptureActivity.kt */
    @Metadata(m86442d1 = {"\u0000/\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\r\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0011\u0010\u0010J'\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m86443d2 = {"com/tmall/campus/scancode/activity/ToolsCaptureActivity$makeScanResultCallback$1", "", "Lcom/alipay/mobile/mascanengine/MultiMaScanResult;", "maScanResult", "", "onResultMa", "(Lcom/alipay/mobile/mascanengine/MultiMaScanResult;)V", "", "v", "onGetMaProportion", "(F)V", "", "i", "onGetMaProportionAndSource", "(FI)V", "onGetAvgGray", "(I)V", "onGetRecognizeStage", "globalStd", "localStd", "", "whetherBlur", "onGetWhetherFrameBlur", "(FFZ)V", "campus_scancode_release"}, m86444k = 1, m86445mv = {1, 9, 0})
    public static final class C228231 implements MaScanCallback, IOnMaSDKDecodeInfo {
        @Override // com.alipay.mobile.mascanengine.IOnMaSDKDecodeInfo
        public void onGetMaProportionAndSource(float v, int i) {
        }

        @Override // com.alipay.mobile.mascanengine.IOnMaSDKDecodeInfo
        public void onGetRecognizeStage(int i) {
        }

        @Override // com.alipay.mobile.mascanengine.IOnMaSDKDecodeInfo
        public void onGetWhetherFrameBlur(float globalStd, float localStd, boolean whetherBlur) {
        }

        public C228231() {
        }

        @Override // com.alipay.mobile.mascanengine.MaScanCallback
        public void onResultMa(@NotNull MultiMaScanResult maScanResult) {
            Intrinsics.checkNotNullParameter(maScanResult, "maScanResult");
            if (ToolsCaptureActivity.this.isFinishing() || ToolsCaptureActivity.this.isDestroyed()) {
                return;
            }
            ToolsCaptureActivity.this.scanSuccess = true;
            ToolsCaptureActivity.this.scanHandler.disableScan();
            ToolsCaptureActivity.this.setScanResult(maScanResult);
        }

        @Override // com.alipay.mobile.mascanengine.IOnMaSDKDecodeInfo
        public void onGetMaProportion(float v) {
            ToolsCaptureActivity.this.getMScanTopView().onGetMaProportion(v);
        }

        @Override // com.alipay.mobile.mascanengine.IOnMaSDKDecodeInfo
        public void onGetAvgGray(int i) {
            ToolsCaptureActivity.this.getMScanTopView().onGetAvgGray(i);
        }
    }

    @Override // com.tmall.campus.scancode.ScanHandler.ScanResultCallbackProducer
    @Nullable
    public BQCScanEngine.EngineCallback makeScanResultCallback(@NotNull ScanType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        if (type == ScanType.SCAN_MA) {
            return new C228231();
        }
        return null;
    }

    public final void startPreview() {
        Map<String, Object> mapInitCameraControlParams = initCameraControlParams();
        mapInitCameraControlParams.put(BQCCameraParam.ConfigParam.KEY_SUPPORT_FRAME_CALLBACK, BQCCameraParam.VALUE_YES);
        CameraHandler cameraHandler = this.cameraScanHandler;
        if (cameraHandler != null) {
            cameraHandler.configAndOpenCamera(mapInitCameraControlParams);
        }
        if (this.albumRecognizing) {
            return;
        }
        this.bqcScanService.setScanEnable(true);
    }

    public final Map<String, Object> initCameraControlParams() {
        HashMap map = new HashMap();
        map.put(BQCCameraParam.ConfigParam.KEY_SUPPORT_PICTURE_SIZE, BQCCameraParam.VALUE_NO);
        map.put(BQCCameraParam.ConfigParam.KEY_ENABLE_COMPATIBLE, BQCCameraParam.VALUE_NO);
        map.put(BQCCameraParam.ConfigParam.KEY_MERGE_CAMERA_PARAM, ",,,,yes,,yes,c_picture,,");
        return map;
    }

    public final void realStopPreview() {
        Logger.i$default(Logger.INSTANCE, this.TAG, "Real stop preview called ! ", null, 4, null);
        CameraHandler cameraHandler = this.cameraScanHandler;
        if (cameraHandler != null) {
            cameraHandler.closeCamera();
        }
        this.scanHandler.disableScan();
    }

    public final void restartScan() {
        this.scanHandler.enableScan();
        this.scanSuccess = false;
    }

    public final void initScanRect() {
        int width;
        int height;
        if (!this.mUseNewSurface) {
            width = getMTextureView().getWidth();
            height = getMTextureView().getHeight();
        } else {
            width = getMSurfaceView().getWidth();
            height = getMSurfaceView().getHeight();
        }
        getMScanTopView().onStartScan();
        if (this.scanRect == null) {
            this.scanRect = getMScanTopView().getScanRect(this.bqcScanService.getCamera(), width, height);
            float cropWidth = getMScanTopView().getCropWidth();
            Log.d(this.TAG, "cropWidth: " + cropWidth);
        }
        this.bqcScanService.setScanRegion(this.scanRect);
        this.bqcScanService.setFocusArea(getMScanTopView().getScanRegion());
    }

    @Override // com.tmall.campus.p1499ui.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() throws IllegalAccessException, InstantiationException {
        String string;
        OrientationEventListener orientationEventListener;
        super.onResume();
        initTorch();
        this.pauseOrResume = 1;
        OrientationEventListener orientationEventListener2 = this.orientationListener;
        if (orientationEventListener2 != null && orientationEventListener2.canDetectOrientation() && (orientationEventListener = this.orientationListener) != null) {
            orientationEventListener.enable();
        }
        PermissionState permissionState = RTPermissions.getPermissionState(this, this.cameraPermission);
        if (permissionState == PermissionState.ALLOWED) {
            resumeInner();
            return;
        }
        boolean zAreEqual = Intrinsics.areEqual(getIntent().getStringExtra("from"), "course");
        boolean z = this.isCameraRequested;
        if (z || permissionState != PermissionState.DENY) {
            if (z) {
                return;
            }
            RTPermissions.requestPermissions(PermissionManager.INSTANCE.getCameraPermissions(), Resource.getString(com.tmall.campus.permission.R$string.camera_permission_tip), zAreEqual ? PermissionScene.IMPORT_COURSE_SCAN : null, new Function1<Boolean, Unit>() { // from class: com.tmall.campus.scancode.activity.ToolsCaptureActivity.onResume.1
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                    invoke(bool.booleanValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(boolean z2) {
                    if (z2) {
                        ToolsCaptureActivity.this.resumeInner();
                    }
                    ToolsCaptureActivity.this.isCameraRequested = true;
                }
            });
        } else {
            String string2 = Resource.getString(com.tmall.campus.permission.R$string.camera_scan_guide_title);
            if (zAreEqual) {
                string = Resource.getString(com.tmall.campus.permission.R$string.camera_scan_guide_content);
            } else {
                string = Resource.getString(com.tmall.campus.permission.R$string.permission_camera_content);
            }
            showPermissionGuideDialog(string2, string);
            this.isCameraRequested = true;
        }
    }

    private final void showPermissionGuideDialog(String title, String content) {
        NormalConfirmDialog normalConfirmDialogNewInstance = NormalConfirmDialog.INSTANCE.newInstance(title, content, Resource.getString(com.tmall.campus.p1499ui.R$string.dialog_confirm), Resource.getString(com.tmall.campus.p1499ui.R$string.dialog_cancel));
        normalConfirmDialogNewInstance.setOnDismissListener(new Function1<Boolean, Unit>() { // from class: com.tmall.campus.scancode.activity.ToolsCaptureActivity.showPermissionGuideDialog.1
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
                    JumpPathUtils.openSettings(ToolsCaptureActivity.this);
                }
            }
        });
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        normalConfirmDialogNewInstance.show(supportFragmentManager, (String) null);
    }

    public final void resumeInner() {
        if (this.firstAutoStarted || this.scanSuccess) {
            return;
        }
        try {
            autoStartScan();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        Log.e(this.TAG, "Pause activity !");
        this.pauseOrResume = -1;
        this.firstAutoStarted = false;
        this.scanHandler.disableScanSync();
        realStopPreview();
        CameraHandler cameraHandler = this.cameraScanHandler;
        if (cameraHandler != null) {
            cameraHandler.release(this.postcode);
        }
        this.scanHandler.reset();
        OrientationEventListener orientationEventListener = this.orientationListener;
        if (orientationEventListener != null) {
            orientationEventListener.disable();
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        this.scanHandler.disableScan();
        this.scanHandler.removeContext();
        this.scanHandler.destroy();
        this.bqcScanService.serviceOut(null);
        getMScanTopView().detachActivity();
        AutoZoomOperator autoZoomOperator = this.autoZoomOperator;
        if (autoZoomOperator != null) {
            autoZoomOperator.clearActivity();
        }
        ScanExecutor.close();
        if (Intrinsics.areEqual(this.processType, "mega")) {
            Intent intent = getIntent();
            if (intent == null) {
                return;
            }
            MegaCallbackManager.setCallbackResult(intent, null);
            return;
        }
        WVCallbackManager wVCallbackManager = WVCallbackManager.INSTANCE;
        Intent intent2 = getIntent();
        if (intent2 == null) {
            return;
        }
        WVCallbackManager.callbackError$default(wVCallbackManager, intent2, "HY_FAILED", "User canceled", null, 8, null);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        Uri data2;
        super.onActivityResult(requestCode, resultCode, data);
        if (data == null || requestCode != 2 || (data2 = data.getData()) == null) {
            return;
        }
        if (Intrinsics.areEqual(this.tab, "scan")) {
            getMScanTopView().onPictureSelected(data2);
        } else if (Intrinsics.areEqual(this.tab, "photoSolve")) {
            CoroutineExtensionsKt.launch$default((AppCompatActivity) this, (CoroutineContext) null, (CoroutineStart) null, (Function2) new C228241(data2, null), 3, (Object) null);
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.scancode.activity.ToolsCaptureActivity$onActivityResult$1 */
    /* JADX INFO: compiled from: ToolsCaptureActivity.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.scancode.activity.ToolsCaptureActivity$onActivityResult$1", m86453f = "ToolsCaptureActivity.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C228241 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Uri $uri;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C228241(Uri uri, Continuation<? super C228241> continuation) {
            super(2, continuation);
            this.$uri = uri;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return ToolsCaptureActivity.this.new C228241(this.$uri, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C228241) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            ToolsCaptureActivity toolsCaptureActivity = ToolsCaptureActivity.this;
            toolsCaptureActivity.sourceBitmap = ImageUtils.uri2Bitmap(toolsCaptureActivity, this.$uri);
            ToolsCaptureActivity.this.showPhoto();
            return Unit.INSTANCE;
        }
    }

    public final void showAlertDialog(String msg) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setMessage(msg).setPositiveButton(getString(R$string.scancode_confirm), new DialogInterface.OnClickListener() { // from class: com.tmall.campus.scancode.activity.ToolsCaptureActivity$$ExternalSyntheticLambda6
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                ToolsCaptureActivity.showAlertDialog$lambda$8(this.f$0, dialogInterface, i);
            }
        });
        builder.show();
    }

    public static final void showAlertDialog$lambda$8(ToolsCaptureActivity this$0, DialogInterface dialogInterface, int i) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.onScanResult("UNKNOWN", "");
    }

    public final void doSelectPic() {
        PermissionState permissionState = RTPermissions.getPermissionState(this, this.storagePermission);
        if (permissionState == PermissionState.ALLOWED) {
            openAlbum();
        } else if (permissionState == PermissionState.DENY) {
            showPermissionGuideDialog(Resource.getString(com.tmall.campus.permission.R$string.storage_guide_title), Resource.getString(com.tmall.campus.permission.R$string.permission_album_content));
        } else {
            RTPermissions.requestAlbum(new Function1<Boolean, Unit>() { // from class: com.tmall.campus.scancode.activity.ToolsCaptureActivity.doSelectPic.1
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
                        ToolsCaptureActivity.this.openAlbum();
                    }
                }
            });
        }
    }

    public final void openAlbum() {
        Intent intent = new Intent("android.intent.action.GET_CONTENT");
        intent.setType(SelectMimeType.SYSTEM_IMAGE);
        startActivityForResult(intent, 2);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x006d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void setScanResult(BQCScanResult multiMaScanResult) {
        String str;
        this.bqcScanService.setTorch(false);
        String string = "UNKNOWN";
        if (multiMaScanResult != null) {
            try {
                if ((multiMaScanResult instanceof MultiMaScanResult) && ((MultiMaScanResult) multiMaScanResult).maScanResults.length > 0) {
                    MaScanResult maScanResult = ((MultiMaScanResult) multiMaScanResult).maScanResults[0];
                    string = maScanResult.type.toString();
                    str = maScanResult.text;
                    try {
                        Logger.INSTANCE.m78658d(this.TAG, "扫码结果为：" + str, "scancode");
                    } catch (Exception e) {
                        e = e;
                        Logger.e$default(Logger.INSTANCE, this.TAG, String.valueOf(e.getMessage()), null, 4, null);
                    }
                } else if (multiMaScanResult instanceof MaScanResult) {
                    string = ((MaScanResult) multiMaScanResult).type.toString();
                    str = ((MaScanResult) multiMaScanResult).text;
                } else {
                    str = "";
                }
            } catch (Exception e2) {
                e = e2;
                str = "";
            }
        }
        String stringConfig = ConfigUtils.readStringConfig("rescan_regex", "");
        if (str != null) {
            try {
                if (new Regex(stringConfig).matches(str)) {
                    String[] strArr = new String[1];
                    strArr[0] = str != null ? str : "";
                    Logger.info("scan", "rescan", strArr);
                    restartScan();
                    return;
                }
            } catch (Exception unused) {
            }
        }
        onScanResult(string, str != null ? str : "");
    }

    public final void onScanResult(final String type, final String scanResult) {
        runOnUiThread(new Runnable() { // from class: com.tmall.campus.scancode.activity.ToolsCaptureActivity$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                ToolsCaptureActivity.onScanResult$lambda$9(this.f$0, type, scanResult);
            }
        });
    }

    public static final void onScanResult$lambda$9(ToolsCaptureActivity this$0, String type, String scanResult) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(type, "$type");
        Intrinsics.checkNotNullParameter(scanResult, "$scanResult");
        this$0.scanHandler.shootSound();
        ScanEngine.getOnScanResultListener();
        if (this$0.needNoAction) {
            Intent intent = this$0.getIntent();
            if (intent != null) {
                if (Intrinsics.areEqual(this$0.processType, "mega")) {
                    MegaCallbackManager.setCallbackResult(intent, scanResult);
                } else {
                    WVCallbackManager.setCallbackResult(intent, scanResult);
                }
            }
        } else {
            this$0.executeScanAction(scanResult);
        }
        this$0.finish();
    }

    public final void executeScanAction(String result) {
        try {
            if (processDx(result) || startWithScanPCCodeUrl(result)) {
                return;
            }
            String strHandleScanResult = LocalUrlConfig.handleScanResult(result);
            if (strHandleScanResult != null && !StringsKt__StringsJVMKt.isBlank(strHandleScanResult)) {
                INavigator navigator = getNavigator();
                if (navigator != null) {
                    Uri uri = Uri.parse(strHandleScanResult);
                    Intrinsics.checkNotNullExpressionValue(uri, "parse(this)");
                    navigator.openPage(this, uri);
                }
                Logger.info("scan", "result", result);
                return;
            }
            Logger.info("scan", "miss", result);
            ToastUtils.showToast(Resource.getString(R$string.not_support_url), 17);
        } catch (Exception e) {
            Logger.info("scan", "miss", result, String.valueOf(e.getMessage()));
        }
    }

    public final boolean processDx(String result) {
        try {
            Uri uri = Uri.parse(result);
            Intrinsics.checkNotNullExpressionValue(uri, "parse(this)");
            if (!TextUtils.isEmpty(uri.getQueryParameter("dx_debugger"))) {
                Class.forName("com.taobao.android.dinamicx.devtools.DevtoolsInitializer").getMethod("launch", Context.class, String.class).invoke(null, AppInfo.getAppContext(), result);
            } else {
                if (TextUtils.isEmpty(uri.getQueryParameter("previewParam"))) {
                    return false;
                }
                String queryParameter = uri.getQueryParameter("previewParam");
                if (queryParameter != null && StringsKt__StringsKt.contains$default((CharSequence) queryParameter, (CharSequence) "templateMock=", false, 2, (Object) null)) {
                    String strSubstring = queryParameter.substring(StringsKt__StringsKt.indexOf$default((CharSequence) queryParameter, C3734a.f5362h, 0, false, 6, (Object) null) + 1);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                    Logger.INSTANCE.m78660i(this.TAG, "templateMock:" + strSubstring, "tmall_campus");
                    ((Request) DRouter.build("/dx/dxPreview").putExtra("previewUrl", strSubstring)).start(this);
                }
            }
            return true;
        } catch (Throwable th) {
            Logger.info("scan", "miss", result, String.valueOf(th.getMessage()));
            return false;
        }
    }

    public final boolean startWithScanPCCodeUrl(String result) {
        IUserCenter iUserCenter = this.service;
        if (iUserCenter == null || !iUserCenter.isQRLoginUrl(result)) {
            return false;
        }
        this.service.qrLogin(this, result);
        return true;
    }

    public final void startContinueZoom(int zoom) {
        AutoZoomOperator autoZoomOperator = this.autoZoomOperator;
        if (autoZoomOperator != null) {
            autoZoomOperator.startAutoZoom(zoom, 0);
        }
    }

    public final void setZoom(int zoom) {
        this.bqcScanService.setZoom(zoom);
    }

    public final void revertZoom() {
        this.bqcScanService.setZoom(Integer.MIN_VALUE);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        ScanEngine.getOnScanResultListener();
        Intent intent = new Intent();
        intent.putExtra("type", "UNKNOWN");
        intent.putExtra("scanCode", "");
        setResult(0, intent);
        super.onBackPressed();
    }

    /* JADX INFO: compiled from: ToolsCaptureActivity.kt */
    @Metadata(m86442d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\u00020\n8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\u000b¨\u0006\f"}, m86443d2 = {"Lcom/tmall/campus/scancode/activity/ToolsCaptureActivity$Companion;", "", "()V", "ANIMATION_DURATION", "", "DX_DEBUGGER", "", "LOCAL_PICS_REQUEST", "PREVIEW_PARAM", "isSkiaGlOpen", "", "()Z", "campus_scancode_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Companion() {
        }

        public final boolean isSkiaGlOpen() {
            String str = null;
            try {
                Object objInvoke = Class.forName("android.os.SystemProperties").getMethod("get", String.class).invoke(null, "debug.hwui.renderer");
                Intrinsics.checkNotNull(objInvoke, "null cannot be cast to non-null type kotlin.String");
                str = (String) objInvoke;
            } catch (ClassNotFoundException unused) {
                Logger.e$default(Logger.INSTANCE, "skiaGlUsedDetect", "ClassNotFoundException error", null, 4, null);
            } catch (IllegalAccessException unused2) {
                Logger.e$default(Logger.INSTANCE, "skiaGlUsedDetect", "IllegalAccessException error", null, 4, null);
            } catch (NoSuchMethodException unused3) {
                Logger.e$default(Logger.INSTANCE, "skiaGlUsedDetect", "NoSuchMethodException error", null, 4, null);
            } catch (InvocationTargetException unused4) {
                Logger.e$default(Logger.INSTANCE, "skiaGlUsedDetect", "InvocationTargetException error", null, 4, null);
            }
            return !TextUtils.isEmpty(str) && TextUtils.equals(str, "skiagl");
        }
    }
}
