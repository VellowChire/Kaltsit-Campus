package com.tmall.campus.community.post.p1489ui;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Rect;
import android.text.Editable;
import android.text.Selection;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextWatcher;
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
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.GravityCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.ali.user.mobile.login.model.LoginConstant;
import com.alibaba.fastjson.JSON;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.taobao.android.dinamicx.view.richtext.node.TextNode;
import com.taobao.android.weex_framework.common.MUSConstants;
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
import com.tmall.campus.community.post.PublishType;
import com.tmall.campus.community.post.adapter.SelectPicAdapter;
import com.tmall.campus.community.post.adapter.UndeletableTopicAdapter;
import com.tmall.campus.community.post.bean.CustomPostLocalRequest;
import com.tmall.campus.community.post.bean.CustomPostRequest;
import com.tmall.campus.community.post.bean.PublishResult;
import com.tmall.campus.community.post.bean.SelectedTopic;
import com.tmall.campus.community.post.config.ConfigInfo;
import com.tmall.campus.community.post.config.PublishConfig;
import com.tmall.campus.community.post.p1489ui.SystemPostActivity;
import com.tmall.campus.community.publish.AsyncPublishHelper;
import com.tmall.campus.community.publish.SyncPublishHelper;
import com.tmall.campus.community.topic.SearchTopicBottomDialog;
import com.tmall.campus.community.vote.VoteDialogFragment;
import com.tmall.campus.community.vote.bean.VoteInfo;
import com.tmall.campus.configcenter.ConfigUtils;
import com.tmall.campus.logger.Logger;
import com.tmall.campus.p1499ui.PAGViewExtensionsKt;
import com.tmall.campus.p1499ui.R$color;
import com.tmall.campus.p1499ui.R$dimen;
import com.tmall.campus.p1499ui.ViewExtensionsKt;
import com.tmall.campus.p1499ui.base.BaseActivity;
import com.tmall.campus.p1499ui.bean.PostInfo;
import com.tmall.campus.p1499ui.enums.BlockEnum;
import com.tmall.campus.p1499ui.expression.ExpressionBoard;
import com.tmall.campus.p1499ui.util.Resource;
import com.tmall.campus.p1499ui.widget.CenterImageSpan;
import com.tmall.campus.p1499ui.widget.CustomLineHeightSpan;
import com.tmall.campus.p1499ui.widget.dialog.NormalConfirmDialog;
import com.tmall.campus.photoselector.MediaFile;
import com.tmall.campus.photoselector.PhotoSelector;
import com.tmall.campus.route.WVCallbackManager;
import com.tmall.campus.utils.DeviceUtils;
import com.tmall.campus.utils.SoftKeyBoardHelper;
import com.tmall.campus.utils.ToastUtils;
import com.tmall.campus.utils.extensions.CoroutineExtensionsKt;
import com.tmall.campus.utils.extensions.StringExtensionsKt;
import com.tmall.campus.utils.p1502kv.KVPreferences;
import com.tmall.common.community.MediaPlayer;
import com.tmall.common.community.PostAudioBoard;
import com.tmall.common.community.mention.MentionItemParam;
import com.tmall.common.community.mention.MentionManager;
import com.tmall.common.community.mention.MentionUserInfo;
import com.tmall.common.community.mention.p1503ui.MentionUserDialog;
import io.noties.markwon.image.file.FileSchemeHandler;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringBuilderJVMKt;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;
import org.libpag.PAGView;

