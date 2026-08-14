package com.p1450ta.utdid2.device;

import android.content.Context;
import android.os.Environment;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.Log;
import com.anythink.core.common.p186s.p187a.InterfaceC5106c;
import com.kuaishou.weapon.p887p0.C13009t;
import com.p1450ta.audid.Variables;
import com.p1450ta.audid.utils.FileUtils;
import com.p1450ta.audid.utils.MutiProcessLock;
import com.p1450ta.audid.utils.RC4;
import com.p1450ta.audid.utils.UtdidLogger;
import com.p1450ta.utdid2.android.utils.Base64;
import com.p1450ta.utdid2.android.utils.IntUtils;
import com.p1450ta.utdid2.android.utils.PhoneInfoUtils;
import com.p1450ta.utdid2.android.utils.StringUtils;
import com.p1450ta.utdid2.core.persistent.PersistentConfiguration;
import com.taobao.android.dxcommon.expression.DXNanoExpressionOPCode;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.util.Random;
import java.util.regex.Pattern;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: classes6.dex */
@Deprecated
public class UTUtdid {
    private static final String S_GLOBAL_DIR = ".UTSystemConfig";
    private static final String S_GLOBAL_PERSISTENT_CONFIG_DIR;
    private static final String S_GLOBAL_PERSISTENT_CONFIG_KEY = "Alvin2";
    private static final String S_UTDID_DIR;
    private static final String TAG = "UTUtdid";
    private static final int TYPE_CREATE = 6;
    private static final int TYPE_DEFAULT = 0;
    private static final int TYPE_DIR = 4;
    private static final int TYPE_ECDID = 5;
    private static final int TYPE_MYSP = 3;
    private static final int TYPE_OLD = 1;
    static final int TYPE_SERVER_APP = 7;
    static final int TYPE_SERVER_SDCARD = 9;
    static final int TYPE_SERVER_SETTINGS = 8;
    private static final int TYPE_SETTINGS = 2;
    private static final String UM_SETTINGS_STORAGE_NEW = "mqBRboGZkQPcAkyk";
    private static final String UM_SETTINGS_STORAGE_OLD = "dxCRMxhQkdGePGnp";
    private static final int U_SIZE = 18;
    private static String mExtendFactor;
    private static UTUtdid mInstance;
    private static int mType;
    private Context mContext;
    private PersistentConfiguration mPersistentConfiguration;
    private static Pattern mPattern = Pattern.compile("[^0-9a-zA-Z=/+]+");
    private static final Object CREATE_LOCK = new Object();
    private String mUtdid = null;
    private boolean mInvalidUtdidDir = false;

    public interface SyncUtdidRunnable {
        void syncUtdid();
    }

    static {
        StringBuilder sb = new StringBuilder();
        sb.append(S_GLOBAL_DIR);
        String str = File.separator;
        sb.append(str);
        sb.append("Global");
        S_GLOBAL_PERSISTENT_CONFIG_DIR = sb.toString();
        S_UTDID_DIR = ".7934039a" + str + ".u";
        mType = 0;
        mExtendFactor = "";
    }

    public static void setExtendFactor(String str) {
        if (StringUtils.isEmpty(str)) {
            return;
        }
        mExtendFactor = str;
    }

    private UTUtdid(Context context) {
        this.mPersistentConfiguration = null;
        this.mContext = context;
        Variables.getInstance().initContext(context);
        this.mPersistentConfiguration = new PersistentConfiguration(context, S_GLOBAL_PERSISTENT_CONFIG_DIR, S_GLOBAL_PERSISTENT_CONFIG_KEY);
    }

    public static UTUtdid instance(Context context) {
        if (context != null && mInstance == null) {
            synchronized (CREATE_LOCK) {
                try {
                    if (mInstance == null) {
                        mInstance = new UTUtdid(context);
                    }
                } finally {
                }
            }
        }
        return mInstance;
    }

    public static int getType() {
        return mType;
    }

    public static void setType(int i) {
        mType = i;
    }

    public synchronized String getValue() {
        String str = this.mUtdid;
        if (str != null) {
            return str;
        }
        return getValueForUpdate();
    }

