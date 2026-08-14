package com.beizi.fusion;

import java.io.Serializable;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.Comparator;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: renamed from: com.beizi.fusion.hh */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public final class C6257hh extends AbstractMap implements Serializable {

    /* JADX INFO: renamed from: i */
    private static final Comparator f24411i = new a();

    /* JADX INFO: renamed from: j */
    static final /* synthetic */ boolean f24412j = true;

    /* JADX INFO: renamed from: a */
    private final Comparator f24413a;

    /* JADX INFO: renamed from: b */
    private final boolean f24414b;

    /* JADX INFO: renamed from: c */
    e f24415c;

    /* JADX INFO: renamed from: d */
    int f24416d;

    /* JADX INFO: renamed from: e */
    int f24417e;

    /* JADX INFO: renamed from: f */
    final e f24418f;

    /* JADX INFO: renamed from: g */
    private b f24419g;

    /* JADX INFO: renamed from: h */
    private c f24420h;

    /* JADX INFO: renamed from: com.beizi.fusion.hh$a */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class a implements Comparator {
        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(Comparable comparable, Comparable comparable2) {
            return comparable.compareTo(comparable2);
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.hh$b */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class b extends AbstractSet {

        /* JADX INFO: renamed from: com.beizi.fusion.hh$b$a */
        /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
        public class a extends d {
            public a() {
                super();
            }

            @Override // java.util.Iterator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public Map.Entry next() {
                return m21840a();
            }
        }

        public b() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            C6257hh.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return (obj instanceof Map.Entry) && C6257hh.this.m21835a((Map.Entry) obj) != null;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator iterator() {
            return new a();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            e eVarM21835a;
            if (!(obj instanceof Map.Entry) || (eVarM21835a = C6257hh.this.m21835a((Map.Entry) obj)) == null) {
                return false;
            }
            C6257hh.this.m21837b(eVarM21835a, true);
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return C6257hh.this.f24416d;
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.hh$c */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public final class c extends AbstractSet {

        /* JADX INFO: renamed from: com.beizi.fusion.hh$c$a */
        /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
        public class a extends d {
            public a() {
                super();
            }

            @Override // java.util.Iterator
            public Object next() {
                return m21840a().f24434f;
            }
        }

        public c() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            C6257hh.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return C6257hh.this.containsKey(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator iterator() {
            return new a();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            return C6257hh.this.m21836b(obj) != null;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return C6257hh.this.f24416d;
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.hh$d */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public abstract class d implements Iterator {

        /* JADX INFO: renamed from: a */
        e f24425a;

        /* JADX INFO: renamed from: b */
        e f24426b = null;

        /* JADX INFO: renamed from: c */
        int f24427c;

        public d() {
            this.f24425a = C6257hh.this.f24418f.f24432d;
            this.f24427c = C6257hh.this.f24417e;
        }

        /* JADX INFO: renamed from: a */
        public final e m21840a() {
            e eVar = this.f24425a;
            C6257hh c6257hh = C6257hh.this;
            if (eVar == c6257hh.f24418f) {
                throw new NoSuchElementException();
            }
            if (c6257hh.f24417e != this.f24427c) {
                throw new ConcurrentModificationException();
            }
            this.f24425a = eVar.f24432d;
            this.f24426b = eVar;
            return eVar;
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.f24425a != C6257hh.this.f24418f;
        }

        @Override // java.util.Iterator
        public final void remove() {
            e eVar = this.f24426b;
            if (eVar == null) {
                throw new IllegalStateException();
            }
            C6257hh.this.m21837b(eVar, true);
            this.f24426b = null;
            this.f24427c = C6257hh.this.f24417e;
        }
    }

    public C6257hh(boolean z) {
        this(f24411i, z);
    }

    /* JADX INFO: renamed from: a */
    public e m21834a(Object obj, boolean z) {
        int iCompareTo;
        e eVar;
        Comparator comparator = this.f24413a;
        e eVar2 = this.f24415c;
        if (eVar2 != null) {
            Comparable comparable = comparator == f24411i ? (Comparable) obj : null;
            while (true) {
                iCompareTo = comparable != null ? comparable.compareTo(eVar2.f24434f) : comparator.compare(obj, eVar2.f24434f);
                if (iCompareTo == 0) {
                    return eVar2;
                }
                e eVar3 = iCompareTo < 0 ? eVar2.f24430b : eVar2.f24431c;
                if (eVar3 == null) {
                    break;
                }
                eVar2 = eVar3;
            }
        } else {
            iCompareTo = 0;
        }
        if (!z) {
            return null;
        }
        e eVar4 = this.f24418f;
        if (eVar2 != null) {
            eVar = new e(this.f24414b, eVar2, obj, eVar4, eVar4.f24433e);
            if (iCompareTo < 0) {
                eVar2.f24430b = eVar;
            } else {
                eVar2.f24431c = eVar;
            }
            m21830a(eVar2, true);
        } else {
            if (comparator == f24411i && !(obj instanceof Comparable)) {
                throw new ClassCastException(obj.getClass().getName() + " is not Comparable");
            }
            eVar = new e(this.f24414b, eVar2, obj, eVar4, eVar4.f24433e);
            this.f24415c = eVar;
        }
        this.f24416d++;
        this.f24417e++;
        return eVar;
    }

    /* JADX INFO: renamed from: b */
    public void m21837b(e eVar, boolean z) {
        int i;
        if (z) {
            e eVar2 = eVar.f24433e;
            eVar2.f24432d = eVar.f24432d;
            eVar.f24432d.f24433e = eVar2;
        }
        e eVar3 = eVar.f24430b;
        e eVar4 = eVar.f24431c;
        e eVar5 = eVar.f24429a;
        int i2 = 0;
        if (eVar3 == null || eVar4 == null) {
            if (eVar3 != null) {
                m21829a(eVar, eVar3);
                eVar.f24430b = null;
            } else if (eVar4 != null) {
                m21829a(eVar, eVar4);
                eVar.f24431c = null;
            } else {
                m21829a(eVar, (e) null);
            }
            m21830a(eVar5, false);
            this.f24416d--;
            this.f24417e++;
            return;
        }
        e eVarM21842b = eVar3.f24437i > eVar4.f24437i ? eVar3.m21842b() : eVar4.m21841a();
        m21837b(eVarM21842b, false);
        e eVar6 = eVar.f24430b;
        if (eVar6 != null) {
            i = eVar6.f24437i;
            eVarM21842b.f24430b = eVar6;
            eVar6.f24429a = eVarM21842b;
            eVar.f24430b = null;
        } else {
            i = 0;
        }
        e eVar7 = eVar.f24431c;
        if (eVar7 != null) {
            i2 = eVar7.f24437i;
            eVarM21842b.f24431c = eVar7;
            eVar7.f24429a = eVarM21842b;
            eVar.f24431c = null;
        }
        eVarM21842b.f24437i = Math.max(i, i2) + 1;
        m21829a(eVar, eVarM21842b);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        this.f24415c = null;
        this.f24416d = 0;
        this.f24417e++;
        e eVar = this.f24418f;
        eVar.f24433e = eVar;
        eVar.f24432d = eVar;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        return m21833a(obj) != null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set entrySet() {
        b bVar = this.f24419g;
        if (bVar != null) {
            return bVar;
        }
        b bVar2 = new b();
        this.f24419g = bVar2;
        return bVar2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object get(Object obj) {
        e eVarM21833a = m21833a(obj);
        if (eVarM21833a != null) {
            return eVarM21833a.f24436h;
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set keySet() {
        c cVar = this.f24420h;
        if (cVar != null) {
            return cVar;
        }
        c cVar2 = new c();
        this.f24420h = cVar2;
        return cVar2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object put(Object obj, Object obj2) {
        if (obj == null) {
            throw new NullPointerException("key == null");
        }
        if (obj2 == null && !this.f24414b) {
            throw new NullPointerException("value == null");
        }
        e eVarM21834a = m21834a(obj, true);
        Object obj3 = eVarM21834a.f24436h;
        eVarM21834a.f24436h = obj2;
        return obj3;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object remove(Object obj) {
        e eVarM21836b = m21836b(obj);
        if (eVarM21836b != null) {
            return eVarM21836b.f24436h;
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        return this.f24416d;
    }

    public C6257hh(Comparator comparator, boolean z) {
        this.f24416d = 0;
        this.f24417e = 0;
        this.f24413a = comparator == null ? f24411i : comparator;
        this.f24414b = z;
        this.f24418f = new e(z);
    }

    /* JADX INFO: renamed from: com.beizi.fusion.hh$e */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public static final class e implements Map.Entry {

        /* JADX INFO: renamed from: a */
        e f24429a;

        /* JADX INFO: renamed from: b */
        e f24430b;

        /* JADX INFO: renamed from: c */
        e f24431c;

        /* JADX INFO: renamed from: d */
        e f24432d;

        /* JADX INFO: renamed from: e */
        e f24433e;

        /* JADX INFO: renamed from: f */
        final Object f24434f;

        /* JADX INFO: renamed from: g */
        final boolean f24435g;

        /* JADX INFO: renamed from: h */
        Object f24436h;

        /* JADX INFO: renamed from: i */
        int f24437i;

        public e(boolean z) {
            this.f24434f = null;
            this.f24435g = z;
            this.f24433e = this;
            this.f24432d = this;
        }

        /* JADX INFO: renamed from: a */
        public e m21841a() {
            e eVar = this;
            for (e eVar2 = this.f24430b; eVar2 != null; eVar2 = eVar2.f24430b) {
                eVar = eVar2;
            }
            return eVar;
        }

        /* JADX INFO: renamed from: b */
        public e m21842b() {
            e eVar = this;
            for (e eVar2 = this.f24431c; eVar2 != null; eVar2 = eVar2.f24431c) {
                eVar = eVar2;
            }
            return eVar;
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object obj) {
            if (obj instanceof Map.Entry) {
                Map.Entry entry = (Map.Entry) obj;
                Object obj2 = this.f24434f;
                if (obj2 != null ? obj2.equals(entry.getKey()) : entry.getKey() == null) {
                    Object obj3 = this.f24436h;
                    if (obj3 == null) {
                        if (entry.getValue() == null) {
                            return true;
                        }
                    } else if (obj3.equals(entry.getValue())) {
                        return true;
                    }
                }
            }
            return false;
        }

        @Override // java.util.Map.Entry
        public Object getKey() {
            return this.f24434f;
        }

        @Override // java.util.Map.Entry
        public Object getValue() {
            return this.f24436h;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            Object obj = this.f24434f;
            int iHashCode = obj == null ? 0 : obj.hashCode();
            Object obj2 = this.f24436h;
            return iHashCode ^ (obj2 != null ? obj2.hashCode() : 0);
        }

        @Override // java.util.Map.Entry
        public Object setValue(Object obj) {
            if (obj == null && !this.f24435g) {
                throw new NullPointerException("value == null");
            }
            Object obj2 = this.f24436h;
            this.f24436h = obj;
            return obj2;
        }

        public String toString() {
            return this.f24434f + "=" + this.f24436h;
        }

        public e(boolean z, e eVar, Object obj, e eVar2, e eVar3) {
            this.f24429a = eVar;
            this.f24434f = obj;
            this.f24435g = z;
            this.f24437i = 1;
            this.f24432d = eVar2;
            this.f24433e = eVar3;
            eVar3.f24432d = this;
            eVar2.f24433e = this;
        }
    }

    /* JADX INFO: renamed from: b */
    public e m21836b(Object obj) {
        e eVarM21833a = m21833a(obj);
        if (eVarM21833a != null) {
            m21837b(eVarM21833a, true);
        }
        return eVarM21833a;
    }

    /* JADX INFO: renamed from: a */
    public e m21833a(Object obj) {
        if (obj != null) {
            try {
                return m21834a(obj, false);
            } catch (ClassCastException unused) {
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    private void m21832b(e eVar) {
        e eVar2 = eVar.f24430b;
        e eVar3 = eVar.f24431c;
        e eVar4 = eVar2.f24430b;
        e eVar5 = eVar2.f24431c;
        eVar.f24430b = eVar5;
        if (eVar5 != null) {
            eVar5.f24429a = eVar;
        }
        m21829a(eVar, eVar2);
        eVar2.f24431c = eVar;
        eVar.f24429a = eVar2;
        int iMax = Math.max(eVar3 != null ? eVar3.f24437i : 0, eVar5 != null ? eVar5.f24437i : 0) + 1;
        eVar.f24437i = iMax;
        eVar2.f24437i = Math.max(iMax, eVar4 != null ? eVar4.f24437i : 0) + 1;
    }

    /* JADX INFO: renamed from: a */
    public e m21835a(Map.Entry entry) {
        e eVarM21833a = m21833a(entry.getKey());
        if (eVarM21833a == null || !m21831a(eVarM21833a.f24436h, entry.getValue())) {
            return null;
        }
        return eVarM21833a;
    }

    /* JADX INFO: renamed from: a */
    private static boolean m21831a(Object obj, Object obj2) {
        return Objects.equals(obj, obj2);
    }

    /* JADX INFO: renamed from: a */
    private void m21829a(e eVar, e eVar2) {
        e eVar3 = eVar.f24429a;
        eVar.f24429a = null;
        if (eVar2 != null) {
            eVar2.f24429a = eVar3;
        }
        if (eVar3 != null) {
            if (eVar3.f24430b == eVar) {
                eVar3.f24430b = eVar2;
                return;
            } else {
                if (!f24412j && eVar3.f24431c != eVar) {
                    throw new AssertionError();
                }
                eVar3.f24431c = eVar2;
                return;
            }
        }
        this.f24415c = eVar2;
    }

    /* JADX INFO: renamed from: a */
    private void m21830a(e eVar, boolean z) {
        while (eVar != null) {
            e eVar2 = eVar.f24430b;
            e eVar3 = eVar.f24431c;
            int i = eVar2 != null ? eVar2.f24437i : 0;
            int i2 = eVar3 != null ? eVar3.f24437i : 0;
            int i3 = i - i2;
            if (i3 == -2) {
                e eVar4 = eVar3.f24430b;
                e eVar5 = eVar3.f24431c;
                int i4 = (eVar4 != null ? eVar4.f24437i : 0) - (eVar5 != null ? eVar5.f24437i : 0);
                if (i4 != -1 && (i4 != 0 || z)) {
                    if (!f24412j && i4 != 1) {
                        throw new AssertionError();
                    }
                    m21832b(eVar3);
                    m21828a(eVar);
                } else {
                    m21828a(eVar);
                }
                if (z) {
                    return;
                }
            } else if (i3 == 2) {
                e eVar6 = eVar2.f24430b;
                e eVar7 = eVar2.f24431c;
                int i5 = (eVar6 != null ? eVar6.f24437i : 0) - (eVar7 != null ? eVar7.f24437i : 0);
                if (i5 != 1 && (i5 != 0 || z)) {
                    if (!f24412j && i5 != -1) {
                        throw new AssertionError();
                    }
                    m21828a(eVar2);
                    m21832b(eVar);
                } else {
                    m21832b(eVar);
                }
                if (z) {
                    return;
                }
            } else if (i3 == 0) {
                eVar.f24437i = i + 1;
                if (z) {
                    return;
                }
            } else {
                if (!f24412j && i3 != -1 && i3 != 1) {
                    throw new AssertionError();
                }
                eVar.f24437i = Math.max(i, i2) + 1;
                if (!z) {
                    return;
                }
            }
            eVar = eVar.f24429a;
        }
    }

    /* JADX INFO: renamed from: a */
    private void m21828a(e eVar) {
        e eVar2 = eVar.f24430b;
        e eVar3 = eVar.f24431c;
        e eVar4 = eVar3.f24430b;
        e eVar5 = eVar3.f24431c;
        eVar.f24431c = eVar4;
        if (eVar4 != null) {
            eVar4.f24429a = eVar;
        }
        m21829a(eVar, eVar3);
        eVar3.f24430b = eVar;
        eVar.f24429a = eVar3;
        int iMax = Math.max(eVar2 != null ? eVar2.f24437i : 0, eVar4 != null ? eVar4.f24437i : 0) + 1;
        eVar.f24437i = iMax;
        eVar3.f24437i = Math.max(iMax, eVar5 != null ? eVar5.f24437i : 0) + 1;
    }
}
