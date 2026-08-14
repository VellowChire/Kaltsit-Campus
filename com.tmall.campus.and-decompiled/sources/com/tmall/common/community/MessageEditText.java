package com.tmall.common.community;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.res.TypedArray;
import android.text.Editable;
import android.text.InputFilter;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.taobao.accs.common.Constants;
import com.taobao.android.dinamicx.template.utils.DXTemplateNamePathUtil;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.logger.Logger;
import com.tmall.campus.p1499ui.PAGViewExtensionsKt;
import com.tmall.campus.p1499ui.R$color;
import com.tmall.campus.p1499ui.R$dimen;
import com.tmall.campus.p1499ui.R$styleable;
import com.tmall.campus.p1499ui.ViewExtensionsKt;
import com.tmall.campus.p1499ui.base.BaseActivity;
import com.tmall.campus.p1499ui.bean.PostInfo;
import com.tmall.campus.p1499ui.enums.BlockEnum;
import com.tmall.campus.p1499ui.expression.ExpressionBoard;
import com.tmall.campus.p1499ui.expression.ExpressionManager;
import com.tmall.campus.p1499ui.util.Resource;
import com.tmall.campus.p1499ui.util.VibratorUtil;
import com.tmall.campus.p1499ui.widget.FixedPAGView;
import com.tmall.campus.p1499ui.widget.dialog.NormalConfirmDialog;
import com.tmall.campus.permission.PermissionManager;
import com.tmall.campus.permission.PermissionState;
import com.tmall.campus.permission.RTPermissions;
import com.tmall.campus.route.JumpPathUtils;
import com.tmall.campus.utils.ActivityStack;
import com.tmall.campus.utils.BaseSoftKeyBoardHelper;
import com.tmall.campus.utils.FileUtils;
import com.tmall.campus.utils.SoftKeyBoardHelper;
import com.tmall.campus.utils.ToastUtils;
import com.tmall.campus.utils.extensions.CoroutineExtensionsKt;
import com.tmall.campus.utils.p1502kv.KVPreferences;
import com.tmall.common.community.PostAudioBoard;
import com.tmall.common.community.VoiceRecorder;
import java.io.File;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.libpag.PAGView;