/* JADX INFO: compiled from: NormalPostView.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u0084\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\bD\u0018\u0000 ñ\u00012\u00020\u00012\u00020\u0002:\u0002ñ\u0001B\u000f\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005B\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\bB!\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0002\u0010\u000bJ\u001c\u0010¤\u0001\u001a\u00020\u000f2\t\u0010¥\u0001\u001a\u0004\u0018\u00010\u000f2\u0006\u0010z\u001a\u00020\nH\u0002J\n\u0010¦\u0001\u001a\u00030§\u0001H\u0002J\n\u0010¨\u0001\u001a\u00030§\u0001H\u0002J\t\u0010©\u0001\u001a\u00020\u000fH\u0002J\n\u0010ª\u0001\u001a\u00030§\u0001H\u0002J\n\u0010«\u0001\u001a\u00030§\u0001H\u0002J\u001d\u0010¬\u0001\u001a\u00030§\u00012\u0011\u0010\u00ad\u0001\u001a\f\u0012\u0005\u0012\u00030 \u0001\u0018\u00010®\u0001H\u0002J\n\u0010¯\u0001\u001a\u00030§\u0001H\u0002J\u001d\u0010°\u0001\u001a\u00030§\u00012\u0011\u0010\u00ad\u0001\u001a\f\u0012\u0005\u0012\u00030 \u0001\u0018\u00010®\u0001H\u0002J\t\u0010±\u0001\u001a\u00020\nH\u0002J\u0014\u0010²\u0001\u001a\u00030§\u00012\b\u0010³\u0001\u001a\u00030 \u0001H\u0002J\n\u0010´\u0001\u001a\u00030§\u0001H\u0002J\n\u0010µ\u0001\u001a\u00030§\u0001H\u0002J\n\u0010¶\u0001\u001a\u00030§\u0001H\u0002J\n\u0010·\u0001\u001a\u00030§\u0001H\u0002J\u0012\u0010¸\u0001\u001a\u00030§\u00012\u0006\u0010\u0003\u001a\u00020\u0004H\u0002J\n\u0010¹\u0001\u001a\u00030§\u0001H\u0003J\n\u0010º\u0001\u001a\u00030§\u0001H\u0002J\u0012\u0010»\u0001\u001a\u00030§\u00012\u0006\u0010\u0003\u001a\u00020\u0004H\u0002J\n\u0010¼\u0001\u001a\u00030§\u0001H\u0002J\u0012\u0010½\u0001\u001a\u00030§\u00012\u0006\u0010\u0003\u001a\u00020\u0004H\u0002J\u0013\u0010¾\u0001\u001a\u00030§\u00012\u0007\u0010¿\u0001\u001a\u00020\nH\u0016J\u0013\u0010À\u0001\u001a\u00030§\u00012\u0007\u0010¿\u0001\u001a\u00020\nH\u0016J\n\u0010Á\u0001\u001a\u00030§\u0001H\u0002J\u0013\u0010Â\u0001\u001a\u00030§\u00012\u0007\u0010Ã\u0001\u001a\u00020\nH\u0002J\n\u0010Ä\u0001\u001a\u00030§\u0001H\u0002J\b\u0010Å\u0001\u001a\u00030§\u0001J\u001c\u0010Æ\u0001\u001a\u00030§\u00012\u0007\u0010Ç\u0001\u001a\u00020\n2\u0007\u0010È\u0001\u001a\u00020\nH\u0002J\u001c\u0010É\u0001\u001a\u00030§\u00012\u0007\u0010Ç\u0001\u001a\u00020\n2\u0007\u0010È\u0001\u001a\u00020\nH\u0002J\n\u0010Ê\u0001\u001a\u00030§\u0001H\u0002J\n\u0010Ë\u0001\u001a\u00030§\u0001H\u0002J\u0012\u0010Ì\u0001\u001a\u00030§\u00012\u0006\u0010\u0003\u001a\u00020\u0004H\u0002J\n\u0010Í\u0001\u001a\u00030§\u0001H\u0014J\n\u0010Î\u0001\u001a\u00030§\u0001H\u0002J\n\u0010Ï\u0001\u001a\u00030§\u0001H\u0002J\n\u0010Ð\u0001\u001a\u00030§\u0001H\u0002J\u0016\u0010Ñ\u0001\u001a\u00030§\u00012\n\u0010³\u0001\u001a\u0005\u0018\u00010 \u0001H\u0002J\n\u0010Ò\u0001\u001a\u00030§\u0001H\u0002J\n\u0010Ó\u0001\u001a\u00030§\u0001H\u0002J\n\u0010Ô\u0001\u001a\u00030§\u0001H\u0002J\n\u0010Õ\u0001\u001a\u00030§\u0001H\u0002J\n\u0010Ö\u0001\u001a\u00030§\u0001H\u0002J\n\u0010×\u0001\u001a\u00030§\u0001H\u0002J\u0011\u0010Ø\u0001\u001a\u00030§\u00012\u0007\u0010Ù\u0001\u001a\u00020\rJ\u0011\u0010Ú\u0001\u001a\u00030§\u00012\u0007\u0010Û\u0001\u001a\u00020\u000fJ\u0012\u0010Ü\u0001\u001a\u00030§\u00012\b\u0010\u0081\u0001\u001a\u00030\u0082\u0001J\n\u0010Ý\u0001\u001a\u00030§\u0001H\u0002J\u0013\u0010Þ\u0001\u001a\u00030§\u00012\u0007\u0010ß\u0001\u001a\u00020\u000fH\u0003J\n\u0010à\u0001\u001a\u00030§\u0001H\u0002J\n\u0010á\u0001\u001a\u00030§\u0001H\u0002J\u0015\u0010â\u0001\u001a\u00030§\u00012\t\b\u0002\u0010ã\u0001\u001a\u00020\u0017H\u0002J\u0015\u0010ä\u0001\u001a\u00030§\u00012\t\b\u0002\u0010å\u0001\u001a\u00020\u0017H\u0002J\n\u0010æ\u0001\u001a\u00030§\u0001H\u0002J\n\u0010ç\u0001\u001a\u00030§\u0001H\u0002J\n\u0010è\u0001\u001a\u00030§\u0001H\u0002J\n\u0010é\u0001\u001a\u00030§\u0001H\u0002J\u0013\u0010ê\u0001\u001a\u00030§\u00012\u0007\u0010ë\u0001\u001a\u00020\u0017H\u0002J\u001b\u0010ì\u0001\u001a\u00030§\u00012\u0007\u0010í\u0001\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u0004H\u0002J\n\u0010î\u0001\u001a\u00030§\u0001H\u0002J\n\u0010ï\u0001\u001a\u00030§\u0001H\u0002J\n\u0010ð\u0001\u001a\u00030§\u0001H\u0002R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0010\u001a\u00020\u0011X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0018\u001a\u00020\u0001X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u001a\u0010\u001d\u001a\u00020\u001eX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u000e\u0010#\u001a\u00020\u0001X\u0082.¢\u0006\u0002\n\u0000R\u0014\u0010$\u001a\b\u0012\u0004\u0012\u00020&0%X\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010'\u001a\u00020\n8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b(\u0010)R\u001b\u0010,\u001a\u00020\n8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b.\u0010+\u001a\u0004\b-\u0010)R\u001b\u0010/\u001a\u00020\n8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b1\u0010+\u001a\u0004\b0\u0010)R\u001b\u00102\u001a\u00020\n8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b4\u0010+\u001a\u0004\b3\u0010)R\u001b\u00105\u001a\u00020\n8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b7\u0010+\u001a\u0004\b6\u0010)R\u000e\u00108\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00109\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010:\u001a\u00020;X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R\u001a\u0010@\u001a\u00020AX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\bB\u0010C\"\u0004\bD\u0010ER\u001a\u0010F\u001a\u00020GX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\bH\u0010I\"\u0004\bJ\u0010KR\u001a\u0010L\u001a\u00020GX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\bM\u0010I\"\u0004\bN\u0010KR\u000e\u0010O\u001a\u00020GX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010P\u001a\u00020GX\u0082.¢\u0006\u0002\n\u0000R\u001a\u0010Q\u001a\u00020GX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\bR\u0010I\"\u0004\bS\u0010KR\u001a\u0010T\u001a\u00020GX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\bU\u0010I\"\u0004\bV\u0010KR\u001a\u0010W\u001a\u00020GX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\bX\u0010I\"\u0004\bY\u0010KR\u000e\u0010Z\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010[\u001a\u0004\u0018\u00010\\X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010]\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010^\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010_\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010`\u001a\u00020aX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010b\u001a\u00020aX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010c\u001a\u00020aX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010d\u001a\u00020aX\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010e\u001a\u0004\u0018\u00010fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010g\u001a\u00020hX\u0082.¢\u0006\u0002\n\u0000R\u001a\u0010i\u001a\u00020hX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\bj\u0010k\"\u0004\bl\u0010mR\u001a\u0010n\u001a\u00020hX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\bo\u0010k\"\u0004\bp\u0010mR\u000e\u0010q\u001a\u00020hX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010r\u001a\u00020sX\u0082.¢\u0006\u0002\n\u0000R\u0014\u0010t\u001a\u00020u8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bv\u0010wR\u0010\u0010x\u001a\u0004\u0018\u00010yX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010z\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010{\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010|\u001a\u00020}X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010~\u001a\u00020}X\u0082.¢\u0006\u0002\n\u0000R\u0011\u0010\u007f\u001a\u0005\u0018\u00010\u0080\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0081\u0001\u001a\u0005\u0018\u00010\u0082\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0083\u0001\u001a\u0005\u0018\u00010\u0084\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R \u0010\u0085\u0001\u001a\u00030\u0086\u0001X\u0086.¢\u0006\u0012\n\u0000\u001a\u0006\b\u0087\u0001\u0010\u0088\u0001\"\u0006\b\u0089\u0001\u0010\u008a\u0001R\u0010\u0010\u008b\u0001\u001a\u00030\u0086\u0001X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u008c\u0001\u001a\u00030\u008d\u0001X\u0082.¢\u0006\u0002\n\u0000R\u0012\u0010\u008e\u0001\u001a\u0005\u0018\u00010\u008f\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010\u0090\u0001\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0015\u0010\u0091\u0001\u001a\b\u0012\u0004\u0012\u00020\r0%X\u0082\u0004¢\u0006\u0002\n\u0000R%\u0010\u0092\u0001\u001a\b\u0012\u0004\u0012\u00020&0%X\u0086\u000e¢\u0006\u0012\n\u0000\u001a\u0006\b\u0093\u0001\u0010\u0094\u0001\"\u0006\b\u0095\u0001\u0010\u0096\u0001R\u000f\u0010\u0097\u0001\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0098\u0001\u001a\u00030\u0099\u0001X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u009a\u0001\u001a\u00030\u0099\u0001X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u009b\u0001\u001a\u00030\u0099\u0001X\u0082.¢\u0006\u0002\n\u0000R\u0015\u0010\u009c\u0001\u001a\b0\u009d\u0001j\u0003`\u009e\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u009f\u0001\u001a\t\u0012\u0005\u0012\u00030 \u00010%X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010¡\u0001\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010¢\u0001\u001a\u0005\u0018\u00010£\u0001X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006ò\u0001"}, m86443d2 = {"Lcom/tmall/campus/community/post/ui/NormalPostView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Lcom/tmall/campus/utils/SoftKeyBoardHelper$OnSoftKeyBoardChangeListener;", AtomString.ATOM_EXT_context, "Landroid/content/Context;", "(Landroid/content/Context;)V", "attributeSet", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyle", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "aiPhotoPath", "Lcom/tmall/campus/photoselector/MediaFile;", "aiPhotoStyleId", "", "audioBoard", "Lcom/tmall/common/community/PostAudioBoard;", "getAudioBoard", "()Lcom/tmall/common/community/PostAudioBoard;", "setAudioBoard", "(Lcom/tmall/common/community/PostAudioBoard;)V", "backToMainPage", "", "btnPost", "getBtnPost", "()Landroidx/constraintlayout/widget/ConstraintLayout;", "setBtnPost", "(Landroidx/constraintlayout/widget/ConstraintLayout;)V", "cbSameSchool", "Landroid/widget/CheckBox;", "getCbSameSchool", "()Landroid/widget/CheckBox;", "setCbSameSchool", "(Landroid/widget/CheckBox;)V", "clPost", "deletableTopicList", "", "Lcom/tmall/campus/community/post/bean/SelectedTopic;", "dp120", "getDp120", "()I", "dp120$delegate", "Lkotlin/Lazy;", "dp200", "getDp200", "dp200$delegate", "dp32", "getDp32", "dp32$delegate", "dp90", "getDp90", "dp90$delegate", "dp92", "getDp92", "dp92$delegate", "enableScrollHide", "enableSystemPost", "etPost", "Landroid/widget/EditText;", "getEtPost", "()Landroid/widget/EditText;", "setEtPost", "(Landroid/widget/EditText;)V", "expressionBoard", "Lcom/tmall/campus/ui/expression/ExpressionBoard;", "getExpressionBoard", "()Lcom/tmall/campus/ui/expression/ExpressionBoard;", "setExpressionBoard", "(Lcom/tmall/campus/ui/expression/ExpressionBoard;)V", "flAudio", "Landroid/widget/FrameLayout;", "getFlAudio", "()Landroid/widget/FrameLayout;", "setFlAudio", "(Landroid/widget/FrameLayout;)V", "flCreateVote", "getFlCreateVote", "setFlCreateVote", "flDeleteAudio", "flDeleteVote", "flEmoji", "getFlEmoji", "setFlEmoji", "flMention", "getFlMention", "setFlMention", "flTopic", "getFlTopic", "setFlTopic", "hasFailed", "hyperLink", "Lcom/tmall/campus/ui/bean/PostInfo$LinkTag;", "isAudioPlaying", "isShowingAudio", "isShowingExpression", "ivAudio", "Landroid/widget/ImageView;", "ivEmoji", "ivFileWave", "ivMention", "keyboardHelper", "Lcom/tmall/campus/utils/SoftKeyBoardHelper;", "llAudio", "Landroid/widget/LinearLayout;", "llSameSchool", "getLlSameSchool", "()Landroid/widget/LinearLayout;", "setLlSameSchool", "(Landroid/widget/LinearLayout;)V", "llSystemPost", "getLlSystemPost", "setLlSystemPost", "llVote", "mRootView", "Landroid/view/View;", "mediaPlayer", "Lcom/tmall/common/community/MediaPlayer;", "getMediaPlayer", "()Lcom/tmall/common/community/MediaPlayer;", "mentionManager", "Lcom/tmall/common/community/mention/MentionManager;", "minContentNumber", "minPicSize", "pagAudioWave", "Lorg/libpag/PAGView;", "pagMentionGuide", "picAdapter", "Lcom/tmall/campus/community/post/adapter/SelectPicAdapter;", "publishConfig", "Lcom/tmall/campus/community/post/config/PublishConfig;", "publishJob", "Lkotlinx/coroutines/Job;", "rvMediaFiles", "Landroidx/recyclerview/widget/RecyclerView;", "getRvMediaFiles", "()Landroidx/recyclerview/widget/RecyclerView;", "setRvMediaFiles", "(Landroidx/recyclerview/widget/RecyclerView;)V", "rvUndeletableTopic", "scrollView", "Landroid/widget/ScrollView;", "searchTopicDialog", "Lcom/tmall/campus/community/topic/SearchTopicBottomDialog;", "selectedMediaFileSize", "selectedMediaFiles", "selectedTopicList", "getSelectedTopicList", "()Ljava/util/List;", "setSelectedTopicList", "(Ljava/util/List;)V", "syncMode", "tvAudioTime", "Landroid/widget/TextView;", "tvTextCount", "tvVote", "undeletableTopicStr", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "undeletableTopics", "Lcom/tmall/campus/community/post/config/ConfigInfo$TopicInfo;", "voiceFile", "voteInfo", "Lcom/tmall/campus/community/vote/bean/VoteInfo;", "buildHintText", MUSConstants.PLACE_HOLDER, "buildViewByConfig", "", "combineRequestAndExecute", "composeContent", "composeTopics", "enablePostBtn", "fillDeletableTopics", "topics", "", "fillTopic", "fillUndeletableTopics", "getContentPrefixLength", "handleTopicText", "topic", "hideAudioBoard", "hideExpressionBoard", "hideMentionGuide", "initAudioBoard", "initMediaFileAdapter", "initMentionGuide", "initMentionManager", "initPicRecyclerView", "initRecordingFileWave", "initView", "keyBoardHide", "height", "keyBoardShow", "lockView", "modifyTopMargin", "marginTop", "moveBottomLayoutDown", "onBackPressed", "onCharAdded", "start", MUSMonitor.MODULE_MEASURE_KEY_COUNT, "onCharDeleted", "onCreateVoteClick", "onDeleteAudioClick", "onDeleteVoteClick", "onDetachedFromWindow", "onMentionButtonClick", "onParticipateTopicClick", "onPublishClick", "onTopicSelected", "openSystemPost", "playAudioFile", "registerFocusChange", "registerListener", "registerTextWatcher", "restoreBottomLayout", "setAIPhotoPath", FileSchemeHandler.SCHEME, "setAIPhotoStyleId", "styleId", "setPublishConfig", "showAudioBoard", "showAudioFile", "filePath", "showAudioIdleState", "showAudioPlayState", "showExpressionBoard", "anim", "showMentionDialog", "fromAtInput", "showVoteInfo", "stopPlayAudioFile", "switchAudioBoard", "switchExpressionBoard", "switchSystemPost", "enable", "toSelectMediaFiles", "max", "unlockView", "updateMentionButtonState", "updatePicRecyclerView", "Companion", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
@SourceDebugExtension({"SMAP\nNormalPostView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NormalPostView.kt\ncom/tmall/campus/community/post/ui/NormalPostView\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 Bitmap.kt\nandroidx/core/graphics/BitmapKt\n*L\n1#1,1245:1\n1#2:1246\n766#3:1247\n857#3,2:1248\n766#3:1250\n857#3,2:1251\n1855#3,2:1253\n1855#3,2:1255\n1855#3,2:1257\n1549#3:1259\n1620#3,3:1260\n1855#3,2:1263\n1864#3,3:1265\n1864#3,3:1268\n1559#3:1272\n1590#3,4:1273\n1855#3,2:1277\n1855#3,2:1279\n1855#3,2:1281\n76#4:1271\n*S KotlinDebug\n*F\n+ 1 NormalPostView.kt\ncom/tmall/campus/community/post/ui/NormalPostView\n*L\n335#1:1247\n335#1:1248,2\n338#1:1250\n338#1:1251,2\n352#1:1253,2\n389#1:1255,2\n740#1:1257,2\n765#1:1259\n765#1:1260,3\n767#1:1263,2\n775#1:1265,3\n784#1:1268,3\n936#1:1272\n936#1:1273,4\n997#1:1277,2\n1002#1:1279,2\n1008#1:1281,2\n887#1:1271\n*E\n"})
public final class NormalPostView extends ConstraintLayout implements SoftKeyBoardHelper.OnSoftKeyBoardChangeListener {

    @Nullable
    public MediaFile aiPhotoPath;

    @Nullable
    public String aiPhotoStyleId;
    public PostAudioBoard audioBoard;
    public boolean backToMainPage;
    public ConstraintLayout btnPost;
    public CheckBox cbSameSchool;
    public ConstraintLayout clPost;

    @NotNull
    public final List<SelectedTopic> deletableTopicList;

    /* JADX INFO: renamed from: dp120$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy dp120;

    /* JADX INFO: renamed from: dp200$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy dp200;

    /* JADX INFO: renamed from: dp32$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy dp32;

    /* JADX INFO: renamed from: dp90$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy dp90;

    /* JADX INFO: renamed from: dp92$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy dp92;
    public boolean enableScrollHide;
    public final boolean enableSystemPost;
    public EditText etPost;
    public ExpressionBoard expressionBoard;
    public FrameLayout flAudio;
    public FrameLayout flCreateVote;
    public FrameLayout flDeleteAudio;
    public FrameLayout flDeleteVote;
    public FrameLayout flEmoji;
    public FrameLayout flMention;
    public FrameLayout flTopic;
    public boolean hasFailed;

    @Nullable
    public PostInfo.LinkTag hyperLink;
    public boolean isAudioPlaying;
    public boolean isShowingAudio;
    public boolean isShowingExpression;
    public ImageView ivAudio;
    public ImageView ivEmoji;
    public ImageView ivFileWave;
    public ImageView ivMention;

    @Nullable
    public SoftKeyBoardHelper keyboardHelper;
    public LinearLayout llAudio;
    public LinearLayout llSameSchool;
    public LinearLayout llSystemPost;
    public LinearLayout llVote;
    public View mRootView;

    @Nullable
    public MentionManager mentionManager;
    public int minContentNumber;
    public int minPicSize;
    public PAGView pagAudioWave;
    public PAGView pagMentionGuide;

    @Nullable
    public SelectPicAdapter picAdapter;

    @Nullable
    public PublishConfig publishConfig;

    @Nullable
    public Job publishJob;
    public RecyclerView rvMediaFiles;
    public RecyclerView rvUndeletableTopic;
    public ScrollView scrollView;

    @Nullable
    public SearchTopicBottomDialog searchTopicDialog;
    public int selectedMediaFileSize;

    @NotNull
    public final List<MediaFile> selectedMediaFiles;

    @NotNull
    public List<SelectedTopic> selectedTopicList;
    public boolean syncMode;
    public TextView tvAudioTime;
    public TextView tvTextCount;
    public TextView tvVote;

    @NotNull
    public StringBuilder undeletableTopicStr;

    @NotNull
    public final List<ConfigInfo.TopicInfo> undeletableTopics;

    @Nullable
    public String voiceFile;

    @Nullable
    public VoteInfo voteInfo;

    @NotNull
    public final EditText getEtPost() {
        EditText editText = this.etPost;
        if (editText != null) {
            return editText;
        }
        Intrinsics.throwUninitializedPropertyAccessException("etPost");
        return null;
    }

    public final void setEtPost(@NotNull EditText editText) {
        Intrinsics.checkNotNullParameter(editText, "<set-?>");
        this.etPost = editText;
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
    public final FrameLayout getFlCreateVote() {
        FrameLayout frameLayout = this.flCreateVote;
        if (frameLayout != null) {
            return frameLayout;
        }
        Intrinsics.throwUninitializedPropertyAccessException("flCreateVote");
        return null;
    }

    public final void setFlCreateVote(@NotNull FrameLayout frameLayout) {
        Intrinsics.checkNotNullParameter(frameLayout, "<set-?>");
        this.flCreateVote = frameLayout;
    }

    @NotNull
    public final FrameLayout getFlEmoji() {
        FrameLayout frameLayout = this.flEmoji;
        if (frameLayout != null) {
            return frameLayout;
        }
        Intrinsics.throwUninitializedPropertyAccessException("flEmoji");
        return null;
    }

    public final void setFlEmoji(@NotNull FrameLayout frameLayout) {
        Intrinsics.checkNotNullParameter(frameLayout, "<set-?>");
        this.flEmoji = frameLayout;
    }

    @NotNull
    public final FrameLayout getFlAudio() {
        FrameLayout frameLayout = this.flAudio;
        if (frameLayout != null) {
            return frameLayout;
        }
        Intrinsics.throwUninitializedPropertyAccessException("flAudio");
        return null;
    }

    public final void setFlAudio(@NotNull FrameLayout frameLayout) {
        Intrinsics.checkNotNullParameter(frameLayout, "<set-?>");
        this.flAudio = frameLayout;
    }

    @NotNull
    public final ConstraintLayout getBtnPost() {
        ConstraintLayout constraintLayout = this.btnPost;
        if (constraintLayout != null) {
            return constraintLayout;
        }
        Intrinsics.throwUninitializedPropertyAccessException("btnPost");
        return null;
    }

    public final void setBtnPost(@NotNull ConstraintLayout constraintLayout) {
        Intrinsics.checkNotNullParameter(constraintLayout, "<set-?>");
        this.btnPost = constraintLayout;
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
    public final LinearLayout getLlSameSchool() {
        LinearLayout linearLayout = this.llSameSchool;
        if (linearLayout != null) {
            return linearLayout;
        }
        Intrinsics.throwUninitializedPropertyAccessException("llSameSchool");
        return null;
    }

    public final void setLlSameSchool(@NotNull LinearLayout linearLayout) {
        Intrinsics.checkNotNullParameter(linearLayout, "<set-?>");
        this.llSameSchool = linearLayout;
    }

    @NotNull
    public final LinearLayout getLlSystemPost() {
        LinearLayout linearLayout = this.llSystemPost;
        if (linearLayout != null) {
            return linearLayout;
        }
        Intrinsics.throwUninitializedPropertyAccessException("llSystemPost");
        return null;
    }

    public final void setLlSystemPost(@NotNull LinearLayout linearLayout) {
        Intrinsics.checkNotNullParameter(linearLayout, "<set-?>");
        this.llSystemPost = linearLayout;
    }

    @NotNull
    public final RecyclerView getRvMediaFiles() {
        RecyclerView recyclerView = this.rvMediaFiles;
        if (recyclerView != null) {
            return recyclerView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("rvMediaFiles");
        return null;
    }

    public final void setRvMediaFiles(@NotNull RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "<set-?>");
        this.rvMediaFiles = recyclerView;
    }

    @NotNull
    public final ExpressionBoard getExpressionBoard() {
        ExpressionBoard expressionBoard = this.expressionBoard;
        if (expressionBoard != null) {
            return expressionBoard;
        }
        Intrinsics.throwUninitializedPropertyAccessException("expressionBoard");
        return null;
    }

    public final void setExpressionBoard(@NotNull ExpressionBoard expressionBoard) {
        Intrinsics.checkNotNullParameter(expressionBoard, "<set-?>");
        this.expressionBoard = expressionBoard;
    }

    @NotNull
    public final PostAudioBoard getAudioBoard() {
        PostAudioBoard postAudioBoard = this.audioBoard;
        if (postAudioBoard != null) {
            return postAudioBoard;
        }
        Intrinsics.throwUninitializedPropertyAccessException("audioBoard");
        return null;
    }

    public final void setAudioBoard(@NotNull PostAudioBoard postAudioBoard) {
        Intrinsics.checkNotNullParameter(postAudioBoard, "<set-?>");
        this.audioBoard = postAudioBoard;
    }

    @NotNull
    public final FrameLayout getFlMention() {
        FrameLayout frameLayout = this.flMention;
        if (frameLayout != null) {
            return frameLayout;
        }
        Intrinsics.throwUninitializedPropertyAccessException("flMention");
        return null;
    }

    public final void setFlMention(@NotNull FrameLayout frameLayout) {
        Intrinsics.checkNotNullParameter(frameLayout, "<set-?>");
        this.flMention = frameLayout;
    }

    @NotNull
    public final List<SelectedTopic> getSelectedTopicList() {
        return this.selectedTopicList;
    }

    public final void setSelectedTopicList(@NotNull List<SelectedTopic> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.selectedTopicList = list;
    }

    private final MediaPlayer getMediaPlayer() {
        return MediaPlayer.INSTANCE.getInstance();
    }

    private final int getDp90() {
        return ((Number) this.dp90.getValue()).intValue();
    }

    private final int getDp120() {
        return ((Number) this.dp120.getValue()).intValue();
    }

    private final int getDp200() {
        return ((Number) this.dp200.getValue()).intValue();
    }

    private final int getDp92() {
        return ((Number) this.dp92.getValue()).intValue();
    }

    private final int getDp32() {
        return ((Number) this.dp32.getValue()).intValue();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public NormalPostView(@NotNull Context context) {
        this(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public NormalPostView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NormalPostView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.minContentNumber = 5;
        this.undeletableTopicStr = new StringBuilder("");
        this.selectedMediaFiles = new ArrayList();
        this.selectedTopicList = new ArrayList();
        this.undeletableTopics = new ArrayList();
        this.deletableTopicList = new ArrayList();
        this.enableSystemPost = ConfigUtils.readBoolConfig("enable_post_flow", true);
        this.dp90 = LazyKt__LazyJVMKt.lazy(new Function0<Integer>() { // from class: com.tmall.campus.community.post.ui.NormalPostView$dp90$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final Integer invoke() {
                return Integer.valueOf((int) Resource.getDimens(R$dimen.dp_90));
            }
        });
        this.dp120 = LazyKt__LazyJVMKt.lazy(new Function0<Integer>() { // from class: com.tmall.campus.community.post.ui.NormalPostView$dp120$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final Integer invoke() {
                return Integer.valueOf((int) Resource.getDimens(R$dimen.dp_120));
            }
        });
        this.dp200 = LazyKt__LazyJVMKt.lazy(new Function0<Integer>() { // from class: com.tmall.campus.community.post.ui.NormalPostView$dp200$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final Integer invoke() {
                return Integer.valueOf((int) Resource.getDimens(R$dimen.dp_200));
            }
        });
        this.dp92 = LazyKt__LazyJVMKt.lazy(new Function0<Integer>() { // from class: com.tmall.campus.community.post.ui.NormalPostView$dp92$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final Integer invoke() {
                return Integer.valueOf((int) Resource.getDimens(R$dimen.dp_92));
            }
        });
        this.dp32 = LazyKt__LazyJVMKt.lazy(new Function0<Integer>() { // from class: com.tmall.campus.community.post.ui.NormalPostView$dp32$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final Integer invoke() {
                return Integer.valueOf((int) Resource.getDimens(R$dimen.dp_32));
            }
        });
        initView(context);
    }

    public final void setPublishConfig(@NotNull PublishConfig publishConfig) {
        Intrinsics.checkNotNullParameter(publishConfig, "publishConfig");
        this.publishConfig = publishConfig;
        buildViewByConfig();
    }

    public final void setAIPhotoPath(@NotNull MediaFile file) {
        Intrinsics.checkNotNullParameter(file, "file");
        this.selectedMediaFiles.clear();
        this.aiPhotoPath = file;
        this.selectedMediaFiles.add(file);
        this.selectedMediaFileSize = this.selectedMediaFiles.size();
        updatePicRecyclerView();
    }

    public final void setAIPhotoStyleId(@NotNull String styleId) {
        Intrinsics.checkNotNullParameter(styleId, "styleId");
        this.aiPhotoStyleId = styleId;
    }

    private final void initView(Context context) {
        View viewInflate = LayoutInflater.from(context).inflate(R$layout.view_normal_post, (ViewGroup) this, true);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        this.mRootView = viewInflate;
        ImageView imageView = null;
        if (viewInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRootView");
            viewInflate = null;
        }
        View viewFindViewById = viewInflate.findViewById(R$id.et_post);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        setEtPost((EditText) viewFindViewById);
        View viewFindViewById2 = viewInflate.findViewById(R$id.tv_text_count);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.tvTextCount = (TextView) viewFindViewById2;
        View viewFindViewById3 = viewInflate.findViewById(R$id.rv_pics);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        setRvMediaFiles((RecyclerView) viewFindViewById3);
        View viewFindViewById4 = viewInflate.findViewById(R$id.btn_post);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        setBtnPost((ConstraintLayout) viewFindViewById4);
        View viewFindViewById5 = viewInflate.findViewById(R$id.scrollView);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        this.scrollView = (ScrollView) viewFindViewById5;
        View viewFindViewById6 = viewInflate.findViewById(R$id.fl_topic);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
        setFlTopic((FrameLayout) viewFindViewById6);
        View viewFindViewById7 = viewInflate.findViewById(R$id.cb_same_school_visible);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "findViewById(...)");
        setCbSameSchool((CheckBox) viewFindViewById7);
        View viewFindViewById8 = viewInflate.findViewById(R$id.ll_same_school);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById8, "findViewById(...)");
        setLlSameSchool((LinearLayout) viewFindViewById8);
        View viewFindViewById9 = viewInflate.findViewById(R$id.fl_vote);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById9, "findViewById(...)");
        setFlCreateVote((FrameLayout) viewFindViewById9);
        View viewFindViewById10 = viewInflate.findViewById(R$id.ll_vote);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById10, "findViewById(...)");
        this.llVote = (LinearLayout) viewFindViewById10;
        View viewFindViewById11 = viewInflate.findViewById(R$id.tv_vote);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById11, "findViewById(...)");
        this.tvVote = (TextView) viewFindViewById11;
        View viewFindViewById12 = viewInflate.findViewById(R$id.fl_delete_vote);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById12, "findViewById(...)");
        this.flDeleteVote = (FrameLayout) viewFindViewById12;
        View viewFindViewById13 = viewInflate.findViewById(R$id.fl_emoji);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById13, "findViewById(...)");
        setFlEmoji((FrameLayout) viewFindViewById13);
        View viewFindViewById14 = viewInflate.findViewById(R$id.iv_emoji);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById14, "findViewById(...)");
        this.ivEmoji = (ImageView) viewFindViewById14;
        View viewFindViewById15 = viewInflate.findViewById(R$id.rv_undeletable_topic);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById15, "findViewById(...)");
        this.rvUndeletableTopic = (RecyclerView) viewFindViewById15;
        View viewFindViewById16 = viewInflate.findViewById(R$id.expression_board);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById16, "findViewById(...)");
        setExpressionBoard((ExpressionBoard) viewFindViewById16);
        View viewFindViewById17 = viewInflate.findViewById(R$id.ll_system_post);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById17, "findViewById(...)");
        setLlSystemPost((LinearLayout) viewFindViewById17);
        View viewFindViewById18 = viewInflate.findViewById(R$id.fl_audio);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById18, "findViewById(...)");
        setFlAudio((FrameLayout) viewFindViewById18);
        View viewFindViewById19 = viewInflate.findViewById(R$id.iv_audio);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById19, "findViewById(...)");
        this.ivAudio = (ImageView) viewFindViewById19;
        View viewFindViewById20 = viewInflate.findViewById(R$id.fl_mention);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById20, "findViewById(...)");
        setFlMention((FrameLayout) viewFindViewById20);
        View viewFindViewById21 = viewInflate.findViewById(R$id.iv_mention);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById21, "findViewById(...)");
        this.ivMention = (ImageView) viewFindViewById21;
        View viewFindViewById22 = viewInflate.findViewById(R$id.pag_mention_guide);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById22, "findViewById(...)");
        this.pagMentionGuide = (PAGView) viewFindViewById22;
        View viewFindViewById23 = viewInflate.findViewById(R$id.ll_audio);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById23, "findViewById(...)");
        this.llAudio = (LinearLayout) viewFindViewById23;
        View viewFindViewById24 = viewInflate.findViewById(R$id.pag_audio_wave);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById24, "findViewById(...)");
        this.pagAudioWave = (PAGView) viewFindViewById24;
        View viewFindViewById25 = viewInflate.findViewById(R$id.iv_file_wave);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById25, "findViewById(...)");
        this.ivFileWave = (ImageView) viewFindViewById25;
        View viewFindViewById26 = viewInflate.findViewById(R$id.tv_audio_time);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById26, "findViewById(...)");
        this.tvAudioTime = (TextView) viewFindViewById26;
        View viewFindViewById27 = viewInflate.findViewById(R$id.audio_board);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById27, "findViewById(...)");
        setAudioBoard((PostAudioBoard) viewFindViewById27);
        View viewFindViewById28 = viewInflate.findViewById(R$id.fl_delete_audio);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById28, "findViewById(...)");
        this.flDeleteAudio = (FrameLayout) viewFindViewById28;
        View viewFindViewById29 = viewInflate.findViewById(R$id.cl_post);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById29, "findViewById(...)");
        this.clPost = (ConstraintLayout) viewFindViewById29;
        TextView textView = this.tvVote;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvVote");
            textView = null;
        }
        textView.setMaxWidth(DeviceUtils.INSTANCE.getScreenWidth() - DimensionExtensionsKt.getMargin56());
        Activity activity = context instanceof Activity ? (Activity) context : null;
        if (activity != null) {
            this.keyboardHelper = new SoftKeyBoardHelper(activity);
        }
        SoftKeyBoardHelper softKeyBoardHelper = this.keyboardHelper;
        if (softKeyBoardHelper != null) {
            softKeyBoardHelper.setListener(this);
        }
        if (PostUtils.INSTANCE.enableCreateVote()) {
            ViewExtensionsKt.visible(getFlCreateVote());
        } else {
            ViewExtensionsKt.gone(getFlCreateVote());
        }
        getFlCreateVote().setActivated(true);
        ImageView imageView2 = this.ivAudio;
        if (imageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivAudio");
        } else {
            imageView = imageView2;
        }
        ViewExtensionsKt.visible(imageView);
        initMentionManager();
        initMentionGuide();
        initAudioBoard();
        initPicRecyclerView(context);
        registerListener();
        registerTextWatcher();
        registerFocusChange();
        enablePostBtn();
        buildViewByConfig();
        getExpressionBoard().bindEditText(getEtPost());
    }

    private final void buildViewByConfig() {
        fillTopic();
        PublishConfig publishConfig = this.publishConfig;
        if (publishConfig != null) {
            this.minPicSize = publishConfig.getMinPicSize();
            getEtPost().setHint(buildHintText(publishConfig.getPlaceholder(), publishConfig.getMinContentNumber()));
            this.minContentNumber = publishConfig.getMinContentNumber();
            if (publishConfig.getOnlySameSchool()) {
                ViewExtensionsKt.visible(getLlSameSchool());
            } else {
                ViewExtensionsKt.gone(getLlSameSchool());
            }
            PostInfo.LinkTag linkTag = publishConfig.getLinkTag();
            if (linkTag != null) {
                this.hyperLink = linkTag;
            }
            switchSystemPost(publishConfig.getSupportSystemPost());
            this.syncMode = publishConfig.getSync();
            this.backToMainPage = publishConfig.getBackToMainPage();
        }
    }

    public final String buildHintText(String placeholder, int minContentNumber) {
        String string = Resource.getString(R$string.post_hint_min_content_suffix, String.valueOf(minContentNumber));
        if (placeholder == null || placeholder.length() == 0) {
            return Resource.getString(R$string.normal_post_hint, String.valueOf(minContentNumber));
        }
        if (StringsKt__StringsJVMKt.endsWith$default(placeholder, "\n", false, 2, null)) {
            return placeholder + string;
        }
        return placeholder + '\n' + string;
    }

    public final void switchSystemPost(boolean enable) {
        if (enable && this.enableSystemPost) {
            ViewExtensionsKt.visible(getLlSystemPost());
        } else {
            ViewExtensionsKt.gone(getLlSystemPost());
        }
    }

    public final void fillTopic() {
        getEtPost().setText("");
        this.selectedTopicList.clear();
        this.undeletableTopics.clear();
        PublishConfig publishConfig = this.publishConfig;
        List<ConfigInfo.TopicInfo> topicList = publishConfig != null ? publishConfig.getTopicList() : null;
        ArrayList arrayList = new ArrayList();
        if ((topicList != null ? topicList.size() : 0) >= PostUtils.INSTANCE.getMaxTopicSize()) {
            topicList = topicList != null ? topicList.subList(0, 10) : null;
        }
        if (topicList != null) {
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : topicList) {
                if (!Intrinsics.areEqual(((ConfigInfo.TopicInfo) obj).getTopicDeletable(), Boolean.TRUE)) {
                    arrayList2.add(obj);
                }
            }
            this.undeletableTopics.addAll(arrayList2);
        }
        if (topicList != null) {
            ArrayList arrayList3 = new ArrayList();
            for (Object obj2 : topicList) {
                if (Intrinsics.areEqual(((ConfigInfo.TopicInfo) obj2).getTopicDeletable(), Boolean.TRUE)) {
                    arrayList3.add(obj2);
                }
            }
            arrayList.addAll(arrayList3);
        }
        fillUndeletableTopics(this.undeletableTopics);
        fillDeletableTopics(arrayList);
    }

    public final void fillUndeletableTopics(List<ConfigInfo.TopicInfo> topics) {
        List<ConfigInfo.TopicInfo> list = topics;
        RecyclerView recyclerView = null;
        if (list != null && !list.isEmpty()) {
            RecyclerView recyclerView2 = this.rvUndeletableTopic;
            if (recyclerView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rvUndeletableTopic");
                recyclerView2 = null;
            }
            ViewExtensionsKt.visible(recyclerView2);
            StringsKt__StringBuilderJVMKt.clear(this.undeletableTopicStr);
            for (ConfigInfo.TopicInfo topicInfo : topics) {
                if (topicInfo.getTopicId() != null && (!StringsKt__StringsJVMKt.isBlank(r5))) {
                    this.undeletableTopicStr.append('#' + topicInfo.getTopicName() + ' ');
                }
            }
            RecyclerView recyclerView3 = this.rvUndeletableTopic;
            if (recyclerView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rvUndeletableTopic");
            } else {
                recyclerView = recyclerView3;
            }
            LinearLayoutManager linearLayoutManager = new LinearLayoutManager(recyclerView.getContext());
            linearLayoutManager.setOrientation(0);
            recyclerView.setLayoutManager(linearLayoutManager);
            UndeletableTopicAdapter undeletableTopicAdapter = new UndeletableTopicAdapter();
            undeletableTopicAdapter.setData(topics);
            recyclerView.setAdapter(undeletableTopicAdapter);
            if (recyclerView.getItemDecorationCount() == 1) {
                return;
            }
            recyclerView.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: com.tmall.campus.community.post.ui.NormalPostView$fillUndeletableTopics$2$3
                @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                public void getItemOffsets(@NotNull Rect outRect, @NotNull View view, @NotNull RecyclerView parent, @NotNull RecyclerView.State state) {
                    Intrinsics.checkNotNullParameter(outRect, "outRect");
                    Intrinsics.checkNotNullParameter(view, "view");
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    Intrinsics.checkNotNullParameter(state, "state");
                    super.getItemOffsets(outRect, view, parent, state);
                    int childAdapterPosition = parent.getChildAdapterPosition(view);
                    if (childAdapterPosition == 0) {
                        outRect.left = DimensionExtensionsKt.getMargin12();
                    } else {
                        outRect.left = DimensionExtensionsKt.getMargin8();
                    }
                    if (childAdapterPosition == (parent.getAdapter() != null ? r4.getItemCount() : 0) - 1) {
                        outRect.right = DimensionExtensionsKt.getMargin12();
                    }
                }
            });
            return;
        }
        RecyclerView recyclerView4 = this.rvUndeletableTopic;
        if (recyclerView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvUndeletableTopic");
        } else {
            recyclerView = recyclerView4;
        }
        ViewExtensionsKt.gone(recyclerView);
    }

    public final void fillDeletableTopics(List<ConfigInfo.TopicInfo> topics) {
        if (topics != null) {
            Iterator<T> it = topics.iterator();
            while (it.hasNext()) {
                handleTopicText((ConfigInfo.TopicInfo) it.next());
            }
        }
    }

    public final void initPicRecyclerView(Context context) {
        RecyclerView rvMediaFiles = getRvMediaFiles();
        initMediaFileAdapter(context);
        rvMediaFiles.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: com.tmall.campus.community.post.ui.NormalPostView$initPicRecyclerView$1$1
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
        rvMediaFiles.setLayoutManager(new GridLayoutManager(context, 3));
        SelectPicAdapter selectPicAdapter = this.picAdapter;
        if (selectPicAdapter != null) {
            selectPicAdapter.setData(CollectionsKt__CollectionsKt.emptyList());
        }
    }

    public final void initMediaFileAdapter(final Context context) {
        RecyclerView rvMediaFiles = getRvMediaFiles();
        SelectPicAdapter selectPicAdapter = new SelectPicAdapter(context, true, PublishType.CUSTOM_POST);
        selectPicAdapter.setOnAddItemClicked(new Function0<Unit>() { // from class: com.tmall.campus.community.post.ui.NormalPostView$initMediaFileAdapter$1$1$1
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
                Logger.viewClick$default(Logger.INSTANCE, "Page_post_exact", BlockEnum.POST_ALBUM.getBlock(), null, 4, null);
                NormalPostView normalPostView = this.this$0;
                normalPostView.toSelectMediaFiles(9 - normalPostView.selectedMediaFileSize, context);
            }
        });
        selectPicAdapter.setOnItemSizeChanged(new Function2<Integer, List<? extends MediaFile>, Unit>() { // from class: com.tmall.campus.community.post.ui.NormalPostView$initMediaFileAdapter$1$1$2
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
                this.this$0.selectedMediaFileSize = i;
                this.this$0.selectedMediaFiles.clear();
                if (list != null) {
                    this.this$0.selectedMediaFiles.addAll(list);
                }
                this.this$0.enablePostBtn();
            }
        });
        this.picAdapter = selectPicAdapter;
        rvMediaFiles.setAdapter(selectPicAdapter);
    }

    public final void initAudioBoard() {
        getAudioBoard().setRecordListener(new PostAudioBoard.RecordListener() { // from class: com.tmall.campus.community.post.ui.NormalPostView.initAudioBoard.1
            @Override // com.tmall.common.community.PostAudioBoard.RecordListener
            public void onRecordFailed() {
            }

            @Override // com.tmall.common.community.PostAudioBoard.RecordListener
            public void onRecordSuccess(@NotNull String file) {
                Intrinsics.checkNotNullParameter(file, "file");
                NormalPostView.this.voiceFile = file;
                NormalPostView.this.showAudioFile(file);
                NormalPostView.this.hideAudioBoard();
            }
        });
    }

    public final void initMentionManager() {
        MentionManager mentionManager = new MentionManager(getEtPost());
        mentionManager.setOnAtInputListener(new Function0<Unit>() { // from class: com.tmall.campus.community.post.ui.NormalPostView$initMentionManager$1$1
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
                this.this$0.hideMentionGuide();
                this.this$0.showMentionDialog(true);
            }
        });
        mentionManager.setOnMentionUsersChanged(new Function0<Unit>() { // from class: com.tmall.campus.community.post.ui.NormalPostView$initMentionManager$1$2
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
                this.this$0.updateMentionButtonState();
            }
        });
        this.mentionManager = mentionManager;
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public final void initMentionGuide() {
        PAGView pAGView = null;
        if (((Boolean) KVPreferences.INSTANCE.get("publish_mention_guide", Boolean.FALSE)).booleanValue()) {
            ImageView imageView = this.ivMention;
            if (imageView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivMention");
                imageView = null;
            }
            ViewExtensionsKt.visible(imageView);
            PAGView pAGView2 = this.pagMentionGuide;
            if (pAGView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("pagMentionGuide");
            } else {
                pAGView = pAGView2;
            }
            ViewExtensionsKt.gone(pAGView);
            return;
        }
        ImageView imageView2 = this.ivMention;
        if (imageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivMention");
            imageView2 = null;
        }
        ViewExtensionsKt.invisible(imageView2);
        PAGView pAGView3 = this.pagMentionGuide;
        if (pAGView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pagMentionGuide");
            pAGView3 = null;
        }
        ViewExtensionsKt.visible(pAGView3);
        PAGView pAGView4 = this.pagMentionGuide;
        if (pAGView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pagMentionGuide");
            pAGView4 = null;
        }
        pAGView4.setPath("assets://pag/mention_publish_guide.pag");
        PAGView pAGView5 = this.pagMentionGuide;
        if (pAGView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pagMentionGuide");
            pAGView5 = null;
        }
        pAGView5.setRepeatCount(1);
        PAGView pAGView6 = this.pagMentionGuide;
        if (pAGView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pagMentionGuide");
            pAGView6 = null;
        }
        PAGViewExtensionsKt.safePlay(pAGView6);
        PAGView pAGView7 = this.pagMentionGuide;
        if (pAGView7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pagMentionGuide");
        } else {
            pAGView = pAGView7;
        }
        pAGView.setOnTouchListener(new View.OnTouchListener() { // from class: com.tmall.campus.community.post.ui.NormalPostView$$ExternalSyntheticLambda0
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return NormalPostView.initMentionGuide$lambda$17(this.f$0, view, motionEvent);
            }
        });
    }

    public static final boolean initMentionGuide$lambda$17(NormalPostView this$0, View view, MotionEvent motionEvent) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (motionEvent.getAction() == 1) {
            this$0.onMentionButtonClick();
        }
        return true;
    }

    public final void hideMentionGuide() {
        ImageView imageView = this.ivMention;
        PAGView pAGView = null;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivMention");
            imageView = null;
        }
        ViewExtensionsKt.visible(imageView);
        PAGView pAGView2 = this.pagMentionGuide;
        if (pAGView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pagMentionGuide");
        } else {
            pAGView = pAGView2;
        }
        ViewExtensionsKt.gone(pAGView);
        KVPreferences.INSTANCE.put("publish_mention_guide", Boolean.TRUE);
    }

    public static /* synthetic */ void showMentionDialog$default(NormalPostView normalPostView, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        normalPostView.showMentionDialog(z);
    }

    public final void showMentionDialog(boolean fromAtInput) {
        List<MentionUserInfo> listEmptyList;
        Context context = getContext();
        FragmentActivity fragmentActivity = context instanceof FragmentActivity ? (FragmentActivity) context : null;
        if (fragmentActivity == null) {
            return;
        }
        MentionManager mentionManager = this.mentionManager;
        if (mentionManager == null || (listEmptyList = mentionManager.getMentionUsers()) == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        MentionUserDialog mentionUserDialogNewInstance = MentionUserDialog.INSTANCE.newInstance(listEmptyList);
        mentionUserDialogNewInstance.setOnConfirmListener(new Function1<List<? extends MentionUserInfo>, Unit>() { // from class: com.tmall.campus.community.post.ui.NormalPostView$showMentionDialog$1$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(List<? extends MentionUserInfo> list) {
                invoke2((List<MentionUserInfo>) list);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull List<MentionUserInfo> selectedUsers) {
                Intrinsics.checkNotNullParameter(selectedUsers, "selectedUsers");
                MentionManager mentionManager2 = this.this$0.mentionManager;
                if (mentionManager2 != null) {
                    mentionManager2.syncMentionUsers(selectedUsers);
                }
                this.this$0.updateMentionButtonState();
            }
        });
        if (fromAtInput) {
            mentionUserDialogNewInstance.setOnCancelListener(new Function0<Unit>() { // from class: com.tmall.campus.community.post.ui.NormalPostView$showMentionDialog$1$2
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
                    MentionManager mentionManager2 = this.this$0.mentionManager;
                    if (mentionManager2 != null) {
                        mentionManager2.onMentionCancelled();
                    }
                }
            });
        }
        FragmentManager supportFragmentManager = fragmentActivity.getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        mentionUserDialogNewInstance.show(supportFragmentManager, "mention_user_dialog");
    }

    public final void updateMentionButtonState() {
        MentionManager mentionManager = this.mentionManager;
        boolean z = false;
        if (mentionManager != null && mentionManager.isFull()) {
            z = true;
        }
        getFlMention().setEnabled(true);
        ImageView imageView = this.ivMention;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivMention");
            imageView = null;
        }
        imageView.setEnabled(!z);
    }

    public final void onMentionButtonClick() {
        Logger.viewClick$default(Logger.INSTANCE, "Page_post_exact", BlockEnum.POST_MENTION_BUTTON.getBlock(), null, 4, null);
        hideMentionGuide();
        MentionManager mentionManager = this.mentionManager;
        if (mentionManager != null && mentionManager.isFull()) {
            ToastUtils.showToast$default(Resource.getString(com.tmall.common.community.R$string.mention_max_toast), 0, 2, null);
        } else {
            showMentionDialog$default(this, false, 1, null);
        }
    }

    public final void initRecordingFileWave() {
        PAGView pAGView = this.pagAudioWave;
        PAGView pAGView2 = null;
        if (pAGView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pagAudioWave");
            pAGView = null;
        }
        pAGView.setPath("assets://pag/audio_play_wave.pag");
        PAGView pAGView3 = this.pagAudioWave;
        if (pAGView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pagAudioWave");
        } else {
            pAGView2 = pAGView3;
        }
        pAGView2.setRepeatCount(-1);
    }

    @SuppressLint({"SetTextI18n"})
    public final void showAudioFile(String filePath) {
        int dp200;
        getFlCreateVote().setActivated(false);
        enablePostBtn();
        int audioDuration = MediaPlayer.INSTANCE.getAudioDuration(filePath);
        LinearLayout linearLayout = this.llAudio;
        LinearLayout linearLayout2 = null;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("llAudio");
            linearLayout = null;
        }
        ViewExtensionsKt.visible(linearLayout);
        TextView textView = this.tvAudioTime;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvAudioTime");
            textView = null;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(audioDuration);
        sb.append('s');
        textView.setText(sb.toString());
        LinearLayout linearLayout3 = this.llAudio;
        if (linearLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("llAudio");
            linearLayout3 = null;
        }
        ViewGroup.LayoutParams layoutParams = linearLayout3.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
        if (2 <= audioDuration && audioDuration < 11) {
            dp200 = getDp90();
        } else if (11 <= audioDuration && audioDuration < 31) {
            dp200 = getDp120();
        } else {
            dp200 = getDp200();
        }
        ((ViewGroup.MarginLayoutParams) layoutParams2).width = dp200;
        LinearLayout linearLayout4 = this.llAudio;
        if (linearLayout4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("llAudio");
        } else {
            linearLayout2 = linearLayout4;
        }
        linearLayout2.setLayoutParams(layoutParams2);
        initRecordingFileWave();
    }

    public final void registerListener() {
        ViewExtensionsKt.setOnThrottleClickListener(getBtnPost(), new Function0<Unit>() { // from class: com.tmall.campus.community.post.ui.NormalPostView.registerListener.1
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
                NormalPostView.this.onPublishClick();
            }
        });
        ViewExtensionsKt.setOnThrottleClickListener(getFlTopic(), new Function0<Unit>() { // from class: com.tmall.campus.community.post.ui.NormalPostView.registerListener.2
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
                Logger.viewClick$default(Logger.INSTANCE, "Page_post_exact", BlockEnum.POST_TOPIC_BUTTON.getBlock(), null, 4, null);
                NormalPostView.this.onParticipateTopicClick();
            }
        });
        getCbSameSchool().setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.tmall.campus.community.post.ui.NormalPostView$$ExternalSyntheticLambda2
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                NormalPostView.registerListener$lambda$19(compoundButton, z);
            }
        });
        ViewExtensionsKt.setOnThrottleClickListener(getLlSameSchool(), new Function0<Unit>() { // from class: com.tmall.campus.community.post.ui.NormalPostView.registerListener.4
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
                NormalPostView.this.getCbSameSchool().setChecked(!NormalPostView.this.getCbSameSchool().isChecked());
            }
        });
        ViewExtensionsKt.setOnThrottleClickListener(getFlCreateVote(), new Function0<Unit>() { // from class: com.tmall.campus.community.post.ui.NormalPostView.registerListener.5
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
                Logger.viewClick$default(Logger.INSTANCE, "Page_post_exact", BlockEnum.CREATE_VOTE.getBlock(), null, 4, null);
                NormalPostView.this.onCreateVoteClick();
            }
        });
        FrameLayout frameLayout = this.flDeleteVote;
        FrameLayout frameLayout2 = null;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("flDeleteVote");
            frameLayout = null;
        }
        ViewExtensionsKt.setOnThrottleClickListener(frameLayout, new Function0<Unit>() { // from class: com.tmall.campus.community.post.ui.NormalPostView.registerListener.6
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
                NormalPostView normalPostView = NormalPostView.this;
                Context context = normalPostView.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                normalPostView.onDeleteVoteClick(context);
            }
        });
        LinearLayout linearLayout = this.llVote;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("llVote");
            linearLayout = null;
        }
        ViewExtensionsKt.setOnThrottleClickListener(linearLayout, new Function0<Unit>() { // from class: com.tmall.campus.community.post.ui.NormalPostView.registerListener.7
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
                NormalPostView.this.onCreateVoteClick();
            }
        });
        ViewExtensionsKt.setOnThrottleClickListener(getFlEmoji(), new Function0<Unit>() { // from class: com.tmall.campus.community.post.ui.NormalPostView.registerListener.8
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
                NormalPostView.this.switchExpressionBoard();
            }
        });
        ViewExtensionsKt.setOnThrottleClickListener(getLlSystemPost(), new Function0<Unit>() { // from class: com.tmall.campus.community.post.ui.NormalPostView.registerListener.9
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
                NormalPostView.this.openSystemPost();
            }
        });
        ViewExtensionsKt.setOnThrottleClickListener(getFlMention(), new Function0<Unit>() { // from class: com.tmall.campus.community.post.ui.NormalPostView.registerListener.10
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
                NormalPostView.this.onMentionButtonClick();
            }
        });
        ViewExtensionsKt.setOnThrottleClickListener(getFlAudio(), new Function0<Unit>() { // from class: com.tmall.campus.community.post.ui.NormalPostView.registerListener.11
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
                if (NormalPostView.this.voteInfo == null) {
                    NormalPostView.this.switchAudioBoard();
                } else {
                    ToastUtils.showToast$default(Resource.getString(R$string.unable_to_add), 0, 2, null);
                }
            }
        });
        LinearLayout linearLayout2 = this.llAudio;
        if (linearLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("llAudio");
            linearLayout2 = null;
        }
        ViewExtensionsKt.setOnThrottleClickListener(linearLayout2, new Function0<Unit>() { // from class: com.tmall.campus.community.post.ui.NormalPostView.registerListener.12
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
                if (NormalPostView.this.isAudioPlaying) {
                    NormalPostView.this.stopPlayAudioFile();
                } else {
                    NormalPostView.this.playAudioFile();
                }
            }
        });
        FrameLayout frameLayout3 = this.flDeleteAudio;
        if (frameLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("flDeleteAudio");
        } else {
            frameLayout2 = frameLayout3;
        }
        ViewExtensionsKt.setOnThrottleClickListener(frameLayout2, new Function0<Unit>() { // from class: com.tmall.campus.community.post.ui.NormalPostView.registerListener.13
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
                NormalPostView.this.onDeleteAudioClick();
            }
        });
    }

    public static final void registerListener$lambda$19(CompoundButton compoundButton, boolean z) {
        if (z) {
            Logger.viewClick$default(Logger.INSTANCE, "Page_post_exact", BlockEnum.POST_SAME_CAMPUS_BUTTON.getBlock(), null, 4, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onPublishClick() {
        int i = this.selectedMediaFileSize;
        int i2 = this.minPicSize;
        if (i < i2) {
            ToastUtils.showToast$default(Resource.getString(R$string.min_pics_tip, String.valueOf(i2)), 0, 2, null);
            return;
        }
        SelectPicAdapter selectPicAdapter = this.picAdapter;
        if (selectPicAdapter != null && selectPicAdapter.isPicWHInvalid()) {
            ToastUtils.showToast$default(Resource.getString(R$string.pic_incorrect_size_tip), 0, 2, null);
        } else {
            Logger.viewClick$default(Logger.INSTANCE, "Page_post_exact", BlockEnum.POST_FIND_NOW.getBlock(), null, 4, null);
            combineRequestAndExecute();
        }
    }

    public final void onDeleteVoteClick(Context context) {
        AppCompatActivity appCompatActivity = context instanceof AppCompatActivity ? (AppCompatActivity) context : null;
        if (appCompatActivity != null) {
            NormalConfirmDialog normalConfirmDialogNewInstance = NormalConfirmDialog.INSTANCE.newInstance(Resource.getString(R$string.vote_confirm_delete), Resource.getString(R$string.vote_delete_content), Resource.getString(com.tmall.campus.p1499ui.R$string.btn_positive_text), Resource.getString(com.tmall.campus.p1499ui.R$string.btn_negative_text));
            normalConfirmDialogNewInstance.setContentGravity(GravityCompat.START);
            normalConfirmDialogNewInstance.setOnDismissListener(new Function1<Boolean, Unit>() { // from class: com.tmall.campus.community.post.ui.NormalPostView$onDeleteVoteClick$1$1$1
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
                        LinearLayout linearLayout = this.this$0.llVote;
                        if (linearLayout == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("llVote");
                            linearLayout = null;
                        }
                        ViewExtensionsKt.gone(linearLayout);
                        this.this$0.voteInfo = null;
                        this.this$0.getFlCreateVote().setSelected(false);
                        this.this$0.getFlAudio().setSelected(false);
                    }
                }
            });
            FragmentManager supportFragmentManager = appCompatActivity.getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
            normalConfirmDialogNewInstance.show(supportFragmentManager, (String) null);
        }
    }

    private final void registerTextWatcher() {
        getEtPost().addTextChangedListener(new TextWatcher() { // from class: com.tmall.campus.community.post.ui.NormalPostView.registerTextWatcher.1
            @Override // android.text.TextWatcher
            public void beforeTextChanged(@Nullable CharSequence s, int start, int count, int after) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(@Nullable CharSequence s, int start, int before, int count) {
                Editable text = NormalPostView.this.getEtPost().getText();
                String string = text.toString();
                if (string.length() > 0 && PostUtils.INSTANCE.isHashTag(string.charAt(string.length() - 1))) {
                    NormalPostView.this.onParticipateTopicClick();
                }
                if (before > 0 && count == 0) {
                    NormalPostView.this.onCharDeleted(start, before);
                }
                if (before == 0 && count > 0) {
                    NormalPostView.this.onCharAdded(start, count);
                }
                if (text.length() > 500) {
                    int selectionEnd = Selection.getSelectionEnd(text);
                    String strSubstring = string.substring(0, 500);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                    NormalPostView.this.getEtPost().setText(strSubstring);
                    Editable text2 = NormalPostView.this.getEtPost().getText();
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
                if (numValueOf != null && numValueOf.intValue() >= 500) {
                    numValueOf = 500;
                }
                TextView textView2 = NormalPostView.this.tvTextCount;
                if (textView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvTextCount");
                } else {
                    textView = textView2;
                }
                textView.setText(Resource.getString(R$string.input_text_count, String.valueOf(numValueOf)));
                NormalPostView.this.enablePostBtn();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onParticipateTopicClick() {
        int size = this.deletableTopicList.size() + this.undeletableTopics.size();
        PostUtils postUtils = PostUtils.INSTANCE;
        if (size >= postUtils.getMaxTopicSize()) {
            ToastUtils.showToast$default(Resource.getString(R$string.max_topic_tip, String.valueOf(postUtils.getMaxTopicSize())), 0, 2, null);
            return;
        }
        Context context = getContext();
        FragmentActivity fragmentActivity = context instanceof FragmentActivity ? (FragmentActivity) context : null;
        if (fragmentActivity != null && this.searchTopicDialog == null) {
            SearchTopicBottomDialog searchTopicBottomDialog = new SearchTopicBottomDialog();
            searchTopicBottomDialog.setOnItemSelected(new Function1<ConfigInfo.TopicInfo, Unit>() { // from class: com.tmall.campus.community.post.ui.NormalPostView$onParticipateTopicClick$1$1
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
                }
            });
            searchTopicBottomDialog.setOnDismissListener(new Function0<Unit>() { // from class: com.tmall.campus.community.post.ui.NormalPostView$onParticipateTopicClick$1$2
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
                    this.this$0.searchTopicDialog = null;
                }
            });
            this.searchTopicDialog = searchTopicBottomDialog;
            FragmentManager supportFragmentManager = fragmentActivity.getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
            searchTopicBottomDialog.show(supportFragmentManager, (String) null);
        }
    }

    public final void handleTopicText(ConfigInfo.TopicInfo topic) {
        String topicName;
        if (topic.getTopicId() == null || (topicName = topic.getTopicName()) == null) {
            return;
        }
        int length = getEtPost().getText().length();
        SpannableString spannableString = new SpannableString('#' + topicName + ' ');
        spannableString.setSpan(new ForegroundColorSpan(Resource.INSTANCE.getColor(R$color.ct_ai_warning)), 0, spannableString.length(), 33);
        getEtPost().append(spannableString);
        this.deletableTopicList.add(new SelectedTopic(topic, new Triple(Integer.valueOf(length), Integer.valueOf(length + spannableString.length() + (-1)), Integer.valueOf(spannableString.length()))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onCharDeleted(int start, int count) {
        try {
            Iterator<SelectedTopic> it = this.deletableTopicList.iterator();
            while (it.hasNext()) {
                SelectedTopic next = it.next();
                Triple<Integer, Integer, Integer> indexTriple = next.getIndexTriple();
                int iIntValue = indexTriple.getFirst().intValue();
                if (start <= indexTriple.getSecond().intValue() && iIntValue <= start) {
                    Editable text = getEtPost().getText();
                    if ((indexTriple.getSecond().intValue() - indexTriple.getFirst().intValue()) + 1 != indexTriple.getThird().intValue()) {
                        next.setIndexTriple(new Triple<>(indexTriple.getFirst(), Integer.valueOf(indexTriple.getSecond().intValue() - count), indexTriple.getThird()));
                    } else {
                        it.remove();
                        for (SelectedTopic selectedTopic : this.deletableTopicList) {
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
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onCharAdded(int start, int count) {
        try {
            List<SelectedTopic> list = this.deletableTopicList;
            ArrayList<Triple> arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((SelectedTopic) it.next()).getIndexTriple());
            }
            int i = 0;
            boolean z = false;
            for (Triple triple : arrayList) {
                int iIntValue = ((Number) triple.getFirst()).intValue() + 1;
                if (start <= ((Number) triple.getSecond()).intValue() && iIntValue <= start) {
                    z = true;
                }
            }
            if (z) {
                Editable text = getEtPost().getText();
                for (Object obj : this.deletableTopicList) {
                    int i2 = i + 1;
                    if (i < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    Triple<Integer, Integer, Integer> indexTriple = ((SelectedTopic) obj).getIndexTriple();
                    if (start > indexTriple.getFirst().intValue() && start <= indexTriple.getSecond().intValue()) {
                        this.deletableTopicList.get(i).setIndexTriple(new Triple<>(indexTriple.getFirst(), Integer.valueOf(indexTriple.getSecond().intValue() + count), indexTriple.getThird()));
                        text.delete(start, start + count);
                    }
                    i = i2;
                }
                return;
            }
            for (Object obj2 : this.deletableTopicList) {
                int i3 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                Triple<Integer, Integer, Integer> indexTriple2 = ((SelectedTopic) obj2).getIndexTriple();
                if (start <= indexTriple2.getFirst().intValue()) {
                    this.deletableTopicList.get(i).setIndexTriple(new Triple<>(Integer.valueOf(indexTriple2.getFirst().intValue() + count), Integer.valueOf(indexTriple2.getSecond().intValue() + count), indexTriple2.getThird()));
                }
                i = i3;
            }
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onTopicSelected(ConfigInfo.TopicInfo topic) {
        String topicId;
        if (topic == null || (topicId = topic.getTopicId()) == null || StringsKt__StringsJVMKt.isBlank(topicId)) {
            return;
        }
        Editable text = getEtPost().getText();
        String string = text.toString();
        if (text.length() != 0 && PostUtils.INSTANCE.isHashTag(string.charAt(string.length() - 1))) {
            text.delete(text.length() - 1, text.length());
        }
        int length = getEtPost().getText().toString().length();
        String str = '#' + topic.getTopicName() + ' ';
        SpannableString spannableString = new SpannableString(str);
        spannableString.setSpan(new ForegroundColorSpan(Resource.INSTANCE.getColor(R$color.ct_ai_warning)), 0, str.length(), 33);
        getEtPost().append(spannableString);
        this.deletableTopicList.add(new SelectedTopic(topic, new Triple(Integer.valueOf(length), Integer.valueOf((length + str.length()) - 1), Integer.valueOf(str.length()))));
    }

    public final void openSystemPost() {
        SystemPostActivity.Companion companion = SystemPostActivity.INSTANCE;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        companion.start(context, this.publishConfig);
    }

    public final void registerFocusChange() {
        getEtPost().setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.tmall.campus.community.post.ui.NormalPostView$$ExternalSyntheticLambda1
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z) {
                NormalPostView.registerFocusChange$lambda$29(this.f$0, view, z);
            }
        });
    }

    public static final void registerFocusChange$lambda$29(NormalPostView this$0, View view, boolean z) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        TextView textView = null;
        if (z) {
            TextView textView2 = this$0.tvTextCount;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvTextCount");
            } else {
                textView = textView2;
            }
            ViewExtensionsKt.visible(textView);
            return;
        }
        Editable text = this$0.getEtPost().getText();
        Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
        if (text.length() == 0) {
            TextView textView3 = this$0.tvTextCount;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvTextCount");
            } else {
                textView = textView3;
            }
            ViewExtensionsKt.gone(textView);
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.community.post.ui.NormalPostView$toSelectMediaFiles$1 */
    /* JADX INFO: compiled from: NormalPostView.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.community.post.ui.NormalPostView$toSelectMediaFiles$1", m86453f = "NormalPostView.kt", m86454i = {1}, m86455l = {834, 839}, m86456m = "invokeSuspend", m86457n = {"filterResultList"}, m86458s = {"L$0"})
    @SourceDebugExtension({"SMAP\nNormalPostView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NormalPostView.kt\ncom/tmall/campus/community/post/ui/NormalPostView$toSelectMediaFiles$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,1245:1\n1855#2,2:1246\n*S KotlinDebug\n*F\n+ 1 NormalPostView.kt\ncom/tmall/campus/community/post/ui/NormalPostView$toSelectMediaFiles$1\n*L\n837#1:1246,2\n*E\n"})
    public static final class C218151 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Context $context;
        final /* synthetic */ int $max;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        final /* synthetic */ NormalPostView this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C218151(int i, Context context, NormalPostView normalPostView, Continuation<? super C218151> continuation) {
            super(2, continuation);
            this.$max = i;
            this.$context = context;
            this.this$0 = normalPostView;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C218151(this.$max, this.$context, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C218151) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Removed duplicated region for block: B:18:0x0067  */
        /* JADX WARN: Removed duplicated region for block: B:34:0x00ab  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x0086 -> B:21:0x0089). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objOpenCameraAndGallery;
            Iterator it;
            List<MediaFile> list;
            Context context;
            String filePath;
            String mimeType;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                PostUtils postUtils = PostUtils.INSTANCE;
                int i2 = this.$max;
                Context context2 = this.$context;
                this.label = 1;
                objOpenCameraAndGallery = postUtils.openCameraAndGallery(i2, context2, true, this);
                if (objOpenCameraAndGallery == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else if (i == 1) {
                ResultKt.throwOnFailure(obj);
                objOpenCameraAndGallery = obj;
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Iterator it2 = (Iterator) this.L$2;
                Context context3 = (Context) this.L$1;
                List<MediaFile> list2 = (List) this.L$0;
                ResultKt.throwOnFailure(obj);
                it = it2;
                context = context3;
                list = list2;
                Object objVerifyAndCompressFile = obj;
                MediaFile mediaFile = (MediaFile) objVerifyAndCompressFile;
                if (mediaFile != null && (filePath = mediaFile.getFilePath()) != null && !StringsKt__StringsJVMKt.isBlank(filePath) && (mimeType = mediaFile.getMimeType()) != null && !StringsKt__StringsJVMKt.isBlank(mimeType)) {
                    list.add(mediaFile);
                }
                if (it.hasNext()) {
                    String str = (String) it.next();
                    PhotoSelector photoSelector = PhotoSelector.INSTANCE;
                    this.L$0 = list;
                    this.L$1 = context;
                    this.L$2 = it;
                    this.label = 2;
                    objVerifyAndCompressFile = photoSelector.verifyAndCompressFile(context, str, (24 & 4) != 0 ? false : true, (24 & 8) != 0 ? false : false, (24 & 16) != 0 ? 52420000L : 0L, this);
                    if (objVerifyAndCompressFile == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    MediaFile mediaFile2 = (MediaFile) objVerifyAndCompressFile;
                    if (mediaFile2 != null) {
                        list.add(mediaFile2);
                    }
                    if (it.hasNext()) {
                        this.this$0.selectedMediaFiles.addAll(list);
                        if (this.this$0.selectedMediaFileSize == 0) {
                            SelectPicAdapter selectPicAdapter = this.this$0.picAdapter;
                            if (selectPicAdapter != null) {
                                selectPicAdapter.setData(list);
                            }
                        } else {
                            SelectPicAdapter selectPicAdapter2 = this.this$0.picAdapter;
                            if (selectPicAdapter2 != null) {
                                selectPicAdapter2.addData(list);
                            }
                        }
                        return Unit.INSTANCE;
                    }
                }
            }
            List list3 = (List) objOpenCameraAndGallery;
            if (true ^ list3.isEmpty()) {
                ArrayList arrayList = new ArrayList();
                Context context4 = this.$context;
                it = list3.iterator();
                list = arrayList;
                context = context4;
                if (it.hasNext()) {
                }
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void toSelectMediaFiles(int max, Context context) {
        CoroutineExtensionsKt.launch$default(context, Dispatchers.getMain(), (CoroutineStart) null, new C218151(max, context, this, null), 2, (Object) null);
    }

    private final void updatePicRecyclerView() {
        SelectPicAdapter selectPicAdapter;
        if (this.selectedMediaFileSize <= 0 || (selectPicAdapter = this.picAdapter) == null) {
            return;
        }
        selectPicAdapter.setData(this.selectedMediaFiles);
    }

    public final void onCreateVoteClick() {
        if (!getFlCreateVote().isActivated()) {
            ToastUtils.showToast$default(Resource.getString(R$string.unable_to_add), 0, 2, null);
            return;
        }
        Context context = getContext();
        AppCompatActivity appCompatActivity = context instanceof AppCompatActivity ? (AppCompatActivity) context : null;
        if (appCompatActivity != null) {
            VoteDialogFragment voteDialogFragmentNewInstance = VoteDialogFragment.INSTANCE.newInstance(this.voteInfo);
            voteDialogFragmentNewInstance.setOnDismissListener(new Function1<VoteInfo, Unit>() { // from class: com.tmall.campus.community.post.ui.NormalPostView$onCreateVoteClick$1$1$1
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(VoteInfo voteInfo) {
                    invoke2(voteInfo);
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(@Nullable VoteInfo voteInfo) {
                    if (voteInfo != null) {
                        this.this$0.voteInfo = voteInfo;
                        this.this$0.showVoteInfo();
                    }
                }
            });
            FragmentManager supportFragmentManager = appCompatActivity.getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
            voteDialogFragmentNewInstance.show(supportFragmentManager, "create_vote");
        }
    }

    public final void showVoteInfo() {
        VoteInfo voteInfo = this.voteInfo;
        if (voteInfo != null) {
            LinearLayout linearLayout = this.llVote;
            TextView textView = null;
            if (linearLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("llVote");
                linearLayout = null;
            }
            ViewExtensionsKt.visible(linearLayout);
            getFlAudio().setSelected(true);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(voteInfo.getVoteTitle());
            spannableStringBuilder.insert(0, (CharSequence) new SpannableString(TextNode.PADDING_TEXT));
            Bitmap bitmapDecodeResource = BitmapFactory.decodeResource(getContext().getResources(), R$drawable.ic_post_vote);
            Intrinsics.checkNotNull(bitmapDecodeResource);
            Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmapDecodeResource, DimensionExtensionsKt.getMargin16(), DimensionExtensionsKt.getMargin16(), false);
            Intrinsics.checkNotNullExpressionValue(bitmapCreateScaledBitmap, "createScaledBitmap(this, width, height, filter)");
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            Intrinsics.checkNotNull(bitmapCreateScaledBitmap);
            spannableStringBuilder.setSpan(new CenterImageSpan(context, bitmapCreateScaledBitmap), 0, 1, 33);
            spannableStringBuilder.setSpan(new CustomLineHeightSpan(60), 0, spannableStringBuilder.length(), 33);
            TextView textView2 = this.tvVote;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvVote");
            } else {
                textView = textView2;
            }
            textView.setText(spannableStringBuilder);
            getFlCreateVote().setSelected(true);
        }
    }

    public final void combineRequestAndExecute() {
        boolean z;
        String str;
        String str2;
        try {
            composeTopics();
            String strComposeContent = composeContent();
            PostUtils postUtils = PostUtils.INSTANCE;
            List<SelectedTopic> listHandleLineBreakAndSpace = postUtils.handleLineBreakAndSpace(strComposeContent, this.selectedTopicList);
            this.selectedTopicList.addAll(listHandleLineBreakAndSpace);
            if (strComposeContent.length() >= this.minContentNumber || !((str2 = this.voiceFile) == null || StringsKt__StringsJVMKt.isBlank(str2))) {
                String strRemoveLineBreakAndSpace = StringExtensionsKt.removeLineBreakAndSpace(strComposeContent);
                MentionManager mentionManager = this.mentionManager;
                List<MentionItemParam> mentionList = mentionManager != null ? mentionManager.getMentionList(strRemoveLineBreakAndSpace, getContentPrefixLength()) : null;
                List<MentionItemParam> list = mentionList;
                String jSONString = (list == null || list.isEmpty()) ? null : JSON.toJSONString(mentionList);
                String str3 = "其他 " + Resource.getString(R$string.post_title_separator) + ' ';
                String campusId = SchoolUtils.INSTANCE.getCampusId();
                Long longOrNull = campusId != null ? StringsKt__StringNumberConversionsKt.toLongOrNull(campusId) : null;
                String jSONString2 = JSON.toJSONString(postUtils.transformTopicRequest(listHandleLineBreakAndSpace));
                Boolean boolValueOf = Boolean.valueOf(getCbSameSchool().isChecked());
                String jSONString3 = JSON.toJSONString(this.voteInfo);
                PostInfo.LinkTag linkTag = this.hyperLink;
                String jSONString4 = JSON.toJSONString(linkTag != null ? postUtils.transformLinkRequest(linkTag) : null);
                Integer intOrNull = (!CollectionsKt___CollectionsKt.contains(this.selectedMediaFiles, this.aiPhotoPath) || (str = this.aiPhotoStyleId) == null) ? null : StringsKt__StringNumberConversionsKt.toIntOrNull(str);
                PublishConfig publishConfig = this.publishConfig;
                String serverExtra = publishConfig != null ? publishConfig.getServerExtra() : null;
                String str4 = this.voiceFile;
                CustomPostLocalRequest customPostLocalRequest = new CustomPostLocalRequest(new CustomPostRequest(1, 9L, null, null, str3, strRemoveLineBreakAndSpace, null, longOrNull, jSONString2, boolValueOf, jSONString3, jSONString4, intOrNull, serverExtra, null, Boolean.valueOf(str4 != null && (StringsKt__StringsJVMKt.isBlank(str4) ^ true)), jSONString), null, null);
                List<MediaFile> list2 = this.selectedMediaFiles;
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
                int i = 0;
                for (Object obj : list2) {
                    int i2 = i + 1;
                    if (i < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    ((MediaFile) obj).setIndex(i);
                    arrayList.add(Unit.INSTANCE);
                    i = i2;
                }
                customPostLocalRequest.setMediaFiles(this.selectedMediaFiles.size() <= 9 ? this.selectedMediaFiles : this.selectedMediaFiles.subList(0, 9));
                customPostLocalRequest.setAudioFile(new MediaFile(this.voiceFile, "audio", this.selectedMediaFiles.size()));
                Context context = getContext();
                BaseActivity baseActivity = context instanceof BaseActivity ? (BaseActivity) context : null;
                if (!this.syncMode) {
                    AsyncPublishHelper.INSTANCE.publishPost(PublishType.CUSTOM_POST, customPostLocalRequest);
                    if (!this.backToMainPage) {
                        if (baseActivity != null) {
                            baseActivity.finish();
                            return;
                        }
                        return;
                    } else {
                        PostUtils postUtils2 = PostUtils.INSTANCE;
                        Context context2 = getContext();
                        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                        postUtils2.backToMainPage(context2);
                        return;
                    }
                }
                Job job = this.publishJob;
                if (job != null) {
                    if (job != null) {
                        z = true;
                        if (job.isCompleted()) {
                        }
                    } else {
                        z = true;
                    }
                    Job job2 = this.publishJob;
                    if (job2 == null || job2.isCancelled() != z) {
                        return;
                    }
                }
                this.publishJob = baseActivity != null ? CoroutineExtensionsKt.launch$default((AppCompatActivity) baseActivity, (CoroutineContext) Dispatchers.getMain(), (CoroutineStart) null, (Function2) new C217971(baseActivity, customPostLocalRequest, this, null), 2, (Object) null) : null;
            }
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.community.post.ui.NormalPostView$combineRequestAndExecute$1 */
    /* JADX INFO: compiled from: NormalPostView.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.community.post.ui.NormalPostView$combineRequestAndExecute$1", m86453f = "NormalPostView.kt", m86454i = {}, m86455l = {952}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    @SourceDebugExtension({"SMAP\nNormalPostView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NormalPostView.kt\ncom/tmall/campus/community/post/ui/NormalPostView$combineRequestAndExecute$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1245:1\n1#2:1246\n*E\n"})
    public static final class C217971 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ BaseActivity $activity;
        final /* synthetic */ CustomPostLocalRequest $customPostLocalRequest;
        int label;
        final /* synthetic */ NormalPostView this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C217971(BaseActivity baseActivity, CustomPostLocalRequest customPostLocalRequest, NormalPostView normalPostView, Continuation<? super C217971> continuation) {
            super(2, continuation);
            this.$activity = baseActivity;
            this.$customPostLocalRequest = customPostLocalRequest;
            this.this$0 = normalPostView;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C217971(this.$activity, this.$customPostLocalRequest, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C217971) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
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
                PublishType publishType = PublishType.CUSTOM_POST;
                CustomPostLocalRequest customPostLocalRequest = this.$customPostLocalRequest;
                this.label = 1;
                obj = syncPublishHelper.publishPost(publishType, customPostLocalRequest, this);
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

    public final String composeContent() {
        String linkTitle;
        StringBuilder sb = new StringBuilder();
        PostInfo.LinkTag linkTag = this.hyperLink;
        if (linkTag != null && (linkTitle = linkTag.getLinkTitle()) != null) {
            sb.append(linkTitle + ' ');
        }
        sb.append((CharSequence) this.undeletableTopicStr);
        sb.append((CharSequence) getEtPost().getText());
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    private final int getContentPrefixLength() {
        String linkTitle;
        String linkTitle2;
        PostInfo.LinkTag linkTag = this.hyperLink;
        int length = 0;
        if (linkTag != null && (linkTitle = linkTag.getLinkTitle()) != null && linkTitle.length() > 0) {
            PostInfo.LinkTag linkTag2 = this.hyperLink;
            if (linkTag2 != null && (linkTitle2 = linkTag2.getLinkTitle()) != null) {
                length = linkTitle2.length();
            }
            length++;
        }
        return length + this.undeletableTopicStr.length();
    }

    public final void composeTopics() {
        this.selectedTopicList.clear();
        int length = this.undeletableTopicStr.length();
        int contentPrefixLength = getContentPrefixLength() - length;
        for (SelectedTopic selectedTopic : this.deletableTopicList) {
            Triple<Integer, Integer, Integer> indexTriple = selectedTopic.getIndexTriple();
            this.selectedTopicList.add(new SelectedTopic(selectedTopic.getTopic(), new Triple(Integer.valueOf(indexTriple.getFirst().intValue() + length), Integer.valueOf(indexTriple.getSecond().intValue() + length), indexTriple.getThird())));
        }
        StringBuilder sb = new StringBuilder();
        for (ConfigInfo.TopicInfo topicInfo : this.undeletableTopics) {
            int length2 = sb.length();
            String str = '#' + topicInfo.getTopicName() + ' ';
            sb.append(str);
            this.selectedTopicList.add(0, new SelectedTopic(topicInfo, new Triple(Integer.valueOf(length2), Integer.valueOf((length2 + str.length()) - 1), Integer.valueOf(str.length()))));
        }
        for (SelectedTopic selectedTopic2 : this.selectedTopicList) {
            Triple<Integer, Integer, Integer> indexTriple2 = selectedTopic2.getIndexTriple();
            selectedTopic2.setIndexTriple(new Triple<>(Integer.valueOf(indexTriple2.getFirst().intValue() + contentPrefixLength), Integer.valueOf(indexTriple2.getSecond().intValue() + contentPrefixLength), indexTriple2.getThird()));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void enablePostBtn() {
        getBtnPost().setEnabled(getEtPost().getText().length() >= this.minContentNumber || this.voiceFile != null);
    }

    public static /* synthetic */ void showExpressionBoard$default(NormalPostView normalPostView, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        normalPostView.showExpressionBoard(z);
    }

    private final void showExpressionBoard(boolean anim) {
        Logger.viewClick$default(Logger.INSTANCE, "Page_post_exact", BlockEnum.POST_EMOJI_BUTTON.getBlock(), null, 4, null);
        hideAudioBoard();
        SoftKeyBoardHelper softKeyBoardHelper = this.keyboardHelper;
        if (softKeyBoardHelper != null) {
            softKeyBoardHelper.hideKeyboard(getEtPost().getWindowToken());
        }
        modifyTopMargin(DimensionExtensionsKt.getMargin20());
        ImageView imageView = this.ivEmoji;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivEmoji");
            imageView = null;
        }
        imageView.setImageResource(R$drawable.ic_keyboard_small);
        this.isShowingExpression = true;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        CoroutineExtensionsKt.launch$default(context, Dispatchers.getMain(), (CoroutineStart) null, new C218141(anim, null), 2, (Object) null);
    }

    /* JADX INFO: renamed from: com.tmall.campus.community.post.ui.NormalPostView$showExpressionBoard$1 */
    /* JADX INFO: compiled from: NormalPostView.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.community.post.ui.NormalPostView$showExpressionBoard$1", m86453f = "NormalPostView.kt", m86454i = {}, m86455l = {1030}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C218141 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ boolean $anim;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C218141(boolean z, Continuation<? super C218141> continuation) {
            super(2, continuation);
            this.$anim = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return NormalPostView.this.new C218141(this.$anim, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C218141) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (DelayKt.delay(100L, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            NormalPostView.this.moveBottomLayoutDown();
            if (this.$anim) {
                NormalPostView.this.getExpressionBoard().animateShow();
            } else {
                NormalPostView.this.getExpressionBoard().show();
            }
            return Unit.INSTANCE;
        }
    }

    private final void hideExpressionBoard() {
        this.isShowingExpression = false;
        ImageView imageView = this.ivEmoji;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivEmoji");
            imageView = null;
        }
        imageView.setImageResource(R$drawable.ic_emoji_small);
        getExpressionBoard().hide();
    }

    public final void showAudioBoard() {
        this.isShowingAudio = true;
        SoftKeyBoardHelper softKeyBoardHelper = this.keyboardHelper;
        if (softKeyBoardHelper != null) {
            softKeyBoardHelper.hideKeyboard(getEtPost().getWindowToken());
        }
        hideExpressionBoard();
        modifyTopMargin(DimensionExtensionsKt.getMargin20());
        ImageView imageView = this.ivAudio;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivAudio");
            imageView = null;
        }
        imageView.setImageResource(R$drawable.ic_keyboard_small);
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        CoroutineExtensionsKt.launch$default(context, Dispatchers.getMain(), (CoroutineStart) null, new C218131(null), 2, (Object) null);
    }

    /* JADX INFO: renamed from: com.tmall.campus.community.post.ui.NormalPostView$showAudioBoard$1 */
    /* JADX INFO: compiled from: NormalPostView.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.community.post.ui.NormalPostView$showAudioBoard$1", m86453f = "NormalPostView.kt", m86454i = {}, m86455l = {1054}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C218131 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C218131(Continuation<? super C218131> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return NormalPostView.this.new C218131(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C218131) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (DelayKt.delay(100L, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            NormalPostView.this.moveBottomLayoutDown();
            NormalPostView.this.getAudioBoard().show();
            return Unit.INSTANCE;
        }
    }

    public final void hideAudioBoard() {
        getAudioBoard().hide();
        boolean z = false;
        this.isShowingAudio = false;
        ImageView imageView = this.ivAudio;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivAudio");
            imageView = null;
        }
        imageView.setImageResource(com.tmall.campus.p1499ui.R$drawable.selector_audio);
        FrameLayout flAudio = getFlAudio();
        if (this.voiceFile != null && (!StringsKt__StringsJVMKt.isBlank(r2))) {
            z = true;
        }
        flAudio.setSelected(z);
        if (this.isShowingAudio || this.isShowingExpression) {
            return;
        }
        restoreBottomLayout();
    }

    public final void playAudioFile() {
        String str = this.voiceFile;
        if (str == null || StringsKt__StringsJVMKt.isBlank(str)) {
            return;
        }
        getMediaPlayer().setPlaybackListener(new MediaPlayer.PlaybackListener() { // from class: com.tmall.campus.community.post.ui.NormalPostView.playAudioFile.1
            @Override // com.tmall.common.community.MediaPlayer.PlaybackListener
            public void onPlaybackStart() {
                Log.d("NormalPostView", "onPlaybackStart: ");
                NormalPostView.this.showAudioPlayState();
            }

            @Override // com.tmall.common.community.MediaPlayer.PlaybackListener
            public void onPlaybackError(@NotNull String error) {
                Intrinsics.checkNotNullParameter(error, "error");
                Log.d("NormalPostView", "onPlaybackError: ");
                NormalPostView.this.showAudioIdleState();
            }

            @Override // com.tmall.common.community.MediaPlayer.PlaybackListener
            public void onPlaybackPause() {
                Log.d("NormalPostView", "onPlaybackPause: ");
                NormalPostView.this.showAudioIdleState();
            }

            @Override // com.tmall.common.community.MediaPlayer.PlaybackListener
            public void onPlaybackResume() {
                Log.d("NormalPostView", "onPlaybackResume: ");
                NormalPostView.this.showAudioPlayState();
            }

            @Override // com.tmall.common.community.MediaPlayer.PlaybackListener
            public void onPlaybackComplete() {
                Log.d("NormalPostView", "onPlaybackComplete: ");
                NormalPostView.this.showAudioIdleState();
            }
        });
        String str2 = this.voiceFile;
        if (str2 != null) {
            MediaPlayer.playAudio$default(getMediaPlayer(), str2, false, 2, null);
        }
    }

    public final void stopPlayAudioFile() {
        getMediaPlayer().stop();
        showAudioIdleState();
    }

    public final void showAudioIdleState() {
        this.isAudioPlaying = false;
        ImageView imageView = this.ivFileWave;
        PAGView pAGView = null;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivFileWave");
            imageView = null;
        }
        ViewExtensionsKt.visible(imageView);
        PAGView pAGView2 = this.pagAudioWave;
        if (pAGView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pagAudioWave");
            pAGView2 = null;
        }
        pAGView2.stop();
        PAGView pAGView3 = this.pagAudioWave;
        if (pAGView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pagAudioWave");
        } else {
            pAGView = pAGView3;
        }
        ViewExtensionsKt.gone(pAGView);
    }

    public final void showAudioPlayState() {
        this.isAudioPlaying = true;
        ImageView imageView = this.ivFileWave;
        PAGView pAGView = null;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivFileWave");
            imageView = null;
        }
        ViewExtensionsKt.gone(imageView);
        PAGView pAGView2 = this.pagAudioWave;
        if (pAGView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pagAudioWave");
            pAGView2 = null;
        }
        ViewExtensionsKt.visible(pAGView2);
        PAGView pAGView3 = this.pagAudioWave;
        if (pAGView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pagAudioWave");
        } else {
            pAGView = pAGView3;
        }
        PAGViewExtensionsKt.safePlay(pAGView);
    }

    public final void onDeleteAudioClick() {
        stopPlayAudioFile();
        LinearLayout linearLayout = this.llAudio;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("llAudio");
            linearLayout = null;
        }
        ViewExtensionsKt.gone(linearLayout);
        this.voiceFile = null;
        getFlCreateVote().setActivated(true);
        getFlAudio().setSelected(false);
        enablePostBtn();
    }

    /* JADX INFO: renamed from: com.tmall.campus.community.post.ui.NormalPostView$unlockView$1 */
    /* JADX INFO: compiled from: NormalPostView.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.community.post.ui.NormalPostView$unlockView$1", m86453f = "NormalPostView.kt", m86454i = {0}, m86455l = {1133}, m86456m = "invokeSuspend", m86457n = {RemoteMessageConst.MessageBody.PARAM}, m86458s = {"L$0"})
    public static final class C218161 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        Object L$0;
        int label;

        public C218161(Continuation<? super C218161> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return NormalPostView.this.new C218161(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C218161) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            LinearLayout.LayoutParams layoutParams;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            ScrollView scrollView = null;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ScrollView scrollView2 = NormalPostView.this.scrollView;
                if (scrollView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("scrollView");
                    scrollView2 = null;
                }
                ViewGroup.LayoutParams layoutParams2 = scrollView2.getLayoutParams();
                LinearLayout.LayoutParams layoutParams3 = layoutParams2 instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams2 : null;
                if (layoutParams3 == null) {
                    return Unit.INSTANCE;
                }
                this.L$0 = layoutParams3;
                this.label = 1;
                if (DelayKt.delay(100L, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                layoutParams = layoutParams3;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                layoutParams = (LinearLayout.LayoutParams) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            layoutParams.weight = 1.0f;
            ScrollView scrollView3 = NormalPostView.this.scrollView;
            if (scrollView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("scrollView");
            } else {
                scrollView = scrollView3;
            }
            scrollView.setLayoutParams(layoutParams);
            return Unit.INSTANCE;
        }
    }

    private final void unlockView() {
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        CoroutineExtensionsKt.launch$default(context, Dispatchers.getMain(), (CoroutineStart) null, new C218161(null), 2, (Object) null);
    }

    private final void lockView() {
        ScrollView scrollView = this.scrollView;
        ScrollView scrollView2 = null;
        if (scrollView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("scrollView");
            scrollView = null;
        }
        ViewGroup.LayoutParams layoutParams = scrollView.getLayoutParams();
        LinearLayout.LayoutParams layoutParams2 = layoutParams instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams : null;
        if (layoutParams2 == null) {
            return;
        }
        ScrollView scrollView3 = this.scrollView;
        if (scrollView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("scrollView");
            scrollView3 = null;
        }
        layoutParams2.height = scrollView3.getHeight();
        layoutParams2.weight = 0.0f;
        ScrollView scrollView4 = this.scrollView;
        if (scrollView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("scrollView");
        } else {
            scrollView2 = scrollView4;
        }
        scrollView2.setLayoutParams(layoutParams2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void switchExpressionBoard() {
        if (getExpressionBoard().isShowingBoard()) {
            lockView();
            hideExpressionBoard();
            getEtPost().requestFocus();
            SoftKeyBoardHelper softKeyBoardHelper = this.keyboardHelper;
            if (softKeyBoardHelper != null) {
                softKeyBoardHelper.showKeyboard(getEtPost());
            }
            unlockView();
            return;
        }
        SoftKeyBoardHelper softKeyBoardHelper2 = this.keyboardHelper;
        if (softKeyBoardHelper2 != null && softKeyBoardHelper2.getIsKeyBoardShow()) {
            lockView();
            showExpressionBoard$default(this, false, 1, null);
            unlockView();
            return;
        }
        showExpressionBoard(true);
    }

    @Override // com.tmall.campus.utils.SoftKeyBoardHelper.OnSoftKeyBoardChangeListener
    public void keyBoardShow(int height) {
        if (getVisibility() != 0) {
            return;
        }
        hideExpressionBoard();
        hideAudioBoard();
        getEtPost().requestFocus();
        modifyTopMargin(DimensionExtensionsKt.getMargin20());
        this.enableScrollHide = true;
        moveBottomLayoutDown();
    }

    @Override // com.tmall.campus.utils.SoftKeyBoardHelper.OnSoftKeyBoardChangeListener
    public void keyBoardHide(int height) {
        if (getVisibility() != 0) {
            return;
        }
        modifyTopMargin(DimensionExtensionsKt.getMargin100());
        this.enableScrollHide = false;
        restoreBottomLayout();
    }

    public final void switchAudioBoard() {
        if (getAudioBoard().isShowing()) {
            hideAudioBoard();
            getEtPost().requestFocus();
            SoftKeyBoardHelper softKeyBoardHelper = this.keyboardHelper;
            if (softKeyBoardHelper != null) {
                softKeyBoardHelper.showKeyboard(getEtPost());
                return;
            }
            return;
        }
        if (getFlAudio().isSelected()) {
            ToastUtils.showToast$default(Resource.getString(com.tmall.common.community.R$string.only_one_voice_record), 0, 2, null);
        } else {
            showAudioBoard();
        }
    }

    public final void modifyTopMargin(int marginTop) {
        ViewGroup.LayoutParams layoutParams = getRvMediaFiles().getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
        ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin = marginTop;
        getRvMediaFiles().setLayoutParams(layoutParams2);
    }

    public final void moveBottomLayoutDown() {
        ViewExtensionsKt.invisible(getLlSystemPost());
        ConstraintLayout constraintLayout = this.clPost;
        if (constraintLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("clPost");
            constraintLayout = null;
        }
        int dp92 = this.isShowingAudio ? getDp92() : getDp32();
        ViewGroup.LayoutParams layoutParams = constraintLayout.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams != null) {
            marginLayoutParams.bottomMargin = -dp92;
            constraintLayout.setLayoutParams(marginLayoutParams);
        }
    }

    public final void restoreBottomLayout() {
        if (this.isShowingExpression || this.isShowingAudio) {
            return;
        }
        ViewExtensionsKt.visible(getLlSystemPost());
        ConstraintLayout constraintLayout = this.clPost;
        if (constraintLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("clPost");
            constraintLayout = null;
        }
        ViewGroup.LayoutParams layoutParams = constraintLayout.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams != null) {
            marginLayoutParams.bottomMargin = 0;
            constraintLayout.setLayoutParams(marginLayoutParams);
        }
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

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        getMediaPlayer().release();
    }
}
