package com.tmall.campus.messager.chat;

import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.text.Editable;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.dingpaas.aim.AIMConvService;
import com.alibaba.dingpaas.aim.AIMConversation;
import com.bumptech.glide.load.model.GlideUrl;
import com.bumptech.glide.request.RequestListener;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.didi.drouter.api.DRouter;
import com.didi.drouter.router.Request;
import com.huawei.hms.support.api.entity.core.CommonCode;
import com.luck.picture.lib.entity.LocalMedia;
import com.p1574uc.webview.export.media.MessageID;
import com.taobao.android.riverlogger.inspector.ChannelProtocol;
import com.taobao.android.ultron.datamodel.imp.ProtocolConst;
import com.taobao.android.weex_ability.page.WeexContainerFragment;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.configcenter.ConfigUtils;
import com.tmall.campus.imageloader.ImageViewExtensionsKt;
import com.tmall.campus.logger.Logger;
import com.tmall.campus.messager.MessagerTracker;
import com.tmall.campus.messager.R$id;
import com.tmall.campus.messager.R$layout;
import com.tmall.campus.messager.R$string;
import com.tmall.campus.messager.chat.BaseChatActivity;
import com.tmall.campus.messager.chat.BaseChatActivity.SessionChangeListener;
import com.tmall.campus.messager.chat.ChatAdapter;
import com.tmall.campus.messager.chat.bean.ChatMessageInfo;
import com.tmall.campus.messager.session.SessionUtils;
import com.tmall.campus.messager.session.SimpleConvChangeListener;
import com.tmall.campus.messager.session.bean.SessionExtensionsKt;
import com.tmall.campus.p1494im.DingPaaS;
import com.tmall.campus.p1499ui.ViewExtensionsKt;
import com.tmall.campus.p1499ui.adapter.BaseQuickAdapter;
import com.tmall.campus.p1499ui.adapter.QuickAdapterHelper;
import com.tmall.campus.p1499ui.adapter.loadState.LoadState;
import com.tmall.campus.p1499ui.adapter.loadState.leading.LeadingLoadStateAdapter;
import com.tmall.campus.p1499ui.base.BaseActivity;
import com.tmall.campus.p1499ui.bean.PostInfo;
import com.tmall.campus.p1499ui.enums.BlockEnum;
import com.tmall.campus.p1499ui.expression.ExpressionManagerKt;
import com.tmall.campus.p1499ui.util.SocialAuthMarkUtil;
import com.tmall.campus.p1499ui.widget.dialog.ConfirmDialog;
import com.tmall.campus.permission.PermissionScene;
import com.tmall.campus.photoselector.PhotoPreviewUtil;
import com.tmall.campus.photoselector.PhotoSelector;
import com.tmall.campus.route.bean.ExtUserInfo;
import com.tmall.campus.route.bean.VipInfo;
import com.tmall.campus.user.UserCenter;
import com.tmall.campus.user.biz.UserInfo;
import com.tmall.campus.utils.DecryptUtil;
import com.tmall.campus.utils.ToastUtils;
import com.tmall.campus.utils.ViewPositionUtils;
import com.tmall.campus.utils.extensions.CoroutineExtensionsKt;
import com.tmall.campus.utils.extensions.RecyclerViewExtensionsKt;
import com.tmall.campus.utils.extensions.TextViewExtensionsKt;
import com.tmall.common.community.MessageEditText;
import com.tmall.common.community.MessageEditTextKt;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p007cj.mobile.p015wm.permission.androidsupport.FileProvider;

