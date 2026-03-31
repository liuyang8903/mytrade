package net.metaquotes.metatrader4.types;

import net.metaquotes.metatrader4.tools.MQString;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class DemoResultRecord {
    public final long a;
    public final String b;
    public final String c;

    private DemoResultRecord(long j, MQString mQString, MQString mQString2) {
        this.a = j;
        this.b = mQString.toString();
        this.c = mQString2.toString();
    }
}
