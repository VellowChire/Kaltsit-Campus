package com.smartdigimkt.p1384p2;

import android.content.Context;
import android.text.TextUtils;
import com.anythink.core.common.p121h.AbstractC4683y;
import com.smartdigimkt.p1297b3.C17539f;
import com.smartdigimkt.p1297b3.RunnableC17538e;
import com.smartdigimkt.p1327g.AbstractC17895u;
import com.smartdigimkt.p1331g3.C17980d;
import com.smartdigimkt.p1331g3.C17993q;
import com.smartdigimkt.p1337h3.C18016a;
import com.smartdigimkt.p1343i3.C18073b;
import com.smartdigimkt.p1343i3.C18081j;
import com.smartdigimkt.p1391q2.AbstractC18493a;
import com.smartdigimkt.p1391q2.AbstractC18494b;
import com.smartdigimkt.p1391q2.C18495c;
import com.smartdigimkt.p1397r2.C18769a;
import com.smartdigimkt.p1397r2.C18771b;
import com.smartdigimkt.p1397r2.C18779f;
import com.smartdigimkt.p1397r2.C18780g;
import com.smartdigimkt.p1397r2.C18781h;
import com.smartdigimkt.p1397r2.C18782i;
import com.smartdigimkt.p1397r2.C18784k;
import com.smartdigimkt.p1397r2.C18786m;
import com.smartdigimkt.p1397r2.C18791r;
import com.smartdigimkt.p1397r2.C18792s;
import com.smartdigimkt.p1397r2.C18794u;
import com.smartdigimkt.p1397r2.C18798y;
import com.smartdigimkt.p1435x3.C19202e;
import com.smartdigimkt.p1442y4.AbstractC19244h;
import com.smartdigimkt.p1442y4.AbstractC19247k;
import com.taobao.android.weex_framework.util.AtomString;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.Locale;
import java.util.TimeZone;
import org.json.JSONArray;

/* JADX INFO: renamed from: com.smartdigimkt.p2.k */
/* JADX INFO: loaded from: classes6.dex */
public final class C18464k {

    /* JADX INFO: renamed from: j */
    public static final /* synthetic */ int f68250j = 0;

    /* JADX INFO: renamed from: a */
    public final Context f68251a;

    /* JADX INFO: renamed from: b */
    public final C18073b f68252b;

    /* JADX INFO: renamed from: c */
    public final C18016a f68253c;

    /* JADX INFO: renamed from: e */
    public InterfaceC18463j f68255e;

    /* JADX INFO: renamed from: f */
    public C18459f f68256f;

    /* JADX INFO: renamed from: g */
    public long f68257g;

    /* JADX INFO: renamed from: i */
    public boolean f68259i = true;

    /* JADX INFO: renamed from: d */
    public final C18460g f68254d = new C18460g(this);

    /* JADX INFO: renamed from: h */
    public int f68258h = -1;

