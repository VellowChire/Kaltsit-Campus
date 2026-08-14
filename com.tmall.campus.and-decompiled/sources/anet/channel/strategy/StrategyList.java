package anet.channel.strategy;

import android.os.Parcel;
import android.os.Parcelable;
import anet.channel.strategy.utils.SerialLruCache;
import anet.channel.util.ALog;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
class StrategyList implements Serializable, Parcelable {
    public static final Parcelable.Creator<StrategyList> CREATOR = new Parcelable.Creator<StrategyList>() { // from class: anet.channel.strategy.StrategyList.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public StrategyList createFromParcel(Parcel parcel) {
            return new StrategyList(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public StrategyList[] newArray(int i) {
            return new StrategyList[i];
        }
    };
    private static final String TAG = "awcn.StrategyList";
    private static final long serialVersionUID = -258058881561327174L;
    private boolean containsStaticIp;
    private Map<Integer, ConnHistoryItem> historyItemMap;
    private List<IPConnStrategy> ipStrategyList;
    protected transient boolean isChanged;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public StrategyList() {
        this.ipStrategyList = new ArrayList();
        this.historyItemMap = new SerialLruCache(40);
        this.containsStaticIp = false;
        this.isChanged = false;
    }

    public StrategyList(List<IPConnStrategy> list) {
        this.ipStrategyList = new ArrayList();
        this.historyItemMap = new SerialLruCache(40);
        this.containsStaticIp = false;
        this.isChanged = false;
        this.ipStrategyList = list;
    }

    public StrategyList(List<IPConnStrategy> list, Map<Integer, ConnHistoryItem> map, boolean z) {
        this.ipStrategyList = new ArrayList();
        new SerialLruCache(40);
        this.isChanged = false;
        this.ipStrategyList = list;
        this.historyItemMap = map;
        this.containsStaticIp = z;
    }

    public StrategyList(Parcel parcel) {
        this.ipStrategyList = new ArrayList();
        this.historyItemMap = new SerialLruCache(40);
        this.containsStaticIp = false;
        this.isChanged = false;
        int i = parcel.readInt();
        if (i == 1) {
            this.ipStrategyList = parcel.createTypedArrayList(IPConnStrategy.CREATOR);
            parcel.readMap(this.historyItemMap, ConnHistoryItem.class.getClassLoader());
            this.containsStaticIp = parcel.readInt() == 1;
        } else {
            throw new IllegalArgumentException("StrategyList Unsupported Parcelable version: " + i);
        }
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(1);
        parcel.writeList(this.ipStrategyList);
        parcel.writeMap(this.historyItemMap);
        parcel.writeInt(this.containsStaticIp ? 1 : 0);
    }

    public synchronized boolean clearStrategy() {
        ALog.m356e(TAG, "[channel process] clearStrategy", null, new Object[0]);
        this.isChanged = false;
        synchronized (this.ipStrategyList) {
            try {
                Iterator<IPConnStrategy> it = this.ipStrategyList.iterator();
                int i = 0;
                while (it.hasNext()) {
                    IPConnStrategy next = it.next();
                    ConnHistoryItem connHistoryItem = this.historyItemMap.get(Integer.valueOf(next.getUniqueId()));
                    if (connHistoryItem != null) {
                        if (connHistoryItem.isUsed() && (!connHistoryItem.isUsed() || connHistoryItem.isExpireStrategy())) {
                            this.historyItemMap.remove(Integer.valueOf(next.getUniqueId()));
                            it.remove();
                            this.isChanged = true;
                            ALog.m356e(TAG, "[channel process] clearIpStrategyList 2，remove ipStrategy=" + next.toString(), null, new Object[0]);
                        }
                        i++;
                        if (i > 2) {
                            this.historyItemMap.remove(Integer.valueOf(next.getUniqueId()));
                            it.remove();
                            this.isChanged = true;
                            ALog.m356e(TAG, "[channel process] clearIpStrategyList 1，remove ipStrategy=" + next.toString(), null, new Object[0]);
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return this.isChanged;
    }

    public synchronized void clearIpStrategyList(IPConnStrategy iPConnStrategy) {
        ALog.m356e(TAG, "[channel process] clearIpStrategyList", null, new Object[0]);
        if (iPConnStrategy == null) {
            return;
        }
        if (this.historyItemMap.get(Integer.valueOf(iPConnStrategy.getUniqueId())) != null) {
            this.historyItemMap.remove(Integer.valueOf(iPConnStrategy.getUniqueId()));
            this.ipStrategyList.remove(iPConnStrategy);
            ALog.m356e(TAG, "[channel process] clearIpStrategyList，remove ipStrategy=" + iPConnStrategy.toString(), null, new Object[0]);
        }
    }

    public String toString() {
        return new ArrayList(this.ipStrategyList).toString();
    }

    public List<IPConnStrategy> getIpStrategyList(String str) {
        return this.ipStrategyList;
    }

    public Map<Integer, ConnHistoryItem> getHistoryItemMap(String str) {
        return this.historyItemMap;
    }

    public boolean isContainsStaticIp() {
        return this.containsStaticIp;
    }
}
