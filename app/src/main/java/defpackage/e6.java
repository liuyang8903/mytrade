package defpackage;

import java.io.Serializable;
import java.util.Locale;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class e6 implements Serializable {
    private int m;
    private int n;

    public e6(int i) {
        if (i >= 0) {
            this.m = i;
            this.n = -1;
        } else {
            throw new IllegalArgumentException("id not allowed [" + i + "]");
        }
    }

    public static String a() {
        return "api%1$d.cdnfx.net";
    }

    public static String c() {
        return "https://download.terminal.free/";
    }

    public String b() {
        return String.format(Locale.US, "api%1$d.cdnfx.net", Integer.valueOf(d()));
    }

    public int d() {
        return this.m;
    }

    public int e() {
        return this.n;
    }

    public String f() {
        return String.format(Locale.US, "https://api%1$d.cdnfx.net/", Integer.valueOf(d()));
    }

    public void g(int i) {
        this.n = i < 0 ? -1 : Math.max(Math.min(i, 10000), 1);
    }

    public String toString() {
        return "api" + this.m + " ping " + this.n;
    }
}
