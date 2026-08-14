package com.ubixnow.ooooo;

import com.ubixnow.ooooo.oO0000O;
import java.io.IOException;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: Extension.java */
/* JADX INFO: loaded from: classes8.dex */
public class oO0000Oo<M extends oO0000O<M>, T> {
    public static final int OooO = 9;
    public static final int OooO00o = 1;
    public static final int OooO0O0 = 2;
    public static final int OooO0OO = 3;
    public static final int OooO0Oo = 4;
    public static final int OooO0o = 6;
    public static final int OooO0o0 = 5;
    public static final int OooO0oO = 7;
    public static final int OooO0oo = 8;
    public static final int OooOO0 = 10;
    public static final int OooOO0O = 11;
    public static final int OooOO0o = 12;
    public static final int OooOOO = 14;
    public static final int OooOOO0 = 13;
    public static final int OooOOOO = 15;
    public static final int OooOOOo = 16;
    public static final int OooOOo = 18;
    public static final int OooOOo0 = 17;
    public final int OooOOoo;
    public final int OooOo0;
    public final Class<T> OooOo00;
    public final boolean OooOo0O;

    @Deprecated
    public static <M extends oO0000O<M>, T extends oO0o0o> oO0000Oo<M, T> OooO00o(int i, Class<T> cls, int i2) {
        return new oO0000Oo<>(i, cls, i2, false);
    }

    public static <M extends oO0000O<M>, T> oO0000Oo<M, T> OooO0O0(int i, Class<T> cls, long j) {
        return new OooO0O0(i, cls, (int) j, false, 0, 0);
    }

    public static <M extends oO0000O<M>, T extends oO0o0o> oO0000Oo<M, T[]> OooO0OO(int i, Class<T[]> cls, long j) {
        return new oO0000Oo<>(i, cls, (int) j, true);
    }

    private oO0000Oo(int i, Class<T> cls, int i2, boolean z) {
        this.OooOOoo = i;
        this.OooOo00 = cls;
        this.OooOo0 = i2;
        this.OooOo0O = z;
    }

    public static <M extends oO0000O<M>, T extends oO0o0o> oO0000Oo<M, T> OooO00o(int i, Class<T> cls, long j) {
        return new oO0000Oo<>(i, cls, (int) j, false);
    }

    private T OooO0O0(List<oO0Oo0oo> list) {
        if (list.isEmpty()) {
            return null;
        }
        return this.OooOo00.cast(OooO00o(oO00000.OooO00o(list.get(list.size() - 1).OooO0O0)));
    }

    public final T OooO0OO(List<oO0Oo0oo> list) {
        if (list == null) {
            return null;
        }
        return this.OooOo0O ? OooO00o(list) : OooO0O0(list);
    }

    /* JADX INFO: compiled from: Extension.java */
    public static class OooO0O0<M extends oO0000O<M>, T> extends oO0000Oo<M, T> {
        private final int OooOo;
        private final int OooOo0o;

        public OooO0O0(int i, Class<T> cls, int i2, boolean z, int i3, int i4) {
            super(i, cls, i2, z);
            this.OooOo0o = i3;
            this.OooOo = i4;
        }

        private int OooO0Oo(Object obj) {
            int iOooO0O0;
            int length = Array.getLength(obj);
            int i = 0;
            switch (this.OooOOoo) {
                case 1:
                case 6:
                case 16:
                    return length * 8;
                case 2:
                case 7:
                case 15:
                    return length * 4;
                case 3:
                    iOooO0O0 = 0;
                    while (i < length) {
                        iOooO0O0 += oO00000o.OooO0O0(Array.getLong(obj, i));
                        i++;
                    }
                    break;
                case 4:
                    iOooO0O0 = 0;
                    while (i < length) {
                        iOooO0O0 += oO00000o.OooO0o(Array.getLong(obj, i));
                        i++;
                    }
                    break;
                case 5:
                    iOooO0O0 = 0;
                    while (i < length) {
                        iOooO0O0 += oO00000o.OooO0OO(Array.getInt(obj, i));
                        i++;
                    }
                    break;
                case 8:
                    return length;
                case 9:
                case 10:
                case 11:
                case 12:
                default:
                    throw new IllegalArgumentException("Unexpected non-packable type " + this.OooOOoo);
                case 13:
                    iOooO0O0 = 0;
                    while (i < length) {
                        iOooO0O0 += oO00000o.OooO0oo(Array.getInt(obj, i));
                        i++;
                    }
                    break;
                case 14:
                    iOooO0O0 = 0;
                    while (i < length) {
                        iOooO0O0 += oO00000o.OooO00o(Array.getInt(obj, i));
                        i++;
                    }
                    break;
                case 17:
                    iOooO0O0 = 0;
                    while (i < length) {
                        iOooO0O0 += oO00000o.OooO0o(Array.getInt(obj, i));
                        i++;
                    }
                    break;
                case 18:
                    iOooO0O0 = 0;
                    while (i < length) {
                        iOooO0O0 += oO00000o.OooO0o0(Array.getLong(obj, i));
                        i++;
                    }
                    break;
            }
            return iOooO0O0;
        }

