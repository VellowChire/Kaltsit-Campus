package com.smartdigimkt.p1391q2;

import android.text.TextUtils;
import android.util.Xml;
import com.alibaba.dingpaas.aim.AIMFileMimeType;
import com.smartdigimkt.p1384p2.AbstractC18465l;
import com.smartdigimkt.p1384p2.C18456c;
import com.smartdigimkt.p1397r2.C18769a;
import com.smartdigimkt.p1397r2.C18776d0;
import com.smartdigimkt.p1397r2.C18777e;
import com.smartdigimkt.p1397r2.C18778e0;
import com.smartdigimkt.p1397r2.C18780g;
import com.smartdigimkt.p1397r2.C18782i;
import com.smartdigimkt.p1397r2.C18792s;
import com.smartdigimkt.p1397r2.C18793t;
import com.smartdigimkt.p1397r2.C18794u;
import com.smartdigimkt.p1397r2.C18796w;
import com.smartdigimkt.p1397r2.C18799z;
import java.io.StringReader;
import java.util.ArrayList;
import java.util.Iterator;
import org.xmlpull.v1.XmlPullParser;

/* JADX INFO: renamed from: com.smartdigimkt.q2.c */
/* JADX INFO: loaded from: classes6.dex */
public final class C18495c extends AbstractC18493a {

    /* JADX INFO: renamed from: f */
    public static final String[] f68341f = {"video/mp4", "video/3gpp", "video/webm", AIMFileMimeType.MT_VIDEO_MKV};

    /* JADX INFO: renamed from: a */
    public volatile C18495c f68342a;

    /* JADX INFO: renamed from: e */
    public final C18799z f68346e;

    /* JADX INFO: renamed from: b */
    public final ArrayList f68343b = new ArrayList();

    /* JADX INFO: renamed from: d */
    public final ArrayList f68345d = new ArrayList();

    /* JADX INFO: renamed from: c */
    public final ArrayList f68344c = new ArrayList();

    public C18495c(String str) throws C18456c {
        int iIndexOf;
        String strSubstring = null;
        if (str != null) {
            try {
                if (!str.isEmpty() && (iIndexOf = str.indexOf("<")) > 0) {
                    strSubstring = str.substring(iIndexOf);
                }
            } catch (Throwable th) {
                throw new C18456c(th.getLocalizedMessage());
            }
        }
        str = strSubstring != null ? strSubstring : str;
        XmlPullParser xmlPullParserNewPullParser = Xml.newPullParser();
        xmlPullParserNewPullParser.setFeature("http://xmlpull.org/v1/doc/features.html#process-namespaces", false);
        xmlPullParserNewPullParser.setInput(new StringReader(str));
        xmlPullParserNewPullParser.nextTag();
        this.f68346e = new C18799z(xmlPullParserNewPullParser);
    }