/* JADX INFO: compiled from: MessageEditText.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000ä\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u001e\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u0000 ß\u00012\u00020\u00012\u00020\u00022\u00020\u0003:\u0006ß\u0001à\u0001á\u0001B\u0013\b\u0016\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0006\bÛ\u0001\u0010Ü\u0001B\u001c\b\u0016\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0005\bÛ\u0001\u0010\fB&\b\u0016\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0007\u0010Ý\u0001\u001a\u00020T¢\u0006\u0006\bÛ\u0001\u0010Þ\u0001J!\u0010\t\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ!\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\bH\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0011\u001a\u00020\b2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0014\u0010\u0012J\u000f\u0010\u0015\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0015\u0010\u000eJ\u000f\u0010\u0016\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0016\u0010\u000eJ\u0019\u0010\u0019\u001a\u00020\b2\b\b\u0002\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\bH\u0002¢\u0006\u0004\b\u001b\u0010\u000eJ\u000f\u0010\u001c\u001a\u00020\bH\u0002¢\u0006\u0004\b\u001c\u0010\u000eJ\u000f\u0010\u001d\u001a\u00020\bH\u0002¢\u0006\u0004\b\u001d\u0010\u000eJ\u000f\u0010\u001e\u001a\u00020\bH\u0002¢\u0006\u0004\b\u001e\u0010\u000eJ\u0017\u0010 \u001a\u00020\b2\u0006\u0010\u001f\u001a\u00020\u000fH\u0003¢\u0006\u0004\b \u0010\u0012J\u000f\u0010!\u001a\u00020\bH\u0002¢\u0006\u0004\b!\u0010\u000eJ\u000f\u0010\"\u001a\u00020\bH\u0002¢\u0006\u0004\b\"\u0010\u000eJ\u000f\u0010#\u001a\u00020\bH\u0002¢\u0006\u0004\b#\u0010\u000eJ\u000f\u0010$\u001a\u00020\bH\u0003¢\u0006\u0004\b$\u0010\u000eJ\u000f\u0010%\u001a\u00020\bH\u0002¢\u0006\u0004\b%\u0010\u000eJ\u000f\u0010&\u001a\u00020\bH\u0002¢\u0006\u0004\b&\u0010\u000eJ\u000f\u0010'\u001a\u00020\bH\u0003¢\u0006\u0004\b'\u0010\u000eJ\u000f\u0010(\u001a\u00020\bH\u0002¢\u0006\u0004\b(\u0010\u000eJ\u000f\u0010)\u001a\u00020\bH\u0002¢\u0006\u0004\b)\u0010\u000eJ\u000f\u0010*\u001a\u00020\bH\u0002¢\u0006\u0004\b*\u0010\u000eJ\u0019\u0010+\u001a\u00020\b2\b\u0010\u001f\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b+\u0010\u0012J\u000f\u0010,\u001a\u00020\bH\u0002¢\u0006\u0004\b,\u0010\u000eJ\u000f\u0010-\u001a\u00020\bH\u0002¢\u0006\u0004\b-\u0010\u000eJ\u000f\u0010.\u001a\u00020\bH\u0002¢\u0006\u0004\b.\u0010\u000eJ\u000f\u0010/\u001a\u00020\bH\u0002¢\u0006\u0004\b/\u0010\u000eJ\u001f\u00104\u001a\u00020\u00172\u0006\u00101\u001a\u0002002\u0006\u00103\u001a\u000202H\u0002¢\u0006\u0004\b4\u00105J\u000f\u00106\u001a\u00020\bH\u0002¢\u0006\u0004\b6\u0010\u000eJ\u000f\u00107\u001a\u00020\bH\u0002¢\u0006\u0004\b7\u0010\u000eJ\u0019\u00109\u001a\u00020\b2\b\u00108\u001a\u0004\u0018\u000100H\u0016¢\u0006\u0004\b9\u0010:J\u000f\u0010;\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b;\u0010<J\u0017\u0010=\u001a\u00020\b2\b\u0010\u001f\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b=\u0010\u0012J\u0015\u0010@\u001a\u00020\b2\u0006\u0010?\u001a\u00020>¢\u0006\u0004\b@\u0010AJ\u0017\u0010C\u001a\u00020\b2\b\b\u0002\u0010B\u001a\u00020\u0017¢\u0006\u0004\bC\u0010\u001aJ!\u0010E\u001a\u00020\b2\b\b\u0002\u0010B\u001a\u00020\u00172\b\b\u0002\u0010D\u001a\u00020\u0017¢\u0006\u0004\bE\u0010FJ\r\u0010G\u001a\u00020\b¢\u0006\u0004\bG\u0010\u000eJ\r\u0010H\u001a\u00020\b¢\u0006\u0004\bH\u0010\u000eJ\r\u0010I\u001a\u00020\b¢\u0006\u0004\bI\u0010\u000eJ\r\u0010J\u001a\u00020\u0017¢\u0006\u0004\bJ\u0010KJ\u000f\u0010L\u001a\u00020\bH\u0016¢\u0006\u0004\bL\u0010\u000eJ\r\u0010M\u001a\u00020\b¢\u0006\u0004\bM\u0010\u000eJ\u000f\u0010O\u001a\u0004\u0018\u00010N¢\u0006\u0004\bO\u0010PJ\u0017\u0010R\u001a\u00020\b2\b\u0010\u0013\u001a\u0004\u0018\u00010Q¢\u0006\u0004\bR\u0010SJ\u0015\u0010V\u001a\u00020\b2\u0006\u0010U\u001a\u00020T¢\u0006\u0004\bV\u0010WJ\u0015\u0010Y\u001a\u00020\b2\u0006\u0010X\u001a\u00020Q¢\u0006\u0004\bY\u0010SJ\r\u0010[\u001a\u00020Z¢\u0006\u0004\b[\u0010\\J\r\u0010]\u001a\u00020\b¢\u0006\u0004\b]\u0010\u000eJ\r\u0010^\u001a\u00020\b¢\u0006\u0004\b^\u0010\u000eJ\u0017\u0010`\u001a\u00020\b2\u0006\u0010_\u001a\u00020TH\u0016¢\u0006\u0004\b`\u0010WJ\u0017\u0010a\u001a\u00020\b2\u0006\u0010_\u001a\u00020TH\u0016¢\u0006\u0004\ba\u0010WJ\r\u0010b\u001a\u00020Z¢\u0006\u0004\bb\u0010\\J\u0015\u0010d\u001a\u00020\b2\u0006\u0010c\u001a\u00020\u0017¢\u0006\u0004\bd\u0010\u001aR\u0016\u0010e\u001a\u00020>8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\be\u0010fR\u0016\u0010h\u001a\u00020g8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bh\u0010iR\u0016\u0010j\u001a\u00020Z8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bj\u0010kR\u0016\u0010m\u001a\u00020l8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bm\u0010nR\u0016\u0010o\u001a\u0002008\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bo\u0010pR\u0016\u0010r\u001a\u00020q8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\br\u0010sR\u0016\u0010t\u001a\u00020q8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bt\u0010sR\u0016\u0010v\u001a\u00020u8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bv\u0010wR\u0016\u0010x\u001a\u00020l8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bx\u0010nR\u0018\u0010y\u001a\u0004\u0018\u00010q8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\by\u0010sR\u0018\u0010z\u001a\u0004\u0018\u00010l8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bz\u0010nR\u0018\u0010{\u001a\u0004\u0018\u00010l8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b{\u0010nR\u0018\u0010}\u001a\u0004\u0018\u00010|8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b}\u0010~R\u001b\u0010\u0080\u0001\u001a\u0004\u0018\u00010\u007f8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0080\u0001\u0010\u0081\u0001R\u001c\u0010\u0083\u0001\u001a\u0005\u0018\u00010\u0082\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0083\u0001\u0010\u0084\u0001R\u001a\u0010\u0085\u0001\u001a\u0004\u0018\u0001008\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0085\u0001\u0010pR\u001a\u0010\u0086\u0001\u001a\u0004\u0018\u00010q8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0086\u0001\u0010sR\u001c\u0010\u0088\u0001\u001a\u0005\u0018\u00010\u0087\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0088\u0001\u0010\u0089\u0001R\u001a\u0010\u008a\u0001\u001a\u0004\u0018\u00010l8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u008a\u0001\u0010nR,\u0010\u008c\u0001\u001a\u0005\u0018\u00010\u008b\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u008c\u0001\u0010\u008d\u0001\u001a\u0006\b\u008e\u0001\u0010\u008f\u0001\"\u0006\b\u0090\u0001\u0010\u0091\u0001R\u001c\u0010\u0093\u0001\u001a\u0005\u0018\u00010\u0092\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0093\u0001\u0010\u0094\u0001R\u001a\u0010\u0095\u0001\u001a\u0004\u0018\u0001008\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0095\u0001\u0010pR\u001a\u0010\u0096\u0001\u001a\u0004\u0018\u0001008\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0096\u0001\u0010pR\u001a\u0010\u0097\u0001\u001a\u0004\u0018\u00010l8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0097\u0001\u0010nR\u001a\u0010\u0098\u0001\u001a\u0004\u0018\u00010l8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0098\u0001\u0010nR\u001a\u0010\u0099\u0001\u001a\u0004\u0018\u00010q8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0099\u0001\u0010sR\u001a\u0010\u009a\u0001\u001a\u0004\u0018\u00010q8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u009a\u0001\u0010sR\u001a\u0010\u009b\u0001\u001a\u0004\u0018\u00010l8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u009b\u0001\u0010nR\u0019\u0010\u009c\u0001\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009c\u0001\u0010\u009d\u0001R\u0019\u0010\u009e\u0001\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009e\u0001\u0010\u009d\u0001R\u0019\u0010\u009f\u0001\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009f\u0001\u0010\u009d\u0001R\u0019\u0010 \u0001\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b \u0001\u0010\u009d\u0001R\u0019\u0010¡\u0001\u001a\u00020T8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¡\u0001\u0010¢\u0001R\u0019\u0010£\u0001\u001a\u00020T8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b£\u0001\u0010¢\u0001R\u0019\u0010X\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bX\u0010¤\u0001R8\u0010¦\u0001\u001a\u0011\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\b\u0018\u00010¥\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b¦\u0001\u0010§\u0001\u001a\u0006\b¨\u0001\u0010©\u0001\"\u0006\bª\u0001\u0010«\u0001R2\u0010\u00ad\u0001\u001a\u000b\u0012\u0004\u0012\u00020\b\u0018\u00010¬\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u00ad\u0001\u0010®\u0001\u001a\u0006\b¯\u0001\u0010°\u0001\"\u0006\b±\u0001\u0010²\u0001Rb\u0010¸\u0001\u001a;\u0012\u0015\u0012\u00130\u000f¢\u0006\u000e\b´\u0001\u0012\t\bµ\u0001\u0012\u0004\b\b(\u001f\u0012\u0017\u0012\u00150¶\u0001¢\u0006\u000f\b´\u0001\u0012\n\bµ\u0001\u0012\u0005\b\b(·\u0001\u0012\u0004\u0012\u00020\b\u0018\u00010³\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b¸\u0001\u0010¹\u0001\u001a\u0006\bº\u0001\u0010»\u0001\"\u0006\b¼\u0001\u0010½\u0001R2\u0010¾\u0001\u001a\u000b\u0012\u0004\u0012\u00020\b\u0018\u00010¬\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b¾\u0001\u0010®\u0001\u001a\u0006\b¿\u0001\u0010°\u0001\"\u0006\bÀ\u0001\u0010²\u0001R2\u0010Á\u0001\u001a\u000b\u0012\u0004\u0012\u00020\b\u0018\u00010¬\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bÁ\u0001\u0010®\u0001\u001a\u0006\bÂ\u0001\u0010°\u0001\"\u0006\bÃ\u0001\u0010²\u0001R2\u0010Ä\u0001\u001a\u000b\u0012\u0004\u0012\u00020\b\u0018\u00010¬\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bÄ\u0001\u0010®\u0001\u001a\u0006\bÅ\u0001\u0010°\u0001\"\u0006\bÆ\u0001\u0010²\u0001R2\u0010Ç\u0001\u001a\u000b\u0012\u0004\u0012\u00020\b\u0018\u00010¬\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bÇ\u0001\u0010®\u0001\u001a\u0006\bÈ\u0001\u0010°\u0001\"\u0006\bÉ\u0001\u0010²\u0001R2\u0010Ê\u0001\u001a\u000b\u0012\u0004\u0012\u00020\b\u0018\u00010¬\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bÊ\u0001\u0010®\u0001\u001a\u0006\bË\u0001\u0010°\u0001\"\u0006\bÌ\u0001\u0010²\u0001R)\u0010Í\u0001\u001a\u0004\u0018\u0001008\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\bÍ\u0001\u0010p\u001a\u0006\bÎ\u0001\u0010Ï\u0001\"\u0005\bÐ\u0001\u0010:R\u0019\u0010Ñ\u0001\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÑ\u0001\u0010\u009d\u0001R\u001b\u0010Ò\u0001\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÒ\u0001\u0010¤\u0001R\u0019\u0010Ó\u0001\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÓ\u0001\u0010\u009d\u0001R\u0019\u0010Ô\u0001\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÔ\u0001\u0010\u009d\u0001R!\u0010Ú\u0001\u001a\u00030Õ\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bÖ\u0001\u0010×\u0001\u001a\u0006\bØ\u0001\u0010Ù\u0001¨\u0006â\u0001"}, m86443d2 = {"Lcom/tmall/common/community/MessageEditText;", "Landroid/widget/FrameLayout;", "Landroid/view/View$OnClickListener;", "Lcom/tmall/campus/utils/SoftKeyBoardHelper$OnSoftKeyBoardChangeListener;", "Landroid/util/AttributeSet;", "attrs", "Landroid/content/Context;", AtomString.ATOM_EXT_context, "", "initView", "(Landroid/util/AttributeSet;Landroid/content/Context;)V", "initAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "initSendPanel", "()V", "", "editable", "onContentChanged", "(Ljava/lang/String;)V", "text", "showTextSend", "onTextEmpty", "switchInputMode", "", "showKeyboard", "switchToTextMode", "(Z)V", "switchToAudioMode", "initAudioBoard", "showAudioBoard", "hideAudioBoard", "filePath", "showAudioFile", "deleteAudioFile", "unlockView", "lockView", "initMentionGuide", "hideMentionGuide", "onMentionButtonClick", "initIMRecording", "startIMRecording", "startIMRecordingInternal", "stopIMRecording", "stopIMRecordingAt60s", "resetIMRecordingState", "showIMRecordingState", "showIMCancelRecordingState", "hideIMRecordingPanel", "Landroid/view/View;", "view", "Landroid/view/MotionEvent;", "event", "isTouchInsideView", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", "showIMExpandedLayout", "hideIMExpandedLayout", "v", AtomString.ATOM_EXT_onClick, "(Landroid/view/View;)V", "getVoiceFile", "()Ljava/lang/String;", "setVoiceFile", "Lcom/tmall/common/community/MessageEditText$InputMode;", Constants.KEY_MODE, "setInputMode", "(Lcom/tmall/common/community/MessageEditText$InputMode;)V", "anim", "showExpressionBoard", "collapseIM", "hideExpressionBoard", "(ZZ)V", "switchExpressionBoard", "showRecentBoard", "hideRecentBoard", "isShowingBoard", "()Z", "clearFocus", "getFocus", "Landroid/text/Editable;", "getText", "()Landroid/text/Editable;", "", "setText", "(Ljava/lang/CharSequence;)V", "", "index", "setSelection", "(I)V", "hint", "setHint", "Landroid/widget/EditText;", "getEditText", "()Landroid/widget/EditText;", "showKeyBoard", "hideKeyBoard", "height", "keyBoardShow", "keyBoardHide", "getInternalEditText", "enabled", "setMentionEnabled", "currentMode", "Lcom/tmall/common/community/MessageEditText$InputMode;", "Lcom/tmall/common/community/MessageEditText$Style;", "currentStyle", "Lcom/tmall/common/community/MessageEditText$Style;", "messageInputEd", "Landroid/widget/EditText;", "Landroid/widget/ImageView;", "ivEmoji", "Landroid/widget/ImageView;", "sendPanel", "Landroid/view/View;", "Landroid/widget/TextView;", "inputCountTv", "Landroid/widget/TextView;", "sendBtn", "Lcom/tmall/campus/ui/expression/ExpressionBoard;", "expressionBoard", "Lcom/tmall/campus/ui/expression/ExpressionBoard;", "ivSwitch", "tvPressSay", "photoSelectIv", "ivMention", "Lorg/libpag/PAGView;", "pagMentionGuide", "Lorg/libpag/PAGView;", "Lcom/tmall/common/community/PostAudioBoard;", "audioBoard", "Lcom/tmall/common/community/PostAudioBoard;", "Lcom/tmall/common/community/CommentAudioView;", "commentAudioView", "Lcom/tmall/common/community/CommentAudioView;", "recordingPanel", "tvGestureTip", "Lcom/tmall/campus/ui/widget/FixedPAGView;", "pagAudioWave", "Lcom/tmall/campus/ui/widget/FixedPAGView;", "ivStopWave", "Lcom/tmall/campus/utils/BaseSoftKeyBoardHelper;", "keyboardHelper", "Lcom/tmall/campus/utils/BaseSoftKeyBoardHelper;", "getKeyboardHelper", "()Lcom/tmall/campus/utils/BaseSoftKeyBoardHelper;", "setKeyboardHelper", "(Lcom/tmall/campus/utils/BaseSoftKeyBoardHelper;)V", "Landroidx/constraintlayout/widget/ConstraintLayout;", "clInput", "Landroidx/constraintlayout/widget/ConstraintLayout;", "bottomBar", "sendBtnContainer", "ivEmojiBottom", "ivSwitchBottom", "inputCountTvBottom", "sendTvBottom", "photoIvBottom", "isSwitchingToExpression", "Z", "showSendImage", "haveRecentBoard", "previewWebp", "maxInputCount", "I", "showInputCount", "Ljava/lang/String;", "Lkotlin/Function1;", "onSendClick", "Lkotlin/jvm/functions/Function1;", "getOnSendClick", "()Lkotlin/jvm/functions/Function1;", "setOnSendClick", "(Lkotlin/jvm/functions/Function1;)V", "Lkotlin/Function0;", "onImageClick", "Lkotlin/jvm/functions/Function0;", "getOnImageClick", "()Lkotlin/jvm/functions/Function0;", "setOnImageClick", "(Lkotlin/jvm/functions/Function0;)V", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "", "duration", "onAudioSend", "Lkotlin/jvm/functions/Function2;", "getOnAudioSend", "()Lkotlin/jvm/functions/Function2;", "setOnAudioSend", "(Lkotlin/jvm/functions/Function2;)V", "onShowExpressionBoard", "getOnShowExpressionBoard", "setOnShowExpressionBoard", "onHideExpressionBoard", "getOnHideExpressionBoard", "setOnHideExpressionBoard", "onIMRecordingStart", "getOnIMRecordingStart", "setOnIMRecordingStart", "onIMRecordingStop", "getOnIMRecordingStop", "setOnIMRecordingStop", "onMentionClick", "getOnMentionClick", "setOnMentionClick", "outContentView", "getOutContentView", "()Landroid/view/View;", "setOutContentView", "isMentionEnabled", "voiceFile", "isRecording", "isInCancelState", "Lcom/tmall/common/community/VoiceRecorder;", "voiceRecorder$delegate", "Lkotlin/Lazy;", "getVoiceRecorder", "()Lcom/tmall/common/community/VoiceRecorder;", "voiceRecorder", "<init>", "(Landroid/content/Context;)V", "defStyle", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Companion", "InputMode", "Style", "common_community_release"}, m86444k = 1, m86445mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nMessageEditText.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MessageEditText.kt\ncom/tmall/common/community/MessageEditText\n+ 2 Context.kt\nandroidx/core/content/ContextKt\n+ 3 TextView.kt\nandroidx/core/widget/TextViewKt\n*L\n1#1,927:1\n52#2,9:928\n65#3,16:937\n93#3,3:953\n*S KotlinDebug\n*F\n+ 1 MessageEditText.kt\ncom/tmall/common/community/MessageEditText\n*L\n197#1:928,9\n225#1:937,16\n225#1:953,3\n*E\n"})
public final class MessageEditText extends FrameLayout implements View.OnClickListener, SoftKeyBoardHelper.OnSoftKeyBoardChangeListener {

    @Nullable
    public PostAudioBoard audioBoard;

    @Nullable
    public View bottomBar;

    @Nullable
    public ConstraintLayout clInput;

    @Nullable
    public CommentAudioView commentAudioView;

    @NotNull
    public InputMode currentMode;

    @NotNull
    public Style currentStyle;
    public ExpressionBoard expressionBoard;
    public boolean haveRecentBoard;

    @Nullable
    public String hint;
    public TextView inputCountTv;

    @Nullable
    public TextView inputCountTvBottom;
    public boolean isInCancelState;
    public boolean isMentionEnabled;
    public boolean isRecording;
    public boolean isSwitchingToExpression;
    public ImageView ivEmoji;

    @Nullable
    public ImageView ivEmojiBottom;

    @Nullable
    public ImageView ivMention;

    @Nullable
    public ImageView ivStopWave;
    public ImageView ivSwitch;

    @Nullable
    public ImageView ivSwitchBottom;

    @Nullable
    public BaseSoftKeyBoardHelper keyboardHelper;
    public int maxInputCount;
    public EditText messageInputEd;

    @Nullable
    public Function2<? super String, ? super Long, Unit> onAudioSend;

    @Nullable
    public Function0<Unit> onHideExpressionBoard;

    @Nullable
    public Function0<Unit> onIMRecordingStart;

    @Nullable
    public Function0<Unit> onIMRecordingStop;

    @Nullable
    public Function0<Unit> onImageClick;

    @Nullable
    public Function0<Unit> onMentionClick;

    @Nullable
    public Function1<? super String, Unit> onSendClick;

    @Nullable
    public Function0<Unit> onShowExpressionBoard;

    @Nullable
    public View outContentView;

    @Nullable
    public FixedPAGView pagAudioWave;

    @Nullable
    public PAGView pagMentionGuide;

    @Nullable
    public ImageView photoIvBottom;

    @Nullable
    public ImageView photoSelectIv;
    public boolean previewWebp;

    @Nullable
    public View recordingPanel;
    public TextView sendBtn;

    @Nullable
    public View sendBtnContainer;
    public View sendPanel;

    @Nullable
    public TextView sendTvBottom;
    public int showInputCount;
    public boolean showSendImage;

    @Nullable
    public TextView tvGestureTip;

    @Nullable
    public TextView tvPressSay;

    @Nullable
    public String voiceFile;

    /* JADX INFO: renamed from: voiceRecorder$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy voiceRecorder;

    /* JADX INFO: compiled from: MessageEditText.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;
        public static final /* synthetic */ int[] $EnumSwitchMapping$2;

        static {
            int[] iArr = new int[Style.values().length];
            try {
                iArr[Style.f71545IM.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Style.POST.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[InputMode.values().length];
            try {
                iArr2[InputMode.TEXT.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[InputMode.AUDIO.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$1 = iArr2;
            int[] iArr3 = new int[PermissionState.values().length];
            try {
                iArr3[PermissionState.ALLOWED.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr3[PermissionState.UNKNOWN.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr3[PermissionState.DENY.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            $EnumSwitchMapping$2 = iArr3;
        }
    }

    public static final void initSendPanel$lambda$3(View view) {
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: MessageEditText.kt */
    @Metadata(m86442d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, m86443d2 = {"Lcom/tmall/common/community/MessageEditText$InputMode;", "", "(Ljava/lang/String;I)V", "TEXT", "AUDIO", "common_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final class InputMode {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ InputMode[] $VALUES;
        public static final InputMode TEXT = new InputMode("TEXT", 0);
        public static final InputMode AUDIO = new InputMode("AUDIO", 1);

        private static final /* synthetic */ InputMode[] $values() {
            return new InputMode[]{TEXT, AUDIO};
        }

        @NotNull
        public static EnumEntries<InputMode> getEntries() {
            return $ENTRIES;
        }

        public static InputMode valueOf(String str) {
            return (InputMode) Enum.valueOf(InputMode.class, str);
        }

        public static InputMode[] values() {
            return (InputMode[]) $VALUES.clone();
        }

        private InputMode(String str, int i) {
        }

        static {
            InputMode[] inputModeArr$values = $values();
            $VALUES = inputModeArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(inputModeArr$values);
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: MessageEditText.kt */
    @Metadata(m86442d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, m86443d2 = {"Lcom/tmall/common/community/MessageEditText$Style;", "", "(Ljava/lang/String;I)V", "IM", "POST", "common_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final class Style {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ Style[] $VALUES;

        /* JADX INFO: renamed from: IM */
        public static final Style f71545IM = new Style("IM", 0);
        public static final Style POST = new Style("POST", 1);

        private static final /* synthetic */ Style[] $values() {
            return new Style[]{f71545IM, POST};
        }

        @NotNull
        public static EnumEntries<Style> getEntries() {
            return $ENTRIES;
        }

        public static Style valueOf(String str) {
            return (Style) Enum.valueOf(Style.class, str);
        }

        public static Style[] values() {
            return (Style[]) $VALUES.clone();
        }

        private Style(String str, int i) {
        }

        static {
            Style[] styleArr$values = $values();
            $VALUES = styleArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(styleArr$values);
        }
    }

    @Nullable
    public final BaseSoftKeyBoardHelper getKeyboardHelper() {
        return this.keyboardHelper;
    }

    public final void setKeyboardHelper(@Nullable BaseSoftKeyBoardHelper baseSoftKeyBoardHelper) {
        this.keyboardHelper = baseSoftKeyBoardHelper;
    }

    @Nullable
    public final Function1<String, Unit> getOnSendClick() {
        return this.onSendClick;
    }

    public final void setOnSendClick(@Nullable Function1<? super String, Unit> function1) {
        this.onSendClick = function1;
    }

    @Nullable
    public final Function0<Unit> getOnImageClick() {
        return this.onImageClick;
    }

    public final void setOnImageClick(@Nullable Function0<Unit> function0) {
        this.onImageClick = function0;
    }

    @Nullable
    public final Function2<String, Long, Unit> getOnAudioSend() {
        return this.onAudioSend;
    }

    public final void setOnAudioSend(@Nullable Function2<? super String, ? super Long, Unit> function2) {
        this.onAudioSend = function2;
    }

    @Nullable
    public final Function0<Unit> getOnShowExpressionBoard() {
        return this.onShowExpressionBoard;
    }

    public final void setOnShowExpressionBoard(@Nullable Function0<Unit> function0) {
        this.onShowExpressionBoard = function0;
    }

    @Nullable
    public final Function0<Unit> getOnHideExpressionBoard() {
        return this.onHideExpressionBoard;
    }

    public final void setOnHideExpressionBoard(@Nullable Function0<Unit> function0) {
        this.onHideExpressionBoard = function0;
    }

    @Nullable
    public final Function0<Unit> getOnIMRecordingStart() {
        return this.onIMRecordingStart;
    }

    public final void setOnIMRecordingStart(@Nullable Function0<Unit> function0) {
        this.onIMRecordingStart = function0;
    }

    @Nullable
    public final Function0<Unit> getOnIMRecordingStop() {
        return this.onIMRecordingStop;
    }

    public final void setOnIMRecordingStop(@Nullable Function0<Unit> function0) {
        this.onIMRecordingStop = function0;
    }

    @Nullable
    public final Function0<Unit> getOnMentionClick() {
        return this.onMentionClick;
    }

    public final void setOnMentionClick(@Nullable Function0<Unit> function0) {
        this.onMentionClick = function0;
    }

    @Nullable
    public final View getOutContentView() {
        return this.outContentView;
    }

    public final void setOutContentView(@Nullable View view) {
        this.outContentView = view;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final VoiceRecorder getVoiceRecorder() {
        return (VoiceRecorder) this.voiceRecorder.getValue();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MessageEditText(@NotNull Context context) {
        this(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MessageEditText(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MessageEditText(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.currentMode = InputMode.TEXT;
        this.currentStyle = Style.f71545IM;
        this.showSendImage = true;
        this.maxInputCount = 1000;
        this.showInputCount = 990;
        this.isMentionEnabled = true;
        this.voiceRecorder = LazyKt__LazyJVMKt.lazy(new Function0<VoiceRecorder>() { // from class: com.tmall.common.community.MessageEditText$voiceRecorder$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final VoiceRecorder invoke() {
                return new VoiceRecorder();
            }
        });
        initView(attributeSet, context);
    }

    public final void initView(AttributeSet attrs, Context context) {
        int i;
        initAttr(context, attrs);
        int i2 = WhenMappings.$EnumSwitchMapping$0[this.currentStyle.ordinal()];
        if (i2 == 1) {
            i = R$layout.layout_message_et_im;
        } else {
            if (i2 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            i = R$layout.layout_message_et_post;
        }
        View viewInflate = LayoutInflater.from(context).inflate(i, (ViewGroup) this, true);
        View viewFindViewById = viewInflate.findViewById(R$id.message_ed);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.messageInputEd = (EditText) viewFindViewById;
        this.photoSelectIv = (ImageView) viewInflate.findViewById(R$id.photo_iv);
        View viewFindViewById2 = viewInflate.findViewById(R$id.iv_emoji);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.ivEmoji = (ImageView) viewFindViewById2;
        View viewFindViewById3 = viewInflate.findViewById(R$id.send_panel);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.sendPanel = viewFindViewById3;
        View viewFindViewById4 = viewInflate.findViewById(R$id.input_count_tv);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.inputCountTv = (TextView) viewFindViewById4;
        View viewFindViewById5 = viewInflate.findViewById(R$id.send_tv);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        this.sendBtn = (TextView) viewFindViewById5;
        View viewFindViewById6 = viewInflate.findViewById(R$id.expression_board);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
        this.expressionBoard = (ExpressionBoard) viewFindViewById6;
        View viewFindViewById7 = viewInflate.findViewById(R$id.iv_switch);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "findViewById(...)");
        this.ivSwitch = (ImageView) viewFindViewById7;
        this.tvPressSay = (TextView) viewInflate.findViewById(R$id.tv_press_say);
        this.ivMention = (ImageView) viewInflate.findViewById(R$id.iv_mention);
        this.pagMentionGuide = (PAGView) viewInflate.findViewById(R$id.pag_mention_guide);
        this.commentAudioView = (CommentAudioView) viewInflate.findViewById(R$id.comment_audio_view);
        if (this.currentStyle == Style.POST) {
            this.audioBoard = (PostAudioBoard) viewInflate.findViewById(R$id.audio_board);
        }
        if (this.currentStyle == Style.f71545IM) {
            this.recordingPanel = viewInflate.findViewById(R$id.recording_panel);
            this.tvGestureTip = (TextView) viewInflate.findViewById(R$id.tv_gesture_tip);
            this.pagAudioWave = (FixedPAGView) viewInflate.findViewById(R$id.pag_audio_wave);
            this.ivStopWave = (ImageView) viewInflate.findViewById(R$id.iv_stop_wave);
            this.clInput = (ConstraintLayout) viewInflate.findViewById(R$id.cl_input);
            this.bottomBar = viewInflate.findViewById(R$id.bottom_bar);
            this.sendBtnContainer = viewInflate.findViewById(R$id.send_btn_container);
            this.ivEmojiBottom = (ImageView) viewInflate.findViewById(R$id.iv_emoji_bottom);
            this.ivSwitchBottom = (ImageView) viewInflate.findViewById(R$id.iv_switch_bottom);
            this.inputCountTvBottom = (TextView) viewInflate.findViewById(R$id.input_count_tv_bottom);
            this.sendTvBottom = (TextView) viewInflate.findViewById(R$id.send_tv_bottom);
            this.photoIvBottom = (ImageView) viewInflate.findViewById(R$id.photo_iv_bottom);
        }
        initSendPanel();
        initIMRecording();
        initMentionGuide();
        initAudioBoard();
    }

    public final void initAttr(Context context, AttributeSet attrs) {
        int[] MessageEditText = R$styleable.MessageEditText;
        Intrinsics.checkNotNullExpressionValue(MessageEditText, "MessageEditText");
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attrs, MessageEditText, 0, 0);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(set, attrs, defStyleAttr, defStyleRes)");
        this.hint = typedArrayObtainStyledAttributes.getString(R$styleable.MessageEditText_hint);
        this.showSendImage = typedArrayObtainStyledAttributes.getBoolean(R$styleable.MessageEditText_show_send_image, true);
        this.maxInputCount = typedArrayObtainStyledAttributes.getInt(R$styleable.MessageEditText_max_input_count, 1000);
        this.showInputCount = typedArrayObtainStyledAttributes.getInt(R$styleable.MessageEditText_show_input_count, 990);
        this.haveRecentBoard = typedArrayObtainStyledAttributes.getBoolean(R$styleable.MessageEditText_have_recent_board, false);
        this.previewWebp = typedArrayObtainStyledAttributes.getBoolean(R$styleable.MessageEditText_preview_webp, false);
        this.currentStyle = Style.values()[typedArrayObtainStyledAttributes.getInt(R$styleable.MessageEditText_message_style, 0)];
        typedArrayObtainStyledAttributes.recycle();
    }

    @SuppressLint({"ClickableViewAccessibility"})
    private final void initSendPanel() {
        EditText editText = null;
        if (this.keyboardHelper == null) {
            Context context = getContext();
            Activity activity = context instanceof Activity ? (Activity) context : null;
            if (activity != null) {
                SoftKeyBoardHelper softKeyBoardHelper = new SoftKeyBoardHelper(activity);
                this.keyboardHelper = softKeyBoardHelper;
                softKeyBoardHelper.setListener(this);
            }
        }
        View view = this.sendPanel;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sendPanel");
            view = null;
        }
        view.setOnClickListener(new View.OnClickListener() { // from class: com.tmall.common.community.MessageEditText$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                MessageEditText.initSendPanel$lambda$3(view2);
            }
        });
        InputFilter.LengthFilter[] lengthFilterArr = {new InputFilter.LengthFilter(this.maxInputCount)};
        EditText editText2 = this.messageInputEd;
        if (editText2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("messageInputEd");
            editText2 = null;
        }
        editText2.setFilters(lengthFilterArr);
        String str = this.hint;
        if (str != null && str.length() != 0) {
            EditText editText3 = this.messageInputEd;
            if (editText3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("messageInputEd");
                editText3 = null;
            }
            editText3.setHint(this.hint);
        }
        EditText editText4 = this.messageInputEd;
        if (editText4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("messageInputEd");
            editText4 = null;
        }
        editText4.addTextChangedListener(new TextWatcher() { // from class: com.tmall.common.community.MessageEditText$initSendPanel$$inlined$addTextChangedListener$default$1
            @Override // android.text.TextWatcher
            public void beforeTextChanged(@Nullable CharSequence text, int start, int count, int after) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(@Nullable CharSequence text, int start, int before, int count) {
            }

            @Override // android.text.TextWatcher
            public void afterTextChanged(@Nullable Editable s) {
                this.this$0.onContentChanged(String.valueOf(s));
            }
        });
        TextView textView = this.sendBtn;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sendBtn");
            textView = null;
        }
        textView.setOnClickListener(this);
        TextView textView2 = this.sendTvBottom;
        if (textView2 != null) {
            textView2.setOnClickListener(this);
        }
        ImageView imageView = this.photoSelectIv;
        if (imageView != null) {
            imageView.setOnClickListener(this);
        }
        ImageView imageView2 = this.photoIvBottom;
        if (imageView2 != null) {
            imageView2.setOnClickListener(this);
        }
        ImageView imageView3 = this.ivSwitch;
        if (imageView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivSwitch");
            imageView3 = null;
        }
        imageView3.setOnClickListener(this);
        ImageView imageView4 = this.ivSwitchBottom;
        if (imageView4 != null) {
            imageView4.setOnClickListener(this);
        }
        ImageView imageView5 = this.ivMention;
        if (imageView5 != null) {
            imageView5.setOnClickListener(this);
        }
        switchToTextMode$default(this, false, 1, null);
        if (ExpressionManager.INSTANCE.getCanUse()) {
            ImageView imageView6 = this.ivEmoji;
            if (imageView6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivEmoji");
                imageView6 = null;
            }
            ViewExtensionsKt.visible(imageView6);
            ImageView imageView7 = this.ivEmoji;
            if (imageView7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivEmoji");
                imageView7 = null;
            }
            imageView7.setOnClickListener(this);
            ImageView imageView8 = this.ivEmojiBottom;
            if (imageView8 != null) {
                imageView8.setOnClickListener(this);
            }
        } else {
            ImageView imageView9 = this.ivEmoji;
            if (imageView9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivEmoji");
                imageView9 = null;
            }
            ViewExtensionsKt.gone(imageView9);
        }
        if (this.showSendImage && this.currentStyle == Style.f71545IM) {
            ImageView imageView10 = this.photoSelectIv;
            if (imageView10 != null) {
                ViewExtensionsKt.visible(imageView10);
            }
        } else {
            ImageView imageView11 = this.photoSelectIv;
            if (imageView11 != null) {
                ViewExtensionsKt.gone(imageView11);
            }
        }
        ExpressionBoard expressionBoard = this.expressionBoard;
        if (expressionBoard == null) {
            Intrinsics.throwUninitializedPropertyAccessException("expressionBoard");
            expressionBoard = null;
        }
        expressionBoard.setHaveRecentBoard(this.haveRecentBoard);
        ExpressionBoard expressionBoard2 = this.expressionBoard;
        if (expressionBoard2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("expressionBoard");
            expressionBoard2 = null;
        }
        expressionBoard2.setPreviewWebp(this.previewWebp);
        ExpressionBoard expressionBoard3 = this.expressionBoard;
        if (expressionBoard3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("expressionBoard");
            expressionBoard3 = null;
        }
        EditText editText5 = this.messageInputEd;
        if (editText5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("messageInputEd");
        } else {
            editText = editText5;
        }
        expressionBoard3.bindEditText(editText);
    }

    public final void onContentChanged(String editable) {
        String str;
        if ((editable == null || StringsKt__StringsJVMKt.isBlank(editable)) && ((str = this.voiceFile) == null || StringsKt__StringsJVMKt.isBlank(str))) {
            onTextEmpty();
        } else {
            if (editable == null) {
                return;
            }
            showTextSend(editable);
        }
    }

    public final void showTextSend(String text) {
        EditText editText = this.messageInputEd;
        TextView textView = null;
        if (editText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("messageInputEd");
            editText = null;
        }
        if (editText.length() >= this.showInputCount) {
            TextView textView2 = this.inputCountTv;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("inputCountTv");
                textView2 = null;
            }
            StringBuilder sb = new StringBuilder();
            sb.append(StringsKt__StringsKt.trim((CharSequence) text).toString().length());
            sb.append(DXTemplateNamePathUtil.DIR);
            sb.append(this.maxInputCount);
            textView2.setText(sb.toString());
            TextView textView3 = this.inputCountTv;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("inputCountTv");
                textView3 = null;
            }
            ViewExtensionsKt.visible(textView3);
            TextView textView4 = this.inputCountTvBottom;
            if (textView4 != null) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(StringsKt__StringsKt.trim((CharSequence) text).toString().length());
                sb2.append(DXTemplateNamePathUtil.DIR);
                sb2.append(this.maxInputCount);
                textView4.setText(sb2.toString());
            }
            TextView textView5 = this.inputCountTvBottom;
            if (textView5 != null) {
                ViewExtensionsKt.visible(textView5);
            }
        } else {
            TextView textView6 = this.inputCountTv;
            if (textView6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("inputCountTv");
                textView6 = null;
            }
            ViewExtensionsKt.gone(textView6);
            TextView textView7 = this.inputCountTvBottom;
            if (textView7 != null) {
                ViewExtensionsKt.gone(textView7);
            }
        }
        TextView textView8 = this.sendBtn;
        if (textView8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sendBtn");
        } else {
            textView = textView8;
        }
        textView.setEnabled(true);
        TextView textView9 = this.sendTvBottom;
        if (textView9 != null) {
            textView9.setEnabled(true);
        }
        ImageView imageView = this.photoSelectIv;
        if (imageView != null) {
            ViewExtensionsKt.gone(imageView);
        }
        ImageView imageView2 = this.photoIvBottom;
        if (imageView2 != null) {
            ViewExtensionsKt.gone(imageView2);
        }
    }

    public final void onTextEmpty() {
        TextView textView = this.inputCountTv;
        TextView textView2 = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("inputCountTv");
            textView = null;
        }
        ViewExtensionsKt.gone(textView);
        TextView textView3 = this.inputCountTvBottom;
        if (textView3 != null) {
            ViewExtensionsKt.gone(textView3);
        }
        TextView textView4 = this.sendBtn;
        if (textView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sendBtn");
        } else {
            textView2 = textView4;
        }
        textView2.setEnabled(false);
        TextView textView5 = this.sendTvBottom;
        if (textView5 != null) {
            textView5.setEnabled(false);
        }
        if (this.showSendImage && this.currentStyle == Style.f71545IM) {
            ImageView imageView = this.photoSelectIv;
            if (imageView != null) {
                ViewExtensionsKt.visible(imageView);
            }
            ImageView imageView2 = this.photoIvBottom;
            if (imageView2 != null) {
                ViewExtensionsKt.visible(imageView2);
                return;
            }
            return;
        }
        ImageView imageView3 = this.photoSelectIv;
        if (imageView3 != null) {
            ViewExtensionsKt.gone(imageView3);
        }
        ImageView imageView4 = this.photoIvBottom;
        if (imageView4 != null) {
            ViewExtensionsKt.gone(imageView4);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(@Nullable View v) {
        TextView textView = this.sendBtn;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sendBtn");
            textView = null;
        }
        if (Intrinsics.areEqual(v, textView) || Intrinsics.areEqual(v, this.sendTvBottom)) {
            EditText editText = this.messageInputEd;
            if (editText == null) {
                Intrinsics.throwUninitializedPropertyAccessException("messageInputEd");
                editText = null;
            }
            String string = editText.getText().toString();
            Function1<? super String, Unit> function1 = this.onSendClick;
            if (function1 != null) {
                function1.invoke(string);
            }
            EditText editText2 = this.messageInputEd;
            if (editText2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("messageInputEd");
                editText2 = null;
            }
            editText2.setText((CharSequence) null);
            return;
        }
        if (Intrinsics.areEqual(v, this.photoSelectIv) || Intrinsics.areEqual(v, this.photoIvBottom)) {
            Function0<Unit> function0 = this.onImageClick;
            if (function0 != null) {
                function0.invoke();
                return;
            }
            return;
        }
        ImageView imageView = this.ivEmoji;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivEmoji");
            imageView = null;
        }
        if (Intrinsics.areEqual(v, imageView) || Intrinsics.areEqual(v, this.ivEmojiBottom)) {
            switchExpressionBoard();
            return;
        }
        if (Intrinsics.areEqual(v, this.ivMention)) {
            onMentionButtonClick();
            return;
        }
        ImageView imageView2 = this.ivSwitch;
        if (imageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivSwitch");
            imageView2 = null;
        }
        if (Intrinsics.areEqual(v, imageView2) || Intrinsics.areEqual(v, this.ivSwitchBottom)) {
            if (this.currentStyle == Style.POST) {
                ImageView imageView3 = this.ivSwitch;
                if (imageView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("ivSwitch");
                    imageView3 = null;
                }
                if (imageView3.isSelected()) {
                    ToastUtils.showToast$default(Resource.getString(R$string.only_one_voice_record), 0, 2, null);
                    return;
                }
            }
            switchInputMode();
        }
    }

    public final void switchInputMode() {
        InputMode inputMode;
        int i = WhenMappings.$EnumSwitchMapping$1[this.currentMode.ordinal()];
        if (i == 1) {
            inputMode = InputMode.AUDIO;
        } else {
            if (i != 2) {
                throw new NoWhenBranchMatchedException();
            }
            inputMode = InputMode.TEXT;
        }
        setInputMode(inputMode);
    }

    public static /* synthetic */ void switchToTextMode$default(MessageEditText messageEditText, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = true;
        }
        messageEditText.switchToTextMode(z);
    }

    public final void switchToTextMode(boolean showKeyboard) {
        InputMode inputMode = this.currentMode;
        InputMode inputMode2 = InputMode.TEXT;
        if (inputMode == inputMode2) {
            return;
        }
        this.currentMode = inputMode2;
        if (this.currentStyle == Style.POST) {
            ImageView imageView = this.ivSwitch;
            if (imageView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivSwitch");
                imageView = null;
            }
            imageView.setImageResource(com.tmall.campus.p1499ui.R$drawable.selector_audio);
        } else {
            ImageView imageView2 = this.ivSwitch;
            if (imageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivSwitch");
                imageView2 = null;
            }
            imageView2.setImageResource(com.tmall.campus.p1499ui.R$drawable.ic_audio);
        }
        hideAudioBoard();
        EditText editText = this.messageInputEd;
        if (editText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("messageInputEd");
            editText = null;
        }
        ViewExtensionsKt.visible(editText);
        TextView textView = this.tvPressSay;
        if (textView != null) {
            ViewExtensionsKt.gone(textView);
        }
        EditText editText2 = this.messageInputEd;
        if (editText2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("messageInputEd");
            editText2 = null;
        }
        Editable text = editText2.getText();
        onContentChanged(text != null ? text.toString() : null);
        if (showKeyboard) {
            showKeyBoard();
        }
    }

    public final void switchToAudioMode() {
        InputMode inputMode = this.currentMode;
        InputMode inputMode2 = InputMode.AUDIO;
        if (inputMode == inputMode2) {
            return;
        }
        this.currentMode = inputMode2;
        clearFocus();
        EditText editText = null;
        if (this.currentStyle == Style.POST) {
            ImageView imageView = this.ivSwitch;
            if (imageView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivSwitch");
                imageView = null;
            }
            imageView.setImageResource(com.tmall.campus.p1499ui.R$drawable.ic_keyboard);
            hideExpressionBoard$default(this, false, false, 3, null);
            showAudioBoard();
            return;
        }
        ImageView imageView2 = this.ivSwitch;
        if (imageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivSwitch");
            imageView2 = null;
        }
        imageView2.setImageResource(com.tmall.campus.p1499ui.R$drawable.ic_keyboard_dark);
        EditText editText2 = this.messageInputEd;
        if (editText2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("messageInputEd");
        } else {
            editText = editText2;
        }
        ViewExtensionsKt.gone(editText);
        TextView textView = this.tvPressSay;
        if (textView != null) {
            ViewExtensionsKt.visible(textView);
        }
        onTextEmpty();
    }

    private final void initAudioBoard() {
        if (this.currentStyle != Style.POST) {
            return;
        }
        PostAudioBoard postAudioBoard = this.audioBoard;
        if (postAudioBoard != null) {
            postAudioBoard.setRecordListener(new PostAudioBoard.RecordListener() { // from class: com.tmall.common.community.MessageEditText.initAudioBoard.1
                @Override // com.tmall.common.community.PostAudioBoard.RecordListener
                public void onRecordFailed() {
                }

                @Override // com.tmall.common.community.PostAudioBoard.RecordListener
                public void onRecordSuccess(@NotNull String file) {
                    Intrinsics.checkNotNullParameter(file, "file");
                    MessageEditText.this.showAudioFile(file);
                    MessageEditText.switchToTextMode$default(MessageEditText.this, false, 1, null);
                }
            });
        }
        CommentAudioView commentAudioView = this.commentAudioView;
        if (commentAudioView != null) {
            commentAudioView.setOnDeleteClickListener(new Function0<Unit>() { // from class: com.tmall.common.community.MessageEditText.initAudioBoard.2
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
                    MessageEditText.this.deleteAudioFile();
                }
            });
        }
    }

    private final void showAudioBoard() {
        hideKeyBoard();
        hideExpressionBoard$default(this, false, false, 3, null);
        PostAudioBoard postAudioBoard = this.audioBoard;
        if (postAudioBoard != null) {
            postAudioBoard.show();
        }
    }

    private final void hideAudioBoard() {
        PostAudioBoard postAudioBoard = this.audioBoard;
        if (postAudioBoard != null) {
            postAudioBoard.hide();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"SetTextI18n"})
    public final void showAudioFile(String filePath) {
        this.voiceFile = filePath;
        int audioDuration = MediaPlayer.INSTANCE.getAudioDuration(filePath);
        CommentAudioView commentAudioView = this.commentAudioView;
        ImageView imageView = null;
        if (commentAudioView != null) {
            commentAudioView.setAudioMediaInfo(new PostInfo.AudioMediaInfo(null, filePath, null, null));
        }
        CommentAudioView commentAudioView2 = this.commentAudioView;
        if (commentAudioView2 != null) {
            ViewExtensionsKt.visible(commentAudioView2);
        }
        CommentAudioView commentAudioView3 = this.commentAudioView;
        if (commentAudioView3 != null) {
            commentAudioView3.setDuration(audioDuration);
        }
        ImageView imageView2 = this.ivSwitch;
        if (imageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivSwitch");
        } else {
            imageView = imageView2;
        }
        imageView.setSelected(true);
    }

    public final void deleteAudioFile() {
        CommentAudioView commentAudioView = this.commentAudioView;
        if (commentAudioView != null) {
            commentAudioView.stopPlayback();
        }
        CommentAudioView commentAudioView2 = this.commentAudioView;
        if (commentAudioView2 != null) {
            ViewExtensionsKt.gone(commentAudioView2);
        }
        ImageView imageView = null;
        this.voiceFile = null;
        EditText editText = this.messageInputEd;
        if (editText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("messageInputEd");
            editText = null;
        }
        Editable text = editText.getText();
        onContentChanged(text != null ? text.toString() : null);
        ImageView imageView2 = this.ivSwitch;
        if (imageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivSwitch");
        } else {
            imageView = imageView2;
        }
        imageView.setSelected(false);
    }

    @Nullable
    public final String getVoiceFile() {
        return this.voiceFile;
    }

    public final void setVoiceFile(@Nullable String filePath) {
        if (filePath == null || StringsKt__StringsJVMKt.isBlank(filePath)) {
            deleteAudioFile();
        } else if (new File(filePath).exists()) {
            showAudioFile(filePath);
        }
    }

    public final void setInputMode(@NotNull InputMode mode) {
        Intrinsics.checkNotNullParameter(mode, "mode");
        if (this.currentMode != mode) {
            int i = WhenMappings.$EnumSwitchMapping$1[mode.ordinal()];
            if (i == 1) {
                switchToTextMode$default(this, false, 1, null);
            } else {
                if (i != 2) {
                    return;
                }
                switchToAudioMode();
            }
        }
    }

    public static /* synthetic */ void showExpressionBoard$default(MessageEditText messageEditText, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        messageEditText.showExpressionBoard(z);
    }

    public final void showExpressionBoard(boolean anim) {
        this.isSwitchingToExpression = true;
        hideKeyBoard();
        if (this.currentStyle == Style.POST) {
            ImageView imageView = this.ivEmoji;
            if (imageView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivEmoji");
                imageView = null;
            }
            imageView.setImageResource(com.tmall.campus.p1499ui.R$drawable.ic_keyboard);
        } else {
            ImageView imageView2 = this.ivEmoji;
            if (imageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivEmoji");
                imageView2 = null;
            }
            imageView2.setImageResource(com.tmall.campus.p1499ui.R$drawable.ic_keyboard_dark);
            ImageView imageView3 = this.ivEmojiBottom;
            if (imageView3 != null) {
                imageView3.setImageResource(com.tmall.campus.p1499ui.R$drawable.ic_keyboard);
            }
        }
        Function0<Unit> function0 = this.onShowExpressionBoard;
        if (function0 != null) {
            function0.invoke();
        }
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        CoroutineExtensionsKt.launch$default(context, Dispatchers.getMain(), (CoroutineStart) null, new C231081(anim, this, null), 2, (Object) null);
        Activity top2 = ActivityStack.INSTANCE.getTop();
        BaseActivity baseActivity = top2 instanceof BaseActivity ? (BaseActivity) top2 : null;
        if (baseActivity == null) {
            return;
        }
        Logger logger = Logger.INSTANCE;
        String trackPageName = baseActivity.getTrackPageName();
        if (trackPageName == null) {
            trackPageName = "Page_zdz_homepage";
        }
        Logger.viewClick$default(logger, trackPageName, BlockEnum.SEND_EMOJI_BUTTON.getBlock(), null, 4, null);
    }

    /* JADX INFO: renamed from: com.tmall.common.community.MessageEditText$showExpressionBoard$1 */
    /* JADX INFO: compiled from: MessageEditText.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.common.community.MessageEditText$showExpressionBoard$1", m86453f = "MessageEditText.kt", m86454i = {}, m86455l = {485}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C231081 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ boolean $anim;
        int label;
        final /* synthetic */ MessageEditText this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C231081(boolean z, MessageEditText messageEditText, Continuation<? super C231081> continuation) {
            super(2, continuation);
            this.$anim = z;
            this.this$0 = messageEditText;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C231081(this.$anim, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C231081) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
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
            ExpressionBoard expressionBoard = null;
            if (this.$anim) {
                ExpressionBoard expressionBoard2 = this.this$0.expressionBoard;
                if (expressionBoard2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("expressionBoard");
                } else {
                    expressionBoard = expressionBoard2;
                }
                expressionBoard.animateShow();
            } else {
                ExpressionBoard expressionBoard3 = this.this$0.expressionBoard;
                if (expressionBoard3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("expressionBoard");
                } else {
                    expressionBoard = expressionBoard3;
                }
                expressionBoard.show();
            }
            if (this.this$0.currentStyle == Style.f71545IM) {
                this.this$0.showIMExpandedLayout();
            }
            this.this$0.isSwitchingToExpression = false;
            return Unit.INSTANCE;
        }
    }

    public static /* synthetic */ void hideExpressionBoard$default(MessageEditText messageEditText, boolean z, boolean z2, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        if ((i & 2) != 0) {
            z2 = true;
        }
        messageEditText.hideExpressionBoard(z, z2);
    }

    public final void hideExpressionBoard(boolean anim, boolean collapseIM) {
        BaseSoftKeyBoardHelper baseSoftKeyBoardHelper;
        ExpressionBoard expressionBoard = null;
        if (this.currentStyle == Style.POST) {
            ImageView imageView = this.ivEmoji;
            if (imageView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivEmoji");
                imageView = null;
            }
            imageView.setImageResource(com.tmall.campus.p1499ui.R$drawable.ic_emoji);
        } else {
            ImageView imageView2 = this.ivEmoji;
            if (imageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivEmoji");
                imageView2 = null;
            }
            imageView2.setImageResource(com.tmall.campus.p1499ui.R$drawable.ic_emoji_dark);
            ImageView imageView3 = this.ivEmojiBottom;
            if (imageView3 != null) {
                imageView3.setImageResource(com.tmall.campus.p1499ui.R$drawable.ic_emoji);
            }
        }
        if (anim) {
            ExpressionBoard expressionBoard2 = this.expressionBoard;
            if (expressionBoard2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("expressionBoard");
            } else {
                expressionBoard = expressionBoard2;
            }
            expressionBoard.animateHide();
        } else {
            ExpressionBoard expressionBoard3 = this.expressionBoard;
            if (expressionBoard3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("expressionBoard");
            } else {
                expressionBoard = expressionBoard3;
            }
            expressionBoard.hide();
        }
        if (collapseIM && this.currentStyle == Style.f71545IM && ((baseSoftKeyBoardHelper = this.keyboardHelper) == null || !baseSoftKeyBoardHelper.getIsKeyBoardShow())) {
            hideIMExpandedLayout();
        }
        Function0<Unit> function0 = this.onHideExpressionBoard;
        if (function0 != null) {
            function0.invoke();
        }
    }

    public final void switchExpressionBoard() {
        switchToTextMode(false);
        ExpressionBoard expressionBoard = this.expressionBoard;
        if (expressionBoard == null) {
            Intrinsics.throwUninitializedPropertyAccessException("expressionBoard");
            expressionBoard = null;
        }
        if (expressionBoard.isShowingBoard()) {
            lockView();
            hideExpressionBoard$default(this, false, false, 1, null);
            showKeyBoard();
            showRecentBoard();
            unlockView();
            return;
        }
        BaseSoftKeyBoardHelper baseSoftKeyBoardHelper = this.keyboardHelper;
        if (baseSoftKeyBoardHelper != null && baseSoftKeyBoardHelper.getIsKeyBoardShow()) {
            lockView();
            showExpressionBoard$default(this, false, 1, null);
            unlockView();
            return;
        }
        showExpressionBoard(true);
    }

    /* JADX INFO: renamed from: com.tmall.common.community.MessageEditText$unlockView$1 */
    /* JADX INFO: compiled from: MessageEditText.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.common.community.MessageEditText$unlockView$1", m86453f = "MessageEditText.kt", m86454i = {0}, m86455l = {com.bykv.p828vk.component.ttvideo.player.MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_HW_ERR_REASON}, m86456m = "invokeSuspend", m86457n = {RemoteMessageConst.MessageBody.PARAM}, m86458s = {"L$0"})
    public static final class C231121 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        Object L$0;
        int label;

        public C231121(Continuation<? super C231121> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return MessageEditText.this.new C231121(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C231121) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            LinearLayout.LayoutParams layoutParams;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                View outContentView = MessageEditText.this.getOutContentView();
                ViewGroup.LayoutParams layoutParams2 = outContentView != null ? outContentView.getLayoutParams() : null;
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
            View outContentView2 = MessageEditText.this.getOutContentView();
            if (outContentView2 != null) {
                outContentView2.setLayoutParams(layoutParams);
            }
            return Unit.INSTANCE;
        }
    }

    private final void unlockView() {
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        CoroutineExtensionsKt.launch$default(context, Dispatchers.getMain(), (CoroutineStart) null, new C231121(null), 2, (Object) null);
    }

    private final void lockView() {
        View view;
        View view2 = this.outContentView;
        ViewGroup.LayoutParams layoutParams = view2 != null ? view2.getLayoutParams() : null;
        LinearLayout.LayoutParams layoutParams2 = layoutParams instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams : null;
        if (layoutParams2 == null || (view = this.outContentView) == null) {
            return;
        }
        layoutParams2.height = view.getHeight();
        layoutParams2.weight = 0.0f;
        View view3 = this.outContentView;
        if (view3 == null) {
            return;
        }
        view3.setLayoutParams(layoutParams2);
    }

    public final void showRecentBoard() {
        ExpressionBoard expressionBoard = this.expressionBoard;
        if (expressionBoard == null) {
            Intrinsics.throwUninitializedPropertyAccessException("expressionBoard");
            expressionBoard = null;
        }
        expressionBoard.showRecentBoard();
    }

    public final void hideRecentBoard() {
        ExpressionBoard expressionBoard = this.expressionBoard;
        if (expressionBoard == null) {
            Intrinsics.throwUninitializedPropertyAccessException("expressionBoard");
            expressionBoard = null;
        }
        expressionBoard.hideRecentBoard();
    }

    public final boolean isShowingBoard() {
        ExpressionBoard expressionBoard = this.expressionBoard;
        if (expressionBoard == null) {
            Intrinsics.throwUninitializedPropertyAccessException("expressionBoard");
            expressionBoard = null;
        }
        return expressionBoard.isShowingBoard();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void clearFocus() {
        super.clearFocus();
        EditText editText = null;
        hideExpressionBoard$default(this, true, false, 2, null);
        hideKeyBoard();
        EditText editText2 = this.messageInputEd;
        if (editText2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("messageInputEd");
        } else {
            editText = editText2;
        }
        editText.clearFocus();
    }

    public final void getFocus() {
        EditText editText = this.messageInputEd;
        if (editText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("messageInputEd");
            editText = null;
        }
        editText.requestFocus();
        showRecentBoard();
    }

    @Nullable
    public final Editable getText() {
        EditText editText = this.messageInputEd;
        if (editText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("messageInputEd");
            editText = null;
        }
        return editText.getText();
    }

    public final void setText(@Nullable CharSequence text) {
        EditText editText = this.messageInputEd;
        if (editText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("messageInputEd");
            editText = null;
        }
        editText.setText(text);
    }

    public final void setSelection(int index) {
        EditText editText = this.messageInputEd;
        if (editText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("messageInputEd");
            editText = null;
        }
        editText.setSelection(index);
    }

    public final void setHint(@NotNull CharSequence hint) {
        Intrinsics.checkNotNullParameter(hint, "hint");
        EditText editText = this.messageInputEd;
        if (editText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("messageInputEd");
            editText = null;
        }
        editText.setHint(hint);
    }

    @NotNull
    public final EditText getEditText() {
        EditText editText = this.messageInputEd;
        if (editText != null) {
            return editText;
        }
        Intrinsics.throwUninitializedPropertyAccessException("messageInputEd");
        return null;
    }

    public final void showKeyBoard() {
        EditText editText = this.messageInputEd;
        EditText editText2 = null;
        if (editText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("messageInputEd");
            editText = null;
        }
        editText.requestFocus();
        BaseSoftKeyBoardHelper baseSoftKeyBoardHelper = this.keyboardHelper;
        if (baseSoftKeyBoardHelper != null) {
            EditText editText3 = this.messageInputEd;
            if (editText3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("messageInputEd");
            } else {
                editText2 = editText3;
            }
            baseSoftKeyBoardHelper.showKeyboard(editText2);
        }
    }

    public final void hideKeyBoard() {
        BaseSoftKeyBoardHelper baseSoftKeyBoardHelper = this.keyboardHelper;
        if (baseSoftKeyBoardHelper != null) {
            EditText editText = this.messageInputEd;
            if (editText == null) {
                Intrinsics.throwUninitializedPropertyAccessException("messageInputEd");
                editText = null;
            }
            baseSoftKeyBoardHelper.hideKeyboard(editText.getWindowToken());
        }
    }

    @Override // com.tmall.campus.utils.SoftKeyBoardHelper.OnSoftKeyBoardChangeListener
    public void keyBoardShow(int height) {
        hideExpressionBoard$default(this, false, false, 3, null);
        showRecentBoard();
        if (this.currentStyle == Style.f71545IM) {
            showIMExpandedLayout();
        }
    }

    @Override // com.tmall.campus.utils.SoftKeyBoardHelper.OnSoftKeyBoardChangeListener
    public void keyBoardHide(int height) {
        hideRecentBoard();
        if (this.isSwitchingToExpression) {
            return;
        }
        hideIMExpandedLayout();
    }

    @SuppressLint({"ClickableViewAccessibility"})
    private final void initMentionGuide() {
        if (this.currentStyle != Style.POST) {
            return;
        }
        if (((Boolean) KVPreferences.INSTANCE.get("mention_comment_guide_shown", Boolean.FALSE)).booleanValue()) {
            ImageView imageView = this.ivMention;
            if (imageView != null) {
                ViewExtensionsKt.visible(imageView);
            }
            PAGView pAGView = this.pagMentionGuide;
            if (pAGView != null) {
                ViewExtensionsKt.gone(pAGView);
                return;
            }
            return;
        }
        PAGView pAGView2 = this.pagMentionGuide;
        if (pAGView2 != null) {
            ImageView imageView2 = this.ivMention;
            if (imageView2 != null) {
                ViewExtensionsKt.invisible(imageView2);
            }
            ViewExtensionsKt.visible(pAGView2);
            pAGView2.setPath("assets://pag/mention_comment_guide.pag");
            pAGView2.setRepeatCount(1);
            PAGViewExtensionsKt.safePlay(pAGView2);
            pAGView2.setOnTouchListener(new View.OnTouchListener() { // from class: com.tmall.common.community.MessageEditText$$ExternalSyntheticLambda1
                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view, MotionEvent motionEvent) {
                    return MessageEditText.initMentionGuide$lambda$6$lambda$5(this.f$0, view, motionEvent);
                }
            });
            return;
        }
        ImageView imageView3 = this.ivMention;
        if (imageView3 != null) {
            ViewExtensionsKt.visible(imageView3);
        }
    }

    public static final boolean initMentionGuide$lambda$6$lambda$5(MessageEditText this$0, View view, MotionEvent motionEvent) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (motionEvent.getAction() == 1) {
            this$0.onMentionButtonClick();
        }
        return true;
    }

    private final void hideMentionGuide() {
        ImageView imageView = this.ivMention;
        if (imageView != null) {
            ViewExtensionsKt.visible(imageView);
        }
        PAGView pAGView = this.pagMentionGuide;
        if (pAGView != null) {
            ViewExtensionsKt.gone(pAGView);
        }
        KVPreferences.INSTANCE.put("mention_comment_guide_shown", Boolean.TRUE);
    }

    private final void onMentionButtonClick() {
        hideMentionGuide();
        if (!this.isMentionEnabled) {
            ToastUtils.showToast$default(Resource.getString(R$string.mention_max_toast), 0, 2, null);
            return;
        }
        Function0<Unit> function0 = this.onMentionClick;
        if (function0 != null) {
            function0.invoke();
        }
    }

    @NotNull
    public final EditText getInternalEditText() {
        EditText editText = this.messageInputEd;
        if (editText != null) {
            return editText;
        }
        Intrinsics.throwUninitializedPropertyAccessException("messageInputEd");
        return null;
    }

    public final void setMentionEnabled(boolean enabled) {
        this.isMentionEnabled = enabled;
        ImageView imageView = this.ivMention;
        if (imageView != null) {
            imageView.setImageResource(enabled ? R$drawable.ic_mention : R$drawable.ic_mention_disable);
        }
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public final void initIMRecording() {
        if (this.currentStyle != Style.f71545IM) {
            return;
        }
        FixedPAGView fixedPAGView = this.pagAudioWave;
        if (fixedPAGView != null) {
            fixedPAGView.setPath("assets://pag/post_audio_wave.pag");
        }
        FixedPAGView fixedPAGView2 = this.pagAudioWave;
        if (fixedPAGView2 != null) {
            fixedPAGView2.setRepeatCount(-1);
        }
        TextView textView = this.tvPressSay;
        if (textView != null) {
            textView.setOnTouchListener(new View.OnTouchListener() { // from class: com.tmall.common.community.MessageEditText$$ExternalSyntheticLambda0
                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view, MotionEvent motionEvent) {
                    return MessageEditText.initIMRecording$lambda$8(this.f$0, view, motionEvent);
                }
            });
        }
    }

    public static final boolean initIMRecording$lambda$8(MessageEditText this$0, View view, MotionEvent motionEvent) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (this$0.currentMode != InputMode.AUDIO) {
            return false;
        }
        int action = motionEvent.getAction();
        if (action == 0) {
            this$0.startIMRecording();
        } else if (action == 1) {
            this$0.stopIMRecording();
        } else if (action == 2) {
            if (this$0.isRecording) {
                View view2 = this$0.recordingPanel;
                if (view2 == null) {
                    return true;
                }
                Intrinsics.checkNotNull(motionEvent);
                boolean zIsTouchInsideView = this$0.isTouchInsideView(view2, motionEvent);
                if (!zIsTouchInsideView && !this$0.isInCancelState) {
                    this$0.isInCancelState = true;
                    this$0.showIMCancelRecordingState();
                } else if (zIsTouchInsideView && this$0.isInCancelState) {
                    this$0.isInCancelState = false;
                    this$0.showIMRecordingState();
                }
            }
        } else {
            if (action != 3) {
                return false;
            }
            this$0.stopIMRecording();
        }
        return true;
    }

    public final void startIMRecording() {
        Context context = getContext();
        final FragmentActivity fragmentActivity = context instanceof FragmentActivity ? (FragmentActivity) context : null;
        if (fragmentActivity == null) {
            Activity top2 = ActivityStack.INSTANCE.getTop();
            fragmentActivity = top2 instanceof FragmentActivity ? (FragmentActivity) top2 : null;
        }
        if (fragmentActivity != null) {
            int i = WhenMappings.$EnumSwitchMapping$2[RTPermissions.getPermissionState(fragmentActivity, PermissionManager.INSTANCE.getRecordAudioPermissions()).ordinal()];
            if (i == 1) {
                startIMRecordingInternal();
                return;
            }
            if (i == 2) {
                RTPermissions.requestRecordAudio(new Function1<Boolean, Unit>() { // from class: com.tmall.common.community.MessageEditText.startIMRecording.1
                    public final void invoke(boolean z) {
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                        invoke(bool.booleanValue());
                        return Unit.INSTANCE;
                    }
                });
                return;
            }
            if (i != 3) {
                return;
            }
            NormalConfirmDialog normalConfirmDialogNewInstance$default = NormalConfirmDialog.Companion.newInstance$default(NormalConfirmDialog.INSTANCE, Resource.getString(com.tmall.campus.permission.R$string.audio_guide_title), Resource.getString(com.tmall.campus.permission.R$string.permission_record_audio_content), null, null, 12, null);
            normalConfirmDialogNewInstance$default.setOnDismissListener(new Function1<Boolean, Unit>() { // from class: com.tmall.common.community.MessageEditText$startIMRecording$2$1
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
                        JumpPathUtils.openSettings(fragmentActivity);
                    }
                }
            });
            FragmentManager supportFragmentManager = fragmentActivity.getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
            normalConfirmDialogNewInstance$default.show(supportFragmentManager, (String) null);
            return;
        }
        if (!getVoiceRecorder().checkMicrophonePermission()) {
            RTPermissions.requestRecordAudio(new Function1<Boolean, Unit>() { // from class: com.tmall.common.community.MessageEditText.startIMRecording.3
                public final void invoke(boolean z) {
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                    invoke(bool.booleanValue());
                    return Unit.INSTANCE;
                }
            });
        } else {
            startIMRecordingInternal();
        }
    }

    public final void startIMRecordingInternal() {
        if (this.isRecording) {
            return;
        }
        this.isRecording = true;
        this.isInCancelState = false;
        VibratorUtil.performVibration$default(VibratorUtil.INSTANCE, 0L, 1, null);
        getVoiceRecorder().setRecordingListener(new VoiceRecorder.RecordingListener() { // from class: com.tmall.common.community.MessageEditText.startIMRecordingInternal.1
            @Override // com.tmall.common.community.VoiceRecorder.RecordingListener
            public void onPermissionDenied() {
            }

            @Override // com.tmall.common.community.VoiceRecorder.RecordingListener
            public void onRecordingStart(@NotNull String filePath) {
                Intrinsics.checkNotNullParameter(filePath, "filePath");
            }

            @Override // com.tmall.common.community.VoiceRecorder.RecordingListener
            public void onRecordingError(@NotNull String error) {
                Intrinsics.checkNotNullParameter(error, "error");
                MessageEditText.this.getVoiceRecorder().cancelRecording();
                MessageEditText.this.resetIMRecordingState();
            }

            @Override // com.tmall.common.community.VoiceRecorder.RecordingListener
            public void onRecordingStop(@Nullable String filePath, boolean success, boolean isAutoStop) {
                if (isAutoStop && success) {
                    MessageEditText.this.stopIMRecordingAt60s(filePath);
                }
            }
        });
        getVoiceRecorder().startRecording(60000L);
        showIMRecordingState();
        Function0<Unit> function0 = this.onIMRecordingStart;
        if (function0 != null) {
            function0.invoke();
        }
    }

    public final void stopIMRecording() {
        if (this.isRecording) {
            if (this.isInCancelState) {
                getVoiceRecorder().cancelRecording();
                this.voiceFile = null;
            } else {
                String strStopRecording = getVoiceRecorder().stopRecording();
                this.voiceFile = strStopRecording;
                if (strStopRecording != null) {
                    int audioDuration = MediaPlayer.INSTANCE.getAudioDuration(strStopRecording);
                    if (audioDuration <= 2) {
                        ToastUtils.showToast$default(Resource.getString(R$string.recording_too_short), 0, 2, null);
                        FileUtils.INSTANCE.deleteFile(strStopRecording);
                        this.voiceFile = null;
                    } else {
                        Function2<? super String, ? super Long, Unit> function2 = this.onAudioSend;
                        if (function2 != null) {
                            function2.mo86887invoke(strStopRecording, Long.valueOf(audioDuration));
                        }
                        this.voiceFile = null;
                    }
                }
            }
            resetIMRecordingState();
        }
    }

    public final void stopIMRecordingAt60s(String filePath) {
        if (this.isRecording) {
            this.voiceFile = filePath;
            if (filePath != null) {
                int audioDuration = MediaPlayer.INSTANCE.getAudioDuration(filePath);
                if (audioDuration <= 2) {
                    ToastUtils.showToast$default(Resource.getString(R$string.recording_too_short), 0, 2, null);
                    FileUtils.INSTANCE.deleteFile(filePath);
                    this.voiceFile = null;
                } else {
                    Function2<? super String, ? super Long, Unit> function2 = this.onAudioSend;
                    if (function2 != null) {
                        function2.mo86887invoke(filePath, Long.valueOf(audioDuration));
                    }
                    this.voiceFile = null;
                }
            }
            resetIMRecordingState();
        }
    }

    public final void resetIMRecordingState() {
        this.isRecording = false;
        this.isInCancelState = false;
        hideIMRecordingPanel();
        Function0<Unit> function0 = this.onIMRecordingStop;
        if (function0 != null) {
            function0.invoke();
        }
    }

    public final void showIMRecordingState() {
        View view = this.sendPanel;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sendPanel");
            view = null;
        }
        ViewExtensionsKt.gone(view);
        View view2 = this.recordingPanel;
        if (view2 != null) {
            ViewExtensionsKt.visible(view2);
        }
        FixedPAGView fixedPAGView = this.pagAudioWave;
        if (fixedPAGView != null) {
            ViewExtensionsKt.visible(fixedPAGView);
        }
        FixedPAGView fixedPAGView2 = this.pagAudioWave;
        if (fixedPAGView2 != null) {
            PAGViewExtensionsKt.safePlay(fixedPAGView2);
        }
        ImageView imageView = this.ivStopWave;
        if (imageView != null) {
            ViewExtensionsKt.gone(imageView);
        }
        TextView textView = this.tvGestureTip;
        if (textView != null) {
            textView.setTextColor(Resource.INSTANCE.getColor(R$color.color_999999));
        }
        TextView textView2 = this.tvGestureTip;
        if (textView2 == null) {
            return;
        }
        textView2.setText(Resource.getString(R$string.im_audio_send_tip));
    }

    public final void showIMCancelRecordingState() {
        VibratorUtil.performVibration$default(VibratorUtil.INSTANCE, 0L, 1, null);
        FixedPAGView fixedPAGView = this.pagAudioWave;
        if (fixedPAGView != null) {
            fixedPAGView.stop();
        }
        FixedPAGView fixedPAGView2 = this.pagAudioWave;
        if (fixedPAGView2 != null) {
            ViewExtensionsKt.gone(fixedPAGView2);
        }
        ImageView imageView = this.ivStopWave;
        if (imageView != null) {
            ViewExtensionsKt.visible(imageView);
        }
        TextView textView = this.tvGestureTip;
        if (textView != null) {
            textView.setTextColor(Resource.INSTANCE.getColor(R$color.color_FF485E));
        }
        TextView textView2 = this.tvGestureTip;
        if (textView2 == null) {
            return;
        }
        textView2.setText(Resource.getString(com.tmall.campus.p1499ui.R$string.release_to_cancel));
    }

    public final void hideIMRecordingPanel() {
        View view = this.recordingPanel;
        if (view != null) {
            ViewExtensionsKt.gone(view);
        }
        View view2 = this.sendPanel;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sendPanel");
            view2 = null;
        }
        ViewExtensionsKt.visible(view2);
    }

    public final boolean isTouchInsideView(View view, MotionEvent event) {
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        int i = iArr[0];
        int i2 = iArr[1];
        float rawX = event.getRawX();
        float rawY = event.getRawY();
        return rawX >= ((float) i) && rawX <= ((float) (i + view.getWidth())) && rawY >= ((float) i2) && rawY <= ((float) (i2 + view.getHeight()));
    }

    public final void showIMExpandedLayout() {
        View view = this.sendBtnContainer;
        if (view != null) {
            ViewExtensionsKt.gone(view);
        }
        ImageView imageView = this.ivSwitch;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivSwitch");
            imageView = null;
        }
        ViewExtensionsKt.gone(imageView);
        View view2 = this.bottomBar;
        if (view2 != null) {
            ViewExtensionsKt.visible(view2);
        }
        ConstraintLayout constraintLayout = this.clInput;
        ViewGroup.LayoutParams layoutParams = constraintLayout != null ? constraintLayout.getLayoutParams() : null;
        if (layoutParams != null) {
            layoutParams.height = getContext().getResources().getDimensionPixelSize(R$dimen.dp_80);
        }
        ConstraintLayout constraintLayout2 = this.clInput;
        if (constraintLayout2 != null) {
            constraintLayout2.setBackgroundResource(com.tmall.campus.p1499ui.R$drawable.bg_f8f8f8_8);
        }
        ConstraintLayout constraintLayout3 = this.clInput;
        if (constraintLayout3 != null) {
            constraintLayout3.requestLayout();
        }
    }

    public final void hideIMExpandedLayout() {
        View view = this.bottomBar;
        if (view != null) {
            ViewExtensionsKt.gone(view);
        }
        ImageView imageView = this.ivSwitch;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivSwitch");
            imageView = null;
        }
        ViewExtensionsKt.visible(imageView);
        View view2 = this.sendBtnContainer;
        if (view2 != null) {
            ViewExtensionsKt.visible(view2);
        }
        ConstraintLayout constraintLayout = this.clInput;
        ViewGroup.LayoutParams layoutParams = constraintLayout != null ? constraintLayout.getLayoutParams() : null;
        if (layoutParams != null) {
            layoutParams.height = getContext().getResources().getDimensionPixelSize(R$dimen.dp_40);
        }
        ConstraintLayout constraintLayout2 = this.clInput;
        if (constraintLayout2 != null) {
            constraintLayout2.setBackgroundResource(com.tmall.campus.p1499ui.R$drawable.bg_chat_edit_input);
        }
        ConstraintLayout constraintLayout3 = this.clInput;
        if (constraintLayout3 != null) {
            constraintLayout3.requestLayout();
        }
    }
}