    private String getValueForUpdate() {
        String utdid = readUtdid();
        if (isValidUtdid(utdid)) {
            if (!TextUtils.isEmpty(utdid) && utdid.endsWith("\n")) {
                this.mUtdid = utdid.substring(0, utdid.length() - 1);
            } else {
                this.mUtdid = utdid;
            }
            return this.mUtdid;
        }
        try {
            byte[] bArrGenerateUtdid = generateUtdid();
            if (bArrGenerateUtdid == null) {
                return null;
            }
            String strEncodeToString = Base64.encodeToString(bArrGenerateUtdid, 2);
            this.mUtdid = strEncodeToString;
            mType = 6;
            writeNewUtdidAsync(strEncodeToString);
            return this.mUtdid;
        } catch (Exception e) {
            UtdidLogger.m78450e("", e, new Object[0]);
            return null;
        }
    }

    private void writeNewUtdidAsync(final String str) {
        if (isValidUtdid(str)) {
            mType = 6;
            UtdidLogger.m78449d(TAG, "utdid type:", 6);
            this.mPersistentConfiguration.writeUtdidToSp(str, mType);
            startSyncThread(new SyncUtdidRunnable() { // from class: com.ta.utdid2.device.UTUtdid.1
                @Override // com.ta.utdid2.device.UTUtdid.SyncUtdidRunnable
                public void syncUtdid() throws Throwable {
                    UTUtdid.this.saveUtdidToNewSettings(str);
                    UTUtdid.this.mPersistentConfiguration.copySPToMySP();
                    UTUtdid.this.writeUtdidDir(str);
                    EcdidUtils.writeEcdidUtdidFile(str);
                }
            });
        }
    }

    private void writeSpFromSettingsAsync(final String str) {
        if (isValidUtdid(str)) {
            startSyncThread(new SyncUtdidRunnable() { // from class: com.ta.utdid2.device.UTUtdid.2
                @Override // com.ta.utdid2.device.UTUtdid.SyncUtdidRunnable
                public void syncUtdid() {
                    if (str.equals(UTUtdid.this.mPersistentConfiguration.getUtdidFromSp())) {
                        return;
                    }
                    UTUtdid.this.mPersistentConfiguration.updateUtdidToSp(str);
                }
            });
        }
    }

