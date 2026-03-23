package defpackage;

import java.io.Serializable;
import java.util.Locale;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class d6 implements Serializable {
    private int m;
    private int n;

    public d6(int i) {
        if (i >= 0) {
            this.m = i;
            this.n = -1;
        } else {
            throw new IllegalArgumentException("id not allowed [" + i + "]");
        }
    }

    public static String b() {
        return "https://download.mql5.com/";
    }

    public String a() {
        return String.format(Locale.US, "api%1$d.mql5.net", Integer.valueOf(c()));
    }

    public int c() {
        return this.m;
    }

    public int d() {
        return this.n;
    }

    public String e() {
        return String.format(Locale.US, "https://api%1$d.mql5.net/", Integer.valueOf(c()));
    }

    public void f(int i) {
        this.n = i < 0 ? -1 : Math.max(Math.min(i, 10000), 1);
    }

    public String toString() {
        return "api" + this.m + " ping " + this.n;
    }
}
