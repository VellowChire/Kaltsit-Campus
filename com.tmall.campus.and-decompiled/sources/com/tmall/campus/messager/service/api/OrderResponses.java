package com.tmall.campus.messager.service.api;

import androidx.annotation.Keep;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.util.AtomString;
import com.taobao.tao.log.statistics.TLogEventConst;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: OrderListInfo.kt */
/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(m86442d1 = {"\u0000?\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u001e\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0003\b\u008a\u0001\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001BÅ\u0004\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u001d\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u001e\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u001f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010 \u001a\u0004\u0018\u00010\u0003\u0012\b\u0010!\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\"\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010#\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010$\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010%\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010&\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010'\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010(\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010)\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010*\u001a\n\u0012\u0004\u0012\u00020,\u0018\u00010+\u0012\b\u0010-\u001a\u0004\u0018\u00010\f\u0012\b\u0010.\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010/\u001a\u0004\u0018\u00010\u0003\u0012\b\u00100\u001a\u0004\u0018\u00010\u0003\u0012\b\u00101\u001a\u0004\u0018\u00010\u0003\u0012\b\u00102\u001a\u0004\u0018\u00010\u0003\u0012\b\u00103\u001a\u0004\u0018\u00010\u0003\u0012\b\u00104\u001a\u0004\u0018\u000105\u0012\b\u00106\u001a\u0004\u0018\u00010\f\u0012\b\u00107\u001a\u0004\u0018\u00010\u0003\u0012\b\u00108\u001a\u0004\u0018\u00010\u0003\u0012\b\u00109\u001a\u0004\u0018\u00010\f\u0012\b\u0010:\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010;\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010<\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010=\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010>\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010?\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010@\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010AJ\f\u0010\u0083\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u0084\u0001\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0002\u0010FJ\f\u0010\u0085\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010\u0086\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010\u0087\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u0088\u0001\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0002\u0010FJ\f\u0010\u0089\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010\u008a\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010\u008b\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010\u008c\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010\u008d\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010\u008e\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010\u008f\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010\u0090\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010\u0091\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010\u0092\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010\u0093\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010\u0094\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010\u0095\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010\u0096\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010\u0097\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010\u0098\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u0099\u0001\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010UJ\f\u0010\u009a\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010\u009b\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010\u009c\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010\u009d\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010\u009e\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010\u009f\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010 \u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010¡\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0012\u0010¢\u0001\u001a\n\u0012\u0004\u0012\u00020,\u0018\u00010+HÆ\u0003J\u0011\u0010£\u0001\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0002\u0010FJ\f\u0010¤\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010¥\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010¦\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010§\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010¨\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010©\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010ª\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010«\u0001\u001a\u0004\u0018\u000105HÆ\u0003¢\u0006\u0002\u0010_J\u0011\u0010¬\u0001\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0002\u0010FJ\f\u0010\u00ad\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010®\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010¯\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010°\u0001\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0002\u0010FJ\f\u0010±\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010²\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010³\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010´\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010µ\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010¶\u0001\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010UJ\f\u0010·\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010¸\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010¹\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010º\u0001\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0002\u0010FJ\f\u0010»\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003JÂ\u0005\u0010¼\u0001\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010&\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010'\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010(\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010)\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010*\u001a\n\u0012\u0004\u0012\u00020,\u0018\u00010+2\n\b\u0002\u0010-\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010.\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010/\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u00100\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u00101\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u00102\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u00103\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u00104\u001a\u0004\u0018\u0001052\n\b\u0002\u00106\u001a\u0004\u0018\u00010\f2\n\b\u0002\u00107\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u00108\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u00109\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010:\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010;\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010<\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010=\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010>\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010?\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010@\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0003\u0010½\u0001J\u0016\u0010¾\u0001\u001a\u0002052\n\u0010¿\u0001\u001a\u0005\u0018\u00010À\u0001HÖ\u0003J\n\u0010Á\u0001\u001a\u00020\u0006HÖ\u0001J\n\u0010Â\u0001\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bB\u0010CR\u0013\u0010)\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bD\u0010CR\u0015\u0010\u0012\u001a\u0004\u0018\u00010\f¢\u0006\n\n\u0002\u0010G\u001a\u0004\bE\u0010FR\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bH\u0010CR\u0013\u0010'\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bI\u0010CR\u0013\u0010\u0017\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bJ\u0010CR\u0015\u0010-\u001a\u0004\u0018\u00010\f¢\u0006\n\n\u0002\u0010G\u001a\u0004\bK\u0010FR\u0015\u00109\u001a\u0004\u0018\u00010\f¢\u0006\n\n\u0002\u0010G\u001a\u0004\bL\u0010FR\u0013\u0010:\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bM\u0010CR\u0013\u0010.\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bN\u0010CR\u0013\u0010#\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bO\u0010CR\u0013\u00103\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bP\u0010CR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bQ\u0010CR\u0013\u0010&\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bR\u0010CR\u0013\u0010=\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bS\u0010CR\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010V\u001a\u0004\bT\u0010UR\u0015\u0010?\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010V\u001a\u0004\bW\u0010UR\u0013\u0010>\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bX\u0010CR\u0013\u0010(\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bY\u0010CR\u0013\u00102\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bZ\u0010CR\u0013\u0010;\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b[\u0010CR\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\\\u0010CR\u0015\u00106\u001a\u0004\u0018\u00010\f¢\u0006\n\n\u0002\u0010G\u001a\u0004\b]\u0010FR\u0015\u00104\u001a\u0004\u0018\u000105¢\u0006\n\n\u0002\u0010`\u001a\u0004\b^\u0010_R\u0013\u00107\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\ba\u0010CR\u0013\u0010@\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bb\u0010CR\u0013\u0010\u0018\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bc\u0010CR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bd\u0010CR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\be\u0010CR\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bf\u0010CR\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bg\u0010CR\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bh\u0010CR\u0013\u0010%\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bi\u0010CR\u0013\u0010\u001d\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bj\u0010CR\u0013\u0010\u0019\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bk\u0010CR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bl\u0010CR\u0013\u0010 \u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bm\u0010CR\u0013\u0010\u0015\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bn\u0010CR\u0013\u0010\u001e\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bo\u0010CR\u0013\u0010/\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bp\u0010CR\u0013\u0010\u001b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bq\u0010CR\u0013\u0010\u001c\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\br\u0010CR\u0015\u0010\u000e\u001a\u0004\u0018\u00010\f¢\u0006\n\n\u0002\u0010G\u001a\u0004\bs\u0010FR\u0013\u0010\u001a\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bt\u0010CR\u0013\u0010$\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bu\u0010CR\u0013\u00108\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bv\u0010CR\u0013\u0010\u001f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bw\u0010CR\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bx\u0010CR\u0013\u0010<\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\by\u0010CR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bz\u0010CR\u0019\u0010*\u001a\n\u0012\u0004\u0012\u00020,\u0018\u00010+¢\u0006\b\n\u0000\u001a\u0004\b{\u0010|R\u0015\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\n\n\u0002\u0010G\u001a\u0004\b}\u0010FR\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b~\u0010CR\u0013\u0010!\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u007f\u0010CR\u0014\u0010\"\u001a\u0004\u0018\u00010\u0003¢\u0006\t\n\u0000\u001a\u0005\b\u0080\u0001\u0010CR\u0014\u00101\u001a\u0004\u0018\u00010\u0003¢\u0006\t\n\u0000\u001a\u0005\b\u0081\u0001\u0010CR\u0014\u00100\u001a\u0004\u0018\u00010\u0003¢\u0006\t\n\u0000\u001a\u0005\b\u0082\u0001\u0010C¨\u0006Ã\u0001"}, m86443d2 = {"Lcom/tmall/campus/messager/service/api/OrderResponses;", "Ljava/io/Serializable;", "deviceId", "", "mixBuyerId", "divideKey", "", "isvOrderCreateTime", "isvOrderCloseTime", "rideTime", "remainTimeMsg", "totalAmount", "", "totalAmountYuan", "paymentAmount", "actualPaymentAmountYuan", "fundAmount", "isvOrderId", "bizOrderId", "isvOrderIdStr", "bizOrderIdStr", "payStatus", "isvResModel", "businessType", "isv", "laundryType", "paymentChannel", "payTool", "payToolDesc", "isvServerNo", "payStatusEnum", "refundStatusEnum", "orderDetailStatus", "washDeviceType", "washDeviceTypeDesc", "campusNickName", "phone", "isvResNo", "deviceName", "buildingName", "floorName", "address", "serviceItemDTOList", "", "Lcom/tmall/campus/messager/service/api/ServiceItemDTO;", "campusAreaCode", "campusAreaName", "payTime", "workModeName", "workMode", "fluidDispenserWorkMode", "deviceDetailAddress", "giveOutAmountIsSend", "", "giveOutAmount", "giveOutAmountOperator", "recommendActivityCompensateYuan", "campusAreaInfoId", "campusAreaInfoName", "fulfilStatus", "reservedStatusEnum", "deviceReservedInfoDTO", "firstFileName", TLogEventConst.PARAM_UPLOAD_FILE_COUNT, "gmtCreate", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;)V", "getActualPaymentAmountYuan", "()Ljava/lang/String;", "getAddress", "getBizOrderId", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getBizOrderIdStr", "getBuildingName", "getBusinessType", "getCampusAreaCode", "getCampusAreaInfoId", "getCampusAreaInfoName", "getCampusAreaName", "getCampusNickName", "getDeviceDetailAddress", "getDeviceId", "getDeviceName", "getDeviceReservedInfoDTO", "getDivideKey", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getFileCount", "getFirstFileName", "getFloorName", "getFluidDispenserWorkMode", "getFulfilStatus", "getFundAmount", "getGiveOutAmount", "getGiveOutAmountIsSend", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getGiveOutAmountOperator", "getGmtCreate", "getIsv", "getIsvOrderCloseTime", "getIsvOrderCreateTime", "getIsvOrderId", "getIsvOrderIdStr", "getIsvResModel", "getIsvResNo", "getIsvServerNo", "getLaundryType", "getMixBuyerId", "getOrderDetailStatus", "getPayStatus", "getPayStatusEnum", "getPayTime", "getPayTool", "getPayToolDesc", "getPaymentAmount", "getPaymentChannel", "getPhone", "getRecommendActivityCompensateYuan", "getRefundStatusEnum", "getRemainTimeMsg", "getReservedStatusEnum", "getRideTime", "getServiceItemDTOList", "()Ljava/util/List;", "getTotalAmount", "getTotalAmountYuan", "getWashDeviceType", "getWashDeviceTypeDesc", "getWorkMode", "getWorkModeName", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component2", "component20", "component21", "component22", "component23", "component24", "component25", "component26", "component27", "component28", "component29", "component3", "component30", "component31", "component32", "component33", "component34", "component35", "component36", "component37", "component38", "component39", "component4", "component40", "component41", "component42", "component43", "component44", "component45", "component46", "component47", "component48", "component49", "component5", "component50", "component51", "component52", "component53", "component54", "component55", "component56", "component57", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;)Lcom/tmall/campus/messager/service/api/OrderResponses;", "equals", "other", "", "hashCode", AtomString.ATOM_toString, "biz_messager_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final /* data */ class OrderResponses implements Serializable {

    @Nullable
    private final String actualPaymentAmountYuan;

    @Nullable
    private final String address;

    @Nullable
    private final Long bizOrderId;

    @Nullable
    private final String bizOrderIdStr;

    @Nullable
    private final String buildingName;

    @Nullable
    private final String businessType;

    @Nullable
    private final Long campusAreaCode;

    @Nullable
    private final Long campusAreaInfoId;

    @Nullable
    private final String campusAreaInfoName;

    @Nullable
    private final String campusAreaName;

    @Nullable
    private final String campusNickName;

    @Nullable
    private final String deviceDetailAddress;

    @Nullable
    private final String deviceId;

    @Nullable
    private final String deviceName;

    @Nullable
    private final String deviceReservedInfoDTO;

    @Nullable
    private final Integer divideKey;

    @Nullable
    private final Integer fileCount;

    @Nullable
    private final String firstFileName;

    @Nullable
    private final String floorName;

    @Nullable
    private final String fluidDispenserWorkMode;

    @Nullable
    private final String fulfilStatus;

    @Nullable
    private final String fundAmount;

    @Nullable
    private final Long giveOutAmount;

    @Nullable
    private final Boolean giveOutAmountIsSend;

    @Nullable
    private final String giveOutAmountOperator;

    @Nullable
    private final String gmtCreate;

    @Nullable
    private final String isv;

    @Nullable
    private final String isvOrderCloseTime;

    @Nullable
    private final String isvOrderCreateTime;

    @Nullable
    private final String isvOrderId;

    @Nullable
    private final String isvOrderIdStr;

    @Nullable
    private final String isvResModel;

    @Nullable
    private final String isvResNo;

    @Nullable
    private final String isvServerNo;

    @Nullable
    private final String laundryType;

    @Nullable
    private final String mixBuyerId;

    @Nullable
    private final String orderDetailStatus;

    @Nullable
    private final String payStatus;

    @Nullable
    private final String payStatusEnum;

    @Nullable
    private final String payTime;

    @Nullable
    private final String payTool;

    @Nullable
    private final String payToolDesc;

    @Nullable
    private final Long paymentAmount;

    @Nullable
    private final String paymentChannel;

    @Nullable
    private final String phone;

    @Nullable
    private final String recommendActivityCompensateYuan;

    @Nullable
    private final String refundStatusEnum;

    @Nullable
    private final String remainTimeMsg;

    @Nullable
    private final String reservedStatusEnum;

    @Nullable
    private final String rideTime;

    @Nullable
    private final List<ServiceItemDTO> serviceItemDTOList;

    @Nullable
    private final Long totalAmount;

    @Nullable
    private final String totalAmountYuan;

    @Nullable
    private final String washDeviceType;

    @Nullable
    private final String washDeviceTypeDesc;

    @Nullable
    private final String workMode;

    @Nullable
    private final String workModeName;

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getDeviceId() {
        return this.deviceId;
    }

    @Nullable
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final Long getPaymentAmount() {
        return this.paymentAmount;
    }

    @Nullable
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getActualPaymentAmountYuan() {
        return this.actualPaymentAmountYuan;
    }

    @Nullable
    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getFundAmount() {
        return this.fundAmount;
    }

    @Nullable
    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getIsvOrderId() {
        return this.isvOrderId;
    }

    @Nullable
    /* JADX INFO: renamed from: component14, reason: from getter */
    public final Long getBizOrderId() {
        return this.bizOrderId;
    }

    @Nullable
    /* JADX INFO: renamed from: component15, reason: from getter */
    public final String getIsvOrderIdStr() {
        return this.isvOrderIdStr;
    }

    @Nullable
    /* JADX INFO: renamed from: component16, reason: from getter */
    public final String getBizOrderIdStr() {
        return this.bizOrderIdStr;
    }

    @Nullable
    /* JADX INFO: renamed from: component17, reason: from getter */
    public final String getPayStatus() {
        return this.payStatus;
    }

    @Nullable
    /* JADX INFO: renamed from: component18, reason: from getter */
    public final String getIsvResModel() {
        return this.isvResModel;
    }

    @Nullable
    /* JADX INFO: renamed from: component19, reason: from getter */
    public final String getBusinessType() {
        return this.businessType;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getMixBuyerId() {
        return this.mixBuyerId;
    }

    @Nullable
    /* JADX INFO: renamed from: component20, reason: from getter */
    public final String getIsv() {
        return this.isv;
    }

    @Nullable
    /* JADX INFO: renamed from: component21, reason: from getter */
    public final String getLaundryType() {
        return this.laundryType;
    }

    @Nullable
    /* JADX INFO: renamed from: component22, reason: from getter */
    public final String getPaymentChannel() {
        return this.paymentChannel;
    }

    @Nullable
    /* JADX INFO: renamed from: component23, reason: from getter */
    public final String getPayTool() {
        return this.payTool;
    }

    @Nullable
    /* JADX INFO: renamed from: component24, reason: from getter */
    public final String getPayToolDesc() {
        return this.payToolDesc;
    }

    @Nullable
    /* JADX INFO: renamed from: component25, reason: from getter */
    public final String getIsvServerNo() {
        return this.isvServerNo;
    }

    @Nullable
    /* JADX INFO: renamed from: component26, reason: from getter */
    public final String getPayStatusEnum() {
        return this.payStatusEnum;
    }

    @Nullable
    /* JADX INFO: renamed from: component27, reason: from getter */
    public final String getRefundStatusEnum() {
        return this.refundStatusEnum;
    }

    @Nullable
    /* JADX INFO: renamed from: component28, reason: from getter */
    public final String getOrderDetailStatus() {
        return this.orderDetailStatus;
    }

    @Nullable
    /* JADX INFO: renamed from: component29, reason: from getter */
    public final String getWashDeviceType() {
        return this.washDeviceType;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Integer getDivideKey() {
        return this.divideKey;
    }

    @Nullable
    /* JADX INFO: renamed from: component30, reason: from getter */
    public final String getWashDeviceTypeDesc() {
        return this.washDeviceTypeDesc;
    }

    @Nullable
    /* JADX INFO: renamed from: component31, reason: from getter */
    public final String getCampusNickName() {
        return this.campusNickName;
    }

    @Nullable
    /* JADX INFO: renamed from: component32, reason: from getter */
    public final String getPhone() {
        return this.phone;
    }

    @Nullable
    /* JADX INFO: renamed from: component33, reason: from getter */
    public final String getIsvResNo() {
        return this.isvResNo;
    }

    @Nullable
    /* JADX INFO: renamed from: component34, reason: from getter */
    public final String getDeviceName() {
        return this.deviceName;
    }

    @Nullable
    /* JADX INFO: renamed from: component35, reason: from getter */
    public final String getBuildingName() {
        return this.buildingName;
    }

    @Nullable
    /* JADX INFO: renamed from: component36, reason: from getter */
    public final String getFloorName() {
        return this.floorName;
    }

    @Nullable
    /* JADX INFO: renamed from: component37, reason: from getter */
    public final String getAddress() {
        return this.address;
    }

    @Nullable
    public final List<ServiceItemDTO> component38() {
        return this.serviceItemDTOList;
    }

    @Nullable
    /* JADX INFO: renamed from: component39, reason: from getter */
    public final Long getCampusAreaCode() {
        return this.campusAreaCode;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getIsvOrderCreateTime() {
        return this.isvOrderCreateTime;
    }

    @Nullable
    /* JADX INFO: renamed from: component40, reason: from getter */
    public final String getCampusAreaName() {
        return this.campusAreaName;
    }

    @Nullable
    /* JADX INFO: renamed from: component41, reason: from getter */
    public final String getPayTime() {
        return this.payTime;
    }

    @Nullable
    /* JADX INFO: renamed from: component42, reason: from getter */
    public final String getWorkModeName() {
        return this.workModeName;
    }

    @Nullable
    /* JADX INFO: renamed from: component43, reason: from getter */
    public final String getWorkMode() {
        return this.workMode;
    }

    @Nullable
    /* JADX INFO: renamed from: component44, reason: from getter */
    public final String getFluidDispenserWorkMode() {
        return this.fluidDispenserWorkMode;
    }

    @Nullable
    /* JADX INFO: renamed from: component45, reason: from getter */
    public final String getDeviceDetailAddress() {
        return this.deviceDetailAddress;
    }

    @Nullable
    /* JADX INFO: renamed from: component46, reason: from getter */
    public final Boolean getGiveOutAmountIsSend() {
        return this.giveOutAmountIsSend;
    }

    @Nullable
    /* JADX INFO: renamed from: component47, reason: from getter */
    public final Long getGiveOutAmount() {
        return this.giveOutAmount;
    }

    @Nullable
    /* JADX INFO: renamed from: component48, reason: from getter */
    public final String getGiveOutAmountOperator() {
        return this.giveOutAmountOperator;
    }

    @Nullable
    /* JADX INFO: renamed from: component49, reason: from getter */
    public final String getRecommendActivityCompensateYuan() {
        return this.recommendActivityCompensateYuan;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getIsvOrderCloseTime() {
        return this.isvOrderCloseTime;
    }

    @Nullable
    /* JADX INFO: renamed from: component50, reason: from getter */
    public final Long getCampusAreaInfoId() {
        return this.campusAreaInfoId;
    }

    @Nullable
    /* JADX INFO: renamed from: component51, reason: from getter */
    public final String getCampusAreaInfoName() {
        return this.campusAreaInfoName;
    }

    @Nullable
    /* JADX INFO: renamed from: component52, reason: from getter */
    public final String getFulfilStatus() {
        return this.fulfilStatus;
    }

    @Nullable
    /* JADX INFO: renamed from: component53, reason: from getter */
    public final String getReservedStatusEnum() {
        return this.reservedStatusEnum;
    }

    @Nullable
    /* JADX INFO: renamed from: component54, reason: from getter */
    public final String getDeviceReservedInfoDTO() {
        return this.deviceReservedInfoDTO;
    }

    @Nullable
    /* JADX INFO: renamed from: component55, reason: from getter */
    public final String getFirstFileName() {
        return this.firstFileName;
    }

    @Nullable
    /* JADX INFO: renamed from: component56, reason: from getter */
    public final Integer getFileCount() {
        return this.fileCount;
    }

    @Nullable
    /* JADX INFO: renamed from: component57, reason: from getter */
    public final String getGmtCreate() {
        return this.gmtCreate;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getRideTime() {
        return this.rideTime;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getRemainTimeMsg() {
        return this.remainTimeMsg;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Long getTotalAmount() {
        return this.totalAmount;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getTotalAmountYuan() {
        return this.totalAmountYuan;
    }

    @NotNull
    public final OrderResponses copy(@Nullable String deviceId, @Nullable String mixBuyerId, @Nullable Integer divideKey, @Nullable String isvOrderCreateTime, @Nullable String isvOrderCloseTime, @Nullable String rideTime, @Nullable String remainTimeMsg, @Nullable Long totalAmount, @Nullable String totalAmountYuan, @Nullable Long paymentAmount, @Nullable String actualPaymentAmountYuan, @Nullable String fundAmount, @Nullable String isvOrderId, @Nullable Long bizOrderId, @Nullable String isvOrderIdStr, @Nullable String bizOrderIdStr, @Nullable String payStatus, @Nullable String isvResModel, @Nullable String businessType, @Nullable String isv, @Nullable String laundryType, @Nullable String paymentChannel, @Nullable String payTool, @Nullable String payToolDesc, @Nullable String isvServerNo, @Nullable String payStatusEnum, @Nullable String refundStatusEnum, @Nullable String orderDetailStatus, @Nullable String washDeviceType, @Nullable String washDeviceTypeDesc, @Nullable String campusNickName, @Nullable String phone, @Nullable String isvResNo, @Nullable String deviceName, @Nullable String buildingName, @Nullable String floorName, @Nullable String address, @Nullable List<ServiceItemDTO> serviceItemDTOList, @Nullable Long campusAreaCode, @Nullable String campusAreaName, @Nullable String payTime, @Nullable String workModeName, @Nullable String workMode, @Nullable String fluidDispenserWorkMode, @Nullable String deviceDetailAddress, @Nullable Boolean giveOutAmountIsSend, @Nullable Long giveOutAmount, @Nullable String giveOutAmountOperator, @Nullable String recommendActivityCompensateYuan, @Nullable Long campusAreaInfoId, @Nullable String campusAreaInfoName, @Nullable String fulfilStatus, @Nullable String reservedStatusEnum, @Nullable String deviceReservedInfoDTO, @Nullable String firstFileName, @Nullable Integer fileCount, @Nullable String gmtCreate) {
        return new OrderResponses(deviceId, mixBuyerId, divideKey, isvOrderCreateTime, isvOrderCloseTime, rideTime, remainTimeMsg, totalAmount, totalAmountYuan, paymentAmount, actualPaymentAmountYuan, fundAmount, isvOrderId, bizOrderId, isvOrderIdStr, bizOrderIdStr, payStatus, isvResModel, businessType, isv, laundryType, paymentChannel, payTool, payToolDesc, isvServerNo, payStatusEnum, refundStatusEnum, orderDetailStatus, washDeviceType, washDeviceTypeDesc, campusNickName, phone, isvResNo, deviceName, buildingName, floorName, address, serviceItemDTOList, campusAreaCode, campusAreaName, payTime, workModeName, workMode, fluidDispenserWorkMode, deviceDetailAddress, giveOutAmountIsSend, giveOutAmount, giveOutAmountOperator, recommendActivityCompensateYuan, campusAreaInfoId, campusAreaInfoName, fulfilStatus, reservedStatusEnum, deviceReservedInfoDTO, firstFileName, fileCount, gmtCreate);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrderResponses)) {
            return false;
        }
        OrderResponses orderResponses = (OrderResponses) other;
        return Intrinsics.areEqual(this.deviceId, orderResponses.deviceId) && Intrinsics.areEqual(this.mixBuyerId, orderResponses.mixBuyerId) && Intrinsics.areEqual(this.divideKey, orderResponses.divideKey) && Intrinsics.areEqual(this.isvOrderCreateTime, orderResponses.isvOrderCreateTime) && Intrinsics.areEqual(this.isvOrderCloseTime, orderResponses.isvOrderCloseTime) && Intrinsics.areEqual(this.rideTime, orderResponses.rideTime) && Intrinsics.areEqual(this.remainTimeMsg, orderResponses.remainTimeMsg) && Intrinsics.areEqual(this.totalAmount, orderResponses.totalAmount) && Intrinsics.areEqual(this.totalAmountYuan, orderResponses.totalAmountYuan) && Intrinsics.areEqual(this.paymentAmount, orderResponses.paymentAmount) && Intrinsics.areEqual(this.actualPaymentAmountYuan, orderResponses.actualPaymentAmountYuan) && Intrinsics.areEqual(this.fundAmount, orderResponses.fundAmount) && Intrinsics.areEqual(this.isvOrderId, orderResponses.isvOrderId) && Intrinsics.areEqual(this.bizOrderId, orderResponses.bizOrderId) && Intrinsics.areEqual(this.isvOrderIdStr, orderResponses.isvOrderIdStr) && Intrinsics.areEqual(this.bizOrderIdStr, orderResponses.bizOrderIdStr) && Intrinsics.areEqual(this.payStatus, orderResponses.payStatus) && Intrinsics.areEqual(this.isvResModel, orderResponses.isvResModel) && Intrinsics.areEqual(this.businessType, orderResponses.businessType) && Intrinsics.areEqual(this.isv, orderResponses.isv) && Intrinsics.areEqual(this.laundryType, orderResponses.laundryType) && Intrinsics.areEqual(this.paymentChannel, orderResponses.paymentChannel) && Intrinsics.areEqual(this.payTool, orderResponses.payTool) && Intrinsics.areEqual(this.payToolDesc, orderResponses.payToolDesc) && Intrinsics.areEqual(this.isvServerNo, orderResponses.isvServerNo) && Intrinsics.areEqual(this.payStatusEnum, orderResponses.payStatusEnum) && Intrinsics.areEqual(this.refundStatusEnum, orderResponses.refundStatusEnum) && Intrinsics.areEqual(this.orderDetailStatus, orderResponses.orderDetailStatus) && Intrinsics.areEqual(this.washDeviceType, orderResponses.washDeviceType) && Intrinsics.areEqual(this.washDeviceTypeDesc, orderResponses.washDeviceTypeDesc) && Intrinsics.areEqual(this.campusNickName, orderResponses.campusNickName) && Intrinsics.areEqual(this.phone, orderResponses.phone) && Intrinsics.areEqual(this.isvResNo, orderResponses.isvResNo) && Intrinsics.areEqual(this.deviceName, orderResponses.deviceName) && Intrinsics.areEqual(this.buildingName, orderResponses.buildingName) && Intrinsics.areEqual(this.floorName, orderResponses.floorName) && Intrinsics.areEqual(this.address, orderResponses.address) && Intrinsics.areEqual(this.serviceItemDTOList, orderResponses.serviceItemDTOList) && Intrinsics.areEqual(this.campusAreaCode, orderResponses.campusAreaCode) && Intrinsics.areEqual(this.campusAreaName, orderResponses.campusAreaName) && Intrinsics.areEqual(this.payTime, orderResponses.payTime) && Intrinsics.areEqual(this.workModeName, orderResponses.workModeName) && Intrinsics.areEqual(this.workMode, orderResponses.workMode) && Intrinsics.areEqual(this.fluidDispenserWorkMode, orderResponses.fluidDispenserWorkMode) && Intrinsics.areEqual(this.deviceDetailAddress, orderResponses.deviceDetailAddress) && Intrinsics.areEqual(this.giveOutAmountIsSend, orderResponses.giveOutAmountIsSend) && Intrinsics.areEqual(this.giveOutAmount, orderResponses.giveOutAmount) && Intrinsics.areEqual(this.giveOutAmountOperator, orderResponses.giveOutAmountOperator) && Intrinsics.areEqual(this.recommendActivityCompensateYuan, orderResponses.recommendActivityCompensateYuan) && Intrinsics.areEqual(this.campusAreaInfoId, orderResponses.campusAreaInfoId) && Intrinsics.areEqual(this.campusAreaInfoName, orderResponses.campusAreaInfoName) && Intrinsics.areEqual(this.fulfilStatus, orderResponses.fulfilStatus) && Intrinsics.areEqual(this.reservedStatusEnum, orderResponses.reservedStatusEnum) && Intrinsics.areEqual(this.deviceReservedInfoDTO, orderResponses.deviceReservedInfoDTO) && Intrinsics.areEqual(this.firstFileName, orderResponses.firstFileName) && Intrinsics.areEqual(this.fileCount, orderResponses.fileCount) && Intrinsics.areEqual(this.gmtCreate, orderResponses.gmtCreate);
    }

    public int hashCode() {
        String str = this.deviceId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.mixBuyerId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.divideKey;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        String str3 = this.isvOrderCreateTime;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.isvOrderCloseTime;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.rideTime;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.remainTimeMsg;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        Long l = this.totalAmount;
        int iHashCode8 = (iHashCode7 + (l == null ? 0 : l.hashCode())) * 31;
        String str7 = this.totalAmountYuan;
        int iHashCode9 = (iHashCode8 + (str7 == null ? 0 : str7.hashCode())) * 31;
        Long l2 = this.paymentAmount;
        int iHashCode10 = (iHashCode9 + (l2 == null ? 0 : l2.hashCode())) * 31;
        String str8 = this.actualPaymentAmountYuan;
        int iHashCode11 = (iHashCode10 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.fundAmount;
        int iHashCode12 = (iHashCode11 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.isvOrderId;
        int iHashCode13 = (iHashCode12 + (str10 == null ? 0 : str10.hashCode())) * 31;
        Long l3 = this.bizOrderId;
        int iHashCode14 = (iHashCode13 + (l3 == null ? 0 : l3.hashCode())) * 31;
        String str11 = this.isvOrderIdStr;
        int iHashCode15 = (iHashCode14 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.bizOrderIdStr;
        int iHashCode16 = (iHashCode15 + (str12 == null ? 0 : str12.hashCode())) * 31;
        String str13 = this.payStatus;
        int iHashCode17 = (iHashCode16 + (str13 == null ? 0 : str13.hashCode())) * 31;
        String str14 = this.isvResModel;
        int iHashCode18 = (iHashCode17 + (str14 == null ? 0 : str14.hashCode())) * 31;
        String str15 = this.businessType;
        int iHashCode19 = (iHashCode18 + (str15 == null ? 0 : str15.hashCode())) * 31;
        String str16 = this.isv;
        int iHashCode20 = (iHashCode19 + (str16 == null ? 0 : str16.hashCode())) * 31;
        String str17 = this.laundryType;
        int iHashCode21 = (iHashCode20 + (str17 == null ? 0 : str17.hashCode())) * 31;
        String str18 = this.paymentChannel;
        int iHashCode22 = (iHashCode21 + (str18 == null ? 0 : str18.hashCode())) * 31;
        String str19 = this.payTool;
        int iHashCode23 = (iHashCode22 + (str19 == null ? 0 : str19.hashCode())) * 31;
        String str20 = this.payToolDesc;
        int iHashCode24 = (iHashCode23 + (str20 == null ? 0 : str20.hashCode())) * 31;
        String str21 = this.isvServerNo;
        int iHashCode25 = (iHashCode24 + (str21 == null ? 0 : str21.hashCode())) * 31;
        String str22 = this.payStatusEnum;
        int iHashCode26 = (iHashCode25 + (str22 == null ? 0 : str22.hashCode())) * 31;
        String str23 = this.refundStatusEnum;
        int iHashCode27 = (iHashCode26 + (str23 == null ? 0 : str23.hashCode())) * 31;
        String str24 = this.orderDetailStatus;
        int iHashCode28 = (iHashCode27 + (str24 == null ? 0 : str24.hashCode())) * 31;
        String str25 = this.washDeviceType;
        int iHashCode29 = (iHashCode28 + (str25 == null ? 0 : str25.hashCode())) * 31;
        String str26 = this.washDeviceTypeDesc;
        int iHashCode30 = (iHashCode29 + (str26 == null ? 0 : str26.hashCode())) * 31;
        String str27 = this.campusNickName;
        int iHashCode31 = (iHashCode30 + (str27 == null ? 0 : str27.hashCode())) * 31;
        String str28 = this.phone;
        int iHashCode32 = (iHashCode31 + (str28 == null ? 0 : str28.hashCode())) * 31;
        String str29 = this.isvResNo;
        int iHashCode33 = (iHashCode32 + (str29 == null ? 0 : str29.hashCode())) * 31;
        String str30 = this.deviceName;
        int iHashCode34 = (iHashCode33 + (str30 == null ? 0 : str30.hashCode())) * 31;
        String str31 = this.buildingName;
        int iHashCode35 = (iHashCode34 + (str31 == null ? 0 : str31.hashCode())) * 31;
        String str32 = this.floorName;
        int iHashCode36 = (iHashCode35 + (str32 == null ? 0 : str32.hashCode())) * 31;
        String str33 = this.address;
        int iHashCode37 = (iHashCode36 + (str33 == null ? 0 : str33.hashCode())) * 31;
        List<ServiceItemDTO> list = this.serviceItemDTOList;
        int iHashCode38 = (iHashCode37 + (list == null ? 0 : list.hashCode())) * 31;
        Long l4 = this.campusAreaCode;
        int iHashCode39 = (iHashCode38 + (l4 == null ? 0 : l4.hashCode())) * 31;
        String str34 = this.campusAreaName;
        int iHashCode40 = (iHashCode39 + (str34 == null ? 0 : str34.hashCode())) * 31;
        String str35 = this.payTime;
        int iHashCode41 = (iHashCode40 + (str35 == null ? 0 : str35.hashCode())) * 31;
        String str36 = this.workModeName;
        int iHashCode42 = (iHashCode41 + (str36 == null ? 0 : str36.hashCode())) * 31;
        String str37 = this.workMode;
        int iHashCode43 = (iHashCode42 + (str37 == null ? 0 : str37.hashCode())) * 31;
        String str38 = this.fluidDispenserWorkMode;
        int iHashCode44 = (iHashCode43 + (str38 == null ? 0 : str38.hashCode())) * 31;
        String str39 = this.deviceDetailAddress;
        int iHashCode45 = (iHashCode44 + (str39 == null ? 0 : str39.hashCode())) * 31;
        Boolean bool = this.giveOutAmountIsSend;
        int iHashCode46 = (iHashCode45 + (bool == null ? 0 : bool.hashCode())) * 31;
        Long l5 = this.giveOutAmount;
        int iHashCode47 = (iHashCode46 + (l5 == null ? 0 : l5.hashCode())) * 31;
        String str40 = this.giveOutAmountOperator;
        int iHashCode48 = (iHashCode47 + (str40 == null ? 0 : str40.hashCode())) * 31;
        String str41 = this.recommendActivityCompensateYuan;
        int iHashCode49 = (iHashCode48 + (str41 == null ? 0 : str41.hashCode())) * 31;
        Long l6 = this.campusAreaInfoId;
        int iHashCode50 = (iHashCode49 + (l6 == null ? 0 : l6.hashCode())) * 31;
        String str42 = this.campusAreaInfoName;
        int iHashCode51 = (iHashCode50 + (str42 == null ? 0 : str42.hashCode())) * 31;
        String str43 = this.fulfilStatus;
        int iHashCode52 = (iHashCode51 + (str43 == null ? 0 : str43.hashCode())) * 31;
        String str44 = this.reservedStatusEnum;
        int iHashCode53 = (iHashCode52 + (str44 == null ? 0 : str44.hashCode())) * 31;
        String str45 = this.deviceReservedInfoDTO;
        int iHashCode54 = (iHashCode53 + (str45 == null ? 0 : str45.hashCode())) * 31;
        String str46 = this.firstFileName;
        int iHashCode55 = (iHashCode54 + (str46 == null ? 0 : str46.hashCode())) * 31;
        Integer num2 = this.fileCount;
        int iHashCode56 = (iHashCode55 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str47 = this.gmtCreate;
        return iHashCode56 + (str47 != null ? str47.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "OrderResponses(deviceId=" + this.deviceId + ", mixBuyerId=" + this.mixBuyerId + ", divideKey=" + this.divideKey + ", isvOrderCreateTime=" + this.isvOrderCreateTime + ", isvOrderCloseTime=" + this.isvOrderCloseTime + ", rideTime=" + this.rideTime + ", remainTimeMsg=" + this.remainTimeMsg + ", totalAmount=" + this.totalAmount + ", totalAmountYuan=" + this.totalAmountYuan + ", paymentAmount=" + this.paymentAmount + ", actualPaymentAmountYuan=" + this.actualPaymentAmountYuan + ", fundAmount=" + this.fundAmount + ", isvOrderId=" + this.isvOrderId + ", bizOrderId=" + this.bizOrderId + ", isvOrderIdStr=" + this.isvOrderIdStr + ", bizOrderIdStr=" + this.bizOrderIdStr + ", payStatus=" + this.payStatus + ", isvResModel=" + this.isvResModel + ", businessType=" + this.businessType + ", isv=" + this.isv + ", laundryType=" + this.laundryType + ", paymentChannel=" + this.paymentChannel + ", payTool=" + this.payTool + ", payToolDesc=" + this.payToolDesc + ", isvServerNo=" + this.isvServerNo + ", payStatusEnum=" + this.payStatusEnum + ", refundStatusEnum=" + this.refundStatusEnum + ", orderDetailStatus=" + this.orderDetailStatus + ", washDeviceType=" + this.washDeviceType + ", washDeviceTypeDesc=" + this.washDeviceTypeDesc + ", campusNickName=" + this.campusNickName + ", phone=" + this.phone + ", isvResNo=" + this.isvResNo + ", deviceName=" + this.deviceName + ", buildingName=" + this.buildingName + ", floorName=" + this.floorName + ", address=" + this.address + ", serviceItemDTOList=" + this.serviceItemDTOList + ", campusAreaCode=" + this.campusAreaCode + ", campusAreaName=" + this.campusAreaName + ", payTime=" + this.payTime + ", workModeName=" + this.workModeName + ", workMode=" + this.workMode + ", fluidDispenserWorkMode=" + this.fluidDispenserWorkMode + ", deviceDetailAddress=" + this.deviceDetailAddress + ", giveOutAmountIsSend=" + this.giveOutAmountIsSend + ", giveOutAmount=" + this.giveOutAmount + ", giveOutAmountOperator=" + this.giveOutAmountOperator + ", recommendActivityCompensateYuan=" + this.recommendActivityCompensateYuan + ", campusAreaInfoId=" + this.campusAreaInfoId + ", campusAreaInfoName=" + this.campusAreaInfoName + ", fulfilStatus=" + this.fulfilStatus + ", reservedStatusEnum=" + this.reservedStatusEnum + ", deviceReservedInfoDTO=" + this.deviceReservedInfoDTO + ", firstFileName=" + this.firstFileName + ", fileCount=" + this.fileCount + ", gmtCreate=" + this.gmtCreate + DinamicTokenizer.TokenRPR;
    }

    public OrderResponses(@Nullable String str, @Nullable String str2, @Nullable Integer num, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable Long l, @Nullable String str7, @Nullable Long l2, @Nullable String str8, @Nullable String str9, @Nullable String str10, @Nullable Long l3, @Nullable String str11, @Nullable String str12, @Nullable String str13, @Nullable String str14, @Nullable String str15, @Nullable String str16, @Nullable String str17, @Nullable String str18, @Nullable String str19, @Nullable String str20, @Nullable String str21, @Nullable String str22, @Nullable String str23, @Nullable String str24, @Nullable String str25, @Nullable String str26, @Nullable String str27, @Nullable String str28, @Nullable String str29, @Nullable String str30, @Nullable String str31, @Nullable String str32, @Nullable String str33, @Nullable List<ServiceItemDTO> list, @Nullable Long l4, @Nullable String str34, @Nullable String str35, @Nullable String str36, @Nullable String str37, @Nullable String str38, @Nullable String str39, @Nullable Boolean bool, @Nullable Long l5, @Nullable String str40, @Nullable String str41, @Nullable Long l6, @Nullable String str42, @Nullable String str43, @Nullable String str44, @Nullable String str45, @Nullable String str46, @Nullable Integer num2, @Nullable String str47) {
        this.deviceId = str;
        this.mixBuyerId = str2;
        this.divideKey = num;
        this.isvOrderCreateTime = str3;
        this.isvOrderCloseTime = str4;
        this.rideTime = str5;
        this.remainTimeMsg = str6;
        this.totalAmount = l;
        this.totalAmountYuan = str7;
        this.paymentAmount = l2;
        this.actualPaymentAmountYuan = str8;
        this.fundAmount = str9;
        this.isvOrderId = str10;
        this.bizOrderId = l3;
        this.isvOrderIdStr = str11;
        this.bizOrderIdStr = str12;
        this.payStatus = str13;
        this.isvResModel = str14;
        this.businessType = str15;
        this.isv = str16;
        this.laundryType = str17;
        this.paymentChannel = str18;
        this.payTool = str19;
        this.payToolDesc = str20;
        this.isvServerNo = str21;
        this.payStatusEnum = str22;
        this.refundStatusEnum = str23;
        this.orderDetailStatus = str24;
        this.washDeviceType = str25;
        this.washDeviceTypeDesc = str26;
        this.campusNickName = str27;
        this.phone = str28;
        this.isvResNo = str29;
        this.deviceName = str30;
        this.buildingName = str31;
        this.floorName = str32;
        this.address = str33;
        this.serviceItemDTOList = list;
        this.campusAreaCode = l4;
        this.campusAreaName = str34;
        this.payTime = str35;
        this.workModeName = str36;
        this.workMode = str37;
        this.fluidDispenserWorkMode = str38;
        this.deviceDetailAddress = str39;
        this.giveOutAmountIsSend = bool;
        this.giveOutAmount = l5;
        this.giveOutAmountOperator = str40;
        this.recommendActivityCompensateYuan = str41;
        this.campusAreaInfoId = l6;
        this.campusAreaInfoName = str42;
        this.fulfilStatus = str43;
        this.reservedStatusEnum = str44;
        this.deviceReservedInfoDTO = str45;
        this.firstFileName = str46;
        this.fileCount = num2;
        this.gmtCreate = str47;
    }

    @Nullable
    public final String getDeviceId() {
        return this.deviceId;
    }

    @Nullable
    public final String getMixBuyerId() {
        return this.mixBuyerId;
    }

    @Nullable
    public final Integer getDivideKey() {
        return this.divideKey;
    }

    @Nullable
    public final String getIsvOrderCreateTime() {
        return this.isvOrderCreateTime;
    }

    @Nullable
    public final String getIsvOrderCloseTime() {
        return this.isvOrderCloseTime;
    }

    @Nullable
    public final String getRideTime() {
        return this.rideTime;
    }

    @Nullable
    public final String getRemainTimeMsg() {
        return this.remainTimeMsg;
    }

    @Nullable
    public final Long getTotalAmount() {
        return this.totalAmount;
    }

    @Nullable
    public final String getTotalAmountYuan() {
        return this.totalAmountYuan;
    }

    @Nullable
    public final Long getPaymentAmount() {
        return this.paymentAmount;
    }

    @Nullable
    public final String getActualPaymentAmountYuan() {
        return this.actualPaymentAmountYuan;
    }

    @Nullable
    public final String getFundAmount() {
        return this.fundAmount;
    }

    @Nullable
    public final String getIsvOrderId() {
        return this.isvOrderId;
    }

    @Nullable
    public final Long getBizOrderId() {
        return this.bizOrderId;
    }

    @Nullable
    public final String getIsvOrderIdStr() {
        return this.isvOrderIdStr;
    }

    @Nullable
    public final String getBizOrderIdStr() {
        return this.bizOrderIdStr;
    }

    @Nullable
    public final String getPayStatus() {
        return this.payStatus;
    }

    @Nullable
    public final String getIsvResModel() {
        return this.isvResModel;
    }

    @Nullable
    public final String getBusinessType() {
        return this.businessType;
    }

    @Nullable
    public final String getIsv() {
        return this.isv;
    }

    @Nullable
    public final String getLaundryType() {
        return this.laundryType;
    }

    @Nullable
    public final String getPaymentChannel() {
        return this.paymentChannel;
    }

    @Nullable
    public final String getPayTool() {
        return this.payTool;
    }

    @Nullable
    public final String getPayToolDesc() {
        return this.payToolDesc;
    }

    @Nullable
    public final String getIsvServerNo() {
        return this.isvServerNo;
    }

    @Nullable
    public final String getPayStatusEnum() {
        return this.payStatusEnum;
    }

    @Nullable
    public final String getRefundStatusEnum() {
        return this.refundStatusEnum;
    }

    @Nullable
    public final String getOrderDetailStatus() {
        return this.orderDetailStatus;
    }

    @Nullable
    public final String getWashDeviceType() {
        return this.washDeviceType;
    }

    @Nullable
    public final String getWashDeviceTypeDesc() {
        return this.washDeviceTypeDesc;
    }

    @Nullable
    public final String getCampusNickName() {
        return this.campusNickName;
    }

    @Nullable
    public final String getPhone() {
        return this.phone;
    }

    @Nullable
    public final String getIsvResNo() {
        return this.isvResNo;
    }

    @Nullable
    public final String getDeviceName() {
        return this.deviceName;
    }

    @Nullable
    public final String getBuildingName() {
        return this.buildingName;
    }

    @Nullable
    public final String getFloorName() {
        return this.floorName;
    }

    @Nullable
    public final String getAddress() {
        return this.address;
    }

    @Nullable
    public final List<ServiceItemDTO> getServiceItemDTOList() {
        return this.serviceItemDTOList;
    }

    @Nullable
    public final Long getCampusAreaCode() {
        return this.campusAreaCode;
    }

    @Nullable
    public final String getCampusAreaName() {
        return this.campusAreaName;
    }

    @Nullable
    public final String getPayTime() {
        return this.payTime;
    }

    @Nullable
    public final String getWorkModeName() {
        return this.workModeName;
    }

    @Nullable
    public final String getWorkMode() {
        return this.workMode;
    }

    @Nullable
    public final String getFluidDispenserWorkMode() {
        return this.fluidDispenserWorkMode;
    }

    @Nullable
    public final String getDeviceDetailAddress() {
        return this.deviceDetailAddress;
    }

    @Nullable
    public final Boolean getGiveOutAmountIsSend() {
        return this.giveOutAmountIsSend;
    }

    @Nullable
    public final Long getGiveOutAmount() {
        return this.giveOutAmount;
    }

    @Nullable
    public final String getGiveOutAmountOperator() {
        return this.giveOutAmountOperator;
    }

    @Nullable
    public final String getRecommendActivityCompensateYuan() {
        return this.recommendActivityCompensateYuan;
    }

    @Nullable
    public final Long getCampusAreaInfoId() {
        return this.campusAreaInfoId;
    }

    @Nullable
    public final String getCampusAreaInfoName() {
        return this.campusAreaInfoName;
    }

    @Nullable
    public final String getFulfilStatus() {
        return this.fulfilStatus;
    }

    @Nullable
    public final String getReservedStatusEnum() {
        return this.reservedStatusEnum;
    }

    @Nullable
    public final String getDeviceReservedInfoDTO() {
        return this.deviceReservedInfoDTO;
    }

    @Nullable
    public final String getFirstFileName() {
        return this.firstFileName;
    }

    @Nullable
    public final Integer getFileCount() {
        return this.fileCount;
    }

    @Nullable
    public final String getGmtCreate() {
        return this.gmtCreate;
    }
}
