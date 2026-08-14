package com.smartdigimkt.p1352k0;

import android.util.Log;
import com.anythink.core.common.p119f.C4576a;
import com.google.android.exoplayer2.metadata.id3.InternalFrame;
import com.smartdigimkt.p1376o0.AbstractC18383o;
import com.smartdigimkt.p1376o0.C18370b;
import com.smartdigimkt.p1376o0.C18378j;
import com.smartdigimkt.p1376o0.C18385q;
import com.smartdigimkt.p1376o0.C18389u;
import com.smartdigimkt.p1420v0.AbstractC19100t;
import com.smartdigimkt.p1420v0.C19092l;

/* JADX INFO: renamed from: com.smartdigimkt.k0.n */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AbstractC18133n {

    /* JADX INFO: renamed from: a */
    public static final int f67331a = AbstractC19100t.m78036a("nam");

    /* JADX INFO: renamed from: b */
    public static final int f67332b = AbstractC19100t.m78036a("trk");

    /* JADX INFO: renamed from: c */
    public static final int f67333c = AbstractC19100t.m78036a("cmt");

    /* JADX INFO: renamed from: d */
    public static final int f67334d = AbstractC19100t.m78036a(C4576a.a.f11999k);

    /* JADX INFO: renamed from: e */
    public static final int f67335e = AbstractC19100t.m78036a("ART");

    /* JADX INFO: renamed from: f */
    public static final int f67336f = AbstractC19100t.m78036a("too");

    /* JADX INFO: renamed from: g */
    public static final int f67337g = AbstractC19100t.m78036a("alb");

    /* JADX INFO: renamed from: h */
    public static final int f67338h = AbstractC19100t.m78036a("com");

    /* JADX INFO: renamed from: i */
    public static final int f67339i = AbstractC19100t.m78036a("wrt");

    /* JADX INFO: renamed from: j */
    public static final int f67340j = AbstractC19100t.m78036a("lyr");

    /* JADX INFO: renamed from: k */
    public static final int f67341k = AbstractC19100t.m78036a("gen");

    /* JADX INFO: renamed from: l */
    public static final int f67342l = AbstractC19100t.m78036a("covr");

    /* JADX INFO: renamed from: m */
    public static final int f67343m = AbstractC19100t.m78036a("gnre");

    /* JADX INFO: renamed from: n */
    public static final int f67344n = AbstractC19100t.m78036a("grp");

    /* JADX INFO: renamed from: o */
    public static final int f67345o = AbstractC19100t.m78036a("disk");

    /* JADX INFO: renamed from: p */
    public static final int f67346p = AbstractC19100t.m78036a("trkn");

    /* JADX INFO: renamed from: q */
    public static final int f67347q = AbstractC19100t.m78036a("tmpo");

    /* JADX INFO: renamed from: r */
    public static final int f67348r = AbstractC19100t.m78036a("cpil");

    /* JADX INFO: renamed from: s */
    public static final int f67349s = AbstractC19100t.m78036a("aART");

    /* JADX INFO: renamed from: t */
    public static final int f67350t = AbstractC19100t.m78036a("sonm");

    /* JADX INFO: renamed from: u */
    public static final int f67351u = AbstractC19100t.m78036a("soal");

    /* JADX INFO: renamed from: v */
    public static final int f67352v = AbstractC19100t.m78036a("soar");

    /* JADX INFO: renamed from: w */
    public static final int f67353w = AbstractC19100t.m78036a("soaa");

    /* JADX INFO: renamed from: x */
    public static final int f67354x = AbstractC19100t.m78036a("soco");

    /* JADX INFO: renamed from: y */
    public static final int f67355y = AbstractC19100t.m78036a("rtng");

    /* JADX INFO: renamed from: z */
    public static final int f67356z = AbstractC19100t.m78036a("pgap");

    /* JADX INFO: renamed from: A */
    public static final int f67327A = AbstractC19100t.m78036a("sosn");

    /* JADX INFO: renamed from: B */
    public static final int f67328B = AbstractC19100t.m78036a("tvsh");

    /* JADX INFO: renamed from: C */
    public static final int f67329C = AbstractC19100t.m78036a(InternalFrame.f52494ID);

    /* JADX INFO: renamed from: D */
    public static final String[] f67330D = {"Blues", "Classic Rock", "Country", "Dance", "Disco", "Funk", "Grunge", "Hip-Hop", "Jazz", "Metal", "New Age", "Oldies", "Other", "Pop", "R&B", "Rap", "Reggae", "Rock", "Techno", "Industrial", "Alternative", "Ska", "Death Metal", "Pranks", "Soundtrack", "Euro-Techno", "Ambient", "Trip-Hop", "Vocal", "Jazz+Funk", "Fusion", "Trance", "Classical", "Instrumental", "Acid", "House", "Game", "Sound Clip", "Gospel", "Noise", "AlternRock", "Bass", "Soul", "Punk", "Space", "Meditative", "Instrumental Pop", "Instrumental Rock", "Ethnic", "Gothic", "Darkwave", "Techno-Industrial", "Electronic", "Pop-Folk", "Eurodance", "Dream", "Southern Rock", "Comedy", "Cult", "Gangsta", "Top 40", "Christian Rap", "Pop/Funk", "Jungle", "Native American", "Cabaret", "New Wave", "Psychadelic", "Rave", "Showtunes", "Trailer", "Lo-Fi", "Tribal", "Acid Punk", "Acid Jazz", "Polka", "Retro", "Musical", "Rock & Roll", "Hard Rock", "Folk", "Folk-Rock", "National Folk", "Swing", "Fast Fusion", "Bebob", "Latin", "Revival", "Celtic", "Bluegrass", "Avantgarde", "Gothic Rock", "Progressive Rock", "Psychedelic Rock", "Symphonic Rock", "Slow Rock", "Big Band", "Chorus", "Easy Listening", "Acoustic", "Humour", "Speech", "Chanson", "Opera", "Chamber Music", "Sonata", "Symphony", "Booty Bass", "Primus", "Porn Groove", "Satire", "Slow Jam", "Club", "Tango", "Samba", "Folklore", "Ballad", "Power Ballad", "Rhythmic Soul", "Freestyle", "Duet", "Punk Rock", "Drum Solo", "A capella", "Euro-House", "Dance Hall", "Goa", "Drum & Bass", "Club-House", "Hardcore", "Terror", "Indie", "BritPop", "Negerpunk", "Polsk Punk", "Beat", "Christian Gangsta Rap", "Heavy Metal", "Black Metal", "Crossover", "Contemporary Christian", "Christian Rock", "Merengue", "Salsa", "Thrash Metal", "Anime", "Jpop", "Synthpop"};

    /* JADX INFO: renamed from: a */
    public static AbstractC18383o m77227a(int i, String str, C19092l c19092l, boolean z, boolean z2) {
        int iMin;
        c19092l.m78014c(c19092l.f70349b + 4);
        if (c19092l.m78008a() == AbstractC18122c.f67173F0) {
            c19092l.m78014c(c19092l.f70349b + 8);
            iMin = c19092l.m78016e();
        } else {
            Log.w("MetadataUtil", "Failed to parse uint8 attribute value");
            iMin = -1;
        }
        if (z2) {
            iMin = Math.min(1, iMin);
        }
        if (iMin >= 0) {
            return z ? new C18389u(str, null, Integer.toString(iMin)) : new C18378j("und", str, Integer.toString(iMin));
        }
        Log.w("MetadataUtil", "Failed to parse uint8 attribute: " + AbstractC18122c.m77211a(i));
        return null;
    }

    /* JADX INFO: renamed from: b */
    public static C18385q m77229b(int i, C19092l c19092l) {
        String strM78009a = null;
        String strM78009a2 = null;
        int i2 = -1;
        int i3 = -1;
        while (true) {
            int i4 = c19092l.f70349b;
            if (i4 >= i) {
                break;
            }
            int iM78008a = c19092l.m78008a();
            int iM78008a2 = c19092l.m78008a();
            c19092l.m78014c(c19092l.f70349b + 4);
            if (iM78008a2 == AbstractC18122c.f67169D0) {
                strM78009a = c19092l.m78009a(iM78008a - 12);
            } else if (iM78008a2 == AbstractC18122c.f67171E0) {
                strM78009a2 = c19092l.m78009a(iM78008a - 12);
            } else {
                if (iM78008a2 == AbstractC18122c.f67173F0) {
                    i2 = i4;
                    i3 = iM78008a;
                }
                c19092l.m78014c(c19092l.f70349b + (iM78008a - 12));
            }
        }
        if (strM78009a == null || strM78009a2 == null || i2 == -1) {
            return null;
        }
        c19092l.m78014c(i2);
        c19092l.m78014c(c19092l.f70349b + 16);
        return new C18385q(strM78009a, strM78009a2, c19092l.m78009a(i3 - 16));
    }

    /* JADX INFO: renamed from: a */
    public static C18378j m77226a(int i, C19092l c19092l) {
        int iM78008a = c19092l.m78008a();
        if (c19092l.m78008a() == AbstractC18122c.f67173F0) {
            c19092l.m78014c(c19092l.f70349b + 8);
            String strM78009a = c19092l.m78009a(iM78008a - 16);
            return new C18378j("und", strM78009a, strM78009a);
        }
        Log.w("MetadataUtil", "Failed to parse comment attribute: " + AbstractC18122c.m77211a(i));
        return null;
    }

    /* JADX INFO: renamed from: b */
    public static C18389u m77230b(int i, C19092l c19092l, String str) {
        int iM78008a = c19092l.m78008a();
        if (c19092l.m78008a() == AbstractC18122c.f67173F0) {
            c19092l.m78014c(c19092l.f70349b + 8);
            return new C18389u(str, null, c19092l.m78009a(iM78008a - 16));
        }
        Log.w("MetadataUtil", "Failed to parse text attribute: " + AbstractC18122c.m77211a(i));
        return null;
    }

    /* JADX INFO: renamed from: a */
    public static C18389u m77228a(int i, C19092l c19092l, String str) {
        int iM78008a = c19092l.m78008a();
        if (c19092l.m78008a() == AbstractC18122c.f67173F0 && iM78008a >= 22) {
            c19092l.m78014c(c19092l.f70349b + 10);
            int iM78021j = c19092l.m78021j();
            if (iM78021j > 0) {
                String str2 = "" + iM78021j;
                int iM78021j2 = c19092l.m78021j();
                if (iM78021j2 > 0) {
                    str2 = str2 + "/" + iM78021j2;
                }
                return new C18389u(str, null, str2);
            }
        }
        Log.w("MetadataUtil", "Failed to parse index/count attribute: " + AbstractC18122c.m77211a(i));
        return null;
    }

    /* JADX INFO: renamed from: a */
    public static C18370b m77225a(C19092l c19092l) {
        String str;
        int iM78008a = c19092l.m78008a();
        if (c19092l.m78008a() == AbstractC18122c.f67173F0) {
            int iM78008a2 = c19092l.m78008a() & 16777215;
            if (iM78008a2 == 13) {
                str = "image/jpeg";
            } else {
                str = iM78008a2 == 14 ? "image/png" : null;
            }
            if (str == null) {
                Log.w("MetadataUtil", "Unrecognized cover art flags: " + iM78008a2);
                return null;
            }
            c19092l.m78014c(c19092l.f70349b + 4);
            int i = iM78008a - 16;
            byte[] bArr = new byte[i];
            c19092l.m78010a(bArr, 0, i);
            return new C18370b(str, null, 3, bArr);
        }
        Log.w("MetadataUtil", "Failed to parse cover art attribute");
        return null;
    }
}
