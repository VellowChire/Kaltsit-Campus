package com.mvlock.supriseble.bluetooth;

import com.clj.fastble.data.BleDevice;
import com.clj.fastble.exception.BleException;
import com.google.gson.Gson;
import com.mvlock.supriseble.bluetooth.data.JsonData;
import com.mvlock.supriseble.bluetooth.interfaces.MvLockCallBack$HandlerCallBack;
import com.mvlock.supriseble.bluetooth.interfaces.MvLockCallBack$MvResultCallBack;
import com.mvlock.supriseble.bluetooth.utils.MarvelLockUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: MvLockHandlerManager.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(m86442d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u001a\u0010\u001bJ-\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fR\"\u0010\r\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R$\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019¨\u0006\u001c"}, m86443d2 = {"Lcom/mvlock/supriseble/bluetooth/MvLockHandlerManager;", "", "Lcom/clj/fastble/data/BleDevice;", "connetBle", "Lcom/mvlock/supriseble/bluetooth/utils/MarvelLockUtils;", "marvelUtils", "", "dataStr", "Lcom/mvlock/supriseble/bluetooth/interfaces/MvLockCallBack$MvResultCallBack;", "resultCall", "", "openLock", "(Lcom/clj/fastble/data/BleDevice;Lcom/mvlock/supriseble/bluetooth/utils/MarvelLockUtils;Ljava/lang/String;Lcom/mvlock/supriseble/bluetooth/interfaces/MvLockCallBack$MvResultCallBack;)V", "TAG", "Ljava/lang/String;", "getTAG", "()Ljava/lang/String;", "setTAG", "(Ljava/lang/String;)V", "Lcom/google/gson/Gson;", "gson", "Lcom/google/gson/Gson;", "getGson", "()Lcom/google/gson/Gson;", "setGson", "(Lcom/google/gson/Gson;)V", "<init>", "()V", "open_release"}, m86444k = 1, m86445mv = {1, 6, 0})
public final class MvLockHandlerManager {

    @NotNull
    public String TAG = "MvLock";

    @Nullable
    public Gson gson = new Gson();

    @Nullable
    public final Gson getGson() {
        return this.gson;
    }

    public final void openLock(@NotNull BleDevice connetBle, @NotNull MarvelLockUtils marvelUtils, @NotNull String dataStr, @NotNull final MvLockCallBack$MvResultCallBack resultCall) {
        Intrinsics.checkNotNullParameter(connetBle, "connetBle");
        Intrinsics.checkNotNullParameter(marvelUtils, "marvelUtils");
        Intrinsics.checkNotNullParameter(dataStr, "dataStr");
        Intrinsics.checkNotNullParameter(resultCall, "resultCall");
        marvelUtils.openLock(connetBle, dataStr, new MvLockCallBack$HandlerCallBack() { // from class: com.mvlock.supriseble.bluetooth.MvLockHandlerManager.openLock.1
            @Override // com.mvlock.supriseble.bluetooth.interfaces.MvLockCallBack$HandlerCallBack
            public void onWriteSuccess(int current, int total, @NotNull byte[] justWrite) {
                Intrinsics.checkNotNullParameter(justWrite, "justWrite");
                if (current == total) {
                    MvLockCallBack$MvResultCallBack mvLockCallBack$MvResultCallBack = resultCall;
                    Gson gson = this.getGson();
                    Intrinsics.checkNotNull(gson);
                    String json = gson.toJson(new JsonData(0, "开锁成功！", null));
                    Intrinsics.checkNotNullExpressionValue(json, "gson!!.toJson(\n         …                        )");
                    mvLockCallBack$MvResultCallBack.onSuccess(json);
                }
            }

            @Override // com.mvlock.supriseble.bluetooth.interfaces.MvLockCallBack$HandlerCallBack
            public void onWriteFailure(@Nullable BleException exception) {
                MvLockCallBack$MvResultCallBack mvLockCallBack$MvResultCallBack = resultCall;
                Gson gson = this.getGson();
                Intrinsics.checkNotNull(gson);
                String json = gson.toJson(new JsonData(-1, "开锁失败！", ""));
                Intrinsics.checkNotNullExpressionValue(json, "gson!!.toJson(JsonData(-1, \"开锁失败！\", \"\"))");
                mvLockCallBack$MvResultCallBack.onFail(json);
            }
        });
    }
}
