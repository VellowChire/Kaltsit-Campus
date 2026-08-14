package com.mvlock.supriseble.bluetooth.interfaces;

import android.bluetooth.BluetoothGatt;
import com.clj.fastble.data.BleDevice;
import com.clj.fastble.exception.BleException;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: MvLockCallBack.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(m86442d1 = {"\u00000\n\u0000\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J3\u0010\r\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\f\u001a\u00020\u000bH&¢\u0006\u0004\b\r\u0010\u000eJ+\u0010\u0010\u001a\u00020\u00022\b\u0010\u000f\u001a\u0004\u0018\u00010\u00072\b\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\f\u001a\u00020\u000bH&¢\u0006\u0004\b\u0010\u0010\u0011J#\u0010\u0014\u001a\u00020\u00022\b\u0010\u000f\u001a\u0004\u0018\u00010\u00072\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H&¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, m86443d2 = {"com/mvlock/supriseble/bluetooth/interfaces/MvLockCallBack$ConnectCallBack", "", "", "onStartConnect", "()V", "", "isActiveDisConnected", "Lcom/clj/fastble/data/BleDevice;", "device", "Landroid/bluetooth/BluetoothGatt;", "gatt", "", "status", "onDisConnected", "(ZLcom/clj/fastble/data/BleDevice;Landroid/bluetooth/BluetoothGatt;I)V", "bleDevice", "onConnectSuccess", "(Lcom/clj/fastble/data/BleDevice;Landroid/bluetooth/BluetoothGatt;I)V", "Lcom/clj/fastble/exception/BleException;", "exception", "onConnectFail", "(Lcom/clj/fastble/data/BleDevice;Lcom/clj/fastble/exception/BleException;)V", "open_release"}, m86444k = 1, m86445mv = {1, 6, 0})
public interface MvLockCallBack$ConnectCallBack {
    void onConnectFail(@Nullable BleDevice bleDevice, @Nullable BleException exception);

    void onConnectSuccess(@Nullable BleDevice bleDevice, @Nullable BluetoothGatt gatt, int status);

    void onDisConnected(boolean isActiveDisConnected, @Nullable BleDevice device, @Nullable BluetoothGatt gatt, int status);

    void onStartConnect();
}
