package com.tmall.campus.home.seckill.timer;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import com.ali.user.mobile.app.constant.UTConstant;
import com.anythink.core.common.p119f.C4576a;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.home.R$styleable;
import com.tmall.campus.utils.extensions.UnitExtensionsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import mtopsdk.common.util.SymbolExpUtil;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: BaseCountdown.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000U\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0003\b\u0084\u0001\n\u0002\u0018\u0002\n\u0002\bg\b\u0010\u0018\u0000 \u0095\u00022\u00020\u0001:\u0002\u0095\u0002B\b¢\u0006\u0005\b\u0094\u0002\u0010\u0004J\u000f\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0005\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0007\u0010\u0004J'\u0010\f\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J!\u0010\u0017\u001a\u00020\u00022\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\r\u0010\u0019\u001a\u00020\u0002¢\u0006\u0004\b\u0019\u0010\u0004J\u000f\u0010\u001a\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u001a\u0010\u0004J\u000f\u0010\u001b\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u001b\u0010\u0004J\u0017\u0010\u001d\u001a\u00020\u00102\u0006\u0010\u001c\u001a\u00020\u0010H\u0004¢\u0006\u0004\b\u001d\u0010\u001eJ7\u0010$\u001a\u00020\u00022\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\"\u001a\u00020\b2\u0006\u0010#\u001a\u00020\bH\u0016¢\u0006\u0004\b$\u0010%J\u0017\u0010(\u001a\u00020\u00022\u0006\u0010'\u001a\u00020&H\u0016¢\u0006\u0004\b(\u0010)J5\u00100\u001a\u00020*2\u0006\u0010+\u001a\u00020*2\u0006\u0010,\u001a\u00020*2\u0006\u0010-\u001a\u00020*2\u0006\u0010.\u001a\u00020*2\u0006\u0010/\u001a\u00020*¢\u0006\u0004\b0\u00101J\r\u00102\u001a\u00020*¢\u0006\u0004\b2\u00103J\r\u00104\u001a\u00020*¢\u0006\u0004\b4\u00103J5\u0010:\u001a\u00020\u00022\u0006\u00105\u001a\u00020\b2\u0006\u00106\u001a\u00020\b2\u0006\u00107\u001a\u00020\b2\u0006\u00108\u001a\u00020\b2\u0006\u00109\u001a\u00020\b¢\u0006\u0004\b:\u0010;J\r\u0010<\u001a\u00020\u0002¢\u0006\u0004\b<\u0010\u0004J\u0015\u0010>\u001a\u00020\u00022\u0006\u0010=\u001a\u00020\u0010¢\u0006\u0004\b>\u0010?J\u0015\u0010A\u001a\u00020\u00022\u0006\u0010@\u001a\u00020\b¢\u0006\u0004\bA\u0010BJ\u0015\u0010D\u001a\u00020\u00022\u0006\u0010C\u001a\u00020*¢\u0006\u0004\bD\u0010EJ\u0015\u0010F\u001a\u00020\u00022\u0006\u0010=\u001a\u00020\u0010¢\u0006\u0004\bF\u0010?J\u0015\u0010G\u001a\u00020\u00022\u0006\u0010@\u001a\u00020\b¢\u0006\u0004\bG\u0010BJ\u0015\u0010H\u001a\u00020\u00022\u0006\u0010C\u001a\u00020*¢\u0006\u0004\bH\u0010EJ\u0017\u0010J\u001a\u00020\u00022\b\u0010I\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\bJ\u0010KJ\u0015\u0010M\u001a\u00020*2\u0006\u0010L\u001a\u00020*¢\u0006\u0004\bM\u0010NJ?\u0010J\u001a\u00020*2\b\u0010O\u001a\u0004\u0018\u00010\u000e2\b\u0010P\u001a\u0004\u0018\u00010\u000e2\b\u0010Q\u001a\u0004\u0018\u00010\u000e2\b\u0010R\u001a\u0004\u0018\u00010\u000e2\b\u0010S\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\bJ\u0010TJ\u0017\u0010V\u001a\u00020\u00022\b\u0010U\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\bV\u0010WJg\u0010a\u001a\u00020*2\b\u0010X\u001a\u0004\u0018\u00010\u00102\b\u0010Y\u001a\u0004\u0018\u00010\u00102\b\u0010Z\u001a\u0004\u0018\u00010\u00102\b\u0010[\u001a\u0004\u0018\u00010\u00102\b\u0010\\\u001a\u0004\u0018\u00010\u00102\b\u0010]\u001a\u0004\u0018\u00010\u00102\b\u0010^\u001a\u0004\u0018\u00010\u00102\b\u0010_\u001a\u0004\u0018\u00010\u00102\b\u0010`\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\ba\u0010bJ\u0015\u0010d\u001a\u00020\u00022\u0006\u0010c\u001a\u00020\b¢\u0006\u0004\bd\u0010BR\"\u0010e\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\be\u0010f\u001a\u0004\bg\u0010h\"\u0004\bi\u0010BR\"\u0010j\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bj\u0010f\u001a\u0004\bk\u0010h\"\u0004\bl\u0010BR\"\u0010m\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bm\u0010f\u001a\u0004\bn\u0010h\"\u0004\bo\u0010BR\"\u0010p\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bp\u0010f\u001a\u0004\bq\u0010h\"\u0004\br\u0010BR\"\u0010s\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bs\u0010f\u001a\u0004\bt\u0010h\"\u0004\bu\u0010BR\"\u0010+\u001a\u00020*8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b+\u0010v\u001a\u0004\b+\u00103\"\u0004\bw\u0010ER\"\u0010,\u001a\u00020*8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b,\u0010v\u001a\u0004\b,\u00103\"\u0004\bx\u0010ER\"\u0010-\u001a\u00020*8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b-\u0010v\u001a\u0004\b-\u00103\"\u0004\by\u0010ER\"\u0010.\u001a\u00020*8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b.\u0010v\u001a\u0004\b.\u00103\"\u0004\bz\u0010ER\"\u0010/\u001a\u00020*8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b/\u0010v\u001a\u0004\b/\u00103\"\u0004\b{\u0010ER\"\u0010L\u001a\u00020*8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bL\u0010v\u001a\u0004\bL\u00103\"\u0004\bM\u0010ER\"\u0010|\u001a\u00020*8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b|\u0010v\u001a\u0004\b}\u00103\"\u0004\b~\u0010ER$\u0010\u007f\u001a\u00020*8\u0006@\u0006X\u0086\u000e¢\u0006\u0014\n\u0004\b\u007f\u0010v\u001a\u0005\b\u0080\u0001\u00103\"\u0005\b\u0081\u0001\u0010ER+\u0010\u0082\u0001\u001a\u0004\u0018\u00010\u00138\u0004@\u0004X\u0084\u000e¢\u0006\u0018\n\u0006\b\u0082\u0001\u0010\u0083\u0001\u001a\u0006\b\u0084\u0001\u0010\u0085\u0001\"\u0006\b\u0086\u0001\u0010\u0087\u0001R*\u0010\u0088\u0001\u001a\u0004\u0018\u00010\u000e8\u0004@\u0004X\u0084\u000e¢\u0006\u0017\n\u0006\b\u0088\u0001\u0010\u0089\u0001\u001a\u0006\b\u008a\u0001\u0010\u008b\u0001\"\u0005\b\u008c\u0001\u0010KR*\u0010\u008d\u0001\u001a\u0004\u0018\u00010\u000e8\u0004@\u0004X\u0084\u000e¢\u0006\u0017\n\u0006\b\u008d\u0001\u0010\u0089\u0001\u001a\u0006\b\u008e\u0001\u0010\u008b\u0001\"\u0005\b\u008f\u0001\u0010KR*\u0010\u0090\u0001\u001a\u0004\u0018\u00010\u000e8\u0004@\u0004X\u0084\u000e¢\u0006\u0017\n\u0006\b\u0090\u0001\u0010\u0089\u0001\u001a\u0006\b\u0091\u0001\u0010\u008b\u0001\"\u0005\b\u0092\u0001\u0010KR*\u0010\u0093\u0001\u001a\u0004\u0018\u00010\u000e8\u0004@\u0004X\u0084\u000e¢\u0006\u0017\n\u0006\b\u0093\u0001\u0010\u0089\u0001\u001a\u0006\b\u0094\u0001\u0010\u008b\u0001\"\u0005\b\u0095\u0001\u0010KR*\u0010\u0096\u0001\u001a\u0004\u0018\u00010\u000e8\u0004@\u0004X\u0084\u000e¢\u0006\u0017\n\u0006\b\u0096\u0001\u0010\u0089\u0001\u001a\u0006\b\u0097\u0001\u0010\u008b\u0001\"\u0005\b\u0098\u0001\u0010KR*\u0010\u0099\u0001\u001a\u0004\u0018\u00010\u000e8\u0004@\u0004X\u0084\u000e¢\u0006\u0017\n\u0006\b\u0099\u0001\u0010\u0089\u0001\u001a\u0006\b\u009a\u0001\u0010\u008b\u0001\"\u0005\b\u009b\u0001\u0010KR*\u0010\u009c\u0001\u001a\u0004\u0018\u00010\u00108\u0004@\u0004X\u0084\u000e¢\u0006\u0017\n\u0006\b\u009c\u0001\u0010\u009d\u0001\u001a\u0006\b\u009e\u0001\u0010\u009f\u0001\"\u0005\b \u0001\u0010WR*\u0010¡\u0001\u001a\u0004\u0018\u00010\u00108\u0004@\u0004X\u0084\u000e¢\u0006\u0017\n\u0006\b¡\u0001\u0010\u009d\u0001\u001a\u0006\b¢\u0001\u0010\u009f\u0001\"\u0005\b£\u0001\u0010WR*\u0010¤\u0001\u001a\u0004\u0018\u00010\u00108\u0004@\u0004X\u0084\u000e¢\u0006\u0017\n\u0006\b¤\u0001\u0010\u009d\u0001\u001a\u0006\b¥\u0001\u0010\u009f\u0001\"\u0005\b¦\u0001\u0010WR*\u0010§\u0001\u001a\u0004\u0018\u00010\u00108\u0004@\u0004X\u0084\u000e¢\u0006\u0017\n\u0006\b§\u0001\u0010\u009d\u0001\u001a\u0006\b¨\u0001\u0010\u009f\u0001\"\u0005\b©\u0001\u0010WR*\u0010ª\u0001\u001a\u0004\u0018\u00010\u00108\u0004@\u0004X\u0084\u000e¢\u0006\u0017\n\u0006\bª\u0001\u0010\u009d\u0001\u001a\u0006\b«\u0001\u0010\u009f\u0001\"\u0005\b¬\u0001\u0010WR&\u0010\u00ad\u0001\u001a\u00020*8\u0004@\u0004X\u0084\u000e¢\u0006\u0015\n\u0005\b\u00ad\u0001\u0010v\u001a\u0005\b\u00ad\u0001\u00103\"\u0005\b®\u0001\u0010ER,\u0010°\u0001\u001a\u0005\u0018\u00010¯\u00018\u0004@\u0004X\u0084\u000e¢\u0006\u0018\n\u0006\b°\u0001\u0010±\u0001\u001a\u0006\b²\u0001\u0010³\u0001\"\u0006\b´\u0001\u0010µ\u0001R,\u0010¶\u0001\u001a\u0005\u0018\u00010¯\u00018\u0004@\u0004X\u0084\u000e¢\u0006\u0018\n\u0006\b¶\u0001\u0010±\u0001\u001a\u0006\b·\u0001\u0010³\u0001\"\u0006\b¸\u0001\u0010µ\u0001R,\u0010¹\u0001\u001a\u0005\u0018\u00010¯\u00018\u0004@\u0004X\u0084\u000e¢\u0006\u0018\n\u0006\b¹\u0001\u0010±\u0001\u001a\u0006\bº\u0001\u0010³\u0001\"\u0006\b»\u0001\u0010µ\u0001R(\u0010¼\u0001\u001a\u00020\u00108\u0004@\u0004X\u0084\u000e¢\u0006\u0017\n\u0006\b¼\u0001\u0010½\u0001\u001a\u0006\b¾\u0001\u0010¿\u0001\"\u0005\bÀ\u0001\u0010?R(\u0010Á\u0001\u001a\u00020\u00108\u0004@\u0004X\u0084\u000e¢\u0006\u0017\n\u0006\bÁ\u0001\u0010½\u0001\u001a\u0006\bÂ\u0001\u0010¿\u0001\"\u0005\bÃ\u0001\u0010?R(\u0010Ä\u0001\u001a\u00020\u00108\u0004@\u0004X\u0084\u000e¢\u0006\u0017\n\u0006\bÄ\u0001\u0010½\u0001\u001a\u0006\bÅ\u0001\u0010¿\u0001\"\u0005\bÆ\u0001\u0010?R(\u0010Ç\u0001\u001a\u00020\u00108\u0004@\u0004X\u0084\u000e¢\u0006\u0017\n\u0006\bÇ\u0001\u0010½\u0001\u001a\u0006\bÈ\u0001\u0010¿\u0001\"\u0005\bÉ\u0001\u0010?R(\u0010Ê\u0001\u001a\u00020\u00108\u0004@\u0004X\u0084\u000e¢\u0006\u0017\n\u0006\bÊ\u0001\u0010½\u0001\u001a\u0006\bË\u0001\u0010¿\u0001\"\u0005\bÌ\u0001\u0010?R(\u0010Í\u0001\u001a\u00020\u00108\u0004@\u0004X\u0084\u000e¢\u0006\u0017\n\u0006\bÍ\u0001\u0010½\u0001\u001a\u0006\bÎ\u0001\u0010¿\u0001\"\u0005\bÏ\u0001\u0010?R(\u0010Ð\u0001\u001a\u00020\u00108\u0004@\u0004X\u0084\u000e¢\u0006\u0017\n\u0006\bÐ\u0001\u0010½\u0001\u001a\u0006\bÑ\u0001\u0010¿\u0001\"\u0005\bÒ\u0001\u0010?R(\u0010Ó\u0001\u001a\u00020\u00108\u0004@\u0004X\u0084\u000e¢\u0006\u0017\n\u0006\bÓ\u0001\u0010½\u0001\u001a\u0006\bÔ\u0001\u0010¿\u0001\"\u0005\bÕ\u0001\u0010?R(\u0010Ö\u0001\u001a\u00020\u00108\u0004@\u0004X\u0084\u000e¢\u0006\u0017\n\u0006\bÖ\u0001\u0010½\u0001\u001a\u0006\b×\u0001\u0010¿\u0001\"\u0005\bØ\u0001\u0010?R(\u0010Ù\u0001\u001a\u00020\u00108\u0004@\u0004X\u0084\u000e¢\u0006\u0017\n\u0006\bÙ\u0001\u0010½\u0001\u001a\u0006\bÚ\u0001\u0010¿\u0001\"\u0005\bÛ\u0001\u0010?R*\u0010Ü\u0001\u001a\u0004\u0018\u00010\u00108\u0004@\u0004X\u0084\u000e¢\u0006\u0017\n\u0006\bÜ\u0001\u0010\u009d\u0001\u001a\u0006\bÝ\u0001\u0010\u009f\u0001\"\u0005\bÞ\u0001\u0010WR*\u0010ß\u0001\u001a\u0004\u0018\u00010\u00108\u0004@\u0004X\u0084\u000e¢\u0006\u0017\n\u0006\bß\u0001\u0010\u009d\u0001\u001a\u0006\bà\u0001\u0010\u009f\u0001\"\u0005\bá\u0001\u0010WR*\u0010â\u0001\u001a\u0004\u0018\u00010\u00108\u0004@\u0004X\u0084\u000e¢\u0006\u0017\n\u0006\bâ\u0001\u0010\u009d\u0001\u001a\u0006\bã\u0001\u0010\u009f\u0001\"\u0005\bä\u0001\u0010WR*\u0010å\u0001\u001a\u0004\u0018\u00010\u00108\u0004@\u0004X\u0084\u000e¢\u0006\u0017\n\u0006\bå\u0001\u0010\u009d\u0001\u001a\u0006\bæ\u0001\u0010\u009f\u0001\"\u0005\bç\u0001\u0010WR*\u0010è\u0001\u001a\u0004\u0018\u00010\u00108\u0004@\u0004X\u0084\u000e¢\u0006\u0017\n\u0006\bè\u0001\u0010\u009d\u0001\u001a\u0006\bé\u0001\u0010\u009f\u0001\"\u0005\bê\u0001\u0010WR(\u0010ë\u0001\u001a\u00020\u00108\u0004@\u0004X\u0084\u000e¢\u0006\u0017\n\u0006\bë\u0001\u0010½\u0001\u001a\u0006\bì\u0001\u0010¿\u0001\"\u0005\bí\u0001\u0010?R(\u0010î\u0001\u001a\u00020\u00108\u0004@\u0004X\u0084\u000e¢\u0006\u0017\n\u0006\bî\u0001\u0010½\u0001\u001a\u0006\bï\u0001\u0010¿\u0001\"\u0005\bð\u0001\u0010?R(\u0010ñ\u0001\u001a\u00020\u00108\u0004@\u0004X\u0084\u000e¢\u0006\u0017\n\u0006\bñ\u0001\u0010½\u0001\u001a\u0006\bò\u0001\u0010¿\u0001\"\u0005\bó\u0001\u0010?R&\u0010ô\u0001\u001a\u00020\b8\u0004@\u0004X\u0084\u000e¢\u0006\u0015\n\u0005\bô\u0001\u0010f\u001a\u0005\bõ\u0001\u0010h\"\u0005\bö\u0001\u0010BR\u0018\u0010÷\u0001\u001a\u00020*8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b÷\u0001\u0010vR\u0018\u0010ø\u0001\u001a\u00020*8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bø\u0001\u0010vR\u0018\u0010ù\u0001\u001a\u00020*8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bù\u0001\u0010vR\u0018\u0010ú\u0001\u001a\u00020*8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bú\u0001\u0010vR\u0018\u0010û\u0001\u001a\u00020*8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bû\u0001\u0010vR\u0018\u0010ü\u0001\u001a\u00020*8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bü\u0001\u0010vR\u0019\u0010ý\u0001\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bý\u0001\u0010½\u0001R\u0018\u0010þ\u0001\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bþ\u0001\u0010fR\u0019\u0010ÿ\u0001\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÿ\u0001\u0010½\u0001R\u0018\u0010\u0080\u0002\u001a\u00020*8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0080\u0002\u0010vR\u0018\u0010\u0081\u0002\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0081\u0002\u0010fR\u0019\u0010\u0082\u0002\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0082\u0002\u0010½\u0001R\u0018\u0010\u0083\u0002\u001a\u00020*8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0083\u0002\u0010vR\u0019\u0010\u0084\u0002\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0084\u0002\u0010½\u0001R\u0019\u0010\u0085\u0002\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0085\u0002\u0010½\u0001R\u0019\u0010\u0086\u0002\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0086\u0002\u0010½\u0001R\u0019\u0010\u0087\u0002\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0087\u0002\u0010½\u0001R\u0019\u0010\u0088\u0002\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0088\u0002\u0010½\u0001R\u0019\u0010\u0089\u0002\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0089\u0002\u0010½\u0001R\u0019\u0010\u008a\u0002\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008a\u0002\u0010½\u0001R\u0019\u0010\u008b\u0002\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008b\u0002\u0010½\u0001R\u0019\u0010\u008c\u0002\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008c\u0002\u0010½\u0001R\u0019\u0010\u008d\u0002\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008d\u0002\u0010½\u0001R\u0019\u0010\u008e\u0002\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008e\u0002\u0010½\u0001R\u0019\u0010\u008f\u0002\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008f\u0002\u0010½\u0001R\u001b\u0010\u0090\u0002\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0090\u0002\u0010\u0089\u0001R\u001b\u0010\u0091\u0002\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0091\u0002\u0010\u0089\u0001R\u0015\u0010\"\u001a\u00020\b8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b\u0092\u0002\u0010hR\u0015\u0010#\u001a\u00020\b8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b\u0093\u0002\u0010h¨\u0006\u0096\u0002"}, m86443d2 = {"Lcom/tmall/campus/home/seckill/timer/BaseCountdown;", "", "", "initSuffixBase", "()V", "initTempSuffixMargin", "initSuffix", "initSuffixMargin", "", "viewHeight", "viewPaddingTop", "viewPaddingBottom", "initTimeTextBaseline", "(III)V", "", "suffixText", "", "getSuffixTextBaseLine", "(Ljava/lang/String;)F", "Landroid/content/Context;", AtomString.ATOM_EXT_context, "Landroid/content/res/TypedArray;", "typedArray", "initStyleAttr", "(Landroid/content/Context;Landroid/content/res/TypedArray;)V", "initialize", "initPaint", "initTimeTextBaseInfo", "timeWidth", "getAllContentWidthBase", "(F)F", "Landroid/view/View;", "v", "viewWidth", "allContentWidth", "allContentHeight", "onMeasure", "(Landroid/view/View;IIII)V", "Landroid/graphics/Canvas;", "canvas", "onDraw", "(Landroid/graphics/Canvas;)V", "", "isShowDay", "isShowHour", "isShowMinute", "isShowSecond", "isShowMillisecond", "refTimeShow", "(ZZZZZ)Z", "handlerAutoShowTime", "()Z", "handlerDayLargeNinetyNine", C4576a.a.f11999k, C4576a.a.f12000l, "minute", "second", "millisecond", "setTimes", "(IIIII)V", "reLayout", "textSize", "setTimeTextSize", "(F)V", "textColor", "setTimeTextColor", "(I)V", "isBold", "setTimeTextBold", "(Z)V", "setSuffixTextSize", "setSuffixTextColor", "setSuffixTextBold", "suffix", "setSuffix", "(Ljava/lang/String;)V", "isConvertDaysToHours", "setConvertDaysToHours", "(Z)Z", "suffixDay", "suffixHour", "suffixMinute", "suffixSecond", "suffixMillisecond", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Z", "suffixLRMargin", "setSuffixLRMargin", "(Ljava/lang/Float;)V", "suffixDayMarginL", "suffixDayMarginR", "suffixHourMarginL", "suffixHourMarginR", "suffixMinuteMarginL", "suffixMinuteMarginR", "suffixSecondMarginL", "suffixSecondMarginR", "suffixMillisecondMarginL", "setSuffixMargin", "(Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;)Z", "suffixGravity", "setSuffixGravity", "mDay", "I", "getMDay", "()I", "setMDay", "mHour", "getMHour", "setMHour", "mMinute", "getMMinute", "setMMinute", "mSecond", "getMSecond", "setMSecond", "mMillisecond", "getMMillisecond", "setMMillisecond", "Z", "setShowDay", "setShowHour", "setShowMinute", "setShowSecond", "setShowMillisecond", "mHasSetIsShowDay", "getMHasSetIsShowDay", "setMHasSetIsShowDay", "mHasSetIsShowHour", "getMHasSetIsShowHour", "setMHasSetIsShowHour", "mContext", "Landroid/content/Context;", "getMContext", "()Landroid/content/Context;", "setMContext", "(Landroid/content/Context;)V", "mSuffix", "Ljava/lang/String;", "getMSuffix", "()Ljava/lang/String;", "setMSuffix", "mSuffixDay", "getMSuffixDay", "setMSuffixDay", "mSuffixHour", "getMSuffixHour", "setMSuffixHour", "mSuffixMinute", "getMSuffixMinute", "setMSuffixMinute", "mSuffixSecond", "getMSuffixSecond", "setMSuffixSecond", "mSuffixMillisecond", "getMSuffixMillisecond", "setMSuffixMillisecond", "mSuffixDayTextWidth", "Ljava/lang/Float;", "getMSuffixDayTextWidth", "()Ljava/lang/Float;", "setMSuffixDayTextWidth", "mSuffixHourTextWidth", "getMSuffixHourTextWidth", "setMSuffixHourTextWidth", "mSuffixMinuteTextWidth", "getMSuffixMinuteTextWidth", "setMSuffixMinuteTextWidth", "mSuffixSecondTextWidth", "getMSuffixSecondTextWidth", "setMSuffixSecondTextWidth", "mSuffixMillisecondTextWidth", "getMSuffixMillisecondTextWidth", "setMSuffixMillisecondTextWidth", "isDayLargeNinetyNine", "setDayLargeNinetyNine", "Landroid/graphics/Paint;", "mTimeTextPaint", "Landroid/graphics/Paint;", "getMTimeTextPaint", "()Landroid/graphics/Paint;", "setMTimeTextPaint", "(Landroid/graphics/Paint;)V", "mSuffixTextPaint", "getMSuffixTextPaint", "setMSuffixTextPaint", "mMeasureHourWidthPaint", "getMMeasureHourWidthPaint", "setMMeasureHourWidthPaint", "mLeftPaddingSize", UTConstant.Args.UT_SUCCESS_F, "getMLeftPaddingSize", "()F", "setMLeftPaddingSize", "mSuffixDayLeftMargin", "getMSuffixDayLeftMargin", "setMSuffixDayLeftMargin", "mSuffixDayRightMargin", "getMSuffixDayRightMargin", "setMSuffixDayRightMargin", "mSuffixSecondLeftMargin", "getMSuffixSecondLeftMargin", "setMSuffixSecondLeftMargin", "mSuffixSecondRightMargin", "getMSuffixSecondRightMargin", "setMSuffixSecondRightMargin", "mSuffixHourLeftMargin", "getMSuffixHourLeftMargin", "setMSuffixHourLeftMargin", "mSuffixHourRightMargin", "getMSuffixHourRightMargin", "setMSuffixHourRightMargin", "mSuffixMinuteLeftMargin", "getMSuffixMinuteLeftMargin", "setMSuffixMinuteLeftMargin", "mSuffixMinuteRightMargin", "getMSuffixMinuteRightMargin", "setMSuffixMinuteRightMargin", "mSuffixMillisecondLeftMargin", "getMSuffixMillisecondLeftMargin", "setMSuffixMillisecondLeftMargin", "mSuffixDayTextBaseline", "getMSuffixDayTextBaseline", "setMSuffixDayTextBaseline", "mSuffixHourTextBaseline", "getMSuffixHourTextBaseline", "setMSuffixHourTextBaseline", "mSuffixMinuteTextBaseline", "getMSuffixMinuteTextBaseline", "setMSuffixMinuteTextBaseline", "mSuffixSecondTextBaseline", "getMSuffixSecondTextBaseline", "setMSuffixSecondTextBaseline", "mSuffixMillisecondTextBaseline", "getMSuffixMillisecondTextBaseline", "setMSuffixMillisecondTextBaseline", "mTimeTextWidth", "getMTimeTextWidth", "setMTimeTextWidth", "mTimeTextHeight", "getMTimeTextHeight", "setMTimeTextHeight", "mTimeTextBottom", "getMTimeTextBottom", "setMTimeTextBottom", "mSuffixGravity", "getMSuffixGravity", "setMSuffixGravity", "hasSetSuffixDay", "hasSetSuffixHour", "hasSetSuffixMinute", "hasSetSuffixSecond", "hasSetSuffixMillisecond", "hasCustomSomeSuffix", "mSuffixLRMargin", "mTimeTextColor", "mTimeTextSize", "isTimeTextBold", "mSuffixTextColor", "mSuffixTextSize", "isSuffixTextBold", "mDayTimeTextWidth", "mHourTimeTextWidth", "mTimeTextBaseline", "mTempSuffixDayLeftMargin", "mTempSuffixDayRightMargin", "mTempSuffixHourLeftMargin", "mTempSuffixHourRightMargin", "mTempSuffixMinuteLeftMargin", "mTempSuffixMinuteRightMargin", "mTempSuffixSecondLeftMargin", "mTempSuffixSecondRightMargin", "mTempSuffixMillisecondLeftMargin", "mTempSuffixMinute", "mTempSuffixSecond", "getAllContentWidth", "getAllContentHeight", "<init>", "Companion", "biz_home_release"}, m86444k = 1, m86445mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nBaseCountdown.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BaseCountdown.kt\ncom/tmall/campus/home/seckill/timer/BaseCountdown\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,864:1\n1#2:865\n*E\n"})
public class BaseCountdown {
    public boolean hasCustomSomeSuffix;
    public boolean hasSetSuffixDay;
    public boolean hasSetSuffixHour;
    public boolean hasSetSuffixMillisecond;
    public boolean hasSetSuffixMinute;
    public boolean hasSetSuffixSecond;
    public boolean isConvertDaysToHours;
    public boolean isDayLargeNinetyNine;
    public boolean isShowDay;
    public boolean isShowHour;
    public boolean isShowMillisecond;
    public boolean isShowMinute;
    public boolean isShowSecond;
    public boolean isSuffixTextBold;
    public boolean isTimeTextBold;

    @Nullable
    public Context mContext;
    public int mDay;
    public float mDayTimeTextWidth;
    public boolean mHasSetIsShowDay;
    public boolean mHasSetIsShowHour;
    public int mHour;
    public float mHourTimeTextWidth;
    public float mLeftPaddingSize;

    @Nullable
    public Paint mMeasureHourWidthPaint;
    public int mMillisecond;
    public int mMinute;
    public int mSecond;

    @Nullable
    public String mSuffix;

    @Nullable
    public String mSuffixDay;
    public float mSuffixDayLeftMargin;
    public float mSuffixDayRightMargin;

    @Nullable
    public Float mSuffixDayTextBaseline;

    @Nullable
    public Float mSuffixDayTextWidth;
    public int mSuffixGravity;

    @Nullable
    public String mSuffixHour;
    public float mSuffixHourLeftMargin;
    public float mSuffixHourRightMargin;

    @Nullable
    public Float mSuffixHourTextBaseline;

    @Nullable
    public Float mSuffixHourTextWidth;
    public float mSuffixLRMargin;

    @Nullable
    public String mSuffixMillisecond;
    public float mSuffixMillisecondLeftMargin;

    @Nullable
    public Float mSuffixMillisecondTextBaseline;

    @Nullable
    public Float mSuffixMillisecondTextWidth;

    @Nullable
    public String mSuffixMinute;
    public float mSuffixMinuteLeftMargin;
    public float mSuffixMinuteRightMargin;

    @Nullable
    public Float mSuffixMinuteTextBaseline;

    @Nullable
    public Float mSuffixMinuteTextWidth;

    @Nullable
    public String mSuffixSecond;
    public float mSuffixSecondLeftMargin;
    public float mSuffixSecondRightMargin;

    @Nullable
    public Float mSuffixSecondTextBaseline;

    @Nullable
    public Float mSuffixSecondTextWidth;
    public int mSuffixTextColor;

    @Nullable
    public Paint mSuffixTextPaint;
    public float mSuffixTextSize;
    public float mTempSuffixDayLeftMargin;
    public float mTempSuffixDayRightMargin;
    public float mTempSuffixHourLeftMargin;
    public float mTempSuffixHourRightMargin;
    public float mTempSuffixMillisecondLeftMargin;

    @Nullable
    public String mTempSuffixMinute;
    public float mTempSuffixMinuteLeftMargin;
    public float mTempSuffixMinuteRightMargin;

    @Nullable
    public String mTempSuffixSecond;
    public float mTempSuffixSecondLeftMargin;
    public float mTempSuffixSecondRightMargin;
    public float mTimeTextBaseline;
    public float mTimeTextBottom;
    public int mTimeTextColor;
    public float mTimeTextHeight;

    @Nullable
    public Paint mTimeTextPaint;
    public float mTimeTextSize;
    public float mTimeTextWidth;

    public BaseCountdown() {
        Float fValueOf = Float.valueOf(0.0f);
        this.mSuffixDayTextWidth = fValueOf;
        this.mSuffixHourTextWidth = fValueOf;
        this.mSuffixMinuteTextWidth = fValueOf;
        this.mSuffixSecondTextWidth = fValueOf;
        this.mSuffixMillisecondTextWidth = fValueOf;
        this.mSuffixDayTextBaseline = fValueOf;
        this.mSuffixHourTextBaseline = fValueOf;
        this.mSuffixMinuteTextBaseline = fValueOf;
        this.mSuffixSecondTextBaseline = fValueOf;
        this.mSuffixMillisecondTextBaseline = fValueOf;
    }

    public final int getMDay() {
        return this.mDay;
    }

    public final int getMHour() {
        return this.mHour;
    }

    public final int getMMinute() {
        return this.mMinute;
    }

    public final int getMSecond() {
        return this.mSecond;
    }

    public final int getMMillisecond() {
        return this.mMillisecond;
    }

    /* JADX INFO: renamed from: isShowDay, reason: from getter */
    public final boolean getIsShowDay() {
        return this.isShowDay;
    }

    /* JADX INFO: renamed from: isShowHour, reason: from getter */
    public final boolean getIsShowHour() {
        return this.isShowHour;
    }

    /* JADX INFO: renamed from: isShowMinute, reason: from getter */
    public final boolean getIsShowMinute() {
        return this.isShowMinute;
    }

    /* JADX INFO: renamed from: isShowSecond, reason: from getter */
    public final boolean getIsShowSecond() {
        return this.isShowSecond;
    }

    /* JADX INFO: renamed from: isShowMillisecond, reason: from getter */
    public final boolean getIsShowMillisecond() {
        return this.isShowMillisecond;
    }

    /* JADX INFO: renamed from: isConvertDaysToHours, reason: from getter */
    public final boolean getIsConvertDaysToHours() {
        return this.isConvertDaysToHours;
    }

    public final void setMHasSetIsShowDay(boolean z) {
        this.mHasSetIsShowDay = z;
    }

    public final void setMHasSetIsShowHour(boolean z) {
        this.mHasSetIsShowHour = z;
    }

    @Nullable
    public final String getMSuffixDay() {
        return this.mSuffixDay;
    }

    @Nullable
    public final String getMSuffixHour() {
        return this.mSuffixHour;
    }

    @Nullable
    public final String getMSuffixMinute() {
        return this.mSuffixMinute;
    }

    @Nullable
    public final String getMSuffixSecond() {
        return this.mSuffixSecond;
    }

    @Nullable
    public final String getMSuffixMillisecond() {
        return this.mSuffixMillisecond;
    }

    @Nullable
    public final Float getMSuffixDayTextWidth() {
        return this.mSuffixDayTextWidth;
    }

    @Nullable
    public final Float getMSuffixHourTextWidth() {
        return this.mSuffixHourTextWidth;
    }

    @Nullable
    public final Float getMSuffixMinuteTextWidth() {
        return this.mSuffixMinuteTextWidth;
    }

    @Nullable
    public final Float getMSuffixSecondTextWidth() {
        return this.mSuffixSecondTextWidth;
    }

    @Nullable
    public final Float getMSuffixMillisecondTextWidth() {
        return this.mSuffixMillisecondTextWidth;
    }

    /* JADX INFO: renamed from: isDayLargeNinetyNine, reason: from getter */
    public final boolean getIsDayLargeNinetyNine() {
        return this.isDayLargeNinetyNine;
    }

    @Nullable
    public final Paint getMTimeTextPaint() {
        return this.mTimeTextPaint;
    }

    @Nullable
    public final Paint getMSuffixTextPaint() {
        return this.mSuffixTextPaint;
    }

    public final float getMLeftPaddingSize() {
        return this.mLeftPaddingSize;
    }

    public final void setMLeftPaddingSize(float f) {
        this.mLeftPaddingSize = f;
    }

    public final float getMSuffixDayLeftMargin() {
        return this.mSuffixDayLeftMargin;
    }

    public final float getMSuffixDayRightMargin() {
        return this.mSuffixDayRightMargin;
    }

    public final float getMSuffixSecondLeftMargin() {
        return this.mSuffixSecondLeftMargin;
    }

    public final float getMSuffixSecondRightMargin() {
        return this.mSuffixSecondRightMargin;
    }

    public final float getMSuffixHourLeftMargin() {
        return this.mSuffixHourLeftMargin;
    }

    public final float getMSuffixHourRightMargin() {
        return this.mSuffixHourRightMargin;
    }

    public final float getMSuffixMinuteLeftMargin() {
        return this.mSuffixMinuteLeftMargin;
    }

    public final float getMSuffixMinuteRightMargin() {
        return this.mSuffixMinuteRightMargin;
    }

    public final float getMSuffixMillisecondLeftMargin() {
        return this.mSuffixMillisecondLeftMargin;
    }

    @Nullable
    public final Float getMSuffixDayTextBaseline() {
        return this.mSuffixDayTextBaseline;
    }

    public final void setMSuffixDayTextBaseline(@Nullable Float f) {
        this.mSuffixDayTextBaseline = f;
    }

    @Nullable
    public final Float getMSuffixHourTextBaseline() {
        return this.mSuffixHourTextBaseline;
    }

    public final void setMSuffixHourTextBaseline(@Nullable Float f) {
        this.mSuffixHourTextBaseline = f;
    }

    @Nullable
    public final Float getMSuffixMinuteTextBaseline() {
        return this.mSuffixMinuteTextBaseline;
    }

    public final void setMSuffixMinuteTextBaseline(@Nullable Float f) {
        this.mSuffixMinuteTextBaseline = f;
    }

    @Nullable
    public final Float getMSuffixSecondTextBaseline() {
        return this.mSuffixSecondTextBaseline;
    }

    public final void setMSuffixSecondTextBaseline(@Nullable Float f) {
        this.mSuffixSecondTextBaseline = f;
    }

    @Nullable
    public final Float getMSuffixMillisecondTextBaseline() {
        return this.mSuffixMillisecondTextBaseline;
    }

    public final void setMSuffixMillisecondTextBaseline(@Nullable Float f) {
        this.mSuffixMillisecondTextBaseline = f;
    }

    public final float getMTimeTextWidth() {
        return this.mTimeTextWidth;
    }

    public final float getMTimeTextBottom() {
        return this.mTimeTextBottom;
    }

    public final int getMSuffixGravity() {
        return this.mSuffixGravity;
    }

    public void initStyleAttr(@Nullable Context context, @NotNull TypedArray typedArray) {
        Intrinsics.checkNotNullParameter(typedArray, "typedArray");
        this.mContext = context;
        this.isTimeTextBold = typedArray.getBoolean(R$styleable.CountDownView_isTimeTextBold, false);
        this.mTimeTextSize = typedArray.getDimension(R$styleable.CountDownView_timeTextSize, UnitExtensionsKt.getSp(12));
        this.mTimeTextColor = typedArray.getColor(R$styleable.CountDownView_timeTextColor, -16777216);
        this.isShowDay = typedArray.getBoolean(R$styleable.CountDownView_isShowDay, false);
        this.isShowHour = typedArray.getBoolean(R$styleable.CountDownView_isShowHour, false);
        this.isShowMinute = typedArray.getBoolean(R$styleable.CountDownView_isShowMinute, true);
        this.isShowSecond = typedArray.getBoolean(R$styleable.CountDownView_isShowSecond, true);
        this.isShowMillisecond = typedArray.getBoolean(R$styleable.CountDownView_isShowMillisecond, false);
        this.isConvertDaysToHours = typedArray.getBoolean(R$styleable.CountDownView_isConvertDaysToHours, false);
        this.isSuffixTextBold = typedArray.getBoolean(R$styleable.CountDownView_isSuffixTextBold, false);
        this.mSuffixTextSize = typedArray.getDimension(R$styleable.CountDownView_suffixTextSize, UnitExtensionsKt.getSp(12));
        this.mSuffixTextColor = typedArray.getColor(R$styleable.CountDownView_suffixTextColor, -16777216);
        this.mSuffix = typedArray.getString(R$styleable.CountDownView_suffix);
        this.mSuffixDay = typedArray.getString(R$styleable.CountDownView_suffixDay);
        this.mSuffixHour = typedArray.getString(R$styleable.CountDownView_suffixHour);
        this.mSuffixMinute = typedArray.getString(R$styleable.CountDownView_suffixMinute);
        this.mSuffixSecond = typedArray.getString(R$styleable.CountDownView_suffixSecond);
        this.mSuffixMillisecond = typedArray.getString(R$styleable.CountDownView_suffixMillisecond);
        this.mSuffixGravity = typedArray.getInt(R$styleable.CountDownView_suffixGravity, 1);
        this.mSuffixLRMargin = typedArray.getDimension(R$styleable.CountDownView_suffixLRMargin, -1.0f);
        this.mSuffixDayLeftMargin = typedArray.getDimension(R$styleable.CountDownView_suffixDayLeftMargin, -1.0f);
        this.mSuffixDayRightMargin = typedArray.getDimension(R$styleable.CountDownView_suffixDayRightMargin, -1.0f);
        this.mSuffixHourLeftMargin = typedArray.getDimension(R$styleable.CountDownView_suffixHourLeftMargin, -1.0f);
        this.mSuffixHourRightMargin = typedArray.getDimension(R$styleable.CountDownView_suffixHourRightMargin, -1.0f);
        this.mSuffixMinuteLeftMargin = typedArray.getDimension(R$styleable.CountDownView_suffixMinuteLeftMargin, -1.0f);
        this.mSuffixMinuteRightMargin = typedArray.getDimension(R$styleable.CountDownView_suffixMinuteRightMargin, -1.0f);
        this.mSuffixSecondLeftMargin = typedArray.getDimension(R$styleable.CountDownView_suffixSecondLeftMargin, -1.0f);
        this.mSuffixSecondRightMargin = typedArray.getDimension(R$styleable.CountDownView_suffixSecondRightMargin, -1.0f);
        this.mSuffixMillisecondLeftMargin = typedArray.getDimension(R$styleable.CountDownView_suffixMillisecondLeftMargin, -1.0f);
        this.mHasSetIsShowDay = typedArray.hasValue(R$styleable.CountDownView_isShowDay);
        this.mHasSetIsShowHour = typedArray.hasValue(R$styleable.CountDownView_isShowHour);
        initTempSuffixMargin();
        if (!this.isShowDay && !this.isShowHour && !this.isShowMinute) {
            this.isShowSecond = true;
        }
        if (this.isShowSecond) {
            return;
        }
        this.isShowMillisecond = false;
    }

    public final void initialize() {
        initSuffixBase();
        initPaint();
        initSuffix();
        if (!this.isShowSecond) {
            this.isShowMillisecond = false;
        }
        initTimeTextBaseInfo();
    }

    public final void initSuffixBase() {
        this.hasSetSuffixDay = !TextUtils.isEmpty(this.mSuffixDay);
        this.hasSetSuffixHour = !TextUtils.isEmpty(this.mSuffixHour);
        this.hasSetSuffixMinute = !TextUtils.isEmpty(this.mSuffixMinute);
        this.hasSetSuffixSecond = !TextUtils.isEmpty(this.mSuffixSecond);
        boolean z = !TextUtils.isEmpty(this.mSuffixMillisecond);
        this.hasSetSuffixMillisecond = z;
        if ((this.isShowDay && this.hasSetSuffixDay) || ((this.isShowHour && this.hasSetSuffixHour) || ((this.isShowMinute && this.hasSetSuffixMinute) || ((this.isShowSecond && this.hasSetSuffixSecond) || (this.isShowMillisecond && z))))) {
            this.hasCustomSomeSuffix = true;
        }
        this.mTempSuffixMinute = this.mSuffixMinute;
        this.mTempSuffixSecond = this.mSuffixSecond;
    }

    public final void initTempSuffixMargin() {
        this.mTempSuffixDayLeftMargin = this.mSuffixDayLeftMargin;
        this.mTempSuffixDayRightMargin = this.mSuffixDayRightMargin;
        this.mTempSuffixHourLeftMargin = this.mSuffixHourLeftMargin;
        this.mTempSuffixHourRightMargin = this.mSuffixHourRightMargin;
        this.mTempSuffixMinuteLeftMargin = this.mSuffixMinuteLeftMargin;
        this.mTempSuffixMinuteRightMargin = this.mSuffixMinuteRightMargin;
        this.mTempSuffixSecondLeftMargin = this.mSuffixSecondLeftMargin;
        this.mTempSuffixSecondRightMargin = this.mSuffixSecondRightMargin;
        this.mTempSuffixMillisecondLeftMargin = this.mSuffixMillisecondLeftMargin;
    }

    public void initPaint() {
        Paint paint = new Paint(1);
        this.mTimeTextPaint = paint;
        Intrinsics.checkNotNull(paint);
        paint.setColor(this.mTimeTextColor);
        Paint paint2 = this.mTimeTextPaint;
        Intrinsics.checkNotNull(paint2);
        paint2.setTextAlign(Paint.Align.CENTER);
        Paint paint3 = this.mTimeTextPaint;
        Intrinsics.checkNotNull(paint3);
        paint3.setTextSize(this.mTimeTextSize);
        if (this.isTimeTextBold) {
            Paint paint4 = this.mTimeTextPaint;
            Intrinsics.checkNotNull(paint4);
            paint4.setFakeBoldText(true);
        }
        Paint paint5 = new Paint(1);
        this.mSuffixTextPaint = paint5;
        Intrinsics.checkNotNull(paint5);
        paint5.setColor(this.mSuffixTextColor);
        Paint paint6 = this.mSuffixTextPaint;
        Intrinsics.checkNotNull(paint6);
        paint6.setTextSize(this.mSuffixTextSize);
        if (this.isSuffixTextBold) {
            Paint paint7 = this.mSuffixTextPaint;
            Intrinsics.checkNotNull(paint7);
            paint7.setFakeBoldText(true);
        }
        Paint paint8 = new Paint();
        this.mMeasureHourWidthPaint = paint8;
        Intrinsics.checkNotNull(paint8);
        paint8.setTextSize(this.mTimeTextSize);
        if (this.isTimeTextBold) {
            Paint paint9 = this.mMeasureHourWidthPaint;
            Intrinsics.checkNotNull(paint9);
            paint9.setFakeBoldText(true);
        }
    }

    public final void initSuffix() {
        boolean z;
        float fMeasureText;
        Float fValueOf;
        Paint paint = this.mSuffixTextPaint;
        Float fValueOf2 = paint != null ? Float.valueOf(paint.measureText(SymbolExpUtil.SYMBOL_COLON)) : null;
        if (TextUtils.isEmpty(this.mSuffix)) {
            z = true;
            fMeasureText = 0.0f;
        } else {
            Paint paint2 = this.mSuffixTextPaint;
            fMeasureText = paint2 != null ? paint2.measureText(this.mSuffix) : 0.0f;
            z = false;
        }
        if (this.isShowDay) {
            if (this.hasSetSuffixDay) {
                Paint paint3 = this.mSuffixTextPaint;
                this.mSuffixDayTextWidth = paint3 != null ? Float.valueOf(paint3.measureText(this.mSuffixDay)) : null;
            } else if (!z) {
                this.mSuffixDay = this.mSuffix;
                this.mSuffixDayTextWidth = Float.valueOf(fMeasureText);
            } else if (!this.hasCustomSomeSuffix) {
                this.mSuffixDay = SymbolExpUtil.SYMBOL_COLON;
                this.mSuffixDayTextWidth = fValueOf2;
            }
        } else {
            this.mSuffixDayTextWidth = Float.valueOf(0.0f);
        }
        if (this.isShowHour) {
            if (this.hasSetSuffixHour) {
                Paint paint4 = this.mSuffixTextPaint;
                this.mSuffixHourTextWidth = paint4 != null ? Float.valueOf(paint4.measureText(this.mSuffixHour)) : Float.valueOf(0.0f);
            } else if (!z) {
                this.mSuffixHour = this.mSuffix;
                this.mSuffixHourTextWidth = Float.valueOf(fMeasureText);
            } else if (!this.hasCustomSomeSuffix) {
                this.mSuffixHour = SymbolExpUtil.SYMBOL_COLON;
                this.mSuffixHourTextWidth = fValueOf2;
            }
        } else {
            this.mSuffixHourTextWidth = Float.valueOf(0.0f);
        }
        if (this.isShowMinute) {
            if (this.hasSetSuffixMinute) {
                Paint paint5 = this.mSuffixTextPaint;
                this.mSuffixMinuteTextWidth = paint5 != null ? Float.valueOf(paint5.measureText(this.mSuffixMinute)) : Float.valueOf(0.0f);
            } else if (!this.isShowSecond) {
                this.mSuffixMinuteTextWidth = Float.valueOf(0.0f);
            } else if (!z) {
                this.mSuffixMinute = this.mSuffix;
                this.mSuffixMinuteTextWidth = Float.valueOf(fMeasureText);
            } else if (!this.hasCustomSomeSuffix) {
                this.mSuffixMinute = SymbolExpUtil.SYMBOL_COLON;
                this.mSuffixMinuteTextWidth = fValueOf2;
            }
        } else {
            this.mSuffixMinuteTextWidth = Float.valueOf(0.0f);
        }
        if (this.isShowSecond) {
            if (this.hasSetSuffixSecond) {
                Paint paint6 = this.mSuffixTextPaint;
                Intrinsics.checkNotNull(paint6);
                this.mSuffixSecondTextWidth = Float.valueOf(paint6.measureText(this.mSuffixSecond));
            } else if (!this.isShowMillisecond) {
                this.mSuffixSecondTextWidth = Float.valueOf(0.0f);
            } else if (!z) {
                this.mSuffixSecond = this.mSuffix;
                this.mSuffixSecondTextWidth = Float.valueOf(fMeasureText);
            } else if (!this.hasCustomSomeSuffix) {
                this.mSuffixSecond = SymbolExpUtil.SYMBOL_COLON;
                this.mSuffixSecondTextWidth = fValueOf2;
            }
        } else {
            this.mSuffixSecondTextWidth = Float.valueOf(0.0f);
        }
        if (this.isShowMillisecond && this.hasCustomSomeSuffix && this.hasSetSuffixMillisecond) {
            Paint paint7 = this.mSuffixTextPaint;
            Intrinsics.checkNotNull(paint7);
            fValueOf = Float.valueOf(paint7.measureText(this.mSuffixMillisecond));
        } else {
            fValueOf = Float.valueOf(0.0f);
        }
        this.mSuffixMillisecondTextWidth = fValueOf;
        initSuffixMargin();
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00aa  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void initSuffixMargin() {
        int correctDp = (int) UnitExtensionsKt.getCorrectDp(3.0f);
        boolean z = this.mSuffixLRMargin < 0.0f;
        if (this.isShowDay) {
            Float f = this.mSuffixDayTextWidth;
            if (((int) (f != null ? f.floatValue() : 0.0f)) > 0) {
                if (this.mSuffixDayLeftMargin < 0.0f) {
                    this.mSuffixDayLeftMargin = !z ? this.mSuffixLRMargin : correctDp;
                }
                if (this.mSuffixDayRightMargin < 0.0f) {
                    this.mSuffixDayRightMargin = !z ? this.mSuffixLRMargin : correctDp;
                }
            }
        } else {
            this.mSuffixDayLeftMargin = 0.0f;
            this.mSuffixDayRightMargin = 0.0f;
        }
        if (this.isShowHour) {
            Float f2 = this.mSuffixHourTextWidth;
            if (((int) (f2 != null ? f2.floatValue() : 0.0f)) > 0) {
                if (this.mSuffixHourLeftMargin < 0.0f) {
                    this.mSuffixHourLeftMargin = !z ? this.mSuffixLRMargin : correctDp;
                }
                if (this.mSuffixHourRightMargin < 0.0f) {
                    this.mSuffixHourRightMargin = !z ? this.mSuffixLRMargin : correctDp;
                }
            }
        } else {
            this.mSuffixHourLeftMargin = 0.0f;
            this.mSuffixHourRightMargin = 0.0f;
        }
        if (this.isShowMinute) {
            Float f3 = this.mSuffixMinuteTextWidth;
            if (((int) (f3 != null ? f3.floatValue() : 0.0f)) > 0) {
                if (this.mSuffixMinuteLeftMargin < 0.0f) {
                    this.mSuffixMinuteLeftMargin = !z ? this.mSuffixLRMargin : correctDp;
                }
                if (!this.isShowSecond) {
                    this.mSuffixMinuteRightMargin = 0.0f;
                } else if (this.mSuffixMinuteRightMargin < 0.0f) {
                    this.mSuffixMinuteRightMargin = !z ? this.mSuffixLRMargin : correctDp;
                }
            }
        } else {
            this.mSuffixMinuteLeftMargin = 0.0f;
            this.mSuffixMinuteRightMargin = 0.0f;
        }
        if (this.isShowSecond) {
            Float f4 = this.mSuffixSecondTextWidth;
            if (((int) (f4 != null ? f4.floatValue() : 0.0f)) > 0) {
                if (this.mSuffixSecondLeftMargin < 0.0f) {
                    this.mSuffixSecondLeftMargin = !z ? this.mSuffixLRMargin : correctDp;
                }
                if (!this.isShowMillisecond) {
                    this.mSuffixSecondRightMargin = 0.0f;
                } else if (this.mSuffixSecondRightMargin < 0.0f) {
                    this.mSuffixSecondRightMargin = !z ? this.mSuffixLRMargin : correctDp;
                }
            } else {
                this.mSuffixSecondLeftMargin = 0.0f;
                this.mSuffixSecondRightMargin = 0.0f;
            }
            if (this.isShowMillisecond) {
                Float f5 = this.mSuffixMillisecondTextWidth;
                if (((int) (f5 != null ? f5.floatValue() : 0.0f)) > 0) {
                    if (this.mSuffixMillisecondLeftMargin < 0.0f) {
                        this.mSuffixMillisecondLeftMargin = !z ? this.mSuffixLRMargin : correctDp;
                        return;
                    }
                    return;
                }
            }
            this.mSuffixMillisecondLeftMargin = 0.0f;
            return;
        }
        this.mSuffixSecondLeftMargin = 0.0f;
        this.mSuffixSecondRightMargin = 0.0f;
        this.mSuffixMillisecondLeftMargin = 0.0f;
    }

    public void initTimeTextBaseInfo() {
        Rect rect = new Rect();
        Paint paint = this.mTimeTextPaint;
        Intrinsics.checkNotNull(paint);
        paint.getTextBounds("00", 0, 2, rect);
        this.mTimeTextWidth = rect.width();
        this.mTimeTextHeight = rect.height();
        this.mTimeTextBottom = rect.bottom;
    }

    public final void initTimeTextBaseline(int viewHeight, int viewPaddingTop, int viewPaddingBottom) {
        float f;
        float f2;
        if (viewPaddingTop == viewPaddingBottom) {
            f = (viewHeight / 2) + (this.mTimeTextHeight / 2);
            f2 = this.mTimeTextBottom;
        } else {
            f = (viewHeight - (viewHeight - viewPaddingTop)) + this.mTimeTextHeight;
            f2 = this.mTimeTextBottom;
        }
        this.mTimeTextBaseline = f - f2;
        if (this.isShowDay) {
            Float f3 = this.mSuffixDayTextWidth;
            if (((int) (f3 != null ? f3.floatValue() : 0.0f)) > 0) {
                this.mSuffixDayTextBaseline = Float.valueOf(getSuffixTextBaseLine(this.mSuffixDay));
            }
        }
        if (this.isShowHour) {
            Float f4 = this.mSuffixHourTextWidth;
            if (((int) (f4 != null ? f4.floatValue() : 0.0f)) > 0) {
                this.mSuffixHourTextBaseline = Float.valueOf(getSuffixTextBaseLine(this.mSuffixHour));
            }
        }
        if (this.isShowMinute) {
            Float f5 = this.mSuffixMinuteTextWidth;
            if (((int) (f5 != null ? f5.floatValue() : 0.0f)) > 0) {
                this.mSuffixMinuteTextBaseline = Float.valueOf(getSuffixTextBaseLine(this.mSuffixMinute));
            }
        }
        Float f6 = this.mSuffixSecondTextWidth;
        if (((int) (f6 != null ? f6.floatValue() : 0.0f)) > 0) {
            this.mSuffixSecondTextBaseline = Float.valueOf(getSuffixTextBaseLine(this.mSuffixSecond));
        }
        if (this.isShowMillisecond) {
            Float f7 = this.mSuffixMillisecondTextWidth;
            if (((int) (f7 != null ? f7.floatValue() : 0.0f)) > 0) {
                this.mSuffixMillisecondTextBaseline = Float.valueOf(getSuffixTextBaseLine(this.mSuffixMillisecond));
            }
        }
    }

    public final float getSuffixTextBaseLine(String suffixText) {
        float f;
        int i;
        Rect rect = new Rect();
        Paint paint = this.mSuffixTextPaint;
        Intrinsics.checkNotNull(paint);
        Intrinsics.checkNotNull(suffixText);
        paint.getTextBounds(suffixText, 0, suffixText.length(), rect);
        int i2 = this.mSuffixGravity;
        if (i2 == 0) {
            f = this.mTimeTextBaseline - this.mTimeTextHeight;
            i = rect.top;
        } else if (i2 != 1 && i2 == 2) {
            f = this.mTimeTextBaseline;
            i = rect.bottom;
        } else {
            float f2 = this.mTimeTextBaseline - (this.mTimeTextHeight / 2);
            int iHeight = rect.height() / 2;
            return f2 + iHeight;
        }
        return f - i;
    }

    public final float getAllContentWidthBase(float timeWidth) {
        Float f = this.mSuffixDayTextWidth;
        float fFloatValue = (f != null ? f.floatValue() : 0.0f) + ((int) (this.mSuffixHourTextWidth != null ? r2.floatValue() : 0.0f));
        Float f2 = this.mSuffixMinuteTextWidth;
        float fFloatValue2 = fFloatValue + (f2 != null ? f2.floatValue() : 0.0f);
        Float f3 = this.mSuffixSecondTextWidth;
        float fFloatValue3 = fFloatValue2 + (f3 != null ? f3.floatValue() : 0.0f);
        Float f4 = this.mSuffixMillisecondTextWidth;
        float fFloatValue4 = fFloatValue3 + (f4 != null ? f4.floatValue() : 0.0f) + this.mSuffixDayLeftMargin + this.mSuffixDayRightMargin + this.mSuffixHourLeftMargin + this.mSuffixHourRightMargin + this.mSuffixMinuteLeftMargin + this.mSuffixMinuteRightMargin + this.mSuffixSecondLeftMargin + this.mSuffixSecondRightMargin + this.mSuffixMillisecondLeftMargin;
        if (this.isShowHour) {
            fFloatValue4 += timeWidth;
        }
        if (this.isShowMinute) {
            fFloatValue4 += timeWidth;
        }
        if (this.isShowSecond) {
            fFloatValue4 += timeWidth;
        }
        return this.isShowMillisecond ? fFloatValue4 + timeWidth : fFloatValue4;
    }

    public int getAllContentWidth() {
        float fWidth;
        float allContentWidthBase = getAllContentWidthBase(this.mTimeTextWidth);
        if (!this.isConvertDaysToHours && this.isShowDay) {
            if (this.isDayLargeNinetyNine) {
                Rect rect = new Rect();
                String strValueOf = String.valueOf(this.mDay);
                Paint paint = this.mTimeTextPaint;
                Intrinsics.checkNotNull(paint);
                paint.getTextBounds(strValueOf, 0, strValueOf.length(), rect);
                fWidth = rect.width();
                this.mDayTimeTextWidth = fWidth;
            } else {
                fWidth = this.mTimeTextWidth;
                this.mDayTimeTextWidth = fWidth;
            }
            allContentWidthBase += fWidth;
        }
        return (int) Math.ceil(allContentWidthBase);
    }

    public int getAllContentHeight() {
        return (int) this.mTimeTextHeight;
    }

    public void onMeasure(@NotNull View v, int viewWidth, int viewHeight, int allContentWidth, int allContentHeight) {
        Intrinsics.checkNotNullParameter(v, "v");
        initTimeTextBaseline(viewHeight, v.getPaddingTop(), v.getPaddingBottom());
        this.mLeftPaddingSize = v.getPaddingLeft() == v.getPaddingRight() ? (viewWidth - allContentWidth) / 2 : v.getPaddingLeft();
    }

    public void onDraw(@NotNull Canvas canvas) {
        float fFloatValue;
        Float f;
        Float f2;
        Float f3;
        Float f4;
        Float f5;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Log.d("Countdown", "onDraw: not background");
        if (this.isShowDay) {
            String num = TimerUtils.INSTANCE.formatNum(this.mDay);
            float f6 = this.mLeftPaddingSize + (this.mDayTimeTextWidth / 2);
            float f7 = this.mTimeTextBaseline;
            Paint paint = this.mTimeTextPaint;
            Intrinsics.checkNotNull(paint);
            canvas.drawText(num, f6, f7, paint);
            Float f8 = this.mSuffixDayTextWidth;
            if (((int) (f8 != null ? f8.floatValue() : 0.0f)) > 0 && (f5 = this.mSuffixDayTextBaseline) != null) {
                float fFloatValue2 = f5.floatValue();
                Paint paint2 = this.mSuffixTextPaint;
                if (paint2 != null) {
                    String str = this.mSuffixDay;
                    Intrinsics.checkNotNull(str);
                    canvas.drawText(str, this.mLeftPaddingSize + this.mDayTimeTextWidth + this.mSuffixDayLeftMargin, fFloatValue2, paint2);
                }
            }
            float f9 = this.mLeftPaddingSize + this.mDayTimeTextWidth;
            Float f10 = this.mSuffixDayTextWidth;
            fFloatValue = f9 + (f10 != null ? f10.floatValue() : 0.0f) + this.mSuffixDayLeftMargin + this.mSuffixDayRightMargin;
        } else {
            fFloatValue = this.mLeftPaddingSize;
        }
        if (this.isShowHour) {
            float f11 = this.isConvertDaysToHours ? this.mHourTimeTextWidth : this.mTimeTextWidth;
            float f12 = this.mTimeTextBaseline;
            Paint paint3 = this.mTimeTextPaint;
            Intrinsics.checkNotNull(paint3);
            canvas.drawText(TimerUtils.INSTANCE.formatNum(this.mHour), (f11 / 2) + fFloatValue, f12, paint3);
            Float f13 = this.mSuffixHourTextWidth;
            if (((int) (f13 != null ? f13.floatValue() : 0.0f)) > 0 && (f4 = this.mSuffixHourTextBaseline) != null) {
                float fFloatValue3 = f4.floatValue();
                String str2 = this.mSuffixHour;
                Intrinsics.checkNotNull(str2);
                float f14 = fFloatValue + f11 + this.mSuffixHourLeftMargin;
                Paint paint4 = this.mSuffixTextPaint;
                Intrinsics.checkNotNull(paint4);
                canvas.drawText(str2, f14, fFloatValue3, paint4);
            }
            float f15 = fFloatValue + f11;
            Float f16 = this.mSuffixHourTextWidth;
            fFloatValue = f15 + (f16 != null ? f16.floatValue() : 0.0f) + this.mSuffixHourLeftMargin + this.mSuffixHourRightMargin;
        }
        if (this.isShowMinute) {
            String num2 = TimerUtils.INSTANCE.formatNum(this.mMinute);
            float f17 = (this.mTimeTextWidth / 2) + fFloatValue;
            float f18 = this.mTimeTextBaseline;
            Paint paint5 = this.mTimeTextPaint;
            Intrinsics.checkNotNull(paint5);
            canvas.drawText(num2, f17, f18, paint5);
            Float f19 = this.mSuffixMinuteTextWidth;
            if (((int) (f19 != null ? f19.floatValue() : 0.0f)) > 0 && (f3 = this.mSuffixMinuteTextBaseline) != null) {
                float fFloatValue4 = f3.floatValue();
                String str3 = this.mSuffixMinute;
                Intrinsics.checkNotNull(str3);
                float f20 = this.mTimeTextWidth + fFloatValue + this.mSuffixMinuteLeftMargin;
                Paint paint6 = this.mSuffixTextPaint;
                Intrinsics.checkNotNull(paint6);
                canvas.drawText(str3, f20, fFloatValue4, paint6);
            }
            float f21 = fFloatValue + this.mTimeTextWidth;
            Float f22 = this.mSuffixMinuteTextWidth;
            fFloatValue = f21 + (f22 != null ? f22.floatValue() : 0.0f) + this.mSuffixMinuteLeftMargin + this.mSuffixMinuteRightMargin;
        }
        if (this.isShowSecond) {
            TimerUtils timerUtils = TimerUtils.INSTANCE;
            String num3 = timerUtils.formatNum(this.mSecond);
            float f23 = 2;
            float f24 = (this.mTimeTextWidth / f23) + fFloatValue;
            float f25 = this.mTimeTextBaseline;
            Paint paint7 = this.mTimeTextPaint;
            Intrinsics.checkNotNull(paint7);
            canvas.drawText(num3, f24, f25, paint7);
            Float f26 = this.mSuffixSecondTextWidth;
            if (((int) (f26 != null ? f26.floatValue() : 0.0f)) > 0 && (f2 = this.mSuffixSecondTextBaseline) != null) {
                float fFloatValue5 = f2.floatValue();
                String str4 = this.mSuffixSecond;
                Intrinsics.checkNotNull(str4);
                float f27 = this.mTimeTextWidth + fFloatValue + this.mSuffixSecondLeftMargin;
                Paint paint8 = this.mSuffixTextPaint;
                Intrinsics.checkNotNull(paint8);
                canvas.drawText(str4, f27, fFloatValue5, paint8);
            }
            if (this.isShowMillisecond) {
                float f28 = fFloatValue + this.mTimeTextWidth;
                Float f29 = this.mSuffixSecondTextWidth;
                float fFloatValue6 = f28 + (f29 != null ? f29.floatValue() : 0.0f) + this.mSuffixSecondLeftMargin + this.mSuffixSecondRightMargin;
                String millisecond = timerUtils.formatMillisecond(this.mMillisecond);
                float f30 = (this.mTimeTextWidth / f23) + fFloatValue6;
                float f31 = this.mTimeTextBaseline;
                Paint paint9 = this.mTimeTextPaint;
                Intrinsics.checkNotNull(paint9);
                canvas.drawText(millisecond, f30, f31, paint9);
                Float f32 = this.mSuffixMillisecondTextWidth;
                if (((int) (f32 != null ? f32.floatValue() : 0.0f)) <= 0 || (f = this.mSuffixMillisecondTextBaseline) == null) {
                    return;
                }
                float fFloatValue7 = f.floatValue();
                String str5 = this.mSuffixMillisecond;
                Intrinsics.checkNotNull(str5);
                float f33 = fFloatValue6 + this.mTimeTextWidth + this.mSuffixMillisecondLeftMargin;
                Paint paint10 = this.mSuffixTextPaint;
                Intrinsics.checkNotNull(paint10);
                canvas.drawText(str5, f33, fFloatValue7, paint10);
            }
        }
    }

    public final boolean refTimeShow(boolean isShowDay, boolean isShowHour, boolean isShowMinute, boolean isShowSecond, boolean isShowMillisecond) {
        boolean z = false;
        if (!isShowSecond) {
            isShowMillisecond = false;
        }
        if (this.isShowDay != isShowDay) {
            this.isShowDay = isShowDay;
            if (isShowDay) {
                this.mSuffixDayLeftMargin = this.mTempSuffixDayLeftMargin;
                this.mSuffixDayRightMargin = this.mTempSuffixDayRightMargin;
            }
        }
        if (this.isShowHour != isShowHour) {
            this.isShowHour = isShowHour;
            if (isShowHour) {
                this.mSuffixHourLeftMargin = this.mTempSuffixHourLeftMargin;
                this.mSuffixHourRightMargin = this.mTempSuffixHourRightMargin;
            }
        }
        if (this.isShowMinute != isShowMinute) {
            this.isShowMinute = isShowMinute;
            if (isShowMinute) {
                this.mSuffixMinuteLeftMargin = this.mTempSuffixMinuteLeftMargin;
                this.mSuffixMinuteRightMargin = this.mTempSuffixMinuteRightMargin;
                this.mSuffixMinute = this.mTempSuffixMinute;
            }
        }
        if (this.isShowSecond != isShowSecond) {
            this.isShowSecond = isShowSecond;
            if (isShowSecond) {
                this.mSuffixSecondLeftMargin = this.mTempSuffixSecondLeftMargin;
                this.mSuffixSecondRightMargin = this.mTempSuffixSecondRightMargin;
                this.mSuffixSecond = this.mTempSuffixSecond;
            } else {
                this.mSuffixMinute = this.mTempSuffixMinute;
            }
            this.mSuffixMinuteLeftMargin = this.mTempSuffixMinuteLeftMargin;
            this.mSuffixMinuteRightMargin = this.mTempSuffixMinuteRightMargin;
            z = true;
        }
        if (this.isShowMillisecond == isShowMillisecond) {
            return z;
        }
        this.isShowMillisecond = isShowMillisecond;
        if (isShowMillisecond) {
            this.mSuffixMillisecondLeftMargin = this.mTempSuffixMillisecondLeftMargin;
        } else {
            this.mSuffixSecond = this.mTempSuffixSecond;
        }
        this.mSuffixSecondLeftMargin = this.mTempSuffixSecondLeftMargin;
        this.mSuffixSecondRightMargin = this.mTempSuffixSecondRightMargin;
        return true;
    }

    public final boolean handlerAutoShowTime() {
        if (!this.mHasSetIsShowDay) {
            boolean z = this.isShowDay;
            if (!z && this.mDay > 0) {
                if (!this.mHasSetIsShowHour) {
                    refTimeShow(true, true, this.isShowMinute, this.isShowSecond, this.isShowMillisecond);
                    return true;
                }
                refTimeShow(true, this.isShowHour, this.isShowMinute, this.isShowSecond, this.isShowMillisecond);
                return true;
            }
            if (z && this.mDay == 0) {
                refTimeShow(false, this.isShowHour, this.isShowMinute, this.isShowSecond, this.isShowMillisecond);
                return true;
            }
            if (!this.mHasSetIsShowHour) {
                boolean z2 = this.isShowHour;
                if (!z2 && (this.mDay > 0 || this.mHour > 0)) {
                    refTimeShow(z, true, this.isShowMinute, this.isShowSecond, this.isShowMillisecond);
                    return true;
                }
                if (z2 && this.mDay == 0 && this.mHour == 0) {
                    refTimeShow(false, false, this.isShowMinute, this.isShowSecond, this.isShowMillisecond);
                    return true;
                }
            }
        } else if (!this.mHasSetIsShowHour) {
            boolean z3 = this.isShowHour;
            if (!z3 && (this.mDay > 0 || this.mHour > 0)) {
                refTimeShow(this.isShowDay, true, this.isShowMinute, this.isShowSecond, this.isShowMillisecond);
                return true;
            }
            if (z3 && this.mDay == 0 && this.mHour == 0) {
                refTimeShow(this.isShowDay, false, this.isShowMinute, this.isShowSecond, this.isShowMillisecond);
                return true;
            }
        }
        return false;
    }

    public final boolean handlerDayLargeNinetyNine() {
        if (!this.isShowDay) {
            return false;
        }
        boolean z = this.isDayLargeNinetyNine;
        if (!z && this.mDay > 99) {
            this.isDayLargeNinetyNine = true;
        } else {
            if (!z || this.mDay > 99) {
                return false;
            }
            this.isDayLargeNinetyNine = false;
        }
        return true;
    }

    public final void setTimes(int day, int hour, int minute, int second, int millisecond) {
        this.mDay = day;
        this.mHour = hour;
        this.mMinute = minute;
        this.mSecond = second;
        this.mMillisecond = millisecond;
    }

    public final void reLayout() {
        initSuffix();
        initTimeTextBaseInfo();
    }

    public final void setTimeTextSize(float textSize) {
        if (textSize > 0.0f) {
            this.mTimeTextSize = UnitExtensionsKt.getSp(textSize);
            Paint paint = this.mTimeTextPaint;
            Intrinsics.checkNotNull(paint);
            paint.setTextSize(this.mTimeTextSize);
        }
    }

    public final void setTimeTextColor(int textColor) {
        this.mTimeTextColor = textColor;
        Paint paint = this.mTimeTextPaint;
        Intrinsics.checkNotNull(paint);
        paint.setColor(this.mTimeTextColor);
    }

    public final void setTimeTextBold(boolean isBold) {
        this.isTimeTextBold = isBold;
        Paint paint = this.mTimeTextPaint;
        Intrinsics.checkNotNull(paint);
        paint.setFakeBoldText(this.isTimeTextBold);
    }

    public final void setSuffixTextSize(float textSize) {
        if (textSize > 0.0f) {
            this.mSuffixTextSize = UnitExtensionsKt.getSp(textSize);
            Paint paint = this.mSuffixTextPaint;
            Intrinsics.checkNotNull(paint);
            paint.setTextSize(this.mSuffixTextSize);
        }
    }

    public final void setSuffixTextColor(int textColor) {
        this.mSuffixTextColor = textColor;
        Paint paint = this.mSuffixTextPaint;
        Intrinsics.checkNotNull(paint);
        paint.setColor(this.mSuffixTextColor);
    }

    public final void setSuffixTextBold(boolean isBold) {
        this.isSuffixTextBold = isBold;
        Paint paint = this.mSuffixTextPaint;
        Intrinsics.checkNotNull(paint);
        paint.setFakeBoldText(this.isSuffixTextBold);
    }

    public final void setSuffix(@Nullable String suffix) {
        this.mSuffix = suffix;
        setSuffix(suffix, suffix, suffix, suffix, suffix);
    }

    public final boolean setConvertDaysToHours(boolean isConvertDaysToHours) {
        if (this.isConvertDaysToHours == isConvertDaysToHours) {
            return false;
        }
        this.isConvertDaysToHours = isConvertDaysToHours;
        return true;
    }

    public final boolean setSuffix(@Nullable String suffixDay, @Nullable String suffixHour, @Nullable String suffixMinute, @Nullable String suffixSecond, @Nullable String suffixMillisecond) {
        boolean z;
        boolean z2 = true;
        if (suffixDay != null) {
            this.mSuffixDay = suffixDay;
            z = true;
        } else {
            z = false;
        }
        if (suffixHour != null) {
            this.mSuffixHour = suffixHour;
            z = true;
        }
        if (suffixMinute != null) {
            this.mSuffixMinute = suffixMinute;
            z = true;
        }
        if (suffixSecond != null) {
            this.mSuffixSecond = suffixSecond;
            z = true;
        }
        if (suffixMillisecond != null) {
            this.mSuffixMillisecond = suffixMillisecond;
        } else {
            z2 = z;
        }
        if (z2) {
            initSuffixBase();
        }
        return z2;
    }

    public final void setSuffixLRMargin(@Nullable Float suffixLRMargin) {
        if (suffixLRMargin == null) {
            return;
        }
        this.mSuffixLRMargin = UnitExtensionsKt.getCorrectDp(suffixLRMargin.floatValue());
        setSuffixMargin(Float.valueOf(this.mSuffixDayLeftMargin), Float.valueOf(this.mSuffixDayLeftMargin), Float.valueOf(this.mSuffixDayLeftMargin), Float.valueOf(this.mSuffixDayLeftMargin), Float.valueOf(this.mSuffixDayLeftMargin), Float.valueOf(this.mSuffixDayLeftMargin), Float.valueOf(this.mSuffixDayLeftMargin), Float.valueOf(this.mSuffixDayLeftMargin), Float.valueOf(this.mSuffixDayLeftMargin));
    }

    public final boolean setSuffixMargin(@Nullable Float suffixDayMarginL, @Nullable Float suffixDayMarginR, @Nullable Float suffixHourMarginL, @Nullable Float suffixHourMarginR, @Nullable Float suffixMinuteMarginL, @Nullable Float suffixMinuteMarginR, @Nullable Float suffixSecondMarginL, @Nullable Float suffixSecondMarginR, @Nullable Float suffixMillisecondMarginL) {
        boolean z;
        boolean z2 = true;
        if (suffixDayMarginL != null) {
            this.mSuffixDayLeftMargin = UnitExtensionsKt.getCorrectDp(suffixDayMarginL.floatValue());
            z = true;
        } else {
            z = false;
        }
        if (suffixDayMarginR != null) {
            this.mSuffixDayRightMargin = UnitExtensionsKt.getCorrectDp(suffixDayMarginR.floatValue());
            z = true;
        }
        if (suffixHourMarginL != null) {
            this.mSuffixHourLeftMargin = UnitExtensionsKt.getCorrectDp(suffixHourMarginL.floatValue());
            z = true;
        }
        if (suffixHourMarginR != null) {
            this.mSuffixHourRightMargin = UnitExtensionsKt.getCorrectDp(suffixHourMarginR.floatValue());
            z = true;
        }
        if (suffixMinuteMarginL != null) {
            this.mSuffixMinuteLeftMargin = UnitExtensionsKt.getCorrectDp(suffixMinuteMarginL.floatValue());
            z = true;
        }
        if (suffixMinuteMarginR != null) {
            this.mSuffixMinuteRightMargin = UnitExtensionsKt.getCorrectDp(suffixMinuteMarginR.floatValue());
            z = true;
        }
        if (suffixSecondMarginL != null) {
            this.mSuffixSecondLeftMargin = UnitExtensionsKt.getCorrectDp(suffixSecondMarginL.floatValue());
            z = true;
        }
        if (suffixSecondMarginR != null) {
            this.mSuffixSecondRightMargin = UnitExtensionsKt.getCorrectDp(suffixSecondMarginR.floatValue());
            z = true;
        }
        if (suffixMillisecondMarginL != null) {
            this.mSuffixMillisecondLeftMargin = UnitExtensionsKt.getCorrectDp(suffixMillisecondMarginL.floatValue());
        } else {
            z2 = z;
        }
        if (z2) {
            initTempSuffixMargin();
        }
        return z2;
    }

    public final void setSuffixGravity(int suffixGravity) {
        this.mSuffixGravity = suffixGravity;
    }
}
