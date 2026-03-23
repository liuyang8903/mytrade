package defpackage;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class mi1 {
    private static final qk2 a = new qk2("NO_OWNER");
    private static final qk2 b = new qk2("ALREADY_LOCKED_BY_OWNER");

    public static final ki1 a(boolean z) {
        return new li1(z);
    }

    public static /* synthetic */ ki1 b(boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        return a(z);
    }
}
