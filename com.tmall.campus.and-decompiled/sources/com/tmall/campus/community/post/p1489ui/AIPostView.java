package com.tmall.campus.community.post.p1489ui;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.text.Editable;
import android.text.Selection;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextWatcher;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.text.style.ForegroundColorSpan;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.constraintlayout.widget.Group;
import androidx.core.view.GravityCompat;
import androidx.core.view.MarginLayoutParamsCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.ali.user.mobile.login.model.LoginConstant;
import com.alibaba.fastjson.JSON;
import com.bumptech.glide.load.resource.bitmap.CenterCrop;
import com.bumptech.glide.request.RequestListener;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.taobao.android.weex_framework.monitor.MUSMonitor;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.baseschool.SchoolUtils;
import com.tmall.campus.community.DimensionExtensionsKt;
import com.tmall.campus.community.LoadingExtensionsKt;
import com.tmall.campus.community.PostUtils;
import com.tmall.campus.community.R$drawable;
import com.tmall.campus.community.R$id;
import com.tmall.campus.community.R$layout;
import com.tmall.campus.community.R$string;
import com.tmall.campus.community.post.AIPostGenerator;
import com.tmall.campus.community.post.PublishType;
import com.tmall.campus.community.post.adapter.SelectPicAdapter;
import com.tmall.campus.community.post.bean.AIChunkInfo;
import com.tmall.campus.community.post.bean.AIPostLocalRequest;
import com.tmall.campus.community.post.bean.AIPostRequest;
import com.tmall.campus.community.post.bean.PostTemplate;
import com.tmall.campus.community.post.bean.PublishResult;
import com.tmall.campus.community.post.bean.SelectedTopic;
import com.tmall.campus.community.post.config.ConfigInfo;
import com.tmall.campus.community.post.config.PublishConfig;
import com.tmall.campus.community.post.p1489ui.AIPostView;
import com.tmall.campus.community.post.widget.AIPostButton;
import com.tmall.campus.community.publish.AsyncPublishHelper;
import com.tmall.campus.community.publish.SyncPublishHelper;
import com.tmall.campus.community.topic.SearchTopicBottomDialog;
import com.tmall.campus.imageloader.ImageViewExtensionsKt;
import com.tmall.campus.logger.Logger;
import com.tmall.campus.p1499ui.PAGViewExtensionsKt;
import com.tmall.campus.p1499ui.R$color;
import com.tmall.campus.p1499ui.ViewExtensionsKt;
import com.tmall.campus.p1499ui.base.BaseActivity;
import com.tmall.campus.p1499ui.enums.BlockEnum;
import com.tmall.campus.p1499ui.util.Resource;
import com.tmall.campus.p1499ui.widget.dialog.NormalConfirmDialog;
import com.tmall.campus.p1499ui.widget.flowlayout.FlowLayout;
import com.tmall.campus.photoselector.MediaFile;
import com.tmall.campus.photoselector.PhotoSelector;
import com.tmall.campus.route.LocalUrlConfig;
import com.tmall.campus.route.RouterExtensionsKt;
import com.tmall.campus.route.WVCallbackManager;
import com.tmall.campus.utils.ContinuationExtensionsKt;
import com.tmall.campus.utils.SoftKeyBoardHelper;
import com.tmall.campus.utils.ToastUtils;
import com.tmall.campus.utils.ViewPositionUtils;
import com.tmall.campus.utils.ViewVisibilityUtil;
import com.tmall.campus.utils.extensions.CoroutineExtensionsKt;
import com.tmall.campus.utils.extensions.StringExtensionsKt;
import com.tmall.campus.utils.extensions.TextViewExtensionsKt;
import com.tmall.campus.utils.p1502kv.KVPreferences;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.random.Random;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;
import org.libpag.PAGView;

