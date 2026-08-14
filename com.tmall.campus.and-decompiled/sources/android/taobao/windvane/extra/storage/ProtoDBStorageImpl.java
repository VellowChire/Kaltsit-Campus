package android.taobao.windvane.extra.storage;

import com.taobao.android.protodb.Config;
import com.taobao.android.protodb.Key;
import com.taobao.android.protodb.LSDB;
import com.taobao.android.riverlogger.RVLLevel;
import com.taobao.android.riverlogger.RVLLog;

/* JADX INFO: loaded from: classes.dex */
public class ProtoDBStorageImpl implements IStorage {
    public final LSDB mLSDB;

    public ProtoDBStorageImpl(String str) {
        LSDB lsdbOpen;
        Config config = new Config();
        config.walSize = 2097152;
        try {
            lsdbOpen = LSDB.open(str, config);
        } catch (Exception e) {
            RVLLog.log(RVLLevel.Error, "WindVane/Storage", "open error: " + e.getMessage());
            lsdbOpen = null;
        }
        this.mLSDB = lsdbOpen;
    }

    @Override // android.taobao.windvane.extra.storage.IStorage
    public boolean write(String str, String str2) {
        LSDB lsdb = this.mLSDB;
        if (lsdb != null) {
            return lsdb.insertString(new Key(str), str2);
        }
        return false;
    }

    @Override // android.taobao.windvane.extra.storage.IStorage
    public String read(String str) {
        LSDB lsdb = this.mLSDB;
        if (lsdb != null) {
            return lsdb.getString(new Key(str));
        }
        return null;
    }

    @Override // android.taobao.windvane.extra.storage.IStorage
    public boolean remove(String str) {
        LSDB lsdb = this.mLSDB;
        if (lsdb != null) {
            return lsdb.delete(new Key(str));
        }
        return false;
    }
}