        @Override // com.ubixnow.ooooo.oO0000Oo
        public Object OooO00o(oO00000 oo00000) {
            try {
                return oo00000.OooO0o0(this.OooOOoo);
            } catch (IOException e) {
                throw new IllegalArgumentException("Error reading extension field", e);
            }
        }

        @Override // com.ubixnow.ooooo.oO0000Oo
        public final void OooO0O0(Object obj, oO00000o oo00000o) {
            try {
                oo00000o.OooOOOO(this.OooOo0);
                switch (this.OooOOoo) {
                    case 1:
                        oo00000o.OooO0O0(((Double) obj).doubleValue());
                        return;
                    case 2:
                        oo00000o.OooO0O0(((Float) obj).floatValue());
                        return;
                    case 3:
                        oo00000o.OooO(((Long) obj).longValue());
                        return;
                    case 4:
                        oo00000o.OooOOO(((Long) obj).longValue());
                        return;
                    case 5:
                        oo00000o.OooOO0o(((Integer) obj).intValue());
                        return;
                    case 6:
                        oo00000o.OooO0oo(((Long) obj).longValue());
                        return;
                    case 7:
                        oo00000o.OooOO0O(((Integer) obj).intValue());
                        return;
                    case 8:
                        oo00000o.OooO0O0(((Boolean) obj).booleanValue());
                        return;
                    case 9:
                        oo00000o.OooO0O0((String) obj);
                        return;
                    case 10:
                    case 11:
                    default:
                        throw new IllegalArgumentException("Unknown type " + this.OooOOoo);
                    case 12:
                        oo00000o.OooO0OO((byte[]) obj);
                        return;
                    case 13:
                        oo00000o.OooOOo(((Integer) obj).intValue());
                        return;
                    case 14:
                        oo00000o.OooOO0(((Integer) obj).intValue());
                        return;
                    case 15:
                        oo00000o.OooOOOo(((Integer) obj).intValue());
                        return;
                    case 16:
                        oo00000o.OooOO0o(((Long) obj).longValue());
                        return;
                    case 17:
                        oo00000o.OooOOo0(((Integer) obj).intValue());
                        return;
                    case 18:
                        oo00000o.OooOOO0(((Long) obj).longValue());
                        return;
                }
            } catch (IOException e) {
                throw new IllegalStateException(e);
            }
        }

        @Override // com.ubixnow.ooooo.oO0000Oo
        public final int OooO0OO(Object obj) {
            int iOooO00o = oO000OOo.OooO00o(this.OooOo0);
            switch (this.OooOOoo) {
                case 1:
                    return oO00000o.OooO00o(iOooO00o, ((Double) obj).doubleValue());
                case 2:
                    return oO00000o.OooO00o(iOooO00o, ((Float) obj).floatValue());
                case 3:
                    return oO00000o.OooO0O0(iOooO00o, ((Long) obj).longValue());
                case 4:
                    return oO00000o.OooO0o0(iOooO00o, ((Long) obj).longValue());
                case 5:
                    return oO00000o.OooO0OO(iOooO00o, ((Integer) obj).intValue());
                case 6:
                    return oO00000o.OooO00o(iOooO00o, ((Long) obj).longValue());
                case 7:
                    return oO00000o.OooO0O0(iOooO00o, ((Integer) obj).intValue());
                case 8:
                    return oO00000o.OooO00o(iOooO00o, ((Boolean) obj).booleanValue());
                case 9:
                    return oO00000o.OooO00o(iOooO00o, (String) obj);
                case 10:
                case 11:
                default:
                    throw new IllegalArgumentException("Unknown type " + this.OooOOoo);
                case 12:
                    return oO00000o.OooO00o(iOooO00o, (byte[]) obj);
                case 13:
                    return oO00000o.OooO0o(iOooO00o, ((Integer) obj).intValue());
                case 14:
                    return oO00000o.OooO00o(iOooO00o, ((Integer) obj).intValue());
                case 15:
                    return oO00000o.OooO0Oo(iOooO00o, ((Integer) obj).intValue());
                case 16:
                    return oO00000o.OooO0OO(iOooO00o, ((Long) obj).longValue());
                case 17:
                    return oO00000o.OooO0o0(iOooO00o, ((Integer) obj).intValue());
                case 18:
                    return oO00000o.OooO0Oo(iOooO00o, ((Long) obj).longValue());
            }
        }