/* JADX INFO: compiled from: AIPostView.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u0098\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b$\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000 ¸\u00012\u00020\u00012\u00020\u0002:\u0004¸\u0001¹\u0001B\u000f\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005B\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\bB!\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0002\u0010\u000bJ\b\u0010s\u001a\u00020HH\u0002J\b\u0010t\u001a\u00020HH\u0002J\b\u0010u\u001a\u00020HH\u0002J\n\u0010v\u001a\u0004\u0018\u00010wH\u0002J\u0018\u0010x\u001a\u00020H2\u0006\u0010y\u001a\u00020i2\u0006\u0010z\u001a\u00020\nH\u0002J\b\u0010{\u001a\u00020HH\u0002J\b\u0010|\u001a\u00020wH\u0002J\u0010\u0010}\u001a\u00020H2\u0006\u0010~\u001a\u00020wH\u0002J\b\u0010\u007f\u001a\u00020HH\u0002J\t\u0010\u0080\u0001\u001a\u00020HH\u0002J\t\u0010\u0081\u0001\u001a\u00020HH\u0002J\t\u0010\u0082\u0001\u001a\u00020HH\u0002J\t\u0010\u0083\u0001\u001a\u00020HH\u0002J\u001a\u0010\u0084\u0001\u001a\u00020H2\u0006\u0010\u0003\u001a\u00020\u00042\u0007\u0010\u0085\u0001\u001a\u00020XH\u0002J\t\u0010\u0086\u0001\u001a\u00020HH\u0002J\u0011\u0010\u0087\u0001\u001a\u00020H2\u0006\u0010\u0003\u001a\u00020\u0004H\u0002J\t\u0010\u0088\u0001\u001a\u00020HH\u0002J\t\u0010\u0089\u0001\u001a\u00020HH\u0002J\t\u0010\u008a\u0001\u001a\u00020HH\u0002J\u0011\u0010\u008b\u0001\u001a\u00020H2\u0006\u0010\u0003\u001a\u00020\u0004H\u0002J\u0010\u0010\u008c\u0001\u001a\u00020\rH\u0086@¢\u0006\u0003\u0010\u008d\u0001J\t\u0010\u008e\u0001\u001a\u00020\rH\u0002J\u0012\u0010\u008f\u0001\u001a\u00020H2\u0007\u0010\u0090\u0001\u001a\u00020\nH\u0016J\u0012\u0010\u0091\u0001\u001a\u00020H2\u0007\u0010\u0090\u0001\u001a\u00020\nH\u0016J\u0011\u0010\u0092\u0001\u001a\u00020H2\u0006\u0010z\u001a\u00020\nH\u0002J\u0007\u0010\u0093\u0001\u001a\u00020HJ\u001b\u0010\u0094\u0001\u001a\u00020H2\u0007\u0010\u0095\u0001\u001a\u00020\n2\u0007\u0010\u0096\u0001\u001a\u00020\nH\u0002J\u001b\u0010\u0097\u0001\u001a\u00020H2\u0007\u0010\u0095\u0001\u001a\u00020\n2\u0007\u0010\u0096\u0001\u001a\u00020\nH\u0002J\b\u0010F\u001a\u00020HH\u0002J\t\u0010\u0098\u0001\u001a\u00020HH\u0002J\t\u0010\u0099\u0001\u001a\u00020HH\u0002J\u0015\u0010\u009a\u0001\u001a\u00020H2\n\u0010\u009b\u0001\u001a\u0005\u0018\u00010\u009c\u0001H\u0002J\t\u0010\u009d\u0001\u001a\u00020HH\u0002J\t\u0010\u009e\u0001\u001a\u00020HH\u0002J\t\u0010\u009f\u0001\u001a\u00020HH\u0002J\u0019\u0010 \u0001\u001a\u00020H2\n\u0010¡\u0001\u001a\u0005\u0018\u00010¢\u0001¢\u0006\u0003\u0010£\u0001J\u000f\u0010¤\u0001\u001a\u00020H2\u0006\u0010R\u001a\u00020SJ\t\u0010¥\u0001\u001a\u00020HH\u0002J\u0015\u0010¦\u0001\u001a\u00020H2\n\u0010§\u0001\u001a\u0005\u0018\u00010¨\u0001H\u0002JQ\u0010©\u0001\u001a\u00020H2\u000b\b\u0002\u0010ª\u0001\u001a\u0004\u0018\u00010w2\u0007\u0010«\u0001\u001a\u00020w2\u000b\b\u0002\u0010¬\u0001\u001a\u0004\u0018\u00010w2\t\b\u0002\u0010\u00ad\u0001\u001a\u00020\n2\u0018\b\u0002\u0010®\u0001\u001a\u0011\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020H\u0018\u00010¯\u0001H\u0002J\t\u0010°\u0001\u001a\u00020HH\u0002J\u001a\u0010±\u0001\u001a\u00020H2\u0007\u0010²\u0001\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u0004H\u0002J\t\u0010³\u0001\u001a\u00020HH\u0002J#\u0010´\u0001\u001a\u00020H2\u0007\u0010µ\u0001\u001a\u00020\u001e2\u0006\u0010~\u001a\u00020w2\u0007\u0010¶\u0001\u001a\u00020\rH\u0002J\t\u0010·\u0001\u001a\u00020HH\u0002R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u000e\u001a\u00020\u000fX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0014\u001a\u00020\u0015X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u000e\u0010\u001a\u001a\u00020\u0001X\u0082.¢\u0006\u0002\n\u0000R\u0012\u0010\u001b\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u001cR\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u001eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020!X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020!X\u0082.¢\u0006\u0002\n\u0000R\u0014\u0010#\u001a\b\u0012\u0004\u0012\u00020%0$X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020'X\u0082.¢\u0006\u0002\n\u0000R\u001a\u0010(\u001a\u00020'X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R\u000e\u0010-\u001a\u00020.X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010/\u001a\u0004\u0018\u000100X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00101\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00102\u001a\u000203X\u0082.¢\u0006\u0002\n\u0000R\u000e\u00104\u001a\u000203X\u0082.¢\u0006\u0002\n\u0000R\u000e\u00105\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00106\u001a\u000207X\u0082.¢\u0006\u0002\n\u0000R\u000e\u00108\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00109\u001a\u0004\u0018\u00010:X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010;\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u001cR\u000e\u0010<\u001a\u00020=X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010>\u001a\u00020=X\u0082.¢\u0006\u0002\n\u0000R\u001a\u0010?\u001a\u00020=X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b@\u0010A\"\u0004\bB\u0010CR\u000e\u0010D\u001a\u00020=X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010E\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\"\u0010F\u001a\n\u0012\u0004\u0012\u00020H\u0018\u00010GX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bI\u0010J\"\u0004\bK\u0010LR\u000e\u0010M\u001a\u00020NX\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010O\u001a\u0004\u0018\u00010PX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010Q\u001a\u0004\u0018\u00010PX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010R\u001a\u0004\u0018\u00010SX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010T\u001a\u0004\u0018\u000100X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010U\u001a\u00020VX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010W\u001a\u00020XX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\bY\u0010Z\"\u0004\b[\u0010\\R\u001a\u0010]\u001a\u00020XX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b^\u0010Z\"\u0004\b_\u0010\\R\u000e\u0010`\u001a\u00020aX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010b\u001a\u00020cX\u0082.¢\u0006\u0002\n\u0000R\u0014\u0010d\u001a\b\u0012\u0004\u0012\u00020%0$X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010e\u001a\b\u0012\u0004\u0012\u00020f0$X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010g\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010h\u001a\u0004\u0018\u00010iX\u0082\u000e¢\u0006\u0002\n\u0000R&\u0010j\u001a\u001a\u0012\b\u0012\u00060lR\u00020\u00000kj\f\u0012\b\u0012\u00060lR\u00020\u0000`mX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010n\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010o\u001a\u00020pX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010q\u001a\u00020pX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010r\u001a\u00020pX\u0082.¢\u0006\u0002\n\u0000¨\u0006º\u0001"}, m86443d2 = {"Lcom/tmall/campus/community/post/ui/AIPostView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Lcom/tmall/campus/utils/SoftKeyBoardHelper$OnSoftKeyBoardChangeListener;", AtomString.ATOM_EXT_context, "Landroid/content/Context;", "(Landroid/content/Context;)V", "attributeSet", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyle", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "backToMainPage", "", "btnPost", "Lcom/tmall/campus/community/post/widget/AIPostButton;", "getBtnPost", "()Lcom/tmall/campus/community/post/widget/AIPostButton;", "setBtnPost", "(Lcom/tmall/campus/community/post/widget/AIPostButton;)V", "cbSameSchool", "Landroid/widget/CheckBox;", "getCbSameSchool", "()Landroid/widget/CheckBox;", "setCbSameSchool", "(Landroid/widget/CheckBox;)V", "clButton", "curSelectedPosition", "Ljava/lang/Integer;", "curSelectedView", "Landroid/view/View;", "enablePostButton", "etGenerated", "Landroid/widget/EditText;", "etKeyword", "firstSelectedTopicList", "", "Lcom/tmall/campus/community/post/bean/SelectedTopic;", "flClose", "Landroid/widget/FrameLayout;", "flTopic", "getFlTopic", "()Landroid/widget/FrameLayout;", "setFlTopic", "(Landroid/widget/FrameLayout;)V", "flowLayout", "Lcom/tmall/campus/ui/widget/flowlayout/FlowLayout;", "generateJob", "Lkotlinx/coroutines/Job;", "generateSuccess", "groupStepOne", "Landroidx/constraintlayout/widget/Group;", "groupStepTwo", "hasFailed", "inflater", "Landroid/view/LayoutInflater;", "isStepOne", "keyboardHelper", "Lcom/tmall/campus/utils/SoftKeyBoardHelper;", "lastSelectedPosition", "llRetry", "Landroid/widget/LinearLayout;", "llSameSchool", "llStyle", "getLlStyle", "()Landroid/widget/LinearLayout;", "setLlStyle", "(Landroid/widget/LinearLayout;)V", "llWithDraw", "minPicSize", "onCloseClick", "Lkotlin/Function0;", "", "getOnCloseClick", "()Lkotlin/jvm/functions/Function0;", "setOnCloseClick", "(Lkotlin/jvm/functions/Function0;)V", "pagAIGenerating", "Lorg/libpag/PAGView;", "picAdapterFirst", "Lcom/tmall/campus/community/post/adapter/SelectPicAdapter;", "picAdapterSecond", "publishConfig", "Lcom/tmall/campus/community/post/config/PublishConfig;", "publishJob", "retryTimes", "Ljava/util/concurrent/atomic/AtomicInteger;", "rvMediaFilesFirst", "Landroidx/recyclerview/widget/RecyclerView;", "getRvMediaFilesFirst", "()Landroidx/recyclerview/widget/RecyclerView;", "setRvMediaFilesFirst", "(Landroidx/recyclerview/widget/RecyclerView;)V", "rvMediaFilesSecond", "getRvMediaFilesSecond", "setRvMediaFilesSecond", "scStyle", "Landroid/widget/HorizontalScrollView;", "scrollView", "Landroid/widget/ScrollView;", "secondSelectedTopicList", "selectedMediaFiles", "Lcom/tmall/campus/photoselector/MediaFile;", "selectedPicSize", "selectedStyle", "Lcom/tmall/campus/community/post/bean/PostTemplate$AICategory;", "styleViewHolder", "Ljava/util/ArrayList;", "Lcom/tmall/campus/community/post/ui/AIPostView$StyleViewHolder;", "Lkotlin/collections/ArrayList;", "syncMode", "tvKeywords", "Landroid/widget/TextView;", "tvTextCount", "tvWarning", "appendAITopics", "backToStepOne", "buildViewByConfig", "combinePrompt", "", "createStyleItem", "item", "position", "exitAIMode", "extractKeywords", "fillEditText", "keyword", "generateContent", "initAIWarmTip", "initKeyWordText", "initKeywordsView", "initPicItemOffset", "initPicRecyclerView", "recyclerView", "initSecondTopicMap", "initStepOneView", "initStepTwoListener", "initStepTwoView", "initStyleViews", "initView", "isBackPressedConfirmed", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isKeywordsEmpty", "keyBoardHide", "height", "keyBoardShow", "notifyItemChanged", "onBackPressed", "onCharAdded", "start", MUSMonitor.MODULE_MEASURE_KEY_COUNT, "onCharDeleted", "onParticipateTopicClick", "onPublishClick", "onTopicSelected", "topic", "Lcom/tmall/campus/community/post/config/ConfigInfo$TopicInfo;", "publishAIPost", "registerListeners", "registerTextWatcher", "setAICategoryId", "aiCategoryId", "", "(Ljava/lang/Long;)V", "setPublishConfig", "showAIGenerateFailed", "showAIGeneratedContent", "aiChunkInfo", "Lcom/tmall/campus/community/post/bean/AIChunkInfo;", "showWarmTips", "title", "content", "negativeText", "gravity", "action", "Lkotlin/Function1;", "startWork", "toSelectMediaFiles", "max", "updateButtonStatus", "updateKeywordStatus", "itemView", "isPressed", "updatePicRecyclerView", "Companion", "StyleViewHolder", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
@SourceDebugExtension({"SMAP\nAIPostView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AIPostView.kt\ncom/tmall/campus/community/post/ui/AIPostView\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n*L\n1#1,1133:1\n1#2:1134\n350#3,7:1135\n1855#3,2:1142\n1855#3,2:1144\n1549#3:1146\n1620#3,3:1147\n1864#3,3:1150\n1864#3,3:1153\n1864#3,3:1156\n1549#3:1159\n1620#3,3:1160\n1864#3,3:1163\n1864#3,3:1166\n1864#3,3:1169\n1864#3,3:1172\n1855#3,2:1175\n1855#3,2:1177\n1559#3:1179\n1590#3,4:1180\n1855#3,2:1184\n1864#3,3:1186\n314#4,11:1189\n*S KotlinDebug\n*F\n+ 1 AIPostView.kt\ncom/tmall/campus/community/post/ui/AIPostView\n*L\n181#1:1135,7\n354#1:1142,2\n383#1:1144,2\n407#1:1146\n407#1:1147,3\n409#1:1150,3\n417#1:1153,3\n426#1:1156,3\n434#1:1159\n434#1:1160,3\n436#1:1163,3\n444#1:1166,3\n453#1:1169,3\n522#1:1172,3\n611#1:1175,2\n801#1:1177,2\n835#1:1179\n835#1:1180,4\n870#1:1184,2\n1068#1:1186,3\n1118#1:1189,11\n*E\n"})
public final class AIPostView extends ConstraintLayout implements SoftKeyBoardHelper.OnSoftKeyBoardChangeListener {
    public boolean backToMainPage;
    public AIPostButton btnPost;
    public CheckBox cbSameSchool;
    public ConstraintLayout clButton;

    @Nullable
    public Integer curSelectedPosition;

    @Nullable
    public View curSelectedView;
    public boolean enablePostButton;
    public EditText etGenerated;
    public EditText etKeyword;

    @NotNull
    public final List<SelectedTopic> firstSelectedTopicList;
    public FrameLayout flClose;
    public FrameLayout flTopic;
    public FlowLayout flowLayout;

    @Nullable
    public Job generateJob;
    public boolean generateSuccess;
    public Group groupStepOne;
    public Group groupStepTwo;
    public boolean hasFailed;
    public LayoutInflater inflater;
    public boolean isStepOne;

    @Nullable
    public SoftKeyBoardHelper keyboardHelper;

    @Nullable
    public Integer lastSelectedPosition;
    public LinearLayout llRetry;
    public LinearLayout llSameSchool;
    public LinearLayout llStyle;
    public LinearLayout llWithDraw;
    public int minPicSize;

    @Nullable
    public Function0<Unit> onCloseClick;
    public PAGView pagAIGenerating;

    @Nullable
    public SelectPicAdapter picAdapterFirst;

    @Nullable
    public SelectPicAdapter picAdapterSecond;

    @Nullable
    public PublishConfig publishConfig;

    @Nullable
    public Job publishJob;

    @NotNull
    public final AtomicInteger retryTimes;
    public RecyclerView rvMediaFilesFirst;
    public RecyclerView rvMediaFilesSecond;
    public HorizontalScrollView scStyle;
    public ScrollView scrollView;

    @NotNull
    public List<SelectedTopic> secondSelectedTopicList;

    @NotNull
    public final List<MediaFile> selectedMediaFiles;
    public int selectedPicSize;

    @Nullable
    public PostTemplate.AICategory selectedStyle;

    @NotNull
    public final ArrayList<StyleViewHolder> styleViewHolder;
    public boolean syncMode;
    public TextView tvKeywords;
    public TextView tvTextCount;
    public TextView tvWarning;

    @Nullable
    public final Function0<Unit> getOnCloseClick() {
        return this.onCloseClick;
    }

    public final void setOnCloseClick(@Nullable Function0<Unit> function0) {
        this.onCloseClick = function0;
    }

    @NotNull
    public final FrameLayout getFlTopic() {
        FrameLayout frameLayout = this.flTopic;
        if (frameLayout != null) {
            return frameLayout;
        }
        Intrinsics.throwUninitializedPropertyAccessException("flTopic");
        return null;
    }

    public final void setFlTopic(@NotNull FrameLayout frameLayout) {
        Intrinsics.checkNotNullParameter(frameLayout, "<set-?>");
        this.flTopic = frameLayout;
    }

    @NotNull
    public final AIPostButton getBtnPost() {
        AIPostButton aIPostButton = this.btnPost;
        if (aIPostButton != null) {
            return aIPostButton;
        }
        Intrinsics.throwUninitializedPropertyAccessException("btnPost");
        return null;
    }

    public final void setBtnPost(@NotNull AIPostButton aIPostButton) {
        Intrinsics.checkNotNullParameter(aIPostButton, "<set-?>");
        this.btnPost = aIPostButton;
    }

    @NotNull
    public final CheckBox getCbSameSchool() {
        CheckBox checkBox = this.cbSameSchool;
        if (checkBox != null) {
            return checkBox;
        }
        Intrinsics.throwUninitializedPropertyAccessException("cbSameSchool");
        return null;
    }

    public final void setCbSameSchool(@NotNull CheckBox checkBox) {
        Intrinsics.checkNotNullParameter(checkBox, "<set-?>");
        this.cbSameSchool = checkBox;
    }

    @NotNull
    public final LinearLayout getLlStyle() {
        LinearLayout linearLayout = this.llStyle;
        if (linearLayout != null) {
            return linearLayout;
        }
        Intrinsics.throwUninitializedPropertyAccessException("llStyle");
        return null;
    }

    public final void setLlStyle(@NotNull LinearLayout linearLayout) {
        Intrinsics.checkNotNullParameter(linearLayout, "<set-?>");
        this.llStyle = linearLayout;
    }

    @NotNull
    public final RecyclerView getRvMediaFilesFirst() {
        RecyclerView recyclerView = this.rvMediaFilesFirst;
        if (recyclerView != null) {
            return recyclerView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("rvMediaFilesFirst");
        return null;
    }

    public final void setRvMediaFilesFirst(@NotNull RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "<set-?>");
        this.rvMediaFilesFirst = recyclerView;
    }

    @NotNull
    public final RecyclerView getRvMediaFilesSecond() {
        RecyclerView recyclerView = this.rvMediaFilesSecond;
        if (recyclerView != null) {
            return recyclerView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("rvMediaFilesSecond");
        return null;
    }

    public final void setRvMediaFilesSecond(@NotNull RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "<set-?>");
        this.rvMediaFilesSecond = recyclerView;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AIPostView(@NotNull Context context) {
        this(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AIPostView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AIPostView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.selectedMediaFiles = new ArrayList();
        this.isStepOne = true;
        this.retryTimes = new AtomicInteger(0);
        this.firstSelectedTopicList = new ArrayList();
        this.secondSelectedTopicList = new ArrayList();
        this.styleViewHolder = new ArrayList<>();
        initView(context);
    }

    public final void setPublishConfig(@NotNull PublishConfig publishConfig) {
        Intrinsics.checkNotNullParameter(publishConfig, "publishConfig");
        this.publishConfig = publishConfig;
        this.backToMainPage = publishConfig.getBackToMainPage();
        buildViewByConfig();
    }

    public final void setAICategoryId(@Nullable Long aiCategoryId) {
        List<PostTemplate.AICategory> aIStyle;
        Object next;
        if (aiCategoryId == null || (aIStyle = PostUtils.INSTANCE.getAIStyle()) == null) {
            return;
        }
        Iterator<T> it = aIStyle.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (Intrinsics.areEqual(((PostTemplate.AICategory) next).getId(), aiCategoryId)) {
                    break;
                }
            }
        }
        PostTemplate.AICategory aICategory = (PostTemplate.AICategory) next;
        if (aICategory == null) {
            return;
        }
        Iterator<PostTemplate.AICategory> it2 = aIStyle.iterator();
        int i = 0;
        while (true) {
            if (!it2.hasNext()) {
                i = -1;
                break;
            } else if (Intrinsics.areEqual(it2.next().getId(), aiCategoryId)) {
                break;
            } else {
                i++;
            }
        }
        if (i == -1) {
            return;
        }
        this.curSelectedPosition = Integer.valueOf(i);
        this.lastSelectedPosition = Integer.valueOf(i);
        this.selectedStyle = aICategory;
        updateButtonStatus();
        notifyItemChanged(i);
    }

    private final void initView(Context context) {
        View viewInflate = LayoutInflater.from(context).inflate(R$layout.view_ai_post, (ViewGroup) this, true);
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        Intrinsics.checkNotNullExpressionValue(layoutInflaterFrom, "from(...)");
        this.inflater = layoutInflaterFrom;
        View viewFindViewById = viewInflate.findViewById(R$id.fl_close);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.flClose = (FrameLayout) viewFindViewById;
        View viewFindViewById2 = viewInflate.findViewById(R$id.flow_layout);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.flowLayout = (FlowLayout) viewFindViewById2;
        View viewFindViewById3 = viewInflate.findViewById(R$id.et_keyword);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.etKeyword = (EditText) viewFindViewById3;
        View viewFindViewById4 = viewInflate.findViewById(R$id.tv_text_count);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.tvTextCount = (TextView) viewFindViewById4;
        View viewFindViewById5 = viewInflate.findViewById(R$id.rv_pics_first);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        setRvMediaFilesFirst((RecyclerView) viewFindViewById5);
        View viewFindViewById6 = viewInflate.findViewById(R$id.rv_pics_second);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
        setRvMediaFilesSecond((RecyclerView) viewFindViewById6);
        View viewFindViewById7 = viewInflate.findViewById(R$id.ll_style);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "findViewById(...)");
        setLlStyle((LinearLayout) viewFindViewById7);
        View viewFindViewById8 = viewInflate.findViewById(R$id.sc_style);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById8, "findViewById(...)");
        this.scStyle = (HorizontalScrollView) viewFindViewById8;
        View viewFindViewById9 = viewInflate.findViewById(R$id.group_step1);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById9, "findViewById(...)");
        this.groupStepOne = (Group) viewFindViewById9;
        View viewFindViewById10 = viewInflate.findViewById(R$id.group_step2);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById10, "findViewById(...)");
        this.groupStepTwo = (Group) viewFindViewById10;
        View viewFindViewById11 = viewInflate.findViewById(R$id.tv_warning);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById11, "findViewById(...)");
        this.tvWarning = (TextView) viewFindViewById11;
        View viewFindViewById12 = viewInflate.findViewById(R$id.tv_keywords);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById12, "findViewById(...)");
        this.tvKeywords = (TextView) viewFindViewById12;
        View viewFindViewById13 = viewInflate.findViewById(R$id.et_generated);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById13, "findViewById(...)");
        this.etGenerated = (EditText) viewFindViewById13;
        View viewFindViewById14 = viewInflate.findViewById(R$id.pag_generating);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById14, "findViewById(...)");
        this.pagAIGenerating = (PAGView) viewFindViewById14;
        View viewFindViewById15 = viewInflate.findViewById(R$id.ll_retry);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById15, "findViewById(...)");
        this.llRetry = (LinearLayout) viewFindViewById15;
        View viewFindViewById16 = viewInflate.findViewById(R$id.ll_withdraw);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById16, "findViewById(...)");
        this.llWithDraw = (LinearLayout) viewFindViewById16;
        View viewFindViewById17 = viewInflate.findViewById(R$id.btn_post);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById17, "findViewById(...)");
        setBtnPost((AIPostButton) viewFindViewById17);
        View viewFindViewById18 = viewInflate.findViewById(R$id.cl_button);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById18, "findViewById(...)");
        this.clButton = (ConstraintLayout) viewFindViewById18;
        View viewFindViewById19 = viewInflate.findViewById(R$id.scrollView);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById19, "findViewById(...)");
        this.scrollView = (ScrollView) viewFindViewById19;
        View viewFindViewById20 = viewInflate.findViewById(R$id.cb_same_school_visible);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById20, "findViewById(...)");
        setCbSameSchool((CheckBox) viewFindViewById20);
        View viewFindViewById21 = viewInflate.findViewById(R$id.ll_same_school);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById21, "findViewById(...)");
        this.llSameSchool = (LinearLayout) viewFindViewById21;
        View viewFindViewById22 = viewInflate.findViewById(R$id.fl_topic);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById22, "findViewById(...)");
        setFlTopic((FrameLayout) viewFindViewById22);
        Activity activity = context instanceof Activity ? (Activity) context : null;
        if (activity != null) {
            this.keyboardHelper = new SoftKeyBoardHelper(activity);
        }
        SoftKeyBoardHelper softKeyBoardHelper = this.keyboardHelper;
        if (softKeyBoardHelper != null) {
            softKeyBoardHelper.setListener(this);
        }
        initKeywordsView();
        initPicItemOffset();
        registerListeners();
        initStepOneView(context);
    }

    private final void buildViewByConfig() {
        PublishConfig publishConfig = this.publishConfig;
        if (publishConfig != null) {
            this.minPicSize = publishConfig.getMinPicSize();
            LinearLayout linearLayout = null;
            if (publishConfig.getOnlySameSchool()) {
                LinearLayout linearLayout2 = this.llSameSchool;
                if (linearLayout2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("llSameSchool");
                } else {
                    linearLayout = linearLayout2;
                }
                ViewExtensionsKt.visible(linearLayout);
            } else {
                LinearLayout linearLayout3 = this.llSameSchool;
                if (linearLayout3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("llSameSchool");
                } else {
                    linearLayout = linearLayout3;
                }
                ViewExtensionsKt.gone(linearLayout);
            }
            this.syncMode = publishConfig.getSync();
        }
    }

    private final void registerListeners() {
        FrameLayout frameLayout = this.flClose;
        LinearLayout linearLayout = null;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("flClose");
            frameLayout = null;
        }
        ViewExtensionsKt.setOnThrottleClickListener(frameLayout, new Function0<Unit>() { // from class: com.tmall.campus.community.post.ui.AIPostView.registerListeners.1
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
                AIPostView.this.onCloseClick();
            }
        });
        ViewExtensionsKt.setOnThrottleClickListener(getFlTopic(), new Function0<Unit>() { // from class: com.tmall.campus.community.post.ui.AIPostView.registerListeners.2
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
                Logger.viewClick$default(Logger.INSTANCE, "Page_post", BlockEnum.POST_TOPIC_BUTTON_AI.getBlock(), null, 4, null);
                AIPostView.this.onParticipateTopicClick();
            }
        });
        getCbSameSchool().setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.tmall.campus.community.post.ui.AIPostView$$ExternalSyntheticLambda0
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                AIPostView.registerListeners$lambda$5(compoundButton, z);
            }
        });
        LinearLayout linearLayout2 = this.llSameSchool;
        if (linearLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("llSameSchool");
        } else {
            linearLayout = linearLayout2;
        }
        ViewExtensionsKt.setOnThrottleClickListener(linearLayout, new Function0<Unit>() { // from class: com.tmall.campus.community.post.ui.AIPostView.registerListeners.4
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
                AIPostView.this.getCbSameSchool().setChecked(!AIPostView.this.getCbSameSchool().isChecked());
            }
        });
        ViewExtensionsKt.setOnThrottleClickListener(getBtnPost(), new Function0<Unit>() { // from class: com.tmall.campus.community.post.ui.AIPostView.registerListeners.5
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
                AIPostView.this.onPublishClick();
            }
        });
    }

    public static final void registerListeners$lambda$5(CompoundButton compoundButton, boolean z) {
        if (z) {
            Logger.viewClick$default(Logger.INSTANCE, "Page_post", BlockEnum.POST_SAME_CAMPUS_BUTTON.getBlock(), null, 4, null);
        }
    }

    public final void initPicItemOffset() {
        RecyclerView.ItemDecoration itemDecoration = new RecyclerView.ItemDecoration() { // from class: com.tmall.campus.community.post.ui.AIPostView$initPicItemOffset$itemDecoration$1
            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public void getItemOffsets(@NotNull Rect outRect, @NotNull View view, @NotNull RecyclerView parent, @NotNull RecyclerView.State state) {
                Intrinsics.checkNotNullParameter(outRect, "outRect");
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(parent, "parent");
                Intrinsics.checkNotNullParameter(state, "state");
                if (parent.getChildAdapterPosition(view) % 3 == 0) {
                    outRect.left = 0;
                } else {
                    outRect.left = DimensionExtensionsKt.getMargin4();
                }
                outRect.bottom = DimensionExtensionsKt.getMargin4();
            }
        };
        getRvMediaFilesSecond().addItemDecoration(itemDecoration);
        getRvMediaFilesFirst().addItemDecoration(itemDecoration);
    }

    public final void initStepOneView(Context context) {
        Group group = this.groupStepOne;
        Group group2 = null;
        if (group == null) {
            Intrinsics.throwUninitializedPropertyAccessException("groupStepOne");
            group = null;
        }
        ViewExtensionsKt.visible(group);
        Group group3 = this.groupStepTwo;
        if (group3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("groupStepTwo");
        } else {
            group2 = group3;
        }
        ViewExtensionsKt.gone(group2);
        initPicRecyclerView(context, getRvMediaFilesFirst());
        initStyleViews();
        registerTextWatcher();
    }

    public final void initPicRecyclerView(final Context context, RecyclerView recyclerView) {
        SelectPicAdapter selectPicAdapter = new SelectPicAdapter(context, false, PublishType.AI_POST);
        selectPicAdapter.setOnAddItemClicked(new Function0<Unit>() { // from class: com.tmall.campus.community.post.ui.AIPostView$initPicRecyclerView$1$1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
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
                AIPostView aIPostView = this.this$0;
                aIPostView.toSelectMediaFiles(9 - aIPostView.selectedPicSize, context);
            }
        });
        selectPicAdapter.setOnItemSizeChanged(new Function2<Integer, List<? extends MediaFile>, Unit>() { // from class: com.tmall.campus.community.post.ui.AIPostView$initPicRecyclerView$1$1$2
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: invoke */
            public /* bridge */ /* synthetic */ Unit mo86887invoke(Integer num, List<? extends MediaFile> list) {
                invoke(num.intValue(), (List<MediaFile>) list);
                return Unit.INSTANCE;
            }

            public final void invoke(int i, @Nullable List<MediaFile> list) {
                if (i > 0) {
                    KVPreferences.INSTANCE.put("publish_video_guide", Boolean.TRUE);
                }
                this.this$0.selectedPicSize = i;
                this.this$0.selectedMediaFiles.clear();
                if (list != null) {
                    this.this$0.selectedMediaFiles.addAll(list);
                }
                this.this$0.updateButtonStatus();
            }
        });
        if (this.isStepOne) {
            this.picAdapterFirst = selectPicAdapter;
        } else {
            this.picAdapterSecond = selectPicAdapter;
        }
        recyclerView.setAdapter(selectPicAdapter);
        recyclerView.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: com.tmall.campus.community.post.ui.AIPostView$initPicRecyclerView$1$2
            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public void getItemOffsets(@NotNull Rect outRect, @NotNull View view, @NotNull RecyclerView parent, @NotNull RecyclerView.State state) {
                Intrinsics.checkNotNullParameter(outRect, "outRect");
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(parent, "parent");
                Intrinsics.checkNotNullParameter(state, "state");
                if (parent.getChildAdapterPosition(view) % 3 == 0) {
                    outRect.left = 0;
                } else {
                    outRect.left = DimensionExtensionsKt.getMargin4();
                }
                outRect.bottom = DimensionExtensionsKt.getMargin4();
            }
        });
        recyclerView.setLayoutManager(new GridLayoutManager(context, 3));
        SelectPicAdapter selectPicAdapter2 = this.isStepOne ? this.picAdapterFirst : this.picAdapterSecond;
        if (selectPicAdapter2 != null) {
            selectPicAdapter2.setData(CollectionsKt__CollectionsKt.emptyList());
        }
        updatePicRecyclerView();
    }

    @Nullable
    public final Object isBackPressedConfirmed(@NotNull Continuation<? super Boolean> continuation) {
        final CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        if (!this.isStepOne) {
            showWarmTips$default(this, null, Resource.getString(R$string.ai_withdraw_tip), null, 0, new Function1<Boolean, Unit>() { // from class: com.tmall.campus.community.post.ui.AIPostView$isBackPressedConfirmed$2$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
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
                        this.this$0.exitAIMode();
                        Function0<Unit> onCloseClick = this.this$0.getOnCloseClick();
                        if (onCloseClick != null) {
                            onCloseClick.invoke();
                        }
                        ContinuationExtensionsKt.safeResume$default(cancellableContinuationImpl, Boolean.TRUE, null, 2, null);
                        return;
                    }
                    ContinuationExtensionsKt.safeResume$default(cancellableContinuationImpl, Boolean.FALSE, null, 2, null);
                }
            }, 13, null);
        } else {
            ContinuationExtensionsKt.safeResume$default(cancellableContinuationImpl, Boxing.boxBoolean(true), null, 2, null);
        }
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onParticipateTopicClick() {
        EditText editText = this.etKeyword;
        if (editText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("etKeyword");
            editText = null;
        }
        if (editText.getText().length() >= 55) {
            ToastUtils.showToast$default(Resource.getString(R$string.max_topic_size), 0, 2, null);
            return;
        }
        if (this.isStepOne) {
            int size = this.firstSelectedTopicList.size();
            PostUtils postUtils = PostUtils.INSTANCE;
            if (size >= postUtils.getMaxTopicSize()) {
                ToastUtils.showToast$default(Resource.getString(R$string.max_topic_tip, String.valueOf(postUtils.getMaxTopicSize())), 0, 2, null);
                return;
            }
        }
        if (this.generateSuccess) {
            int size2 = this.secondSelectedTopicList.size();
            PostUtils postUtils2 = PostUtils.INSTANCE;
            if (size2 >= postUtils2.getMaxTopicSize()) {
                ToastUtils.showToast$default(Resource.getString(R$string.max_topic_tip, String.valueOf(postUtils2.getMaxTopicSize())), 0, 2, null);
                return;
            }
        }
        if (this.isStepOne || this.generateSuccess) {
            Context context = getContext();
            FragmentActivity fragmentActivity = context instanceof FragmentActivity ? (FragmentActivity) context : null;
            if (fragmentActivity == null) {
                return;
            }
            SearchTopicBottomDialog searchTopicBottomDialog = new SearchTopicBottomDialog();
            searchTopicBottomDialog.setOnItemSelected(new Function1<ConfigInfo.TopicInfo, Unit>() { // from class: com.tmall.campus.community.post.ui.AIPostView$onParticipateTopicClick$1$1
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(ConfigInfo.TopicInfo topicInfo) {
                    invoke2(topicInfo);
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(@Nullable ConfigInfo.TopicInfo topicInfo) {
                    this.this$0.onTopicSelected(topicInfo);
                    this.this$0.updateButtonStatus();
                }
            });
            FragmentManager supportFragmentManager = fragmentActivity.getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
            searchTopicBottomDialog.show(supportFragmentManager, (String) null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onCharDeleted(int start, int count) {
        try {
            if (this.isStepOne) {
                Iterator<SelectedTopic> it = this.firstSelectedTopicList.iterator();
                while (it.hasNext()) {
                    SelectedTopic next = it.next();
                    Triple<Integer, Integer, Integer> indexTriple = next.getIndexTriple();
                    int iIntValue = indexTriple.getFirst().intValue();
                    if (start <= indexTriple.getSecond().intValue() && iIntValue <= start) {
                        EditText editText = this.etKeyword;
                        if (editText == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("etKeyword");
                            editText = null;
                        }
                        Editable text = editText.getText();
                        if ((indexTriple.getSecond().intValue() - indexTriple.getFirst().intValue()) + 1 != indexTriple.getThird().intValue()) {
                            next.setIndexTriple(new Triple<>(indexTriple.getFirst(), Integer.valueOf(indexTriple.getSecond().intValue() - count), indexTriple.getThird()));
                        } else {
                            it.remove();
                            for (SelectedTopic selectedTopic : this.firstSelectedTopicList) {
                                Triple<Integer, Integer, Integer> indexTriple2 = selectedTopic.getIndexTriple();
                                if (start < indexTriple2.getFirst().intValue()) {
                                    selectedTopic.setIndexTriple(new Triple<>(Integer.valueOf(indexTriple2.getFirst().intValue() - count), Integer.valueOf(indexTriple2.getSecond().intValue() - count), indexTriple2.getThird()));
                                }
                            }
                            text.delete(indexTriple.getFirst().intValue(), Math.min(indexTriple.getSecond().intValue(), text.length()));
                            return;
                        }
                    } else if (start < indexTriple.getFirst().intValue()) {
                        next.setIndexTriple(new Triple<>(Integer.valueOf(indexTriple.getFirst().intValue() - count), Integer.valueOf(indexTriple.getSecond().intValue() - count), indexTriple.getThird()));
                    }
                }
                return;
            }
            Iterator<SelectedTopic> it2 = this.secondSelectedTopicList.iterator();
            while (it2.hasNext()) {
                SelectedTopic next2 = it2.next();
                Triple<Integer, Integer, Integer> indexTriple3 = next2.getIndexTriple();
                int iIntValue2 = indexTriple3.getFirst().intValue();
                if (start <= indexTriple3.getSecond().intValue() && iIntValue2 <= start) {
                    EditText editText2 = this.etGenerated;
                    if (editText2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("etGenerated");
                        editText2 = null;
                    }
                    Editable text2 = editText2.getText();
                    if ((indexTriple3.getSecond().intValue() - indexTriple3.getFirst().intValue()) + 1 != indexTriple3.getThird().intValue()) {
                        next2.setIndexTriple(new Triple<>(indexTriple3.getFirst(), Integer.valueOf(indexTriple3.getSecond().intValue() - count), indexTriple3.getThird()));
                    } else {
                        it2.remove();
                        for (SelectedTopic selectedTopic2 : this.secondSelectedTopicList) {
                            Triple<Integer, Integer, Integer> indexTriple4 = selectedTopic2.getIndexTriple();
                            if (start < indexTriple4.getFirst().intValue()) {
                                selectedTopic2.setIndexTriple(new Triple<>(Integer.valueOf(indexTriple4.getFirst().intValue() - count), Integer.valueOf(indexTriple4.getSecond().intValue() - count), indexTriple4.getThird()));
                            }
                        }
                        text2.delete(indexTriple3.getFirst().intValue(), Math.min(indexTriple3.getSecond().intValue(), text2.length()));
                        return;
                    }
                } else if (start < indexTriple3.getFirst().intValue()) {
                    next2.setIndexTriple(new Triple<>(Integer.valueOf(indexTriple3.getFirst().intValue() - count), Integer.valueOf(indexTriple3.getSecond().intValue() - count), indexTriple3.getThird()));
                }
            }
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onCharAdded(int start, int count) {
        try {
            EditText editText = null;
            int i = 0;
            if (this.isStepOne) {
                List<SelectedTopic> list = this.firstSelectedTopicList;
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(((SelectedTopic) it.next()).getIndexTriple());
                }
                boolean z = false;
                int i2 = 0;
                for (Object obj : arrayList) {
                    int i3 = i2 + 1;
                    if (i2 < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    Triple triple = (Triple) obj;
                    int iIntValue = ((Number) triple.getFirst()).intValue() + 1;
                    if (start <= ((Number) triple.getSecond()).intValue() && iIntValue <= start) {
                        z = true;
                    }
                    i2 = i3;
                }
                if (!z) {
                    for (Object obj2 : this.firstSelectedTopicList) {
                        int i4 = i + 1;
                        if (i < 0) {
                            CollectionsKt__CollectionsKt.throwIndexOverflow();
                        }
                        Triple<Integer, Integer, Integer> indexTriple = ((SelectedTopic) obj2).getIndexTriple();
                        if (start <= indexTriple.getFirst().intValue()) {
                            this.firstSelectedTopicList.get(i).setIndexTriple(new Triple<>(Integer.valueOf(indexTriple.getFirst().intValue() + count), Integer.valueOf(indexTriple.getSecond().intValue() + count), indexTriple.getThird()));
                        }
                        i = i4;
                    }
                    return;
                }
                EditText editText2 = this.etKeyword;
                if (editText2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("etKeyword");
                } else {
                    editText = editText2;
                }
                Editable text = editText.getText();
                for (Object obj3 : this.firstSelectedTopicList) {
                    int i5 = i + 1;
                    if (i < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    Triple<Integer, Integer, Integer> indexTriple2 = ((SelectedTopic) obj3).getIndexTriple();
                    if (start > indexTriple2.getFirst().intValue() && start <= indexTriple2.getSecond().intValue()) {
                        this.firstSelectedTopicList.get(i).setIndexTriple(new Triple<>(indexTriple2.getFirst(), Integer.valueOf(indexTriple2.getSecond().intValue() + count), indexTriple2.getThird()));
                        text.delete(start, start + count);
                    }
                    i = i5;
                }
                return;
            }
            List<SelectedTopic> list2 = this.secondSelectedTopicList;
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
            Iterator<T> it2 = list2.iterator();
            while (it2.hasNext()) {
                arrayList2.add(((SelectedTopic) it2.next()).getIndexTriple());
            }
            boolean z2 = false;
            int i6 = 0;
            for (Object obj4 : arrayList2) {
                int i7 = i6 + 1;
                if (i6 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                Triple triple2 = (Triple) obj4;
                int iIntValue2 = ((Number) triple2.getFirst()).intValue() + 1;
                if (start <= ((Number) triple2.getSecond()).intValue() && iIntValue2 <= start) {
                    z2 = true;
                }
                i6 = i7;
            }
            if (!z2) {
                for (Object obj5 : this.secondSelectedTopicList) {
                    int i8 = i + 1;
                    if (i < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    Triple<Integer, Integer, Integer> indexTriple3 = ((SelectedTopic) obj5).getIndexTriple();
                    if (start <= indexTriple3.getFirst().intValue()) {
                        this.secondSelectedTopicList.get(i).setIndexTriple(new Triple<>(Integer.valueOf(indexTriple3.getFirst().intValue() + count), Integer.valueOf(indexTriple3.getSecond().intValue() + count), indexTriple3.getThird()));
                    }
                    i = i8;
                }
                return;
            }
            EditText editText3 = this.etGenerated;
            if (editText3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("etGenerated");
            } else {
                editText = editText3;
            }
            Editable text2 = editText.getText();
            for (Object obj6 : this.secondSelectedTopicList) {
                int i9 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                Triple<Integer, Integer, Integer> indexTriple4 = ((SelectedTopic) obj6).getIndexTriple();
                if (start > indexTriple4.getFirst().intValue() && start <= indexTriple4.getSecond().intValue()) {
                    this.secondSelectedTopicList.get(i).setIndexTriple(new Triple<>(indexTriple4.getFirst(), Integer.valueOf(indexTriple4.getSecond().intValue() + count), indexTriple4.getThird()));
                    text2.delete(start, start + count);
                }
                i = i9;
            }
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onTopicSelected(ConfigInfo.TopicInfo topic) {
        String topicId;
        EditText editText;
        if (topic == null || (topicId = topic.getTopicId()) == null || StringsKt__StringsJVMKt.isBlank(topicId)) {
            return;
        }
        EditText editText2 = null;
        if (this.isStepOne) {
            editText = this.etKeyword;
            if (editText == null) {
                Intrinsics.throwUninitializedPropertyAccessException("etKeyword");
                editText = null;
            }
        } else {
            editText = this.etGenerated;
            if (editText == null) {
                Intrinsics.throwUninitializedPropertyAccessException("etGenerated");
                editText = null;
            }
        }
        Editable text = editText.getText();
        String string = text.toString();
        if (text.length() != 0 && PostUtils.INSTANCE.isHashTag(string.charAt(string.length() - 1))) {
            text.delete(text.length() - 1, text.length());
        }
        String str = '#' + topic.getTopicName() + ' ';
        SpannableString spannableString = new SpannableString(str);
        spannableString.setSpan(new ForegroundColorSpan(Resource.INSTANCE.getColor(R$color.ct_ai_warning)), 0, str.length(), 33);
        if (this.isStepOne) {
            EditText editText3 = this.etKeyword;
            if (editText3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("etKeyword");
                editText3 = null;
            }
            int length = editText3.getText().toString().length();
            EditText editText4 = this.etKeyword;
            if (editText4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("etKeyword");
                editText4 = null;
            }
            if (StringsKt__StringsJVMKt.isBlank(editText4.getText().toString())) {
                EditText editText5 = this.etKeyword;
                if (editText5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("etKeyword");
                } else {
                    editText2 = editText5;
                }
                editText2.append(spannableString);
            } else {
                EditText editText6 = this.etKeyword;
                if (editText6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("etKeyword");
                    editText6 = null;
                }
                editText6.append("，");
                length++;
                EditText editText7 = this.etKeyword;
                if (editText7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("etKeyword");
                } else {
                    editText2 = editText7;
                }
                editText2.append(spannableString);
            }
            this.firstSelectedTopicList.add(new SelectedTopic(topic, new Triple(Integer.valueOf(length), Integer.valueOf((length + str.length()) - 1), Integer.valueOf(str.length()))));
            return;
        }
        EditText editText8 = this.etGenerated;
        if (editText8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("etGenerated");
            editText8 = null;
        }
        int length2 = editText8.getText().toString().length();
        EditText editText9 = this.etGenerated;
        if (editText9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("etGenerated");
        } else {
            editText2 = editText9;
        }
        editText2.append(spannableString);
        this.secondSelectedTopicList.add(new SelectedTopic(topic, new Triple(Integer.valueOf(length2), Integer.valueOf((length2 + str.length()) - 1), Integer.valueOf(str.length()))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onPublishClick() {
        Group group = null;
        if (!this.enablePostButton) {
            if (isKeywordsEmpty()) {
                ToastUtils.showToast$default(Resource.getString(R$string.ai_error_keywords_tip), 0, 2, null);
                return;
            } else {
                if (this.selectedStyle == null) {
                    ToastUtils.showToast$default(Resource.getString(R$string.ai_error_style_tip), 0, 2, null);
                    return;
                }
                return;
            }
        }
        SelectPicAdapter selectPicAdapter = this.picAdapterSecond;
        if (selectPicAdapter != null && selectPicAdapter.isPicWHInvalid()) {
            ToastUtils.showToast$default(Resource.getString(R$string.pic_incorrect_size_tip), 0, 2, null);
            return;
        }
        int i = this.selectedPicSize;
        int i2 = this.minPicSize;
        if (i < i2) {
            ToastUtils.showToast$default(Resource.getString(R$string.min_pics_tip, String.valueOf(i2)), 0, 2, null);
            return;
        }
        if (this.isStepOne) {
            this.isStepOne = false;
            Group group2 = this.groupStepOne;
            if (group2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("groupStepOne");
                group2 = null;
            }
            ViewExtensionsKt.gone(group2);
            Group group3 = this.groupStepTwo;
            if (group3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("groupStepTwo");
            } else {
                group = group3;
            }
            ViewExtensionsKt.visible(group);
            updateButtonStatus();
            initStepTwoView();
            return;
        }
        Logger.viewClick$default(Logger.INSTANCE, "Page_post", BlockEnum.AI_POST_FIND_RIGHT_NOW.getBlock(), null, 4, null);
        publishAIPost();
    }

    public final void initStyleViews() {
        List<PostTemplate.AICategory> aIStyle = PostUtils.INSTANCE.getAIStyle();
        if (aIStyle != null) {
            int i = 0;
            for (Object obj : aIStyle) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                createStyleItem((PostTemplate.AICategory) obj, i);
                i = i2;
            }
        }
    }

    /* JADX INFO: compiled from: AIPostView.kt */
    @Metadata(m86442d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0016\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013J\u0016\u0010\u0014\u001a\u00020\u00152\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u0017H\u0002R\u0016\u0010\u0005\u001a\n \u0007*\u0004\u0018\u00010\u00060\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\b\u001a\n \u0007*\u0004\u0018\u00010\t0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\n\u001a\n \u0007*\u0004\u0018\u00010\t0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u000b\u001a\n \u0007*\u0004\u0018\u00010\f0\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\r\u001a\n \u0007*\u0004\u0018\u00010\f0\fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0018"}, m86443d2 = {"Lcom/tmall/campus/community/post/ui/AIPostView$StyleViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "(Lcom/tmall/campus/community/post/ui/AIPostView;Landroid/view/View;)V", "clRoot", "Landroidx/constraintlayout/widget/ConstraintLayout;", "kotlin.jvm.PlatformType", "ivContent", "Landroid/widget/ImageView;", "ivMask", "tvBubble", "Landroid/widget/TextView;", "tvContent", "bindData", "", "item", "Lcom/tmall/campus/community/post/bean/PostTemplate$AICategory;", "position", "", "getRandomText", "", "textList", "", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    @SourceDebugExtension({"SMAP\nAIPostView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AIPostView.kt\ncom/tmall/campus/community/post/ui/AIPostView$StyleViewHolder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,1133:1\n1#2:1134\n371#3,2:1135\n*S KotlinDebug\n*F\n+ 1 AIPostView.kt\ncom/tmall/campus/community/post/ui/AIPostView$StyleViewHolder\n*L\n577#1:1135,2\n*E\n"})
    public final class StyleViewHolder extends RecyclerView.ViewHolder {
        public final ConstraintLayout clRoot;
        public final ImageView ivContent;
        public final ImageView ivMask;
        public final /* synthetic */ AIPostView this$0;
        public final TextView tvBubble;
        public final TextView tvContent;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public StyleViewHolder(@NotNull AIPostView aIPostView, View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.this$0 = aIPostView;
            this.tvContent = (TextView) itemView.findViewById(R$id.tv_content);
            this.ivContent = (ImageView) itemView.findViewById(R$id.iv_content);
            this.ivMask = (ImageView) itemView.findViewById(R$id.iv_mask);
            this.clRoot = (ConstraintLayout) itemView.findViewById(R$id.cl_root);
            this.tvBubble = (TextView) itemView.findViewById(R$id.bubble_text_tv);
        }

        public final String getRandomText(List<String> textList) {
            return textList.get(RangesKt___RangesKt.random(CollectionsKt__CollectionsKt.getIndices(textList), Random.INSTANCE));
        }

        public final void bindData(@NotNull final PostTemplate.AICategory item, final int position) {
            Intrinsics.checkNotNullParameter(item, "item");
            this.tvContent.setText(item.getName());
            String icon = item.getIcon();
            if (icon != null) {
                ImageView ivContent = this.ivContent;
                Intrinsics.checkNotNullExpressionValue(ivContent, "ivContent");
                ImageViewExtensionsKt.load(ivContent, icon, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 2) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 4) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 8) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 16) != 0 ? false : false, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 32) == 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 64) != 0 ? null : new CenterCrop(), (RequestListener<Drawable>) ((MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 128) == 0 ? null : null));
            }
            Integer num = this.this$0.curSelectedPosition;
            if (num != null && position == num.intValue()) {
                ImageView ivMask = this.ivMask;
                Intrinsics.checkNotNullExpressionValue(ivMask, "ivMask");
                ViewExtensionsKt.visible(ivMask);
                this.clRoot.setPadding(DimensionExtensionsKt.getMargin2(), DimensionExtensionsKt.getMargin2(), DimensionExtensionsKt.getMargin2(), DimensionExtensionsKt.getMargin2());
                ConstraintSet constraintSet = new ConstraintSet();
                constraintSet.clone(this.clRoot);
                ViewPositionUtils viewPositionUtils = ViewPositionUtils.INSTANCE;
                View itemView = this.itemView;
                Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
                if (viewPositionUtils.getSideOfScreen(itemView) == ViewPositionUtils.ViewSide.LEFT) {
                    constraintSet.clear(this.tvBubble.getId(), 7);
                    constraintSet.connect(this.tvBubble.getId(), 6, 0, 6, 0);
                    this.tvBubble.setBackgroundResource(R$drawable.ic_bg_style_popup_left);
                } else {
                    constraintSet.clear(this.tvBubble.getId(), 6);
                    constraintSet.connect(this.tvBubble.getId(), 7, 0, 7, 0);
                    this.tvBubble.setBackgroundResource(R$drawable.ic_bg_style_popup_right);
                }
                constraintSet.applyTo(this.clRoot);
                List<String> bubbleTextList = item.getBubbleTextList();
                if (bubbleTextList != null && !bubbleTextList.isEmpty()) {
                    String randomText = getRandomText(item.getBubbleTextList());
                    this.tvBubble.setText(randomText);
                    TextView tvBubble = this.tvBubble;
                    Intrinsics.checkNotNullExpressionValue(tvBubble, "tvBubble");
                    int iCalculateWidthForText = TextViewExtensionsKt.calculateWidthForText(tvBubble, randomText);
                    ViewGroup.LayoutParams layoutParams = this.tvBubble.getLayoutParams();
                    layoutParams.width = iCalculateWidthForText + this.tvBubble.getPaddingLeft() + this.tvBubble.getPaddingRight();
                    this.tvBubble.setLayoutParams(layoutParams);
                    TextView tvBubble2 = this.tvBubble;
                    Intrinsics.checkNotNullExpressionValue(tvBubble2, "tvBubble");
                    ViewExtensionsKt.visible(tvBubble2);
                    this.tvBubble.bringToFront();
                }
            } else {
                ImageView ivMask2 = this.ivMask;
                Intrinsics.checkNotNullExpressionValue(ivMask2, "ivMask");
                ViewExtensionsKt.gone(ivMask2);
                this.clRoot.setPadding(0, 0, 0, 0);
                TextView tvBubble3 = this.tvBubble;
                Intrinsics.checkNotNullExpressionValue(tvBubble3, "tvBubble");
                ViewExtensionsKt.gone(tvBubble3);
            }
            View view = this.itemView;
            final AIPostView aIPostView = this.this$0;
            view.setOnClickListener(new View.OnClickListener() { // from class: com.tmall.campus.community.post.ui.AIPostView$StyleViewHolder$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    AIPostView.StyleViewHolder.bindData$lambda$2(this.f$0, aIPostView, position, item, view2);
                }
            });
        }

        public static final void bindData$lambda$2(StyleViewHolder this$0, AIPostView this$1, int i, PostTemplate.AICategory item, View view) {
            Integer num;
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            Intrinsics.checkNotNullParameter(this$1, "this$1");
            Intrinsics.checkNotNullParameter(item, "$item");
            ViewVisibilityUtil viewVisibilityUtil = ViewVisibilityUtil.INSTANCE;
            View itemView = this$0.itemView;
            Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
            if (!viewVisibilityUtil.isViewCompletelyVisible(itemView)) {
                ViewPositionUtils viewPositionUtils = ViewPositionUtils.INSTANCE;
                View itemView2 = this$0.itemView;
                Intrinsics.checkNotNullExpressionValue(itemView2, "itemView");
                HorizontalScrollView horizontalScrollView = null;
                if (viewPositionUtils.getSideOfScreen(itemView2) == ViewPositionUtils.ViewSide.LEFT) {
                    HorizontalScrollView horizontalScrollView2 = this$1.scStyle;
                    if (horizontalScrollView2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("scStyle");
                    } else {
                        horizontalScrollView = horizontalScrollView2;
                    }
                    horizontalScrollView.smoothScrollTo(this$0.itemView.getLeft(), 0);
                } else {
                    View itemView3 = this$0.itemView;
                    Intrinsics.checkNotNullExpressionValue(itemView3, "itemView");
                    int viewUnVisibleWidth = viewVisibilityUtil.getViewUnVisibleWidth(itemView3);
                    View itemView4 = this$0.itemView;
                    Intrinsics.checkNotNullExpressionValue(itemView4, "itemView");
                    ViewGroup.LayoutParams layoutParams = itemView4.getLayoutParams();
                    int marginStart = viewUnVisibleWidth + (layoutParams instanceof ViewGroup.MarginLayoutParams ? MarginLayoutParamsCompat.getMarginStart((ViewGroup.MarginLayoutParams) layoutParams) : 0);
                    HorizontalScrollView horizontalScrollView3 = this$1.scStyle;
                    if (horizontalScrollView3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("scStyle");
                    } else {
                        horizontalScrollView = horizontalScrollView3;
                    }
                    horizontalScrollView.smoothScrollTo(marginStart, 0);
                }
            }
            TextView tvBubble = this$0.tvBubble;
            Intrinsics.checkNotNullExpressionValue(tvBubble, "tvBubble");
            ViewExtensionsKt.visible(tvBubble);
            this$1.curSelectedPosition = Integer.valueOf(i);
            this$1.selectedStyle = item;
            if (!Intrinsics.areEqual(this$1.curSelectedPosition, this$1.lastSelectedPosition) && (num = this$1.lastSelectedPosition) != null) {
                this$1.notifyItemChanged(num.intValue());
            }
            this$1.updateButtonStatus();
            this$1.notifyItemChanged(i);
            this$1.lastSelectedPosition = this$1.curSelectedPosition;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void notifyItemChanged(int position) {
        PostTemplate.AICategory aICategory;
        List<PostTemplate.AICategory> aIStyle = PostUtils.INSTANCE.getAIStyle();
        if (aIStyle == null || (aICategory = aIStyle.get(position)) == null) {
            return;
        }
        this.styleViewHolder.get(position).bindData(aICategory, position);
    }

    public final void createStyleItem(PostTemplate.AICategory item, int position) {
        View viewInflate = LayoutInflater.from(getContext()).inflate(R$layout.item_ai_style, (ViewGroup) getLlStyle(), false);
        Intrinsics.checkNotNull(viewInflate);
        StyleViewHolder styleViewHolder = new StyleViewHolder(this, viewInflate);
        styleViewHolder.bindData(item, position);
        getLlStyle().addView(viewInflate);
        this.styleViewHolder.add(styleViewHolder);
    }

    public final void initKeywordsView() {
        FlowLayout flowLayout = this.flowLayout;
        if (flowLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("flowLayout");
            flowLayout = null;
        }
        flowLayout.removeAllViews();
        for (final String str : PostUtils.INSTANCE.getAiKeywords()) {
            LayoutInflater layoutInflater = this.inflater;
            if (layoutInflater == null) {
                Intrinsics.throwUninitializedPropertyAccessException("inflater");
                layoutInflater = null;
            }
            int i = R$layout.item_ai_keyword;
            FlowLayout flowLayout2 = this.flowLayout;
            if (flowLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("flowLayout");
                flowLayout2 = null;
            }
            final View viewInflate = layoutInflater.inflate(i, (ViewGroup) flowLayout2, false);
            ((TextView) viewInflate.findViewById(R$id.tv_keyword)).setText(str);
            viewInflate.setOnTouchListener(new View.OnTouchListener() { // from class: com.tmall.campus.community.post.ui.AIPostView$initKeywordsView$1$1$1
                @Override // android.view.View.OnTouchListener
                public boolean onTouch(@Nullable View v, @Nullable MotionEvent event) {
                    Integer numValueOf = event != null ? Integer.valueOf(event.getAction()) : null;
                    if (numValueOf != null && numValueOf.intValue() == 0) {
                        this.this$0.curSelectedView = viewInflate;
                        AIPostView aIPostView = this.this$0;
                        View itemView = viewInflate;
                        Intrinsics.checkNotNullExpressionValue(itemView, "$itemView");
                        aIPostView.updateKeywordStatus(itemView, str, true);
                        return true;
                    }
                    if (numValueOf == null || numValueOf.intValue() != 1) {
                        return false;
                    }
                    AIPostView aIPostView2 = this.this$0;
                    View itemView2 = viewInflate;
                    Intrinsics.checkNotNullExpressionValue(itemView2, "$itemView");
                    aIPostView2.updateKeywordStatus(itemView2, str, false);
                    return true;
                }
            });
            FlowLayout flowLayout3 = this.flowLayout;
            if (flowLayout3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("flowLayout");
                flowLayout3 = null;
            }
            flowLayout3.addView(viewInflate);
        }
    }

    public final void updateKeywordStatus(View itemView, String keyword, boolean isPressed) {
        TextView textView = (TextView) itemView.findViewById(R$id.tv_keyword);
        Group group = (Group) itemView.findViewById(R$id.group_star);
        if (isPressed) {
            Intrinsics.checkNotNull(group);
            ViewExtensionsKt.visible(group);
            Resource resource = Resource.INSTANCE;
            textView.setBackground(resource.getDrawable(R$drawable.bg_ai_keyword_enable));
            PostUtils postUtils = PostUtils.INSTANCE;
            Intrinsics.checkNotNull(textView);
            postUtils.setTextGradient(textView, keyword, resource.getColor(R$color.cb_ai_keyword_start), Integer.valueOf(resource.getColor(R$color.cb_ai_keyword_center)), resource.getColor(R$color.cb_ai_keyword_end));
            fillEditText(keyword);
            return;
        }
        Resource resource2 = Resource.INSTANCE;
        textView.setBackground(resource2.getDrawable(R$drawable.bg_ai_keyword_disable));
        Intrinsics.checkNotNull(group);
        ViewExtensionsKt.gone(group);
        textView.getPaint().setShader(null);
        textView.setTextColor(resource2.getColor(R$color.ct_ai_keyword_tip));
    }

    public final void registerTextWatcher() {
        EditText editText = this.etKeyword;
        EditText editText2 = null;
        if (editText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("etKeyword");
            editText = null;
        }
        editText.addTextChangedListener(new TextWatcher() { // from class: com.tmall.campus.community.post.ui.AIPostView.registerTextWatcher.1
            @Override // android.text.TextWatcher
            public void beforeTextChanged(@Nullable CharSequence s, int start, int count, int after) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(@Nullable CharSequence s, int start, int before, int count) {
                EditText editText3 = AIPostView.this.etKeyword;
                EditText editText4 = null;
                if (editText3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("etKeyword");
                    editText3 = null;
                }
                Editable text = editText3.getText();
                String string = text.toString();
                if (string.length() > 0 && PostUtils.INSTANCE.isHashTag(string.charAt(string.length() - 1))) {
                    AIPostView.this.onParticipateTopicClick();
                }
                if (before > 0 && count == 0) {
                    AIPostView.this.onCharDeleted(start, before);
                }
                if (before == 0 && count > 0) {
                    AIPostView.this.onCharAdded(start, count);
                }
                if (text.length() > 55) {
                    int selectionEnd = Selection.getSelectionEnd(text);
                    String strSubstring = text.toString().substring(0, 55);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                    EditText editText5 = AIPostView.this.etKeyword;
                    if (editText5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("etKeyword");
                        editText5 = null;
                    }
                    editText5.setText(strSubstring);
                    EditText editText6 = AIPostView.this.etKeyword;
                    if (editText6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("etKeyword");
                    } else {
                        editText4 = editText6;
                    }
                    Editable text2 = editText4.getText();
                    if (selectionEnd > text2.length()) {
                        selectionEnd = text2.length();
                    }
                    Selection.setSelection(text2, selectionEnd);
                }
            }

            @Override // android.text.TextWatcher
            public void afterTextChanged(@Nullable Editable s) {
                TextView textView = null;
                Integer numValueOf = s != null ? Integer.valueOf(s.length()) : null;
                if (numValueOf != null && numValueOf.intValue() >= 55) {
                    numValueOf = 55;
                }
                if (numValueOf == null || numValueOf.intValue() <= 0) {
                    TextView textView2 = AIPostView.this.tvTextCount;
                    if (textView2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("tvTextCount");
                    } else {
                        textView = textView2;
                    }
                    ViewExtensionsKt.gone(textView);
                } else {
                    TextView textView3 = AIPostView.this.tvTextCount;
                    if (textView3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("tvTextCount");
                        textView3 = null;
                    }
                    ViewExtensionsKt.visible(textView3);
                    TextView textView4 = AIPostView.this.tvTextCount;
                    if (textView4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("tvTextCount");
                    } else {
                        textView = textView4;
                    }
                    textView.setText(Resource.getString(R$string.ai_input_text_count, String.valueOf(numValueOf)));
                }
                AIPostView.this.updateButtonStatus();
            }
        });
        EditText editText3 = this.etGenerated;
        if (editText3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("etGenerated");
        } else {
            editText2 = editText3;
        }
        editText2.addTextChangedListener(new TextWatcher() { // from class: com.tmall.campus.community.post.ui.AIPostView.registerTextWatcher.2
            @Override // android.text.TextWatcher
            public void beforeTextChanged(@Nullable CharSequence s, int start, int count, int after) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(@Nullable CharSequence s, int start, int before, int count) {
                EditText editText4 = AIPostView.this.etGenerated;
                if (editText4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("etGenerated");
                    editText4 = null;
                }
                String string = editText4.getText().toString();
                if (string.length() > 0 && PostUtils.INSTANCE.isHashTag(string.charAt(string.length() - 1))) {
                    AIPostView.this.onParticipateTopicClick();
                }
                if (before > 0 && count == 0) {
                    AIPostView.this.onCharDeleted(start, before);
                }
                if (before != 0 || count <= 0) {
                    return;
                }
                AIPostView.this.onCharAdded(start, count);
            }

            @Override // android.text.TextWatcher
            public void afterTextChanged(@Nullable Editable s) {
                TextView textView = null;
                Integer numValueOf = s != null ? Integer.valueOf(s.length()) : null;
                if (numValueOf != null && numValueOf.intValue() >= 55) {
                    numValueOf = 55;
                }
                if (numValueOf == null || numValueOf.intValue() <= 0) {
                    TextView textView2 = AIPostView.this.tvTextCount;
                    if (textView2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("tvTextCount");
                    } else {
                        textView = textView2;
                    }
                    ViewExtensionsKt.gone(textView);
                } else {
                    TextView textView3 = AIPostView.this.tvTextCount;
                    if (textView3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("tvTextCount");
                        textView3 = null;
                    }
                    ViewExtensionsKt.visible(textView3);
                    TextView textView4 = AIPostView.this.tvTextCount;
                    if (textView4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("tvTextCount");
                    } else {
                        textView = textView4;
                    }
                    textView.setText(Resource.getString(R$string.ai_input_text_count, String.valueOf(numValueOf)));
                }
                AIPostView.this.updateButtonStatus();
            }
        });
    }

    /* JADX INFO: renamed from: com.tmall.campus.community.post.ui.AIPostView$toSelectMediaFiles$1 */
    /* JADX INFO: compiled from: AIPostView.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.community.post.ui.AIPostView$toSelectMediaFiles$1", m86453f = "AIPostView.kt", m86454i = {0, 1, 1}, m86455l = {750, 755}, m86456m = "invokeSuspend", m86457n = {"adapter", "adapter", "filterResultList"}, m86458s = {"L$0", "L$0", "L$1"})
    @SourceDebugExtension({"SMAP\nAIPostView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AIPostView.kt\ncom/tmall/campus/community/post/ui/AIPostView$toSelectMediaFiles$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,1133:1\n1855#2,2:1134\n*S KotlinDebug\n*F\n+ 1 AIPostView.kt\ncom/tmall/campus/community/post/ui/AIPostView$toSelectMediaFiles$1\n*L\n754#1:1134,2\n*E\n"})
    public static final class C217751 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Context $context;
        final /* synthetic */ int $max;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C217751(int i, Context context, Continuation<? super C217751> continuation) {
            super(2, continuation);
            this.$max = i;
            this.$context = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return AIPostView.this.new C217751(this.$max, this.$context, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C217751) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Removed duplicated region for block: B:22:0x0092  */
        /* JADX WARN: Removed duplicated region for block: B:28:0x00bf  */
        /* JADX WARN: Removed duplicated region for block: B:30:0x00c4  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x00ba -> B:26:0x00bb). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(@NotNull Object obj) {
            SelectPicAdapter selectPicAdapter;
            Object objOpenCameraAndGallery;
            SelectPicAdapter selectPicAdapter2;
            List<MediaFile> list;
            Iterator it;
            Context context;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            int i2 = 2;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                selectPicAdapter = AIPostView.this.isStepOne ? AIPostView.this.picAdapterFirst : AIPostView.this.picAdapterSecond;
                PostUtils postUtils = PostUtils.INSTANCE;
                int i3 = this.$max;
                Context context2 = this.$context;
                this.L$0 = selectPicAdapter;
                this.label = 1;
                objOpenCameraAndGallery = postUtils.openCameraAndGallery(i3, context2, true, this);
                if (objOpenCameraAndGallery == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else if (i == 1) {
                selectPicAdapter = (SelectPicAdapter) this.L$0;
                ResultKt.throwOnFailure(obj);
                objOpenCameraAndGallery = obj;
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Iterator it2 = (Iterator) this.L$3;
                Context context3 = (Context) this.L$2;
                List<MediaFile> list2 = (List) this.L$1;
                SelectPicAdapter selectPicAdapter3 = (SelectPicAdapter) this.L$0;
                ResultKt.throwOnFailure(obj);
                it = it2;
                context = context3;
                list = list2;
                selectPicAdapter2 = selectPicAdapter3;
                Object objVerifyAndCompressFile = obj;
                MediaFile mediaFile = (MediaFile) objVerifyAndCompressFile;
                if (mediaFile != null) {
                    list.add(mediaFile);
                }
                i2 = 2;
                if (it.hasNext()) {
                    String str = (String) it.next();
                    PhotoSelector photoSelector = PhotoSelector.INSTANCE;
                    this.L$0 = selectPicAdapter2;
                    this.L$1 = list;
                    this.L$2 = context;
                    this.L$3 = it;
                    this.label = i2;
                    SelectPicAdapter selectPicAdapter4 = selectPicAdapter2;
                    objVerifyAndCompressFile = photoSelector.verifyAndCompressFile(context, str, (24 & 4) != 0 ? false : true, (24 & 8) != 0 ? false : false, (24 & 16) != 0 ? 52420000L : 0L, this);
                    if (objVerifyAndCompressFile == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    selectPicAdapter2 = selectPicAdapter4;
                    MediaFile mediaFile2 = (MediaFile) objVerifyAndCompressFile;
                    if (mediaFile2 != null) {
                    }
                    i2 = 2;
                    if (it.hasNext()) {
                        SelectPicAdapter selectPicAdapter5 = selectPicAdapter2;
                        AIPostView.this.selectedMediaFiles.addAll(list);
                        if (AIPostView.this.selectedPicSize == 0) {
                            if (selectPicAdapter5 != null) {
                                selectPicAdapter5.setData(list);
                            }
                        } else if (selectPicAdapter5 != null) {
                            selectPicAdapter5.addData(list);
                        }
                        return Unit.INSTANCE;
                    }
                }
            }
            List list3 = (List) objOpenCameraAndGallery;
            if (true ^ list3.isEmpty()) {
                AIPostView.this.selectedMediaFiles.clear();
                ArrayList arrayList = new ArrayList();
                Context context4 = this.$context;
                selectPicAdapter2 = selectPicAdapter;
                list = arrayList;
                it = list3.iterator();
                context = context4;
                if (it.hasNext()) {
                }
            }
            return Unit.INSTANCE;
        }
    }

    public final void toSelectMediaFiles(int max, Context context) {
        CoroutineExtensionsKt.launch$default(context, Dispatchers.getMain(), (CoroutineStart) null, new C217751(max, context, null), 2, (Object) null);
    }

    public final void updatePicRecyclerView() {
        if (this.selectedPicSize > 0) {
            if (this.isStepOne) {
                SelectPicAdapter selectPicAdapter = this.picAdapterFirst;
                if (selectPicAdapter != null) {
                    selectPicAdapter.setData(this.selectedMediaFiles);
                    return;
                }
                return;
            }
            SelectPicAdapter selectPicAdapter2 = this.picAdapterSecond;
            if (selectPicAdapter2 != null) {
                selectPicAdapter2.setData(this.selectedMediaFiles);
            }
        }
    }

    public final void updateButtonStatus() {
        boolean z = false;
        if (this.isStepOne) {
            getBtnPost().setButtonIcon(null);
            getBtnPost().setButtonText(Resource.getString(R$string.ai_generate_content));
            if (!isKeywordsEmpty() && this.selectedStyle != null) {
                z = true;
            }
        } else {
            getBtnPost().setButtonText(Resource.getString(R$string.immediate_post));
            if (this.generateSuccess && this.selectedPicSize >= this.minPicSize) {
                getBtnPost().setButtonIcon(Integer.valueOf(R$drawable.ic_ai_post_enable));
                z = true;
            } else {
                getBtnPost().setButtonIcon(Integer.valueOf(R$drawable.ic_ai_post_disable));
            }
        }
        getBtnPost().setEnable(z);
        this.enablePostButton = z;
    }

    public final void fillEditText(String keyword) {
        EditText editText = this.etKeyword;
        EditText editText2 = null;
        if (editText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("etKeyword");
            editText = null;
        }
        if (StringsKt__StringsJVMKt.isBlank(editText.getText().toString())) {
            EditText editText3 = this.etKeyword;
            if (editText3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("etKeyword");
            } else {
                editText2 = editText3;
            }
            editText2.append(keyword);
            return;
        }
        EditText editText4 = this.etKeyword;
        if (editText4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("etKeyword");
        } else {
            editText2 = editText4;
        }
        editText2.append((char) 65292 + keyword);
    }

    public final boolean isKeywordsEmpty() {
        EditText editText = this.etKeyword;
        if (editText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("etKeyword");
            editText = null;
        }
        String string = editText.getText().toString();
        Iterator<T> it = this.firstSelectedTopicList.iterator();
        int iIntValue = 0;
        while (it.hasNext()) {
            iIntValue += ((SelectedTopic) it.next()).getIndexTriple().getThird().intValue();
        }
        return string.length() - (iIntValue + (this.firstSelectedTopicList.isEmpty() ^ true ? this.firstSelectedTopicList.size() - 1 : 0)) <= 0;
    }

    public final void publishAIPost() {
        Job job;
        try {
            if (!isKeywordsEmpty() && this.selectedStyle != null) {
                EditText editText = this.etGenerated;
                if (editText == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("etGenerated");
                    editText = null;
                }
                String string = editText.getText().toString();
                PostUtils postUtils = PostUtils.INSTANCE;
                List<SelectedTopic> listHandleLineBreakAndSpace = postUtils.handleLineBreakAndSpace(string, postUtils.handleQuotationMark(string, this.secondSelectedTopicList));
                this.secondSelectedTopicList.clear();
                this.secondSelectedTopicList.addAll(listHandleLineBreakAndSpace);
                String strExtractKeywords = extractKeywords();
                PostTemplate.AICategory aICategory = this.selectedStyle;
                Intrinsics.checkNotNull(aICategory);
                Long id = aICategory.getId();
                Intrinsics.checkNotNull(id);
                long jLongValue = id.longValue();
                PostTemplate.AICategory aICategory2 = this.selectedStyle;
                Intrinsics.checkNotNull(aICategory2);
                String name = aICategory2.getName();
                String str = "其他 " + Resource.getString(R$string.post_title_separator) + ' ';
                String strRemoveLineBreakAndSpace = StringExtensionsKt.removeLineBreakAndSpace(string);
                String campusId = SchoolUtils.INSTANCE.getCampusId();
                Long longOrNull = campusId != null ? StringsKt__StringNumberConversionsKt.toLongOrNull(campusId) : null;
                String jSONString = JSON.toJSONString(postUtils.transformTopicRequest(listHandleLineBreakAndSpace));
                Boolean boolValueOf = Boolean.valueOf(getCbSameSchool().isChecked());
                PublishConfig publishConfig = this.publishConfig;
                AIPostLocalRequest aIPostLocalRequest = new AIPostLocalRequest(new AIPostRequest(1, 9L, null, strExtractKeywords, jLongValue, name, str, strRemoveLineBreakAndSpace, null, longOrNull, 9L, jSONString, boolValueOf, publishConfig != null ? publishConfig.getServerExtra() : null));
                List<MediaFile> list = this.selectedMediaFiles;
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                int i = 0;
                for (Object obj : list) {
                    int i2 = i + 1;
                    if (i < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    ((MediaFile) obj).setIndex(i);
                    arrayList.add(Unit.INSTANCE);
                    i = i2;
                }
                aIPostLocalRequest.setMediaFiles(this.selectedMediaFiles.size() <= 9 ? this.selectedMediaFiles : this.selectedMediaFiles.subList(0, 9));
                Context context = getContext();
                BaseActivity baseActivity = context instanceof BaseActivity ? (BaseActivity) context : null;
                if (this.backToMainPage) {
                    PostUtils postUtils2 = PostUtils.INSTANCE;
                    Context context2 = getContext();
                    Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                    postUtils2.backToMainPage(context2);
                } else if (baseActivity != null) {
                    baseActivity.finish();
                }
                if (!this.syncMode) {
                    AsyncPublishHelper.INSTANCE.publishPost(PublishType.AI_POST, aIPostLocalRequest);
                    return;
                }
                Job job2 = this.publishJob;
                if (job2 != null && ((job2 == null || !job2.isCompleted()) && ((job = this.publishJob) == null || !job.isCancelled()))) {
                    return;
                }
                this.publishJob = baseActivity != null ? CoroutineExtensionsKt.launch$default((AppCompatActivity) baseActivity, (CoroutineContext) Dispatchers.getMain(), (CoroutineStart) null, (Function2) new C217671(baseActivity, aIPostLocalRequest, this, null), 2, (Object) null) : null;
            }
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.community.post.ui.AIPostView$publishAIPost$1 */
    /* JADX INFO: compiled from: AIPostView.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.community.post.ui.AIPostView$publishAIPost$1", m86453f = "AIPostView.kt", m86454i = {}, m86455l = {848}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    @SourceDebugExtension({"SMAP\nAIPostView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AIPostView.kt\ncom/tmall/campus/community/post/ui/AIPostView$publishAIPost$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1133:1\n1#2:1134\n*E\n"})
    public static final class C217671 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ BaseActivity $activity;
        final /* synthetic */ AIPostLocalRequest $aiPostLocalRequest;
        int label;
        final /* synthetic */ AIPostView this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C217671(BaseActivity baseActivity, AIPostLocalRequest aIPostLocalRequest, AIPostView aIPostView, Continuation<? super C217671> continuation) {
            super(2, continuation);
            this.$activity = baseActivity;
            this.$aiPostLocalRequest = aIPostLocalRequest;
            this.this$0 = aIPostView;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C217671(this.$activity, this.$aiPostLocalRequest, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C217671) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            String success;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                LoadingExtensionsKt.showCommunityLoading(this.$activity, Boxing.boxInt(R$color.translate_white));
                SyncPublishHelper syncPublishHelper = SyncPublishHelper.INSTANCE;
                PublishType publishType = PublishType.AI_POST;
                AIPostLocalRequest aIPostLocalRequest = this.$aiPostLocalRequest;
                this.label = 1;
                obj = syncPublishHelper.publishPost(publishType, aIPostLocalRequest, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            PublishResult publishResult = (PublishResult) obj;
            this.$activity.hideLoading();
            if (publishResult == null || (success = publishResult.getSuccess()) == null || !Intrinsics.areEqual(StringsKt__StringsKt.toBooleanStrictOrNull(success), Boxing.boxBoolean(true))) {
                this.this$0.hasFailed = true;
            } else {
                ToastUtils.showToast$default(Resource.getString(R$string.publish_post_success), 0, 2, null);
                Intent intent = this.$activity.getIntent();
                if (intent != null) {
                    WVCallbackManager.INSTANCE.callbackSuccess(intent, (JSONObject) null);
                }
                if (this.this$0.backToMainPage) {
                    PostUtils postUtils = PostUtils.INSTANCE;
                    Context context = this.this$0.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    postUtils.backToMainPage(context);
                } else {
                    this.$activity.finish();
                }
            }
            return Unit.INSTANCE;
        }
    }

    public final String extractKeywords() {
        try {
            EditText editText = this.etKeyword;
            if (editText == null) {
                Intrinsics.throwUninitializedPropertyAccessException("etKeyword");
                editText = null;
            }
            StringBuilder sb = new StringBuilder(editText.getText());
            if (!this.firstSelectedTopicList.isEmpty()) {
                for (SelectedTopic selectedTopic : this.firstSelectedTopicList) {
                    sb.delete(selectedTopic.getIndexTriple().getFirst().intValue(), selectedTopic.getIndexTriple().getSecond().intValue() + 1);
                    int iIntValue = selectedTopic.getIndexTriple().getFirst().intValue() - 1;
                    if (iIntValue > 0 && sb.charAt(iIntValue) == 65292) {
                        sb.deleteCharAt(iIntValue);
                    }
                }
            }
            String string = sb.toString();
            Intrinsics.checkNotNull(string);
            return string;
        } catch (Exception e) {
            Log.d("AIPostView", "extractKeywords: error: " + e + ' ' + e.getMessage());
            return "";
        }
    }

    public final void onCloseClick() {
        if (this.isStepOne) {
            Function0<Unit> function0 = this.onCloseClick;
            if (function0 != null) {
                function0.invoke();
                return;
            }
            return;
        }
        showWarmTips$default(this, null, Resource.getString(R$string.ai_withdraw_tip), null, 0, new Function1<Boolean, Unit>() { // from class: com.tmall.campus.community.post.ui.AIPostView.onCloseClick.1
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
                    AIPostView.this.exitAIMode();
                    Function0<Unit> onCloseClick = AIPostView.this.getOnCloseClick();
                    if (onCloseClick != null) {
                        onCloseClick.invoke();
                    }
                }
            }
        }, 13, null);
    }

    public final void initStepTwoView() {
        initAIWarmTip();
        initKeyWordText();
        initSecondTopicMap();
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        initPicRecyclerView(context, getRvMediaFilesSecond());
        startWork();
        initStepTwoListener();
    }

    public final void initSecondTopicMap() {
        this.secondSelectedTopicList.clear();
        this.secondSelectedTopicList.addAll(this.firstSelectedTopicList);
    }

    public final void initAIWarmTip() {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(Resource.getString(R$string.ai_post_warning));
        spannableStringBuilder.setSpan(new ClickableSpan() { // from class: com.tmall.campus.community.post.ui.AIPostView.initAIWarmTip.1
            @Override // android.text.style.ClickableSpan
            public void onClick(@NotNull View widget) {
                Intrinsics.checkNotNullParameter(widget, "widget");
                Context context = AIPostView.this.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                RouterExtensionsKt.openWebViewUrl(context, LocalUrlConfig.getFeedbackUrl$default(LocalUrlConfig.INSTANCE, null, 1, null));
            }

            @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
            public void updateDrawState(@NotNull TextPaint ds) {
                Intrinsics.checkNotNullParameter(ds, "ds");
                super.updateDrawState(ds);
                ds.setColor(Resource.INSTANCE.getColor(R$color.ct_ai_warning));
                ds.setUnderlineText(false);
            }
        }, r0.length() - 9, r0.length() - 5, 33);
        TextView textView = this.tvWarning;
        TextView textView2 = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvWarning");
            textView = null;
        }
        textView.setText(spannableStringBuilder);
        TextView textView3 = this.tvWarning;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvWarning");
        } else {
            textView2 = textView3;
        }
        textView2.setMovementMethod(LinkMovementMethod.getInstance());
    }

    public final void initKeyWordText() {
        TextView textView;
        StringBuilder sb = new StringBuilder(Resource.getString(R$string.ai_input));
        EditText editText = this.etKeyword;
        TextView textView2 = null;
        if (editText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("etKeyword");
            editText = null;
        }
        sb.append(editText.getText().toString());
        TextView textView3 = this.tvKeywords;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvKeywords");
            textView3 = null;
        }
        textView3.setText(sb);
        PostUtils postUtils = PostUtils.INSTANCE;
        TextView textView4 = this.tvKeywords;
        if (textView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvKeywords");
            textView = null;
        } else {
            textView = textView4;
        }
        TextView textView5 = this.tvWarning;
        if (textView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvWarning");
        } else {
            textView2 = textView5;
        }
        String string = textView2.getText().toString();
        Resource resource = Resource.INSTANCE;
        postUtils.setTextGradient(textView, string, resource.getColor(R$color.ct_ai_keyword), Integer.valueOf(resource.getColor(R$color.cb_ai_keyword_center)), resource.getColor(R$color.cb_ai_keyword_end));
    }

    public final void initStepTwoListener() {
        LinearLayout linearLayout = this.llRetry;
        LinearLayout linearLayout2 = null;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("llRetry");
            linearLayout = null;
        }
        ViewExtensionsKt.setOnThrottleClickListener(linearLayout, new Function0<Unit>() { // from class: com.tmall.campus.community.post.ui.AIPostView.initStepTwoListener.1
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
                Logger.viewClick$default(Logger.INSTANCE, "Page_post", BlockEnum.AI_POST_REGENERATE.getBlock(), null, 4, null);
                AIPostView.this.retryTimes.set(0);
                AIPostView.this.generateSuccess = false;
                AIPostView.this.updateButtonStatus();
                AIPostView.this.generateContent();
            }
        });
        LinearLayout linearLayout3 = this.llWithDraw;
        if (linearLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("llWithDraw");
        } else {
            linearLayout2 = linearLayout3;
        }
        ViewExtensionsKt.setOnThrottleClickListener(linearLayout2, new Function0<Unit>() { // from class: com.tmall.campus.community.post.ui.AIPostView.initStepTwoListener.2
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
                Logger.viewClick$default(Logger.INSTANCE, "Page_post", BlockEnum.AI_POST_MODIFY_STYLE.getBlock(), null, 4, null);
                AIPostView aIPostView = AIPostView.this;
                String string = Resource.getString(R$string.ai_modify_style_tip);
                final AIPostView aIPostView2 = AIPostView.this;
                AIPostView.showWarmTips$default(aIPostView, null, string, null, 0, new Function1<Boolean, Unit>() { // from class: com.tmall.campus.community.post.ui.AIPostView.initStepTwoListener.2.1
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
                            aIPostView2.backToStepOne();
                        }
                    }
                }, 13, null);
            }
        });
    }

    public final void backToStepOne() {
        Job job;
        Job job2;
        EditText editText = this.etGenerated;
        if (editText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("etGenerated");
            editText = null;
        }
        editText.setText("");
        Group group = this.groupStepOne;
        if (group == null) {
            Intrinsics.throwUninitializedPropertyAccessException("groupStepOne");
            group = null;
        }
        ViewExtensionsKt.visible(group);
        Group group2 = this.groupStepTwo;
        if (group2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("groupStepTwo");
            group2 = null;
        }
        ViewExtensionsKt.gone(group2);
        TextView textView = this.tvWarning;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvWarning");
            textView = null;
        }
        ViewExtensionsKt.gone(textView);
        this.isStepOne = true;
        this.secondSelectedTopicList.clear();
        Job job3 = this.generateJob;
        if (((job3 != null && job3.isActive()) || (job = this.generateJob) == null || !job.isCancelled()) && (job2 = this.generateJob) != null) {
            Job.DefaultImpls.cancel$default(job2, null, 1, null);
        }
        updateButtonStatus();
        updatePicRecyclerView();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void showWarmTips$default(AIPostView aIPostView, String str, String str2, String str3, int i, Function1 function1, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = Resource.getString(R$string.ai_common_title);
        }
        String str4 = str;
        if ((i2 & 4) != 0) {
            str3 = Resource.getString(com.tmall.campus.p1499ui.R$string.dialog_cancel_title);
        }
        String str5 = str3;
        if ((i2 & 8) != 0) {
            i = GravityCompat.START;
        }
        int i3 = i;
        if ((i2 & 16) != 0) {
            function1 = null;
        }
        aIPostView.showWarmTips(str4, str2, str5, i3, function1);
    }

    public final void showWarmTips(String title, String content, String negativeText, int gravity, final Function1<? super Boolean, Unit> action) {
        Context context = getContext();
        FragmentActivity fragmentActivity = context instanceof FragmentActivity ? (FragmentActivity) context : null;
        if (fragmentActivity == null) {
            return;
        }
        NormalConfirmDialog normalConfirmDialogNewInstance = NormalConfirmDialog.INSTANCE.newInstance(title, content, Resource.getString(com.tmall.campus.p1499ui.R$string.confirm), negativeText);
        normalConfirmDialogNewInstance.setContentGravity(gravity);
        normalConfirmDialogNewInstance.setOnDismissListener(new Function1<Boolean, Unit>() { // from class: com.tmall.campus.community.post.ui.AIPostView$showWarmTips$1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                invoke(bool.booleanValue());
                return Unit.INSTANCE;
            }

            public final void invoke(boolean z) {
                Function1<Boolean, Unit> function1 = action;
                if (function1 != null) {
                    function1.invoke(Boolean.valueOf(z));
                }
            }
        });
        FragmentManager supportFragmentManager = fragmentActivity.getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        normalConfirmDialogNewInstance.show(supportFragmentManager, (String) null);
    }

    private final void startWork() {
        this.retryTimes.set(0);
        generateContent();
    }

    public final void generateContent() {
        Job job;
        Job job2 = this.generateJob;
        if (job2 == null || job2 == null || !job2.isActive() || ((job = this.generateJob) != null && job.isCancelled())) {
            this.generateSuccess = false;
            PAGView pAGView = this.pagAIGenerating;
            if (pAGView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("pagAIGenerating");
                pAGView = null;
            }
            pAGView.setPath("assets://pag/ai_generating_flash.pag");
            PAGView pAGView2 = this.pagAIGenerating;
            if (pAGView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("pagAIGenerating");
                pAGView2 = null;
            }
            pAGView2.setRepeatCount(0);
            PAGView pAGView3 = this.pagAIGenerating;
            if (pAGView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("pagAIGenerating");
                pAGView3 = null;
            }
            ViewExtensionsKt.visible(pAGView3);
            PAGView pAGView4 = this.pagAIGenerating;
            if (pAGView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("pagAIGenerating");
                pAGView4 = null;
            }
            PAGViewExtensionsKt.safePlay(pAGView4);
            EditText editText = this.etGenerated;
            if (editText == null) {
                Intrinsics.throwUninitializedPropertyAccessException("etGenerated");
                editText = null;
            }
            editText.setText("");
            EditText editText2 = this.etGenerated;
            if (editText2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("etGenerated");
                editText2 = null;
            }
            ViewExtensionsKt.gone(editText2);
            LinearLayout linearLayout = this.llRetry;
            if (linearLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("llRetry");
                linearLayout = null;
            }
            ViewExtensionsKt.gone(linearLayout);
            LinearLayout linearLayout2 = this.llWithDraw;
            if (linearLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("llWithDraw");
                linearLayout2 = null;
            }
            ViewExtensionsKt.gone(linearLayout2);
            TextView textView = this.tvWarning;
            if (textView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvWarning");
                textView = null;
            }
            ViewExtensionsKt.gone(textView);
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            this.generateJob = CoroutineExtensionsKt.launch$default(context, Dispatchers.getMain(), (CoroutineStart) null, new C217621(null), 2, (Object) null);
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.community.post.ui.AIPostView$generateContent$1 */
    /* JADX INFO: compiled from: AIPostView.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.community.post.ui.AIPostView$generateContent$1", m86453f = "AIPostView.kt", m86454i = {}, m86455l = {1004}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C217621 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C217621(Continuation<? super C217621> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return AIPostView.this.new C217621(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C217621) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            String name;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                if (AIPostView.this.combinePrompt() != null) {
                    final AIPostView aIPostView = AIPostView.this;
                    AIPostGenerator aIPostGenerator = AIPostGenerator.INSTANCE;
                    String strExtractKeywords = aIPostView.extractKeywords();
                    PostTemplate.AICategory aICategory = aIPostView.selectedStyle;
                    if (aICategory == null || (name = aICategory.getName()) == null) {
                        name = "";
                    }
                    Flow<AIChunkInfo> flowGenerateAIPost = aIPostGenerator.generateAIPost(strExtractKeywords, name);
                    FlowCollector<? super AIChunkInfo> flowCollector = new FlowCollector() { // from class: com.tmall.campus.community.post.ui.AIPostView$generateContent$1$1$1
                        @Override // kotlinx.coroutines.flow.FlowCollector
                        public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                            return emit((AIChunkInfo) obj2, (Continuation<? super Unit>) continuation);
                        }

                        @Nullable
                        public final Object emit(@NotNull AIChunkInfo aIChunkInfo, @NotNull Continuation<? super Unit> continuation) {
                            PAGView pAGView = aIPostView.pagAIGenerating;
                            if (pAGView == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("pagAIGenerating");
                                pAGView = null;
                            }
                            PAGViewExtensionsKt.stopAndReset(pAGView);
                            PAGView pAGView2 = aIPostView.pagAIGenerating;
                            if (pAGView2 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("pagAIGenerating");
                                pAGView2 = null;
                            }
                            ViewExtensionsKt.gone(pAGView2);
                            if (!aIChunkInfo.isSuccess()) {
                                Job job = aIPostView.generateJob;
                                if (job != null) {
                                    Job.DefaultImpls.cancel$default(job, null, 1, null);
                                }
                                if (aIPostView.retryTimes.incrementAndGet() != 3) {
                                    aIPostView.generateContent();
                                } else {
                                    ToastUtils.showToast$default(Resource.getString(R$string.ai_generating_error), 0, 2, null);
                                    aIPostView.showAIGenerateFailed();
                                }
                            } else {
                                aIPostView.showAIGeneratedContent(aIChunkInfo);
                            }
                            return Unit.INSTANCE;
                        }
                    };
                    this.label = 1;
                    if (flowGenerateAIPost.collect(flowCollector, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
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

    public final String combinePrompt() {
        PostTemplate.AICategory aICategory;
        String name;
        PostTemplate.AICategory aICategory2;
        String aIPrompt = PostUtils.INSTANCE.getAIPrompt(9L);
        Regex regex = new Regex("\\$\\{([a-zA-Z]+)\\}");
        PostTemplate.AICategory aICategory3 = this.selectedStyle;
        final String str = "";
        if (!Intrinsics.areEqual(aICategory3 != null ? aICategory3.getName() : null, Resource.getString(R$string.ai_random_blind_box)) ? !((aICategory = this.selectedStyle) == null || (name = aICategory.getName()) == null) : !((aICategory2 = this.selectedStyle) == null || (name = aICategory2.getPromptValue()) == null)) {
            str = name;
        }
        try {
            return regex.replace(aIPrompt, new Function1<MatchResult, CharSequence>() { // from class: com.tmall.campus.community.post.ui.AIPostView$combinePrompt$replacedResult$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                @NotNull
                public final CharSequence invoke(@NotNull MatchResult matchResult) {
                    Intrinsics.checkNotNullParameter(matchResult, "matchResult");
                    String str2 = matchResult.getGroupValues().get(1);
                    if (Intrinsics.areEqual(str2, Resource.getString(R$string.ai_keywords))) {
                        return this.this$0.extractKeywords();
                    }
                    return Intrinsics.areEqual(str2, Resource.getString(R$string.ai_category)) ? str : matchResult.getValue();
                }
            });
        } catch (Exception unused) {
            return null;
        }
    }

    public final void showAIGeneratedContent(AIChunkInfo aiChunkInfo) {
        TextView textView = null;
        if ((aiChunkInfo != null ? aiChunkInfo.getContent() : null) == null) {
            return;
        }
        this.retryTimes.set(0);
        EditText editText = this.etGenerated;
        if (editText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("etGenerated");
            editText = null;
        }
        editText.setEnabled(false);
        EditText editText2 = this.etGenerated;
        if (editText2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("etGenerated");
            editText2 = null;
        }
        ViewExtensionsKt.visible(editText2);
        EditText editText3 = this.etGenerated;
        if (editText3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("etGenerated");
            editText3 = null;
        }
        editText3.append(aiChunkInfo.getContent());
        if (Intrinsics.areEqual(aiChunkInfo.getDone(), Boolean.TRUE)) {
            EditText editText4 = this.etGenerated;
            if (editText4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("etGenerated");
                editText4 = null;
            }
            editText4.setEnabled(true);
            EditText editText5 = this.etGenerated;
            if (editText5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("etGenerated");
                editText5 = null;
            }
            editText5.requestFocus();
            Job job = this.generateJob;
            if (job != null) {
                Job.DefaultImpls.cancel$default(job, null, 1, null);
            }
            LinearLayout linearLayout = this.llWithDraw;
            if (linearLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("llWithDraw");
                linearLayout = null;
            }
            ViewExtensionsKt.visible(linearLayout);
            LinearLayout linearLayout2 = this.llRetry;
            if (linearLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("llRetry");
                linearLayout2 = null;
            }
            ViewExtensionsKt.visible(linearLayout2);
            TextView textView2 = this.tvWarning;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvWarning");
            } else {
                textView = textView2;
            }
            ViewExtensionsKt.visible(textView);
            this.generateSuccess = true;
            appendAITopics();
            updateButtonStatus();
        }
    }

    public final void appendAITopics() {
        EditText editText = this.etGenerated;
        EditText editText2 = null;
        if (editText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("etGenerated");
            editText = null;
        }
        String string = editText.getText().toString();
        List<SelectedTopic> listHandleQuotationMark = PostUtils.INSTANCE.handleQuotationMark(string, this.secondSelectedTopicList);
        this.secondSelectedTopicList.clear();
        this.secondSelectedTopicList = CollectionsKt___CollectionsKt.toMutableList((Collection) listHandleQuotationMark);
        EditText editText3 = this.etGenerated;
        if (editText3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("etGenerated");
            editText3 = null;
        }
        editText3.setText(StringExtensionsKt.removeBothEndsQuotation(string));
        int i = 0;
        for (Object obj : this.firstSelectedTopicList) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            ConfigInfo.TopicInfo topic = ((SelectedTopic) obj).getTopic();
            String topicId = topic.getTopicId();
            if (topicId != null && !StringsKt__StringsJVMKt.isBlank(topicId)) {
                String str = '#' + topic.getTopicName() + ' ';
                SpannableString spannableString = new SpannableString(str);
                spannableString.setSpan(new ForegroundColorSpan(Resource.INSTANCE.getColor(R$color.ct_ai_warning)), 0, str.length(), 33);
                EditText editText4 = this.etGenerated;
                if (editText4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("etGenerated");
                    editText4 = null;
                }
                int length = editText4.getText().toString().length();
                EditText editText5 = this.etGenerated;
                if (editText5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("etGenerated");
                    editText5 = null;
                }
                editText5.append(spannableString);
                this.secondSelectedTopicList.get(i).setIndexTriple(new Triple<>(Integer.valueOf(length), Integer.valueOf((length + str.length()) - 1), Integer.valueOf(str.length())));
            }
            i = i2;
        }
        EditText editText6 = this.etGenerated;
        if (editText6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("etGenerated");
            editText6 = null;
        }
        EditText editText7 = this.etGenerated;
        if (editText7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("etGenerated");
        } else {
            editText2 = editText7;
        }
        editText6.setSelection(editText2.getText().length());
    }

    public final void showAIGenerateFailed() {
        this.retryTimes.set(0);
        showWarmTips(Resource.getString(R$string.ai_failed_generate), Resource.getString(R$string.ai_common_error_tip), null, 17, new Function1<Boolean, Unit>() { // from class: com.tmall.campus.community.post.ui.AIPostView.showAIGenerateFailed.1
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
                    AIPostView.this.backToStepOne();
                }
            }
        });
    }

    public final void exitAIMode() {
        backToStepOne();
        EditText editText = this.etKeyword;
        EditText editText2 = null;
        if (editText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("etKeyword");
            editText = null;
        }
        editText.setText("");
        EditText editText3 = this.etKeyword;
        if (editText3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("etKeyword");
            editText3 = null;
        }
        editText3.clearFocus();
        EditText editText4 = this.etGenerated;
        if (editText4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("etGenerated");
        } else {
            editText2 = editText4;
        }
        editText2.clearFocus();
    }

    @Override // com.tmall.campus.utils.SoftKeyBoardHelper.OnSoftKeyBoardChangeListener
    public void keyBoardShow(int height) {
        EditText editText;
        String str;
        if (getVisibility() != 0) {
            return;
        }
        EditText editText2 = null;
        if (this.isStepOne) {
            editText = this.etKeyword;
            if (editText == null) {
                str = "etKeyword";
                Intrinsics.throwUninitializedPropertyAccessException(str);
            }
            editText2 = editText;
        } else {
            editText = this.etGenerated;
            if (editText == null) {
                str = "etGenerated";
                Intrinsics.throwUninitializedPropertyAccessException(str);
            }
            editText2 = editText;
        }
        editText2.requestFocus();
    }

    @Override // com.tmall.campus.utils.SoftKeyBoardHelper.OnSoftKeyBoardChangeListener
    public void keyBoardHide(int height) {
        if (getVisibility() != 0) {
            return;
        }
        EditText editText = this.etKeyword;
        EditText editText2 = null;
        if (editText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("etKeyword");
            editText = null;
        }
        editText.clearFocus();
        EditText editText3 = this.etGenerated;
        if (editText3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("etGenerated");
        } else {
            editText2 = editText3;
        }
        editText2.clearFocus();
    }

    public final void onBackPressed() {
        Intent intent;
        Intent intent2;
        Job job = this.publishJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, null, 1, null);
        }
        Context context = getContext();
        AppCompatActivity appCompatActivity = context instanceof AppCompatActivity ? (AppCompatActivity) context : null;
        if (this.hasFailed) {
            if (appCompatActivity == null || (intent2 = appCompatActivity.getIntent()) == null) {
                return;
            }
            WVCallbackManager.INSTANCE.callbackError(intent2, "HY_FAILED", null, "PUBLISH_FAILED");
            return;
        }
        if (appCompatActivity == null || (intent = appCompatActivity.getIntent()) == null) {
            return;
        }
        WVCallbackManager.INSTANCE.callbackError(intent, "HY_FAILED", null, LoginConstant.FETCH_IV_FAIL_CANCEL);
    }
}
