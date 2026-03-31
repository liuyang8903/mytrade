package defpackage;

import java.io.Serializable;
import java.util.Locale;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class y91 implements Serializable {
    private final String m;
    private final Locale n;

    public y91(String str, Locale locale) {
        this.m = str;
        this.n = locale;
    }

    public Locale a() {
        return this.n;
    }

    public String b() {
        return this.m;
    }

    public String toString() {
        return this.m;
    }
}
