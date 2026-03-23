package defpackage;

import java.nio.charset.Charset;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class al {
    public static final al a = new al();
    public static final Charset b;
    public static final Charset c;
    public static final Charset d;
    public static final Charset e;
    public static final Charset f;
    public static final Charset g;

    static {
        Charset forName = Charset.forName("UTF-8");
        v11.d(forName, "forName(...)");
        b = forName;
        Charset forName2 = Charset.forName("UTF-16");
        v11.d(forName2, "forName(...)");
        c = forName2;
        Charset forName3 = Charset.forName("UTF-16BE");
        v11.d(forName3, "forName(...)");
        d = forName3;
        Charset forName4 = Charset.forName("UTF-16LE");
        v11.d(forName4, "forName(...)");
        e = forName4;
        Charset forName5 = Charset.forName("US-ASCII");
        v11.d(forName5, "forName(...)");
        f = forName5;
        Charset forName6 = Charset.forName("ISO-8859-1");
        v11.d(forName6, "forName(...)");
        g = forName6;
    }

    private al() {
    }
}
