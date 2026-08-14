package com.tmall.campus.route;

import android.app.Activity;
import android.content.Context;
import com.taobao.android.weex_framework.util.AtomString;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: IUserCenter.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J(\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0016\b\u0002\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0007H&J\b\u0010\t\u001a\u00020\bH&J\b\u0010\n\u001a\u00020\u000bH&J\b\u0010\f\u001a\u00020\u000bH&J\b\u0010\r\u001a\u00020\bH&J\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000bH¦@¢\u0006\u0002\u0010\u000fJ\n\u0010\u0010\u001a\u0004\u0018\u00010\u000bH&J\u000e\u0010\u0011\u001a\u00020\bH¦@¢\u0006\u0002\u0010\u000fJ\u0010\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u000bH&J\u0018\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0013\u001a\u00020\u000bH&J\u000e\u0010\u0017\u001a\u00020\u0003H¦@¢\u0006\u0002\u0010\u000f¨\u0006\u0018"}, m86443d2 = {"Lcom/tmall/campus/route/IUserCenter;", "", "bindTaoBao", "", "activity", "Landroid/app/Activity;", "listener", "Lkotlin/Function1;", "", "checkBindTaoBao", "getDefaultAvatar", "", "getDefaultNickName", "getLastMobileNetSwitch", "getUID", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getUIDSync", "isLogin", "isQRLoginUrl", "url", "qrLogin", AtomString.ATOM_EXT_context, "Landroid/content/Context;", "startLogin", "campus_route_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public interface IUserCenter {
    void bindTaoBao(@NotNull Activity activity, @Nullable Function1<? super Boolean, Unit> listener);

    boolean checkBindTaoBao();

    @NotNull
    String getDefaultAvatar();

    @NotNull
    String getDefaultNickName();

    boolean getLastMobileNetSwitch();

    @Nullable
    Object getUID(@NotNull Continuation<? super String> continuation);

    @Nullable
    String getUIDSync();

    @Nullable
    Object isLogin(@NotNull Continuation<? super Boolean> continuation);

    boolean isQRLoginUrl(@NotNull String url);

    void qrLogin(@NotNull Context context, @NotNull String url);

    @Nullable
    Object startLogin(@NotNull Continuation<? super Unit> continuation);
}