        @Override // com.ubixnow.ooooo.oO0000Oo
        public void OooO00o(oO0Oo0oo oo0oo0oo, List<Object> list) {
            if (oo0oo0oo.OooO00o == this.OooOo0o) {
                list.add(OooO00o(oO00000.OooO00o(oo0oo0oo.OooO0O0)));
                return;
            }
            oO00000 oo00000OooO00o = oO00000.OooO00o(oo0oo0oo.OooO0O0);
            try {
                oo00000OooO00o.OooO0Oo(oo00000OooO00o.OooOOOo());
                while (!oo00000OooO00o.OooO0OO()) {
                    list.add(OooO00o(oo00000OooO00o));
                }
            } catch (IOException e) {
                throw new IllegalArgumentException("Error reading extension field", e);
            }
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        @Override // com.ubixnow.ooooo.oO0000Oo
        public void OooO00o(Object obj, oO00000o oo00000o) {
            int i = this.OooOo0;
            if (i == this.OooOo0o) {
                super.OooO00o(obj, oo00000o);
                return;
            }
            if (i == this.OooOo) {
                int length = Array.getLength(obj);
                int iOooO0Oo = OooO0Oo(obj);
                try {
                    oo00000o.OooOOOO(this.OooOo0);
                    oo00000o.OooOOOO(iOooO0Oo);
                    int i2 = 0;
                    switch (this.OooOOoo) {
                        case 1:
                            while (i2 < length) {
                                oo00000o.OooO0O0(Array.getDouble(obj, i2));
                                i2++;
                            }
                            return;
                        case 2:
                            while (i2 < length) {
                                oo00000o.OooO0O0(Array.getFloat(obj, i2));
                                i2++;
                            }
                            return;
                        case 3:
                            while (i2 < length) {
                                oo00000o.OooO(Array.getLong(obj, i2));
                                i2++;
                            }
                            return;
                        case 4:
                            while (i2 < length) {
                                oo00000o.OooOOO(Array.getLong(obj, i2));
                                i2++;
                            }
                            return;
                        case 5:
                            while (i2 < length) {
                                oo00000o.OooOO0o(Array.getInt(obj, i2));
                                i2++;
                            }
                            return;
                        case 6:
                            while (i2 < length) {
                                oo00000o.OooO0oo(Array.getLong(obj, i2));
                                i2++;
                            }
                            return;
                        case 7:
                            while (i2 < length) {
                                oo00000o.OooOO0O(Array.getInt(obj, i2));
                                i2++;
                            }
                            return;
                        case 8:
                            while (i2 < length) {
                                oo00000o.OooO0O0(Array.getBoolean(obj, i2));
                                i2++;
                            }
                            return;
                        case 9:
                        case 10:
                        case 11:
                        case 12:
                        default:
                            throw new IllegalArgumentException("Unpackable type " + this.OooOOoo);
                        case 13:
                            while (i2 < length) {
                                oo00000o.OooOOo(Array.getInt(obj, i2));
                                i2++;
                            }
                            return;
                        case 14:
                            while (i2 < length) {
                                oo00000o.OooOO0(Array.getInt(obj, i2));
                                i2++;
                            }
                            return;
                        case 15:
                            while (i2 < length) {
                                oo00000o.OooOOOo(Array.getInt(obj, i2));
                                i2++;
                            }
                            return;
                        case 16:
                            while (i2 < length) {
                                oo00000o.OooOO0o(Array.getLong(obj, i2));
                                i2++;
                            }
                            return;
                        case 17:
                            while (i2 < length) {
                                oo00000o.OooOOo0(Array.getInt(obj, i2));
                                i2++;
                            }
                            return;
                        case 18:
                            while (i2 < length) {
                                oo00000o.OooOOO0(Array.getLong(obj, i2));
                                i2++;
                            }
                            return;
                    }
                } catch (IOException e) {
                    throw new IllegalStateException(e);
                }
            }
            throw new IllegalArgumentException("Unexpected repeated extension tag " + this.OooOo0 + ", unequal to both non-packed variant " + this.OooOo0o + " and packed variant " + this.OooOo);
        }

        @Override // com.ubixnow.ooooo.oO0000Oo
        public int OooO00o(Object obj) {
            int i = this.OooOo0;
            if (i == this.OooOo0o) {
                return super.OooO00o(obj);
            }
            if (i == this.OooOo) {
                int iOooO0Oo = OooO0Oo(obj);
                return iOooO0Oo + oO00000o.OooO0Oo(iOooO0Oo) + oO00000o.OooO0Oo(this.OooOo0);
            }
            throw new IllegalArgumentException("Unexpected repeated extension tag " + this.OooOo0 + ", unequal to both non-packed variant " + this.OooOo0o + " and packed variant " + this.OooOo);
        }
    }

