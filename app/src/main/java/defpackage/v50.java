package defpackage;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class v50 extends RuntimeException {
    private final String m;

    public /* synthetic */ v50(String str, int i, sa0 sa0Var) {
        this((i & 1) != 0 ? null : str);
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        return this.m;
    }

    public v50(String str) {
        this.m = str;
    }
}
