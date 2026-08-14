package com.tmall.campus.p1499ui.expression.bean;

import androidx.annotation.Keep;
import com.alibaba.fastjson.JSON;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.dinamicx.template.utils.DXTemplateNamePathUtil;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.p1499ui.expression.ExpressionManager;
import com.tmall.campus.utils.AppInfo;
import com.tmall.campus.utils.extensions.CoroutineExtensionsKt;
import com.tmall.campus.utils.p1502kv.KVPreferences;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ExpressionBean.kt */
/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(m86442d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B?\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0010\u0010\u0004\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u000bJ\u000e\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0006J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0013\u0010\u001a\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u001c\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010\u0011J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003JR\u0010\u001e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0012\b\u0002\u0010\u0004\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u001fJ\u0013\u0010 \u001a\u00020\t2\b\u0010!\u001a\u0004\u0018\u00010\"HÖ\u0003J\u000e\u0010#\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00020\u0003J\f\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00060\u0015J\t\u0010%\u001a\u00020&HÖ\u0001J\t\u0010'\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u001b\u0010\u0004\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0015\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\b\u0010\u0011R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\rR\u0016\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006("}, m86443d2 = {"Lcom/tmall/campus/ui/expression/bean/ExpressionPackage;", "Ljava/io/Serializable;", "code", "", "expressionList", "", "Lcom/tmall/campus/ui/expression/bean/Expression;", RemoteMessageConst.Notification.ICON, "isAlone", "", "name", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;)V", "getCode", "()Ljava/lang/String;", "getExpressionList", "()Ljava/util/List;", "getIcon", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getName", "recentList", "Lcom/tmall/campus/ui/expression/bean/RecentlyList;", "addRecent", "", "expression", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;)Lcom/tmall/campus/ui/expression/bean/ExpressionPackage;", "equals", "other", "", "getIconPath", "getRecentList", "hashCode", "", AtomString.ATOM_toString, "campus_ui_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final /* data */ class ExpressionPackage implements Serializable {

    @Nullable
    private final String code;

    @Nullable
    private final List<Expression> expressionList;

    @Nullable
    private final String icon;

    @Nullable
    private final Boolean isAlone;

    @Nullable
    private final String name;

    @Nullable
    private RecentlyList<Expression> recentList;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ExpressionPackage copy$default(ExpressionPackage expressionPackage, String str, List list, String str2, Boolean bool, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = expressionPackage.code;
        }
        if ((i & 2) != 0) {
            list = expressionPackage.expressionList;
        }
        List list2 = list;
        if ((i & 4) != 0) {
            str2 = expressionPackage.icon;
        }
        String str4 = str2;
        if ((i & 8) != 0) {
            bool = expressionPackage.isAlone;
        }
        Boolean bool2 = bool;
        if ((i & 16) != 0) {
            str3 = expressionPackage.name;
        }
        return expressionPackage.copy(str, list2, str4, bool2, str3);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCode() {
        return this.code;
    }

    @Nullable
    public final List<Expression> component2() {
        return this.expressionList;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getIcon() {
        return this.icon;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Boolean getIsAlone() {
        return this.isAlone;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getName() {
        return this.name;
    }

    @NotNull
    public final ExpressionPackage copy(@Nullable String code, @Nullable List<Expression> expressionList, @Nullable String icon, @Nullable Boolean isAlone, @Nullable String name) {
        return new ExpressionPackage(code, expressionList, icon, isAlone, name);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ExpressionPackage)) {
            return false;
        }
        ExpressionPackage expressionPackage = (ExpressionPackage) other;
        return Intrinsics.areEqual(this.code, expressionPackage.code) && Intrinsics.areEqual(this.expressionList, expressionPackage.expressionList) && Intrinsics.areEqual(this.icon, expressionPackage.icon) && Intrinsics.areEqual(this.isAlone, expressionPackage.isAlone) && Intrinsics.areEqual(this.name, expressionPackage.name);
    }

    public int hashCode() {
        String str = this.code;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<Expression> list = this.expressionList;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        String str2 = this.icon;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Boolean bool = this.isAlone;
        int iHashCode4 = (iHashCode3 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str3 = this.name;
        return iHashCode4 + (str3 != null ? str3.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ExpressionPackage(code=" + this.code + ", expressionList=" + this.expressionList + ", icon=" + this.icon + ", isAlone=" + this.isAlone + ", name=" + this.name + DinamicTokenizer.TokenRPR;
    }

    public ExpressionPackage(@Nullable String str, @Nullable List<Expression> list, @Nullable String str2, @Nullable Boolean bool, @Nullable String str3) {
        this.code = str;
        this.expressionList = list;
        this.icon = str2;
        this.isAlone = bool;
        this.name = str3;
    }

    @Nullable
    public final String getCode() {
        return this.code;
    }

    @Nullable
    public final List<Expression> getExpressionList() {
        return this.expressionList;
    }

    @Nullable
    public final String getIcon() {
        return this.icon;
    }

    @Nullable
    public final Boolean isAlone() {
        return this.isAlone;
    }

    @Nullable
    public final String getName() {
        return this.name;
    }

    @NotNull
    public final String getIconPath(@NotNull String code) {
        Intrinsics.checkNotNullParameter(code, "code");
        return ExpressionManager.INSTANCE.getExpressionPath() + DXTemplateNamePathUtil.DIR + code + DXTemplateNamePathUtil.DIR + this.icon;
    }

    @NotNull
    public final RecentlyList<Expression> getRecentList() {
        RecentlyList<Expression> recentlyList = this.recentList;
        if (recentlyList != null) {
            return recentlyList;
        }
        RecentlyList<Expression> recentlyListFromKV = ExpressionManager.INSTANCE.getRecentlyListFromKV(this.code);
        this.recentList = recentlyListFromKV;
        return recentlyListFromKV;
    }

    /* JADX INFO: renamed from: com.tmall.campus.ui.expression.bean.ExpressionPackage$addRecent$1 */
    /* JADX INFO: compiled from: ExpressionBean.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.ui.expression.bean.ExpressionPackage$addRecent$1", m86453f = "ExpressionBean.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C228581 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C228581(Continuation<? super C228581> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return ExpressionPackage.this.new C228581(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C228581) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            KVPreferences.INSTANCE.put("recent_list_" + ExpressionPackage.this.getCode(), JSON.toJSONString(ExpressionPackage.this.recentList));
            return Unit.INSTANCE;
        }
    }

    public final void addRecent(@NotNull Expression expression) {
        Intrinsics.checkNotNullParameter(expression, "expression");
        getRecentList().add(expression);
        CoroutineExtensionsKt.launch$default(AppInfo.getAppContext(), (CoroutineContext) null, (CoroutineStart) null, new C228581(null), 3, (Object) null);
    }
}
