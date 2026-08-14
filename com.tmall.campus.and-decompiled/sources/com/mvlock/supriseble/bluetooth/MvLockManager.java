package com.mvlock.supriseble.bluetooth;

import android.app.Application;
import android.bluetooth.BluetoothGatt;
import android.util.Log;
import com.clj.fastble.BleManager;
import com.clj.fastble.data.BleDevice;
import com.clj.fastble.exception.BleException;
import com.google.gson.Gson;
import com.mvlock.supriseble.bluetooth.data.JsonData;
import com.mvlock.supriseble.bluetooth.interfaces.MvLockCallBack$ConnectCallBack;
import com.mvlock.supriseble.bluetooth.interfaces.MvLockCallBack$MvResultCallBack;
import com.mvlock.supriseble.bluetooth.utils.MarvelLockUtils;
import com.mvlock.supriseble.utils.LogUtil;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.common.MUSConfig;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: MvLockManager.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(m86442d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 72\u00020\u0001:\u00017B\u0007¢\u0006\u0004\b6\u0010\u0011J\u0015\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J=\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\t¢\u0006\u0004\b\u0005\u0010\u000fJ\r\u0010\u0010\u001a\u00020\u0004¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0012\u001a\u00020\u0004¢\u0006\u0004\b\u0012\u0010\u0011J\r\u0010\u0013\u001a\u00020\u0004¢\u0006\u0004\b\u0013\u0010\u0011J%\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ/\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u00142\u0006\u0010\u001c\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001d\u001a\u00020\tH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ/\u0010#\u001a\u00020\u00042\u0006\u0010!\u001a\u00020 2\u0006\u0010\u001c\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\"\u001a\u00020\tH\u0002¢\u0006\u0004\b#\u0010$R\"\u0010%\u001a\u00020\u00148\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\u0018\u0010,\u001a\u0004\u0018\u00010+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010-R\u0018\u0010/\u001a\u0004\u0018\u00010.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100R\u0018\u00102\u001a\u0004\u0018\u0001018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103R\u0018\u00104\u001a\u0004\u0018\u00010 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00105¨\u00068"}, m86443d2 = {"Lcom/mvlock/supriseble/bluetooth/MvLockManager;", "", "Landroid/app/Application;", "application", "", "registMvLock", "(Landroid/app/Application;)V", "", "enableLog", "", "reconnectCount", "", "reconnectInterval", "connectOverTime", "operateTimeout", "(Landroid/app/Application;ZIJJI)V", "unRegistMvLock", "()V", "disConnectMvLockBle", "cancelBle", "", "mac_id", "encryptData", "Lcom/mvlock/supriseble/bluetooth/interfaces/MvLockCallBack$MvResultCallBack;", "resultCall", "openLock", "(Ljava/lang/String;Ljava/lang/String;Lcom/mvlock/supriseble/bluetooth/interfaces/MvLockCallBack$MvResultCallBack;)V", "mac", "dataStr", "hander_Type", "connectAndHandler", "(Ljava/lang/String;Ljava/lang/String;Lcom/mvlock/supriseble/bluetooth/interfaces/MvLockCallBack$MvResultCallBack;I)V", "Lcom/clj/fastble/data/BleDevice;", "bleDevice", "handler_Type", "bleHandler", "(Lcom/clj/fastble/data/BleDevice;Ljava/lang/String;Lcom/mvlock/supriseble/bluetooth/interfaces/MvLockCallBack$MvResultCallBack;I)V", "TAG", "Ljava/lang/String;", "getTAG", "()Ljava/lang/String;", "setTAG", "(Ljava/lang/String;)V", "Lcom/mvlock/supriseble/bluetooth/utils/MarvelLockUtils;", "marvelUtils", "Lcom/mvlock/supriseble/bluetooth/utils/MarvelLockUtils;", "Lcom/google/gson/Gson;", "gson", "Lcom/google/gson/Gson;", "Lcom/mvlock/supriseble/bluetooth/MvLockHandlerManager;", "mvLockHandler", "Lcom/mvlock/supriseble/bluetooth/MvLockHandlerManager;", "mConnetBle", "Lcom/clj/fastble/data/BleDevice;", "<init>", "Companion", "open_release"}, m86444k = 1, m86445mv = {1, 6, 0})
public final class MvLockManager {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Nullable
    public static MvLockManager instance;

    @Nullable
    public BleDevice mConnetBle;

    @NotNull
    public String TAG = "api";

    @Nullable
    public MarvelLockUtils marvelUtils = new MarvelLockUtils();

    @Nullable
    public Gson gson = new Gson();

    @Nullable
    public MvLockHandlerManager mvLockHandler = new MvLockHandlerManager();

    @NotNull
    public final String getTAG() {
        return this.TAG;
    }

    /* JADX INFO: compiled from: MvLockManager.kt */
    @Metadata(m86442d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0005\u001a\u00020\u0004R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0006"}, m86443d2 = {"Lcom/mvlock/supriseble/bluetooth/MvLockManager$Companion;", "", "()V", MUSConfig.INSTANCE, "Lcom/mvlock/supriseble/bluetooth/MvLockManager;", "getManager", "open_release"}, m86444k = 1, m86445mv = {1, 6, 0}, m86447xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Companion() {
        }

        @NotNull
        public final MvLockManager getManager() {
            if (MvLockManager.instance == null) {
                MvLockManager.instance = new MvLockManager();
                MvLockManager mvLockManager = MvLockManager.instance;
                if (mvLockManager != null) {
                    return mvLockManager;
                }
                throw new NullPointerException("null cannot be cast to non-null type com.mvlock.supriseble.bluetooth.MvLockManager");
            }
            MvLockManager mvLockManager2 = MvLockManager.instance;
            if (mvLockManager2 != null) {
                return mvLockManager2;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.mvlock.supriseble.bluetooth.MvLockManager");
        }
    }

    public final void registMvLock(@NotNull Application application) {
        Intrinsics.checkNotNullParameter(application, "application");
        registMvLock(application, true, 2, 5000L, 20000L, 5000);
    }

    public final void registMvLock(@NotNull Application application, boolean enableLog, int reconnectCount, long reconnectInterval, long connectOverTime, int operateTimeout) {
        Intrinsics.checkNotNullParameter(application, "application");
        BleManager.getInstance().init(application);
        BleManager.getInstance().enableLog(enableLog).setReConnectCount(reconnectCount, reconnectInterval).setConnectOverTime(connectOverTime).setOperateTimeout(operateTimeout);
        LogUtil.enableLog = enableLog;
        if (instance == null) {
            instance = this;
        }
    }

    public final void unRegistMvLock() {
        BleManager.getInstance().disconnectAllDevice();
        BleManager.getInstance().destroy();
    }

    public final void disConnectMvLockBle() {
        if (this.mConnetBle != null) {
            cancelBle();
            MarvelLockUtils marvelLockUtils = this.marvelUtils;
            Intrinsics.checkNotNull(marvelLockUtils);
            BleDevice bleDevice = this.mConnetBle;
            Intrinsics.checkNotNull(bleDevice);
            marvelLockUtils.disConnectBle(bleDevice);
        }
    }

    public final void cancelBle() {
        if (this.mConnetBle != null) {
            MarvelLockUtils marvelLockUtils = this.marvelUtils;
            Intrinsics.checkNotNull(marvelLockUtils);
            marvelLockUtils.cancelScanBle();
        }
    }

    public final void connectAndHandler(String mac, final String dataStr, final MvLockCallBack$MvResultCallBack resultCall, final int hander_Type) {
        cancelBle();
        MarvelLockUtils marvelLockUtils = this.marvelUtils;
        Intrinsics.checkNotNull(marvelLockUtils);
        marvelLockUtils.connectBle(mac, new MvLockCallBack$ConnectCallBack() { // from class: com.mvlock.supriseble.bluetooth.MvLockManager.connectAndHandler.1
            @Override // com.mvlock.supriseble.bluetooth.interfaces.MvLockCallBack$ConnectCallBack
            public void onStartConnect() {
                LogUtil.m73389i(MvLockManager.this.getTAG(), "onStartConnect");
            }

            @Override // com.mvlock.supriseble.bluetooth.interfaces.MvLockCallBack$ConnectCallBack
            public void onDisConnected(boolean isActiveDisConnected, @Nullable BleDevice device, @Nullable BluetoothGatt gatt, int status) {
                Log.i(MvLockManager.this.getTAG(), "onDisConnected");
            }

            @Override // com.mvlock.supriseble.bluetooth.interfaces.MvLockCallBack$ConnectCallBack
            public void onConnectSuccess(@Nullable BleDevice bleDevice, @Nullable BluetoothGatt gatt, int status) {
                Log.i(MvLockManager.this.getTAG(), "onConnectSuccess");
                MvLockManager.this.mConnetBle = bleDevice;
                MvLockManager mvLockManager = MvLockManager.this;
                BleDevice bleDevice2 = mvLockManager.mConnetBle;
                Intrinsics.checkNotNull(bleDevice2);
                mvLockManager.bleHandler(bleDevice2, dataStr, resultCall, hander_Type);
            }

            @Override // com.mvlock.supriseble.bluetooth.interfaces.MvLockCallBack$ConnectCallBack
            public void onConnectFail(@Nullable BleDevice bleDevice, @Nullable BleException exception) {
                Log.i(MvLockManager.this.getTAG(), "onConnectFail=(" + exception + DinamicTokenizer.TokenRPR);
                MvLockCallBack$MvResultCallBack mvLockCallBack$MvResultCallBack = resultCall;
                Gson gson = MvLockManager.this.gson;
                Intrinsics.checkNotNull(gson);
                String json = gson.toJson(new JsonData(-1, "连接设备失败！", ""));
                Intrinsics.checkNotNullExpressionValue(json, "gson!!.toJson(JsonData(-1, \"连接设备失败！\", \"\"))");
                mvLockCallBack$MvResultCallBack.onFail(json);
            }
        });
    }

    public final void openLock(@NotNull String mac_id, @NotNull String encryptData, @NotNull MvLockCallBack$MvResultCallBack resultCall) {
        Intrinsics.checkNotNullParameter(mac_id, "mac_id");
        Intrinsics.checkNotNullParameter(encryptData, "encryptData");
        Intrinsics.checkNotNullParameter(resultCall, "resultCall");
        if (Intrinsics.areEqual(mac_id, "")) {
            Gson gson = this.gson;
            Intrinsics.checkNotNull(gson);
            String json = gson.toJson(new JsonData(-1, "连接设备失败！", "Mac地址为空"));
            Intrinsics.checkNotNullExpressionValue(json, "gson!!.toJson(JsonData(-1, \"连接设备失败！\", \"Mac地址为空\"))");
            resultCall.onFail(json);
            return;
        }
        connectAndHandler(mac_id, encryptData, resultCall, MvlockConts.INSTANCE.getMvLOCK_HANDLER_OPEN_LOCK());
    }

    public final void bleHandler(BleDevice bleDevice, String dataStr, MvLockCallBack$MvResultCallBack resultCall, int handler_Type) {
        if (handler_Type == MvlockConts.INSTANCE.getMvLOCK_HANDLER_OPEN_LOCK()) {
            MvLockHandlerManager mvLockHandlerManager = this.mvLockHandler;
            Intrinsics.checkNotNull(mvLockHandlerManager);
            Intrinsics.checkNotNull(bleDevice);
            MarvelLockUtils marvelLockUtils = this.marvelUtils;
            Intrinsics.checkNotNull(marvelLockUtils);
            mvLockHandlerManager.openLock(bleDevice, marvelLockUtils, dataStr, resultCall);
        }
    }
}
