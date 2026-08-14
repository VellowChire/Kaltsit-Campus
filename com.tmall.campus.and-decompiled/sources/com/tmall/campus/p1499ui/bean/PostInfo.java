package com.tmall.campus.p1499ui.bean;

import androidx.annotation.Keep;
import com.alipay.sdk.p048m.p087u.C3784l;
import com.bykv.p828vk.component.ttvideo.player.MediaFormat;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.dinamicx.widget.DXRecyclerLayout;
import com.taobao.android.weex_framework.event.MUSEvent;
import com.taobao.android.weex_framework.util.AtomString;
import com.taobao.themis.kernel.metaInfo.manifest.AppManifest;
import com.tmall.campus.p1499ui.bean.PartnerSquareBannerResourceCode;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import mtopsdk.xstate.util.XStateConstants;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: PostInfo.kt */
/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(m86442d1 = {"\u0000\u009b\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0003\b\u008c\u0001\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0015\b\u0087\b\u0018\u0000 à\u00012\u00020\u0001:$Ü\u0001Ý\u0001Þ\u0001ß\u0001à\u0001á\u0001â\u0001ã\u0001ä\u0001å\u0001æ\u0001ç\u0001è\u0001é\u0001ê\u0001ë\u0001ì\u0001í\u0001B\u009d\u0004\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\r\u0012\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\r\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0003\u0012\u0010\u0010\u0015\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0016\u0018\u00010\r\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u001d\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u001e\u001a\u0004\u0018\u00010\u0018\u0012\b\u0010\u001f\u001a\u0004\u0018\u00010\u0003\u0012\u0010\u0010 \u001a\f\u0012\u0006\u0012\u0004\u0018\u00010!\u0018\u00010\r\u0012\u0010\u0010\"\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010#\u0018\u00010\r\u0012\b\u0010$\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010%\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010&\u001a\u0004\u0018\u00010'\u0012\b\u0010(\u001a\u0004\u0018\u00010)\u0012\b\u0010*\u001a\u0004\u0018\u00010+\u0012\b\u0010,\u001a\u0004\u0018\u00010-\u0012\b\u0010.\u001a\u0004\u0018\u00010/\u0012\u0010\u00100\u001a\f\u0012\u0006\u0012\u0004\u0018\u000101\u0018\u00010\r\u0012\b\u00102\u001a\u0004\u0018\u000103\u0012\b\u00104\u001a\u0004\u0018\u000105\u0012\n\b\u0002\u00106\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u00107\u001a\u00020\u0018\u0012\b\b\u0002\u00108\u001a\u00020\u0018\u0012\b\b\u0002\u00109\u001a\u00020\u0018\u0012\b\b\u0002\u0010:\u001a\u00020\u0018\u0012\n\b\u0002\u0010;\u001a\u0004\u0018\u00010<\u0012\u0010\b\u0002\u0010=\u001a\n\u0012\u0004\u0012\u00020>\u0018\u00010\r\u0012\b\b\u0002\u0010?\u001a\u00020\u0018\u0012\n\b\u0002\u0010@\u001a\u0004\u0018\u00010A\u0012\u0010\b\u0002\u0010B\u001a\n\u0012\u0004\u0012\u00020C\u0018\u00010\r¢\u0006\u0002\u0010DJ\f\u0010\u009d\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0012\u0010\u009e\u0001\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\rHÆ\u0003J\f\u0010\u009f\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010 \u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010¡\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010¢\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010£\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010¤\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0014\u0010¥\u0001\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0016\u0018\u00010\rHÆ\u0003J\u0011\u0010¦\u0001\u001a\u0004\u0018\u00010\u0018HÆ\u0003¢\u0006\u0002\u0010eJ\f\u0010§\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010¨\u0001\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\f\u0010©\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010ª\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010«\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010¬\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u00ad\u0001\u001a\u0004\u0018\u00010\u0018HÆ\u0003¢\u0006\u0002\u0010eJ\f\u0010®\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0014\u0010¯\u0001\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010!\u0018\u00010\rHÆ\u0003J\u0014\u0010°\u0001\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010#\u0018\u00010\rHÆ\u0003J\f\u0010±\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010²\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010³\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010´\u0001\u001a\u0004\u0018\u00010'HÆ\u0003J\f\u0010µ\u0001\u001a\u0004\u0018\u00010)HÆ\u0003J\f\u0010¶\u0001\u001a\u0004\u0018\u00010+HÆ\u0003J\f\u0010·\u0001\u001a\u0004\u0018\u00010-HÆ\u0003J\f\u0010¸\u0001\u001a\u0004\u0018\u00010/HÆ\u0003J\u0014\u0010¹\u0001\u001a\f\u0012\u0006\u0012\u0004\u0018\u000101\u0018\u00010\rHÆ\u0003J\f\u0010º\u0001\u001a\u0004\u0018\u000103HÆ\u0003J\f\u0010»\u0001\u001a\u0004\u0018\u000105HÆ\u0003J\f\u0010¼\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\n\u0010½\u0001\u001a\u00020\u0018HÆ\u0003J\f\u0010¾\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\n\u0010¿\u0001\u001a\u00020\u0018HÆ\u0003J\n\u0010À\u0001\u001a\u00020\u0018HÆ\u0003J\n\u0010Á\u0001\u001a\u00020\u0018HÆ\u0003J\f\u0010Â\u0001\u001a\u0004\u0018\u00010<HÆ\u0003J\u0012\u0010Ã\u0001\u001a\n\u0012\u0004\u0012\u00020>\u0018\u00010\rHÆ\u0003J\n\u0010Ä\u0001\u001a\u00020\u0018HÆ\u0003J\f\u0010Å\u0001\u001a\u0004\u0018\u00010AHÆ\u0003J\u0012\u0010Æ\u0001\u001a\n\u0012\u0004\u0012\u00020C\u0018\u00010\rHÆ\u0003J\f\u0010Ç\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010È\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010É\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010Ê\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0012\u0010Ë\u0001\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\rHÆ\u0003Jò\u0004\u0010Ì\u0001\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\r2\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\r2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00032\u0012\b\u0002\u0010\u0015\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0016\u0018\u00010\r2\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00182\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u00182\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u00032\u0012\b\u0002\u0010 \u001a\f\u0012\u0006\u0012\u0004\u0018\u00010!\u0018\u00010\r2\u0012\b\u0002\u0010\"\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010#\u0018\u00010\r2\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010&\u001a\u0004\u0018\u00010'2\n\b\u0002\u0010(\u001a\u0004\u0018\u00010)2\n\b\u0002\u0010*\u001a\u0004\u0018\u00010+2\n\b\u0002\u0010,\u001a\u0004\u0018\u00010-2\n\b\u0002\u0010.\u001a\u0004\u0018\u00010/2\u0012\b\u0002\u00100\u001a\f\u0012\u0006\u0012\u0004\u0018\u000101\u0018\u00010\r2\n\b\u0002\u00102\u001a\u0004\u0018\u0001032\n\b\u0002\u00104\u001a\u0004\u0018\u0001052\n\b\u0002\u00106\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u00107\u001a\u00020\u00182\b\b\u0002\u00108\u001a\u00020\u00182\b\b\u0002\u00109\u001a\u00020\u00182\b\b\u0002\u0010:\u001a\u00020\u00182\n\b\u0002\u0010;\u001a\u0004\u0018\u00010<2\u0010\b\u0002\u0010=\u001a\n\u0012\u0004\u0012\u00020>\u0018\u00010\r2\b\b\u0002\u0010?\u001a\u00020\u00182\n\b\u0002\u0010@\u001a\u0004\u0018\u00010A2\u0010\b\u0002\u0010B\u001a\n\u0012\u0004\u0012\u00020C\u0018\u00010\rHÆ\u0001¢\u0006\u0003\u0010Í\u0001J\u0016\u0010Î\u0001\u001a\u00020\u00182\n\u0010Ï\u0001\u001a\u0005\u0018\u00010Ð\u0001HÖ\u0003J\t\u0010Ñ\u0001\u001a\u0004\u0018\u00010\u0003J\t\u0010Ò\u0001\u001a\u0004\u0018\u00010\u0003J\t\u0010Ó\u0001\u001a\u0004\u0018\u00010\u0003J\t\u0010Ô\u0001\u001a\u0004\u0018\u00010\u0003J\t\u0010Õ\u0001\u001a\u0004\u0018\u00010\u0003J\t\u0010Ö\u0001\u001a\u0004\u0018\u00010\u0003J\t\u0010×\u0001\u001a\u0004\u0018\u00010\u0003J\u000b\u0010Ø\u0001\u001a\u00030Ù\u0001HÖ\u0001J\u0007\u0010Ú\u0001\u001a\u00020\u0018J\n\u0010Û\u0001\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u001a\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bE\u0010FR\u0013\u0010\u001c\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bG\u0010FR\u001c\u0010*\u001a\u0004\u0018\u00010+X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bH\u0010I\"\u0004\bJ\u0010KR\u0013\u00102\u001a\u0004\u0018\u000103¢\u0006\b\n\u0000\u001a\u0004\bL\u0010MR\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bN\u0010FR\"\u0010=\u001a\n\u0012\u0004\u0012\u00020>\u0018\u00010\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bO\u0010P\"\u0004\bQ\u0010RR\u0013\u0010\u001b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bS\u0010FR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bT\u0010F\"\u0004\bU\u0010VR\u001b\u0010\u0015\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0016\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\bW\u0010PR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bX\u0010FR\u001a\u00108\u001a\u00020\u0018X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bY\u0010Z\"\u0004\b[\u0010\\R\u001a\u00107\u001a\u00020\u0018X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b]\u0010Z\"\u0004\b^\u0010\\R\u001c\u0010@\u001a\u0004\u0018\u00010AX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b_\u0010`\"\u0004\ba\u0010bR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bc\u0010FR\u0019\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\bd\u0010PR\u0013\u0010\u0019\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010FR\u0013\u0010$\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b$\u0010FR\u0015\u0010\u0017\u001a\u0004\u0018\u00010\u0018¢\u0006\n\n\u0002\u0010f\u001a\u0004\b\u0017\u0010eR\u001c\u0010\n\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010F\"\u0004\bg\u0010VR\u0011\u0010?\u001a\u00020\u0018¢\u0006\b\n\u0000\u001a\u0004\b?\u0010ZR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010F\"\u0004\bh\u0010VR\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010F\"\u0004\bi\u0010VR\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010F\"\u0004\bj\u0010VR\u001a\u00109\u001a\u00020\u0018X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b9\u0010Z\"\u0004\bk\u0010\\R\u0013\u0010\u001d\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010FR\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010F\"\u0004\bl\u0010VR\u0015\u0010\u001e\u001a\u0004\u0018\u00010\u0018¢\u0006\n\n\u0002\u0010f\u001a\u0004\b\u001e\u0010eR$\u0010\"\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010#\u0018\u00010\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bm\u0010P\"\u0004\bn\u0010RR$\u00100\u001a\f\u0012\u0006\u0012\u0004\u0018\u000101\u0018\u00010\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bo\u0010P\"\u0004\bp\u0010RR\"\u0010B\u001a\n\u0012\u0004\u0012\u00020C\u0018\u00010\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bq\u0010P\"\u0004\br\u0010RR\u001c\u0010,\u001a\u0004\u0018\u00010-X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bs\u0010t\"\u0004\bu\u0010vR\u001c\u0010(\u001a\u0004\u0018\u00010)X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bw\u0010x\"\u0004\by\u0010zR\u0013\u00104\u001a\u0004\u0018\u000105¢\u0006\b\n\u0000\u001a\u0004\b{\u0010|R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b}\u0010F\"\u0004\b~\u0010VR\u0013\u0010%\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u007f\u0010FR\u001c\u0010:\u001a\u00020\u0018X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0080\u0001\u0010Z\"\u0005\b\u0081\u0001\u0010\\R \u0010;\u001a\u0004\u0018\u00010<X\u0086\u000e¢\u0006\u0012\n\u0000\u001a\u0006\b\u0082\u0001\u0010\u0083\u0001\"\u0006\b\u0084\u0001\u0010\u0085\u0001R\u001a\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\r¢\u0006\t\n\u0000\u001a\u0005\b\u0086\u0001\u0010PR\u0014\u0010\u001f\u001a\u0004\u0018\u00010\u0003¢\u0006\t\n\u0000\u001a\u0005\b\u0087\u0001\u0010FR\u001d\u0010\u0088\u0001\u001a\u00020\u0018X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0089\u0001\u0010Z\"\u0005\b\u008a\u0001\u0010\\R\u001d\u0010\u008b\u0001\u001a\u00020\u0018X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u008c\u0001\u0010Z\"\u0005\b\u008d\u0001\u0010\\R\u0014\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\t\n\u0000\u001a\u0005\b\u008e\u0001\u0010FR\u001e\u0010\u0007\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u008f\u0001\u0010F\"\u0005\b\u0090\u0001\u0010VR \u0010.\u001a\u0004\u0018\u00010/X\u0086\u000e¢\u0006\u0012\n\u0000\u001a\u0006\b\u0091\u0001\u0010\u0092\u0001\"\u0006\b\u0093\u0001\u0010\u0094\u0001R\u0014\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\t\n\u0000\u001a\u0005\b\u0095\u0001\u0010FR\u001c\u0010 \u001a\f\u0012\u0006\u0012\u0004\u0018\u00010!\u0018\u00010\r¢\u0006\t\n\u0000\u001a\u0005\b\u0096\u0001\u0010PR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0000\u001a\u0006\b\u0097\u0001\u0010\u0098\u0001R\u0015\u0010&\u001a\u0004\u0018\u00010'¢\u0006\n\n\u0000\u001a\u0006\b\u0099\u0001\u0010\u009a\u0001R\u001e\u00106\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u009b\u0001\u0010F\"\u0005\b\u009c\u0001\u0010V¨\u0006î\u0001"}, m86443d2 = {"Lcom/tmall/campus/ui/bean/PostInfo;", "Ljava/io/Serializable;", "id", "", "user", "Lcom/tmall/campus/ui/bean/PostUserInfo;", "status", "teamStatus", "title", "content", "isGreet", "isOneself", "images", "", "resizeImages", "praiseCount", "commentCount", "isPraise", "isTop", "isRealTop", "auditTime", "comments", "Lcom/tmall/campus/ui/bean/PostInfo$Comment;", "isDelete", "", "isAI", "aiCategory", "category", "aiCategoryName", "isSystemPost", "isVoicePost", "sameCampusVisible", "topicTags", "Lcom/tmall/campus/ui/bean/PostInfo$TopicTag;", "linkTags", "Lcom/tmall/campus/ui/bean/PostInfo$LinkTag;", "isCompatible", AppManifest.OfflineResource.PRELOAD_STRATEGY, "vote", "Lcom/tmall/campus/ui/bean/PostInfo$Vote;", "pointLeaderboard", "Lcom/tmall/campus/ui/bean/FlowerRankInfo;", "aiPhotoStyle", "Lcom/tmall/campus/ui/bean/PostInfo$AIPhotoStyle;", "paidContent", "Lcom/tmall/campus/ui/bean/PaidContent;", "themeInfo", "Lcom/tmall/campus/ui/bean/PostInfo$ThemeInfo;", "mediaList", "Lcom/tmall/campus/ui/bean/PostInfo$MediaInfo;", "audioMediaInfo", "Lcom/tmall/campus/ui/bean/PostInfo$AudioMediaInfo;", "postVote", "Lcom/tmall/campus/ui/bean/PostInfo$PostVote;", "votePostType", "discussLabel", "disableHuhu", "isRetract", "preloadTag", "recommendUserInfo", "Lcom/tmall/campus/ui/bean/RecommendUserInfo;", "bannerList", "Lcom/tmall/campus/ui/bean/PartnerSquareBannerResourceCode$BannerInfo;", "isGroupBuyPost", "groupBuyInfo", "Lcom/tmall/campus/ui/bean/PostInfo$GroupBuyInfo;", "mentionList", "Lcom/tmall/campus/ui/bean/MentionUser;", "(Ljava/lang/String;Lcom/tmall/campus/ui/bean/PostUserInfo;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Lcom/tmall/campus/ui/bean/PostInfo$Vote;Lcom/tmall/campus/ui/bean/FlowerRankInfo;Lcom/tmall/campus/ui/bean/PostInfo$AIPhotoStyle;Lcom/tmall/campus/ui/bean/PaidContent;Lcom/tmall/campus/ui/bean/PostInfo$ThemeInfo;Ljava/util/List;Lcom/tmall/campus/ui/bean/PostInfo$AudioMediaInfo;Lcom/tmall/campus/ui/bean/PostInfo$PostVote;Ljava/lang/String;ZZZZLcom/tmall/campus/ui/bean/RecommendUserInfo;Ljava/util/List;ZLcom/tmall/campus/ui/bean/PostInfo$GroupBuyInfo;Ljava/util/List;)V", "getAiCategory", "()Ljava/lang/String;", "getAiCategoryName", "getAiPhotoStyle", "()Lcom/tmall/campus/ui/bean/PostInfo$AIPhotoStyle;", "setAiPhotoStyle", "(Lcom/tmall/campus/ui/bean/PostInfo$AIPhotoStyle;)V", "getAudioMediaInfo", "()Lcom/tmall/campus/ui/bean/PostInfo$AudioMediaInfo;", "getAuditTime", "getBannerList", "()Ljava/util/List;", "setBannerList", "(Ljava/util/List;)V", "getCategory", "getCommentCount", "setCommentCount", "(Ljava/lang/String;)V", "getComments", "getContent", "getDisableHuhu", "()Z", "setDisableHuhu", "(Z)V", "getDiscussLabel", "setDiscussLabel", "getGroupBuyInfo", "()Lcom/tmall/campus/ui/bean/PostInfo$GroupBuyInfo;", "setGroupBuyInfo", "(Lcom/tmall/campus/ui/bean/PostInfo$GroupBuyInfo;)V", "getId", "getImages", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "setGreet", "setOneself", "setPraise", "setRealTop", "setRetract", "setTop", "getLinkTags", "setLinkTags", "getMediaList", "setMediaList", "getMentionList", "setMentionList", "getPaidContent", "()Lcom/tmall/campus/ui/bean/PaidContent;", "setPaidContent", "(Lcom/tmall/campus/ui/bean/PaidContent;)V", "getPointLeaderboard", "()Lcom/tmall/campus/ui/bean/FlowerRankInfo;", "setPointLeaderboard", "(Lcom/tmall/campus/ui/bean/FlowerRankInfo;)V", "getPostVote", "()Lcom/tmall/campus/ui/bean/PostInfo$PostVote;", "getPraiseCount", "setPraiseCount", "getPreload", "getPreloadTag", "setPreloadTag", "getRecommendUserInfo", "()Lcom/tmall/campus/ui/bean/RecommendUserInfo;", "setRecommendUserInfo", "(Lcom/tmall/campus/ui/bean/RecommendUserInfo;)V", "getResizeImages", "getSameCampusVisible", "showFlowerGuideByHuhu", "getShowFlowerGuideByHuhu", "setShowFlowerGuideByHuhu", "showFlowerGuideByLike", "getShowFlowerGuideByLike", "setShowFlowerGuideByLike", "getStatus", "getTeamStatus", "setTeamStatus", "getThemeInfo", "()Lcom/tmall/campus/ui/bean/PostInfo$ThemeInfo;", "setThemeInfo", "(Lcom/tmall/campus/ui/bean/PostInfo$ThemeInfo;)V", "getTitle", "getTopicTags", "getUser", "()Lcom/tmall/campus/ui/bean/PostUserInfo;", "getVote", "()Lcom/tmall/campus/ui/bean/PostInfo$Vote;", "getVotePostType", "setVotePostType", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component2", "component20", "component21", "component22", "component23", "component24", "component25", "component26", "component27", "component28", "component29", "component3", "component30", "component31", "component32", "component33", "component34", "component35", "component36", "component37", "component38", "component39", "component4", "component40", "component41", "component42", "component43", "component44", "component45", "component46", "component47", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/String;Lcom/tmall/campus/ui/bean/PostUserInfo;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Lcom/tmall/campus/ui/bean/PostInfo$Vote;Lcom/tmall/campus/ui/bean/FlowerRankInfo;Lcom/tmall/campus/ui/bean/PostInfo$AIPhotoStyle;Lcom/tmall/campus/ui/bean/PaidContent;Lcom/tmall/campus/ui/bean/PostInfo$ThemeInfo;Ljava/util/List;Lcom/tmall/campus/ui/bean/PostInfo$AudioMediaInfo;Lcom/tmall/campus/ui/bean/PostInfo$PostVote;Ljava/lang/String;ZZZZLcom/tmall/campus/ui/bean/RecommendUserInfo;Ljava/util/List;ZLcom/tmall/campus/ui/bean/PostInfo$GroupBuyInfo;Ljava/util/List;)Lcom/tmall/campus/ui/bean/PostInfo;", "equals", "other", "", "getIsAI", "getIsCompatible", "getIsGreet", "getIsOneself", "getIsPraise", "getIsRealTop", "getIsSystemPost", "hashCode", "", "isPublic", AtomString.ATOM_toString, "AIPhotoStyle", "AudioInfo", "AudioMediaInfo", "Comment", "Companion", "CouponInfo", "FlowerInfo", "GroupBuyInfo", "GroupBuyResultStatus", "LinkTag", "MediaInfo", "PostVote", "ResourceInfo", "ThemeInfo", "TopicTag", "VidInfo", "Vote", "VoteOptions", "campus_ui_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final /* data */ class PostInfo implements Serializable {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Nullable
    private final String aiCategory;

    @Nullable
    private final String aiCategoryName;

    @Nullable
    private AIPhotoStyle aiPhotoStyle;

    @Nullable
    private final AudioMediaInfo audioMediaInfo;

    @Nullable
    private final String auditTime;

    @Nullable
    private List<PartnerSquareBannerResourceCode.BannerInfo> bannerList;

    @Nullable
    private final String category;

    @Nullable
    private String commentCount;

    @Nullable
    private final List<Comment> comments;

    @Nullable
    private final String content;
    private boolean disableHuhu;
    private boolean discussLabel;

    @Nullable
    private GroupBuyInfo groupBuyInfo;

    @Nullable
    private final String id;

    @Nullable
    private final List<String> images;

    @Nullable
    private final String isAI;

    @Nullable
    private final String isCompatible;

    @Nullable
    private final Boolean isDelete;

    @Nullable
    private String isGreet;
    private final boolean isGroupBuyPost;

    @Nullable
    private String isOneself;

    @Nullable
    private String isPraise;

    @Nullable
    private String isRealTop;
    private boolean isRetract;

    @Nullable
    private final String isSystemPost;

    @Nullable
    private String isTop;

    @Nullable
    private final Boolean isVoicePost;

    @Nullable
    private List<LinkTag> linkTags;

    @Nullable
    private List<MediaInfo> mediaList;

    @Nullable
    private List<MentionUser> mentionList;

    @Nullable
    private PaidContent paidContent;

    @Nullable
    private FlowerRankInfo pointLeaderboard;

    @Nullable
    private final PostVote postVote;

    @Nullable
    private String praiseCount;

    @Nullable
    private final String preload;
    private boolean preloadTag;

    @Nullable
    private RecommendUserInfo recommendUserInfo;

    @Nullable
    private final List<String> resizeImages;

    @Nullable
    private final String sameCampusVisible;
    private boolean showFlowerGuideByHuhu;
    private boolean showFlowerGuideByLike;

    @Nullable
    private final String status;

    @Nullable
    private String teamStatus;

    @Nullable
    private ThemeInfo themeInfo;

    @Nullable
    private final String title;

    @Nullable
    private final List<TopicTag> topicTags;

    @Nullable
    private final PostUserInfo user;

    @Nullable
    private final Vote vote;

    @Nullable
    private String votePostType;

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @Nullable
    public final List<String> component10() {
        return this.resizeImages;
    }

    @Nullable
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getPraiseCount() {
        return this.praiseCount;
    }

    @Nullable
    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getCommentCount() {
        return this.commentCount;
    }

    @Nullable
    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getIsPraise() {
        return this.isPraise;
    }

    @Nullable
    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getIsTop() {
        return this.isTop;
    }

    @Nullable
    /* JADX INFO: renamed from: component15, reason: from getter */
    public final String getIsRealTop() {
        return this.isRealTop;
    }

    @Nullable
    /* JADX INFO: renamed from: component16, reason: from getter */
    public final String getAuditTime() {
        return this.auditTime;
    }

    @Nullable
    public final List<Comment> component17() {
        return this.comments;
    }

    @Nullable
    /* JADX INFO: renamed from: component18, reason: from getter */
    public final Boolean getIsDelete() {
        return this.isDelete;
    }

    @Nullable
    /* JADX INFO: renamed from: component19, reason: from getter */
    public final String getIsAI() {
        return this.isAI;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final PostUserInfo getUser() {
        return this.user;
    }

    @Nullable
    /* JADX INFO: renamed from: component20, reason: from getter */
    public final String getAiCategory() {
        return this.aiCategory;
    }

    @Nullable
    /* JADX INFO: renamed from: component21, reason: from getter */
    public final String getCategory() {
        return this.category;
    }

    @Nullable
    /* JADX INFO: renamed from: component22, reason: from getter */
    public final String getAiCategoryName() {
        return this.aiCategoryName;
    }

    @Nullable
    /* JADX INFO: renamed from: component23, reason: from getter */
    public final String getIsSystemPost() {
        return this.isSystemPost;
    }

    @Nullable
    /* JADX INFO: renamed from: component24, reason: from getter */
    public final Boolean getIsVoicePost() {
        return this.isVoicePost;
    }

    @Nullable
    /* JADX INFO: renamed from: component25, reason: from getter */
    public final String getSameCampusVisible() {
        return this.sameCampusVisible;
    }

    @Nullable
    public final List<TopicTag> component26() {
        return this.topicTags;
    }

    @Nullable
    public final List<LinkTag> component27() {
        return this.linkTags;
    }

    @Nullable
    /* JADX INFO: renamed from: component28, reason: from getter */
    public final String getIsCompatible() {
        return this.isCompatible;
    }

    @Nullable
    /* JADX INFO: renamed from: component29, reason: from getter */
    public final String getPreload() {
        return this.preload;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    @Nullable
    /* JADX INFO: renamed from: component30, reason: from getter */
    public final Vote getVote() {
        return this.vote;
    }

    @Nullable
    /* JADX INFO: renamed from: component31, reason: from getter */
    public final FlowerRankInfo getPointLeaderboard() {
        return this.pointLeaderboard;
    }

    @Nullable
    /* JADX INFO: renamed from: component32, reason: from getter */
    public final AIPhotoStyle getAiPhotoStyle() {
        return this.aiPhotoStyle;
    }

    @Nullable
    /* JADX INFO: renamed from: component33, reason: from getter */
    public final PaidContent getPaidContent() {
        return this.paidContent;
    }

    @Nullable
    /* JADX INFO: renamed from: component34, reason: from getter */
    public final ThemeInfo getThemeInfo() {
        return this.themeInfo;
    }

    @Nullable
    public final List<MediaInfo> component35() {
        return this.mediaList;
    }

    @Nullable
    /* JADX INFO: renamed from: component36, reason: from getter */
    public final AudioMediaInfo getAudioMediaInfo() {
        return this.audioMediaInfo;
    }

    @Nullable
    /* JADX INFO: renamed from: component37, reason: from getter */
    public final PostVote getPostVote() {
        return this.postVote;
    }

    @Nullable
    /* JADX INFO: renamed from: component38, reason: from getter */
    public final String getVotePostType() {
        return this.votePostType;
    }

    /* JADX INFO: renamed from: component39, reason: from getter */
    public final boolean getDiscussLabel() {
        return this.discussLabel;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getTeamStatus() {
        return this.teamStatus;
    }

    /* JADX INFO: renamed from: component40, reason: from getter */
    public final boolean getDisableHuhu() {
        return this.disableHuhu;
    }

    /* JADX INFO: renamed from: component41, reason: from getter */
    public final boolean getIsRetract() {
        return this.isRetract;
    }

    /* JADX INFO: renamed from: component42, reason: from getter */
    public final boolean getPreloadTag() {
        return this.preloadTag;
    }

    @Nullable
    /* JADX INFO: renamed from: component43, reason: from getter */
    public final RecommendUserInfo getRecommendUserInfo() {
        return this.recommendUserInfo;
    }

    @Nullable
    public final List<PartnerSquareBannerResourceCode.BannerInfo> component44() {
        return this.bannerList;
    }

    /* JADX INFO: renamed from: component45, reason: from getter */
    public final boolean getIsGroupBuyPost() {
        return this.isGroupBuyPost;
    }

    @Nullable
    /* JADX INFO: renamed from: component46, reason: from getter */
    public final GroupBuyInfo getGroupBuyInfo() {
        return this.groupBuyInfo;
    }

    @Nullable
    public final List<MentionUser> component47() {
        return this.mentionList;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getContent() {
        return this.content;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getIsGreet() {
        return this.isGreet;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getIsOneself() {
        return this.isOneself;
    }

    @Nullable
    public final List<String> component9() {
        return this.images;
    }

    @NotNull
    public final PostInfo copy(@Nullable String id, @Nullable PostUserInfo user, @Nullable String status, @Nullable String teamStatus, @Nullable String title, @Nullable String content, @Nullable String isGreet, @Nullable String isOneself, @Nullable List<String> images, @Nullable List<String> resizeImages, @Nullable String praiseCount, @Nullable String commentCount, @Nullable String isPraise, @Nullable String isTop, @Nullable String isRealTop, @Nullable String auditTime, @Nullable List<Comment> comments, @Nullable Boolean isDelete, @Nullable String isAI, @Nullable String aiCategory, @Nullable String category, @Nullable String aiCategoryName, @Nullable String isSystemPost, @Nullable Boolean isVoicePost, @Nullable String sameCampusVisible, @Nullable List<TopicTag> topicTags, @Nullable List<LinkTag> linkTags, @Nullable String isCompatible, @Nullable String preload, @Nullable Vote vote, @Nullable FlowerRankInfo pointLeaderboard, @Nullable AIPhotoStyle aiPhotoStyle, @Nullable PaidContent paidContent, @Nullable ThemeInfo themeInfo, @Nullable List<MediaInfo> mediaList, @Nullable AudioMediaInfo audioMediaInfo, @Nullable PostVote postVote, @Nullable String votePostType, boolean discussLabel, boolean disableHuhu, boolean isRetract, boolean preloadTag, @Nullable RecommendUserInfo recommendUserInfo, @Nullable List<PartnerSquareBannerResourceCode.BannerInfo> bannerList, boolean isGroupBuyPost, @Nullable GroupBuyInfo groupBuyInfo, @Nullable List<MentionUser> mentionList) {
        return new PostInfo(id, user, status, teamStatus, title, content, isGreet, isOneself, images, resizeImages, praiseCount, commentCount, isPraise, isTop, isRealTop, auditTime, comments, isDelete, isAI, aiCategory, category, aiCategoryName, isSystemPost, isVoicePost, sameCampusVisible, topicTags, linkTags, isCompatible, preload, vote, pointLeaderboard, aiPhotoStyle, paidContent, themeInfo, mediaList, audioMediaInfo, postVote, votePostType, discussLabel, disableHuhu, isRetract, preloadTag, recommendUserInfo, bannerList, isGroupBuyPost, groupBuyInfo, mentionList);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PostInfo)) {
            return false;
        }
        PostInfo postInfo = (PostInfo) other;
        return Intrinsics.areEqual(this.id, postInfo.id) && Intrinsics.areEqual(this.user, postInfo.user) && Intrinsics.areEqual(this.status, postInfo.status) && Intrinsics.areEqual(this.teamStatus, postInfo.teamStatus) && Intrinsics.areEqual(this.title, postInfo.title) && Intrinsics.areEqual(this.content, postInfo.content) && Intrinsics.areEqual(this.isGreet, postInfo.isGreet) && Intrinsics.areEqual(this.isOneself, postInfo.isOneself) && Intrinsics.areEqual(this.images, postInfo.images) && Intrinsics.areEqual(this.resizeImages, postInfo.resizeImages) && Intrinsics.areEqual(this.praiseCount, postInfo.praiseCount) && Intrinsics.areEqual(this.commentCount, postInfo.commentCount) && Intrinsics.areEqual(this.isPraise, postInfo.isPraise) && Intrinsics.areEqual(this.isTop, postInfo.isTop) && Intrinsics.areEqual(this.isRealTop, postInfo.isRealTop) && Intrinsics.areEqual(this.auditTime, postInfo.auditTime) && Intrinsics.areEqual(this.comments, postInfo.comments) && Intrinsics.areEqual(this.isDelete, postInfo.isDelete) && Intrinsics.areEqual(this.isAI, postInfo.isAI) && Intrinsics.areEqual(this.aiCategory, postInfo.aiCategory) && Intrinsics.areEqual(this.category, postInfo.category) && Intrinsics.areEqual(this.aiCategoryName, postInfo.aiCategoryName) && Intrinsics.areEqual(this.isSystemPost, postInfo.isSystemPost) && Intrinsics.areEqual(this.isVoicePost, postInfo.isVoicePost) && Intrinsics.areEqual(this.sameCampusVisible, postInfo.sameCampusVisible) && Intrinsics.areEqual(this.topicTags, postInfo.topicTags) && Intrinsics.areEqual(this.linkTags, postInfo.linkTags) && Intrinsics.areEqual(this.isCompatible, postInfo.isCompatible) && Intrinsics.areEqual(this.preload, postInfo.preload) && Intrinsics.areEqual(this.vote, postInfo.vote) && Intrinsics.areEqual(this.pointLeaderboard, postInfo.pointLeaderboard) && Intrinsics.areEqual(this.aiPhotoStyle, postInfo.aiPhotoStyle) && Intrinsics.areEqual(this.paidContent, postInfo.paidContent) && Intrinsics.areEqual(this.themeInfo, postInfo.themeInfo) && Intrinsics.areEqual(this.mediaList, postInfo.mediaList) && Intrinsics.areEqual(this.audioMediaInfo, postInfo.audioMediaInfo) && Intrinsics.areEqual(this.postVote, postInfo.postVote) && Intrinsics.areEqual(this.votePostType, postInfo.votePostType) && this.discussLabel == postInfo.discussLabel && this.disableHuhu == postInfo.disableHuhu && this.isRetract == postInfo.isRetract && this.preloadTag == postInfo.preloadTag && Intrinsics.areEqual(this.recommendUserInfo, postInfo.recommendUserInfo) && Intrinsics.areEqual(this.bannerList, postInfo.bannerList) && this.isGroupBuyPost == postInfo.isGroupBuyPost && Intrinsics.areEqual(this.groupBuyInfo, postInfo.groupBuyInfo) && Intrinsics.areEqual(this.mentionList, postInfo.mentionList);
    }

    public int hashCode() {
        String str = this.id;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        PostUserInfo postUserInfo = this.user;
        int iHashCode2 = (iHashCode + (postUserInfo == null ? 0 : postUserInfo.hashCode())) * 31;
        String str2 = this.status;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.teamStatus;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.title;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.content;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.isGreet;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.isOneself;
        int iHashCode8 = (iHashCode7 + (str7 == null ? 0 : str7.hashCode())) * 31;
        List<String> list = this.images;
        int iHashCode9 = (iHashCode8 + (list == null ? 0 : list.hashCode())) * 31;
        List<String> list2 = this.resizeImages;
        int iHashCode10 = (iHashCode9 + (list2 == null ? 0 : list2.hashCode())) * 31;
        String str8 = this.praiseCount;
        int iHashCode11 = (iHashCode10 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.commentCount;
        int iHashCode12 = (iHashCode11 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.isPraise;
        int iHashCode13 = (iHashCode12 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.isTop;
        int iHashCode14 = (iHashCode13 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.isRealTop;
        int iHashCode15 = (iHashCode14 + (str12 == null ? 0 : str12.hashCode())) * 31;
        String str13 = this.auditTime;
        int iHashCode16 = (iHashCode15 + (str13 == null ? 0 : str13.hashCode())) * 31;
        List<Comment> list3 = this.comments;
        int iHashCode17 = (iHashCode16 + (list3 == null ? 0 : list3.hashCode())) * 31;
        Boolean bool = this.isDelete;
        int iHashCode18 = (iHashCode17 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str14 = this.isAI;
        int iHashCode19 = (iHashCode18 + (str14 == null ? 0 : str14.hashCode())) * 31;
        String str15 = this.aiCategory;
        int iHashCode20 = (iHashCode19 + (str15 == null ? 0 : str15.hashCode())) * 31;
        String str16 = this.category;
        int iHashCode21 = (iHashCode20 + (str16 == null ? 0 : str16.hashCode())) * 31;
        String str17 = this.aiCategoryName;
        int iHashCode22 = (iHashCode21 + (str17 == null ? 0 : str17.hashCode())) * 31;
        String str18 = this.isSystemPost;
        int iHashCode23 = (iHashCode22 + (str18 == null ? 0 : str18.hashCode())) * 31;
        Boolean bool2 = this.isVoicePost;
        int iHashCode24 = (iHashCode23 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        String str19 = this.sameCampusVisible;
        int iHashCode25 = (iHashCode24 + (str19 == null ? 0 : str19.hashCode())) * 31;
        List<TopicTag> list4 = this.topicTags;
        int iHashCode26 = (iHashCode25 + (list4 == null ? 0 : list4.hashCode())) * 31;
        List<LinkTag> list5 = this.linkTags;
        int iHashCode27 = (iHashCode26 + (list5 == null ? 0 : list5.hashCode())) * 31;
        String str20 = this.isCompatible;
        int iHashCode28 = (iHashCode27 + (str20 == null ? 0 : str20.hashCode())) * 31;
        String str21 = this.preload;
        int iHashCode29 = (iHashCode28 + (str21 == null ? 0 : str21.hashCode())) * 31;
        Vote vote = this.vote;
        int iHashCode30 = (iHashCode29 + (vote == null ? 0 : vote.hashCode())) * 31;
        FlowerRankInfo flowerRankInfo = this.pointLeaderboard;
        int iHashCode31 = (iHashCode30 + (flowerRankInfo == null ? 0 : flowerRankInfo.hashCode())) * 31;
        AIPhotoStyle aIPhotoStyle = this.aiPhotoStyle;
        int iHashCode32 = (iHashCode31 + (aIPhotoStyle == null ? 0 : aIPhotoStyle.hashCode())) * 31;
        PaidContent paidContent = this.paidContent;
        int iHashCode33 = (iHashCode32 + (paidContent == null ? 0 : paidContent.hashCode())) * 31;
        ThemeInfo themeInfo = this.themeInfo;
        int iHashCode34 = (iHashCode33 + (themeInfo == null ? 0 : themeInfo.hashCode())) * 31;
        List<MediaInfo> list6 = this.mediaList;
        int iHashCode35 = (iHashCode34 + (list6 == null ? 0 : list6.hashCode())) * 31;
        AudioMediaInfo audioMediaInfo = this.audioMediaInfo;
        int iHashCode36 = (iHashCode35 + (audioMediaInfo == null ? 0 : audioMediaInfo.hashCode())) * 31;
        PostVote postVote = this.postVote;
        int iHashCode37 = (iHashCode36 + (postVote == null ? 0 : postVote.hashCode())) * 31;
        String str22 = this.votePostType;
        int iHashCode38 = (((((((((iHashCode37 + (str22 == null ? 0 : str22.hashCode())) * 31) + Boolean.hashCode(this.discussLabel)) * 31) + Boolean.hashCode(this.disableHuhu)) * 31) + Boolean.hashCode(this.isRetract)) * 31) + Boolean.hashCode(this.preloadTag)) * 31;
        RecommendUserInfo recommendUserInfo = this.recommendUserInfo;
        int iHashCode39 = (iHashCode38 + (recommendUserInfo == null ? 0 : recommendUserInfo.hashCode())) * 31;
        List<PartnerSquareBannerResourceCode.BannerInfo> list7 = this.bannerList;
        int iHashCode40 = (((iHashCode39 + (list7 == null ? 0 : list7.hashCode())) * 31) + Boolean.hashCode(this.isGroupBuyPost)) * 31;
        GroupBuyInfo groupBuyInfo = this.groupBuyInfo;
        int iHashCode41 = (iHashCode40 + (groupBuyInfo == null ? 0 : groupBuyInfo.hashCode())) * 31;
        List<MentionUser> list8 = this.mentionList;
        return iHashCode41 + (list8 != null ? list8.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PostInfo(id=" + this.id + ", user=" + this.user + ", status=" + this.status + ", teamStatus=" + this.teamStatus + ", title=" + this.title + ", content=" + this.content + ", isGreet=" + this.isGreet + ", isOneself=" + this.isOneself + ", images=" + this.images + ", resizeImages=" + this.resizeImages + ", praiseCount=" + this.praiseCount + ", commentCount=" + this.commentCount + ", isPraise=" + this.isPraise + ", isTop=" + this.isTop + ", isRealTop=" + this.isRealTop + ", auditTime=" + this.auditTime + ", comments=" + this.comments + ", isDelete=" + this.isDelete + ", isAI=" + this.isAI + ", aiCategory=" + this.aiCategory + ", category=" + this.category + ", aiCategoryName=" + this.aiCategoryName + ", isSystemPost=" + this.isSystemPost + ", isVoicePost=" + this.isVoicePost + ", sameCampusVisible=" + this.sameCampusVisible + ", topicTags=" + this.topicTags + ", linkTags=" + this.linkTags + ", isCompatible=" + this.isCompatible + ", preload=" + this.preload + ", vote=" + this.vote + ", pointLeaderboard=" + this.pointLeaderboard + ", aiPhotoStyle=" + this.aiPhotoStyle + ", paidContent=" + this.paidContent + ", themeInfo=" + this.themeInfo + ", mediaList=" + this.mediaList + ", audioMediaInfo=" + this.audioMediaInfo + ", postVote=" + this.postVote + ", votePostType=" + this.votePostType + ", discussLabel=" + this.discussLabel + ", disableHuhu=" + this.disableHuhu + ", isRetract=" + this.isRetract + ", preloadTag=" + this.preloadTag + ", recommendUserInfo=" + this.recommendUserInfo + ", bannerList=" + this.bannerList + ", isGroupBuyPost=" + this.isGroupBuyPost + ", groupBuyInfo=" + this.groupBuyInfo + ", mentionList=" + this.mentionList + DinamicTokenizer.TokenRPR;
    }

    public PostInfo(@Nullable String str, @Nullable PostUserInfo postUserInfo, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7, @Nullable List<String> list, @Nullable List<String> list2, @Nullable String str8, @Nullable String str9, @Nullable String str10, @Nullable String str11, @Nullable String str12, @Nullable String str13, @Nullable List<Comment> list3, @Nullable Boolean bool, @Nullable String str14, @Nullable String str15, @Nullable String str16, @Nullable String str17, @Nullable String str18, @Nullable Boolean bool2, @Nullable String str19, @Nullable List<TopicTag> list4, @Nullable List<LinkTag> list5, @Nullable String str20, @Nullable String str21, @Nullable Vote vote, @Nullable FlowerRankInfo flowerRankInfo, @Nullable AIPhotoStyle aIPhotoStyle, @Nullable PaidContent paidContent, @Nullable ThemeInfo themeInfo, @Nullable List<MediaInfo> list6, @Nullable AudioMediaInfo audioMediaInfo, @Nullable PostVote postVote, @Nullable String str22, boolean z, boolean z2, boolean z3, boolean z4, @Nullable RecommendUserInfo recommendUserInfo, @Nullable List<PartnerSquareBannerResourceCode.BannerInfo> list7, boolean z5, @Nullable GroupBuyInfo groupBuyInfo, @Nullable List<MentionUser> list8) {
        this.id = str;
        this.user = postUserInfo;
        this.status = str2;
        this.teamStatus = str3;
        this.title = str4;
        this.content = str5;
        this.isGreet = str6;
        this.isOneself = str7;
        this.images = list;
        this.resizeImages = list2;
        this.praiseCount = str8;
        this.commentCount = str9;
        this.isPraise = str10;
        this.isTop = str11;
        this.isRealTop = str12;
        this.auditTime = str13;
        this.comments = list3;
        this.isDelete = bool;
        this.isAI = str14;
        this.aiCategory = str15;
        this.category = str16;
        this.aiCategoryName = str17;
        this.isSystemPost = str18;
        this.isVoicePost = bool2;
        this.sameCampusVisible = str19;
        this.topicTags = list4;
        this.linkTags = list5;
        this.isCompatible = str20;
        this.preload = str21;
        this.vote = vote;
        this.pointLeaderboard = flowerRankInfo;
        this.aiPhotoStyle = aIPhotoStyle;
        this.paidContent = paidContent;
        this.themeInfo = themeInfo;
        this.mediaList = list6;
        this.audioMediaInfo = audioMediaInfo;
        this.postVote = postVote;
        this.votePostType = str22;
        this.discussLabel = z;
        this.disableHuhu = z2;
        this.isRetract = z3;
        this.preloadTag = z4;
        this.recommendUserInfo = recommendUserInfo;
        this.bannerList = list7;
        this.isGroupBuyPost = z5;
        this.groupBuyInfo = groupBuyInfo;
        this.mentionList = list8;
    }

    public /* synthetic */ PostInfo(String str, PostUserInfo postUserInfo, String str2, String str3, String str4, String str5, String str6, String str7, List list, List list2, String str8, String str9, String str10, String str11, String str12, String str13, List list3, Boolean bool, String str14, String str15, String str16, String str17, String str18, Boolean bool2, String str19, List list4, List list5, String str20, String str21, Vote vote, FlowerRankInfo flowerRankInfo, AIPhotoStyle aIPhotoStyle, PaidContent paidContent, ThemeInfo themeInfo, List list6, AudioMediaInfo audioMediaInfo, PostVote postVote, String str22, boolean z, boolean z2, boolean z3, boolean z4, RecommendUserInfo recommendUserInfo, List list7, boolean z5, GroupBuyInfo groupBuyInfo, List list8, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, postUserInfo, str2, str3, str4, str5, str6, str7, list, list2, str8, str9, str10, str11, str12, str13, list3, bool, str14, str15, str16, str17, str18, bool2, str19, list4, list5, str20, str21, vote, flowerRankInfo, aIPhotoStyle, paidContent, themeInfo, list6, audioMediaInfo, postVote, (i2 & 32) != 0 ? null : str22, (i2 & 64) != 0 ? false : z, (i2 & 128) != 0 ? false : z2, (i2 & 256) != 0 ? false : z3, (i2 & 512) != 0 ? false : z4, (i2 & 1024) != 0 ? null : recommendUserInfo, (i2 & 2048) != 0 ? null : list7, (i2 & 4096) != 0 ? false : z5, (i2 & 8192) != 0 ? null : groupBuyInfo, (i2 & 16384) != 0 ? null : list8);
    }

    @Nullable
    public final String getId() {
        return this.id;
    }

    @Nullable
    public final PostUserInfo getUser() {
        return this.user;
    }

    @Nullable
    public final String getStatus() {
        return this.status;
    }

    @Nullable
    public final String getTeamStatus() {
        return this.teamStatus;
    }

    public final void setTeamStatus(@Nullable String str) {
        this.teamStatus = str;
    }

    @Nullable
    public final String getTitle() {
        return this.title;
    }

    @Nullable
    public final String getContent() {
        return this.content;
    }

    @Nullable
    public final String isGreet() {
        return this.isGreet;
    }

    public final void setGreet(@Nullable String str) {
        this.isGreet = str;
    }

    @Nullable
    public final String isOneself() {
        return this.isOneself;
    }

    public final void setOneself(@Nullable String str) {
        this.isOneself = str;
    }

    @Nullable
    public final List<String> getImages() {
        return this.images;
    }

    @Nullable
    public final List<String> getResizeImages() {
        return this.resizeImages;
    }

    @Nullable
    public final String getPraiseCount() {
        return this.praiseCount;
    }

    public final void setPraiseCount(@Nullable String str) {
        this.praiseCount = str;
    }

    @Nullable
    public final String getCommentCount() {
        return this.commentCount;
    }

    public final void setCommentCount(@Nullable String str) {
        this.commentCount = str;
    }

    @Nullable
    public final String isPraise() {
        return this.isPraise;
    }

    public final void setPraise(@Nullable String str) {
        this.isPraise = str;
    }

    @Nullable
    public final String isTop() {
        return this.isTop;
    }

    public final void setTop(@Nullable String str) {
        this.isTop = str;
    }

    @Nullable
    public final String isRealTop() {
        return this.isRealTop;
    }

    public final void setRealTop(@Nullable String str) {
        this.isRealTop = str;
    }

    @Nullable
    public final String getAuditTime() {
        return this.auditTime;
    }

    @Nullable
    public final List<Comment> getComments() {
        return this.comments;
    }

    @Nullable
    public final Boolean isDelete() {
        return this.isDelete;
    }

    @Nullable
    public final String isAI() {
        return this.isAI;
    }

    @Nullable
    public final String getAiCategory() {
        return this.aiCategory;
    }

    @Nullable
    public final String getCategory() {
        return this.category;
    }

    @Nullable
    public final String getAiCategoryName() {
        return this.aiCategoryName;
    }

    @Nullable
    public final String isSystemPost() {
        return this.isSystemPost;
    }

    @Nullable
    public final Boolean isVoicePost() {
        return this.isVoicePost;
    }

    @Nullable
    public final String getSameCampusVisible() {
        return this.sameCampusVisible;
    }

    @Nullable
    public final List<TopicTag> getTopicTags() {
        return this.topicTags;
    }

    @Nullable
    public final List<LinkTag> getLinkTags() {
        return this.linkTags;
    }

    public final void setLinkTags(@Nullable List<LinkTag> list) {
        this.linkTags = list;
    }

    @Nullable
    public final String isCompatible() {
        return this.isCompatible;
    }

    @Nullable
    public final String getPreload() {
        return this.preload;
    }

    @Nullable
    public final Vote getVote() {
        return this.vote;
    }

    @Nullable
    public final FlowerRankInfo getPointLeaderboard() {
        return this.pointLeaderboard;
    }

    public final void setPointLeaderboard(@Nullable FlowerRankInfo flowerRankInfo) {
        this.pointLeaderboard = flowerRankInfo;
    }

    @Nullable
    public final AIPhotoStyle getAiPhotoStyle() {
        return this.aiPhotoStyle;
    }

    public final void setAiPhotoStyle(@Nullable AIPhotoStyle aIPhotoStyle) {
        this.aiPhotoStyle = aIPhotoStyle;
    }

    @Nullable
    public final PaidContent getPaidContent() {
        return this.paidContent;
    }

    public final void setPaidContent(@Nullable PaidContent paidContent) {
        this.paidContent = paidContent;
    }

    @Nullable
    public final ThemeInfo getThemeInfo() {
        return this.themeInfo;
    }

    public final void setThemeInfo(@Nullable ThemeInfo themeInfo) {
        this.themeInfo = themeInfo;
    }

    @Nullable
    public final List<MediaInfo> getMediaList() {
        return this.mediaList;
    }

    public final void setMediaList(@Nullable List<MediaInfo> list) {
        this.mediaList = list;
    }

    @Nullable
    public final AudioMediaInfo getAudioMediaInfo() {
        return this.audioMediaInfo;
    }

    @Nullable
    public final PostVote getPostVote() {
        return this.postVote;
    }

    @Nullable
    public final String getVotePostType() {
        return this.votePostType;
    }

    public final void setVotePostType(@Nullable String str) {
        this.votePostType = str;
    }

    public final boolean getDiscussLabel() {
        return this.discussLabel;
    }

    public final void setDiscussLabel(boolean z) {
        this.discussLabel = z;
    }

    public final boolean getDisableHuhu() {
        return this.disableHuhu;
    }

    public final void setDisableHuhu(boolean z) {
        this.disableHuhu = z;
    }

    public final boolean isRetract() {
        return this.isRetract;
    }

    public final void setRetract(boolean z) {
        this.isRetract = z;
    }

    public final boolean getPreloadTag() {
        return this.preloadTag;
    }

    public final void setPreloadTag(boolean z) {
        this.preloadTag = z;
    }

    @Nullable
    public final RecommendUserInfo getRecommendUserInfo() {
        return this.recommendUserInfo;
    }

    public final void setRecommendUserInfo(@Nullable RecommendUserInfo recommendUserInfo) {
        this.recommendUserInfo = recommendUserInfo;
    }

    @Nullable
    public final List<PartnerSquareBannerResourceCode.BannerInfo> getBannerList() {
        return this.bannerList;
    }

    public final void setBannerList(@Nullable List<PartnerSquareBannerResourceCode.BannerInfo> list) {
        this.bannerList = list;
    }

    public final boolean isGroupBuyPost() {
        return this.isGroupBuyPost;
    }

    @Nullable
    public final GroupBuyInfo getGroupBuyInfo() {
        return this.groupBuyInfo;
    }

    public final void setGroupBuyInfo(@Nullable GroupBuyInfo groupBuyInfo) {
        this.groupBuyInfo = groupBuyInfo;
    }

    @Nullable
    public final List<MentionUser> getMentionList() {
        return this.mentionList;
    }

    public final void setMentionList(@Nullable List<MentionUser> list) {
        this.mentionList = list;
    }

    public final boolean getShowFlowerGuideByLike() {
        return this.showFlowerGuideByLike;
    }

    public final void setShowFlowerGuideByLike(boolean z) {
        this.showFlowerGuideByLike = z;
    }

    public final boolean getShowFlowerGuideByHuhu() {
        return this.showFlowerGuideByHuhu;
    }

    public final void setShowFlowerGuideByHuhu(boolean z) {
        this.showFlowerGuideByHuhu = z;
    }

    /* JADX INFO: compiled from: PostInfo.kt */
    @Keep
    @Metadata(m86442d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BK\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u000bJ\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J]\u0010\u001c\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010 HÖ\u0003J\t\u0010!\u001a\u00020\"HÖ\u0001J\t\u0010#\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\r¨\u0006$"}, m86443d2 = {"Lcom/tmall/campus/ui/bean/PostInfo$ThemeInfo;", "Ljava/io/Serializable;", "matchedTopicId", "", "feedLinkImg", "Lcom/tmall/campus/ui/bean/PostInfo$ResourceInfo;", "detailLinkImg", "spLikeImg", "bigSpLikeImg", "likeTxtColor", "linkUrl", "(Ljava/lang/String;Lcom/tmall/campus/ui/bean/PostInfo$ResourceInfo;Lcom/tmall/campus/ui/bean/PostInfo$ResourceInfo;Lcom/tmall/campus/ui/bean/PostInfo$ResourceInfo;Lcom/tmall/campus/ui/bean/PostInfo$ResourceInfo;Lcom/tmall/campus/ui/bean/PostInfo$ResourceInfo;Ljava/lang/String;)V", "getBigSpLikeImg", "()Lcom/tmall/campus/ui/bean/PostInfo$ResourceInfo;", "getDetailLinkImg", "getFeedLinkImg", "getLikeTxtColor", "getLinkUrl", "()Ljava/lang/String;", "getMatchedTopicId", "getSpLikeImg", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "", "hashCode", "", AtomString.ATOM_toString, "campus_ui_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final /* data */ class ThemeInfo implements Serializable {

        @Nullable
        private final ResourceInfo bigSpLikeImg;

        @Nullable
        private final ResourceInfo detailLinkImg;

        @Nullable
        private final ResourceInfo feedLinkImg;

        @Nullable
        private final ResourceInfo likeTxtColor;

        @Nullable
        private final String linkUrl;

        @Nullable
        private final String matchedTopicId;

        @Nullable
        private final ResourceInfo spLikeImg;

        public static /* synthetic */ ThemeInfo copy$default(ThemeInfo themeInfo, String str, ResourceInfo resourceInfo, ResourceInfo resourceInfo2, ResourceInfo resourceInfo3, ResourceInfo resourceInfo4, ResourceInfo resourceInfo5, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = themeInfo.matchedTopicId;
            }
            if ((i & 2) != 0) {
                resourceInfo = themeInfo.feedLinkImg;
            }
            ResourceInfo resourceInfo6 = resourceInfo;
            if ((i & 4) != 0) {
                resourceInfo2 = themeInfo.detailLinkImg;
            }
            ResourceInfo resourceInfo7 = resourceInfo2;
            if ((i & 8) != 0) {
                resourceInfo3 = themeInfo.spLikeImg;
            }
            ResourceInfo resourceInfo8 = resourceInfo3;
            if ((i & 16) != 0) {
                resourceInfo4 = themeInfo.bigSpLikeImg;
            }
            ResourceInfo resourceInfo9 = resourceInfo4;
            if ((i & 32) != 0) {
                resourceInfo5 = themeInfo.likeTxtColor;
            }
            ResourceInfo resourceInfo10 = resourceInfo5;
            if ((i & 64) != 0) {
                str2 = themeInfo.linkUrl;
            }
            return themeInfo.copy(str, resourceInfo6, resourceInfo7, resourceInfo8, resourceInfo9, resourceInfo10, str2);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getMatchedTopicId() {
            return this.matchedTopicId;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final ResourceInfo getFeedLinkImg() {
            return this.feedLinkImg;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final ResourceInfo getDetailLinkImg() {
            return this.detailLinkImg;
        }

        @Nullable
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final ResourceInfo getSpLikeImg() {
            return this.spLikeImg;
        }

        @Nullable
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final ResourceInfo getBigSpLikeImg() {
            return this.bigSpLikeImg;
        }

        @Nullable
        /* JADX INFO: renamed from: component6, reason: from getter */
        public final ResourceInfo getLikeTxtColor() {
            return this.likeTxtColor;
        }

        @Nullable
        /* JADX INFO: renamed from: component7, reason: from getter */
        public final String getLinkUrl() {
            return this.linkUrl;
        }

        @NotNull
        public final ThemeInfo copy(@Nullable String matchedTopicId, @Nullable ResourceInfo feedLinkImg, @Nullable ResourceInfo detailLinkImg, @Nullable ResourceInfo spLikeImg, @Nullable ResourceInfo bigSpLikeImg, @Nullable ResourceInfo likeTxtColor, @Nullable String linkUrl) {
            return new ThemeInfo(matchedTopicId, feedLinkImg, detailLinkImg, spLikeImg, bigSpLikeImg, likeTxtColor, linkUrl);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ThemeInfo)) {
                return false;
            }
            ThemeInfo themeInfo = (ThemeInfo) other;
            return Intrinsics.areEqual(this.matchedTopicId, themeInfo.matchedTopicId) && Intrinsics.areEqual(this.feedLinkImg, themeInfo.feedLinkImg) && Intrinsics.areEqual(this.detailLinkImg, themeInfo.detailLinkImg) && Intrinsics.areEqual(this.spLikeImg, themeInfo.spLikeImg) && Intrinsics.areEqual(this.bigSpLikeImg, themeInfo.bigSpLikeImg) && Intrinsics.areEqual(this.likeTxtColor, themeInfo.likeTxtColor) && Intrinsics.areEqual(this.linkUrl, themeInfo.linkUrl);
        }

        public int hashCode() {
            String str = this.matchedTopicId;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            ResourceInfo resourceInfo = this.feedLinkImg;
            int iHashCode2 = (iHashCode + (resourceInfo == null ? 0 : resourceInfo.hashCode())) * 31;
            ResourceInfo resourceInfo2 = this.detailLinkImg;
            int iHashCode3 = (iHashCode2 + (resourceInfo2 == null ? 0 : resourceInfo2.hashCode())) * 31;
            ResourceInfo resourceInfo3 = this.spLikeImg;
            int iHashCode4 = (iHashCode3 + (resourceInfo3 == null ? 0 : resourceInfo3.hashCode())) * 31;
            ResourceInfo resourceInfo4 = this.bigSpLikeImg;
            int iHashCode5 = (iHashCode4 + (resourceInfo4 == null ? 0 : resourceInfo4.hashCode())) * 31;
            ResourceInfo resourceInfo5 = this.likeTxtColor;
            int iHashCode6 = (iHashCode5 + (resourceInfo5 == null ? 0 : resourceInfo5.hashCode())) * 31;
            String str2 = this.linkUrl;
            return iHashCode6 + (str2 != null ? str2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "ThemeInfo(matchedTopicId=" + this.matchedTopicId + ", feedLinkImg=" + this.feedLinkImg + ", detailLinkImg=" + this.detailLinkImg + ", spLikeImg=" + this.spLikeImg + ", bigSpLikeImg=" + this.bigSpLikeImg + ", likeTxtColor=" + this.likeTxtColor + ", linkUrl=" + this.linkUrl + DinamicTokenizer.TokenRPR;
        }

        public ThemeInfo(@Nullable String str, @Nullable ResourceInfo resourceInfo, @Nullable ResourceInfo resourceInfo2, @Nullable ResourceInfo resourceInfo3, @Nullable ResourceInfo resourceInfo4, @Nullable ResourceInfo resourceInfo5, @Nullable String str2) {
            this.matchedTopicId = str;
            this.feedLinkImg = resourceInfo;
            this.detailLinkImg = resourceInfo2;
            this.spLikeImg = resourceInfo3;
            this.bigSpLikeImg = resourceInfo4;
            this.likeTxtColor = resourceInfo5;
            this.linkUrl = str2;
        }

        @Nullable
        public final String getMatchedTopicId() {
            return this.matchedTopicId;
        }

        @Nullable
        public final ResourceInfo getFeedLinkImg() {
            return this.feedLinkImg;
        }

        @Nullable
        public final ResourceInfo getDetailLinkImg() {
            return this.detailLinkImg;
        }

        @Nullable
        public final ResourceInfo getSpLikeImg() {
            return this.spLikeImg;
        }

        @Nullable
        public final ResourceInfo getBigSpLikeImg() {
            return this.bigSpLikeImg;
        }

        @Nullable
        public final ResourceInfo getLikeTxtColor() {
            return this.likeTxtColor;
        }

        @Nullable
        public final String getLinkUrl() {
            return this.linkUrl;
        }
    }

    /* JADX INFO: compiled from: PostInfo.kt */
    @Keep
    @Metadata(m86442d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0005J\u000b\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\u000b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u0013"}, m86443d2 = {"Lcom/tmall/campus/ui/bean/PostInfo$ResourceInfo;", "Ljava/io/Serializable;", "url", "", "hex", "(Ljava/lang/String;Ljava/lang/String;)V", "getHex", "()Ljava/lang/String;", "getUrl", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", AtomString.ATOM_toString, "campus_ui_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final /* data */ class ResourceInfo implements Serializable {

        @Nullable
        private final String hex;

        @Nullable
        private final String url;

        public static /* synthetic */ ResourceInfo copy$default(ResourceInfo resourceInfo, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = resourceInfo.url;
            }
            if ((i & 2) != 0) {
                str2 = resourceInfo.hex;
            }
            return resourceInfo.copy(str, str2);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getUrl() {
            return this.url;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getHex() {
            return this.hex;
        }

        @NotNull
        public final ResourceInfo copy(@Nullable String url, @Nullable String hex) {
            return new ResourceInfo(url, hex);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ResourceInfo)) {
                return false;
            }
            ResourceInfo resourceInfo = (ResourceInfo) other;
            return Intrinsics.areEqual(this.url, resourceInfo.url) && Intrinsics.areEqual(this.hex, resourceInfo.hex);
        }

        public int hashCode() {
            String str = this.url;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.hex;
            return iHashCode + (str2 != null ? str2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "ResourceInfo(url=" + this.url + ", hex=" + this.hex + DinamicTokenizer.TokenRPR;
        }

        public ResourceInfo(@Nullable String str, @Nullable String str2) {
            this.url = str;
            this.hex = str2;
        }

        @Nullable
        public final String getUrl() {
            return this.url;
        }

        @Nullable
        public final String getHex() {
            return this.hex;
        }
    }

    /* JADX INFO: compiled from: PostInfo.kt */
    @Keep
    @Metadata(m86442d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\bJ\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003JE\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\n¨\u0006\u001c"}, m86443d2 = {"Lcom/tmall/campus/ui/bean/PostInfo$AIPhotoStyle;", "Ljava/io/Serializable;", "id", "", "title", "subTitle", "backgroundImage", "backgroundGif", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getBackgroundGif", "()Ljava/lang/String;", "getBackgroundImage", "getId", "getSubTitle", "getTitle", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "", "hashCode", "", AtomString.ATOM_toString, "campus_ui_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final /* data */ class AIPhotoStyle implements Serializable {

        @Nullable
        private final String backgroundGif;

        @Nullable
        private final String backgroundImage;

        @Nullable
        private final String id;

        @Nullable
        private final String subTitle;

        @Nullable
        private final String title;

        public static /* synthetic */ AIPhotoStyle copy$default(AIPhotoStyle aIPhotoStyle, String str, String str2, String str3, String str4, String str5, int i, Object obj) {
            if ((i & 1) != 0) {
                str = aIPhotoStyle.id;
            }
            if ((i & 2) != 0) {
                str2 = aIPhotoStyle.title;
            }
            String str6 = str2;
            if ((i & 4) != 0) {
                str3 = aIPhotoStyle.subTitle;
            }
            String str7 = str3;
            if ((i & 8) != 0) {
                str4 = aIPhotoStyle.backgroundImage;
            }
            String str8 = str4;
            if ((i & 16) != 0) {
                str5 = aIPhotoStyle.backgroundGif;
            }
            return aIPhotoStyle.copy(str, str6, str7, str8, str5);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getId() {
            return this.id;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getSubTitle() {
            return this.subTitle;
        }

        @Nullable
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getBackgroundImage() {
            return this.backgroundImage;
        }

        @Nullable
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getBackgroundGif() {
            return this.backgroundGif;
        }

        @NotNull
        public final AIPhotoStyle copy(@Nullable String id, @Nullable String title, @Nullable String subTitle, @Nullable String backgroundImage, @Nullable String backgroundGif) {
            return new AIPhotoStyle(id, title, subTitle, backgroundImage, backgroundGif);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AIPhotoStyle)) {
                return false;
            }
            AIPhotoStyle aIPhotoStyle = (AIPhotoStyle) other;
            return Intrinsics.areEqual(this.id, aIPhotoStyle.id) && Intrinsics.areEqual(this.title, aIPhotoStyle.title) && Intrinsics.areEqual(this.subTitle, aIPhotoStyle.subTitle) && Intrinsics.areEqual(this.backgroundImage, aIPhotoStyle.backgroundImage) && Intrinsics.areEqual(this.backgroundGif, aIPhotoStyle.backgroundGif);
        }

        public int hashCode() {
            String str = this.id;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.title;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.subTitle;
            int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.backgroundImage;
            int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
            String str5 = this.backgroundGif;
            return iHashCode4 + (str5 != null ? str5.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "AIPhotoStyle(id=" + this.id + ", title=" + this.title + ", subTitle=" + this.subTitle + ", backgroundImage=" + this.backgroundImage + ", backgroundGif=" + this.backgroundGif + DinamicTokenizer.TokenRPR;
        }

        public AIPhotoStyle(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5) {
            this.id = str;
            this.title = str2;
            this.subTitle = str3;
            this.backgroundImage = str4;
            this.backgroundGif = str5;
        }

        @Nullable
        public final String getId() {
            return this.id;
        }

        @Nullable
        public final String getTitle() {
            return this.title;
        }

        @Nullable
        public final String getSubTitle() {
            return this.subTitle;
        }

        @Nullable
        public final String getBackgroundImage() {
            return this.backgroundImage;
        }

        @Nullable
        public final String getBackgroundGif() {
            return this.backgroundGif;
        }
    }

    /* JADX INFO: compiled from: PostInfo.kt */
    @Keep
    @Metadata(m86442d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0010!\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b:\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001BÑ\u0001\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u0012\u0010\u0010\u0011\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0000\u0018\u00010\u0012\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0003\u0012\u0010\u0010\u0016\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0018\u0018\u00010\u0017\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u001a\u0012\u0010\b\u0002\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u001c\u0018\u00010\u0017¢\u0006\u0002\u0010\u001dJ\u000b\u0010B\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010C\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010D\u001a\u0004\u0018\u00010\bHÆ\u0003J\u0010\u0010E\u001a\u0004\u0018\u00010\u0010HÆ\u0003¢\u0006\u0002\u0010'J\u0013\u0010F\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0000\u0018\u00010\u0012HÆ\u0003J\u000b\u0010G\u001a\u0004\u0018\u00010\u0014HÆ\u0003J\u000b\u0010H\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0013\u0010I\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0018\u0018\u00010\u0017HÆ\u0003J\u000b\u0010J\u001a\u0004\u0018\u00010\u001aHÆ\u0003J\u0011\u0010K\u001a\n\u0012\u0004\u0012\u00020\u001c\u0018\u00010\u0017HÆ\u0003J\u000b\u0010L\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010M\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010N\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010O\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010P\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010Q\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010R\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010S\u001a\u0004\u0018\u00010\u0003HÆ\u0003Jü\u0001\u0010T\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00102\u0012\b\u0002\u0010\u0011\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0000\u0018\u00010\u00122\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00142\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00032\u0012\b\u0002\u0010\u0016\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0018\u0018\u00010\u00172\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\u0010\b\u0002\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u001c\u0018\u00010\u0017HÆ\u0001¢\u0006\u0002\u0010UJ\u0013\u0010V\u001a\u00020W2\b\u0010X\u001a\u0004\u0018\u00010YHÖ\u0003J\t\u0010Z\u001a\u00020\u0010HÖ\u0001J\t\u0010[\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0019\u001a\u0004\u0018\u00010\u001a¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R$\u0010\u0011\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0000\u0018\u00010\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\u001e\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0086\u000e¢\u0006\u0010\n\u0002\u0010*\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b+\u0010!R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b,\u0010!R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b-\u0010!R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010!\"\u0004\b.\u0010/R\u001c\u0010\n\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010!\"\u0004\b0\u0010/R$\u0010\u0016\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0018\u0018\u00010\u0017X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b1\u0010#\"\u0004\b2\u0010%R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b3\u0010!\"\u0004\b4\u0010/R\"\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u001c\u0018\u00010\u0017X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b5\u0010#\"\u0004\b6\u0010%R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b7\u0010!R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b8\u00109\"\u0004\b:\u0010;R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b<\u0010!\"\u0004\b=\u0010/R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b>\u0010!R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b?\u0010@R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\bA\u0010@¨\u0006\\"}, m86443d2 = {"Lcom/tmall/campus/ui/bean/PostInfo$Comment;", "Ljava/io/Serializable;", "id", "", "content", "commentTime", "isOneself", "user", "Lcom/tmall/campus/ui/bean/PostUserInfo;", "byAI", "isPraise", "praiseCount", "parentId", "refId", "refUser", "childCommentCount", "", "childComment", "", "pointTransferRecord", "Lcom/tmall/campus/ui/bean/PostInfo$FlowerInfo;", "mediaType", "mediaList", "", "Lcom/tmall/campus/ui/bean/PostInfo$MediaInfo;", "audioMediaInfo", "Lcom/tmall/campus/ui/bean/PostInfo$AudioMediaInfo;", "mentionList", "Lcom/tmall/campus/ui/bean/MentionUser;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/tmall/campus/ui/bean/PostUserInfo;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/tmall/campus/ui/bean/PostUserInfo;Ljava/lang/Integer;Ljava/util/List;Lcom/tmall/campus/ui/bean/PostInfo$FlowerInfo;Ljava/lang/String;Ljava/util/List;Lcom/tmall/campus/ui/bean/PostInfo$AudioMediaInfo;Ljava/util/List;)V", "getAudioMediaInfo", "()Lcom/tmall/campus/ui/bean/PostInfo$AudioMediaInfo;", "getByAI", "()Ljava/lang/String;", "getChildComment", "()Ljava/util/List;", "setChildComment", "(Ljava/util/List;)V", "getChildCommentCount", "()Ljava/lang/Integer;", "setChildCommentCount", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getCommentTime", "getContent", "getId", "setOneself", "(Ljava/lang/String;)V", "setPraise", "getMediaList", "setMediaList", "getMediaType", "setMediaType", "getMentionList", "setMentionList", "getParentId", "getPointTransferRecord", "()Lcom/tmall/campus/ui/bean/PostInfo$FlowerInfo;", "setPointTransferRecord", "(Lcom/tmall/campus/ui/bean/PostInfo$FlowerInfo;)V", "getPraiseCount", "setPraiseCount", "getRefId", "getRefUser", "()Lcom/tmall/campus/ui/bean/PostUserInfo;", "getUser", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/tmall/campus/ui/bean/PostUserInfo;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/tmall/campus/ui/bean/PostUserInfo;Ljava/lang/Integer;Ljava/util/List;Lcom/tmall/campus/ui/bean/PostInfo$FlowerInfo;Ljava/lang/String;Ljava/util/List;Lcom/tmall/campus/ui/bean/PostInfo$AudioMediaInfo;Ljava/util/List;)Lcom/tmall/campus/ui/bean/PostInfo$Comment;", "equals", "", "other", "", "hashCode", AtomString.ATOM_toString, "campus_ui_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final /* data */ class Comment implements Serializable {

        @Nullable
        private final AudioMediaInfo audioMediaInfo;

        @Nullable
        private final String byAI;

        @Nullable
        private List<Comment> childComment;

        @Nullable
        private Integer childCommentCount;

        @Nullable
        private final String commentTime;

        @Nullable
        private final String content;

        @Nullable
        private final String id;

        @Nullable
        private String isOneself;

        @Nullable
        private String isPraise;

        @Nullable
        private List<MediaInfo> mediaList;

        @Nullable
        private String mediaType;

        @Nullable
        private List<MentionUser> mentionList;

        @Nullable
        private final String parentId;

        @Nullable
        private FlowerInfo pointTransferRecord;

        @Nullable
        private String praiseCount;

        @Nullable
        private final String refId;

        @Nullable
        private final PostUserInfo refUser;

        @Nullable
        private final PostUserInfo user;

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getId() {
            return this.id;
        }

        @Nullable
        /* JADX INFO: renamed from: component10, reason: from getter */
        public final String getRefId() {
            return this.refId;
        }

        @Nullable
        /* JADX INFO: renamed from: component11, reason: from getter */
        public final PostUserInfo getRefUser() {
            return this.refUser;
        }

        @Nullable
        /* JADX INFO: renamed from: component12, reason: from getter */
        public final Integer getChildCommentCount() {
            return this.childCommentCount;
        }

        @Nullable
        public final List<Comment> component13() {
            return this.childComment;
        }

        @Nullable
        /* JADX INFO: renamed from: component14, reason: from getter */
        public final FlowerInfo getPointTransferRecord() {
            return this.pointTransferRecord;
        }

        @Nullable
        /* JADX INFO: renamed from: component15, reason: from getter */
        public final String getMediaType() {
            return this.mediaType;
        }

        @Nullable
        public final List<MediaInfo> component16() {
            return this.mediaList;
        }

        @Nullable
        /* JADX INFO: renamed from: component17, reason: from getter */
        public final AudioMediaInfo getAudioMediaInfo() {
            return this.audioMediaInfo;
        }

        @Nullable
        public final List<MentionUser> component18() {
            return this.mentionList;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getContent() {
            return this.content;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getCommentTime() {
            return this.commentTime;
        }

        @Nullable
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getIsOneself() {
            return this.isOneself;
        }

        @Nullable
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final PostUserInfo getUser() {
            return this.user;
        }

        @Nullable
        /* JADX INFO: renamed from: component6, reason: from getter */
        public final String getByAI() {
            return this.byAI;
        }

        @Nullable
        /* JADX INFO: renamed from: component7, reason: from getter */
        public final String getIsPraise() {
            return this.isPraise;
        }

        @Nullable
        /* JADX INFO: renamed from: component8, reason: from getter */
        public final String getPraiseCount() {
            return this.praiseCount;
        }

        @Nullable
        /* JADX INFO: renamed from: component9, reason: from getter */
        public final String getParentId() {
            return this.parentId;
        }

        @NotNull
        public final Comment copy(@Nullable String id, @Nullable String content, @Nullable String commentTime, @Nullable String isOneself, @Nullable PostUserInfo user, @Nullable String byAI, @Nullable String isPraise, @Nullable String praiseCount, @Nullable String parentId, @Nullable String refId, @Nullable PostUserInfo refUser, @Nullable Integer childCommentCount, @Nullable List<Comment> childComment, @Nullable FlowerInfo pointTransferRecord, @Nullable String mediaType, @Nullable List<MediaInfo> mediaList, @Nullable AudioMediaInfo audioMediaInfo, @Nullable List<MentionUser> mentionList) {
            return new Comment(id, content, commentTime, isOneself, user, byAI, isPraise, praiseCount, parentId, refId, refUser, childCommentCount, childComment, pointTransferRecord, mediaType, mediaList, audioMediaInfo, mentionList);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Comment)) {
                return false;
            }
            Comment comment = (Comment) other;
            return Intrinsics.areEqual(this.id, comment.id) && Intrinsics.areEqual(this.content, comment.content) && Intrinsics.areEqual(this.commentTime, comment.commentTime) && Intrinsics.areEqual(this.isOneself, comment.isOneself) && Intrinsics.areEqual(this.user, comment.user) && Intrinsics.areEqual(this.byAI, comment.byAI) && Intrinsics.areEqual(this.isPraise, comment.isPraise) && Intrinsics.areEqual(this.praiseCount, comment.praiseCount) && Intrinsics.areEqual(this.parentId, comment.parentId) && Intrinsics.areEqual(this.refId, comment.refId) && Intrinsics.areEqual(this.refUser, comment.refUser) && Intrinsics.areEqual(this.childCommentCount, comment.childCommentCount) && Intrinsics.areEqual(this.childComment, comment.childComment) && Intrinsics.areEqual(this.pointTransferRecord, comment.pointTransferRecord) && Intrinsics.areEqual(this.mediaType, comment.mediaType) && Intrinsics.areEqual(this.mediaList, comment.mediaList) && Intrinsics.areEqual(this.audioMediaInfo, comment.audioMediaInfo) && Intrinsics.areEqual(this.mentionList, comment.mentionList);
        }

        public int hashCode() {
            String str = this.id;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.content;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.commentTime;
            int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.isOneself;
            int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
            PostUserInfo postUserInfo = this.user;
            int iHashCode5 = (iHashCode4 + (postUserInfo == null ? 0 : postUserInfo.hashCode())) * 31;
            String str5 = this.byAI;
            int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
            String str6 = this.isPraise;
            int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
            String str7 = this.praiseCount;
            int iHashCode8 = (iHashCode7 + (str7 == null ? 0 : str7.hashCode())) * 31;
            String str8 = this.parentId;
            int iHashCode9 = (iHashCode8 + (str8 == null ? 0 : str8.hashCode())) * 31;
            String str9 = this.refId;
            int iHashCode10 = (iHashCode9 + (str9 == null ? 0 : str9.hashCode())) * 31;
            PostUserInfo postUserInfo2 = this.refUser;
            int iHashCode11 = (iHashCode10 + (postUserInfo2 == null ? 0 : postUserInfo2.hashCode())) * 31;
            Integer num = this.childCommentCount;
            int iHashCode12 = (iHashCode11 + (num == null ? 0 : num.hashCode())) * 31;
            List<Comment> list = this.childComment;
            int iHashCode13 = (iHashCode12 + (list == null ? 0 : list.hashCode())) * 31;
            FlowerInfo flowerInfo = this.pointTransferRecord;
            int iHashCode14 = (iHashCode13 + (flowerInfo == null ? 0 : flowerInfo.hashCode())) * 31;
            String str10 = this.mediaType;
            int iHashCode15 = (iHashCode14 + (str10 == null ? 0 : str10.hashCode())) * 31;
            List<MediaInfo> list2 = this.mediaList;
            int iHashCode16 = (iHashCode15 + (list2 == null ? 0 : list2.hashCode())) * 31;
            AudioMediaInfo audioMediaInfo = this.audioMediaInfo;
            int iHashCode17 = (iHashCode16 + (audioMediaInfo == null ? 0 : audioMediaInfo.hashCode())) * 31;
            List<MentionUser> list3 = this.mentionList;
            return iHashCode17 + (list3 != null ? list3.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Comment(id=" + this.id + ", content=" + this.content + ", commentTime=" + this.commentTime + ", isOneself=" + this.isOneself + ", user=" + this.user + ", byAI=" + this.byAI + ", isPraise=" + this.isPraise + ", praiseCount=" + this.praiseCount + ", parentId=" + this.parentId + ", refId=" + this.refId + ", refUser=" + this.refUser + ", childCommentCount=" + this.childCommentCount + ", childComment=" + this.childComment + ", pointTransferRecord=" + this.pointTransferRecord + ", mediaType=" + this.mediaType + ", mediaList=" + this.mediaList + ", audioMediaInfo=" + this.audioMediaInfo + ", mentionList=" + this.mentionList + DinamicTokenizer.TokenRPR;
        }

        public Comment(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable PostUserInfo postUserInfo, @Nullable String str5, @Nullable String str6, @Nullable String str7, @Nullable String str8, @Nullable String str9, @Nullable PostUserInfo postUserInfo2, @Nullable Integer num, @Nullable List<Comment> list, @Nullable FlowerInfo flowerInfo, @Nullable String str10, @Nullable List<MediaInfo> list2, @Nullable AudioMediaInfo audioMediaInfo, @Nullable List<MentionUser> list3) {
            this.id = str;
            this.content = str2;
            this.commentTime = str3;
            this.isOneself = str4;
            this.user = postUserInfo;
            this.byAI = str5;
            this.isPraise = str6;
            this.praiseCount = str7;
            this.parentId = str8;
            this.refId = str9;
            this.refUser = postUserInfo2;
            this.childCommentCount = num;
            this.childComment = list;
            this.pointTransferRecord = flowerInfo;
            this.mediaType = str10;
            this.mediaList = list2;
            this.audioMediaInfo = audioMediaInfo;
            this.mentionList = list3;
        }

        public /* synthetic */ Comment(String str, String str2, String str3, String str4, PostUserInfo postUserInfo, String str5, String str6, String str7, String str8, String str9, PostUserInfo postUserInfo2, Integer num, List list, FlowerInfo flowerInfo, String str10, List list2, AudioMediaInfo audioMediaInfo, List list3, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, str3, str4, postUserInfo, str5, str6, str7, str8, str9, postUserInfo2, num, list, flowerInfo, str10, list2, audioMediaInfo, (i & 131072) != 0 ? null : list3);
        }

        @Nullable
        public final String getId() {
            return this.id;
        }

        @Nullable
        public final String getContent() {
            return this.content;
        }

        @Nullable
        public final String getCommentTime() {
            return this.commentTime;
        }

        @Nullable
        public final String isOneself() {
            return this.isOneself;
        }

        public final void setOneself(@Nullable String str) {
            this.isOneself = str;
        }

        @Nullable
        public final PostUserInfo getUser() {
            return this.user;
        }

        @Nullable
        public final String getByAI() {
            return this.byAI;
        }

        @Nullable
        public final String isPraise() {
            return this.isPraise;
        }

        public final void setPraise(@Nullable String str) {
            this.isPraise = str;
        }

        @Nullable
        public final String getPraiseCount() {
            return this.praiseCount;
        }

        public final void setPraiseCount(@Nullable String str) {
            this.praiseCount = str;
        }

        @Nullable
        public final String getParentId() {
            return this.parentId;
        }

        @Nullable
        public final String getRefId() {
            return this.refId;
        }

        @Nullable
        public final PostUserInfo getRefUser() {
            return this.refUser;
        }

        @Nullable
        public final Integer getChildCommentCount() {
            return this.childCommentCount;
        }

        public final void setChildCommentCount(@Nullable Integer num) {
            this.childCommentCount = num;
        }

        @Nullable
        public final List<Comment> getChildComment() {
            return this.childComment;
        }

        public final void setChildComment(@Nullable List<Comment> list) {
            this.childComment = list;
        }

        @Nullable
        public final FlowerInfo getPointTransferRecord() {
            return this.pointTransferRecord;
        }

        public final void setPointTransferRecord(@Nullable FlowerInfo flowerInfo) {
            this.pointTransferRecord = flowerInfo;
        }

        @Nullable
        public final String getMediaType() {
            return this.mediaType;
        }

        public final void setMediaType(@Nullable String str) {
            this.mediaType = str;
        }

        @Nullable
        public final List<MediaInfo> getMediaList() {
            return this.mediaList;
        }

        public final void setMediaList(@Nullable List<MediaInfo> list) {
            this.mediaList = list;
        }

        @Nullable
        public final AudioMediaInfo getAudioMediaInfo() {
            return this.audioMediaInfo;
        }

        @Nullable
        public final List<MentionUser> getMentionList() {
            return this.mentionList;
        }

        public final void setMentionList(@Nullable List<MentionUser> list) {
            this.mentionList = list;
        }
    }

    /* JADX INFO: compiled from: PostInfo.kt */
    @Keep
    @Metadata(m86442d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0005J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0007\"\u0004\b\u000b\u0010\t¨\u0006\u0016"}, m86443d2 = {"Lcom/tmall/campus/ui/bean/PostInfo$FlowerInfo;", "Ljava/io/Serializable;", "totalGivePoint", "", "totalGiverCount", "(Ljava/lang/String;Ljava/lang/String;)V", "getTotalGivePoint", "()Ljava/lang/String;", "setTotalGivePoint", "(Ljava/lang/String;)V", "getTotalGiverCount", "setTotalGiverCount", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", AtomString.ATOM_toString, "campus_ui_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final /* data */ class FlowerInfo implements Serializable {

        @Nullable
        private String totalGivePoint;

        @Nullable
        private String totalGiverCount;

        public static /* synthetic */ FlowerInfo copy$default(FlowerInfo flowerInfo, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = flowerInfo.totalGivePoint;
            }
            if ((i & 2) != 0) {
                str2 = flowerInfo.totalGiverCount;
            }
            return flowerInfo.copy(str, str2);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getTotalGivePoint() {
            return this.totalGivePoint;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getTotalGiverCount() {
            return this.totalGiverCount;
        }

        @NotNull
        public final FlowerInfo copy(@Nullable String totalGivePoint, @Nullable String totalGiverCount) {
            return new FlowerInfo(totalGivePoint, totalGiverCount);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof FlowerInfo)) {
                return false;
            }
            FlowerInfo flowerInfo = (FlowerInfo) other;
            return Intrinsics.areEqual(this.totalGivePoint, flowerInfo.totalGivePoint) && Intrinsics.areEqual(this.totalGiverCount, flowerInfo.totalGiverCount);
        }

        public int hashCode() {
            String str = this.totalGivePoint;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.totalGiverCount;
            return iHashCode + (str2 != null ? str2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "FlowerInfo(totalGivePoint=" + this.totalGivePoint + ", totalGiverCount=" + this.totalGiverCount + DinamicTokenizer.TokenRPR;
        }

        public FlowerInfo(@Nullable String str, @Nullable String str2) {
            this.totalGivePoint = str;
            this.totalGiverCount = str2;
        }

        @Nullable
        public final String getTotalGivePoint() {
            return this.totalGivePoint;
        }

        public final void setTotalGivePoint(@Nullable String str) {
            this.totalGivePoint = str;
        }

        @Nullable
        public final String getTotalGiverCount() {
            return this.totalGiverCount;
        }

        public final void setTotalGiverCount(@Nullable String str) {
            this.totalGiverCount = str;
        }
    }

    /* JADX INFO: compiled from: PostInfo.kt */
    @Keep
    @Metadata(m86442d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u001b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B_\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\rJ\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010!\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0002\u0010\u0015J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003Jz\u0010#\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010$J\u0013\u0010%\u001a\u00020\u000b2\b\u0010&\u001a\u0004\u0018\u00010'HÖ\u0003J\t\u0010(\u001a\u00020)HÖ\u0001J\t\u0010*\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000fR\u0015\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u000fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u000fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u000f¨\u0006+"}, m86443d2 = {"Lcom/tmall/campus/ui/bean/PostInfo$TopicTag;", "Ljava/io/Serializable;", "topicId", "", "topicName", XStateConstants.KEY_PV, "uv", "createTime", "startIndex", "length", "topicDeletable", "", "actType", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;)V", "getActType", "()Ljava/lang/String;", "getCreateTime", "getLength", "getPv", "getStartIndex", "getTopicDeletable", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getTopicId", "getTopicName", "getUv", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;)Lcom/tmall/campus/ui/bean/PostInfo$TopicTag;", "equals", "other", "", "hashCode", "", AtomString.ATOM_toString, "campus_ui_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final /* data */ class TopicTag implements Serializable {

        @Nullable
        private final String actType;

        @Nullable
        private final String createTime;

        @Nullable
        private final String length;

        @Nullable
        private final String pv;

        @Nullable
        private final String startIndex;

        @Nullable
        private final Boolean topicDeletable;

        @Nullable
        private final String topicId;

        @Nullable
        private final String topicName;

        @Nullable
        private final String uv;

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getTopicId() {
            return this.topicId;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getTopicName() {
            return this.topicName;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getPv() {
            return this.pv;
        }

        @Nullable
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getUv() {
            return this.uv;
        }

        @Nullable
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getCreateTime() {
            return this.createTime;
        }

        @Nullable
        /* JADX INFO: renamed from: component6, reason: from getter */
        public final String getStartIndex() {
            return this.startIndex;
        }

        @Nullable
        /* JADX INFO: renamed from: component7, reason: from getter */
        public final String getLength() {
            return this.length;
        }

        @Nullable
        /* JADX INFO: renamed from: component8, reason: from getter */
        public final Boolean getTopicDeletable() {
            return this.topicDeletable;
        }

        @Nullable
        /* JADX INFO: renamed from: component9, reason: from getter */
        public final String getActType() {
            return this.actType;
        }

        @NotNull
        public final TopicTag copy(@Nullable String topicId, @Nullable String topicName, @Nullable String pv, @Nullable String uv, @Nullable String createTime, @Nullable String startIndex, @Nullable String length, @Nullable Boolean topicDeletable, @Nullable String actType) {
            return new TopicTag(topicId, topicName, pv, uv, createTime, startIndex, length, topicDeletable, actType);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TopicTag)) {
                return false;
            }
            TopicTag topicTag = (TopicTag) other;
            return Intrinsics.areEqual(this.topicId, topicTag.topicId) && Intrinsics.areEqual(this.topicName, topicTag.topicName) && Intrinsics.areEqual(this.pv, topicTag.pv) && Intrinsics.areEqual(this.uv, topicTag.uv) && Intrinsics.areEqual(this.createTime, topicTag.createTime) && Intrinsics.areEqual(this.startIndex, topicTag.startIndex) && Intrinsics.areEqual(this.length, topicTag.length) && Intrinsics.areEqual(this.topicDeletable, topicTag.topicDeletable) && Intrinsics.areEqual(this.actType, topicTag.actType);
        }

        public int hashCode() {
            String str = this.topicId;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.topicName;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.pv;
            int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.uv;
            int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
            String str5 = this.createTime;
            int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
            String str6 = this.startIndex;
            int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
            String str7 = this.length;
            int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
            Boolean bool = this.topicDeletable;
            int iHashCode8 = (iHashCode7 + (bool == null ? 0 : bool.hashCode())) * 31;
            String str8 = this.actType;
            return iHashCode8 + (str8 != null ? str8.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "TopicTag(topicId=" + this.topicId + ", topicName=" + this.topicName + ", pv=" + this.pv + ", uv=" + this.uv + ", createTime=" + this.createTime + ", startIndex=" + this.startIndex + ", length=" + this.length + ", topicDeletable=" + this.topicDeletable + ", actType=" + this.actType + DinamicTokenizer.TokenRPR;
        }

        public TopicTag(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7, @Nullable Boolean bool, @Nullable String str8) {
            this.topicId = str;
            this.topicName = str2;
            this.pv = str3;
            this.uv = str4;
            this.createTime = str5;
            this.startIndex = str6;
            this.length = str7;
            this.topicDeletable = bool;
            this.actType = str8;
        }

        @Nullable
        public final String getTopicId() {
            return this.topicId;
        }

        @Nullable
        public final String getTopicName() {
            return this.topicName;
        }

        @Nullable
        public final String getPv() {
            return this.pv;
        }

        @Nullable
        public final String getUv() {
            return this.uv;
        }

        @Nullable
        public final String getCreateTime() {
            return this.createTime;
        }

        @Nullable
        public final String getStartIndex() {
            return this.startIndex;
        }

        @Nullable
        public final String getLength() {
            return this.length;
        }

        @Nullable
        public final Boolean getTopicDeletable() {
            return this.topicDeletable;
        }

        @Nullable
        public final String getActType() {
            return this.actType;
        }
    }

    /* JADX INFO: compiled from: PostInfo.kt */
    @Keep
    @Metadata(m86442d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\bJ\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003JE\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\n¨\u0006\u001c"}, m86443d2 = {"Lcom/tmall/campus/ui/bean/PostInfo$LinkTag;", "Ljava/io/Serializable;", "length", "", "linkTitle", "startIndex", "link", "linkType", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getLength", "()Ljava/lang/String;", "getLink", "getLinkTitle", "getLinkType", "getStartIndex", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "", "hashCode", "", AtomString.ATOM_toString, "campus_ui_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final /* data */ class LinkTag implements Serializable {

        @Nullable
        private final String length;

        @Nullable
        private final String link;

        @Nullable
        private final String linkTitle;

        @Nullable
        private final String linkType;

        @Nullable
        private final String startIndex;

        public static /* synthetic */ LinkTag copy$default(LinkTag linkTag, String str, String str2, String str3, String str4, String str5, int i, Object obj) {
            if ((i & 1) != 0) {
                str = linkTag.length;
            }
            if ((i & 2) != 0) {
                str2 = linkTag.linkTitle;
            }
            String str6 = str2;
            if ((i & 4) != 0) {
                str3 = linkTag.startIndex;
            }
            String str7 = str3;
            if ((i & 8) != 0) {
                str4 = linkTag.link;
            }
            String str8 = str4;
            if ((i & 16) != 0) {
                str5 = linkTag.linkType;
            }
            return linkTag.copy(str, str6, str7, str8, str5);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getLength() {
            return this.length;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getLinkTitle() {
            return this.linkTitle;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getStartIndex() {
            return this.startIndex;
        }

        @Nullable
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getLink() {
            return this.link;
        }

        @Nullable
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getLinkType() {
            return this.linkType;
        }

        @NotNull
        public final LinkTag copy(@Nullable String length, @Nullable String linkTitle, @Nullable String startIndex, @Nullable String link, @Nullable String linkType) {
            return new LinkTag(length, linkTitle, startIndex, link, linkType);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof LinkTag)) {
                return false;
            }
            LinkTag linkTag = (LinkTag) other;
            return Intrinsics.areEqual(this.length, linkTag.length) && Intrinsics.areEqual(this.linkTitle, linkTag.linkTitle) && Intrinsics.areEqual(this.startIndex, linkTag.startIndex) && Intrinsics.areEqual(this.link, linkTag.link) && Intrinsics.areEqual(this.linkType, linkTag.linkType);
        }

        public int hashCode() {
            String str = this.length;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.linkTitle;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.startIndex;
            int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.link;
            int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
            String str5 = this.linkType;
            return iHashCode4 + (str5 != null ? str5.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "LinkTag(length=" + this.length + ", linkTitle=" + this.linkTitle + ", startIndex=" + this.startIndex + ", link=" + this.link + ", linkType=" + this.linkType + DinamicTokenizer.TokenRPR;
        }

        public LinkTag(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5) {
            this.length = str;
            this.linkTitle = str2;
            this.startIndex = str3;
            this.link = str4;
            this.linkType = str5;
        }

        @Nullable
        public final String getLength() {
            return this.length;
        }

        @Nullable
        public final String getLinkTitle() {
            return this.linkTitle;
        }

        @Nullable
        public final String getStartIndex() {
            return this.startIndex;
        }

        @Nullable
        public final String getLink() {
            return this.link;
        }

        @Nullable
        public final String getLinkType() {
            return this.linkType;
        }
    }

    /* JADX INFO: compiled from: PostInfo.kt */
    @Keep
    @Metadata(m86442d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b#\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001Bq\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\u0010\u0010\u000b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\r\u0018\u00010\f\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u000f¢\u0006\u0002\u0010\u0010J\u000b\u0010&\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010'\u001a\u00020\u000fHÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0013\u0010/\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\r\u0018\u00010\fHÆ\u0003J\u0087\u0001\u00100\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\u0012\b\u0002\u0010\u000b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\r\u0018\u00010\f2\b\b\u0002\u0010\u000e\u001a\u00020\u000fHÆ\u0001J\u0013\u00101\u001a\u00020\u000f2\b\u00102\u001a\u0004\u0018\u000103HÖ\u0003J\t\u00104\u001a\u000205HÖ\u0001J\u0006\u00106\u001a\u000207J\t\u00108\u001a\u00020\u0003HÖ\u0001J\b\u00109\u001a\u000207H\u0002R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0012\"\u0004\b\u0014\u0010\u0015R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0012R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0012R\u001a\u0010\u000e\u001a\u00020\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0012R$\u0010\u000b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\r\u0018\u00010\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0012R\u001c\u0010\t\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u0012\"\u0004\b#\u0010\u0015R\u001c\u0010\b\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010\u0012\"\u0004\b%\u0010\u0015¨\u0006:"}, m86443d2 = {"Lcom/tmall/campus/ui/bean/PostInfo$Vote;", "Ljava/io/Serializable;", "voteId", "", "voteTitle", "beginTime", "endTime", "displayResult", "votedUserCount", "votedCount", MUSEvent.ON_ENDED, "voteOptions", "", "Lcom/tmall/campus/ui/bean/PostInfo$VoteOptions;", "optionIsPrefix", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Z)V", "getBeginTime", "()Ljava/lang/String;", "getDisplayResult", "setDisplayResult", "(Ljava/lang/String;)V", "getEndTime", "getEnded", "getOptionIsPrefix", "()Z", "setOptionIsPrefix", "(Z)V", "getVoteId", "getVoteOptions", "()Ljava/util/List;", "setVoteOptions", "(Ljava/util/List;)V", "getVoteTitle", "getVotedCount", "setVotedCount", "getVotedUserCount", "setVotedUserCount", "component1", "component10", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "", "hashCode", "", "prepareVoteOptions", "", AtomString.ATOM_toString, "trimVoteOptions", "campus_ui_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final /* data */ class Vote implements Serializable {

        @Nullable
        private final String beginTime;

        @Nullable
        private String displayResult;

        @Nullable
        private final String endTime;

        @Nullable
        private final String ended;
        private boolean optionIsPrefix;

        @Nullable
        private final String voteId;

        @Nullable
        private List<VoteOptions> voteOptions;

        @Nullable
        private final String voteTitle;

        @Nullable
        private String votedCount;

        @Nullable
        private String votedUserCount;

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getVoteId() {
            return this.voteId;
        }

        /* JADX INFO: renamed from: component10, reason: from getter */
        public final boolean getOptionIsPrefix() {
            return this.optionIsPrefix;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getVoteTitle() {
            return this.voteTitle;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getBeginTime() {
            return this.beginTime;
        }

        @Nullable
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getEndTime() {
            return this.endTime;
        }

        @Nullable
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getDisplayResult() {
            return this.displayResult;
        }

        @Nullable
        /* JADX INFO: renamed from: component6, reason: from getter */
        public final String getVotedUserCount() {
            return this.votedUserCount;
        }

        @Nullable
        /* JADX INFO: renamed from: component7, reason: from getter */
        public final String getVotedCount() {
            return this.votedCount;
        }

        @Nullable
        /* JADX INFO: renamed from: component8, reason: from getter */
        public final String getEnded() {
            return this.ended;
        }

        @Nullable
        public final List<VoteOptions> component9() {
            return this.voteOptions;
        }

        @NotNull
        public final Vote copy(@Nullable String voteId, @Nullable String voteTitle, @Nullable String beginTime, @Nullable String endTime, @Nullable String displayResult, @Nullable String votedUserCount, @Nullable String votedCount, @Nullable String ended, @Nullable List<VoteOptions> voteOptions, boolean optionIsPrefix) {
            return new Vote(voteId, voteTitle, beginTime, endTime, displayResult, votedUserCount, votedCount, ended, voteOptions, optionIsPrefix);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Vote)) {
                return false;
            }
            Vote vote = (Vote) other;
            return Intrinsics.areEqual(this.voteId, vote.voteId) && Intrinsics.areEqual(this.voteTitle, vote.voteTitle) && Intrinsics.areEqual(this.beginTime, vote.beginTime) && Intrinsics.areEqual(this.endTime, vote.endTime) && Intrinsics.areEqual(this.displayResult, vote.displayResult) && Intrinsics.areEqual(this.votedUserCount, vote.votedUserCount) && Intrinsics.areEqual(this.votedCount, vote.votedCount) && Intrinsics.areEqual(this.ended, vote.ended) && Intrinsics.areEqual(this.voteOptions, vote.voteOptions) && this.optionIsPrefix == vote.optionIsPrefix;
        }

        public int hashCode() {
            String str = this.voteId;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.voteTitle;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.beginTime;
            int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.endTime;
            int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
            String str5 = this.displayResult;
            int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
            String str6 = this.votedUserCount;
            int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
            String str7 = this.votedCount;
            int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
            String str8 = this.ended;
            int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
            List<VoteOptions> list = this.voteOptions;
            return ((iHashCode8 + (list != null ? list.hashCode() : 0)) * 31) + Boolean.hashCode(this.optionIsPrefix);
        }

        @NotNull
        public String toString() {
            return "Vote(voteId=" + this.voteId + ", voteTitle=" + this.voteTitle + ", beginTime=" + this.beginTime + ", endTime=" + this.endTime + ", displayResult=" + this.displayResult + ", votedUserCount=" + this.votedUserCount + ", votedCount=" + this.votedCount + ", ended=" + this.ended + ", voteOptions=" + this.voteOptions + ", optionIsPrefix=" + this.optionIsPrefix + DinamicTokenizer.TokenRPR;
        }

        public Vote(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7, @Nullable String str8, @Nullable List<VoteOptions> list, boolean z) {
            this.voteId = str;
            this.voteTitle = str2;
            this.beginTime = str3;
            this.endTime = str4;
            this.displayResult = str5;
            this.votedUserCount = str6;
            this.votedCount = str7;
            this.ended = str8;
            this.voteOptions = list;
            this.optionIsPrefix = z;
        }

        public /* synthetic */ Vote(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, List list, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, str3, str4, str5, str6, str7, str8, list, (i & 512) != 0 ? false : z);
        }

        @Nullable
        public final String getVoteId() {
            return this.voteId;
        }

        @Nullable
        public final String getVoteTitle() {
            return this.voteTitle;
        }

        @Nullable
        public final String getBeginTime() {
            return this.beginTime;
        }

        @Nullable
        public final String getEndTime() {
            return this.endTime;
        }

        @Nullable
        public final String getDisplayResult() {
            return this.displayResult;
        }

        public final void setDisplayResult(@Nullable String str) {
            this.displayResult = str;
        }

        @Nullable
        public final String getVotedUserCount() {
            return this.votedUserCount;
        }

        public final void setVotedUserCount(@Nullable String str) {
            this.votedUserCount = str;
        }

        @Nullable
        public final String getVotedCount() {
            return this.votedCount;
        }

        public final void setVotedCount(@Nullable String str) {
            this.votedCount = str;
        }

        @Nullable
        public final String getEnded() {
            return this.ended;
        }

        @Nullable
        public final List<VoteOptions> getVoteOptions() {
            return this.voteOptions;
        }

        public final void setVoteOptions(@Nullable List<VoteOptions> list) {
            this.voteOptions = list;
        }

        public final boolean getOptionIsPrefix() {
            return this.optionIsPrefix;
        }

        public final void setOptionIsPrefix(boolean z) {
            this.optionIsPrefix = z;
        }

        private final void trimVoteOptions() {
            List<VoteOptions> list = this.voteOptions;
            if (list == null || list == null || list.size() <= 5) {
                return;
            }
            List<VoteOptions> list2 = this.voteOptions;
            this.voteOptions = list2 != null ? CollectionsKt___CollectionsKt.take(list2, 5) : null;
        }

        public final void prepareVoteOptions() {
            if (this.optionIsPrefix) {
                return;
            }
            this.optionIsPrefix = true;
            trimVoteOptions();
        }
    }

    /* JADX INFO: compiled from: PostInfo.kt */
    @Keep
    @Metadata(m86442d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\bJ\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003JE\u0010\u0018\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cHÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020\u0003HÖ\u0001R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\nR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\n\"\u0004\b\u0010\u0010\fR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\n\"\u0004\b\u0012\u0010\f¨\u0006 "}, m86443d2 = {"Lcom/tmall/campus/ui/bean/PostInfo$VoteOptions;", "Ljava/io/Serializable;", "voteId", "", "voteOptionId", "userVoted", "voteOptionTitle", "votedCount", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getUserVoted", "()Ljava/lang/String;", "setUserVoted", "(Ljava/lang/String;)V", "getVoteId", "getVoteOptionId", "getVoteOptionTitle", "setVoteOptionTitle", "getVotedCount", "setVotedCount", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "", "hashCode", "", AtomString.ATOM_toString, "campus_ui_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final /* data */ class VoteOptions implements Serializable {

        @Nullable
        private String userVoted;

        @Nullable
        private final String voteId;

        @Nullable
        private final String voteOptionId;

        @Nullable
        private String voteOptionTitle;

        @Nullable
        private String votedCount;

        public static /* synthetic */ VoteOptions copy$default(VoteOptions voteOptions, String str, String str2, String str3, String str4, String str5, int i, Object obj) {
            if ((i & 1) != 0) {
                str = voteOptions.voteId;
            }
            if ((i & 2) != 0) {
                str2 = voteOptions.voteOptionId;
            }
            String str6 = str2;
            if ((i & 4) != 0) {
                str3 = voteOptions.userVoted;
            }
            String str7 = str3;
            if ((i & 8) != 0) {
                str4 = voteOptions.voteOptionTitle;
            }
            String str8 = str4;
            if ((i & 16) != 0) {
                str5 = voteOptions.votedCount;
            }
            return voteOptions.copy(str, str6, str7, str8, str5);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getVoteId() {
            return this.voteId;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getVoteOptionId() {
            return this.voteOptionId;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getUserVoted() {
            return this.userVoted;
        }

        @Nullable
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getVoteOptionTitle() {
            return this.voteOptionTitle;
        }

        @Nullable
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getVotedCount() {
            return this.votedCount;
        }

        @NotNull
        public final VoteOptions copy(@Nullable String voteId, @Nullable String voteOptionId, @Nullable String userVoted, @Nullable String voteOptionTitle, @Nullable String votedCount) {
            return new VoteOptions(voteId, voteOptionId, userVoted, voteOptionTitle, votedCount);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof VoteOptions)) {
                return false;
            }
            VoteOptions voteOptions = (VoteOptions) other;
            return Intrinsics.areEqual(this.voteId, voteOptions.voteId) && Intrinsics.areEqual(this.voteOptionId, voteOptions.voteOptionId) && Intrinsics.areEqual(this.userVoted, voteOptions.userVoted) && Intrinsics.areEqual(this.voteOptionTitle, voteOptions.voteOptionTitle) && Intrinsics.areEqual(this.votedCount, voteOptions.votedCount);
        }

        public int hashCode() {
            String str = this.voteId;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.voteOptionId;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.userVoted;
            int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.voteOptionTitle;
            int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
            String str5 = this.votedCount;
            return iHashCode4 + (str5 != null ? str5.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "VoteOptions(voteId=" + this.voteId + ", voteOptionId=" + this.voteOptionId + ", userVoted=" + this.userVoted + ", voteOptionTitle=" + this.voteOptionTitle + ", votedCount=" + this.votedCount + DinamicTokenizer.TokenRPR;
        }

        public VoteOptions(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5) {
            this.voteId = str;
            this.voteOptionId = str2;
            this.userVoted = str3;
            this.voteOptionTitle = str4;
            this.votedCount = str5;
        }

        @Nullable
        public final String getVoteId() {
            return this.voteId;
        }

        @Nullable
        public final String getVoteOptionId() {
            return this.voteOptionId;
        }

        @Nullable
        public final String getUserVoted() {
            return this.userVoted;
        }

        public final void setUserVoted(@Nullable String str) {
            this.userVoted = str;
        }

        @Nullable
        public final String getVoteOptionTitle() {
            return this.voteOptionTitle;
        }

        public final void setVoteOptionTitle(@Nullable String str) {
            this.voteOptionTitle = str;
        }

        @Nullable
        public final String getVotedCount() {
            return this.votedCount;
        }

        public final void setVotedCount(@Nullable String str) {
            this.votedCount = str;
        }
    }

    /* JADX INFO: compiled from: PostInfo.kt */
    @Keep
    @Metadata(m86442d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u001d\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BU\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u000bJ\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003Ji\u0010\u001f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010#HÖ\u0003J\t\u0010$\u001a\u00020%HÖ\u0001J\t\u0010&\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\r\"\u0004\b\u0011\u0010\u0012R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\rR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\rR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\r¨\u0006'"}, m86443d2 = {"Lcom/tmall/campus/ui/bean/PostInfo$PostVote;", "Ljava/io/Serializable;", "voteId", "", "voteOptionId", "totalVotedTimes", "voteBeginTime", "voteEndTime", "actStageIdx", "actTopicId", "actType", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getActStageIdx", "()Ljava/lang/String;", "getActTopicId", "getActType", "getTotalVotedTimes", "setTotalVotedTimes", "(Ljava/lang/String;)V", "getVoteBeginTime", "getVoteEndTime", "getVoteId", "getVoteOptionId", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "", "hashCode", "", AtomString.ATOM_toString, "campus_ui_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final /* data */ class PostVote implements Serializable {

        @Nullable
        private final String actStageIdx;

        @Nullable
        private final String actTopicId;

        @Nullable
        private final String actType;

        @Nullable
        private String totalVotedTimes;

        @Nullable
        private final String voteBeginTime;

        @Nullable
        private final String voteEndTime;

        @Nullable
        private final String voteId;

        @Nullable
        private final String voteOptionId;

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getVoteId() {
            return this.voteId;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getVoteOptionId() {
            return this.voteOptionId;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getTotalVotedTimes() {
            return this.totalVotedTimes;
        }

        @Nullable
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getVoteBeginTime() {
            return this.voteBeginTime;
        }

        @Nullable
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getVoteEndTime() {
            return this.voteEndTime;
        }

        @Nullable
        /* JADX INFO: renamed from: component6, reason: from getter */
        public final String getActStageIdx() {
            return this.actStageIdx;
        }

        @Nullable
        /* JADX INFO: renamed from: component7, reason: from getter */
        public final String getActTopicId() {
            return this.actTopicId;
        }

        @Nullable
        /* JADX INFO: renamed from: component8, reason: from getter */
        public final String getActType() {
            return this.actType;
        }

        @NotNull
        public final PostVote copy(@Nullable String voteId, @Nullable String voteOptionId, @Nullable String totalVotedTimes, @Nullable String voteBeginTime, @Nullable String voteEndTime, @Nullable String actStageIdx, @Nullable String actTopicId, @Nullable String actType) {
            return new PostVote(voteId, voteOptionId, totalVotedTimes, voteBeginTime, voteEndTime, actStageIdx, actTopicId, actType);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PostVote)) {
                return false;
            }
            PostVote postVote = (PostVote) other;
            return Intrinsics.areEqual(this.voteId, postVote.voteId) && Intrinsics.areEqual(this.voteOptionId, postVote.voteOptionId) && Intrinsics.areEqual(this.totalVotedTimes, postVote.totalVotedTimes) && Intrinsics.areEqual(this.voteBeginTime, postVote.voteBeginTime) && Intrinsics.areEqual(this.voteEndTime, postVote.voteEndTime) && Intrinsics.areEqual(this.actStageIdx, postVote.actStageIdx) && Intrinsics.areEqual(this.actTopicId, postVote.actTopicId) && Intrinsics.areEqual(this.actType, postVote.actType);
        }

        public int hashCode() {
            String str = this.voteId;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.voteOptionId;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.totalVotedTimes;
            int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.voteBeginTime;
            int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
            String str5 = this.voteEndTime;
            int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
            String str6 = this.actStageIdx;
            int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
            String str7 = this.actTopicId;
            int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
            String str8 = this.actType;
            return iHashCode7 + (str8 != null ? str8.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "PostVote(voteId=" + this.voteId + ", voteOptionId=" + this.voteOptionId + ", totalVotedTimes=" + this.totalVotedTimes + ", voteBeginTime=" + this.voteBeginTime + ", voteEndTime=" + this.voteEndTime + ", actStageIdx=" + this.actStageIdx + ", actTopicId=" + this.actTopicId + ", actType=" + this.actType + DinamicTokenizer.TokenRPR;
        }

        public PostVote(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7, @Nullable String str8) {
            this.voteId = str;
            this.voteOptionId = str2;
            this.totalVotedTimes = str3;
            this.voteBeginTime = str4;
            this.voteEndTime = str5;
            this.actStageIdx = str6;
            this.actTopicId = str7;
            this.actType = str8;
        }

        @Nullable
        public final String getVoteId() {
            return this.voteId;
        }

        @Nullable
        public final String getVoteOptionId() {
            return this.voteOptionId;
        }

        @Nullable
        public final String getTotalVotedTimes() {
            return this.totalVotedTimes;
        }

        public final void setTotalVotedTimes(@Nullable String str) {
            this.totalVotedTimes = str;
        }

        @Nullable
        public final String getVoteBeginTime() {
            return this.voteBeginTime;
        }

        @Nullable
        public final String getVoteEndTime() {
            return this.voteEndTime;
        }

        @Nullable
        public final String getActStageIdx() {
            return this.actStageIdx;
        }

        @Nullable
        public final String getActTopicId() {
            return this.actTopicId;
        }

        @Nullable
        public final String getActType() {
            return this.actType;
        }
    }

    /* JADX INFO: compiled from: PostInfo.kt */
    @Keep
    @Metadata(m86442d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001Bi\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\u0002\u0010\u000eJ\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0081\u0001\u0010%\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\rHÆ\u0001J\u0013\u0010&\u001a\u00020'2\b\u0010(\u001a\u0004\u0018\u00010)HÖ\u0003J\t\u0010*\u001a\u00020+HÖ\u0001J\t\u0010,\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0010R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0010R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0010R\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0010R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0010R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0010¨\u0006-"}, m86443d2 = {"Lcom/tmall/campus/ui/bean/PostInfo$MediaInfo;", "Ljava/io/Serializable;", "width", "", "height", "imgKey", "imgThirdPart", "imgUrl", "resizeImgUrl", "type", "vidKey", "vidUrl", "vidInfo", "Lcom/tmall/campus/ui/bean/PostInfo$VidInfo;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/tmall/campus/ui/bean/PostInfo$VidInfo;)V", "getHeight", "()Ljava/lang/String;", "getImgKey", "getImgThirdPart", "getImgUrl", "getResizeImgUrl", "getType", "getVidInfo", "()Lcom/tmall/campus/ui/bean/PostInfo$VidInfo;", "getVidKey", "getVidUrl", "getWidth", "component1", "component10", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "", "hashCode", "", AtomString.ATOM_toString, "campus_ui_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final /* data */ class MediaInfo implements Serializable {

        @Nullable
        private final String height;

        @Nullable
        private final String imgKey;

        @Nullable
        private final String imgThirdPart;

        @Nullable
        private final String imgUrl;

        @Nullable
        private final String resizeImgUrl;

        @Nullable
        private final String type;

        @Nullable
        private final VidInfo vidInfo;

        @Nullable
        private final String vidKey;

        @Nullable
        private final String vidUrl;

        @Nullable
        private final String width;

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getWidth() {
            return this.width;
        }

        @Nullable
        /* JADX INFO: renamed from: component10, reason: from getter */
        public final VidInfo getVidInfo() {
            return this.vidInfo;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getHeight() {
            return this.height;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getImgKey() {
            return this.imgKey;
        }

        @Nullable
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getImgThirdPart() {
            return this.imgThirdPart;
        }

        @Nullable
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getImgUrl() {
            return this.imgUrl;
        }

        @Nullable
        /* JADX INFO: renamed from: component6, reason: from getter */
        public final String getResizeImgUrl() {
            return this.resizeImgUrl;
        }

        @Nullable
        /* JADX INFO: renamed from: component7, reason: from getter */
        public final String getType() {
            return this.type;
        }

        @Nullable
        /* JADX INFO: renamed from: component8, reason: from getter */
        public final String getVidKey() {
            return this.vidKey;
        }

        @Nullable
        /* JADX INFO: renamed from: component9, reason: from getter */
        public final String getVidUrl() {
            return this.vidUrl;
        }

        @NotNull
        public final MediaInfo copy(@Nullable String width, @Nullable String height, @Nullable String imgKey, @Nullable String imgThirdPart, @Nullable String imgUrl, @Nullable String resizeImgUrl, @Nullable String type, @Nullable String vidKey, @Nullable String vidUrl, @Nullable VidInfo vidInfo) {
            return new MediaInfo(width, height, imgKey, imgThirdPart, imgUrl, resizeImgUrl, type, vidKey, vidUrl, vidInfo);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MediaInfo)) {
                return false;
            }
            MediaInfo mediaInfo = (MediaInfo) other;
            return Intrinsics.areEqual(this.width, mediaInfo.width) && Intrinsics.areEqual(this.height, mediaInfo.height) && Intrinsics.areEqual(this.imgKey, mediaInfo.imgKey) && Intrinsics.areEqual(this.imgThirdPart, mediaInfo.imgThirdPart) && Intrinsics.areEqual(this.imgUrl, mediaInfo.imgUrl) && Intrinsics.areEqual(this.resizeImgUrl, mediaInfo.resizeImgUrl) && Intrinsics.areEqual(this.type, mediaInfo.type) && Intrinsics.areEqual(this.vidKey, mediaInfo.vidKey) && Intrinsics.areEqual(this.vidUrl, mediaInfo.vidUrl) && Intrinsics.areEqual(this.vidInfo, mediaInfo.vidInfo);
        }

        public int hashCode() {
            String str = this.width;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.height;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.imgKey;
            int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.imgThirdPart;
            int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
            String str5 = this.imgUrl;
            int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
            String str6 = this.resizeImgUrl;
            int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
            String str7 = this.type;
            int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
            String str8 = this.vidKey;
            int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
            String str9 = this.vidUrl;
            int iHashCode9 = (iHashCode8 + (str9 == null ? 0 : str9.hashCode())) * 31;
            VidInfo vidInfo = this.vidInfo;
            return iHashCode9 + (vidInfo != null ? vidInfo.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "MediaInfo(width=" + this.width + ", height=" + this.height + ", imgKey=" + this.imgKey + ", imgThirdPart=" + this.imgThirdPart + ", imgUrl=" + this.imgUrl + ", resizeImgUrl=" + this.resizeImgUrl + ", type=" + this.type + ", vidKey=" + this.vidKey + ", vidUrl=" + this.vidUrl + ", vidInfo=" + this.vidInfo + DinamicTokenizer.TokenRPR;
        }

        public MediaInfo(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7, @Nullable String str8, @Nullable String str9, @Nullable VidInfo vidInfo) {
            this.width = str;
            this.height = str2;
            this.imgKey = str3;
            this.imgThirdPart = str4;
            this.imgUrl = str5;
            this.resizeImgUrl = str6;
            this.type = str7;
            this.vidKey = str8;
            this.vidUrl = str9;
            this.vidInfo = vidInfo;
        }

        @Nullable
        public final String getWidth() {
            return this.width;
        }

        @Nullable
        public final String getHeight() {
            return this.height;
        }

        @Nullable
        public final String getImgKey() {
            return this.imgKey;
        }

        @Nullable
        public final String getImgThirdPart() {
            return this.imgThirdPart;
        }

        @Nullable
        public final String getImgUrl() {
            return this.imgUrl;
        }

        @Nullable
        public final String getResizeImgUrl() {
            return this.resizeImgUrl;
        }

        @Nullable
        public final String getType() {
            return this.type;
        }

        @Nullable
        public final String getVidKey() {
            return this.vidKey;
        }

        @Nullable
        public final String getVidUrl() {
            return this.vidUrl;
        }

        @Nullable
        public final VidInfo getVidInfo() {
            return this.vidInfo;
        }
    }

    /* JADX INFO: compiled from: PostInfo.kt */
    @Keep
    @Metadata(m86442d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BA\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\tJ\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003JQ\u0010\u0017\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bHÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000bR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000b¨\u0006\u001f"}, m86443d2 = {"Lcom/tmall/campus/ui/bean/PostInfo$VidInfo;", "Ljava/io/Serializable;", MediaFormat.KEY_BIT_RATE, "", "duration", "height", "width", "framerate", "format", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getBitrate", "()Ljava/lang/String;", "getDuration", "getFormat", "getFramerate", "getHeight", "getWidth", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "", "hashCode", "", AtomString.ATOM_toString, "campus_ui_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final /* data */ class VidInfo implements Serializable {

        @Nullable
        private final String bitrate;

        @Nullable
        private final String duration;

        @Nullable
        private final String format;

        @Nullable
        private final String framerate;

        @Nullable
        private final String height;

        @Nullable
        private final String width;

        public static /* synthetic */ VidInfo copy$default(VidInfo vidInfo, String str, String str2, String str3, String str4, String str5, String str6, int i, Object obj) {
            if ((i & 1) != 0) {
                str = vidInfo.bitrate;
            }
            if ((i & 2) != 0) {
                str2 = vidInfo.duration;
            }
            String str7 = str2;
            if ((i & 4) != 0) {
                str3 = vidInfo.height;
            }
            String str8 = str3;
            if ((i & 8) != 0) {
                str4 = vidInfo.width;
            }
            String str9 = str4;
            if ((i & 16) != 0) {
                str5 = vidInfo.framerate;
            }
            String str10 = str5;
            if ((i & 32) != 0) {
                str6 = vidInfo.format;
            }
            return vidInfo.copy(str, str7, str8, str9, str10, str6);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getBitrate() {
            return this.bitrate;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getDuration() {
            return this.duration;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getHeight() {
            return this.height;
        }

        @Nullable
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getWidth() {
            return this.width;
        }

        @Nullable
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getFramerate() {
            return this.framerate;
        }

        @Nullable
        /* JADX INFO: renamed from: component6, reason: from getter */
        public final String getFormat() {
            return this.format;
        }

        @NotNull
        public final VidInfo copy(@Nullable String bitrate, @Nullable String duration, @Nullable String height, @Nullable String width, @Nullable String framerate, @Nullable String format) {
            return new VidInfo(bitrate, duration, height, width, framerate, format);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof VidInfo)) {
                return false;
            }
            VidInfo vidInfo = (VidInfo) other;
            return Intrinsics.areEqual(this.bitrate, vidInfo.bitrate) && Intrinsics.areEqual(this.duration, vidInfo.duration) && Intrinsics.areEqual(this.height, vidInfo.height) && Intrinsics.areEqual(this.width, vidInfo.width) && Intrinsics.areEqual(this.framerate, vidInfo.framerate) && Intrinsics.areEqual(this.format, vidInfo.format);
        }

        public int hashCode() {
            String str = this.bitrate;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.duration;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.height;
            int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.width;
            int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
            String str5 = this.framerate;
            int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
            String str6 = this.format;
            return iHashCode5 + (str6 != null ? str6.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "VidInfo(bitrate=" + this.bitrate + ", duration=" + this.duration + ", height=" + this.height + ", width=" + this.width + ", framerate=" + this.framerate + ", format=" + this.format + DinamicTokenizer.TokenRPR;
        }

        public VidInfo(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6) {
            this.bitrate = str;
            this.duration = str2;
            this.height = str3;
            this.width = str4;
            this.framerate = str5;
            this.format = str6;
        }

        @Nullable
        public final String getBitrate() {
            return this.bitrate;
        }

        @Nullable
        public final String getDuration() {
            return this.duration;
        }

        @Nullable
        public final String getHeight() {
            return this.height;
        }

        @Nullable
        public final String getWidth() {
            return this.width;
        }

        @Nullable
        public final String getFramerate() {
            return this.framerate;
        }

        @Nullable
        public final String getFormat() {
            return this.format;
        }
    }

    /* JADX INFO: compiled from: PostInfo.kt */
    @Keep
    @Metadata(m86442d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0006J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J-\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\b¨\u0006\u0016"}, m86443d2 = {"Lcom/tmall/campus/ui/bean/PostInfo$AudioInfo;", "Ljava/io/Serializable;", "duration", "", "format", MediaFormat.KEY_BIT_RATE, "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getBitrate", "()Ljava/lang/String;", "getDuration", "getFormat", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", AtomString.ATOM_toString, "campus_ui_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final /* data */ class AudioInfo implements Serializable {

        @Nullable
        private final String bitrate;

        @Nullable
        private final String duration;

        @Nullable
        private final String format;

        public static /* synthetic */ AudioInfo copy$default(AudioInfo audioInfo, String str, String str2, String str3, int i, Object obj) {
            if ((i & 1) != 0) {
                str = audioInfo.duration;
            }
            if ((i & 2) != 0) {
                str2 = audioInfo.format;
            }
            if ((i & 4) != 0) {
                str3 = audioInfo.bitrate;
            }
            return audioInfo.copy(str, str2, str3);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getDuration() {
            return this.duration;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getFormat() {
            return this.format;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getBitrate() {
            return this.bitrate;
        }

        @NotNull
        public final AudioInfo copy(@Nullable String duration, @Nullable String format, @Nullable String bitrate) {
            return new AudioInfo(duration, format, bitrate);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AudioInfo)) {
                return false;
            }
            AudioInfo audioInfo = (AudioInfo) other;
            return Intrinsics.areEqual(this.duration, audioInfo.duration) && Intrinsics.areEqual(this.format, audioInfo.format) && Intrinsics.areEqual(this.bitrate, audioInfo.bitrate);
        }

        public int hashCode() {
            String str = this.duration;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.format;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.bitrate;
            return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "AudioInfo(duration=" + this.duration + ", format=" + this.format + ", bitrate=" + this.bitrate + DinamicTokenizer.TokenRPR;
        }

        public AudioInfo(@Nullable String str, @Nullable String str2, @Nullable String str3) {
            this.duration = str;
            this.format = str2;
            this.bitrate = str3;
        }

        @Nullable
        public final String getDuration() {
            return this.duration;
        }

        @Nullable
        public final String getFormat() {
            return this.format;
        }

        @Nullable
        public final String getBitrate() {
            return this.bitrate;
        }
    }

    /* JADX INFO: compiled from: PostInfo.kt */
    @Keep
    @Metadata(m86442d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\bJ\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0007HÆ\u0003J9\u0010\u0013\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\f¨\u0006\u001b"}, m86443d2 = {"Lcom/tmall/campus/ui/bean/PostInfo$AudioMediaInfo;", "Ljava/io/Serializable;", "audioKey", "", "audioUrl", "type", "audioInfo", "Lcom/tmall/campus/ui/bean/PostInfo$AudioInfo;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/tmall/campus/ui/bean/PostInfo$AudioInfo;)V", "getAudioInfo", "()Lcom/tmall/campus/ui/bean/PostInfo$AudioInfo;", "getAudioKey", "()Ljava/lang/String;", "getAudioUrl", "getType", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "", AtomString.ATOM_toString, "campus_ui_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final /* data */ class AudioMediaInfo implements Serializable {

        @Nullable
        private final AudioInfo audioInfo;

        @Nullable
        private final String audioKey;

        @Nullable
        private final String audioUrl;

        @Nullable
        private final String type;

        public static /* synthetic */ AudioMediaInfo copy$default(AudioMediaInfo audioMediaInfo, String str, String str2, String str3, AudioInfo audioInfo, int i, Object obj) {
            if ((i & 1) != 0) {
                str = audioMediaInfo.audioKey;
            }
            if ((i & 2) != 0) {
                str2 = audioMediaInfo.audioUrl;
            }
            if ((i & 4) != 0) {
                str3 = audioMediaInfo.type;
            }
            if ((i & 8) != 0) {
                audioInfo = audioMediaInfo.audioInfo;
            }
            return audioMediaInfo.copy(str, str2, str3, audioInfo);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getAudioKey() {
            return this.audioKey;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getAudioUrl() {
            return this.audioUrl;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getType() {
            return this.type;
        }

        @Nullable
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final AudioInfo getAudioInfo() {
            return this.audioInfo;
        }

        @NotNull
        public final AudioMediaInfo copy(@Nullable String audioKey, @Nullable String audioUrl, @Nullable String type, @Nullable AudioInfo audioInfo) {
            return new AudioMediaInfo(audioKey, audioUrl, type, audioInfo);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AudioMediaInfo)) {
                return false;
            }
            AudioMediaInfo audioMediaInfo = (AudioMediaInfo) other;
            return Intrinsics.areEqual(this.audioKey, audioMediaInfo.audioKey) && Intrinsics.areEqual(this.audioUrl, audioMediaInfo.audioUrl) && Intrinsics.areEqual(this.type, audioMediaInfo.type) && Intrinsics.areEqual(this.audioInfo, audioMediaInfo.audioInfo);
        }

        public int hashCode() {
            String str = this.audioKey;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.audioUrl;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.type;
            int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            AudioInfo audioInfo = this.audioInfo;
            return iHashCode3 + (audioInfo != null ? audioInfo.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "AudioMediaInfo(audioKey=" + this.audioKey + ", audioUrl=" + this.audioUrl + ", type=" + this.type + ", audioInfo=" + this.audioInfo + DinamicTokenizer.TokenRPR;
        }

        public AudioMediaInfo(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable AudioInfo audioInfo) {
            this.audioKey = str;
            this.audioUrl = str2;
            this.type = str3;
            this.audioInfo = audioInfo;
        }

        @Nullable
        public final String getAudioKey() {
            return this.audioKey;
        }

        @Nullable
        public final String getAudioUrl() {
            return this.audioUrl;
        }

        @Nullable
        public final String getType() {
            return this.type;
        }

        @Nullable
        public final AudioInfo getAudioInfo() {
            return this.audioInfo;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: PostInfo.kt */
    @Metadata(m86442d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m86443d2 = {"Lcom/tmall/campus/ui/bean/PostInfo$GroupBuyResultStatus;", "", "(Ljava/lang/String;I)V", "BEFORE_START", "IN_PROGRESS", "SUCCESS", "UNFINISHED", "campus_ui_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final class GroupBuyResultStatus {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ GroupBuyResultStatus[] $VALUES;
        public static final GroupBuyResultStatus BEFORE_START = new GroupBuyResultStatus("BEFORE_START", 0);
        public static final GroupBuyResultStatus IN_PROGRESS = new GroupBuyResultStatus("IN_PROGRESS", 1);
        public static final GroupBuyResultStatus SUCCESS = new GroupBuyResultStatus("SUCCESS", 2);
        public static final GroupBuyResultStatus UNFINISHED = new GroupBuyResultStatus("UNFINISHED", 3);

        private static final /* synthetic */ GroupBuyResultStatus[] $values() {
            return new GroupBuyResultStatus[]{BEFORE_START, IN_PROGRESS, SUCCESS, UNFINISHED};
        }

        @NotNull
        public static EnumEntries<GroupBuyResultStatus> getEntries() {
            return $ENTRIES;
        }

        public static GroupBuyResultStatus valueOf(String str) {
            return (GroupBuyResultStatus) Enum.valueOf(GroupBuyResultStatus.class, str);
        }

        public static GroupBuyResultStatus[] values() {
            return (GroupBuyResultStatus[]) $VALUES.clone();
        }

        private GroupBuyResultStatus(String str, int i) {
        }

        static {
            GroupBuyResultStatus[] groupBuyResultStatusArr$values = $values();
            $VALUES = groupBuyResultStatusArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(groupBuyResultStatusArr$values);
        }
    }

    /* JADX INFO: compiled from: PostInfo.kt */
    @Keep
    @Metadata(m86442d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b)\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001B\u0089\u0001\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\t\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0012J\u000b\u0010&\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010*\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0016J\u0010\u0010+\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0016J\u000b\u0010,\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010-\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\tHÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u0011\u00100\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\tHÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\u0003HÆ\u0003Jª\u0001\u00102\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\t2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u00103J\u0013\u00104\u001a\u0002052\b\u00106\u001a\u0004\u0018\u000107HÖ\u0003J\t\u00108\u001a\u00020\u0005HÖ\u0001J\t\u00109\u001a\u00020\u0003HÖ\u0001R\u0019\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u0017\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0019R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0019R\u0013\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0019\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0014R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001dR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0019R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\u0019\"\u0004\b\"\u0010#R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u0019R\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u0017\u001a\u0004\b%\u0010\u0016¨\u0006:"}, m86443d2 = {"Lcom/tmall/campus/ui/bean/PostInfo$GroupBuyInfo;", "Ljava/io/Serializable;", "finishTime", "", "currentCount", "", "totalCount", "organizerId", "memberIdList", "", "organizerCouponInfo", "Lcom/tmall/campus/ui/bean/PostInfo$CouponInfo;", "memberCouponInfo", "avatarUrlList", C3784l.f5616a, "startTime", "endTime", "jumpGroupCouponDetailUrl", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/util/List;Lcom/tmall/campus/ui/bean/PostInfo$CouponInfo;Lcom/tmall/campus/ui/bean/PostInfo$CouponInfo;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAvatarUrlList", "()Ljava/util/List;", "getCurrentCount", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getEndTime", "()Ljava/lang/String;", "getFinishTime", "getJumpGroupCouponDetailUrl", "getMemberCouponInfo", "()Lcom/tmall/campus/ui/bean/PostInfo$CouponInfo;", "getMemberIdList", "getOrganizerCouponInfo", "getOrganizerId", "getResultStatus", "setResultStatus", "(Ljava/lang/String;)V", "getStartTime", "getTotalCount", "component1", "component10", "component11", "component12", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/util/List;Lcom/tmall/campus/ui/bean/PostInfo$CouponInfo;Lcom/tmall/campus/ui/bean/PostInfo$CouponInfo;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/tmall/campus/ui/bean/PostInfo$GroupBuyInfo;", "equals", "", "other", "", "hashCode", AtomString.ATOM_toString, "campus_ui_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final /* data */ class GroupBuyInfo implements Serializable {

        @Nullable
        private final List<String> avatarUrlList;

        @Nullable
        private final Integer currentCount;

        @Nullable
        private final String endTime;

        @Nullable
        private final String finishTime;

        @Nullable
        private final String jumpGroupCouponDetailUrl;

        @Nullable
        private final CouponInfo memberCouponInfo;

        @Nullable
        private final List<String> memberIdList;

        @Nullable
        private final CouponInfo organizerCouponInfo;

        @Nullable
        private final String organizerId;

        @Nullable
        private String resultStatus;

        @Nullable
        private final String startTime;

        @Nullable
        private final Integer totalCount;

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getFinishTime() {
            return this.finishTime;
        }

        @Nullable
        /* JADX INFO: renamed from: component10, reason: from getter */
        public final String getStartTime() {
            return this.startTime;
        }

        @Nullable
        /* JADX INFO: renamed from: component11, reason: from getter */
        public final String getEndTime() {
            return this.endTime;
        }

        @Nullable
        /* JADX INFO: renamed from: component12, reason: from getter */
        public final String getJumpGroupCouponDetailUrl() {
            return this.jumpGroupCouponDetailUrl;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final Integer getCurrentCount() {
            return this.currentCount;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final Integer getTotalCount() {
            return this.totalCount;
        }

        @Nullable
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getOrganizerId() {
            return this.organizerId;
        }

        @Nullable
        public final List<String> component5() {
            return this.memberIdList;
        }

        @Nullable
        /* JADX INFO: renamed from: component6, reason: from getter */
        public final CouponInfo getOrganizerCouponInfo() {
            return this.organizerCouponInfo;
        }

        @Nullable
        /* JADX INFO: renamed from: component7, reason: from getter */
        public final CouponInfo getMemberCouponInfo() {
            return this.memberCouponInfo;
        }

        @Nullable
        public final List<String> component8() {
            return this.avatarUrlList;
        }

        @Nullable
        /* JADX INFO: renamed from: component9, reason: from getter */
        public final String getResultStatus() {
            return this.resultStatus;
        }

        @NotNull
        public final GroupBuyInfo copy(@Nullable String finishTime, @Nullable Integer currentCount, @Nullable Integer totalCount, @Nullable String organizerId, @Nullable List<String> memberIdList, @Nullable CouponInfo organizerCouponInfo, @Nullable CouponInfo memberCouponInfo, @Nullable List<String> avatarUrlList, @Nullable String resultStatus, @Nullable String startTime, @Nullable String endTime, @Nullable String jumpGroupCouponDetailUrl) {
            return new GroupBuyInfo(finishTime, currentCount, totalCount, organizerId, memberIdList, organizerCouponInfo, memberCouponInfo, avatarUrlList, resultStatus, startTime, endTime, jumpGroupCouponDetailUrl);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof GroupBuyInfo)) {
                return false;
            }
            GroupBuyInfo groupBuyInfo = (GroupBuyInfo) other;
            return Intrinsics.areEqual(this.finishTime, groupBuyInfo.finishTime) && Intrinsics.areEqual(this.currentCount, groupBuyInfo.currentCount) && Intrinsics.areEqual(this.totalCount, groupBuyInfo.totalCount) && Intrinsics.areEqual(this.organizerId, groupBuyInfo.organizerId) && Intrinsics.areEqual(this.memberIdList, groupBuyInfo.memberIdList) && Intrinsics.areEqual(this.organizerCouponInfo, groupBuyInfo.organizerCouponInfo) && Intrinsics.areEqual(this.memberCouponInfo, groupBuyInfo.memberCouponInfo) && Intrinsics.areEqual(this.avatarUrlList, groupBuyInfo.avatarUrlList) && Intrinsics.areEqual(this.resultStatus, groupBuyInfo.resultStatus) && Intrinsics.areEqual(this.startTime, groupBuyInfo.startTime) && Intrinsics.areEqual(this.endTime, groupBuyInfo.endTime) && Intrinsics.areEqual(this.jumpGroupCouponDetailUrl, groupBuyInfo.jumpGroupCouponDetailUrl);
        }

        public int hashCode() {
            String str = this.finishTime;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            Integer num = this.currentCount;
            int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
            Integer num2 = this.totalCount;
            int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
            String str2 = this.organizerId;
            int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
            List<String> list = this.memberIdList;
            int iHashCode5 = (iHashCode4 + (list == null ? 0 : list.hashCode())) * 31;
            CouponInfo couponInfo = this.organizerCouponInfo;
            int iHashCode6 = (iHashCode5 + (couponInfo == null ? 0 : couponInfo.hashCode())) * 31;
            CouponInfo couponInfo2 = this.memberCouponInfo;
            int iHashCode7 = (iHashCode6 + (couponInfo2 == null ? 0 : couponInfo2.hashCode())) * 31;
            List<String> list2 = this.avatarUrlList;
            int iHashCode8 = (iHashCode7 + (list2 == null ? 0 : list2.hashCode())) * 31;
            String str3 = this.resultStatus;
            int iHashCode9 = (iHashCode8 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.startTime;
            int iHashCode10 = (iHashCode9 + (str4 == null ? 0 : str4.hashCode())) * 31;
            String str5 = this.endTime;
            int iHashCode11 = (iHashCode10 + (str5 == null ? 0 : str5.hashCode())) * 31;
            String str6 = this.jumpGroupCouponDetailUrl;
            return iHashCode11 + (str6 != null ? str6.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "GroupBuyInfo(finishTime=" + this.finishTime + ", currentCount=" + this.currentCount + ", totalCount=" + this.totalCount + ", organizerId=" + this.organizerId + ", memberIdList=" + this.memberIdList + ", organizerCouponInfo=" + this.organizerCouponInfo + ", memberCouponInfo=" + this.memberCouponInfo + ", avatarUrlList=" + this.avatarUrlList + ", resultStatus=" + this.resultStatus + ", startTime=" + this.startTime + ", endTime=" + this.endTime + ", jumpGroupCouponDetailUrl=" + this.jumpGroupCouponDetailUrl + DinamicTokenizer.TokenRPR;
        }

        public GroupBuyInfo(@Nullable String str, @Nullable Integer num, @Nullable Integer num2, @Nullable String str2, @Nullable List<String> list, @Nullable CouponInfo couponInfo, @Nullable CouponInfo couponInfo2, @Nullable List<String> list2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6) {
            this.finishTime = str;
            this.currentCount = num;
            this.totalCount = num2;
            this.organizerId = str2;
            this.memberIdList = list;
            this.organizerCouponInfo = couponInfo;
            this.memberCouponInfo = couponInfo2;
            this.avatarUrlList = list2;
            this.resultStatus = str3;
            this.startTime = str4;
            this.endTime = str5;
            this.jumpGroupCouponDetailUrl = str6;
        }

        @Nullable
        public final String getFinishTime() {
            return this.finishTime;
        }

        @Nullable
        public final Integer getCurrentCount() {
            return this.currentCount;
        }

        @Nullable
        public final Integer getTotalCount() {
            return this.totalCount;
        }

        @Nullable
        public final String getOrganizerId() {
            return this.organizerId;
        }

        @Nullable
        public final List<String> getMemberIdList() {
            return this.memberIdList;
        }

        @Nullable
        public final CouponInfo getOrganizerCouponInfo() {
            return this.organizerCouponInfo;
        }

        @Nullable
        public final CouponInfo getMemberCouponInfo() {
            return this.memberCouponInfo;
        }

        @Nullable
        public final List<String> getAvatarUrlList() {
            return this.avatarUrlList;
        }

        @Nullable
        public final String getResultStatus() {
            return this.resultStatus;
        }

        public final void setResultStatus(@Nullable String str) {
            this.resultStatus = str;
        }

        @Nullable
        public final String getStartTime() {
            return this.startTime;
        }

        @Nullable
        public final String getEndTime() {
            return this.endTime;
        }

        @Nullable
        public final String getJumpGroupCouponDetailUrl() {
            return this.jumpGroupCouponDetailUrl;
        }
    }

    /* JADX INFO: compiled from: PostInfo.kt */
    @Keep
    @Metadata(m86442d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0007J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J9\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\t¨\u0006\u0019"}, m86443d2 = {"Lcom/tmall/campus/ui/bean/PostInfo$CouponInfo;", "Ljava/io/Serializable;", "couponStartFee", "", "couponReverseType", "couponDenomination", "couponName", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getCouponDenomination", "()Ljava/lang/String;", "getCouponName", "getCouponReverseType", "getCouponStartFee", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "", AtomString.ATOM_toString, "campus_ui_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final /* data */ class CouponInfo implements Serializable {

        @Nullable
        private final String couponDenomination;

        @Nullable
        private final String couponName;

        @Nullable
        private final String couponReverseType;

        @Nullable
        private final String couponStartFee;

        public static /* synthetic */ CouponInfo copy$default(CouponInfo couponInfo, String str, String str2, String str3, String str4, int i, Object obj) {
            if ((i & 1) != 0) {
                str = couponInfo.couponStartFee;
            }
            if ((i & 2) != 0) {
                str2 = couponInfo.couponReverseType;
            }
            if ((i & 4) != 0) {
                str3 = couponInfo.couponDenomination;
            }
            if ((i & 8) != 0) {
                str4 = couponInfo.couponName;
            }
            return couponInfo.copy(str, str2, str3, str4);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getCouponStartFee() {
            return this.couponStartFee;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getCouponReverseType() {
            return this.couponReverseType;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getCouponDenomination() {
            return this.couponDenomination;
        }

        @Nullable
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getCouponName() {
            return this.couponName;
        }

        @NotNull
        public final CouponInfo copy(@Nullable String couponStartFee, @Nullable String couponReverseType, @Nullable String couponDenomination, @Nullable String couponName) {
            return new CouponInfo(couponStartFee, couponReverseType, couponDenomination, couponName);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CouponInfo)) {
                return false;
            }
            CouponInfo couponInfo = (CouponInfo) other;
            return Intrinsics.areEqual(this.couponStartFee, couponInfo.couponStartFee) && Intrinsics.areEqual(this.couponReverseType, couponInfo.couponReverseType) && Intrinsics.areEqual(this.couponDenomination, couponInfo.couponDenomination) && Intrinsics.areEqual(this.couponName, couponInfo.couponName);
        }

        public int hashCode() {
            String str = this.couponStartFee;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.couponReverseType;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.couponDenomination;
            int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.couponName;
            return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "CouponInfo(couponStartFee=" + this.couponStartFee + ", couponReverseType=" + this.couponReverseType + ", couponDenomination=" + this.couponDenomination + ", couponName=" + this.couponName + DinamicTokenizer.TokenRPR;
        }

        public CouponInfo(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4) {
            this.couponStartFee = str;
            this.couponReverseType = str2;
            this.couponDenomination = str3;
            this.couponName = str4;
        }

        @Nullable
        public final String getCouponStartFee() {
            return this.couponStartFee;
        }

        @Nullable
        public final String getCouponReverseType() {
            return this.couponReverseType;
        }

        @Nullable
        public final String getCouponDenomination() {
            return this.couponDenomination;
        }

        @Nullable
        public final String getCouponName() {
            return this.couponName;
        }
    }

    public final boolean isPublic() {
        Integer intOrNull;
        String str = this.status;
        return (str == null || (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(str)) == null || intOrNull.intValue() != 3) ? false : true;
    }

    @Nullable
    public final String getIsOneself() {
        return this.isOneself;
    }

    @Nullable
    public final String getIsGreet() {
        return this.isGreet;
    }

    @Nullable
    public final String getIsPraise() {
        return this.isPraise;
    }

    @Nullable
    public final String getIsRealTop() {
        return this.isRealTop;
    }

    @Nullable
    public final String getIsAI() {
        return this.isAI;
    }

    @Nullable
    public final String getIsSystemPost() {
        return this.isSystemPost;
    }

    @Nullable
    public final String getIsCompatible() {
        return this.isCompatible;
    }

    /* JADX INFO: compiled from: PostInfo.kt */
    @Metadata(m86442d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004¨\u0006\u0005"}, m86443d2 = {"Lcom/tmall/campus/ui/bean/PostInfo$Companion;", "", "()V", DXRecyclerLayout.LOAD_MORE_EMPTY, "Lcom/tmall/campus/ui/bean/PostInfo;", "campus_ui_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Companion() {
        }

        @NotNull
        public final PostInfo empty() {
            return new PostInfo(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, false, false, false, null, null, false, null, null, 0, 32736, null);
        }
    }
}
