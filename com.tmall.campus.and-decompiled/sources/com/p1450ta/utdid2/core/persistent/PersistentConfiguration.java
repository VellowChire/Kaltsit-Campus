package com.p1450ta.utdid2.core.persistent;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Environment;
import com.p1450ta.audid.utils.UtdidLogger;
import com.p1450ta.utdid2.android.utils.StringUtils;
import com.p1450ta.utdid2.core.persistent.MySharedPreferences;
import java.io.File;

/* JADX INFO: loaded from: classes6.dex */
public class PersistentConfiguration {
    private static final String KEY_TIMESTAMP2 = "t2";
    private static final String KEY_TYPE = "type";
    private static final String KEY_UTDID2 = "UTDID2";
    private static final String TAG = "PersistentConfiguration";
    private MySharedPreferences mMySp;
    private SharedPreferences mSp;

    public PersistentConfiguration(Context context, String str, String str2) {
        String externalStorageState = null;
        this.mSp = null;
        this.mMySp = null;
        if (context == null) {
            return;
        }
        this.mSp = context.getSharedPreferences(str2, 0);
        try {
            externalStorageState = Environment.getExternalStorageState();
        } catch (Exception e) {
            UtdidLogger.m78450e(TAG, e, new Object[0]);
        }
        boolean z = !StringUtils.isEmpty(externalStorageState) && (externalStorageState.equals("mounted") || externalStorageState.equals("mounted_ro"));
        UtdidLogger.m78449d(TAG, "PersistentConfiguration canRead", Boolean.valueOf(z));
        if (!z || StringUtils.isEmpty(str)) {
            return;
        }
        try {
            TransactionXMLFile transactionXMLFile = getTransactionXMLFile(str);
            if (transactionXMLFile != null) {
                this.mMySp = transactionXMLFile.getMySharedPreferences(str2, 0);
            }
        } catch (Exception unused) {
        }
    }

    public String getUtdidFromSp() {
        SharedPreferences sharedPreferences = this.mSp;
        String string = sharedPreferences != null ? sharedPreferences.getString(KEY_UTDID2, "") : "";
        UtdidLogger.m78449d(TAG, "getUtdidFromSp utdid", string);
        return string;
    }

    public int getTypeFromSp() {
        SharedPreferences sharedPreferences = this.mSp;
        int i = sharedPreferences != null ? sharedPreferences.getInt("type", 0) : 0;
        UtdidLogger.m78449d(TAG, "getTypeFromSp type", Integer.valueOf(i));
        return i;
    }

    public String getUtdidFromMySp() {
        MySharedPreferences mySharedPreferences = this.mMySp;
        String string = mySharedPreferences != null ? mySharedPreferences.getString(KEY_UTDID2, "") : "";
        UtdidLogger.m78449d(TAG, "getUtdidFromMySp utdid", string);
        return string;
    }

    private TransactionXMLFile getTransactionXMLFile(String str) {
        File rootFolder = getRootFolder(str);
        if (rootFolder != null) {
            return new TransactionXMLFile(rootFolder.getAbsolutePath());
        }
        return null;
    }

    private File getRootFolder(String str) {
        File externalStorageDirectory = Environment.getExternalStorageDirectory();
        if (externalStorageDirectory == null) {
            return null;
        }
        File file = new File(String.format("%s%s%s", externalStorageDirectory.getAbsolutePath(), File.separator, str));
        if (!file.exists()) {
            file.mkdirs();
        }
        return file;
    }

    public void updateUtdidToSp(String str) {
        if (this.mSp != null) {
            UtdidLogger.m78449d(TAG, "updateUtdidToSp utdid", str);
            SharedPreferences.Editor editorEdit = this.mSp.edit();
            editorEdit.putString(KEY_UTDID2, str);
            if (this.mSp.getLong(KEY_TIMESTAMP2, 0L) == 0) {
                editorEdit.putLong(KEY_TIMESTAMP2, System.currentTimeMillis());
            }
            try {
                editorEdit.commit();
            } catch (Exception unused) {
            }
        }
    }

    public void writeUtdidToSp(String str, int i) {
        if (this.mSp != null) {
            UtdidLogger.m78449d(TAG, "writeUtdidToSp utdid", str);
            SharedPreferences.Editor editorEdit = this.mSp.edit();
            editorEdit.putString(KEY_UTDID2, str);
            editorEdit.putInt("type", i);
            if (this.mSp.getLong(KEY_TIMESTAMP2, 0L) == 0) {
                editorEdit.putLong(KEY_TIMESTAMP2, System.currentTimeMillis());
            }
            try {
                editorEdit.commit();
            } catch (Exception unused) {
            }
        }
    }

    public void writeUtdidToMySp(String str) {
        if (this.mMySp != null) {
            UtdidLogger.m78449d(TAG, "writeUtdidToMySp utdid", str);
            MySharedPreferences.MyEditor myEditorEdit = this.mMySp.edit();
            myEditorEdit.putString(KEY_UTDID2, str);
            if (this.mMySp.getLong(KEY_TIMESTAMP2, 0L) == 0) {
                myEditorEdit.putLong(KEY_TIMESTAMP2, System.currentTimeMillis());
            }
            try {
                myEditorEdit.commit();
            } catch (Exception unused) {
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x003e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean copySPToMySP() {
        boolean zCommit;
        if (this.mSp == null || this.mMySp == null) {
            zCommit = false;
        } else {
            UtdidLogger.m78449d(TAG, "copySPToMySP");
            MySharedPreferences.MyEditor myEditorEdit = this.mMySp.edit();
            if (myEditorEdit != null) {
                myEditorEdit.clear();
                myEditorEdit.putString(KEY_UTDID2, this.mSp.getString(KEY_UTDID2, ""));
                myEditorEdit.putLong(KEY_TIMESTAMP2, this.mSp.getLong(KEY_TIMESTAMP2, 0L));
                try {
                    zCommit = myEditorEdit.commit();
                } catch (Exception unused) {
                    zCommit = false;
                }
            }
        }
        UtdidLogger.m78449d(TAG, "copySPToMySP", Boolean.valueOf(zCommit));
        return zCommit;
    }

    public boolean copyMySPToSP(int i) {
        boolean zCommit;
        SharedPreferences sharedPreferences;
        SharedPreferences.Editor editorEdit;
        if (this.mMySp == null || (sharedPreferences = this.mSp) == null || (editorEdit = sharedPreferences.edit()) == null) {
            zCommit = false;
        } else {
            editorEdit.clear();
            editorEdit.putString(KEY_UTDID2, this.mMySp.getString(KEY_UTDID2, ""));
            editorEdit.putInt("type", i);
            editorEdit.putLong(KEY_TIMESTAMP2, this.mMySp.getLong(KEY_TIMESTAMP2, 0L));
            try {
                zCommit = editorEdit.commit();
            } catch (Exception unused) {
                zCommit = false;
            }
        }
        UtdidLogger.m78449d(TAG, "copyMySPToSP", Boolean.valueOf(zCommit));
        return zCommit;
    }
}
