package defpackage;

import java.io.Serializable;
import java.util.UUID;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class k9 implements Serializable {
    private final UUID m = UUID.randomUUID();
    private final String n;
    private final String o;

    public k9(String str, String str2) {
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
