package defpackage;

import java.io.Serializable;
import java.util.UUID;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class h9 implements Serializable {
    private final UUID m = UUID.randomUUID();
    private final String n;
    private final String o;

    public h9(String str, String str2) {
        this.n = str;
        this.o = str2;
    }

    public String a() {
        return this.o;
    }

    public UUID b() {
        return this.m;
    }

    public String c() {
        return this.n;
    }
}
