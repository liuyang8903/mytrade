package defpackage;

import java.nio.charset.Charset;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class sl {
    public static final sl a = new sl();
    public static final Charset b;
    public static final Charset c;
    public static final Charset d;
    public static final Charset e;
    public static final Charset f;
    public static final Charset g;

    static {
        Charset forName = Charset.forName("UTF-8");
        k61.d(forName, "forName(...)");
        b = forName;
        Charset forName2 = Charset.forName("UTF-16");
        k61.d(forName2, "forName(...)");
        c = forName2;
        Charset forName3 = Charset.forName("UTF-16BE");
        k61.d(forName3, "forName(...)");
        d = forName3;
        Charset forName4 = Charset.forName("UTF-16LE");
        k61.d(forName4, "forName(...)");
        e = forName4;
        Charset forName5 = Charset.forName("US-ASCII");
        k61.d(forName5, "forName(...)");
        f = forName5;
        Charset forName6 = Charset.forName("ISO-8859-1");
        k61.d(forName6, "forName(...)");
        g = forName6;
    }

    private sl() {
    }
}