    public C18464k(Context context, C18073b c18073b, C18016a c18016a) {
        this.f68251a = context;
        this.f68252b = c18073b;
        this.f68253c = c18016a;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Can't wrap try/catch for region: R(48:(8:326|12|(1:21)(1:18)|22|(1:29)(1:28)|30|(1:37)(1:36)|38)|(6:42|340|43|(2:45|(2:47|(4:49|(1:54)(1:66)|(1:(1:(2:70|(1:72)(1:73))(1:75))(1:76))(1:77)|74)(4:57|(1:59)(0)|(0)(0)|74))(4:60|(1:62)(0)|(0)(0)|74))(4:63|(1:65)(0)|(0)(0)|74)|297|(1:(4:300|(3:302|(1:304)|305)|306|377)(2:307|378))(1:376))|78|(1:80)(4:81|330|82|(1:88)(1:90))|316|91|92|322|93|94|95|324|98|99|328|100|101|102|104|105|334|106|107|(1:109)(4:110|(4:113|(3:117|136|370)(5:118|(10:318|121|122|342|123|124|(2:126|373)(2:132|372)|133|119|344)|371|134|369)|135|111)|368|137)|138|139|(1:180)(8:143|(2:145|(3:147|(1:149)(1:150)|151)(1:152))(3:153|(1:155)|156)|157|(1:159)|160|(28:162|(3:165|(2:349|167)(1:168)|163)|348|169|(1:173)|332|174|336|175|176|181|(1:183)|184|(1:186)|187|(1:189)|190|(1:192)|(1:194)|(1:196)|197|(1:199)|200|(3:202|(1:204)|(1:206))|207|(1:209)|210|(10:212|(4:215|(3:351|217|354)(1:353)|352|213)|350|218|219|346|220|221|223|(14:225|(4:228|(3:356|230|359)(1:358)|357|226)|355|231|(1:237)(1:236)|320|238|239|241|(1:243)|244|(6:246|(4:249|(3:364|251|367)(1:366)|365|247)|363|252|(2:254|SW:255)(0)|292)|360|293)(6:241|(0)|244|(0)|360|293))(2:223|(0)(0)))(25:169|(2:171|173)|332|174|336|175|176|181|(0)|184|(0)|187|(0)|190|(0)|(0)|(0)|197|(0)|200|(0)|207|(0)|210|(0)(0))|297|(0)(0))|179|181|(0)|184|(0)|187|(0)|190|(0)|(0)|(0)|197|(0)|200|(0)|207|(0)|210|(0)(0)|297|(0)(0)) */
    /* JADX WARN: Can't wrap try/catch for region: R(55:326|12|(1:21)(1:18)|22|(1:29)(1:28)|30|(1:37)(1:36)|38|(6:42|340|43|(2:45|(2:47|(4:49|(1:54)(1:66)|(1:(1:(2:70|(1:72)(1:73))(1:75))(1:76))(1:77)|74)(4:57|(1:59)(0)|(0)(0)|74))(4:60|(1:62)(0)|(0)(0)|74))(4:63|(1:65)(0)|(0)(0)|74)|297|(1:(4:300|(3:302|(1:304)|305)|306|377)(2:307|378))(1:376))|78|(1:80)(4:81|330|82|(1:88)(1:90))|316|91|92|322|93|94|95|324|98|99|328|100|101|102|104|105|334|106|107|(1:109)(4:110|(4:113|(3:117|136|370)(5:118|(10:318|121|122|342|123|124|(2:126|373)(2:132|372)|133|119|344)|371|134|369)|135|111)|368|137)|138|139|(1:180)(8:143|(2:145|(3:147|(1:149)(1:150)|151)(1:152))(3:153|(1:155)|156)|157|(1:159)|160|(28:162|(3:165|(2:349|167)(1:168)|163)|348|169|(1:173)|332|174|336|175|176|181|(1:183)|184|(1:186)|187|(1:189)|190|(1:192)|(1:194)|(1:196)|197|(1:199)|200|(3:202|(1:204)|(1:206))|207|(1:209)|210|(10:212|(4:215|(3:351|217|354)(1:353)|352|213)|350|218|219|346|220|221|223|(14:225|(4:228|(3:356|230|359)(1:358)|357|226)|355|231|(1:237)(1:236)|320|238|239|241|(1:243)|244|(6:246|(4:249|(3:364|251|367)(1:366)|365|247)|363|252|(2:254|SW:255)(0)|292)|360|293)(6:241|(0)|244|(0)|360|293))(2:223|(0)(0)))(25:169|(2:171|173)|332|174|336|175|176|181|(0)|184|(0)|187|(0)|190|(0)|(0)|(0)|197|(0)|200|(0)|207|(0)|210|(0)(0))|297|(0)(0))|179|181|(0)|184|(0)|187|(0)|190|(0)|(0)|(0)|197|(0)|200|(0)|207|(0)|210|(0)(0)|297|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x01b4, code lost:
    
        r4 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0050, code lost:
    
        r21 = "-3";
     */
    /* JADX WARN: Code restructure failed: missing block: B:295:0x04d4, code lost:
    
        r21 = "-3";
        r4 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x0187, code lost:
    
        r21 = "-3";
        r4 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x018c, code lost:
    
        r9 = 0;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:255:0x041e. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:183:0x02ea A[Catch: all -> 0x00da, TryCatch #14 {all -> 0x00da, blocks: (B:138:0x022f, B:141:0x023d, B:143:0x0243, B:157:0x027d, B:159:0x0281, B:160:0x0286, B:162:0x028a, B:163:0x028e, B:165:0x0294, B:171:0x02b3, B:173:0x02bd, B:181:0x02e4, B:183:0x02ea, B:184:0x02ee, B:186:0x02f4, B:187:0x02f8, B:189:0x02fe, B:192:0x0308, B:194:0x030e, B:196:0x0314, B:197:0x0318, B:199:0x031e, B:200:0x0327, B:202:0x032d, B:204:0x0333, B:206:0x0337, B:207:0x0339, B:209:0x033f, B:210:0x0343, B:212:0x0347, B:213:0x0352, B:215:0x0358, B:217:0x0366, B:218:0x036c, B:221:0x0371, B:223:0x0381, B:225:0x0385, B:226:0x0390, B:228:0x0396, B:230:0x03a4, B:231:0x03aa, B:233:0x03ae, B:239:0x03b9, B:241:0x03c9, B:243:0x03cf, B:244:0x03db, B:246:0x03e5, B:247:0x03f2, B:249:0x03f8, B:251:0x040e, B:252:0x0414, B:254:0x041a, B:255:0x041e, B:257:0x0424, B:260:0x0429, B:261:0x0436, B:264:0x043b, B:265:0x0448, B:268:0x044d, B:269:0x045a, B:272:0x045f, B:273:0x046c, B:276:0x0471, B:277:0x047e, B:280:0x0483, B:281:0x0490, B:284:0x0495, B:285:0x04a3, B:288:0x04a8, B:289:0x04b6, B:150:0x0259, B:152:0x025e, B:153:0x0266, B:155:0x0273, B:119:0x01f3, B:121:0x01f9, B:123:0x0201, B:133:0x0219, B:131:0x0214), top: B:344:0x01f3 }] */
    /* JADX WARN: Removed duplicated region for block: B:186:0x02f4 A[Catch: all -> 0x00da, TryCatch #14 {all -> 0x00da, blocks: (B:138:0x022f, B:141:0x023d, B:143:0x0243, B:157:0x027d, B:159:0x0281, B:160:0x0286, B:162:0x028a, B:163:0x028e, B:165:0x0294, B:171:0x02b3, B:173:0x02bd, B:181:0x02e4, B:183:0x02ea, B:184:0x02ee, B:186:0x02f4, B:187:0x02f8, B:189:0x02fe, B:192:0x0308, B:194:0x030e, B:196:0x0314, B:197:0x0318, B:199:0x031e, B:200:0x0327, B:202:0x032d, B:204:0x0333, B:206:0x0337, B:207:0x0339, B:209:0x033f, B:210:0x0343, B:212:0x0347, B:213:0x0352, B:215:0x0358, B:217:0x0366, B:218:0x036c, B:221:0x0371, B:223:0x0381, B:225:0x0385, B:226:0x0390, B:228:0x0396, B:230:0x03a4, B:231:0x03aa, B:233:0x03ae, B:239:0x03b9, B:241:0x03c9, B:243:0x03cf, B:244:0x03db, B:246:0x03e5, B:247:0x03f2, B:249:0x03f8, B:251:0x040e, B:252:0x0414, B:254:0x041a, B:255:0x041e, B:257:0x0424, B:260:0x0429, B:261:0x0436, B:264:0x043b, B:265:0x0448, B:268:0x044d, B:269:0x045a, B:272:0x045f, B:273:0x046c, B:276:0x0471, B:277:0x047e, B:280:0x0483, B:281:0x0490, B:284:0x0495, B:285:0x04a3, B:288:0x04a8, B:289:0x04b6, B:150:0x0259, B:152:0x025e, B:153:0x0266, B:155:0x0273, B:119:0x01f3, B:121:0x01f9, B:123:0x0201, B:133:0x0219, B:131:0x0214), top: B:344:0x01f3 }] */
    /* JADX WARN: Removed duplicated region for block: B:189:0x02fe A[Catch: all -> 0x00da, TryCatch #14 {all -> 0x00da, blocks: (B:138:0x022f, B:141:0x023d, B:143:0x0243, B:157:0x027d, B:159:0x0281, B:160:0x0286, B:162:0x028a, B:163:0x028e, B:165:0x0294, B:171:0x02b3, B:173:0x02bd, B:181:0x02e4, B:183:0x02ea, B:184:0x02ee, B:186:0x02f4, B:187:0x02f8, B:189:0x02fe, B:192:0x0308, B:194:0x030e, B:196:0x0314, B:197:0x0318, B:199:0x031e, B:200:0x0327, B:202:0x032d, B:204:0x0333, B:206:0x0337, B:207:0x0339, B:209:0x033f, B:210:0x0343, B:212:0x0347, B:213:0x0352, B:215:0x0358, B:217:0x0366, B:218:0x036c, B:221:0x0371, B:223:0x0381, B:225:0x0385, B:226:0x0390, B:228:0x0396, B:230:0x03a4, B:231:0x03aa, B:233:0x03ae, B:239:0x03b9, B:241:0x03c9, B:243:0x03cf, B:244:0x03db, B:246:0x03e5, B:247:0x03f2, B:249:0x03f8, B:251:0x040e, B:252:0x0414, B:254:0x041a, B:255:0x041e, B:257:0x0424, B:260:0x0429, B:261:0x0436, B:264:0x043b, B:265:0x0448, B:268:0x044d, B:269:0x045a, B:272:0x045f, B:273:0x046c, B:276:0x0471, B:277:0x047e, B:280:0x0483, B:281:0x0490, B:284:0x0495, B:285:0x04a3, B:288:0x04a8, B:289:0x04b6, B:150:0x0259, B:152:0x025e, B:153:0x0266, B:155:0x0273, B:119:0x01f3, B:121:0x01f9, B:123:0x0201, B:133:0x0219, B:131:0x0214), top: B:344:0x01f3 }] */
    /* JADX WARN: Removed duplicated region for block: B:192:0x0308 A[Catch: all -> 0x00da, TryCatch #14 {all -> 0x00da, blocks: (B:138:0x022f, B:141:0x023d, B:143:0x0243, B:157:0x027d, B:159:0x0281, B:160:0x0286, B:162:0x028a, B:163:0x028e, B:165:0x0294, B:171:0x02b3, B:173:0x02bd, B:181:0x02e4, B:183:0x02ea, B:184:0x02ee, B:186:0x02f4, B:187:0x02f8, B:189:0x02fe, B:192:0x0308, B:194:0x030e, B:196:0x0314, B:197:0x0318, B:199:0x031e, B:200:0x0327, B:202:0x032d, B:204:0x0333, B:206:0x0337, B:207:0x0339, B:209:0x033f, B:210:0x0343, B:212:0x0347, B:213:0x0352, B:215:0x0358, B:217:0x0366, B:218:0x036c, B:221:0x0371, B:223:0x0381, B:225:0x0385, B:226:0x0390, B:228:0x0396, B:230:0x03a4, B:231:0x03aa, B:233:0x03ae, B:239:0x03b9, B:241:0x03c9, B:243:0x03cf, B:244:0x03db, B:246:0x03e5, B:247:0x03f2, B:249:0x03f8, B:251:0x040e, B:252:0x0414, B:254:0x041a, B:255:0x041e, B:257:0x0424, B:260:0x0429, B:261:0x0436, B:264:0x043b, B:265:0x0448, B:268:0x044d, B:269:0x045a, B:272:0x045f, B:273:0x046c, B:276:0x0471, B:277:0x047e, B:280:0x0483, B:281:0x0490, B:284:0x0495, B:285:0x04a3, B:288:0x04a8, B:289:0x04b6, B:150:0x0259, B:152:0x025e, B:153:0x0266, B:155:0x0273, B:119:0x01f3, B:121:0x01f9, B:123:0x0201, B:133:0x0219, B:131:0x0214), top: B:344:0x01f3 }] */
    /* JADX WARN: Removed duplicated region for block: B:194:0x030e A[Catch: all -> 0x00da, TryCatch #14 {all -> 0x00da, blocks: (B:138:0x022f, B:141:0x023d, B:143:0x0243, B:157:0x027d, B:159:0x0281, B:160:0x0286, B:162:0x028a, B:163:0x028e, B:165:0x0294, B:171:0x02b3, B:173:0x02bd, B:181:0x02e4, B:183:0x02ea, B:184:0x02ee, B:186:0x02f4, B:187:0x02f8, B:189:0x02fe, B:192:0x0308, B:194:0x030e, B:196:0x0314, B:197:0x0318, B:199:0x031e, B:200:0x0327, B:202:0x032d, B:204:0x0333, B:206:0x0337, B:207:0x0339, B:209:0x033f, B:210:0x0343, B:212:0x0347, B:213:0x0352, B:215:0x0358, B:217:0x0366, B:218:0x036c, B:221:0x0371, B:223:0x0381, B:225:0x0385, B:226:0x0390, B:228:0x0396, B:230:0x03a4, B:231:0x03aa, B:233:0x03ae, B:239:0x03b9, B:241:0x03c9, B:243:0x03cf, B:244:0x03db, B:246:0x03e5, B:247:0x03f2, B:249:0x03f8, B:251:0x040e, B:252:0x0414, B:254:0x041a, B:255:0x041e, B:257:0x0424, B:260:0x0429, B:261:0x0436, B:264:0x043b, B:265:0x0448, B:268:0x044d, B:269:0x045a, B:272:0x045f, B:273:0x046c, B:276:0x0471, B:277:0x047e, B:280:0x0483, B:281:0x0490, B:284:0x0495, B:285:0x04a3, B:288:0x04a8, B:289:0x04b6, B:150:0x0259, B:152:0x025e, B:153:0x0266, B:155:0x0273, B:119:0x01f3, B:121:0x01f9, B:123:0x0201, B:133:0x0219, B:131:0x0214), top: B:344:0x01f3 }] */
    /* JADX WARN: Removed duplicated region for block: B:196:0x0314 A[Catch: all -> 0x00da, TryCatch #14 {all -> 0x00da, blocks: (B:138:0x022f, B:141:0x023d, B:143:0x0243, B:157:0x027d, B:159:0x0281, B:160:0x0286, B:162:0x028a, B:163:0x028e, B:165:0x0294, B:171:0x02b3, B:173:0x02bd, B:181:0x02e4, B:183:0x02ea, B:184:0x02ee, B:186:0x02f4, B:187:0x02f8, B:189:0x02fe, B:192:0x0308, B:194:0x030e, B:196:0x0314, B:197:0x0318, B:199:0x031e, B:200:0x0327, B:202:0x032d, B:204:0x0333, B:206:0x0337, B:207:0x0339, B:209:0x033f, B:210:0x0343, B:212:0x0347, B:213:0x0352, B:215:0x0358, B:217:0x0366, B:218:0x036c, B:221:0x0371, B:223:0x0381, B:225:0x0385, B:226:0x0390, B:228:0x0396, B:230:0x03a4, B:231:0x03aa, B:233:0x03ae, B:239:0x03b9, B:241:0x03c9, B:243:0x03cf, B:244:0x03db, B:246:0x03e5, B:247:0x03f2, B:249:0x03f8, B:251:0x040e, B:252:0x0414, B:254:0x041a, B:255:0x041e, B:257:0x0424, B:260:0x0429, B:261:0x0436, B:264:0x043b, B:265:0x0448, B:268:0x044d, B:269:0x045a, B:272:0x045f, B:273:0x046c, B:276:0x0471, B:277:0x047e, B:280:0x0483, B:281:0x0490, B:284:0x0495, B:285:0x04a3, B:288:0x04a8, B:289:0x04b6, B:150:0x0259, B:152:0x025e, B:153:0x0266, B:155:0x0273, B:119:0x01f3, B:121:0x01f9, B:123:0x0201, B:133:0x0219, B:131:0x0214), top: B:344:0x01f3 }] */
    /* JADX WARN: Removed duplicated region for block: B:199:0x031e A[Catch: all -> 0x00da, TryCatch #14 {all -> 0x00da, blocks: (B:138:0x022f, B:141:0x023d, B:143:0x0243, B:157:0x027d, B:159:0x0281, B:160:0x0286, B:162:0x028a, B:163:0x028e, B:165:0x0294, B:171:0x02b3, B:173:0x02bd, B:181:0x02e4, B:183:0x02ea, B:184:0x02ee, B:186:0x02f4, B:187:0x02f8, B:189:0x02fe, B:192:0x0308, B:194:0x030e, B:196:0x0314, B:197:0x0318, B:199:0x031e, B:200:0x0327, B:202:0x032d, B:204:0x0333, B:206:0x0337, B:207:0x0339, B:209:0x033f, B:210:0x0343, B:212:0x0347, B:213:0x0352, B:215:0x0358, B:217:0x0366, B:218:0x036c, B:221:0x0371, B:223:0x0381, B:225:0x0385, B:226:0x0390, B:228:0x0396, B:230:0x03a4, B:231:0x03aa, B:233:0x03ae, B:239:0x03b9, B:241:0x03c9, B:243:0x03cf, B:244:0x03db, B:246:0x03e5, B:247:0x03f2, B:249:0x03f8, B:251:0x040e, B:252:0x0414, B:254:0x041a, B:255:0x041e, B:257:0x0424, B:260:0x0429, B:261:0x0436, B:264:0x043b, B:265:0x0448, B:268:0x044d, B:269:0x045a, B:272:0x045f, B:273:0x046c, B:276:0x0471, B:277:0x047e, B:280:0x0483, B:281:0x0490, B:284:0x0495, B:285:0x04a3, B:288:0x04a8, B:289:0x04b6, B:150:0x0259, B:152:0x025e, B:153:0x0266, B:155:0x0273, B:119:0x01f3, B:121:0x01f9, B:123:0x0201, B:133:0x0219, B:131:0x0214), top: B:344:0x01f3 }] */
    /* JADX WARN: Removed duplicated region for block: B:202:0x032d A[Catch: all -> 0x00da, TryCatch #14 {all -> 0x00da, blocks: (B:138:0x022f, B:141:0x023d, B:143:0x0243, B:157:0x027d, B:159:0x0281, B:160:0x0286, B:162:0x028a, B:163:0x028e, B:165:0x0294, B:171:0x02b3, B:173:0x02bd, B:181:0x02e4, B:183:0x02ea, B:184:0x02ee, B:186:0x02f4, B:187:0x02f8, B:189:0x02fe, B:192:0x0308, B:194:0x030e, B:196:0x0314, B:197:0x0318, B:199:0x031e, B:200:0x0327, B:202:0x032d, B:204:0x0333, B:206:0x0337, B:207:0x0339, B:209:0x033f, B:210:0x0343, B:212:0x0347, B:213:0x0352, B:215:0x0358, B:217:0x0366, B:218:0x036c, B:221:0x0371, B:223:0x0381, B:225:0x0385, B:226:0x0390, B:228:0x0396, B:230:0x03a4, B:231:0x03aa, B:233:0x03ae, B:239:0x03b9, B:241:0x03c9, B:243:0x03cf, B:244:0x03db, B:246:0x03e5, B:247:0x03f2, B:249:0x03f8, B:251:0x040e, B:252:0x0414, B:254:0x041a, B:255:0x041e, B:257:0x0424, B:260:0x0429, B:261:0x0436, B:264:0x043b, B:265:0x0448, B:268:0x044d, B:269:0x045a, B:272:0x045f, B:273:0x046c, B:276:0x0471, B:277:0x047e, B:280:0x0483, B:281:0x0490, B:284:0x0495, B:285:0x04a3, B:288:0x04a8, B:289:0x04b6, B:150:0x0259, B:152:0x025e, B:153:0x0266, B:155:0x0273, B:119:0x01f3, B:121:0x01f9, B:123:0x0201, B:133:0x0219, B:131:0x0214), top: B:344:0x01f3 }] */
    /* JADX WARN: Removed duplicated region for block: B:209:0x033f A[Catch: all -> 0x00da, TryCatch #14 {all -> 0x00da, blocks: (B:138:0x022f, B:141:0x023d, B:143:0x0243, B:157:0x027d, B:159:0x0281, B:160:0x0286, B:162:0x028a, B:163:0x028e, B:165:0x0294, B:171:0x02b3, B:173:0x02bd, B:181:0x02e4, B:183:0x02ea, B:184:0x02ee, B:186:0x02f4, B:187:0x02f8, B:189:0x02fe, B:192:0x0308, B:194:0x030e, B:196:0x0314, B:197:0x0318, B:199:0x031e, B:200:0x0327, B:202:0x032d, B:204:0x0333, B:206:0x0337, B:207:0x0339, B:209:0x033f, B:210:0x0343, B:212:0x0347, B:213:0x0352, B:215:0x0358, B:217:0x0366, B:218:0x036c, B:221:0x0371, B:223:0x0381, B:225:0x0385, B:226:0x0390, B:228:0x0396, B:230:0x03a4, B:231:0x03aa, B:233:0x03ae, B:239:0x03b9, B:241:0x03c9, B:243:0x03cf, B:244:0x03db, B:246:0x03e5, B:247:0x03f2, B:249:0x03f8, B:251:0x040e, B:252:0x0414, B:254:0x041a, B:255:0x041e, B:257:0x0424, B:260:0x0429, B:261:0x0436, B:264:0x043b, B:265:0x0448, B:268:0x044d, B:269:0x045a, B:272:0x045f, B:273:0x046c, B:276:0x0471, B:277:0x047e, B:280:0x0483, B:281:0x0490, B:284:0x0495, B:285:0x04a3, B:288:0x04a8, B:289:0x04b6, B:150:0x0259, B:152:0x025e, B:153:0x0266, B:155:0x0273, B:119:0x01f3, B:121:0x01f9, B:123:0x0201, B:133:0x0219, B:131:0x0214), top: B:344:0x01f3 }] */
    /* JADX WARN: Removed duplicated region for block: B:212:0x0347 A[Catch: all -> 0x00da, TryCatch #14 {all -> 0x00da, blocks: (B:138:0x022f, B:141:0x023d, B:143:0x0243, B:157:0x027d, B:159:0x0281, B:160:0x0286, B:162:0x028a, B:163:0x028e, B:165:0x0294, B:171:0x02b3, B:173:0x02bd, B:181:0x02e4, B:183:0x02ea, B:184:0x02ee, B:186:0x02f4, B:187:0x02f8, B:189:0x02fe, B:192:0x0308, B:194:0x030e, B:196:0x0314, B:197:0x0318, B:199:0x031e, B:200:0x0327, B:202:0x032d, B:204:0x0333, B:206:0x0337, B:207:0x0339, B:209:0x033f, B:210:0x0343, B:212:0x0347, B:213:0x0352, B:215:0x0358, B:217:0x0366, B:218:0x036c, B:221:0x0371, B:223:0x0381, B:225:0x0385, B:226:0x0390, B:228:0x0396, B:230:0x03a4, B:231:0x03aa, B:233:0x03ae, B:239:0x03b9, B:241:0x03c9, B:243:0x03cf, B:244:0x03db, B:246:0x03e5, B:247:0x03f2, B:249:0x03f8, B:251:0x040e, B:252:0x0414, B:254:0x041a, B:255:0x041e, B:257:0x0424, B:260:0x0429, B:261:0x0436, B:264:0x043b, B:265:0x0448, B:268:0x044d, B:269:0x045a, B:272:0x045f, B:273:0x046c, B:276:0x0471, B:277:0x047e, B:280:0x0483, B:281:0x0490, B:284:0x0495, B:285:0x04a3, B:288:0x04a8, B:289:0x04b6, B:150:0x0259, B:152:0x025e, B:153:0x0266, B:155:0x0273, B:119:0x01f3, B:121:0x01f9, B:123:0x0201, B:133:0x0219, B:131:0x0214), top: B:344:0x01f3 }] */
    /* JADX WARN: Removed duplicated region for block: B:223:0x0381 A[Catch: all -> 0x00da, TryCatch #14 {all -> 0x00da, blocks: (B:138:0x022f, B:141:0x023d, B:143:0x0243, B:157:0x027d, B:159:0x0281, B:160:0x0286, B:162:0x028a, B:163:0x028e, B:165:0x0294, B:171:0x02b3, B:173:0x02bd, B:181:0x02e4, B:183:0x02ea, B:184:0x02ee, B:186:0x02f4, B:187:0x02f8, B:189:0x02fe, B:192:0x0308, B:194:0x030e, B:196:0x0314, B:197:0x0318, B:199:0x031e, B:200:0x0327, B:202:0x032d, B:204:0x0333, B:206:0x0337, B:207:0x0339, B:209:0x033f, B:210:0x0343, B:212:0x0347, B:213:0x0352, B:215:0x0358, B:217:0x0366, B:218:0x036c, B:221:0x0371, B:223:0x0381, B:225:0x0385, B:226:0x0390, B:228:0x0396, B:230:0x03a4, B:231:0x03aa, B:233:0x03ae, B:239:0x03b9, B:241:0x03c9, B:243:0x03cf, B:244:0x03db, B:246:0x03e5, B:247:0x03f2, B:249:0x03f8, B:251:0x040e, B:252:0x0414, B:254:0x041a, B:255:0x041e, B:257:0x0424, B:260:0x0429, B:261:0x0436, B:264:0x043b, B:265:0x0448, B:268:0x044d, B:269:0x045a, B:272:0x045f, B:273:0x046c, B:276:0x0471, B:277:0x047e, B:280:0x0483, B:281:0x0490, B:284:0x0495, B:285:0x04a3, B:288:0x04a8, B:289:0x04b6, B:150:0x0259, B:152:0x025e, B:153:0x0266, B:155:0x0273, B:119:0x01f3, B:121:0x01f9, B:123:0x0201, B:133:0x0219, B:131:0x0214), top: B:344:0x01f3 }] */
    /* JADX WARN: Removed duplicated region for block: B:225:0x0385 A[Catch: all -> 0x00da, TryCatch #14 {all -> 0x00da, blocks: (B:138:0x022f, B:141:0x023d, B:143:0x0243, B:157:0x027d, B:159:0x0281, B:160:0x0286, B:162:0x028a, B:163:0x028e, B:165:0x0294, B:171:0x02b3, B:173:0x02bd, B:181:0x02e4, B:183:0x02ea, B:184:0x02ee, B:186:0x02f4, B:187:0x02f8, B:189:0x02fe, B:192:0x0308, B:194:0x030e, B:196:0x0314, B:197:0x0318, B:199:0x031e, B:200:0x0327, B:202:0x032d, B:204:0x0333, B:206:0x0337, B:207:0x0339, B:209:0x033f, B:210:0x0343, B:212:0x0347, B:213:0x0352, B:215:0x0358, B:217:0x0366, B:218:0x036c, B:221:0x0371, B:223:0x0381, B:225:0x0385, B:226:0x0390, B:228:0x0396, B:230:0x03a4, B:231:0x03aa, B:233:0x03ae, B:239:0x03b9, B:241:0x03c9, B:243:0x03cf, B:244:0x03db, B:246:0x03e5, B:247:0x03f2, B:249:0x03f8, B:251:0x040e, B:252:0x0414, B:254:0x041a, B:255:0x041e, B:257:0x0424, B:260:0x0429, B:261:0x0436, B:264:0x043b, B:265:0x0448, B:268:0x044d, B:269:0x045a, B:272:0x045f, B:273:0x046c, B:276:0x0471, B:277:0x047e, B:280:0x0483, B:281:0x0490, B:284:0x0495, B:285:0x04a3, B:288:0x04a8, B:289:0x04b6, B:150:0x0259, B:152:0x025e, B:153:0x0266, B:155:0x0273, B:119:0x01f3, B:121:0x01f9, B:123:0x0201, B:133:0x0219, B:131:0x0214), top: B:344:0x01f3 }] */
    /* JADX WARN: Removed duplicated region for block: B:241:0x03c9 A[Catch: all -> 0x00da, TryCatch #14 {all -> 0x00da, blocks: (B:138:0x022f, B:141:0x023d, B:143:0x0243, B:157:0x027d, B:159:0x0281, B:160:0x0286, B:162:0x028a, B:163:0x028e, B:165:0x0294, B:171:0x02b3, B:173:0x02bd, B:181:0x02e4, B:183:0x02ea, B:184:0x02ee, B:186:0x02f4, B:187:0x02f8, B:189:0x02fe, B:192:0x0308, B:194:0x030e, B:196:0x0314, B:197:0x0318, B:199:0x031e, B:200:0x0327, B:202:0x032d, B:204:0x0333, B:206:0x0337, B:207:0x0339, B:209:0x033f, B:210:0x0343, B:212:0x0347, B:213:0x0352, B:215:0x0358, B:217:0x0366, B:218:0x036c, B:221:0x0371, B:223:0x0381, B:225:0x0385, B:226:0x0390, B:228:0x0396, B:230:0x03a4, B:231:0x03aa, B:233:0x03ae, B:239:0x03b9, B:241:0x03c9, B:243:0x03cf, B:244:0x03db, B:246:0x03e5, B:247:0x03f2, B:249:0x03f8, B:251:0x040e, B:252:0x0414, B:254:0x041a, B:255:0x041e, B:257:0x0424, B:260:0x0429, B:261:0x0436, B:264:0x043b, B:265:0x0448, B:268:0x044d, B:269:0x045a, B:272:0x045f, B:273:0x046c, B:276:0x0471, B:277:0x047e, B:280:0x0483, B:281:0x0490, B:284:0x0495, B:285:0x04a3, B:288:0x04a8, B:289:0x04b6, B:150:0x0259, B:152:0x025e, B:153:0x0266, B:155:0x0273, B:119:0x01f3, B:121:0x01f9, B:123:0x0201, B:133:0x0219, B:131:0x0214), top: B:344:0x01f3 }] */
    /* JADX WARN: Removed duplicated region for block: B:243:0x03cf A[Catch: all -> 0x00da, TryCatch #14 {all -> 0x00da, blocks: (B:138:0x022f, B:141:0x023d, B:143:0x0243, B:157:0x027d, B:159:0x0281, B:160:0x0286, B:162:0x028a, B:163:0x028e, B:165:0x0294, B:171:0x02b3, B:173:0x02bd, B:181:0x02e4, B:183:0x02ea, B:184:0x02ee, B:186:0x02f4, B:187:0x02f8, B:189:0x02fe, B:192:0x0308, B:194:0x030e, B:196:0x0314, B:197:0x0318, B:199:0x031e, B:200:0x0327, B:202:0x032d, B:204:0x0333, B:206:0x0337, B:207:0x0339, B:209:0x033f, B:210:0x0343, B:212:0x0347, B:213:0x0352, B:215:0x0358, B:217:0x0366, B:218:0x036c, B:221:0x0371, B:223:0x0381, B:225:0x0385, B:226:0x0390, B:228:0x0396, B:230:0x03a4, B:231:0x03aa, B:233:0x03ae, B:239:0x03b9, B:241:0x03c9, B:243:0x03cf, B:244:0x03db, B:246:0x03e5, B:247:0x03f2, B:249:0x03f8, B:251:0x040e, B:252:0x0414, B:254:0x041a, B:255:0x041e, B:257:0x0424, B:260:0x0429, B:261:0x0436, B:264:0x043b, B:265:0x0448, B:268:0x044d, B:269:0x045a, B:272:0x045f, B:273:0x046c, B:276:0x0471, B:277:0x047e, B:280:0x0483, B:281:0x0490, B:284:0x0495, B:285:0x04a3, B:288:0x04a8, B:289:0x04b6, B:150:0x0259, B:152:0x025e, B:153:0x0266, B:155:0x0273, B:119:0x01f3, B:121:0x01f9, B:123:0x0201, B:133:0x0219, B:131:0x0214), top: B:344:0x01f3 }] */
    /* JADX WARN: Removed duplicated region for block: B:246:0x03e5 A[Catch: all -> 0x00da, TryCatch #14 {all -> 0x00da, blocks: (B:138:0x022f, B:141:0x023d, B:143:0x0243, B:157:0x027d, B:159:0x0281, B:160:0x0286, B:162:0x028a, B:163:0x028e, B:165:0x0294, B:171:0x02b3, B:173:0x02bd, B:181:0x02e4, B:183:0x02ea, B:184:0x02ee, B:186:0x02f4, B:187:0x02f8, B:189:0x02fe, B:192:0x0308, B:194:0x030e, B:196:0x0314, B:197:0x0318, B:199:0x031e, B:200:0x0327, B:202:0x032d, B:204:0x0333, B:206:0x0337, B:207:0x0339, B:209:0x033f, B:210:0x0343, B:212:0x0347, B:213:0x0352, B:215:0x0358, B:217:0x0366, B:218:0x036c, B:221:0x0371, B:223:0x0381, B:225:0x0385, B:226:0x0390, B:228:0x0396, B:230:0x03a4, B:231:0x03aa, B:233:0x03ae, B:239:0x03b9, B:241:0x03c9, B:243:0x03cf, B:244:0x03db, B:246:0x03e5, B:247:0x03f2, B:249:0x03f8, B:251:0x040e, B:252:0x0414, B:254:0x041a, B:255:0x041e, B:257:0x0424, B:260:0x0429, B:261:0x0436, B:264:0x043b, B:265:0x0448, B:268:0x044d, B:269:0x045a, B:272:0x045f, B:273:0x046c, B:276:0x0471, B:277:0x047e, B:280:0x0483, B:281:0x0490, B:284:0x0495, B:285:0x04a3, B:288:0x04a8, B:289:0x04b6, B:150:0x0259, B:152:0x025e, B:153:0x0266, B:155:0x0273, B:119:0x01f3, B:121:0x01f9, B:123:0x0201, B:133:0x0219, B:131:0x0214), top: B:344:0x01f3 }] */
    /* JADX WARN: Removed duplicated region for block: B:256:0x0421  */
    /* JADX WARN: Removed duplicated region for block: B:299:0x04df  */
    /* JADX WARN: Removed duplicated region for block: B:376:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0122 A[Catch: all -> 0x00d8, TryCatch #12 {all -> 0x00d8, blocks: (B:43:0x00b5, B:73:0x0106, B:75:0x0110, B:76:0x0119, B:77:0x0122, B:52:0x00ce, B:57:0x00dd, B:60:0x00e7, B:63:0x00f1, B:78:0x012b, B:91:0x0160, B:94:0x017d, B:98:0x018d, B:101:0x01aa, B:104:0x01b5, B:107:0x01be, B:110:0x01cb, B:111:0x01d0, B:113:0x01d6, B:115:0x01e2, B:81:0x013a, B:82:0x014c, B:88:0x0159, B:86:0x0153), top: B:340:0x00b5, inners: #7 }] */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void m77433a(C18464k c18464k, AbstractC18493a[] abstractC18493aArr, JSONArray jSONArray) {
        C18495c c18495c;
        int i;
        String str;
        int i2;
        C18460g c18460g;
        C18081j c18081j;
        String str2;
        String str3;
        String str4;
        String strM77486b;
        String strM77490f;
        int iM78280j;
        Date date;
        long time;
        C18780g c18780g;
        ArrayList arrayList;
        C18780g c18780g2;
        C18780g c18780g3;
        String str5;
        String str6;
        String str7;
        int i3;
        int i4;
        int i5;
        String[] strArr;
        String str8;
        String str9;
        C18798y c18798y;
        byte b;
        int iM78321a;
        C18792s c18792s;
        C18786m c18786m;
        C18792s c18792s2;
        C18784k c18784k;
        C18792s c18792s3;
        C18771b c18771b;
        c18464k.getClass();
        String str10 = "-3";
        if (abstractC18493aArr.length != 2) {
            C18460g c18460g2 = c18464k.f68254d;
            if (c18460g2 != null) {
                c18460g2.mo76921a("-3", "2 VAST result parsers are required.");
                return;
            }
            return;
        }
        C18495c c18495c2 = (C18495c) abstractC18493aArr[0];
        if (c18495c2 == null || (c18495c = (C18495c) abstractC18493aArr[1]) == null) {
            C18460g c18460g3 = c18464k.f68254d;
            if (c18460g3 != null) {
                c18460g3.mo76921a("-3", "One of parsers is null.");
                return;
            }
            return;
        }
        try {
            c18081j = c18464k.f68252b.f67004i0;
            c18495c2.m77485a(c18495c2);
            c18495c2.m77488d(c18495c2);
            c18495c2.m77487c(c18495c2);
            C18769a c18769a = (C18769a) c18495c2.f68346e.f68805a.get(0);
            str2 = (c18769a == null || (c18792s3 = c18769a.f68766a) == null || (c18771b = c18792s3.f68786a) == null) ? null : c18771b.f68769a;
            C18769a c18769a2 = (C18769a) c18495c2.f68346e.f68805a.get(0);
            str3 = (c18769a2 == null || (c18792s2 = c18769a2.f68766a) == null || (c18784k = c18792s2.f68787b) == null) ? null : c18784k.f68769a;
            C18769a c18769a3 = (C18769a) c18495c2.f68346e.f68805a.get(0);
            str4 = (c18769a3 == null || (c18792s = c18769a3.f68766a) == null || (c18786m = c18792s.f68788c) == null) ? null : c18786m.f68769a;
            strM77486b = c18495c2.m77486b(c18495c2);
            strM77490f = c18495c.m77490f(c18495c);
            c18495c.m77489e(c18495c);
            iM78280j = AbstractC19244h.m78280j(c18464k.f68251a);
        } catch (Throwable unused) {
            i = 0;
        }
        if (String.valueOf(c18464k.f68253c.f66589b).equals("2") && c18464k.f68252b.f67002g0 == 3) {
            String str11 = c18464k.f68253c.f66605r.f66910n;
            try {
                int iHashCode = str11.hashCode();
                if (iHashCode == -559799608) {
                    if (str11.equals(AbstractC4683y.f13664c)) {
                        b = 2;
                    }
                    if (b != 0) {
                    }
                    iM78280j = iM78321a;
                } else if (iHashCode == 1507809730) {
                    if (str11.equals(AbstractC4683y.f13662a)) {
                        b = 0;
                    }
                    if (b != 0) {
                    }
                    iM78280j = iM78321a;
                } else if (iHashCode != 1507809854) {
                    b = (iHashCode == 1622564786 && str11.equals(AbstractC4683y.f13665d)) ? (byte) 3 : (byte) -1;
                    if (b != 0) {
                        iM78321a = AbstractC19247k.m78321a(c18464k.f68251a, 67.0f);
                    } else if (b == 1) {
                        iM78321a = AbstractC19247k.m78321a(c18464k.f68251a, 90.0f);
                    } else if (b == 2) {
                        iM78321a = AbstractC19247k.m78321a(c18464k.f68251a, 300.0f);
                    } else if (b == 3) {
                        iM78321a = AbstractC19247k.m78321a(c18464k.f68251a, 120.0f);
                    }
                    iM78280j = iM78321a;
                } else {
                    if (str11.equals(AbstractC4683y.f13663b)) {
                        b = 1;
                    }
                    if (b != 0) {
                    }
                    iM78280j = iM78321a;
                }
            } catch (Throwable unused2) {
                str = str10;
                i = 0;
                i2 = i;
                jSONArray.length();
                c18460g = c18464k.f68254d;
                if (c18460g == null) {
                }
            }
            jSONArray.length();
            c18460g = c18464k.f68254d;
            if (c18460g == null) {
                if (i2 == 0) {
                    c18460g.mo76921a(str, "Do fillAdxOfferFormVast is fail.");
                    return;
                }
                if (c18464k.f68259i) {
                    C17539f c17539fM76507a = C17539f.m76507a();
                    Context context = c18464k.f68251a;
                    String str12 = c18464k.f68253c.f66596i;
                    String string = jSONArray.toString();
                    if (c17539fM76507a.f65115a == null) {
                        c17539fM76507a.f65115a = C17993q.m76996a(C17980d.m76955a(context.getApplicationContext()));
                    }
                    C19202e.m78157a().m78164b(new RunnableC17538e(c17539fM76507a, str12, string));
                }
                c18464k.f68254d.mo76920a(c18464k.f68252b);
                return;
            }
            return;
        }
        String strM77484a = c18495c.m77484a(c18495c, iM78280j);
        if (TextUtils.isEmpty(strM77490f)) {
            time = -1;
        } else {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("HH:mm:ss", Locale.US);
            simpleDateFormat.setTimeZone(TimeZone.getTimeZone(AtomString.ATOM_EXT_UTC));
            try {
                date = simpleDateFormat.parse(strM77490f);
            } catch (ParseException e) {
                e.getMessage();
                date = null;
            }
            time = date != null ? date.getTime() : 0L;
        }
        int i6 = Integer.parseInt(((C18794u) ((C18782i) ((C18769a) c18495c.f68346e.f68805a.get(0)).f68766a.f68790e.get(0)).f68783a.f68793c.get(0)).f68798c);
        i = 0;
        int i7 = Integer.parseInt(((C18794u) ((C18782i) ((C18769a) c18495c.f68346e.f68805a.get(0)).f68766a.f68790e.get(0)).f68783a.f68793c.get(0)).f68799d);
        ArrayList arrayList2 = ((C18769a) c18495c.f68346e.f68805a.get(0)).f68766a.f68790e;
        if (arrayList2 == null) {
            str = "-3";
            c18780g = null;
        } else {
            Iterator it = arrayList2.iterator();
            c18780g = null;
            while (it.hasNext()) {
                ArrayList arrayList3 = ((C18782i) it.next()).f68784b;
                if (arrayList3 == null || arrayList3.size() == 0) {
                    it = it;
                    str10 = str10;
                } else {
                    str = str10;
                    Iterator it2 = it;
                    int i8 = 0;
                    C18780g c18780g4 = c18780g;
                    while (i8 < arrayList3.size()) {
                        try {
                            try {
                                c18780g3 = (C18780g) arrayList3.get(i8);
                                arrayList = arrayList3;
                            } catch (IllegalArgumentException e2) {
                                e = e2;
                                arrayList = arrayList3;
                            }
                            try {
                                c18780g2 = c18780g4;
                            } catch (IllegalArgumentException e3) {
                                e = e3;
                                c18780g2 = c18780g4;
                                e.getMessage();
                            }
                            c18780g4 = C18495c.m77481a(c18780g3, c18780g4) == 1 ? c18780g3 : c18780g2;
                            i8++;
                            arrayList3 = arrayList;
                        } catch (Throwable unused3) {
                            i = 0;
                            i2 = i;
                            jSONArray.length();
                            c18460g = c18464k.f68254d;
                            if (c18460g == null) {
                            }
                        }
                    }
                    C18780g c18780g5 = c18780g4;
                    it = it2;
                    str10 = str;
                    c18780g = c18780g5;
                }
            }
            str = str10;
        }
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        if (c18780g == null || C18495c.m77482a(c18780g) == null) {
            str5 = str4;
            str6 = "";
            str7 = str6;
            i3 = -1;
        } else {
            String str13 = "";
            int iIntValue = C18495c.m77482a(c18780g).intValue();
            str5 = str4;
            if (iIntValue == 1) {
                c18464k.f68258h = 1;
                String strM77432a = c18780g.f68780e.f68769a;
                if (!TextUtils.isEmpty(strM77432a)) {
                    strM77432a = m77432a(strM77432a);
                }
                str13 = strM77432a;
                str8 = str13;
            } else if (iIntValue != 2) {
                if (iIntValue == 3) {
                    c18464k.f68258h = 3;
                }
                str8 = str13;
            } else {
                c18464k.f68258h = 2;
                str8 = c18780g.f68778c.f68802a;
            }
            C18781h c18781h = c18780g.f68781f;
            if (c18781h != null) {
                arrayList4.add(c18781h.f68768a);
            }
            ArrayList arrayList6 = c18780g.f68782g;
            if (arrayList6 != null) {
                Iterator it3 = arrayList6.iterator();
                while (it3.hasNext()) {
                    c18798y = (C18798y) it3.next();
                    Iterator it4 = it3;
                    str9 = str8;
                    if (c18798y.f68803a.equals("creativeView")) {
                        break;
                    }
                    it3 = it4;
                    str8 = str9;
                }
                str9 = str8;
                c18798y = null;
                if (c18798y != null && (!AbstractC18465l.m77435a(c18798y.f68804b))) {
                    arrayList5.add(c18798y.f68804b);
                }
                try {
                    i3 = Integer.parseInt(c18780g.f68776a);
                } catch (Throwable unused4) {
                    i3 = -1;
                }
                try {
                    i4 = Integer.parseInt(c18780g.f68777b);
                    str7 = str9;
                    str6 = str13;
                } catch (Throwable unused5) {
                    str7 = str9;
                    str6 = str13;
                    i4 = -1;
                }
                if (!TextUtils.isEmpty(str2)) {
                    c18464k.f68252b.f66769c = str2;
                }
                if (!TextUtils.isEmpty(str3)) {
                    c18464k.f68252b.f66771d = str3;
                }
                if (!TextUtils.isEmpty(strM77484a)) {
                    c18464k.f68252b.f66777i = strM77484a;
                }
                if (time > 0) {
                    c18464k.f68252b.f66751M = time;
                }
                if (i6 > 0) {
                    c18464k.f68252b.f66749K = i6;
                }
                if (i7 > 0) {
                    c18464k.f68252b.f66750L = i7;
                }
                if (!TextUtils.isEmpty(str7)) {
                    c18464k.f68252b.getClass();
                    c18464k.f68252b.f66774f = str7;
                }
                if (!TextUtils.isEmpty(str6)) {
                    C18073b c18073b = c18464k.f68252b;
                    c18073b.f66739A = str6;
                    if (i3 > 0) {
                        c18073b.f66743E = i3;
                    }
                    if (i4 > 0) {
                        c18073b.f66744F = i4;
                    }
                }
                if (!TextUtils.isEmpty(strM77486b)) {
                    c18464k.f68252b.f66780l = strM77486b;
                }
                if (c18495c2.f68345d != null) {
                    ArrayList arrayList7 = new ArrayList();
                    for (C18791r c18791r : c18495c2.f68345d) {
                        if (!TextUtils.isEmpty(c18791r.f68768a)) {
                            arrayList7.add(c18791r.f68768a);
                        }
                    }
                    try {
                        c18081j.f67051d = m77434a(c18081j.f67051d, (String[]) arrayList7.toArray(new String[0]));
                        if (c18495c2.f68344c == null) {
                            ArrayList arrayList8 = new ArrayList();
                            for (C18779f c18779f : c18495c2.f68344c) {
                                if (!TextUtils.isEmpty(c18779f.f68768a)) {
                                    arrayList8.add(c18779f.f68768a);
                                }
                            }
                            String[] strArr2 = c18081j.f67053e;
                            if (strArr2 == null || strArr2.length == 0) {
                                i5 = 0;
                                strArr = null;
                            } else {
                                strArr = strArr2;
                                i5 = 0;
                            }
                            try {
                                c18081j.f67053e = m77434a(strArr, (String[]) arrayList8.toArray(new String[i5]));
                                if (!TextUtils.isEmpty(str5)) {
                                    c18081j.f67083v = m77434a(c18081j.f67083v, new String[]{str5});
                                }
                                for (int i9 : AbstractC17895u.m76860b(23)) {
                                    ArrayList arrayList9 = new ArrayList();
                                    for (C18798y c18798y2 : c18495c2.f68343b) {
                                        if (c18798y2.f68803a.equals(AbstractC18494b.f68340a[AbstractC17895u.m76859a(i9)])) {
                                            arrayList9.add(c18798y2.f68804b);
                                        }
                                    }
                                    if (arrayList9.size() > 0) {
                                        switch (AbstractC17895u.m76859a(i9)) {
                                            case 1:
                                                c18081j.f67055f = m77434a(c18081j.f67055f, (String[]) arrayList9.toArray(new String[0]));
                                                break;
                                            case 2:
                                                c18081j.f67057g = m77434a(c18081j.f67057g, (String[]) arrayList9.toArray(new String[0]));
                                                break;
                                            case 3:
                                                c18081j.f67059h = m77434a(c18081j.f67059h, (String[]) arrayList9.toArray(new String[0]));
                                                break;
                                            case 4:
                                                c18081j.f67061i = m77434a(c18081j.f67061i, (String[]) arrayList9.toArray(new String[0]));
                                                break;
                                            case 5:
                                                c18081j.f67063j = m77434a(c18081j.f67063j, (String[]) arrayList9.toArray(new String[0]));
                                                break;
                                            case 6:
                                                c18081j.f67069m = m77434a(c18081j.f67069m, (String[]) arrayList9.toArray(new String[0]));
                                                break;
                                            case 7:
                                                c18081j.f67071n = m77434a(c18081j.f67071n, (String[]) arrayList9.toArray(new String[0]));
                                                break;
                                            case 8:
                                                c18081j.f67065k = m77434a(c18081j.f67065k, (String[]) arrayList9.toArray(new String[0]));
                                                break;
                                            case 10:
                                                i = 0;
                                                try {
                                                    c18081j.f67081t = m77434a(c18081j.f67081t, (String[]) arrayList9.toArray(new String[0]));
                                                    break;
                                                } catch (Throwable unused6) {
                                                    i2 = i;
                                                    jSONArray.length();
                                                    c18460g = c18464k.f68254d;
                                                    if (c18460g == null) {
                                                    }
                                                }
                                                break;
                                        }
                                    }
                                }
                                i = 0;
                                C18073b c18073b2 = c18464k.f68252b;
                                String str14 = c18073b2.f66777i;
                                i2 = 1;
                                c18073b2.f66756R = true;
                            } catch (Throwable unused7) {
                                i = i5;
                                i2 = i;
                                jSONArray.length();
                                c18460g = c18464k.f68254d;
                                if (c18460g == null) {
                                }
                            }
                        } else {
                            if (!TextUtils.isEmpty(str5)) {
                            }
                            while (i < r2) {
                            }
                            i = 0;
                            C18073b c18073b22 = c18464k.f68252b;
                            String str142 = c18073b22.f66777i;
                            i2 = 1;
                            c18073b22.f66756R = true;
                        }
                    } catch (Throwable unused8) {
                        i = 0;
                        i2 = i;
                        jSONArray.length();
                        c18460g = c18464k.f68254d;
                        if (c18460g == null) {
                        }
                    }
                } else if (c18495c2.f68344c == null) {
                }
            } else {
                str9 = str8;
                c18798y = null;
                if (c18798y != null) {
                    arrayList5.add(c18798y.f68804b);
                }
                i3 = Integer.parseInt(c18780g.f68776a);
                i4 = Integer.parseInt(c18780g.f68777b);
                str7 = str9;
                str6 = str13;
                if (!TextUtils.isEmpty(str2)) {
                }
                if (!TextUtils.isEmpty(str3)) {
                }
                if (!TextUtils.isEmpty(strM77484a)) {
                }
                if (time > 0) {
                }
                if (i6 > 0) {
                }
                if (i7 > 0) {
                }
                if (!TextUtils.isEmpty(str7)) {
                }
                if (!TextUtils.isEmpty(str6)) {
                }
                if (!TextUtils.isEmpty(strM77486b)) {
                }
                if (c18495c2.f68345d != null) {
                }
            }
            jSONArray.length();
            c18460g = c18464k.f68254d;
            if (c18460g == null) {
            }
        }
        i4 = -1;
        if (!TextUtils.isEmpty(str2)) {
        }
        if (!TextUtils.isEmpty(str3)) {
        }
        if (!TextUtils.isEmpty(strM77484a)) {
        }
        if (time > 0) {
        }
        if (i6 > 0) {
        }
        if (i7 > 0) {
        }
        if (!TextUtils.isEmpty(str7)) {
        }
        if (!TextUtils.isEmpty(str6)) {
        }
        if (!TextUtils.isEmpty(strM77486b)) {
        }
        if (c18495c2.f68345d != null) {
        }
        jSONArray.length();
        c18460g = c18464k.f68254d;
        if (c18460g == null) {
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m77432a(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        try {
            char[] cArr = AbstractC19247k.f70998a;
            String strReplaceAll = (TextUtils.isEmpty(str) ? str : str.replaceAll("&lt;", "<").replaceAll("&gt;", ">").replaceAll("&amp;", "&").replaceAll("&quot;", "\"")).replaceAll("<!DOCTYPE html>", "");
            if (strReplaceAll.contains("<html")) {
                return strReplaceAll;
            }
            if (strReplaceAll.startsWith("<body")) {
                return "<!DOCTYPE html><html lang=\"en\"><head><meta charset=\"UTF-8\"/><meta name=\"viewport\"content=\"width=device-width, initial-scale=1.0\"/><title>TopOn</title></head>" + strReplaceAll + "</html>";
            }
            return "<!DOCTYPE html><html lang=\"en\"><head><meta charset=\"UTF-8\"/><meta name=\"viewport\"content=\"width=device-width, initial-scale=1.0\"/><title>TopOn</title></head><body>" + strReplaceAll + "</body></html>";
        } catch (Throwable unused) {
            return str;
        }
    }

    /* JADX INFO: renamed from: a */
    public static String[] m77434a(String[] strArr, String[] strArr2) {
        if (strArr == null || strArr.length == 0) {
            return strArr2;
        }
        if (strArr2 == null || strArr2.length == 0) {
            return strArr;
        }
        String[] strArr3 = new String[strArr.length + strArr2.length];
        System.arraycopy(strArr, 0, strArr3, 0, strArr.length);
        System.arraycopy(strArr2, 0, strArr3, strArr.length, strArr2.length);
        return strArr3;
    }
}
