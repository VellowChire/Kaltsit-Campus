package com.taobao.accs.asp;

import android.content.Context;
import android.content.SharedPreferences;
import com.taobao.accs.asp.BaseSharedPreferences;
import com.taobao.accs.asp.PrefsIPCChannel;
import com.taobao.accs.asp.StatMonitor;
import com.taobao.accs.utl.ALog;
import java.io.RandomAccessFile;
import java.nio.channels.FileLock;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
final class EdgeSharedPreferences extends BaseSharedPreferences implements OnDataUpdateListener {
    private static final String TAG = "EdgeSharedPreferences";

    public EdgeSharedPreferences(Context context, String str, SharedPreferences sharedPreferences) {
        super(context, str, sharedPreferences, 1);
        registerChannelListener();
    }

    public void registerChannelListener() {
        AThreadPool.submitWriteTask(new Runnable() { // from class: com.taobao.accs.asp.EdgeSharedPreferences.1
            @Override // java.lang.Runnable
            public void run() {
                EdgeSharedPreferences edgeSharedPreferences = EdgeSharedPreferences.this;
                PrefsIPCChannel.Client.registerDataListener(edgeSharedPreferences.mName, edgeSharedPreferences);
            }
        });
    }

    @Override // com.taobao.accs.asp.BaseSharedPreferences
    public void loadFromSP() {
        RandomAccessFile randomAccessFile;
        if (this.mLoaded) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        FileLock fileLockTryLock = null;
        try {
            randomAccessFile = new RandomAccessFile(this.mLockFile, "rw");
            int i = 0;
            while (fileLockTryLock == null && i < 10) {
                try {
                    fileLockTryLock = randomAccessFile.getChannel().tryLock();
                    if (fileLockTryLock == null) {
                        Thread.sleep(20L);
                        i++;
                    }
                } catch (Throwable unused) {
                }
            }
        } catch (Throwable unused2) {
            randomAccessFile = null;
        }
        for (Map.Entry<String, ?> entry : this.mSystemSP.getAll().entrySet()) {
            this.mMap.put(entry.getKey(), new BaseSharedPreferences.MemoryObject(entry.getValue()));
        }
        if (fileLockTryLock != null) {
            try {
                fileLockTryLock.release();
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        if (randomAccessFile != null) {
            try {
                randomAccessFile.close();
            } catch (Throwable th2) {
                ALog.m78455e(TAG, "randomAccessFile close err", th2, new Object[0]);
            }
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
        return new EdgeEditor();
    }

    @Override // com.taobao.accs.asp.OnDataUpdateListener
    public void onDataUpdate(ModifiedRecord modifiedRecord) {
        sync(modifiedRecord);
    }

    public final class EdgeEditor extends BaseSharedPreferences.BaseEditor {
        public EdgeEditor() {
            super();
        }

        @Override // com.taobao.accs.asp.BaseSharedPreferences.BaseEditor
        public void commitToDisk(BaseSharedPreferences.MemoryCommitResult memoryCommitResult) {
            ModifiedRecord modifiedRecord = memoryCommitResult.modifiedRecord;
            if (modifiedRecord == null) {
                return;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            PrefsIPCChannel.Client.commitToDisk(modifiedRecord);
            ALog.m78457i(EdgeSharedPreferences.TAG, "commitToDisk", "cost", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
        }
    }
}
