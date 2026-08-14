package com.tmall.campus.doorlock;

import android.annotation.SuppressLint;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothGatt;
import android.bluetooth.BluetoothGattCallback;
import android.bluetooth.BluetoothGattCharacteristic;
import android.bluetooth.BluetoothGattDescriptor;
import android.bluetooth.BluetoothGattService;
import android.bluetooth.le.BluetoothLeScanner;
import android.bluetooth.le.ScanCallback;
import android.bluetooth.le.ScanFilter;
import android.bluetooth.le.ScanRecord;
import android.bluetooth.le.ScanResult;
import android.bluetooth.le.ScanSettings;
import android.content.Context;
import android.util.Log;
import com.amap.api.services.core.AMapException;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.taobao.accs.common.Constants;
import com.taobao.android.dinamicx.bindingx.DXBindingXConstant;
import com.taobao.android.riverlogger.inspector.ChannelProtocol;
import com.taobao.android.weex_framework.util.AtomString;
import com.taobao.tao.log.statistics.TLogEventConst;
import com.tmall.campus.doorlock.VocLockHelperV2;
import com.tmall.campus.doorlock.bluetooth.BluetoothHelper;
import com.tmall.campus.doorlock.bluetooth.VocCommandType;
import com.tmall.campus.doorlock.session.VocLockManager;
import com.tmall.campus.doorlock.session.VocLockSession;
import com.tmall.campus.utils.AESUtils;
import com.tmall.campus.utils.extensions.CoroutineExtensionsKt;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.DelayKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: VocLockHelperV2.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\bT\u0010UJ\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J5\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0007\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\bH\u0003¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\r\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002H\u0003¢\u0006\u0004\b\r\u0010\u000eJ!\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002H\u0003¢\u0006\u0004\b\u000f\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0013\u0010\u0006J#\u0010\u0018\u001a\u00020\b2\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u001a\u0010\u0006J\u0017\u0010\u001b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u001b\u0010\u0006J\u0017\u0010\u001c\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u001c\u0010\u0006J\u0017\u0010\u001d\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010\u001f\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u001f\u0010\u0006J\u0017\u0010 \u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b \u0010\u0006J\u0017\u0010!\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b!\u0010\u0006J\u0017\u0010\"\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\"\u0010\u0006J\u0017\u0010#\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b#\u0010\u0006J\u0017\u0010$\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b$\u0010\u0006J\u0017\u0010%\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b%\u0010\u0006J\u0017\u0010&\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b&\u0010\u0006J\u0017\u0010)\u001a\u00020\u00042\u0006\u0010(\u001a\u00020'H\u0003¢\u0006\u0004\b)\u0010*J\u0017\u0010+\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0003¢\u0006\u0004\b+\u0010\u0006J\"\u0010-\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010,\u001a\u0004\u0018\u00010\u0002H\u0082@¢\u0006\u0004\b-\u0010.J\u0018\u0010/\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0083@¢\u0006\u0004\b/\u00100J\u0019\u00102\u001a\u00020\u00022\b\u00101\u001a\u0004\u0018\u00010\u0002H\u0002¢\u0006\u0004\b2\u00103J\u0019\u00106\u001a\u0004\u0018\u0001052\u0006\u00104\u001a\u00020\u0002H\u0002¢\u0006\u0004\b6\u00107J)\u0010!\u001a\u00020\u00042\u0006\u00109\u001a\u0002082\u0006\u0010;\u001a\u00020:2\n\b\u0002\u0010=\u001a\u0004\u0018\u00010<¢\u0006\u0004\b!\u0010>J%\u0010#\u001a\u00020\u00042\u0006\u00109\u001a\u0002082\u0006\u0010;\u001a\u00020:2\u0006\u0010=\u001a\u00020?¢\u0006\u0004\b#\u0010@J'\u0010%\u001a\u00020\u00042\u0006\u00109\u001a\u0002082\u0006\u0010;\u001a\u00020:2\b\u0010=\u001a\u0004\u0018\u00010A¢\u0006\u0004\b%\u0010BJ'\u0010D\u001a\u00020\u00042\u0006\u00109\u001a\u0002082\u0006\u0010;\u001a\u00020:2\b\u0010=\u001a\u0004\u0018\u00010C¢\u0006\u0004\bD\u0010EJ\u0019\u0010G\u001a\u00020\u00042\b\u0010=\u001a\u0004\u0018\u00010FH\u0007¢\u0006\u0004\bG\u0010HR\u0014\u0010I\u001a\u00020\u00028\u0002X\u0082D¢\u0006\u0006\n\u0004\bI\u0010JR\u0018\u0010L\u001a\u0004\u0018\u00010K8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u0010MR\u0018\u0010O\u001a\u0004\u0018\u00010N8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bO\u0010PR\u0018\u0010R\u001a\u0004\u0018\u00010Q8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bR\u0010S¨\u0006V"}, m86443d2 = {"Lcom/tmall/campus/doorlock/VocLockHelperV2;", "", "", ChannelProtocol.SessionId, "", "startLockOperation", "(Ljava/lang/String;)V", Constants.KYE_MAC_ADDRESS, "", TLogEventConst.PARAM_IS_RETRY, "enableRetry", "findDevices", "(Ljava/lang/String;Ljava/lang/String;ZZ)V", "onDeviceFound", "(Ljava/lang/String;Ljava/lang/String;)V", "connect", "Landroid/bluetooth/BluetoothGattCallback;", "createGattCallback", "(Ljava/lang/String;)Landroid/bluetooth/BluetoothGattCallback;", "startNotificationService", "Landroid/bluetooth/BluetoothGatt;", "bluetoothGatt", "Landroid/bluetooth/BluetoothGattCharacteristic;", "characteristic", "enableCharacteristicNotifications", "(Landroid/bluetooth/BluetoothGatt;Landroid/bluetooth/BluetoothGattCharacteristic;)Z", "handleDisconnection", "writeNextCommand", "onMessageReceiveEnd", "isLinkEstablished", "(Ljava/lang/String;)Z", "requestRandomNum", "establishEncryptedLink", "unlock", "generateKey", "activate", "requestBattery", DXBindingXConstant.RESET, "reconnect", "Lcom/tmall/campus/doorlock/session/VocLockSession;", "session", "resetSessionResources", "(Lcom/tmall/campus/doorlock/session/VocLockSession;)V", "disconnect", "command", "writeValue", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sendNextPacket", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "advertisString", "getSerialNumber", "(Ljava/lang/String;)Ljava/lang/String;", "message", "", "extractBattery", "(Ljava/lang/String;)Ljava/lang/Integer;", "Landroid/content/Context;", AtomString.ATOM_EXT_context, "Lcom/tmall/campus/doorlock/JSBParams;", "vocJsbParam", "Lcom/tmall/campus/doorlock/UnlockCallback;", "callback", "(Landroid/content/Context;Lcom/tmall/campus/doorlock/JSBParams;Lcom/tmall/campus/doorlock/UnlockCallback;)V", "Lcom/tmall/campus/doorlock/ActivateCallback;", "(Landroid/content/Context;Lcom/tmall/campus/doorlock/JSBParams;Lcom/tmall/campus/doorlock/ActivateCallback;)V", "Lcom/tmall/campus/doorlock/ResetCallback;", "(Landroid/content/Context;Lcom/tmall/campus/doorlock/JSBParams;Lcom/tmall/campus/doorlock/ResetCallback;)V", "Lcom/tmall/campus/doorlock/BatteryCallback;", "battery", "(Landroid/content/Context;Lcom/tmall/campus/doorlock/JSBParams;Lcom/tmall/campus/doorlock/BatteryCallback;)V", "Lcom/tmall/campus/doorlock/DisconnectCallback;", "disconnectAll", "(Lcom/tmall/campus/doorlock/DisconnectCallback;)V", "TAG", "Ljava/lang/String;", "Landroid/bluetooth/BluetoothAdapter;", "btAdapter", "Landroid/bluetooth/BluetoothAdapter;", "Landroid/bluetooth/le/BluetoothLeScanner;", "mLeScanner", "Landroid/bluetooth/le/BluetoothLeScanner;", "Landroid/bluetooth/le/ScanCallback;", "mLeScanCallback", "Landroid/bluetooth/le/ScanCallback;", "<init>", "()V", "biz_voclock_release"}, m86444k = 1, m86445mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nVocLockHelperV2.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VocLockHelperV2.kt\ncom/tmall/campus/doorlock/VocLockHelperV2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,999:1\n1#2:1000\n*E\n"})
public final class VocLockHelperV2 {

    @NotNull
    public final String TAG = "VocLockHelperV2";

    @Nullable
    public BluetoothAdapter btAdapter = BluetoothAdapter.getDefaultAdapter();

    @Nullable
    public ScanCallback mLeScanCallback;

    @Nullable
    public BluetoothLeScanner mLeScanner;

