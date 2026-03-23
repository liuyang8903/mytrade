package defpackage;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class kl2 implements r00 {
    private static kl2 a;

    private kl2() {
    }

    public static kl2 b() {
        if (a == null) {
            a = new kl2();
        }
        return a;
    }

    @Override // defpackage.r00
    public long a() {
        return System.currentTimeMillis();
    }
}