    /* JADX INFO: renamed from: a */
    public static ArrayList m77483a(C18799z c18799z) {
        ArrayList<C18782i> arrayList;
        C18769a c18769a = (C18769a) c18799z.f68805a.get(0);
        C18792s c18792s = c18769a.f68766a;
        if (c18792s != null) {
            ArrayList arrayList2 = c18792s.f68790e;
            if (arrayList2 == null) {
                return null;
            }
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                C18793t c18793t = ((C18782i) it.next()).f68783a;
                if (c18793t != null) {
                    return c18793t.f68794d;
                }
            }
            return null;
        }
        C18778e0 c18778e0 = c18769a.f68767b;
        if (c18778e0 == null || (arrayList = c18778e0.f68775c) == null) {
            return null;
        }
        for (C18782i c18782i : arrayList) {
            C18793t c18793t2 = c18782i.f68783a;
            if (c18793t2 != null) {
                return c18793t2.f68794d;
            }
            C18796w c18796w = c18782i.f68785c;
            if (c18796w != null) {
                return c18796w.f68801b;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public final String m77486b(C18495c c18495c) {
        C18776d0 c18776d0;
        C18777e c18777e;
        if (this.f68342a != null) {
            return this.f68342a.m77486b(this.f68342a);
        }
        ArrayList arrayList = ((C18769a) c18495c.f68346e.f68805a.get(0)).f68766a.f68790e;
        if (arrayList == null) {
            return null;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            C18793t c18793t = ((C18782i) it.next()).f68783a;
            if (c18793t != null && (c18776d0 = c18793t.f68795e) != null && (c18777e = c18776d0.f68770a) != null) {
                return c18777e.f68768a;
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0055  */
    /* JADX INFO: renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m77487c(C18495c c18495c) {
        ArrayList arrayList;
        C18776d0 c18776d0;
        ArrayList arrayList2;
        C18776d0 c18776d02;
        C18769a c18769a = (C18769a) c18495c.f68346e.f68805a.get(0);
        C18792s c18792s = c18769a.f68766a;
        if (c18792s != null) {
            ArrayList arrayList3 = c18792s.f68790e;
            if (arrayList3 != null) {
                Iterator it = arrayList3.iterator();
                while (it.hasNext()) {
                    C18793t c18793t = ((C18782i) it.next()).f68783a;
                    if (c18793t != null && (c18776d02 = c18793t.f68795e) != null && (arrayList2 = c18776d02.f68771b) != null) {
                        break;
                    }
                }
                arrayList2 = null;
            } else {
                arrayList2 = null;
            }
        } else {
            C18778e0 c18778e0 = c18769a.f68767b;
            if (c18778e0 != null && (arrayList = c18778e0.f68775c) != null) {
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    C18793t c18793t2 = ((C18782i) it2.next()).f68783a;
                    if (c18793t2 != null && (c18776d0 = c18793t2.f68795e) != null && (arrayList2 = c18776d0.f68771b) != null) {
                        break;
                    }
                }
                arrayList2 = null;
            }
        }
        if (arrayList2 != null) {
            this.f68344c.addAll(arrayList2);
        }
        if (c18495c.f68342a != null) {
            m77487c(c18495c.f68342a);
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m77488d(C18495c c18495c) {
        ArrayList arrayList;
        C18769a c18769a = (C18769a) c18495c.f68346e.f68805a.get(0);
        C18792s c18792s = c18769a.f68766a;
        ArrayList arrayList2 = null;
        if (c18792s != null) {
            arrayList = c18792s.f68789d;
        } else {
            C18778e0 c18778e0 = c18769a.f68767b;
            arrayList = c18778e0 != null ? c18778e0.f68774b : null;
        }
        if (arrayList != null) {
            ArrayList arrayList3 = this.f68345d;
            C18769a c18769a2 = (C18769a) c18495c.f68346e.f68805a.get(0);
            C18792s c18792s2 = c18769a2.f68766a;
            if (c18792s2 != null) {
                arrayList2 = c18792s2.f68789d;
            } else {
                C18778e0 c18778e02 = c18769a2.f68767b;
                if (c18778e02 != null) {
                    arrayList2 = c18778e02.f68774b;
                }
            }
            arrayList3.addAll(arrayList2);
        }
        if (c18495c.f68342a != null) {
            m77488d(c18495c.f68342a);
        }
    }

    /* JADX INFO: renamed from: e */
    public final String m77489e(C18495c c18495c) {
        C18792s c18792s;
        ArrayList arrayList;
        if (this.f68342a != null) {
            return this.f68342a.m77489e(c18495c);
        }
        C18769a c18769a = (C18769a) c18495c.f68346e.f68805a.get(0);
        if (c18769a == null || (c18792s = c18769a.f68766a) == null || (arrayList = c18792s.f68790e) == null) {
            return null;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            C18793t c18793t = ((C18782i) it.next()).f68783a;
            if (c18793t != null) {
                return c18793t.f68791a;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: f */
    public final String m77490f(C18495c c18495c) {
        C18792s c18792s;
        ArrayList arrayList;
        if (this.f68342a != null) {
            return this.f68342a.m77490f(c18495c);
        }
        C18769a c18769a = (C18769a) c18495c.f68346e.f68805a.get(0);
        if (c18769a == null || (c18792s = c18769a.f68766a) == null || (arrayList = c18792s.f68790e) == null) {
            return null;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            C18793t c18793t = ((C18782i) it.next()).f68783a;
            if (c18793t != null) {
                return c18793t.f68792b.f68769a;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public static Integer m77482a(C18780g c18780g) {
        if (c18780g == null) {
            return null;
        }
        if (c18780g.f68780e != null) {
            return 1;
        }
        if (c18780g.f68778c != null) {
            return 2;
        }
        return c18780g.f68779d != null ? 3 : null;
    }

    /* JADX INFO: renamed from: a */
    public final String m77484a(C18495c c18495c, int i) {
        ArrayList<C18794u> arrayList;
        ArrayList arrayList2 = new ArrayList();
        if (this.f68342a != null) {
            this.f68342a.m77484a(this.f68342a, i);
        } else {
            Iterator it = ((C18769a) c18495c.f68346e.f68805a.get(0)).f68766a.f68790e.iterator();
            while (it.hasNext()) {
                C18793t c18793t = ((C18782i) it.next()).f68783a;
                if (c18793t != null && (arrayList = c18793t.f68793c) != null) {
                    for (C18794u c18794u : arrayList) {
                        String str = c18794u.f68797b;
                        if (!TextUtils.isEmpty(str)) {
                            int i2 = 0;
                            while (true) {
                                String[] strArr = f68341f;
                                if (i2 >= 4) {
                                    break;
                                }
                                if (str.equalsIgnoreCase(strArr[i2])) {
                                    arrayList2.add(c18794u);
                                    break;
                                }
                                i2++;
                            }
                        }
                    }
                    if (arrayList2.size() == 0) {
                        return null;
                    }
                    int i3 = 0;
                    int i4 = 0;
                    int i5 = 0;
                    while (true) {
                        if (i3 >= arrayList2.size()) {
                            i3 = i5;
                            break;
                        }
                        C18794u c18794u2 = (C18794u) arrayList2.get(i3);
                        int i6 = AbstractC18465l.m77435a(c18794u2.f68798c) ? 0 : Integer.parseInt(c18794u2.f68798c);
                        if (i6 == i) {
                            break;
                        }
                        int iAbs = Math.abs(i - i6);
                        if (i4 == 0 || iAbs < i4) {
                            i5 = i3;
                            i4 = iAbs;
                        }
                        i3++;
                    }
                    return ((C18794u) arrayList2.get(i3)).f68796a;
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public final void m77485a(C18495c c18495c) {
        if (m77483a(c18495c.f68346e) != null) {
            this.f68343b.addAll(m77483a(c18495c.f68346e));
        }
        if (c18495c.f68342a != null) {
            m77485a(c18495c.f68342a);
        }
    }

    /* JADX INFO: renamed from: a */
    public static int m77481a(C18780g c18780g, C18780g c18780g2) {
        if (c18780g == null && c18780g2 == null) {
            throw new IllegalArgumentException("No companions to compare");
        }
        if (c18780g == null) {
            return 2;
        }
        if (c18780g2 == null) {
            return 1;
        }
        Integer numM77482a = m77482a(c18780g);
        Integer numM77482a2 = m77482a(c18780g2);
        if (numM77482a == null && numM77482a2 == null) {
            throw new IllegalArgumentException("No companion resources to compare");
        }
        if (numM77482a == null) {
            return 2;
        }
        if (numM77482a2 == null || numM77482a.intValue() < numM77482a2.intValue()) {
            return 1;
        }
        if (numM77482a.intValue() > numM77482a2.intValue()) {
            return 2;
        }
        String str = c18780g.f68776a;
        String str2 = c18780g.f68777b;
        int i = (AbstractC18465l.m77435a(str) ? 0 : Integer.parseInt(str)) * (AbstractC18465l.m77435a(str2) ? 0 : Integer.parseInt(str2));
        String str3 = c18780g2.f68776a;
        String str4 = c18780g2.f68777b;
        int i2 = (AbstractC18465l.m77435a(str3) ? 0 : Integer.parseInt(str3)) * (AbstractC18465l.m77435a(str4) ? 0 : Integer.parseInt(str4));
        if (i < i2) {
            return 2;
        }
        return i > i2 ? 1 : 0;
    }
}