/* JADX INFO: compiled from: BaseChatActivity.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000è\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\b&\u0018\u0000 Þ\u00012\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u00062\u00020\u00072\u00020\b2\b\u0012\u0004\u0012\u00020\n0\t2\b\u0012\u0004\u0012\u00020\n0\u000b2\u00020\f:\u0004Þ\u0001ß\u0001B\b¢\u0006\u0005\bÝ\u0001\u0010\u000fJ\u000f\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u000fJ\u0017\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0015\u0010\u000fJ\u000f\u0010\u0016\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0016\u0010\u000fJ\u000f\u0010\u0017\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0017\u0010\u000fJ\u000f\u0010\u0018\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0018\u0010\u000fJ\u000f\u0010\u0019\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0019\u0010\u000fJ\u000f\u0010\u001a\u001a\u00020\rH\u0002¢\u0006\u0004\b\u001a\u0010\u000fJ\u000f\u0010\u001b\u001a\u00020\rH\u0002¢\u0006\u0004\b\u001b\u0010\u000fJ\u0017\u0010\u001c\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u001c\u0010\u0014J\u0015\u0010\u001f\u001a\u0004\u0018\u00010\u001e*\u00020\u001dH\u0002¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\rH\u0002¢\u0006\u0004\b!\u0010\u000fJ\u000f\u0010\"\u001a\u00020\rH\u0002¢\u0006\u0004\b\"\u0010\u000fJ\u000f\u0010#\u001a\u00020\rH\u0002¢\u0006\u0004\b#\u0010\u000fJ\u000f\u0010$\u001a\u00020\rH\u0002¢\u0006\u0004\b$\u0010\u000fJ\u000f\u0010&\u001a\u00020%H\u0002¢\u0006\u0004\b&\u0010'J\u001b\u0010)\u001a\u00020\r2\n\b\u0002\u0010(\u001a\u0004\u0018\u00010\u001eH\u0002¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u00020\rH\u0002¢\u0006\u0004\b+\u0010\u000fJ\u000f\u0010,\u001a\u00020\rH\u0002¢\u0006\u0004\b,\u0010\u000fJ\u000f\u0010.\u001a\u00020-H\u0016¢\u0006\u0004\b.\u0010/J\u000f\u00100\u001a\u00020\rH\u0016¢\u0006\u0004\b0\u0010\u000fJ\u000f\u00101\u001a\u00020\rH\u0016¢\u0006\u0004\b1\u0010\u000fJ\u000f\u00102\u001a\u00020\rH&¢\u0006\u0004\b2\u0010\u000fJ\u000f\u00103\u001a\u00020-H&¢\u0006\u0004\b3\u0010/J\u000f\u00104\u001a\u00020\rH\u0016¢\u0006\u0004\b4\u0010\u000fJ\u000f\u00105\u001a\u00020\rH\u0016¢\u0006\u0004\b5\u0010\u000fJ\u000f\u00106\u001a\u00020\u001eH&¢\u0006\u0004\b6\u00107J\u0019\u0010:\u001a\u00020\r2\b\u00109\u001a\u0004\u0018\u000108H\u0016¢\u0006\u0004\b:\u0010;J\u000f\u0010<\u001a\u00020\rH\u0014¢\u0006\u0004\b<\u0010\u000fJ\u000f\u0010=\u001a\u00020\rH\u0016¢\u0006\u0004\b=\u0010\u000fJ\u001f\u0010@\u001a\u00020\r2\u0006\u0010>\u001a\u00020\n2\u0006\u0010?\u001a\u00020-H\u0016¢\u0006\u0004\b@\u0010AJ\u000f\u0010B\u001a\u00020\rH\u0014¢\u0006\u0004\bB\u0010\u000fJ\u000f\u0010C\u001a\u00020\rH\u0014¢\u0006\u0004\bC\u0010\u000fJ\u0019\u0010F\u001a\u00020\u00112\b\u0010E\u001a\u0004\u0018\u00010DH\u0016¢\u0006\u0004\bF\u0010GJ!\u0010I\u001a\u00020\u00112\b\u00109\u001a\u0004\u0018\u0001082\u0006\u0010H\u001a\u00020DH\u0014¢\u0006\u0004\bI\u0010JJY\u0010S\u001a\u00020\r2\b\u00109\u001a\u0004\u0018\u0001082\u0006\u0010K\u001a\u00020-2\u0006\u0010L\u001a\u00020-2\u0006\u0010M\u001a\u00020-2\u0006\u0010N\u001a\u00020-2\u0006\u0010O\u001a\u00020-2\u0006\u0010P\u001a\u00020-2\u0006\u0010Q\u001a\u00020-2\u0006\u0010R\u001a\u00020-H\u0016¢\u0006\u0004\bS\u0010TJ\u001f\u0010U\u001a\u00020\r2\u0006\u0010>\u001a\u00020\n2\u0006\u0010?\u001a\u00020-H\u0016¢\u0006\u0004\bU\u0010AJ\u0017\u0010W\u001a\u00020\r2\u0006\u0010V\u001a\u00020\u001eH\u0016¢\u0006\u0004\bW\u0010*J\u0017\u0010X\u001a\u00020\r2\u0006\u0010V\u001a\u00020\u001eH\u0016¢\u0006\u0004\bX\u0010*J\u0019\u0010[\u001a\u00020\r2\b\u0010Z\u001a\u0004\u0018\u00010YH\u0014¢\u0006\u0004\b[\u0010\\J1\u0010`\u001a\u00020\u00112\u0010\u0010^\u001a\f\u0012\u0004\u0012\u00020\n\u0012\u0002\b\u00030]2\u0006\u0010_\u001a\u0002082\u0006\u0010?\u001a\u00020-H\u0016¢\u0006\u0004\b`\u0010aJ1\u0010b\u001a\u00020\u00112\u0010\u0010^\u001a\f\u0012\u0004\u0012\u00020\n\u0012\u0002\b\u00030]2\u0006\u0010_\u001a\u0002082\u0006\u0010?\u001a\u00020-H\u0016¢\u0006\u0004\bb\u0010aJ\u0017\u0010c\u001a\u00020\r2\u0006\u0010>\u001a\u00020\u001eH\u0016¢\u0006\u0004\bc\u0010*J\u000f\u0010d\u001a\u00020\rH\u0016¢\u0006\u0004\bd\u0010\u000fR\u001b\u0010j\u001a\u00020e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bf\u0010g\u001a\u0004\bh\u0010iR\u001b\u0010o\u001a\u00020k8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bl\u0010g\u001a\u0004\bm\u0010nR\u001b\u0010r\u001a\u00020e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bp\u0010g\u001a\u0004\bq\u0010iR\u001b\u0010u\u001a\u00020k8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bs\u0010g\u001a\u0004\bt\u0010nR\u001b\u0010y\u001a\u0002088DX\u0084\u0084\u0002¢\u0006\f\n\u0004\bv\u0010g\u001a\u0004\bw\u0010xR\u001b\u0010~\u001a\u00020z8DX\u0084\u0084\u0002¢\u0006\f\n\u0004\b{\u0010g\u001a\u0004\b|\u0010}R\u001d\u0010\u0081\u0001\u001a\u0002088DX\u0084\u0084\u0002¢\u0006\r\n\u0004\b\u007f\u0010g\u001a\u0005\b\u0080\u0001\u0010xR \u0010\u0086\u0001\u001a\u00030\u0082\u00018DX\u0084\u0084\u0002¢\u0006\u000f\n\u0005\b\u0083\u0001\u0010g\u001a\u0006\b\u0084\u0001\u0010\u0085\u0001R\u001e\u0010\u0089\u0001\u001a\u00020k8DX\u0084\u0084\u0002¢\u0006\u000e\n\u0005\b\u0087\u0001\u0010g\u001a\u0005\b\u0088\u0001\u0010nR \u0010\u008e\u0001\u001a\u00030\u008a\u00018DX\u0084\u0084\u0002¢\u0006\u000f\n\u0005\b\u008b\u0001\u0010g\u001a\u0006\b\u008c\u0001\u0010\u008d\u0001R\u001e\u0010\u0091\u0001\u001a\u0002088BX\u0082\u0084\u0002¢\u0006\u000e\n\u0005\b\u008f\u0001\u0010g\u001a\u0005\b\u0090\u0001\u0010xR\u001e\u0010\u0094\u0001\u001a\u00020e8BX\u0082\u0084\u0002¢\u0006\u000e\n\u0005\b\u0092\u0001\u0010g\u001a\u0005\b\u0093\u0001\u0010iR\u001e\u0010\u0097\u0001\u001a\u00020k8BX\u0082\u0084\u0002¢\u0006\u000e\n\u0005\b\u0095\u0001\u0010g\u001a\u0005\b\u0096\u0001\u0010nR\u001e\u0010\u009a\u0001\u001a\u00020k8BX\u0082\u0084\u0002¢\u0006\u000e\n\u0005\b\u0098\u0001\u0010g\u001a\u0005\b\u0099\u0001\u0010nR\u001e\u0010\u009d\u0001\u001a\u00020e8BX\u0082\u0084\u0002¢\u0006\u000e\n\u0005\b\u009b\u0001\u0010g\u001a\u0005\b\u009c\u0001\u0010iR*\u0010\u009f\u0001\u001a\u00030\u009e\u00018\u0004@\u0004X\u0084.¢\u0006\u0018\n\u0006\b\u009f\u0001\u0010 \u0001\u001a\u0006\b¡\u0001\u0010¢\u0001\"\u0006\b£\u0001\u0010¤\u0001R*\u0010¦\u0001\u001a\u00030¥\u00018\u0004@\u0004X\u0084.¢\u0006\u0018\n\u0006\b¦\u0001\u0010§\u0001\u001a\u0006\b¨\u0001\u0010©\u0001\"\u0006\bª\u0001\u0010«\u0001R \u0010°\u0001\u001a\u00030¬\u00018DX\u0084\u0084\u0002¢\u0006\u000f\n\u0005\b\u00ad\u0001\u0010g\u001a\u0006\b®\u0001\u0010¯\u0001R\u001a\u0010²\u0001\u001a\u00030±\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b²\u0001\u0010³\u0001R,\u0010µ\u0001\u001a\u0005\u0018\u00010´\u00018\u0004@\u0004X\u0084\u000e¢\u0006\u0018\n\u0006\bµ\u0001\u0010¶\u0001\u001a\u0006\b·\u0001\u0010¸\u0001\"\u0006\b¹\u0001\u0010º\u0001R\u0019\u0010»\u0001\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b»\u0001\u0010¼\u0001R,\u0010¾\u0001\u001a\u0005\u0018\u00010½\u00018\u0004@\u0004X\u0084\u000e¢\u0006\u0018\n\u0006\b¾\u0001\u0010¿\u0001\u001a\u0006\bÀ\u0001\u0010Á\u0001\"\u0006\bÂ\u0001\u0010Ã\u0001R\u001b\u0010Ä\u0001\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÄ\u0001\u0010Å\u0001R\u001b\u0010Æ\u0001\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÆ\u0001\u0010Å\u0001R\u001b\u0010Ç\u0001\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÇ\u0001\u0010Å\u0001R+\u0010È\u0001\u001a\u0004\u0018\u00010\u001d8\u0004@\u0004X\u0084\u000e¢\u0006\u0018\n\u0006\bÈ\u0001\u0010É\u0001\u001a\u0006\bÊ\u0001\u0010Ë\u0001\"\u0006\bÌ\u0001\u0010Í\u0001R+\u0010Î\u0001\u001a\u0004\u0018\u00010\u001d8\u0004@\u0004X\u0084\u000e¢\u0006\u0018\n\u0006\bÎ\u0001\u0010É\u0001\u001a\u0006\bÏ\u0001\u0010Ë\u0001\"\u0006\bÐ\u0001\u0010Í\u0001R,\u0010Ò\u0001\u001a\u0005\u0018\u00010Ñ\u00018\u0004@\u0004X\u0084\u000e¢\u0006\u0018\n\u0006\bÒ\u0001\u0010Ó\u0001\u001a\u0006\bÔ\u0001\u0010Õ\u0001\"\u0006\bÖ\u0001\u0010×\u0001R$\u0010Ü\u0001\u001a\u00070Ø\u0001R\u00020\u00008BX\u0082\u0084\u0002¢\u0006\u000f\n\u0005\bÙ\u0001\u0010g\u001a\u0006\bÚ\u0001\u0010Û\u0001¨\u0006à\u0001"}, m86443d2 = {"Lcom/tmall/campus/messager/chat/BaseChatActivity;", "Lcom/tmall/campus/ui/base/BaseActivity;", "Landroid/view/View$OnClickListener;", "Lcom/tmall/campus/ui/adapter/loadState/leading/LeadingLoadStateAdapter$OnLeadingListener;", "Lcom/tmall/campus/messager/chat/ChatAdapter$OnMessageResendListener;", "Landroid/view/View$OnLayoutChangeListener;", "Lcom/tmall/campus/messager/chat/ChatAdapter$OnUserAvatarClickListener;", "Lcom/tmall/campus/messager/chat/ChatAdapter$OnImageClickListener;", "Lcom/tmall/campus/messager/chat/ChatAdapter$OnVideoClickListener;", "Lcom/tmall/campus/ui/adapter/BaseQuickAdapter$OnItemLongClickListener;", "Lcom/tmall/campus/messager/chat/bean/ChatMessageInfo;", "Lcom/tmall/campus/ui/adapter/BaseQuickAdapter$OnItemChildLongClickListener;", "Lcom/tmall/campus/messager/chat/ChatAdapter$OnFlowerThanksListener;", "", "initHeader", "()V", "initRecyclerView", "", ProtocolConst.KEY_HAS_MORE, "processLoadMoreHeaderState", "(Z)V", "initChatViewModel", "initSendPanel", "initConvDraft", "initPostMaySend", "updateUserSession", "updateViewModel", "loadFirstPage", "processStackFromEnd", "Lcom/tmall/campus/route/bean/ExtUserInfo;", "", "getActiveVipType", "(Lcom/tmall/campus/route/bean/ExtUserInfo;)Ljava/lang/String;", "addUserInfoHeader", "updateDraft", "registerSessionChangeListener", "unregisterSessionChangeListener", "Lkotlinx/coroutines/Job;", "updateUserRelatedUI", "()Lkotlinx/coroutines/Job;", "selfAvatar", "updateChatListAvatar", "(Ljava/lang/String;)V", "updateUserRelate", "clearUserHeader", "", "getLayoutId", "()I", WeexContainerFragment.KEY_INIT_DATA, "initView", "initOther", "getHeaderId", "startWork", "updateUserTitleBar", "getTrackPageName", "()Ljava/lang/String;", "Landroid/view/View;", "v", AtomString.ATOM_EXT_onClick, "(Landroid/view/View;)V", "onImageSelect", "onLoad", "message", "position", "onResend", "(Lcom/tmall/campus/messager/chat/bean/ChatMessageInfo;I)V", MessageID.onPause, MessageID.onDestroy, "Landroid/view/MotionEvent;", "ev", "dispatchTouchEvent", "(Landroid/view/MotionEvent;)Z", "event", "isShouldHideInput", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", "left", "top", "right", "bottom", "oldLeft", "oldTop", "oldRight", "oldBottom", "onLayoutChange", "(Landroid/view/View;IIIIIIII)V", "onAvatarClick", FileProvider.ATTR_PATH, "onImageClick", "onVideoClick", "Landroid/content/Intent;", CommonCode.Resolution.HAS_RESOLUTION_FROM_APK, "onNewIntent", "(Landroid/content/Intent;)V", "Lcom/tmall/campus/ui/adapter/BaseQuickAdapter;", "adapter", "view", "onLongClick", "(Lcom/tmall/campus/ui/adapter/BaseQuickAdapter;Landroid/view/View;I)Z", "onItemLongClick", "onFlowerThanksClick", "onBackPressed", "Landroid/widget/ImageView;", "backIv$delegate", "Lkotlin/Lazy;", "getBackIv", "()Landroid/widget/ImageView;", "backIv", "Landroid/widget/TextView;", "nickNameTv$delegate", "getNickNameTv", "()Landroid/widget/TextView;", "nickNameTv", "officialAuthIv$delegate", "getOfficialAuthIv", "officialAuthIv", "campusTv$delegate", "getCampusTv", "campusTv", "root$delegate", "getRoot", "()Landroid/view/View;", ProtocolConst.KEY_ROOT, "Landroidx/recyclerview/widget/RecyclerView;", "chatRv$delegate", "getChatRv", "()Landroidx/recyclerview/widget/RecyclerView;", "chatRv", "content$delegate", "getContent", "content", "Lcom/tmall/common/community/MessageEditText;", "messageEditText$delegate", "getMessageEditText", "()Lcom/tmall/common/community/MessageEditText;", "messageEditText", "tvNewMessage$delegate", "getTvNewMessage", "tvNewMessage", "Landroid/widget/FrameLayout;", "flTitle$delegate", "getFlTitle", "()Landroid/widget/FrameLayout;", "flTitle", "llPostCard$delegate", "getLlPostCard", "llPostCard", "ivPostImage$delegate", "getIvPostImage", "ivPostImage", "tvPostMessage$delegate", "getTvPostMessage", "tvPostMessage", "tvPostSend$delegate", "getTvPostSend", "tvPostSend", "ivPostClose$delegate", "getIvPostClose", "ivPostClose", "Lcom/tmall/campus/messager/chat/ChatAdapter;", "chatAdapter", "Lcom/tmall/campus/messager/chat/ChatAdapter;", "getChatAdapter", "()Lcom/tmall/campus/messager/chat/ChatAdapter;", "setChatAdapter", "(Lcom/tmall/campus/messager/chat/ChatAdapter;)V", "Lcom/tmall/campus/ui/adapter/QuickAdapterHelper;", "adapterHelper", "Lcom/tmall/campus/ui/adapter/QuickAdapterHelper;", "getAdapterHelper", "()Lcom/tmall/campus/ui/adapter/QuickAdapterHelper;", "setAdapterHelper", "(Lcom/tmall/campus/ui/adapter/QuickAdapterHelper;)V", "Lcom/tmall/campus/messager/chat/ChatViewModel;", "chatViewModel$delegate", "getChatViewModel", "()Lcom/tmall/campus/messager/chat/ChatViewModel;", "chatViewModel", "Landroidx/recyclerview/widget/LinearLayoutManager;", "linearLayoutManager", "Landroidx/recyclerview/widget/LinearLayoutManager;", "Lcom/tmall/campus/messager/chat/UserInfoAdapter;", "userHeaderAdapter", "Lcom/tmall/campus/messager/chat/UserInfoAdapter;", "getUserHeaderAdapter", "()Lcom/tmall/campus/messager/chat/UserInfoAdapter;", "setUserHeaderAdapter", "(Lcom/tmall/campus/messager/chat/UserInfoAdapter;)V", "isLoadFirstPage", "Z", "Lcom/alibaba/dingpaas/aim/AIMConversation;", "conv", "Lcom/alibaba/dingpaas/aim/AIMConversation;", "getConv", "()Lcom/alibaba/dingpaas/aim/AIMConversation;", "setConv", "(Lcom/alibaba/dingpaas/aim/AIMConversation;)V", ChannelProtocol.SessionId, "Ljava/lang/String;", "currentDraft", "currentMessage", "otherUserInfo", "Lcom/tmall/campus/route/bean/ExtUserInfo;", "getOtherUserInfo", "()Lcom/tmall/campus/route/bean/ExtUserInfo;", "setOtherUserInfo", "(Lcom/tmall/campus/route/bean/ExtUserInfo;)V", "selfUserInfo", "getSelfUserInfo", "setSelfUserInfo", "Lcom/tmall/campus/ui/bean/PostInfo;", "fromPostInfo", "Lcom/tmall/campus/ui/bean/PostInfo;", "getFromPostInfo", "()Lcom/tmall/campus/ui/bean/PostInfo;", "setFromPostInfo", "(Lcom/tmall/campus/ui/bean/PostInfo;)V", "Lcom/tmall/campus/messager/chat/BaseChatActivity$SessionChangeListener;", "sessionChangeListener$delegate", "getSessionChangeListener", "()Lcom/tmall/campus/messager/chat/BaseChatActivity$SessionChangeListener;", "sessionChangeListener", "<init>", "Companion", "SessionChangeListener", "biz_messager_release"}, m86444k = 1, m86445mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nBaseChatActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BaseChatActivity.kt\ncom/tmall/campus/messager/chat/BaseChatActivity\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,567:1\n1#2:568\n1549#3:569\n1620#3,3:570\n766#3:573\n857#3,2:574\n1549#3:576\n1620#3,3:577\n1549#3:580\n1620#3,3:581\n*S KotlinDebug\n*F\n+ 1 BaseChatActivity.kt\ncom/tmall/campus/messager/chat/BaseChatActivity\n*L\n356#1:569\n356#1:570,3\n448#1:573\n448#1:574,2\n448#1:576\n448#1:577,3\n495#1:580\n495#1:581,3\n*E\n"})
public abstract class BaseChatActivity extends BaseActivity implements View.OnClickListener, LeadingLoadStateAdapter.OnLeadingListener, ChatAdapter.OnMessageResendListener, View.OnLayoutChangeListener, ChatAdapter.OnUserAvatarClickListener, ChatAdapter.OnImageClickListener, ChatAdapter.OnVideoClickListener, BaseQuickAdapter.OnItemLongClickListener<ChatMessageInfo>, BaseQuickAdapter.OnItemChildLongClickListener<ChatMessageInfo>, ChatAdapter.OnFlowerThanksListener {
    public QuickAdapterHelper adapterHelper;
    public ChatAdapter chatAdapter;

    @Nullable
    public AIMConversation conv;

    @Nullable
    public String currentDraft;

    @Nullable
    public String currentMessage;

    @Nullable
    public PostInfo fromPostInfo;
    public LinearLayoutManager linearLayoutManager;

    @Nullable
    public ExtUserInfo otherUserInfo;

    @Nullable
    public ExtUserInfo selfUserInfo;

    @Nullable
    public String sessionId;

    @Nullable
    public UserInfoAdapter userHeaderAdapter;

    /* JADX INFO: renamed from: backIv$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy backIv = LazyKt__LazyJVMKt.lazy(new Function0<ImageView>() { // from class: com.tmall.campus.messager.chat.BaseChatActivity$backIv$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final ImageView invoke() {
            View viewFindViewById = this.this$0.findViewById(R$id.back_iv);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            return (ImageView) viewFindViewById;
        }
    });

    /* JADX INFO: renamed from: nickNameTv$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy nickNameTv = LazyKt__LazyJVMKt.lazy(new Function0<TextView>() { // from class: com.tmall.campus.messager.chat.BaseChatActivity$nickNameTv$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final TextView invoke() {
            View viewFindViewById = this.this$0.findViewById(R$id.nick_name_tv);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            return (TextView) viewFindViewById;
        }
    });

    /* JADX INFO: renamed from: officialAuthIv$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy officialAuthIv = LazyKt__LazyJVMKt.lazy(new Function0<ImageView>() { // from class: com.tmall.campus.messager.chat.BaseChatActivity$officialAuthIv$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final ImageView invoke() {
            View viewFindViewById = this.this$0.findViewById(R$id.iv_official_auth);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            return (ImageView) viewFindViewById;
        }
    });

    /* JADX INFO: renamed from: campusTv$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy campusTv = LazyKt__LazyJVMKt.lazy(new Function0<TextView>() { // from class: com.tmall.campus.messager.chat.BaseChatActivity$campusTv$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final TextView invoke() {
            View viewFindViewById = this.this$0.findViewById(R$id.campus_tv);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            return (TextView) viewFindViewById;
        }
    });

    /* JADX INFO: renamed from: root$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy root = LazyKt__LazyJVMKt.lazy(new Function0<View>() { // from class: com.tmall.campus.messager.chat.BaseChatActivity$root$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final View invoke() {
            View viewFindViewById = this.this$0.findViewById(R$id.root);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            return viewFindViewById;
        }
    });

    /* JADX INFO: renamed from: chatRv$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy chatRv = LazyKt__LazyJVMKt.lazy(new Function0<RecyclerView>() { // from class: com.tmall.campus.messager.chat.BaseChatActivity$chatRv$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final RecyclerView invoke() {
            View viewFindViewById = this.this$0.findViewById(R$id.chat_rv);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            return (RecyclerView) viewFindViewById;
        }
    });

    /* JADX INFO: renamed from: content$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy content = LazyKt__LazyJVMKt.lazy(new Function0<View>() { // from class: com.tmall.campus.messager.chat.BaseChatActivity$content$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final View invoke() {
            View viewFindViewById = this.this$0.findViewById(R$id.content);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            return viewFindViewById;
        }
    });

    /* JADX INFO: renamed from: messageEditText$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy messageEditText = LazyKt__LazyJVMKt.lazy(new Function0<MessageEditText>() { // from class: com.tmall.campus.messager.chat.BaseChatActivity$messageEditText$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final MessageEditText invoke() {
            View viewFindViewById = this.this$0.findViewById(R$id.et_message);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            return (MessageEditText) viewFindViewById;
        }
    });

    /* JADX INFO: renamed from: tvNewMessage$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy tvNewMessage = LazyKt__LazyJVMKt.lazy(new Function0<TextView>() { // from class: com.tmall.campus.messager.chat.BaseChatActivity$tvNewMessage$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final TextView invoke() {
            View viewFindViewById = this.this$0.findViewById(R$id.tv_new_message);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            return (TextView) viewFindViewById;
        }
    });

    /* JADX INFO: renamed from: flTitle$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy flTitle = LazyKt__LazyJVMKt.lazy(new Function0<FrameLayout>() { // from class: com.tmall.campus.messager.chat.BaseChatActivity$flTitle$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final FrameLayout invoke() {
            View viewFindViewById = this.this$0.findViewById(R$id.cl_title);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            return (FrameLayout) viewFindViewById;
        }
    });

    /* JADX INFO: renamed from: llPostCard$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy llPostCard = LazyKt__LazyJVMKt.lazy(new Function0<View>() { // from class: com.tmall.campus.messager.chat.BaseChatActivity$llPostCard$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final View invoke() {
            View viewFindViewById = this.this$0.findViewById(R$id.ll_root);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            return viewFindViewById;
        }
    });

    /* JADX INFO: renamed from: ivPostImage$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy ivPostImage = LazyKt__LazyJVMKt.lazy(new Function0<ImageView>() { // from class: com.tmall.campus.messager.chat.BaseChatActivity$ivPostImage$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final ImageView invoke() {
            View viewFindViewById = this.this$0.findViewById(R$id.iv_image);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            return (ImageView) viewFindViewById;
        }
    });

    /* JADX INFO: renamed from: tvPostMessage$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy tvPostMessage = LazyKt__LazyJVMKt.lazy(new Function0<TextView>() { // from class: com.tmall.campus.messager.chat.BaseChatActivity$tvPostMessage$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final TextView invoke() {
            View viewFindViewById = this.this$0.findViewById(R$id.tv_message);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            return (TextView) viewFindViewById;
        }
    });

    /* JADX INFO: renamed from: tvPostSend$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy tvPostSend = LazyKt__LazyJVMKt.lazy(new Function0<TextView>() { // from class: com.tmall.campus.messager.chat.BaseChatActivity$tvPostSend$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final TextView invoke() {
            View viewFindViewById = this.this$0.findViewById(R$id.tv_send);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            return (TextView) viewFindViewById;
        }
    });

    /* JADX INFO: renamed from: ivPostClose$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy ivPostClose = LazyKt__LazyJVMKt.lazy(new Function0<ImageView>() { // from class: com.tmall.campus.messager.chat.BaseChatActivity$ivPostClose$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final ImageView invoke() {
            View viewFindViewById = this.this$0.findViewById(R$id.iv_post_close);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            return (ImageView) viewFindViewById;
        }
    });

    /* JADX INFO: renamed from: chatViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy chatViewModel = LazyKt__LazyJVMKt.lazy(new Function0<ChatViewModel>() { // from class: com.tmall.campus.messager.chat.BaseChatActivity$chatViewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final ChatViewModel invoke() {
            return (ChatViewModel) new ViewModelProvider(this.this$0).get(ChatViewModel.class);
        }
    });
    public boolean isLoadFirstPage = true;

    /* JADX INFO: renamed from: sessionChangeListener$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy sessionChangeListener = LazyKt__LazyJVMKt.lazy(new Function0<SessionChangeListener>() { // from class: com.tmall.campus.messager.chat.BaseChatActivity$sessionChangeListener$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final BaseChatActivity.SessionChangeListener invoke() {
            return this.this$0.new SessionChangeListener();
        }
    });

    public abstract int getHeaderId();

    @Override // com.tmall.campus.p1499ui.base.IPageTracker
    @NotNull
    public abstract String getTrackPageName();

    public abstract void initOther();

    @Override // com.tmall.campus.ui.adapter.loadState.leading.LeadingLoadStateAdapter.OnLeadingListener
    public boolean isAllowLoading() {
        return LeadingLoadStateAdapter.OnLeadingListener.DefaultImpls.isAllowLoading(this);
    }

    public final ImageView getBackIv() {
        return (ImageView) this.backIv.getValue();
    }

    public final TextView getNickNameTv() {
        return (TextView) this.nickNameTv.getValue();
    }

    public final ImageView getOfficialAuthIv() {
        return (ImageView) this.officialAuthIv.getValue();
    }

    public final TextView getCampusTv() {
        return (TextView) this.campusTv.getValue();
    }

    @NotNull
    public final View getRoot() {
        return (View) this.root.getValue();
    }

    @NotNull
    public final RecyclerView getChatRv() {
        return (RecyclerView) this.chatRv.getValue();
    }

    @NotNull
    public final View getContent() {
        return (View) this.content.getValue();
    }

    @NotNull
    public final MessageEditText getMessageEditText() {
        return (MessageEditText) this.messageEditText.getValue();
    }

    @NotNull
    public final TextView getTvNewMessage() {
        return (TextView) this.tvNewMessage.getValue();
    }

    @NotNull
    public final FrameLayout getFlTitle() {
        return (FrameLayout) this.flTitle.getValue();
    }

    public final View getLlPostCard() {
        return (View) this.llPostCard.getValue();
    }

    public final ImageView getIvPostImage() {
        return (ImageView) this.ivPostImage.getValue();
    }

    public final TextView getTvPostMessage() {
        return (TextView) this.tvPostMessage.getValue();
    }

    public final TextView getTvPostSend() {
        return (TextView) this.tvPostSend.getValue();
    }

    public final ImageView getIvPostClose() {
        return (ImageView) this.ivPostClose.getValue();
    }

    @NotNull
    public final ChatAdapter getChatAdapter() {
        ChatAdapter chatAdapter = this.chatAdapter;
        if (chatAdapter != null) {
            return chatAdapter;
        }
        Intrinsics.throwUninitializedPropertyAccessException("chatAdapter");
        return null;
    }

    public final void setChatAdapter(@NotNull ChatAdapter chatAdapter) {
        Intrinsics.checkNotNullParameter(chatAdapter, "<set-?>");
        this.chatAdapter = chatAdapter;
    }

    @NotNull
    public final QuickAdapterHelper getAdapterHelper() {
        QuickAdapterHelper quickAdapterHelper = this.adapterHelper;
        if (quickAdapterHelper != null) {
            return quickAdapterHelper;
        }
        Intrinsics.throwUninitializedPropertyAccessException("adapterHelper");
        return null;
    }

    public final void setAdapterHelper(@NotNull QuickAdapterHelper quickAdapterHelper) {
        Intrinsics.checkNotNullParameter(quickAdapterHelper, "<set-?>");
        this.adapterHelper = quickAdapterHelper;
    }

    @NotNull
    public final ChatViewModel getChatViewModel() {
        return (ChatViewModel) this.chatViewModel.getValue();
    }

    @Nullable
    public final UserInfoAdapter getUserHeaderAdapter() {
        return this.userHeaderAdapter;
    }

    public final void setUserHeaderAdapter(@Nullable UserInfoAdapter userInfoAdapter) {
        this.userHeaderAdapter = userInfoAdapter;
    }

    @Nullable
    public final AIMConversation getConv() {
        return this.conv;
    }

    public final void setConv(@Nullable AIMConversation aIMConversation) {
        this.conv = aIMConversation;
    }

    @Nullable
    public final ExtUserInfo getOtherUserInfo() {
        return this.otherUserInfo;
    }

    public final void setOtherUserInfo(@Nullable ExtUserInfo extUserInfo) {
        this.otherUserInfo = extUserInfo;
    }

    @Nullable
    public final ExtUserInfo getSelfUserInfo() {
        return this.selfUserInfo;
    }

    public final void setSelfUserInfo(@Nullable ExtUserInfo extUserInfo) {
        this.selfUserInfo = extUserInfo;
    }

    public final SessionChangeListener getSessionChangeListener() {
        return (SessionChangeListener) this.sessionChangeListener.getValue();
    }

    @Override // com.tmall.campus.p1499ui.base.BaseActivity
    public int getLayoutId() {
        return R$layout.activity_chat;
    }

    @Override // com.tmall.campus.p1499ui.base.BaseActivity
    public void initData() {
        super.initData();
        Serializable serializableExtra = getIntent().getSerializableExtra("session");
        AIMConversation aIMConversation = serializableExtra instanceof AIMConversation ? (AIMConversation) serializableExtra : null;
        this.conv = aIMConversation;
        this.sessionId = aIMConversation != null ? aIMConversation.cid : null;
        this.currentDraft = getIntent().getStringExtra("draft");
        this.currentMessage = getIntent().getStringExtra("message");
        Serializable serializableExtra2 = getIntent().getSerializableExtra("other");
        this.otherUserInfo = serializableExtra2 instanceof ExtUserInfo ? (ExtUserInfo) serializableExtra2 : null;
        Serializable serializableExtra3 = getIntent().getSerializableExtra("self");
        this.selfUserInfo = serializableExtra3 instanceof ExtUserInfo ? (ExtUserInfo) serializableExtra3 : null;
        Serializable serializableExtra4 = getIntent().getSerializableExtra("postInfo");
        this.fromPostInfo = serializableExtra4 instanceof PostInfo ? (PostInfo) serializableExtra4 : null;
        this.isLoadFirstPage = true;
        if (this.conv == null) {
            MessagerTracker.INSTANCE.trackMessage(false, "AIMConversation is null");
        }
    }

    @Override // com.tmall.campus.p1499ui.base.BaseActivity
    public void initView() {
        super.initView();
        initHeader();
        updateUserTitleBar();
        initRecyclerView();
        initSendPanel();
        initChatViewModel();
        initPostMaySend();
        initOther();
    }

    private final void initHeader() {
        getLayoutInflater().inflate(getHeaderId(), (ViewGroup) getFlTitle(), true);
        getBackIv().setOnClickListener(this);
    }

    public final void initChatViewModel() {
        getChatViewModel().bindAdapter(getChatAdapter());
        MutableLiveData<Boolean> hasMoreLiveData = getChatViewModel().getHasMoreLiveData();
        final Function1<Boolean, Unit> function1 = new Function1<Boolean, Unit>() { // from class: com.tmall.campus.messager.chat.BaseChatActivity.initChatViewModel.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                invoke2(bool);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Boolean bool) {
                BaseChatActivity baseChatActivity = BaseChatActivity.this;
                Intrinsics.checkNotNull(bool);
                baseChatActivity.processStackFromEnd(bool.booleanValue());
                BaseChatActivity.this.processLoadMoreHeaderState(bool.booleanValue());
            }
        };
        hasMoreLiveData.observe(this, new Observer() { // from class: com.tmall.campus.messager.chat.BaseChatActivity$$ExternalSyntheticLambda2
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                BaseChatActivity.initChatViewModel$lambda$0(function1, obj);
            }
        });
        getChatViewModel().registerMessageListeners();
        registerSessionChangeListener();
    }

    public static final void initChatViewModel$lambda$0(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final void initRecyclerView() {
        setChatAdapter(new ChatAdapter());
        this.linearLayoutManager = new LinearLayoutManager(this);
        RecyclerView chatRv = getChatRv();
        LinearLayoutManager linearLayoutManager = this.linearLayoutManager;
        if (linearLayoutManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("linearLayoutManager");
            linearLayoutManager = null;
        }
        chatRv.setLayoutManager(linearLayoutManager);
        setAdapterHelper(new QuickAdapterHelper.Builder(getChatAdapter()).setLeadingLoadStateAdapter(this).build());
        getChatRv().setAdapter(getAdapterHelper().getMAdapter());
        getChatRv().addOnLayoutChangeListener(this);
        getChatAdapter().setResendListener(this);
        getChatAdapter().setUserAvatarClickListener(this);
        getChatAdapter().setImageClickListener(this);
        getChatAdapter().setVideoClickListener(this);
        getChatAdapter().setFlowerThanksListener(this);
        getChatAdapter().setOnItemLongClickListener(this);
        getChatAdapter().addOnItemChildLongClickListener(R$id.content_iv, this);
        getChatAdapter().setConv(this.conv);
    }

    public final void initSendPanel() {
        getMessageEditText().setOnSendClick(new Function1<String, Unit>() { // from class: com.tmall.campus.messager.chat.BaseChatActivity.initSendPanel.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(String str) {
                invoke2(str);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull String it) {
                Intrinsics.checkNotNullParameter(it, "it");
                ChatViewModel chatViewModel = BaseChatActivity.this.getChatViewModel();
                FragmentManager supportFragmentManager = BaseChatActivity.this.getSupportFragmentManager();
                Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
                chatViewModel.sendTextMessage(it, supportFragmentManager);
                Logger.viewClick$default(Logger.INSTANCE, BaseChatActivity.this.getTrackPageName(), BlockEnum.MESSAGE_SEND_TEXT.getBlock(), null, 4, null);
            }
        });
        getMessageEditText().setOnImageClick(new Function0<Unit>() { // from class: com.tmall.campus.messager.chat.BaseChatActivity.initSendPanel.2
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
                BaseChatActivity.this.onImageSelect();
            }
        });
        getMessageEditText().setOnAudioSend(new Function2<String, Long, Unit>() { // from class: com.tmall.campus.messager.chat.BaseChatActivity.initSendPanel.3
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: invoke */
            public /* bridge */ /* synthetic */ Unit mo86887invoke(String str, Long l) {
                invoke(str, l.longValue());
                return Unit.INSTANCE;
            }

            public final void invoke(@NotNull String filePath, long j) {
                Intrinsics.checkNotNullParameter(filePath, "filePath");
                ChatViewModel chatViewModel = BaseChatActivity.this.getChatViewModel();
                FragmentManager supportFragmentManager = BaseChatActivity.this.getSupportFragmentManager();
                Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
                chatViewModel.sendAudioMessage(filePath, j, supportFragmentManager);
                Logger.viewClick$default(Logger.INSTANCE, BaseChatActivity.this.getTrackPageName(), BlockEnum.MESSAGE_SEND_AUDIO.getBlock(), null, 4, null);
            }
        });
        getMessageEditText().setOutContentView(getContent());
        initConvDraft();
    }

    public final void initConvDraft() {
        String str = this.currentDraft;
        if (str != null) {
            if (str.length() <= 0) {
                str = null;
            }
            if (str != null) {
                MessageEditTextKt.setExpressionText(getMessageEditText(), str);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void initPostMaySend() {
        String str;
        String string;
        PostInfo.MediaInfo mediaInfo;
        String imgUrl;
        final PostInfo postInfo = this.fromPostInfo;
        if (postInfo != null) {
            ViewExtensionsKt.visible(getLlPostCard());
            List<PostInfo.MediaInfo> mediaList = postInfo.getMediaList();
            if (mediaList == null || (mediaInfo = (PostInfo.MediaInfo) CollectionsKt___CollectionsKt.firstOrNull((List) mediaList)) == null || (imgUrl = mediaInfo.getImgUrl()) == null) {
                List<String> resizeImages = postInfo.getResizeImages();
                str = resizeImages != null ? (String) CollectionsKt___CollectionsKt.firstOrNull((List) resizeImages) : null;
            } else {
                str = imgUrl;
            }
            if (str != 0) {
                ImageViewExtensionsKt.load(getIvPostImage(), str, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 2) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 4) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 8) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 16) != 0 ? false : false, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 32) == 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 64) != 0 ? null : null, (RequestListener<Drawable>) ((MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 128) == 0 ? null : null));
            }
            if (Intrinsics.areEqual(postInfo.isVoicePost(), Boolean.TRUE) || postInfo.getAudioMediaInfo() != null) {
                StringBuilder sb = new StringBuilder();
                String content = postInfo.getContent();
                if (content == null) {
                    content = "";
                }
                sb.append(content);
                sb.append(getString(R$string.session_voice_text));
                string = sb.toString();
            } else {
                string = postInfo.getContent();
            }
            ExpressionManagerKt.setExpressionText(getTvPostMessage(), string);
            ViewExtensionsKt.setOnThrottleClickListener(getTvPostSend(), new Function0<Unit>() { // from class: com.tmall.campus.messager.chat.BaseChatActivity$initPostMaySend$1$2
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
                    ChatViewModel chatViewModel = this.this$0.getChatViewModel();
                    PostInfo postInfo2 = postInfo;
                    FragmentManager supportFragmentManager = this.this$0.getSupportFragmentManager();
                    Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
                    chatViewModel.sendPostToChat(postInfo2, supportFragmentManager);
                    ViewExtensionsKt.gone(this.this$0.getLlPostCard());
                    Logger.viewClick$default(Logger.INSTANCE, "Page_chat", BlockEnum.MESSAGE_SEND_POST.getBlock(), null, 4, null);
                }
            });
            getIvPostClose().setOnClickListener(new View.OnClickListener() { // from class: com.tmall.campus.messager.chat.BaseChatActivity$$ExternalSyntheticLambda1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    BaseChatActivity.initPostMaySend$lambda$5$lambda$4(this.f$0, view);
                }
            });
            obj = Unit.INSTANCE;
        }
        if (obj == null) {
            ViewExtensionsKt.gone(getLlPostCard());
        }
    }

    public static final void initPostMaySend$lambda$5$lambda$4(BaseChatActivity this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        ViewExtensionsKt.gone(this$0.getLlPostCard());
    }

    @Override // com.tmall.campus.p1499ui.base.BaseActivity
    public void startWork() {
        super.startWork();
        updateViewModel();
        loadFirstPage();
        updateUserSession();
    }

    public final void updateUserSession() {
        getChatViewModel().updateUserSession(this.sessionId);
    }

    public final void updateViewModel() {
        getChatViewModel().bindSession(this.conv);
        getChatViewModel().updateUserExt(this.selfUserInfo, this.otherUserInfo);
        boolean boolConfig = ConfigUtils.readBoolConfig("im_use_local_user_info", false);
        getChatViewModel().setUseLocalUserAvatar(boolConfig);
        if (boolConfig) {
            LiveData<UserInfo> userLiveData = UserCenter.INSTANCE.getUserLiveData();
            final Function1<UserInfo, Unit> function1 = new Function1<UserInfo, Unit>() { // from class: com.tmall.campus.messager.chat.BaseChatActivity.updateViewModel.1
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(UserInfo userInfo) {
                    invoke2(userInfo);
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(@Nullable UserInfo userInfo) {
                    BaseChatActivity.this.updateChatListAvatar(userInfo != null ? userInfo.getAvatarUrl() : null);
                }
            };
            userLiveData.observe(this, new Observer() { // from class: com.tmall.campus.messager.chat.BaseChatActivity$$ExternalSyntheticLambda0
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    BaseChatActivity.updateViewModel$lambda$6(function1, obj);
                }
            });
        }
    }

    public static final void updateViewModel$lambda$6(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public final void loadFirstPage() {
        getChatViewModel().loadFirstPage();
    }

    public final void processStackFromEnd(boolean hasMore) {
        if (this.isLoadFirstPage) {
            this.isLoadFirstPage = false;
            LinearLayoutManager linearLayoutManager = this.linearLayoutManager;
            if (linearLayoutManager == null) {
                Intrinsics.throwUninitializedPropertyAccessException("linearLayoutManager");
                linearLayoutManager = null;
            }
            linearLayoutManager.setStackFromEnd(hasMore);
            String str = this.currentMessage;
            if (str != null) {
                if (str.length() <= 0) {
                    str = null;
                }
                if (str != null) {
                    CoroutineExtensionsKt.launch$default((AppCompatActivity) this, (CoroutineContext) null, (CoroutineStart) null, (Function2) new BaseChatActivity$processStackFromEnd$2$1(this, str, null), 3, (Object) null);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void processLoadMoreHeaderState(boolean hasMore) {
        if (!hasMore) {
            addUserInfoHeader();
            getAdapterHelper().setLeadingLoadState(LoadState.None.INSTANCE);
        } else {
            getAdapterHelper().setLeadingLoadState(new LoadState.NotLoading(false));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0024  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x004c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void updateUserTitleBar() {
        ExtUserInfo extUserInfo = this.otherUserInfo;
        if (extUserInfo != null) {
            String nickname = extUserInfo.getNickname();
            if (nickname == null) {
                ViewExtensionsKt.gone(getNickNameTv());
                Unit unit = Unit.INSTANCE;
            } else {
                if (nickname.length() <= 0) {
                    nickname = null;
                }
                if (nickname != null) {
                    getNickNameTv().setText(nickname);
                    ViewExtensionsKt.visible(getNickNameTv());
                }
            }
            String campus = extUserInfo.getCampus();
            if (campus == null) {
                ViewExtensionsKt.gone(getCampusTv());
                Unit unit2 = Unit.INSTANCE;
            } else {
                if (campus.length() <= 0) {
                    campus = null;
                }
                if (campus != null) {
                    getCampusTv().setText(campus);
                    ViewExtensionsKt.visible(getCampusTv());
                }
            }
            String activeVipType = getActiveVipType(extUserInfo);
            if (extUserInfo.isSocial()) {
                getNickNameTv().getPaint().setShader(null);
                getNickNameTv().setTextColor(-15132391);
                ViewExtensionsKt.visible(getOfficialAuthIv());
                SocialAuthMarkUtil.setImageConfig$default(SocialAuthMarkUtil.INSTANCE, getOfficialAuthIv(), extUserInfo.getSocialAuthType(), false, 4, null);
                return;
            }
            if (Intrinsics.areEqual(activeVipType, "PREMIUM")) {
                TextViewExtensionsKt.applyVipNicknameStyle(getNickNameTv(), activeVipType);
                ViewExtensionsKt.visible(getOfficialAuthIv());
                SocialAuthMarkUtil.setImageConfig$default(SocialAuthMarkUtil.INSTANCE, getOfficialAuthIv(), "PAID_SVIP", false, 4, null);
            } else if (Intrinsics.areEqual(activeVipType, "BASIC")) {
                TextViewExtensionsKt.applyVipNicknameStyle(getNickNameTv(), activeVipType);
                ViewExtensionsKt.visible(getOfficialAuthIv());
                SocialAuthMarkUtil.setImageConfig$default(SocialAuthMarkUtil.INSTANCE, getOfficialAuthIv(), "PAID_VIP", false, 4, null);
            } else {
                TextViewExtensionsKt.applyVipNicknameStyle(getNickNameTv(), null);
                ViewExtensionsKt.gone(getOfficialAuthIv());
            }
        }
    }

    public final String getActiveVipType(ExtUserInfo extUserInfo) {
        Long expireAt;
        VipInfo vipInfo = extUserInfo.getVipInfo();
        if (vipInfo == null || (expireAt = vipInfo.getExpireAt()) == null || expireAt.longValue() < System.currentTimeMillis()) {
            return null;
        }
        return vipInfo.getVipType();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(@Nullable View v) {
        if (Intrinsics.areEqual(v, getBackIv())) {
            finish();
        }
    }

    public void onImageSelect() {
        PhotoSelector.INSTANCE.openCameraAndGallery(this, (MediaPlayer.MEDIA_PLAYER_OPTION_RENDER_STALL_500 & 2) != 0 ? 3 : 9, (MediaPlayer.MEDIA_PLAYER_OPTION_RENDER_STALL_500 & 4) != 0 ? false : false, (MediaPlayer.MEDIA_PLAYER_OPTION_RENDER_STALL_500 & 8) == 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_OPTION_RENDER_STALL_500 & 16) != 0 ? 30 : 0, (MediaPlayer.MEDIA_PLAYER_OPTION_RENDER_STALL_500 & 32) != 0 ? 314572800L : 0L, (MediaPlayer.MEDIA_PLAYER_OPTION_RENDER_STALL_500 & 64) != 0, (MediaPlayer.MEDIA_PLAYER_OPTION_RENDER_STALL_500 & 128) != 0 ? null : getString(R$string.chat_camera_storage_permission_content), (MediaPlayer.MEDIA_PLAYER_OPTION_RENDER_STALL_500 & 256) != 0 ? null : PermissionScene.CHAT_SEND_IMAGE, (MediaPlayer.MEDIA_PLAYER_OPTION_RENDER_STALL_500 & 512) == 0 ? new PhotoSelector.OnSelectResultListener() { // from class: com.tmall.campus.messager.chat.BaseChatActivity.onImageSelect.1
            @Override // com.tmall.campus.photoselector.PhotoSelector.OnSelectResultListener
            public void onCancel() {
            }

            @Override // com.tmall.campus.photoselector.PhotoSelector.OnSelectResultListener
            public void onResult(@NotNull List<? extends LocalMedia> result) {
                Intrinsics.checkNotNullParameter(result, "result");
                ChatViewModel chatViewModel = BaseChatActivity.this.getChatViewModel();
                FragmentManager supportFragmentManager = BaseChatActivity.this.getSupportFragmentManager();
                Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
                chatViewModel.sendImageMessage(result, supportFragmentManager);
            }
        } : null);
        Logger.viewClick$default(Logger.INSTANCE, getTrackPageName(), BlockEnum.MESSAGE_SEND_PIC.getBlock(), null, 4, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0063  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void addUserInfoHeader() {
        ArrayList arrayList;
        List list;
        List<String> labels;
        Set setIntersect;
        ExtUserInfo extUserInfo = this.otherUserInfo;
        if (extUserInfo != null) {
            List<String> labels2 = extUserInfo.getLabels();
            if (labels2 == null) {
                arrayList = null;
            } else {
                ExtUserInfo extUserInfo2 = this.selfUserInfo;
                if (extUserInfo2 == null || (labels = extUserInfo2.getLabels()) == null) {
                    list = null;
                    if (list == null) {
                        List<String> list2 = list;
                        arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
                        for (String str : list2) {
                            if (str == null) {
                                str = "";
                            }
                            arrayList.add(str);
                        }
                    }
                } else {
                    if (!(!labels.isEmpty())) {
                        labels = null;
                    }
                    if (labels != null && (setIntersect = CollectionsKt___CollectionsKt.intersect(labels, CollectionsKt___CollectionsKt.toSet(labels2))) != null) {
                        list = CollectionsKt___CollectionsKt.toList(setIntersect);
                    }
                    if (list == null) {
                    }
                }
            }
            UserInfoAdapter userInfoAdapter = this.userHeaderAdapter;
            if (userInfoAdapter != null) {
                userInfoAdapter.setCommonLabelList(arrayList);
            }
            UserInfoAdapter userInfoAdapter2 = this.userHeaderAdapter;
            if (userInfoAdapter2 != null) {
                userInfoAdapter2.setItem(extUserInfo, null);
            }
            UserInfoAdapter userInfoAdapter3 = this.userHeaderAdapter;
            if (userInfoAdapter3 != null) {
                getAdapterHelper().addBeforeAdapter(userInfoAdapter3);
            }
        }
    }

    @Override // com.tmall.campus.ui.adapter.loadState.leading.LeadingLoadStateAdapter.OnLeadingListener
    public void onLoad() {
        getChatViewModel().loadMore();
    }

    public final void updateDraft() {
        String str;
        String strValueOf = String.valueOf(getMessageEditText().getText());
        if (strValueOf.length() > 0 && !Intrinsics.areEqual(strValueOf, this.currentDraft)) {
            getChatViewModel().updateDraft$biz_messager_release(strValueOf);
        } else {
            if (strValueOf.length() != 0 || (str = this.currentDraft) == null || str.length() == 0) {
                return;
            }
            getChatViewModel().updateDraft$biz_messager_release(strValueOf);
        }
    }

    @Override // com.tmall.campus.messager.chat.ChatAdapter.OnMessageResendListener
    public void onResend(@NotNull final ChatMessageInfo message, int position) {
        Intrinsics.checkNotNullParameter(message, "message");
        ConfirmDialog onDismissListener = ConfirmDialog.INSTANCE.create(getString(R$string.message_resend_title), getString(R$string.message_resend_content), getString(com.tmall.campus.p1499ui.R$string.confirm), getString(R$string.cancel)).setOnDismissListener(new Function1<Boolean, Unit>() { // from class: com.tmall.campus.messager.chat.BaseChatActivity.onResend.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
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
                    ChatViewModel chatViewModel = BaseChatActivity.this.getChatViewModel();
                    ChatMessageInfo chatMessageInfo = message;
                    FragmentManager supportFragmentManager = BaseChatActivity.this.getSupportFragmentManager();
                    Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
                    chatViewModel.resendMessage(chatMessageInfo, supportFragmentManager);
                    Logger.viewClick$default(Logger.INSTANCE, BaseChatActivity.this.getTrackPageName(), BlockEnum.CHAT_PAGE_RESEND.getBlock(), null, 4, null);
                }
            }
        });
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        onDismissListener.show(supportFragmentManager, "confirm");
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        getChatAdapter().stopAudioPlayback();
        if (isFinishing()) {
            updateDraft();
            unregisterSessionChangeListener();
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        getChatAdapter().releaseAudioPlayer();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(@Nullable MotionEvent ev) {
        if (ev != null && ev.getAction() == 0) {
            View currentFocus = getCurrentFocus();
            if (isShouldHideInput(currentFocus, ev)) {
                Object systemService = getSystemService("input_method");
                Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
                ((InputMethodManager) systemService).hideSoftInputFromWindow(currentFocus != null ? currentFocus.getWindowToken() : null, 0);
                getMessageEditText().clearFocus();
            }
        }
        return super.dispatchTouchEvent(ev);
    }

    public boolean isShouldHideInput(@Nullable View v, @NotNull MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        return !ViewPositionUtils.INSTANCE.isClickInView(getMessageEditText(), event);
    }

    public static final void onLayoutChange$lambda$20(BaseChatActivity this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        RecyclerViewExtensionsKt.scrollToBottom(this$0.getChatRv());
    }

    @Override // android.view.View.OnLayoutChangeListener
    public void onLayoutChange(@Nullable View v, int left, int top2, int right, int bottom, int oldLeft, int oldTop, int oldRight, int oldBottom) {
        if (bottom < oldBottom) {
            getChatRv().postDelayed(new Runnable() { // from class: com.tmall.campus.messager.chat.BaseChatActivity$$ExternalSyntheticLambda3
                @Override // java.lang.Runnable
                public final void run() {
                    BaseChatActivity.onLayoutChange$lambda$20(this.f$0);
                }
            }, 50L);
        }
    }

    @Override // com.tmall.campus.messager.chat.ChatAdapter.OnUserAvatarClickListener
    public void onAvatarClick(@NotNull ChatMessageInfo message, int position) {
        Intrinsics.checkNotNullParameter(message, "message");
        if (message.isAIThinkingMessage() || message.isAIReplyMessage()) {
            return;
        }
        try {
            message.isAIThinkingMessage();
            ((Request) ((Request) DRouter.build("/user/profile").putExtra("uid", DecryptUtil.INSTANCE.encryptUserId(message.getOrigin().sender.uid))).putExtra("postScene", "CHAT")).start(this);
        } catch (Exception unused) {
            String string = getString(com.tmall.campus.p1499ui.R$string.common_server_error_toast);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            ToastUtils.showToast$default(string, 0, 2, null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x005b  */
    @Override // com.tmall.campus.messager.chat.ChatAdapter.OnImageClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onImageClick(@NotNull String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        List<ChatMessageInfo> items = getChatAdapter().getItems();
        ArrayList<ChatMessageInfo> arrayList = new ArrayList();
        for (Object obj : items) {
            if (((ChatMessageInfo) obj).isImageMessage()) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        for (ChatMessageInfo chatMessageInfo : arrayList) {
            String imageLocal = chatMessageInfo.getImageLocal();
            if (imageLocal == null) {
                GlideUrl imageThumb = chatMessageInfo.getImageThumb();
                String stringUrl = imageThumb != null ? imageThumb.toStringUrl() : null;
                imageLocal = stringUrl == null ? "" : stringUrl;
            } else {
                if (imageLocal.length() <= 0) {
                    imageLocal = null;
                }
                if (imageLocal == null) {
                }
            }
            arrayList2.add(imageLocal);
        }
        if (arrayList2.isEmpty()) {
            return;
        }
        PhotoPreviewUtil.previewPicture$default(PhotoPreviewUtil.INSTANCE, this, Math.max(arrayList2.indexOf(path), 0), arrayList2, false, null, 16, null);
    }

    @Override // com.tmall.campus.messager.chat.ChatAdapter.OnVideoClickListener
    public void onVideoClick(@NotNull String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        PhotoPreviewUtil.INSTANCE.previewVideo(this, path, false);
    }

    public final void registerSessionChangeListener() {
        AIMConvService sessionConvService = DingPaaS.INSTANCE.getSessionConvService();
        if (sessionConvService == null) {
            return;
        }
        sessionConvService.addConvChangeListener(getSessionChangeListener());
    }

    public final void unregisterSessionChangeListener() {
        AIMConvService sessionConvService = DingPaaS.INSTANCE.getSessionConvService();
        if (sessionConvService == null) {
            return;
        }
        sessionConvService.removeConvChangeListener(getSessionChangeListener());
    }

    /* JADX INFO: compiled from: BaseChatActivity.kt */
    @Metadata(m86442d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J$\u0010\u0003\u001a\u00020\u00042\u001a\u0010\u0005\u001a\u0016\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006j\n\u0012\u0004\u0012\u00020\u0007\u0018\u0001`\bH\u0016¨\u0006\t"}, m86443d2 = {"Lcom/tmall/campus/messager/chat/BaseChatActivity$SessionChangeListener;", "Lcom/tmall/campus/messager/session/SimpleConvChangeListener;", "(Lcom/tmall/campus/messager/chat/BaseChatActivity;)V", "onConvExtensionChanged", "", "list", "Ljava/util/ArrayList;", "Lcom/alibaba/dingpaas/aim/AIMConversation;", "Lkotlin/collections/ArrayList;", "biz_messager_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    @SourceDebugExtension({"SMAP\nBaseChatActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BaseChatActivity.kt\ncom/tmall/campus/messager/chat/BaseChatActivity$SessionChangeListener\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,567:1\n1#2:568\n*E\n"})
    public final class SessionChangeListener extends SimpleConvChangeListener {
        public SessionChangeListener() {
        }

        @Override // com.tmall.campus.messager.session.SimpleConvChangeListener, com.alibaba.dingpaas.aim.AIMConvChangeListener
        public void onConvExtensionChanged(@Nullable ArrayList<AIMConversation> list) {
            Object next;
            if (list != null) {
                BaseChatActivity baseChatActivity = BaseChatActivity.this;
                Iterator<T> it = list.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    } else {
                        next = it.next();
                        if (Intrinsics.areEqual(((AIMConversation) next).cid, baseChatActivity.sessionId)) {
                            break;
                        }
                    }
                }
                AIMConversation aIMConversation = (AIMConversation) next;
                if (aIMConversation == null) {
                    return;
                }
                SessionUtils sessionUtils = SessionUtils.INSTANCE;
                ExtUserInfo otherInfo = sessionUtils.getOtherInfo(aIMConversation);
                BaseChatActivity.this.setSelfUserInfo(sessionUtils.getSelfInfo(aIMConversation));
                BaseChatActivity.this.setOtherUserInfo(otherInfo);
                BaseChatActivity.this.updateUserRelatedUI();
                BaseChatActivity.this.setConv(aIMConversation);
                BaseChatActivity.this.getChatViewModel().bindSession(aIMConversation);
            }
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.messager.chat.BaseChatActivity$updateUserRelatedUI$1 */
    /* JADX INFO: compiled from: BaseChatActivity.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.messager.chat.BaseChatActivity$updateUserRelatedUI$1", m86453f = "BaseChatActivity.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    @SourceDebugExtension({"SMAP\nBaseChatActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BaseChatActivity.kt\ncom/tmall/campus/messager/chat/BaseChatActivity$updateUserRelatedUI$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,567:1\n1#2:568\n*E\n"})
    public static final class C225061 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C225061(Continuation<? super C225061> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return BaseChatActivity.this.new C225061(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C225061) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            UserInfoAdapter userHeaderAdapter;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            BaseChatActivity.this.updateUserTitleBar();
            BaseChatActivity.this.getChatViewModel().updateUserExt(BaseChatActivity.this.getSelfUserInfo(), BaseChatActivity.this.getOtherUserInfo());
            ExtUserInfo otherUserInfo = BaseChatActivity.this.getOtherUserInfo();
            if (otherUserInfo != null && (userHeaderAdapter = BaseChatActivity.this.getUserHeaderAdapter()) != null) {
                userHeaderAdapter.setItem(otherUserInfo, null);
            }
            BaseChatActivity.updateChatListAvatar$default(BaseChatActivity.this, null, 1, null);
            return Unit.INSTANCE;
        }
    }

    public final Job updateUserRelatedUI() {
        return CoroutineExtensionsKt.launch$default((AppCompatActivity) this, (CoroutineContext) Dispatchers.getMain(), (CoroutineStart) null, (Function2) new C225061(null), 2, (Object) null);
    }

    public static /* synthetic */ void updateChatListAvatar$default(BaseChatActivity baseChatActivity, String str, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: updateChatListAvatar");
        }
        if ((i & 1) != 0) {
            str = null;
        }
        baseChatActivity.updateChatListAvatar(str);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x004e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void updateChatListAvatar(String selfAvatar) {
        String defaultAvatar;
        List<ChatMessageInfo> items = getChatAdapter().getItems();
        if (!(!items.isEmpty())) {
            items = null;
        }
        if (items == null) {
            return;
        }
        List<ChatMessageInfo> list = items;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        for (ChatMessageInfo chatMessageInfo : list) {
            if (!chatMessageInfo.isSelf()) {
                ExtUserInfo extUserInfo = this.otherUserInfo;
                if (extUserInfo == null || (defaultAvatar = extUserInfo.getAvatar()) == null) {
                    defaultAvatar = UserCenter.INSTANCE.getDefaultAvatar();
                }
            } else if (selfAvatar == null) {
                ExtUserInfo extUserInfo2 = this.selfUserInfo;
                defaultAvatar = extUserInfo2 != null ? extUserInfo2.getAvatar() : null;
            } else {
                defaultAvatar = selfAvatar.length() > 0 ? selfAvatar : null;
                if (defaultAvatar == null) {
                }
            }
            chatMessageInfo.setAvatar(defaultAvatar);
            arrayList.add(chatMessageInfo);
        }
        getChatAdapter().submitList(arrayList);
    }

    @Override // com.tmall.campus.p1499ui.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onNewIntent(@Nullable Intent intent) {
        super.onNewIntent(intent);
        setIntent(intent);
        Serializable serializableExtra = intent != null ? intent.getSerializableExtra("session") : null;
        AIMConversation aIMConversation = serializableExtra instanceof AIMConversation ? (AIMConversation) serializableExtra : null;
        if (aIMConversation == null || Intrinsics.areEqual(aIMConversation.cid, this.sessionId)) {
            return;
        }
        updateUserRelate();
    }

    public final void updateUserRelate() {
        initData();
        updateUserTitleBar();
        clearUserHeader();
        initConvDraft();
        updateViewModel();
        loadFirstPage();
    }

    public final void clearUserHeader() {
        UserInfoAdapter userInfoAdapter = this.userHeaderAdapter;
        if (userInfoAdapter != null) {
            userInfoAdapter.setCommonLabelList(null);
        }
        UserInfoAdapter userInfoAdapter2 = this.userHeaderAdapter;
        if (userInfoAdapter2 != null) {
            userInfoAdapter2.setItem(null, null);
        }
    }

    @Override // com.tmall.campus.ui.adapter.BaseQuickAdapter.OnItemLongClickListener
    public boolean onLongClick(@NotNull BaseQuickAdapter<ChatMessageInfo, ?> adapter, @NotNull View view, int position) {
        ChatMessageInfo item;
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        Intrinsics.checkNotNullParameter(view, "view");
        AIMConversation aIMConversation = this.conv;
        if (aIMConversation == null || (item = adapter.getItem(position)) == null || item.getText() == null || item.getMessageOp(SessionExtensionsKt.isService(aIMConversation)).isEmpty()) {
            return false;
        }
        MessageLongClickDialog messageLongClickDialogNewInstance = MessageLongClickDialog.INSTANCE.newInstance(item, aIMConversation.cid, SessionExtensionsKt.isService(aIMConversation));
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        messageLongClickDialogNewInstance.show(supportFragmentManager, "ActionDialog");
        return true;
    }

    @Override // com.tmall.campus.ui.adapter.BaseQuickAdapter.OnItemChildLongClickListener
    public boolean onItemLongClick(@NotNull BaseQuickAdapter<ChatMessageInfo, ?> adapter, @NotNull View view, int position) {
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        Intrinsics.checkNotNullParameter(view, "view");
        return onLongClick(adapter, view, position);
    }

    @Override // com.tmall.campus.messager.chat.ChatAdapter.OnFlowerThanksListener
    public void onFlowerThanksClick(@NotNull String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        getMessageEditText().requestFocus();
        Editable text = getMessageEditText().getText();
        if (text == null || StringsKt__StringsJVMKt.isBlank(text)) {
            MessageEditTextKt.setExpressionText(getMessageEditText(), message);
        }
        MessageEditText messageEditText = getMessageEditText();
        Editable text2 = getMessageEditText().getText();
        messageEditText.setSelection(text2 != null ? text2.length() : 0);
        Object systemService = getSystemService("input_method");
        InputMethodManager inputMethodManager = systemService instanceof InputMethodManager ? (InputMethodManager) systemService : null;
        if (inputMethodManager != null) {
            inputMethodManager.showSoftInput(getMessageEditText(), 1);
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (getMessageEditText().isShowingBoard()) {
            MessageEditText.hideExpressionBoard$default(getMessageEditText(), true, false, 2, null);
        } else {
            super.onBackPressed();
        }
    }
}
