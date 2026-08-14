package com.tmall.campus.bizwebview.plugin;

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
import android.os.ParcelUuid;
import android.taobao.windvane.jsbridge.WVApiPlugin;
import android.taobao.windvane.jsbridge.WVCallBackContext;
import android.taobao.windvane.jsbridge.WVResult;
import android.taobao.windvane.runtimepermission.PermissionProposer;
import android.taobao.windvane.util.TaoLog;
import android.taobao.windvane.webview.IWVWebView;
import android.text.TextUtils;
import android.util.Base64;
import android.util.SparseArray;
import com.alibaba.fastjson.JSON;
import com.kuaishou.weapon.p887p0.C12995g;
import com.taobao.accs.common.Constants;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.CountDownLatch;
import mtopsdk.common.util.SymbolExpUtil;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
@SuppressLint({"MissingPermission"})
public class WVBluetooth extends WVApiPlugin {
    public BluetoothAdapter mBTAdapter = null;
    public BluetoothLeScanner mLeScanner = null;
    public BluetoothGatt mBluetoothGatt = null;
    public WVCallBackContext mConnectCallback = null;
    public WVCallBackContext mReadValueCallback = null;
    public WVCallBackContext mWriteValueCallback = null;
    public ScanCallback mLeScanCallback = null;
    public final Set<String> mKnownDevices = new HashSet();
    public WVCallBackContext mGetServiceCallback = null;
    public int mCurrentConnectionState = -1;
    public CountDownLatch waitDescriptorWriteLatch = null;
    public final BluetoothGattCallback mGattCallback = new BluetoothGattCallback() { // from class: com.tmall.campus.bizwebview.plugin.WVBluetooth.1
        @Override // android.bluetooth.BluetoothGattCallback
        public void onConnectionStateChange(BluetoothGatt bluetoothGatt, int i, int i2) {
            WVBluetooth.this.mCurrentConnectionState = i2;
            TaoLog.m22i("WVBluetooth", "onConnectionStateChange: " + i + SymbolExpUtil.SYMBOL_COMMA + i2);
            if (WVBluetooth.this.mConnectCallback != null) {
                if (i2 == 2) {
                    WVBluetooth.this.mConnectCallback.success();
                } else {
                    WVBluetooth.this.mBluetoothGatt.close();
                    WVBluetooth.this.mBluetoothGatt = null;
                    WVBluetooth.this.mConnectCallback.error();
                }
                WVBluetooth.this.mConnectCallback = null;
            }
            if (WVBluetooth.this.mBluetoothGatt == null || i2 != 0) {
                return;
            }
            try {
                new JSONObject().put("deviceId", WVBluetooth.this.mBluetoothGatt.getDevice().getAddress());
                ((WVApiPlugin) WVBluetooth.this).mWebView.fireEvent("WV.Event.WVBluetooth.GATTServerDisconnected", "");
            } catch (JSONException e) {
                e.printStackTrace();
            }
        }

        @Override // android.bluetooth.BluetoothGattCallback
        public void onServicesDiscovered(BluetoothGatt bluetoothGatt, int i) {
            TaoLog.m22i("WVBluetooth", "onServicesDiscovered : " + i);
            if (WVBluetooth.this.mGetServiceCallback != null) {
                Iterator<BluetoothGattService> it = bluetoothGatt.getServices().iterator();
                JSONArray jSONArray = new JSONArray();
                while (it.hasNext()) {
                    try {
                        jSONArray.put(new JSONObject().put(Constants.KEY_SERVICE_ID, it.next().getUuid()));
                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
                }
                WVResult wVResult = new WVResult();
                wVResult.addData("services", jSONArray);
                WVBluetooth.this.mGetServiceCallback.success(wVResult);
                WVBluetooth.this.mGetServiceCallback = null;
            }
        }

        @Override // android.bluetooth.BluetoothGattCallback
        public void onCharacteristicRead(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic, int i) {
            TaoLog.m22i("WVBluetooth", "onCharacteristicRead : " + i);
            if (WVBluetooth.this.mReadValueCallback != null) {
                WVResult wVResult = new WVResult();
                if (i == 0) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("value", Base64.encodeToString(bluetoothGattCharacteristic.getValue(), 2));
                        wVResult.addData("value", jSONObject);
                        WVBluetooth.this.mReadValueCallback.success(wVResult);
                    } catch (Throwable th) {
                        th.printStackTrace();
                        WVBluetooth.this.mReadValueCallback.error();
                    }
                } else {
                    wVResult.addData("msg", "FAILED_TO_READ: " + i);
                    WVBluetooth.this.mReadValueCallback.error(wVResult);
                }
                WVBluetooth.this.mReadValueCallback = null;
            }
        }

