package android.taobao.windvane.jsbridge.api;

import android.bluetooth.BluetoothAdapter;
import android.content.Context;
import android.taobao.windvane.jsbridge.WVApiPlugin;
import android.taobao.windvane.jsbridge.WVCallBackContext;
import android.taobao.windvane.jsbridge.WVPermissionDeniedCallBack;
import android.taobao.windvane.jsbridge.WVResult;
import android.taobao.windvane.runtimepermission.PermissionChecker;
import android.taobao.windvane.webview.IWVWebView;
import com.kuaishou.weapon.p887p0.C12995g;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class WVBluetoothSilence extends WVApiPlugin {
    public BluetoothAdapter mBTAdapter = null;

    @Override // android.taobao.windvane.jsbridge.WVApiPlugin
    public void initialize(Context context, IWVWebView iWVWebView) {
        this.mBTAdapter = BluetoothAdapter.getDefaultAdapter();
        super.initialize(context, iWVWebView);
    }

    @Override // android.taobao.windvane.jsbridge.WVApiPlugin
    public boolean execute(String str, String str2, WVCallBackContext wVCallBackContext) {
        if (!"checkStatus".equals(str)) {
            return false;
        }
        checkStatus(str2, wVCallBackContext);
        return true;
    }

    public void checkStatus(String str, final WVCallBackContext wVCallBackContext) {
        try {
            PermissionChecker.buildPermissionTask(this.mContext, new String[]{"android.permission.BLUETOOTH", "android.permission.BLUETOOTH_ADMIN", C12995g.f54646g}).setTaskOnPermissionGranted(new Runnable() { // from class: android.taobao.windvane.jsbridge.api.WVBluetoothSilence.1
                @Override // java.lang.Runnable
                public void run() {
                    WVResult wVResult = new WVResult();
                    JSONObject jSONObject = new JSONObject();
                    try {
                        if (WVBluetoothSilence.this.mBTAdapter != null) {
                            if (!WVBluetoothSilence.this.mBTAdapter.isEnabled()) {
                                wVResult.addData("msg", "BLUETOOTH_POWERED_OFF");
                                wVResult.addData("state", "poweredOff");
                                wVCallBackContext.error(wVResult);
                                return;
                            } else {
                                jSONObject.put("state", "poweredOn");
                                wVResult.addData("state", "poweredOn");
                                wVResult.addData("value", jSONObject);
                                wVCallBackContext.success(wVResult);
                                return;
                            }
                        }
                        wVResult.addData("msg", "DEVICE_NOT_SUPPORT");
                        wVResult.addData("state", "unsupported");
                        wVCallBackContext.error(wVResult);
                    } catch (Throwable unused) {
                        wVCallBackContext.error();
                    }
                }
            }).setTaskOnPermissionDenied(new WVPermissionDeniedCallBack(wVCallBackContext, "HY_USER_DENIED", "unauthorized")).execute();
        } catch (Exception e) {
            e.printStackTrace();
            wVCallBackContext.error(e.getMessage());
        }
    }
}
