package defpackage;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
final class ws3 implements js3 {
    private final ms3 a;
    private final String b;
    private final Object[] c;
    private final int d;

    ws3(ms3 ms3Var, String str, Object[] objArr) {
        this.a = ms3Var;
        this.b = str;
        this.c = objArr;
        char charAt = str.charAt(0);
        if (charAt < 55296) {
            this.d = charAt;
            return;
        }
        int i = charAt & 8191;
        int i2 = 13;
        int i3 = 1;
        while (true) {
            int i4 = i3 + 1;
            char charAt2 = str.charAt(i3);
            if (charAt2 < 55296) {
                this.d = i | (charAt2 << i2);
                return;
            } else {
                i |= (charAt2 & 8191) << i2;
                i2 += 13;
                i3 = i4;
            }
        }
    }

    @Override // defpackage.js3
    public final ms3 a() {
        return this.a;
    }

    @Override // defpackage.js3
    public final boolean b() {
        return (this.d & 2) == 2;
    }

    @Override // defpackage.js3
    public final int c() {
        return (this.d & 1) == 1 ? 1 : 2;
    }

    final String d() {
        return this.b;
    }

    final Object[] e() {
        return this.c;
    }
}
