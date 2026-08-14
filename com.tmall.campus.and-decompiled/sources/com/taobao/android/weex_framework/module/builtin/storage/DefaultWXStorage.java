package com.taobao.android.weex_framework.module.builtin.storage;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteFullException;
import android.database.sqlite.SQLiteStatement;
import android.os.AsyncTask;
import androidx.annotation.Nullable;
import com.taobao.android.weex.WeexEngineConfig;
import com.taobao.android.weex_framework.module.builtin.storage.IMUSStorageAdapter;
import com.taobao.android.weex_framework.util.MUSLog;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes6.dex */
public class DefaultWXStorage implements IMUSStorageAdapter {
    private MUSSQLiteOpenHelper mDatabaseSupplier = new MUSSQLiteOpenHelper(WeexEngineConfig.getApplication());

    private void execute(@Nullable Runnable runnable) {
        AsyncTask.SERIAL_EXECUTOR.execute(runnable);
    }

    public DefaultWXStorage(Context context) {
    }

    public DefaultWXStorage() {
    }

    public class MUSSyncResult {
        public String value;

        public MUSSyncResult() {
        }
    }

    @Override // com.taobao.android.weex_framework.module.builtin.storage.IMUSStorageAdapter
    public String getItem(final String str) {
        final MUSSyncResult mUSSyncResult = new MUSSyncResult();
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        execute(new Runnable() { // from class: com.taobao.android.weex_framework.module.builtin.storage.DefaultWXStorage.1
            @Override // java.lang.Runnable
            public void run() {
                mUSSyncResult.value = DefaultWXStorage.this.performGetItem(str);
                countDownLatch.countDown();
            }
        });
        try {
            countDownLatch.await(1L, TimeUnit.SECONDS);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        return mUSSyncResult.value;
    }

    @Override // com.taobao.android.weex_framework.module.builtin.storage.IMUSStorageAdapter
    public void setItem(final String str, final String str2, final IMUSStorageAdapter.OnResultReceivedListener onResultReceivedListener) {
        execute(new Runnable() { // from class: com.taobao.android.weex_framework.module.builtin.storage.DefaultWXStorage.2
            @Override // java.lang.Runnable
            public void run() {
                Map<String, Object> itemResult = StorageResultHandler.setItemResult(DefaultWXStorage.this.performSetItem(str, str2, false, true));
                IMUSStorageAdapter.OnResultReceivedListener onResultReceivedListener2 = onResultReceivedListener;
                if (onResultReceivedListener2 == null) {
                    return;
                }
                onResultReceivedListener2.onReceived(itemResult);
            }
        });
    }

    @Override // com.taobao.android.weex_framework.module.builtin.storage.IMUSStorageAdapter
    public void getItem(final String str, final IMUSStorageAdapter.OnResultReceivedListener onResultReceivedListener) {
        execute(new Runnable() { // from class: com.taobao.android.weex_framework.module.builtin.storage.DefaultWXStorage.3
            @Override // java.lang.Runnable
            public void run() {
                Map<String, Object> itemResult = StorageResultHandler.getItemResult(DefaultWXStorage.this.performGetItem(str));
                IMUSStorageAdapter.OnResultReceivedListener onResultReceivedListener2 = onResultReceivedListener;
                if (onResultReceivedListener2 == null) {
                    return;
                }
                onResultReceivedListener2.onReceived(itemResult);
            }
        });
    }

    @Override // com.taobao.android.weex_framework.module.builtin.storage.IMUSStorageAdapter
    public void getItems(final String str, final IMUSStorageAdapter.OnResultReceivedListener onResultReceivedListener) {
        execute(new Runnable() { // from class: com.taobao.android.weex_framework.module.builtin.storage.DefaultWXStorage.4
            @Override // java.lang.Runnable
            public void run() {
                IMUSStorageAdapter.OnResultReceivedListener onResultReceivedListener2 = onResultReceivedListener;
                if (onResultReceivedListener2 == null) {
                    return;
                }
                onResultReceivedListener2.onReceived(DefaultWXStorage.this.performGetItems(str));
            }
        });
    }

    @Override // com.taobao.android.weex_framework.module.builtin.storage.IMUSStorageAdapter
    public void removeItem(final String str, final IMUSStorageAdapter.OnResultReceivedListener onResultReceivedListener) {
        execute(new Runnable() { // from class: com.taobao.android.weex_framework.module.builtin.storage.DefaultWXStorage.5
            @Override // java.lang.Runnable
            public void run() {
                Map<String, Object> mapRemoveItemResult = StorageResultHandler.removeItemResult(DefaultWXStorage.this.performRemoveItem(str));
                IMUSStorageAdapter.OnResultReceivedListener onResultReceivedListener2 = onResultReceivedListener;
                if (onResultReceivedListener2 == null) {
                    return;
                }
                onResultReceivedListener2.onReceived(mapRemoveItemResult);
            }
        });
    }

    @Override // com.taobao.android.weex_framework.module.builtin.storage.IMUSStorageAdapter
    public void length(final IMUSStorageAdapter.OnResultReceivedListener onResultReceivedListener) {
        execute(new Runnable() { // from class: com.taobao.android.weex_framework.module.builtin.storage.DefaultWXStorage.6
            @Override // java.lang.Runnable
            public void run() {
                Map<String, Object> lengthResult = StorageResultHandler.getLengthResult(DefaultWXStorage.this.performGetLength());
                IMUSStorageAdapter.OnResultReceivedListener onResultReceivedListener2 = onResultReceivedListener;
                if (onResultReceivedListener2 == null) {
                    return;
                }
                onResultReceivedListener2.onReceived(lengthResult);
            }
        });
    }

    @Override // com.taobao.android.weex_framework.module.builtin.storage.IMUSStorageAdapter
    public void getAllKeys(final IMUSStorageAdapter.OnResultReceivedListener onResultReceivedListener) {
        execute(new Runnable() { // from class: com.taobao.android.weex_framework.module.builtin.storage.DefaultWXStorage.7
            @Override // java.lang.Runnable
            public void run() {
                Map<String, Object> allkeysResult = StorageResultHandler.getAllkeysResult(DefaultWXStorage.this.performGetAllKeys());
                IMUSStorageAdapter.OnResultReceivedListener onResultReceivedListener2 = onResultReceivedListener;
                if (onResultReceivedListener2 == null) {
                    return;
                }
                onResultReceivedListener2.onReceived(allkeysResult);
            }
        });
    }

    @Override // com.taobao.android.weex_framework.module.builtin.storage.IMUSStorageAdapter
    public void setItemPersistent(final String str, final String str2, final IMUSStorageAdapter.OnResultReceivedListener onResultReceivedListener) {
        execute(new Runnable() { // from class: com.taobao.android.weex_framework.module.builtin.storage.DefaultWXStorage.8
            @Override // java.lang.Runnable
            public void run() {
                Map<String, Object> itemResult = StorageResultHandler.setItemResult(DefaultWXStorage.this.performSetItem(str, str2, true, true));
                IMUSStorageAdapter.OnResultReceivedListener onResultReceivedListener2 = onResultReceivedListener;
                if (onResultReceivedListener2 == null) {
                    return;
                }
                onResultReceivedListener2.onReceived(itemResult);
            }
        });
    }

    @Override // com.taobao.android.weex_framework.module.builtin.storage.IMUSStorageAdapter
    public void close() {
        execute(new Runnable() { // from class: com.taobao.android.weex_framework.module.builtin.storage.DefaultWXStorage.9
            @Override // java.lang.Runnable
            public void run() {
                try {
                    DefaultWXStorage.this.mDatabaseSupplier.closeDatabase();
                } catch (Exception e) {
                    MUSLog.m78525e("mus_storage", e.getMessage());
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean performSetItem(String str, String str2, boolean z, boolean z2) {
        SQLiteDatabase database = this.mDatabaseSupplier.getDatabase();
        if (database == null) {
            return false;
        }
        MUSLog.m78521d("mus_storage", "set k-v to storage(key:" + str + ",value:" + str2 + ",isPersistent:" + z + ",allowRetry:" + z2 + ")");
        String str3 = MUSSQLiteOpenHelper.sDateFormatter.format(new Date());
        SQLiteStatement sQLiteStatementCompileStatement = null;
        try {
            try {
                sQLiteStatementCompileStatement = database.compileStatement("INSERT OR REPLACE INTO default_wx_storage VALUES (?,?,?,?);");
                sQLiteStatementCompileStatement.clearBindings();
                sQLiteStatementCompileStatement.bindString(1, str);
                sQLiteStatementCompileStatement.bindString(2, str2);
                sQLiteStatementCompileStatement.bindString(3, str3);
                sQLiteStatementCompileStatement.bindLong(4, z ? 1L : 0L);
                sQLiteStatementCompileStatement.execute();
                sQLiteStatementCompileStatement.close();
                return true;
            } catch (Exception e) {
                MUSLog.m78525e("mus_storage", "DefaultWXStorage occurred an exception when execute setItem :" + e.getMessage());
                if (!(e instanceof SQLiteFullException) || !z2 || !trimToSize()) {
                    if (sQLiteStatementCompileStatement != null) {
                        sQLiteStatementCompileStatement.close();
                    }
                    return false;
                }
                MUSLog.m78521d("mus_storage", "retry set k-v to storage(key:" + str + ",value:" + str2 + ")");
                boolean zPerformSetItem = performSetItem(str, str2, z, false);
                if (sQLiteStatementCompileStatement != null) {
                    sQLiteStatementCompileStatement.close();
                }
                return zPerformSetItem;
            }
        } catch (Throwable th) {
            if (sQLiteStatementCompileStatement != null) {
                sQLiteStatementCompileStatement.close();
            }
            throw th;
        }
    }

    private boolean trimToSize() {
        int i;
        SQLiteDatabase database = this.mDatabaseSupplier.getDatabase();
        if (database == null) {
            return false;
        }
        ArrayList arrayList = new ArrayList();
        Cursor cursorQuery = database.query("default_wx_storage", new String[]{"key", "persistent"}, null, null, null, null, "timestamp ASC");
        try {
            try {
                int count = cursorQuery.getCount() / 10;
                i = 0;
                while (cursorQuery.moveToNext()) {
                    try {
                        String string = cursorQuery.getString(cursorQuery.getColumnIndex("key"));
                        if (cursorQuery.getInt(cursorQuery.getColumnIndex("persistent")) != 1 && string != null) {
                            i++;
                            arrayList.add(string);
                            if (i == count) {
                                break;
                            }
                        }
                    } catch (Exception e) {
                        e = e;
                        MUSLog.m78525e("mus_storage", "DefaultWXStorage occurred an exception when execute trimToSize:" + e.getMessage());
                    }
                }
            } finally {
                cursorQuery.close();
            }
        } catch (Exception e2) {
            e = e2;
            i = 0;
        }
        if (i <= 0) {
            return false;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            performRemoveItem((String) it.next());
        }
        MUSLog.m78525e("mus_storage", "remove " + i + " items by lru");
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String performGetItem(String str) {
        SQLiteDatabase database = this.mDatabaseSupplier.getDatabase();
        if (database == null) {
            return null;
        }
        Cursor cursorQuery = database.query("default_wx_storage", new String[]{"value"}, "key=?", new String[]{str}, null, null, null);
        try {
            try {
                if (!cursorQuery.moveToNext()) {
                    cursorQuery.close();
                    return null;
                }
                ContentValues contentValues = new ContentValues();
                contentValues.put("timestamp", MUSSQLiteOpenHelper.sDateFormatter.format(new Date()));
                int iUpdate = this.mDatabaseSupplier.getDatabase().update("default_wx_storage", contentValues, "key= ?", new String[]{str});
                StringBuilder sb = new StringBuilder();
                sb.append("update timestamp ");
                sb.append(iUpdate == 1 ? "success" : "failed");
                sb.append(" for operation [getItem(key = ");
                sb.append(str);
                sb.append(")]");
                MUSLog.m78521d("mus_storage", sb.toString());
                String string = cursorQuery.getString(cursorQuery.getColumnIndex("value"));
                cursorQuery.close();
                return string;
            } catch (Exception e) {
                MUSLog.m78525e("mus_storage", "DefaultWXStorage occurred an exception when execute getItem:" + e.getMessage());
                cursorQuery.close();
                return null;
            }
        } catch (Throwable th) {
            cursorQuery.close();
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Map<String, Object> performGetItems(String str) {
        SQLiteDatabase database = this.mDatabaseSupplier.getDatabase();
        if (database == null) {
            return null;
        }
        HashMap map = new HashMap();
        Cursor cursorQuery = database.query("default_wx_storage", new String[]{"key", "value"}, "key like ?", new String[]{str + "%"}, null, null, null);
        while (cursorQuery.moveToNext()) {
            try {
                map.put(cursorQuery.getString(cursorQuery.getColumnIndex("key")), cursorQuery.getString(cursorQuery.getColumnIndex("value")));
            } catch (Exception e) {
                MUSLog.m78525e("mus_storage", "DefaultWXStorage occurred an exception when execute getAllKeys:" + e.getMessage());
                return map;
            } finally {
                cursorQuery.close();
            }
        }
        return map;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean performRemoveItem(String str) {
        SQLiteDatabase database = this.mDatabaseSupplier.getDatabase();
        if (database == null) {
            return false;
        }
        try {
            return database.delete("default_wx_storage", "key=?", new String[]{str}) == 1;
        } catch (Exception e) {
            MUSLog.m78525e("mus_storage", "DefaultWXStorage occurred an exception when execute removeItem:" + e.getMessage());
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public long performGetLength() {
        SQLiteDatabase database = this.mDatabaseSupplier.getDatabase();
        if (database == null) {
            return 0L;
        }
        SQLiteStatement sQLiteStatementCompileStatement = null;
        try {
            try {
                sQLiteStatementCompileStatement = database.compileStatement("SELECT count(key) FROM default_wx_storage");
                long jSimpleQueryForLong = sQLiteStatementCompileStatement.simpleQueryForLong();
                sQLiteStatementCompileStatement.close();
                return jSimpleQueryForLong;
            } catch (Exception e) {
                MUSLog.m78525e("mus_storage", "DefaultWXStorage occurred an exception when execute getLength:" + e.getMessage());
                if (sQLiteStatementCompileStatement != null) {
                    sQLiteStatementCompileStatement.close();
                }
                return 0L;
            }
        } catch (Throwable th) {
            if (sQLiteStatementCompileStatement != null) {
                sQLiteStatementCompileStatement.close();
            }
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public List<String> performGetAllKeys() {
        SQLiteDatabase database = this.mDatabaseSupplier.getDatabase();
        if (database == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Cursor cursorQuery = database.query("default_wx_storage", new String[]{"key"}, null, null, null, null, null);
        while (cursorQuery.moveToNext()) {
            try {
                arrayList.add(cursorQuery.getString(cursorQuery.getColumnIndex("key")));
            } catch (Exception e) {
                MUSLog.m78525e("mus_storage", "DefaultWXStorage occurred an exception when execute getAllKeys:" + e.getMessage());
                return arrayList;
            } finally {
                cursorQuery.close();
            }
        }
        return arrayList;
    }
}