    /* JADX INFO: compiled from: VocLockHelperV2.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[VocCommandType.values().length];
            try {
                iArr[VocCommandType.UNLOCK_FINISH.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[VocCommandType.ACTIVATE_FINISH.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[VocCommandType.RESET_FINISH.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[VocCommandType.BATTERY_FINISH.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[VocCommandType.DISCONNECT_FOR_RECONNECT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[VocCommandType.DISCONNECT.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[VocCommandType.REQUEST_RANDOM_NUMBER.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[VocCommandType.ENCRYPTED_LINK_ESTABLISH.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[VocCommandType.UNLOCK.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[VocCommandType.GENERATE_KEY.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[VocCommandType.BATTERY_LEVEL.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[VocCommandType.RESET.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[VocCommandType.RECONNECT.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr[VocCommandType.ACTIVATE.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.doorlock.VocLockHelperV2$sendNextPacket$1 */
    /* JADX INFO: compiled from: VocLockHelperV2.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.doorlock.VocLockHelperV2", m86453f = "VocLockHelperV2.kt", m86454i = {0, 0, 0}, m86455l = {933}, m86456m = "sendNextPacket", m86457n = {ChannelProtocol.SessionId, "session", "packet"}, m86458s = {"L$0", "L$1", "L$2"})
    public static final class C222051 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C222051(Continuation<? super C222051> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return VocLockHelperV2.this.sendNextPacket(null, this);
        }
    }

    public final void unlock(@NotNull Context context, @NotNull JSBParams vocJsbParam, @Nullable UnlockCallback callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(vocJsbParam, "vocJsbParam");
        Log.d(this.TAG, "unlock: macAddress: " + vocJsbParam.getMacAddress() + " activationKey: " + vocJsbParam.getActivationKey());
        VocLogger.INSTANCE.report("connect", "unlock", "macAddress: " + vocJsbParam.getMacAddress() + " activationKey: " + vocJsbParam.getActivationKey() + " advertisString: " + vocJsbParam.getAdvertisString());
        VocLockManager vocLockManager = VocLockManager.INSTANCE;
        if (callback == null) {
            callback = new UnlockCallback() { // from class: com.tmall.campus.doorlock.VocLockHelperV2$unlock$sessionId$1
                @Override // com.tmall.campus.doorlock.UnlockCallback
                public void onUnlockFailed(@Nullable String code, @Nullable String message) {
                }

                @Override // com.tmall.campus.doorlock.UnlockCallback
                public void onUnlockSuccess() {
                }
            };
        }
        String strUnlock = vocLockManager.unlock(context, vocJsbParam, callback);
        if (strUnlock != null) {
            startLockOperation(strUnlock);
        }
    }

    public final void activate(@NotNull Context context, @NotNull JSBParams vocJsbParam, @NotNull ActivateCallback callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(vocJsbParam, "vocJsbParam");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Log.d(this.TAG, "activate: macAddress: " + vocJsbParam.getMacAddress());
        VocLogger.INSTANCE.report("connect", "activate", "macAddress: " + vocJsbParam.getMacAddress() + " activationKey: " + vocJsbParam.getActivationKey() + " advertisString: " + vocJsbParam.getAdvertisString());
        String strActivate = VocLockManager.INSTANCE.activate(context, vocJsbParam, callback);
        if (strActivate != null) {
            startLockOperation(strActivate);
        }
    }

    public final void reset(@NotNull Context context, @NotNull JSBParams vocJsbParam, @Nullable ResetCallback callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(vocJsbParam, "vocJsbParam");
        Log.d(this.TAG, "reset: macAddress: " + vocJsbParam.getMacAddress());
        VocLogger.INSTANCE.report("connect", DXBindingXConstant.RESET, "macAddress: " + vocJsbParam.getMacAddress() + " activationKey: " + vocJsbParam.getActivationKey() + " advertisString: " + vocJsbParam.getAdvertisString());
        VocLockManager vocLockManager = VocLockManager.INSTANCE;
        if (callback == null) {
            callback = new ResetCallback() { // from class: com.tmall.campus.doorlock.VocLockHelperV2$reset$sessionId$1
                @Override // com.tmall.campus.doorlock.ResetCallback
                public void onResetFailed(@Nullable String code, @Nullable String message) {
                }

                @Override // com.tmall.campus.doorlock.ResetCallback
                public void onResetSuccess() {
                }
            };
        }
        String strReset = vocLockManager.reset(context, vocJsbParam, callback);
        if (strReset != null) {
            startLockOperation(strReset);
        }
    }

    public final void battery(@NotNull Context context, @NotNull JSBParams vocJsbParam, @Nullable BatteryCallback callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(vocJsbParam, "vocJsbParam");
        VocLogger.INSTANCE.report("connect", "battery", "macAddress: " + vocJsbParam.getMacAddress() + " activationKey: " + vocJsbParam.getActivationKey() + " advertisString: " + vocJsbParam.getAdvertisString());
        VocLockManager vocLockManager = VocLockManager.INSTANCE;
        if (callback == null) {
            callback = new BatteryCallback() { // from class: com.tmall.campus.doorlock.VocLockHelperV2$battery$sessionId$1
                @Override // com.tmall.campus.doorlock.BatteryCallback
                public void onBatteryFailed(@Nullable String code, @Nullable String message) {
                }

                @Override // com.tmall.campus.doorlock.BatteryCallback
                public void onBatterySuccess(@Nullable String battery) {
                }
            };
        }
        String strBattery = vocLockManager.battery(context, vocJsbParam, callback);
        if (strBattery != null) {
            startLockOperation(strBattery);
        }
    }

    @SuppressLint({"MissingPermission"})
    public final void disconnectAll(@Nullable DisconnectCallback callback) {
        VocLogger.INSTANCE.report("connect", "disconnectAll");
        ScanCallback scanCallback = this.mLeScanCallback;
        if (scanCallback != null) {
            BluetoothLeScanner bluetoothLeScanner = this.mLeScanner;
            if (bluetoothLeScanner != null) {
                bluetoothLeScanner.stopScan(scanCallback);
            }
            this.mLeScanCallback = null;
        }
        VocLockManager.INSTANCE.disconnectAll(callback);
    }

    public final void startLockOperation(String sessionId) {
        String activationKey;
        VocLockManager vocLockManager = VocLockManager.INSTANCE;
        VocLockSession session = vocLockManager.getSession(sessionId);
        if (session == null) {
            return;
        }
        String macAddress = session.getParams().getMacAddress();
        if (macAddress == null || StringsKt__StringsJVMKt.isBlank(macAddress)) {
            VocLockManager.failSession$default(vocLockManager, sessionId, VOCError.EMPTY_MAC_ADDRESS, null, 4, null);
        } else if (session.getOperationType() != VocLockSession.OperationType.ACTIVATE && ((activationKey = session.getParams().getActivationKey()) == null || StringsKt__StringsJVMKt.isBlank(activationKey))) {
            VocLockManager.failSession$default(vocLockManager, sessionId, VOCError.EMPTY_ACTIVATION_KEY, null, 4, null);
        } else {
            findDevices$default(this, sessionId, session.getParams().getMacAddress(), false, session.getOperationType() == VocLockSession.OperationType.UNLOCK && VocStatistics.INSTANCE.getSCAN_NEED_RETRY(), 4, null);
        }
    }

    public static /* synthetic */ void findDevices$default(VocLockHelperV2 vocLockHelperV2, String str, String str2, boolean z, boolean z2, int i, Object obj) {
        if ((i & 4) != 0) {
            z = false;
        }
        if ((i & 8) != 0) {
            z2 = false;
        }
        vocLockHelperV2.findDevices(str, str2, z, z2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v1, types: [android.bluetooth.le.ScanCallback, com.tmall.campus.doorlock.VocLockHelperV2$findDevices$scanCallback$1] */
    @SuppressLint({"MissingPermission"})
    public final void findDevices(final String sessionId, final String macAddress, final boolean isRetry, final boolean enableRetry) {
        VocLockManager vocLockManager = VocLockManager.INSTANCE;
        VocLockSession session = vocLockManager.getSession(sessionId);
        if (session == 0) {
            return;
        }
        Log.d(this.TAG, "findDevices: start for session " + sessionId + ", isRetry: " + isRetry);
        session.setScanTime(System.currentTimeMillis());
        session.updateState(VocLockSession.SessionState.SCANNING);
        if (this.mLeScanner == null) {
            BluetoothAdapter bluetoothAdapter = this.btAdapter;
            this.mLeScanner = bluetoothAdapter != null ? bluetoothAdapter.getBluetoothLeScanner() : null;
        }
        BluetoothAdapter bluetoothAdapter2 = this.btAdapter;
        if (bluetoothAdapter2 == null) {
            VocLockManager.failSession$default(vocLockManager, sessionId, VOCError.DEVICE_NOT_SUPPORT, null, 4, null);
            return;
        }
        if (bluetoothAdapter2 == null || !bluetoothAdapter2.isEnabled()) {
            VocLockManager.failSession$default(vocLockManager, sessionId, VOCError.BLUETOOTH_DISABLED, null, 4, null);
            return;
        }
        final ?? r6 = new ScanCallback() { // from class: com.tmall.campus.doorlock.VocLockHelperV2$findDevices$scanCallback$1
            @Override // android.bluetooth.le.ScanCallback
            public void onScanResult(int callbackType, @NotNull ScanResult result) {
                BluetoothHelper bluetoothHelper;
                String strByteArrayToHex;
                String upperCase;
                Intrinsics.checkNotNullParameter(result, "result");
                super.onScanResult(callbackType, result);
                try {
                    ScanRecord scanRecord = result.getScanRecord();
                    if (scanRecord == null) {
                        return;
                    }
                    Log.d(this.this$0.TAG, "onScanResult: deviceName: " + result.getDevice().getName() + " deviceId: " + result.getDevice().getAddress());
                    String address = result.getDevice().getAddress();
                    String deviceName = scanRecord.getDeviceName();
                    byte[] bytes = scanRecord.getBytes();
                    if (bytes == null || bytes.length == 0 || deviceName == null || !Intrinsics.areEqual(deviceName, "~vTmallLock") || (strByteArrayToHex = (bluetoothHelper = BluetoothHelper.INSTANCE).byteArrayToHex(bytes)) == null) {
                        return;
                    }
                    Locale locale = Locale.ROOT;
                    String upperCase2 = strByteArrayToHex.toUpperCase(locale);
                    Intrinsics.checkNotNullExpressionValue(upperCase2, "toUpperCase(...)");
                    if (upperCase2 == null) {
                        return;
                    }
                    int iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) upperCase2, "FF", 0, false, 6, (Object) null);
                    String strSubstring = upperCase2.substring(iIndexOf$default + 4, iIndexOf$default + 16);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                    String macAddress2 = bluetoothHelper.formatMacAddress(strSubstring);
                    String str = macAddress;
                    if (str != null) {
                        upperCase = str.toUpperCase(locale);
                        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                    } else {
                        upperCase = null;
                    }
                    if (Intrinsics.areEqual(macAddress2, upperCase)) {
                        this.this$0.onDeviceFound(sessionId, address);
                    }
                } catch (Exception e) {
                    Log.d(this.this$0.TAG, "onScanResult: " + e.getMessage());
                    VocLockManager.INSTANCE.failSession(sessionId, VOCError.UNKNOWN, e.getMessage());
                }
            }
        };
        this.mLeScanCallback = r6;
        session.setScanCallback(r6);
        session.setLeScanner(this.mLeScanner);
        try {
            BluetoothLeScanner bluetoothLeScanner = this.mLeScanner;
            if (bluetoothLeScanner != 0) {
                bluetoothLeScanner.stopScan((ScanCallback) r6);
            }
            ScanSettings scanSettingsBuild = new ScanSettings.Builder().setScanMode(2).setCallbackType(1).setMatchMode(1).build();
            BluetoothLeScanner bluetoothLeScanner2 = this.mLeScanner;
            if (bluetoothLeScanner2 != 0) {
                bluetoothLeScanner2.startScan((List<ScanFilter>) null, scanSettingsBuild, (ScanCallback) r6);
            }
            session.getTimeOutHandler().postDelayed(new Runnable() { // from class: com.tmall.campus.doorlock.VocLockHelperV2$$ExternalSyntheticLambda4
                @Override // java.lang.Runnable
                public final void run() {
                    VocLockHelperV2.findDevices$lambda$1(this.f$0, r6, isRetry, enableRetry, sessionId, macAddress);
                }
            }, VocStatistics.INSTANCE.getSCAN_TIMEOUT());
        } catch (Exception e) {
            VocLockManager vocLockManager2 = VocLockManager.INSTANCE;
            VOCError vOCError = VOCError.UNKNOWN;
            String message = e.getMessage();
            if (message == null) {
                message = AMapException.AMAP_CLIENT_UNKNOWN_ERROR;
            }
            vocLockManager2.failSession(sessionId, vOCError, message);
        }
    }

