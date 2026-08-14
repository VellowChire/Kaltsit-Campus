package com.beizi.fusion;

import android.content.Context;
import com.beizi.fusion.model.EventItem;
import com.beizi.fusion.model.FreqItem;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: renamed from: com.beizi.fusion.l8 */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC6359l8 {

    /* JADX INFO: renamed from: a */
    private static HashMap f24963a = new HashMap();

    /* JADX INFO: renamed from: b */
    private static HashMap f24964b = new HashMap();

    /* JADX INFO: renamed from: c */
    private static Comparator f24965c = new a();

    /* JADX INFO: renamed from: d */
    private static HashMap f24966d = new HashMap();

    /* JADX INFO: renamed from: e */
    private static HashMap f24967e = new HashMap();

    /* JADX INFO: renamed from: f */
    private static HashSet f24968f = new HashSet();

    /* JADX INFO: renamed from: com.beizi.fusion.l8$a */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class a implements Comparator {
        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(EventItem eventItem, EventItem eventItem2) {
            return eventItem.getTimeStamp().compareTo(eventItem2.getTimeStamp());
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.l8$b */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class b implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Context f24969a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ String f24970b;

        public b(Context context, String str) {
            this.f24969a = context;
            this.f24970b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            AbstractC6359l8.m22711b(this.f24969a, this.f24970b);
        }
    }

    /* JADX INFO: renamed from: a */
    public static int m22700a(String str, String str2) {
        ArrayList arrayList;
        int i = 0;
        if (str2 == null) {
            return 0;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("enter getTodayEventTimes channelMap != null ?  ");
        sb.append(f24964b != null);
        sb.append(",eventCode = ");
        sb.append(str2);
        m22714d(sb.toString());
        m22704a(C6508q1.m23854i().m23874n(), str);
        String strValueOf = String.valueOf(m22701a());
        if ("200.000".equalsIgnoreCase(str2)) {
            HashMap map = f24963a;
            if (map != null && map.get(str) != null) {
                m22714d("getSpaceTodayEventTimes platFormMap.containsKey(adUnitId) = " + f24963a.containsKey(str));
                HashMap map2 = (HashMap) f24963a.get(str);
                if (map2 != null && (arrayList = (ArrayList) map2.get(str2)) != null) {
                    int size = arrayList.size();
                    int i2 = 0;
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        if (((EventItem) obj).getTimeStamp().compareTo(strValueOf) > 0) {
                            i2++;
                        }
                    }
                    i = i2;
                }
            }
        } else {
            HashMap map3 = f24964b;
            if (map3 != null && map3.get(str) != null) {
                m22714d("getSpaceTodayEventTimes channelMap.containsKey(adUnitId) = " + f24964b.containsKey(str));
                HashMap map4 = (HashMap) f24964b.get(str);
                int i3 = 0;
                for (String str3 : f24968f) {
                    if (map4 != null && map4.get(str3) != null) {
                        HashMap map5 = (HashMap) map4.get(str3);
                        m22714d("getSpaceTodayEventTimes eventMap = " + map5);
                        if (map5 != null && map5.get(str2) != null) {
                            ArrayList arrayList2 = (ArrayList) map5.get(str2);
                            m22714d("getSpaceTodayEventTimes itemList = " + arrayList2 + ",eventCode = " + str2);
                            if (arrayList2 != null && arrayList2.size() > 0) {
                                AbstractC6396mh.m23009b("BeiZis", arrayList2.toString());
                                int size2 = arrayList2.size();
                                int i4 = 0;
                                while (i4 < size2) {
                                    Object obj2 = arrayList2.get(i4);
                                    i4++;
                                    if (((EventItem) obj2).getTimeStamp().compareTo(strValueOf) > 0) {
                                        i3++;
                                    }
                                }
                            }
                        }
                    }
                }
                i = i3;
            }
        }
        AbstractC6396mh.m23009b("BeiZis", "todayEventTimes = " + i);
        return i;
    }

    /* JADX INFO: renamed from: b */
    public static void m22711b(Context context, String str) {
        try {
            ArrayList arrayList = (ArrayList) C6329k6.m22543a(context).m22551c(str);
            f24963a.put(str, m22710b(arrayList));
            f24964b.put(str, m22703a(arrayList));
            m22714d("adUnitId = " + str + ",platFormMap get = " + f24963a.get(str) + ",channelMap get = " + f24964b.get(str));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: c */
    private static void m22712c(Context context, String str) {
        C6677w3.m25192b().m25194a().execute(new b(context, str));
    }

    /* JADX INFO: renamed from: d */
    public static void m22714d(String str) {
        AbstractC6396mh.m23010c("FreqUtil", str);
    }

    /* JADX INFO: renamed from: c */
    public static boolean m22713c(String str) {
        return f24963a.containsKey(str) && f24964b.containsKey(str);
    }

    /* JADX INFO: renamed from: b */
    public static FreqItem m22709b(String str) {
        return (FreqItem) f24967e.get(str);
    }

    /* JADX INFO: renamed from: b */
    private static Map m22710b(List list) {
        ArrayList arrayList;
        if (list != null && list.size() != 0) {
            HashMap map = new HashMap();
            Iterator it = list.iterator();
            Object obj = null;
            ArrayList arrayList2 = null;
            while (it.hasNext()) {
                EventItem eventItem = (EventItem) it.next();
                String code = eventItem.getCode();
                if (!code.equals(obj)) {
                    if (obj != null && arrayList2 != null) {
                        map.put(obj, arrayList2);
                    }
                    if (!map.containsKey(code)) {
                        arrayList = new ArrayList();
                        arrayList.add(eventItem);
                    } else {
                        arrayList = (ArrayList) map.get(code);
                        if (arrayList != null) {
                            arrayList.add(eventItem);
                        }
                    }
                    map.put(code, arrayList);
                    arrayList2 = arrayList;
                } else if (arrayList2 != null) {
                    arrayList2.add(eventItem);
                }
                obj = code;
            }
            for (String str : map.keySet()) {
                ArrayList arrayList3 = (ArrayList) map.get(str);
                Collections.sort(arrayList3, f24965c);
                map.put(str, arrayList3);
            }
            return map;
        }
        return new HashMap();
    }

    /* JADX INFO: renamed from: a */
    public static long m22701a() {
        Calendar calendar = Calendar.getInstance(Locale.CHINA);
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        return calendar.getTimeInMillis();
    }

    /* JADX INFO: renamed from: a */
    public static void m22704a(Context context, String str) {
        if (m22713c(str)) {
            return;
        }
        m22712c(context, str);
        int i = 0;
        while (!m22713c(str) && i < 100) {
            m22714d("currentWaitInitTime = " + i);
            try {
                Thread.sleep(5L);
                i += 5;
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:51:0x0148, code lost:
    
        return true;
     */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean m22708a(List list, String str, String str2, String str3) {
        if (list != null && list.size() != 0) {
            m22707a(str, list);
            boolean z = false;
            if (str2 == null) {
                HashMap map = (HashMap) f24963a.get(str);
                m22714d("eventMap = " + map);
                if (map != null && map.size() != 0) {
                    Iterator it = list.iterator();
                    boolean z2 = false;
                    while (true) {
                        if (!it.hasNext()) {
                            z = z2;
                            break;
                        }
                        FreqItem freqItem = (FreqItem) it.next();
                        String eventCode = freqItem.getEventCode();
                        long interval = freqItem.getInterval();
                        int count = freqItem.getCount();
                        ArrayList arrayList = (ArrayList) map.get(eventCode);
                        if (count == 0) {
                            return false;
                        }
                        if (arrayList != null) {
                            if (count <= arrayList.size()) {
                                long jCurrentTimeMillis = System.currentTimeMillis() - Long.parseLong(((EventItem) arrayList.get(arrayList.size() - count)).getTimeStamp());
                                m22714d("platform filter interval = " + interval + ",timeInterval = " + jCurrentTimeMillis);
                                if (jCurrentTimeMillis <= interval) {
                                    f24967e.put(str, freqItem);
                                    break;
                                }
                            } else {
                                continue;
                            }
                        } else {
                            m22714d("platform filter localEventItems = null");
                        }
                        z2 = true;
                    }
                } else {
                    return true;
                }
            } else {
                HashMap map2 = (HashMap) f24964b.get(str);
                m22714d("spaceChannelMap = " + map2);
                if (map2 != null && map2.size() != 0) {
                    HashMap map3 = (HashMap) map2.get(str2);
                    m22714d("channel filter eventMap = " + map3);
                    if (map3 != null && map3.size() != 0) {
                        Iterator it2 = list.iterator();
                        boolean z3 = false;
                        while (true) {
                            if (!it2.hasNext()) {
                                z = z3;
                                break;
                            }
                            FreqItem freqItem2 = (FreqItem) it2.next();
                            String eventCode2 = freqItem2.getEventCode();
                            long interval2 = freqItem2.getInterval();
                            int count2 = freqItem2.getCount();
                            if (freqItem2.getComponentType() == 1) {
                                map3 = (HashMap) map2.get(str3);
                                m22714d("channel filter by space eventMap = " + map3);
                                if (map3 == null || map3.size() == 0) {
                                    break;
                                }
                            }
                            m22714d("channel filter code = " + eventCode2);
                            ArrayList arrayList2 = (ArrayList) map3.get(eventCode2);
                            if (count2 == 0) {
                                return false;
                            }
                            if (arrayList2 != null) {
                                m22714d("channel filter localEventItems != null count = " + count2 + ",localEventItems.size() = " + arrayList2.size());
                                if (count2 <= arrayList2.size()) {
                                    long jCurrentTimeMillis2 = System.currentTimeMillis() - Long.parseLong(((EventItem) arrayList2.get(arrayList2.size() - count2)).getTimeStamp());
                                    m22714d("channel filter interval = " + interval2 + ",timeInterval = " + jCurrentTimeMillis2);
                                    if (jCurrentTimeMillis2 <= interval2) {
                                        f24967e.put(str, freqItem2);
                                        break;
                                    }
                                } else {
                                    continue;
                                }
                            } else {
                                m22714d("channel filter localEventItems = null");
                            }
                            z3 = true;
                        }
                    }
                }
            }
            m22714d("filter adUnitId = " + str + ",channel = " + str2 + ",goThrough = " + z);
            return z;
        }
        return true;
    }

    /* JADX INFO: renamed from: a */
    public static long m22702a(String str) {
        Long l = (Long) f24966d.get(str);
        if (l == null) {
            return 0L;
        }
        return l.longValue();
    }

    /* JADX INFO: renamed from: a */
    private static void m22707a(String str, List list) {
        if (list == null || list.size() == 0) {
            return;
        }
        long jM22702a = m22702a(str);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            jM22702a = Math.max(((FreqItem) it.next()).getInterval(), jM22702a);
        }
        m22714d("maxInterval = " + jM22702a);
        f24966d.put(str, Long.valueOf(jM22702a));
    }

    /* JADX INFO: renamed from: a */
    private static Map m22703a(List list) {
        ArrayList arrayList;
        ArrayList arrayList2;
        if (list != null && list.size() != 0) {
            HashMap map = new HashMap();
            HashMap map2 = new HashMap();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                EventItem eventItem = (EventItem) it.next();
                String spaceId = eventItem.getSpaceId();
                if (spaceId != null) {
                    if (!map.containsKey(spaceId)) {
                        arrayList2 = new ArrayList();
                        arrayList2.add(eventItem);
                    } else {
                        arrayList2 = (ArrayList) map.get(spaceId);
                        if (arrayList2 != null) {
                            arrayList2.add(eventItem);
                        }
                    }
                    map.put(spaceId, arrayList2);
                }
                String channel = eventItem.getChannel();
                f24968f.add(channel);
                if (channel != null) {
                    if (!map2.containsKey(channel)) {
                        arrayList = new ArrayList();
                        arrayList.add(eventItem);
                    } else {
                        arrayList = (ArrayList) map2.get(channel);
                        if (arrayList != null) {
                            arrayList.add(eventItem);
                        }
                    }
                    map2.put(channel, arrayList);
                }
            }
            HashMap map3 = new HashMap();
            for (String str : map.keySet()) {
                ArrayList arrayList3 = (ArrayList) map.get(str);
                if (arrayList3 != null) {
                    map3.put(str, (HashMap) m22710b(arrayList3));
                }
            }
            for (String str2 : map2.keySet()) {
                ArrayList arrayList4 = (ArrayList) map2.get(str2);
                if (arrayList4 != null) {
                    map3.put(str2, (HashMap) m22710b(arrayList4));
                }
            }
            return map3;
        }
        return new HashMap();
    }

    /* JADX INFO: renamed from: a */
    public static void m22706a(String str, EventItem eventItem) {
        try {
            HashMap map = (HashMap) f24963a.get(str);
            if (map == null) {
                map = new HashMap();
            }
            String code = eventItem.getCode();
            m22705a(eventItem, map, code);
            String spaceId = eventItem.getSpaceId();
            if (spaceId != null) {
                HashMap map2 = (HashMap) f24964b.get(str);
                if (map2 == null) {
                    map2 = new HashMap();
                }
                HashMap map3 = (HashMap) map2.get(spaceId);
                if (map3 == null) {
                    map3 = new HashMap();
                }
                m22705a(eventItem, map3, code);
                map2.put(spaceId, map3);
            }
            String channel = eventItem.getChannel();
            f24968f.add(channel);
            if (channel != null) {
                HashMap map4 = (HashMap) f24964b.get(str);
                if (map4 == null) {
                    map4 = new HashMap();
                }
                HashMap map5 = (HashMap) map4.get(channel);
                if (map5 == null) {
                    map5 = new HashMap();
                }
                m22705a(eventItem, map5, code);
                map4.put(channel, map5);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    private static void m22705a(EventItem eventItem, HashMap map, String str) {
        if (map != null) {
            if (!map.containsKey(str)) {
                if (str != null) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(eventItem);
                    map.put(str, arrayList);
                    return;
                }
                return;
            }
            ArrayList arrayList2 = (ArrayList) map.get(str);
            if (arrayList2 != null) {
                arrayList2.add(eventItem);
                Collections.sort(arrayList2, f24965c);
                map.put(str, arrayList2);
            }
        }
    }
}
