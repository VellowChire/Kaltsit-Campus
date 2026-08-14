package com.taobao.accs.asp;

import android.content.Context;
import android.content.SharedPreferences;
import com.taobao.accs.asp.BaseSharedPreferences;
import com.taobao.accs.asp.StatMonitor;
import com.taobao.accs.utl.ALog;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.channels.FileLock;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
final class CoreSharedPreferences extends BaseSharedPreferences {
    private static final String TAG = "CoreSharedPreferences";
    private SharedPreferences.Editor sysEditor;

    public CoreSharedPreferences(Context context, String str, SharedPreferences sharedPreferences) {
        super(context, str, sharedPreferences, 0);
    }

    @Override // com.taobao.accs.asp.BaseSharedPreferences
    public void loadFromSP() {
        if (this.mLoaded) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        for (Map.Entry<String, ?> entry : this.mSystemSP.getAll().entrySet()) {
            this.mMap.put(entry.getKey(), new BaseSharedPreferences.MemoryObject(entry.getValue()));
        }
        this.mLoaded = true;
        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
        ALog.m78457i(TAG, "loadFromSP", "cost", Long.valueOf(jCurrentTimeMillis2));
        StatMonitor.Performance performance = new StatMonitor.Performance(this.mName, 1);
        performance.costTime = jCurrentTimeMillis2;
        performance.result = 1;
        performance.commit();
    }

    @Override // com.taobao.accs.asp.BaseSharedPreferences
    public BaseSharedPreferences.BaseEditor customEdit() {
        return new CoreEditor();
    }

    public final class CoreEditor extends BaseSharedPreferences.BaseEditor {
        public CoreEditor() {
            super();
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r3v17 */
        /* JADX WARN: Type inference failed for: r3v18 */
        /* JADX WARN: Type inference failed for: r3v19 */
        /* JADX WARN: Type inference failed for: r3v7 */
        /* JADX WARN: Type inference failed for: r3v8, types: [int] */
        @Override // com.taobao.accs.asp.BaseSharedPreferences.BaseEditor
        public void commitToDisk(BaseSharedPreferences.MemoryCommitResult memoryCommitResult) {
            ?? r3;
            ModifiedRecord modifiedRecord = memoryCommitResult.modifiedRecord;
            if (modifiedRecord == null) {
                return;
            }
            PrefsIPCChannel.getInstance().dataUpdateEvent(modifiedRecord);
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (CoreSharedPreferences.this.sysEditor == null) {
                CoreSharedPreferences coreSharedPreferences = CoreSharedPreferences.this;
                coreSharedPreferences.sysEditor = coreSharedPreferences.mSystemSP.edit();
            }
            if (modifiedRecord.isClear) {
                CoreSharedPreferences.this.sysEditor.clear();
            }
            for (String str : modifiedRecord.modified.keySet()) {
                Object obj = modifiedRecord.modified.get(str);
                if (obj == null) {
                    CoreSharedPreferences.this.sysEditor.remove(str);
                } else if (obj instanceof String) {
                    String str2 = (String) obj;
                    if (str2.length() >= 5120) {
                        StatMonitor.SizeAlarm sizeAlarm = new StatMonitor.SizeAlarm(CoreSharedPreferences.this.mName);
                        sizeAlarm.key = str;
                        sizeAlarm.keySize = str.length();
                        sizeAlarm.value = str2;
                        sizeAlarm.valueSize = str2.length();
                        sizeAlarm.commit();
                    }
                    CoreSharedPreferences.this.sysEditor.putString(str, str2);
                } else if (obj instanceof Integer) {
                    CoreSharedPreferences.this.sysEditor.putInt(str, ((Integer) obj).intValue());
                } else if (obj instanceof Long) {
                    CoreSharedPreferences.this.sysEditor.putLong(str, ((Long) obj).longValue());
                } else if (obj instanceof Boolean) {
                    CoreSharedPreferences.this.sysEditor.putBoolean(str, ((Boolean) obj).booleanValue());
                } else if (obj instanceof ArrayList) {
                    CoreSharedPreferences.this.sysEditor.putStringSet(str, new HashSet((ArrayList) obj));
                } else if (obj instanceof Float) {
                    CoreSharedPreferences.this.sysEditor.putFloat(str, ((Float) obj).floatValue());
                }
            }
            FileLock fileLockLock = null;
            try {
                try {
                    fileLockLock = new RandomAccessFile(CoreSharedPreferences.this.mLockFile, "rw").getChannel().lock();
                    boolean zCommit = CoreSharedPreferences.this.sysEditor.commit();
                    r3 = zCommit;
                    if (fileLockLock != null) {
                        try {
                            fileLockLock.release();
                            r3 = zCommit;
                        } catch (IOException e) {
                            e.printStackTrace();
                            r3 = zCommit;
                        }
                    }
                } catch (IOException e2) {
                    ALog.m78455e(CoreSharedPreferences.TAG, "[commitToDisk]error.", e2, new Object[0]);
                    if (fileLockLock != null) {
                        try {
                            fileLockLock.release();
                        } catch (IOException e3) {
                            e3.printStackTrace();
                        }
                    }
                    r3 = 0;
                }
                long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                ALog.m78457i(CoreSharedPreferences.TAG, "commitToDisk", "cost", Long.valueOf(jCurrentTimeMillis2));
                StatMonitor.Performance performance = new StatMonitor.Performance(CoreSharedPreferences.this.mName, 2);
                performance.costTime = jCurrentTimeMillis2;
                performance.result = r3;
                performance.commit();
            } catch (Throwable th) {
                if (fileLockLock != null) {
                    try {
                        fileLockLock.release();
                    } catch (IOException e4) {
                        e4.printStackTrace();
                    }
                }
                throw th;
            }
        }
    }
}