        @Override // android.bluetooth.BluetoothGattCallback
        public void onCharacteristicWrite(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic, int i) {
            TaoLog.m22i("WVBluetooth", "onCharacteristicWrite : " + i);
            if (WVBluetooth.this.mWriteValueCallback != null) {
                WVResult wVResult = new WVResult();
                if (i == 0) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("value", Base64.encodeToString(bluetoothGattCharacteristic.getValue(), 2));
                        wVResult.addData("value", jSONObject);
                        WVBluetooth.this.mWriteValueCallback.success(wVResult);
                    } catch (Throwable th) {
                        th.printStackTrace();
                        WVBluetooth.this.mWriteValueCallback.error(th.getMessage());
                    }
                } else {
                    wVResult.addData("msg", "FAILED_TO_WRITE: " + i);
                    WVBluetooth.this.mWriteValueCallback.error(wVResult);
                }
            }
            WVBluetooth.this.mWriteValueCallback = null;
        }

        @Override // android.bluetooth.BluetoothGattCallback
        public void onCharacteristicChanged(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic) {
            TaoLog.m22i("WVBluetooth", "onCharacteristicChanged : " + bluetoothGattCharacteristic.getUuid());
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("deviceId", WVBluetooth.this.mBluetoothGatt.getDevice().getAddress());
                jSONObject.put(Constants.KEY_SERVICE_ID, bluetoothGattCharacteristic.getService().getUuid().toString());
                jSONObject.put("characteristicId", bluetoothGattCharacteristic.getUuid().toString());
                jSONObject.put("value", Base64.encodeToString(bluetoothGattCharacteristic.getValue(), 2));
                ((WVApiPlugin) WVBluetooth.this).mWebView.fireEvent("WV.Event.WVBluetooth.characteristicValueChanged", jSONObject.toString());
            } catch (JSONException e) {
                e.printStackTrace();
            }
        }

        @Override // android.bluetooth.BluetoothGattCallback
        public void onDescriptorWrite(BluetoothGatt bluetoothGatt, BluetoothGattDescriptor bluetoothGattDescriptor, int i) {
            TaoLog.m22i("WVBluetooth", "onDescriptorWrite : " + bluetoothGattDescriptor.getCharacteristic().getUuid());
            WVBluetooth.this.waitDescriptorWriteLatch.countDown();
        }

        @Override // android.bluetooth.BluetoothGattCallback
        public void onReadRemoteRssi(BluetoothGatt bluetoothGatt, int i, int i2) {
            TaoLog.m22i("WVBluetooth", "onReadRemoteRssi : " + i);
        }
    };

    @Override // android.taobao.windvane.jsbridge.WVApiPlugin
    public void initialize(Context context, IWVWebView iWVWebView) {
        BluetoothAdapter defaultAdapter = BluetoothAdapter.getDefaultAdapter();
        this.mBTAdapter = defaultAdapter;
        this.mLeScanner = defaultAdapter.getBluetoothLeScanner();
        super.initialize(context, iWVWebView);
    }

    @Override // android.taobao.windvane.jsbridge.WVApiPlugin
    public boolean execute(String str, String str2, WVCallBackContext wVCallBackContext) {
        if ("requestAuthorization".equals(str)) {
            requestAuthorization(wVCallBackContext);
            return true;
        }
        if ("scan".equals(str)) {
            findDevices(str2, wVCallBackContext);
            return true;
        }
        if ("stopScan".equals(str)) {
            stopScan(wVCallBackContext);
        } else {
            if ("connect".equals(str)) {
                connectDevice(str2, wVCallBackContext);
                return true;
            }
            if ("disconnect".equals(str)) {
                disconnect(wVCallBackContext);
                return true;
            }
            if ("getServices".equals(str)) {
                getServices(str2, wVCallBackContext);
                return true;
            }
            if ("getCharacteristics".equals(str)) {
                getCharacteristics(str2, wVCallBackContext);
                return true;
            }
            if ("writeValue".equals(str)) {
                writeValue(str2, wVCallBackContext);
                return true;
            }
            if ("readValue".equals(str)) {
                readValue(str2, wVCallBackContext);
                return true;
            }
            if ("startNotifications".equals(str)) {
                resetDescriptorWriteLatch();
                setNotifications(str2, true, wVCallBackContext);
                return true;
            }
            if ("stopNotifications".equals(str)) {
                setNotifications(str2, false, wVCallBackContext);
                return true;
            }
        }
        return false;
    }

    public final void resetDescriptorWriteLatch() {
        CountDownLatch countDownLatch = this.waitDescriptorWriteLatch;
        if (countDownLatch == null || countDownLatch.getCount() == 0) {
            this.waitDescriptorWriteLatch = new CountDownLatch(1);
        }
    }

    public void requestAuthorization(final WVCallBackContext wVCallBackContext) {
        try {
            PermissionProposer.buildPermissionTask(this.mContext, new String[]{"android.permission.BLUETOOTH", "android.permission.BLUETOOTH_ADMIN", C12995g.f54646g}).setTaskOnPermissionGranted(new Runnable() { // from class: com.tmall.campus.bizwebview.plugin.WVBluetooth$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.lambda$requestAuthorization$0(wVCallBackContext);
                }
            }).setTaskOnPermissionDenied(new Runnable() { // from class: com.tmall.campus.bizwebview.plugin.WVBluetooth$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    WVBluetooth.lambda$requestAuthorization$1(wVCallBackContext);
                }
            }).execute();
        } catch (Exception e) {
            e.printStackTrace();
            wVCallBackContext.error(e.getMessage());
        }
    }

    public final /* synthetic */ void lambda$requestAuthorization$0(WVCallBackContext wVCallBackContext) {
        WVResult wVResult = new WVResult();
        JSONObject jSONObject = new JSONObject();
        BluetoothAdapter bluetoothAdapter = this.mBTAdapter;
        if (bluetoothAdapter == null) {
            wVResult.addData("msg", "DEVICE_NOT_SUPPORT");
            wVCallBackContext.error(wVResult);
        } else {
            if (!bluetoothAdapter.isEnabled()) {
                wVResult.addData("msg", "BLUETOOTH_POWERED_OFF");
                wVCallBackContext.error(wVResult);
                return;
            }
            try {
                jSONObject.put("state", "poweredOn");
                wVResult.addData("value", jSONObject);
                wVCallBackContext.success(wVResult);
            } catch (Throwable unused) {
                wVCallBackContext.error();
            }
        }
    }

    public static /* synthetic */ void lambda$requestAuthorization$1(WVCallBackContext wVCallBackContext) {
        WVResult wVResult = new WVResult();
        wVResult.addData("msg", "HY_USER_DENIED");
        wVCallBackContext.error(wVResult);
    }

    public void getServices(String str, WVCallBackContext wVCallBackContext) {
        String strOptString;
        BluetoothGatt bluetoothGatt;
        WVResult wVResult = new WVResult();
        BluetoothAdapter bluetoothAdapter = this.mBTAdapter;
        if (bluetoothAdapter == null) {
            wVResult.addData("msg", "DEVICE_NOT_SUPPORT");
            wVCallBackContext.error(wVResult);
            return;
        }
        if (!bluetoothAdapter.isEnabled()) {
            wVCallBackContext.error();
            return;
        }
        try {
            strOptString = new JSONObject(str).optString("deviceId", "");
            bluetoothGatt = this.mBluetoothGatt;
        } catch (Throwable th) {
            wVResult.addData("msg", th.getCause());
            wVCallBackContext.error(wVResult);
        }
        if (bluetoothGatt != null) {
            if (!strOptString.equals(bluetoothGatt.getDevice().getAddress())) {
            }
            BluetoothGatt bluetoothGatt2 = this.mBluetoothGatt;
            if (bluetoothGatt2 != null) {
                this.mGetServiceCallback = wVCallBackContext;
                bluetoothGatt2.discoverServices();
                TaoLog.m22i("WVBluetooth", "Attempting to start service discovery");
                return;
            }
            return;
        }
        wVResult.addData("msg", "DEVICE_NOT_CONNECT");
        wVCallBackContext.error(wVResult);
    }

    public void getCharacteristics(String str, WVCallBackContext wVCallBackContext) {
        WVResult wVResult = new WVResult();
        BluetoothAdapter bluetoothAdapter = this.mBTAdapter;
        if (bluetoothAdapter == null) {
            wVResult.addData("msg", "DEVICE_NOT_SUPPORT");
            wVCallBackContext.error(wVResult);
            return;
        }
        if (bluetoothAdapter.isEnabled()) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                String strOptString = jSONObject.optString("deviceId", "");
                String strOptString2 = jSONObject.optString(Constants.KEY_SERVICE_ID, "");
                BluetoothGatt bluetoothGatt = this.mBluetoothGatt;
                if (bluetoothGatt != null && strOptString.equals(bluetoothGatt.getDevice().getAddress())) {
                    BluetoothGattService service = this.mBluetoothGatt.getService(UUID.fromString(strOptString2));
                    JSONArray jSONArray = new JSONArray();
                    Iterator<BluetoothGattCharacteristic> it = service.getCharacteristics().iterator();
                    while (it.hasNext()) {
                        jSONArray.put(new JSONObject().put("characteristicId", it.next().getUuid()));
                    }
                    wVResult.addData("characteristics", jSONArray);
                    wVCallBackContext.success(wVResult);
                }
                wVResult.addData("msg", "DEVICE_NOT_CONNECT");
                wVCallBackContext.error();
                return;
            } catch (Throwable th) {
                th.printStackTrace();
                wVCallBackContext.error(th.getMessage());
            }
        }
        wVCallBackContext.error();
    }

    public void findDevices(String str, WVCallBackContext wVCallBackContext) {
        if (this.mLeScanner == null) {
            this.mLeScanner = this.mBTAdapter.getBluetoothLeScanner();
        }
        WVResult wVResult = new WVResult();
        BluetoothAdapter bluetoothAdapter = this.mBTAdapter;
        if (bluetoothAdapter == null) {
            wVResult.addData("msg", "DEVICE_NOT_SUPPORT");
            wVCallBackContext.error(wVResult);
            return;
        }
        if (!bluetoothAdapter.isEnabled()) {
            wVResult.addData("msg", "BLUETOOTH_DISABLED");
            wVCallBackContext.error(wVResult);
            return;
        }
        if (this.mLeScanCallback == null) {
            this.mLeScanCallback = new ScanCallback() { // from class: com.tmall.campus.bizwebview.plugin.WVBluetooth.2
                @Override // android.bluetooth.le.ScanCallback
                public void onScanResult(int i, ScanResult scanResult) {
                    byte[] bArrValueAt;
                    super.onScanResult(i, scanResult);
                    try {
                        String address = scanResult.getDevice().getAddress();
                        if (WVBluetooth.this.mKnownDevices.contains(address)) {
                            return;
                        }
                        WVBluetooth.this.mKnownDevices.add(address);
                        ScanRecord scanRecord = scanResult.getScanRecord();
                        if (scanRecord == null) {
                            return;
                        }
                        String deviceName = scanRecord.getDeviceName();
                        SparseArray<byte[]> manufacturerSpecificData = scanRecord.getManufacturerSpecificData();
                        if (manufacturerSpecificData == null || manufacturerSpecificData.size() == 0 || (bArrValueAt = manufacturerSpecificData.valueAt(0)) == null) {
                            return;
                        }
                        String strByteArrayToHex = WVBluetooth.byteArrayToHex(bArrValueAt);
                        DeviceDiscoverInfo deviceDiscoverInfo = new DeviceDiscoverInfo();
                        deviceDiscoverInfo.name = deviceName;
                        deviceDiscoverInfo.deviceId = address;
                        deviceDiscoverInfo.macAddress = address;
                        deviceDiscoverInfo.advertisData = bArrValueAt;
                        deviceDiscoverInfo.advertisString = strByteArrayToHex;
                        if (deviceName != null && deviceName.equals("~vTmallLock")) {
                            deviceDiscoverInfo.vocLockData = WVBluetooth.this.resolveVocData(WVBluetooth.byteArrayToHex(scanRecord.getBytes()));
                        }
                        String string = JSON.toJSON(deviceDiscoverInfo).toString();
                        ((WVApiPlugin) WVBluetooth.this).mWebView.fireEvent("WV.Event.WVBluetooth.discoverDevice", string);
                        TaoLog.m22i("WVBluetooth", "find device : " + string);
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }

                @Override // android.bluetooth.le.ScanCallback
                public void onBatchScanResults(List<ScanResult> list) {
                    super.onBatchScanResults(list);
                }

                @Override // android.bluetooth.le.ScanCallback
                public void onScanFailed(int i) {
                    super.onScanFailed(i);
                }
            };
        }
        ArrayList arrayList = new ArrayList();
        try {
            JSONArray jSONArray = new JSONObject(str).getJSONArray("filters");
            for (int i = 0; i < jSONArray.length(); i++) {
                JSONArray jSONArray2 = jSONArray.getJSONObject(i).getJSONArray("services");
                for (int i2 = 0; i2 < jSONArray2.length(); i2++) {
                    arrayList.add(new ScanFilter.Builder().setServiceUuid(ParcelUuid.fromString(String.format("0000%04X-0000-1000-8000-00805F9B34FB", Integer.valueOf(Integer.parseInt(jSONArray2.getString(i2), 16))))).build());
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        this.mKnownDevices.clear();
        this.mLeScanner.stopScan(this.mLeScanCallback);
        ScanSettings scanSettingsBuild = new ScanSettings.Builder().setScanMode(2).setCallbackType(1).setMatchMode(2).build();
        if (arrayList.isEmpty()) {
            this.mLeScanner.startScan((List<ScanFilter>) null, scanSettingsBuild, this.mLeScanCallback);
        } else {
            this.mLeScanner.startScan(arrayList, scanSettingsBuild, this.mLeScanCallback);
        }
        wVCallBackContext.success();
    }

    public static String byteArrayToHex(byte[] bArr) {
        StringBuilder sb = new StringBuilder(bArr.length * 2);
        for (byte b : bArr) {
            sb.append(String.format("%02x", Integer.valueOf(b & 255)));
        }
        return sb.toString();
    }

    public void stopScan(WVCallBackContext wVCallBackContext) {
        WVResult wVResult = new WVResult();
        BluetoothAdapter bluetoothAdapter = this.mBTAdapter;
        if (bluetoothAdapter == null) {
            wVResult.addData("msg", "DEVICE_NOT_SUPPORT");
            wVCallBackContext.error(wVResult);
        } else if (!bluetoothAdapter.isEnabled()) {
            wVResult.addData("msg", "BLUETOOTH_DISABLED");
            wVCallBackContext.error(wVResult);
        } else {
            BluetoothLeScanner bluetoothLeScanner = this.mLeScanner;
            if (bluetoothLeScanner != null) {
                bluetoothLeScanner.stopScan(this.mLeScanCallback);
            }
            wVCallBackContext.success();
        }
    }

    public void connectDevice(String str, WVCallBackContext wVCallBackContext) {
        WVResult wVResult = new WVResult();
        BluetoothAdapter bluetoothAdapter = this.mBTAdapter;
        if (bluetoothAdapter == null) {
            wVResult.addData("msg", "DEVICE_NOT_SUPPORT");
            wVCallBackContext.error(wVResult);
            return;
        }
        if (!bluetoothAdapter.isEnabled()) {
            wVResult.addData("msg", "BLUETOOTH_DISABLED");
            wVCallBackContext.error(wVResult);
            return;
        }
        try {
            String strOptString = new JSONObject(str).optString("deviceId", "");
            if (!TextUtils.isEmpty(strOptString)) {
                connect(strOptString);
                this.mConnectCallback = wVCallBackContext;
                return;
            }
        } catch (Throwable th) {
            th.printStackTrace();
            wVCallBackContext.error();
        }
        wVResult.addData("msg", "FAILED_TO_CONNECT");
        wVCallBackContext.error(wVResult);
    }

    public void writeValue(String str, WVCallBackContext wVCallBackContext) {
        String strOptString;
        String strOptString2;
        String strOptString3;
        String strOptString4;
        BluetoothGatt bluetoothGatt;
        WVResult wVResult = new WVResult();
        BluetoothAdapter bluetoothAdapter = this.mBTAdapter;
        if (bluetoothAdapter == null) {
            wVResult.addData("msg", "DEVICE_NOT_SUPPORT");
            wVCallBackContext.error(wVResult);
            return;
        }
        if (!bluetoothAdapter.isEnabled()) {
            wVResult.addData("msg", "BLUETOOTH_DISABLED");
            wVCallBackContext.error(wVResult);
            return;
        }
        if (this.mCurrentConnectionState != 2) {
            wVResult.addData("msg", "BLUETOOTH_NOT_ACTIVE: " + this.mCurrentConnectionState);
            wVCallBackContext.error(wVResult);
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            strOptString = jSONObject.optString("deviceId", "");
            strOptString2 = jSONObject.optString(Constants.KEY_SERVICE_ID, "");
            strOptString3 = jSONObject.optString("characteristicId", "");
            strOptString4 = jSONObject.optString("value", "");
            bluetoothGatt = this.mBluetoothGatt;
        } catch (Throwable th) {
            th.printStackTrace();
            wVResult.addData("msg", th.getCause());
        }
        if (bluetoothGatt != null && strOptString.equals(bluetoothGatt.getDevice().getAddress())) {
            BluetoothGattCharacteristic characteristic = this.mBluetoothGatt.getService(UUID.fromString(strOptString2)).getCharacteristic(UUID.fromString(strOptString3));
            TaoLog.m17d("WVBluetooth", "get characteristic: " + strOptString3);
            if (characteristic != null) {
                characteristic.setValue(Base64.decode(strOptString4, 2));
                this.waitDescriptorWriteLatch.await();
                boolean zWriteCharacteristic = this.mBluetoothGatt.writeCharacteristic(characteristic);
                TaoLog.m17d("WVBluetooth", "write characteristic: " + zWriteCharacteristic);
                if (zWriteCharacteristic) {
                    this.mWriteValueCallback = wVCallBackContext;
                    return;
                }
                wVResult.addData("msg", "FAILED_TO_WRITE_CHARACTERISTIC: " + characteristic.getProperties());
                wVCallBackContext.error(wVResult);
                return;
            }
            wVResult.addData("msg", "FAILED_TO_WRITE");
            wVCallBackContext.error(wVResult);
            return;
        }
        wVResult.addData("msg", "DEVICE_NOT_CONNECT");
        wVCallBackContext.error(wVResult);
    }

    public void readValue(String str, WVCallBackContext wVCallBackContext) {
        String strOptString;
        String strOptString2;
        String strOptString3;
        BluetoothGatt bluetoothGatt;
        WVResult wVResult = new WVResult();
        BluetoothAdapter bluetoothAdapter = this.mBTAdapter;
        if (bluetoothAdapter == null) {
            wVResult.addData("msg", "DEVICE_NOT_SUPPORT");
            wVCallBackContext.error(wVResult);
            return;
        }
        if (!bluetoothAdapter.isEnabled()) {
            wVResult.addData("msg", "BLUETOOTH_DISABLED");
            wVCallBackContext.error(wVResult);
            return;
        }
        if (this.mCurrentConnectionState != 2) {
            wVResult.addData("msg", "BLUETOOTH_NOT_ACTIVE: " + this.mCurrentConnectionState);
            wVCallBackContext.error(wVResult);
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            strOptString = jSONObject.optString("deviceId", "");
            strOptString2 = jSONObject.optString(Constants.KEY_SERVICE_ID, "");
            strOptString3 = jSONObject.optString("characteristicId", "");
            bluetoothGatt = this.mBluetoothGatt;
        } catch (Throwable th) {
            wVCallBackContext.error(th.getMessage());
        }
        if (bluetoothGatt != null && strOptString.equals(bluetoothGatt.getDevice().getAddress())) {
            BluetoothGattCharacteristic characteristic = this.mBluetoothGatt.getService(UUID.fromString(strOptString2)).getCharacteristic(UUID.fromString(strOptString3));
            if (characteristic != null) {
                if (this.mBluetoothGatt.readCharacteristic(characteristic)) {
                    this.mReadValueCallback = wVCallBackContext;
                } else {
                    wVResult.addData("msg", "FAILED_TO_READ_CHARACTERISTIC: " + characteristic.getProperties());
                    wVCallBackContext.error(wVResult);
                }
            }
            wVResult.addData("msg", "FAILED_TO_READ");
            wVCallBackContext.error(wVResult);
            return;
        }
        wVResult.addData("msg", "DEVICE_NOT_CONNECT");
        wVCallBackContext.error(wVResult);
    }

    public void disconnect(WVCallBackContext wVCallBackContext) {
        WVResult wVResult = new WVResult();
        BluetoothAdapter bluetoothAdapter = this.mBTAdapter;
        if (bluetoothAdapter == null) {
            wVResult.addData("msg", "DEVICE_NOT_SUPPORT");
            wVCallBackContext.error(wVResult);
            return;
        }
        if (!bluetoothAdapter.isEnabled()) {
            wVResult.addData("msg", "BLUETOOTH_DISABLED");
            wVCallBackContext.error(wVResult);
            return;
        }
        try {
            this.mBluetoothGatt.disconnect();
            this.mBluetoothGatt.close();
            this.mBluetoothGatt = null;
            wVCallBackContext.success();
        } catch (Throwable th) {
            th.printStackTrace();
            wVCallBackContext.error();
            wVResult.addData("msg", "FAILED_TO_CONNECT");
            wVCallBackContext.error(wVResult);
        }
    }

    public void connect(String str) {
        BluetoothAdapter bluetoothAdapter = this.mBTAdapter;
        if (bluetoothAdapter != null && str != null) {
            BluetoothDevice remoteDevice = bluetoothAdapter.getRemoteDevice(str);
            if (remoteDevice == null) {
                TaoLog.m25w("WVBluetooth", "Device not found.  Unable to connect.");
                return;
            } else {
                this.mBluetoothGatt = remoteDevice.connectGatt(this.mContext, false, this.mGattCallback);
                TaoLog.m17d("WVBluetooth", "Trying to create a new connection.");
                return;
            }
        }
        TaoLog.m25w("WVBluetooth", "BluetoothAdapter not initialized or unspecified address.");
    }

    public void setNotifications(String str, boolean z, WVCallBackContext wVCallBackContext) {
        WVResult wVResult = new WVResult();
        BluetoothAdapter bluetoothAdapter = this.mBTAdapter;
        if (bluetoothAdapter == null) {
            wVResult.addData("msg", "DEVICE_NOT_SUPPORT");
            wVCallBackContext.error(wVResult);
            return;
        }
        if (!bluetoothAdapter.isEnabled()) {
            wVResult.addData("msg", "BLUETOOTH_DISABLED");
            wVCallBackContext.error(wVResult);
            return;
        }
        if (this.mCurrentConnectionState != 2) {
            wVResult.addData("msg", "BLUETOOTH_NOT_ACTIVE: " + this.mCurrentConnectionState);
            wVCallBackContext.error(wVResult);
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            String strOptString = jSONObject.optString("deviceId", "");
            String strOptString2 = jSONObject.optString(Constants.KEY_SERVICE_ID, "");
            String strOptString3 = jSONObject.optString("characteristicId", "");
            BluetoothGatt bluetoothGatt = this.mBluetoothGatt;
            if (bluetoothGatt != null && strOptString.equals(bluetoothGatt.getDevice().getAddress())) {
                BluetoothGattCharacteristic characteristic = this.mBluetoothGatt.getService(UUID.fromString(strOptString2)).getCharacteristic(UUID.fromString(strOptString3));
                if (characteristic != null) {
                    if (this.mBluetoothGatt.setCharacteristicNotification(characteristic, z)) {
                        List<BluetoothGattDescriptor> descriptors = characteristic.getDescriptors();
                        if (descriptors != null && descriptors.size() > 0) {
                            for (BluetoothGattDescriptor bluetoothGattDescriptor : descriptors) {
                                if (z) {
                                    bluetoothGattDescriptor.setValue(BluetoothGattDescriptor.ENABLE_NOTIFICATION_VALUE);
                                } else {
                                    bluetoothGattDescriptor.setValue(BluetoothGattDescriptor.DISABLE_NOTIFICATION_VALUE);
                                }
                                this.mBluetoothGatt.writeDescriptor(bluetoothGattDescriptor);
                            }
                        }
                        wVCallBackContext.success();
                        return;
                    }
                    wVResult.addData("msg", "FAILED_TO_SET_NOTIFICATION");
                    wVCallBackContext.error(wVResult);
                    return;
                }
                return;
            }
            wVResult.addData("msg", "DEVICE_NOT_CONNECT");
            wVCallBackContext.error(wVResult);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public final VocLockData resolveVocData(String str) {
        try {
            TaoLog.m22i("WVBluetooth", "resolveVocData: " + str);
            String upperCase = str.toUpperCase(Locale.ROOT);
            int iIndexOf = upperCase.indexOf("FF");
            int i = iIndexOf + 4;
            int i2 = iIndexOf + 16;
            String strSubstring = upperCase.substring(iIndexOf + 2, i);
            String strSubstring2 = upperCase.substring(i, i2);
            String strSubstring3 = upperCase.substring(i2, iIndexOf + 34);
            TaoLog.m22i("WVBluetooth", "resolveVocData: " + strSubstring2);
            String macAddress = formatMacAddress(strSubstring2);
            VocLockData vocLockData = new VocLockData();
            vocLockData.f71456sn = strSubstring3;
            vocLockData.mac = macAddress;
            vocLockData.isActive = Boolean.valueOf(strSubstring.equals("31"));
            return vocLockData;
        } catch (Exception unused) {
            return null;
        }
    }

    public final String formatMacAddress(String str) {
        if (str == null || str.length() != 12) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        for (int length = str.length() - 2; length >= 0; length -= 2) {
            if (sb.length() > 0) {
                sb.append(SymbolExpUtil.SYMBOL_COLON);
            }
            sb.append(str.substring(length, length + 2));
        }
        return sb.toString().toUpperCase(Locale.ROOT);
    }

    public static class DeviceDiscoverInfo implements Serializable {
        byte[] advertisData;
        String advertisString;
        String deviceId;
        String macAddress;
        String name;
        VocLockData vocLockData;

        public String getName() {
            return this.name;
        }

        public String getMacAddress() {
            return this.macAddress;
        }

        public String getDeviceId() {
            return this.deviceId;
        }

        public byte[] getAdvertisData() {
            return this.advertisData;
        }

        public String getAdvertisString() {
            return this.advertisString;
        }

        public VocLockData getVocLockData() {
            return this.vocLockData;
        }
    }

    public static class VocLockData implements Serializable {
        Boolean isActive;
        String mac;

        /* JADX INFO: renamed from: sn */
        String f71456sn;

        public String getSn() {
            return this.f71456sn;
        }

        public String getMac() {
            return this.mac;
        }

        public Boolean getIsActive() {
            return this.isActive;
        }
    }
}
