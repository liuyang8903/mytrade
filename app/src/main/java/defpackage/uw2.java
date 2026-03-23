package defpackage;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class uw2 extends Exception {
    private final String m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uw2(String str) {
        super(str);
        v11.e(str, "message");
        this.m = str;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        return this.m;
    }
}
