package com.mxchip.sdk.mesh;

import android.app.Application;
import android.bluetooth.BluetoothDevice;
import com.mxchip.sdk.mesh.bean.MeshMsgSender;
import com.mxchip.sdk.mesh.bean.MeshState;
import com.mxchip.sdk.mesh.mesh.MeshConnectionManager;
import com.mxchip.sdk.mesh.mesh.MeshMessageManager;
import com.mxchip.sdk.mesh.mesh.NrfMeshRepository;
import com.mxchip.sdk.mesh.mesh.data.IndicateRequest;
import com.mxchip.sdk.mesh.util.MeshMessageUtil;
import com.mxchip.sdk.nordicmesh.ApplicationKey;
import com.mxchip.sdk.nordicmesh.Features;
import com.mxchip.sdk.nordicmesh.MeshNetwork;
import com.mxchip.sdk.nordicmesh.NetworkKey;
import com.mxchip.sdk.nordicmesh.NodeKey;
import com.mxchip.sdk.nordicmesh.logger.MeshLogger;
import com.mxchip.sdk.nordicmesh.models.VendorModel;
import com.mxchip.sdk.nordicmesh.transport.ConfigAppKeyAdd;
import com.mxchip.sdk.nordicmesh.transport.ConfigCompositionDataGet;
import com.mxchip.sdk.nordicmesh.transport.Element;
import com.mxchip.sdk.nordicmesh.transport.MeshMessage;
import com.mxchip.sdk.nordicmesh.transport.MeshModel;
import com.mxchip.sdk.nordicmesh.transport.ProvisionedMeshNode;
import com.mxchip.sdk.nordicmesh.transport.ProxyConfigAddAddressToFilter;
import com.mxchip.sdk.nordicmesh.transport.ProxyConfigRemoveAddressFromFilter;
import com.mxchip.sdk.nordicmesh.transport.VendorModelMessageAcked;
import com.mxchip.sdk.nordicmesh.transport.VendorModelMessageUnacked;
import com.mxchip.sdk.nordicmesh.utils.AddressArray;
import com.mxchip.sdk.nordicmesh.utils.AuthenticationOOBMethods;
import com.mxchip.sdk.nordicmesh.utils.MeshAddress;
import com.mxchip.sdk.nordicmesh.utils.MeshParserUtils;
import com.mxchip.sdk.nordicmesh.utils.SecureUtils;
import com.taobao.login4android.biz.alipaysso.AlipayConstant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executors;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.CharsKt__CharJVMKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import mtopsdk.common.util.SymbolExpUtil;
import org.android.agoo.common.AgooConstants;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: MXMesh.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(m86442d1 = {"\u0000Â\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0015\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001B\u000b\b\u0002¢\u0006\u0006\b«\u0001\u0010¬\u0001J\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\b2\u0006\u0010\u0007\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\t\u0010\nJG\u0010\u0014\u001a\u00020\u00122\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2&\u0010\u0013\u001a\"\u0012\u0004\u0012\u00020\u0010\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0011\u0012\u0004\u0012\u00020\u00120\u000fH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J3\u0010\u001c\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u00182\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00120\u001aH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010 \u001a\u00020\u00122\u0006\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b \u0010!J5\u0010(\u001a\u00020\u00122\u0006\u0010#\u001a\u00020\"2\b\b\u0002\u0010$\u001a\u00020\r2\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\u00182\b\b\u0002\u0010'\u001a\u00020&¢\u0006\u0004\b(\u0010)J\u0015\u0010+\u001a\u00020\u00122\u0006\u0010*\u001a\u00020\u0018¢\u0006\u0004\b+\u0010,J\r\u0010-\u001a\u00020\u0018¢\u0006\u0004\b-\u0010.J\u0015\u00100\u001a\u00020\u00122\u0006\u0010/\u001a\u00020\u0018¢\u0006\u0004\b0\u0010,J\u0015\u00102\u001a\u00020\u00122\u0006\u00101\u001a\u00020\u0018¢\u0006\u0004\b2\u0010,J)\u00104\u001a\u00020\u00122\u0006\u00103\u001a\u00020\u00022\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00120\u001a¢\u0006\u0004\b4\u00105J5\u00106\u001a\u00020\u00122\u0006\u0010\u0007\u001a\u00020\u00022\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00120\u001a¢\u0006\u0004\b6\u00107J\u0015\u00108\u001a\u00020\u00122\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b8\u00109J\u000f\u0010:\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b:\u0010;J\u0017\u0010=\u001a\u0004\u0018\u00010<2\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b=\u0010>J\u0017\u0010@\u001a\u0004\u0018\u00010?2\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b@\u0010AJ\u0015\u0010B\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\b¢\u0006\u0004\bB\u0010CJ\u0017\u0010D\u001a\u0004\u0018\u00010\u00162\u0006\u0010*\u001a\u00020\u0018¢\u0006\u0004\bD\u0010EJ\u0017\u0010D\u001a\u0004\u0018\u00010\u00162\u0006\u0010F\u001a\u00020\u0002¢\u0006\u0004\bD\u0010GJ\u0015\u0010H\u001a\u00020\r2\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\bH\u0010IJL\u0010M\u001a\u00020\u00122\u0006\u0010\f\u001a\u00020\u000b25\u0010\u0013\u001a1\u0012\u0004\u0012\u00020\u0010\u0012!\u0012\u001f\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0011¢\u0006\f\bJ\u0012\b\bK\u0012\u0004\b\b(L\u0012\u0004\u0012\u00020\u00120\u000f¢\u0006\u0004\bM\u0010NJ1\u0010O\u001a\u00020\u00122\u0006\u0010F\u001a\u00020\u00022\u0006\u0010*\u001a\u00020\u00182\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00120\u001a¢\u0006\u0004\bO\u0010PJ1\u0010S\u001a\u00020\u00122\u0006\u0010R\u001a\u00020Q2\u0006\u0010F\u001a\u00020\u00022\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00120\u001a¢\u0006\u0004\bS\u0010TJ3\u0010U\u001a\u00020\u00122\u0006\u0010R\u001a\u00020Q2\u0006\u0010F\u001a\u00020\u00022\u0014\u0010\u0013\u001a\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u001a¢\u0006\u0004\bU\u0010TJ\u0015\u0010V\u001a\u00020\u00122\u0006\u0010R\u001a\u00020Q¢\u0006\u0004\bV\u0010WJ[\u0010Y\u001a\u00020\u00122\u0006\u0010F\u001a\u00020\u00022D\u0010\u0013\u001a@\u0012\u0013\u0012\u00110\u0010¢\u0006\f\bJ\u0012\b\bK\u0012\u0004\b\b(X\u0012!\u0012\u001f\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0011¢\u0006\f\bJ\u0012\b\bK\u0012\u0004\b\b(L\u0012\u0004\u0012\u00020\u00120\u000f¢\u0006\u0004\bY\u0010ZJc\u0010]\u001a\u00020\u00122\u0006\u0010F\u001a\u00020\u00022\u0006\u0010\\\u001a\u00020[2D\u0010\u0013\u001a@\u0012\u0013\u0012\u00110\u0010¢\u0006\f\bJ\u0012\b\bK\u0012\u0004\b\b(X\u0012!\u0012\u001f\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0011¢\u0006\f\bJ\u0012\b\bK\u0012\u0004\b\b(L\u0012\u0004\u0012\u00020\u00120\u000f¢\u0006\u0004\b]\u0010^J)\u0010_\u001a\u00020\u00122\u0006\u0010F\u001a\u00020\u00022\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00120\u001a¢\u0006\u0004\b_\u00105J\u0019\u0010`\u001a\u00020\u00122\n\b\u0002\u0010F\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b`\u00109J\r\u0010a\u001a\u00020\r¢\u0006\u0004\ba\u0010bJ\u0019\u0010c\u001a\u00020\u00122\n\b\u0002\u0010F\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\bc\u00109J£\u0001\u0010o\u001a\u00020\u00122\u0006\u0010d\u001a\u00020\u00022\u0006\u0010e\u001a\u00020\u00182\u0006\u0010g\u001a\u00020f2H\b\u0002\u0010\u001b\u001aB\u0012\u0013\u0012\u00110\u0010¢\u0006\f\bJ\u0012\b\bK\u0012\u0004\b\b(X\u0012!\u0012\u001f\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0011¢\u0006\f\bJ\u0012\b\bK\u0012\u0004\b\b(L\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u000f2\b\b\u0002\u0010h\u001a\u00020\r2\b\b\u0002\u0010i\u001a\u00020\r2\b\b\u0002\u0010j\u001a\u00020&2\b\b\u0002\u0010k\u001a\u00020\r2\b\b\u0002\u0010l\u001a\u00020\rH\u0000¢\u0006\u0004\bm\u0010nJÁ\u0001\u0010u\u001a\u00020\u00122\u0006\u0010F\u001a\u00020\u00022\u0006\u0010p\u001a\u00020\u00182\u0006\u0010q\u001a\u00020\u00022\u0006\u0010r\u001a\u00020\u00022H\b\u0002\u0010\u001b\u001aB\u0012\u0013\u0012\u00110\u0010¢\u0006\f\bJ\u0012\b\bK\u0012\u0004\b\b(X\u0012!\u0012\u001f\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0011¢\u0006\f\bJ\u0012\b\bK\u0012\u0004\b\b(L\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u000f2\b\b\u0002\u0010h\u001a\u00020\r2\b\b\u0002\u0010i\u001a\u00020\r2\b\b\u0002\u0010j\u001a\u00020&2\n\b\u0002\u0010s\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010l\u001a\u00020\r2\b\b\u0002\u0010t\u001a\u00020\r¢\u0006\u0004\bu\u0010vJ/\u0010z\u001a\u00020\u00122\u0006\u0010w\u001a\u00020\u00182\u0006\u0010q\u001a\u00020\u00022\u0006\u0010x\u001a\u00020\u00022\b\b\u0002\u0010y\u001a\u00020\u0018¢\u0006\u0004\bz\u0010{J>\u0010|\u001a\u00020\u00122/\u0010\u001b\u001a+\u0012\u001f\u0012\u001d\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00010\u0011¢\u0006\f\bJ\u0012\b\bK\u0012\u0004\b\b(L\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u001a¢\u0006\u0004\b|\u0010}J#\u0010~\u001a\u00020\u00122\u0014\u0010\u001b\u001a\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u001a¢\u0006\u0004\b~\u0010}J;\u0010\u0080\u0001\u001a\u00020\u00122\u0006\u0010\u007f\u001a\u00020\u00182!\u0010\u001b\u001a\u001d\u0012\u0013\u0012\u00110\u0018¢\u0006\f\bJ\u0012\b\bK\u0012\u0004\b\b(/\u0012\u0004\u0012\u00020\u00120\u001a¢\u0006\u0006\b\u0080\u0001\u0010\u0081\u0001J%\u0010\u0082\u0001\u001a\u00020\u00122\u0014\u0010\u001b\u001a\u0010\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u001a¢\u0006\u0005\b\u0082\u0001\u0010}J5\u0010\u0087\u0001\u001a\u00020\u00122\u0007\u0010\u0083\u0001\u001a\u00020\r2\b\u0010\u0085\u0001\u001a\u00030\u0084\u00012\b\u0010\u0086\u0001\u001a\u00030\u0084\u00012\u0006\u0010F\u001a\u00020\u0002¢\u0006\u0006\b\u0087\u0001\u0010\u0088\u0001R\u0019\u0010\u0089\u0001\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0089\u0001\u0010\u008a\u0001R\u0019\u0010\u008b\u0001\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008b\u0001\u0010\u008a\u0001R)\u0010\u008d\u0001\u001a\u00020\u00182\u0007\u0010\u008c\u0001\u001a\u00020\u00188\u0000@BX\u0080\u000e¢\u0006\u000f\n\u0006\b\u008d\u0001\u0010\u008a\u0001\u001a\u0005\b\u008e\u0001\u0010.R\u001f\u0010\u0092\u0001\u001a\u00020\u00188BX\u0082\u0084\u0002¢\u0006\u000f\n\u0006\b\u008f\u0001\u0010\u0090\u0001\u001a\u0005\b\u0091\u0001\u0010.RC\u0010\u0094\u0001\u001a\u001d\u0012\u0011\u0012\u000f\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020<0\u0093\u0001\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u001a8\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0006\b\u0094\u0001\u0010\u0095\u0001\u001a\u0006\b\u0096\u0001\u0010\u0097\u0001\"\u0005\b\u0098\u0001\u0010}RB\u0010\u0099\u0001\u001a\u001c\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00010\u0011\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u001a8\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0006\b\u0099\u0001\u0010\u0095\u0001\u001a\u0006\b\u009a\u0001\u0010\u0097\u0001\"\u0005\b\u009b\u0001\u0010}R6\u0010\u009c\u0001\u001a\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u001a8\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0006\b\u009c\u0001\u0010\u0095\u0001\u001a\u0006\b\u009d\u0001\u0010\u0097\u0001\"\u0005\b\u009e\u0001\u0010}R6\u0010\u009f\u0001\u001a\u001f\u0012\u0013\u0012\u00110\u0018¢\u0006\f\bJ\u0012\b\bK\u0012\u0004\b\b(/\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009f\u0001\u0010\u0095\u0001R\u001a\u0010¡\u0001\u001a\u00030 \u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b¡\u0001\u0010¢\u0001R\u001a\u0010¤\u0001\u001a\u00030£\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b¤\u0001\u0010¥\u0001R'\u0010ª\u0001\u001a\t\u0012\u0004\u0012\u00020\u001e0¦\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b§\u0001\u0010\u0090\u0001\u001a\u0006\b¨\u0001\u0010©\u0001¨\u0006\u00ad\u0001"}, m86443d2 = {"Lcom/mxchip/sdk/mesh/MXMesh;", "", "", "applicationKey", "Lcom/mxchip/sdk/nordicmesh/ApplicationKey;", "getApplicationKeyByString", "(Ljava/lang/String;)Lcom/mxchip/sdk/nordicmesh/ApplicationKey;", "networkKey", "", "getAppKey", "(Ljava/lang/String;)Ljava/util/List;", "", "filterAddress", "", "isAdd", "Lkotlin/Function2;", "Lcom/mxchip/sdk/mesh/bean/MeshState;", "", "", "resultState", "sendProxyFilter", "([IZLkotlin/jvm/functions/Function2;)V", "Lcom/mxchip/sdk/nordicmesh/transport/ProvisionedMeshNode;", "node", "", "appKeyIndex", "Lkotlin/Function1;", "callback", "getCompositionData", "(Lcom/mxchip/sdk/nordicmesh/transport/ProvisionedMeshNode;ILkotlin/jvm/functions/Function1;)V", "Lcom/mxchip/sdk/mesh/bean/MeshMsgSender;", "meshMsgSender", "realSendMessage", "(Lcom/mxchip/sdk/mesh/bean/MeshMsgSender;)V", "Landroid/app/Application;", "application", "logEnable", "companyIdentifierHex", "", "messageQueueIntervalMillisecond", "initMesh", "(Landroid/app/Application;ZLjava/lang/Integer;J)V", "unicastAddress", "setProvisionerUnicastAddress", "(I)V", "getMeshMessageSequence", "()I", "sequence", "setMeshMessageSequence", "ivIndex", "setIvIndex", "meshNetworkConfig", "importMeshNetwork", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "createNetworkKey", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "setUseNetworkKey", "(Ljava/lang/String;)V", "getUseNetworkKey", "()Ljava/lang/String;", "", "getNetworkKeyId", "(Ljava/lang/String;)[B", "Lcom/mxchip/sdk/nordicmesh/NetworkKey;", "getNetworkKey", "(Ljava/lang/String;)Lcom/mxchip/sdk/nordicmesh/NetworkKey;", "getAllNode", "()Ljava/util/List;", "getNode", "(I)Lcom/mxchip/sdk/nordicmesh/transport/ProvisionedMeshNode;", AlipayConstant.SSO_ALIPAY_UUID_KEY, "(Ljava/lang/String;)Lcom/mxchip/sdk/nordicmesh/transport/ProvisionedMeshNode;", "deleteNode", "(Lcom/mxchip/sdk/nordicmesh/transport/ProvisionedMeshNode;)Z", "Lkotlin/ParameterName;", "name", "resultMap", "addProxyFilter", "([ILkotlin/jvm/functions/Function2;)V", "setUnprovisionedNodeUnicastAddress", "(Ljava/lang/String;ILkotlin/jvm/functions/Function1;)V", "Landroid/bluetooth/BluetoothDevice;", "bluetoothDevice", "startPairByNoOOB", "(Landroid/bluetooth/BluetoothDevice;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "connect", "connectProxy", "(Landroid/bluetooth/BluetoothDevice;)V", "meshState", "identifyNode", "(Ljava/lang/String;Lkotlin/jvm/functions/Function2;)V", "Lcom/mxchip/sdk/nordicmesh/utils/AuthenticationOOBMethods;", "authMethod", "startProvision", "(Ljava/lang/String;Lcom/mxchip/sdk/nordicmesh/utils/AuthenticationOOBMethods;Lkotlin/jvm/functions/Function2;)V", "bindApplicationKey", "destroyProvisioningData", "isConnected", "()Z", "disConnect", "callbackKey", "dst", "Lcom/mxchip/sdk/nordicmesh/transport/MeshMessage;", "message", "timeout", "retry", "timeoutMillis", "isAutoRemoveCallback", "isUseMeshMsgQueue", "sendMessage$lib_mesh_release", "(Ljava/lang/String;ILcom/mxchip/sdk/nordicmesh/transport/MeshMessage;Lkotlin/jvm/functions/Function2;ZZJZZ)V", "sendMessage", "elementIndex", "opcode", "paramHex", "tid", "isSegmentedMessage", "sendDeviceMessage", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function2;ZZJLjava/lang/String;Ljava/lang/String;ZZ)V", "groupAdd", "hex", "sendCount", "sendGroupMessage", "(ILjava/lang/String;Ljava/lang/String;I)V", "setReceiveMeshMessageCallback", "(Lkotlin/jvm/functions/Function1;)V", "setMeshConnectStateCallback", "sequenceUpdateInterval", "setMeshMessageSequenceUpdatedCallback", "(ILkotlin/jvm/functions/Function1;)V", "setIvIndexUpdatedCallback", "enable", "Ljava/util/UUID;", "serviceUUID", "indicateUUID", "setGattOtherIndicateService", "(ZLjava/util/UUID;Ljava/util/UUID;Ljava/lang/String;)V", "oldSequence", "I", "meshMsgSequenceUpdateInterval", "<set-?>", "COMPANY_IDENTIFIER", "getCOMPANY_IDENTIFIER$lib_mesh_release", "_modelId$delegate", "Lkotlin/Lazy;", "get_modelId", "_modelId", "Lkotlin/Pair;", "otherMsgCallback", "Lkotlin/jvm/functions/Function1;", "getOtherMsgCallback$lib_mesh_release", "()Lkotlin/jvm/functions/Function1;", "setOtherMsgCallback$lib_mesh_release", "meshMsgCallback", "getMeshMsgCallback$lib_mesh_release", "setMeshMsgCallback$lib_mesh_release", "connectStateCallback", "getConnectStateCallback$lib_mesh_release", "setConnectStateCallback$lib_mesh_release", "_msgSequenceUpdateCallback", "Lcom/mxchip/sdk/mesh/mesh/MeshConnectionManager;", "_meshConnection", "Lcom/mxchip/sdk/mesh/mesh/MeshConnectionManager;", "Lcom/mxchip/sdk/mesh/mesh/MeshMessageManager;", "_meshMessage", "Lcom/mxchip/sdk/mesh/mesh/MeshMessageManager;", "Ljava/util/concurrent/ConcurrentLinkedQueue;", "_msgQueue$delegate", "get_msgQueue", "()Ljava/util/concurrent/ConcurrentLinkedQueue;", "_msgQueue", "<init>", "()V", "lib-mesh_release"}, m86444k = 1, m86445mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nMXMesh.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MXMesh.kt\ncom/mxchip/sdk/mesh/MXMesh\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,1272:1\n1855#2,2:1273\n1864#2,2:1275\n1855#2:1277\n288#2,2:1278\n1856#2:1280\n1866#2:1281\n1855#2,2:1282\n1855#2,2:1284\n1855#2,2:1286\n1855#2,2:1288\n288#2,2:1290\n1855#2,2:1292\n13600#3,2:1294\n*S KotlinDebug\n*F\n+ 1 MXMesh.kt\ncom/mxchip/sdk/mesh/MXMesh\n*L\n398#1:1273,2\n408#1:1275,2\n412#1:1277\n415#1:1278,2\n412#1:1280\n408#1:1281\n512#1:1282,2\n521#1:1284,2\n530#1:1286,2\n541#1:1288,2\n559#1:1290,2\n562#1:1292,2\n683#1:1294,2\n*E\n"})
public final class MXMesh {
    public static MeshConnectionManager _meshConnection;
    public static MeshMessageManager _meshMessage;

    @Nullable
    public static Function1<? super Integer, Unit> _msgSequenceUpdateCallback;

    @Nullable
    public static Function1<? super MeshState, Unit> connectStateCallback;

    @Nullable
    public static Function1<? super Map<String, ? extends Object>, Unit> meshMsgCallback;
    public static int oldSequence;

    @Nullable
    public static Function1<? super Pair<String, byte[]>, Unit> otherMsgCallback;

    @NotNull
    public static final MXMesh INSTANCE = new MXMesh();
    public static int meshMsgSequenceUpdateInterval = 50;
    public static int COMPANY_IDENTIFIER = 2338;

    /* JADX INFO: renamed from: _modelId$delegate, reason: from kotlin metadata */
    @NotNull
    public static final Lazy _modelId = LazyKt__LazyJVMKt.lazy(new Function0<Integer>() { // from class: com.mxchip.sdk.mesh.MXMesh$_modelId$2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final Integer invoke() {
            return Integer.valueOf(MXMesh.INSTANCE.getCOMPANY_IDENTIFIER$lib_mesh_release() << 16);
        }
    });

    /* JADX INFO: renamed from: _msgQueue$delegate, reason: from kotlin metadata */
    @NotNull
    public static final Lazy _msgQueue = LazyKt__LazyJVMKt.lazy(new Function0<ConcurrentLinkedQueue<MeshMsgSender>>() { // from class: com.mxchip.sdk.mesh.MXMesh$_msgQueue$2
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final ConcurrentLinkedQueue<MeshMsgSender> invoke() {
            return new ConcurrentLinkedQueue<>();
        }
    });

    public final int getCOMPANY_IDENTIFIER$lib_mesh_release() {
        return COMPANY_IDENTIFIER;
    }

    public final int get_modelId() {
        return ((Number) _modelId.getValue()).intValue();
    }

    @Nullable
    public final Function1<Pair<String, byte[]>, Unit> getOtherMsgCallback$lib_mesh_release() {
        return otherMsgCallback;
    }

    @Nullable
    public final Function1<Map<String, ? extends Object>, Unit> getMeshMsgCallback$lib_mesh_release() {
        return meshMsgCallback;
    }

    @Nullable
    public final Function1<MeshState, Unit> getConnectStateCallback$lib_mesh_release() {
        return connectStateCallback;
    }

    public final ConcurrentLinkedQueue<MeshMsgSender> get_msgQueue() {
        return (ConcurrentLinkedQueue) _msgQueue.getValue();
    }

    public static /* synthetic */ void initMesh$default(MXMesh mXMesh, Application application, boolean z, Integer num, long j, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        boolean z2 = z;
        if ((i & 4) != 0) {
            num = null;
        }
        Integer num2 = num;
        if ((i & 8) != 0) {
            j = 200;
        }
        mXMesh.initMesh(application, z2, num2, j);
    }

    public final void initMesh(@NotNull Application application, boolean logEnable, @Nullable Integer companyIdentifierHex, final long messageQueueIntervalMillisecond) {
        Intrinsics.checkNotNullParameter(application, "application");
        MeshLogger.enableLog(logEnable);
        if (companyIdentifierHex != null) {
            COMPANY_IDENTIFIER = companyIdentifierHex.intValue();
        }
        NrfMeshRepository nrfMeshRepository = new NrfMeshRepository(application);
        _meshConnection = new MeshConnectionManager(nrfMeshRepository);
        _meshMessage = new MeshMessageManager(nrfMeshRepository);
        MeshLogger.info("MXMesh", "mesh init success.");
        Executors.newCachedThreadPool().execute(new Runnable() { // from class: com.mxchip.sdk.mesh.MXMesh$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() throws InterruptedException {
                MXMesh.initMesh$lambda$2(messageQueueIntervalMillisecond);
            }
        });
    }

    public static final void initMesh$lambda$2(long j) throws InterruptedException {
        MeshMsgSender meshMsgSenderPoll;
        int parametersLength;
        while (true) {
            MXMesh mXMesh = INSTANCE;
            if ((!mXMesh.get_msgQueue().isEmpty()) && (meshMsgSenderPoll = mXMesh.get_msgQueue().poll()) != null) {
                mXMesh.realSendMessage(meshMsgSenderPoll);
                if (meshMsgSenderPoll.getMessage().getParametersLength() % 10 == 0) {
                    parametersLength = meshMsgSenderPoll.getMessage().getParametersLength() / 10;
                } else {
                    parametersLength = (meshMsgSenderPoll.getMessage().getParametersLength() / 10) + 1;
                }
                long j2 = ((long) (parametersLength * 50)) + j;
                MeshLogger.debug("MXMesh", "message queue delay(" + j2 + ")");
                Thread.sleep(j2);
            }
        }
    }

    public final void setProvisionerUnicastAddress(int unicastAddress) {
        MeshLogger.info("MXMesh", "setProvisionerUnicastAddress()");
        MeshConnectionManager meshConnectionManager = _meshConnection;
        if (meshConnectionManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_meshConnection");
            meshConnectionManager = null;
        }
        MeshNetwork meshNetwork = meshConnectionManager.getMeshNetwork();
        if (meshNetwork != null) {
            meshNetwork.getSelectedProvisioner().assignProvisionerAddress(Integer.valueOf(unicastAddress));
            ProvisionedMeshNode node = meshNetwork.getNode(meshNetwork.getSelectedProvisioner().getProvisionerUuid());
            if (node != null) {
                Intrinsics.checkNotNullExpressionValue(node, "getNode(this.selectedProvisioner.provisionerUuid)");
                node.setUnicastAddress(unicastAddress);
                MeshLogger.info("MXMesh", "provisioner unicastAddress applying: " + unicastAddress);
            }
        }
    }

    public final int getMeshMessageSequence() {
        ProvisionedMeshNode node;
        MeshConnectionManager meshConnectionManager = _meshConnection;
        if (meshConnectionManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_meshConnection");
            meshConnectionManager = null;
        }
        MeshNetwork meshNetwork = meshConnectionManager.getMeshNetwork();
        if (meshNetwork != null && (node = meshNetwork.getNode(meshNetwork.getSelectedProvisioner().getProvisionerUuid())) != null) {
            Intrinsics.checkNotNullExpressionValue(node, "getNode(this.selectedProvisioner.provisionerUuid)");
            return node.getSequenceNumber();
        }
        MeshLogger.error("MXMesh", "getMeshMessageSequence() meshNetwork is null return 0");
        return 0;
    }

    public final void setMeshMessageSequence(int sequence) {
        ProvisionedMeshNode node;
        MeshLogger.info("MXMesh", "setMeshMessageSequence()");
        MeshConnectionManager meshConnectionManager = _meshConnection;
        if (meshConnectionManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_meshConnection");
            meshConnectionManager = null;
        }
        MeshNetwork meshNetwork = meshConnectionManager.getMeshNetwork();
        if (meshNetwork == null || (node = meshNetwork.getNode(meshNetwork.getSelectedProvisioner().getProvisionerUuid())) == null) {
            return;
        }
        Intrinsics.checkNotNullExpressionValue(node, "getNode(this.selectedProvisioner.provisionerUuid)");
        if (sequence >= 16776960) {
            sequence = 0;
        }
        node.setSequenceNumber(sequence);
        MeshLogger.info("MXMesh", "sequenceNumber applying: " + node.getSequenceNumber());
        Function1<? super Integer, Unit> function1 = _msgSequenceUpdateCallback;
        if (function1 != null) {
            function1.invoke(Integer.valueOf(node.getSequenceNumber()));
        }
    }

    public final void setIvIndex(int ivIndex) {
        MeshConnectionManager meshConnectionManager = _meshConnection;
        if (meshConnectionManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_meshConnection");
            meshConnectionManager = null;
        }
        meshConnectionManager.setIvIndex(ivIndex);
    }

    public final synchronized void importMeshNetwork(@NotNull String meshNetworkConfig, @NotNull Function1<? super MeshState, Unit> resultState) {
        JSONArray jSONArray;
        int i;
        int i2;
        int iIntValue;
        JSONArray jSONArray2;
        int i3;
        int i4;
        int i5;
        Intrinsics.checkNotNullParameter(meshNetworkConfig, "meshNetworkConfig");
        Intrinsics.checkNotNullParameter(resultState, "resultState");
        MeshLogger.info("MXMesh", "importMesh: " + meshNetworkConfig);
        if (meshNetworkConfig.length() == 0) {
            resultState.invoke(MeshState.FAIL);
            return;
        }
        MeshConnectionManager meshConnectionManager = _meshConnection;
        if (meshConnectionManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_meshConnection");
            meshConnectionManager = null;
        }
        MeshNetwork meshNetwork = meshConnectionManager.getMeshNetwork();
        if (meshNetwork == null) {
            MeshLogger.error("MXMesh", "meshNetwork is null");
            resultState.invoke(MeshState.NOT_INIT);
            return;
        }
        JSONObject jSONObject = new JSONObject(meshNetworkConfig);
        int i6 = 0;
        if (jSONObject.has("netKeys")) {
            JSONArray jSONArray3 = jSONObject.getJSONArray("netKeys");
            int length = jSONArray3.length();
            for (int i7 = 0; i7 < length; i7++) {
                JSONObject jSONObject2 = jSONArray3.getJSONObject(i7);
                if (jSONObject2.has("IVIndex")) {
                    setIvIndex(jSONObject2.getInt("IVIndex"));
                }
                final String nk = jSONObject2.getString("key");
                Object obj = jSONObject2.getJSONArray("appKeys").get(0);
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.String");
                final String str = (String) obj;
                Intrinsics.checkNotNullExpressionValue(nk, "nk");
                createNetworkKey(nk, str, new Function1<MeshState, Unit>() { // from class: com.mxchip.sdk.mesh.MXMesh.importMeshNetwork.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(MeshState meshState) {
                        invoke2(meshState);
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(@NotNull MeshState it) {
                        Intrinsics.checkNotNullParameter(it, "it");
                        MeshLogger.info("MXMesh", "createKey: " + it.getMsg() + " netKey: " + nk + " appKey: " + str);
                    }
                });
            }
        }
        if (jSONObject.has("nodes")) {
            JSONArray jSONArray4 = jSONObject.getJSONArray("nodes");
            if (jSONArray4.length() > 0) {
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                List<ProvisionedMeshNode> allNode = getAllNode();
                int length2 = jSONArray4.length();
                int i8 = 0;
                while (i8 < length2) {
                    JSONObject jSONObject3 = jSONArray4.getJSONObject(i8);
                    if (!jSONObject3.has("deviceUUID")) {
                        MeshLogger.error("MXMesh", "deviceUUID of the node do not exist");
                    } else if (!jSONObject3.has("unicastAddress")) {
                        MeshLogger.error("MXMesh", "unicastAddress of the node do not exist");
                    } else if (!jSONObject3.has("deviceKey")) {
                        MeshLogger.error("MXMesh", "deviceKey of the node do not exist");
                    } else if (!jSONObject3.has("appKeys")) {
                        MeshLogger.warn("MXMesh", "appKeys of the node do not exist");
                    } else {
                        ArrayList arrayList3 = new ArrayList();
                        ArrayList arrayList4 = new ArrayList();
                        JSONArray jSONArray5 = jSONObject3.getJSONArray("appKeys");
                        int length3 = jSONArray5.length();
                        int i9 = i6;
                        while (i9 < length3) {
                            JSONObject jSONObject4 = jSONArray5.getJSONObject(i9);
                            JSONArray jSONArray6 = jSONArray4;
                            String string = jSONObject4.getString("netKey");
                            int i10 = length2;
                            Intrinsics.checkNotNullExpressionValue(string, "nodeKeys.getString(\"netKey\")");
                            NetworkKey networkKey = getNetworkKey(string);
                            if (networkKey != null) {
                                i5 = length3;
                                arrayList3.add(new NodeKey(networkKey.getKeyIndex(), false));
                            } else {
                                i5 = length3;
                            }
                            String string2 = jSONObject4.getString("key");
                            Intrinsics.checkNotNullExpressionValue(string2, "nodeKeys.getString(\"key\")");
                            ApplicationKey applicationKeyByString = getApplicationKeyByString(string2);
                            if (applicationKeyByString != null) {
                                arrayList4.add(new NodeKey(applicationKeyByString.getKeyIndex(), false));
                            }
                            i9++;
                            jSONArray4 = jSONArray6;
                            length2 = i10;
                            length3 = i5;
                        }
                        jSONArray = jSONArray4;
                        i = length2;
                        if (arrayList3.isEmpty() || arrayList4.isEmpty()) {
                            i2 = 0;
                            MeshLogger.error("MXMesh", "key not matched: " + jSONArray5);
                        } else {
                            ProvisionedMeshNode provisionedMeshNode = new ProvisionedMeshNode();
                            Object jsonAddress = jSONObject3.get("unicastAddress");
                            if (jsonAddress instanceof String) {
                                Intrinsics.checkNotNullExpressionValue(jsonAddress, "jsonAddress");
                                iIntValue = Integer.parseInt((String) jsonAddress, CharsKt__CharJVMKt.checkRadix(16));
                            } else if (jsonAddress instanceof Integer) {
                                Intrinsics.checkNotNullExpressionValue(jsonAddress, "jsonAddress");
                                iIntValue = ((Number) jsonAddress).intValue();
                            } else {
                                i2 = 0;
                                MeshLogger.error("MXMesh", "error unicastAddress: " + jsonAddress);
                            }
                            provisionedMeshNode.setUnicastAddress(iIntValue);
                            provisionedMeshNode.setMeshUuid(meshNetwork.getSelectedProvisioner().getMeshUuid());
                            provisionedMeshNode.setUuid(jSONObject3.getString("deviceUUID"));
                            provisionedMeshNode.setCompanyIdentifier(Integer.valueOf(COMPANY_IDENTIFIER));
                            provisionedMeshNode.setAddedNetKeys(arrayList3);
                            provisionedMeshNode.setAddedAppKeys(arrayList4);
                            provisionedMeshNode.setDeviceKey(MeshParserUtils.toByteArray(jSONObject3.getString("deviceKey")));
                            if (jSONObject3.has("deviceName")) {
                                provisionedMeshNode.setNodeName(jSONObject3.getString("deviceName"));
                            } else if (jSONObject3.has("name")) {
                                provisionedMeshNode.setNodeName(jSONObject3.getString("name"));
                            }
                            if (jSONObject3.has("elements")) {
                                JSONArray jSONArray7 = jSONObject3.getJSONArray("elements");
                                int length4 = jSONArray7.length();
                                int i11 = 0;
                                while (i11 < length4) {
                                    JSONObject jSONObject5 = jSONArray7.getJSONObject(i11);
                                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                                    if (jSONObject5.has("models")) {
                                        JSONArray jSONArray8 = jSONObject5.getJSONArray("models");
                                        int length5 = jSONArray8.length();
                                        int i12 = 0;
                                        while (i12 < length5) {
                                            JSONArray jSONArray9 = jSONArray7;
                                            JSONObject jSONObject6 = jSONArray8.getJSONObject(i12);
                                            int i13 = length4;
                                            String modelId = jSONObject6.getString("modelId");
                                            JSONArray jSONArray10 = jSONArray8;
                                            int i14 = length5;
                                            if (modelId.length() > 8) {
                                                Intrinsics.checkNotNullExpressionValue(modelId, "modelId");
                                                i4 = Integer.parseInt(modelId);
                                            } else {
                                                Intrinsics.checkNotNullExpressionValue(modelId, "modelId");
                                                i4 = Integer.parseInt(modelId, CharsKt__CharJVMKt.checkRadix(16));
                                            }
                                            VendorModel vendorModel = new VendorModel(i4);
                                            JSONArray jSONArray11 = jSONObject6.getJSONArray("bind");
                                            int length6 = jSONArray11.length();
                                            int i15 = 0;
                                            while (i15 < length6) {
                                                int i16 = length6;
                                                String string3 = jSONArray11.getString(i15);
                                                JSONArray jSONArray12 = jSONArray11;
                                                Intrinsics.checkNotNullExpressionValue(string3, "bindAppKeyArray.getStrin…                        )");
                                                ApplicationKey applicationKeyByString2 = getApplicationKeyByString(string3);
                                                if (applicationKeyByString2 != null) {
                                                    vendorModel.setBoundAppKeyIndex(applicationKeyByString2.getKeyIndex());
                                                } else {
                                                    Iterator<NodeKey> it = arrayList4.iterator();
                                                    while (it.hasNext()) {
                                                        vendorModel.setBoundAppKeyIndex(it.next().getIndex());
                                                    }
                                                }
                                                i15++;
                                                length6 = i16;
                                                jSONArray11 = jSONArray12;
                                            }
                                            linkedHashMap.put(Integer.valueOf(vendorModel.getModelId()), vendorModel);
                                            i12++;
                                            jSONArray7 = jSONArray9;
                                            length4 = i13;
                                            jSONArray8 = jSONArray10;
                                            length5 = i14;
                                        }
                                        jSONArray2 = jSONArray7;
                                        i3 = length4;
                                    } else {
                                        jSONArray2 = jSONArray7;
                                        i3 = length4;
                                        VendorModel vendorModel2 = new VendorModel(get_modelId());
                                        Iterator<NodeKey> it2 = arrayList4.iterator();
                                        while (it2.hasNext()) {
                                            vendorModel2.setBoundAppKeyIndex(it2.next().getIndex());
                                        }
                                        linkedHashMap.put(Integer.valueOf(vendorModel2.getModelId()), vendorModel2);
                                    }
                                    int unicastAddress = provisionedMeshNode.getUnicastAddress() + i11;
                                    Element element = new Element(unicastAddress, i11, linkedHashMap);
                                    Map<Integer, Element> elements = provisionedMeshNode.getElements();
                                    Intrinsics.checkNotNullExpressionValue(elements, "importNode.elements");
                                    elements.put(Integer.valueOf(unicastAddress), element);
                                    i11++;
                                    jSONArray7 = jSONArray2;
                                    length4 = i3;
                                }
                            } else {
                                VendorModel vendorModel3 = new VendorModel(get_modelId());
                                Iterator<NodeKey> it3 = arrayList4.iterator();
                                while (it3.hasNext()) {
                                    vendorModel3.setBoundAppKeyIndex(it3.next().getIndex());
                                }
                                HashMap map = new HashMap();
                                map.put(Integer.valueOf(vendorModel3.getModelId()), vendorModel3);
                                Element element2 = new Element(iIntValue, 0, map);
                                Map<Integer, Element> elements2 = provisionedMeshNode.getElements();
                                Intrinsics.checkNotNullExpressionValue(elements2, "importNode.elements");
                                elements2.put(Integer.valueOf(iIntValue), element2);
                            }
                            if (allNode != null && allNode.contains(provisionedMeshNode)) {
                                arrayList2.add(provisionedMeshNode);
                                i2 = 0;
                            } else {
                                i2 = 0;
                                provisionedMeshNode.setProductIdentifier(0);
                                provisionedMeshNode.setVersionIdentifier(1);
                                provisionedMeshNode.setCrpl(0);
                                provisionedMeshNode.setTimeStamp(System.currentTimeMillis());
                                provisionedMeshNode.setNodeFeatures(new Features(1, 1, 1, 1));
                                arrayList.add(provisionedMeshNode);
                            }
                        }
                        i8++;
                        i6 = i2;
                        jSONArray4 = jSONArray;
                        length2 = i;
                    }
                    jSONArray = jSONArray4;
                    i = length2;
                    i2 = i6;
                    i8++;
                    i6 = i2;
                    jSONArray4 = jSONArray;
                    length2 = i;
                }
                meshNetwork.importProvisionedMeshNode(arrayList, arrayList2);
                if ((!arrayList.isEmpty()) || (!arrayList2.isEmpty())) {
                    resultState.invoke(MeshState.SUCCESS);
                } else {
                    resultState.invoke(MeshState.FAIL);
                }
            } else {
                resultState.invoke(MeshState.SUCCESS);
            }
        } else {
            resultState.invoke(MeshState.SUCCESS);
        }
    }

    public static /* synthetic */ void createNetworkKey$default(MXMesh mXMesh, String str, String str2, Function1 function1, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = null;
        }
        mXMesh.createNetworkKey(str, str2, function1);
    }

    public final void createNetworkKey(@NotNull String networkKey, @Nullable String applicationKey, @NotNull Function1<? super MeshState, Unit> resultState) {
        ApplicationKey applicationKeyCreateAppKey;
        Intrinsics.checkNotNullParameter(networkKey, "networkKey");
        Intrinsics.checkNotNullParameter(resultState, "resultState");
        if (StringsKt__StringsJVMKt.isBlank(networkKey)) {
            resultState.invoke(MeshState.PARAMETER_EMPTY);
            return;
        }
        MeshConnectionManager meshConnectionManager = _meshConnection;
        if (meshConnectionManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_meshConnection");
            meshConnectionManager = null;
        }
        MeshNetwork meshNetwork = meshConnectionManager.getMeshNetwork();
        if (meshNetwork == null) {
            resultState.invoke(MeshState.NOT_INIT);
            return;
        }
        byte[] byteArray = MeshParserUtils.toByteArray(networkKey);
        if (meshNetwork.isNetKeyExists(byteArray)) {
            resultState.invoke(MeshState.NET_KEY_EXIST);
            return;
        }
        NetworkKey networkKeyCreateNetworkKey = meshNetwork.createNetworkKey(byteArray);
        meshNetwork.addNetKey(networkKeyCreateNetworkKey);
        if (applicationKey == null || applicationKey.length() == 0) {
            applicationKeyCreateAppKey = meshNetwork.createAppKey();
        } else {
            applicationKeyCreateAppKey = meshNetwork.createAppKey(MeshParserUtils.toByteArray(applicationKey));
        }
        applicationKeyCreateAppKey.setBoundNetKeyIndex(networkKeyCreateNetworkKey.getKeyIndex());
        if (meshNetwork.isAppKeyExists(applicationKeyCreateAppKey.getKey())) {
            resultState.invoke(MeshState.APP_KEY_EXIST);
        } else {
            meshNetwork.addAppKey(applicationKeyCreateAppKey);
            resultState.invoke(MeshState.SUCCESS);
        }
    }

    public final void setUseNetworkKey(@NotNull String networkKey) {
        Intrinsics.checkNotNullParameter(networkKey, "networkKey");
        MeshConnectionManager meshConnectionManager = _meshConnection;
        MeshConnectionManager meshConnectionManager2 = null;
        if (meshConnectionManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_meshConnection");
            meshConnectionManager = null;
        }
        if (meshConnectionManager.getMeshNetwork() == null) {
            MeshLogger.info("MXMesh", "setUseNetworkKey() failed,MeshNetwork not exist");
            return;
        }
        MeshLogger.info("MXMesh", "setUseNetworkKey() " + networkKey);
        MeshConnectionManager meshConnectionManager3 = _meshConnection;
        if (meshConnectionManager3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_meshConnection");
        } else {
            meshConnectionManager2 = meshConnectionManager3;
        }
        MeshNetwork meshNetwork = meshConnectionManager2.getMeshNetwork();
        Intrinsics.checkNotNull(meshNetwork);
        meshNetwork.setCurrentNetworkKey(networkKey);
    }

    @Nullable
    public final String getUseNetworkKey() {
        MeshConnectionManager meshConnectionManager = _meshConnection;
        if (meshConnectionManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_meshConnection");
            meshConnectionManager = null;
        }
        NetworkKey currentNetworkKey = meshConnectionManager.getCurrentNetworkKey();
        if (currentNetworkKey != null) {
            return MeshParserUtils.bytesToHex(currentNetworkKey.getKey(), false);
        }
        return null;
    }

    @Nullable
    public final byte[] getNetworkKeyId(@NotNull String networkKey) {
        Intrinsics.checkNotNullParameter(networkKey, "networkKey");
        return SecureUtils.calculateK3(MeshParserUtils.toByteArray(networkKey));
    }

    @Nullable
    public final NetworkKey getNetworkKey(@NotNull String networkKey) {
        List<NetworkKey> netKeys;
        Intrinsics.checkNotNullParameter(networkKey, "networkKey");
        MeshConnectionManager meshConnectionManager = _meshConnection;
        if (meshConnectionManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_meshConnection");
            meshConnectionManager = null;
        }
        MeshNetwork meshNetwork = meshConnectionManager.getMeshNetwork();
        if (meshNetwork != null && (netKeys = meshNetwork.getNetKeys()) != null) {
            for (NetworkKey networkKey2 : netKeys) {
                if (StringsKt__StringsJVMKt.equals(MeshParserUtils.bytesToHex(networkKey2.getKey(), false), networkKey, true)) {
                    return networkKey2;
                }
            }
        }
        return null;
    }

    public final ApplicationKey getApplicationKeyByString(String applicationKey) {
        List<ApplicationKey> appKeys;
        MeshConnectionManager meshConnectionManager = _meshConnection;
        if (meshConnectionManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_meshConnection");
            meshConnectionManager = null;
        }
        MeshNetwork meshNetwork = meshConnectionManager.getMeshNetwork();
        if (meshNetwork != null && (appKeys = meshNetwork.getAppKeys()) != null) {
            for (ApplicationKey applicationKey2 : appKeys) {
                if (StringsKt__StringsJVMKt.equals(MeshParserUtils.bytesToHex(applicationKey2.getKey(), false), applicationKey, true)) {
                    return applicationKey2;
                }
            }
        }
        return null;
    }

    public final List<ApplicationKey> getAppKey(String networkKey) {
        List<ApplicationKey> appKeys;
        ArrayList arrayList = new ArrayList();
        String upperCase = networkKey.toUpperCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(upperCase, "this as java.lang.String).toUpperCase(Locale.ROOT)");
        NetworkKey networkKey2 = getNetworkKey(upperCase);
        MeshConnectionManager meshConnectionManager = _meshConnection;
        if (meshConnectionManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_meshConnection");
            meshConnectionManager = null;
        }
        MeshNetwork meshNetwork = meshConnectionManager.getMeshNetwork();
        if (meshNetwork != null && (appKeys = meshNetwork.getAppKeys()) != null) {
            for (ApplicationKey it : appKeys) {
                if (networkKey2 != null && it.getBoundNetKeyIndex() == networkKey2.getKeyIndex()) {
                    Intrinsics.checkNotNullExpressionValue(it, "it");
                    arrayList.add(it);
                }
            }
        }
        return arrayList;
    }

    @Nullable
    public final List<ProvisionedMeshNode> getAllNode() {
        MeshConnectionManager meshConnectionManager = _meshConnection;
        if (meshConnectionManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_meshConnection");
            meshConnectionManager = null;
        }
        MeshNetwork meshNetwork = meshConnectionManager.getMeshNetwork();
        if (meshNetwork != null) {
            return meshNetwork.getNodes();
        }
        return null;
    }

    @Nullable
    public final ProvisionedMeshNode getNode(int unicastAddress) {
        MeshConnectionManager meshConnectionManager = _meshConnection;
        if (meshConnectionManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_meshConnection");
            meshConnectionManager = null;
        }
        MeshNetwork meshNetwork = meshConnectionManager.getMeshNetwork();
        if (meshNetwork != null) {
            return meshNetwork.getNode(Integer.valueOf(unicastAddress));
        }
        return null;
    }

    @Nullable
    public final ProvisionedMeshNode getNode(@NotNull String uuid) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        MeshConnectionManager meshConnectionManager = _meshConnection;
        if (meshConnectionManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_meshConnection");
            meshConnectionManager = null;
        }
        MeshNetwork meshNetwork = meshConnectionManager.getMeshNetwork();
        if (meshNetwork != null) {
            return meshNetwork.getNode(uuid);
        }
        return null;
    }

    public final boolean deleteNode(@NotNull ProvisionedMeshNode node) {
        Intrinsics.checkNotNullParameter(node, "node");
        MeshLogger.info("MXMesh", "deleteNode() uuid: " + node.getMeshUuid());
        MeshConnectionManager meshConnectionManager = _meshConnection;
        if (meshConnectionManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_meshConnection");
            meshConnectionManager = null;
        }
        MeshNetwork meshNetwork = meshConnectionManager.getMeshNetwork();
        if (meshNetwork != null) {
            return meshNetwork.deleteNode(node);
        }
        return false;
    }

    public final void addProxyFilter(@NotNull int[] filterAddress, @NotNull Function2<? super MeshState, ? super Map<String, ? extends Object>, Unit> resultState) {
        Intrinsics.checkNotNullParameter(filterAddress, "filterAddress");
        Intrinsics.checkNotNullParameter(resultState, "resultState");
        sendProxyFilter(filterAddress, true, resultState);
    }

    public final void sendProxyFilter(int[] filterAddress, boolean isAdd, Function2<? super MeshState, ? super Map<String, ? extends Object>, Unit> resultState) {
        MeshMessage proxyConfigRemoveAddressFromFilter;
        ArrayList arrayList = new ArrayList();
        for (int i : filterAddress) {
            if (i < 49152 || i > 65279) {
                MeshLogger.warn("MXMesh", "ProxyConfigFilter[0xC000-0xCFFF] address:" + i + "(" + MeshAddress.formatAddress(i) + "), isAddFilter: " + isAdd);
            } else {
                byte[] byteArray = MeshParserUtils.toByteArray(MeshAddress.formatAddress(i));
                arrayList.add(new AddressArray(byteArray[0], byteArray[1]));
            }
        }
        if (arrayList.isEmpty()) {
            MeshLogger.error("MXMesh", "ProxyConfigFilter valid addressArray is empty");
            resultState.mo86887invoke(MeshState.FAIL, null);
            return;
        }
        if (isAdd) {
            proxyConfigRemoveAddressFromFilter = new ProxyConfigAddAddressToFilter(arrayList);
        } else {
            proxyConfigRemoveAddressFromFilter = new ProxyConfigRemoveAddressFromFilter(arrayList);
        }
        MeshMessage meshMessage = proxyConfigRemoveAddressFromFilter;
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format("%02X_0000", Arrays.copyOf(new Object[]{3}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(format, *args)");
        sendMessage$lib_mesh_release$default(this, str, 0, meshMessage, resultState, true, true, 0L, false, false, 448, null);
    }

    public final void setUnprovisionedNodeUnicastAddress(@NotNull String uuid, int unicastAddress, @NotNull Function1<? super MeshState, Unit> resultState) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        Intrinsics.checkNotNullParameter(resultState, "resultState");
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format("%04X", Arrays.copyOf(new Object[]{Integer.valueOf(unicastAddress)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(format, *args)");
        MeshLogger.info("MXMesh", "setUnprovisionedNodeUnicastAddress() " + str);
        if (unicastAddress < MeshAddress.DEFAULT_UNICASET_ADDRESS || unicastAddress > 32767) {
            resultState.invoke(MeshState.PROVISIONING_UNICAST_ADDRESS_INVALID);
            return;
        }
        if (getNode(unicastAddress) == null) {
            MeshConnectionManager meshConnectionManager = _meshConnection;
            if (meshConnectionManager == null) {
                Intrinsics.throwUninitializedPropertyAccessException("_meshConnection");
                meshConnectionManager = null;
            }
            meshConnectionManager.setUnprovisionedNodeUnicastAddress(uuid, unicastAddress);
            resultState.invoke(MeshState.SUCCESS);
            return;
        }
        resultState.invoke(MeshState.PROVISIONING_UNICAST_ADDRESS_USED);
    }

    public final void startPairByNoOOB(@NotNull BluetoothDevice bluetoothDevice, @NotNull final String uuid, @NotNull final Function1<? super MeshState, Unit> resultState) {
        Intrinsics.checkNotNullParameter(bluetoothDevice, "bluetoothDevice");
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        Intrinsics.checkNotNullParameter(resultState, "resultState");
        connect(bluetoothDevice, uuid, new Function1<MeshState, Unit>() { // from class: com.mxchip.sdk.mesh.MXMesh.startPairByNoOOB.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(MeshState meshState) {
                invoke2(meshState);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull MeshState connectState) {
                Intrinsics.checkNotNullParameter(connectState, "connectState");
                if (connectState == MeshState.SUCCESS) {
                    MXMesh mXMesh = MXMesh.INSTANCE;
                    final String str = uuid;
                    final Function1<MeshState, Unit> function1 = resultState;
                    mXMesh.identifyNode(str, new Function2<MeshState, Map<String, ? extends Object>, Unit>() { // from class: com.mxchip.sdk.mesh.MXMesh.startPairByNoOOB.1.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        /* JADX INFO: renamed from: invoke */
                        public /* bridge */ /* synthetic */ Unit mo86887invoke(MeshState meshState, Map<String, ? extends Object> map) {
                            invoke2(meshState, map);
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(@NotNull MeshState identifyNodeState, @Nullable Map<String, ? extends Object> map) {
                            Intrinsics.checkNotNullParameter(identifyNodeState, "identifyNodeState");
                            if (identifyNodeState == MeshState.SUCCESS) {
                                MXMesh mXMesh2 = MXMesh.INSTANCE;
                                final String str2 = str;
                                AuthenticationOOBMethods authenticationOOBMethods = AuthenticationOOBMethods.NO_OOB_AUTHENTICATION;
                                final Function1<MeshState, Unit> function12 = function1;
                                mXMesh2.startProvision(str2, authenticationOOBMethods, new Function2<MeshState, Map<String, ? extends Object>, Unit>() { // from class: com.mxchip.sdk.mesh.MXMesh.startPairByNoOOB.1.1.1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    /* JADX WARN: Multi-variable type inference failed */
                                    {
                                        super(2);
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    /* JADX INFO: renamed from: invoke */
                                    public /* bridge */ /* synthetic */ Unit mo86887invoke(MeshState meshState, Map<String, ? extends Object> map2) {
                                        invoke2(meshState, map2);
                                        return Unit.INSTANCE;
                                    }

                                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                    public final void invoke2(@NotNull MeshState provisionState, @Nullable Map<String, ? extends Object> map2) {
                                        Intrinsics.checkNotNullParameter(provisionState, "provisionState");
                                        if (provisionState == MeshState.SUCCESS) {
                                            MXMesh.INSTANCE.bindApplicationKey(str2, function12);
                                        } else {
                                            function12.invoke(provisionState);
                                        }
                                    }
                                });
                                return;
                            }
                            function1.invoke(identifyNodeState);
                        }
                    });
                    return;
                }
                resultState.invoke(connectState);
            }
        });
    }

    public final void connect(@NotNull BluetoothDevice bluetoothDevice, @NotNull String uuid, @Nullable Function1<? super MeshState, Unit> resultState) {
        Intrinsics.checkNotNullParameter(bluetoothDevice, "bluetoothDevice");
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        MeshConnectionManager meshConnectionManager = _meshConnection;
        if (meshConnectionManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_meshConnection");
            meshConnectionManager = null;
        }
        meshConnectionManager.connect(bluetoothDevice, uuid, resultState);
    }

    public final void connectProxy(@NotNull BluetoothDevice bluetoothDevice) {
        Intrinsics.checkNotNullParameter(bluetoothDevice, "bluetoothDevice");
        MeshConnectionManager meshConnectionManager = _meshConnection;
        if (meshConnectionManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_meshConnection");
            meshConnectionManager = null;
        }
        meshConnectionManager.connect(bluetoothDevice, null, null);
    }

    public final void identifyNode(@NotNull String uuid, @NotNull Function2<? super MeshState, ? super Map<String, ? extends Object>, Unit> resultState) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        Intrinsics.checkNotNullParameter(resultState, "resultState");
        MeshConnectionManager meshConnectionManager = null;
        if (uuid.length() == 0) {
            resultState.mo86887invoke(MeshState.UUID_EMPTY, null);
            return;
        }
        ProvisionedMeshNode node = getNode(uuid);
        if (node != null) {
            INSTANCE.deleteNode(node);
        }
        MeshConnectionManager meshConnectionManager2 = _meshConnection;
        if (meshConnectionManager2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_meshConnection");
        } else {
            meshConnectionManager = meshConnectionManager2;
        }
        meshConnectionManager.identifyNode(uuid, resultState);
    }

    public final void startProvision(@NotNull String uuid, @NotNull AuthenticationOOBMethods authMethod, @NotNull Function2<? super MeshState, ? super Map<String, ? extends Object>, Unit> resultState) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        Intrinsics.checkNotNullParameter(authMethod, "authMethod");
        Intrinsics.checkNotNullParameter(resultState, "resultState");
        MeshConnectionManager meshConnectionManager = _meshConnection;
        if (meshConnectionManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_meshConnection");
            meshConnectionManager = null;
        }
        meshConnectionManager.startProvisioning(uuid, authMethod, resultState);
    }

    public final void bindApplicationKey(@NotNull String uuid, @NotNull final Function1<? super MeshState, Unit> resultState) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        Intrinsics.checkNotNullParameter(resultState, "resultState");
        final ProvisionedMeshNode node = getNode(uuid);
        if (node == null) {
            MeshLogger.error("MXMesh", "bindApplicationKey() node is null, uuid: " + uuid);
            resultState.invoke(MeshState.NODE_NOT_EXIST);
            return;
        }
        MeshConnectionManager meshConnectionManager = _meshConnection;
        if (meshConnectionManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_meshConnection");
            meshConnectionManager = null;
        }
        NetworkKey currentNetworkKey = meshConnectionManager.getCurrentNetworkKey();
        if (currentNetworkKey == null) {
            MeshLogger.error("MXMesh", "current network key is null");
            resultState.invoke(MeshState.NET_KEY_NOT_EXIST);
            return;
        }
        String nkString = MeshParserUtils.bytesToHex(currentNetworkKey.getKey(), false);
        Intrinsics.checkNotNullExpressionValue(nkString, "nkString");
        List<ApplicationKey> appKey = getAppKey(nkString);
        if (appKey.isEmpty()) {
            resultState.invoke(MeshState.APP_KEY_NOT_EXIST);
            return;
        }
        UUID uuidFromString = UUID.fromString("00001801-0000-1000-8000-00805F9B34FB");
        Intrinsics.checkNotNullExpressionValue(uuidFromString, "fromString(\"00001801-0000-1000-8000-00805F9B34FB\")");
        UUID uuidFromString2 = UUID.fromString("00002a05-0000-1000-8000-00805F9B34FB");
        Intrinsics.checkNotNullExpressionValue(uuidFromString2, "fromString(\"00002a05-0000-1000-8000-00805F9B34FB\")");
        setGattOtherIndicateService(true, uuidFromString, uuidFromString2, uuid);
        final ApplicationKey applicationKey = appKey.get(0);
        String address = MeshAddress.formatAddress(node.getUnicastAddress());
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format("%02X_" + address, Arrays.copyOf(new Object[]{32771}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(format, *args)");
        realSendMessage(new MeshMsgSender(node.getUnicastAddress(), new ConfigAppKeyAdd(currentNetworkKey, applicationKey), str, new Function2<MeshState, Map<String, ? extends Object>, Unit>() { // from class: com.mxchip.sdk.mesh.MXMesh.bindApplicationKey.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: invoke */
            public /* bridge */ /* synthetic */ Unit mo86887invoke(MeshState meshState, Map<String, ? extends Object> map) {
                invoke2(meshState, map);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull MeshState meshState, @Nullable Map<String, ? extends Object> map) {
                Intrinsics.checkNotNullParameter(meshState, "meshState");
                MeshLogger.info("MXMesh", "bindApplicationKey() " + meshState.getMsg());
                if (meshState == MeshState.SUCCESS) {
                    MXMesh.INSTANCE.getCompositionData(node, applicationKey.getKeyIndex(), resultState);
                } else {
                    resultState.invoke(MeshState.PROVISIONING_BIND_APP_KEY_FAILED);
                }
            }
        }, 5000L, false, false, false, 224, null));
        UUID uuidFromString3 = UUID.fromString("00001801-0000-1000-8000-00805F9B34FB");
        Intrinsics.checkNotNullExpressionValue(uuidFromString3, "fromString(\"00001801-0000-1000-8000-00805F9B34FB\")");
        UUID uuidFromString4 = UUID.fromString("00002a05-0000-1000-8000-00805F9B34FB");
        Intrinsics.checkNotNullExpressionValue(uuidFromString4, "fromString(\"00002a05-0000-1000-8000-00805F9B34FB\")");
        setGattOtherIndicateService(false, uuidFromString3, uuidFromString4, uuid);
    }

    public final void getCompositionData(final ProvisionedMeshNode node, final int appKeyIndex, final Function1<? super MeshState, Unit> callback) {
        String address = MeshAddress.formatAddress(node.getUnicastAddress());
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format("%02X_" + address, Arrays.copyOf(new Object[]{(byte) 2}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(format, *args)");
        realSendMessage(new MeshMsgSender(node.getUnicastAddress(), new ConfigCompositionDataGet(), str, new Function2<MeshState, Map<String, ? extends Object>, Unit>() { // from class: com.mxchip.sdk.mesh.MXMesh.getCompositionData.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: invoke */
            public /* bridge */ /* synthetic */ Unit mo86887invoke(MeshState meshState, Map<String, ? extends Object> map) {
                invoke2(meshState, map);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull MeshState meshState, @Nullable Map<String, ? extends Object> map) {
                Intrinsics.checkNotNullParameter(meshState, "meshState");
                MeshLogger.info("MXMesh", "getCompositionData() " + meshState.getMsg());
                if (meshState == MeshState.SUCCESS) {
                    Map<Integer, Element> elements = node.getElements();
                    if (elements != null) {
                        int i = appKeyIndex;
                        Iterator<Map.Entry<Integer, Element>> it = elements.entrySet().iterator();
                        while (it.hasNext()) {
                            Map<Integer, MeshModel> meshModels = it.next().getValue().getMeshModels();
                            if (meshModels != null) {
                                Intrinsics.checkNotNullExpressionValue(meshModels, "meshModels");
                                Iterator<Map.Entry<Integer, MeshModel>> it2 = meshModels.entrySet().iterator();
                                while (it2.hasNext()) {
                                    MeshModel value = it2.next().getValue();
                                    if (value != null) {
                                        value.setBoundAppKeyIndex(i);
                                    }
                                }
                            }
                        }
                    }
                    callback.invoke(MeshState.SUCCESS);
                    return;
                }
                callback.invoke(MeshState.PROVISIONING_CONFIG_COMPOSITION_DATA_FAILED);
            }
        }, 5000L, false, false, false, 224, null));
    }

    public static /* synthetic */ void destroyProvisioningData$default(MXMesh mXMesh, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        mXMesh.destroyProvisioningData(str);
    }

    public final void destroyProvisioningData(@Nullable String uuid) {
        MeshLogger.info("MXMesh", "destroyProvisioningData() uuid: " + uuid);
        MeshConnectionManager meshConnectionManager = _meshConnection;
        if (meshConnectionManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_meshConnection");
            meshConnectionManager = null;
        }
        meshConnectionManager.destroyProvisioningData(uuid);
    }

    public final boolean isConnected() {
        MeshConnectionManager meshConnectionManager = _meshConnection;
        if (meshConnectionManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_meshConnection");
            meshConnectionManager = null;
        }
        return meshConnectionManager.isConnectedToProxy();
    }

    public static /* synthetic */ void disConnect$default(MXMesh mXMesh, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        mXMesh.disConnect(str);
    }

    public final void disConnect(@Nullable String uuid) {
        MeshConnectionManager meshConnectionManager = _meshConnection;
        if (meshConnectionManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_meshConnection");
            meshConnectionManager = null;
        }
        meshConnectionManager.disConnect(uuid);
    }

    public final void realSendMessage(MeshMsgSender meshMsgSender) {
        Function1<? super Integer, Unit> function1 = _msgSequenceUpdateCallback;
        if (function1 != null) {
            MXMesh mXMesh = INSTANCE;
            int meshMessageSequence = mXMesh.getMeshMessageSequence();
            if (meshMessageSequence >= 1048320) {
                mXMesh.setMeshMessageSequence(0);
                function1.invoke(0);
            } else if (meshMessageSequence - oldSequence >= meshMsgSequenceUpdateInterval) {
                oldSequence = meshMessageSequence;
                function1.invoke(Integer.valueOf(meshMessageSequence));
            }
        }
        if (meshMsgSender.getKey().length() > 0 && meshMsgSender.getCallback() != null) {
            MeshHandler.INSTANCE.addRunnable(meshMsgSender);
        }
        MeshMessageManager meshMessageManager = _meshMessage;
        if (meshMessageManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_meshMessage");
            meshMessageManager = null;
        }
        meshMessageManager.sendMeshData(meshMsgSender.getDst(), meshMsgSender.getMessage());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void sendMessage$lib_mesh_release$default(MXMesh mXMesh, String str, int i, MeshMessage meshMessage, Function2 function2, boolean z, boolean z2, long j, boolean z3, boolean z4, int i2, Object obj) {
        mXMesh.sendMessage$lib_mesh_release(str, i, meshMessage, (i2 & 8) != 0 ? null : function2, (i2 & 16) != 0 ? false : z, (i2 & 32) != 0 ? false : z2, (i2 & 64) != 0 ? 3000L : j, (i2 & 128) != 0 ? true : z3, (i2 & 256) != 0 ? true : z4);
    }

    public final void sendMessage$lib_mesh_release(@NotNull String callbackKey, int dst, @NotNull MeshMessage message, @Nullable Function2<? super MeshState, ? super Map<String, ? extends Object>, Unit> callback, boolean timeout, boolean retry, long timeoutMillis, boolean isAutoRemoveCallback, boolean isUseMeshMsgQueue) {
        Intrinsics.checkNotNullParameter(callbackKey, "callbackKey");
        Intrinsics.checkNotNullParameter(message, "message");
        MeshMsgSender meshMsgSender = new MeshMsgSender(dst, message, callbackKey, callback, timeoutMillis, timeout, retry, isAutoRemoveCallback);
        if (isUseMeshMsgQueue) {
            get_msgQueue().offer(meshMsgSender);
        } else {
            realSendMessage(meshMsgSender);
        }
    }

    public final void sendDeviceMessage(@NotNull String uuid, int elementIndex, @NotNull String opcode, @NotNull String paramHex, @Nullable Function2<? super MeshState, ? super Map<String, ? extends Object>, Unit> callback, boolean timeout, boolean retry, long timeoutMillis, @Nullable String tid, @Nullable String networkKey, boolean isUseMeshMsgQueue, boolean isSegmentedMessage) {
        ApplicationKey appKey;
        ApplicationKey applicationKey;
        boolean z;
        MeshMessage vendorModelMessageUnacked;
        Collection<Element> collectionValues;
        String nextMeshMessageTid = tid;
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        Intrinsics.checkNotNullParameter(opcode, "opcode");
        Intrinsics.checkNotNullParameter(paramHex, "paramHex");
        if (!isConnected()) {
            if (callback != null) {
                callback.mo86887invoke(MeshState.DISCONNECTED, null);
                return;
            }
            return;
        }
        ProvisionedMeshNode node = getNode(uuid);
        if (node == null) {
            MeshLogger.error("MXMesh", "sendMeshPdu() node is null, uuid: " + uuid);
            if (callback != null) {
                callback.mo86887invoke(MeshState.NODE_NOT_EXIST, null);
                return;
            }
            return;
        }
        Map<Integer, Element> elements = node.getElements();
        Element element = (elements == null || (collectionValues = elements.values()) == null) ? null : (Element) CollectionsKt___CollectionsKt.elementAtOrNull(collectionValues, elementIndex);
        if (element == null) {
            MeshLogger.error("MXMesh", "sendMeshPdu() elementIndex: " + elementIndex);
            if (callback != null) {
                callback.mo86887invoke(MeshState.ELEMENT_NOT_EXIST, null);
                return;
            }
            return;
        }
        Map<Integer, MeshModel> meshModels = element.getMeshModels();
        MeshModel meshModel = meshModels != null ? meshModels.get(Integer.valueOf(get_modelId())) : null;
        if (meshModel == null || !(meshModel instanceof VendorModel)) {
            if (callback != null) {
                callback.mo86887invoke(MeshState.MODEL_NOT_EXIST, null);
                return;
            }
            return;
        }
        if (networkKey == null || StringsKt__StringsJVMKt.isBlank(networkKey)) {
            VendorModel vendorModel = (VendorModel) meshModel;
            if (vendorModel.getBoundAppKeyIndexes().isEmpty()) {
                MeshState meshState = MeshState.MODEL_NOT_BOUND_APP_KEY;
                MeshLogger.error("MXMesh", meshState.getMsg());
                if (callback != null) {
                    callback.mo86887invoke(meshState, null);
                    return;
                }
                return;
            }
            MeshConnectionManager meshConnectionManager = _meshConnection;
            if (meshConnectionManager == null) {
                Intrinsics.throwUninitializedPropertyAccessException("_meshConnection");
                meshConnectionManager = null;
            }
            MeshNetwork meshNetwork = meshConnectionManager.getMeshNetwork();
            if (meshNetwork != null) {
                Integer num = vendorModel.getBoundAppKeyIndexes().get(0);
                Intrinsics.checkNotNullExpressionValue(num, "model.boundAppKeyIndexes[0]");
                appKey = meshNetwork.getAppKey(num.intValue());
                applicationKey = appKey;
            }
            applicationKey = null;
        } else {
            MeshLogger.info("MXMesh", "sendMeshPdu() custom networkKey: " + networkKey);
            if (!getAppKey(networkKey).isEmpty()) {
                appKey = getAppKey(networkKey).get(0);
                applicationKey = appKey;
            }
            applicationKey = null;
        }
        if (applicationKey == null) {
            if (callback != null) {
                callback.mo86887invoke(MeshState.APP_KEY_NOT_EXIST, null);
                return;
            }
            return;
        }
        MeshLogger.info("MXMesh", "sendMeshPdu() uuid: " + uuid + ",opCode: " + opcode + ",tid: " + nextMeshMessageTid + ",isSegmentedMessage: " + isSegmentedMessage);
        if (nextMeshMessageTid == null || StringsKt__StringsJVMKt.isBlank(tid)) {
            nextMeshMessageTid = MeshMessageUtil.INSTANCE.getNextMeshMessageTid();
            z = true;
        } else {
            z = false;
        }
        String str = nextMeshMessageTid + paramHex;
        if (isSegmentedMessage) {
            VendorModel vendorModel2 = (VendorModel) meshModel;
            int modelId = vendorModel2.getModelId();
            int companyIdentifier = vendorModel2.getCompanyIdentifier();
            Integer numValueOf = Integer.valueOf(opcode, 16);
            Intrinsics.checkNotNullExpressionValue(numValueOf, "valueOf(opcode, 16)");
            vendorModelMessageUnacked = new VendorModelMessageAcked(applicationKey, modelId, companyIdentifier, numValueOf.intValue(), MeshParserUtils.toByteArray(str));
        } else {
            VendorModel vendorModel3 = (VendorModel) meshModel;
            int modelId2 = vendorModel3.getModelId();
            int companyIdentifier2 = vendorModel3.getCompanyIdentifier();
            Integer numValueOf2 = Integer.valueOf(opcode, 16);
            Intrinsics.checkNotNullExpressionValue(numValueOf2, "valueOf(opcode, 16)");
            vendorModelMessageUnacked = new VendorModelMessageUnacked(applicationKey, modelId2, companyIdentifier2, numValueOf2.intValue(), MeshParserUtils.toByteArray(str));
        }
        sendMessage$lib_mesh_release(Intrinsics.areEqual(AgooConstants.ACK_PACK_NULL, opcode) ? "" : MeshMessageUtil.INSTANCE.generateCallbackKey$lib_mesh_release(nextMeshMessageTid, uuid), node.getUnicastAddress() + elementIndex, vendorModelMessageUnacked, callback, timeout, retry, timeoutMillis, z, isUseMeshMsgQueue);
    }

    public final void sendGroupMessage(int groupAdd, @NotNull String opcode, @NotNull String hex, int sendCount) {
        Intrinsics.checkNotNullParameter(opcode, "opcode");
        Intrinsics.checkNotNullParameter(hex, "hex");
        String useNetworkKey = getUseNetworkKey();
        if (useNetworkKey == null || useNetworkKey.length() == 0) {
            MeshLogger.error("MXMesh", MeshState.NET_KEY_NOT_EXIST.getMsg());
            return;
        }
        List<ApplicationKey> appKey = getAppKey(useNetworkKey);
        if (appKey.isEmpty()) {
            MeshLogger.error("MXMesh", "sendGroupMessage() networkKey: " + useNetworkKey + SymbolExpUtil.SYMBOL_COMMA + MeshState.APP_KEY_NOT_EXIST.getMsg());
            return;
        }
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format("%04X", Arrays.copyOf(new Object[]{Integer.valueOf(groupAdd)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(format, *args)");
        MeshLogger.info("MXMesh", "sendGroupMessage() meshAddress: " + str + ",opCode: " + opcode + ",sendCount: " + sendCount);
        String nextMeshMessageTid = MeshMessageUtil.INSTANCE.getNextMeshMessageTid();
        StringBuilder sb = new StringBuilder();
        sb.append(nextMeshMessageTid);
        sb.append(hex);
        String string = sb.toString();
        ApplicationKey applicationKey = appKey.get(0);
        int i = get_modelId();
        int i2 = COMPANY_IDENTIFIER;
        Integer numValueOf = Integer.valueOf(opcode, 16);
        Intrinsics.checkNotNullExpressionValue(numValueOf, "valueOf(opcode, 16)");
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getIO()), null, null, new C169501(sendCount, groupAdd, new VendorModelMessageUnacked(applicationKey, i, i2, numValueOf.intValue(), MeshParserUtils.toByteArray(string)), null), 3, null);
    }

    /* JADX INFO: renamed from: com.mxchip.sdk.mesh.MXMesh$sendGroupMessage$1 */
    /* JADX INFO: compiled from: MXMesh.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 8, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.mxchip.sdk.mesh.MXMesh$sendGroupMessage$1", m86453f = "MXMesh.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C169501 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ int $groupAdd;
        final /* synthetic */ VendorModelMessageUnacked $message;
        final /* synthetic */ int $sendCount;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C169501(int i, int i2, VendorModelMessageUnacked vendorModelMessageUnacked, Continuation<? super C169501> continuation) {
            super(2, continuation);
            this.$sendCount = i;
            this.$groupAdd = i2;
            this.$message = vendorModelMessageUnacked;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C169501(this.$sendCount, this.$groupAdd, this.$message, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C169501) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            int i = this.$sendCount;
            int i2 = this.$groupAdd;
            VendorModelMessageUnacked vendorModelMessageUnacked = this.$message;
            int i3 = 0;
            while (i3 < i) {
                MXMesh.sendMessage$lib_mesh_release$default(MXMesh.INSTANCE, "", i2, vendorModelMessageUnacked, null, false, false, 0L, false, false, 504, null);
                i3++;
                vendorModelMessageUnacked = vendorModelMessageUnacked;
            }
            return Unit.INSTANCE;
        }
    }

    public final void setReceiveMeshMessageCallback(@Nullable Function1<? super Map<String, ? extends Object>, Unit> callback) {
        meshMsgCallback = callback;
    }

    public final void setMeshConnectStateCallback(@Nullable Function1<? super MeshState, Unit> callback) {
        connectStateCallback = callback;
    }

    public final void setMeshMessageSequenceUpdatedCallback(int sequenceUpdateInterval, @NotNull Function1<? super Integer, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        meshMsgSequenceUpdateInterval = sequenceUpdateInterval;
        _msgSequenceUpdateCallback = callback;
    }

    public final void setIvIndexUpdatedCallback(@Nullable Function1<? super Integer, Unit> callback) {
        MeshConnectionManager meshConnectionManager = _meshConnection;
        if (meshConnectionManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_meshConnection");
            meshConnectionManager = null;
        }
        meshConnectionManager.setIvIndexUpdatedCallback(callback);
    }

    public final void setGattOtherIndicateService(boolean enable, @NotNull UUID serviceUUID, @NotNull UUID indicateUUID, @NotNull String uuid) {
        Intrinsics.checkNotNullParameter(serviceUUID, "serviceUUID");
        Intrinsics.checkNotNullParameter(indicateUUID, "indicateUUID");
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        MeshConnectionManager meshConnectionManager = _meshConnection;
        if (meshConnectionManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_meshConnection");
            meshConnectionManager = null;
        }
        meshConnectionManager.setOtherService(uuid, new IndicateRequest(enable, serviceUUID, indicateUUID));
    }
}
