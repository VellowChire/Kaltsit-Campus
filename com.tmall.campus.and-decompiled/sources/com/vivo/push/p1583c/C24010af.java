package com.vivo.push.p1583c;

import com.autonavi.base.amap.mapcore.tools.GLMapStaticValue;
import com.kwad.library.solder.lib.ext.PluginError;
import com.vivo.push.AbstractC24057o;
import com.vivo.push.AbstractRunnableC24052l;

/* JADX INFO: renamed from: com.vivo.push.c.af */
/* JADX INFO: compiled from: PushClientTaskFactory.java */
/* JADX INFO: loaded from: classes8.dex */
public final class C24010af {
    /* JADX INFO: renamed from: a */
    public static AbstractRunnableC24052l m83442a(AbstractC24057o abstractC24057o) {
        AbstractRunnableC24052l c24009ae;
        int iM83566b = abstractC24057o.m83566b();
        if (iM83566b == 20) {
            c24009ae = new C24009ae(abstractC24057o);
        } else if (iM83566b == 100) {
            c24009ae = new C24013b(abstractC24057o);
        } else if (iM83566b != 101) {
            switch (iM83566b) {
                case 0:
                    break;
                case 1:
                    c24009ae = new C24037z(abstractC24057o);
                    break;
                case 2:
                    c24009ae = new C24019h(abstractC24057o);
                    break;
                case 3:
                    c24009ae = new C24027p(abstractC24057o);
                    break;
                case 4:
                    c24009ae = new C24029r(abstractC24057o);
                    break;
                case 5:
                    c24009ae = new C24032u(abstractC24057o);
                    break;
                case 6:
                    c24009ae = new C24034w(abstractC24057o);
                    break;
                case 7:
                    c24009ae = new C24025n(abstractC24057o);
                    break;
                case 8:
                    c24009ae = new C24023l(abstractC24057o);
                    break;
                case 9:
                    c24009ae = new C24018g(abstractC24057o);
                    break;
                case 10:
                    c24009ae = new C24015d(abstractC24057o);
                    break;
                case 11:
                    c24009ae = new C24007ac(abstractC24057o);
                    break;
                case 12:
                    c24009ae = new C24017f(abstractC24057o);
                    break;
                default:
                    switch (iM83566b) {
                        case 2000:
                        case 2001:
                        case 2002:
                        case 2003:
                        case 2004:
                        case 2005:
                        case 2008:
                        case PluginError.ERROR_UPD_FILE_NOT_FOUND /* 2009 */:
                        case 2010:
                        case GLMapStaticValue.MAP_PARAMETERNAME_SATELLITE /* 2011 */:
                        case GLMapStaticValue.AM_PARAMETERNAME_SETISSTIMAP /* 2012 */:
                        case GLMapStaticValue.AM_PARAMETERNAME_MAPMODESTATE /* 2013 */:
                        case 2014:
                        case 2015:
                            break;
                        case 2006:
                            c24009ae = new C24004a(abstractC24057o);
                            break;
                        case 2007:
                            c24009ae = new C24012ah(abstractC24057o);
                            break;
                        default:
                            return null;
                    }
                    break;
            }
            c24009ae = new C24011ag(abstractC24057o);
        } else {
            c24009ae = new C24014c(abstractC24057o);
        }
        return c24009ae;
    }

    /* JADX INFO: renamed from: b */
    public static AbstractC24036y m83443b(AbstractC24057o abstractC24057o) {
        AbstractC24036y c24009ae;
        int iM83566b = abstractC24057o.m83566b();
        if (iM83566b == 20) {
            c24009ae = new C24009ae(abstractC24057o);
        } else if (iM83566b != 2016) {
            switch (iM83566b) {
                case 1:
                    c24009ae = new C24037z(abstractC24057o);
                    break;
                case 2:
                    c24009ae = new C24019h(abstractC24057o);
                    break;
                case 3:
                    c24009ae = new C24027p(abstractC24057o);
                    break;
                case 4:
                    c24009ae = new C24029r(abstractC24057o);
                    break;
                case 5:
                    c24009ae = new C24032u(abstractC24057o);
                    break;
                case 6:
                    c24009ae = new C24034w(abstractC24057o);
                    break;
                case 7:
                    c24009ae = new C24025n(abstractC24057o);
                    break;
                case 8:
                    c24009ae = new C24023l(abstractC24057o);
                    break;
                case 9:
                    c24009ae = new C24018g(abstractC24057o);
                    break;
                case 10:
                    c24009ae = new C24015d(abstractC24057o);
                    break;
                case 11:
                    c24009ae = new C24007ac(abstractC24057o);
                    break;
                default:
                    return null;
            }
        } else {
            c24009ae = new C24022k(abstractC24057o);
        }
        return c24009ae;
    }
}
