package defpackage;

import java.util.Arrays;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class pl0 implements j91 {
    private final Enum[] a;
    private gn2 b;
    private final ra1 c;

    public pl0(final String str, Enum[] enumArr) {
        k61.e(str, "serialName");
        k61.e(enumArr, "values");
        this.a = enumArr;
        this.c = va1.a(new lv0() { // from class: ol0
            @Override // defpackage.lv0
            public final Object invoke() {
                gn2 g;
                g = pl0.g(pl0.this, str);
                return g;
            }
        });
    }

    private final gn2 f(String str) {
        kl0 kl0Var = new kl0(str, this.a.length);
        for (Enum r0 : this.a) {
            x22.n(kl0Var, r0.name(), false, 2, null);
        }
        return kl0Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final gn2 g(pl0 pl0Var, String str) {
        gn2 gn2Var = pl0Var.b;
        return gn2Var == null ? pl0Var.f(str) : gn2Var;
    }

    @Override // defpackage.j91, defpackage.tn2
    public gn2 a() {
        return (gn2) this.c.getValue();
    }

    @Override // defpackage.tn2
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public void c(rk0 rk0Var, Enum r4) {
        k61.e(rk0Var, "encoder");
        k61.e(r4, "value");
        int S = f8.S(this.a, r4);
        if (S != -1) {
            rk0Var.n(a(), S);
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(r4);
        sb.append(" is not a valid enum ");
        sb.append(a().a());
        sb.append(", must be one of ");
        String arrays = Arrays.toString(this.a);
        k61.d(arrays, "toString(...)");
        sb.append(arrays);
        throw new sn2(sb.toString());
    }

    public String toString() {
        return "kotlinx.serialization.internal.EnumSerializer<" + a().a() + '>';
    }
}
