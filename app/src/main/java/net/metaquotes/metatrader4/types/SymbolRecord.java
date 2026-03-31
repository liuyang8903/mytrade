package net.metaquotes.metatrader4.types;

import net.metaquotes.metatrader4.tools.MQString;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class SymbolRecord {
    public final int a;
    public final String b;
    public final String c;
    public final String d;
    public final int e;
    public final int f;
    public final int g;
    public final a h;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public enum a {
        NONE,
        BY_NAME,
        BY_DESCRIPTION;

        static a e(int i) {
            return (i <= 0 || i > values().length) ? NONE : values()[i];
        }
    }

    private SymbolRecord(int i, MQString mQString, MQString mQString2, MQString mQString3, int i2, int i3, int i4, int i5) {
        this.a = i;
        this.b = mQString.toString();
        this.c = mQString2.toString();
        this.d = mQString3.toString();
        this.e = i2;
        this.f = i3;
        this.g = i4;
        this.h = a.e(i5);
    }

    public String toString() {
        return this.b;
    }
}
