package com.smartdigimkt.p1397r2;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.bykv.p828vk.component.ttvideo.player.MediaFormat;
import org.xmlpull.v1.XmlPullParser;

/* JADX INFO: renamed from: com.smartdigimkt.r2.u */
/* JADX INFO: loaded from: classes6.dex */
public final class C18794u extends AbstractC18770a0 {

    /* JADX INFO: renamed from: a */
    public final String f68796a;

    /* JADX INFO: renamed from: b */
    public final String f68797b;

    /* JADX INFO: renamed from: c */
    public final String f68798c;

    /* JADX INFO: renamed from: d */
    public final String f68799d;

    public C18794u(XmlPullParser xmlPullParser) {
        xmlPullParser.getAttributeValue(null, "id");
        xmlPullParser.getAttributeValue(null, "delivery");
        this.f68797b = xmlPullParser.getAttributeValue(null, "type");
        xmlPullParser.getAttributeValue(null, MediaFormat.KEY_BIT_RATE);
        xmlPullParser.getAttributeValue(null, "minBitrate");
        xmlPullParser.getAttributeValue(null, "maxBitrate");
        this.f68798c = xmlPullParser.getAttributeValue(null, "width");
        this.f68799d = xmlPullParser.getAttributeValue(null, "height");
        xmlPullParser.getAttributeValue(null, "xPosition");
        xmlPullParser.getAttributeValue(null, "yPosition");
        xmlPullParser.getAttributeValue(null, "duration");
        xmlPullParser.getAttributeValue(null, TypedValues.CycleType.S_WAVE_OFFSET);
        xmlPullParser.getAttributeValue(null, "apiFramework");
        this.f68796a = AbstractC18770a0.m77572a(xmlPullParser);
    }
}
