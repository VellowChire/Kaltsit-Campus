package com.clj.fastble.bluetooth;

import android.annotation.TargetApi;
import android.bluetooth.BluetoothGatt;
import android.bluetooth.BluetoothGattCharacteristic;
import android.bluetooth.BluetoothGattService;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.clj.fastble.BleManager;
import com.clj.fastble.callback.BleIndicateCallback;
import com.clj.fastble.callback.BleMtuChangedCallback;
import com.clj.fastble.callback.BleNotifyCallback;
import com.clj.fastble.callback.BleReadCallback;
import com.clj.fastble.callback.BleRssiCallback;
import com.clj.fastble.callback.BleWriteCallback;
import com.clj.fastble.exception.GattException;
import com.clj.fastble.exception.OtherException;
import com.clj.fastble.exception.TimeoutException;
import java.util.UUID;

/* JADX INFO: loaded from: classes4.dex */
@TargetApi(18)
public class BleConnector {
    public BleBluetooth mBleBluetooth;
    public BluetoothGatt mBluetoothGatt;
    public BluetoothGattCharacteristic mCharacteristic;
    public BluetoothGattService mGattService;
    public Handler mHandler = new Handler(Looper.getMainLooper()) { // from class: com.clj.fastble.bluetooth.BleConnector.1
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            super.handleMessage(message);
            int i = message.what;
            if (i == 49) {
                BleWriteCallback bleWriteCallback = (BleWriteCallback) message.obj;
                if (bleWriteCallback != null) {
                    bleWriteCallback.onWriteFailure(new TimeoutException());
                    return;
                }
                return;
            }
            if (i == 50) {
                BleConnector.this.writeMsgInit();
                BleWriteCallback bleWriteCallback2 = (BleWriteCallback) message.obj;
                Bundle data = message.getData();
                int i2 = data.getInt("write_status");
                byte[] byteArray = data.getByteArray("write_value");
                if (bleWriteCallback2 != null) {
                    if (i2 == 0) {
                        bleWriteCallback2.onWriteSuccess(1, 1, byteArray);
                        return;
                    } else {
                        bleWriteCallback2.onWriteFailure(new GattException(i2));
                        return;
                    }
                }
                return;
            }
            if (i == 65) {
                BleReadCallback bleReadCallback = (BleReadCallback) message.obj;
                if (bleReadCallback != null) {
                    bleReadCallback.onReadFailure(new TimeoutException());
                    return;
                }
                return;
            }
            if (i == 66) {
                BleConnector.this.readMsgInit();
                BleReadCallback bleReadCallback2 = (BleReadCallback) message.obj;
                Bundle data2 = message.getData();
                int i3 = data2.getInt("read_status");
                byte[] byteArray2 = data2.getByteArray("read_value");
                if (bleReadCallback2 != null) {
                    if (i3 == 0) {
                        bleReadCallback2.onReadSuccess(byteArray2);
                        return;
                    } else {
                        bleReadCallback2.onReadFailure(new GattException(i3));
                        return;
                    }
                }
                return;
            }
            if (i == 81) {
                BleRssiCallback bleRssiCallback = (BleRssiCallback) message.obj;
                if (bleRssiCallback != null) {
                    bleRssiCallback.onRssiFailure(new TimeoutException());
                    return;
                }
                return;
            }
            if (i == 82) {
                BleConnector.this.rssiMsgInit();
                BleRssiCallback bleRssiCallback2 = (BleRssiCallback) message.obj;
                Bundle data3 = message.getData();
                int i4 = data3.getInt("rssi_status");
                int i5 = data3.getInt("rssi_value");
                if (bleRssiCallback2 != null) {
                    if (i4 == 0) {
                        bleRssiCallback2.onRssiSuccess(i5);
                        return;
                    } else {
                        bleRssiCallback2.onRssiFailure(new GattException(i4));
                        return;
                    }
                }
                return;
            }
            if (i == 97) {
                BleMtuChangedCallback bleMtuChangedCallback = (BleMtuChangedCallback) message.obj;
                if (bleMtuChangedCallback != null) {
                    bleMtuChangedCallback.onSetMTUFailure(new TimeoutException());
                    return;
                }
                return;
            }
            if (i != 98) {
                switch (i) {
                    case 17:
                        BleNotifyCallback bleNotifyCallback = (BleNotifyCallback) message.obj;
                        if (bleNotifyCallback != null) {
                            bleNotifyCallback.onNotifyFailure(new TimeoutException());
                        }
                        break;
                    case 18:
                        BleConnector.this.notifyMsgInit();
                        BleNotifyCallback bleNotifyCallback2 = (BleNotifyCallback) message.obj;
                        int i6 = message.getData().getInt("notify_status");
                        if (bleNotifyCallback2 != null) {
                            if (i6 == 0) {
                                bleNotifyCallback2.onNotifySuccess();
                            } else {
                                bleNotifyCallback2.onNotifyFailure(new GattException(i6));
                            }
                        }
                        break;
                    case 19:
                        BleNotifyCallback bleNotifyCallback3 = (BleNotifyCallback) message.obj;
                        byte[] byteArray3 = message.getData().getByteArray("notify_value");
                        if (bleNotifyCallback3 != null) {
                            bleNotifyCallback3.onCharacteristicChanged(byteArray3);
                        }
                        break;
                    default:
                        switch (i) {
                            case 33:
                                BleIndicateCallback bleIndicateCallback = (BleIndicateCallback) message.obj;
                                if (bleIndicateCallback != null) {
                                    bleIndicateCallback.onIndicateFailure(new TimeoutException());
                                }
                                break;
                            case 34:
                                BleConnector.this.indicateMsgInit();
                                BleIndicateCallback bleIndicateCallback2 = (BleIndicateCallback) message.obj;
                                int i7 = message.getData().getInt("indicate_status");
                                if (bleIndicateCallback2 != null) {
                                    if (i7 == 0) {
                                        bleIndicateCallback2.onIndicateSuccess();
                                    } else {
                                        bleIndicateCallback2.onIndicateFailure(new GattException(i7));
                                    }
                                }
                                break;
                            case 35:
                                BleIndicateCallback bleIndicateCallback3 = (BleIndicateCallback) message.obj;
                                byte[] byteArray4 = message.getData().getByteArray("indicate_value");
                                if (bleIndicateCallback3 != null) {
                                    bleIndicateCallback3.onCharacteristicChanged(byteArray4);
                                }
                                break;
                        }
                        break;
                }
                return;
            }
            BleConnector.this.mtuChangedMsgInit();
            BleMtuChangedCallback bleMtuChangedCallback2 = (BleMtuChangedCallback) message.obj;
            Bundle data4 = message.getData();
            int i8 = data4.getInt("mtu_status");
            int i9 = data4.getInt("mtu_value");
            if (bleMtuChangedCallback2 != null) {
                if (i8 == 0) {
                    bleMtuChangedCallback2.onMtuChanged(i9);
                } else {
                    bleMtuChangedCallback2.onSetMTUFailure(new GattException(i8));
                }
            }
        }
    };

    public BleConnector(BleBluetooth bleBluetooth) {
        this.mBleBluetooth = bleBluetooth;
        this.mBluetoothGatt = bleBluetooth.getBluetoothGatt();
    }

    public final BleConnector withUUID(UUID uuid, UUID uuid2) {
        BluetoothGatt bluetoothGatt;
        if (uuid != null && (bluetoothGatt = this.mBluetoothGatt) != null) {
            this.mGattService = bluetoothGatt.getService(uuid);
        }
        BluetoothGattService bluetoothGattService = this.mGattService;
        if (bluetoothGattService != null && uuid2 != null) {
            this.mCharacteristic = bluetoothGattService.getCharacteristic(uuid2);
        }
        return this;
    }

    public BleConnector withUUIDString(String str, String str2) {
        return withUUID(formUUID(str), formUUID(str2));
    }

    public final UUID formUUID(String str) {
        if (str == null) {
            return null;
        }
        return UUID.fromString(str);
    }

    public void writeCharacteristic(byte[] bArr, BleWriteCallback bleWriteCallback, String str) {
        if (bArr == null || bArr.length <= 0) {
            if (bleWriteCallback != null) {
                bleWriteCallback.onWriteFailure(new OtherException("the data to be written is empty"));
                return;
            }
            return;
        }
        BluetoothGattCharacteristic bluetoothGattCharacteristic = this.mCharacteristic;
        if (bluetoothGattCharacteristic == null || (bluetoothGattCharacteristic.getProperties() & 12) == 0) {
            if (bleWriteCallback != null) {
                bleWriteCallback.onWriteFailure(new OtherException("this characteristic not support write!"));
            }
        } else {
            if (!this.mCharacteristic.setValue(bArr)) {
                if (bleWriteCallback != null) {
                    bleWriteCallback.onWriteFailure(new OtherException("Updates the locally stored value of this characteristic fail"));
                    return;
                }
                return;
            }
            handleCharacteristicWriteCallback(bleWriteCallback, str);
            if (this.mBluetoothGatt.writeCharacteristic(this.mCharacteristic)) {
                return;
            }
            writeMsgInit();
            if (bleWriteCallback != null) {
                bleWriteCallback.onWriteFailure(new OtherException("gatt writeCharacteristic fail"));
            }
        }
    }

    public final void handleCharacteristicWriteCallback(BleWriteCallback bleWriteCallback, String str) {
        if (bleWriteCallback != null) {
            writeMsgInit();
            bleWriteCallback.setKey(str);
            bleWriteCallback.setHandler(this.mHandler);
            this.mBleBluetooth.addWriteCallback(str, bleWriteCallback);
            Handler handler = this.mHandler;
            handler.sendMessageDelayed(handler.obtainMessage(49, bleWriteCallback), BleManager.getInstance().getOperateTimeout());
        }
    }

    public void notifyMsgInit() {
        this.mHandler.removeMessages(17);
    }

    public void indicateMsgInit() {
        this.mHandler.removeMessages(33);
    }

    public void writeMsgInit() {
        this.mHandler.removeMessages(49);
    }

    public void readMsgInit() {
        this.mHandler.removeMessages(65);
    }

    public void rssiMsgInit() {
        this.mHandler.removeMessages(81);
    }

    public void mtuChangedMsgInit() {
        this.mHandler.removeMessages(97);
    }
}