    private String readUtdid() {
        String utdidFromNewSettings = getUtdidFromNewSettings();
        if (isValidUtdid(utdidFromNewSettings)) {
            mType = 2;
            UtdidLogger.m78449d(TAG, "utdid type", 2);
            writeSpFromSettingsAsync(utdidFromNewSettings);
            return utdidFromNewSettings;
        }
        String utdidFromOldSettings = getUtdidFromOldSettings();
        if (isValidUtdid(utdidFromOldSettings)) {
            mType = 2;
            UtdidLogger.m78449d(TAG, "utdid type", 2);
            writeSpFromSettingsAsync(utdidFromOldSettings);
            return utdidFromOldSettings;
        }
        final String utdidFromSp = this.mPersistentConfiguration.getUtdidFromSp();
        if (isValidUtdid(utdidFromSp)) {
            int typeFromSp = this.mPersistentConfiguration.getTypeFromSp();
            if (typeFromSp == 0) {
                mType = 1;
            } else {
                mType = typeFromSp;
            }
            UtdidLogger.m78449d(TAG, "get utdid from sp. type", Integer.valueOf(mType));
            startSyncThread(new SyncUtdidRunnable() { // from class: com.ta.utdid2.device.UTUtdid.3
                @Override // com.ta.utdid2.device.UTUtdid.SyncUtdidRunnable
                public void syncUtdid() throws Throwable {
                    UTUtdid.this.saveUtdidToNewSettings(utdidFromSp);
                    String utdidFromMySp = UTUtdid.this.mPersistentConfiguration.getUtdidFromMySp();
                    if (!UTUtdid.isValidUtdid(utdidFromMySp) && UTUtdid.this.mPersistentConfiguration.copySPToMySP()) {
                        utdidFromMySp = utdidFromSp;
                    }
                    String utdidDir = UTUtdid.this.readUtdidDir();
                    if (UTUtdid.isValidUtdid(utdidFromMySp) && !utdidFromMySp.equals(utdidDir)) {
                        UTUtdid.this.writeUtdidDir(utdidFromMySp);
                    }
                    if (UTUtdid.isValidUtdid(EcdidUtils.readUtdidFromEcdid())) {
                        EcdidUtils.sendMessage2();
                    } else {
                        EcdidUtils.writeEcdidUtdidFile(utdidFromSp);
                    }
                }
            });
            return utdidFromSp;
        }
        final String utdidFromMySp = this.mPersistentConfiguration.getUtdidFromMySp();
        if (isValidUtdid(utdidFromMySp)) {
            mType = 3;
            UtdidLogger.m78449d(TAG, "utdid type", 3);
            this.mPersistentConfiguration.copyMySPToSP(mType);
            startSyncThread(new SyncUtdidRunnable() { // from class: com.ta.utdid2.device.UTUtdid.4
                @Override // com.ta.utdid2.device.UTUtdid.SyncUtdidRunnable
                public void syncUtdid() throws Throwable {
                    UTUtdid.this.saveUtdidToNewSettings(utdidFromMySp);
                    String utdidDir = UTUtdid.this.readUtdidDir();
                    if (UTUtdid.isValidUtdid(utdidFromMySp) && !utdidFromMySp.equals(utdidDir)) {
                        UTUtdid.this.writeUtdidDir(utdidFromMySp);
                    }
                    if (UTUtdid.isValidUtdid(EcdidUtils.readUtdidFromEcdid())) {
                        EcdidUtils.sendMessage2();
                    } else {
                        EcdidUtils.writeEcdidUtdidFile(utdidFromMySp);
                    }
                }
            });
            return utdidFromMySp;
        }
        final String utdidDir = readUtdidDir();
        if (isValidUtdid(utdidDir)) {
            mType = 4;
            UtdidLogger.m78449d(TAG, "utdid type", 4);
            this.mPersistentConfiguration.writeUtdidToSp(utdidDir, mType);
            startSyncThread(new SyncUtdidRunnable() { // from class: com.ta.utdid2.device.UTUtdid.5
                @Override // com.ta.utdid2.device.UTUtdid.SyncUtdidRunnable
                public void syncUtdid() {
                    UTUtdid.this.saveUtdidToNewSettings(utdidDir);
                    UTUtdid.this.mPersistentConfiguration.copySPToMySP();
                    if (UTUtdid.isValidUtdid(EcdidUtils.readUtdidFromEcdid())) {
                        EcdidUtils.sendMessage2();
                    } else {
                        EcdidUtils.writeEcdidUtdidFile(utdidDir);
                    }
                }
            });
            return utdidDir;
        }
        final String utdidFromEcdid = EcdidUtils.readUtdidFromEcdid();
        if (isValidUtdid(utdidFromEcdid)) {
            mType = 5;
            UtdidLogger.m78449d(TAG, "utdid type", 5);
            this.mPersistentConfiguration.writeUtdidToSp(utdidFromEcdid, mType);
            startSyncThread(new SyncUtdidRunnable() { // from class: com.ta.utdid2.device.UTUtdid.6
                @Override // com.ta.utdid2.device.UTUtdid.SyncUtdidRunnable
                public void syncUtdid() throws Throwable {
                    UTUtdid.this.saveUtdidToNewSettings(utdidFromEcdid);
                    UTUtdid.this.mPersistentConfiguration.copySPToMySP();
                    UTUtdid.this.writeUtdidDir(utdidFromEcdid);
                    EcdidUtils.sendMessage2();
                }
            });
            return utdidFromEcdid;
        }
        UtdidLogger.m78449d(TAG, "read utdid is null");
        Log.d(TAG, "read utdid is null");
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void saveUtdidToNewSettings(String str) {
        if (!PhoneInfoUtils.isPrivacyMode() && isValidUtdid(str)) {
            try {
                Settings.System.putString(this.mContext.getContentResolver(), UM_SETTINGS_STORAGE_NEW, str);
            } catch (Exception unused) {
            }
        }
    }

    private String getUtdidFromNewSettings() {
        if (PhoneInfoUtils.isPrivacyMode()) {
            return "";
        }
        try {
            return Settings.System.getString(this.mContext.getContentResolver(), UM_SETTINGS_STORAGE_NEW);
        } catch (Exception unused) {
            return "";
        }
    }

    private String getUtdidFromOldSettings() {
        String string;
        if (PhoneInfoUtils.isPrivacyMode()) {
            return "";
        }
        try {
            string = Settings.System.getString(this.mContext.getContentResolver(), UM_SETTINGS_STORAGE_OLD);
        } catch (Exception unused) {
            string = null;
        }
        try {
            if (!StringUtils.isEmpty(string)) {
                UTUtdidHelper2 uTUtdidHelper2 = new UTUtdidHelper2();
                String strDePackWithBase64 = uTUtdidHelper2.dePackWithBase64(string);
                if (isValidUtdid(strDePackWithBase64)) {
                    UtdidLogger.m78449d(TAG, "OldSettings_1", strDePackWithBase64);
                    saveUtdidToNewSettings(strDePackWithBase64);
                    return strDePackWithBase64;
                }
                String strDePack = uTUtdidHelper2.dePack(string);
                if (isValidUtdid(strDePack)) {
                    UtdidLogger.m78449d(TAG, "OldSettings_2", strDePack);
                    saveUtdidToNewSettings(strDePack);
                    return strDePack;
                }
                String strDePack2 = new UTUtdidHelper().dePack(string);
                if (isValidUtdid(strDePack2)) {
                    UtdidLogger.m78449d(TAG, "OldSettings_3", strDePack2);
                    saveUtdidToNewSettings(strDePack2);
                    return strDePack2;
                }
            }
        } catch (Throwable th) {
            UtdidLogger.m78452se(TAG, th, new Object[0]);
        }
        return "";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void writeUtdidDir(String str) throws Throwable {
        byte[] bArrDecode;
        StringBuilder sb;
        int i;
        UtdidLogger.m78449d(TAG, "writeUtdidDir", str);
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (isValidUtdid(str) && (bArrDecode = Base64.decode(str, 2)) != null && bArrDecode.length == 18) {
            String str2 = Environment.getExternalStorageDirectory().getAbsolutePath() + File.separator + S_UTDID_DIR;
            boolean z = false;
            try {
                UtdidLogger.m78453se(TAG, "delete baseDir", str2);
                FileUtils.delete(str2);
                UtdidLogger.m78453se(TAG, "delete baseDir success");
                try {
                    sb = new StringBuilder();
                } catch (Exception e) {
                    UtdidLogger.m78452se(TAG, e, new Object[0]);
                }
                for (i = 0; i < 18; i++) {
                    sb.delete(0, sb.length());
                    sb.append(str2);
                    sb.append(File.separator);
                    sb.append(C13009t.f54748i);
                    sb.append(i);
                    byte b = bArrDecode[i];
                    for (int i2 = 0; i2 < 8; i2++) {
                        sb.append(File.separator);
                        sb.append((int) ((byte) (((byte) (b >> (7 - i2))) & 1)));
                    }
                    String string = sb.toString();
                    UtdidLogger.m78451sd(TAG, "mk dir", string);
                    if (!mkUtdidDir(string)) {
                        UtdidLogger.m78449d(TAG, "writeUtdidDir success", Boolean.FALSE);
                        return;
                    }
                    String strValueOf = String.valueOf((int) b);
                    UtdidLogger.m78451sd(TAG, "writeUtdidDir content", strValueOf);
                    FileUtils.saveFile(string + "/success", strValueOf);
                    UtdidLogger.m78449d(TAG, "writeUtdidDir success", Boolean.valueOf(z), "cost", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
                }
                z = true;
                UtdidLogger.m78449d(TAG, "writeUtdidDir success", Boolean.valueOf(z), "cost", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
            } catch (Throwable th) {
                UtdidLogger.m78453se(TAG, "delete baseDir fail");
                UtdidLogger.m78452se(TAG, th, new Object[0]);
            }
        }
    }

    private static boolean mkUtdidDir(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        File file = new File(str);
        if (!file.exists()) {
            boolean zMkdirs = file.mkdirs();
            UtdidLogger.m78451sd(TAG, "mkUtdidDir path", str, "mkdirs success", Boolean.valueOf(zMkdirs));
            return zMkdirs;
        }
        UtdidLogger.m78451sd(TAG, "path is exits", str);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String readUtdidDir() {
        UtdidLogger.m78449d(TAG, "readUtdidDir");
        long jCurrentTimeMillis = System.currentTimeMillis();
        byte[] bArr = new byte[18];
        StringBuilder sb = new StringBuilder();
        sb.append(Environment.getExternalStorageDirectory().getAbsolutePath());
        String str = File.separator;
        sb.append(str);
        sb.append(S_UTDID_DIR);
        sb.append(str);
        sb.append(C13009t.f54748i);
        String string = sb.toString();
        for (int i = 0; i < 18; i++) {
            String str2 = string + i;
            UtdidLogger.m78451sd(TAG, "uDir", str2);
            if (!FileUtils.checkFileExistOnly(str2)) {
                UtdidLogger.m78451sd(TAG, "checkFileExistOnly", Boolean.FALSE);
                return null;
            }
            byte utdidSubDir = readUtdidSubDir(str2);
            bArr[i] = utdidSubDir;
            UtdidLogger.m78451sd(TAG, "readUtdidDir", Byte.valueOf(utdidSubDir), "mInvalidUtdidDir", Boolean.valueOf(this.mInvalidUtdidDir));
            if (this.mInvalidUtdidDir) {
                return null;
            }
        }
        String strEncodeToString = Base64.encodeToString(bArr, 2);
        UtdidLogger.m78449d(TAG, "readUtdidDir", strEncodeToString, "cost", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
        return strEncodeToString;
    }

    private byte readUtdidSubDir(String str) {
        int i;
        StringBuilder sb = new StringBuilder(str);
        byte b = 0;
        for (int i2 = 0; i2 < 8; i2++) {
            sb.append(File.separator);
            sb.append("1");
            if (FileUtils.checkFileExistOnly(sb.toString())) {
                i = (b << 1) | 1;
            } else {
                int length = sb.length();
                sb.replace(length - 1, length, "0");
                i = b << 1;
            }
            b = (byte) i;
        }
        String string = sb.toString();
        UtdidLogger.m78451sd(TAG, "readUtdidDir", string);
        if (FileUtils.checkFileExistOnly(string)) {
            UtdidLogger.m78451sd(TAG, "readUtdidDir b", Byte.valueOf(b));
            return b;
        }
        UtdidLogger.m78451sd(TAG, "readUtdidDir false");
        this.mInvalidUtdidDir = true;
        return (byte) 0;
    }

    public static boolean isValidUtdid(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        if (str.endsWith("\n")) {
            str = str.substring(0, str.length() - 1);
        }
        if (24 == str.length()) {
            return !mPattern.matcher(str).find();
        }
        return false;
    }

    private byte[] generateUtdid() throws Exception {
        String str;
        UtdidLogger.m78449d(TAG, "generateUtdid");
        Log.d(TAG, "generateUtdid");
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        int iCurrentTimeMillis = (int) (System.currentTimeMillis() / 1000);
        int iNextInt = new Random().nextInt();
        byte[] bytes = IntUtils.getBytes(iCurrentTimeMillis);
        byte[] bytes2 = IntUtils.getBytes(iNextInt);
        byteArrayOutputStream.write(bytes, 0, 4);
        byteArrayOutputStream.write(bytes2, 0, 4);
        byteArrayOutputStream.write(3);
        byteArrayOutputStream.write(0);
        try {
            str = mExtendFactor + PhoneInfoUtils.getImei(this.mContext);
        } catch (Exception unused) {
            str = mExtendFactor + new Random().nextInt();
        }
        byteArrayOutputStream.write(IntUtils.getBytes(StringUtils.hashCode(str)), 0, 4);
        byteArrayOutputStream.write(IntUtils.getBytes(StringUtils.hashCode(calcHmac(byteArrayOutputStream.toByteArray()))));
        return byteArrayOutputStream.toByteArray();
    }

    private static String calcHmac(byte[] bArr) throws Exception {
        byte[] bArr2 = {69, 114, 116, -33, 125, -54, -31, 86, -11, 11, -78, -96, -17, -99, InterfaceC5106c.f17081b, 23, -95, -126, -82, -64, 113, 116, -16, -103, DXNanoExpressionOPCode.OP_LOAD, -30, 9, -39, 33, -80, -68, -78, -117, 53, 30, -122, InterfaceC5106c.f17081b, -104, 74, -49, 106, 85, -38, -93};
        Mac mac = Mac.getInstance("HmacSHA1");
        mac.init(new SecretKeySpec(RC4.rc4(bArr2), mac.getAlgorithm()));
        return Base64.encodeToString(mac.doFinal(bArr), 2);
    }

    public static void startSyncThread(final SyncUtdidRunnable syncUtdidRunnable) {
        new Thread("UtdidSyncThread") { // from class: com.ta.utdid2.device.UTUtdid.7
            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                try {
                    UtdidLogger.m78449d("startSyncThread", new Object[0]);
                    if (MutiProcessLock.trylockSyncUtdid()) {
                        syncUtdidRunnable.syncUtdid();
                    } else {
                        MutiProcessLock.releaseSyncUtdid();
                        return;
                    }
                } catch (Throwable unused) {
                }
                MutiProcessLock.releaseSyncUtdid();
            }
        }.start();
    }
}
