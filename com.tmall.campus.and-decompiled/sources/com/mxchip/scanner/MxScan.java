package com.mxchip.scanner;

import android.os.ParcelUuid;
import com.mxchip.nordicscanner.BluetoothLeScannerCompat;
import com.mxchip.nordicscanner.ScanCallback;
import com.mxchip.nordicscanner.ScanFilter;
import com.mxchip.nordicscanner.ScanRecord;
import com.mxchip.nordicscanner.ScanResult;
import com.mxchip.nordicscanner.ScanSettings;
import com.mxchip.scanner.bean.MxBluetoothDevice;
import com.mxchip.scanner.callback.MxScanListener;
import com.mxchip.scanner.callback.MxScanType;
import com.mxchip.scanner.util.MeshUtil;
import com.mxchip.scanner.util.ScanMeshProvisioningUtil;
import com.mxchip.scanner.util.ScanMxDeviceUtil;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.UUID;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: MxScan.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(m86442d1 = {"\u0000I\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t*\u0001)\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b4\u0010\rJ\u0015\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\n\u001a\u00020\u00042\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\f\u001a\u00020\u0004¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0012\u0010\u0011J\u0017\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0017\u0010\u0016J\u0017\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0018\u0010\u0016J\u0017\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0019\u0010\u0016J\u0017\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u001a\u0010\u0016R\u0017\u0010\u001b\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0017\u0010\u001f\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u001c\u001a\u0004\b \u0010\u001eR\u0017\u0010!\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b!\u0010\u001c\u001a\u0004\b\"\u0010\u001eR!\u0010(\u001a\b\u0012\u0004\u0012\u00020\u000e0#8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u0014\u0010*\u001a\u00020)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R\u0016\u0010-\u001a\u00020,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010.R$\u0010/\u001a\u0004\u0018\u00010\u00028\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b/\u00100\u001a\u0004\b1\u00102\"\u0004\b3\u0010\u0006¨\u00065"}, m86443d2 = {"Lcom/mxchip/scanner/MxScan;", "", "", "networkKeyId", "", "setUseNetworkKeyId", "([B)V", "", "Ljava/util/UUID;", "filterServices", "startScan", "(Ljava/util/List;)V", "stopScan", "()V", "Lcom/mxchip/scanner/callback/MxScanListener;", "listener", "addScanDataListener", "(Lcom/mxchip/scanner/callback/MxScanListener;)V", "removeScanDataListener", "Lcom/mxchip/nordicscanner/ScanResult;", "result", "parseScanData", "(Lcom/mxchip/nordicscanner/ScanResult;)V", "updateProvisioningScanData", "updateProxyScanData", "updateMxScanData", "updateOtherScanData", "SERVICE_MESH_PROVISIONING", "Ljava/util/UUID;", "getSERVICE_MESH_PROVISIONING", "()Ljava/util/UUID;", "SERVICE_MX", "getSERVICE_MX", "SERVICE_MESH_PROXY", "getSERVICE_MESH_PROXY", "Ljava/util/concurrent/CopyOnWriteArrayList;", "mxScanDataListeners$delegate", "Lkotlin/Lazy;", "getMxScanDataListeners", "()Ljava/util/concurrent/CopyOnWriteArrayList;", "mxScanDataListeners", "com/mxchip/scanner/MxScan$mScanCallbacks$1", "mScanCallbacks", "Lcom/mxchip/scanner/MxScan$mScanCallbacks$1;", "", "mIsStartingScanning", "Z", "useNetworkKeyId", "[B", "getUseNetworkKeyId$lib_scanner_release", "()[B", "setUseNetworkKeyId$lib_scanner_release", "<init>", "lib-scanner_release"}, m86444k = 1, m86445mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nMxScan.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MxScan.kt\ncom/mxchip/scanner/MxScan\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,251:1\n1855#2,2:252\n1855#2,2:254\n1855#2,2:256\n1855#2,2:258\n*S KotlinDebug\n*F\n+ 1 MxScan.kt\ncom/mxchip/scanner/MxScan\n*L\n166#1:252,2\n202#1:254,2\n214#1:256,2\n232#1:258,2\n*E\n"})
public final class MxScan {

    @NotNull
    public static final MxScan INSTANCE = new MxScan();

    @NotNull
    public static final UUID SERVICE_MESH_PROVISIONING;

    @NotNull
    public static final UUID SERVICE_MESH_PROXY;

    @NotNull
    public static final UUID SERVICE_MX;
    public static boolean mIsStartingScanning;

    @NotNull
    public static final MxScan$mScanCallbacks$1 mScanCallbacks;

    /* JADX INFO: renamed from: mxScanDataListeners$delegate, reason: from kotlin metadata */
    @NotNull
    public static final Lazy mxScanDataListeners;

    @Nullable
    public static byte[] useNetworkKeyId;

    /* JADX WARN: Type inference failed for: r0v9, types: [com.mxchip.scanner.MxScan$mScanCallbacks$1] */
    static {
        UUID uuidFromString = UUID.fromString("00001827-0000-1000-8000-00805F9B34FB");
        Intrinsics.checkNotNullExpressionValue(uuidFromString, "fromString(\"00001827-0000-1000-8000-00805F9B34FB\")");
        SERVICE_MESH_PROVISIONING = uuidFromString;
        UUID uuidFromString2 = UUID.fromString("00000922-0000-1000-8000-00805F9B34FB");
        Intrinsics.checkNotNullExpressionValue(uuidFromString2, "fromString(\"00000922-0000-1000-8000-00805F9B34FB\")");
        SERVICE_MX = uuidFromString2;
        UUID uuidFromString3 = UUID.fromString("00001828-0000-1000-8000-00805F9B34FB");
        Intrinsics.checkNotNullExpressionValue(uuidFromString3, "fromString(\"00001828-0000-1000-8000-00805F9B34FB\")");
        SERVICE_MESH_PROXY = uuidFromString3;
        mxScanDataListeners = LazyKt__LazyJVMKt.lazy(new Function0<CopyOnWriteArrayList<MxScanListener>>() { // from class: com.mxchip.scanner.MxScan$mxScanDataListeners$2
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final CopyOnWriteArrayList<MxScanListener> invoke() {
                return new CopyOnWriteArrayList<>();
            }
        });
        mScanCallbacks = new ScanCallback() { // from class: com.mxchip.scanner.MxScan$mScanCallbacks$1
            @Override // com.mxchip.nordicscanner.ScanCallback
            public void onBatchScanResults(@NotNull List<ScanResult> results) {
                Intrinsics.checkNotNullParameter(results, "results");
            }

            @Override // com.mxchip.nordicscanner.ScanCallback
            public void onScanFailed(int errorCode) {
            }

            @Override // com.mxchip.nordicscanner.ScanCallback
            public void onScanResult(int callbackType, @NotNull ScanResult result) {
                Intrinsics.checkNotNullParameter(result, "result");
                MxScan.INSTANCE.parseScanData(result);
            }
        };
    }

    @NotNull
    public final UUID getSERVICE_MESH_PROVISIONING() {
        return SERVICE_MESH_PROVISIONING;
    }

    @NotNull
    public final UUID getSERVICE_MESH_PROXY() {
        return SERVICE_MESH_PROXY;
    }

    public final CopyOnWriteArrayList<MxScanListener> getMxScanDataListeners() {
        return (CopyOnWriteArrayList) mxScanDataListeners.getValue();
    }

    @Nullable
    public final byte[] getUseNetworkKeyId$lib_scanner_release() {
        return useNetworkKeyId;
    }

    public final void setUseNetworkKeyId(@NotNull byte[] networkKeyId) {
        Intrinsics.checkNotNullParameter(networkKeyId, "networkKeyId");
        ScannerLogger.INSTANCE.info$lib_scanner_release("setUseNetworkKeyId()");
        useNetworkKeyId = networkKeyId;
    }

    public final void startScan(@Nullable List<UUID> filterServices) {
        if (mIsStartingScanning) {
            return;
        }
        mIsStartingScanning = true;
        stopScan();
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getIO()), null, null, new C169461(filterServices, null), 3, null);
    }

    /* JADX INFO: renamed from: com.mxchip.scanner.MxScan$startScan$1 */
    /* JADX INFO: compiled from: MxScan.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 8, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.mxchip.scanner.MxScan$startScan$1", m86453f = "MxScan.kt", m86454i = {}, m86455l = {79, 94}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    @SourceDebugExtension({"SMAP\nMxScan.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MxScan.kt\ncom/mxchip/scanner/MxScan$startScan$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,251:1\n1855#2,2:252\n*S KotlinDebug\n*F\n+ 1 MxScan.kt\ncom/mxchip/scanner/MxScan$startScan$1\n*L\n89#1:252,2\n*E\n"})
    public static final class C169461 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ List<UUID> $filterServices;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C169461(List<UUID> list, Continuation<? super C169461> continuation) {
            super(2, continuation);
            this.$filterServices = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C169461(this.$filterServices, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C169461) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (DelayKt.delay(200L, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    return Unit.INSTANCE;
                }
                ResultKt.throwOnFailure(obj);
            }
            ScanSettings scanSettingsBuild = new ScanSettings.Builder().setScanMode(2).setReportDelay(0L).setUseHardwareFilteringIfSupported(false).build();
            Intrinsics.checkNotNullExpressionValue(scanSettingsBuild, "Builder()\n              …\n                .build()");
            ArrayList arrayList = new ArrayList();
            List<UUID> list = this.$filterServices;
            if (list != null) {
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    ScanFilter scanFilterBuild = new ScanFilter.Builder().setServiceUuid(new ParcelUuid((UUID) it.next())).build();
                    Intrinsics.checkNotNullExpressionValue(scanFilterBuild, "Builder().setServiceUuid(ParcelUuid(it)).build()");
                    arrayList.add(scanFilterBuild);
                }
            }
            MainCoroutineDispatcher main = Dispatchers.getMain();
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(arrayList, scanSettingsBuild, null);
            this.label = 2;
            if (BuildersKt.withContext(main, anonymousClass2, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: com.mxchip.scanner.MxScan$startScan$1$2, reason: invalid class name */
        /* JADX INFO: compiled from: MxScan.kt */
        @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 8, 0}, m86447xi = 48)
        @DebugMetadata(m86452c = "com.mxchip.scanner.MxScan$startScan$1$2", m86453f = "MxScan.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
        public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ List<ScanFilter> $scanFilters;
            final /* synthetic */ ScanSettings $settings;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass2(List<ScanFilter> list, ScanSettings scanSettings, Continuation<? super AnonymousClass2> continuation) {
                super(2, continuation);
                this.$scanFilters = list;
                this.$settings = scanSettings;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                return new AnonymousClass2(this.$scanFilters, this.$settings, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            @Nullable
            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
                return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) {
                IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                BluetoothLeScannerCompat.getScanner().startScan(this.$scanFilters, this.$settings, MxScan.mScanCallbacks);
                ScannerLogger.INSTANCE.info$lib_scanner_release("startScan");
                MxScan.mIsStartingScanning = false;
                return Unit.INSTANCE;
            }
        }
    }

    public final void stopScan() {
        BluetoothLeScannerCompat.getScanner().stopScan(mScanCallbacks);
        ScannerLogger.INSTANCE.info$lib_scanner_release("stopScan");
    }

    public final void parseScanData(ScanResult result) {
        ScanRecord scanRecord = result.getScanRecord();
        if (scanRecord == null) {
            return;
        }
        List<ParcelUuid> serviceUuids = scanRecord.getServiceUuids();
        if (serviceUuids != null && serviceUuids.contains(new ParcelUuid(SERVICE_MESH_PROVISIONING))) {
            updateProvisioningScanData(result);
            return;
        }
        List<ParcelUuid> serviceUuids2 = scanRecord.getServiceUuids();
        if (serviceUuids2 != null && serviceUuids2.contains(new ParcelUuid(SERVICE_MESH_PROXY))) {
            updateProxyScanData(result);
            return;
        }
        List<ParcelUuid> serviceUuids3 = scanRecord.getServiceUuids();
        if (serviceUuids3 != null && serviceUuids3.contains(new ParcelUuid(SERVICE_MX))) {
            updateMxScanData(result);
        } else {
            updateOtherScanData(result);
        }
    }

    public final void updateProvisioningScanData(ScanResult result) {
        byte[] meshBeaconData;
        ScanRecord scanRecord = result.getScanRecord();
        String str = null;
        byte[] bytes = scanRecord != null ? scanRecord.getBytes() : null;
        if (bytes == null) {
            ScannerLogger.INSTANCE.warn$lib_scanner_release("scanBytes is null, device(1827): " + result.getDevice());
            return;
        }
        try {
            meshBeaconData = MeshUtil.INSTANCE.getMeshBeaconData(bytes);
        } catch (Exception e) {
            e = e;
            meshBeaconData = null;
        }
        try {
            Intrinsics.checkNotNull(meshBeaconData);
            if (meshBeaconData[0] == 0) {
                ByteBuffer byteBufferWrap = ByteBuffer.wrap(meshBeaconData);
                byteBufferWrap.position(1);
                String string = new UUID(byteBufferWrap.getLong(), byteBufferWrap.getLong()).toString();
                Intrinsics.checkNotNullExpressionValue(string, "UUID(msb, lsb).toString()");
                String upperCase = string.toUpperCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(upperCase, "this as java.lang.String).toUpperCase(Locale.ROOT)");
                str = upperCase;
            } else {
                ScannerLogger.INSTANCE.warn$lib_scanner_release("!is unprovisionedBeacon, device(1827): " + result.getDevice());
            }
        } catch (Exception e2) {
            e = e2;
            ScannerLogger.INSTANCE.error$lib_scanner_release("Error: " + e.getMessage());
        }
        if (meshBeaconData == null || str == null || str.length() == 0) {
            ScannerLogger.INSTANCE.warn$lib_scanner_release("meshBeaconData or uuid is null, device(1827): " + result.getDevice());
            return;
        }
        if (ScanMeshProvisioningUtil.INSTANCE.isValidDevice(meshBeaconData)) {
            ScannerLogger.INSTANCE.info$lib_scanner_release("scan to mesh device(1827): " + result.getDevice());
            Iterator<T> it = getMxScanDataListeners().iterator();
            while (it.hasNext()) {
                ((MxScanListener) it.next()).onScanResultReceived(new MxBluetoothDevice(MxScanType.PROVISIONING, result, str, ScanMeshProvisioningUtil.INSTANCE.parseScanRecordToDataMap(meshBeaconData)));
            }
        }
    }

    public final void updateProxyScanData(ScanResult result) {
        ScanRecord scanRecord = result.getScanRecord();
        if (scanRecord == null) {
            ScannerLogger.INSTANCE.warn$lib_scanner_release("scanRecord is null, device(1828): " + result.getDevice());
            return;
        }
        byte[] serviceData = scanRecord.getServiceData(new ParcelUuid(SERVICE_MESH_PROXY));
        try {
            MeshUtil meshUtil = MeshUtil.INSTANCE;
            if (meshUtil.isAdvertisingWithNetworkIdentity(serviceData)) {
                if (meshUtil.networkIdMatches(serviceData)) {
                    ScannerLogger.INSTANCE.info$lib_scanner_release("scan to mesh device(1828): " + result.getDevice());
                    Iterator<T> it = getMxScanDataListeners().iterator();
                    while (it.hasNext()) {
                        ((MxScanListener) it.next()).onScanResultReceived(new MxBluetoothDevice(MxScanType.PROXY, result, null, null, 12, null));
                    }
                }
            }
        } catch (Exception e) {
            ScannerLogger.INSTANCE.error$lib_scanner_release("Error: " + e.getMessage());
        }
    }

    public final void updateMxScanData(ScanResult result) {
        ScanRecord scanRecord = result.getScanRecord();
        byte[] bytes = scanRecord != null ? scanRecord.getBytes() : null;
        if (bytes == null) {
            ScannerLogger.INSTANCE.warn$lib_scanner_release("scanRecord is null, device(mx): " + result.getDevice());
            return;
        }
        ScannerLogger.INSTANCE.info$lib_scanner_release("scan to mx device: " + result.getDevice());
        Iterator<T> it = getMxScanDataListeners().iterator();
        while (it.hasNext()) {
            ((MxScanListener) it.next()).onScanResultReceived(new MxBluetoothDevice(MxScanType.MX, result, null, ScanMxDeviceUtil.INSTANCE.parseScanRecordToDataMap(bytes), 4, null));
        }
    }

    public final void updateOtherScanData(ScanResult result) {
        ScanRecord scanRecord = result.getScanRecord();
        if ((scanRecord != null ? scanRecord.getBytes() : null) == null) {
            ScannerLogger.INSTANCE.warn$lib_scanner_release("scanRecord is null, device(other): " + result.getDevice());
            return;
        }
        ScannerLogger.INSTANCE.info$lib_scanner_release("scan to device: " + result.getDevice());
        Iterator<T> it = getMxScanDataListeners().iterator();
        while (it.hasNext()) {
            ((MxScanListener) it.next()).onScanResultReceived(new MxBluetoothDevice(MxScanType.OTHER, result, null, null, 12, null));
        }
    }

    public final void addScanDataListener(@NotNull MxScanListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        getMxScanDataListeners().add(listener);
    }

    public final void removeScanDataListener(@NotNull MxScanListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        getMxScanDataListeners().remove(listener);
    }
}
