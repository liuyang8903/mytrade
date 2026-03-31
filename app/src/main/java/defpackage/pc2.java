package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class pc2 implements bk1 {
    private final dk1 a;
    private final String b;
    private final Object[] c;
    private final int d;

    pc2(dk1 dk1Var, String str, Object[] objArr) {
        this.a = dk1Var;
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

    @Override // defpackage.bk1
    public boolean a() {
        return (this.d & 2) == 2;
    }

    @Override // defpackage.bk1
    public dk1 b() {
        return this.a;
    }

    @Override // defpackage.bk1
    public o72 c() {
        int i = this.d;
        return (i & 1) != 0 ? o72.PROTO2 : (i & 4) == 4 ? o72.EDITIONS : o72.PROTO3;
    }

    Object[] d() {
        return this.c;
    }

    String e() {
        return this.b;
    }
}