    public static final void findDevices$lambda$1(VocLockHelperV2 this$0, VocLockHelperV2$findDevices$scanCallback$1 scanCallback, boolean z, boolean z2, String sessionId, String str) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(scanCallback, "$scanCallback");
        Intrinsics.checkNotNullParameter(sessionId, "$sessionId");
        BluetoothAdapter bluetoothAdapter = this$0.btAdapter;
        if (bluetoothAdapter != null && bluetoothAdapter.isEnabled()) {
            try {
                BluetoothLeScanner bluetoothLeScanner = this$0.mLeScanner;
                if (bluetoothLeScanner != null) {
                    bluetoothLeScanner.stopScan(scanCallback);
                }
            } catch (Exception e) {
                Log.w(this$0.TAG, "stopScan failed in scan timeout: " + e.getMessage());
            }
        }
        if (!z && z2) {
            VocLogger.INSTANCE.report("connect", "scan timeout, retrying");
            Log.d(this$0.TAG, "findDevices: scan timeout, retrying for session " + sessionId);
            this$0.findDevices(sessionId, str, true, true);
            return;
        }
        VocLogger.INSTANCE.reportTime("蓝牙扫描时长", String.valueOf(str), "超时");
        Log.d(this$0.TAG, "findDevices: scan timeout after retry, failing session " + sessionId);
        VocLockManager.failSession$default(VocLockManager.INSTANCE, sessionId, VOCError.SCAN_TIMEOUT, null, 4, null);
    }

    @SuppressLint({"MissingPermission"})
    public final void onDeviceFound(final String sessionId, final String macAddress) {
        BluetoothLeScanner leScanner;
        BluetoothLeScanner bluetoothLeScanner;
        VocLockManager vocLockManager = VocLockManager.INSTANCE;
        VocLockSession session = vocLockManager.getSession(sessionId);
        if (session == null) {
            return;
        }
        Log.d(this.TAG, "onDeviceFound: macAddress: " + macAddress + " for session " + sessionId);
        VocLogger vocLogger = VocLogger.INSTANCE;
        StringBuilder sb = new StringBuilder();
        sb.append("macAddress: ");
        sb.append(macAddress);
        vocLogger.report("connect", "onDeviceFound", sb.toString());
        vocLogger.reportTime("蓝牙扫描时长", String.valueOf(macAddress), String.valueOf(System.currentTimeMillis() - session.getScanTime()));
        session.getTimeOutHandler().removeCallbacksAndMessages(null);
        if (macAddress == null || StringsKt__StringsJVMKt.isBlank(macAddress)) {
            VocLockManager.failSession$default(vocLockManager, sessionId, VOCError.EMPTY_MAC_ADDRESS, null, 4, null);
            return;
        }
        BluetoothAdapter bluetoothAdapter = this.btAdapter;
        if (bluetoothAdapter != null && bluetoothAdapter.isEnabled()) {
            try {
                ScanCallback scanCallback = this.mLeScanCallback;
                if (scanCallback != null && (bluetoothLeScanner = this.mLeScanner) != null) {
                    bluetoothLeScanner.stopScan(scanCallback);
                }
            } catch (Exception e) {
                Log.w(this.TAG, "stopScan failed in onDeviceFound (global): " + e.getMessage());
            }
        }
        BluetoothAdapter bluetoothAdapter2 = this.btAdapter;
        if (bluetoothAdapter2 != null && bluetoothAdapter2.isEnabled()) {
            try {
                ScanCallback scanCallback2 = session.getScanCallback();
                if (scanCallback2 != null && (leScanner = session.getLeScanner()) != null) {
                    leScanner.stopScan(scanCallback2);
                }
            } catch (Exception e2) {
                Log.w(this.TAG, "stopScan failed in onDeviceFound (session): " + e2.getMessage());
            }
        }
        session.setScanCallback(null);
        session.setLeScanner(null);
        session.getTimeOutHandler().postDelayed(new Runnable() { // from class: com.tmall.campus.doorlock.VocLockHelperV2$$ExternalSyntheticLambda5
            @Override // java.lang.Runnable
            public final void run() {
                VocLockHelperV2.onDeviceFound$lambda$4(this.f$0, sessionId, macAddress);
            }
        }, 500L);
    }

    public static final void onDeviceFound$lambda$4(VocLockHelperV2 this$0, String sessionId, String str) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(sessionId, "$sessionId");
        this$0.connect(sessionId, str);
    }

    @SuppressLint({"MissingPermission"})
    public final void connect(final String sessionId, final String macAddress) {
        VocLockManager vocLockManager = VocLockManager.INSTANCE;
        VocLockSession session = vocLockManager.getSession(sessionId);
        if (session == null) {
            return;
        }
        BluetoothAdapter bluetoothAdapter = this.btAdapter;
        if (bluetoothAdapter == null) {
            VocLockManager.failSession$default(vocLockManager, sessionId, VOCError.DEVICE_NOT_SUPPORT, null, 4, null);
            return;
        }
        if (bluetoothAdapter == null || !bluetoothAdapter.isEnabled()) {
            VocLockManager.failSession$default(vocLockManager, sessionId, VOCError.BLUETOOTH_DISABLED, null, 4, null);
            return;
        }
        BluetoothAdapter bluetoothAdapter2 = this.btAdapter;
        BluetoothDevice remoteDevice = bluetoothAdapter2 != null ? bluetoothAdapter2.getRemoteDevice(macAddress) : null;
        if (remoteDevice == null) {
            VocLockManager.failSession$default(vocLockManager, sessionId, VOCError.DEVICE_NOT_FOUND, null, 4, null);
            return;
        }
        session.setConnectTime(System.currentTimeMillis());
        session.updateState(VocLockSession.SessionState.CONNECTING);
        VocLogger.INSTANCE.report("connect", "start connect");
        session.setBluetoothGatt(remoteDevice.connectGatt(session.getContext(), false, createGattCallback(sessionId)));
        session.getTimeOutHandler().postDelayed(new Runnable() { // from class: com.tmall.campus.doorlock.VocLockHelperV2$$ExternalSyntheticLambda6
            @Override // java.lang.Runnable
            public final void run() {
                VocLockHelperV2.connect$lambda$5(macAddress, this, sessionId);
            }
        }, VocStatistics.INSTANCE.getCONNECT_TIMEOUT());
        Log.d(this.TAG, "connect: Trying to create a new connection for session " + sessionId);
    }

    public static final void connect$lambda$5(String str, VocLockHelperV2 this$0, String sessionId) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(sessionId, "$sessionId");
        VocLogger.INSTANCE.reportTime("连接时长", String.valueOf(str), "超时");
        Log.d(this$0.TAG, "connect timeOut for session " + sessionId);
        VocLockManager.failSession$default(VocLockManager.INSTANCE, sessionId, VOCError.CONNECT_TIMEOUT, null, 4, null);
    }

    /* JADX INFO: renamed from: com.tmall.campus.doorlock.VocLockHelperV2$createGattCallback$1 */
    /* JADX INFO: compiled from: VocLockHelperV2.kt */
    @Metadata(m86442d1 = {"\u00007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001a\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\nH\u0016J\"\u0010\u000b\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\rH\u0016J\"\u0010\u000e\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\rH\u0017J\"\u0010\u0010\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\f\u001a\u00020\rH\u0016J\u0018\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\rH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, m86443d2 = {"com/tmall/campus/doorlock/VocLockHelperV2$createGattCallback$1", "Landroid/bluetooth/BluetoothGattCallback;", "communicationTimeoutRunnable", "Ljava/lang/Runnable;", "messageReceiveTimeoutRunnable", "onCharacteristicChanged", "", "gatt", "Landroid/bluetooth/BluetoothGatt;", "characteristic", "Landroid/bluetooth/BluetoothGattCharacteristic;", "onCharacteristicWrite", "status", "", "onConnectionStateChange", "newState", "onDescriptorWrite", "descriptor", "Landroid/bluetooth/BluetoothGattDescriptor;", "onServicesDiscovered", "biz_voclock_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final class C221981 extends BluetoothGattCallback {
        public final /* synthetic */ String $sessionId;

        @NotNull
        public final Runnable communicationTimeoutRunnable;

        @NotNull
        public final Runnable messageReceiveTimeoutRunnable;
        public final /* synthetic */ VocLockHelperV2 this$0;

        public C221981(final String str, final VocLockHelperV2 vocLockHelperV2) {
            this.$sessionId = str;
            this.this$0 = vocLockHelperV2;
            Runnable runnable = new Runnable() { // from class: com.tmall.campus.doorlock.VocLockHelperV2$createGattCallback$1$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    VocLockHelperV2.C221981.communicationTimeoutRunnable$lambda$0(vocLockHelperV2, str);
                }
            };
            this.communicationTimeoutRunnable = runnable;
            VocLockSession session = VocLockManager.INSTANCE.getSession(str);
            if (session != null) {
                session.setCommunicationTimeoutRunnable(runnable);
            }
            this.messageReceiveTimeoutRunnable = new Runnable() { // from class: com.tmall.campus.doorlock.VocLockHelperV2$createGattCallback$1$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    VocLockHelperV2.C221981.messageReceiveTimeoutRunnable$lambda$5(vocLockHelperV2, str);
                }
            };
        }

        public static final void communicationTimeoutRunnable$lambda$0(VocLockHelperV2 this$0, String sessionId) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            Intrinsics.checkNotNullParameter(sessionId, "$sessionId");
            Log.d(this$0.TAG, "communication timeOut for session " + sessionId);
            VocLockManager.failSession$default(VocLockManager.INSTANCE, sessionId, VOCError.COMMUNICATION_TIMEOUT, null, 4, null);
        }

        @Override // android.bluetooth.BluetoothGattCallback
        @SuppressLint({"MissingPermission"})
        public void onConnectionStateChange(@Nullable BluetoothGatt gatt, int status, int newState) {
            VocLockSession session = VocLockManager.INSTANCE.getSession(this.$sessionId);
            if (session == null) {
                return;
            }
            Log.d(this.this$0.TAG, "onConnectionStateChange: " + status + ", " + newState + " for session " + this.$sessionId);
            VocLogger vocLogger = VocLogger.INSTANCE;
            StringBuilder sb = new StringBuilder();
            sb.append("status: ");
            sb.append(status);
            vocLogger.report("connect", "onConnectionStateChange", sb.toString(), "newState: " + newState);
            if (newState == 0) {
                CoroutineExtensionsKt.launch$default(session.getContext(), (CoroutineContext) null, (CoroutineStart) null, new VocLockHelperV2$createGattCallback$1$onConnectionStateChange$1(this.this$0, this.$sessionId, null), 3, (Object) null);
                return;
            }
            if (newState == 2) {
                if (session.isFinished()) {
                    Log.w(this.this$0.TAG, "Connection success but session already finished: " + this.$sessionId + ", state: " + session.getState());
                    return;
                }
                vocLogger.reportTime("连接时长", String.valueOf(session.getParams().getMacAddress()), String.valueOf(System.currentTimeMillis() - session.getConnectTime()));
                session.getTimeOutHandler().removeCallbacksAndMessages(null);
                session.updateState(VocLockSession.SessionState.CONNECTED);
                BluetoothGatt bluetoothGatt = session.getBluetoothGatt();
                if (bluetoothGatt != null) {
                    bluetoothGatt.discoverServices();
                    return;
                }
                return;
            }
            CoroutineExtensionsKt.launch$default(session.getContext(), (CoroutineContext) null, (CoroutineStart) null, new VocLockHelperV2$createGattCallback$1$onConnectionStateChange$2(this.$sessionId, null), 3, (Object) null);
        }

        @Override // android.bluetooth.BluetoothGattCallback
        public void onServicesDiscovered(@NotNull BluetoothGatt gatt, int status) {
            Object obj;
            BluetoothGattService next;
            Object next2;
            Intrinsics.checkNotNullParameter(gatt, "gatt");
            VocLockSession session = VocLockManager.INSTANCE.getSession(this.$sessionId);
            if (session == null) {
                return;
            }
            Log.d(this.this$0.TAG, "onServicesDiscovered: " + status + " for session " + this.$sessionId);
            Iterator<BluetoothGattService> it = gatt.getServices().iterator();
            while (true) {
                obj = null;
                if (!it.hasNext()) {
                    next = null;
                    break;
                } else {
                    next = it.next();
                    if (Intrinsics.areEqual(next.getUuid().toString(), VocStatistics.INSTANCE.getSERVICE_UUID())) {
                        break;
                    }
                }
            }
            if (next == null) {
                VocLockManager.failSession$default(VocLockManager.INSTANCE, this.$sessionId, VOCError.SERVICE_NOT_FOUND, null, 4, null);
                return;
            }
            List<BluetoothGattCharacteristic> characteristics = next.getCharacteristics();
            Intrinsics.checkNotNullExpressionValue(characteristics, "getCharacteristics(...)");
            Iterator<T> it2 = characteristics.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    next2 = null;
                    break;
                }
                next2 = it2.next();
                BluetoothGattCharacteristic bluetoothGattCharacteristic = (BluetoothGattCharacteristic) next2;
                if (bluetoothGattCharacteristic == null || (bluetoothGattCharacteristic.getProperties() & 4) != 0 || (bluetoothGattCharacteristic.getProperties() & 8) != 0) {
                    break;
                }
            }
            session.setWriteCharacteristic((BluetoothGattCharacteristic) next2);
            List<BluetoothGattCharacteristic> characteristics2 = next.getCharacteristics();
            Intrinsics.checkNotNullExpressionValue(characteristics2, "getCharacteristics(...)");
            Iterator<T> it3 = characteristics2.iterator();
            while (true) {
                if (!it3.hasNext()) {
                    break;
                }
                Object next3 = it3.next();
                BluetoothGattCharacteristic bluetoothGattCharacteristic2 = (BluetoothGattCharacteristic) next3;
                boolean z = false;
                if (bluetoothGattCharacteristic2 != null && (bluetoothGattCharacteristic2.getProperties() & 16) == 0) {
                    z = true;
                }
                if (!z) {
                    obj = next3;
                    break;
                }
            }
            session.setNotifyCharacteristic((BluetoothGattCharacteristic) obj);
            if (session.getWriteCharacteristic() != null && session.getNotifyCharacteristic() != null) {
                this.this$0.startNotificationService(this.$sessionId);
            } else {
                VocLockManager.failSession$default(VocLockManager.INSTANCE, this.$sessionId, VOCError.CHARACTERISTIC_NOT_FOUND, null, 4, null);
            }
        }

        @Override // android.bluetooth.BluetoothGattCallback
        public void onCharacteristicWrite(@Nullable BluetoothGatt gatt, @NotNull BluetoothGattCharacteristic characteristic, int status) {
            Intrinsics.checkNotNullParameter(characteristic, "characteristic");
            VocLockManager vocLockManager = VocLockManager.INSTANCE;
            VocLockSession session = vocLockManager.getSession(this.$sessionId);
            if (session == null) {
                return;
            }
            VocLogger.INSTANCE.report("connect", "onCharacteristicWrite", "status: " + status);
            Log.d(this.this$0.TAG, "onCharacteristicWrite: status: " + status + " characteristic " + BluetoothHelper.INSTANCE.byteArrayToHex(characteristic.getValue()) + ' ' + characteristic.getValue().length);
            if (status != 0) {
                VocLockManager.failSession$default(vocLockManager, this.$sessionId, VOCError.CONNECT_FAILED, null, 4, null);
            } else {
                CoroutineExtensionsKt.launch$default(session.getContext(), (CoroutineContext) null, (CoroutineStart) null, new VocLockHelperV2$createGattCallback$1$onCharacteristicWrite$1(this.this$0, this.$sessionId, null), 3, (Object) null);
            }
        }

        @Override // android.bluetooth.BluetoothGattCallback
        public void onCharacteristicChanged(@Nullable BluetoothGatt gatt, @NotNull BluetoothGattCharacteristic characteristic) throws IOException {
            Intrinsics.checkNotNullParameter(characteristic, "characteristic");
            VocLockSession session = VocLockManager.INSTANCE.getSession(this.$sessionId);
            if (session == null) {
                return;
            }
            String str = this.this$0.TAG;
            StringBuilder sb = new StringBuilder();
            sb.append("onCharacteristicChanged: value: ");
            sb.append(characteristic.getValue().length);
            sb.append("  ");
            BluetoothHelper bluetoothHelper = BluetoothHelper.INSTANCE;
            sb.append(bluetoothHelper.byteArrayToHex(characteristic.getValue()));
            sb.append(" for session ");
            sb.append(this.$sessionId);
            Log.d(str, sb.toString());
            VocLogger.INSTANCE.report("response", "onCharacteristicChanged", "size: " + characteristic.getValue().length, "value: " + bluetoothHelper.byteArrayToHex(characteristic.getValue()));
            UUID uuid = characteristic.getUuid();
            BluetoothGattCharacteristic notifyCharacteristic = session.getNotifyCharacteristic();
            if (Intrinsics.areEqual(uuid, notifyCharacteristic != null ? notifyCharacteristic.getUuid() : null)) {
                byte[] value = characteristic.getValue();
                if (value == null || value.length != 0) {
                    Runnable communicationTimeoutRunnable = session.getCommunicationTimeoutRunnable();
                    if (communicationTimeoutRunnable != null) {
                        session.getTimeOutHandler().removeCallbacks(communicationTimeoutRunnable);
                    }
                    session.getTimeOutHandler().removeCallbacks(this.messageReceiveTimeoutRunnable);
                    session.getTimeOutHandler().postDelayed(this.messageReceiveTimeoutRunnable, 200L);
                    session.getMessageBuffer().write(value);
                }
            }
        }

        @Override // android.bluetooth.BluetoothGattCallback
        public void onDescriptorWrite(@Nullable BluetoothGatt gatt, @NotNull BluetoothGattDescriptor descriptor, int status) {
            Intrinsics.checkNotNullParameter(descriptor, "descriptor");
            Log.d(this.this$0.TAG, "onDescriptorWrite: " + status + " for session " + this.$sessionId);
            VocLogger vocLogger = VocLogger.INSTANCE;
            StringBuilder sb = new StringBuilder();
            sb.append("status: ");
            sb.append(status);
            vocLogger.report("connect", "onDescriptorWrite", sb.toString());
            if (status == 0) {
                this.this$0.writeNextCommand(this.$sessionId);
            } else {
                VocLockManager.failSession$default(VocLockManager.INSTANCE, this.$sessionId, VOCError.ENABLE_NOTIFICATION_FAILED, null, 4, null);
            }
        }

        public static final void messageReceiveTimeoutRunnable$lambda$5(VocLockHelperV2 this$0, String sessionId) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            Intrinsics.checkNotNullParameter(sessionId, "$sessionId");
            Log.d(this$0.TAG, "read message timeOut: you can proceed to the next step for session " + sessionId);
            this$0.onMessageReceiveEnd(sessionId);
        }
    }

    public final BluetoothGattCallback createGattCallback(String sessionId) {
        return new C221981(sessionId, this);
    }

    public final void startNotificationService(String sessionId) {
        VocLockManager vocLockManager = VocLockManager.INSTANCE;
        VocLockSession session = vocLockManager.getSession(sessionId);
        if (session == null) {
            return;
        }
        if (session.getNotifyCharacteristic() == null) {
            VocLockManager.failSession$default(vocLockManager, sessionId, VOCError.CHARACTERISTIC_NOT_FOUND, null, 4, null);
            return;
        }
        boolean zEnableCharacteristicNotifications = enableCharacteristicNotifications(session.getBluetoothGatt(), session.getNotifyCharacteristic());
        VocLogger.INSTANCE.report("connect", "enableCharacteristicNotifications", "result: " + zEnableCharacteristicNotifications);
        if (zEnableCharacteristicNotifications) {
            return;
        }
        VocLockManager.failSession$default(vocLockManager, sessionId, VOCError.ENABLE_NOTIFICATION_FAILED, null, 4, null);
    }

    @SuppressLint({"MissingPermission"})
    public final boolean enableCharacteristicNotifications(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic characteristic) {
        BluetoothGattDescriptor descriptor;
        if (bluetoothGatt == null || characteristic == null || !bluetoothGatt.setCharacteristicNotification(characteristic, true) || (descriptor = characteristic.getDescriptor(UUID.fromString("00002902-0000-1000-8000-00805f9b34fb"))) == null) {
            return false;
        }
        int properties = characteristic.getProperties();
        if ((properties & 16) != 0) {
            descriptor.setValue(BluetoothGattDescriptor.ENABLE_NOTIFICATION_VALUE);
        } else {
            if ((properties & 32) == 0) {
                return false;
            }
            descriptor.setValue(BluetoothGattDescriptor.ENABLE_INDICATION_VALUE);
        }
        return bluetoothGatt.writeDescriptor(descriptor);
    }

    public final void handleDisconnection(final String sessionId) {
        VocLockManager vocLockManager = VocLockManager.INSTANCE;
        final VocLockSession session = vocLockManager.getSession(sessionId);
        if (session == null) {
        }
        VocCommandType currentCommand = session.getCurrentCommand();
        switch (currentCommand == null ? -1 : WhenMappings.$EnumSwitchMapping$0[currentCommand.ordinal()]) {
            case 1:
                session.getTimeOutHandler().postDelayed(new Runnable() { // from class: com.tmall.campus.doorlock.VocLockHelperV2$$ExternalSyntheticLambda0
                    @Override // java.lang.Runnable
                    public final void run() {
                        VocLockHelperV2.handleDisconnection$lambda$6(session, sessionId);
                    }
                }, VocStatistics.INSTANCE.getRESET_INTERVAL());
                break;
            case 2:
                session.getTimeOutHandler().postDelayed(new Runnable() { // from class: com.tmall.campus.doorlock.VocLockHelperV2$$ExternalSyntheticLambda1
                    @Override // java.lang.Runnable
                    public final void run() {
                        VocLockHelperV2.handleDisconnection$lambda$7(session, sessionId);
                    }
                }, VocStatistics.INSTANCE.getRESET_INTERVAL());
                break;
            case 3:
                session.getTimeOutHandler().postDelayed(new Runnable() { // from class: com.tmall.campus.doorlock.VocLockHelperV2$$ExternalSyntheticLambda2
                    @Override // java.lang.Runnable
                    public final void run() {
                        VocLockHelperV2.handleDisconnection$lambda$8(session, sessionId);
                    }
                }, VocStatistics.INSTANCE.getRESET_INTERVAL());
                break;
            case 4:
                session.getTimeOutHandler().postDelayed(new Runnable() { // from class: com.tmall.campus.doorlock.VocLockHelperV2$$ExternalSyntheticLambda3
                    @Override // java.lang.Runnable
                    public final void run() {
                        VocLockHelperV2.handleDisconnection$lambda$9(session, sessionId);
                    }
                }, VocStatistics.INSTANCE.getRESET_INTERVAL());
                break;
            case 5:
                session.getWorkflow().removeFirst();
                writeNextCommand(sessionId);
                break;
            case 6:
                vocLockManager.failSession(sessionId, VOCError.UNKNOWN, "主动断开连接");
                break;
            default:
                String vocErrorMsg = session.getVocErrorMsg();
                if (vocErrorMsg == null || StringsKt__StringsJVMKt.isBlank(vocErrorMsg)) {
                    vocLockManager.failSession(sessionId, VOCError.UNKNOWN, "连接失败");
                } else {
                    vocLockManager.failSession(sessionId, VOCError.UNKNOWN, session.getVocErrorMsg());
                }
                break;
        }
    }

    public static final void handleDisconnection$lambda$6(VocLockSession session, String sessionId) {
        Intrinsics.checkNotNullParameter(session, "$session");
        Intrinsics.checkNotNullParameter(sessionId, "$sessionId");
        VocLogger.INSTANCE.reportTime("开锁总时长", String.valueOf(session.getParams().getMacAddress()), String.valueOf(System.currentTimeMillis() - session.getTotalStartTime()));
        UnlockCallback unlockCallback = session.getUnlockCallback();
        if (unlockCallback != null) {
            unlockCallback.onUnlockSuccess();
        }
        VocLockManager.INSTANCE.completeSession(sessionId);
    }

    public static final void handleDisconnection$lambda$7(VocLockSession session, String sessionId) {
        Intrinsics.checkNotNullParameter(session, "$session");
        Intrinsics.checkNotNullParameter(sessionId, "$sessionId");
        VocLogger.INSTANCE.reportTime("激活总时长", String.valueOf(session.getParams().getMacAddress()), String.valueOf(System.currentTimeMillis() - session.getTotalStartTime()));
        ActivateCallback activateCallback = session.getActivateCallback();
        if (activateCallback != null) {
            activateCallback.onActivateSuccess(new ActivateResult(session.getActivationKey()));
        }
        VocLockManager.INSTANCE.completeSession(sessionId);
    }

    public static final void handleDisconnection$lambda$8(VocLockSession session, String sessionId) {
        Intrinsics.checkNotNullParameter(session, "$session");
        Intrinsics.checkNotNullParameter(sessionId, "$sessionId");
        ResetCallback resetCallback = session.getResetCallback();
        if (resetCallback != null) {
            resetCallback.onResetSuccess();
        }
        VocLockManager.INSTANCE.completeSession(sessionId);
    }

    public static final void handleDisconnection$lambda$9(VocLockSession session, String sessionId) {
        Intrinsics.checkNotNullParameter(session, "$session");
        Intrinsics.checkNotNullParameter(sessionId, "$sessionId");
        if (session.getBattery() != null) {
            BatteryCallback batteryCallback = session.getBatteryCallback();
            if (batteryCallback != null) {
                batteryCallback.onBatterySuccess(String.valueOf(session.getBattery()));
            }
        } else {
            BatteryCallback batteryCallback2 = session.getBatteryCallback();
            if (batteryCallback2 != null) {
                batteryCallback2.onBatteryFailed(null, VOCError.EMPTY_BATTERY.getMessage());
            }
        }
        VocLockManager.INSTANCE.completeSession(sessionId);
    }

    public final void writeNextCommand(String sessionId) {
        VocLockManager vocLockManager = VocLockManager.INSTANCE;
        VocLockSession session = vocLockManager.getSession(sessionId);
        if (session == null) {
        }
        if (session.getWorkflow().isEmpty()) {
            VocLockManager.failSession$default(vocLockManager, sessionId, VOCError.UNSUPPORTED_COMMAND, null, 4, null);
            return;
        }
        session.setCurrentCommand(session.getWorkflow().first());
        session.updateState(VocLockSession.SessionState.COMMUNICATING);
        Log.d(this.TAG, "writeNextCommand: currentCommand: " + session.getCurrentCommand() + " for session " + sessionId);
        VocLogger.INSTANCE.report("request", "writeNextCommand", String.valueOf(session.getCurrentCommand()));
        VocCommandType currentCommand = session.getCurrentCommand();
        switch (currentCommand == null ? -1 : WhenMappings.$EnumSwitchMapping$0[currentCommand.ordinal()]) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
                disconnect(sessionId);
                break;
            case 7:
                requestRandomNum(sessionId);
                break;
            case 8:
                establishEncryptedLink(sessionId);
                break;
            case 9:
                unlock(sessionId);
                break;
            case 10:
                generateKey(sessionId);
                break;
            case 11:
                requestBattery(sessionId);
                break;
            case 12:
                reset(sessionId);
                break;
            case 13:
                reconnect(sessionId);
                break;
            case 14:
                activate(sessionId);
                break;
            default:
                VocLockManager.failSession$default(vocLockManager, sessionId, VOCError.UNSUPPORTED_COMMAND, null, 4, null);
                break;
        }
    }

    public final void onMessageReceiveEnd(String sessionId) {
        String randomNumber;
        VocLockManager vocLockManager = VocLockManager.INSTANCE;
        VocLockSession session = vocLockManager.getSession(sessionId);
        if (session == null) {
            return;
        }
        VocLogger.INSTANCE.report("response", "onReceiveMessageEnd", String.valueOf(session.getCurrentCommand()));
        VocCommandType currentCommand = session.getCurrentCommand();
        Unit unit = null;
        switch (currentCommand == null ? -1 : WhenMappings.$EnumSwitchMapping$0[currentCommand.ordinal()]) {
            case 7:
                session.setRandomNumber(BluetoothHelper.INSTANCE.byteArrayToHex(session.getMessageBuffer().toByteArray()));
                session.getWorkflow().removeFirst();
                break;
            case 8:
                byte[] byteArray = session.getMessageBuffer().toByteArray();
                Intrinsics.checkNotNullExpressionValue(byteArray, "toByteArray(...)");
                session.setEstablishAck(byteArray);
                if (isLinkEstablished(sessionId)) {
                    session.getWorkflow().removeFirst();
                } else {
                    VocLockManager.failSession$default(vocLockManager, sessionId, VOCError.ESTABLISH_ENCRYPT_LINK_FAILED, null, 4, null);
                    Log.d(this.TAG, "onReceiveMessageEnd: link establish failed for session " + sessionId);
                    return;
                }
                break;
            case 9:
                BluetoothHelper bluetoothHelper = BluetoothHelper.INSTANCE;
                String strByteArrayToHex = bluetoothHelper.byteArrayToHex(session.getMessageBuffer().toByteArray());
                if (strByteArrayToHex != null && !StringsKt__StringsJVMKt.isBlank(strByteArrayToHex)) {
                    Pair pair = BluetoothHelper.parse$default(bluetoothHelper, strByteArrayToHex, session.getRandomNumber(), session.getActivationKey(), null, 8, null);
                    Log.d(this.TAG, "onMessageReceiveEnd: result: " + pair + " for session " + sessionId);
                    String upperCase = strByteArrayToHex.toUpperCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                    if (StringsKt__StringsJVMKt.startsWith$default(upperCase, "55AAFF0B0001000A", false, 2, null) || ((Boolean) pair.getFirst()).booleanValue()) {
                        session.getWorkflow().removeFirst();
                    } else {
                        vocLockManager.failSession(sessionId, VOCError.UNLOCK_FAILED, (String) pair.getSecond());
                        return;
                    }
                } else {
                    VocLockManager.failSession$default(vocLockManager, sessionId, VOCError.UNLOCK_FAILED, null, 4, null);
                    return;
                }
                break;
            case 10:
                BluetoothHelper bluetoothHelper2 = BluetoothHelper.INSTANCE;
                String strByteArrayToHex2 = bluetoothHelper2.byteArrayToHex(session.getMessageBuffer().toByteArray());
                if (strByteArrayToHex2 != null && !StringsKt__StringsJVMKt.isBlank(strByteArrayToHex2) && (randomNumber = session.getRandomNumber()) != null && !StringsKt__StringsJVMKt.isBlank(randomNumber)) {
                    Pair pair2 = BluetoothHelper.parse$default(bluetoothHelper2, strByteArrayToHex2, session.getRandomNumber(), "564F435F426C65536D6172744C6F636B", null, 8, null);
                    Log.d(this.TAG, "onMessageReceiveEnd: " + pair2 + " for session " + sessionId);
                    if (((Boolean) pair2.getFirst()).booleanValue()) {
                        session.getWorkflow().removeFirst();
                    } else {
                        vocLockManager.failSession(sessionId, VOCError.ACTIVATE_FAILED, (String) pair2.getSecond());
                        return;
                    }
                } else {
                    VocLockManager.failSession$default(vocLockManager, sessionId, VOCError.ACTIVATE_FAILED, null, 4, null);
                    return;
                }
                break;
            case 11:
                BluetoothHelper bluetoothHelper3 = BluetoothHelper.INSTANCE;
                String strByteArrayToHex3 = bluetoothHelper3.byteArrayToHex(session.getMessageBuffer().toByteArray());
                if (strByteArrayToHex3 != null && !StringsKt__StringsJVMKt.isBlank(strByteArrayToHex3)) {
                    Pair pair3 = BluetoothHelper.parse$default(bluetoothHelper3, strByteArrayToHex3, session.getRandomNumber(), session.getActivationKey(), null, 8, null);
                    CharSequence charSequence = (CharSequence) pair3.getSecond();
                    if (charSequence != null && !StringsKt__StringsJVMKt.isBlank(charSequence)) {
                        String str = (String) pair3.getSecond();
                        if (str != null) {
                            session.setBattery(extractBattery(str));
                            unit = Unit.INSTANCE;
                        }
                        if (unit == null) {
                            VocLockManager.failSession$default(vocLockManager, sessionId, VOCError.REQUEST_BATTERY_FAILED, null, 4, null);
                            return;
                        }
                        session.getWorkflow().removeFirst();
                        Log.d(this.TAG, "onMessageReceiveEnd: " + session.getBattery() + " for session " + sessionId);
                    } else {
                        VocLockManager.failSession$default(vocLockManager, sessionId, VOCError.REQUEST_BATTERY_FAILED, null, 4, null);
                        return;
                    }
                } else {
                    VocLockManager.failSession$default(vocLockManager, sessionId, VOCError.REQUEST_BATTERY_FAILED, null, 4, null);
                    return;
                }
                break;
            case 12:
                session.setResetAck(BluetoothHelper.INSTANCE.byteArrayToHex(session.getMessageBuffer().toByteArray()));
                session.getWorkflow().removeFirst();
                Log.d(this.TAG, "onMessageReceiveEnd: " + session.getResetAck() + " for session " + sessionId);
                break;
            case 13:
            default:
                VocLockManager.failSession$default(vocLockManager, sessionId, VOCError.UNSUPPORTED_COMMAND, null, 4, null);
                return;
            case 14:
                BluetoothHelper bluetoothHelper4 = BluetoothHelper.INSTANCE;
                String strByteArrayToHex4 = bluetoothHelper4.byteArrayToHex(session.getMessageBuffer().toByteArray());
                if (strByteArrayToHex4 != null && !StringsKt__StringsJVMKt.isBlank(strByteArrayToHex4)) {
                    Pair pair4 = BluetoothHelper.parse$default(bluetoothHelper4, strByteArrayToHex4, session.getRandomNumber(), session.getActivationKey(), null, 8, null);
                    if (((Boolean) pair4.getFirst()).booleanValue()) {
                        session.getWorkflow().removeFirst();
                    } else {
                        vocLockManager.failSession(sessionId, VOCError.ACTIVATE_FAILED, (String) pair4.getSecond());
                        return;
                    }
                } else {
                    VocLockManager.failSession$default(vocLockManager, sessionId, VOCError.ACTIVATE_FAILED, null, 4, null);
                    return;
                }
                break;
        }
        session.getMessageBuffer().reset();
        writeNextCommand(sessionId);
    }

    public final boolean isLinkEstablished(String sessionId) {
        String randomNumber;
        VocLockSession session = VocLockManager.INSTANCE.getSession(sessionId);
        if (session == null) {
            return false;
        }
        BluetoothHelper bluetoothHelper = BluetoothHelper.INSTANCE;
        String strByteArrayToHex = bluetoothHelper.byteArrayToHex(session.getEstablishAck());
        Log.d(this.TAG, "isLinkEstablished: ackStr: " + strByteArrayToHex + " for session " + sessionId);
        if (strByteArrayToHex != null && !StringsKt__StringsJVMKt.isBlank(strByteArrayToHex) && (randomNumber = session.getRandomNumber()) != null && !StringsKt__StringsJVMKt.isBlank(randomNumber)) {
            String activationKey = session.getWorkflow().contains(VocCommandType.GENERATE_KEY) ? "564F435F426C65536D6172744C6F636B" : session.getActivationKey();
            if (activationKey != null) {
                try {
                    Pair pair = BluetoothHelper.parse$default(bluetoothHelper, strByteArrayToHex, session.getRandomNumber(), activationKey, null, 8, null);
                    Log.d(this.TAG, "isLinkEstablished: result: " + pair + " for session " + sessionId);
                    VocLogger.INSTANCE.report("link", "isLinkEstablished", pair.toString());
                    return ((Boolean) pair.getFirst()).booleanValue();
                } catch (Exception e) {
                    VocLogger.INSTANCE.report("link", "isLinkEstablished", "exception: " + e.getMessage());
                    Log.d(this.TAG, "isLinkEstablished: " + e.getMessage() + " for session " + sessionId);
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: com.tmall.campus.doorlock.VocLockHelperV2$requestRandomNum$1 */
    /* JADX INFO: compiled from: VocLockHelperV2.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.doorlock.VocLockHelperV2$requestRandomNum$1", m86453f = "VocLockHelperV2.kt", m86454i = {}, m86455l = {758}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C222031 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $sessionId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C222031(String str, Continuation<? super C222031> continuation) {
            super(2, continuation);
            this.$sessionId = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return VocLockHelperV2.this.new C222031(this.$sessionId, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C222031) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                VocLockHelperV2 vocLockHelperV2 = VocLockHelperV2.this;
                String str = this.$sessionId;
                String commandHex = VocCommandType.REQUEST_RANDOM_NUMBER.getCommandHex();
                this.label = 1;
                if (vocLockHelperV2.writeValue(str, commandHex, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    public final void requestRandomNum(String sessionId) {
        VocLockSession session = VocLockManager.INSTANCE.getSession(sessionId);
        if (session == null) {
            return;
        }
        CoroutineExtensionsKt.launch$default(session.getContext(), (CoroutineContext) null, (CoroutineStart) null, new C222031(sessionId, null), 3, (Object) null);
    }

    /* JADX INFO: renamed from: com.tmall.campus.doorlock.VocLockHelperV2$establishEncryptedLink$1 */
    /* JADX INFO: compiled from: VocLockHelperV2.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.doorlock.VocLockHelperV2$establishEncryptedLink$1", m86453f = "VocLockHelperV2.kt", m86454i = {}, m86455l = {763}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C221991 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $sessionId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C221991(String str, Continuation<? super C221991> continuation) {
            super(2, continuation);
            this.$sessionId = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return VocLockHelperV2.this.new C221991(this.$sessionId, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C221991) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                VocLockHelperV2 vocLockHelperV2 = VocLockHelperV2.this;
                String str = this.$sessionId;
                String commandHex = VocCommandType.ENCRYPTED_LINK_ESTABLISH.getCommandHex();
                this.label = 1;
                if (vocLockHelperV2.writeValue(str, commandHex, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    public final void establishEncryptedLink(String sessionId) {
        VocLockSession session = VocLockManager.INSTANCE.getSession(sessionId);
        if (session == null) {
            return;
        }
        CoroutineExtensionsKt.launch$default(session.getContext(), (CoroutineContext) null, (CoroutineStart) null, new C221991(sessionId, null), 3, (Object) null);
    }

    /* JADX INFO: renamed from: com.tmall.campus.doorlock.VocLockHelperV2$unlock$1 */
    /* JADX INFO: compiled from: VocLockHelperV2.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.doorlock.VocLockHelperV2$unlock$1", m86453f = "VocLockHelperV2.kt", m86454i = {}, m86455l = {776}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C222061 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ VocLockSession $session;
        final /* synthetic */ String $sessionId;
        int label;
        final /* synthetic */ VocLockHelperV2 this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C222061(VocLockSession vocLockSession, String str, VocLockHelperV2 vocLockHelperV2, Continuation<? super C222061> continuation) {
            super(2, continuation);
            this.$session = vocLockSession;
            this.$sessionId = str;
            this.this$0 = vocLockHelperV2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C222061(this.$session, this.$sessionId, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C222061) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                if (this.$session.getRandomNumber() == null) {
                    return Unit.INSTANCE;
                }
                String activationKey = this.$session.getActivationKey();
                if (activationKey == null || StringsKt__StringsJVMKt.isBlank(activationKey)) {
                    VocLockManager.failSession$default(VocLockManager.INSTANCE, this.$sessionId, VOCError.EMPTY_ACTIVATION_KEY, null, 4, null);
                    return Unit.INSTANCE;
                }
                String activationKey2 = this.$session.getActivationKey();
                if (activationKey2 != null) {
                    VocLockSession vocLockSession = this.$session;
                    VocLockHelperV2 vocLockHelperV2 = this.this$0;
                    String str = this.$sessionId;
                    String strBuild = BluetoothHelper.INSTANCE.build(VocCommandType.UNLOCK.getSigh(), "", vocLockSession.getRandomNumber(), activationKey2);
                    this.label = 1;
                    if (vocLockHelperV2.writeValue(str, strBuild, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    public final void unlock(String sessionId) {
        VocLockSession session = VocLockManager.INSTANCE.getSession(sessionId);
        if (session == null) {
            return;
        }
        CoroutineExtensionsKt.launch$default(session.getContext(), (CoroutineContext) null, (CoroutineStart) null, new C222061(session, sessionId, this, null), 3, (Object) null);
    }

    /* JADX INFO: renamed from: com.tmall.campus.doorlock.VocLockHelperV2$generateKey$1 */
    /* JADX INFO: compiled from: VocLockHelperV2.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.doorlock.VocLockHelperV2$generateKey$1", m86453f = "VocLockHelperV2.kt", m86454i = {}, m86455l = {792}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C222001 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ VocLockSession $session;
        final /* synthetic */ String $sessionId;
        int label;
        final /* synthetic */ VocLockHelperV2 this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C222001(VocLockSession vocLockSession, String str, VocLockHelperV2 vocLockHelperV2, Continuation<? super C222001> continuation) {
            super(2, continuation);
            this.$session = vocLockSession;
            this.$sessionId = str;
            this.this$0 = vocLockHelperV2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C222001(this.$session, this.$sessionId, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C222001) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.$session.setActivationKey(AESUtils.INSTANCE.buildSecretKey());
                String activationKey = this.$session.getActivationKey();
                if (activationKey != null && !StringsKt__StringsJVMKt.isBlank(activationKey)) {
                    String serialNumber = this.this$0.getSerialNumber(this.$session.getParams().getAdvertisString());
                    Log.d(this.this$0.TAG, "generateKey: " + this.$session.getActivationKey() + " serialNumber: " + serialNumber);
                    VocLogger vocLogger = VocLogger.INSTANCE;
                    String strValueOf = String.valueOf(this.$session.getActivationKey());
                    String upperCase = String.valueOf(this.$session.getParams().getMacAddress()).toUpperCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                    vocLogger.reportKey(strValueOf, upperCase, serialNumber);
                    VocLockHelperV2 vocLockHelperV2 = this.this$0;
                    String str = this.$sessionId;
                    BluetoothHelper bluetoothHelper = BluetoothHelper.INSTANCE;
                    String sigh = VocCommandType.GENERATE_KEY.getSigh();
                    String activationKey2 = this.$session.getActivationKey();
                    if (activationKey2 == null) {
                        activationKey2 = "";
                    }
                    String strBuild = bluetoothHelper.build(sigh, activationKey2, this.$session.getRandomNumber(), "564F435F426C65536D6172744C6F636B");
                    this.label = 1;
                    if (vocLockHelperV2.writeValue(str, strBuild, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    VocLockManager.failSession$default(VocLockManager.INSTANCE, this.$sessionId, VOCError.EMPTY_ACTIVATION_KEY, null, 4, null);
                    return Unit.INSTANCE;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    public final void generateKey(String sessionId) {
        VocLockSession session = VocLockManager.INSTANCE.getSession(sessionId);
        if (session == null) {
            return;
        }
        CoroutineExtensionsKt.launch$default(session.getContext(), (CoroutineContext) null, (CoroutineStart) null, new C222001(session, sessionId, this, null), 3, (Object) null);
    }

    /* JADX INFO: renamed from: com.tmall.campus.doorlock.VocLockHelperV2$activate$1 */
    /* JADX INFO: compiled from: VocLockHelperV2.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.doorlock.VocLockHelperV2$activate$1", m86453f = "VocLockHelperV2.kt", m86454i = {}, m86455l = {800}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C221971 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ VocLockSession $session;
        final /* synthetic */ String $sessionId;
        int label;
        final /* synthetic */ VocLockHelperV2 this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C221971(VocLockSession vocLockSession, VocLockHelperV2 vocLockHelperV2, String str, Continuation<? super C221971> continuation) {
            super(2, continuation);
            this.$session = vocLockSession;
            this.this$0 = vocLockHelperV2;
            this.$sessionId = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C221971(this.$session, this.this$0, this.$sessionId, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C221971) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                String activationKey = this.$session.getActivationKey();
                if (activationKey != null) {
                    VocLockHelperV2 vocLockHelperV2 = this.this$0;
                    String str = this.$sessionId;
                    String strBuild = BluetoothHelper.INSTANCE.build(VocCommandType.ACTIVATE.getSigh(), "", this.$session.getRandomNumber(), activationKey);
                    this.label = 1;
                    if (vocLockHelperV2.writeValue(str, strBuild, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    public final void activate(String sessionId) {
        VocLockSession session = VocLockManager.INSTANCE.getSession(sessionId);
        if (session == null) {
            return;
        }
        CoroutineExtensionsKt.launch$default(session.getContext(), (CoroutineContext) null, (CoroutineStart) null, new C221971(session, this, sessionId, null), 3, (Object) null);
    }

    /* JADX INFO: renamed from: com.tmall.campus.doorlock.VocLockHelperV2$requestBattery$1 */
    /* JADX INFO: compiled from: VocLockHelperV2.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.doorlock.VocLockHelperV2$requestBattery$1", m86453f = "VocLockHelperV2.kt", m86454i = {}, m86455l = {810}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C222021 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ VocLockSession $session;
        final /* synthetic */ String $sessionId;
        int label;
        final /* synthetic */ VocLockHelperV2 this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C222021(VocLockSession vocLockSession, VocLockHelperV2 vocLockHelperV2, String str, Continuation<? super C222021> continuation) {
            super(2, continuation);
            this.$session = vocLockSession;
            this.this$0 = vocLockHelperV2;
            this.$sessionId = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C222021(this.$session, this.this$0, this.$sessionId, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C222021) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                String activationKey = this.$session.getActivationKey();
                if (activationKey != null) {
                    VocLockSession vocLockSession = this.$session;
                    VocLockHelperV2 vocLockHelperV2 = this.this$0;
                    String str = this.$sessionId;
                    String strBuild = BluetoothHelper.INSTANCE.build(VocCommandType.BATTERY_LEVEL.getSigh(), "", vocLockSession.getRandomNumber(), activationKey);
                    this.label = 1;
                    if (vocLockHelperV2.writeValue(str, strBuild, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    public final void requestBattery(String sessionId) {
        VocLockSession session = VocLockManager.INSTANCE.getSession(sessionId);
        if (session == null) {
            return;
        }
        CoroutineExtensionsKt.launch$default(session.getContext(), (CoroutineContext) null, (CoroutineStart) null, new C222021(session, this, sessionId, null), 3, (Object) null);
    }

    /* JADX INFO: renamed from: com.tmall.campus.doorlock.VocLockHelperV2$reset$1 */
    /* JADX INFO: compiled from: VocLockHelperV2.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.doorlock.VocLockHelperV2$reset$1", m86453f = "VocLockHelperV2.kt", m86454i = {}, m86455l = {MediaPlayer.MEDIA_PLAYER_OPTION_NO_AV_SYNC}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C222041 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ VocLockSession $session;
        final /* synthetic */ String $sessionId;
        int label;
        final /* synthetic */ VocLockHelperV2 this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C222041(VocLockSession vocLockSession, VocLockHelperV2 vocLockHelperV2, String str, Continuation<? super C222041> continuation) {
            super(2, continuation);
            this.$session = vocLockSession;
            this.this$0 = vocLockHelperV2;
            this.$sessionId = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C222041(this.$session, this.this$0, this.$sessionId, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C222041) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                String activationKey = this.$session.getActivationKey();
                if (activationKey != null) {
                    VocLockSession vocLockSession = this.$session;
                    VocLockHelperV2 vocLockHelperV2 = this.this$0;
                    String str = this.$sessionId;
                    String strBuild = BluetoothHelper.INSTANCE.build(VocCommandType.RESET.getSigh(), "", vocLockSession.getRandomNumber(), activationKey);
                    this.label = 1;
                    if (vocLockHelperV2.writeValue(str, strBuild, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    public final void reset(String sessionId) {
        VocLockSession session = VocLockManager.INSTANCE.getSession(sessionId);
        if (session == null) {
            return;
        }
        CoroutineExtensionsKt.launch$default(session.getContext(), (CoroutineContext) null, (CoroutineStart) null, new C222041(session, this, sessionId, null), 3, (Object) null);
    }

    /* JADX INFO: renamed from: com.tmall.campus.doorlock.VocLockHelperV2$reconnect$1 */
    /* JADX INFO: compiled from: VocLockHelperV2.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.doorlock.VocLockHelperV2$reconnect$1", m86453f = "VocLockHelperV2.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C222011 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ VocLockSession $session;
        final /* synthetic */ String $sessionId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C222011(String str, VocLockSession vocLockSession, Continuation<? super C222011> continuation) {
            super(2, continuation);
            this.$sessionId = str;
            this.$session = vocLockSession;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return VocLockHelperV2.this.new C222011(this.$sessionId, this.$session, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C222011) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                Log.d(VocLockHelperV2.this.TAG, "reconnect for session " + this.$sessionId);
                VocLockHelperV2.this.resetSessionResources(this.$session);
                this.$session.getWorkflow().removeFirst();
                VocLockHelperV2.findDevices$default(VocLockHelperV2.this, this.$sessionId, this.$session.getParams().getMacAddress(), false, false, 12, null);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    public final void reconnect(String sessionId) {
        VocLockSession session = VocLockManager.INSTANCE.getSession(sessionId);
        if (session == null) {
            return;
        }
        CoroutineExtensionsKt.launch$default(session.getContext(), (CoroutineContext) null, (CoroutineStart) null, new C222011(sessionId, session, null), 3, (Object) null);
    }

    @SuppressLint({"MissingPermission"})
    public final void resetSessionResources(VocLockSession session) {
        Log.d(this.TAG, "resetSessionResources for session " + session.getSessionId());
        session.getMessageBuffer().reset();
        session.getWriteQueue().clear();
        session.setWriting(false);
        session.getTimeOutHandler().removeCallbacksAndMessages(null);
        session.setCommunicationTimeoutRunnable(null);
        session.setWriteCharacteristic(null);
        session.setNotifyCharacteristic(null);
        BluetoothGatt bluetoothGatt = session.getBluetoothGatt();
        if (bluetoothGatt != null) {
            bluetoothGatt.close();
        }
        session.setBluetoothGatt(null);
        session.setRandomNumber(null);
        session.setEstablishAck(new byte[0]);
        Log.d(this.TAG, "resetSessionResources completed for session " + session.getSessionId());
    }

    @SuppressLint({"MissingPermission"})
    public final void disconnect(String sessionId) {
        VocLockManager vocLockManager = VocLockManager.INSTANCE;
        VocLockSession session = vocLockManager.getSession(sessionId);
        if (session == null) {
            return;
        }
        Log.d(this.TAG, "disconnect for session " + sessionId);
        BluetoothAdapter bluetoothAdapter = this.btAdapter;
        if (bluetoothAdapter == null) {
            VocLockManager.failSession$default(vocLockManager, sessionId, VOCError.DEVICE_NOT_SUPPORT, null, 4, null);
            return;
        }
        if (bluetoothAdapter == null || !bluetoothAdapter.isEnabled()) {
            VocLockManager.failSession$default(vocLockManager, sessionId, VOCError.BLUETOOTH_DISABLED, null, 4, null);
            return;
        }
        try {
            BluetoothGatt bluetoothGatt = session.getBluetoothGatt();
            if (bluetoothGatt != null) {
                bluetoothGatt.disconnect();
            }
        } catch (Exception e) {
            VocLockManager.INSTANCE.failSession(sessionId, VOCError.UNKNOWN, e.getMessage());
        }
    }

    public final Object writeValue(String str, String str2, Continuation<? super Unit> continuation) {
        byte[] bArrHexStringToByteArray;
        VocLockSession session = VocLockManager.INSTANCE.getSession(str);
        if (session != null && !session.getIsWriting() && (bArrHexStringToByteArray = BluetoothHelper.INSTANCE.hexStringToByteArray(str2)) != null) {
            int i = 0;
            while (i < bArrHexStringToByteArray.length) {
                int iMin = Math.min(bArrHexStringToByteArray.length - i, 20) + i;
                session.getWriteQueue().offer(ArraysKt___ArraysJvmKt.copyOfRange(bArrHexStringToByteArray, i, iMin));
                i = iMin;
            }
            session.setWriting(true);
            Object objSendNextPacket = sendNextPacket(str, continuation);
            return objSendNextPacket == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objSendNextPacket : Unit.INSTANCE;
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @SuppressLint({"MissingPermission"})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object sendNextPacket(String str, Continuation<? super Unit> continuation) {
        C222051 c222051;
        String str2;
        VocLockSession vocLockSession;
        byte[] bArr;
        if (continuation instanceof C222051) {
            c222051 = (C222051) continuation;
            int i = c222051.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c222051.label = i - Integer.MIN_VALUE;
            } else {
                c222051 = new C222051(continuation);
            }
        }
        Object obj = c222051.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c222051.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            VocLockSession session = VocLockManager.INSTANCE.getSession(str);
            if (session == null) {
                return Unit.INSTANCE;
            }
            if (session.getWriteQueue().isEmpty()) {
                session.setWriting(false);
                return Unit.INSTANCE;
            }
            byte[] bArrPoll = session.getWriteQueue().poll();
            if (bArrPoll == null) {
                session.setWriting(false);
                return Unit.INSTANCE;
            }
            VocLogger.INSTANCE.report("request", "sendNextPacket", String.valueOf(BluetoothHelper.INSTANCE.byteArrayToHex(bArrPoll)));
            c222051.L$0 = str;
            c222051.L$1 = session;
            c222051.L$2 = bArrPoll;
            c222051.label = 1;
            if (DelayKt.delay(50L, c222051) == coroutine_suspended) {
                return coroutine_suspended;
            }
            str2 = str;
            vocLockSession = session;
            bArr = bArrPoll;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            bArr = (byte[]) c222051.L$2;
            vocLockSession = (VocLockSession) c222051.L$1;
            String str3 = (String) c222051.L$0;
            ResultKt.throwOnFailure(obj);
            str2 = str3;
        }
        Runnable communicationTimeoutRunnable = vocLockSession.getCommunicationTimeoutRunnable();
        if (communicationTimeoutRunnable != null) {
            Boxing.boxBoolean(vocLockSession.getTimeOutHandler().postDelayed(communicationTimeoutRunnable, VocStatistics.INSTANCE.getCOMMUNICATION_TIMEOUT()));
        }
        BluetoothGattCharacteristic writeCharacteristic = vocLockSession.getWriteCharacteristic();
        if (writeCharacteristic != null) {
            Boxing.boxBoolean(writeCharacteristic.setValue(bArr));
        }
        BluetoothGatt bluetoothGatt = vocLockSession.getBluetoothGatt();
        if (!Intrinsics.areEqual(bluetoothGatt != null ? Boxing.boxBoolean(bluetoothGatt.writeCharacteristic(vocLockSession.getWriteCharacteristic())) : null, Boxing.boxBoolean(true))) {
            vocLockSession.setWriting(false);
            VocLockManager.failSession$default(VocLockManager.INSTANCE, str2, VOCError.CONNECT_FAILED, null, 4, null);
        }
        return Unit.INSTANCE;
    }

    public final String getSerialNumber(String advertisString) {
        if (advertisString != null) {
            try {
                String strSubstring = advertisString.substring(10, 28);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                return strSubstring == null ? "" : strSubstring;
            } catch (Exception unused) {
                return "";
            }
        }
        return "";
    }

    public final Integer extractBattery(String message) {
        Integer numValueOf = null;
        try {
            if (message.length() < 16) {
                return null;
            }
            String strSubstring = message.substring(8, 10);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            boolean z = !Intrinsics.areEqual(strSubstring, "FF");
            String strSubstring2 = message.substring(12, 14);
            Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
            boolean z2 = !Intrinsics.areEqual(strSubstring2, "FF");
            if (z) {
                String strSubstring3 = message.substring(10, 12);
                Intrinsics.checkNotNullExpressionValue(strSubstring3, "substring(...)");
                numValueOf = Integer.valueOf(Integer.parseInt(strSubstring3, 16));
            } else if (z2) {
                String strSubstring4 = message.substring(14, 16);
                Intrinsics.checkNotNullExpressionValue(strSubstring4, "substring(...)");
                numValueOf = Integer.valueOf(Integer.parseInt(strSubstring4, 16));
            }
        } catch (Exception unused) {
        }
        return numValueOf;
    }
}
