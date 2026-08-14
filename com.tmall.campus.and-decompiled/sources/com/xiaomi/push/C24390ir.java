package com.xiaomi.push;

import com.taobao.android.dinamicx.view.richtext.node.TextNode;
import java.nio.ByteBuffer;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;

/* JADX INFO: renamed from: com.xiaomi.push.ir */
/* JADX INFO: loaded from: classes8.dex */
public final class C24390ir {

    /* JADX INFO: renamed from: a */
    public static final Comparator f77731a = new a();

    /* JADX INFO: renamed from: com.xiaomi.push.ir$a */
    public static class a implements Comparator {
        public a() {
        }

        @Override // java.util.Comparator
        public int compare(Object obj, Object obj2) {
            if (obj == null && obj2 == null) {
                return 0;
            }
            if (obj == null) {
                return -1;
            }
            if (obj2 == null) {
                return 1;
            }
            return obj instanceof List ? C24390ir.m85773a((List) obj, (List) obj2) : obj instanceof Set ? C24390ir.m85775a((Set) obj, (Set) obj2) : obj instanceof Map ? C24390ir.m85774a((Map) obj, (Map) obj2) : obj instanceof byte[] ? C24390ir.m85778a((byte[]) obj, (byte[]) obj2) : C24390ir.m85770a((Comparable) obj, (Comparable) obj2);
        }
    }

    /* JADX INFO: renamed from: a */
    public static int m85767a(byte b, byte b2) {
        if (b < b2) {
            return -1;
        }
        return b2 < b ? 1 : 0;
    }

    /* JADX INFO: renamed from: a */
    public static int m85768a(int i, int i2) {
        if (i < i2) {
            return -1;
        }
        return i2 < i ? 1 : 0;
    }

    /* JADX INFO: renamed from: a */
    public static int m85769a(long j, long j2) {
        if (j < j2) {
            return -1;
        }
        return j2 < j ? 1 : 0;
    }

    /* JADX INFO: renamed from: a */
    public static int m85770a(Comparable comparable, Comparable comparable2) {
        return comparable.compareTo(comparable2);
    }

    /* JADX INFO: renamed from: a */
    public static int m85771a(String str, String str2) {
        return str.compareTo(str2);
    }

    /* JADX INFO: renamed from: a */
    public static int m85772a(ByteBuffer byteBuffer, byte[] bArr, int i) {
        int iRemaining = byteBuffer.remaining();
        System.arraycopy(byteBuffer.array(), byteBuffer.arrayOffset() + byteBuffer.position(), bArr, i, iRemaining);
        return iRemaining;
    }

    /* JADX INFO: renamed from: a */
    public static int m85773a(List list, List list2) {
        int iM85768a = m85768a(list.size(), list2.size());
        if (iM85768a != 0) {
            return iM85768a;
        }
        for (int i = 0; i < list.size(); i++) {
            int iCompare = f77731a.compare(list.get(i), list2.get(i));
            if (iCompare != 0) {
                return iCompare;
            }
        }
        return 0;
    }

    /* JADX INFO: renamed from: a */
    public static int m85774a(Map map, Map map2) {
        int iM85768a = m85768a(map.size(), map2.size());
        if (iM85768a != 0) {
            return iM85768a;
        }
        Comparator comparator = f77731a;
        TreeMap treeMap = new TreeMap(comparator);
        treeMap.putAll(map);
        Iterator it = treeMap.entrySet().iterator();
        TreeMap treeMap2 = new TreeMap(comparator);
        treeMap2.putAll(map2);
        Iterator it2 = treeMap2.entrySet().iterator();
        while (it.hasNext() && it2.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            Map.Entry entry2 = (Map.Entry) it2.next();
            Comparator comparator2 = f77731a;
            int iCompare = comparator2.compare(entry.getKey(), entry2.getKey());
            if (iCompare != 0) {
                return iCompare;
            }
            int iCompare2 = comparator2.compare(entry.getValue(), entry2.getValue());
            if (iCompare2 != 0) {
                return iCompare2;
            }
        }
        return 0;
    }

    /* JADX INFO: renamed from: a */
    public static int m85775a(Set set, Set set2) {
        int iM85768a = m85768a(set.size(), set2.size());
        if (iM85768a != 0) {
            return iM85768a;
        }
        Comparator comparator = f77731a;
        TreeSet treeSet = new TreeSet(comparator);
        treeSet.addAll(set);
        TreeSet treeSet2 = new TreeSet(comparator);
        treeSet2.addAll(set2);
        Iterator it = treeSet.iterator();
        Iterator it2 = treeSet2.iterator();
        while (it.hasNext() && it2.hasNext()) {
            int iCompare = f77731a.compare(it.next(), it2.next());
            if (iCompare != 0) {
                return iCompare;
            }
        }
        return 0;
    }

    /* JADX INFO: renamed from: a */
    public static int m85776a(short s, short s2) {
        if (s < s2) {
            return -1;
        }
        return s2 < s ? 1 : 0;
    }

    /* JADX INFO: renamed from: a */
    public static int m85777a(boolean z, boolean z2) {
        return Boolean.valueOf(z).compareTo(Boolean.valueOf(z2));
    }

    /* JADX INFO: renamed from: a */
    public static int m85778a(byte[] bArr, byte[] bArr2) {
        int iM85768a = m85768a(bArr.length, bArr2.length);
        if (iM85768a != 0) {
            return iM85768a;
        }
        for (int i = 0; i < bArr.length; i++) {
            int iM85767a = m85767a(bArr[i], bArr2[i]);
            if (iM85767a != 0) {
                return iM85767a;
            }
        }
        return 0;
    }

    /* JADX INFO: renamed from: a */
    public static String m85779a(byte b) {
        return Integer.toHexString((b | 256) & 511).toUpperCase().substring(1);
    }

    /* JADX INFO: renamed from: a */
    public static ByteBuffer m85780a(ByteBuffer byteBuffer) {
        return m85782a(byteBuffer) ? byteBuffer : ByteBuffer.wrap(m85783a(byteBuffer));
    }

    /* JADX INFO: renamed from: a */
    public static void m85781a(ByteBuffer byteBuffer, StringBuilder sb) {
        byte[] bArrArray = byteBuffer.array();
        int iArrayOffset = byteBuffer.arrayOffset();
        int iLimit = byteBuffer.limit();
        int i = iLimit - iArrayOffset > 128 ? iArrayOffset + 128 : iLimit;
        for (int i2 = iArrayOffset; i2 < i; i2++) {
            if (i2 > iArrayOffset) {
                sb.append(TextNode.PADDING_TEXT);
            }
            sb.append(m85779a(bArrArray[i2]));
        }
        if (iLimit != i) {
            sb.append("...");
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m85782a(ByteBuffer byteBuffer) {
        return byteBuffer.hasArray() && byteBuffer.position() == 0 && byteBuffer.arrayOffset() == 0 && byteBuffer.remaining() == byteBuffer.capacity();
    }

    /* JADX INFO: renamed from: a */
    public static byte[] m85783a(ByteBuffer byteBuffer) {
        if (m85782a(byteBuffer)) {
            return byteBuffer.array();
        }
        byte[] bArr = new byte[byteBuffer.remaining()];
        m85772a(byteBuffer, bArr, 0);
        return bArr;
    }
}
