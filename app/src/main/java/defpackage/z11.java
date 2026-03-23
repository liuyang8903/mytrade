package defpackage;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class z11 extends RuntimeException {
    private final String m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z11(String str) {
        super("Value of _fz_uniq parameter is invalid: [" + str + "]");
        v11.e(str, "uniq");
        this.m = str;
    }
}
