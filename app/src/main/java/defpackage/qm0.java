package defpackage;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class qm0 extends Exception {
    protected qm0() {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qm0(String str) {
        super(str);
        kw1.g(str, "Detail message must not be empty");
    }
}