    public static <M extends oO0000O<M>, T> oO0000Oo<M, T> OooO00o(int i, Class<T> cls, long j, long j2, long j3) {
        return new OooO0O0(i, cls, (int) j, true, (int) j2, (int) j3);
    }

    public void OooO0OO(Object obj, oO00000o oo00000o) throws IOException {
        if (this.OooOo0O) {
            OooO00o(obj, oo00000o);
        } else {
            OooO0O0(obj, oo00000o);
        }
    }

    private T OooO00o(List<oO0Oo0oo> list) {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            oO0Oo0oo oo0oo0oo = list.get(i);
            if (oo0oo0oo.OooO0O0.length != 0) {
                OooO00o(oo0oo0oo, arrayList);
            }
        }
        int size = arrayList.size();
        if (size == 0) {
            return null;
        }
        Class<T> cls = this.OooOo00;
        T tCast = cls.cast(Array.newInstance(cls.getComponentType(), size));
        for (int i2 = 0; i2 < size; i2++) {
            Array.set(tCast, i2, arrayList.get(i2));
        }
        return tCast;
    }

    public void OooO0O0(Object obj, oO00000o oo00000o) {
        try {
            oo00000o.OooOOOO(this.OooOo0);
            int i = this.OooOOoo;
            if (i == 10) {
                int iOooO00o = oO000OOo.OooO00o(this.OooOo0);
                oo00000o.OooO0OO((oO0o0o) obj);
                oo00000o.OooOO0o(iOooO00o, 4);
            } else {
                if (i == 11) {
                    oo00000o.OooO0Oo((oO0o0o) obj);
                    return;
                }
                throw new IllegalArgumentException("Unknown type " + this.OooOOoo);
            }
        } catch (IOException e) {
            throw new IllegalStateException(e);
        }
    }

    public int OooO0OO(Object obj) {
        int iOooO00o = oO000OOo.OooO00o(this.OooOo0);
        int i = this.OooOOoo;
        if (i == 10) {
            return oO00000o.OooO00o(iOooO00o, (oO0o0o) obj);
        }
        if (i == 11) {
            return oO00000o.OooO0O0(iOooO00o, (oO0o0o) obj);
        }
        throw new IllegalArgumentException("Unknown type " + this.OooOOoo);
    }

    public Object OooO00o(oO00000 oo00000) {
        Class componentType = this.OooOo0O ? this.OooOo00.getComponentType() : this.OooOo00;
        try {
            int i = this.OooOOoo;
            if (i == 10) {
                oO0o0o oo0o0o = (oO0o0o) componentType.newInstance();
                oo00000.OooO00o(oo0o0o, oO000OOo.OooO00o(this.OooOo0));
                return oo0o0o;
            }
            if (i == 11) {
                oO0o0o oo0o0o2 = (oO0o0o) componentType.newInstance();
                oo00000.OooO00o(oo0o0o2);
                return oo0o0o2;
            }
            throw new IllegalArgumentException("Unknown type " + this.OooOOoo);
        } catch (IOException e) {
            throw new IllegalArgumentException("Error reading extension field", e);
        } catch (IllegalAccessException e2) {
            throw new IllegalArgumentException("Error creating instance of class " + componentType, e2);
        } catch (InstantiationException e3) {
            throw new IllegalArgumentException("Error creating instance of class " + componentType, e3);
        }
    }

    public int OooO0O0(Object obj) {
        if (this.OooOo0O) {
            return OooO00o(obj);
        }
        return OooO0OO(obj);
    }

    public void OooO00o(oO0Oo0oo oo0oo0oo, List<Object> list) {
        list.add(OooO00o(oO00000.OooO00o(oo0oo0oo.OooO0O0)));
    }

    public void OooO00o(Object obj, oO00000o oo00000o) {
        int length = Array.getLength(obj);
        for (int i = 0; i < length; i++) {
            Object obj2 = Array.get(obj, i);
            if (obj2 != null) {
                OooO0O0(obj2, oo00000o);
            }
        }
    }

    public int OooO00o(Object obj) {
        int length = Array.getLength(obj);
        int iOooO0OO = 0;
        for (int i = 0; i < length; i++) {
            if (Array.get(obj, i) != null) {
                iOooO0OO += OooO0OO(Array.get(obj, i));
            }
        }
        return iOooO0OO;
    }
}
