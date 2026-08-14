package com.p1265qm.advlib.trdparty.secure;

import android.annotation.SuppressLint;
import android.content.Context;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import java.io.InputStream;
import java.lang.reflect.Field;
import java.util.UUID;

/* JADX INFO: loaded from: classes6.dex */
public class InnoSecureMain {
    private static final String CID_QTT = "47514950895225";
    private static final String TAG = "encrypt";
    private String localSdkVersion = "4.0.2.210115";
    private String mCid;
    private Context mContext;
    private String mPackageName;
    private int mVerifySign;
    private byte[] res;
    private String sign;

    /* JADX INFO: renamed from: v */
    private String f64594v;

    public InnoSecureMain(Context context, String cid, String packageName) {
        this.mCid = null;
        this.mVerifySign = 1;
        if (context == null) {
            Log.e(TAG, "context null!");
        } else {
            this.mContext = context.getApplicationContext();
        }
        checkLib(context);
        if (TextUtils.isEmpty(cid)) {
            Log.e(TAG, "请设置cid避免加密异常!!!!!");
        }
        cid = TextUtils.equals(cid, CID_QTT) ? "qtt" : cid;
        if (!TextUtils.isEmpty(packageName) || context == null) {
            this.mPackageName = packageName;
        } else {
            this.mPackageName = context.getPackageName();
        }
        this.mCid = cid;
        this.mVerifySign = 1;
        this.res = getRes(getnSecure());
        this.sign = getSign();
        InnoSecureUtils.newInterfaceInited = true;
        InnoSecureUtils.sCid = cid;
    }

    private void checkLib(Context context) {
        try {
            System.loadLibrary("InnoSecure");
        } catch (Throwable unused) {
        }
    }

    private boolean checkParamsAvailable() {
        if (this.res != null) {
            return 1 == this.mVerifySign && this.sign == null;
        }
        return true;
    }

    private static native byte[] decode(byte[] encode, String sign, byte[] res, int verifyCode);

    private int getImageByName(String imageName) {
        try {
            return this.mContext.getResources().getIdentifier(imageName, "drawable", this.mPackageName);
        } catch (Throwable th) {
            th.printStackTrace();
            return 0;
        }
    }

    private byte[] getRes(String name) {
        try {
            int resource1 = getResource1(name, this.mPackageName);
            if (resource1 == 0) {
                resource1 = getImageByName(name);
            }
            if (resource1 == 0) {
                return null;
            }
            InputStream inputStreamOpenRawResource = this.mContext.getResources().openRawResource(resource1);
            byte[] bArr = new byte[inputStreamOpenRawResource.available()];
            inputStreamOpenRawResource.read(bArr);
            return bArr;
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }

    private int getResource1(String name, String myPackage) {
        try {
            Field field = Class.forName(myPackage + ".R$drawable").getField(name);
            if (field == null) {
                return 0;
            }
            return field.getInt(name);
        } catch (Throwable th) {
            th.printStackTrace();
            return 0;
        }
    }

    @SuppressLint({"PackageManagerGetSignatures"})
    private synchronized String getSign() {
        try {
        } catch (Throwable th) {
            Log.e(TAG, "出错1:   " + th.toString());
            return null;
        }
        return this.mContext.getPackageManager().getPackageInfo(this.mPackageName, 64).signatures[0].toCharsString();
    }

    private static native String getn();

    private String getnSecure() {
        try {
            return getn();
        } catch (Throwable unused) {
            return "555555555";
        }
    }

    private static native String getv(byte[] res);

    private static native byte[] secure(String encodeStr, String rand, String sign, byte[] res, String cid, int verifyCode);

    private static native byte[] secureData(byte[] srcBytes, int length, String rand, String sign, byte[] res, String cid, int verifyCode);

    public String getCid() {
        return this.mCid;
    }

    public byte[] innoSecureDecodeV2(byte[] encode) {
        if (encode == null || encode.length == 0 || checkParamsAvailable()) {
            return null;
        }
        if (this.res == null) {
            this.res = getRes(getnSecure());
        }
        if (this.sign == null) {
            this.sign = getSign();
        }
        try {
            return decode(encode, this.sign, this.res, this.mVerifySign);
        } catch (Throwable unused) {
            return null;
        }
    }

    public byte[] innoSecureEncodeData(byte[] encode) {
        if (encode == null) {
            return null;
        }
        UUID uuidRandomUUID = UUID.randomUUID();
        String string = (uuidRandomUUID == null || uuidRandomUUID.toString().length() != 36) ? "12345678-1234-1234-1234-123456789012" : uuidRandomUUID.toString();
        if (checkParamsAvailable()) {
            return null;
        }
        if (this.res == null) {
            this.res = getRes(getnSecure());
        }
        if (this.sign == null) {
            this.sign = getSign();
        }
        if (TextUtils.isEmpty(this.mCid)) {
            Log.e(TAG, "初始化未设置cid!!!!!");
        }
        try {
            return secureData(encode, encode.length, string, this.sign, this.res, this.mCid, this.mVerifySign);
        } catch (Throwable unused) {
            return null;
        }
    }

    public byte[] innoSecureEncodeV2(String encode) {
        if (TextUtils.isEmpty(encode)) {
            return null;
        }
        UUID uuidRandomUUID = UUID.randomUUID();
        String string = (uuidRandomUUID == null || uuidRandomUUID.toString().length() != 36) ? "12345678-1234-1234-1234-123456789012" : uuidRandomUUID.toString();
        if (checkParamsAvailable()) {
            return null;
        }
        if (this.res == null) {
            this.res = getRes(getnSecure());
        }
        if (this.sign == null) {
            this.sign = getSign();
        }
        if (TextUtils.isEmpty(this.mCid)) {
            Log.e(TAG, "初始化未设置cid!!!!!");
        }
        try {
            return secure(encode, string, this.sign, this.res, this.mCid, this.mVerifySign);
        } catch (Throwable unused) {
            return null;
        }
    }

    public InnoSecureMain(Context context, String cid, String b64Key, String packageName) {
        this.mCid = null;
        this.mVerifySign = 1;
        if (TextUtils.isEmpty(cid)) {
            Log.e(TAG, "请设置cid避免加密异常!!!!!");
        }
        cid = TextUtils.equals(cid, CID_QTT) ? "qtt" : cid;
        this.mContext = context.getApplicationContext();
        checkLib(context);
        if (TextUtils.isEmpty(packageName)) {
            this.mPackageName = context.getPackageName();
        } else {
            this.mPackageName = packageName;
        }
        this.mCid = cid;
        this.mVerifySign = 0;
        InnoSecureUtils.newInterfaceInited = true;
        byte[] bArrDecode = Base64.decode(b64Key == null ? "" : b64Key, 2);
        byte[] bArr = new byte[bArrDecode.length];
        this.res = bArr;
        System.arraycopy(bArrDecode, 0, bArr, 0, bArrDecode.length);
    }
}
